---
title: World
outline: [2]
---

# World

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                            | Summary                                                                                                                                                       |
| --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [activeCamera](#activeCamera)     | Select the active world camera: the active-command camera with the largest index.                                                                             |
| [activeScene](#activeScene)       | Select the active world scene: the active-command scene with the largest index.                                                                               |
| [activeTimeline](#activeTimeline) | Select the active world timeline: the active-command timeline with the largest index.                                                                         |
| [addCamera](#addCamera)           | Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.                                        |
| [addScene](#addScene)             | Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.                                                                              |
| [addTimeline](#addTimeline)       | Add a timeline context to a world; timelines may only belong to worlds and scenes.                                                                            |
| [dofAt](#dofAt)                   | Sample world-space depth-of-field opacity and blur for a camera distance.                                                                                     |
| [generate](#generate)             | Bake a world's active scene or world elements through its active camera and world space into a storyboard model.                                              |
| [lodAt](#lodAt)                   | Select the world-space LOD level for a distance in world units.                                                                                               |
| [space](#space)                   | Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips. |
| [timeRange](#timeRange)           | Return the keyframed time span across a world's scenes, cameras, timelines and world elements.                                                                |

## activeCamera {#activeCamera}

Select the active world camera: the active-command camera with the largest index.

::: code-group

```ts [TypeScript]
const result = await world.activeCamera();
const result = await world.activeCamera(time);
```

```csharp [C#]
var result = world.ActiveCamera();
var result = world.ActiveCamera(time);
```

```java [Java]
var result = world.activeCamera();
var result = world.activeCamera(time);
```

```python [Python]
result = world.active_camera()
result = world.active_camera(time)
```

```go [Go]
result, _, err := world.ActiveCamera(ctx, options.WorldTimeOptions{})
```

```rust [Rust]
let result = world.active_camera(WorldTimeOptions::default())?;
```

```cpp [C++]
auto result = world.active_camera();
auto result = world.active_camera(time);
```

:::

**Parameters** (the fields of `WorldTimeOptions`)

| Name                                                             | Type                                   | Required | Description                                             |
| ---------------------------------------------------------------- | -------------------------------------- | -------- | ------------------------------------------------------- |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` \| `null`                     |          | The query time in milliseconds (any time when omitted). |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect.                                   |

**Returns** [ActiveItemResult](/reference/sdk/models/a#ActiveItemResult): The active world camera selection

## activeScene {#activeScene}

Select the active world scene: the active-command scene with the largest index.

::: code-group

```ts [TypeScript]
const result = await world.activeScene();
const result = await world.activeScene(time);
```

```csharp [C#]
var result = world.ActiveScene();
var result = world.ActiveScene(time);
```

```java [Java]
var result = world.activeScene();
var result = world.activeScene(time);
```

```python [Python]
result = world.active_scene()
result = world.active_scene(time)
```

```go [Go]
result, _, err := world.ActiveScene(ctx, options.WorldTimeOptions{})
```

```rust [Rust]
let result = world.active_scene(WorldTimeOptions::default())?;
```

```cpp [C++]
auto result = world.active_scene();
auto result = world.active_scene(time);
```

:::

**Parameters** (the fields of `WorldTimeOptions`)

| Name                                                             | Type                                   | Required | Description                                             |
| ---------------------------------------------------------------- | -------------------------------------- | -------- | ------------------------------------------------------- |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` \| `null`                     |          | The query time in milliseconds (any time when omitted). |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect.                                   |

**Returns** [ActiveItemResult](/reference/sdk/models/a#ActiveItemResult): The active world scene selection

## activeTimeline {#activeTimeline}

Select the active world timeline: the active-command timeline with the largest index.

::: code-group

```ts [TypeScript]
const result = await world.activeTimeline();
const result = await world.activeTimeline(time);
```

```csharp [C#]
var result = world.ActiveTimeline();
var result = world.ActiveTimeline(time);
```

```java [Java]
var result = world.activeTimeline();
var result = world.activeTimeline(time);
```

```python [Python]
result = world.active_timeline()
result = world.active_timeline(time)
```

```go [Go]
result, _, err := world.ActiveTimeline(ctx, options.WorldTimeOptions{})
```

```rust [Rust]
let result = world.active_timeline(WorldTimeOptions::default())?;
```

```cpp [C++]
auto result = world.active_timeline();
auto result = world.active_timeline(time);
```

:::

**Parameters** (the fields of `WorldTimeOptions`)

| Name                                                             | Type                                   | Required | Description                                             |
| ---------------------------------------------------------------- | -------------------------------------- | -------- | ------------------------------------------------------- |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` \| `null`                     |          | The query time in milliseconds (any time when omitted). |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect.                                   |

**Returns** [ActiveItemResult](/reference/sdk/models/a#ActiveItemResult): The active world timeline selection

## addCamera {#addCamera}

Add a 2D or 3D camera node to a world; cameras belong only to worlds and their clip ranges are covered by world space.

::: code-group

```ts [TypeScript]
const result = await world.addCamera(camera);
```

```csharp [C#]
var result = world.AddCamera(camera);
```

```java [Java]
var result = world.addCamera(camera);
```

```python [Python]
result = world.add_camera(camera)
```

```go [Go]
result, _, err := world.AddCamera(ctx, options.WorldAddCameraOptions{Camera: camera})
```

```rust [Rust]
let result = world.add_camera(WorldAddCameraOptions::new(camera))?;
```

```cpp [C++]
auto result = world.add_camera(camera);
```

:::

**Parameters** (the fields of `WorldAddCameraOptions`)

| Name                                                               | Type                                                         | Required | Description          |
| ------------------------------------------------------------------ | ------------------------------------------------------------ | -------- | -------------------- |
| `camera` (TypeScript, Java, Python, Rust, C++) · `Camera` (C#, Go) | [SceneCameraValue](/reference/sdk/models/s#SceneCameraValue) | yes      | The camera to add.   |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go)   | [World](/reference/sdk/models/w#World)                       | yes      | The world to update. |

**Returns** [World](/reference/sdk/models/w#World): The world with the camera added

## addScene {#addScene}

Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

::: code-group

```ts [TypeScript]
const result = await world.addScene(scene);
```

```csharp [C#]
var result = world.AddScene(scene);
```

```java [Java]
var result = world.addScene(scene);
```

```python [Python]
result = world.add_scene(scene)
```

```go [Go]
result, _, err := world.AddScene(ctx, options.WorldAddSceneOptions{Scene: scene})
```

```rust [Rust]
let result = world.add_scene(WorldAddSceneOptions::new(scene))?;
```

```cpp [C++]
auto result = world.add_scene(scene);
```

:::

**Parameters** (the fields of `WorldAddSceneOptions`)

| Name                                                             | Type                                   | Required | Description          |
| ---------------------------------------------------------------- | -------------------------------------- | -------- | -------------------- |
| `scene` (TypeScript, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene](/reference/sdk/models/s#Scene) | yes      | The scene to add.    |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to update. |

**Returns** [World](/reference/sdk/models/w#World): The world with the scene added

## addTimeline {#addTimeline}

Add a timeline context to a world; timelines may only belong to worlds and scenes.

::: code-group

```ts [TypeScript]
const result = await world.addTimeline(timeline);
```

```csharp [C#]
var result = world.AddTimeline(timeline);
```

```java [Java]
var result = world.addTimeline(timeline);
```

```python [Python]
result = world.add_timeline(timeline)
```

```go [Go]
result, _, err := world.AddTimeline(ctx, options.WorldAddTimelineOptions{Timeline: timeline})
```

```rust [Rust]
let result = world.add_timeline(WorldAddTimelineOptions::new(timeline))?;
```

```cpp [C++]
auto result = world.add_timeline(timeline);
```

:::

**Parameters** (the fields of `WorldAddTimelineOptions`)

| Name                                                                   | Type                                                       | Required | Description          |
| ---------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------- |
| `timeline` (TypeScript, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to add. |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go)       | [World](/reference/sdk/models/w#World)                     | yes      | The world to update. |

**Returns** [World](/reference/sdk/models/w#World): The world with the timeline added

## dofAt {#dofAt}

Sample world-space depth-of-field opacity and blur for a camera distance.

::: code-group

```ts [TypeScript]
const result = await world.dofAt(distance);
```

```csharp [C#]
var result = world.DofAt(distance);
```

```java [Java]
var result = world.dofAt(distance);
```

```python [Python]
result = world.dof_at(distance)
```

```go [Go]
result, _, err := world.DofAt(ctx, options.WorldDistanceOptions{Distance: distance})
```

```rust [Rust]
let result = world.dof_at(WorldDistanceOptions::new(distance))?;
```

```cpp [C++]
auto result = world.dof_at(distance);
```

:::

**Parameters** (the fields of `WorldDistanceOptions`)

| Name                                                                   | Type                                   | Required | Description                  |
| ---------------------------------------------------------------------- | -------------------------------------- | -------- | ---------------------------- |
| `distance` (TypeScript, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                               | yes      | The distance in world units. |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go)       | [World](/reference/sdk/models/w#World) | yes      | The world to inspect.        |

**Returns** [WorldDofResult](/reference/sdk/models/w#WorldDofResult): The world-space DOF sample

## generate {#generate}

Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

::: code-group

```ts [TypeScript]
const result = await world.generate();
const result = await world.generate(options);
```

```csharp [C#]
var result = world.Generate();
var result = world.Generate(options);
```

```java [Java]
var result = world.generate();
var result = world.generate(options);
```

```python [Python]
result = world.generate()
result = world.generate(options)
```

```go [Go]
result, _, err := world.Generate(ctx, options.WorldGenerateOptions{})
```

```rust [Rust]
let result = world.generate(WorldGenerateOptions::default())?;
```

```cpp [C++]
auto result = world.generate();
auto result = world.generate(options);
```

:::

**Parameters** (the fields of `WorldGenerateOptions`)

| Name                                                                 | Type                                               | Required | Description        |
| -------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------ |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go) | [BakeOptions](/reference/sdk/models/b#BakeOptions) |          | The bake options.  |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go)     | [World](/reference/sdk/models/w#World)             | yes      | The world to bake. |

**Returns** [Storyboard](/reference/sdk/models/s#Storyboard): The baked storyboard model

## lodAt {#lodAt}

Select the world-space LOD level for a distance in world units.

::: code-group

```ts [TypeScript]
const result = await world.lodAt(distance);
```

```csharp [C#]
var result = world.LodAt(distance);
```

```java [Java]
var result = world.lodAt(distance);
```

```python [Python]
result = world.lod_at(distance)
```

```go [Go]
result, _, err := world.LodAt(ctx, options.WorldDistanceOptions{Distance: distance})
```

```rust [Rust]
let result = world.lod_at(WorldDistanceOptions::new(distance))?;
```

```cpp [C++]
auto result = world.lod_at(distance);
```

:::

**Parameters** (the fields of `WorldDistanceOptions`)

| Name                                                                   | Type                                   | Required | Description                  |
| ---------------------------------------------------------------------- | -------------------------------------- | -------- | ---------------------------- |
| `distance` (TypeScript, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                               | yes      | The distance in world units. |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go)       | [World](/reference/sdk/models/w#World) | yes      | The world to inspect.        |

**Returns** [LodSampleResult](/reference/sdk/models/l#LodSampleResult): The selected LOD level and detail scale

## space {#space}

Resolve the world's initial space, camera clip defaults, DOF defaults and LOD thresholds; the world clip range always covers the world's hosted camera clips.

::: code-group

```ts [TypeScript]
const result = await world.space();
```

```csharp [C#]
var result = world.Space();
```

```java [Java]
var result = world.space();
```

```python [Python]
result = world.space()
```

```go [Go]
result, _, err := world.Space(ctx)
```

```rust [Rust]
let result = world.space()?;
```

```cpp [C++]
auto result = world.space();
```

:::

**Parameters**

| Name                                                             | Type                                   | Required | Description           |
| ---------------------------------------------------------------- | -------------------------------------- | -------- | --------------------- |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect. |

**Returns** [WorldSpaceResult](/reference/sdk/models/w#WorldSpaceResult): The resolved world space

## timeRange {#timeRange}

Return the keyframed time span across a world's scenes, cameras, timelines and world elements.

::: code-group

```ts [TypeScript]
const result = await world.timeRange();
```

```csharp [C#]
var result = world.TimeRange();
```

```java [Java]
var result = world.timeRange();
```

```python [Python]
result = world.time_range()
```

```go [Go]
result, _, err := world.TimeRange(ctx)
```

```rust [Rust]
let result = world.time_range()?;
```

```cpp [C++]
auto result = world.time_range();
```

:::

**Parameters**

| Name                                                             | Type                                   | Required | Description           |
| ---------------------------------------------------------------- | -------------------------------------- | -------- | --------------------- |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect. |

**Returns** [TimeRangeResult](/reference/sdk/models/t#TimeRangeResult): The world's keyframed span
