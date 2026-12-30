---
title: Models · S
outline: [2]
---

# Models · S

## SampleConfigureRequest {#SampleConfigureRequest}

Set a sample's static configuration: export flag and in/out points (a
sample playing outside them is dropped from output).

| Name                                                                                                        | Type                                                         | Required | Description                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++) | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them). Either point of a pair may be left open: it then runs to the first or last command. Pairs are resolved into ordered, merged timespans. |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                           | `boolean` \| `null`                                          |          | Whether the sample is excluded from output.                                                                                                                                                                                                    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `integer`                                                    | yes      | The layer handle.                                                                                                                                                                                                                              |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go)                             | `integer`                                                    | yes      | The sample handle.                                                                                                                                                                                                                             |

## SampleExcludeRequest {#SampleExcludeRequest}

Set a sample's excluded flag.

| Name                                                                              | Type      | Required | Description                                 |
| --------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean` | yes      | Whether the sample is excluded from output. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | `integer` | yes      | The layer handle.                           |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go)   | `integer` | yes      | The sample handle.                          |

## SampleHandle {#SampleHandle}

A stable handle to a sound sample in a runtime's storyboard.

| Name                                                                            | Type      | Required | Description                          |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer index the sample lives on. |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go) | `integer` | yes      | The sample index within its layer.   |

## SampleHandleRequest {#SampleHandleRequest}

A sound-sample handle pair.

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go) | `integer` | yes      | The sample handle. |

## SampleInfo {#SampleInfo}

A sound sample's state and identity.

Inherits [StoryboardSample](/reference/sdk/models/s#StoryboardSample).

| Name                                                                                                        | Type                                               | Required | Description                                                                                                                                                                       |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                           | `boolean`                                          | yes      | Whether the sample is excluded from output.                                                                                                                                       |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`                                           | yes      | The sample path (relative to the mapset).                                                                                                                                         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                 | `number`                                           | yes      | The sample time in milliseconds.                                                                                                                                                  |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                             | `number`                                           | yes      | The sample volume (`0..=100`).                                                                                                                                                    |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++) | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] | yes      | The effective active timespans: the configured in/out pairs resolved into ordered, merged spans, with open points filled by the sample's time (one span at it when none are set). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `integer`                                          | yes      | The layer index the sample lives on.                                                                                                                                              |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go)                             | `integer`                                          | yes      | The sample index within its layer.                                                                                                                                                |

## SampleSet {#SampleSet}

An osu! hit-sample set.

One of `"None"`, `"Normal"`, `"Soft"`, `"Drum"`.

## SamplesResult {#SamplesResult}

A list of sound samples on a layer.

| Name                                                                              | Type                                               | Required | Description                     |
| --------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------- |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go) | [SampleInfo](/reference/sdk/models/s#SampleInfo)[] | yes      | The samples, in creation order. |

## SampleWriteOsbRequest {#SampleWriteOsbRequest}

Write one sample to its `.osb` text line with writer settings.

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                        | `integer`                                                          | yes      | The layer handle.                |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go)                                      | `integer`                                                          | yes      | The sample handle.               |

## SamplingAlgorithm {#SamplingAlgorithm}

How sampled keyframes are reduced to commands.

One of `"Raw"`, `"DouglasPeucker"`, `"Visvalingam"`, `"Optimal"`, `"EasingFit"`.

## SamplingColorRequest {#SamplingColorRequest}

Create or configure the sampling of generated `color` commands.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [ColorSampling](/reference/sdk/models/c#ColorSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## SamplingFadeRequest {#SamplingFadeRequest}

Create or configure the sampling of generated `fade` commands.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [FadeSampling](/reference/sdk/models/f#FadeSampling) \| `null`           |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## SamplingMode {#SamplingMode}

Sampling mode for a rendered sprite in After Effects.

One of `"draft"`, `"bilinear"`, `"bicubic"`.

## SamplingMoveRequest {#SamplingMoveRequest}

Create or configure the sampling of generated `move` commands.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [MoveSampling](/reference/sdk/models/m#MoveSampling) \| `null`           |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## SamplingMoveXRequest {#SamplingMoveXRequest}

Create or configure the sampling of generated `moveX` commands.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [MoveXSampling](/reference/sdk/models/m#MoveXSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## SamplingMoveYRequest {#SamplingMoveYRequest}

Create or configure the sampling of generated `moveY` commands.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [MoveYSampling](/reference/sdk/models/m#MoveYSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## SamplingRequest {#SamplingRequest}

Create or configure the sampling of every generated command kind.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                   |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------- |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The default reduction algorithm for every kind.                               |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [ColorSampling](/reference/sdk/models/c#ColorSampling) \| `null`         |          | `color` sampling.                                                             |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | The default decimal places for every kind.                                    |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts selected easings into sampled linear commands (disabled by default). |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | The default end threshold (ms before the last keyframe kept as sampled).      |
| `fade` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fade` (C#, Go)                                          | [FadeSampling](/reference/sdk/models/f#FadeSampling) \| `null`           |          | `fade` sampling.                                                              |
| `move` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Move` (C#, Go)                                          | [MoveSampling](/reference/sdk/models/m#MoveSampling) \| `null`           |          | `move` sampling.                                                              |
| `moveX` (TypeScript, WebAssembly, Java, Python) · `MoveX` (C#, Go) · `move_x` (Rust, C++)                            | [MoveXSampling](/reference/sdk/models/m#MoveXSampling) \| `null`         |          | `moveX` sampling.                                                             |
| `moveY` (TypeScript, WebAssembly, Java, Python) · `MoveY` (C#, Go) · `move_y` (Rust, C++)                            | [MoveYSampling](/reference/sdk/models/m#MoveYSampling) \| `null`         |          | `moveY` sampling.                                                             |
| `rotate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotate` (C#, Go)                                      | [RotateSampling](/reference/sdk/models/r#RotateSampling) \| `null`       |          | `rotate` sampling.                                                            |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [CommandSampling](/reference/sdk/models/c#CommandSampling) \| `null`     |          | A sampling value to start from; the other fields override it.                 |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [ScaleSampling](/reference/sdk/models/s#ScaleSampling) \| `null`         |          | `scale` sampling.                                                             |
| `scaleVec` (TypeScript, WebAssembly, Java, Python) · `ScaleVec` (C#, Go) · `scale_vec` (Rust, C++)                   | [ScaleVecSampling](/reference/sdk/models/s#ScaleVecSampling) \| `null`   |          | `scaleVec` sampling.                                                          |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | The default jitter smoothing for every kind (off by default).                 |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | The default start threshold (ms from the first keyframe kept as sampled).     |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | The default start and end threshold (ms kept as sampled) for every kind.      |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The default sample step in milliseconds for every kind.                       |

## SamplingRotateRequest {#SamplingRotateRequest}

Create or configure the sampling of generated `rotate` commands.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [RotateSampling](/reference/sdk/models/r#RotateSampling) \| `null`       |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## SamplingScaleRequest {#SamplingScaleRequest}

Create or configure the sampling of generated `scale` commands.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [ScaleSampling](/reference/sdk/models/s#ScaleSampling) \| `null`         |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## SamplingScaleVecRequest {#SamplingScaleVecRequest}

Create or configure the sampling of generated `scaleVec` commands.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm.                                                                                                                         |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places each value is rounded to.                                                                                                         |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts easings into sampled linear commands (disabled by default).                                                                             |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (not reduced).                                                                             |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [ScaleVecSampling](/reference/sdk/models/s#ScaleVecSampling) \| `null`   |          | A sampling value to start from; the other fields override it.                                                                                    |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Removes jitter before reducing (inherits the sampling default; off by default).                                                                  |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (not reduced).                                                                              |
| `threshold` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Threshold` (C#, Go)                                | `number` \| `null`                                                       |          | Milliseconds at the start of the command set kept as sampled (not reduced); sets both thresholds when `startThreshold`/`endThreshold` are unset. |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | The sample step in milliseconds.                                                                                                                 |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced command may have, in this kind's units.                                                                              |

## ScalarResult {#ScalarResult}

A single scalar value.

| Name                                                                          | Type     | Required | Description           |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The resulting scalar. |

## ScaleSampling {#ScaleSampling}

Sampling for generated uniform `scale` commands; tolerance in scale units
(default `0.001`).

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

## ScaleVecSampling {#ScaleVecSampling}

Sampling for generated per-axis `scaleVec` commands; tolerance in scale
units (default `0.001`).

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

## Scene {#Scene}

A 2D-or-3D scene value. Exactly one field is expected.

| Name                                                                              | Type                                                 | Required | Description |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------- |
| `scene2d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene2d` (C#, Go) | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null` |          | A 2D scene. |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null` |          | A 3D scene. |

## Scene2d {#Scene2d}

A plain 2D scene: a node tree, timelines and a time range. Cameras belong to
worlds, never scenes.

| Name                                                                                                  | Type                                                         | Required | Description                                                                                                                        |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`                                           |          | The bake end time in milliseconds.                                                                                                 |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                         | `integer` \| `null`                                          |          | The scene's selection index. The active scene is the active scene with the largest index (the list position is used when omitted). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string` \| `null`                                           |          | A label for debugging.                                                                                                             |
| `root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Root` (C#, Go)                           | [Node2d](/reference/sdk/models/n#Node2d)                     |          | The root node.                                                                                                                     |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number` \| `null`                                           |          | The bake start time in milliseconds.                                                                                               |
| `timelines` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timelines` (C#, Go)                 | [TimelineContext](/reference/sdk/models/t#TimelineContext)[] |          | Timelines hosted by this scene (the only valid hosts are worlds, scenes and timelines).                                            |

## Scene2dAddChildrenRequest {#Scene2dAddChildrenRequest}

A `Scene2d.addChildren` request: append several children to a scene's root.

| Name                                                                                | Type                                                 | Required | Description                                                                 |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node2dChild](/reference/sdk/models/n#Node2dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)       | [Scene2d](/reference/sdk/models/s#Scene2d)           | yes      | The scene to update.                                                        |

## Scene2dAddChildRequest {#Scene2dAddChildRequest}

A `Scene2d.addChild` request: append a child node, sprite or group to a
scene's root.

| Name                                                                          | Type                                               | Required | Description                                                            |
| ----------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go) | [Node2dChild](/reference/sdk/models/n#Node2dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene2d](/reference/sdk/models/s#Scene2d)         | yes      | The scene to update.                                                   |

## Scene2dAddTimelineRequest {#Scene2dAddTimelineRequest}

Wire request for `Scene2d.addTimeline` with its payload fields.

| Name                                                                                | Type                                                       | Required | Description          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)       | [Scene2d](/reference/sdk/models/s#Scene2d)                 | yes      | The scene to update. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to add. |

## Scene2dConfigureRequest {#Scene2dConfigureRequest}

Set a 2D scene's static configuration and return its information.

Inherits [Object2dConfiguration](/reference/sdk/models/o#Object2dConfiguration).

| Name                                                                                                                                       | Type                                                               | Required | Description                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null`       |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                                 |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] \| `null` |          | Depth-of-field fallback textures.                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[] \| `null`               |          | The effects applied to this object and its descendants.                                                                                                                                                                                   |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                                |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`             |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] \| `null` |          | Level-of-detail fallback textures.                                                                                                                                                                                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                                 |          | A label for debugging.                                                                                                                                                                                                                    |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)                                                              | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null`               |          |                                                                                                                                                                                                                                           |

## Scene2dCreateNodeRequest {#Scene2dCreateNodeRequest}

A `Scene2d.createNode` request: an empty group node.

| Name                                                                                                        | Type                                                   | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An existing storyboard layer handle to bind the node to.                 |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | A label for debugging.                                                   |

## Scene2dGenerateRequest {#Scene2dGenerateRequest}

A `Scene2d.generate` request: a plain 2D scene.

| Name                                                                          | Type                                       | Required | Description   |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | [Scene2d](/reference/sdk/models/s#Scene2d) | yes      | The 2D scene. |

## Scene2dInfo {#Scene2dInfo}

Identity information for a 2D scene.

Inherits [Object2dInfo](/reference/sdk/models/o#Object2dInfo).

| Name                                                                                                                                       | Type                                                       | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object2dInfo](/reference/sdk/models/o#Object2dInfo)[]     |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                   |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                  |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                  | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`     |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                         |          | A label for debugging.                                                  |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number` \| `null`                                         |          | The bake end time in milliseconds.                                      |
| `root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Root` (C#, Go)                                                                | [Node2dInfo](/reference/sdk/models/n#Node2dInfo) \| `null` |          |                                                                         |
| `sceneIndex` (TypeScript, WebAssembly, Java, Python) · `SceneIndex` (C#, Go) · `scene_index` (Rust, C++)                                   | `integer` \| `null`                                        |          | The scene selection index.                                              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number` \| `null`                                         |          | The bake start time in milliseconds.                                    |
| `timelineCount` (TypeScript, WebAssembly, Java, Python) · `TimelineCount` (C#, Go) · `timeline_count` (Rust, C++)                          | `integer`                                                  |          | The number of hosted timelines.                                         |

## Scene2dRequest {#Scene2dRequest}

A 2D scene value request.

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene2d](/reference/sdk/models/s#Scene2d) | yes      | The 2D scene to inspect. |

## Scene2dState {#Scene2dState}

Sampled state of a 2D scene.

Inherits [Object2dState](/reference/sdk/models/o#Object2dState).

| Name                                                                                                        | Type                                       | Required | Description                                     |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2) |          | Sampled anchor offset.                          |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                               | [Color4](/reference/sdk/models/c#Color4)   |          | Sampled tint.                                   |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++) | `boolean`                                  |          | Whether depth-of-field processing is disabled.  |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)          | `integer`                                  |          | The active depth-of-field level.                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++) | `boolean`                                  |          | Whether level-of-detail processing is disabled. |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)          | `integer`                                  |          | The active level-of-detail level.               |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                           | `number`                                   |          | Sampled opacity.                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2) |          | Sampled translation.                            |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                         | `number`                                   |          | Sampled rotation in radians.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                               | [Vector2](/reference/sdk/models/v#Vector2) |          | Sampled per-axis scale.                         |

## Scene2dStateRequest {#Scene2dStateRequest}

A 2D scene sampling request.

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene2d](/reference/sdk/models/s#Scene2d) | yes      | The 2D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

## Scene2dTimeRangeRequest {#Scene2dTimeRangeRequest}

A `Scene2d.timeRange` request: read a scene's keyframed span.

| Name                                                                          | Type                                       | Required | Description           |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene2d](/reference/sdk/models/s#Scene2d) | yes      | The scene to inspect. |

## Scene2dTimeRangeResult {#Scene2dTimeRangeResult}

A scene's keyframed time span (`None` when the scene has no keys).

| Name                                                                          | Type               | Required | Description                 |
| ----------------------------------------------------------------------------- | ------------------ | -------- | --------------------------- |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)     | `number` \| `null` |          | The latest keyframe time.   |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go) | `number` \| `null` |          | The earliest keyframe time. |

## Scene3d {#Scene3d}

A plain 3D scene: nodes, timelines and bake options. Cameras and their clip
planes belong to worlds, never scenes.

| Name                                                                                  | Type                                                         | Required | Description                                                                                                                        |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)         | `integer` \| `null`                                          |          | The scene's selection index. The active scene is the active scene with the largest index (the list position is used when omitted). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)           | `string` \| `null`                                           |          | A label for debugging.                                                                                                             |
| `nodes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Nodes` (C#, Go)         | [Node3d](/reference/sdk/models/n#Node3d)[]                   | yes      | The root nodes.                                                                                                                    |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)     | [BakeOptions](/reference/sdk/models/b#BakeOptions)           |          | The bake options.                                                                                                                  |
| `timelines` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timelines` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext)[] |          | Timelines hosted by this scene.                                                                                                    |

## Scene3dAddChildrenRequest {#Scene3dAddChildrenRequest}

A `Scene3d.addChildren` request: append several children to a scene's root list.

| Name                                                                                | Type                                                 | Required | Description                                                                 |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node3dChild](/reference/sdk/models/n#Node3dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)       | [Scene3d](/reference/sdk/models/s#Scene3d)           | yes      | The scene to update.                                                        |

## Scene3dAddChildRequest {#Scene3dAddChildRequest}

A `Scene3d.addChild` request: append a child node, sprite or group to a
scene's root list.

| Name                                                                          | Type                                               | Required | Description                                                            |
| ----------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go) | [Node3dChild](/reference/sdk/models/n#Node3dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d)         | yes      | The scene to update.                                                   |

## Scene3dAddTimelineRequest {#Scene3dAddTimelineRequest}

Wire request for `Scene3d.addTimeline` with its payload fields.

| Name                                                                                | Type                                                       | Required | Description          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)       | [Scene3d](/reference/sdk/models/s#Scene3d)                 | yes      | The scene to update. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to add. |

## Scene3dConfigureRequest {#Scene3dConfigureRequest}

Set a 3D scene's static configuration and return its information.

Inherits [Object3dConfiguration](/reference/sdk/models/o#Object3dConfiguration).

| Name                                                                                                                                       | Type                                                               | Required | Description                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null`       |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                                 |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] \| `null` |          | Depth-of-field fallback textures.                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[] \| `null`               |          | The effects applied to this object and its descendants.                                                                                                                                                                                   |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                                |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`             |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] \| `null` |          | Level-of-detail fallback textures.                                                                                                                                                                                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                                 |          | A label for debugging.                                                                                                                                                                                                                    |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)                                                              | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null`               |          |                                                                                                                                                                                                                                           |

## Scene3dGenerateRequest {#Scene3dGenerateRequest}

A `Scene3d.generate` request: a plain 3D scene.

| Name                                                                          | Type                                       | Required | Description   |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene. |

## Scene3dInfo {#Scene3dInfo}

Identity information for a 3D scene.

Inherits [Object3dInfo](/reference/sdk/models/o#Object3dInfo).

| Name                                                                                                                                       | Type                                                   | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------ | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object3dInfo](/reference/sdk/models/o#Object3dInfo)[] |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                               |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                              |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                              | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                     |          | A label for debugging.                                                  |
| `nodes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Nodes` (C#, Go)                                                              | [Node3dInfo](/reference/sdk/models/n#Node3dInfo)[]     |          | The root node information.                                              |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)                                                          | [BakeOptions](/reference/sdk/models/b#BakeOptions)     |          | The bake options.                                                       |
| `sceneIndex` (TypeScript, WebAssembly, Java, Python) · `SceneIndex` (C#, Go) · `scene_index` (Rust, C++)                                   | `integer` \| `null`                                    |          | The scene selection index.                                              |
| `timelineCount` (TypeScript, WebAssembly, Java, Python) · `TimelineCount` (C#, Go) · `timeline_count` (Rust, C++)                          | `integer`                                              |          | The number of hosted timelines.                                         |

## Scene3dRequest {#Scene3dRequest}

A 3D scene value request.

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to inspect. |

## Scene3dState {#Scene3dState}

Sampled state of a 3D scene.

Inherits [Object3dState](/reference/sdk/models/o#Object3dState).

| Name                                                                                                                 | Type                                       | Required | Description                                                           |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [Color4](/reference/sdk/models/c#Color4)   |          | The inherited tint.                                                   |
| `determinant` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Determinant` (C#, Go)                            | `number`                                   |          | The world-transform determinant (negative means mirrored).            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)          | `boolean`                                  |          | Whether depth-of-field processing is disabled.                        |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                   | `integer`                                  |          | The active depth-of-field level.                                      |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)          | `boolean`                                  |          | Whether level-of-detail processing is disabled.                       |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                   | `integer`                                  |          | The active level-of-detail level.                                     |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                    | `number`                                   |          | The inherited opacity.                                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3) |          | Sampled local position.                                               |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3) |          | Sampled local Euler rotation.                                         |
| `rotationBefore` (TypeScript, WebAssembly, Java, Python) · `RotationBefore` (C#, Go) · `rotation_before` (Rust, C++) | [Vector3](/reference/sdk/models/v#Vector3) |          | Accumulated Euler rotation sampled one frame earlier (`time - 33.3`). |
| `rotationXyz` (TypeScript, WebAssembly, Java, Python) · `RotationXyz` (C#, Go) · `rotation_xyz` (Rust, C++)          | [Vector3](/reference/sdk/models/v#Vector3) |          | Accumulated Euler rotation in radians.                                |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [Vector3](/reference/sdk/models/v#Vector3) |          | Sampled local scale.                                                  |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                          | `number`                                   |          | The sample time in milliseconds.                                      |
| `worldTransform` (TypeScript, WebAssembly, Java, Python) · `WorldTransform` (C#, Go) · `world_transform` (Rust, C++) | [Matrix4](/reference/sdk/models/m#Matrix4) |          | The accumulated world transform.                                      |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                         | `number`                                   |          | Accumulated painter's-algorithm depth.                                |

## Scene3dStateRequest {#Scene3dStateRequest}

A 3D scene sampling request.

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

## Scene3dTimeRangeRequest {#Scene3dTimeRangeRequest}

A `Scene3d.timeRange` request: read a scene's keyframed span.

| Name                                                                          | Type                                       | Required | Description           |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The scene to inspect. |

## Scene3dTimeRangeResult {#Scene3dTimeRangeResult}

A scene's keyframed time span (`None` when the scene has no keys).

| Name                                                                          | Type               | Required | Description                 |
| ----------------------------------------------------------------------------- | ------------------ | -------- | --------------------------- |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)     | `number` \| `null` |          | The latest keyframe time.   |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go) | `number` \| `null` |          | The earliest keyframe time. |

## SceneCamera3dCreateRequest {#SceneCamera3dCreateRequest}

A 3D scene camera factory request.

| Name                                                                                  | Type                                                                   | Required | Description                                         |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | --------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)         | `integer` \| `null`                                                    |          | An optional camera selection index.                 |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)           | [Camera3dKind](/reference/sdk/models/c#Camera3dKind) \| `null`         |          | The 3D projection kind.                             |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)           | `string` \| `null`                                                     |          | An optional camera name.                            |
| `occlusion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Occlusion` (C#, Go) | [OcclusionOptions](/reference/sdk/models/o#OcclusionOptions) \| `null` |          | Occlusion culling / hidden-surface removal options. |

## SceneCameraCreateRequest {#SceneCameraCreateRequest}

A 2D scene camera factory request.

| Name                                                                          | Type                | Required | Description                         |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | An optional camera selection index. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | An optional camera name.            |

## SceneCameraLookupRequest {#SceneCameraLookupRequest}

A scene camera lookup request.

| Name                                                                              | Type                                                 | Required | Description                  |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)     | `integer` \| `null`                                  |          | The camera index to look up. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)       | `string` \| `null`                                   |          | The camera name to look up.  |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null` |          | The target scene.            |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null` |          | The target 3D scene.         |

## SceneCameraValue {#SceneCameraValue}

A 2D-or-3D camera value.

| Name                                                                                | Type                                                   | Required | Description  |
| ----------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------ |
| `camera2d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera2d` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) \| `null` |          | A 2D camera. |
| `camera3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera3d` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) \| `null` |          | A 3D camera. |

## SceneCreateRequest {#SceneCreateRequest}

A `Generator.createScene2d` / `createScene3d` request: optional scene metadata.

| Name                                                                          | Type                | Required | Description                                   |
| ----------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | An optional scene selection index.            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | An optional scene name for generator lookups. |

## SceneGenerateRequest {#SceneGenerateRequest}

A `Generator.generateScene` request: the scene to bake.

| Name                                                                              | Type                                                                 | Required | Description                                                                                                                         |
| --------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null` |          | The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`. |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene](/reference/sdk/models/s#Scene)                               | yes      | The 2D or 3D scene.                                                                                                                 |

## SceneListResult {#SceneListResult}

A list of scenes stored in the generator runtime or a world.

| Name                                                                            | Type                                     | Required | Description      |
| ------------------------------------------------------------------------------- | ---------------------------------------- | -------- | ---------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)   | `integer`                                | yes      | The scene count. |
| `scenes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scenes` (C#, Go) | [Scene](/reference/sdk/models/s#Scene)[] | yes      | The scenes.      |

## SceneTargetRequest {#SceneTargetRequest}

A scene object factory request with a target scene.

| Name                                                                              | Type                                                   | Required | Description              |
| --------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | An optional layer.       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)       | `string` \| `null`                                     |          | An optional object name. |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null`   |          | The target scene.        |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null`   |          | The target 3D scene.     |

## ScriptgenAeBrewRequest {#ScriptgenAeBrewRequest}

`Scriptgen.aebrew`: the objects come from `storyboard` or from baking `project`.

| Name                                                                                    | Type                                                                         | Required | Description                                                            |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `bake` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bake` (C#, Go)             | [AeStoryboardOptions](/reference/sdk/models/a#AeStoryboardOptions) \| `null` |          | The baking options for `project`.                                      |
| `generate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Generate` (C#, Go)     | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null`         |          | Generate options applied to `project`'s keyframes before baking.       |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [AeBrewScriptOptions](/reference/sdk/models/a#AeBrewScriptOptions) \| `null` |          | The script options.                                                    |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)       | [AeProject](/reference/sdk/models/a#AeProject) \| `null`                     |          | The After Effects project to bake (used when `storyboard` is omitted). |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null`                   |          | The storyboard to mirror.                                              |

## ScriptgenSdkRequest {#ScriptgenSdkRequest}

`Scriptgen.sdk`.

| Name                                                                                | Type                                               | Required | Description                                                |
| ----------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------- |
| `language` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Language` (C#, Go) | [SdkLanguage](/reference/sdk/models/s#SdkLanguage) |          | The language to emit.                                      |
| `module` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Module` (C#, Go)     | `string` \| `null`                                 |          | The module (class/constant) name (`AeProject` by default). |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)   | [AeProject](/reference/sdk/models/a#AeProject)     | yes      | The After Effects project.                                 |

## ScriptgenStorybrewRequest {#ScriptgenStorybrewRequest}

`Scriptgen.storybrew`: the objects come from `storyboard` (one `Storyboard`
composition) or from baking `project` (one source file per composition).

| Name                                                                                    | Type                                                                               | Required | Description                                                            |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `bake` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bake` (C#, Go)             | [AeStoryboardOptions](/reference/sdk/models/a#AeStoryboardOptions) \| `null`       |          | The baking options for `project`.                                      |
| `generate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Generate` (C#, Go)     | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null`               |          | Generate options applied to `project`'s keyframes before baking.       |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [StorybrewScriptOptions](/reference/sdk/models/s#StorybrewScriptOptions) \| `null` |          | The script options.                                                    |
| `project` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project` (C#, Go)       | [AeProject](/reference/sdk/models/a#AeProject) \| `null`                           |          | The After Effects project to bake (used when `storyboard` is omitted). |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null`                         |          | The storyboard to mirror.                                              |

## SdkLanguage {#SdkLanguage}

A language [`sdk_accessors`] can emit.

One of `"typescript"`, `"csharp"`, `"python"`.

## SeedResult {#SeedResult}

A deterministic RNG seed value.

| Name                                                                        | Type      | Required | Description   |
| --------------------------------------------------------------------------- | --------- | -------- | ------------- |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go) | `integer` | yes      | The RNG seed. |

## Shape {#Shape}

A shape to draw.

| Name                                                                                                                           | Type                                                                   | Required | Description                                                      |
| ------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------- | -------- | ---------------------------------------------------------------- |
| `booleanOperation` (TypeScript, WebAssembly, Java, Python) · `BooleanOperation` (C#, Go) · `boolean_operation` (Rust, C++)     | [BooleanOperation](/reference/sdk/models/b#BooleanOperation) \| `null` |          | The operation used to combine `points` with `clip`.              |
| `cap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cap` (C#, Go)                                                      | [LineCap](/reference/sdk/models/l#LineCap) \| `null`                   |          | The stroke end cap (default `butt`).                             |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go)                                                | [Vector2](/reference/sdk/models/v#Vector2)                             | yes      | The centre (rect/rounded-rect/ellipse/circle/text).              |
| `clip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Clip` (C#, Go)                                                    | [Vector2](/reference/sdk/models/v#Vector2)[] \| `null`                 |          | A polygon to combine with `points` before drawing.               |
| `cornerRadius` (TypeScript, WebAssembly, Java, Python) · `CornerRadius` (C#, Go) · `corner_radius` (Rust, C++)                 | `number` \| `null`                                                     |          | The corner radius for a rounded rectangle.                       |
| `curveKind` (TypeScript, WebAssembly, Java, Python) · `CurveKind` (C#, Go) · `curve_kind` (Rust, C++)                          | [CurveKind](/reference/sdk/models/c#CurveKind) \| `null`               |          | How a `Path`'s points are joined (default `catmullRom`).         |
| `dash` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dash` (C#, Go)                                                    | `number`[] \| `null`                                                   |          | A dash pattern as `[dash, gap]` lengths.                         |
| `dashOffset` (TypeScript, WebAssembly, Java, Python) · `DashOffset` (C#, Go) · `dash_offset` (Rust, C++)                       | `number` \| `null`                                                     |          | Dash pattern offset in pixels (default `0`).                     |
| `fill` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fill` (C#, Go)                                                    | [RgbaColor](/reference/sdk/models/r#RgbaColor) \| `null`               |          | The fill colour.                                                 |
| `fillGradient` (TypeScript, WebAssembly, Java, Python) · `FillGradient` (C#, Go) · `fill_gradient` (Rust, C++)                 | [LinearGradient](/reference/sdk/models/l#LinearGradient) \| `null`     |          | A linear-gradient fill; overrides `fill`.                        |
| `fillMultiGradient` (TypeScript, WebAssembly, Java, Python) · `FillMultiGradient` (C#, Go) · `fill_multi_gradient` (Rust, C++) | [GradientFill](/reference/sdk/models/g#GradientFill) \| `null`         |          | A multi-stop linear/radial gradient fill; highest fill priority. |
| `fillPattern` (TypeScript, WebAssembly, Java, Python) · `FillPattern` (C#, Go) · `fill_pattern` (Rust, C++)                    | [PatternFill](/reference/sdk/models/p#PatternFill) \| `null`           |          | A pattern fill; overrides `fill`.                                |
| `fillRule` (TypeScript, WebAssembly, Java, Python) · `FillRule` (C#, Go) · `fill_rule` (Rust, C++)                             | [FillRule](/reference/sdk/models/f#FillRule) \| `null`                 |          | How multiple contours are filled (default `nonZero`).            |
| `join` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Join` (C#, Go)                                                    | [LineJoin](/reference/sdk/models/l#LineJoin) \| `null`                 |          | The stroke corner join (default `miter`).                        |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                                                    | [ShapeKind](/reference/sdk/models/s#ShapeKind)                         | yes      | The shape kind.                                                  |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                | [Vector2](/reference/sdk/models/v#Vector2)[] \| `null`                 |          | Explicit points (line endpoints, polygon/path vertices).         |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                                    | [Vector2](/reference/sdk/models/v#Vector2)                             | yes      | The size (width and height; a circle's diameter is `size.x`).    |
| `stroke` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stroke` (C#, Go)                                                | [RgbaColor](/reference/sdk/models/r#RgbaColor) \| `null`               |          | The stroke colour.                                               |
| `strokeTaper` (TypeScript, WebAssembly, Java, Python) · `StrokeTaper` (C#, Go) · `stroke_taper` (Rust, C++)                    | [StrokeTaper](/reference/sdk/models/s#StrokeTaper) \| `null`           |          | A variable stroke taper/wave profile.                            |
| `strokeWidth` (TypeScript, WebAssembly, Java, Python) · `StrokeWidth` (C#, Go) · `stroke_width` (Rust, C++)                    | `number` \| `null`                                                     |          | The stroke width in pixels (default `1`).                        |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                                    | `string` \| `null`                                                     |          | The text payload for a `Text` shape.                             |

## ShapeKind {#ShapeKind}

A primitive shape kind.

One of `"Rect"`, `"RoundedRect"`, `"Ellipse"`, `"Circle"`, `"Line"`, `"Polygon"`, `"Path"`, `"Text"`.

## ShapePatternKind {#ShapePatternKind}

The repeating pattern kinds that can fill a shape.

One of `"Checker"`, `"Grid"`, `"Dots"`, `"Stripes"`.

## SimplifyRequest {#SimplifyRequest}

A Douglas-Peucker simplification request.

| Name                                                                                  | Type                                         | Required | Description                     |
| ------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------- |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2)[] | yes      | The polyline to simplify.       |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go) | `number`                                     | yes      | The maximum deviation to allow. |

## SliderCurveType {#SliderCurveType}

A slider's curve type in `.osu` beatmap data.

One of `"linear"`, `"bezier"`, `"catmull"`, `"perfect"`.

## SliderData {#SliderData}

The geometry a slider needs to be written back to `.osu`.

| Name                                                                                                                 | Type                                                       | Required | Description                                                                                                                                                                                |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `controlPoints` (TypeScript, WebAssembly, Java, Python) · `ControlPoints` (C#, Go) · `control_points` (Rust, C++)    | [Vector2](/reference/sdk/models/v#Vector2)[]               | yes      | The control points, relative to the object's start position. The first point is the implicit `(0, 0)` slider start.                                                                        |
| `curveType` (TypeScript, WebAssembly, Java, Python) · `CurveType` (C#, Go) · `curve_type` (Rust, C++)                | [SliderCurveType](/reference/sdk/models/s#SliderCurveType) | yes      | The first segment's curve type.                                                                                                                                                            |
| `pixelLength` (TypeScript, WebAssembly, Java, Python) · `PixelLength` (C#, Go) · `pixel_length` (Rust, C++)          | `number`                                                   | yes      | The pixel length.                                                                                                                                                                          |
| `repeatCount` (TypeScript, WebAssembly, Java, Python) · `RepeatCount` (C#, Go) · `repeat_count` (Rust, C++)          | `integer`                                                  | yes      | The number of repeats after the initial slide.                                                                                                                                             |
| `repeats` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Repeats` (C#, Go)                                    | `integer`                                                  | yes      | The number of slides (osu! `slides`).                                                                                                                                                      |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go)                                  | [SliderSegment](/reference/sdk/models/s#SliderSegment)[]   |          | The explicit per-segment curve-type descriptors in path order. Always starts at index `0`; a new entry marks a shared control point where the next segment starts with its own curve type. |
| `tipPosition` (TypeScript, WebAssembly, Java, Python) · `TipPosition` (C#, Go) · `tip_position` (Rust, C++)          | [Vector2](/reference/sdk/models/v#Vector2)                 | yes      | The final slider tip position.                                                                                                                                                             |
| `travelCount` (TypeScript, WebAssembly, Java, Python) · `TravelCount` (C#, Go) · `travel_count` (Rust, C++)          | `integer`                                                  | yes      | The number of slider travel segments.                                                                                                                                                      |
| `travelDuration` (TypeScript, WebAssembly, Java, Python) · `TravelDuration` (C#, Go) · `travel_duration` (Rust, C++) | `number`                                                   | yes      | The duration of one travel segment in milliseconds.                                                                                                                                        |

## SliderSegment {#SliderSegment}

One curve-type segment of a slider path.

| Name                                                                                                     | Type                                                       | Required | Description                                                                                                                |
| -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------- |
| `curveType` (TypeScript, WebAssembly, Java, Python) · `CurveType` (C#, Go) · `curve_type` (Rust, C++)    | [SliderCurveType](/reference/sdk/models/s#SliderCurveType) | yes      | The segment's curve type.                                                                                                  |
| `startIndex` (TypeScript, WebAssembly, Java, Python) · `StartIndex` (C#, Go) · `start_index` (Rust, C++) | `integer`                                                  | yes      | Index into `controlPoints` where this segment begins (the segment runs through the next segment's start index, inclusive). |

## SorterType {#SorterType}

How a 3D node's children are sorted during traversal.

One of `"default"`, `"byIndex"`, `"byIndexReversed"`, `"first2dThen3d"`, `"first3dThen2d"`.

## Sprite2d {#Sprite2d}

A sprite leaf inside a 2D scene.

| Name                                                                                                        | Type                                                             | Required | Description                                                   |
| ----------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------------------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                         | `boolean` \| `null`                                              |          | Whether the sprite composites additively.                     |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                         | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] |          | The sprite's command list.                                    |
| `frameDelay` (TypeScript, WebAssembly, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++)    | `number` \| `null`                                               |          | Delay between animation frames in milliseconds.               |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)                             | `integer` \| `null`                                              |          | The number of animation frames, when this sprite is animated. |
| `loopType` (TypeScript, WebAssembly, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)          | [OsbLoopType](/reference/sdk/models/o#OsbLoopType) \| `null`     |          | How the animation loops.                                      |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)                   | yes      | The sprite anchor origin.                                     |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                         | yes      | The texture path (relative to the mapset).                    |

## Sprite2dConfigureRequest {#Sprite2dConfigureRequest}

Set a 2D sprite's static configuration (the node configuration plus its texture).

Inherits [Node2dConfigureRequest](/reference/sdk/models/n#Node2dConfigureRequest) → [Object2dConfigureRequest](/reference/sdk/models/o#Object2dConfigureRequest) → [Object2dConfiguration](/reference/sdk/models/o#Object2dConfiguration).

Derived models: [Animation2dConfigureRequest](/reference/sdk/models/a#Animation2dConfigureRequest), [Line2dConfigureRequest](/reference/sdk/models/l#Line2dConfigureRequest), [Mesh2dConfigureRequest](/reference/sdk/models/m#Mesh2dConfigureRequest), [Triangle2dConfigureRequest](/reference/sdk/models/t#Triangle2dConfigureRequest).

| Name                                                                                                                                       | Type                                                               | Required | Description                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null`       |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                                 |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] \| `null` |          | Depth-of-field fallback textures.                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[] \| `null`               |          | The effects applied to this object and its descendants.                                                                                                                                                                                   |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                                |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`             |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] \| `null` |          | Level-of-detail fallback textures.                                                                                                                                                                                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                                 |          | A label for debugging.                                                                                                                                                                                                                    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                            | [Object2d](/reference/sdk/models/o#Object2d) \| `null`             |          |                                                                                                                                                                                                                                           |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null`           |          |                                                                                                                                                                                                                                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                                 |          | The sprite texture path.                                                                                                                                                                                                                  |

## Sprite2dCreateRequest {#Sprite2dCreateRequest}

Create a 2D sprite node value.

Derived models: [Layer2dSpriteCreateRequest](/reference/sdk/models/l#Layer2dSpriteCreateRequest).

| Name                                                                                                        | Type                                                         | Required | Description                                         |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | --------------------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                         | `boolean` \| `null`                                          |          | Whether the sprite composites additively.           |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++) | `boolean`                                                    |          | Whether depth-of-field fallbacks are disabled.      |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)          | `integer`                                                    |          | The active depth-of-field level.                    |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)    | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]     |          | Depth-of-field fallback textures.                   |
| `frameDelay` (TypeScript, WebAssembly, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++)    | `number` \| `null`                                           |          | Optional animation frame delay in milliseconds.     |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)                             | `integer` \| `null`                                          |          | Optional animation frame count.                     |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++) | `boolean`                                                    |          | Whether level-of-detail fallbacks are disabled.     |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)          | `integer`                                                    |          | The active level-of-detail level.                   |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)    | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]     |          | Level-of-detail fallback textures.                  |
| `loopType` (TypeScript, WebAssembly, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)          | [OsbLoopType](/reference/sdk/models/o#OsbLoopType) \| `null` |          | Optional animation loop mode.                       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                           |          | An optional sprite node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null`     |          | The 2D anchor origin.                               |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                     | yes      | The sprite texture path.                            |

## Sprite2dInfo {#Sprite2dInfo}

Identity and sprite information for a 2D sprite.

Inherits [Node2dInfo](/reference/sdk/models/n#Node2dInfo) → [Object2dInfo](/reference/sdk/models/o#Object2dInfo).

Derived models: [Animation2dInfo](/reference/sdk/models/a#Animation2dInfo), [Line2dInfo](/reference/sdk/models/l#Line2dInfo), [Mesh2dInfo](/reference/sdk/models/m#Mesh2dInfo), [Triangle2dInfo](/reference/sdk/models/t#Triangle2dInfo).

| Name                                                                                                                                       | Type                                                     | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object2dInfo](/reference/sdk/models/o#Object2dInfo)[]   |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                 |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                                |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`   |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                                |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                       |          | A label for debugging.                                                  |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                                            | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial anchor offset.                                              |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number`                                                 |          | The latest command time, or `0` when the object has none.               |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++)                                                  | `boolean`                                                |          | Whether the initial sprite is horizontally flipped.                     |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++)                                                  | `boolean`                                                |          | Whether the initial sprite is vertically flipped.                       |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                      | `integer`                                                |          | The number of loop groups.                                              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                 |          | The initial opacity in `0..=1`.                                         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)           |          | The sprite anchor origin.                                               |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial position.                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | `number`                                                 |          | The initial rotation in radians.                                        |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial scale.                                                      |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number`                                                 |          | The earliest command time, or `0` when the object has none.             |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                             | `integer`                                                |          | The number of trigger groups.                                           |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                |          | Whether the sprite starts additive.                                     |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                 |          | The sprite tint color.                                                  |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] |          | Depth-of-field fallback sprites.                                        |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] |          | Level-of-detail fallback sprites.                                       |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                 |          | The sprite texture path.                                                |

## Sprite2dState {#Sprite2dState}

Sampled state of a 2D sprite.

Inherits [Node2dState](/reference/sdk/models/n#Node2dState) → [Object2dState](/reference/sdk/models/o#Object2dState).

Derived models: [Animation2dState](/reference/sdk/models/a#Animation2dState), [Line2dState](/reference/sdk/models/l#Line2dState), [Mesh2dState](/reference/sdk/models/m#Mesh2dState), [Triangle2dState](/reference/sdk/models/t#Triangle2dState).

| Name                                                                                                              | Type                                                   | Required | Description                                     |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                   | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled anchor offset.                          |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                     | [Color4](/reference/sdk/models/c#Color4)               |          | Sampled tint.                                   |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)       | `boolean`                                              |          | Whether depth-of-field processing is disabled.  |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                | `integer`                                              |          | The active depth-of-field level.                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)       | `boolean`                                              |          | Whether level-of-detail processing is disabled. |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                | `integer`                                              |          | The active level-of-detail level.               |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                 | `number`                                               |          | Sampled opacity.                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                               | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled translation.                            |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                               | `number`                                               |          | Sampled rotation in radians.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                     | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled per-axis scale.                         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                   | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)         |          | The sampled origin anchor.                      |
| `worldAnchor` (TypeScript, WebAssembly, Java, Python) · `WorldAnchor` (C#, Go) · `world_anchor` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space anchor offset.                  |
| `worldColor` (TypeScript, WebAssembly, Java, Python) · `WorldColor` (C#, Go) · `world_color` (Rust, C++)          | [Color4](/reference/sdk/models/c#Color4)               |          | The world-space tint.                           |
| `worldOpacity` (TypeScript, WebAssembly, Java, Python) · `WorldOpacity` (C#, Go) · `world_opacity` (Rust, C++)    | `number`                                               |          | The world-space opacity.                        |
| `worldPosition` (TypeScript, WebAssembly, Java, Python) · `WorldPosition` (C#, Go) · `world_position` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space position.                       |
| `worldRotation` (TypeScript, WebAssembly, Java, Python) · `WorldRotation` (C#, Go) · `world_rotation` (Rust, C++) | `number`                                               |          | The world-space rotation in radians.            |
| `worldScale` (TypeScript, WebAssembly, Java, Python) · `WorldScale` (C#, Go) · `world_scale` (Rust, C++)          | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space scale.                          |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                               | `boolean`                                              |          | Whether the sprite composites additively.       |
| `dof` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dof` (C#, Go)                                         | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo) |          | The depth-of-field fallback sprite state.       |
| `lod` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lod` (C#, Go)                                         | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo) |          | The level-of-detail fallback sprite state.      |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)       | `string`                                               |          | The active texture path.                        |

## Sprite3dConfigureRequest {#Sprite3dConfigureRequest}

Set a 3D sprite's static configuration (the node configuration plus its texture).

Inherits [Node3dConfigureRequest](/reference/sdk/models/n#Node3dConfigureRequest) → [Object3dConfigureRequest](/reference/sdk/models/o#Object3dConfigureRequest) → [Object3dConfiguration](/reference/sdk/models/o#Object3dConfiguration).

Derived models: [Animation3dConfigureRequest](/reference/sdk/models/a#Animation3dConfigureRequest), [Line3dConfigureRequest](/reference/sdk/models/l#Line3dConfigureRequest), [Mesh3dConfigureRequest](/reference/sdk/models/m#Mesh3dConfigureRequest), [Triangle3dConfigureRequest](/reference/sdk/models/t#Triangle3dConfigureRequest).

| Name                                                                                                                                       | Type                                                               | Required | Description                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null`       |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                                 |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] \| `null` |          | Depth-of-field fallback textures.                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[] \| `null`               |          | The effects applied to this object and its descendants.                                                                                                                                                                                   |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                                |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`             |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] \| `null` |          | Level-of-detail fallback textures.                                                                                                                                                                                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                                 |          | A label for debugging.                                                                                                                                                                                                                    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                            | [Object3d](/reference/sdk/models/o#Object3d) \| `null`             |          |                                                                                                                                                                                                                                           |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | `integer` \| `null`                                                |          | The sprite anchor origin id (`0..8`).                                                                                                                                                                                                     |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3) \| `null`               |          |                                                                                                                                                                                                                                           |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                                      | `number` \| `null`                                                 |          | The sort key used by index sorters.                                                                                                                                                                                                       |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                                            | [SorterType](/reference/sdk/models/s#SorterType) \| `null`         |          |                                                                                                                                                                                                                                           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                                               | `number` \| `null`                                                 |          | The painter's-algorithm depth.                                                                                                                                                                                                            |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                                 |          | The texture path.                                                                                                                                                                                                                         |

## Sprite3dCreateRequest {#Sprite3dCreateRequest}

Create a 3D sprite node value.

Derived models: [Layer3dSpriteCreateRequest](/reference/sdk/models/l#Layer3dSpriteCreateRequest).

| Name                                                                                                        | Type                                                         | Required | Description                                         |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | --------------------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                         | `boolean` \| `null`                                          |          | Whether the sprite composites additively.           |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++) | `boolean`                                                    |          | Whether depth-of-field fallbacks are disabled.      |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)          | `integer`                                                    |          | The active depth-of-field level.                    |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)    | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]     |          | Depth-of-field fallback textures.                   |
| `frameDelay` (TypeScript, WebAssembly, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++)    | `number` \| `null`                                           |          | Optional animation frame delay in milliseconds.     |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)                             | `integer` \| `null`                                          |          | Optional animation frame count.                     |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++) | `boolean`                                                    |          | Whether level-of-detail fallbacks are disabled.     |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)          | `integer`                                                    |          | The active level-of-detail level.                   |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)    | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]     |          | Level-of-detail fallback textures.                  |
| `loopType` (TypeScript, WebAssembly, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)          | [OsbLoopType](/reference/sdk/models/o#OsbLoopType) \| `null` |          | Optional animation loop mode.                       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                           |          | An optional sprite node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | `integer` \| `null`                                          |          | The 3D anchor origin id (`0..8`).                   |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                     | yes      | The sprite texture path.                            |

## Sprite3dInfo {#Sprite3dInfo}

Identity and sprite information for a 3D sprite.

Inherits [Node3dInfo](/reference/sdk/models/n#Node3dInfo) → [Object3dInfo](/reference/sdk/models/o#Object3dInfo).

Derived models: [Animation3dInfo](/reference/sdk/models/a#Animation3dInfo), [Line3dInfo](/reference/sdk/models/l#Line3dInfo), [Mesh3dInfo](/reference/sdk/models/m#Mesh3dInfo), [Triangle3dInfo](/reference/sdk/models/t#Triangle3dInfo).

| Name                                                                                                                                       | Type                                                       | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object3dInfo](/reference/sdk/models/o#Object3dInfo)[]     |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                   |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                  |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                  | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`     |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                         |          | A label for debugging.                                                  |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                                                    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The object dimensions.                                                  |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number`                                                   |          | The latest command time, or `0` when the object has none.               |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                      | `integer`                                                  |          | The number of loop groups.                                              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                   |          | The initial opacity in `0..=1`.                                         |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)                                                  | [Vector4](/reference/sdk/models/v#Vector4)                 |          | Quaternion rotation `[x, y, z, w]`.                                     |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | `integer` \| `null`                                        |          | The sprite anchor origin id (`0..8`).                                   |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The local pivot.                                                        |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial position.                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial Euler rotation in radians.                                  |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++)                                      | `number`                                                   |          | Independent X-axis rotation in radians.                                 |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++)                                      | `number`                                                   |          | Independent Y-axis rotation in radians.                                 |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++)                                      | `number`                                                   |          | Independent Z-axis rotation in radians.                                 |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial scale.                                                      |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                                      | `number` \| `null`                                         |          | The sort key used by index sorters.                                     |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                                            | [SorterType](/reference/sdk/models/s#SorterType) \| `null` |          |                                                                         |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number`                                                   |          | The earliest command time, or `0` when the object has none.             |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                   |          | The sprite texture path.                                                |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                             | `integer`                                                  |          | The number of trigger groups.                                           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                                               | `number`                                                   |          | The painter's-algorithm depth.                                          |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                  |          | Whether the sprite starts additive.                                     |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                   |          | The sprite tint color.                                                  |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]   |          | Depth-of-field fallback sprites.                                        |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]   |          | Level-of-detail fallback sprites.                                       |

## Sprite3dState {#Sprite3dState}

Sampled state of a 3D sprite.

Inherits [Node3dState](/reference/sdk/models/n#Node3dState) → [Object3dState](/reference/sdk/models/o#Object3dState).

Derived models: [Animation3dState](/reference/sdk/models/a#Animation3dState), [Line3dState](/reference/sdk/models/l#Line3dState), [Mesh3dState](/reference/sdk/models/m#Mesh3dState), [Triangle3dState](/reference/sdk/models/t#Triangle3dState).

| Name                                                                                                                 | Type                                                       | Required | Description                                                           |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [Color4](/reference/sdk/models/c#Color4)                   |          | The inherited tint.                                                   |
| `determinant` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Determinant` (C#, Go)                            | `number`                                                   |          | The world-transform determinant (negative means mirrored).            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)          | `boolean`                                                  |          | Whether depth-of-field processing is disabled.                        |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                   | `integer`                                                  |          | The active depth-of-field level.                                      |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)          | `boolean`                                                  |          | Whether level-of-detail processing is disabled.                       |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                   | `integer`                                                  |          | The active level-of-detail level.                                     |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                    | `number`                                                   |          | The inherited opacity.                                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local position.                                               |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local Euler rotation.                                         |
| `rotationBefore` (TypeScript, WebAssembly, Java, Python) · `RotationBefore` (C#, Go) · `rotation_before` (Rust, C++) | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Accumulated Euler rotation sampled one frame earlier (`time - 33.3`). |
| `rotationXyz` (TypeScript, WebAssembly, Java, Python) · `RotationXyz` (C#, Go) · `rotation_xyz` (Rust, C++)          | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Accumulated Euler rotation in radians.                                |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local scale.                                                  |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                          | `number`                                                   |          | The sample time in milliseconds.                                      |
| `worldTransform` (TypeScript, WebAssembly, Java, Python) · `WorldTransform` (C#, Go) · `world_transform` (Rust, C++) | [Matrix4](/reference/sdk/models/m#Matrix4)                 |          | The accumulated world transform.                                      |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                         | `number`                                                   |          | Accumulated painter's-algorithm depth.                                |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The object dimensions.                                                |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                      | `integer` \| `null`                                        |          | The sampled anchor origin id.                                         |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                | `number` \| `null`                                         |          | The sort key used by index sorters.                                   |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                      | [SorterType](/reference/sdk/models/s#SorterType) \| `null` |          |                                                                       |
| `worldPosition` (TypeScript, WebAssembly, Java, Python) · `WorldPosition` (C#, Go) · `world_position` (Rust, C++)    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space position.                                             |
| `worldRotation` (TypeScript, WebAssembly, Java, Python) · `WorldRotation` (C#, Go) · `world_rotation` (Rust, C++)    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space rotation.                                             |
| `worldScale` (TypeScript, WebAssembly, Java, Python) · `WorldScale` (C#, Go) · `world_scale` (Rust, C++)             | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space scale.                                                |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                  | `boolean`                                                  |          | Whether the sprite composites additively.                             |
| `dof` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dof` (C#, Go)                                            | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)     |          | The depth-of-field fallback sprite state.                             |
| `lod` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lod` (C#, Go)                                            | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)     |          | The level-of-detail fallback sprite state.                            |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)          | `string`                                                   |          | The active texture path.                                              |

## SpriteBoundsRequest {#SpriteBoundsRequest}

An instance screen-bounds query.

| Name                                                                                                           | Type                                                 | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `bounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bounds` (C#, Go)                                | [Box2](/reference/sdk/models/b#Box2) \| `null`       |          | A custom storyboard bounds rectangle (defaults to the widescreen area). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                  | `integer`                                            | yes      | The layer handle.                                                       |
| `originOffset` (TypeScript, WebAssembly, Java, Python) · `OriginOffset` (C#, Go) · `origin_offset` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | An additional origin offset in texture pixels.                          |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                    | [Vector2](/reference/sdk/models/v#Vector2)           | yes      | The sprite's bitmap size in pixels.                                     |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                | `integer`                                            | yes      | The sprite handle.                                                      |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number`                                             | yes      | The sample time in milliseconds.                                        |

## SpriteClearCommandsRequest {#SpriteClearCommandsRequest}

Clear commands of one kind on a sprite, optionally within a time range.

| Name                                                                                               | Type                                                                   | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                    |          | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                     |          | The range start in milliseconds (unbounded when omitted).               |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind to clear.                                              |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                                              | yes      | The layer handle.                                                       |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                    | `integer`                                                              | yes      | The sprite handle.                                                      |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                     |          | The range end in milliseconds (unbounded when omitted).                 |

## SpriteClearRequest {#SpriteClearRequest}

Clear all commands on a sprite, optionally within a time range.

| Name                                                                                               | Type                | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null` |          | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`  |          | The range start in milliseconds (unbounded when omitted).               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`           | yes      | The layer handle.                                                       |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                    | `integer`           | yes      | The sprite handle.                                                      |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`  |          | The range end in milliseconds (unbounded when omitted).                 |

## SpriteCommandsResult {#SpriteCommandsResult}

A sprite's command list including loops and triggers.

| Name                                                                                | Type                                                             | Required | Description                      |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | -------------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The sprite's top-level commands. |
| `loops` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Loops` (C#, Go)       | [StoryboardLoop](/reference/sdk/models/s#StoryboardLoop)[]       | yes      | The sprite's loop groups.        |
| `triggers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Triggers` (C#, Go) | [StoryboardTrigger](/reference/sdk/models/s#StoryboardTrigger)[] | yes      | The sprite's trigger groups.     |

## SpriteCommandStats {#SpriteCommandStats}

Command counts, costs, bounds and diagnostics for a sprite.

| Name                                                                                                                                             | Type                                                           | Required | Description                                                     |
| ------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------- | -------- | --------------------------------------------------------------- |
| `byKind` (TypeScript, WebAssembly, Java, Python) · `ByKind` (C#, Go) · `by_kind` (Rust, C++)                                                     | [CommandKindStats](/reference/sdk/models/c#CommandKindStats)[] | yes      | Per-kind command counts and costs.                              |
| `commandCost` (TypeScript, WebAssembly, Java, Python) · `CommandCost` (C#, Go) · `command_cost` (Rust, C++)                                      | `number`                                                       | yes      | The total command cost (leaf commands including nested groups). |
| `commandCount` (TypeScript, WebAssembly, Java, Python) · `CommandCount` (C#, Go) · `command_count` (Rust, C++)                                   | `integer`                                                      | yes      | The number of top-level commands plus loop/trigger groups.      |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                                  | `number`                                                       | yes      | The latest command/group time.                                  |
| `hasAnchorCommand` (TypeScript, WebAssembly, Java, Python) · `HasAnchorCommand` (C#, Go) · `has_anchor_command` (Rust, C++)                      | `boolean`                                                      | yes      | Whether the sprite has any anchor command.                      |
| `hasColorCommand` (TypeScript, WebAssembly, Java, Python) · `HasColorCommand` (C#, Go) · `has_color_command` (Rust, C++)                         | `boolean`                                                      | yes      | Whether the sprite has any color command.                       |
| `hasFadeCommand` (TypeScript, WebAssembly, Java, Python) · `HasFadeCommand` (C#, Go) · `has_fade_command` (Rust, C++)                            | `boolean`                                                      | yes      | Whether the sprite has any fade command.                        |
| `hasIncompatibleCommands` (TypeScript, WebAssembly, Java, Python) · `HasIncompatibleCommands` (C#, Go) · `has_incompatible_commands` (Rust, C++) | `boolean`                                                      | yes      | Whether move and moveX/moveY (or scale and scaleVec) are mixed. |
| `hasMoveCommand` (TypeScript, WebAssembly, Java, Python) · `HasMoveCommand` (C#, Go) · `has_move_command` (Rust, C++)                            | `boolean`                                                      | yes      | Whether the sprite has any move command.                        |
| `hasMoveXCommand` (TypeScript, WebAssembly, Java, Python) · `HasMoveXCommand` (C#, Go) · `has_move_x_command` (Rust, C++)                        | `boolean`                                                      | yes      | Whether the sprite has any horizontal move command.             |
| `hasMoveYCommand` (TypeScript, WebAssembly, Java, Python) · `HasMoveYCommand` (C#, Go) · `has_move_y_command` (Rust, C++)                        | `boolean`                                                      | yes      | Whether the sprite has any vertical move command.               |
| `hasOverlappedCommands` (TypeScript, WebAssembly, Java, Python) · `HasOverlappedCommands` (C#, Go) · `has_overlapped_commands` (Rust, C++)       | `boolean`                                                      | yes      | Whether per-kind command timelines overlap.                     |
| `hasParameterCommand` (TypeScript, WebAssembly, Java, Python) · `HasParameterCommand` (C#, Go) · `has_parameter_command` (Rust, C++)             | `boolean`                                                      | yes      | Whether the sprite has any parameter command.                   |
| `hasRotateCommand` (TypeScript, WebAssembly, Java, Python) · `HasRotateCommand` (C#, Go) · `has_rotate_command` (Rust, C++)                      | `boolean`                                                      | yes      | Whether the sprite has any rotate command.                      |
| `hasScaleCommand` (TypeScript, WebAssembly, Java, Python) · `HasScaleCommand` (C#, Go) · `has_scale_command` (Rust, C++)                         | `boolean`                                                      | yes      | Whether the sprite has any scale command.                       |
| `hasScaleVecCommand` (TypeScript, WebAssembly, Java, Python) · `HasScaleVecCommand` (C#, Go) · `has_scale_vec_command` (Rust, C++)               | `boolean`                                                      | yes      | Whether the sprite has any per-axis scale command.              |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                            | `integer`                                                      | yes      | The number of loop groups.                                      |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                            | `number`                                                       | yes      | The earliest command/group time.                                |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                                   | `integer`                                                      | yes      | The number of trigger groups.                                   |

## SpriteConfigureRequest {#SpriteConfigureRequest}

Set a sprite's (or animation's) static configuration: name, export flags and
After Effects-style in/out points. Output clips the commands to the points:
commands crossing a point are split there and the state at the in point is
held, like a texture switch, so motion stays continuous.

| Name                                                                                                                                       | Type                                                         | Required | Description                                                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them). Either point of a pair may be left open: it then runs to the first or last command. Pairs are resolved into ordered, merged timespans. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                           |          | The command split threshold for `.osb` export.                                                                                                                                                                                                 |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                          |          | Whether the sprite is excluded from output.                                                                                                                                                                                                    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | `integer`                                                    | yes      | The layer handle.                                                                                                                                                                                                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                           |          | The sprite's name.                                                                                                                                                                                                                             |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                                            | `integer`                                                    | yes      | The sprite handle.                                                                                                                                                                                                                             |

## SpriteCountResult {#SpriteCountResult}

The storyboard sprite count.

| Name                                                                                                        | Type      | Required | Description            |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | ---------------------- |
| `spriteCount` (TypeScript, WebAssembly, Java, Python) · `SpriteCount` (C#, Go) · `sprite_count` (Rust, C++) | `integer` | yes      | The number of sprites. |

## SpriteExcludeRequest {#SpriteExcludeRequest}

Set a sprite's excluded flag.

| Name                                                                              | Type      | Required | Description                                 |
| --------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean` | yes      | Whether the sprite is excluded from output. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)     | `integer` | yes      | The layer handle.                           |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)   | `integer` | yes      | The sprite handle.                          |

## SpriteGenerateRequest {#SpriteGenerateRequest}

Generate procedural sprite resources and return the manifest of written files.

| Name                                                                                                     | Type                                                           | Required | Description                              |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ---------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                          | `number`[]                                                     | yes      | The sprite anchor in local `0..1` space. |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2)                     | yes      | The source bitmap size.                  |
| `context` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Context` (C#, Go)                        | [ProjectionContext](/reference/sdk/models/p#ProjectionContext) | yes      | The projected sprite context.            |
| `outDir` (TypeScript, WebAssembly, Java, Python) · `OutDir` (C#, Go) · `out_dir` (Rust, C++)             | `string`                                                       | yes      | The output directory.                    |
| `projection` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Projection` (C#, Go)                  | [SpriteProjection](/reference/sdk/models/s#SpriteProjection)   | yes      | The subdivision strategy.                |
| `sourcePath` (TypeScript, WebAssembly, Java, Python) · `SourcePath` (C#, Go) · `source_path` (Rust, C++) | `string`                                                       | yes      | The source sprite path.                  |

## SpriteInfo {#SpriteInfo}

A sprite's initial state and metadata.

Derived models: [AnimationInfo](/reference/sdk/models/a#AnimationInfo).

| Name                                                                                                                                       | Type                                                             | Required | Description                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[]               | yes      | The effective active timespans: the configured in/out pairs resolved into ordered, merged spans, with open points filled by the start or end of the sprite's command set (one span over it when none are set). |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                        | yes      | Whether the sprite starts additive.                                                                                                                                                                            |
| `animation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Animation` (C#, Go)                                                      | [AnimationMeta](/reference/sdk/models/a#AnimationMeta) \| `null` |          | Animation metadata, or `null` for a plain sprite.                                                                                                                                                              |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                         | yes      | The sprite's initial color.                                                                                                                                                                                    |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                         | yes      | The command split threshold for `.osb` export (`0` disables splitting).                                                                                                                                        |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number`                                                         | yes      | The latest command/group time, or `0` when the sprite has none.                                                                                                                                                |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                        | yes      | Whether the sprite is excluded from output.                                                                                                                                                                    |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++)                                                  | `boolean`                                                        | yes      | Whether the sprite starts horizontally flipped.                                                                                                                                                                |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++)                                                  | `boolean`                                                        | yes      | Whether the sprite starts vertically flipped.                                                                                                                                                                  |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                        | yes      | The sprite's zero-based index within its layer.                                                                                                                                                                |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | `integer`                                                        | yes      | The layer index the sprite lives on.                                                                                                                                                                           |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                      | `integer`                                                        | yes      | The number of loop groups on the sprite.                                                                                                                                                                       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string`                                                         | yes      | The sprite's name (authoring metadata; empty by default).                                                                                                                                                      |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                         | yes      | The sprite's initial opacity.                                                                                                                                                                                  |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)                   | yes      | The sprite anchor origin.                                                                                                                                                                                      |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2)                       | yes      | The sprite's initial position.                                                                                                                                                                                 |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | `number`                                                         | yes      | The sprite's initial rotation in radians.                                                                                                                                                                      |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector2](/reference/sdk/models/v#Vector2)                       | yes      | The sprite's initial scale.                                                                                                                                                                                    |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                                            | `integer`                                                        | yes      | The sprite index within its layer.                                                                                                                                                                             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number`                                                         | yes      | The earliest command/group time, or `0` when the sprite has none.                                                                                                                                              |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                         | yes      | The sprite's texture path (relative to the mapset).                                                                                                                                                            |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                             | `integer`                                                        | yes      | The number of trigger groups on the sprite.                                                                                                                                                                    |

## SpriteInitialStateRequest {#SpriteInitialStateRequest}

Update a sprite's initial state, name or exclusion flag.

| Name                                                                                                                                       | Type                                                     | Required | Description                           |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean` \| `null`                                      |          | The new initial additive flag.        |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4) \| `null`       |          | The new initial color.                |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                       |          | The new command split threshold.      |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                      |          | The new excluded flag.                |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++)                                                  | `boolean` \| `null`                                      |          | The new initial horizontal-flip flag. |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++)                                                  | `boolean` \| `null`                                      |          | The new initial vertical-flip flag.   |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | `integer`                                                | yes      | The layer handle.                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                       |          | The new sprite name.                  |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number` \| `null`                                       |          | The new initial opacity in `0..=1`.   |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The new anchor origin.                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2) \| `null`     |          | The new initial position.             |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | `number` \| `null`                                       |          | The new initial rotation in radians.  |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector2](/reference/sdk/models/v#Vector2) \| `null`     |          | The new initial scale.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                                            | `integer`                                                | yes      | The sprite handle.                    |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                       |          | The new texture path.                 |

## SpriteManifestResult {#SpriteManifestResult}

The generated sprite manifest.

| Name                                                                                                     | Type                                                                     | Required | Description                        |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ---------------------------------- |
| `cacheKey` (TypeScript, WebAssembly, Java, Python) · `CacheKey` (C#, Go) · `cache_key` (Rust, C++)       | `string`                                                                 | yes      | The content-addressed cache key.   |
| `cells` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cells` (C#, Go)                            | [GeneratedSpriteOutput](/reference/sdk/models/g#GeneratedSpriteOutput)[] | yes      | The generated cells.               |
| `sourcePath` (TypeScript, WebAssembly, Java, Python) · `SourcePath` (C#, Go) · `source_path` (Rust, C++) | `string`                                                                 | yes      | The source sprite path.            |
| `subdivided` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Subdivided` (C#, Go)                  | `boolean`                                                                | yes      | Whether the sprite was subdivided. |

## SpriteNameRequest {#SpriteNameRequest}

Set a sprite's name.

| Name                                                                            | Type      | Required | Description          |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.    |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)     | `string`  | yes      | The new sprite name. |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.   |

## SpriteOrientation {#SpriteOrientation}

A sprite screen-orientation algorithm.

One of `object`, `object`, `object`, `object`, `object`, `object`.

## SpriteProjection {#SpriteProjection}

A sprite subdivision strategy.

One of `object`, `object`, `object`, `object`.

## SpritesResult {#SpritesResult}

A list of sprites on a layer.

| Name                                                                              | Type                                               | Required | Description                     |
| --------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------- |
| `sprites` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprites` (C#, Go) | [SpriteInfo](/reference/sdk/models/s#SpriteInfo)[] | yes      | The sprites, in creation order. |

## SpriteState {#SpriteState}

A sprite's sampled state at a point in time.

Derived models: [AnimationState](/reference/sdk/models/a#AnimationState), [StoryboardSprite](/reference/sdk/models/s#StoryboardSprite).

| Name                                                                                      | Type                                       | Required | Description                                                                                              |
| ----------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)       | `boolean`                                  | yes      | Whether the sprite is composited additively at this time.                                                |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)           | [Vector2](/reference/sdk/models/v#Vector2) | yes      | Sampled origin offset in texture pixels, added to the enum anchor. Zero when the origin is not animated. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)             | [Color4](/reference/sdk/models/c#Color4)   | yes      | Sampled color.                                                                                           |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++) | `boolean`                                  | yes      | Whether the sprite is horizontally flipped at this time.                                                 |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++) | `boolean`                                  | yes      | Whether the sprite is vertically flipped at this time.                                                   |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)         | `number`                                   | yes      | Sampled opacity in `0.0..=1.0`.                                                                          |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2) | yes      | Sampled position.                                                                                        |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)       | `number`                                   | yes      | Sampled rotation in radians.                                                                             |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)             | [Vector2](/reference/sdk/models/v#Vector2) | yes      | Sampled scale (per axis).                                                                                |

## SpriteSwitchTextureRequest {#SpriteSwitchTextureRequest}

A request to switch a sprite to another texture at a time with a hard cut.

| Name                                                                                                        | Type      | Required | Description                                                          |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `integer` | yes      | The layer index the sprite lives on.                                 |
| `overlap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Overlap` (C#, Go)                           | `number`  |          | How long the old sprite keeps drawing after `time`, in milliseconds. |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                             | `integer` | yes      | The sprite index within its layer.                                   |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`  | yes      | The new texture path (relative to the mapset).                       |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                 | `number`  | yes      | The switch time in milliseconds.                                     |

## SpriteTimeRequest {#SpriteTimeRequest}

A sprite handle pair plus a sample time.

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

## SpriteWriteOsbRequest {#SpriteWriteOsbRequest}

Write one sprite to its `.osb` text form with writer settings.

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                        | `integer`                                                          | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                      | `integer`                                                          | yes      | The sprite handle.               |

## SqliteBatchRequest {#SqliteBatchRequest}

Several `;`-separated statements without parameters.

| Name                                                                            | Type      | Required | Description                             |
| ------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`. |
| `sql` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sql` (C#, Go)       | `string`  | yes      | The SQL statements.                     |

## SqliteDefaults {#SqliteDefaults}

What the `Sqlite` operations use when a request leaves a setting out. In a
`Sqlite.setDefaults` request every field is optional and only the given
ones change.

| Name                                                                                                        | Type                                                                     | Required | Description                                                                                                                       |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `columns` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Columns` (C#, Go)                           | [SqliteFileColumns](/reference/sdk/models/s#SqliteFileColumns) \| `null` |          | The file table's column names.                                                                                                    |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string` \| `null`                                                       |          | The database `Sqlite.open` uses when given no path (default `osbtk.db`).                                                          |
| `table` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Table` (C#, Go)                               | `string` \| `null`                                                       |          | The file table `Sqlite.mount` uses (default `osbtk_files`).                                                                       |
| `userVersion` (TypeScript, WebAssembly, Java, Python) · `UserVersion` (C#, Go) · `user_version` (Rust, C++) | `integer` \| `null`                                                      |          | The schema version (`PRAGMA user_version`) stamped on databases `Sqlite.open` creates; `0` (SQLite's own default) stamps nothing. |

## SqliteExecuteResult {#SqliteExecuteResult}

What a statement changed.

| Name                                                                                                                     | Type     | Required | Description                                          |
| ------------------------------------------------------------------------------------------------------------------------ | -------- | -------- | ---------------------------------------------------- |
| `changes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Changes` (C#, Go)                                        | `number` | yes      | The rows the statement inserted, updated or deleted. |
| `lastInsertRowid` (TypeScript, WebAssembly, Java, Python) · `LastInsertRowid` (C#, Go) · `last_insert_rowid` (Rust, C++) | `number` | yes      | The rowid of the last inserted row.                  |

## SqliteFileColumns {#SqliteFileColumns}

The column names of a mounted file table. Each is optional in requests.

| Name                                                                                      | Type               | Required | Description                                                                      |
| ----------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------------------------- |
| `data` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Data` (C#, Go)               | `string` \| `null` |          | A file's bytes (default `data`).                                                 |
| `isDir` (TypeScript, WebAssembly, Java, Python) · `IsDir` (C#, Go) · `is_dir` (Rust, C++) | `string` \| `null` |          | `1` for directories, `0` for files (default `is_dir`).                           |
| `modified` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Modified` (C#, Go)       | `string` \| `null` |          | The modification time in milliseconds since the Unix epoch (default `modified`). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)               | `string` \| `null` |          | The normalized absolute path, the primary key (default `path`).                  |

## SqliteHandleRequest {#SqliteHandleRequest}

A request naming an open database.

| Name                                                                            | Type      | Required | Description                             |
| ------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`. |

## SqliteHandleResult {#SqliteHandleResult}

An open database.

| Name                                                                            | Type      | Required | Description                                    |
| ------------------------------------------------------------------------------- | --------- | -------- | ---------------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The handle the other `Sqlite` operations take. |

## SqliteMigrateRequest {#SqliteMigrateRequest}

A request to migrate a database's schema.

| Name                                                                                                              | Type                                                         | Required | Description                                                                                                 |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go)                                   | `integer`                                                    | yes      | The database handle from `Sqlite.open`.                                                                     |
| `migrations` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Migrations` (C#, Go)                           | [SqliteMigration](/reference/sdk/models/s#SqliteMigration)[] | yes      | The migrations, in any order; those above the database's version and up to the target run in version order. |
| `targetVersion` (TypeScript, WebAssembly, Java, Python) · `TargetVersion` (C#, Go) · `target_version` (Rust, C++) | `integer` \| `null`                                          |          | The version to end at (default: the highest migration version).                                             |

## SqliteMigrateResult {#SqliteMigrateResult}

What a migration run did.

| Name                                                                                                        | Type        | Required | Description                                                     |
| ----------------------------------------------------------------------------------------------------------- | ----------- | -------- | --------------------------------------------------------------- |
| `applied` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Applied` (C#, Go)                           | `integer`[] | yes      | The versions applied, in order (empty when already up to date). |
| `fromVersion` (TypeScript, WebAssembly, Java, Python) · `FromVersion` (C#, Go) · `from_version` (Rust, C++) | `integer`   | yes      | The schema version before the run.                              |
| `toVersion` (TypeScript, WebAssembly, Java, Python) · `ToVersion` (C#, Go) · `to_version` (Rust, C++)       | `integer`   | yes      | The schema version after the run.                               |

## SqliteMigration {#SqliteMigration}

One schema migration: the SQL that brings a database up to `version`.

| Name                                                                              | Type      | Required | Description                                         |
| --------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------------------- |
| `sql` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sql` (C#, Go)         | `string`  | yes      | The statements to run (any number, `;`-separated).  |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go) | `integer` | yes      | The schema version this step produces (at least 1). |

## SqliteMountRequest {#SqliteMountRequest}

A request to mount a database as the `IO` file system.

| Name                                                                              | Type                                                                     | Required | Description                                                                                                                                                                                        |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `columns` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Columns` (C#, Go) | [SqliteFileColumns](/reference/sdk/models/s#SqliteFileColumns) \| `null` |          | The column names (each defaults to the configured default column).                                                                                                                                 |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go)   | `integer`                                                                | yes      | The database handle from `Sqlite.open`.                                                                                                                                                            |
| `table` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Table` (C#, Go)     | `string` \| `null`                                                       |          | The table that holds the files (default: the configured default table, `osbtk_files` unless changed; created when missing). ASCII letters, digits and `_`, not starting with a digit or `sqlite_`. |

## SqliteOpenRequest {#SqliteOpenRequest}

A request to open a SQLite database.

| Name                                                                                | Type                | Required | Description                                                                                                                                                                 |
| ----------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `create` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Create` (C#, Go)     | `boolean` \| `null` |          | Create the file when it is missing (default `true`; ignored when read-only).                                                                                                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)         | `string` \| `null`  |          | The database file path, or `:memory:` for a database that lives only in memory (default: the configured default path, `osbtk.db` unless changed with `Sqlite.setDefaults`). |
| `readonly` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Readonly` (C#, Go) | `boolean` \| `null` |          | Open the database read-only (default `false`).                                                                                                                              |

## SqliteQueryResult {#SqliteQueryResult}

The rows of a query.

| Name                                                                              | Type         | Required | Description                                                                                                          |
| --------------------------------------------------------------------------------- | ------------ | -------- | -------------------------------------------------------------------------------------------------------------------- |
| `columns` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Columns` (C#, Go) | `string`[]   | yes      | The result column names.                                                                                             |
| `rows` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rows` (C#, Go)       | `object`[][] | yes      | One array of values per row, in column order. Values are `null`, numbers, strings, or blobs as `{"$blob": [bytes]}`. |

## SqliteSetDefaultsRequest {#SqliteSetDefaultsRequest}

A `Sqlite.setDefaults` request: only the given fields change.

| Name                                                                                                        | Type                                                                     | Required | Description                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `columns` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Columns` (C#, Go)                           | [SqliteFileColumns](/reference/sdk/models/s#SqliteFileColumns) \| `null` |          | The file table's column names; only the given ones change.                         |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string` \| `null`                                                       |          | The database `Sqlite.open` uses when given no path.                                |
| `table` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Table` (C#, Go)                               | `string` \| `null`                                                       |          | The file table `Sqlite.mount` uses.                                                |
| `userVersion` (TypeScript, WebAssembly, Java, Python) · `UserVersion` (C#, Go) · `user_version` (Rust, C++) | `integer` \| `null`                                                      |          | The schema version stamped on databases `Sqlite.open` creates; `0` stamps nothing. |

## SqliteStatementRequest {#SqliteStatementRequest}

One SQL statement and its parameters.

| Name                                                                            | Type      | Required | Description                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go) | `integer` | yes      | The database handle from `Sqlite.open`.                                                                                                                                                                                                                                                      |
| `params` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Params` (C#, Go) | `object`  |          | The parameters: an array for `?` placeholders, or an object for named ones (`:name`, `@name` or `$name`, with or without the prefix). Values are `null`, booleans (stored as `0`/`1`), numbers, strings, or blobs as `{"$blob": [bytes]}`; other arrays and objects are stored as JSON text. |
| `sql` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sql` (C#, Go)       | `string`  | yes      | The SQL statement.                                                                                                                                                                                                                                                                           |

## SqliteUserVersionRequest {#SqliteUserVersionRequest}

A request to set a database's schema version.

| Name                                                                              | Type      | Required | Description                                 |
| --------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------- |
| `handle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Handle` (C#, Go)   | `integer` | yes      | The database handle from `Sqlite.open`.     |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go) | `integer` | yes      | The schema version (`PRAGMA user_version`). |

## StartLoopGroupRequest {#StartLoopGroupRequest}

Start a loop group.

| Name                                                                                                  | Type      | Required | Description                          |
| ----------------------------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------ |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `number`  | yes      | The number of iterations.            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                         | `integer` | yes      | The layer handle.                    |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                       | `integer` | yes      | The sprite handle.                   |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`  | yes      | The loop start time in milliseconds. |

## StartTriggerGroupRequest {#StartTriggerGroupRequest}

Start a trigger group.

| Name                                                                                                  | Type      | Required | Description                              |
| ----------------------------------------------------------------------------------------------------- | --------- | -------- | ---------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`  | yes      | The trigger end time in milliseconds.    |
| `group` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Group` (C#, Go)                         | `integer` | yes      | The trigger group index.                 |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                         | `integer` | yes      | The layer handle.                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string`  | yes      | The trigger name (matches a hit object). |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                       | `integer` | yes      | The sprite handle.                       |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`  | yes      | The trigger start time in milliseconds.  |

## Storyboard {#Storyboard}

The whole storyboard, in draw order.

| Name                                                                            | Type                                                         | Required | Description                          |
| ------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------ |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go) | [StoryboardLayer](/reference/sdk/models/s#StoryboardLayer)[] | yes      | The layers and groups in draw order. |

## StoryboardCommand {#StoryboardCommand}

A single time-based command on a sprite timeline.

| Name                                                                                                  | Type                                                                   | Required | Description                                       |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)                     | yes      | The easing function or custom cubic-bezier curve. |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue)                   | yes      | The value at the command end time.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                               | yes      | The end time in milliseconds.                     |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind.                                 |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue)                   | yes      | The value at the command start time.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                               | yes      | The start time in milliseconds.                   |

## StoryboardCommandKind {#StoryboardCommandKind}

The kind of a storyboard command.

One of `"move"`, `"moveX"`, `"moveY"`, `"scale"`, `"scaleVec"`, `"rotate"`, `"fade"`, `"color"`, `"colorHsb"`, `"parameter"`, `"anchor"`.

## StoryboardLayer {#StoryboardLayer}

A layer or group with its sprites and samples.

| Name                                                                                                           | Type                                                           | Required | Description                                                                                                             |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                              | [Effect](/reference/sdk/models/e#Effect)[]                     |          | The effects attached to this layer (an effect layer applies them recursively to its sprites, groups and scene objects). |
| `identifier` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Identifier` (C#, Go)                        | `string`                                                       | yes      | The layer/group identifier (`""` for an anonymous group).                                                               |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                  | `integer`                                                      | yes      | The layer's zero-based index in the storyboard draw order.                                                              |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)             | [OsbLayer](/reference/sdk/models/o#OsbLayer)                   | yes      | The osu! layer this layer or group belongs to.                                                                          |
| `reverseDepth` (TypeScript, WebAssembly, Java, Python) · `ReverseDepth` (C#, Go) · `reverse_depth` (Rust, C++) | `boolean`                                                      | yes      | Whether the group's children are emitted in reverse order.                                                              |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)                              | [StoryboardSample](/reference/sdk/models/s#StoryboardSample)[] | yes      | The layer's sound samples.                                                                                              |
| `sprites` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprites` (C#, Go)                              | [StoryboardSprite](/reference/sdk/models/s#StoryboardSprite)[] | yes      | The layer's sprites, in creation order.                                                                                 |

## StoryboardLoop {#StoryboardLoop}

A loop group on a sprite.

| Name                                                                                                  | Type                                                             | Required | Description                          |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------------------------ |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The commands inside the loop.        |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `integer`                                                        | yes      | The number of iterations.            |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         | yes      | The loop end time in milliseconds.   |
| `loopType` (TypeScript, WebAssembly, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)    | [OsbLoopType](/reference/sdk/models/o#OsbLoopType)               | yes      | How the loop repeats.                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The loop start time in milliseconds. |

## StoryboardSample {#StoryboardSample}

A sound sample on a layer.

Derived models: [SampleInfo](/reference/sdk/models/s#SampleInfo).

| Name                                                                              | Type      | Required | Description                                 |
| --------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean` | yes      | Whether the sample is excluded from output. |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string`  | yes      | The sample path (relative to the mapset).   |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)       | `number`  | yes      | The sample time in milliseconds.            |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)   | `number`  | yes      | The sample volume (`0..=100`).              |

## StoryboardSprite {#StoryboardSprite}

A sprite with its full command surface.

Inherits [SpriteState](/reference/sdk/models/s#SpriteState).

| Name                                                                                                                                       | Type                                                             | Required | Description                                                                                              |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                        | yes      | Whether the sprite is composited additively at this time.                                                |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                                            | [Vector2](/reference/sdk/models/v#Vector2)                       | yes      | Sampled origin offset in texture pixels, added to the enum anchor. Zero when the origin is not animated. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                         | yes      | Sampled color.                                                                                           |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++)                                                  | `boolean`                                                        | yes      | Whether the sprite is horizontally flipped at this time.                                                 |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++)                                                  | `boolean`                                                        | yes      | Whether the sprite is vertically flipped at this time.                                                   |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                         | yes      | Sampled opacity in `0.0..=1.0`.                                                                          |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2)                       | yes      | Sampled position.                                                                                        |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | `number`                                                         | yes      | Sampled rotation in radians.                                                                             |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector2](/reference/sdk/models/v#Vector2)                       | yes      | Sampled scale (per axis).                                                                                |
| `animation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Animation` (C#, Go)                                                      | [AnimationMeta](/reference/sdk/models/a#AnimationMeta) \| `null` |          |                                                                                                          |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                         | yes      | The command split threshold for `.osb` export (`0` disables splitting).                                  |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                                                        | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The sprite's top-level commands.                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[]                       |          | The effects attached to this sprite (including effects inherited from an effect layer).                  |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                        | yes      | Whether the sprite is excluded from output (`DiscardSprite`).                                            |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                        | yes      | The sprite's zero-based index within its layer.                                                          |
| `loops` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Loops` (C#, Go)                                                              | [StoryboardLoop](/reference/sdk/models/s#StoryboardLoop)[]       | yes      | The sprite's loop groups.                                                                                |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string`                                                         | yes      | The sprite's name (authoring metadata; empty by default).                                                |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)                   | yes      | The sprite anchor origin.                                                                                |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                         | yes      | The sprite's texture path (relative to the mapset).                                                      |
| `triggers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Triggers` (C#, Go)                                                        | [StoryboardTrigger](/reference/sdk/models/s#StoryboardTrigger)[] | yes      | The sprite's trigger groups.                                                                             |

## StoryboardTrigger {#StoryboardTrigger}

A trigger group on a sprite.

| Name                                                                                                  | Type                                                             | Required | Description                              |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------------------- |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] | yes      | The commands inside the trigger.         |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         | yes      | The trigger end time in milliseconds.    |
| `group` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Group` (C#, Go)                         | `integer`                                                        | yes      | The trigger group index.                 |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string`                                                         | yes      | The trigger name (matches a hit object). |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The trigger start time in milliseconds.  |

## StoryboardVideoRequest {#StoryboardVideoRequest}

A storyboard-to-video export request.

| Name                                                                                                                                   | Type                                                                   | Required | Description                                                                                                                                                                                                                                                                 |
| -------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `audioBitrate` (TypeScript, WebAssembly, Java, Python) · `AudioBitrate` (C#, Go) · `audio_bitrate` (Rust, C++)                         | `integer` \| `null`                                                    |          | The audio bitrate in kbit/s (unset: the encoder's default).                                                                                                                                                                                                                 |
| `audioCodec` (TypeScript, WebAssembly, Java, Python) · `AudioCodec` (C#, Go) · `audio_codec` (Rust, C++)                               | [AudioCodec](/reference/sdk/models/a#AudioCodec) \| `null`             |          | The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.                                                                                                                                                                                                          |
| `audioPath` (TypeScript, WebAssembly, Java, Python) · `AudioPath` (C#, Go) · `audio_path` (Rust, C++)                                  | `string` \| `null`                                                     |          | An optional audio track to mux.                                                                                                                                                                                                                                             |
| `backend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Backend` (C#, Go)                                                      | [ProcessingBackend](/reference/sdk/models/p#ProcessingBackend)         |          | Processing backend preference for frame rendering (`auto`/`cpu`/`gpu`).                                                                                                                                                                                                     |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                                                      | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                   |          | An optional beatmap model: its audio timeline, metadata, background, hit objects and replay timing are used for the export.                                                                                                                                                 |
| `codec` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Codec` (C#, Go)                                                          | [VideoCodec](/reference/sdk/models/v#VideoCodec) \| `null`             |          | The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`. The container follows the output's extension (`.mp4`, `.mov`, `.webm`, `.mkv`, ...).                                                                                                              |
| `cpuCores` (TypeScript, WebAssembly, Java, Python) · `CpuCores` (C#, Go) · `cpu_cores` (Rust, C++)                                     | `integer`[]                                                            |          | Explicit logical CPU core indices to use.                                                                                                                                                                                                                                   |
| `crf` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Crf` (C#, Go)                                                              | `integer` \| `null`                                                    |          | The constant-rate-factor quality (`0`-`51`; lower is better). In the browser it is the encoder's quantizer.                                                                                                                                                                 |
| `embedMetadata` (TypeScript, WebAssembly, Java, Python) · `EmbedMetadata` (C#, Go) · `embed_metadata` (Rust, C++)                      | `boolean` \| `null`                                                    |          | Embed the beatmap metadata as video metadata (default when a beatmap is given).                                                                                                                                                                                             |
| `embedThumbnail` (TypeScript, WebAssembly, Java, Python) · `EmbedThumbnail` (C#, Go) · `embed_thumbnail` (Rust, C++)                   | `boolean` \| `null`                                                    |          | Embed a thumbnail in the video (default when a beatmap or thumbnail is available).                                                                                                                                                                                          |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                              | `number` \| `null`                                                     |          | The end time in seconds (default: the last command's end time, even past the soundtrack).                                                                                                                                                                                   |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)                               | `string` \| `null`                                                     |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).                                                                                                                                                                                             |
| `ffprobePath` (TypeScript, WebAssembly, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++)                            | `string` \| `null`                                                     |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`).                                                                                                                                                                     |
| `format` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Format` (C#, Go)                                                        | [FrameImageFormat](/reference/sdk/models/f#FrameImageFormat) \| `null` |          | The image format for `Media.exportStoryboardFrames` (default PNG).                                                                                                                                                                                                          |
| `fps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fps` (C#, Go)                                                              | `number` \| `null`                                                     |          | The frame rate (default `60`).                                                                                                                                                                                                                                              |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                                                    | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null`   |          | Gameplay rendering options and per-element visibility toggles.                                                                                                                                                                                                              |
| `gameplayOpacity` (TypeScript, WebAssembly, Java, Python) · `GameplayOpacity` (C#, Go) · `gameplay_opacity` (Rust, C++)                | `number` \| `null`                                                     |          | Opacity of the whole gameplay composite (all hit objects, follow points, overlays and the replay cursor grouped together), from `0` (transparent) to `1` (opaque; default). The composite is flattened before fading, so hit-object pieces never show through each other.   |
| `gpuAdapter` (TypeScript, WebAssembly, Java, Python) · `GpuAdapter` (C#, Go) · `gpu_adapter` (Rust, C++)                               | `string` \| `null`                                                     |          | Preferred GPU adapter name substring.                                                                                                                                                                                                                                       |
| `gpuIndex` (TypeScript, WebAssembly, Java, Python) · `GpuIndex` (C#, Go) · `gpu_index` (Rust, C++)                                     | `integer` \| `null`                                                    |          | Explicit GPU adapter index.                                                                                                                                                                                                                                                 |
| `hardwareAcceleration` (TypeScript, WebAssembly, Java, Python) · `HardwareAcceleration` (C#, Go) · `hardware_acceleration` (Rust, C++) | `boolean`                                                              |          | Use GPU hardware acceleration for frame rendering when available (default `true`).                                                                                                                                                                                          |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                                        | `integer`                                                              | yes      | The output height in pixels.                                                                                                                                                                                                                                                |
| `hitobjects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hitobjects` (C#, Go)                                                | `boolean` \| `null`                                                    |          | Draw the beatmap's osu! hit objects (default when a beatmap is given).                                                                                                                                                                                                      |
| `hitsounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hitsounds` (C#, Go)                                                  | `boolean` \| `null`                                                    |          | Enable gameplay hitsounds mixed into the soundtrack (default: enabled when a beatmap is supplied). Samples come from `mapsetPath` when given, otherwise from the skin.                                                                                                      |
| `jpegQuality` (TypeScript, WebAssembly, Java, Python) · `JpegQuality` (C#, Go) · `jpeg_quality` (Rust, C++)                            | `integer` \| `null`                                                    |          | The JPEG quality for exported frames (`1`-`100`, default `90`).                                                                                                                                                                                                             |
| `mapsetPath` (TypeScript, WebAssembly, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)                               | `string` \| `null`                                                     |          | The mapset folder (or `.osz` archive / `.osu` file) used to load beatmap hitsound samples and default audio/background assets.                                                                                                                                              |
| `maxCpuCores` (TypeScript, WebAssembly, Java, Python) · `MaxCpuCores` (C#, Go) · `max_cpu_cores` (Rust, C++)                           | `integer` \| `null`                                                    |          | Maximum CPU worker threads used while rendering frames.                                                                                                                                                                                                                     |
| `maxGpuFrames` (TypeScript, WebAssembly, Java, Python) · `MaxGpuFrames` (C#, Go) · `max_gpu_frames` (Rust, C++)                        | `integer` \| `null`                                                    |          | Maximum number of GPU frames in flight.                                                                                                                                                                                                                                     |
| `maxGpuVramMb` (TypeScript, WebAssembly, Java, Python) · `MaxGpuVramMb` (C#, Go) · `max_gpu_vram_mb` (Rust, C++)                       | `integer` \| `null`                                                    |          | Maximum GPU VRAM budget in MiB.                                                                                                                                                                                                                                             |
| `maxMemoryMb` (TypeScript, WebAssembly, Java, Python) · `MaxMemoryMb` (C#, Go) · `max_memory_mb` (Rust, C++)                           | `integer` \| `null`                                                    |          | Maximum CPU memory budget in MiB.                                                                                                                                                                                                                                           |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                                                            | `string`[] \| `null`                                                   |          | Enabled osu!standard mods by acronym or name (for example `["HD", "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides gameplay for storyboard showcases) when neither `replayPath` nor `replayMode` is given; an empty list enables NoMod (visible gameplay). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                                                        | `string`                                                               | yes      | The output path: the video/GIF file, or the output directory for exported frames.                                                                                                                                                                                           |
| `outputDir` (TypeScript, WebAssembly, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++)                                  | `string` \| `null`                                                     |          | The output directory for `Media.exportStoryboardFrames` (overrides `output` when set).                                                                                                                                                                                      |
| `pixelFormat` (TypeScript, WebAssembly, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++)                            | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null`           |          | The output pixel format (default `yuv420p`).                                                                                                                                                                                                                                |
| `preset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Preset` (C#, Go)                                                        | [VideoPreset](/reference/sdk/models/v#VideoPreset) \| `null`           |          | The encoder speed/size trade-off (ffmpeg `-preset`; native only).                                                                                                                                                                                                           |
| `replayMode` (TypeScript, WebAssembly, Java, Python) · `ReplayMode` (C#, Go) · `replay_mode` (Rust, C++)                               | [ReplayMode](/reference/sdk/models/r#ReplayMode) \| `null`             |          | How to produce cursor input when no `replayPath` is given (default: generated by the active automation mod; an explicit `replayPath` wins).                                                                                                                                 |
| `replayPath` (TypeScript, WebAssembly, Java, Python) · `ReplayPath` (C#, Go) · `replay_path` (Rust, C++)                               | `string` \| `null`                                                     |          | An `.osr` replay file whose cursor is rendered over the gameplay.                                                                                                                                                                                                           |
| `resolutionX` (TypeScript, WebAssembly, Java, Python) · `ResolutionX` (C#, Go) · `resolution_x` (Rust, C++)                            | `number` \| `null`                                                     |          | The storyboard playfield width in pixels (default `854`, the widescreen field centered on `x = 320` with bounds `-107..747`).                                                                                                                                               |
| `resolutionY` (TypeScript, WebAssembly, Java, Python) · `ResolutionY` (C#, Go) · `resolution_y` (Rust, C++)                            | `number` \| `null`                                                     |          | The storyboard playfield height in pixels (default `480`).                                                                                                                                                                                                                  |
| `resourceDir` (TypeScript, WebAssembly, Java, Python) · `ResourceDir` (C#, Go) · `resource_dir` (Rust, C++)                            | `string`                                                               | yes      | The directory textures are resolved against.                                                                                                                                                                                                                                |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go)                                                    | [ExportSegment](/reference/sdk/models/e#ExportSegment)[] \| `null`     |          | Export several time ranges at once: one video/GIF file or frame directory per segment. Each segment's missing `start`/`end` falls back to the request's.                                                                                                                    |
| `skinHitsounds` (TypeScript, WebAssembly, Java, Python) · `SkinHitsounds` (C#, Go) · `skin_hitsounds` (Rust, C++)                      | `boolean` \| `null`                                                    |          | Use the skin's hitsound samples instead of samples from `mapsetPath` (default `false`).                                                                                                                                                                                     |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++)                                     | `string` \| `null`                                                     |          | A skin folder path or `.osk` archive used to draw hit objects and resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).                                                                                                                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                          | `number` \| `null`                                                     |          | The start time in seconds in the beatmap/audio timeline (default: the beatmap's `PreviewTime` when set, otherwise `0` for a beatmap/audio timeline or the storyboard's first command without one; negative storyboard pre-roll is preserved by shifting).                   |
| `storyboardDim` (TypeScript, WebAssembly, Java, Python) · `StoryboardDim` (C#, Go) · `storyboard_dim` (Rust, C++)                      | `number` \| `null`                                                     |          | How much to darken the storyboard under the gameplay (`0` = none, `1` = fully black); values above `1` are treated as percentages.                                                                                                                                          |
| `storyboardOpacity` (TypeScript, WebAssembly, Java, Python) · `StoryboardOpacity` (C#, Go) · `storyboard_opacity` (Rust, C++)          | `number` \| `null`                                                     |          | Opacity of the storyboard composite (all storyboard sprites grouped together, above and below the gameplay layer), from `0` (transparent) to `1` (opaque; default). The composite is flattened before fading.                                                               |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                                            | `string`                                                               | yes      | The `.osb` storyboard text.                                                                                                                                                                                                                                                 |
| `thumbnailPath` (TypeScript, WebAssembly, Java, Python) · `ThumbnailPath` (C#, Go) · `thumbnail_path` (Rust, C++)                      | `string` \| `null`                                                     |          | An explicit thumbnail image path (default: the beatmap background, or a frame at `PreviewTime + 5s` when available).                                                                                                                                                        |
| `thumbnailTime` (TypeScript, WebAssembly, Java, Python) · `ThumbnailTime` (C#, Go) · `thumbnail_time` (Rust, C++)                      | `number` \| `null`                                                     |          | The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).                                                                                                                                                                                                         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                            | `number` \| `null`                                                     |          | `Media.exportStoryboardFrames` only: export just the frame at this time in seconds (same timeline as `start`).                                                                                                                                                              |
| `times` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Times` (C#, Go)                                                          | `number`[] \| `null`                                                   |          | `Media.exportStoryboardFrames` only: export just the frames at these times in seconds (same timeline as `start`), one file each.                                                                                                                                            |
| `videoBitrate` (TypeScript, WebAssembly, Java, Python) · `VideoBitrate` (C#, Go) · `video_bitrate` (Rust, C++)                         | `integer` \| `null`                                                    |          | The video bitrate in kbit/s (unset: quality-based, from `crf`).                                                                                                                                                                                                             |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                          | `integer`                                                              | yes      | The output width in pixels.                                                                                                                                                                                                                                                 |

## StorybrewScriptOptions {#StorybrewScriptOptions}

Options for [`storybrew`].

| Name                                                                                                                     | Type                | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------ | ------------------- | -------- | ----------------------------------------------------------------------- |
| `className` (TypeScript, WebAssembly, Java, Python) · `ClassName` (C#, Go) · `class_name` (Rust, C++)                    | `string` \| `null`  |          | The entry class name (`OsbScript`).                                     |
| `includeSource` (TypeScript, WebAssembly, Java, Python) · `IncludeSource` (C#, Go) · `include_source` (Rust, C++)        | `boolean` \| `null` |          | Emit the editable source files into `scriptslibrary/` (default `true`). |
| `namespace` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Namespace` (C#, Go)                                    | `string` \| `null`  |          | The entry namespace (`StorybrewScripts`).                               |
| `sourceClassName` (TypeScript, WebAssembly, Java, Python) · `SourceClassName` (C#, Go) · `source_class_name` (Rust, C++) | `string` \| `null`  |          | The source class name (`OsbScriptSource`).                              |
| `sourceNamespace` (TypeScript, WebAssembly, Java, Python) · `SourceNamespace` (C#, Go) · `source_namespace` (Rust, C++)  | `string` \| `null`  |          | The source namespace (`OsbScripts.Generated`).                          |

## StringResult {#StringResult}

A single string value.

| Name                                                                          | Type     | Required | Description           |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `string` | yes      | The resulting string. |

## StrokeRequest {#StrokeRequest}

A polyline stroking request.

| Name                                                                            | Type                                         | Required | Description                                         |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------------------------------- |
| `closed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Closed` (C#, Go) | `boolean` \| `null`                          |          | Whether the centreline is closed (default `false`). |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2)[] | yes      | The centreline points.                              |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                     | yes      | The total stroke width.                             |

## StrokeTaper {#StrokeTaper}

A variable stroke width profile: linear taper from `start` to `end` times a
sine wave of `wave` amplitude at `wave_frequency` cycles over the path.

| Name                                                                                                              | Type     | Required | Description                                                  |
| ----------------------------------------------------------------------------------------------------------------- | -------- | -------- | ------------------------------------------------------------ |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                         | `number` | yes      | Width multiplier at the end of the stroke (1 = unchanged).   |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                     | `number` | yes      | Width multiplier at the start of the stroke (1 = unchanged). |
| `wave` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Wave` (C#, Go)                                       | `number` |          | Wave amplitude as a fraction of the width (0 = no wave).     |
| `waveFrequency` (TypeScript, WebAssembly, Java, Python) · `WaveFrequency` (C#, Go) · `wave_frequency` (Rust, C++) | `number` |          | Wave frequency in cycles over the whole stroke.              |

## SubdivisionRequest {#SubdivisionRequest}

Subdivide a sprite into cells across a grid for rendering or spatial indexing.

| Name                                                                                                     | Type                                                           | Required | Description                              |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ---------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                          | `number`[]                                                     | yes      | The sprite anchor in local `0..1` space. |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2)                     | yes      | The source bitmap size.                  |
| `context` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Context` (C#, Go)                        | [ProjectionContext](/reference/sdk/models/p#ProjectionContext) | yes      | The projected sprite context.            |
| `projection` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Projection` (C#, Go)                  | [SpriteProjection](/reference/sdk/models/s#SpriteProjection)   | yes      | The subdivision strategy.                |

## SubdivisionResult {#SubdivisionResult}

The subdivision result.

| Name                                                                                    | Type                                                         | Required | Description                              |
| --------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------- |
| `cells` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cells` (C#, Go)           | [SubSpriteOutput](/reference/sdk/models/s#SubSpriteOutput)[] | yes      | The cells.                               |
| `reason` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reason` (C#, Go)         | `string`                                                     | yes      | A human-readable reason for the result.  |
| `subdivided` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Subdivided` (C#, Go) | `boolean`                                                    | yes      | Whether more than one cell was produced. |

## SubSpriteOutput {#SubSpriteOutput}

One subdivided cell.

| Name                                                                                | Type                                       | Required | Description                    |
| ----------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------ |
| `depth` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Depth` (C#, Go)       | `number`                                   | yes      | The depth.                     |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)       | `integer`[]                                | yes      | The cell index.                |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)     | `integer`                                  | yes      | The osu! origin id.            |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | Screen position.               |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go) | `number`                                   | yes      | Screen rotation in radians.    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2) | yes      | Screen scale.                  |
| `uv` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Uv` (C#, Go)             | `number`[][]                               | yes      | The `[min, max]` UV rectangle. |
