---
title: Models · F
outline: [2]
---

# Models · F

## FadeSampling {#FadeSampling}

Sampling for generated `fade` commands; tolerance in opacity (default
`0.001`).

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

## FftFrequencyRequest {#FftFrequencyRequest}

Query the FFT frequency for an audio path or custom override.

| Name                                                                                                                    | Type               | Required | Description                                                   |
| ----------------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------- |
| `customFrequency` (TypeScript, WebAssembly, Java, Python) · `CustomFrequency` (C#, Go) · `custom_frequency` (Rust, C++) | `number` \| `null` |          | A positive custom frequency override in hertz.                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                             | `string` \| `null` |          | Optional audio path (relative to the mapset root) to inspect. |

## FftRequest {#FftRequest}

An FFT request against a `.wav` file.

| Name                                                                                                                                 | Type                                                     | Required | Description                                                         |
| ------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ------------------------------------------------------------------- |
| `cutoff` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Cutoff` (C#, Go)                                                      | `number` \| `null`                                       |          | A normalization cut-off fraction in `0..=1`.                        |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                                                      | [OsbEasing](/reference/sdk/models/o#OsbEasing) \| `null` |          | The easing applied across the bins.                                 |
| `floatingPointValues` (TypeScript, WebAssembly, Java, Python) · `FloatingPointValues` (C#, Go) · `floating_point_values` (Rust, C++) | `integer` \| `null`                                      |          | Number of raw FFT floating-point values (default 1024).             |
| `frequencyCutoff` (TypeScript, WebAssembly, Java, Python) · `FrequencyCutoff` (C#, Go) · `frequency_cutoff` (Rust, C++)              | `number` \| `null`                                       |          | A frequency cut-off in hertz.                                       |
| `lengthMultiplier` (TypeScript, WebAssembly, Java, Python) · `LengthMultiplier` (C#, Go) · `length_multiplier` (Rust, C++)           | `integer` \| `null`                                      |          | Output length multiplier (source default 10 for advanced sampling). |
| `magnitudes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Magnitudes` (C#, Go)                                              | `integer` \| `null`                                      |          | Number of frequency bins.                                           |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                                          | `string`                                                 | yes      | Path to the audio file.                                             |
| `splitChannels` (TypeScript, WebAssembly, Java, Python) · `SplitChannels` (C#, Go) · `split_channels` (Rust, C++)                    | `boolean` \| `null`                                      |          | Whether to duplicate each bin into separate channel values.         |
| `stretch` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stretch` (C#, Go)                                                    | `number` \| `null`                                       |          | Spectrum stretch factor (1.0 by default).                           |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                          | `number` \| `null`                                       |          | Sample time in milliseconds.                                        |

## FftResult {#FftResult}

FFT magnitudes.

| Name                                                                                    | Type       | Required | Description                          |
| --------------------------------------------------------------------------------------- | ---------- | -------- | ------------------------------------ |
| `magnitudes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Magnitudes` (C#, Go) | `number`[] | yes      | The magnitude of each frequency bin. |

## FilesystemContext {#FilesystemContext}

The filesystem context a generator request runs in.

One of `"native"`, `"memory"`.

## FillRule {#FillRule}

How the interior of a shape with multiple contours is filled.

One of `"NonZero"`, `"EvenOdd"`.

## FitRequest {#FitRequest}

A curve-fitting request: approximate a polyline with cubic Béziers.

| Name                                                                                  | Type                                         | Required | Description                    |
| ------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------ |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2)[] | yes      | The points to fit.             |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go) | `number`                                     | yes      | The maximum allowed deviation. |

## FitResult {#FitResult}

The fitted cubic Bézier segments.

| Name                                                                            | Type                                             | Required | Description                                                |
| ------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------------------------------------------------- |
| `curves` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Curves` (C#, Go) | [CurveSpec](/reference/sdk/models/c#CurveSpec)[] | yes      | One cubic Bézier (four control points) per fitted segment. |

## FlattenMode {#FlattenMode}

How flatten operations reduce a command or keyframe channel to a constant.

One of `"mean"`, `"first"`, `"last"`, `"value"`.

## FrameImageFormat {#FrameImageFormat}

The image format for exported storyboard frames.

One of `"png"`, `"jpeg"`.

## FrameIndexResult {#FrameIndexResult}

An animation frame query result.

| Name                                                                          | Type      | Required | Description                 |
| ----------------------------------------------------------------------------- | --------- | -------- | --------------------------- |
| `frame` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frame` (C#, Go) | `integer` | yes      | The zero-based frame index. |

## FrameResult {#FrameResult}

The result of a frame extraction.

| Name                                                                                                  | Type                                                         | Required | Description                                                                            |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | -------------------------------------------------------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `integer`                                                    | yes      | The number of frames written.                                                          |
| `files` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Files` (C#, Go)                         | `string`[]                                                   |          | The files written for `time`/`times`, in the order the times were given.               |
| `outputDir` (TypeScript, WebAssembly, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++) | `string`                                                     | yes      | The directory the frames were written into.                                            |
| `pattern` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pattern` (C#, Go)                     | `string`                                                     | yes      | The frame filename pattern (`frame_%04d.png`).                                         |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go)                   | [ExportedSegment](/reference/sdk/models/e#ExportedSegment)[] |          | One entry per exported segment when `segments` was given; `count` is then their total. |

## FrameStats {#FrameStats}

The load of one frame.

| Name                                                                                                                                   | Type      | Required | Description                                                     |
| -------------------------------------------------------------------------------------------------------------------------------------- | --------- | -------- | --------------------------------------------------------------- |
| `batches` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Batches` (C#, Go)                                                      | `integer` | yes      | Draw batches.                                                   |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                                                    | `integer` | yes      | The command cost of the active sprites.                         |
| `effectiveCommands` (TypeScript, WebAssembly, Java, Python) · `EffectiveCommands` (C#, Go) · `effective_commands` (Rust, C++)          | `integer` | yes      | The command cost of the sprites that reach the screen.          |
| `incompatibleCommands` (TypeScript, WebAssembly, Java, Python) · `IncompatibleCommands` (C#, Go) · `incompatible_commands` (Rust, C++) | `boolean` | yes      | Whether an active sprite mixes incompatible commands.           |
| `overlappedCommands` (TypeScript, WebAssembly, Java, Python) · `OverlappedCommands` (C#, Go) · `overlapped_commands` (Rust, C++)       | `boolean` | yes      | Whether an active sprite has overlapping commands.              |
| `screenFill` (TypeScript, WebAssembly, Java, Python) · `ScreenFill` (C#, Go) · `screen_fill` (Rust, C++)                               | `number`  | yes      | The drawn area over the widescreen area (overdraw, in screens). |
| `sprites` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprites` (C#, Go)                                                      | `integer` | yes      | Active sprites.                                                 |
| `textureMemoryMb` (TypeScript, WebAssembly, Java, Python) · `TextureMemoryMb` (C#, Go) · `texture_memory_mb` (Rust, C++)               | `number`  | yes      | The memory of the textures the frame draws, in MB (RGBA).       |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                            | `number`  | yes      | The frame time in milliseconds.                                 |

## FrameStatsOptions {#FrameStatsOptions}

How the frames are sampled.

| Name                                                                                                           | Type                                                    | Required | Description                                                                                                                             |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                      | `number` \| `null`                                      |          | The last sampled time (default: the storyboard's last command).                                                                         |
| `interval` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Interval` (C#, Go)                            | `number`                                                |          | The sampling interval in milliseconds (default `100`).                                                                                  |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                  | `number` \| `null`                                      |          | The first sampled time (default: the storyboard's first command).                                                                       |
| `textureSizes` (TypeScript, WebAssembly, Java, Python) · `TextureSizes` (C#, Go) · `texture_sizes` (Rust, C++) | map<string, [Vector2](/reference/sdk/models/v#Vector2)> |          | Texture sizes in pixels by texture path. Without a sprite's size its commands count as effective, and it adds no screen fill or memory. |

## FrameStatsReport {#FrameStatsReport}

The sampled frames' worst values.

| Name                                                                                                                              | Type                                             | Required | Description                                         |
| --------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------------------- |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)                                                   | `integer`                                        | yes      | The number of frames sampled.                       |
| `peakBatches` (TypeScript, WebAssembly, Java, Python) · `PeakBatches` (C#, Go) · `peak_batches` (Rust, C++)                       | [FrameStats](/reference/sdk/models/f#FrameStats) | yes      | The frame with the most draw batches.               |
| `peakCommands` (TypeScript, WebAssembly, Java, Python) · `PeakCommands` (C#, Go) · `peak_commands` (Rust, C++)                    | [FrameStats](/reference/sdk/models/f#FrameStats) | yes      | The frame with the highest command cost.            |
| `peakHiddenCommands` (TypeScript, WebAssembly, Java, Python) · `PeakHiddenCommands` (C#, Go) · `peak_hidden_commands` (Rust, C++) | [FrameStats](/reference/sdk/models/f#FrameStats) | yes      | The frame with the most commands on hidden sprites. |
| `peakScreenFill` (TypeScript, WebAssembly, Java, Python) · `PeakScreenFill` (C#, Go) · `peak_screen_fill` (Rust, C++)             | [FrameStats](/reference/sdk/models/f#FrameStats) | yes      | The frame with the most overdraw.                   |
| `peakSprites` (TypeScript, WebAssembly, Java, Python) · `PeakSprites` (C#, Go) · `peak_sprites` (Rust, C++)                       | [FrameStats](/reference/sdk/models/f#FrameStats) | yes      | The frame with the most active sprites.             |
| `peakTextureMemory` (TypeScript, WebAssembly, Java, Python) · `PeakTextureMemory` (C#, Go) · `peak_texture_memory` (Rust, C++)    | [FrameStats](/reference/sdk/models/f#FrameStats) | yes      | The frame with the most texture memory.             |

## FrameStatsRequest {#FrameStatsRequest}

A frame-load analysis request for the storyboard model.

| Name                                                                                    | Type                                                                     | Required | Description                                                              |
| --------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)       | [FrameStatsOptions](/reference/sdk/models/f#FrameStatsOptions) \| `null` |          | How the frames are sampled (every 100ms over the storyboard by default). |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard)                         | yes      | The storyboard model.                                                    |

## FrameStatsResult {#FrameStatsResult}

The worst sampled frames plus the findings above the load limits.

| Name                                                                                      | Type                                                         | Required | Description                         |
| ----------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------- |
| `diagnostics` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Diagnostics` (C#, Go) | [DiagnosticReport](/reference/sdk/models/d#DiagnosticReport) | yes      | The frame findings (`osb.frame.*`). |
| `report` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Report` (C#, Go)           | [FrameStatsReport](/reference/sdk/models/f#FrameStatsReport) | yes      | The worst frame of each measure.    |
