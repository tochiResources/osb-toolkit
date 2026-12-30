---
title: Camera2d
outline: [2]
---

# Camera2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Node2d](/reference/sdk/classes/node2d) → [Object2d](/reference/sdk/classes/object2d).

| Method                              | Summary                                                                                                                                                                                                                            |
| ----------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [anchorAt](#anchorAt)               | Sample the 2d camera's anchor at a time.                                                                                                                                                                                           |
| [colorAt](#colorAt)                 | Sample the 2d camera's color at a time.                                                                                                                                                                                            |
| [configure](#configure)             | Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                     | Sample depth-of-field opacity and blur for a 2d camera distance.                                                                                                                                                                   |
| [info](#info)                       | Return the 2d camera's identity, transform and projection information.                                                                                                                                                             |
| [lodAt](#lodAt)                     | Select the 2d camera LOD level for a distance.                                                                                                                                                                                     |
| [opacityAt](#opacityAt)             | Sample the 2d camera's opacity at a time.                                                                                                                                                                                          |
| [positionAt](#positionAt)           | Sample the 2d camera's position at a time.                                                                                                                                                                                         |
| [rotationAt](#rotationAt)           | Sample the 2d camera's rotation at a time.                                                                                                                                                                                         |
| [stateAt](#stateAt)                 | Sample a 2D camera's position, zoom and rotation at a time.                                                                                                                                                                        |
| [worldPositionAt](#worldPositionAt) | Sample the 2d camera's world position at a time.                                                                                                                                                                                   |
| [worldRotationAt](#worldRotationAt) | Sample the 2d camera's world rotation at a time.                                                                                                                                                                                   |
| [zoomAt](#zoomAt)                   | Sample the 2d camera's zoom at a time.                                                                                                                                                                                             |

## anchorAt {#anchorAt}

Sample the 2d camera's anchor at a time.

::: code-group

```ts [TypeScript]
const result = camera2d.anchorAt(time);
```

```ts [WebAssembly]
const result = camera2d.anchorAt(options);
```

```csharp [C#]
var result = camera2d.AnchorAt(time);
```

```java [Java]
var result = camera2d.anchorAt(time);
```

```python [Python]
result = camera2d.anchor_at(time)
```

```go [Go]
result, _, err := camera2d.AnchorAt(ctx, options.Camera2dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera2d.anchor_at(Camera2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera2d.anchor_at(time);
```

:::

**Parameters** (the fields of `Camera2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d camera's anchor at a time.

## colorAt {#colorAt}

Sample the 2d camera's color at a time.

::: code-group

```ts [TypeScript]
const result = camera2d.colorAt(time);
```

```ts [WebAssembly]
const result = camera2d.colorAt(options);
```

```csharp [C#]
var result = camera2d.ColorAt(time);
```

```java [Java]
var result = camera2d.colorAt(time);
```

```python [Python]
result = camera2d.color_at(time)
```

```go [Go]
result, _, err := camera2d.ColorAt(ctx, options.Camera2dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera2d.color_at(Camera2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera2d.color_at(time);
```

:::

**Parameters** (the fields of `Camera2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2d camera's color at a time.

## configure {#configure}

Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = camera2d.configure();
```

```ts [WebAssembly]
const result = camera2d.configure();
```

```csharp [C#]
var result = camera2d.Configure();
```

```java [Java]
var result = camera2d.configure();
```

```python [Python]
result = camera2d.configure()
```

```go [Go]
result, _, err := camera2d.Configure(ctx)
```

```rust [Rust]
let result = camera2d.configure()?;
```

```cpp [C++]
auto result = camera2d.configure();
```

:::

**Parameters**

| Name                                                                                                                                       | Type                                                               | Required | Description                                                                                                                                                                                                                               |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null`       |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                                 |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] \| `null` |          | Depth-of-field fallback textures.                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                          | [Effect](/reference/sdk/models/e#Effect)[] \| `null`               |          | The effects applied to this object and its descendants.                                                                                                                                                                                   |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                                |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`             |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                                |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                                |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] \| `null` |          | Level-of-detail fallback textures.                                                                                                                                                                                                        |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                                 |          | A label for debugging.                                                                                                                                                                                                                    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                            | [Object2d](/reference/sdk/models/o#Object2d) \| `null`             |          |                                                                                                                                                                                                                                           |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null`           |          |                                                                                                                                                                                                                                           |

**Returns** [Camera2dInfo](/reference/sdk/models/c#Camera2dInfo): Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Sample depth-of-field opacity and blur for a 2d camera distance.

::: code-group

```ts [TypeScript]
const result = camera2d.dofAt(distance);
```

```ts [WebAssembly]
const result = camera2d.dofAt(options);
```

```csharp [C#]
var result = camera2d.DofAt(distance);
```

```java [Java]
var result = camera2d.dofAt(distance);
```

```python [Python]
result = camera2d.dof_at(distance)
```

```go [Go]
result, _, err := camera2d.DofAt(ctx, options.Camera2dDistanceOptions{Distance: distance})
```

```rust [Rust]
let result = camera2d.dof_at(Camera2dDistanceOptions::new(distance))?;
```

```cpp [C++]
auto result = camera2d.dof_at(distance);
```

:::

**Parameters** (the fields of `Camera2dDistanceOptions`)

| Name                                                                                | Type                                         | Required | Description                  |
| ----------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ---------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)     | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to query.      |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                                     | yes      | The distance in world units. |

**Returns** [WorldDofResult](/reference/sdk/models/w#WorldDofResult): Sample depth-of-field opacity and blur for a 2d camera distance.

## info {#info}

Return the 2d camera's identity, transform and projection information.

::: code-group

```ts [TypeScript]
const result = camera2d.info();
```

```ts [WebAssembly]
const result = camera2d.info();
```

```csharp [C#]
var result = camera2d.Info();
```

```java [Java]
var result = camera2d.info();
```

```python [Python]
result = camera2d.info()
```

```go [Go]
result, _, err := camera2d.Info(ctx)
```

```rust [Rust]
let result = camera2d.info()?;
```

```cpp [C++]
auto result = camera2d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to inspect. |

**Returns** [Camera2dInfo](/reference/sdk/models/c#Camera2dInfo): Return the 2d camera's identity, transform and projection information.

## lodAt {#lodAt}

Select the 2d camera LOD level for a distance.

::: code-group

```ts [TypeScript]
const result = camera2d.lodAt(distance);
```

```ts [WebAssembly]
const result = camera2d.lodAt(options);
```

```csharp [C#]
var result = camera2d.LodAt(distance);
```

```java [Java]
var result = camera2d.lodAt(distance);
```

```python [Python]
result = camera2d.lod_at(distance)
```

```go [Go]
result, _, err := camera2d.LodAt(ctx, options.Camera2dDistanceOptions{Distance: distance})
```

```rust [Rust]
let result = camera2d.lod_at(Camera2dDistanceOptions::new(distance))?;
```

```cpp [C++]
auto result = camera2d.lod_at(distance);
```

:::

**Parameters** (the fields of `Camera2dDistanceOptions`)

| Name                                                                                | Type                                         | Required | Description                  |
| ----------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ---------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)     | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to query.      |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go) | `number`                                     | yes      | The distance in world units. |

**Returns** [LodSampleResult](/reference/sdk/models/l#LodSampleResult): Select the 2d camera LOD level for a distance.

## opacityAt {#opacityAt}

Sample the 2d camera's opacity at a time.

::: code-group

```ts [TypeScript]
const result = camera2d.opacityAt(time);
```

```ts [WebAssembly]
const result = camera2d.opacityAt(options);
```

```csharp [C#]
var result = camera2d.OpacityAt(time);
```

```java [Java]
var result = camera2d.opacityAt(time);
```

```python [Python]
result = camera2d.opacity_at(time)
```

```go [Go]
result, _, err := camera2d.OpacityAt(ctx, options.Camera2dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera2d.opacity_at(Camera2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera2d.opacity_at(time);
```

:::

**Parameters** (the fields of `Camera2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d camera's opacity at a time.

## positionAt {#positionAt}

Sample the 2d camera's position at a time.

::: code-group

```ts [TypeScript]
const result = camera2d.positionAt(time);
```

```ts [WebAssembly]
const result = camera2d.positionAt(options);
```

```csharp [C#]
var result = camera2d.PositionAt(time);
```

```java [Java]
var result = camera2d.positionAt(time);
```

```python [Python]
result = camera2d.position_at(time)
```

```go [Go]
result, _, err := camera2d.PositionAt(ctx, options.Camera2dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera2d.position_at(Camera2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera2d.position_at(time);
```

:::

**Parameters** (the fields of `Camera2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d camera's position at a time.

## rotationAt {#rotationAt}

Sample the 2d camera's rotation at a time.

::: code-group

```ts [TypeScript]
const result = camera2d.rotationAt(time);
```

```ts [WebAssembly]
const result = camera2d.rotationAt(options);
```

```csharp [C#]
var result = camera2d.RotationAt(time);
```

```java [Java]
var result = camera2d.rotationAt(time);
```

```python [Python]
result = camera2d.rotation_at(time)
```

```go [Go]
result, _, err := camera2d.RotationAt(ctx, options.Camera2dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera2d.rotation_at(Camera2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera2d.rotation_at(time);
```

:::

**Parameters** (the fields of `Camera2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d camera's rotation at a time.

## stateAt {#stateAt}

Sample a 2D camera's position, zoom and rotation at a time.

::: code-group

```ts [TypeScript]
const result = camera2d.stateAt(time);
```

```ts [WebAssembly]
const result = camera2d.stateAt(options);
```

```csharp [C#]
var result = camera2d.StateAt(time);
```

```java [Java]
var result = camera2d.stateAt(time);
```

```python [Python]
result = camera2d.state_at(time)
```

```go [Go]
result, _, err := camera2d.StateAt(ctx, options.Camera2dStateOptions{Time: time})
```

```rust [Rust]
let result = camera2d.state_at(Camera2dStateOptions::new(time))?;
```

```cpp [C++]
auto result = camera2d.state_at(time);
```

:::

**Parameters** (the fields of `Camera2dStateOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The camera to sample.            |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Camera2dState](/reference/sdk/models/c#Camera2dState): The sampled 2D camera

## worldPositionAt {#worldPositionAt}

Sample the 2d camera's world position at a time.

::: code-group

```ts [TypeScript]
const result = camera2d.worldPositionAt(time);
```

```ts [WebAssembly]
const result = camera2d.worldPositionAt(options);
```

```csharp [C#]
var result = camera2d.WorldPositionAt(time);
```

```java [Java]
var result = camera2d.worldPositionAt(time);
```

```python [Python]
result = camera2d.world_position_at(time)
```

```go [Go]
result, _, err := camera2d.WorldPositionAt(ctx, options.Camera2dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera2d.world_position_at(Camera2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera2d.world_position_at(time);
```

:::

**Parameters** (the fields of `Camera2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d camera's world position at a time.

## worldRotationAt {#worldRotationAt}

Sample the 2d camera's world rotation at a time.

::: code-group

```ts [TypeScript]
const result = camera2d.worldRotationAt(time);
```

```ts [WebAssembly]
const result = camera2d.worldRotationAt(options);
```

```csharp [C#]
var result = camera2d.WorldRotationAt(time);
```

```java [Java]
var result = camera2d.worldRotationAt(time);
```

```python [Python]
result = camera2d.world_rotation_at(time)
```

```go [Go]
result, _, err := camera2d.WorldRotationAt(ctx, options.Camera2dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera2d.world_rotation_at(Camera2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera2d.world_rotation_at(time);
```

:::

**Parameters** (the fields of `Camera2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d camera's world rotation at a time.

## zoomAt {#zoomAt}

Sample the 2d camera's zoom at a time.

::: code-group

```ts [TypeScript]
const result = camera2d.zoomAt(time);
```

```ts [WebAssembly]
const result = camera2d.zoomAt(options);
```

```csharp [C#]
var result = camera2d.ZoomAt(time);
```

```java [Java]
var result = camera2d.zoomAt(time);
```

```python [Python]
result = camera2d.zoom_at(time)
```

```go [Go]
result, _, err := camera2d.ZoomAt(ctx, options.Camera2dTimeOptions{Time: time})
```

```rust [Rust]
let result = camera2d.zoom_at(Camera2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = camera2d.zoom_at(time);
```

:::

**Parameters** (the fields of `Camera2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go) | [Camera2d](/reference/sdk/models/c#Camera2d) | yes      | The 2D camera to sample.         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d camera's zoom at a time.
