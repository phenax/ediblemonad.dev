# Kaleidoblot <%= (if embedded? (embedded-article-link page "(collection)") "(collection)") %>

<div class="img-table">
  <%= (video "/cc/kaleidos/kaleidoscope.p3.mp4") %>
  <%= (video "/cc/kaleidos/kaleidoscope.p2.mp4") %>
  <%= (video "/cc/kaleidos/kaleidoscope.p6.mp4") %>
<% (when (not embedded?) %>
  <%= (video "/cc/kaleidos/kaleidoscope.p1.mp4") %>
  <%= (video "/cc/kaleidos/kaleidoscope.p4.mp4") %>
  <%= (video "/cc/kaleidos/kaleidoscope.p5.mp4") %>
<% ) %>
</div>

<%= (external-link "https://git.ediblemonad.dev/art-playground-love/tree/art/kaleidoscope" "code") %>
