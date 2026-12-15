# C++ osb_client header

`bindings/cpp/osbtk_osb_client.hpp` is generated from the contract alongside
`osbtk_sdk.hpp`. It contains the `<X>Options` structs, abstract `detail::<X>Base`
clients and the public concrete `<X>` superset clients.

- Stateless clients (`Core`, `Audio`, `Diagnostics`, `Optimize`, `Image`,
  `ImageGen`, `Media`, `Scene3d`, `Helpers`) are members of
  `osbtk::osb_client::Client`.
- `osbtk::osb_client::Generator` owns a live runtime bridge and exposes the
  generator operations directly. `get_layer`/`get_sprite` return concrete
  `Layer`/`Sprite` clients, and its factory-created `Layer`, `Group`,
  `Sprite`, `Animation` and `Sample` clients share its runtime bridge.
- Complex request options are typed structs (`ImageOptions`, `Shape`,
  `RgbaColor`, `ExtractFramesOptions`, ...). Only the contract's free-form
  values stay JSON strings (command `start_json`/`end_json`, helper
  `input_json` and the `Scene3d.generate` scene `input_json`).
- Optional fields are `std::optional` where the contract makes them optional.
- `osbtk::osb_client::create_storyboard` runs a callback with a live
  `Generator&` and destroys it afterwards unless `dispose: false` is set on the
  options, including when the callback throws.

```cpp
osbtk::Library library(path);
osbtk::osb_client::create_storyboard(library, [](osbtk::osb_client::Generator& sb) {
    osbtk::osb_client::Layer layer = sb.get_layer("Foreground");
    osbtk::osb_client::Sprite sprite =
        layer.create_sprite({"sb/dot.png", osbtk::sdk::OsbOrigin::Centre});
    sprite.command(
        {"move", 0.0, 1000.0, "None", R"({"x":0,"y":0})", R"({"x":100,"y":0})", ""});
});
```
