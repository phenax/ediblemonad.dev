(ns ediblemonad.template
  (:require
   [clojure.string :as str]
   [ediblemonad.types]
   [comb.template :as comb])
  (:import [ediblemonad.types RouteConfig Configuration Page]))

(defn get-page-link [^RouteConfig route-cfg route & [subroute]]
  (cond
    (nil? route-cfg) "/"
    (= (:type route-cfg) :articles) (str "/" (name route)
                                         (if (nil? subroute) "" (str "/" (if (symbol? subroute) (name subroute) subroute))))
    :else (if (nil? (:output route-cfg)) (name route) (str "/" (str/replace (:output route-cfg) #"/?index[.]html$" "")))))

(def html-escape #(str/escape (str %) {\& "&amp;"
                                       \< "&lt;"
                                       \> "&gt;"
                                       \" "&quot;"
                                       \' "&#x27;"}))

(def attrs->html #(reduce-kv (fn [acc key val] (str acc " " (name key) "=\"" val "\"")) "" %))

(defn elem [tag attrs & children]
  (str "<" (name tag) (attrs->html attrs) ">" (str/join "\n" children) "</" (name tag) ">"))

(defn make-link [href text & [attrs]] (elem :a (merge (or attrs {}) {:href href}) text))

(def page-article-link #(str "/" (name (:route %)) "/" (:slug %)))

(defn gen-rss-channel-xml [page articles {:keys [transform-content]}]
  (let [meta @(:meta page)
        title (:title meta)
        description (:description meta)
        link (str "https://ediblemonad.dev/" (name (:route page)))
        article-link #(str "https://ediblemonad.dev" (page-article-link %))
        article-title (fn [article]
                        (or (:rsstitle @(:meta article))
                            (:title @(:meta article))
                            (some->> (:content article) str/split-lines
                                     (filter #(str/starts-with? % "# ")) first
                                     (#(str/replace-first % #"#\s+" ""))
                                     str/trim not-empty)
                            (:slug article)))]
    (elem :channel {}
          (elem :title {} (html-escape title))
          (elem :link {} link)
          (elem :language {} "en-us")
          (elem :image {}
                (elem :url {} "https://ediblemonad.dev/logo.png")
                (elem :title {} "Ediblemonad")
                (elem :link {} "https://ediblemonad.dev"))
          (if description (elem :description {} (html-escape description)) "")
          (->> articles
               (map (fn [article]
                      (elem :item {}
                            (elem :guid {} (:slug article))
                            (elem :title {} (html-escape (article-title article)))
                            (elem :link {} (article-link article))
                            (elem :comments {} (article-link article))
                            (if (:date article) (elem :pubDate {} (:date article)) "")
                            (elem :description {}
                                  (str "\n<![CDATA[\n" (transform-content (:content article)) "\n]]>\n")))))
               (str/join "\n")))))

(defn gen-rss-xml [page articles opts]
  (str
   "<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"yes\"?>\n"
   (elem :rss {:version "2.0" :xmlns:atom "http://www.w3.org/2005/Atom"}
         (gen-rss-channel-xml page articles opts))))

(defn external-link [href text & [attrs]] (make-link href text (merge {:target "_blank _parent" :rel "noopener"} attrs)))

(defn default-bindings [^Configuration config ^hash-map context]
  {:get-link (fn [s & args]
               (apply get-page-link (get (:routes config) s) s args))
   :elem elem
   :link (fn [route text & [attrs]]
           (let [href (get-page-link (get (:routes config) (if (list? route) (first route) route)) route)]
             (make-link href text attrs)))
   :external-link external-link
   :embedded-article-link (fn [page text & [attrs]] (make-link (page-article-link page) text attrs))
   :meta (fn
           ([meta] (swap! (:meta context) (fn [m] (merge m meta))) @(:meta context))
           ([] @(:meta context)))
   :image (fn [src title & [attrs]]
            (elem :div {:class "image-container"}
                  (external-link src (elem :img (merge attrs {:src src :alt title :title title :loading "lazy"})))))
   :image-preview (fn [src title & [attrs]]
                    (elem :div {:class "image-container"}
                          (elem :button {:type "button" :class "image-show" :command "show-modal" :commandfor src}
                                (elem :img (merge attrs {:src src :alt title :loading "lazy"})))
                          (elem :dialog {:id src :class "fullscreen" :closedby "any"}
                                (elem :div {:class "dialog-actions"}
                                      (external-link src "download" {:class "dialog-button"})
                                      (elem :button {:type "button" :class "dialog-button" :command "request-close" :commandfor src} "✖ close"))
                                (elem :img {:src src :alt title}))))
   :audio (fn [src & [attrs]]
            (elem :div {:class "image-container"}
                  (elem :audio (merge attrs {:src src :controls true}))))
   :video (fn [src & [attrs]]
            (elem :div {:class "image-container"}
                  (elem :video (merge attrs
                                      {:src src :loading "lazy" :controls true :loop "loop"}
                                      (if (nil? (:autoplay attrs)) {}
                                          {:preload "none" :autoplay "autoplay" :muted "true"})))))
   :build-year (fn [] (.format (java.text.SimpleDateFormat. "yyyy") (new java.util.Date)))
   :inline-article-card (fn [{:keys [open-text footer]} ^Page {:keys [route route-cfg slug embedded-content date] :as page}]
                          (let [href (get-page-link route-cfg route slug)]
                            (elem :li {:class "inline-card"}
                                  "\n\n" embedded-content "\n\n" (elem :div {:class "post-date"} date)
                                  (elem :div {:class "inline-card-footer"}
                                        (elem :div {:style "flex: 1;"} (when (not (nil? footer)) (footer page)))
                                        (when (:article-pages? route-cfg)
                                          (make-link href (or open-text "open/comment ⇒") {:class "inline-card-footer-open-link"}))))))
   :link-article-card (fn [_opts ^Page {:keys [meta route output route-cfg slug date]}]
                        (let [{:keys [title description]} @meta
                              href (get-page-link route-cfg route slug)]
                          (elem :li {}
                                (elem :a {:href href :class "card"}
                                      (elem :div {:class "card-title"} (or title output))
                                      (if (not-empty description)
                                        (elem :div {:class "card-description"} description)
                                        "")
                                      (if (not-empty date)
                                        (elem :span {:class "card-date"} date)
                                        "")))))
   :show-articles (fn [page render-item & [opts]]
                    (let [link-name (str "ediblemonad/" (name (:route page)))
                          link (str "/" (name (:route page)) ".xml")]
                      (str
                       (elem :link {:rel "alternate" :type "application/rss+xml" :href link :title link-name})
                       (if (:hide-rss-link opts) ""
                           (elem :div {:style "text-align: right;"} (external-link link "RSS")))
                       (apply elem :ul {:class (str "card-container "
                                                    (if (:columns opts) (str "card-container-" (:columns opts)) ""))}
                              (map #(render-item opts %) (:articles page))))))
   :breadcrumbs (fn [{:keys [route route-cfg slug index?]}]
                  (let [home-link (make-link "/" "home")
                        separator (elem :span {} "/")
                        route-link (make-link (get-page-link route-cfg route) (name route))
                        current-mark #(elem :span {} %)
                        wrap (fn [& args] (apply elem :div {:class "centered-content breadcrumbs"} args))]
                    (cond
                      (= :home route) ""
                      index? (wrap home-link separator (current-mark (name route)))
                      (not= (:type route-cfg) :articles) (wrap home-link separator (current-mark (name route)))
                      :else (wrap home-link separator route-link separator (current-mark (or slug "."))))))
   :comment-section (fn []
                      (elem :div {:id "comment" :class "centered-content"}
                            (elem :hr {})
                            (elem :script {:src "https://giscus.app/client.js"
                                           :data-repo "phenax/ediblemonad.dev"
                                           :data-repo-id "MDEwOlJlcG9zaXRvcnk3NTY4OTA5MQ=="
                                           :data-category "Announcements"
                                           :data-category-id "DIC_kwDOBILsg84C84jX"
                                           :data-mapping "pathname"
                                           :data-strict "0"
                                           :data-reactions-enabled "1"
                                           :data-emit-metadata "0"
                                           :data-input-position "top"
                                           :data-theme "noborder_dark"
                                           :data-lang "en"
                                           :crossorigin "anonymous"
                                           :async "async"})))})

(defn eval-template-string [^String contents ^Configuration config & [^hash-map extra-bindings]]
  (let [meta (or (:meta (or extra-bindings {})) (atom {}))
        context {:meta meta}
        bindings (merge (default-bindings config context) extra-bindings {:ctx context})
        result (comb/eval contents bindings)]
    {:content result :meta meta}))

(defn eval-template-file [^String file ^Configuration config & [^hash-map extra-bindings]]
  (let [contents (slurp file)]
    (eval-template-string contents config extra-bindings)))

(defn load-page-template [^Configuration config ^Page page & [^hash-map extra-bindings]]
  (let [bindings (merge (or extra-bindings {}) {:articles (:articles page) :page page :embedded? false})
        {:keys [content meta]} (eval-template-file (:source page) config bindings)
        embedded (eval-template-file (:source page) config (merge bindings {:embedded? true}))]
    (merge page {:content content :embedded-content (:content embedded) :meta meta})))

#_(comment
    :blog-post-json-ld-script (fn [page]
                                (elem :script {:type "application/ld+json"}
                                      (json/write-str {"@context" "https://schema.org"
                                                       "@type" "BlogPosting"
                                                       "headline" (:title @(:meta context))
                                                       "description" (:description @(:meta context))
                                                       "datePublished" (:date page)
                                                       "author" {"@type" "Person"
                                                                 "name" "Akshay Nair"
                                                                 "url" "https://ediblemonad.dev"}
                                                       "mainEntityOfPage" {"@type" "WebPage"
                                                                           "@id" "https://example.com"}}))))

