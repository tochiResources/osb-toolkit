---
title: Models · C
outline: [2]
---

# Models · C

## Camera2d {#Camera2d}

A 2D camera node: pan, zoom, roll and anchor channels plus node-level
animation, opacity, tint, timeline and children. Cameras extend nodes so
they can be animated and composed like any other scene node.

| Name                                                                                | Type                                                                         | Required | Description                                                                                                                           |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)     | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                     |          | Camera anchor.                                                                                                                        |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d)[]                                   |          | Child nodes attached to the camera node.                                                                                              |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)       | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                     |          | Camera tint channel.                                                                                                                  |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)       | `integer` \| `null`                                                          |          | The camera's selection index. The active camera is the active camera with the largest index (the list position is used when omitted). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)         | `string` \| `null`                                                           |          | A label for debugging.                                                                                                                |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                     |          | Camera opacity channel (node opacities compose with camera children).                                                                 |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                     |          | Camera translation.                                                                                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                     |          | Camera roll in radians.                                                                                                               |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TransformTimeline2d](/reference/sdk/models/t#TransformTimeline2d) \| `null` |          | The camera node's per-field transform timeline.                                                                                       |
| `zoom` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Zoom` (C#, Go)         | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                     |          | Camera zoom.                                                                                                                          |

## Camera2dConfigureRequest {#Camera2dConfigureRequest}

Set a 2D camera's static configuration.

A [Node2dConfigureRequest](/reference/sdk/models/n#Node2dConfigureRequest).

## Camera2dDistanceRequest {#Camera2dDistanceRequest}

A 2D camera distance query for DOF/LOD sampling.

| Name                                                                                | Type                                         | Required | Description                  |
| ----------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ---------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)     | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to query.      |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                                     | yes      | The distance in world units. |

## Camera2dInfo {#Camera2dInfo}

Identity information for a 2D camera.

A `object`.

## Camera2dRequest {#Camera2dRequest}

A camera value request.

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to inspect. |

## Camera2dState {#Camera2dState}

Sampled state of a 2D camera.

A `object`.

## Camera2dStateRequest {#Camera2dStateRequest}

A request to sample a 2D camera.

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The camera to sample.            |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

## Camera2dTimeRequest {#Camera2dTimeRequest}

A 2D camera time request.

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

## Camera3d {#Camera3d}

A keyframed 3D camera node (perspective or orthographic). Cameras extend
nodes so they can carry a transform timeline, opacities and child nodes.

| Name                                                                                                              | Type                                                                         | Required | Description                                                                                                                           |
| ----------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                               | [Node3d](/reference/sdk/models/n#Node3d)[]                                   |          | Child nodes attached to the camera node.                                                                                              |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                     | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | Node-local colour keyframes.                                                                                                          |
| `dofFocus` (TypeScript, WebAssembly, Java, Python) · `DofFocus` (C#, Go) · `dof_focus` (Rust, C++)                | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Depth-of-field focus keyframes.                                                                                                       |
| `dofMaxBlur` (TypeScript, WebAssembly, Java, Python) · `DofMaxBlur` (C#, Go) · `dof_max_blur` (Rust, C++)         | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Depth-of-field max-blur keyframes.                                                                                                    |
| `dofRange` (TypeScript, WebAssembly, Java, Python) · `DofRange` (C#, Go) · `dof_range` (Rust, C++)                | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Depth-of-field range keyframes.                                                                                                       |
| `farClip` (TypeScript, WebAssembly, Java, Python) · `FarClip` (C#, Go) · `far_clip` (Rust, C++)                   | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Far-clip keyframes.                                                                                                                   |
| `farFade` (TypeScript, WebAssembly, Java, Python) · `FarFade` (C#, Go) · `far_fade` (Rust, C++)                   | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Far-fade keyframes.                                                                                                                   |
| `horizontalFov` (TypeScript, WebAssembly, Java, Python) · `HorizontalFov` (C#, Go) · `horizontal_fov` (Rust, C++) | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Horizontal FOV keyframes (degrees).                                                                                                   |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                     | `integer` \| `null`                                                          |          | The camera's selection index. The active camera is the active camera with the largest index (the list position is used when omitted). |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                                       | [Camera3dKind](/reference/sdk/models/c#Camera3dKind) \| `null`               |          | The projection kind (default perspective).                                                                                            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                       | `string` \| `null`                                                           |          | A label for debugging.                                                                                                                |
| `nearClip` (TypeScript, WebAssembly, Java, Python) · `NearClip` (C#, Go) · `near_clip` (Rust, C++)                | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Near-clip keyframes.                                                                                                                  |
| `nearFade` (TypeScript, WebAssembly, Java, Python) · `NearFade` (C#, Go) · `near_fade` (Rust, C++)                | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Near-fade keyframes.                                                                                                                  |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                 | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Node-local opacity keyframes.                                                                                                         |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                               | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | Camera position keyframes.                                                                                                            |
| `resolution` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Resolution` (C#, Go)                           | `number`[] \| `null`                                                         |          | The output resolution `[width, height]`.                                                                                              |
| `roll` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Roll` (C#, Go)                                       | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Camera roll keyframes (radians).                                                                                                      |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                     | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | Node-local scale keyframes (applied to the camera node transform).                                                                    |
| `target` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Target` (C#, Go)                                   | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | Camera target keyframes.                                                                                                              |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                               | [TransformTimeline3d](/reference/sdk/models/t#TransformTimeline3d) \| `null` |          | The camera node's per-field transform timeline.                                                                                       |
| `up` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Up` (C#, Go)                                           | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | Camera up-vector keyframes.                                                                                                           |
| `verticalFov` (TypeScript, WebAssembly, Java, Python) · `VerticalFov` (C#, Go) · `vertical_fov` (Rust, C++)       | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Vertical FOV keyframes (degrees).                                                                                                     |
| `viewHeight` (TypeScript, WebAssembly, Java, Python) · `ViewHeight` (C#, Go) · `view_height` (Rust, C++)          | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Orthographic view-height keyframes in world units.                                                                                    |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                      | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Node-local depth offset keyframes.                                                                                                    |

## Camera3dConfigureRequest {#Camera3dConfigureRequest}

Set a 3D camera's static configuration.

A [Node3dConfigureRequest](/reference/sdk/models/n#Node3dConfigureRequest).

## Camera3dCreateRequest {#Camera3dCreateRequest}

Create an empty 3D camera value of the requested kind.

| Name                                                                        | Type                                                           | Required | Description                                  |
| --------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | -------------------------------------------- |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go) | [Camera3dKind](/reference/sdk/models/c#Camera3dKind) \| `null` |          | The camera projection (default perspective). |

## Camera3dDistanceRequest {#Camera3dDistanceRequest}

A 3D camera distance query for DOF/LOD sampling.

| Name                                                                                | Type                                         | Required | Description                  |
| ----------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ---------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)     | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to query.      |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                                     | yes      | The distance in world units. |

## Camera3dInfo {#Camera3dInfo}

Identity information for a 3D camera.

A `object`.

## Camera3dKind {#Camera3dKind}

Which projection a 3D camera uses.

One of `"perspective"`, `"orthographic"`.

## Camera3dLinearizeZRequest {#Camera3dLinearizeZRequest}

Linearize a normalized device depth value through the camera's clip planes.

| Name                                                                            | Type                                                   | Required | Description                  |
| ------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3dState](/reference/sdk/models/c#Camera3dState) | yes      | The sampled camera state.    |
| `z` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Z` (C#, Go)           | `number`                                               | yes      | The normalized device depth. |

## Camera3dOpacityAtRequest {#Camera3dOpacityAtRequest}

Evaluate the camera's near/far distance fade opacity at a depth.

| Name                                                                                | Type                                                   | Required | Description                 |
| ----------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)     | [Camera3dState](/reference/sdk/models/c#Camera3dState) | yes      | The sampled camera state.   |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                                               | yes      | The projected `w` distance. |

## Camera3dRequest {#Camera3dRequest}

A 3D camera value request.

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to inspect. |

## Camera3dState {#Camera3dState}

Sampled state of a 3D camera.

A `object`.

## Camera3dStateRequest {#Camera3dStateRequest}

A request to sample a 3D camera.

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The camera to sample.            |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

## Camera3dTimeRequest {#Camera3dTimeRequest}

A 3D camera time request.

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

## Camera3dToScreenSpaceRequest {#Camera3dToScreenSpaceRequest}

Project a 3D point through the camera into screen-space x, y, depth and w.

| Name                                                                                  | Type                                                   | Required | Description                          |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------ |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)       | [Camera3dState](/reference/sdk/models/c#Camera3dState) | yes      | The sampled camera state.            |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go)         | [Vector3](/reference/sdk/models/v#Vector3)             | yes      | The world-space point to project.    |
| `transform` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Transform` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4)             | yes      | The world-view-projection transform. |

## Channel2d {#Channel2d}

A keyframed channel.

| Name                                                                        | Type                                                         | Required | Description                     |
| --------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------- |
| `keys` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Keys` (C#, Go) | [ChannelKeyframe](/reference/sdk/models/c#ChannelKeyframe)[] | yes      | The keyframes, ordered by time. |

## ChannelAxis {#ChannelAxis}

The component axis an axis-aware keyframe helper acts on.

One of `"x"`, `"y"`, `"z"`, `"w"`.

## ChannelKeyframe {#ChannelKeyframe}

A keyframe with a scalar, vector or color value.

| Name                                                                            | Type                                                     | Required | Description                                                 |
| ------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ----------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) \| `null` |          | The easing applied from this keyframe to the next.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                                 | yes      | The keyframe time in milliseconds.                          |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)   | `number`[]                                               | yes      | The value components (`[x, y]`, `[x, y, z]`, a color, ...). |

## ChannelResult {#ChannelResult}

A keyframe channel value.

| Name                                                                          | Type                                           | Required | Description           |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | --------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d) | yes      | The keyframe channel. |

## Color4 {#Color4}

A linear RGBA color with channels in `0.0..=1.0`.

| Name                                                                  | Type     | Required | Description    |
| --------------------------------------------------------------------- | -------- | -------- | -------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | `number` | yes      | Alpha channel. |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | `number` | yes      | Blue channel.  |
| `g` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `G` (C#, Go) | `number` | yes      | Green channel. |
| `r` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `R` (C#, Go) | `number` | yes      | Red channel.   |

## ColorAdjustHueRequest {#ColorAdjustHueRequest}

Rotate a color's HSL hue by the given angle in degrees.

| Name                                                                              | Type                                     | Required | Description                  |
| --------------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.             |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go) | `number`                                 | yes      | The hue rotation in degrees. |

## ColorApplyChannelRequest {#ColorApplyChannelRequest}

Apply a named color operation to every keyframe in a color channel.

| Name                                                                                  | Type                                                       | Required | Description                                                     |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go)         | `number` \| `null`                                         |          | The target alpha.                                               |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)       | `number` \| `null`                                         |          | The operation amount.                                           |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)     | [Channel2d](/reference/sdk/models/c#Channel2d)             | yes      | The color keyframe channel.                                     |
| `component` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Component` (C#, Go) | `integer` \| `null`                                        |          | The component index.                                            |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go)     | `number` \| `null`                                         |          | The hue rotation in degrees.                                    |
| `op` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Op` (C#, Go)               | [ColorApplyOp](/reference/sdk/models/c#ColorApplyOp)       | yes      | The named color operation.                                      |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)         | [Color4](/reference/sdk/models/c#Color4) \| `null`         |          | The second color for `mix`.                                     |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)         | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space.                                                |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)         | `number` \| `null`                                         |          | The numeric component operand applied to each channel keyframe. |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go)       | `number` \| `null`                                         |          | The mixing weight.                                              |

## ColorApplyOp {#ColorApplyOp}

A named color helper operation accepted by `Color.apply` / `Color.applyChannel`.

One of `"lighten"`, `"darken"`, `"saturate"`, `"desaturate"`, `"adjustHue"`, `"rotateHue"`, `"complement"`, `"grayscale"`, `"invert"`, `"mix"`, `"tint"`, `"shade"`, `"opacify"`, `"fadeIn"`, `"transparentize"`, `"fadeOut"`, `"withAlpha"`, `"fade"`, `"setComponent"`.

## ColorApplyRequest {#ColorApplyRequest}

Apply a named color operation to a single color.

| Name                                                                                  | Type                                                       | Required | Description                                            |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------ |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go)         | `number` \| `null`                                         |          | The target alpha.                                      |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)       | `number` \| `null`                                         |          | The operation amount.                                  |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)         | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                                       |
| `component` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Component` (C#, Go) | `integer` \| `null`                                        |          | The component index.                                   |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go)     | `number` \| `null`                                         |          | The hue rotation in degrees.                           |
| `op` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Op` (C#, Go)               | [ColorApplyOp](/reference/sdk/models/c#ColorApplyOp)       | yes      | The named color operation.                             |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)         | [Color4](/reference/sdk/models/c#Color4) \| `null`         |          | The second color for `mix`.                            |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)         | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space.                                       |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)         | `number` \| `null`                                         |          | The numeric component operand for the color operation. |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go)       | `number` \| `null`                                         |          | The mixing weight.                                     |

## ColorComplementRequest {#ColorComplementRequest}

Return the color with its HSL hue rotated by 180 degrees.

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

## ColorDarkenRequest {#ColorDarkenRequest}

Reduce a color's HSL lightness by the given amount.

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

## ColorDesaturateRequest {#ColorDesaturateRequest}

Reduce a color's HSL saturation by the given amount.

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

## ColorFadeInRequest {#ColorFadeInRequest}

Raise a color's alpha channel by the given amount.

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

## ColorFadeOutRequest {#ColorFadeOutRequest}

Lower a color's alpha channel by the given amount.

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

## ColorFadeRequest {#ColorFadeRequest}

Set a color's alpha channel to the given alpha value.

| Name                                                                          | Type                                     | Required | Description       |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ----------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go) | `number`                                 | yes      | The target alpha. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.  |

## ColorFromHsbRequest {#ColorFromHsbRequest}

Build a color from hue/saturation/brightness/alpha components.

| Name                                                                                    | Type     | Required | Description       |
| --------------------------------------------------------------------------------------- | -------- | -------- | ----------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go)           | `number` | yes      | The alpha.        |
| `brightness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Brightness` (C#, Go) | `number` | yes      | The brightness.   |
| `hue` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hue` (C#, Go)               | `number` | yes      | The hue in turns. |
| `saturation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Saturation` (C#, Go) | `number` | yes      | The saturation.   |

## ColorFromHslRequest {#ColorFromHslRequest}

Build a color from an HSL vector `[h, s, l, a]`.

| Name                                                                      | Type                                       | Required | Description                                |
| ------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------ |
| `hsl` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hsl` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4) | yes      | The hue/saturation/lightness/alpha vector. |

## ColorFromSpaceRequest {#ColorFromSpaceRequest}

Convert an (x, y, z, w) tuple from the chosen color space back to a color.

| Name                                                                          | Type                                                       | Required | Description                               |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ----------------------------------------- |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go) | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).          |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The color components in the source space. |

## ColorGradientChannelRequest {#ColorGradientChannelRequest}

Build a color keyframe channel by sampling a gradient across a time range.

| Name                                                                            | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)   | `integer` \| `null`                                        |          | The sample count (default `16`). |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)       | `number` \| `null`                                         |          | The range end.                   |
| `repeat` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Repeat` (C#, Go) | `boolean` \| `null`                                        |          | Whether the gradient repeats.    |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)   | `number` \| `null`                                         |          | The range start.                 |
| `stops` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stops` (C#, Go)   | [ColorStop](/reference/sdk/models/c#ColorStop)[]           | yes      | The gradient stops.              |

## ColorGradientRequest {#ColorGradientRequest}

Sample a multi-stop gradient at a normalized time in the chosen color space.

| Name                                                                            | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `repeat` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Repeat` (C#, Go) | `boolean` \| `null`                                        |          | Whether the gradient repeats.    |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |
| `stops` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stops` (C#, Go)   | [ColorStop](/reference/sdk/models/c#ColorStop)[]           | yes      | The gradient stops.              |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                                   | yes      | The sample time.                 |

## ColorGrayscaleRequest {#ColorGrayscaleRequest}

Drop HSL saturation to zero while preserving lightness and alpha.

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

## ColorInvertRequest {#ColorInvertRequest}

Invert RGB channels while keeping alpha unchanged.

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

## ColorLerpRequest {#ColorLerpRequest}

Linearly interpolate between two colors.

| Name                                                                  | Type                                     | Required | Description               |
| --------------------------------------------------------------------- | ---------------------------------------- | -------- | ------------------------- |
| `a` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The color at `t = 0`.     |
| `b` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The color at `t = 1`.     |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go) | `number`                                 | yes      | The interpolation factor. |

## ColorLightenRequest {#ColorLightenRequest}

Raise a color's HSL lightness by the given amount.

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

## ColorMixRequest {#ColorMixRequest}

Blend two colors using a weighted mix that accounts for alpha.

| Name                                                                            | Type                                                       | Required | Description                        |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ---------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                   |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The second color.                  |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).   |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go) | `number` \| `null`                                         |          | The mixing weight (default `0.5`). |

## ColorMultiplyRgbRequest {#ColorMultiplyRgbRequest}

Multiply a color RGB channels by a factor, preserving alpha.

| Name                                                                            | Type                                     | Required | Description         |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | ------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.    |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | `number`                                 | yes      | The RGB multiplier. |

## ColorName {#ColorName}

A named color in the OpenTK color palette.

One of `"White"`, `"Black"`, `"Transparent"`, `"Red"`, `"Green"`, `"Blue"`, `"Yellow"`, `"Cyan"`, `"Magenta"`, `"Orange"`, `"Purple"`, `"Gray"`, `"Pink"`, `"Brown"`, `"Lime"`, `"Teal"`, `"Navy"`, `"Maroon"`, `"Olive"`, `"Silver"`, `"Gold"`, `"Indigo"`, `"Violet"`, `"Crimson"`, `"Salmon"`, `"Turquoise"`, `"SkyBlue"`, `"RoyalBlue"`, `"SlateGray"`, `"Snow"`.

## ColorNamedRequest {#ColorNamedRequest}

Return a named color from the OpenTK palette.

| Name                                                                        | Type                                           | Required | Description             |
| --------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go) | [ColorName](/reference/sdk/models/c#ColorName) | yes      | The palette color name. |

## ColorOffsetChannelRequest {#ColorOffsetChannelRequest}

Offset every keyframe in a color channel by a per-component delta.

| Name                                                                              | Type                                                       | Required | Description                      |
| --------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d)             | yes      | The color keyframe channel.      |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go)     | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The per-component delta.         |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)     | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

## ColorOffsetRequest {#ColorOffsetRequest}

Add a per-component (x, y, z, w) delta to a color in the chosen color space.

| Name                                                                          | Type                                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The per-component delta.         |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go) | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

## ColorOpacifyRequest {#ColorOpacifyRequest}

Increase a color's alpha channel by the given amount.

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

## ColorRandomizeChannelRequest {#ColorRandomizeChannelRequest}

Jitter every keyframe of a color channel within seeded per-component ranges.

| Name                                                                              | Type                                                       | Required | Description                           |
| --------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d)             | yes      | The color keyframe channel.           |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)         | [Vector4](/reference/sdk/models/v#Vector4) \| `null`       |          | The maximum component offset.         |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)         | [Vector4](/reference/sdk/models/v#Vector4) \| `null`       |          | The minimum component offset.         |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)       | `integer` \| `null`                                        |          | The deterministic randomization seed. |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)     | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).      |

## ColorRandomizeRequest {#ColorRandomizeRequest}

Jitter a color's components within seeded per-component ranges in the chosen space.

| Name                                                                          | Type                                                       | Required | Description                           |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                      |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)     | [Vector4](/reference/sdk/models/v#Vector4) \| `null`       |          | The maximum component offset.         |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)     | [Vector4](/reference/sdk/models/v#Vector4) \| `null`       |          | The minimum component offset.         |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)   | `integer` \| `null`                                        |          | The deterministic randomization seed. |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go) | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).      |

## ColorResult {#ColorResult}

A single color value.

| Name                                                                          | Type                                     | Required | Description               |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ------------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The evaluated RGBA color. |

## ColorRotateHueRequest {#ColorRotateHueRequest}

Rotate a color's HSL hue by the given angle in degrees.

| Name                                                                              | Type                                     | Required | Description                  |
| --------------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.             |
| `degrees` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degrees` (C#, Go) | `number`                                 | yes      | The hue rotation in degrees. |

## ColorSampling {#ColorSampling}

Sampling for generated `color` commands; tolerance per color channel in
`0..=1` (default `0.002`).

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm (inherits the sampling default, `DouglasPeucker`).                                                                       |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to (inherits the sampling default).                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds (inherits the sampling or generate time step, default `16`).                                                     |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## ColorSaturateRequest {#ColorSaturateRequest}

Raise a color's HSL saturation by the given amount.

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

## ColorScaleChannelRequest {#ColorScaleChannelRequest}

Multiply every keyframe of a color channel by a per-component factor.

| Name                                                                              | Type                                                       | Required | Description                      |
| --------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go) | [Channel2d](/reference/sdk/models/c#Channel2d)             | yes      | The color keyframe channel.      |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go)   | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The per-component factor.        |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)     | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

## ColorScaleRequest {#ColorScaleRequest}

Multiply a color's components by a per-component factor in the chosen color space.

| Name                                                                            | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go) | [Vector4](/reference/sdk/models/v#Vector4)                 | yes      | The per-component factor.        |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

## ColorSetComponentRequest {#ColorSetComponentRequest}

Replace one component of a color in the chosen color space.

| Name                                                                                  | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)         | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `component` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Component` (C#, Go) | `integer`                                                  | yes      | The component index.             |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)         | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)         | `number`                                                   | yes      | The new component value.         |

## ColorShadeRequest {#ColorShadeRequest}

Mix a color toward black by the given weight.

| Name                                                                            | Type                                                       | Required | Description                       |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                  |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`).  |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go) | `number` \| `null`                                         |          | The shade weight (default `0.5`). |

## ColorSpace {#ColorSpace}

The color space a color helper operates in.

One of `"rgb"`, `"hsl"`, `"hsb"`, `"hwb"`.

## ColorStop {#ColorStop}

A gradient stop input for color helpers.

| Name                                                                            | Type                                     | Required | Description                 |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The stop color.             |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go) | `number`                                 | yes      | The stop offset in `0..=1`. |

## ColorTintRequest {#ColorTintRequest}

Mix a color toward white by the given weight.

| Name                                                                            | Type                                                       | Required | Description                      |
| ------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go)   | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |
| `weight` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weight` (C#, Go) | `number` \| `null`                                         |          | The tint weight (default `0.5`). |

## ColorToHslRequest {#ColorToHslRequest}

Convert a color to its HSL vector `[h, s, l, a]`.

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

## ColorToRgba8Request {#ColorToRgba8Request}

Convert a color to 8-bit RGBA channels.

| Name                                                                          | Type                                     | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color. |

## ColorToSpaceRequest {#ColorToSpaceRequest}

Convert a color to an (x, y, z, w) tuple in the chosen color space.

| Name                                                                          | Type                                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The input color.                 |
| `space` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Space` (C#, Go) | [ColorSpace](/reference/sdk/models/c#ColorSpace) \| `null` |          | The color space (default `rgb`). |

## ColorTransparentizeRequest {#ColorTransparentizeRequest}

Decrease a color's alpha channel by the given amount.

| Name                                                                            | Type                                     | Required | Description           |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | --------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number`                                 | yes      | The operation amount. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)   | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.      |

## ColorWithAlphaRequest {#ColorWithAlphaRequest}

Return a color with its alpha channel set to the given value.

| Name                                                                          | Type                                     | Required | Description       |
| ----------------------------------------------------------------------------- | ---------------------------------------- | -------- | ----------------- |
| `alpha` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Alpha` (C#, Go) | `number`                                 | yes      | The target alpha. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go) | [Color4](/reference/sdk/models/c#Color4) | yes      | The input color.  |

## CommandAlignCommandsRequest {#CommandAlignCommandsRequest}

Snap command times to a beat grid and quantize scalar values to a step.

| Name                                                                                                  | Type                                                             | Required | Description                  |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------- |
| `beat` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beat` (C#, Go)                           | `number` \| `null`                                               |          | The beat duration.           |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.          |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)                       | `number` \| `null`                                               |          | The alignment offset.        |
| `subdivision` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Subdivision` (C#, Go)             | `integer` \| `null`                                              |          | The alignment subdivision.   |
| `valueStep` (TypeScript, WebAssembly, Java, Python) · `ValueStep` (C#, Go) · `value_step` (Rust, C++) | `number` \| `null`                                               |          | The value quantization step. |

## CommandApplyBezierRequest {#CommandApplyBezierRequest}

Re-ease command spans using a cubic-bezier control curve.

| Name                                                                                | Type                                                                   | Required | Description                        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ---------------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]       | yes      | The input commands.                |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind.                  |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)   | `integer` \| `null`                                                    |          | The sample count.                  |
| `x1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X1` (C#, Go)             | `number`                                                               | yes      | The cubic-bezier x1 control point. |
| `x2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X2` (C#, Go)             | `number`                                                               | yes      | The cubic-bezier x2 control point. |
| `y1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y1` (C#, Go)             | `number`                                                               | yes      | The cubic-bezier y1 control point. |
| `y2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y2` (C#, Go)             | `number`                                                               | yes      | The cubic-bezier y2 control point. |

## CommandApplyEasingRequest {#CommandApplyEasingRequest}

Re-ease command spans using the requested easing function.

| Name                                                                                | Type                                                                   | Required | Description          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | -------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]       | yes      | The input commands.  |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)     | [EasingValue](/reference/sdk/models/e#EasingValue)                     | yes      | The easing function. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind.    |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)   | `integer` \| `null`                                                    |          | The sample count.    |

## CommandColorCreateRequest {#CommandColorCreateRequest}

A request to build a color command (color, colorHsb).

| Name                                                                                                  | Type                                               | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null` |          | The end field of CommandColorCreateRequest.                    |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                 |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4)           | yes      | The start field of CommandColorCreateRequest.                  |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The command start time in milliseconds.                        |

## CommandCreateRequest {#CommandCreateRequest}

A request to build a command of any kind from typed endpoint values.

| Name                                                                                                  | Type                                                                   | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)                     |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The value at the end time; defaults to `start`.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                                     |          | The command end time in milliseconds; defaults to `startTime`. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind.                                              |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue)                   | yes      | The value at the start time.                                   |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                               | yes      | The command start time in milliseconds.                        |

## CommandDuplicateCommandsRequest {#CommandDuplicateCommandsRequest}

Clone a command set several times, shifting each copy by an offset in milliseconds.

| Name                                                                                | Type                                                             | Required | Description                  |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.          |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)       | `integer` \| `null`                                              |          | The duplication count.       |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)     | `number` \| `null`                                               |          | The duplication time offset. |

## CommandFilterCommandsRequest {#CommandFilterCommandsRequest}

Keep only commands matching the kind or time range.

| Name                                                                                | Type                                                                             | Required | Description            |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ---------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]                 | yes      | The input commands.    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                                               |          | The range end.         |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | A command kind filter. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                                               |          | The range start.       |

## CommandFlattenCommandsRequest {#CommandFlattenCommandsRequest}

Collapse commands to a single constant span using the chosen flatten mode.

| Name                                                                                | Type                                                                             | Required | Description                                |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ------------------------------------------ |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]                 | yes      | The input commands.                        |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | A command kind filter.                     |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)         | [FlattenMode](/reference/sdk/models/f#FlattenMode) \| `null`                     |          | The flatten mode.                          |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)       | `number` \| `null`                                                               |          | The constant value when `mode` is `value`. |

## CommandKind {#CommandKind}

The kind of a baked 2D command.

One of `"move"`, `"scaleVec"`, `"rotate"`, `"fade"`, `"color"`, `"additive"`, `"flipH"`.

## CommandKindStats {#CommandKindStats}

Statistics for one command kind.

| Name                                                                          | Type                                                                   | Required | Description                                    |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ---------------------------------------------- |
| `cost` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cost` (C#, Go)   | `number`                                                               | yes      | The total cost of those commands.              |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go) | `integer`                                                              | yes      | The number of top-level commands of this kind. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)   | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind.                              |

## CommandListResult {#CommandListResult}

A list of storyboard commands.

| Name                                                                          | Type                                                             | Required | Description               |
| ----------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The transformed commands. |

## CommandLoop {#CommandLoop}

Wraps generated commands in a loop group, like `startLoopGroup`.

| Name                                                                                                  | Type                                                                     | Required | Description                                                                                                                      |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `integer`                                                                | yes      | How many times the loop repeats.                                                                                                 |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)                         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | The command kinds to wrap; empty wraps every top-level command.                                                                  |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number` \| `null`                                                       |          | The loop start time in milliseconds (default: each sprite's first wrapped command); wrapped command times become relative to it. |

## CommandLoopCreateRequest {#CommandLoopCreateRequest}

`Generator.createCommandLoop`: build a command loop.

| Name                                                                                                  | Type                                                                     | Required | Description                                                               |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `integer`                                                                | yes      | How many times the loop repeats.                                          |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)                         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | The command kinds to wrap (default: every top-level command).             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number` \| `null`                                                       |          | The loop start time in milliseconds (default: the first wrapped command). |

## CommandMapCommandsRequest {#CommandMapCommandsRequest}

Map scalar command values through a scale and offset transform.

| Name                                                                                                        | Type                                                             | Required | Description         |
| ----------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                         | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands. |
| `valueOffset` (TypeScript, WebAssembly, Java, Python) · `ValueOffset` (C#, Go) · `value_offset` (Rust, C++) | `number` \| `null`                                               |          | The value offset.   |
| `valueScale` (TypeScript, WebAssembly, Java, Python) · `ValueScale` (C#, Go) · `value_scale` (Rust, C++)    | `number` \| `null`                                               |          | The value scale.    |

## CommandMergeCommandsRequest {#CommandMergeCommandsRequest}

Merge adjacent continuous commands of the same kind within a tolerance.

| Name                                                                                  | Type                                                             | Required | Description          |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | -------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.  |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go) | `number` \| `null`                                               |          | The merge tolerance. |

## CommandOffset {#CommandOffset}

Shifts generated commands in time.

| Name                                                                            | Type                                                                     | Required | Description                                                               |
| ------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------- |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)   | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | The command kinds to shift; empty shifts every command, loop and trigger. |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go) | `number`                                                                 | yes      | The offset in milliseconds added to the command times.                    |

## CommandOffsetCreateRequest {#CommandOffsetCreateRequest}

`Generator.createCommandOffset`: build a command time offset.

| Name                                                                            | Type                                                                     | Required | Description                                          |
| ------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ---------------------------------------------------- |
| `kinds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kinds` (C#, Go)   | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | The command kinds to shift (default: every command). |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go) | `number`                                                                 | yes      | The offset in milliseconds.                          |

## CommandParameterCreateRequest {#CommandParameterCreateRequest}

A request to build a parameter command (additive, flipH, flipV).

| Name                                                                                                  | Type                                                   | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                                           |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                     |          | The command end time in milliseconds; defaults to `startTime`. |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) | yes      | The parameter to apply.                                        |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds.                        |

## CommandQuantizeCommandsRequest {#CommandQuantizeCommandsRequest}

Round command times and scalar values to the requested steps.

| Name                                                                                                  | Type                                                             | Required | Description                  |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.          |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)    | `number` \| `null`                                               |          | The time quantization step.  |
| `valueStep` (TypeScript, WebAssembly, Java, Python) · `ValueStep` (C#, Go) · `value_step` (Rust, C++) | `number` \| `null`                                               |          | The value quantization step. |

## CommandRandomizeCommandsRequest {#CommandRandomizeCommandsRequest}

Add seeded jitter to command endpoint values within a range.

| Name                                                                                | Type                                                             | Required | Description                           |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.                   |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)           | `number` \| `null`                                               |          | The randomization maximum.            |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)           | `number` \| `null`                                               |          | The randomization minimum.            |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)         | `integer` \| `null`                                              |          | The deterministic randomization seed. |

## CommandRemoveCommandsRequest {#CommandRemoveCommandsRequest}

Remove commands matching the kind or time range.

| Name                                                                                | Type                                                                             | Required | Description            |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ---------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]                 | yes      | The input commands.    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                                               |          | The range end.         |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | A command kind filter. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                                               |          | The range start.       |

## CommandRequest {#CommandRequest}

A sprite command with typed endpoint values.

| Name                                                                                                  | Type                                                             | Required | Description                                                |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)               |          | The easing function or custom cubic-bezier curve.          |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`   |          | The typed end value (scalar, point, color or parameter).   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         | yes      | The command end time in milliseconds.                      |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [CommandRequestKind](/reference/sdk/models/c#CommandRequestKind) | yes      | The command kind.                                          |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                         | `integer`                                                        | yes      | The layer handle.                                          |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null` |          | The parameter kind for a `parameter` command.              |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                       | `integer`                                                        | yes      | The sprite handle.                                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`   |          | The typed start value (scalar, point, color or parameter). |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The command start time in milliseconds.                    |

## CommandRequestKind {#CommandRequestKind}

The kind accepted by a sprite/group `command` request.

One of `"move"`, `"moveX"`, `"moveY"`, `"scale"`, `"scaleVec"`, `"rotate"`, `"fade"`, `"color"`, `"colorHsb"`, `"parameter"`, `"flipH"`, `"flipV"`, `"additive"`, `"anchor"`.

## CommandReverseCommandsRequest {#CommandReverseCommandsRequest}

Reverse command order and values in time about a span.

| Name                                                                                | Type                                                             | Required | Description         |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands. |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number`                                                         | yes      | The range end.      |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number`                                                         | yes      | The range start.    |

## CommandSampling {#CommandSampling}

The sampling of every generated command kind. Unset kinds use the defaults
here (`algorithm`, `timeStep`, `decimals`) and then each kind's own default.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                   |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------- |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The default reduction algorithm for every kind (default `DouglasPeucker`).    |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [ColorSampling](/reference/sdk/models/c#ColorSampling) \| `null`         |          | `color` sampling.                                                             |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | The default decimal places for every kind (default `3`).                      |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts selected easings into sampled linear commands (disabled by default). |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | The default end threshold (ms before the last keyframe kept as sampled).      |
| `fade` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fade` (C#, Go)                                          | [FadeSampling](/reference/sdk/models/f#FadeSampling) \| `null`           |          | `fade` sampling.                                                              |
| `move` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Move` (C#, Go)                                          | [MoveSampling](/reference/sdk/models/m#MoveSampling) \| `null`           |          | `move` sampling.                                                              |
| `moveX` (TypeScript, WebAssembly, Java, Python) · `MoveX` (C#, Go) · `move_x` (Rust, C++)                            | [MoveXSampling](/reference/sdk/models/m#MoveXSampling) \| `null`         |          | `moveX` sampling.                                                             |
| `moveY` (TypeScript, WebAssembly, Java, Python) · `MoveY` (C#, Go) · `move_y` (Rust, C++)                            | [MoveYSampling](/reference/sdk/models/m#MoveYSampling) \| `null`         |          | `moveY` sampling.                                                             |
| `rotate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotate` (C#, Go)                                      | [RotateSampling](/reference/sdk/models/r#RotateSampling) \| `null`       |          | `rotate` sampling.                                                            |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [ScaleSampling](/reference/sdk/models/s#ScaleSampling) \| `null`         |          | `scale` sampling.                                                             |
| `scaleVec` (TypeScript, WebAssembly, Java, Python) · `ScaleVec` (C#, Go) · `scale_vec` (Rust, C++)                   | [ScaleVecSampling](/reference/sdk/models/s#ScaleVecSampling) \| `null`   |          | `scaleVec` sampling.                                                          |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | The default jitter smoothing for every kind (off by default).                 |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | The default start threshold (ms from the first keyframe kept as sampled).     |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | The default start and end threshold (ms kept as sampled) for every kind.      |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The default sample step in milliseconds for every kind (default `16`).        |

## CommandScalarCreateRequest {#CommandScalarCreateRequest}

A request to build a scalar command (moveX, moveY, scale, rotate, fade).

| Name                                                                                                  | Type                                               | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue) |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                 |          | The end field of CommandScalarCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                 |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                           | yes      | The start field of CommandScalarCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The command start time in milliseconds.                        |

## CommandScaleCommandsRequest {#CommandScaleCommandsRequest}

Scale command times about an anchor by a factor.

| Name                                                                                | Type                                                             | Required | Description              |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------------ |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)     | `number` \| `null`                                               |          | The scaling anchor time. |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.      |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go)     | `number`                                                         | yes      | The scaling factor.      |

## CommandSelectCommandsRequest {#CommandSelectCommandsRequest}

Select commands matching a kind and/or time range without mutating the input.

| Name                                                                                | Type                                                                             | Required | Description            |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ---------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[]                 | yes      | The input commands.    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                                               |          | The range end.         |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | A command kind filter. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                                               |          | The range start.       |

## CommandSetEasingRequest {#CommandSetEasingRequest}

Set the easing function on every command in the set.

| Name                                                                                | Type                                                             | Required | Description          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | -------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands.  |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)     | [EasingValue](/reference/sdk/models/e#EasingValue)               | yes      | The easing function. |

## CommandShiftCommandsRequest {#CommandShiftCommandsRequest}

Shift every command's start and end time by a delta in milliseconds.

| Name                                                                                | Type                                                             | Required | Description         |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands. |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go)       | `number`                                                         | yes      | The shift delta.    |

## CommandSplitCommandsRequest {#CommandSplitCommandsRequest}

Split commands spanning a time into two linear pieces.

| Name                                                                                | Type                                                             | Required | Description         |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------- |
| `at` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `At` (C#, Go)             | `number`                                                         | yes      | The split time.     |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The input commands. |

## CommandValue {#CommandValue}

A command's endpoint value.

One of `object`, `object`, `object`, `object`, `object`.

## CommandVectorCreateRequest {#CommandVectorCreateRequest}

A request to build a vector command (move, scaleVec, anchor).

| Name                                                                                                  | Type                                                 | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)   |          | The easing function.                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The end field of CommandVectorCreateRequest.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                   |          | The command end time in milliseconds; defaults to `startTime`. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)           | yes      | The start field of CommandVectorCreateRequest.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                             | yes      | The command start time in milliseconds.                        |

## ContourListResult {#ContourListResult}

The resulting contours of a boolean operation.

| Name                                                                                | Type                                           | Required | Description                                          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ---------------------------------------------------- |
| `contours` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Contours` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2)[][] | yes      | Each resulting contour (outer boundaries and holes). |

## ControlPoint {#ControlPoint}

A timing or difficulty control point.

| Name                                                                                                                         | Type                                           | Required | Description                                                   |
| ---------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------- |
| `beatDuration` (TypeScript, WebAssembly, Java, Python) · `BeatDuration` (C#, Go) · `beat_duration` (Rust, C++)               | `number`                                       | yes      | Beat duration in milliseconds (only meaningful on red lines). |
| `beatPerMeasure` (TypeScript, WebAssembly, Java, Python) · `BeatPerMeasure` (C#, Go) · `beat_per_measure` (Rust, C++)        | `integer`                                      | yes      | Beats per measure (`meter`).                                  |
| `bpm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bpm` (C#, Go)                                                    | `number`                                       | yes      | Tempo in beats per minute derived from the beat duration.     |
| `customSampleSet` (TypeScript, WebAssembly, Java, Python) · `CustomSampleSet` (C#, Go) · `custom_sample_set` (Rust, C++)     | `integer`                                      | yes      | The custom sample-set index.                                  |
| `effectFlags` (TypeScript, WebAssembly, Java, Python) · `EffectFlags` (C#, Go) · `effect_flags` (Rust, C++)                  | `integer`                                      | yes      | The osu! effect flags bitfield.                               |
| `isKiai` (TypeScript, WebAssembly, Java, Python) · `IsKiai` (C#, Go) · `is_kiai` (Rust, C++)                                 | `boolean`                                      | yes      | Whether kiai time is active.                                  |
| `omitFirstBarLine` (TypeScript, WebAssembly, Java, Python) · `OmitFirstBarLine` (C#, Go) · `omit_first_bar_line` (Rust, C++) | `boolean`                                      | yes      | Whether the first bar line is omitted.                        |
| `sampleSet` (TypeScript, WebAssembly, Java, Python) · `SampleSet` (C#, Go) · `sample_set` (Rust, C++)                        | [SampleSet](/reference/sdk/models/s#SampleSet) | yes      | The sample set for hit objects under this point.              |
| `speedMultiplier` (TypeScript, WebAssembly, Java, Python) · `SpeedMultiplier` (C#, Go) · `speed_multiplier` (Rust, C++)      | `number`                                       | yes      | Slider velocity multiplier (`1.0` on red lines).              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                  | `number`                                       | yes      | The point's start time in milliseconds.                       |
| `timingChange` (TypeScript, WebAssembly, Java, Python) · `TimingChange` (C#, Go) · `timing_change` (Rust, C++)               | `boolean`                                      | yes      | Whether this is a red (uninherited) line.                     |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                                              | `number`                                       | yes      | The default sample volume (`0..=100`).                        |

## ControlPointConfigureRequest {#ControlPointConfigureRequest}

A control-point update request.

| Name                                                                                                           | Type                                                           | Required | Description                             |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | --------------------------------------- |
| `controlPoint` (TypeScript, WebAssembly, Java, Python) · `ControlPoint` (C#, Go) · `control_point` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint) \| `null` |          | The control point to update.            |
| `isKiai` (TypeScript, WebAssembly, Java, Python) · `IsKiai` (C#, Go) · `is_kiai` (Rust, C++)                   | `boolean` \| `null`                                            |          | Whether kiai time is active.            |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number` \| `null`                                             |          | The point's start time in milliseconds. |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                                | `number` \| `null`                                             |          | The default sample volume.              |

## ControlPointCreateRequest {#ControlPointCreateRequest}

A `ControlPoint` create request.

| Name                                                                                                                         | Type                                           | Required | Description                             |
| ---------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | --------------------------------------- |
| `beatDuration` (TypeScript, WebAssembly, Java, Python) · `BeatDuration` (C#, Go) · `beat_duration` (Rust, C++)               | `number`                                       |          | Beat duration in milliseconds.          |
| `beatPerMeasure` (TypeScript, WebAssembly, Java, Python) · `BeatPerMeasure` (C#, Go) · `beat_per_measure` (Rust, C++)        | `integer`                                      |          | Beats per measure.                      |
| `customSampleSet` (TypeScript, WebAssembly, Java, Python) · `CustomSampleSet` (C#, Go) · `custom_sample_set` (Rust, C++)     | `integer`                                      |          | The custom sample-set index.            |
| `effectFlags` (TypeScript, WebAssembly, Java, Python) · `EffectFlags` (C#, Go) · `effect_flags` (Rust, C++)                  | `integer`                                      |          | The osu! effect flags bitfield.         |
| `isKiai` (TypeScript, WebAssembly, Java, Python) · `IsKiai` (C#, Go) · `is_kiai` (Rust, C++)                                 | `boolean`                                      |          | Whether kiai time is active.            |
| `omitFirstBarLine` (TypeScript, WebAssembly, Java, Python) · `OmitFirstBarLine` (C#, Go) · `omit_first_bar_line` (Rust, C++) | `boolean`                                      |          | Whether the first bar line is omitted.  |
| `sampleSet` (TypeScript, WebAssembly, Java, Python) · `SampleSet` (C#, Go) · `sample_set` (Rust, C++)                        | [SampleSet](/reference/sdk/models/s#SampleSet) |          | The sample set.                         |
| `speedMultiplier` (TypeScript, WebAssembly, Java, Python) · `SpeedMultiplier` (C#, Go) · `speed_multiplier` (Rust, C++)      | `number`                                       |          | Slider velocity multiplier.             |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                  | `number`                                       |          | The point's start time in milliseconds. |
| `timingChange` (TypeScript, WebAssembly, Java, Python) · `TimingChange` (C#, Go) · `timing_change` (Rust, C++)               | `boolean`                                      |          | Whether this is a red line.             |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                                              | `number`                                       |          | The default sample volume.              |

## ControlPointsResult {#ControlPointsResult}

A list of control points (red and green lines).

| Name                                                                                                              | Type                                                   | Required | Description         |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------- |
| `controlPoints` (TypeScript, WebAssembly, Java, Python) · `ControlPoints` (C#, Go) · `control_points` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint)[] | yes      | The control points. |

## ControlPointValueRequest {#ControlPointValueRequest}

A property query against a control point.

| Name                                                                                                           | Type                                                 | Required | Description                                     |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------- |
| `controlPoint` (TypeScript, WebAssembly, Java, Python) · `ControlPoint` (C#, Go) · `control_point` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint) | yes      | The control point whose properties are queried. |

## CreateAnimationRequest {#CreateAnimationRequest}

Create an animation sprite.

| Name                                                                                                        | Type                                               | Required | Description                                              |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------- |
| `frameDelay` (TypeScript, WebAssembly, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++)    | `number`                                           | yes      | Delay between frames, in milliseconds.                   |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)                             | `integer`                                          | yes      | The number of frames.                                    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `string` \| `null`                                 |          | The target layer name.                                   |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                |          | The target group handle (takes precedence over `layer`). |
| `loopType` (TypeScript, WebAssembly, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)          | [OsbLoopType](/reference/sdk/models/o#OsbLoopType) | yes      | How the animation loops.                                 |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)     | yes      | The sprite anchor origin.                                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`                                           | yes      | The texture path (relative to the mapset).               |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)         | yes      | The initial position.                                    |

## CreateSampleRequest {#CreateSampleRequest}

Create a sound sample on a layer.

| Name                                                                                                        | Type                | Required | Description                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `string` \| `null`  |          | The target layer name.                                   |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null` |          | The target group handle (takes precedence over `layer`). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`            | yes      | The sample path (relative to the mapset).                |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                 | `number`            | yes      | The sample time in milliseconds.                         |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                             | `number` \| `null`  |          | The sample volume (`0..=100`).                           |

## CreateSpriteRequest {#CreateSpriteRequest}

Create a sprite.

| Name                                                                                                        | Type                                                 | Required | Description                                               |
| ----------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `string` \| `null`                                   |          | The target layer name.                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                  |          | The target group handle (takes precedence over `layer`).  |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)       | yes      | The sprite anchor origin.                                 |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`                                             | yes      | The texture path (relative to the mapset).                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The initial position; omitted means the sprite's default. |

## CubicBezierEasing {#CubicBezierEasing}

A CSS-style cubic-bezier easing with an intensity about linear.

The curve runs from `(0, 0)` to `(1, 1)` through control points `(x1, y1)`
and `(x2, y2)`. `intensity` warps the curve's timing while keeping both
endpoints fixed; the default is `1`.

| Name                                                                                  | Type     | Required | Description                                                                                                  |
| ------------------------------------------------------------------------------------- | -------- | -------- | ------------------------------------------------------------------------------------------------------------ |
| `intensity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Intensity` (C#, Go) | `number` |          | How strong the easing should be (`>1` strengthens the deviation from linear, `<1` relaxes it toward linear). |
| `x1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X1` (C#, Go)               | `number` | yes      | The first control point's x coordinate.                                                                      |
| `x2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X2` (C#, Go)               | `number` | yes      | The second control point's x coordinate.                                                                     |
| `y1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y1` (C#, Go)               | `number` | yes      | The first control point's y coordinate.                                                                      |
| `y2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y2` (C#, Go)               | `number` | yes      | The second control point's y coordinate.                                                                     |

## CurveDistanceRequest {#CurveDistanceRequest}

A curve hit-test request.

| Name                                                                          | Type                                           | Required | Description      |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ---------------- |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go) | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.       |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2)     | yes      | The query point. |

## CurveKind {#CurveKind}

The interpolation a control-point list is interpreted as.

One of `"Linear"`, `"Quadratic"`, `"Cubic"`, `"Bezier"`, `"CatmullRom"`, `"BSpline"`, `"Nurbs"`.

## CurveOffsetRequest {#CurveOffsetRequest}

A curve offset request.

| Name                                                                                | Type                                           | Required | Description                                       |
| ----------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------- |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go)       | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.                                        |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                                       | yes      | The signed offset along the curve's local normal. |

## CurvePointRequest {#CurvePointRequest}

A curve query at a parametric or arc-length position.

| Name                                                                                                         | Type                                           | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------ | ---------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `byArcLength` (TypeScript, WebAssembly, Java, Python) · `ByArcLength` (C#, Go) · `by_arc_length` (Rust, C++) | `boolean` \| `null`                            |          | Sample by arc length instead of the raw parameter (default `false`). |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go)                                | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.                                                           |
| `t` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `T` (C#, Go)                                        | `number`                                       | yes      | The position in `0.0..=1.0`.                                         |

## CurveRequest {#CurveRequest}

A curve query.

| Name                                                                          | Type                                           | Required | Description |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------- |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go) | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.  |

## CurveSampleRequest {#CurveSampleRequest}

A curve sampling request.

| Name                                                                                                         | Type                                           | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------ | ---------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `byArcLength` (TypeScript, WebAssembly, Java, Python) · `ByArcLength` (C#, Go) · `by_arc_length` (Rust, C++) | `boolean` \| `null`                            |          | Sample by arc length instead of the raw parameter (default `false`). |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                                | `integer`                                      | yes      | The number of points to sample.                                      |
| `curve` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curve` (C#, Go)                                | [CurveSpec](/reference/sdk/models/c#CurveSpec) | yes      | The curve.                                                           |

## CurveSpec {#CurveSpec}

A curve: the interpolation plus its control points.

| Name                                                                              | Type                                           | Required | Description                                                       |
| --------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ----------------------------------------------------------------- |
| `degree` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Degree` (C#, Go)   | `integer` \| `null`                            |          | The B-spline/NURBS degree (default `3`, clamped to `points - 1`). |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)       | [CurveKind](/reference/sdk/models/c#CurveKind) | yes      | The curve family.                                                 |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2)[]   | yes      | The control points.                                               |
| `weights` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Weights` (C#, Go) | `number`[] \| `null`                           |          | Per-point weights for a NURBS (uniform weights when omitted).     |
