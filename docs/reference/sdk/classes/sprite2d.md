---
title: Sprite2d
outline: [2]
---

# Sprite2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Node2d](/reference/sdk/classes/node2d) → [Object2d](/reference/sdk/classes/object2d).

Derived classes: [Animation2d](/reference/sdk/classes/animation2d), [Line2d](/reference/sdk/classes/line2d), [Mesh2d](/reference/sdk/classes/mesh2d), [Triangle2d](/reference/sdk/classes/triangle2d).

| Method                              | Summary                                                                                                                                                                                                                                     |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [additive](#additive)               | Apply an additive-blend command to the 2d sprite.                                                                                                                                                                                           |
| [additiveAt](#additiveAt)           | Return whether the 2d sprite is additive at a time.                                                                                                                                                                                         |
| [anchorAt](#anchorAt)               | Sample the 2d sprite's local anchor at a time.                                                                                                                                                                                              |
| [colorAt](#colorAt)                 | Sample the 2d sprite's color at a time.                                                                                                                                                                                                     |
| [configure](#configure)             | Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                     | Return the 2d sprite's depth-of-field fallback information at a time.                                                                                                                                                                       |
| [info](#info)                       | Return the 2d sprite's identity, transform, texture and fallback information.                                                                                                                                                               |
| [lodAt](#lodAt)                     | Return the 2d sprite's level-of-detail fallback information at a time.                                                                                                                                                                      |
| [opacityAt](#opacityAt)             | Sample the 2d sprite's opacity at a time.                                                                                                                                                                                                   |
| [positionAt](#positionAt)           | Sample the 2d sprite's local position at a time.                                                                                                                                                                                            |
| [rotationAt](#rotationAt)           | Sample the 2d sprite's local rotation at a time.                                                                                                                                                                                            |
| [scaleAt](#scaleAt)                 | Sample the 2d sprite's local scale at a time.                                                                                                                                                                                               |
| [stateAt](#stateAt)                 | Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.                                                                                                                                             |
| [texturePathAt](#texturePathAt)     | Return the 2d sprite's active texture path at a time.                                                                                                                                                                                       |
| [worldColorAt](#worldColorAt)       | Sample the 2d sprite's world color at a time.                                                                                                                                                                                               |
| [worldOpacityAt](#worldOpacityAt)   | Sample the 2d sprite's world opacity at a time.                                                                                                                                                                                             |
| [worldPositionAt](#worldPositionAt) | Sample the 2d sprite's world position at a time.                                                                                                                                                                                            |
| [worldRotationAt](#worldRotationAt) | Sample the 2d sprite's world rotation at a time.                                                                                                                                                                                            |
| [worldScaleAt](#worldScaleAt)       | Sample the 2d sprite's world scale at a time.                                                                                                                                                                                               |
| [writeOsb](#writeOsb)               | Write the 2d sprite as .osb text.                                                                                                                                                                                                           |

## additive {#additive}

Apply an additive-blend command to the 2d sprite.

::: code-group

```ts [TypeScript]
sprite2d.additive(time);
sprite2d.additive(startTime, endTime);
```

```ts [WebAssembly]
sprite2d.additive(options);
```

```csharp [C#]
sprite2d.Additive(time);
sprite2d.Additive(startTime, endTime);
```

```java [Java]
sprite2d.additive(time);
sprite2d.additive(startTime, endTime);
```

```python [Python]
sprite2d.additive(time)
sprite2d.additive(startTime, endTime)
```

```go [Go]
_, err := sprite2d.Additive(ctx, options.Object2dAdditiveOptions{})
```

```rust [Rust]
sprite2d.additive(Object2dAdditiveOptions::default())?;
```

```cpp [C++]
sprite2d.additive(time);
sprite2d.additive(start_time, end_time);
```

:::

**Parameters** (the fields of `Object2dAdditiveOptions`)

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                   | `boolean` \| `null`                                    |          | Whether additive blending is enabled.   |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D sprite to update.                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The command start time in milliseconds. |

**Returns** nothing.

## additiveAt {#additiveAt}

Return whether the 2d sprite is additive at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.additiveAt(time);
```

```ts [WebAssembly]
const result = sprite2d.additiveAt(options);
```

```csharp [C#]
var result = sprite2d.AdditiveAt(time);
```

```java [Java]
var result = sprite2d.additiveAt(time);
```

```python [Python]
result = sprite2d.additive_at(time)
```

```go [Go]
result, _, err := sprite2d.AdditiveAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.additive_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.additive_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `boolean`: Return whether the 2d sprite is additive at a time.

## anchorAt {#anchorAt}

Sample the 2d sprite's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.anchorAt(time);
```

```ts [WebAssembly]
const result = sprite2d.anchorAt(options);
```

```csharp [C#]
var result = sprite2d.AnchorAt(time);
```

```java [Java]
var result = sprite2d.anchorAt(time);
```

```python [Python]
result = sprite2d.anchor_at(time)
```

```go [Go]
result, _, err := sprite2d.AnchorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.anchor_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d sprite's local anchor at a time.

## colorAt {#colorAt}

Sample the 2d sprite's color at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.colorAt(time);
```

```ts [WebAssembly]
const result = sprite2d.colorAt(options);
```

```csharp [C#]
var result = sprite2d.ColorAt(time);
```

```java [Java]
var result = sprite2d.colorAt(time);
```

```python [Python]
result = sprite2d.color_at(time)
```

```go [Go]
result, _, err := sprite2d.ColorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.color_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.color_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2d sprite's color at a time.

## configure {#configure}

Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = sprite2d.configure();
```

```ts [WebAssembly]
const result = sprite2d.configure();
```

```csharp [C#]
var result = sprite2d.Configure();
```

```java [Java]
var result = sprite2d.configure();
```

```python [Python]
result = sprite2d.configure()
```

```go [Go]
result, _, err := sprite2d.Configure(ctx)
```

```rust [Rust]
let result = sprite2d.configure()?;
```

```cpp [C++]
auto result = sprite2d.configure();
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

**Returns** [Sprite2dInfo](/reference/sdk/models/s#Sprite2dInfo): Set the 2d sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Return the 2d sprite's depth-of-field fallback information at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.dofAt(time);
```

```ts [WebAssembly]
const result = sprite2d.dofAt(options);
```

```csharp [C#]
var result = sprite2d.DofAt(time);
```

```java [Java]
var result = sprite2d.dofAt(time);
```

```python [Python]
result = sprite2d.dof_at(time)
```

```go [Go]
result, _, err := sprite2d.DofAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.dof_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.dof_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo): Return the 2d sprite's depth-of-field fallback information at a time.

## info {#info}

Return the 2d sprite's identity, transform, texture and fallback information.

::: code-group

```ts [TypeScript]
const result = sprite2d.info();
```

```ts [WebAssembly]
const result = sprite2d.info();
```

```csharp [C#]
var result = sprite2d.Info();
```

```java [Java]
var result = sprite2d.info();
```

```python [Python]
result = sprite2d.info()
```

```go [Go]
result, _, err := sprite2d.Info(ctx)
```

```rust [Rust]
let result = sprite2d.info()?;
```

```cpp [C++]
auto result = sprite2d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

**Returns** [Sprite2dInfo](/reference/sdk/models/s#Sprite2dInfo): Return the 2d sprite's identity, transform, texture and fallback information.

## lodAt {#lodAt}

Return the 2d sprite's level-of-detail fallback information at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.lodAt(time);
```

```ts [WebAssembly]
const result = sprite2d.lodAt(options);
```

```csharp [C#]
var result = sprite2d.LodAt(time);
```

```java [Java]
var result = sprite2d.lodAt(time);
```

```python [Python]
result = sprite2d.lod_at(time)
```

```go [Go]
result, _, err := sprite2d.LodAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.lod_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.lod_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo): Return the 2d sprite's level-of-detail fallback information at a time.

## opacityAt {#opacityAt}

Sample the 2d sprite's opacity at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.opacityAt(time);
```

```ts [WebAssembly]
const result = sprite2d.opacityAt(options);
```

```csharp [C#]
var result = sprite2d.OpacityAt(time);
```

```java [Java]
var result = sprite2d.opacityAt(time);
```

```python [Python]
result = sprite2d.opacity_at(time)
```

```go [Go]
result, _, err := sprite2d.OpacityAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.opacity_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d sprite's opacity at a time.

## positionAt {#positionAt}

Sample the 2d sprite's local position at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.positionAt(time);
```

```ts [WebAssembly]
const result = sprite2d.positionAt(options);
```

```csharp [C#]
var result = sprite2d.PositionAt(time);
```

```java [Java]
var result = sprite2d.positionAt(time);
```

```python [Python]
result = sprite2d.position_at(time)
```

```go [Go]
result, _, err := sprite2d.PositionAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.position_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.position_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d sprite's local position at a time.

## rotationAt {#rotationAt}

Sample the 2d sprite's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.rotationAt(time);
```

```ts [WebAssembly]
const result = sprite2d.rotationAt(options);
```

```csharp [C#]
var result = sprite2d.RotationAt(time);
```

```java [Java]
var result = sprite2d.rotationAt(time);
```

```python [Python]
result = sprite2d.rotation_at(time)
```

```go [Go]
result, _, err := sprite2d.RotationAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.rotation_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d sprite's local rotation at a time.

## scaleAt {#scaleAt}

Sample the 2d sprite's local scale at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.scaleAt(time);
```

```ts [WebAssembly]
const result = sprite2d.scaleAt(options);
```

```csharp [C#]
var result = sprite2d.ScaleAt(time);
```

```java [Java]
var result = sprite2d.scaleAt(time);
```

```python [Python]
result = sprite2d.scale_at(time)
```

```go [Go]
result, _, err := sprite2d.ScaleAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.scale_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.scale_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d sprite's local scale at a time.

## stateAt {#stateAt}

Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.stateAt(time);
```

```ts [WebAssembly]
const result = sprite2d.stateAt(options);
```

```csharp [C#]
var result = sprite2d.StateAt(time);
```

```java [Java]
var result = sprite2d.stateAt(time);
```

```python [Python]
result = sprite2d.state_at(time)
```

```go [Go]
result, _, err := sprite2d.StateAt(ctx, options.Object2dStateOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.state_at(Object2dStateOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.state_at(time);
```

:::

**Parameters** (the fields of `Object2dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Sprite2dState](/reference/sdk/models/s#Sprite2dState): Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.

## texturePathAt {#texturePathAt}

Return the 2d sprite's active texture path at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.texturePathAt(time);
```

```ts [WebAssembly]
const result = sprite2d.texturePathAt(options);
```

```csharp [C#]
var result = sprite2d.TexturePathAt(time);
```

```java [Java]
var result = sprite2d.texturePathAt(time);
```

```python [Python]
result = sprite2d.texture_path_at(time)
```

```go [Go]
result, _, err := sprite2d.TexturePathAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.texture_path_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `string`: Return the 2d sprite's active texture path at a time.

## worldColorAt {#worldColorAt}

Sample the 2d sprite's world color at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.worldColorAt(time);
```

```ts [WebAssembly]
const result = sprite2d.worldColorAt(options);
```

```csharp [C#]
var result = sprite2d.WorldColorAt(time);
```

```java [Java]
var result = sprite2d.worldColorAt(time);
```

```python [Python]
result = sprite2d.world_color_at(time)
```

```go [Go]
result, _, err := sprite2d.WorldColorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.world_color_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.world_color_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2d sprite's world color at a time.

## worldOpacityAt {#worldOpacityAt}

Sample the 2d sprite's world opacity at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.worldOpacityAt(time);
```

```ts [WebAssembly]
const result = sprite2d.worldOpacityAt(options);
```

```csharp [C#]
var result = sprite2d.WorldOpacityAt(time);
```

```java [Java]
var result = sprite2d.worldOpacityAt(time);
```

```python [Python]
result = sprite2d.world_opacity_at(time)
```

```go [Go]
result, _, err := sprite2d.WorldOpacityAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.world_opacity_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.world_opacity_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d sprite's world opacity at a time.

## worldPositionAt {#worldPositionAt}

Sample the 2d sprite's world position at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.worldPositionAt(time);
```

```ts [WebAssembly]
const result = sprite2d.worldPositionAt(options);
```

```csharp [C#]
var result = sprite2d.WorldPositionAt(time);
```

```java [Java]
var result = sprite2d.worldPositionAt(time);
```

```python [Python]
result = sprite2d.world_position_at(time)
```

```go [Go]
result, _, err := sprite2d.WorldPositionAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.world_position_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.world_position_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d sprite's world position at a time.

## worldRotationAt {#worldRotationAt}

Sample the 2d sprite's world rotation at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.worldRotationAt(time);
```

```ts [WebAssembly]
const result = sprite2d.worldRotationAt(options);
```

```csharp [C#]
var result = sprite2d.WorldRotationAt(time);
```

```java [Java]
var result = sprite2d.worldRotationAt(time);
```

```python [Python]
result = sprite2d.world_rotation_at(time)
```

```go [Go]
result, _, err := sprite2d.WorldRotationAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.world_rotation_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.world_rotation_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d sprite's world rotation at a time.

## worldScaleAt {#worldScaleAt}

Sample the 2d sprite's world scale at a time.

::: code-group

```ts [TypeScript]
const result = sprite2d.worldScaleAt(time);
```

```ts [WebAssembly]
const result = sprite2d.worldScaleAt(options);
```

```csharp [C#]
var result = sprite2d.WorldScaleAt(time);
```

```java [Java]
var result = sprite2d.worldScaleAt(time);
```

```python [Python]
result = sprite2d.world_scale_at(time)
```

```go [Go]
result, _, err := sprite2d.WorldScaleAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = sprite2d.world_scale_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = sprite2d.world_scale_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d sprite's world scale at a time.

## writeOsb {#writeOsb}

Write the 2d sprite as .osb text.

::: code-group

```ts [TypeScript]
const result = sprite2d.writeOsb();
const result = sprite2d.writeOsb(exportSettings);
```

```ts [WebAssembly]
const result = sprite2d.writeOsb(options);
```

```csharp [C#]
var result = sprite2d.WriteOsb();
var result = sprite2d.WriteOsb(exportSettings);
```

```java [Java]
var result = sprite2d.writeOsb();
var result = sprite2d.writeOsb(exportSettings);
```

```python [Python]
result = sprite2d.write_osb()
result = sprite2d.write_osb(exportSettings)
```

```go [Go]
result, _, err := sprite2d.WriteOsb(ctx, options.Object2dWriteOsbOptions{})
```

```rust [Rust]
let result = sprite2d.write_osb(Object2dWriteOsbOptions::default())?;
```

```cpp [C++]
auto result = sprite2d.write_osb();
auto result = sprite2d.write_osb(export_settings);
```

:::

**Parameters** (the fields of `Object2dWriteOsbOptions`)

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                      | [Object2d](/reference/sdk/models/o#Object2d) \| `null`             |          | The 2D object to write.          |

**Returns** `string`: Write the 2d sprite as .osb text.
