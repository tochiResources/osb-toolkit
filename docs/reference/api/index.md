# SDK reference

The typed SDK surface, generated from the native bridge contract. Tags
without the `x-osbtk-runtime` marker are stateless static clients that
cannot be instantiated. Only `Generator` is an explicitly initialized
runtime client; remember to dispose or close it after use. Other runtime
clients are abstract and returned by factory methods.

Every options-based operation takes the required fields positionally
(ordered by ascending arity), then the `<X>Options` form. TypeScript, C#,
Java, Python and C++ emit real overloads and positional constructors for
required fields; Rust provides `Options::new(...)`/`From` conversions and
Go provides `New<X>Options(...)` constructors plus scoped helper variants
because those languages do not overload. Single-field results are
unwrapped: `OkResult` is
`void`, `BoolResult` a boolean, scalar wrappers a number, and so on.

Worlds own world space, hosted cameras and their clip defaults; resolved
world space always covers every hosted camera clip range. Scenes contain
nodes and timelines only, never cameras or clip settings. The world root
also inherits node transform fields that transform elements in the world
without transforming world space itself.

## Runtime

- [Animation](./runtime/Animation.md)
- [Audio](./runtime/Audio.md)
- [Generator](./runtime/Generator.md)
- [Group](./runtime/Group.md)
- [Layer](./runtime/Layer.md)
- [Sample](./runtime/Sample.md)
- [Sprite](./runtime/Sprite.md)

## Core

- [Color](./core/Color.md)
- [Command](./core/Command.md)
- [Core](./core/Core.md)
- [Curve](./core/Curve.md)
- [Easing](./core/Easing.md)
- [Keyframe](./core/Keyframe.md)
- [Math](./core/Math.md)
- [Origin](./core/Origin.md)
- [OsuPlayfield](./core/OsuPlayfield.md)
- [Parsing](./core/Parsing.md)
- [StoryboardField](./core/StoryboardField.md)
- [Timeline](./core/Timeline.md)

## Libraries

- [Beatmap](./libraries/Beatmap.md)
- [Camera2d](./libraries/Camera2d.md)
- [Camera3d](./libraries/Camera3d.md)
- [ControlPoint](./libraries/ControlPoint.md)
- [Diagnostics](./libraries/Diagnostics.md)
- [Helpers](./libraries/Helpers.md)
- [IO](./libraries/IO.md)
- [Image](./libraries/Image.md)
- [ImageGen](./libraries/ImageGen.md)
- [Line2d](./libraries/Line2d.md)
- [Line3d](./libraries/Line3d.md)
- [Loop](./libraries/Loop.md)
- [Media](./libraries/Media.md)
- [Mesh2d](./libraries/Mesh2d.md)
- [Mesh3d](./libraries/Mesh3d.md)
- [Node2d](./libraries/Node2d.md)
- [Node3d](./libraries/Node3d.md)
- [Object2d](./libraries/Object2d.md)
- [Object3d](./libraries/Object3d.md)
- [Optimize](./libraries/Optimize.md)
- [Orientation](./libraries/Orientation.md)
- [Procedural](./libraries/Procedural.md)
- [Scene2d](./libraries/Scene2d.md)
- [Scene3d](./libraries/Scene3d.md)
- [Subdivision](./libraries/Subdivision.md)
- [Text](./libraries/Text.md)
- [TimelineContext](./libraries/TimelineContext.md)
- [Triangle2d](./libraries/Triangle2d.md)
- [Triangle3d](./libraries/Triangle3d.md)
- [World](./libraries/World.md)

## osbClient mapping

Request models map to a `<X>Options` type in the osbClient SDKs, except for
generator lookup requests (which take index/name directly) and handle-bound requests;
wrapper results are unwrapped into ordinary values. The
[models index](./models/index.md#osbclient-options) lists both mappings.

## Other osbClient surfaces

- [Rust osb_client module](./rust.md)
- [C++ osb_client header](./cpp.md)

## Models

The shared request/response models are documented in the
[models index](./models/index.md).
