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

- [Animation](./runtime/Animation.md)
- [Audio](./runtime/Audio.md)
- [Beatmap](./runtime/Beatmap.md)
- [Camera2d](./runtime/Camera2d.md)
- [Camera3d](./runtime/Camera3d.md)
- [ControlPoint](./runtime/ControlPoint.md)
- [Group](./runtime/Group.md)
- [Helpers](./runtime/Helpers.md)
- [Layer](./runtime/Layer.md)
- [Line2d](./runtime/Line2d.md)
- [Line3d](./runtime/Line3d.md)
- [Mesh2d](./runtime/Mesh2d.md)
- [Mesh3d](./runtime/Mesh3d.md)
- [Node2d](./runtime/Node2d.md)
- [Node3d](./runtime/Node3d.md)
- [Object2d](./runtime/Object2d.md)
- [Object3d](./runtime/Object3d.md)
- [OsbGenerator](./runtime/OsbGenerator.md)
- [Sample](./runtime/Sample.md)
- [Scene2d](./runtime/Scene2d.md)
- [Scene3d](./runtime/Scene3d.md)
- [Sprite](./runtime/Sprite.md)
- [TimelineContext](./runtime/TimelineContext.md)
- [Triangle2d](./runtime/Triangle2d.md)
- [Triangle3d](./runtime/Triangle3d.md)
- [World](./runtime/World.md)

## Core

- [Color](./core/Color.md)
- [Command](./core/Command.md)
- [Core](./core/Core.md)
- [Curve](./core/Curve.md)
- [Easing](./core/Easing.md)
- [Keyframe](./core/Keyframe.md)
- [Origin](./core/Origin.md)
- [Parsing](./core/Parsing.md)
- [Timeline](./core/Timeline.md)

## Libraries

- [Diagnostics](./libraries/Diagnostics.md)
- [Image](./libraries/Image.md)
- [ImageGen](./libraries/ImageGen.md)
- [Loop](./libraries/Loop.md)
- [Media](./libraries/Media.md)
- [Optimize](./libraries/Optimize.md)
- [Orientation](./libraries/Orientation.md)
- [Procedural](./libraries/Procedural.md)
- [Subdivision](./libraries/Subdivision.md)
- [Text](./libraries/Text.md)

## osbClient mapping

Every `*Request` model maps to a `<X>Options` type in the osbClient SDKs,
and wrapper results are unwrapped into ordinary values. The
[models index](./models/index.md#osbclient-options) lists both mappings.

## Other osbClient surfaces

- [Rust osb_client module](./rust.md)
- [C++ osb_client header](./cpp.md)

## Models

The shared request/response models are documented in the
[models index](./models/index.md).
