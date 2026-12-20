---
title: Models · R
outline: [2]
---

# Models · R

## RandomIntRequest {#RandomIntRequest}

An integer random request (`min..max` with an exclusive upper bound).

| Name                                                         | Type      | Required | Description                |
| ------------------------------------------------------------ | --------- | -------- | -------------------------- |
| `max` (TypeScript, Java, Python, Rust, C++) · `Max` (C#, Go) | `integer` | yes      | The exclusive upper bound. |
| `min` (TypeScript, Java, Python, Rust, C++) · `Min` (C#, Go) | `integer` | yes      | The inclusive lower bound. |

## RandomRequest {#RandomRequest}

A deterministic random request.

| Name                                                         | Type     | Required | Description                |
| ------------------------------------------------------------ | -------- | -------- | -------------------------- |
| `max` (TypeScript, Java, Python, Rust, C++) · `Max` (C#, Go) | `number` | yes      | The exclusive upper bound. |
| `min` (TypeScript, Java, Python, Rust, C++) · `Min` (C#, Go) | `number` | yes      | The inclusive lower bound. |

## RandomResult {#RandomResult}

A deterministic random value.

| Name                                                             | Type     | Required | Description                        |
| ---------------------------------------------------------------- | -------- | -------- | ---------------------------------- |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The sampled value in `[min, max)`. |

## RandomSeedRequest {#RandomSeedRequest}

Set the deterministic RNG seed.

| Name                                                           | Type      | Required | Description       |
| -------------------------------------------------------------- | --------- | -------- | ----------------- |
| `seed` (TypeScript, Java, Python, Rust, C++) · `Seed` (C#, Go) | `integer` | yes      | The new RNG seed. |

## RenderPlanBakesRequest {#RenderPlanBakesRequest}

`Render.planBakes`.

| Name                                                                 | Type                                                                 | Required | Description                |
| -------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | -------------------------- |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go) | [BakePlanOptions](/reference/sdk/models/b#BakePlanOptions) \| `null` |          | The planning options.      |
| `project` (TypeScript, Java, Python, Rust, C++) · `Project` (C#, Go) | [AeProject](/reference/sdk/models/a#AeProject)                       | yes      | The After Effects project. |

## RenderShapesRequest {#RenderShapesRequest}

A shape-rendering request: a canvas, a background and a shape list.

| Name                                                                         | Type                                                     | Required | Description                                                    |
| ---------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | -------------------------------------------------------------- |
| `background` (TypeScript, Java, Python, Rust, C++) · `Background` (C#, Go)   | [RgbaColor](/reference/sdk/models/r#RgbaColor) \| `null` |          | The background colour (default transparent).                   |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)           | `integer`                                                | yes      | The canvas height in pixels.                                   |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go)           | `string`                                                 | yes      | The output file path (its extension selects the format).       |
| `shapes` (TypeScript, Java, Python, Rust, C++) · `Shapes` (C#, Go)           | [Shape](/reference/sdk/models/s#Shape)[]                 | yes      | The shapes to draw, in order.                                  |
| `supersample` (TypeScript, Java, Python, Rust, C++) · `Supersample` (C#, Go) | `integer` \| `null`                                      |          | Render at `n`x and downsample for anti-aliasing (default `1`). |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)             | `integer`                                                | yes      | The canvas width in pixels.                                    |

## ReplayMode {#ReplayMode}

How the gameplay cursor/input replay is produced for an export.

One of `"none"`, `"auto"`, `"autopilot"`.

## ResolvedMediaTools {#ResolvedMediaTools}

The executables media operations would run now, as found.

| Name                                                                 | Type               | Required | Description                                               |
| -------------------------------------------------------------------- | ------------------ | -------- | --------------------------------------------------------- |
| `ffmpeg` (TypeScript, Java, Python, Rust, C++) · `Ffmpeg` (C#, Go)   | `string` \| `null` |          | The `ffmpeg` executable found; unset when there is none.  |
| `ffprobe` (TypeScript, Java, Python, Rust, C++) · `Ffprobe` (C#, Go) | `string` \| `null` |          | The `ffprobe` executable found; unset when there is none. |

## ResolvedSpriteOutput {#ResolvedSpriteOutput}

The resolved affine rotation/scale for a sprite orientation.

| Name                                                                   | Type                                       | Required | Description                 |
| ---------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go) | `number`                                   | yes      | Screen rotation in radians. |
| `scale` (TypeScript, Java, Python, Rust, C++) · `Scale` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2) | yes      | Screen scale.               |

## RgbaColor {#RgbaColor}

An 8-bit RGBA colour.

| Name                                                     | Type      | Required | Description    |
| -------------------------------------------------------- | --------- | -------- | -------------- |
| `a` (TypeScript, Java, Python, Rust, C++) · `A` (C#, Go) | `integer` | yes      | Alpha channel. |
| `b` (TypeScript, Java, Python, Rust, C++) · `B` (C#, Go) | `integer` | yes      | Blue channel.  |
| `g` (TypeScript, Java, Python, Rust, C++) · `G` (C#, Go) | `integer` | yes      | Green channel. |
| `r` (TypeScript, Java, Python, Rust, C++) · `R` (C#, Go) | `integer` | yes      | Red channel.   |

## RgbaColorResult {#RgbaColorResult}

A single 8-bit RGBA color value.

| Name                                                             | Type                                           | Required | Description          |
| ---------------------------------------------------------------- | ---------------------------------------------- | -------- | -------------------- |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go) | [RgbaColor](/reference/sdk/models/r#RgbaColor) | yes      | The computed result. |

## RotateSampling {#RotateSampling}

Sampling for generated `rotate` commands; tolerance in radians (default
`0.001`).

| Name                                                                                                    | Type                                                                     | Required | Description                                                                                                                                      |
| ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm (inherits the sampling default, `DouglasPeucker`).                                                                       |
| `decimals` (TypeScript, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to (inherits the sampling default).                                                                         |
| `easingBake` (TypeScript, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `smoothing` (TypeScript, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds (inherits the sampling or generate time step, default `16`).                                                     |
| `tolerance` (TypeScript, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## RuntimeObjectLookupRequest {#RuntimeObjectLookupRequest}

A generic object lookup request against a scene or the generator runtime.

| Name                                                                 | Type                                                 | Required | Description                                             |
| -------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)     | `integer` \| `null`                                  |          | The object index to look up.                            |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)       | `string` \| `null`                                   |          | The object name to look up.                             |
| `scene` (TypeScript, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null` |          | The target scene, when looking inside a scene value.    |
| `scene3d` (TypeScript, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null` |          | The target 3D scene, when looking inside a scene value. |
