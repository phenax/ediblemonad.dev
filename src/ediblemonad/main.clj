(ns ediblemonad.main
  (:require
   [babashka.fs :as fs]
   [clojure.string :as str]
   [ediblemonad.template]
   [ediblemonad.types :refer [mk-page mk-route-config mk-configuration]]
   [clojure.java.shell :refer [sh]])
  (:import [ediblemonad.types RouteConfig Configuration Page]))

(def reserved-path? #(str/ends-with? % "+index.md"))

(defn route->pages-standalone [^symbol route ^RouteConfig route-cfg ^Configuration config]
  [(ediblemonad.template/load-page-template config
                                            (mk-page {:output (or (:output route-cfg) (str (name route) "/index.html"))
                                                      :source (str (:pages-dir config) "/" (name route) ".md")
                                                      :route route
                                                      :route-cfg route-cfg}))])

(defn route->pages-articles [^symbol route ^RouteConfig route-cfg ^Configuration config]
  (let [{:keys [pages-dir]} config
        route-name (name route)
        page-for (fn [src]
                   (let [source-path (str src)
                         source-name (str/replace (fs/file-name source-path) #".md$" "")
                         index? (= source-name "+index")
                         slug (if index? source-name
                                  (or (some->> (:article-slug route-cfg)
                                               (#(re-find % source-name))
                                               (#(or (second %) (first %)))
                                               not-empty)
                                      source-name))
                         date (re-find #"\d{4}-\d{2}-\d{2}" source-name)
                         out-path (if index?
                                    (str route-name "/index.html")
                                    (str route-name "/" slug ".html"))]
                     (mk-page {:output out-path :source source-path :slug slug
                               :date date :route-cfg route-cfg :route route})))
        existing #(when (fs/exists? %) %)
        layouts {:before (existing (str pages-dir "/" route-name "/+before.html"))
                 :after (existing (str pages-dir "/" route-name "/+after.html"))}
        articles (->> (fs/glob (str pages-dir "/" route-name) "*.md")
                      (remove reserved-path?)
                      (sort #(compare %2 %1))
                      (map #(page-for %))
                      (map #(merge % {:layouts layouts}))
                      (map #(ediblemonad.template/load-page-template config %)))
        index-page (->> (page-for (str pages-dir "/" route-name "/+index.md"))
                        (#(merge % {:articles articles :index? true}))
                        (ediblemonad.template/load-page-template config))
        pages (if (:article-pages? route-cfg) (concat [index-page] articles) [index-page])]
    (into [] pages)))

(defn route->pages [^symbol route ^RouteConfig route-cfg ^Configuration config]
  (cond
    (= :articles (:type route-cfg)) (route->pages-articles route route-cfg config)
    :else (route->pages-standalone route route-cfg config)))

(defn config->pages [^Configuration config]
  (->> (seq (:routes config))
       (map (fn [[route route-cfg]] (route->pages route (mk-route-config route-cfg) config)))
       flatten))

(defn exec-pandoc [^String inputfile ^String outputfile ^Configuration {:keys [title-suffix template headers footers stylesheets metadata]} & [{:keys [shift-heading-level-by standalone?]}]]
  (let [mkargs (fn [arg vals] (->> (remove nil? vals) (map #(conj [arg] %)) flatten))
        args (flatten ["--from=gfm" "--to=html"
                       "--syntax-definition=src/syntax/fennel.xml" ;; for fennel syntax
                       (if standalone? "--standalone" [])
                       (str "--shift-heading-level-by=" (or shift-heading-level-by 0))
                       (mkargs "--css" stylesheets)
                       (mkargs "--template" [template])
                       (mkargs "--include-before-body" (or headers []))
                       (mkargs "--include-after-body" (or footers []))
                       (mkargs "--metadata" (map (fn [[k v]] (str (name k) ":" v)) (merge metadata {:title-suffix title-suffix :lang "en"})))
                       (str inputfile) "--output" (str outputfile)])
        {:keys [exit err]} (apply sh "pandoc" args)]
    (when (not (zero? exit))
      (println "Failed with exit code" exit ":" err)
      (System/exit exit))))

(defn render-markdown [^String content ^String tmp-dir]
  (let [outpath (str (fs/create-temp-file {:dir tmp-dir}))
        inpath (str (fs/create-temp-file {:dir tmp-dir}))]
    (spit inpath content)
    (exec-pandoc inpath outpath {} {:standalone? false})
    (let [content-out (slurp outpath)]
      content-out)))

(defn gen-page [^Page page ^Configuration config ^String tmp-dir]
  (let [outpath (str (:output-dir config) "/" (:output page))
        rssoutpath (str (:output-dir config) "/" (name (:route page)) ".xml")
        templatepath (str (fs/create-temp-file {:dir tmp-dir}))
        eval-layout #(ediblemonad.template/eval-template-file % config {:page page})
        gen-template-file (fn [infile]
                            (let [tmpfile (str (fs/create-temp-file {:dir tmp-dir}))]
                              (spit tmpfile (->> infile eval-layout :content))
                              tmpfile))
        headers (->> page :layouts :before (#(concat (or (:headers config) []) [%])) (remove nil?) (map gen-template-file))
        footers (->> page :layouts :after (#(concat [%] (or (:footers config) []))) (remove nil?) (map gen-template-file))]
    (fs/create-dirs (fs/parent outpath))
    (spit templatepath (:content page))
    (when (:index? page)
      (->> (ediblemonad.template/gen-rss-xml page (:articles page) {:transform-content #(render-markdown % tmp-dir)})
           (spit rssoutpath)))
    (exec-pandoc templatepath outpath
                 (merge config {:headers headers :footers footers :metadata @(:meta page)})
                 {:standalone? true :shift-heading-level-by (if (:index? page) 1 -1)})))

(defn gen-site [^Configuration config]
  (let [pages (config->pages config)
        default-page (first (filter #(= (:default-route config) (:route %)) pages))
        chunksize 15
        pagechunks (partition chunksize chunksize nil pages)]
    (fs/delete-tree (:output-dir config))
    (fs/copy-tree (:static-dir config) (:output-dir config))
    #_{:clj-kondo/ignore [:invalid-arity]}
    (fs/with-temp-dir [tmp-dir {}]
      (if (:build-sync? config)
        (run! #(do (println "Generating" (:output %))
                   (gen-page % config tmp-dir)) pages)
        (let [do-chunk-work (fn [ps]
                              (println "Generating" (str/join ", " (map :output ps)))
                              (doall (pmap #(gen-page % config tmp-dir) ps)))
              render-all-rss-xml (fn [] (->> pages
                                             (filter :index?)
                                             (remove #(some #{(:route %)} (:exclude-from-rss config)))
                                             (map :articles)
                                             flatten
                                             (#(ediblemonad.template/gen-rss-xml default-page %
                                                                                 {:transform-content (fn [f] (render-markdown f tmp-dir))}))
                                             (#(spit (str (:output-dir config) "/all.xml") %))))]
          (run! do-chunk-work pagechunks)
          (render-all-rss-xml))))))

(defn override-config [^Configuration config]
  (if (nil? (some #{"--sync"} *command-line-args*))
    config
    (merge config {:build-sync? true})))

(defn -main [& [_]]
  (->> (load-file "blog.config.clj") mk-configuration override-config gen-site))

