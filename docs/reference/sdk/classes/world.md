---
title: World
outline: [2]
---

# World

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [StoryboardObjectGenerator](/reference/sdk/classes/storyboardobjectgenerator).

Derived classes: [World2d](/reference/sdk/classes/world2d), [World3d](/reference/sdk/classes/world3d).

| Method                            | Summary                                                                                                                      |
| --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| [activeCamera](#activeCamera)     | Select the active world camera: the active-command camera with the largest index.                                            |
| [activeScene](#activeScene)       | Select the active world scene: the active-command scene with the largest index.                                              |
| [activeTimeline](#activeTimeline) | Select the active world timeline: the active-command timeline with the largest index.                                        |
| [addCamera](#addCamera)           | Add a 2D or 3D camera node to a world; cameras belong only to worlds and control their own clipping, depth-of-field and LOD. |
| [addScene](#addScene)             | Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.                                             |
| [addTimeline](#addTimeline)       | Add a timeline context to a world; timelines may only belong to worlds and scenes.                                           |
| [generate](#generate)             | Bake a world's active scene or world elements through its active camera and world space into a storyboard model.             |
| [space](#space)                   | Resolve the world's initial space scale, size and transform matrices.                                                        |
| [timeRange](#timeRange)           | Return the keyframed time span across a world's scenes, cameras, timelines and world elements.                               |

## activeCamera {#activeCamera}

Select the active world camera: the active-command camera with the largest index.

::: code-group

```ts [TypeScript]
const result = world.activeCamera();
const result = world.activeCamera(time);
```

```ts [WebAssembly]
const result = world.activeCamera(options);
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

| Name                                                                          | Type                                   | Required | Description                                             |
| ----------------------------------------------------------------------------- | -------------------------------------- | -------- | ------------------------------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` \| `null`                     |          | The query time in milliseconds (any time when omitted). |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect.                                   |

**Returns** [ActiveItemResult](/reference/sdk/models/a#ActiveItemResult): The active world camera selection

## activeScene {#activeScene}

Select the active world scene: the active-command scene with the largest index.

::: code-group

```ts [TypeScript]
const result = world.activeScene();
const result = world.activeScene(time);
```

```ts [WebAssembly]
const result = world.activeScene(options);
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

| Name                                                                          | Type                                   | Required | Description                                             |
| ----------------------------------------------------------------------------- | -------------------------------------- | -------- | ------------------------------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` \| `null`                     |          | The query time in milliseconds (any time when omitted). |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect.                                   |

**Returns** [ActiveItemResult](/reference/sdk/models/a#ActiveItemResult): The active world scene selection

## activeTimeline {#activeTimeline}

Select the active world timeline: the active-command timeline with the largest index.

::: code-group

```ts [TypeScript]
const result = world.activeTimeline();
const result = world.activeTimeline(time);
```

```ts [WebAssembly]
const result = world.activeTimeline(options);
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

| Name                                                                          | Type                                   | Required | Description                                             |
| ----------------------------------------------------------------------------- | -------------------------------------- | -------- | ------------------------------------------------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` \| `null`                     |          | The query time in milliseconds (any time when omitted). |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect.                                   |

**Returns** [ActiveItemResult](/reference/sdk/models/a#ActiveItemResult): The active world timeline selection

## addCamera {#addCamera}

Add a 2D or 3D camera node to a world; cameras belong only to worlds and control their own clipping, depth-of-field and LOD.

::: code-group

```ts [TypeScript]
const result = world.addCamera(camera);
```

```ts [WebAssembly]
const result = world.addCamera(options);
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

| Name                                                                            | Type                                                         | Required | Description          |
| ------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | -------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [SceneCameraValue](/reference/sdk/models/s#SceneCameraValue) | yes      | The camera to add.   |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go)   | [World](/reference/sdk/models/w#World)                       | yes      | The world to update. |

**Returns** [World](/reference/sdk/classes/world): The world with the camera added

## addScene {#addScene}

Add a 2D or 3D scene to a world; scenes may only belong to worlds and timelines.

::: code-group

```ts [TypeScript]
const result = world.addScene(scene);
```

```ts [WebAssembly]
const result = world.addScene(options);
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

| Name                                                                          | Type                                   | Required | Description          |
| ----------------------------------------------------------------------------- | -------------------------------------- | -------- | -------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene](/reference/sdk/models/s#Scene) | yes      | The scene to add.    |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to update. |

**Returns** [World](/reference/sdk/classes/world): The world with the scene added

## addTimeline {#addTimeline}

Add a timeline context to a world; timelines may only belong to worlds and scenes.

::: code-group

```ts [TypeScript]
const result = world.addTimeline(timeline);
```

```ts [WebAssembly]
const result = world.addTimeline(options);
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

| Name                                                                                | Type                                                       | Required | Description          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------- |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to add. |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go)       | [World](/reference/sdk/models/w#World)                     | yes      | The world to update. |

**Returns** [World](/reference/sdk/classes/world): The world with the timeline added

## generate {#generate}

Bake a world's active scene or world elements through its active camera and world space into a storyboard model.

::: code-group

```ts [TypeScript]
const result = world.generate();
const result = world.generate(options);
```

```ts [WebAssembly]
const result = world.generate(options);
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

| Name                                                                              | Type                                               | Required | Description        |
| --------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------ |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go) | [BakeOptions](/reference/sdk/models/b#BakeOptions) |          | The bake options.  |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go)     | [World](/reference/sdk/models/w#World)             | yes      | The world to bake. |

**Returns** [Storyboard](/reference/sdk/models/s#Storyboard): The baked storyboard model

## space {#space}

Resolve the world's initial space scale, size and transform matrices.

::: code-group

```ts [TypeScript]
const result = world.space();
```

```ts [WebAssembly]
const result = world.space();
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

| Name                                                                          | Type                                   | Required | Description           |
| ----------------------------------------------------------------------------- | -------------------------------------- | -------- | --------------------- |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect. |

**Returns** [WorldSpaceResult](/reference/sdk/models/w#WorldSpaceResult): The resolved world space

## timeRange {#timeRange}

Return the keyframed time span across a world's scenes, cameras, timelines and world elements.

::: code-group

```ts [TypeScript]
const result = world.timeRange();
```

```ts [WebAssembly]
const result = world.timeRange();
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

| Name                                                                          | Type                                   | Required | Description           |
| ----------------------------------------------------------------------------- | -------------------------------------- | -------- | --------------------- |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) | yes      | The world to inspect. |

**Returns** [TimeRangeResult](/reference/sdk/models/t#TimeRangeResult): The world's keyframed span
