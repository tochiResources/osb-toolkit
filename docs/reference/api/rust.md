# Rust osb_client module

The `osb-sdk` crate generates `crates/osb-sdk/src/osb_client.rs`: one `<X>Options`
struct per request and one client per tag.

- Stateless tags (`Core`, `Audio`, `Diagnostics`, `Helpers`, `Image`,
  `ImageGen`, `Media`, `Optimize`, `Scene3d`) are fields on
  `osb_client::Client`.
- The runtime-bound superset `Generator` owns the live runtime directly (it
  can also be created with `Generator::new(width, height)` or
  `Generator::default()`). Its factory methods return the concrete
  `Layer`, `Group`, `Sprite`, `Animation` and `Sample` clients, which share
  the generator's runtime.
- `Audio::fft` works without a runtime; `Generator::audio()` binds the same
  client to the generator's runtime for `get_fft` and `audio_duration`.
- `osb_client::create_storyboard` / `create_storyboard_with` run a callback with
  a live `Generator` and drop it afterwards unless `dispose: false` is set on
  `StoryboardOptions`, including on errors and panics.

```rust
use osb_sdk::osb_client::*;
use osb_sdk::models;

let storyboard = osb_sdk::osb_client::create_storyboard(|sb| {
    let mut layer = sb.get_layer(LayerHandleOptions {
        name: Some("Foreground".to_string()),
        index: None,
        osb_layer: None,
    })?;
    let mut sprite = layer.create_sprite(CreateSpriteOptions {
        path: "sb/dot.png".to_string(),
        origin: models::OsbOrigin::Centre,
        position: None,
        layer: None,
    })?;
    sprite.command(CommandOptions {
        kind: "move".to_string(),
        start_time: 0.0,
        end_time: 1000.0,
        easing: models::Easing::None,
        start: Some(serde_json::json!({ "x": 0.0, "y": 0.0 })),
        end: Some(serde_json::json!({ "x": 100.0, "y": 0.0 })),
        parameter: None,
        start_value: None,
        end_value: None,
        cubic_bezier: None,
    })?;
    drop(sprite);
    drop(layer);
    sb.storyboard()
})?;
```
