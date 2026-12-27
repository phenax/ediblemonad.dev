<% (meta {:title "Creative coding" :description "Creating art with code and mathematics"}) %>

Creating art with code and mathematics

<%= (let [footer (fn [{:keys [meta]}]
                    (let [code-link (:code @meta)]
                      (when code-link
                        (elem :div {:class "footer-left"}
                          (external-link code-link "code")))))]
      (show-articles page inline-article-card {:open-text "see more..." :footer footer})) %>

