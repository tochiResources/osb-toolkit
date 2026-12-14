# SDK reference

The typed SDK surface, generated from the native bridge contract. The
non-runtime `Core` classes have no handles or storyboard state; the
runtime classes are bound to a live runtime; the libraries are the
stateless media/image/etc. helpers.

Every options-based method takes the individual values positionally
(ordered by ascending arity), then the `<X>Options` form. TypeScript, C#,
Java and Python emit real overloads; Go has no overloading and uses the
options form only. Single-field results are unwrapped: `OkResult` is
`void`, `BoolResult` a boolean, scalar wrappers a number, and so on.

## Runtime

- [Audio](./runtime/Audio.md)
- [Generator](./runtime/Generator.md)
- [Helpers](./runtime/Helpers.md)
- [Layer](./runtime/Layer.md)
- [Scene2d](./runtime/Scene2d.md)
- [Scene3d](./runtime/Scene3d.md)
- [Sprite](./runtime/Sprite.md)

## Core

- [Core](./core/Core.md)
- [Curve](./core/Curve.md)
- [Parsing](./core/Parsing.md)

## Libraries

- [Diagnostics](./libraries/Diagnostics.md)
- [Image](./libraries/Image.md)
- [ImageGen](./libraries/ImageGen.md)
- [Media](./libraries/Media.md)
- [Optimize](./libraries/Optimize.md)

## Clean mapping

Every `*Request` model maps to a `<X>Options` type in the clean SDKs,
and wrapper results are unwrapped into ordinary values. The
[models index](./models/index.md#clean-options) lists both mappings.

## Other clean surfaces

- [Rust clean module](./rust.md)
- [C++ clean header](./cpp.md)

## Models

The shared request/response models are documented in the
[models index](./models/index.md).
