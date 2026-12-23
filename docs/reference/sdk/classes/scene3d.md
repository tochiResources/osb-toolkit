---
title: Scene3d
outline: [2]
---

# Scene3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                              | Summary                                                                                                                                                                                                                           |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [addTimeline](#addTimeline)         | Add a timeline context to a 3D scene and return the updated scene.                                                                                                                                                                |
| [colorAt](#colorAt)                 | Sample the 3d scene's color at a time.                                                                                                                                                                                            |
| [configure](#configure)             | Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [createCamera2d](#createCamera2d)   | Create a 2D camera value for the 3d scene.                                                                                                                                                                                        |
| [createCamera3d](#createCamera3d)   | Create a 3D camera value for the 3d scene.                                                                                                                                                                                        |
| [createNode](#createNode)           | Create a group node in the 3d scene.                                                                                                                                                                                              |
| [getCamera](#getCamera)             | Find a camera attached to the 3d scene by index or name.                                                                                                                                                                          |
| [getCamera2d](#getCamera2d)         | Find a 2D camera attached to the 3d scene by index or name.                                                                                                                                                                       |
| [getCamera3d](#getCamera3d)         | Find a 3D camera attached to the 3d scene by index or name.                                                                                                                                                                       |
| [getNode](#getNode)                 | Find a node in the 3d scene by index or name.                                                                                                                                                                                     |
| [info](#info)                       | Return the 3d scene's identity, root, timeline and bake information.                                                                                                                                                              |
| [opacityAt](#opacityAt)             | Sample the 3d scene's opacity at a time.                                                                                                                                                                                          |
| [positionAt](#positionAt)           | Sample the 3d scene's position at a time.                                                                                                                                                                                         |
| [rotationAt](#rotationAt)           | Sample the 3d scene's rotation at a time.                                                                                                                                                                                         |
| [scaleAt](#scaleAt)                 | Sample the 3d scene's scale at a time.                                                                                                                                                                                            |
| [stateAt](#stateAt)                 | Sample the 3d scene's state at a time.                                                                                                                                                                                            |
| [worldColorAt](#worldColorAt)       | Sample the 3d scene's world color at a time.                                                                                                                                                                                      |
| [worldOpacityAt](#worldOpacityAt)   | Sample the 3d scene's world opacity at a time.                                                                                                                                                                                    |
| [worldPositionAt](#worldPositionAt) | Sample the 3d scene's world position at a time.                                                                                                                                                                                   |
| [worldRotationAt](#worldRotationAt) | Sample the 3d scene's world rotation at a time.                                                                                                                                                                                   |
| [worldScaleAt](#worldScaleAt)       | Sample the 3d scene's world scale at a time.                                                                                                                                                                                      |

## addTimeline {#addTimeline}

Add a timeline context to a 3D scene and return the updated scene.

::: code-group

```ts [TypeScript]
const result = scene3d.addTimeline(timeline);
```

```ts [WebAssembly]
const result = scene3d.addTimeline(options);
```

```csharp [C#]
var result = scene3d.AddTimeline(timeline);
```

```java [Java]
var result = scene3d.addTimeline(timeline);
```

```python [Python]
result = scene3d.add_timeline(timeline)
```

```go [Go]
result, _, err := scene3d.AddTimeline(ctx, options.Scene3dAddTimelineOptions{Timeline: timeline})
```

```rust [Rust]
let result = scene3d.add_timeline(Scene3dAddTimelineOptions::new(timeline))?;
```

```cpp [C++]
auto result = scene3d.add_timeline(timeline);
```

:::

**Parameters** (the fields of `Scene3dAddTimelineOptions`)

| Name                                                                                | Type                                                       | Required | Description          |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | -------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)       | [Scene3d](/reference/sdk/models/s#Scene3d)                 | yes      | The scene to update. |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go) | [TimelineContext](/reference/sdk/models/t#TimelineContext) | yes      | The timeline to add. |

**Returns** [Scene3d](/reference/sdk/models/s#Scene3d): The scene with the timeline added

## colorAt {#colorAt}

Sample the 3d scene's color at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.colorAt(time);
```

```ts [WebAssembly]
const result = scene3d.colorAt(options);
```

```csharp [C#]
var result = scene3d.ColorAt(time);
```

```java [Java]
var result = scene3d.colorAt(time);
```

```python [Python]
result = scene3d.color_at(time)
```

```go [Go]
result, _, err := scene3d.ColorAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.color_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.color_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Sample the 3d scene's color at a time.

## configure {#configure}

Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = scene3d.configure();
```

```ts [WebAssembly]
const result = scene3d.configure();
```

```csharp [C#]
var result = scene3d.Configure();
```

```java [Java]
var result = scene3d.configure();
```

```python [Python]
result = scene3d.configure()
```

```go [Go]
result, _, err := scene3d.Configure(ctx)
```

```rust [Rust]
let result = scene3d.configure()?;
```

```cpp [C++]
auto result = scene3d.configure();
```

:::

**Returns** [Scene3dInfo](/reference/sdk/models/s#Scene3dInfo): Set the 3d scene's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## createCamera2d {#createCamera2d}

Create a 2D camera value for the 3d scene.

::: code-group

```ts [TypeScript]
const result = scene3d.createCamera2d();
const result = scene3d.createCamera2d(index);
const result = scene3d.createCamera2d(index, options);
```

```ts [WebAssembly]
const result = scene3d.createCamera2d(options);
```

```csharp [C#]
var result = scene3d.CreateCamera2d();
var result = scene3d.CreateCamera2d(index);
var result = scene3d.CreateCamera2d(index, options);
```

```java [Java]
var result = scene3d.createCamera2d();
var result = scene3d.createCamera2d(index);
var result = scene3d.createCamera2d(index, options);
```

```python [Python]
result = scene3d.create_camera2d()
result = scene3d.create_camera2d(index)
result = scene3d.create_camera2d(index, options)
```

```go [Go]
result, _, err := scene3d.CreateCamera2d(ctx, options.SceneCameraCreateOptions{})
```

```rust [Rust]
let result = scene3d.create_camera2d(SceneCameraCreateOptions::default())?;
```

```cpp [C++]
auto result = scene3d.create_camera2d();
auto result = scene3d.create_camera2d(index);
auto result = scene3d.create_camera2d(index, options);
```

:::

**Parameters** (the fields of `SceneCameraCreateOptions`)

| Name                                                                          | Type                | Required | Description                         |
| ----------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | An optional camera selection index. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | An optional camera name.            |

**Returns** [Camera2d](/reference/sdk/models/c#Camera2d): Create a 2D camera value for the 3d scene.

## createCamera3d {#createCamera3d}

Create a 3D camera value for the 3d scene.

::: code-group

```ts [TypeScript]
const result = scene3d.createCamera3d();
const result = scene3d.createCamera3d(index);
const result = scene3d.createCamera3d(index, options);
```

```ts [WebAssembly]
const result = scene3d.createCamera3d(options);
```

```csharp [C#]
var result = scene3d.CreateCamera3d();
var result = scene3d.CreateCamera3d(index);
var result = scene3d.CreateCamera3d(index, options);
```

```java [Java]
var result = scene3d.createCamera3d();
var result = scene3d.createCamera3d(index);
var result = scene3d.createCamera3d(index, options);
```

```python [Python]
result = scene3d.create_camera3d()
result = scene3d.create_camera3d(index)
result = scene3d.create_camera3d(index, options)
```

```go [Go]
result, _, err := scene3d.CreateCamera3d(ctx, options.SceneCamera3dCreateOptions{})
```

```rust [Rust]
let result = scene3d.create_camera3d(SceneCamera3dCreateOptions::default())?;
```

```cpp [C++]
auto result = scene3d.create_camera3d();
auto result = scene3d.create_camera3d(index);
auto result = scene3d.create_camera3d(index, options);
```

:::

**Parameters** (the fields of `SceneCamera3dCreateOptions`)

| Name                                                                                  | Type                                                                   | Required | Description                                         |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | --------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)         | `integer` \| `null`                                                    |          | An optional camera selection index.                 |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)           | [Camera3dKind](/reference/sdk/models/c#Camera3dKind) \| `null`         |          | The 3D projection kind.                             |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)           | `string` \| `null`                                                     |          | An optional camera name.                            |
| `occlusion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Occlusion` (C#, Go) | [OcclusionOptions](/reference/sdk/models/o#OcclusionOptions) \| `null` |          | Occlusion culling / hidden-surface removal options. |

**Returns** [Camera3d](/reference/sdk/models/c#Camera3d): Create a 3D camera value for the 3d scene.

## createNode {#createNode}

Create a group node in the 3d scene.

::: code-group

```ts [TypeScript]
const result = scene3d.createNode();
const result = scene3d.createNode(layer);
const result = scene3d.createNode(layer, name);
```

```ts [WebAssembly]
const result = scene3d.createNode(options);
```

```csharp [C#]
var result = scene3d.CreateNode();
var result = scene3d.CreateNode(layer);
var result = scene3d.CreateNode(layer, name);
```

```java [Java]
var result = scene3d.createNode();
var result = scene3d.createNode(layer);
var result = scene3d.createNode(layer, name);
```

```python [Python]
result = scene3d.create_node()
result = scene3d.create_node(layer)
result = scene3d.create_node(layer, name)
```

```go [Go]
result, _, err := scene3d.CreateNode(ctx, options.Node3dCreateOptions{})
```

```rust [Rust]
let result = scene3d.create_node(Node3dCreateOptions::default())?;
```

```cpp [C++]
auto result = scene3d.create_node();
auto result = scene3d.create_node(layer);
auto result = scene3d.create_node(layer, name);
```

:::

**Parameters** (the fields of `Node3dCreateOptions`)

| Name                                                                                                        | Type                                                   | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An existing storyboard layer handle to bind the node to.                 |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | A label for debugging.                                                   |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): Create a group node in the 3d scene.

## getCamera {#getCamera}

Find a camera attached to the 3d scene by index or name.

::: code-group

```ts [TypeScript]
const result = scene3d.getCamera();
const result = scene3d.getCamera(index);
const result = scene3d.getCamera(index, options);
```

```ts [WebAssembly]
const result = scene3d.getCamera(options);
```

```csharp [C#]
var result = scene3d.GetCamera();
var result = scene3d.GetCamera(index);
var result = scene3d.GetCamera(index, options);
```

```java [Java]
var result = scene3d.getCamera();
var result = scene3d.getCamera(index);
var result = scene3d.getCamera(index, options);
```

```python [Python]
result = scene3d.get_camera()
result = scene3d.get_camera(index)
result = scene3d.get_camera(index, options)
```

```go [Go]
result, _, err := scene3d.GetCamera(ctx, options.SceneCameraLookupOptions{})
```

```rust [Rust]
let result = scene3d.get_camera(SceneCameraLookupOptions::default())?;
```

```cpp [C++]
auto result = scene3d.get_camera();
auto result = scene3d.get_camera(index);
auto result = scene3d.get_camera(index, options);
```

:::

**Parameters** (the fields of `SceneCameraLookupOptions`)

| Name                                                                              | Type                                                 | Required | Description                  |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)     | `integer` \| `null`                                  |          | The camera index to look up. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)       | `string` \| `null`                                   |          | The camera name to look up.  |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null` |          | The target scene.            |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null` |          | The target 3D scene.         |

**Returns** [SceneCameraValue](/reference/sdk/models/s#SceneCameraValue): Find a camera attached to the 3d scene by index or name.

## getCamera2d {#getCamera2d}

Find a 2D camera attached to the 3d scene by index or name.

::: code-group

```ts [TypeScript]
const result = scene3d.getCamera2d();
const result = scene3d.getCamera2d(index);
const result = scene3d.getCamera2d(index, options);
```

```ts [WebAssembly]
const result = scene3d.getCamera2d(options);
```

```csharp [C#]
var result = scene3d.GetCamera2d();
var result = scene3d.GetCamera2d(index);
var result = scene3d.GetCamera2d(index, options);
```

```java [Java]
var result = scene3d.getCamera2d();
var result = scene3d.getCamera2d(index);
var result = scene3d.getCamera2d(index, options);
```

```python [Python]
result = scene3d.get_camera2d()
result = scene3d.get_camera2d(index)
result = scene3d.get_camera2d(index, options)
```

```go [Go]
result, _, err := scene3d.GetCamera2d(ctx, options.SceneCameraLookupOptions{})
```

```rust [Rust]
let result = scene3d.get_camera2d(SceneCameraLookupOptions::default())?;
```

```cpp [C++]
auto result = scene3d.get_camera2d();
auto result = scene3d.get_camera2d(index);
auto result = scene3d.get_camera2d(index, options);
```

:::

**Parameters** (the fields of `SceneCameraLookupOptions`)

| Name                                                                              | Type                                                 | Required | Description                  |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)     | `integer` \| `null`                                  |          | The camera index to look up. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)       | `string` \| `null`                                   |          | The camera name to look up.  |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null` |          | The target scene.            |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null` |          | The target 3D scene.         |

**Returns** [Camera2d](/reference/sdk/models/c#Camera2d): Find a 2D camera attached to the 3d scene by index or name.

## getCamera3d {#getCamera3d}

Find a 3D camera attached to the 3d scene by index or name.

::: code-group

```ts [TypeScript]
const result = scene3d.getCamera3d();
const result = scene3d.getCamera3d(index);
const result = scene3d.getCamera3d(index, options);
```

```ts [WebAssembly]
const result = scene3d.getCamera3d(options);
```

```csharp [C#]
var result = scene3d.GetCamera3d();
var result = scene3d.GetCamera3d(index);
var result = scene3d.GetCamera3d(index, options);
```

```java [Java]
var result = scene3d.getCamera3d();
var result = scene3d.getCamera3d(index);
var result = scene3d.getCamera3d(index, options);
```

```python [Python]
result = scene3d.get_camera3d()
result = scene3d.get_camera3d(index)
result = scene3d.get_camera3d(index, options)
```

```go [Go]
result, _, err := scene3d.GetCamera3d(ctx, options.SceneCameraLookupOptions{})
```

```rust [Rust]
let result = scene3d.get_camera3d(SceneCameraLookupOptions::default())?;
```

```cpp [C++]
auto result = scene3d.get_camera3d();
auto result = scene3d.get_camera3d(index);
auto result = scene3d.get_camera3d(index, options);
```

:::

**Parameters** (the fields of `SceneCameraLookupOptions`)

| Name                                                                              | Type                                                 | Required | Description                  |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)     | `integer` \| `null`                                  |          | The camera index to look up. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)       | `string` \| `null`                                   |          | The camera name to look up.  |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null` |          | The target scene.            |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null` |          | The target 3D scene.         |

**Returns** [Camera3d](/reference/sdk/models/c#Camera3d): Find a 3D camera attached to the 3d scene by index or name.

## getNode {#getNode}

Find a node in the 3d scene by index or name.

::: code-group

```ts [TypeScript]
const result = scene3d.getNode();
const result = scene3d.getNode(index);
const result = scene3d.getNode(index, options);
```

```ts [WebAssembly]
const result = scene3d.getNode(options);
```

```csharp [C#]
var result = scene3d.GetNode();
var result = scene3d.GetNode(index);
var result = scene3d.GetNode(index, options);
```

```java [Java]
var result = scene3d.getNode();
var result = scene3d.getNode(index);
var result = scene3d.getNode(index, options);
```

```python [Python]
result = scene3d.get_node()
result = scene3d.get_node(index)
result = scene3d.get_node(index, options)
```

```go [Go]
result, _, err := scene3d.GetNode(ctx, options.RuntimeObjectLookupOptions{})
```

```rust [Rust]
let result = scene3d.get_node(RuntimeObjectLookupOptions::default())?;
```

```cpp [C++]
auto result = scene3d.get_node();
auto result = scene3d.get_node(index);
auto result = scene3d.get_node(index, options);
```

:::

**Parameters** (the fields of `RuntimeObjectLookupOptions`)

| Name                                                                              | Type                                                 | Required | Description                                             |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)     | `integer` \| `null`                                  |          | The object index to look up.                            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)       | `string` \| `null`                                   |          | The object name to look up.                             |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null` |          | The target scene, when looking inside a scene value.    |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null` |          | The target 3D scene, when looking inside a scene value. |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): Find a node in the 3d scene by index or name.

## info {#info}

Return the 3d scene's identity, root, timeline and bake information.

::: code-group

```ts [TypeScript]
const result = scene3d.info();
```

```ts [WebAssembly]
const result = scene3d.info();
```

```csharp [C#]
var result = scene3d.Info();
```

```java [Java]
var result = scene3d.info();
```

```python [Python]
result = scene3d.info()
```

```go [Go]
result, _, err := scene3d.Info(ctx)
```

```rust [Rust]
let result = scene3d.info()?;
```

```cpp [C++]
auto result = scene3d.info();
```

:::

**Parameters**

| Name                                                                          | Type                                       | Required | Description              |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------ |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to inspect. |

**Returns** [Scene3dInfo](/reference/sdk/models/s#Scene3dInfo): Return the 3d scene's identity, root, timeline and bake information.

## opacityAt {#opacityAt}

Sample the 3d scene's opacity at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.opacityAt(time);
```

```ts [WebAssembly]
const result = scene3d.opacityAt(options);
```

```csharp [C#]
var result = scene3d.OpacityAt(time);
```

```java [Java]
var result = scene3d.opacityAt(time);
```

```python [Python]
result = scene3d.opacity_at(time)
```

```go [Go]
result, _, err := scene3d.OpacityAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.opacity_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.opacity_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d scene's opacity at a time.

## positionAt {#positionAt}

Sample the 3d scene's position at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.positionAt(time);
```

```ts [WebAssembly]
const result = scene3d.positionAt(options);
```

```csharp [C#]
var result = scene3d.PositionAt(time);
```

```java [Java]
var result = scene3d.positionAt(time);
```

```python [Python]
result = scene3d.position_at(time)
```

```go [Go]
result, _, err := scene3d.PositionAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.position_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.position_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d scene's position at a time.

## rotationAt {#rotationAt}

Sample the 3d scene's rotation at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.rotationAt(time);
```

```ts [WebAssembly]
const result = scene3d.rotationAt(options);
```

```csharp [C#]
var result = scene3d.RotationAt(time);
```

```java [Java]
var result = scene3d.rotationAt(time);
```

```python [Python]
result = scene3d.rotation_at(time)
```

```go [Go]
result, _, err := scene3d.RotationAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.rotation_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d scene's rotation at a time.

## scaleAt {#scaleAt}

Sample the 3d scene's scale at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.scaleAt(time);
```

```ts [WebAssembly]
const result = scene3d.scaleAt(options);
```

```csharp [C#]
var result = scene3d.ScaleAt(time);
```

```java [Java]
var result = scene3d.scaleAt(time);
```

```python [Python]
result = scene3d.scale_at(time)
```

```go [Go]
result, _, err := scene3d.ScaleAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.scale_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.scale_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d scene's scale at a time.

## stateAt {#stateAt}

Sample the 3d scene's state at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.stateAt(time);
```

```ts [WebAssembly]
const result = scene3d.stateAt(options);
```

```csharp [C#]
var result = scene3d.StateAt(time);
```

```java [Java]
var result = scene3d.stateAt(time);
```

```python [Python]
result = scene3d.state_at(time)
```

```go [Go]
result, _, err := scene3d.StateAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.state_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.state_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [Scene3dState](/reference/sdk/models/s#Scene3dState): Sample the 3d scene's state at a time.

## worldColorAt {#worldColorAt}

Sample the 3d scene's world color at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.worldColorAt(time);
```

```ts [WebAssembly]
const result = scene3d.worldColorAt(options);
```

```csharp [C#]
var result = scene3d.WorldColorAt(time);
```

```java [Java]
var result = scene3d.worldColorAt(time);
```

```python [Python]
result = scene3d.world_color_at(time)
```

```go [Go]
result, _, err := scene3d.WorldColorAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.world_color_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.world_color_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Sample the 3d scene's world color at a time.

## worldOpacityAt {#worldOpacityAt}

Sample the 3d scene's world opacity at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.worldOpacityAt(time);
```

```ts [WebAssembly]
const result = scene3d.worldOpacityAt(options);
```

```csharp [C#]
var result = scene3d.WorldOpacityAt(time);
```

```java [Java]
var result = scene3d.worldOpacityAt(time);
```

```python [Python]
result = scene3d.world_opacity_at(time)
```

```go [Go]
result, _, err := scene3d.WorldOpacityAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.world_opacity_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.world_opacity_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d scene's world opacity at a time.

## worldPositionAt {#worldPositionAt}

Sample the 3d scene's world position at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.worldPositionAt(time);
```

```ts [WebAssembly]
const result = scene3d.worldPositionAt(options);
```

```csharp [C#]
var result = scene3d.WorldPositionAt(time);
```

```java [Java]
var result = scene3d.worldPositionAt(time);
```

```python [Python]
result = scene3d.world_position_at(time)
```

```go [Go]
result, _, err := scene3d.WorldPositionAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.world_position_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.world_position_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d scene's world position at a time.

## worldRotationAt {#worldRotationAt}

Sample the 3d scene's world rotation at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.worldRotationAt(time);
```

```ts [WebAssembly]
const result = scene3d.worldRotationAt(options);
```

```csharp [C#]
var result = scene3d.WorldRotationAt(time);
```

```java [Java]
var result = scene3d.worldRotationAt(time);
```

```python [Python]
result = scene3d.world_rotation_at(time)
```

```go [Go]
result, _, err := scene3d.WorldRotationAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.world_rotation_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.world_rotation_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d scene's world rotation at a time.

## worldScaleAt {#worldScaleAt}

Sample the 3d scene's world scale at a time.

::: code-group

```ts [TypeScript]
const result = scene3d.worldScaleAt(time);
```

```ts [WebAssembly]
const result = scene3d.worldScaleAt(options);
```

```csharp [C#]
var result = scene3d.WorldScaleAt(time);
```

```java [Java]
var result = scene3d.worldScaleAt(time);
```

```python [Python]
result = scene3d.world_scale_at(time)
```

```go [Go]
result, _, err := scene3d.WorldScaleAt(ctx, options.Scene3dStateOptions{Time: time})
```

```rust [Rust]
let result = scene3d.world_scale_at(Scene3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = scene3d.world_scale_at(time);
```

:::

**Parameters** (the fields of `Scene3dStateOptions`)

| Name                                                                          | Type                                       | Required | Description                      |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------- |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) | yes      | The 3D scene to sample.          |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`                                   | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d scene's world scale at a time.
