---
title: Models · H
outline: [2]
---

# Models · H

## Handle {#Handle}

A stable handle to a sprite in a runtime's storyboard.

| Name                                                               | Type      | Required | Description                          |
| ------------------------------------------------------------------ | --------- | -------- | ------------------------------------ |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer index the sprite lives on. |
| `sprite` (TypeScript, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite index within its layer.   |

## HandleRequest {#HandleRequest}

A sprite handle pair.

| Name                                                               | Type      | Required | Description        |
| ------------------------------------------------------------------ | --------- | -------- | ------------------ |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

## HelperRequest {#HelperRequest}

A motion-graphics helper call: a helper `name` plus its input.

| Name                                                             | Type     | Required | Description                                                                 |
| ---------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

## HelperResult {#HelperResult}

A dynamic motion-graphics helper result whose shape depends on the invoked helper.

| Name                                                             | Type     | Required | Description                                               |
| ---------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------- |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go) | `object` | yes      | The raw JSON result value returned by the invoked helper. |

## HitObject {#HitObject}

A single beatmap hit object.

| Name                                                                                                                 | Type                                                       | Required | Description                                                                |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------------------------------------------------------------- |
| `additions` (TypeScript, Java, Python, Rust, C++) · `Additions` (C#, Go)                                             | `integer`                                                  | yes      | The raw osu! hit-sound bitfield.                                           |
| `additionsSampleSet` (TypeScript, Java, Python) · `AdditionsSampleSet` (C#, Go) · `additions_sample_set` (Rust, C++) | [SampleSet](/reference/sdk/models/s#SampleSet)             | yes      | The sample set used by the object's hitsound additions.                    |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                                                     | [Color4](/reference/sdk/models/c#Color4)                   | yes      | The combo color assigned to the object.                                    |
| `colorIndex` (TypeScript, Java, Python) · `ColorIndex` (C#, Go) · `color_index` (Rust, C++)                          | `integer`                                                  | yes      | The combo color index.                                                     |
| `comboIndex` (TypeScript, Java, Python) · `ComboIndex` (C#, Go) · `combo_index` (Rust, C++)                          | `integer`                                                  | yes      | The one-based combo number.                                                |
| `comboOffset` (TypeScript, Java, Python) · `ComboOffset` (C#, Go) · `combo_offset` (Rust, C++)                       | `integer`                                                  | yes      | The combo offset encoded in the object flags (`0..=7`).                    |
| `customSampleSet` (TypeScript, Java, Python) · `CustomSampleSet` (C#, Go) · `custom_sample_set` (Rust, C++)          | `integer`                                                  | yes      | The custom sample-set index.                                               |
| `endPosition` (TypeScript, Java, Python) · `EndPosition` (C#, Go) · `end_position` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2)                 | yes      | The object's position at its end time.                                     |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                   | `number`                                                   | yes      | The object's end time in milliseconds (equal to `start_time` for circles). |
| `flags` (TypeScript, Java, Python, Rust, C++) · `Flags` (C#, Go)                                                     | `integer`                                                  | yes      | The raw osu! object-type/flags bitfield.                                   |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)                                                       | [HitObjectKind](/reference/sdk/models/h#HitObjectKind)     | yes      | The object kind.                                                           |
| `newCombo` (TypeScript, Java, Python) · `NewCombo` (C#, Go) · `new_combo` (Rust, C++)                                | `boolean`                                                  | yes      | Whether the object starts a new combo.                                     |
| `samplePath` (TypeScript, Java, Python) · `SamplePath` (C#, Go) · `sample_path` (Rust, C++)                          | `string`                                                   | yes      | The optional custom sample filename.                                       |
| `sampleSet` (TypeScript, Java, Python) · `SampleSet` (C#, Go) · `sample_set` (Rust, C++)                             | [SampleSet](/reference/sdk/models/s#SampleSet)             | yes      | The sample set used by the object.                                         |
| `slider` (TypeScript, Java, Python, Rust, C++) · `Slider` (C#, Go)                                                   | [SliderData](/reference/sdk/models/s#SliderData) \| `null` |          | Slider geometry, when the object is a slider.                              |
| `stackHeight` (TypeScript, Java, Python) · `StackHeight` (C#, Go) · `stack_height` (Rust, C++)                       | `integer`                                                  | yes      | The stacking height used for visual offsets.                               |
| `stackOffset` (TypeScript, Java, Python) · `StackOffset` (C#, Go) · `stack_offset` (Rust, C++)                       | [Vector2](/reference/sdk/models/v#Vector2)                 | yes      | The visual stacking offset in storyboard pixels.                           |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                             | `number`                                                   | yes      | The object's start time in milliseconds.                                   |
| `volume` (TypeScript, Java, Python, Rust, C++) · `Volume` (C#, Go)                                                   | `number`                                                   | yes      | The sample volume (`0..=100`).                                             |
| `x` (TypeScript, Java, Python, Rust, C++) · `X` (C#, Go)                                                             | `number`                                                   | yes      | Horizontal playfield position in osu! pixels.                              |
| `y` (TypeScript, Java, Python, Rust, C++) · `Y` (C#, Go)                                                             | `number`                                                   | yes      | Vertical playfield position in osu! pixels.                                |

## HitObjectKind {#HitObjectKind}

A beatmap hit object kind.

One of `"Circle"`, `"Slider"`, `"Spinner"`, `"Hold"`.

## HitObjectsResult {#HitObjectsResult}

A list of hit objects.

| Name                                                                                        | Type                                             | Required | Description      |
| ------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ---------------- |
| `hitObjects` (TypeScript, Java, Python) · `HitObjects` (C#, Go) · `hit_objects` (Rust, C++) | [HitObject](/reference/sdk/models/h#HitObject)[] | yes      | The hit objects. |
