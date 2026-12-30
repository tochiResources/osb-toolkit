---
title: Mesh2d
outline: [2]
---

# Mesh2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Sprite2d](/reference/sdk/classes/sprite2d) → [Node2d](/reference/sdk/classes/node2d) → [Object2d](/reference/sdk/classes/object2d).

| Method                          | Summary                                                                                                                                                                                                                                                |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [additiveAt](#additiveAt)       | Return whether the 2d mesh is additive at a time.                                                                                                                                                                                                      |
| [anchorAt](#anchorAt)           | Sample the 2d mesh's local anchor at a time.                                                                                                                                                                                                           |
| [colorAt](#colorAt)             | Sample the 2d mesh's color at a time.                                                                                                                                                                                                                  |
| [configure](#configure)         | Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                 | Return the 2d mesh's depth-of-field fallback information at a time.                                                                                                                                                                                    |
| [facesAt](#facesAt)             | Return the 2d mesh's faces at a time.                                                                                                                                                                                                                  |
| [info](#info)                   | Return the 2d mesh's identity, transform and geometry information.                                                                                                                                                                                     |
| [lodAt](#lodAt)                 | Return the 2d mesh's level-of-detail fallback information at a time.                                                                                                                                                                                   |
| [materialsAt](#materialsAt)     | Return the 2d mesh's material map at a time.                                                                                                                                                                                                           |
| [opacityAt](#opacityAt)         | Sample the 2d mesh's opacity at a time.                                                                                                                                                                                                                |
| [pointsAt](#pointsAt)           | Sample the 2d mesh's points at a time.                                                                                                                                                                                                                 |
| [positionAt](#positionAt)       | Sample the 2d mesh's local position at a time.                                                                                                                                                                                                         |
| [rotationAt](#rotationAt)       | Sample the 2d mesh's local rotation at a time.                                                                                                                                                                                                         |
| [rotationFlip](#rotationFlip)   | Flip the rotation of a 2d mesh state.                                                                                                                                                                                                                  |
| [scaleAt](#scaleAt)             | Sample the 2d mesh's local scale at a time.                                                                                                                                                                                                            |
| [stateAt](#stateAt)             | Sample the 2d mesh's full sprite and mesh state at a time.                                                                                                                                                                                             |
| [texturePathAt](#texturePathAt) | Return the 2d mesh's active texture path at a time.                                                                                                                                                                                                    |
| [verticesAt](#verticesAt)       | Sample the 2d mesh's vertices at a time.                                                                                                                                                                                                               |

## additiveAt {#additiveAt}

Return whether the 2d mesh is additive at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.additiveAt(time);
```

```ts [WebAssembly]
const result = mesh2d.additiveAt(options);
```

```csharp [C#]
var result = mesh2d.AdditiveAt(time);
```

```java [Java]
var result = mesh2d.additiveAt(time);
```

```python [Python]
result = mesh2d.additive_at(time)
```

```go [Go]
result, _, err := mesh2d.AdditiveAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.additive_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.additive_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `boolean`: Return whether the 2d mesh is additive at a time.

## anchorAt {#anchorAt}

Sample the 2d mesh's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.anchorAt(time);
```

```ts [WebAssembly]
const result = mesh2d.anchorAt(options);
```

```csharp [C#]
var result = mesh2d.AnchorAt(time);
```

```java [Java]
var result = mesh2d.anchorAt(time);
```

```python [Python]
result = mesh2d.anchor_at(time)
```

```go [Go]
result, _, err := mesh2d.AnchorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.anchor_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d mesh's local anchor at a time.

## colorAt {#colorAt}

Sample the 2d mesh's color at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.colorAt(time);
```

```ts [WebAssembly]
const result = mesh2d.colorAt(options);
```

```csharp [C#]
var result = mesh2d.ColorAt(time);
```

```java [Java]
var result = mesh2d.colorAt(time);
```

```python [Python]
result = mesh2d.color_at(time)
```

```go [Go]
result, _, err := mesh2d.ColorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.color_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.color_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2d mesh's color at a time.

## configure {#configure}

Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = mesh2d.configure();
```

```ts [WebAssembly]
const result = mesh2d.configure();
```

```csharp [C#]
var result = mesh2d.Configure();
```

```java [Java]
var result = mesh2d.configure();
```

```python [Python]
result = mesh2d.configure()
```

```go [Go]
result, _, err := mesh2d.Configure(ctx)
```

```rust [Rust]
let result = mesh2d.configure()?;
```

```cpp [C++]
auto result = mesh2d.configure();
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
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string` \| `null`                                                 |          | The sprite texture path.                                                                                                                                                                                                                  |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                               |          | The texture size used for scale conversion.                                                                                                                                                                                               |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                                                              | [MeshFace](/reference/sdk/models/m#MeshFace)[]                     |          | The mesh faces.                                                                                                                                                                                                                           |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                                                      | map<string, `string`>                                              |          | Material name to sprite path.                                                                                                                                                                                                             |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                            | [Channel2d](/reference/sdk/models/c#Channel2d)[]                   |          | The mesh point channels.                                                                                                                                                                                                                  |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2)[]                       |          | The mesh vertices.                                                                                                                                                                                                                        |

**Returns** [Mesh2dInfo](/reference/sdk/models/m#Mesh2dInfo): Set the 2d mesh's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Return the 2d mesh's depth-of-field fallback information at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.dofAt(time);
```

```ts [WebAssembly]
const result = mesh2d.dofAt(options);
```

```csharp [C#]
var result = mesh2d.DofAt(time);
```

```java [Java]
var result = mesh2d.dofAt(time);
```

```python [Python]
result = mesh2d.dof_at(time)
```

```go [Go]
result, _, err := mesh2d.DofAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.dof_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.dof_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo): Return the 2d mesh's depth-of-field fallback information at a time.

## facesAt {#facesAt}

Return the 2d mesh's faces at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.facesAt(time);
```

```ts [WebAssembly]
const result = mesh2d.facesAt(options);
```

```csharp [C#]
var result = mesh2d.FacesAt(time);
```

```java [Java]
var result = mesh2d.facesAt(time);
```

```python [Python]
result = mesh2d.faces_at(time)
```

```go [Go]
result, _, err := mesh2d.FacesAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.faces_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.faces_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [MeshFacesResult](/reference/sdk/models/m#MeshFacesResult): Return the 2d mesh's faces at a time.

## info {#info}

Return the 2d mesh's identity, transform and geometry information.

::: code-group

```ts [TypeScript]
const result = mesh2d.info();
```

```ts [WebAssembly]
const result = mesh2d.info();
```

```csharp [C#]
var result = mesh2d.Info();
```

```java [Java]
var result = mesh2d.info();
```

```python [Python]
result = mesh2d.info()
```

```go [Go]
result, _, err := mesh2d.Info(ctx)
```

```rust [Rust]
let result = mesh2d.info()?;
```

```cpp [C++]
auto result = mesh2d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

**Returns** [Mesh2dInfo](/reference/sdk/models/m#Mesh2dInfo): Return the 2d mesh's identity, transform and geometry information.

## lodAt {#lodAt}

Return the 2d mesh's level-of-detail fallback information at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.lodAt(time);
```

```ts [WebAssembly]
const result = mesh2d.lodAt(options);
```

```csharp [C#]
var result = mesh2d.LodAt(time);
```

```java [Java]
var result = mesh2d.lodAt(time);
```

```python [Python]
result = mesh2d.lod_at(time)
```

```go [Go]
result, _, err := mesh2d.LodAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.lod_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.lod_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo): Return the 2d mesh's level-of-detail fallback information at a time.

## materialsAt {#materialsAt}

Return the 2d mesh's material map at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.materialsAt(time);
```

```ts [WebAssembly]
const result = mesh2d.materialsAt(options);
```

```csharp [C#]
var result = mesh2d.MaterialsAt(time);
```

```java [Java]
var result = mesh2d.materialsAt(time);
```

```python [Python]
result = mesh2d.materials_at(time)
```

```go [Go]
result, _, err := mesh2d.MaterialsAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.materials_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.materials_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [MeshMaterialsResult](/reference/sdk/models/m#MeshMaterialsResult): Return the 2d mesh's material map at a time.

## opacityAt {#opacityAt}

Sample the 2d mesh's opacity at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.opacityAt(time);
```

```ts [WebAssembly]
const result = mesh2d.opacityAt(options);
```

```csharp [C#]
var result = mesh2d.OpacityAt(time);
```

```java [Java]
var result = mesh2d.opacityAt(time);
```

```python [Python]
result = mesh2d.opacity_at(time)
```

```go [Go]
result, _, err := mesh2d.OpacityAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.opacity_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d mesh's opacity at a time.

## pointsAt {#pointsAt}

Sample the 2d mesh's points at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.pointsAt(time);
```

```ts [WebAssembly]
const result = mesh2d.pointsAt(options);
```

```csharp [C#]
var result = mesh2d.PointsAt(time);
```

```java [Java]
var result = mesh2d.pointsAt(time);
```

```python [Python]
result = mesh2d.points_at(time)
```

```go [Go]
result, _, err := mesh2d.PointsAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.points_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.points_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): Sample the 2d mesh's points at a time.

## positionAt {#positionAt}

Sample the 2d mesh's local position at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.positionAt(time);
```

```ts [WebAssembly]
const result = mesh2d.positionAt(options);
```

```csharp [C#]
var result = mesh2d.PositionAt(time);
```

```java [Java]
var result = mesh2d.positionAt(time);
```

```python [Python]
result = mesh2d.position_at(time)
```

```go [Go]
result, _, err := mesh2d.PositionAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.position_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.position_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d mesh's local position at a time.

## rotationAt {#rotationAt}

Sample the 2d mesh's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.rotationAt(time);
```

```ts [WebAssembly]
const result = mesh2d.rotationAt(options);
```

```csharp [C#]
var result = mesh2d.RotationAt(time);
```

```java [Java]
var result = mesh2d.rotationAt(time);
```

```python [Python]
result = mesh2d.rotation_at(time)
```

```go [Go]
result, _, err := mesh2d.RotationAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.rotation_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d mesh's local rotation at a time.

## rotationFlip {#rotationFlip}

Flip the rotation of a 2d mesh state.

::: code-group

```ts [TypeScript]
const result = mesh2d.rotationFlip(state);
const result = mesh2d.rotationFlip(state, options);
```

```ts [WebAssembly]
const result = mesh2d.rotationFlip(options);
```

```csharp [C#]
var result = mesh2d.RotationFlip(state);
var result = mesh2d.RotationFlip(state, options);
```

```java [Java]
var result = mesh2d.rotationFlip(state);
var result = mesh2d.rotationFlip(state, options);
```

```python [Python]
result = mesh2d.rotation_flip(state)
result = mesh2d.rotation_flip(state, options)
```

```go [Go]
result, _, err := mesh2d.RotationFlip(ctx, options.Mesh2dRotationFlipOptions{State: state})
```

```rust [Rust]
let result = mesh2d.rotation_flip(Mesh2dRotationFlipOptions::new(state))?;
```

```cpp [C++]
auto result = mesh2d.rotation_flip(state);
auto result = mesh2d.rotation_flip(state, options);
```

:::

**Parameters** (the fields of `Mesh2dRotationFlipOptions`)

| Name                                                                          | Type                                                   | Required | Description                     |
| ----------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------- |
| `flip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flip` (C#, Go)   | `boolean` \| `null`                                    |          | Whether to negate the rotation. |
| `state` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `State` (C#, Go) | [Object2dState](/reference/sdk/models/o#Object2dState) | yes      | The state to update.            |

**Returns** [Object2dState](/reference/sdk/models/o#Object2dState): Flip the rotation of a 2d mesh state.

## scaleAt {#scaleAt}

Sample the 2d mesh's local scale at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.scaleAt(time);
```

```ts [WebAssembly]
const result = mesh2d.scaleAt(options);
```

```csharp [C#]
var result = mesh2d.ScaleAt(time);
```

```java [Java]
var result = mesh2d.scaleAt(time);
```

```python [Python]
result = mesh2d.scale_at(time)
```

```go [Go]
result, _, err := mesh2d.ScaleAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.scale_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.scale_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d mesh's local scale at a time.

## stateAt {#stateAt}

Sample the 2d mesh's full sprite and mesh state at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.stateAt(time);
```

```ts [WebAssembly]
const result = mesh2d.stateAt(options);
```

```csharp [C#]
var result = mesh2d.StateAt(time);
```

```java [Java]
var result = mesh2d.stateAt(time);
```

```python [Python]
result = mesh2d.state_at(time)
```

```go [Go]
result, _, err := mesh2d.StateAt(ctx, options.Object2dStateOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.state_at(Object2dStateOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.state_at(time);
```

:::

**Parameters** (the fields of `Object2dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Mesh2dState](/reference/sdk/models/m#Mesh2dState): Sample the 2d mesh's full sprite and mesh state at a time.

## texturePathAt {#texturePathAt}

Return the 2d mesh's active texture path at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.texturePathAt(time);
```

```ts [WebAssembly]
const result = mesh2d.texturePathAt(options);
```

```csharp [C#]
var result = mesh2d.TexturePathAt(time);
```

```java [Java]
var result = mesh2d.texturePathAt(time);
```

```python [Python]
result = mesh2d.texture_path_at(time)
```

```go [Go]
result, _, err := mesh2d.TexturePathAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.texture_path_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `string`: Return the 2d mesh's active texture path at a time.

## verticesAt {#verticesAt}

Sample the 2d mesh's vertices at a time.

::: code-group

```ts [TypeScript]
const result = mesh2d.verticesAt(time);
```

```ts [WebAssembly]
const result = mesh2d.verticesAt(options);
```

```csharp [C#]
var result = mesh2d.VerticesAt(time);
```

```java [Java]
var result = mesh2d.verticesAt(time);
```

```python [Python]
result = mesh2d.vertices_at(time)
```

```go [Go]
result, _, err := mesh2d.VerticesAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = mesh2d.vertices_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = mesh2d.vertices_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [PointListResult](/reference/sdk/models/p#PointListResult): Sample the 2d mesh's vertices at a time.
