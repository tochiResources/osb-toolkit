---
title: Models · W
outline: [2]
---

# Models · W

## World {#World}

A world container: the single root space hosting scenes, cameras and
timelines. It inherits node transform fields so it can transform the elements
in the world; those fields never transform world space or the world's bounds.

| Name                                                                                                  | Type                                                                         | Required | Description                                                                               |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `cameras` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cameras` (C#, Go)                     | [SceneCameraValue](/reference/sdk/models/s#SceneCameraValue)[]               |          | Cameras hosted by the world.                                                              |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                   | [Node3d](/reference/sdk/models/n#Node3d)[]                                   |          | Top-level nodes hosted by the world; they inherit the world node transform.               |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root tint keyframes applied to elements in the world.                               |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                                           |          | The world's end time in milliseconds.                                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string` \| `null`                                                           |          | A label for debugging.                                                                    |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root opacity keyframes applied to elements in the world.                            |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)             | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world. |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root pivot keyframes applied to elements in the world.                              |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root position keyframes applied to elements in the world.                           |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root Euler rotation keyframes in radians applied to elements in the world.          |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root X-axis rotation keyframes applied to elements in the world.                    |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Y-axis rotation keyframes applied to elements in the world.                    |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Z-axis rotation keyframes applied to elements in the world.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root scale keyframes applied to elements in the world.                              |
| `scenes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scenes` (C#, Go)                       | [Scene](/reference/sdk/models/s#Scene)[]                                     |          | Scenes hosted by the world.                                                               |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)                         | [WorldSpace](/reference/sdk/models/w#WorldSpace) \| `null`                   |          | The world space configuration.                                                            |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number` \| `null`                                                           |          | The world's start time in milliseconds.                                                   |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                   | [TransformTimeline3d](/reference/sdk/models/t#TransformTimeline3d) \| `null` |          | The world node's per-field transform timeline applied to elements in the world.           |
| `timelines` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timelines` (C#, Go)                 | [TimelineContext](/reference/sdk/models/t#TimelineContext)[]                 |          | Timelines hosted by the world.                                                            |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)          | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root depth-offset keyframes applied to elements in the world.                       |

## WorldAddCameraRequest {#WorldAddCameraRequest}

Wire request for `World.addCamera` with its payload fields.

| Name                                                                            | Type                                                         | Required | Description          |
| ------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | -------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [SceneCameraValue](/reference/sdk/models/s#SceneCameraValue) | yes      | The camera to add.   |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go)   | [World](/reference/sdk/models/w#World)                       | yes      | The world to update. |

## WorldAddSceneRequest {#WorldAddSceneRequest}

Wire request for `World.addScene` with its payload fields.

| Name                                                                          | Type                                   | Required | Description          |
| ----------------------------------------------------------------------------- | -------------------------------------- | -------- | -------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene](/reference/sdk/models/s#Scene) | yes      | The scene to add.    |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to update. |

## WorldAddTimelineRequest {#WorldAddTimelineRequest}

Wire request for `World.addTimeline` with its payload fields.

| Name                                                                                | Type                                                       | Required | Description          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------- |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to add. |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go)       | [World](/reference/sdk/models/w#World)                     | yes      | The world to update. |

## WorldCreateRequest {#WorldCreateRequest}

Wire request for `World.create` / `Generator.createWorld` with its payload fields.

| Name                                                                                                  | Type                                                                         | Required | Description                                                                               |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                   | [Node3d](/reference/sdk/models/n#Node3d)[]                                   |          | Top-level nodes hosted by the world; they inherit the world node transform.               |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root tint keyframes applied to elements in the world.                               |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string` \| `null`                                                           |          | An optional label for the world.                                                          |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root opacity keyframes applied to elements in the world.                            |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)             | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | World-root quaternion rotation keyframes `[x, y, z, w]` applied to elements in the world. |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root pivot keyframes applied to elements in the world.                              |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root position keyframes applied to elements in the world.                           |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root Euler rotation keyframes in radians applied to elements in the world.          |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root X-axis rotation keyframes applied to elements in the world.                    |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Y-axis rotation keyframes applied to elements in the world.                    |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root Z-axis rotation keyframes applied to elements in the world.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World-root scale keyframes applied to elements in the world.                              |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)                         | [WorldSpace](/reference/sdk/models/w#WorldSpace) \| `null`                   |          | The world space configuration.                                                            |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                   | [TransformTimeline3d](/reference/sdk/models/t#TransformTimeline3d) \| `null` |          | The world node's per-field transform timeline applied to elements in the world.           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)          | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | World-root depth-offset keyframes applied to elements in the world.                       |

## WorldDofResult {#WorldDofResult}

A depth-of-field sample at a camera distance.

| Name                                                                                         | Type     | Required | Description                        |
| -------------------------------------------------------------------------------------------- | -------- | -------- | ---------------------------------- |
| `blurPx` (TypeScript, WebAssembly, Java, Python) · `BlurPx` (C#, Go) · `blur_px` (Rust, C++) | `number` | yes      | Approximate blur radius in pixels. |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)            | `number` | yes      | Opacity multiplier in `0..=1`.     |

## WorldGenerateRequest {#WorldGenerateRequest}

Wire request for `World.generate` with its payload fields.

| Name                                                                              | Type                                               | Required | Description        |
| --------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------ |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [BakeOptions](/reference/sdk/models/b#BakeOptions) |          | The bake options.  |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go)     | [World](/reference/sdk/models/w#World)             | yes      | The world to bake. |

## WorldRequest {#WorldRequest}

A world inspection request.

| Name                                                                          | Type                                   | Required | Description           |
| ----------------------------------------------------------------------------- | -------------------------------------- | -------- | --------------------- |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect. |

## WorldSpace {#WorldSpace}

Configuration for the world's initial space.

| Name                                                                                | Type                                                 | Required | Description                                                                                                                                        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `identity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Identity` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) \| `null` |          | The world space identity matrix.                                                                                                                   |
| `matrix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Matrix` (C#, Go)     | [Matrix4](/reference/sdk/models/m#Matrix4) \| `null` |          | The world space scene-to-world transform matrix.                                                                                                   |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)       | `number` \| `null`                                   |          | The uniform world/scene scale factor (default `20`; clamped to `10..=50`).                                                                         |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)         | [Vector3](/reference/sdk/models/v#Vector3) \| `null` |          | An explicit world extent `[x, y, z]`; overrides `scale` when present and has no upper bound (the derived default scale is the only clamped value). |

## WorldSpaceResult {#WorldSpaceResult}

The resolved world space.

| Name                                                                                | Type                                       | Required | Description                                      |
| ----------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------------ |
| `identity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Identity` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The world space identity matrix.                 |
| `matrix` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Matrix` (C#, Go)     | [Matrix4](/reference/sdk/models/m#Matrix4) | yes      | The world space scene-to-world transform matrix. |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)       | `number`                                   | yes      | The uniform world/scene scale factor.            |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)         | [Vector3](/reference/sdk/models/v#Vector3) | yes      | The world extent `[x, y, z]` in world units.     |

## WorldTimeRequest {#WorldTimeRequest}

A world active-selection query at a time.

| Name                                                                          | Type                                   | Required | Description                                             |
| ----------------------------------------------------------------------------- | -------------------------------------- | -------- | ------------------------------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` \| `null`                     |          | The query time in milliseconds (any time when omitted). |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect.                                   |
