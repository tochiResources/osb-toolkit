# Rust osb_client module

The `osb-sdk` crate generates `crates/osb-sdk/src/osb_client.rs`: one `<X>Options`
struct per request and one client per tag.

- Stateless tags are static unit structs whose operations are associated
  functions (for example `Core::version()`). They have no instance state, no
  constructor and no `Disposable` implementation, and resolve the generated API
  against the shared stateless native bridge.
- Only the runtime-bound superset `Generator` can be initialized explicitly
  (with `Generator::new(options: impl Into<GeneratorOptions>)` — accepting
  `GeneratorOptions`, a width, a `(width, height)` tuple or the default — or
  `Generator::default()`). `GeneratorOptions` contains the shared
  `GeneratorContextOptions` (including `width`/`height`) plus an optional
  configuration value. Remember to dispose or drop it after use to release its
  runtime. Its factory methods return the concrete `Layer`, `Group`, `Sprite`,
  `Animation` and `Sample` clients, and its `create_audio()` factory returns an
  `Audio` client sharing the same runtime. Other runtime clients cannot be
  constructed explicitly.
- `osb_client::create_storyboard` / `create_storyboard_with` run a callback with
  a live `Generator` and drop it afterwards unless `dispose: false` is set on
  `StoryboardOptions` (which composes `context: GeneratorContextOptions` with
  `dispose`), including on errors and panics. `create_storyboard_with` accepts
  anything convertible into `StoryboardOptions`, including a width or a
  `(width, height)` tuple.
- Every `<X>Options` struct provides `new(required fields)` plus `From`
  conversions for its required-field tuple (and `From<T>` for single-field
  options), so generated operations accept options or their required values
  positionally through `impl Into<XOptions>`.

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
