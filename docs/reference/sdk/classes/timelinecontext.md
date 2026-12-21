---
title: TimelineContext
outline: [2]
---

# TimelineContext

A library class: its methods are called on the class itself.

| Method                                | Summary                                                                                       |
| ------------------------------------- | --------------------------------------------------------------------------------------------- |
| [activeBeatmap](#activeBeatmap)       | Return the active .osu beatmap selected by a timeline's mapset and difficulty context.        |
| [addScene](#addScene)                 | Add a scene to a timeline context; scenes may belong to worlds and timelines.                 |
| [assignDifficulty](#assignDifficulty) | Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.       |
| [assignMapset](#assignMapset)         | Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.    |
| [contextInfo](#contextInfo)           | Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context. |
| [create](#create)                     | Create an empty timeline context that can host scenes, mapsets and difficulties.              |
| [selectDifficulty](#selectDifficulty) | Switch a timeline's active .osu difficulty by name.                                           |
| [selectMapset](#selectMapset)         | Switch a timeline's active mapset by name.                                                    |

## activeBeatmap {#activeBeatmap}

Return the active .osu beatmap selected by a timeline's mapset and difficulty context.

::: code-group

```ts [TypeScript]
const result = await TimelineContext.activeBeatmap(timeline);
```

```ts [WebAssembly]
const result = TimelineContext.activeBeatmap(options);
```

```csharp [C#]
var result = TimelineContext.ActiveBeatmap(timeline);
```

```java [Java]
var result = TimelineContext.activeBeatmap(timeline);
```

```python [Python]
result = TimelineContext.active_beatmap(timeline)
```

```go [Go]
result, _, err := client.TimelineContext.ActiveBeatmap(ctx, options.TimelineContextOptions{Timeline: timeline})
```

```rust [Rust]
let result = TimelineContext::active_beatmap(TimelineContextOptions::new(timeline))?;
```

```cpp [C++]
auto result = TimelineContext::active_beatmap(timeline);
```

:::

**Parameters** (the fields of `TimelineContextOptions`)

| Name                                                                                | Type                                                       | Required | Description              |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------ |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to inspect. |

**Returns** [OptionalBeatmapResult](/reference/sdk/models/o#OptionalBeatmapResult): The active beatmap selected by the timeline context

## addScene {#addScene}

Add a scene to a timeline context; scenes may belong to worlds and timelines.

::: code-group

```ts [TypeScript]
const result = await TimelineContext.addScene(timeline, scene);
```

```ts [WebAssembly]
const result = TimelineContext.addScene(options);
```

```csharp [C#]
var result = TimelineContext.AddScene(timeline, scene);
```

```java [Java]
var result = TimelineContext.addScene(timeline, scene);
```

```python [Python]
result = TimelineContext.add_scene(timeline, scene)
```

```go [Go]
result, _, err := client.TimelineContext.AddScene(ctx, options.TimelineContextAddSceneOptions{Scene: scene, Timeline: timeline})
```

```rust [Rust]
let result = TimelineContext::add_scene(TimelineContextAddSceneOptions::new(scene, timeline))?;
```

```cpp [C++]
auto result = TimelineContext::add_scene(timeline, scene);
```

:::

**Parameters** (the fields of `TimelineContextAddSceneOptions`)

| Name                                                                                | Type                                                       | Required | Description             |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ----------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)       | [Scene](/reference/sdk/models/s#Scene)                     | yes      | The scene to add.       |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update. |

**Returns** [TimelineContext](/reference/sdk/models/t#TimelineContext): The timeline with the scene added

## assignDifficulty {#assignDifficulty}

Assign an .osu beatmap difficulty to a mapset on a timeline and optionally activate it.

::: code-group

```ts [TypeScript]
const result = await TimelineContext.assignDifficulty(timeline, beatmap);
const result = await TimelineContext.assignDifficulty(timeline, beatmap, options);
```

```ts [WebAssembly]
const result = TimelineContext.assignDifficulty(options);
```

```csharp [C#]
var result = TimelineContext.AssignDifficulty(timeline, beatmap);
var result = TimelineContext.AssignDifficulty(timeline, beatmap, options);
```

```java [Java]
var result = TimelineContext.assignDifficulty(timeline, beatmap);
var result = TimelineContext.assignDifficulty(timeline, beatmap, options);
```

```python [Python]
result = TimelineContext.assign_difficulty(timeline, beatmap)
result = TimelineContext.assign_difficulty(timeline, beatmap, options)
```

```go [Go]
result, _, err := client.TimelineContext.AssignDifficulty(ctx, options.TimelineContextAssignDifficultyOptions{Beatmap: beatmap, Timeline: timeline})
```

```rust [Rust]
let result = TimelineContext::assign_difficulty(TimelineContextAssignDifficultyOptions::new(beatmap, timeline))?;
```

```cpp [C++]
auto result = TimelineContext::assign_difficulty(timeline, beatmap);
auto result = TimelineContext::assign_difficulty(timeline, beatmap, options);
```

:::

**Parameters** (the fields of `TimelineContextAssignDifficultyOptions`)

| Name                                                                                | Type                                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ----------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)   | [Beatmap](/reference/sdk/models/b#Beatmap)                 | yes      | The `.osu` beatmap to assign as a difficulty.                     |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go)     | `string` \| `null`                                         |          | The target mapset name (defaults to the active mapset).           |
| `select` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Select` (C#, Go)     | `boolean` \| `null`                                        |          | Whether to select the newly assigned difficulty (default `true`). |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update.                                           |

**Returns** [TimelineContext](/reference/sdk/models/t#TimelineContext): The timeline with the difficulty assigned

## assignMapset {#assignMapset}

Assign a named mapset with its .osu difficulties to a timeline and optionally activate it.

::: code-group

```ts [TypeScript]
const result = await TimelineContext.assignMapset(timeline, mapset);
const result = await TimelineContext.assignMapset(timeline, mapset, options);
```

```ts [WebAssembly]
const result = TimelineContext.assignMapset(options);
```

```csharp [C#]
var result = TimelineContext.AssignMapset(timeline, mapset);
var result = TimelineContext.AssignMapset(timeline, mapset, options);
```

```java [Java]
var result = TimelineContext.assignMapset(timeline, mapset);
var result = TimelineContext.assignMapset(timeline, mapset, options);
```

```python [Python]
result = TimelineContext.assign_mapset(timeline, mapset)
result = TimelineContext.assign_mapset(timeline, mapset, options)
```

```go [Go]
result, _, err := client.TimelineContext.AssignMapset(ctx, options.TimelineContextAssignMapsetOptions{Mapset: mapset, Timeline: timeline})
```

```rust [Rust]
let result = TimelineContext::assign_mapset(TimelineContextAssignMapsetOptions::new(mapset, timeline))?;
```

```cpp [C++]
auto result = TimelineContext::assign_mapset(timeline, mapset);
auto result = TimelineContext::assign_mapset(timeline, mapset, options);
```

:::

**Parameters** (the fields of `TimelineContextAssignMapsetOptions`)

| Name                                                                                | Type                                                       | Required | Description                                                   |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------- |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go)     | [Mapset](/reference/sdk/models/m#Mapset)                   | yes      | The mapset to assign (replaces a same-named mapset).          |
| `select` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Select` (C#, Go)     | `boolean` \| `null`                                        |          | Whether to select the newly assigned mapset (default `true`). |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update.                                       |

**Returns** [TimelineContext](/reference/sdk/models/t#TimelineContext): The timeline with the mapset assigned

## contextInfo {#contextInfo}

Return the active mapset, difficulty, beatmap metadata and sampled BPM of a timeline context.

::: code-group

```ts [TypeScript]
const result = await TimelineContext.contextInfo(timeline);
const result = await TimelineContext.contextInfo(timeline, options);
```

```ts [WebAssembly]
const result = TimelineContext.contextInfo(options);
```

```csharp [C#]
var result = TimelineContext.ContextInfo(timeline);
var result = TimelineContext.ContextInfo(timeline, options);
```

```java [Java]
var result = TimelineContext.contextInfo(timeline);
var result = TimelineContext.contextInfo(timeline, options);
```

```python [Python]
result = TimelineContext.context_info(timeline)
result = TimelineContext.context_info(timeline, options)
```

```go [Go]
result, _, err := client.TimelineContext.ContextInfo(ctx, options.TimelineContextTimeOptions{Timeline: timeline})
```

```rust [Rust]
let result = TimelineContext::context_info(TimelineContextTimeOptions::new(timeline))?;
```

```cpp [C++]
auto result = TimelineContext::context_info(timeline);
auto result = TimelineContext::context_info(timeline, options);
```

:::

**Parameters** (the fields of `TimelineContextTimeOptions`)

| Name                                                                                | Type                                                       | Required | Description                                                     |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)         | `number` \| `null`                                         |          | The time in milliseconds used for the BPM sample (default `0`). |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to inspect.                                        |

**Returns** [TimelineContextInfo](/reference/sdk/models/t#TimelineContextInfo): The timeline context information

## create {#create}

Create an empty timeline context that can host scenes, mapsets and difficulties.

::: code-group

```ts [TypeScript]
const result = await TimelineContext.create();
const result = await TimelineContext.create(endTime);
const result = await TimelineContext.create(endTime, options);
```

```ts [WebAssembly]
const result = TimelineContext.create(options);
```

```csharp [C#]
var result = TimelineContext.Create();
var result = TimelineContext.Create(endTime);
var result = TimelineContext.Create(endTime, options);
```

```java [Java]
var result = TimelineContext.create();
var result = TimelineContext.create(endTime);
var result = TimelineContext.create(endTime, options);
```

```python [Python]
result = TimelineContext.create()
result = TimelineContext.create(endTime)
result = TimelineContext.create(endTime, options)
```

```go [Go]
result, _, err := client.TimelineContext.Create(ctx, options.TimelineContextCreateOptions{})
```

```rust [Rust]
let result = TimelineContext::create(TimelineContextCreateOptions::default())?;
```

```cpp [C++]
auto result = TimelineContext::create();
auto result = TimelineContext::create(end_time);
auto result = TimelineContext::create(end_time, options);
```

:::

**Parameters** (the fields of `TimelineContextCreateOptions`)

| Name                                                                                                  | Type                | Required | Description                                |
| ----------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------ |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` \| `null`  |          | The timeline's end time in milliseconds.   |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                         | `integer` \| `null` |          | The timeline's selection index.            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string` \| `null`  |          | An optional label for the timeline.        |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number` \| `null`  |          | The timeline's start time in milliseconds. |

**Returns** [TimelineContext](/reference/sdk/models/t#TimelineContext): The new timeline context

## selectDifficulty {#selectDifficulty}

Switch a timeline's active .osu difficulty by name.

::: code-group

```ts [TypeScript]
const result = await TimelineContext.selectDifficulty(timeline, difficulty);
const result = await TimelineContext.selectDifficulty(timeline, difficulty, options);
```

```ts [WebAssembly]
const result = TimelineContext.selectDifficulty(options);
```

```csharp [C#]
var result = TimelineContext.SelectDifficulty(timeline, difficulty);
var result = TimelineContext.SelectDifficulty(timeline, difficulty, options);
```

```java [Java]
var result = TimelineContext.selectDifficulty(timeline, difficulty);
var result = TimelineContext.selectDifficulty(timeline, difficulty, options);
```

```python [Python]
result = TimelineContext.select_difficulty(timeline, difficulty)
result = TimelineContext.select_difficulty(timeline, difficulty, options)
```

```go [Go]
result, _, err := client.TimelineContext.SelectDifficulty(ctx, options.TimelineContextSelectDifficultyOptions{Difficulty: difficulty, Timeline: timeline})
```

```rust [Rust]
let result = TimelineContext::select_difficulty(TimelineContextSelectDifficultyOptions::new(difficulty, timeline))?;
```

```cpp [C++]
auto result = TimelineContext::select_difficulty(timeline, difficulty);
auto result = TimelineContext::select_difficulty(timeline, difficulty, options);
```

:::

**Parameters** (the fields of `TimelineContextSelectDifficultyOptions`)

| Name                                                                                    | Type                                                       | Required | Description                                         |
| --------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------- |
| `difficulty` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Difficulty` (C#, Go) | `string`                                                   | yes      | The difficulty name (`.osu` `version`) to activate. |
| `mapset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mapset` (C#, Go)         | `string` \| `null`                                         |          | The mapset name (defaults to the active mapset).    |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)     | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update.                             |

**Returns** [TimelineContext](/reference/sdk/models/t#TimelineContext): The timeline with the difficulty selected

## selectMapset {#selectMapset}

Switch a timeline's active mapset by name.

::: code-group

```ts [TypeScript]
const result = await TimelineContext.selectMapset(timeline, name);
```

```ts [WebAssembly]
const result = TimelineContext.selectMapset(options);
```

```csharp [C#]
var result = TimelineContext.SelectMapset(timeline, name);
```

```java [Java]
var result = TimelineContext.selectMapset(timeline, name);
```

```python [Python]
result = TimelineContext.select_mapset(timeline, name)
```

```go [Go]
result, _, err := client.TimelineContext.SelectMapset(ctx, options.TimelineContextSelectMapsetOptions{Name: name, Timeline: timeline})
```

```rust [Rust]
let result = TimelineContext::select_mapset(TimelineContextSelectMapsetOptions::new(name, timeline))?;
```

```cpp [C++]
auto result = TimelineContext::select_mapset(timeline, name);
```

:::

**Parameters** (the fields of `TimelineContextSelectMapsetOptions`)

| Name                                                                                | Type                                                       | Required | Description                  |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ---------------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)         | `string`                                                   | yes      | The mapset name to activate. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to update.      |

**Returns** [TimelineContext](/reference/sdk/models/t#TimelineContext): The timeline with the mapset selected
