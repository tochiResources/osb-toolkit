---
title: Beatmap
outline: [2]
---

# Beatmap

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                              | Summary                                                                                                                         |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| [beatDurationAt](#beatDurationAt)   | Return the beat duration in milliseconds from the timing point active at a time.                                                |
| [bpmAt](#bpmAt)                     | Return the beats per minute from the timing point active at a time.                                                             |
| [configure](#configure)             | Update the beatmap runtime value's metadata fields and return it.                                                               |
| [controlPointAt](#controlPointAt)   | Return the control point active at a time, or no result when none applies.                                                      |
| [controlPoints](#controlPoints)     | Return every timing and inherited control point in playback order.                                                              |
| [difficultyRange](#difficultyRange) | Scale a difficulty setting between min, mid and max across difficulty 0..10.                                                    |
| [hitObjectCount](#hitObjectCount)   | Return the number of hit objects in the beatmap.                                                                                |
| [hitObjects](#hitObjects)           | Return the beatmap's hit objects with their geometry, timing and sample data.                                                   |
| [hitsounds](#hitsounds)             | Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset. |
| [info](#info)                       | Return the beatmap's metadata, timing points and hit objects.                                                                   |
| [timingPointAt](#timingPointAt)     | Return the red (uninherited) timing point active at a time.                                                                     |
| [timingPoints](#timingPoints)       | Return all red timing points in the beatmap.                                                                                    |
| [timingTicks](#timingTicks)         | Generate snap ticks across a time range using the beatmap's timing points.                                                      |

## beatDurationAt {#beatDurationAt}

Return the beat duration in milliseconds from the timing point active at a time.

::: code-group

```ts [TypeScript]
const result = beatmap.beatDurationAt(time);
```

```ts [WebAssembly]
const result = beatmap.beatDurationAt(options);
```

```csharp [C#]
var result = beatmap.BeatDurationAt(time);
```

```java [Java]
var result = beatmap.beatDurationAt(time);
```

```python [Python]
result = beatmap.beat_duration_at(time)
```

```go [Go]
result, _, err := beatmap.BeatDurationAt(ctx, options.BeatmapTimeOptions{Time: time})
```

```rust [Rust]
let result = beatmap.beat_duration_at(BeatmapTimeOptions::new(time))?;
```

```cpp [C++]
auto result = beatmap.beat_duration_at(time);
```

:::

**Parameters** (the fields of `BeatmapTimeOptions`)

| Name                                                                              | Type                                       | Required | Description                                |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model whose timing is queried. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)       | `number`                                   | yes      | The query time in milliseconds.            |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The beat duration at the time

## bpmAt {#bpmAt}

Return the beats per minute from the timing point active at a time.

::: code-group

```ts [TypeScript]
const result = beatmap.bpmAt(time);
```

```ts [WebAssembly]
const result = beatmap.bpmAt(options);
```

```csharp [C#]
var result = beatmap.BpmAt(time);
```

```java [Java]
var result = beatmap.bpmAt(time);
```

```python [Python]
result = beatmap.bpm_at(time)
```

```go [Go]
result, _, err := beatmap.BpmAt(ctx, options.BeatmapTimeOptions{Time: time})
```

```rust [Rust]
let result = beatmap.bpm_at(BeatmapTimeOptions::new(time))?;
```

```cpp [C++]
auto result = beatmap.bpm_at(time);
```

:::

**Parameters** (the fields of `BeatmapTimeOptions`)

| Name                                                                              | Type                                       | Required | Description                                |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model whose timing is queried. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)       | `number`                                   | yes      | The query time in milliseconds.            |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The BPM at the time

## configure {#configure}

Update the beatmap runtime value's metadata fields and return it.

::: code-group

```ts [TypeScript]
const result = beatmap.configure();
```

```ts [WebAssembly]
const result = beatmap.configure();
```

```csharp [C#]
var result = beatmap.Configure();
```

```java [Java]
var result = beatmap.configure();
```

```python [Python]
result = beatmap.configure()
```

```go [Go]
result, _, err := beatmap.Configure(ctx)
```

```rust [Rust]
let result = beatmap.configure()?;
```

```cpp [C++]
auto result = beatmap.configure();
```

:::

**Parameters**

| Name                                                                                                              | Type                                                 | Required | Description            |
| ----------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------- |
| `artist` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Artist` (C#, Go)                                   | `string` \| `null`                                   |          | The map artist.        |
| `audioFilename` (TypeScript, WebAssembly, Java, Python) · `AudioFilename` (C#, Go) · `audio_filename` (Rust, C++) | `string` \| `null`                                   |          | The audio filename.    |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                                 | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null` |          | The beatmap to update. |
| `creator` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Creator` (C#, Go)                                 | `string` \| `null`                                   |          | The map creator.       |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                     | `string` \| `null`                                   |          | The map title.         |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go)                                 | `string` \| `null`                                   |          | The difficulty name.   |

**Returns** [Beatmap](/reference/sdk/models/b#Beatmap): Update the beatmap runtime value's metadata fields and return it.

## controlPointAt {#controlPointAt}

Return the control point active at a time, or no result when none applies.

::: code-group

```ts [TypeScript]
const result = beatmap.controlPointAt(time);
```

```ts [WebAssembly]
const result = beatmap.controlPointAt(options);
```

```csharp [C#]
var result = beatmap.ControlPointAt(time);
```

```java [Java]
var result = beatmap.controlPointAt(time);
```

```python [Python]
result = beatmap.control_point_at(time)
```

```go [Go]
result, _, err := beatmap.ControlPointAt(ctx, options.BeatmapTimeOptions{Time: time})
```

```rust [Rust]
let result = beatmap.control_point_at(BeatmapTimeOptions::new(time))?;
```

```cpp [C++]
auto result = beatmap.control_point_at(time);
```

:::

**Parameters** (the fields of `BeatmapTimeOptions`)

| Name                                                                              | Type                                       | Required | Description                                |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model whose timing is queried. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)       | `number`                                   | yes      | The query time in milliseconds.            |

**Returns** [OptionalControlPointResult](/reference/sdk/models/o#OptionalControlPointResult): The active control point, if any

## controlPoints {#controlPoints}

Return every timing and inherited control point in playback order.

::: code-group

```ts [TypeScript]
const result = beatmap.controlPoints();
```

```ts [WebAssembly]
const result = beatmap.controlPoints();
```

```csharp [C#]
var result = beatmap.ControlPoints();
```

```java [Java]
var result = beatmap.controlPoints();
```

```python [Python]
result = beatmap.control_points()
```

```go [Go]
result, _, err := beatmap.ControlPoints(ctx)
```

```rust [Rust]
let result = beatmap.control_points()?;
```

```cpp [C++]
auto result = beatmap.control_points();
```

:::

**Parameters**

| Name                                                                              | Type                                       | Required | Description        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model. |

**Returns** [ControlPointsResult](/reference/sdk/models/c#ControlPointsResult): The beatmap's control points

## difficultyRange {#difficultyRange}

Scale a difficulty setting between min, mid and max across difficulty 0..10.

::: code-group

```ts [TypeScript]
const result = beatmap.difficultyRange(difficulty, min, mid, max);
```

```ts [WebAssembly]
const result = beatmap.difficultyRange(options);
```

```csharp [C#]
var result = beatmap.DifficultyRange(difficulty, min, mid, max);
```

```java [Java]
var result = beatmap.difficultyRange(difficulty, min, mid, max);
```

```python [Python]
result = beatmap.difficulty_range(difficulty, min, mid, max)
```

```go [Go]
result, _, err := beatmap.DifficultyRange(ctx, options.DifficultyRangeOptions{Difficulty: difficulty, Max: max, Mid: mid, Min: min})
```

```rust [Rust]
let result = beatmap.difficulty_range(DifficultyRangeOptions::new(difficulty, max, mid, min))?;
```

```cpp [C++]
auto result = beatmap.difficulty_range(difficulty, min, mid, max);
```

:::

**Parameters** (the fields of `DifficultyRangeOptions`)

| Name                                                                                    | Type     | Required | Description                               |
| --------------------------------------------------------------------------------------- | -------- | -------- | ----------------------------------------- |
| `difficulty` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Difficulty` (C#, Go) | `number` | yes      | The difficulty setting value in `0..=10`. |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go)               | `number` | yes      | The output value at difficulty `10`.      |
| `mid` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mid` (C#, Go)               | `number` | yes      | The output value at difficulty `5`.       |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go)               | `number` | yes      | The output value at difficulty `0`.       |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The scaled difficulty value

## hitObjectCount {#hitObjectCount}

Return the number of hit objects in the beatmap.

::: code-group

```ts [TypeScript]
const result = beatmap.hitObjectCount();
```

```ts [WebAssembly]
const result = beatmap.hitObjectCount();
```

```csharp [C#]
var result = beatmap.HitObjectCount();
```

```java [Java]
var result = beatmap.hitObjectCount();
```

```python [Python]
result = beatmap.hit_object_count()
```

```go [Go]
result, _, err := beatmap.HitObjectCount(ctx)
```

```rust [Rust]
let result = beatmap.hit_object_count()?;
```

```cpp [C++]
auto result = beatmap.hit_object_count();
```

:::

**Parameters**

| Name                                                                              | Type                                       | Required | Description        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The number of hit objects

## hitObjects {#hitObjects}

Return the beatmap's hit objects with their geometry, timing and sample data.

::: code-group

```ts [TypeScript]
const result = beatmap.hitObjects();
```

```ts [WebAssembly]
const result = beatmap.hitObjects();
```

```csharp [C#]
var result = beatmap.HitObjects();
```

```java [Java]
var result = beatmap.hitObjects();
```

```python [Python]
result = beatmap.hit_objects()
```

```go [Go]
result, _, err := beatmap.HitObjects(ctx)
```

```rust [Rust]
let result = beatmap.hit_objects()?;
```

```cpp [C++]
auto result = beatmap.hit_objects();
```

:::

**Parameters**

| Name                                                                              | Type                                       | Required | Description        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model. |

**Returns** [HitObjectsResult](/reference/sdk/models/h#HitObjectsResult): The beatmap's hit objects

## hitsounds {#hitsounds}

Resolve a beatmap's hitsound sample bank and scheduled events from its hit objects, control points and optional skin or mapset.

::: code-group

```ts [TypeScript]
const result = beatmap.hitsounds();
const result = beatmap.hitsounds(audioOffset);
const result = beatmap.hitsounds(audioOffset, options);
```

```ts [WebAssembly]
const result = beatmap.hitsounds(options);
```

```csharp [C#]
var result = beatmap.Hitsounds();
var result = beatmap.Hitsounds(audioOffset);
var result = beatmap.Hitsounds(audioOffset, options);
```

```java [Java]
var result = beatmap.hitsounds();
var result = beatmap.hitsounds(audioOffset);
var result = beatmap.hitsounds(audioOffset, options);
```

```python [Python]
result = beatmap.hitsounds()
result = beatmap.hitsounds(audioOffset)
result = beatmap.hitsounds(audioOffset, options)
```

```go [Go]
result, _, err := beatmap.Hitsounds(ctx, options.BeatmapHitsoundOptions{})
```

```rust [Rust]
let result = beatmap.hitsounds(BeatmapHitsoundOptions::default())?;
```

```cpp [C++]
auto result = beatmap.hitsounds();
auto result = beatmap.hitsounds(audio_offset);
auto result = beatmap.hitsounds(audio_offset, options);
```

:::

**Parameters** (the fields of `BeatmapHitsoundOptions`)

| Name                                                                                                              | Type                                       | Required | Description                                                                                                             |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `audioOffset` (TypeScript, WebAssembly, Java, Python) · `AudioOffset` (C#, Go) · `audio_offset` (Rust, C++)       | `number` \| `null`                         |          | osu!'s audio offset in milliseconds: a positive value moves every event that much earlier relative to the music.        |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                                 | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap whose hit objects are resolved.                                                                             |
| `mapsetPath` (TypeScript, WebAssembly, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)          | `string` \| `null`                         |          | The mapset folder (or `.osz` archive / `.osu` file) used for beatmap hitsound samples that select a custom sample bank. |
| `skinHitsounds` (TypeScript, WebAssembly, Java, Python) · `SkinHitsounds` (C#, Go) · `skin_hitsounds` (Rust, C++) | `boolean` \| `null`                        |          | Prefer the skin's samples over the mapset's samples.                                                                    |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++)                | `string` \| `null`                         |          | A skin folder path or `.osk` archive (default: the bundled skin).                                                       |

**Returns** [HitsoundsResult](/reference/sdk/models/h#HitsoundsResult): The resolved hitsound timeline

## info {#info}

Return the beatmap's metadata, timing points and hit objects.

::: code-group

```ts [TypeScript]
const result = beatmap.info();
```

```ts [WebAssembly]
const result = beatmap.info();
```

```csharp [C#]
var result = beatmap.Info();
```

```java [Java]
var result = beatmap.info();
```

```python [Python]
result = beatmap.info()
```

```go [Go]
result, _, err := beatmap.Info(ctx)
```

```rust [Rust]
let result = beatmap.info()?;
```

```cpp [C++]
auto result = beatmap.info();
```

:::

**Parameters**

| Name                                                                              | Type                                       | Required | Description        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model. |

**Returns** [Beatmap](/reference/sdk/models/b#Beatmap): The beatmap model

## timingPointAt {#timingPointAt}

Return the red (uninherited) timing point active at a time.

::: code-group

```ts [TypeScript]
const result = beatmap.timingPointAt(time);
```

```ts [WebAssembly]
const result = beatmap.timingPointAt(options);
```

```csharp [C#]
var result = beatmap.TimingPointAt(time);
```

```java [Java]
var result = beatmap.timingPointAt(time);
```

```python [Python]
result = beatmap.timing_point_at(time)
```

```go [Go]
result, _, err := beatmap.TimingPointAt(ctx, options.BeatmapTimeOptions{Time: time})
```

```rust [Rust]
let result = beatmap.timing_point_at(BeatmapTimeOptions::new(time))?;
```

```cpp [C++]
auto result = beatmap.timing_point_at(time);
```

:::

**Parameters** (the fields of `BeatmapTimeOptions`)

| Name                                                                              | Type                                       | Required | Description                                |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model whose timing is queried. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)       | `number`                                   | yes      | The query time in milliseconds.            |

**Returns** [ControlPoint](/reference/sdk/models/c#ControlPoint): The active red timing point

## timingPoints {#timingPoints}

Return all red timing points in the beatmap.

::: code-group

```ts [TypeScript]
const result = beatmap.timingPoints();
```

```ts [WebAssembly]
const result = beatmap.timingPoints();
```

```csharp [C#]
var result = beatmap.TimingPoints();
```

```java [Java]
var result = beatmap.timingPoints();
```

```python [Python]
result = beatmap.timing_points()
```

```go [Go]
result, _, err := beatmap.TimingPoints(ctx)
```

```rust [Rust]
let result = beatmap.timing_points()?;
```

```cpp [C++]
auto result = beatmap.timing_points();
```

:::

**Parameters**

| Name                                                                              | Type                                       | Required | Description        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model. |

**Returns** [TimingPointsResult](/reference/sdk/models/t#TimingPointsResult): The beatmap's red timing points

## timingTicks {#timingTicks}

Generate snap ticks across a time range using the beatmap's timing points.

::: code-group

```ts [TypeScript]
const result = beatmap.timingTicks(startTime, endTime, snapDivisor);
```

```ts [WebAssembly]
const result = beatmap.timingTicks(options);
```

```csharp [C#]
var result = beatmap.TimingTicks(startTime, endTime, snapDivisor);
```

```java [Java]
var result = beatmap.timingTicks(startTime, endTime, snapDivisor);
```

```python [Python]
result = beatmap.timing_ticks(startTime, endTime, snapDivisor)
```

```go [Go]
result, _, err := beatmap.TimingTicks(ctx, options.TimingTickOptions{EndTime: endTime, SnapDivisor: snapDivisor, StartTime: startTime})
```

```rust [Rust]
let result = beatmap.timing_ticks(TimingTickOptions::new(end_time, snap_divisor, start_time))?;
```

```cpp [C++]
auto result = beatmap.timing_ticks(start_time, end_time, snap_divisor);
```

:::

**Parameters** (the fields of `TimingTickOptions`)

| Name                                                                                                        | Type                                       | Required | Description                                                         |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                           | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model.                                                  |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)             | `number`                                   | yes      | The range end time in milliseconds.                                 |
| `snapDivisor` (TypeScript, WebAssembly, Java, Python) · `SnapDivisor` (C#, Go) · `snap_divisor` (Rust, C++) | `integer`                                  | yes      | The subdivision count per beat (for example `4` for quarter beats). |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)       | `number`                                   | yes      | The range start time in milliseconds.                               |

**Returns** [TimingTicksResult](/reference/sdk/models/t#TimingTicksResult): The timing ticks in the requested range
