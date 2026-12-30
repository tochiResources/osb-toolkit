---
title: Mesh3d
outline: [2]
---

# Mesh3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Sprite3d](/reference/sdk/classes/sprite3d) → [Node3d](/reference/sdk/classes/node3d) → [Object3d](/reference/sdk/classes/object3d).

| Method                          | Summary                                                                                                                                                                                                                                                |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [additiveAt](#additiveAt)       | Return whether the 3d mesh is additive at a time.                                                                                                                                                                                                      |
| [anchorAt](#anchorAt)           | Sample the 3d mesh's local anchor at a time.                                                                                                                                                                                                           |
| [colorAt](#colorAt)             | Sample the 3d mesh's color at a time.                                                                                                                                                                                                                  |
| [configure](#configure)         | Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                 | Return the 3d mesh's depth-of-field fallback information at a time.                                                                                                                                                                                    |
| [facesAt](#facesAt)             | Return the 3d mesh's faces at a time.                                                                                                                                                                                                                  |
| [info](#info)                   | Return the 3d mesh's identity, transform and geometry information.                                                                                                                                                                                     |
| [lodAt](#lodAt)                 | Return the 3d mesh's level-of-detail fallback information at a time.                                                                                                                                                                                   |
| [materialsAt](#materialsAt)     | Return the 3d mesh's material map at a time.                                                                                                                                                                                                           |
| [opacityAt](#opacityAt)         | Sample the 3d mesh's opacity at a time.                                                                                                                                                                                                                |
| [pointsAt](#pointsAt)           | Sample the 3d mesh's points at a time.                                                                                                                                                                                                                 |
| [positionAt](#positionAt)       | Sample the 3d mesh's local position at a time.                                                                                                                                                                                                         |
| [rotationAt](#rotationAt)       | Sample the 3d mesh's local rotation at a time.                                                                                                                                                                                                         |
| [rotationFlip](#rotationFlip)   | Flip the rotation of a 3d mesh state.                                                                                                                                                                                                                  |
| [scaleAt](#scaleAt)             | Sample the 3d mesh's local scale at a time.                                                                                                                                                                                                            |
| [stateAt](#stateAt)             | Sample the 3d mesh's full sprite and mesh state at a time.                                                                                                                                                                                             |
| [texturePathAt](#texturePathAt) | Return the 3d mesh's active texture path at a time.                                                                                                                                                                                                    |
| [verticesAt](#verticesAt)       | Sample the 3d mesh's vertices at a time.                                                                                                                                                                                                               |

## additiveAt {#additiveAt}

Return whether the 3d mesh is additive at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.additiveAt(time);
```

```ts [WebAssembly]
const result = mesh3d.additiveAt(options);
```

```csharp [C#]
var result = mesh3d.AdditiveAt(time);
```

```java [Java]
var result = mesh3d.additiveAt(time);
```

```python [Python]
result = mesh3d.additive_at(time)
```

```go [Go]
result, _, err := mesh3d.AdditiveAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.additive_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.additive_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `boolean`: Return whether the 3d mesh is additive at a time.

## anchorAt {#anchorAt}

Sample the 3d mesh's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.anchorAt(time);
```

```ts [WebAssembly]
const result = mesh3d.anchorAt(options);
```

```csharp [C#]
var result = mesh3d.AnchorAt(time);
```

```java [Java]
var result = mesh3d.anchorAt(time);
```

```python [Python]
result = mesh3d.anchor_at(time)
```

```go [Go]
result, _, err := mesh3d.AnchorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.anchor_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d mesh's local anchor at a time.

## colorAt {#colorAt}

Sample the 3d mesh's color at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.colorAt(time);
```

```ts [WebAssembly]
const result = mesh3d.colorAt(options);
```

```csharp [C#]
var result = mesh3d.ColorAt(time);
```

```java [Java]
var result = mesh3d.colorAt(time);
```

```python [Python]
result = mesh3d.color_at(time)
```

```go [Go]
result, _, err := mesh3d.ColorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.color_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.color_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 3d mesh's color at a time.

## configure {#configure}

Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = mesh3d.configure();
```

```ts [WebAssembly]
const result = mesh3d.configure();
```

```csharp [C#]
var result = mesh3d.Configure();
```

```java [Java]
var result = mesh3d.configure();
```

```python [Python]
result = mesh3d.configure()
```

```go [Go]
result, _, err := mesh3d.Configure(ctx)
```

```rust [Rust]
let result = mesh3d.configure()?;
```

```cpp [C++]
auto result = mesh3d.configure();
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
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                                                              | [MeshFace](/reference/sdk/models/m#MeshFace)[]                     |          | The mesh faces.                                                                                                                                                                                                                           |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                                                      | map<string, `string`>                                              |          | Material name to sprite path.                                                                                                                                                                                                             |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Keyframe3](/reference/sdk/models/k#Keyframe3)[][]                 |          | The mesh point channels.                                                                                                                                                                                                                  |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)[]                       |          | The mesh vertices.                                                                                                                                                                                                                        |

**Returns** [Mesh3dInfo](/reference/sdk/models/m#Mesh3dInfo): Set the 3d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Return the 3d mesh's depth-of-field fallback information at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.dofAt(time);
```

```ts [WebAssembly]
const result = mesh3d.dofAt(options);
```

```csharp [C#]
var result = mesh3d.DofAt(time);
```

```java [Java]
var result = mesh3d.dofAt(time);
```

```python [Python]
result = mesh3d.dof_at(time)
```

```go [Go]
result, _, err := mesh3d.DofAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.dof_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.dof_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo): Return the 3d mesh's depth-of-field fallback information at a time.

## facesAt {#facesAt}

Return the 3d mesh's faces at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.facesAt(time);
```

```ts [WebAssembly]
const result = mesh3d.facesAt(options);
```

```csharp [C#]
var result = mesh3d.FacesAt(time);
```

```java [Java]
var result = mesh3d.facesAt(time);
```

```python [Python]
result = mesh3d.faces_at(time)
```

```go [Go]
result, _, err := mesh3d.FacesAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.faces_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.faces_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [MeshFacesResult](/reference/sdk/models/m#MeshFacesResult): Return the 3d mesh's faces at a time.

## info {#info}

Return the 3d mesh's identity, transform and geometry information.

::: code-group

```ts [TypeScript]
const result = mesh3d.info();
```

```ts [WebAssembly]
const result = mesh3d.info();
```

```csharp [C#]
var result = mesh3d.Info();
```

```java [Java]
var result = mesh3d.info();
```

```python [Python]
result = mesh3d.info()
```

```go [Go]
result, _, err := mesh3d.Info(ctx)
```

```rust [Rust]
let result = mesh3d.info()?;
```

```cpp [C++]
auto result = mesh3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [Mesh3dInfo](/reference/sdk/models/m#Mesh3dInfo): Return the 3d mesh's identity, transform and geometry information.

## lodAt {#lodAt}

Return the 3d mesh's level-of-detail fallback information at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.lodAt(time);
```

```ts [WebAssembly]
const result = mesh3d.lodAt(options);
```

```csharp [C#]
var result = mesh3d.LodAt(time);
```

```java [Java]
var result = mesh3d.lodAt(time);
```

```python [Python]
result = mesh3d.lod_at(time)
```

```go [Go]
result, _, err := mesh3d.LodAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.lod_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.lod_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo): Return the 3d mesh's level-of-detail fallback information at a time.

## materialsAt {#materialsAt}

Return the 3d mesh's material map at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.materialsAt(time);
```

```ts [WebAssembly]
const result = mesh3d.materialsAt(options);
```

```csharp [C#]
var result = mesh3d.MaterialsAt(time);
```

```java [Java]
var result = mesh3d.materialsAt(time);
```

```python [Python]
result = mesh3d.materials_at(time)
```

```go [Go]
result, _, err := mesh3d.MaterialsAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.materials_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.materials_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [MeshMaterialsResult](/reference/sdk/models/m#MeshMaterialsResult): Return the 3d mesh's material map at a time.

## opacityAt {#opacityAt}

Sample the 3d mesh's opacity at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.opacityAt(time);
```

```ts [WebAssembly]
const result = mesh3d.opacityAt(options);
```

```csharp [C#]
var result = mesh3d.OpacityAt(time);
```

```java [Java]
var result = mesh3d.opacityAt(time);
```

```python [Python]
result = mesh3d.opacity_at(time)
```

```go [Go]
result, _, err := mesh3d.OpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3d mesh's opacity at a time.

## pointsAt {#pointsAt}

Sample the 3d mesh's points at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.pointsAt(time);
```

```ts [WebAssembly]
const result = mesh3d.pointsAt(options);
```

```csharp [C#]
var result = mesh3d.PointsAt(time);
```

```java [Java]
var result = mesh3d.pointsAt(time);
```

```python [Python]
result = mesh3d.points_at(time)
```

```go [Go]
result, _, err := mesh3d.PointsAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.points_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.points_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): Sample the 3d mesh's points at a time.

## positionAt {#positionAt}

Sample the 3d mesh's local position at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.positionAt(time);
```

```ts [WebAssembly]
const result = mesh3d.positionAt(options);
```

```csharp [C#]
var result = mesh3d.PositionAt(time);
```

```java [Java]
var result = mesh3d.positionAt(time);
```

```python [Python]
result = mesh3d.position_at(time)
```

```go [Go]
result, _, err := mesh3d.PositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d mesh's local position at a time.

## rotationAt {#rotationAt}

Sample the 3d mesh's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.rotationAt(time);
```

```ts [WebAssembly]
const result = mesh3d.rotationAt(options);
```

```csharp [C#]
var result = mesh3d.RotationAt(time);
```

```java [Java]
var result = mesh3d.rotationAt(time);
```

```python [Python]
result = mesh3d.rotation_at(time)
```

```go [Go]
result, _, err := mesh3d.RotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d mesh's local rotation at a time.

## rotationFlip {#rotationFlip}

Flip the rotation of a 3d mesh state.

::: code-group

```ts [TypeScript]
const result = mesh3d.rotationFlip(state);
const result = mesh3d.rotationFlip(state, options);
```

```ts [WebAssembly]
const result = mesh3d.rotationFlip(options);
```

```csharp [C#]
var result = mesh3d.RotationFlip(state);
var result = mesh3d.RotationFlip(state, options);
```

```java [Java]
var result = mesh3d.rotationFlip(state);
var result = mesh3d.rotationFlip(state, options);
```

```python [Python]
result = mesh3d.rotation_flip(state)
result = mesh3d.rotation_flip(state, options)
```

```go [Go]
result, _, err := mesh3d.RotationFlip(ctx, options.Mesh3dRotationFlipOptions{State: state})
```

```rust [Rust]
let result = mesh3d.rotation_flip(Mesh3dRotationFlipOptions::new(state))?;
```

```cpp [C++]
auto result = mesh3d.rotation_flip(state);
auto result = mesh3d.rotation_flip(state, options);
```

:::

**Parameters** (the fields of `Mesh3dRotationFlipOptions`)

| Name                                                                          | Type                                                   | Required | Description                     |
| ----------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------- |
| `flip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flip` (C#, Go)   | `boolean` \| `null`                                    |          | Whether to negate the rotation. |
| `state` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `State` (C#, Go) | [Object3dState](/reference/sdk/models/o#Object3dState) | yes      | The state to update.            |

**Returns** [Object3dState](/reference/sdk/models/o#Object3dState): Flip the rotation of a 3d mesh state.

## scaleAt {#scaleAt}

Sample the 3d mesh's local scale at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.scaleAt(time);
```

```ts [WebAssembly]
const result = mesh3d.scaleAt(options);
```

```csharp [C#]
var result = mesh3d.ScaleAt(time);
```

```java [Java]
var result = mesh3d.scaleAt(time);
```

```python [Python]
result = mesh3d.scale_at(time)
```

```go [Go]
result, _, err := mesh3d.ScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d mesh's local scale at a time.

## stateAt {#stateAt}

Sample the 3d mesh's full sprite and mesh state at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.stateAt(time);
```

```ts [WebAssembly]
const result = mesh3d.stateAt(options);
```

```csharp [C#]
var result = mesh3d.StateAt(time);
```

```java [Java]
var result = mesh3d.stateAt(time);
```

```python [Python]
result = mesh3d.state_at(time)
```

```go [Go]
result, _, err := mesh3d.StateAt(ctx, options.Object3dStateOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.state_at(Object3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.state_at(time);
```

:::

**Parameters** (the fields of `Object3dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Mesh3dState](/reference/sdk/models/m#Mesh3dState): Sample the 3d mesh's full sprite and mesh state at a time.

## texturePathAt {#texturePathAt}

Return the 3d mesh's active texture path at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.texturePathAt(time);
```

```ts [WebAssembly]
const result = mesh3d.texturePathAt(options);
```

```csharp [C#]
var result = mesh3d.TexturePathAt(time);
```

```java [Java]
var result = mesh3d.texturePathAt(time);
```

```python [Python]
result = mesh3d.texture_path_at(time)
```

```go [Go]
result, _, err := mesh3d.TexturePathAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.texture_path_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `string`: Return the 3d mesh's active texture path at a time.

## verticesAt {#verticesAt}

Sample the 3d mesh's vertices at a time.

::: code-group

```ts [TypeScript]
const result = mesh3d.verticesAt(time);
```

```ts [WebAssembly]
const result = mesh3d.verticesAt(options);
```

```csharp [C#]
var result = mesh3d.VerticesAt(time);
```

```java [Java]
var result = mesh3d.verticesAt(time);
```

```python [Python]
result = mesh3d.vertices_at(time)
```

```go [Go]
result, _, err := mesh3d.VerticesAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh3d.vertices_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh3d.vertices_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3)[]: Sample the 3d mesh's vertices at a time.
