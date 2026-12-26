{:output-dir "build"
 :pages-dir "pages"
 :static-dir "static"
 :title-suffix "Akshay"
 :headers ["pages/header.html"]
 :footers ["pages/footer.html"]
 :template "pages/template.html"
 :stylesheets ["/style.css"]
 :default-route :home
 :exclude-from-rss [:projects]
 :routes {:home {:output "index.html"}
          :rss {}
          :404 {:output "404.html"}
          :blog {:type :articles}
          :coding4fun {:type :articles}
          :creative-coding {:type :articles :article-slug #"^\d+-(.*)"}
          :creative-coding-music {:type :articles :article-slug #"^\d+-(.*)"}
          :games {:type :articles}
          :hardware {:type :articles}
          :music {:type :articles}
          :projects {:type :articles :article-pages? false}
          :random {:type :articles}
          :tools {:type :articles}}}

#_(comment desmos)
#_(comment whittling)
#_(comment hardware builds)
