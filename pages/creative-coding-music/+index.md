<% (meta {:title "Creative coding music" :description "Creating music with code"}) %>

Experimenting with creating music using code

<%= (let [footer (fn [{:keys [meta]}]
                    (let [code-link (:code @meta)]
                      (when code-link
                        (elem :div {:class "footer-left"}
                          (external-link code-link "code")))))]
      (show-articles page inline-article-card {:footer footer})) %>

