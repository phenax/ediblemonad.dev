# Entropy <%= (if embedded? (embedded-article-link page "(collection)") "(collection)") %>

<% (when (not embedded?) %>
An exploration of randomness
<% ) %>

<div class="img-table">
  <%= (image "/cc/entropy/entropy.p3.webp" "Mitosis p3") %>
  <%= (image "/cc/entropy/entropy.p5.webp" "Separation p5") %>
  <%= (image "/cc/entropy/entropy.p7.webp" "Bloom p7") %>
  <%= (image "/cc/entropy/entropy.p2.webp" "Stains p2") %>
  <%= (image "/cc/entropy/entropy.p6.webp" "Butterfly p6") %>
  <%= (image "/cc/entropy/entropy.p9.webp" "Echoes p9") %>
<% (when (not embedded?) %>
  <%= (image "/cc/entropy/entropy.p10.webp" "Bubblegum p10") %>
  <%= (image "/cc/entropy/entropy.p4.webp" "Halo p4") %>
  <%= (image "/cc/entropy/entropy.p8.webp" "Friction p8") %>
  <%= (image "/cc/entropy/entropy.p1.webp" "Accretion p1") %>
<% ) %>
</div>

<br />

<%= (external-link "https://git.ediblemonad.dev/art-playground-love/tree/art/entropy" "code") %>

