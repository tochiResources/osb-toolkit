---
title: Sprite3d
outline: [2]
---

# Sprite3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Node3d](/reference/sdk/classes/node3d) → [Object3d](/reference/sdk/classes/object3d).

Derived classes: [Animation3d](/reference/sdk/classes/animation3d), [Line3d](/reference/sdk/classes/line3d), [Mesh3d](/reference/sdk/classes/mesh3d), [Triangle3d](/reference/sdk/classes/triangle3d).

| Method                              | Summary                                                                                                                                                                                                                                     |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [additive](#additive)               | Apply an additive-blend command to the 3d sprite.                                                                                                                                                                                           |
| [additiveAt](#additiveAt)           | Return whether the 3d sprite is additive at a time.                                                                                                                                                                                         |
| [anchorAt](#anchorAt)               | Sample the 3d sprite's local anchor at a time.                                                                                                                                                                                              |
| [colorAt](#colorAt)                 | Sample the 3d sprite's color at a time.                                                                                                                                                                                                     |
| [configure](#configure)             | Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                     | Return the 3d sprite's depth-of-field fallback information at a time.                                                                                                                                                                       |
| [info](#info)                       | Return the 3d sprite's identity, transform, texture and fallback information.                                                                                                                                                               |
| [lodAt](#lodAt)                     | Return the 3d sprite's level-of-detail fallback information at a time.                                                                                                                                                                      |
| [opacityAt](#opacityAt)             | Sample the 3d sprite's opacity at a time.                                                                                                                                                                                                   |
| [positionAt](#positionAt)           | Sample the 3d sprite's local position at a time.                                                                                                                                                                                            |
| [rotationAt](#rotationAt)           | Sample the 3d sprite's local rotation at a time.                                                                                                                                                                                            |
| [scaleAt](#scaleAt)                 | Sample the 3d sprite's local scale at a time.                                                                                                                                                                                               |
| [stateAt](#stateAt)                 | Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.                                                                                                                                             |
| [texturePathAt](#texturePathAt)     | Return the 3d sprite's active texture path at a time.                                                                                                                                                                                       |
| [worldColorAt](#worldColorAt)       | Sample the 3d sprite's world color at a time.                                                                                                                                                                                               |
| [worldOpacityAt](#worldOpacityAt)   | Sample the 3d sprite's world opacity at a time.                                                                                                                                                                                             |
| [worldPositionAt](#worldPositionAt) | Sample the 3d sprite's world position at a time.                                                                                                                                                                                            |
| [worldRotationAt](#worldRotationAt) | Sample the 3d sprite's world rotation at a time.                                                                                                                                                                                            |
| [worldScaleAt](#worldScaleAt)       | Sample the 3d sprite's world scale at a time.                                                                                                                                                                                               |
| [writeOsb](#writeOsb)               | Write the 3d sprite as .osb text.                                                                                                                                                                                                           |

## additive {#additive}

Apply an additive-blend command to the 3d sprite.

::: code-group

```ts [TypeScript]
sprite3d.additive(time);
sprite3d.additive(startTime, endTime);
```

```ts [WebAssembly]
sprite3d.additive(options);
```

```csharp [C#]
sprite3d.Additive(time);
sprite3d.Additive(startTime, endTime);
```

```java [Java]
sprite3d.additive(time);
sprite3d.additive(startTime, endTime);
```

```python [Python]
sprite3d.additive(time)
sprite3d.additive(startTime, endTime)
```

```go [Go]
_, err := sprite3d.Additive(ctx, options.Object3dAdditiveOptions{})
```

```rust [Rust]
sprite3d.additive(Object3dAdditiveOptions::default())?;
```

```cpp [C++]
sprite3d.additive(time);
sprite3d.additive(start_time, end_time);
```

:::

**Parameters** (the fields of `Object3dAdditiveOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                   | `boolean` \| `null`                                    |          | Whether additive blending is enabled.   |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D sprite to update.                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The command start time in milliseconds. |

**Returns** nothing.

## additiveAt {#additiveAt}

Return whether the 3d sprite is additive at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.additiveAt(time);
```

```ts [WebAssembly]
const result = sprite3d.additiveAt(options);
```

```csharp [C#]
var result = sprite3d.AdditiveAt(time);
```

```java [Java]
var result = sprite3d.additiveAt(time);
```

```python [Python]
result = sprite3d.additive_at(time)
```

```go [Go]
result, _, err := sprite3d.AdditiveAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.additive_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.additive_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `boolean`: Return whether the 3d sprite is additive at a time.

## anchorAt {#anchorAt}

Sample the 3d sprite's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.anchorAt(time);
```

```ts [WebAssembly]
const result = sprite3d.anchorAt(options);
```

```csharp [C#]
var result = sprite3d.AnchorAt(time);
```

```java [Java]
var result = sprite3d.anchorAt(time);
```

```python [Python]
result = sprite3d.anchor_at(time)
```

```go [Go]
result, _, err := sprite3d.AnchorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.anchor_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d sprite's local anchor at a time.

## colorAt {#colorAt}

Sample the 3d sprite's color at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.colorAt(time);
```

```ts [WebAssembly]
const result = sprite3d.colorAt(options);
```

```csharp [C#]
var result = sprite3d.ColorAt(time);
```

```java [Java]
var result = sprite3d.colorAt(time);
```

```python [Python]
result = sprite3d.color_at(time)
```

```go [Go]
result, _, err := sprite3d.ColorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.color_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.color_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 3d sprite's color at a time.

## configure {#configure}

Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = sprite3d.configure();
```

```ts [WebAssembly]
const result = sprite3d.configure();
```

```csharp [C#]
var result = sprite3d.Configure();
```

```java [Java]
var result = sprite3d.configure();
```

```python [Python]
result = sprite3d.configure()
```

```go [Go]
result, _, err := sprite3d.Configure(ctx)
```

```rust [Rust]
let result = sprite3d.configure()?;
```

```cpp [C++]
auto result = sprite3d.configure();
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

**Returns** [Sprite3dInfo](/reference/sdk/models/s#Sprite3dInfo): Set the 3d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Return the 3d sprite's depth-of-field fallback information at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.dofAt(time);
```

```ts [WebAssembly]
const result = sprite3d.dofAt(options);
```

```csharp [C#]
var result = sprite3d.DofAt(time);
```

```java [Java]
var result = sprite3d.dofAt(time);
```

```python [Python]
result = sprite3d.dof_at(time)
```

```go [Go]
result, _, err := sprite3d.DofAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.dof_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.dof_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo): Return the 3d sprite's depth-of-field fallback information at a time.

## info {#info}

Return the 3d sprite's identity, transform, texture and fallback information.

::: code-group

```ts [TypeScript]
const result = sprite3d.info();
```

```ts [WebAssembly]
const result = sprite3d.info();
```

```csharp [C#]
var result = sprite3d.Info();
```

```java [Java]
var result = sprite3d.info();
```

```python [Python]
result = sprite3d.info()
```

```go [Go]
result, _, err := sprite3d.Info(ctx)
```

```rust [Rust]
let result = sprite3d.info()?;
```

```cpp [C++]
auto result = sprite3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [Sprite3dInfo](/reference/sdk/models/s#Sprite3dInfo): Return the 3d sprite's identity, transform, texture and fallback information.

## lodAt {#lodAt}

Return the 3d sprite's level-of-detail fallback information at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.lodAt(time);
```

```ts [WebAssembly]
const result = sprite3d.lodAt(options);
```

```csharp [C#]
var result = sprite3d.LodAt(time);
```

```java [Java]
var result = sprite3d.lodAt(time);
```

```python [Python]
result = sprite3d.lod_at(time)
```

```go [Go]
result, _, err := sprite3d.LodAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.lod_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.lod_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo): Return the 3d sprite's level-of-detail fallback information at a time.

## opacityAt {#opacityAt}

Sample the 3d sprite's opacity at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.opacityAt(time);
```

```ts [WebAssembly]
const result = sprite3d.opacityAt(options);
```

```csharp [C#]
var result = sprite3d.OpacityAt(time);
```

```java [Java]
var result = sprite3d.opacityAt(time);
```

```python [Python]
result = sprite3d.opacity_at(time)
```

```go [Go]
result, _, err := sprite3d.OpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3d sprite's opacity at a time.

## positionAt {#positionAt}

Sample the 3d sprite's local position at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.positionAt(time);
```

```ts [WebAssembly]
const result = sprite3d.positionAt(options);
```

```csharp [C#]
var result = sprite3d.PositionAt(time);
```

```java [Java]
var result = sprite3d.positionAt(time);
```

```python [Python]
result = sprite3d.position_at(time)
```

```go [Go]
result, _, err := sprite3d.PositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d sprite's local position at a time.

## rotationAt {#rotationAt}

Sample the 3d sprite's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.rotationAt(time);
```

```ts [WebAssembly]
const result = sprite3d.rotationAt(options);
```

```csharp [C#]
var result = sprite3d.RotationAt(time);
```

```java [Java]
var result = sprite3d.rotationAt(time);
```

```python [Python]
result = sprite3d.rotation_at(time)
```

```go [Go]
result, _, err := sprite3d.RotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d sprite's local rotation at a time.

## scaleAt {#scaleAt}

Sample the 3d sprite's local scale at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.scaleAt(time);
```

```ts [WebAssembly]
const result = sprite3d.scaleAt(options);
```

```csharp [C#]
var result = sprite3d.ScaleAt(time);
```

```java [Java]
var result = sprite3d.scaleAt(time);
```

```python [Python]
result = sprite3d.scale_at(time)
```

```go [Go]
result, _, err := sprite3d.ScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d sprite's local scale at a time.

## stateAt {#stateAt}

Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.stateAt(time);
```

```ts [WebAssembly]
const result = sprite3d.stateAt(options);
```

```csharp [C#]
var result = sprite3d.StateAt(time);
```

```java [Java]
var result = sprite3d.stateAt(time);
```

```python [Python]
result = sprite3d.state_at(time)
```

```go [Go]
result, _, err := sprite3d.StateAt(ctx, options.Object3dStateOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.state_at(Object3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.state_at(time);
```

:::

**Parameters** (the fields of `Object3dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Sprite3dState](/reference/sdk/models/s#Sprite3dState): Sample the 3d sprite's full state including texture, additive, animation DOF and LOD at a time.

## texturePathAt {#texturePathAt}

Return the 3d sprite's active texture path at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.texturePathAt(time);
```

```ts [WebAssembly]
const result = sprite3d.texturePathAt(options);
```

```csharp [C#]
var result = sprite3d.TexturePathAt(time);
```

```java [Java]
var result = sprite3d.texturePathAt(time);
```

```python [Python]
result = sprite3d.texture_path_at(time)
```

```go [Go]
result, _, err := sprite3d.TexturePathAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.texture_path_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `string`: Return the 3d sprite's active texture path at a time.

## worldColorAt {#worldColorAt}

Sample the 3d sprite's world color at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.worldColorAt(time);
```

```ts [WebAssembly]
const result = sprite3d.worldColorAt(options);
```

```csharp [C#]
var result = sprite3d.WorldColorAt(time);
```

```java [Java]
var result = sprite3d.worldColorAt(time);
```

```python [Python]
result = sprite3d.world_color_at(time)
```

```go [Go]
result, _, err := sprite3d.WorldColorAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.world_color_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.world_color_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 3d sprite's world color at a time.

## worldOpacityAt {#worldOpacityAt}

Sample the 3d sprite's world opacity at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.worldOpacityAt(time);
```

```ts [WebAssembly]
const result = sprite3d.worldOpacityAt(options);
```

```csharp [C#]
var result = sprite3d.WorldOpacityAt(time);
```

```java [Java]
var result = sprite3d.worldOpacityAt(time);
```

```python [Python]
result = sprite3d.world_opacity_at(time)
```

```go [Go]
result, _, err := sprite3d.WorldOpacityAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.world_opacity_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.world_opacity_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 3d sprite's world opacity at a time.

## worldPositionAt {#worldPositionAt}

Sample the 3d sprite's world position at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.worldPositionAt(time);
```

```ts [WebAssembly]
const result = sprite3d.worldPositionAt(options);
```

```csharp [C#]
var result = sprite3d.WorldPositionAt(time);
```

```java [Java]
var result = sprite3d.worldPositionAt(time);
```

```python [Python]
result = sprite3d.world_position_at(time)
```

```go [Go]
result, _, err := sprite3d.WorldPositionAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.world_position_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.world_position_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d sprite's world position at a time.

## worldRotationAt {#worldRotationAt}

Sample the 3d sprite's world rotation at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.worldRotationAt(time);
```

```ts [WebAssembly]
const result = sprite3d.worldRotationAt(options);
```

```csharp [C#]
var result = sprite3d.WorldRotationAt(time);
```

```java [Java]
var result = sprite3d.worldRotationAt(time);
```

```python [Python]
result = sprite3d.world_rotation_at(time)
```

```go [Go]
result, _, err := sprite3d.WorldRotationAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.world_rotation_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.world_rotation_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d sprite's world rotation at a time.

## worldScaleAt {#worldScaleAt}

Sample the 3d sprite's world scale at a time.

::: code-group

```ts [TypeScript]
const result = sprite3d.worldScaleAt(time);
```

```ts [WebAssembly]
const result = sprite3d.worldScaleAt(options);
```

```csharp [C#]
var result = sprite3d.WorldScaleAt(time);
```

```java [Java]
var result = sprite3d.worldScaleAt(time);
```

```python [Python]
result = sprite3d.world_scale_at(time)
```

```go [Go]
result, _, err := sprite3d.WorldScaleAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite3d.world_scale_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite3d.world_scale_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector3](/reference/sdk/models/v#Vector3): Sample the 3d sprite's world scale at a time.

## writeOsb {#writeOsb}

Write the 3d sprite as .osb text.

::: code-group

```ts [TypeScript]
const result = sprite3d.writeOsb();
const result = sprite3d.writeOsb(exportSettings);
```

```ts [WebAssembly]
const result = sprite3d.writeOsb(options);
```

```csharp [C#]
var result = sprite3d.WriteOsb();
var result = sprite3d.WriteOsb(exportSettings);
```

```java [Java]
var result = sprite3d.writeOsb();
var result = sprite3d.writeOsb(exportSettings);
```

```python [Python]
result = sprite3d.write_osb()
result = sprite3d.write_osb(exportSettings)
```

```go [Go]
result, _, err := sprite3d.WriteOsb(ctx, options.Object3dWriteOsbOptions{})
```

```rust [Rust]
let result = sprite3d.write_osb(Object3dWriteOsbOptions::default())?;
```

```cpp [C++]
auto result = sprite3d.write_osb();
auto result = sprite3d.write_osb(export_settings);
```

:::

**Parameters** (the fields of `Object3dWriteOsbOptions`)

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                      | [Object3d](/reference/sdk/models/o#Object3d) \| `null`             |          | The 3D object to write.          |

**Returns** `string`: Write the 3d sprite as .osb text.
