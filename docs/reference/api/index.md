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
- [Animation2d](./runtime/Animation2d.md)
- [Animation3d](./runtime/Animation3d.md)
- [Audio](./runtime/Audio.md)
- [Beatmap](./runtime/Beatmap.md)
- [Camera2d](./runtime/Camera2d.md)
- [Camera3d](./runtime/Camera3d.md)
- [ControlPoint](./runtime/ControlPoint.md)
- [Generator](./runtime/Generator.md)
- [Group](./runtime/Group.md)
- [Layer](./runtime/Layer.md)
- [Line2d](./runtime/Line2d.md)
- [Line3d](./runtime/Line3d.md)
- [Mesh2d](./runtime/Mesh2d.md)
- [Mesh3d](./runtime/Mesh3d.md)
- [Node2d](./runtime/Node2d.md)
- [Node3d](./runtime/Node3d.md)
- [Object2d](./runtime/Object2d.md)
- [Object3d](./runtime/Object3d.md)
- [Sample](./runtime/Sample.md)
- [Scene2d](./runtime/Scene2d.md)
- [Scene3d](./runtime/Scene3d.md)
- [Sprite](./runtime/Sprite.md)
- [Sprite2d](./runtime/Sprite2d.md)
- [Sprite3d](./runtime/Sprite3d.md)
- [Triangle2d](./runtime/Triangle2d.md)
- [Triangle3d](./runtime/Triangle3d.md)
- [World](./runtime/World.md)

## Core

- [Color](./core/Color.md)
- [Command](./core/Command.md)
- [Curve](./core/Curve.md)
- [Easing](./core/Easing.md)
- [Engine](./core/Engine.md)
- [Keyframe](./core/Keyframe.md)
- [Math](./core/Math.md)
- [Origin](./core/Origin.md)
- [OsuPlayfield](./core/OsuPlayfield.md)
- [Parsing](./core/Parsing.md)
- [StoryboardField](./core/StoryboardField.md)
- [Timeline](./core/Timeline.md)

## Libraries

- [Diagnostics](./libraries/Diagnostics.md)
- [Helpers](./libraries/Helpers.md)
- [IO](./libraries/IO.md)
- [Image](./libraries/Image.md)
- [ImageGen](./libraries/ImageGen.md)
- [Loop](./libraries/Loop.md)
- [Media](./libraries/Media.md)
- [Optimize](./libraries/Optimize.md)
- [Orientation](./libraries/Orientation.md)
- [Procedural](./libraries/Procedural.md)
- [Subdivision](./libraries/Subdivision.md)
- [Text](./libraries/Text.md)
- [TimelineContext](./libraries/TimelineContext.md)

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
