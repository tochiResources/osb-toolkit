---
title: Camera3d
outline: [2]
---

# Camera3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                              | Summary                                                                                                                                                                                                                            |
| ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [anchorAt](#anchorAt)               | Sample the 3d camera's anchor at a time.                                                                                                                                                                                           |
| [colorAt](#colorAt)                 | Sample the 3d camera's color at a time.                                                                                                                                                                                            |
| [configure](#configure)             | Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                     | Sample depth-of-field opacity and blur for a 3d camera distance.                                                                                                                                                                   |
| [info](#info)                       | Return the 3d camera's identity, transform and projection information.                                                                                                                                                             |
| [linearizeZ](#linearizeZ)           | Linearize a normalized device depth value through the camera's clip planes.                                                                                                                                                        |
| [lodAt](#lodAt)                     | Select the 3d camera LOD level for a distance.                                                                                                                                                                                     |
| [opacityAt](#opacityAt)             | Sample the 3d camera's opacity at a time.                                                                                                                                                                                          |
| [positionAt](#positionAt)           | Sample the 3d camera's position at a time.                                                                                                                                                                                         |
| [rotationAt](#rotationAt)           | Sample the 3d camera's rotation at a time.                                                                                                                                                                                         |
| [stateAt](#stateAt)                 | Sample a 3D camera's projection and view state at a time.                                                                                                                                                                          |
| [toScreenSpace](#toScreenSpace)     | Project a 3D point through the camera into screen-space x, y, depth and w.                                                                                                                                                         |
| [worldPositionAt](#worldPositionAt) | Sample the 3d camera's world position at a time.                                                                                                                                                                                   |
| [worldRotationAt](#worldRotationAt) | Sample the 3d camera's world rotation at a time.                                                                                                                                                                                   |
| [zDepthAt](#zDepthAt)               | Sample the 3d camera's depth at a time.                                                                                                                                                                                            |

## anchorAt {#anchorAt}

Sample the 3d camera's anchor at a time.

::: code-group

```ts [TypeScript]
const result = await camera3d.anchorAt(time);
```

```ts [WebAssembly]
const result = camera3d.anchorAt(options);
```

```csharp [C#]
var result = camera3d.AnchorAt(time);
```

```java [Java]
var result = camera3d.anchorAt(time);
```

```python [Python]
result = camera3d.anchor_at(time)
```

```go [Go]
result, _, err := camera3d.AnchorAt(ctx, options.Camera3dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera3d.anchor_at(Camera3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera3d.anchor_at(time);
```

:::

**Parameters** (the fields of `Camera3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d camera's anchor at a time.

## colorAt {#colorAt}

Sample the 3d camera's color at a time.

::: code-group

```ts [TypeScript]
const result = await camera3d.colorAt(time);
```

```ts [WebAssembly]
const result = camera3d.colorAt(options);
```

```csharp [C#]
var result = camera3d.ColorAt(time);
```

```java [Java]
var result = camera3d.colorAt(time);
```

```python [Python]
result = camera3d.color_at(time)
```

```go [Go]
result, _, err := camera3d.ColorAt(ctx, options.Camera3dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera3d.color_at(Camera3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera3d.color_at(time);
```

:::

**Parameters** (the fields of `Camera3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ColorResult](/reference/sdk/models/c#ColorResult): Sample the 3d camera's color at a time.

## configure {#configure}

Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = await camera3d.configure();
```

```ts [WebAssembly]
const result = camera3d.configure();
```

```csharp [C#]
var result = camera3d.Configure();
```

```java [Java]
var result = camera3d.configure();
```

```python [Python]
result = camera3d.configure()
```

```go [Go]
result, _, err := camera3d.Configure(ctx)
```

```rust [Rust]
let result = camera3d.configure()?;
```

```cpp [C++]
auto result = camera3d.configure();
```

:::

**Returns** [Camera3dInfo](/reference/sdk/models/c#Camera3dInfo): Set the 3d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Sample depth-of-field opacity and blur for a 3d camera distance.

::: code-group

```ts [TypeScript]
const result = await camera3d.dofAt(distance);
```

```ts [WebAssembly]
const result = camera3d.dofAt(options);
```

```csharp [C#]
var result = camera3d.DofAt(distance);
```

```java [Java]
var result = camera3d.dofAt(distance);
```

```python [Python]
result = camera3d.dof_at(distance)
```

```go [Go]
result, _, err := camera3d.DofAt(ctx, options.Camera3dDistanceOptions{Distance: distance})
```

```rust [Rust]
let result = camera3d.dof_at(Camera3dDistanceOptions::new(distance))?;
```

```cpp [C++]
auto result = camera3d.dof_at(distance);
```

:::

**Parameters** (the fields of `Camera3dDistanceOptions`)

| Name                                                                                | Type                                         | Required | Description                  |
| ----------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ---------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)     | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to query.      |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                                     | yes      | The distance in world units. |

**Returns** [WorldDofResult](/reference/sdk/models/w#WorldDofResult): Sample depth-of-field opacity and blur for a 3d camera distance.

## info {#info}

Return the 3d camera's identity, transform and projection information.

::: code-group

```ts [TypeScript]
const result = await camera3d.info();
```

```ts [WebAssembly]
const result = camera3d.info();
```

```csharp [C#]
var result = camera3d.Info();
```

```java [Java]
var result = camera3d.info();
```

```python [Python]
result = camera3d.info()
```

```go [Go]
result, _, err := camera3d.Info(ctx)
```

```rust [Rust]
let result = camera3d.info()?;
```

```cpp [C++]
auto result = camera3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to inspect. |

**Returns** [Camera3dInfo](/reference/sdk/models/c#Camera3dInfo): Return the 3d camera's identity, transform and projection information.

## linearizeZ {#linearizeZ}

Linearize a normalized device depth value through the camera's clip planes.

::: code-group

```ts [TypeScript]
const result = await camera3d.linearizeZ(camera, z);
```

```ts [WebAssembly]
const result = camera3d.linearizeZ(options);
```

```csharp [C#]
var result = camera3d.LinearizeZ(camera, z);
```

```java [Java]
var result = camera3d.linearizeZ(camera, z);
```

```python [Python]
result = camera3d.linearize_z(camera, z)
```

```go [Go]
result, _, err := camera3d.LinearizeZ(ctx, options.Camera3dLinearizeZOptions{Camera: camera, Z: z})
```

```rust [Rust]
let result = camera3d.linearize_z(Camera3dLinearizeZOptions::new(camera, z))?;
```

```cpp [C++]
auto result = camera3d.linearize_z(camera, z);
```

:::

**Parameters** (the fields of `Camera3dLinearizeZOptions`)

| Name                                                                            | Type                                                   | Required | Description                  |
| ------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3dState](/reference/sdk/models/c#Camera3dState) | yes      | The sampled camera state.    |
| `z` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Z` (C#, Go)           | `number`                                               | yes      | The normalized device depth. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The linearized depth

## lodAt {#lodAt}

Select the 3d camera LOD level for a distance.

::: code-group

```ts [TypeScript]
const result = await camera3d.lodAt(distance);
```

```ts [WebAssembly]
const result = camera3d.lodAt(options);
```

```csharp [C#]
var result = camera3d.LodAt(distance);
```

```java [Java]
var result = camera3d.lodAt(distance);
```

```python [Python]
result = camera3d.lod_at(distance)
```

```go [Go]
result, _, err := camera3d.LodAt(ctx, options.Camera3dDistanceOptions{Distance: distance})
```

```rust [Rust]
let result = camera3d.lod_at(Camera3dDistanceOptions::new(distance))?;
```

```cpp [C++]
auto result = camera3d.lod_at(distance);
```

:::

**Parameters** (the fields of `Camera3dDistanceOptions`)

| Name                                                                                | Type                                         | Required | Description                  |
| ----------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ---------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)     | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to query.      |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                                     | yes      | The distance in world units. |

**Returns** [LodSampleResult](/reference/sdk/models/l#LodSampleResult): Select the 3d camera LOD level for a distance.

## opacityAt {#opacityAt}

Sample the 3d camera's opacity at a time.

::: code-group

```ts [TypeScript]
const result = await camera3d.opacityAt(time);
```

```ts [WebAssembly]
const result = camera3d.opacityAt(options);
```

```csharp [C#]
var result = camera3d.OpacityAt(time);
```

```java [Java]
var result = camera3d.opacityAt(time);
```

```python [Python]
result = camera3d.opacity_at(time)
```

```go [Go]
result, _, err := camera3d.OpacityAt(ctx, options.Camera3dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera3d.opacity_at(Camera3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera3d.opacity_at(time);
```

:::

**Parameters** (the fields of `Camera3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d camera's opacity at a time.

## positionAt {#positionAt}

Sample the 3d camera's position at a time.

::: code-group

```ts [TypeScript]
const result = await camera3d.positionAt(time);
```

```ts [WebAssembly]
const result = camera3d.positionAt(options);
```

```csharp [C#]
var result = camera3d.PositionAt(time);
```

```java [Java]
var result = camera3d.positionAt(time);
```

```python [Python]
result = camera3d.position_at(time)
```

```go [Go]
result, _, err := camera3d.PositionAt(ctx, options.Camera3dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera3d.position_at(Camera3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera3d.position_at(time);
```

:::

**Parameters** (the fields of `Camera3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d camera's position at a time.

## rotationAt {#rotationAt}

Sample the 3d camera's rotation at a time.

::: code-group

```ts [TypeScript]
const result = await camera3d.rotationAt(time);
```

```ts [WebAssembly]
const result = camera3d.rotationAt(options);
```

```csharp [C#]
var result = camera3d.RotationAt(time);
```

```java [Java]
var result = camera3d.rotationAt(time);
```

```python [Python]
result = camera3d.rotation_at(time)
```

```go [Go]
result, _, err := camera3d.RotationAt(ctx, options.Camera3dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera3d.rotation_at(Camera3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Camera3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d camera's rotation at a time.

## stateAt {#stateAt}

Sample a 3D camera's projection and view state at a time.

::: code-group

```ts [TypeScript]
const result = await camera3d.stateAt(time);
```

```ts [WebAssembly]
const result = camera3d.stateAt(options);
```

```csharp [C#]
var result = camera3d.StateAt(time);
```

```java [Java]
var result = camera3d.stateAt(time);
```

```python [Python]
result = camera3d.state_at(time)
```

```go [Go]
result, _, err := camera3d.StateAt(ctx, options.Camera3dStateOptions{Time: time})
```

```rust [Rust]
let result = camera3d.state_at(Camera3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = camera3d.state_at(time);
```

:::

**Parameters** (the fields of `Camera3dStateOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The camera to sample.            |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Camera3dState](/reference/sdk/models/c#Camera3dState): The sampled 3D camera

## toScreenSpace {#toScreenSpace}

Project a 3D point through the camera into screen-space x, y, depth and w.

::: code-group

```ts [TypeScript]
const result = await camera3d.toScreenSpace(camera, transform, point);
```

```ts [WebAssembly]
const result = camera3d.toScreenSpace(options);
```

```csharp [C#]
var result = camera3d.ToScreenSpace(camera, transform, point);
```

```java [Java]
var result = camera3d.toScreenSpace(camera, transform, point);
```

```python [Python]
result = camera3d.to_screen_space(camera, transform, point)
```

```go [Go]
result, _, err := camera3d.ToScreenSpace(ctx, options.Camera3dToScreenSpaceOptions{Camera: camera, Point: point, Transform: transform})
```

```rust [Rust]
let result = camera3d.to_screen_space(Camera3dToScreenSpaceOptions::new(camera, point, transform))?;
```

```cpp [C++]
auto result = camera3d.to_screen_space(camera, transform, point);
```

:::

**Parameters** (the fields of `Camera3dToScreenSpaceOptions`)

| Name                                                                                  | Type                                                   | Required | Description                          |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------ |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)       | [Camera3dState](/reference/sdk/models/c#Camera3dState) | yes      | The sampled camera state.            |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go)         | [Vector3](/reference/sdk/models/v#Vector3)             | yes      | The world-space point to project.    |
| `transform` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Transform` (C#, Go) | [Matrix4](/reference/sdk/models/m#Matrix4)             | yes      | The world-view-projection transform. |

**Returns** [Vector4](/reference/sdk/models/v#Vector4): The projected screen-space point `(x, y, depth, w)`

## worldPositionAt {#worldPositionAt}

Sample the 3d camera's world position at a time.

::: code-group

```ts [TypeScript]
const result = await camera3d.worldPositionAt(time);
```

```ts [WebAssembly]
const result = camera3d.worldPositionAt(options);
```

```csharp [C#]
var result = camera3d.WorldPositionAt(time);
```

```java [Java]
var result = camera3d.worldPositionAt(time);
```

```python [Python]
result = camera3d.world_position_at(time)
```

```go [Go]
result, _, err := camera3d.WorldPositionAt(ctx, options.Camera3dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera3d.world_position_at(Camera3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera3d.world_position_at(time);
```

:::

**Parameters** (the fields of `Camera3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d camera's world position at a time.

## worldRotationAt {#worldRotationAt}

Sample the 3d camera's world rotation at a time.

::: code-group

```ts [TypeScript]
const result = await camera3d.worldRotationAt(time);
```

```ts [WebAssembly]
const result = camera3d.worldRotationAt(options);
```

```csharp [C#]
var result = camera3d.WorldRotationAt(time);
```

```java [Java]
var result = camera3d.worldRotationAt(time);
```

```python [Python]
result = camera3d.world_rotation_at(time)
```

```go [Go]
result, _, err := camera3d.WorldRotationAt(ctx, options.Camera3dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera3d.world_rotation_at(Camera3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera3d.world_rotation_at(time);
```

:::

**Parameters** (the fields of `Camera3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3Result](/reference/sdk/models/v#Vector3Result): Sample the 3d camera's world rotation at a time.

## zDepthAt {#zDepthAt}

Sample the 3d camera's depth at a time.

::: code-group

```ts [TypeScript]
const result = await camera3d.zDepthAt(time);
```

```ts [WebAssembly]
const result = camera3d.zDepthAt(options);
```

```csharp [C#]
var result = camera3d.ZDepthAt(time);
```

```java [Java]
var result = camera3d.zDepthAt(time);
```

```python [Python]
result = camera3d.z_depth_at(time)
```

```go [Go]
result, _, err := camera3d.ZDepthAt(ctx, options.Camera3dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera3d.z_depth_at(Camera3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera3d.z_depth_at(time);
```

:::

**Parameters** (the fields of `Camera3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera3d](/reference/sdk/models/c#Camera3d) | yes      | The 3D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Sample the 3d camera's depth at a time.
