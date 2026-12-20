# Flow <%= (if embedded? (embedded-article-link page "(collection)") "(collection)") %>

<div class="img-table">
  <%= (image "/cc/flow/flow.p3.webp" "Turbulence") %>
  <%= (image "/cc/flow/flow.FlowProgram.eye.png" "Evolution") %>
  <%= (image "/cc/flow/flow.p7.webp" "Spiral") %>
  <%= (image "/cc/flow/flow.p9.webp" "Echoes") %>
  <%= (image "/cc/flow/flow.p5.webp" "Prominence") %>
  <%= (image "/cc/flow/flow.flora.webp" "Flōra") %>
<% (when (not embedded?) %>
  <%= (image "/cc/flow/flow.p8.webp" "Windblown") %>
  <%= (image "/cc/flow/flow.p6.webp" "Spill") %>
  <%= (image "/cc/flow/flow.p4.webp" "Journey") %>
  <%= (image "/cc/flow/flow.FlowProgram.flames.png" "Flames") %>
  <%= (image "/cc/flow/flow.FlowProgram.gentle.png" "Rings") %>
  <%= (image "/cc/flow/flow.FlowProgram.flow.png" "Fibers") %>
<% ) %>
</div>

<% (when (not embedded?) %>
  <div class="img-table">
    <%= (video "/cc/flow/flow.flora.mp4") %>
  </div>
<% ) %>

<br />

<%= (external-link "https://git.ediblemonad.dev/art-playground-love/tree/art/flow" "code") %>

