---
title: Models · K
outline: [2]
---

# Models · K

## Keyframe1 {#Keyframe1}

A keyframed scalar.

| Name                                                                          | Type     | Required | Description                        |
| ----------------------------------------------------------------------------- | -------- | -------- | ---------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` | yes      | The keyframe time in milliseconds. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | The scalar keyframe value.         |

## Keyframe2 {#Keyframe2}

A keyframed 2D value.

| Name                                                                          | Type       | Required | Description                        |
| ----------------------------------------------------------------------------- | ---------- | -------- | ---------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`   | yes      | The keyframe time in milliseconds. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number`[] | yes      | The value `[x, y]`.                |

## Keyframe3 {#Keyframe3}

A keyframed 3D value.

| Name                                                                          | Type       | Required | Description                        |
| ----------------------------------------------------------------------------- | ---------- | -------- | ---------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`   | yes      | The keyframe time in milliseconds. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number`[] | yes      | The value `[x, y, z]`.             |

## Keyframe4 {#Keyframe4}

A keyframed RGBA colour.

| Name                                                                          | Type       | Required | Description                        |
| ----------------------------------------------------------------------------- | ---------- | -------- | ---------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`   | yes      | The keyframe time in milliseconds. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number`[] | yes      | The value `[r, g, b, a]`.          |

## KeyframeAlignKeyframesRequest {#KeyframeAlignKeyframesRequest}

Snap keyframe times to a beat grid with optional offset and subdivision.

| Name                                                                                      | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `beat` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beat` (C#, Go)               | `number` \| `null`                                                               |          | The alignment beat duration.                              |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)         | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)       | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)               | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `offset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Offset` (C#, Go)           | `number` \| `null`                                                               |          | The alignment offset.                                     |
| `subdivision` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Subdivision` (C#, Go) | `integer` \| `null`                                                              |          | The alignment subdivision.                                |

## KeyframeEaseKeyframesRequest {#KeyframeEaseKeyframesRequest}

Re-ease keyframe spans by inserting intermediate samples for the requested easing.

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)     | [EasingValue](/reference/sdk/models/e#EasingValue)                               | yes      | The easing function.                                      |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)   | `integer` \| `null`                                                              |          | The sample count.                                         |

## KeyframeFlattenRequest {#KeyframeFlattenRequest}

Collapse a keyframe channel to a constant value using the chosen mode.

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `axis` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Axis` (C#, Go)         | [ChannelAxis](/reference/sdk/models/c#ChannelAxis) \| `null`                     |          | The channel axis.                                         |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)         | [FlattenMode](/reference/sdk/models/f#FlattenMode) \| `null`                     |          | The flatten mode.                                         |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)       | `number` \| `null`                                                               |          | The constant value when `mode` is `value`.                |

## KeyframeLoopKeyframesRequest {#KeyframeLoopKeyframesRequest}

Repeat a keyframe channel several times, optionally ping-ponging copies.

| Name                                                                                               | Type                                                                             | Required | Description                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                  | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                      | `integer` \| `null`                                                              |          | The repeat count.                                         |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                          | `number` \| `null`                                                               |          | The range end time.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `pingPong` (TypeScript, WebAssembly, Java, Python) · `PingPong` (C#, Go) · `ping_pong` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether repeats ping-pong.                                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                      | `number` \| `null`                                                               |          | The range start time.                                     |

## KeyframeMergeKeyframesRequest {#KeyframeMergeKeyframesRequest}

Blend a second keyframe channel into the first by the requested amount.

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `amount` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amount` (C#, Go)     | `number` \| `null`                                                               |          | The merge amount.                                         |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)       | [Channel2d](/reference/sdk/models/c#Channel2d)                                   | yes      | The second keyframe channel.                              |

## KeyframeMirrorRequest {#KeyframeMirrorRequest}

Reflect keyframe values about a pivot value.

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `axis` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Axis` (C#, Go)         | [ChannelAxis](/reference/sdk/models/c#ChannelAxis) \| `null`                     |          | The channel axis.                                         |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)       | `number` \| `null`                                                               |          | The mirror pivot value.                                   |

## KeyframeOffsetKeyframesRequest {#KeyframeOffsetKeyframesRequest}

Offset keyframe values by a scalar delta or a delta channel.

| Name                                                                                                           | Type                                                                             | Required | Description                                               |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                              | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                            | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go)                                  | `number` \| `null`                                                               |          | The offset delta.                                         |
| `deltaChannel` (TypeScript, WebAssembly, Java, Python) · `DeltaChannel` (C#, Go) · `delta_channel` (Rust, C++) | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | A delta channel for offsetting.                           |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                                    | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |

## KeyframePulseRequest {#KeyframePulseRequest}

Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.

| Name                                                                                  | Type               | Required | Description           |
| ------------------------------------------------------------------------------------- | ------------------ | -------- | --------------------- |
| `amplitude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Amplitude` (C#, Go) | `number` \| `null` |          | The pulse amplitude.  |
| `base` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Base` (C#, Go)           | `number` \| `null` |          | The pulse base value. |
| `duration` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Duration` (C#, Go)   | `number` \| `null` |          | The pulse duration.   |
| `frequency` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frequency` (C#, Go) | `number` \| `null` |          | The pulse frequency.  |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)         | `number` \| `null` |          | The pulse phase.      |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)           | `number` \| `null` |          | The sample step.      |

## KeyframeRandomizeRequest {#KeyframeRandomizeRequest}

Add seeded jitter to keyframe values within the requested range and step.

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `axis` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Axis` (C#, Go)         | [ChannelAxis](/reference/sdk/models/c#ChannelAxis) \| `null`                     |          | The channel axis.                                         |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)           | `number` \| `null`                                                               |          | The randomization maximum.                                |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)           | `number` \| `null`                                                               |          | The randomization minimum.                                |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)         | `integer` \| `null`                                                              |          | The deterministic randomization seed.                     |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)         | `number` \| `null`                                                               |          | The sample step.                                          |

## KeyframeRepeatKeyframesRequest {#KeyframeRepeatKeyframesRequest}

Repeat a keyframe channel several times across a time span.

| Name                                                                                               | Type                                                                             | Required | Description                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)                  | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                      | `integer` \| `null`                                                              |          | The repeat count.                                         |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                          | `number` \| `null`                                                               |          | The range end time.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `pingPong` (TypeScript, WebAssembly, Java, Python) · `PingPong` (C#, Go) · `ping_pong` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether repeats ping-pong.                                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                      | `number` \| `null`                                                               |          | The range start time.                                     |

## KeyframeResampleKeyframesRequest {#KeyframeResampleKeyframesRequest}

Resample a keyframe channel to a fixed time step or sample count.

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)       | `integer` \| `null`                                                              |          | The sample count.                                         |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)         | `number` \| `null`                                                               |          | The sample step.                                          |

## KeyframeReverseKeyframesRequest {#KeyframeReverseKeyframesRequest}

Reverse keyframe timing within a time range while preserving values.

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                                               |          | The range end time.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                                               |          | The range start time.                                     |

## KeyframeSampling {#KeyframeSampling}

How a keyframe list is reduced (every field optional).

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                          |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------ |
| `algorithm` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Algorithm` (C#, Go)                                | [SamplingAlgorithm](/reference/sdk/models/s#SamplingAlgorithm) \| `null` |          | The reduction algorithm (default `DouglasPeucker`).                                  |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                  | `integer` \| `null`                                                      |          | Decimal places kept values are rounded to (default `3`; `7` or more skips rounding). |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`               |          | Converts selected easings into sampled linear keyframes (disabled by default).       |
| `endThreshold` (TypeScript, WebAssembly, Java, Python) · `EndThreshold` (C#, Go) · `end_threshold` (Rust, C++)       | `number` \| `null`                                                       |          | Milliseconds before the last keyframe kept as sampled (default `0`).                 |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                                | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null`     |          | Jitter smoothing applied before reducing (default: off).                             |
| `startThreshold` (TypeScript, WebAssembly, Java, Python) · `StartThreshold` (C#, Go) · `start_threshold` (Rust, C++) | `number` \| `null`                                                       |          | Milliseconds from the first keyframe kept as sampled (default `0`).                  |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                       |          | Drop samples closer than this many milliseconds first (default: keep all).           |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                                | `number` \| `null`                                                       |          | The largest error a reduced segment may have, in the values' units (default `0.01`). |

## KeyframeScaleKeyframesRequest {#KeyframeScaleKeyframesRequest}

Multiply keyframe values by a scaling factor.

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go)     | `number`                                                                         | yes      | The scaling factor.                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |

## KeyframeScatterRequest {#KeyframeScatterRequest}

Generate seeded scattered 3D points around a center with a spread.

| Name                                                                            | Type                                                 | Required | Description                           |
| ------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)   | `integer` \| `null`                                  |          | The point count.                      |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)       | [Vector4](/reference/sdk/models/v#Vector4) \| `null` |          | The maximum corner.                   |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)       | [Vector4](/reference/sdk/models/v#Vector4) \| `null` |          | The minimum corner.                   |
| `seed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Seed` (C#, Go)     | `integer` \| `null`                                  |          | The deterministic randomization seed. |
| `spread` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Spread` (C#, Go) | `number` \| `null`                                   |          | The scatter spread.                   |

## KeyframeSimplifyKeyframesRequest {#KeyframeSimplifyKeyframesRequest}

Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.

| Name                                                                                  | Type                                                                             | Required | Description                                               |
| ------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)     | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)   | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)   | `integer` \| `null`                                                              |          | The decimal precision.                                    |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)           | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go) | `number` \| `null`                                                               |          | The simplification tolerance.                             |

## KeyframeSmoothKeyframesRequest {#KeyframeSmoothKeyframesRequest}

Smooth keyframe values with a moving-average window.

| Name                                                                                | Type                                                                             | Required | Description                                               |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | --------------------------------------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`                         |          | The keyframe channel to transform.                        |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go) | [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[] \| `null`       |          | A command list to transform through its keyframe channel. |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)         | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The command kind for command-based transforms.            |
| `window` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Window` (C#, Go)     | `integer` \| `null`                                                              |          | The smoothing window size.                                |

## KeyframesResult {#KeyframesResult}

The processed keyframes.

| Name                                                                                  | Type                                                         | Required | Description    |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | -------------- |
| `keyframes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Keyframes` (C#, Go) | [ChannelKeyframe](/reference/sdk/models/c#ChannelKeyframe)[] | yes      | The keyframes. |

## KeyframeStaggerRequest {#KeyframeStaggerRequest}

Return the stagger offset for an element index and step.

| Name                                                                          | Type      | Required | Description        |
| ----------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The stagger index. |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)   | `number`  | yes      | The stagger step.  |

## KeyframeTransformResult {#KeyframeTransformResult}

The result of a keyframe transform.

| Name                                                                          | Type                                                                     | Required | Description                              |
| ----------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ---------------------------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [KeyframeTransformValue](/reference/sdk/models/k#KeyframeTransformValue) | yes      | The transformed channel or command list. |

## KeyframeTransformValue {#KeyframeTransformValue}

A transformed keyframe channel or command list.

One of [Channel2d](/reference/sdk/models/c#Channel2d), [StoryboardCommand](/reference/sdk/models/s#StoryboardCommand)[].
