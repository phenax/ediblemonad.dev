# Flow <%= (if embedded? (embedded-article-link page "(collection)") "(collection)") %>

<div class="img-table">
  <div><h4>Whirlpool</h4><%= (image "/cc/flow/flow.p3.webp" "Whirlpool") %></div>
  <div><h4>Evolution</h4><%= (image "/cc/flow/flow.FlowProgram.eye.png" "Evolution") %></div>
  <div><h4>Spill</h4><%= (image "/cc/flow/flow.p6.webp" "Spill") %></div>
  <div><h4>Spiral</h4><%= (image "/cc/flow/flow.p7.webp" "Spiral") %></div>
  <div><h4>Flora</h4><%= (image "/cc/flow/flow.flora.webp" "Flora") %></div>
  <div><h4>Prominence</h4><%= (image "/cc/flow/flow.p5.webp" "Prominence") %></div>
<% (when (not embedded?) %>
  <div><h4>Journey</h4><%= (image "/cc/flow/flow.p4.webp" "Journey") %></div>
  <div><h4>Flames</h4><%= (image "/cc/flow/flow.FlowProgram.flames.png" "Flames") %></div>
  <div><h4>Breeze</h4><%= (image "/cc/flow/flow.FlowProgram.gentle.png" "Breeze") %></div>
  <div><h4>Doorway</h4><%= (image "/cc/flow/flow.FlowProgram.hollow.png" "Doorway") %></div>
  <div><h4>Fibers</h4><%= (image "/cc/flow/flow.FlowProgram.flow.png" "Fibers") %></div>
  <div><h4>Stuck in beetween</h4><%= (image "/cc/flow/flow.FlowProgram.stuckinbetween.png" "Stuck in between") %></div>
<% ) %>
</div>

<% (when (not embedded?) %>
  <div class="img-table">
    <%= (video "/cc/flow/flow.flora.mp4") %>
  </div>
<% ) %>

<br />

<%= (external-link "https://git.ediblemonad.dev/art-playground-love/tree/art/flow" "code") %>

