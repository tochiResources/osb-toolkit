---
title: Timeline
outline: [2]
---

# Timeline

A library class: its methods are called on the class itself.

| Method                    | Summary                                                                  |
| ------------------------- | ------------------------------------------------------------------------ |
| [add](#add)               | Add a keyframe channel clip to a timeline at a start time.               |
| [allClips](#allClips)     | Return every clip in a timeline tree in shared time coordinates.         |
| [call](#call)             | Dispatch a raw timeline helper by name.                                  |
| [childCount](#childCount) | Return the number of direct child timelines.                             |
| [clipCount](#clipCount)   | Return the total number of clips across a timeline tree.                 |
| [duration](#duration)     | Return a timeline tree's latest clip end time.                           |
| [flush](#flush)           | Flatten a timeline tree and resolve every clip to absolute time.         |
| [group](#group)           | Add a child timeline group and return the updated timeline.              |
| [merge](#merge)           | Overlay another timeline's clips and children onto a timeline.           |
| [new](#new)               | Create an empty timeline model.                                          |
| [repeat](#repeat)         | Tile a timeline several times, optionally ping-ponging alternate copies. |
| [reverse](#reverse)       | Reverse a timeline in time about a start and end time.                   |
| [scale](#scale)           | Scale a timeline in time about an anchor by a factor.                    |
| [shift](#shift)           | Shift a timeline and its children by a delta in milliseconds.            |
| [slice](#slice)           | Extract a sub-timeline over a time range and rebase it to zero.          |
| [stagger](#stagger)       | Offset each clip in a timeline by an index times a step.                 |
| [timeRange](#timeRange)   | Return a timeline's occupied start and end time, or null when empty.     |

## add {#add}

Add a keyframe channel clip to a timeline at a start time.

::: code-group

```ts [TypeScript]
const result = await Timeline.add(timeline, channel);
const result = await Timeline.add(timeline, channel, options);
```

```ts [WebAssembly]
const result = Timeline.add(options);
```

```csharp [C#]
var result = Timeline.Add(timeline, channel);
var result = Timeline.Add(timeline, channel, options);
```

```java [Java]
var result = Timeline.add(timeline, channel);
var result = Timeline.add(timeline, channel, options);
```

```python [Python]
result = Timeline.add(timeline, channel)
result = Timeline.add(timeline, channel, options)
```

```go [Go]
result, _, err := client.Timeline.Add(ctx, options.TimelineAddOptions{Channel: channel, Timeline: timeline})
```

```rust [Rust]
let result = Timeline::add(TimelineAddOptions::new(channel, timeline))?;
```

```cpp [C++]
auto result = Timeline::add(timeline, channel);
auto result = Timeline::add(timeline, channel, options);
```

:::

**Parameters** (the fields of `TimelineAddOptions`)

| Name                                                                                | Type                                                 | Required | Description                   |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------- |
| `channel` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Channel` (C#, Go)   | [Channel2d](/reference/sdk/models/c#Channel2d)       | yes      | The channel to add as a clip. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                   |          | The clip start time.          |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree.            |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The timeline with the clip added

## allClips {#allClips}

Return every clip in a timeline tree in shared time coordinates.

::: code-group

```ts [TypeScript]
const result = await Timeline.allClips(timeline);
```

```ts [WebAssembly]
const result = Timeline.allClips(options);
```

```csharp [C#]
var result = Timeline.AllClips(timeline);
```

```java [Java]
var result = Timeline.allClips(timeline);
```

```python [Python]
result = Timeline.all_clips(timeline)
```

```go [Go]
result, _, err := client.Timeline.AllClips(ctx, options.TimelineAllClipsOptions{Timeline: timeline})
```

```rust [Rust]
let result = Timeline::all_clips(TimelineAllClipsOptions::new(timeline))?;
```

```cpp [C++]
auto result = Timeline::all_clips(timeline);
```

:::

**Parameters** (the fields of `TimelineAllClipsOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [TimelineClipListResult](/reference/sdk/models/t#TimelineClipListResult): Every timeline clip in shared time coordinates

## call {#call}

Dispatch a raw timeline helper by name.

::: code-group

```ts [TypeScript]
const result = await Timeline.call(name);
const result = await Timeline.call(name, input);
```

```ts [WebAssembly]
const result = Timeline.call(options);
```

```csharp [C#]
var result = Timeline.Call(name);
var result = Timeline.Call(name, input);
```

```java [Java]
var result = Timeline.call(name);
var result = Timeline.call(name, input);
```

```python [Python]
result = Timeline.call(name)
result = Timeline.call(name, input)
```

```go [Go]
result, _, err := client.Timeline.Call(ctx, options.HelperOptions{Name: name})
```

```rust [Rust]
let result = Timeline::call(HelperOptions::new(name))?;
```

```cpp [C++]
auto result = Timeline::call(name);
auto result = Timeline::call(name, input);
```

:::

**Parameters** (the fields of `HelperOptions`)

| Name                                                                          | Type     | Required | Description                                                                 |
| ----------------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------------------------- |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go) | `object` |          | The helper's input (a keyframe channel, a command list, or its parameters). |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` | yes      | The helper name, e.g. `flatten`, `orbit`, `selectCommands`.                 |

**Returns** [HelperResult](/reference/sdk/models/h#HelperResult): The timeline tree, duration, time range, or clip list returned by the invoked timeline helper

## childCount {#childCount}

Return the number of direct child timelines.

::: code-group

```ts [TypeScript]
const result = await Timeline.childCount(timeline);
```

```ts [WebAssembly]
const result = Timeline.childCount(options);
```

```csharp [C#]
var result = Timeline.ChildCount(timeline);
```

```java [Java]
var result = Timeline.childCount(timeline);
```

```python [Python]
result = Timeline.child_count(timeline)
```

```go [Go]
result, _, err := client.Timeline.ChildCount(ctx, options.TimelineChildCountOptions{Timeline: timeline})
```

```rust [Rust]
let result = Timeline::child_count(TimelineChildCountOptions::new(timeline))?;
```

```cpp [C++]
auto result = Timeline::child_count(timeline);
```

:::

**Parameters** (the fields of `TimelineChildCountOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The number of direct child timelines

## clipCount {#clipCount}

Return the total number of clips across a timeline tree.

::: code-group

```ts [TypeScript]
const result = await Timeline.clipCount(timeline);
```

```ts [WebAssembly]
const result = Timeline.clipCount(options);
```

```csharp [C#]
var result = Timeline.ClipCount(timeline);
```

```java [Java]
var result = Timeline.clipCount(timeline);
```

```python [Python]
result = Timeline.clip_count(timeline)
```

```go [Go]
result, _, err := client.Timeline.ClipCount(ctx, options.TimelineClipCountOptions{Timeline: timeline})
```

```rust [Rust]
let result = Timeline::clip_count(TimelineClipCountOptions::new(timeline))?;
```

```cpp [C++]
auto result = Timeline::clip_count(timeline);
```

:::

**Parameters** (the fields of `TimelineClipCountOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The total number of clips in the timeline tree

## duration {#duration}

Return a timeline tree's latest clip end time.

::: code-group

```ts [TypeScript]
const result = await Timeline.duration(timeline);
```

```ts [WebAssembly]
const result = Timeline.duration(options);
```

```csharp [C#]
var result = Timeline.Duration(timeline);
```

```java [Java]
var result = Timeline.duration(timeline);
```

```python [Python]
result = Timeline.duration(timeline)
```

```go [Go]
result, _, err := client.Timeline.Duration(ctx, options.TimelineDurationOptions{Timeline: timeline})
```

```rust [Rust]
let result = Timeline::duration(TimelineDurationOptions::new(timeline))?;
```

```cpp [C++]
auto result = Timeline::duration(timeline);
```

:::

**Parameters** (the fields of `TimelineDurationOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The latest clip end time in milliseconds

## flush {#flush}

Flatten a timeline tree and resolve every clip to absolute time.

::: code-group

```ts [TypeScript]
const result = await Timeline.flush(timeline);
```

```ts [WebAssembly]
const result = Timeline.flush(options);
```

```csharp [C#]
var result = Timeline.Flush(timeline);
```

```java [Java]
var result = Timeline.flush(timeline);
```

```python [Python]
result = Timeline.flush(timeline)
```

```go [Go]
result, _, err := client.Timeline.Flush(ctx, options.TimelineFlushOptions{Timeline: timeline})
```

```rust [Rust]
let result = Timeline::flush(TimelineFlushOptions::new(timeline))?;
```

```cpp [C++]
auto result = Timeline::flush(timeline);
```

:::

**Parameters** (the fields of `TimelineFlushOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The flattened timeline tree with absolute clip times

## group {#group}

Add a child timeline group and return the updated timeline.

::: code-group

```ts [TypeScript]
const result = await Timeline.group(timeline);
const result = await Timeline.group(timeline, options);
```

```ts [WebAssembly]
const result = Timeline.group(options);
```

```csharp [C#]
var result = Timeline.Group(timeline);
var result = Timeline.Group(timeline, options);
```

```java [Java]
var result = Timeline.group(timeline);
var result = Timeline.group(timeline, options);
```

```python [Python]
result = Timeline.group(timeline)
result = Timeline.group(timeline, options)
```

```go [Go]
result, _, err := client.Timeline.Group(ctx, options.TimelineGroupOptions{Timeline: timeline})
```

```rust [Rust]
let result = Timeline::group(TimelineGroupOptions::new(timeline))?;
```

```cpp [C++]
auto result = Timeline::group(timeline);
auto result = Timeline::group(timeline, options);
```

:::

**Parameters** (the fields of `TimelineGroupOptions`)

| Name                                                                                | Type                                                           | Required | Description                  |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ---------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go)       | [TimelineTree](/reference/sdk/models/t#TimelineTree) \| `null` |          | The child timeline to group. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree)           | yes      | The timeline tree.           |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The timeline with the child group added

## merge {#merge}

Overlay another timeline's clips and children onto a timeline.

::: code-group

```ts [TypeScript]
const result = await Timeline.merge(timeline, other);
```

```ts [WebAssembly]
const result = Timeline.merge(options);
```

```csharp [C#]
var result = Timeline.Merge(timeline, other);
```

```java [Java]
var result = Timeline.merge(timeline, other);
```

```python [Python]
result = Timeline.merge(timeline, other)
```

```go [Go]
result, _, err := client.Timeline.Merge(ctx, options.TimelineMergeOptions{Other: other, Timeline: timeline})
```

```rust [Rust]
let result = Timeline::merge(TimelineMergeOptions::new(other, timeline))?;
```

```cpp [C++]
auto result = Timeline::merge(timeline, other);
```

:::

**Parameters** (the fields of `TimelineMergeOptions`)

| Name                                                                                | Type                                                 | Required | Description         |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------- |
| `other` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Other` (C#, Go)       | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The other timeline. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree.  |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The timeline with the other tree overlaid

## new {#new}

Create an empty timeline model.

::: code-group

```ts [TypeScript]
const result = await Timeline.new();
```

```ts [WebAssembly]
const result = Timeline.new();
```

```csharp [C#]
var result = Timeline.New();
```

```java [Java]
var result = Timeline.new();
```

```python [Python]
result = Timeline.new()
```

```go [Go]
result, _, err := client.Timeline.New(ctx)
```

```rust [Rust]
let result = Timeline::new()?;
```

```cpp [C++]
auto result = Timeline::new();
```

:::

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): An empty timeline tree

## repeat {#repeat}

Tile a timeline several times, optionally ping-ponging alternate copies.

::: code-group

```ts [TypeScript]
const result = await Timeline.repeat(timeline);
const result = await Timeline.repeat(timeline, options);
```

```ts [WebAssembly]
const result = Timeline.repeat(options);
```

```csharp [C#]
var result = Timeline.Repeat(timeline);
var result = Timeline.Repeat(timeline, options);
```

```java [Java]
var result = Timeline.repeat(timeline);
var result = Timeline.repeat(timeline, options);
```

```python [Python]
result = Timeline.repeat(timeline)
result = Timeline.repeat(timeline, options)
```

```go [Go]
result, _, err := client.Timeline.Repeat(ctx, options.TimelineRepeatOptions{Timeline: timeline})
```

```rust [Rust]
let result = Timeline::repeat(TimelineRepeatOptions::new(timeline))?;
```

```cpp [C++]
auto result = Timeline::repeat(timeline);
auto result = Timeline::repeat(timeline, options);
```

:::

**Parameters** (the fields of `TimelineRepeatOptions`)

| Name                                                                                               | Type                                                 | Required | Description                           |
| -------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                      | `integer` \| `null`                                  |          | The repeat count.                     |
| `pingPong` (TypeScript, WebAssembly, Java, Python) · `PingPong` (C#, Go) · `ping_pong` (Rust, C++) | `boolean` \| `null`                                  |          | Whether alternating copies ping-pong. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree.                    |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The repeated timeline tree

## reverse {#reverse}

Reverse a timeline in time about a start and end time.

::: code-group

```ts [TypeScript]
const result = await Timeline.reverse(timeline);
const result = await Timeline.reverse(timeline, options);
```

```ts [WebAssembly]
const result = Timeline.reverse(options);
```

```csharp [C#]
var result = Timeline.Reverse(timeline);
var result = Timeline.Reverse(timeline, options);
```

```java [Java]
var result = Timeline.reverse(timeline);
var result = Timeline.reverse(timeline, options);
```

```python [Python]
result = Timeline.reverse(timeline)
result = Timeline.reverse(timeline, options)
```

```go [Go]
result, _, err := client.Timeline.Reverse(ctx, options.TimelineReverseOptions{Timeline: timeline})
```

```rust [Rust]
let result = Timeline::reverse(TimelineReverseOptions::new(timeline))?;
```

```cpp [C++]
auto result = Timeline::reverse(timeline);
auto result = Timeline::reverse(timeline, options);
```

:::

**Parameters** (the fields of `TimelineReverseOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                   |          | The range end.     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number` \| `null`                                   |          | The range start.   |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The time-reversed timeline tree

## scale {#scale}

Scale a timeline in time about an anchor by a factor.

::: code-group

```ts [TypeScript]
const result = await Timeline.scale(timeline, factor);
const result = await Timeline.scale(timeline, factor, options);
```

```ts [WebAssembly]
const result = Timeline.scale(options);
```

```csharp [C#]
var result = Timeline.Scale(timeline, factor);
var result = Timeline.Scale(timeline, factor, options);
```

```java [Java]
var result = Timeline.scale(timeline, factor);
var result = Timeline.scale(timeline, factor, options);
```

```python [Python]
result = Timeline.scale(timeline, factor)
result = Timeline.scale(timeline, factor, options)
```

```go [Go]
result, _, err := client.Timeline.Scale(ctx, options.TimelineScaleOptions{Factor: factor, Timeline: timeline})
```

```rust [Rust]
let result = Timeline::scale(TimelineScaleOptions::new(factor, timeline))?;
```

```cpp [C++]
auto result = Timeline::scale(timeline, factor);
auto result = Timeline::scale(timeline, factor, options);
```

:::

**Parameters** (the fields of `TimelineScaleOptions`)

| Name                                                                                | Type                                                 | Required | Description              |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------ |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)     | `number` \| `null`                                   |          | The scaling anchor time. |
| `factor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Factor` (C#, Go)     | `number`                                             | yes      | The scaling factor.      |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree.       |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The time-scaled timeline tree

## shift {#shift}

Shift a timeline and its children by a delta in milliseconds.

::: code-group

```ts [TypeScript]
const result = await Timeline.shift(timeline, delta);
```

```ts [WebAssembly]
const result = Timeline.shift(options);
```

```csharp [C#]
var result = Timeline.Shift(timeline, delta);
```

```java [Java]
var result = Timeline.shift(timeline, delta);
```

```python [Python]
result = Timeline.shift(timeline, delta)
```

```go [Go]
result, _, err := client.Timeline.Shift(ctx, options.TimelineShiftOptions{Delta: delta, Timeline: timeline})
```

```rust [Rust]
let result = Timeline::shift(TimelineShiftOptions::new(delta, timeline))?;
```

```cpp [C++]
auto result = Timeline::shift(timeline, delta);
```

:::

**Parameters** (the fields of `TimelineShiftOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `delta` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Delta` (C#, Go)       | `number`                                             | yes      | The shift delta.   |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The shifted timeline tree

## slice {#slice}

Extract a sub-timeline over a time range and rebase it to zero.

::: code-group

```ts [TypeScript]
const result = await Timeline.slice(timeline, start);
const result = await Timeline.slice(timeline, start, options);
```

```ts [WebAssembly]
const result = Timeline.slice(options);
```

```csharp [C#]
var result = Timeline.Slice(timeline, start);
var result = Timeline.Slice(timeline, start, options);
```

```java [Java]
var result = Timeline.slice(timeline, start);
var result = Timeline.slice(timeline, start, options);
```

```python [Python]
result = Timeline.slice(timeline, start)
result = Timeline.slice(timeline, start, options)
```

```go [Go]
result, _, err := client.Timeline.Slice(ctx, options.TimelineSliceOptions{Start: start, Timeline: timeline})
```

```rust [Rust]
let result = Timeline::slice(TimelineSliceOptions::new(start, timeline))?;
```

```cpp [C++]
auto result = Timeline::slice(timeline, start);
auto result = Timeline::slice(timeline, start, options);
```

:::

**Parameters** (the fields of `TimelineSliceOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)           | `number` \| `null`                                   |          | The slice end.     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)       | `number`                                             | yes      | The slice start.   |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The sliced sub-timeline rebased to zero

## stagger {#stagger}

Offset each clip in a timeline by an index times a step.

::: code-group

```ts [TypeScript]
const result = await Timeline.stagger(timeline, step);
```

```ts [WebAssembly]
const result = Timeline.stagger(options);
```

```csharp [C#]
var result = Timeline.Stagger(timeline, step);
```

```java [Java]
var result = Timeline.stagger(timeline, step);
```

```python [Python]
result = Timeline.stagger(timeline, step)
```

```go [Go]
result, _, err := client.Timeline.Stagger(ctx, options.TimelineStaggerOptions{Step: step, Timeline: timeline})
```

```rust [Rust]
let result = Timeline::stagger(TimelineStaggerOptions::new(step, timeline))?;
```

```cpp [C++]
auto result = Timeline::stagger(timeline, step);
```

:::

**Parameters** (the fields of `TimelineStaggerOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `step` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Step` (C#, Go)         | `number`                                             | yes      | The stagger step.  |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [TimelineResult](/reference/sdk/models/t#TimelineResult): The staggered timeline tree

## timeRange {#timeRange}

Return a timeline's occupied start and end time, or null when empty.

::: code-group

```ts [TypeScript]
const result = await Timeline.timeRange(timeline);
```

```ts [WebAssembly]
const result = Timeline.timeRange(options);
```

```csharp [C#]
var result = Timeline.TimeRange(timeline);
```

```java [Java]
var result = Timeline.timeRange(timeline);
```

```python [Python]
result = Timeline.time_range(timeline)
```

```go [Go]
result, _, err := client.Timeline.TimeRange(ctx, options.TimelineTimeRangeOptions{Timeline: timeline})
```

```rust [Rust]
let result = Timeline::time_range(TimelineTimeRangeOptions::new(timeline))?;
```

```cpp [C++]
auto result = Timeline::time_range(timeline);
```

:::

**Parameters** (the fields of `TimelineTimeRangeOptions`)

| Name                                                                                | Type                                                 | Required | Description        |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineTree](/reference/sdk/models/t#TimelineTree) | yes      | The timeline tree. |

**Returns** [OptionalTimeRangeResult](/reference/sdk/models/o#OptionalTimeRangeResult): The occupied start and end time, or `null` when empty
