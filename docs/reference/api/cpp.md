# C++ osb_client headers

`packages/cpp/osbtk_osb_client.hpp` is the generated umbrella for the
high-level clients. The implementation is code-split under
`packages/cpp/osbtk/osb_client/`: `models.hpp`, `options/<category>.hpp`,
`serializers/`, `base/<category>.hpp`, `clients/{stateless,runtime}/` and
`impl/<section>/<category>/<Tag>.hpp`. It contains the `<X>Options` structs,
static stateless `detail::<X>Base` implementations and the public `<X>`
classes, mirroring the category folder layout of the other SDKs. The
hand-written legacy SDK is likewise split under `packages/cpp/osbtk/sdk/` and
included by `osbtk_sdk.hpp`.

- Constructing `osbtk::osb_client::Client client(library)` configures the shared
  stateless native bridge. Stateless classes are abstract and resolve the
  generated API against that bridge; call their static operations directly, for
  example `osbtk::osb_client::Text::layout(options)`. They have no disposal.
- `osbtk::osb_client::Generator` is the only runtime client that can be
  initialized explicitly with `GeneratorOptions` (inheriting
  `GeneratorContextOptions` and adding an optional configuration library).
  Remember to dispose it after use to release its native runtime. Its
  `get_layer`/`get_sprite` factories return concrete `Layer`/`Sprite` clients,
  and `create_audio()` returns an `Audio` client bound to the same runtime
  bridge. Other runtime clients cannot be initialized explicitly; obtain them
  from factory methods. `EffectGenerator` is the abstract effect-script
  subclass with an overridable `generate()`.
- Complex request options are typed structs (`ImageOptions`, `Shape`,
  `RgbaColor`, `ExtractFramesOptions`, ...). Only the contract's free-form
  values stay JSON strings (command `start_json`/`end_json`, helper
  `input_json` and the `Scene3d.generate` scene `input_json`).
- Optional fields are `std::optional` where the contract makes them optional.
- `osbtk::osb_client::create_storyboard` runs a callback with a live
  `Generator&` and destroys it afterwards unless `dispose: false` is set on
  `StoryboardOptions` (which inherits `GeneratorContextOptions`), including
  when the callback throws. It also accepts the resolution positionally as
  `create_storyboard(library, width, height, callback)`.
- Generated operations provide positional overloads for their required fields
  (and the remaining positional arities) before the `<X>Options` overload;
  existing aggregate initialization with `{...}` continues to work for options
  and model structs.

```cpp
osbtk::Library library(path);
osbtk::osb_client::Client client(library);
osbtk::osb_client::create_storyboard(library, [](osbtk::osb_client::Generator& sb) {
    osbtk::osb_client::Layer layer = sb.get_layer("Foreground");
    osbtk::osb_client::Sprite sprite =
        layer.create_sprite({"sb/dot.png", osbtk::sdk::OsbOrigin::Centre});
    sprite.command(
        {"move", 0.0, 1000.0, "None", R"({"x":0,"y":0})", R"({"x":100,"y":0})", ""});
});
```
