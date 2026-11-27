# Circles <%= (if embedded? (embedded-article-link page "(collection)") "(collection)") %>

<div class="img-table">
  <div><h3>Overlaps</h3><%= (image "/cc/circles/circles.p3.webp" "Circles 3") %></div>
  <div><h3>Sprout</h3><%= (image "/cc/circles/circles.p2.webp" "Circles 2") %></div>
  <div><h3>Reflections</h3><%= (image "/cc/circles/circles.p6.webp" "Circles 6") %></div>
  <div><h3>Bauhaus</h3><%= (image "/cc/circles/circles.p5.webp" "Circles 5") %></div>
<% (when (not embedded?) %>
  <div><h3>Crescent</h3><%= (image "/cc/circles/circles.p1.webp" "Circles 1") %></div>
  <div><h3>Recursion</h3><%= (image "/cc/circles/circles.p4.webp" "Circles 4") %></div>
<% ) %>
</div>

<%= (external-link "https://git.ediblemonad.dev/art-playground-love/tree/art/circles" "code") %>

