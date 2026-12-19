# Systems <%= (if embedded? (embedded-article-link page "(collection)") "(collection)") %>

<div class="img-table">
  <div><h3>Geomorphology</h3><%= (image "/cc/walker/walker.p4.webp" "Geomorphology p4") %></div>
  <div><h3>Phytology</h3><%= (image "/cc/walker/walker.p1.webp" "Phytology p1") %></div>
  <div><h3>Papyrology</h3><%= (image "/cc/walker/walker.p10.webp" "Papyrology p10") %></div>
  <div><h3>Urbanism</h3><%= (image "/cc/walker/walker.p3.webp" "Urbanism p3") %></div>
<% (when (not embedded?) %>
  <div><h3>Engineering</h3><%= (image "/cc/walker/walker.p6.webp" "Engineering p6") %></div>
  <div><h3>Hematology</h3><%= (image "/cc/walker/walker.p5.webp" "Hematology p5") %></div>
  <div><h3>Epidemiology</h3><%= (image "/cc/walker/walker.p8.webp" "Epidemiology p8") %></div>
  <div><h3>Manufacturing</h3><%= (image "/cc/walker/walker.p2.webp" "Manufacturing p2") %></div>
  <div><h3>Electronics</h3><%= (image "/cc/walker/walker.p11.webp" "Electronics p11") %></div>
  <div><h3>Theology</h3><%= (image "/cc/walker/walker.p7.webp" "Theology p7") %></div>
<% ) %>
</div>

<br />

<%= (external-link "https://git.ediblemonad.dev/art-playground-love/tree/art/walker" "code") %>

