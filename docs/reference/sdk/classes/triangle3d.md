---
title: Triangle3d
outline: [2]
---

# Triangle3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Sprite3d](/reference/sdk/classes/sprite3d) → [Node3d](/reference/sdk/classes/node3d) → [Object3d](/reference/sdk/classes/object3d).

| Method                          | Summary                                                                                                                                                                                                                                                    |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [additiveAt](#additiveAt)       | Return whether the 3d triangle is additive at a time.                                                                                                                                                                                                      |
| [anchorAt](#anchorAt)           | Sample the 3d triangle's local anchor at a time.                                                                                                                                                                                                           |
| [colorAt](#colorAt)             | Sample the 3d triangle's color at a time.                                                                                                                                                                                                                  |
| [configure](#configure)         | Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                 | Return the 3d triangle's depth-of-field fallback information at a time.                                                                                                                                                                                    |
| [info](#info)                   | Return the 3d triangle's identity, sprite, points and bitmap-size information.                                                                                                                                                                             |
| [lodAt](#lodAt)                 | Return the 3d triangle's level-of-detail fallback information at a time.                                                                                                                                                                                   |
| [opacityAt](#opacityAt)         | Sample the 3d triangle's opacity at a time.                                                                                                                                                                                                                |
| [pointsAt](#pointsAt)           | Sample the 3d triangle's points at a time.                                                                                                                                                                                                                 |
| [positionAt](#positionAt)       | Sample the 3d triangle's local position at a time.                                                                                                                                                                                                         |
| [rotationAt](#rotationAt)       | Sample the 3d triangle's local rotation at a time.                                                                                                                                                                                                         |
| [scaleAt](#scaleAt)             | Sample the 3d triangle's local scale at a time.                                                                                                                                                                                                            |
| [stateAt](#stateAt)             | Sample the 3d triangle's full sprite and triangle state at a time.                                                                                                                                                                                         |
| [texturePathAt](#texturePathAt) | Return the 3d triangle's active texture path at a time.                                                                                                                                                                                                    |

## additiveAt {#additiveAt}

Return whether the 3d triangle is additive at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.additiveAt(time);
```

```ts [WebAssembly]
const result = triangle3d.additiveAt(options);
```

```csharp [C#]
var result = triangle3d.AdditiveAt(time);
```

```java [Java]
var result = triangle3d.additiveAt(time);
```

```python [Python]
result = triangle3d.additive_at(time)
```

```go [Go]
result, _, err := triangle3d.AdditiveAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.additive_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.additive_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `boolean`: Return whether the 3d triangle is additive at a time.

## anchorAt {#anchorAt}

Sample the 3d triangle's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.anchorAt(time);
```

```ts [WebAssembly]
const result = triangle3d.anchorAt(options);
```

```csharp [C#]
var result = triangle3d.AnchorAt(time);
```

```java [Java]
var result = triangle3d.anchorAt(time);
```

```python [Python]
result = triangle3d.anchor_at(time)
```

```go [Go]
result, _, err := triangle3d.AnchorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.anchor_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d triangle's local anchor at a time.

## colorAt {#colorAt}

Sample the 3d triangle's color at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.colorAt(time);
```

```ts [WebAssembly]
const result = triangle3d.colorAt(options);
```

```csharp [C#]
var result = triangle3d.ColorAt(time);
```

```java [Java]
var result = triangle3d.colorAt(time);
```

```python [Python]
result = triangle3d.color_at(time)
```

```go [Go]
result, _, err := triangle3d.ColorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.color_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.color_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 3d triangle's color at a time.

## configure {#configure}

Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = triangle3d.configure();
```

```ts [WebAssembly]
const result = triangle3d.configure();
```

```csharp [C#]
var result = triangle3d.Configure();
```

```java [Java]
var result = triangle3d.configure();
```

```python [Python]
result = triangle3d.configure()
```

```go [Go]
result, _, err := triangle3d.Configure(ctx)
```

```rust [Rust]
let result = triangle3d.configure()?;
```

```cpp [C++]
auto result = triangle3d.configure();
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
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                                            | [Object3d](/reference/sdk/models/o#Object3d) \| `null`             |          |                                                                                                                                                                                                                                           |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | `integer` \| `null`                                                |          | The sprite anchor origin id (`0..8`).                                                                                                                                                                                                     |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3) \| `null`               |          |                                                                                                                                                                                                                                           |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                                      | `number` \| `null`                                                 |          | The sort key used by index sorters.                                                                                                                                                                                                       |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                                            | [SorterType](/reference/sdk/models/s#SorterType) \| `null`         |          |                                                                                                                                                                                                                                           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                                               | `number` \| `null`                                                 |          | The painter's-algorithm depth.                                                                                                                                                                                                            |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                                 |          | The texture path.                                                                                                                                                                                                                         |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                               |          | The texture size used for scale conversion.                                                                                                                                                                                               |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Keyframe3](/reference/sdk/models/k#Keyframe3)[][]                 |          | The triangle point channels.                                                                                                                                                                                                              |

**Returns** [Triangle3dInfo](/reference/sdk/models/t#Triangle3dInfo): Set the 3d triangle's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Return the 3d triangle's depth-of-field fallback information at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.dofAt(time);
```

```ts [WebAssembly]
const result = triangle3d.dofAt(options);
```

```csharp [C#]
var result = triangle3d.DofAt(time);
```

```java [Java]
var result = triangle3d.dofAt(time);
```

```python [Python]
result = triangle3d.dof_at(time)
```

```go [Go]
result, _, err := triangle3d.DofAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.dof_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.dof_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo): Return the 3d triangle's depth-of-field fallback information at a time.

## info {#info}

Return the 3d triangle's identity, sprite, points and bitmap-size information.

::: code-group

```ts [TypeScript]
const result = triangle3d.info();
```

```ts [WebAssembly]
const result = triangle3d.info();
```

```csharp [C#]
var result = triangle3d.Info();
```

```java [Java]
var result = triangle3d.info();
```

```python [Python]
result = triangle3d.info()
```

```go [Go]
result, _, err := triangle3d.Info(ctx)
```

```rust [Rust]
let result = triangle3d.info()?;
```

```cpp [C++]
auto result = triangle3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [Triangle3dInfo](/reference/sdk/models/t#Triangle3dInfo): Return the 3d triangle's identity, sprite, points and bitmap-size information.

## lodAt {#lodAt}

Return the 3d triangle's level-of-detail fallback information at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.lodAt(time);
```

```ts [WebAssembly]
const result = triangle3d.lodAt(options);
```

```csharp [C#]
var result = triangle3d.LodAt(time);
```

```java [Java]
var result = triangle3d.lodAt(time);
```

```python [Python]
result = triangle3d.lod_at(time)
```

```go [Go]
result, _, err := triangle3d.LodAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.lod_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.lod_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo): Return the 3d triangle's level-of-detail fallback information at a time.

## opacityAt {#opacityAt}

Sample the 3d triangle's opacity at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.opacityAt(time);
```

```ts [WebAssembly]
const result = triangle3d.opacityAt(options);
```

```csharp [C#]
var result = triangle3d.OpacityAt(time);
```

```java [Java]
var result = triangle3d.opacityAt(time);
```

```python [Python]
result = triangle3d.opacity_at(time)
```

```go [Go]
result, _, err := triangle3d.OpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3d triangle's opacity at a time.

## pointsAt {#pointsAt}

Sample the 3d triangle's points at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.pointsAt(time);
```

```ts [WebAssembly]
const result = triangle3d.pointsAt(options);
```

```csharp [C#]
var result = triangle3d.PointsAt(time);
```

```java [Java]
var result = triangle3d.pointsAt(time);
```

```python [Python]
result = triangle3d.points_at(time)
```

```go [Go]
result, _, err := triangle3d.PointsAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.points_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.points_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): Sample the 3d triangle's points at a time.

## positionAt {#positionAt}

Sample the 3d triangle's local position at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.positionAt(time);
```

```ts [WebAssembly]
const result = triangle3d.positionAt(options);
```

```csharp [C#]
var result = triangle3d.PositionAt(time);
```

```java [Java]
var result = triangle3d.positionAt(time);
```

```python [Python]
result = triangle3d.position_at(time)
```

```go [Go]
result, _, err := triangle3d.PositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d triangle's local position at a time.

## rotationAt {#rotationAt}

Sample the 3d triangle's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.rotationAt(time);
```

```ts [WebAssembly]
const result = triangle3d.rotationAt(options);
```

```csharp [C#]
var result = triangle3d.RotationAt(time);
```

```java [Java]
var result = triangle3d.rotationAt(time);
```

```python [Python]
result = triangle3d.rotation_at(time)
```

```go [Go]
result, _, err := triangle3d.RotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d triangle's local rotation at a time.

## scaleAt {#scaleAt}

Sample the 3d triangle's local scale at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.scaleAt(time);
```

```ts [WebAssembly]
const result = triangle3d.scaleAt(options);
```

```csharp [C#]
var result = triangle3d.ScaleAt(time);
```

```java [Java]
var result = triangle3d.scaleAt(time);
```

```python [Python]
result = triangle3d.scale_at(time)
```

```go [Go]
result, _, err := triangle3d.ScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d triangle's local scale at a time.

## stateAt {#stateAt}

Sample the 3d triangle's full sprite and triangle state at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.stateAt(time);
```

```ts [WebAssembly]
const result = triangle3d.stateAt(options);
```

```csharp [C#]
var result = triangle3d.StateAt(time);
```

```java [Java]
var result = triangle3d.stateAt(time);
```

```python [Python]
result = triangle3d.state_at(time)
```

```go [Go]
result, _, err := triangle3d.StateAt(ctx, options.Object3dStateOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.state_at(Object3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.state_at(time);
```

:::

**Parameters** (the fields of `Object3dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Triangle3dState](/reference/sdk/models/t#Triangle3dState): Sample the 3d triangle's full sprite and triangle state at a time.

## texturePathAt {#texturePathAt}

Return the 3d triangle's active texture path at a time.

::: code-group

```ts [TypeScript]
const result = triangle3d.texturePathAt(time);
```

```ts [WebAssembly]
const result = triangle3d.texturePathAt(options);
```

```csharp [C#]
var result = triangle3d.TexturePathAt(time);
```

```java [Java]
var result = triangle3d.texturePathAt(time);
```

```python [Python]
result = triangle3d.texture_path_at(time)
```

```go [Go]
result, _, err := triangle3d.TexturePathAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = triangle3d.texture_path_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = triangle3d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `string`: Return the 3d triangle's active texture path at a time.
