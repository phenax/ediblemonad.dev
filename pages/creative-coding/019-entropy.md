# Entropy <%= (if embedded? (embedded-article-link page "(collection)") "(collection)") %>

<% (when (not embedded?) %>
An exploration of randomness
<% ) %>

<div class="img-table">
  <%= (image "/cc/entropy/entropy.p3.webp" "Mitosis p3") %>
  <%= (image "/cc/entropy/entropy.p5.webp" "Separation p5") %>
  <%= (image "/cc/entropy/entropy.p7.webp" "Blossom p7") %>
  <%= (image "/cc/entropy/entropy.p2.webp" "Stains p2") %>
<% (when (not embedded?) %>
  <%= (image "/cc/entropy/entropy.p1.webp" "Accretion p1") %>
  <%= (image "/cc/entropy/entropy.p4.webp" "Halo p4") %>
  <%= (image "/cc/entropy/entropy.p6.webp" "Taste p6") %>
  <%= (image "/cc/entropy/entropy.p8.webp" "Friction p8") %>
<% ) %>
</div>

<br />

<%= (external-link "https://git.ediblemonad.dev/art-playground-love/tree/art/entropy" "code") %>

