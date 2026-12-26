---
title: Models · H
outline: [2]
---

# Models · H

## Handle {#Handle}

A stable handle to a sprite in a runtime's storyboard.

| Name                                                                            | Type      | Required | Description                          |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer index the sprite lives on. |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite index within its layer.   |

## HandleRequest {#HandleRequest}

A sprite handle pair.

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

## HelperRequest {#HelperRequest}

A motion-graphics helper call: a helper `name` plus its input.

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

## HelperResult {#HelperResult}

A dynamic motion-graphics helper result whose shape depends on the invoked helper.

| Name                                                                          | Type     | Required | Description                                               |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `object` | yes      | The raw JSON result value returned by the invoked helper. |

## HitObject {#HitObject}

A single beatmap hit object.

| Name                                                                                                                              | Type                                                       | Required | Description                                                                |
| --------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------------------------------------------------- |
| `additions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additions` (C#, Go)                                             | `integer`                                                  | yes      | The raw osu! hit-sound bitfield.                                           |
| `additionsSampleSet` (TypeScript, WebAssembly, Java, Python) · `AdditionsSampleSet` (C#, Go) · `additions_sample_set` (Rust, C++) | [SampleSet](/reference/sdk/models/s#SampleSet)             | yes      | The sample set used by the object's hitsound additions.                    |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                     | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The combo color assigned to the object.                                    |
| `colorIndex` (TypeScript, WebAssembly, Java, Python) · `ColorIndex` (C#, Go) · `color_index` (Rust, C++)                          | `integer`                                                  | yes      | The combo color index.                                                     |
| `comboIndex` (TypeScript, WebAssembly, Java, Python) · `ComboIndex` (C#, Go) · `combo_index` (Rust, C++)                          | `integer`                                                  | yes      | The one-based combo number.                                                |
| `comboOffset` (TypeScript, WebAssembly, Java, Python) · `ComboOffset` (C#, Go) · `combo_offset` (Rust, C++)                       | `integer`                                                  | yes      | The combo offset encoded in the object flags (`0..=7`).                    |
| `customSampleSet` (TypeScript, WebAssembly, Java, Python) · `CustomSampleSet` (C#, Go) · `custom_sample_set` (Rust, C++)          | `integer`                                                  | yes      | The custom sample-set index.                                               |
| `endPosition` (TypeScript, WebAssembly, Java, Python) · `EndPosition` (C#, Go) · `end_position` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2)                 | yes      | The object's position at its end time.                                     |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                   | `number`                                                   | yes      | The object's end time in milliseconds (equal to `start_time` for circles). |
| `flags` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flags` (C#, Go)                                                     | `integer`                                                  | yes      | The raw osu! object-type/flags bitfield.                                   |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                                                       | [HitObjectKind](/reference/sdk/models/h#HitObjectKind)     | yes      | The object kind.                                                           |
| `newCombo` (TypeScript, WebAssembly, Java, Python) · `NewCombo` (C#, Go) · `new_combo` (Rust, C++)                                | `boolean`                                                  | yes      | Whether the object starts a new combo.                                     |
| `nodeSamples` (TypeScript, WebAssembly, Java, Python) · `NodeSamples` (C#, Go) · `node_samples` (Rust, C++)                       | [HitSample](/reference/sdk/models/h#HitSample)[]           |          | Resolved per-node samples for sliders (head, repeats..., tail).            |
| `samplePath` (TypeScript, WebAssembly, Java, Python) · `SamplePath` (C#, Go) · `sample_path` (Rust, C++)                          | `string`                                                   | yes      | The optional custom sample filename.                                       |
| `sampleSet` (TypeScript, WebAssembly, Java, Python) · `SampleSet` (C#, Go) · `sample_set` (Rust, C++)                             | [SampleSet](/reference/sdk/models/s#SampleSet)             | yes      | The sample set used by the object.                                         |
| `slider` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Slider` (C#, Go)                                                   | [SliderData](/reference/sdk/models/s#SliderData) \| `null` |          | Slider geometry, when the object is a slider.                              |
| `stackHeight` (TypeScript, WebAssembly, Java, Python) · `StackHeight` (C#, Go) · `stack_height` (Rust, C++)                       | `integer`                                                  | yes      | The stacking height used for visual offsets.                               |
| `stackOffset` (TypeScript, WebAssembly, Java, Python) · `StackOffset` (C#, Go) · `stack_offset` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2)                 | yes      | The visual stacking offset in storyboard pixels.                           |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                             | `number`                                                   | yes      | The object's start time in milliseconds.                                   |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                                                   | `number`                                                   | yes      | The sample volume (`0..=100`).                                             |
| `x` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `X` (C#, Go)                                                             | `number`                                                   | yes      | Horizontal playfield position in osu! pixels.                              |
| `y` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Y` (C#, Go)                                                             | `number`                                                   | yes      | Vertical playfield position in osu! pixels.                                |

## HitObjectKind {#HitObjectKind}

A beatmap hit object kind.

One of `"Circle"`, `"Slider"`, `"Spinner"`, `"Hold"`.

## HitObjectPositionRequest {#HitObjectPositionRequest}

A position query against one hit object.

| Name                                                                                                  | Type                                           | Required | Description                                                           |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | --------------------------------------------------------------------- |
| `hitObject` (TypeScript, WebAssembly, Java, Python) · `HitObject` (C#, Go) · `hit_object` (Rust, C++) | [HitObject](/reference/sdk/models/h#HitObject) | yes      | The hit object to sample (only this object is sent, not its beatmap). |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                           | `number`                                       | yes      | The query time in milliseconds.                                       |

## HitObjectsResult {#HitObjectsResult}

A list of hit objects.

| Name                                                                                                     | Type                                             | Required | Description      |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------- |
| `hitObjects` (TypeScript, WebAssembly, Java, Python) · `HitObjects` (C#, Go) · `hit_objects` (Rust, C++) | [HitObject](/reference/sdk/models/h#HitObject)[] | yes      | The hit objects. |

## HitSample {#HitSample}

One resolved sample specification for a hit object or slider node.

| Name                                                                                                                              | Type                                           | Required | Description                                                      |
| --------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ---------------------------------------------------------------- |
| `additions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additions` (C#, Go)                                             | `integer`                                      | yes      | The raw osu! hit-sound bitfield for this node.                   |
| `additionsSampleSet` (TypeScript, WebAssembly, Java, Python) · `AdditionsSampleSet` (C#, Go) · `additions_sample_set` (Rust, C++) | [SampleSet](/reference/sdk/models/s#SampleSet) | yes      | The effective sample set for the hitsound additions.             |
| `customSampleSet` (TypeScript, WebAssembly, Java, Python) · `CustomSampleSet` (C#, Go) · `custom_sample_set` (Rust, C++)          | `integer`                                      | yes      | The effective custom sample-set index (suffix used when `>= 2`). |
| `samplePath` (TypeScript, WebAssembly, Java, Python) · `SamplePath` (C#, Go) · `sample_path` (Rust, C++)                          | `string`                                       | yes      | The optional custom sample filename.                             |
| `sampleSet` (TypeScript, WebAssembly, Java, Python) · `SampleSet` (C#, Go) · `sample_set` (Rust, C++)                             | [SampleSet](/reference/sdk/models/s#SampleSet) | yes      | The effective sample set for the normal sample.                  |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                                                   | `number`                                       | yes      | The effective sample volume (`0..=100`).                         |

## HitsoundEvent {#HitsoundEvent}

One scheduled hitsound event.

| Name                                                                                | Type               | Required | Description                                           |
| ----------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------------------------- |
| `duration` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Duration` (C#, Go) | `number` \| `null` |          | When set, loop the sample for this many milliseconds. |
| `sample` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sample` (C#, Go)     | `integer`          | yes      | The index into `samples`.                             |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)         | `number`           | yes      | The event start time in milliseconds.                 |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)     | `number`           | yes      | The playback volume (`0..=1`).                        |

## HitsoundSample {#HitsoundSample}

One resolved hitsound sample.

| Name                                                                                  | Type     | Required | Description                                                    |
| ------------------------------------------------------------------------------------- | -------- | -------- | -------------------------------------------------------------- |
| `extension` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Extension` (C#, Go) | `string` | yes      | The sample file extension.                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)           | `string` | yes      | The resolved sample's source key (`mapset:...` or `skin:...`). |

## HitsoundsResult {#HitsoundsResult}

A resolved beatmap hitsound timeline.

| Name                                                                              | Type                                                       | Required | Description                                         |
| --------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------- |
| `events` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Events` (C#, Go)   | [HitsoundEvent](/reference/sdk/models/h#HitsoundEvent)[]   | yes      | The scheduled sample events in chronological order. |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go) | [HitsoundSample](/reference/sdk/models/h#HitsoundSample)[] | yes      | The resolved sample bank.                           |
