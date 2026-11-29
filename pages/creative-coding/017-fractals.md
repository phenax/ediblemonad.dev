# Fractals <%= (if embedded? (embedded-article-link page "(collection)") "(collection)") %>

<div class="img-table">
  <div><h3>Candle flame</h3><%= (image "/cc/fractals/fractal.p1.webp" "Candle flame p1") %></div>
  <div><h3>Web</h3><%= (image "/cc/fractals/fractal.p8.webp" "Web p8") %></div>
  <div><h3>Scars</h3><%= (image "/cc/fractals/fractal.p4.webp" "Scars p4") %></div>
  <div><h3>Adopted moth</h3><%= (image "/cc/fractals/fractal.p2.webp" "Adopted moth p2") %></div>
<% (when (not embedded?) %>
  <div><h3>Warp</h3><%= (image "/cc/fractals/fractal.p5.webp" "Warp p5") %></div>
  <div><h3>The eye</h3><%= (image "/cc/fractals/fractal.p7.webp" "The eye p7") %></div>
  <div><h3>Ornaments</h3><%= (image "/cc/fractals/fractal.p3.webp" "Ornaments p3") %></div>
  <div><h3>Hourglass</h3><%= (image "/cc/fractals/fractal.p6.webp" "Hourglass p6") %></div>
<% ) %>
</div>

<br />

<%= (external-link "https://git.ediblemonad.dev/art-playground-love/tree/art/fractal" "code") %>
