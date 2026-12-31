# Circles <%= (if embedded? (embedded-article-link page "(collection)") "(collection)") %>

<div class="img-table">
  <div><h3>Origins</h3><%= (image "/cc/circles/collage.p1.webp" "Origins p1") %></div>
  <div><h3>Sprout</h3><%= (image "/cc/circles/circles.p2.webp" "Sprout p2") %></div>
  <div><h3>Reflections</h3><%= (image "/cc/circles/circles.p6.webp" "Reflections p6") %></div>
  <div><h3>Overlaps</h3><%= (image "/cc/circles/circles.p3.webp" "Overlaps p3") %></div>
  <div><h3>Crescent</h3><%= (image "/cc/circles/circles.p1.webp" "Crescent p1") %></div>
  <div><h3>Bauhaus</h3><%= (image "/cc/circles/circles.p5.webp" "Bauhaus p5") %></div>
<% (when (not embedded?) %>
  <div><h3>Bubbles 1</h3><%= (image "/cc/circles/circles.p8.webp" "Bubbles 1 p8") %></div>
  <div><h3>Flowers</h3><%= (image "/cc/circles/circles.p7.webp" "Flowers p7") %></div>
  <div><h3>Recursion</h3><%= (image "/cc/circles/circles.p4.webp" "Recursion p4") %></div>
  <div><h3>Bubbles 2</h3><%= (image "/cc/circles/circles.p9.webp" "Bubbles 2 p9") %></div>
<% ) %>
</div>

<% (meta {:code "https://git.ediblemonad.dev/art-playground-love/tree/art/circles"}) %>

