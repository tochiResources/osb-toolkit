---
title: Line2d
outline: [2]
---

# Line2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Sprite2d](/reference/sdk/classes/sprite2d) → [Node2d](/reference/sdk/classes/node2d) → [Object2d](/reference/sdk/classes/object2d).

| Method                          | Summary                                                                                                                                                                                                                                                |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [additiveAt](#additiveAt)       | Return whether the 2d line is additive at a time.                                                                                                                                                                                                      |
| [anchorAt](#anchorAt)           | Sample the 2d line's local anchor at a time.                                                                                                                                                                                                           |
| [colorAt](#colorAt)             | Sample the 2d line's color at a time.                                                                                                                                                                                                                  |
| [configure](#configure)         | Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [dofAt](#dofAt)                 | Return the 2d line's depth-of-field fallback information at a time.                                                                                                                                                                                    |
| [endAt](#endAt)                 | Sample the 2d line's end point at a time.                                                                                                                                                                                                              |
| [info](#info)                   | Return the 2d line's identity, sprite, endpoint and thickness information.                                                                                                                                                                             |
| [lodAt](#lodAt)                 | Return the 2d line's level-of-detail fallback information at a time.                                                                                                                                                                                   |
| [opacityAt](#opacityAt)         | Sample the 2d line's opacity at a time.                                                                                                                                                                                                                |
| [positionAt](#positionAt)       | Sample the 2d line's local position at a time.                                                                                                                                                                                                         |
| [rotationAt](#rotationAt)       | Sample the 2d line's local rotation at a time.                                                                                                                                                                                                         |
| [scaleAt](#scaleAt)             | Sample the 2d line's local scale at a time.                                                                                                                                                                                                            |
| [startAt](#startAt)             | Sample the 2d line's start point at a time.                                                                                                                                                                                                            |
| [stateAt](#stateAt)             | Sample the 2d line's full sprite and line state at a time.                                                                                                                                                                                             |
| [texturePathAt](#texturePathAt) | Return the 2d line's active texture path at a time.                                                                                                                                                                                                    |
| [thicknessAt](#thicknessAt)     | Sample the 2d line's thickness at a time.                                                                                                                                                                                                              |

## additiveAt {#additiveAt}

Return whether the 2d line is additive at a time.

::: code-group

```ts [TypeScript]
const result = line2d.additiveAt(time);
```

```ts [WebAssembly]
const result = line2d.additiveAt(options);
```

```csharp [C#]
var result = line2d.AdditiveAt(time);
```

```java [Java]
var result = line2d.additiveAt(time);
```

```python [Python]
result = line2d.additive_at(time)
```

```go [Go]
result, _, err := line2d.AdditiveAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.additive_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.additive_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `boolean`: Return whether the 2d line is additive at a time.

## anchorAt {#anchorAt}

Sample the 2d line's local anchor at a time.

::: code-group

```ts [TypeScript]
const result = line2d.anchorAt(time);
```

```ts [WebAssembly]
const result = line2d.anchorAt(options);
```

```csharp [C#]
var result = line2d.AnchorAt(time);
```

```java [Java]
var result = line2d.anchorAt(time);
```

```python [Python]
result = line2d.anchor_at(time)
```

```go [Go]
result, _, err := line2d.AnchorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.anchor_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.anchor_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d line's local anchor at a time.

## colorAt {#colorAt}

Sample the 2d line's color at a time.

::: code-group

```ts [TypeScript]
const result = line2d.colorAt(time);
```

```ts [WebAssembly]
const result = line2d.colorAt(options);
```

```csharp [C#]
var result = line2d.ColorAt(time);
```

```java [Java]
var result = line2d.colorAt(time);
```

```python [Python]
result = line2d.color_at(time)
```

```go [Go]
result, _, err := line2d.ColorAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.color_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.color_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Color4](/reference/sdk/models/c#Color4): Sample the 2d line's color at a time.

## configure {#configure}

Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = line2d.configure();
```

```ts [WebAssembly]
const result = line2d.configure();
```

```csharp [C#]
var result = line2d.Configure();
```

```java [Java]
var result = line2d.configure();
```

```python [Python]
result = line2d.configure()
```

```go [Go]
result, _, err := line2d.Configure(ctx)
```

```rust [Rust]
let result = line2d.configure()?;
```

```cpp [C++]
auto result = line2d.configure();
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
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                                  | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`           |          |                                                                                                                                                                                                                                           |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                              | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`           |          |                                                                                                                                                                                                                                           |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                      | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null`           |          |                                                                                                                                                                                                                                           |

**Returns** [Line2dInfo](/reference/sdk/models/l#Line2dInfo): Set the 2d line's static configuration (name, layer, export flags, texture and geometry) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## dofAt {#dofAt}

Return the 2d line's depth-of-field fallback information at a time.

::: code-group

```ts [TypeScript]
const result = line2d.dofAt(time);
```

```ts [WebAssembly]
const result = line2d.dofAt(options);
```

```csharp [C#]
var result = line2d.DofAt(time);
```

```java [Java]
var result = line2d.dofAt(time);
```

```python [Python]
result = line2d.dof_at(time)
```

```go [Go]
result, _, err := line2d.DofAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.dof_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.dof_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo): Return the 2d line's depth-of-field fallback information at a time.

## endAt {#endAt}

Sample the 2d line's end point at a time.

::: code-group

```ts [TypeScript]
const result = line2d.endAt(time);
```

```ts [WebAssembly]
const result = line2d.endAt(options);
```

```csharp [C#]
var result = line2d.EndAt(time);
```

```java [Java]
var result = line2d.endAt(time);
```

```python [Python]
result = line2d.end_at(time)
```

```go [Go]
result, _, err := line2d.EndAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.end_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.end_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d line's end point at a time.

## info {#info}

Return the 2d line's identity, sprite, endpoint and thickness information.

::: code-group

```ts [TypeScript]
const result = line2d.info();
```

```ts [WebAssembly]
const result = line2d.info();
```

```csharp [C#]
var result = line2d.Info();
```

```java [Java]
var result = line2d.info();
```

```python [Python]
result = line2d.info()
```

```go [Go]
result, _, err := line2d.Info(ctx)
```

```rust [Rust]
let result = line2d.info()?;
```

```cpp [C++]
auto result = line2d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

**Returns** [Line2dInfo](/reference/sdk/models/l#Line2dInfo): Return the 2d line's identity, sprite, endpoint and thickness information.

## lodAt {#lodAt}

Return the 2d line's level-of-detail fallback information at a time.

::: code-group

```ts [TypeScript]
const result = line2d.lodAt(time);
```

```ts [WebAssembly]
const result = line2d.lodAt(options);
```

```csharp [C#]
var result = line2d.LodAt(time);
```

```java [Java]
var result = line2d.lodAt(time);
```

```python [Python]
result = line2d.lod_at(time)
```

```go [Go]
result, _, err := line2d.LodAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.lod_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.lod_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo): Return the 2d line's level-of-detail fallback information at a time.

## opacityAt {#opacityAt}

Sample the 2d line's opacity at a time.

::: code-group

```ts [TypeScript]
const result = line2d.opacityAt(time);
```

```ts [WebAssembly]
const result = line2d.opacityAt(options);
```

```csharp [C#]
var result = line2d.OpacityAt(time);
```

```java [Java]
var result = line2d.opacityAt(time);
```

```python [Python]
result = line2d.opacity_at(time)
```

```go [Go]
result, _, err := line2d.OpacityAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.opacity_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.opacity_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d line's opacity at a time.

## positionAt {#positionAt}

Sample the 2d line's local position at a time.

::: code-group

```ts [TypeScript]
const result = line2d.positionAt(time);
```

```ts [WebAssembly]
const result = line2d.positionAt(options);
```

```csharp [C#]
var result = line2d.PositionAt(time);
```

```java [Java]
var result = line2d.positionAt(time);
```

```python [Python]
result = line2d.position_at(time)
```

```go [Go]
result, _, err := line2d.PositionAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.position_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.position_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d line's local position at a time.

## rotationAt {#rotationAt}

Sample the 2d line's local rotation at a time.

::: code-group

```ts [TypeScript]
const result = line2d.rotationAt(time);
```

```ts [WebAssembly]
const result = line2d.rotationAt(options);
```

```csharp [C#]
var result = line2d.RotationAt(time);
```

```java [Java]
var result = line2d.rotationAt(time);
```

```python [Python]
result = line2d.rotation_at(time)
```

```go [Go]
result, _, err := line2d.RotationAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.rotation_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.rotation_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d line's local rotation at a time.

## scaleAt {#scaleAt}

Sample the 2d line's local scale at a time.

::: code-group

```ts [TypeScript]
const result = line2d.scaleAt(time);
```

```ts [WebAssembly]
const result = line2d.scaleAt(options);
```

```csharp [C#]
var result = line2d.ScaleAt(time);
```

```java [Java]
var result = line2d.scaleAt(time);
```

```python [Python]
result = line2d.scale_at(time)
```

```go [Go]
result, _, err := line2d.ScaleAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.scale_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.scale_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d line's local scale at a time.

## startAt {#startAt}

Sample the 2d line's start point at a time.

::: code-group

```ts [TypeScript]
const result = line2d.startAt(time);
```

```ts [WebAssembly]
const result = line2d.startAt(options);
```

```csharp [C#]
var result = line2d.StartAt(time);
```

```java [Java]
var result = line2d.startAt(time);
```

```python [Python]
result = line2d.start_at(time)
```

```go [Go]
result, _, err := line2d.StartAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.start_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.start_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [Vector2](/reference/sdk/models/v#Vector2): Sample the 2d line's start point at a time.

## stateAt {#stateAt}

Sample the 2d line's full sprite and line state at a time.

::: code-group

```ts [TypeScript]
const result = line2d.stateAt(time);
```

```ts [WebAssembly]
const result = line2d.stateAt(options);
```

```csharp [C#]
var result = line2d.StateAt(time);
```

```java [Java]
var result = line2d.stateAt(time);
```

```python [Python]
result = line2d.state_at(time)
```

```go [Go]
result, _, err := line2d.StateAt(ctx, options.Object2dStateOptions{Time: time})
```

```rust [Rust]
let result = line2d.state_at(Object2dStateOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.state_at(time);
```

:::

**Parameters** (the fields of `Object2dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Line2dState](/reference/sdk/models/l#Line2dState): Sample the 2d line's full sprite and line state at a time.

## texturePathAt {#texturePathAt}

Return the 2d line's active texture path at a time.

::: code-group

```ts [TypeScript]
const result = line2d.texturePathAt(time);
```

```ts [WebAssembly]
const result = line2d.texturePathAt(options);
```

```csharp [C#]
var result = line2d.TexturePathAt(time);
```

```java [Java]
var result = line2d.texturePathAt(time);
```

```python [Python]
result = line2d.texture_path_at(time)
```

```go [Go]
result, _, err := line2d.TexturePathAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.texture_path_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `string`: Return the 2d line's active texture path at a time.

## thicknessAt {#thicknessAt}

Sample the 2d line's thickness at a time.

::: code-group

```ts [TypeScript]
const result = line2d.thicknessAt(time);
```

```ts [WebAssembly]
const result = line2d.thicknessAt(options);
```

```csharp [C#]
var result = line2d.ThicknessAt(time);
```

```java [Java]
var result = line2d.thicknessAt(time);
```

```python [Python]
result = line2d.thickness_at(time)
```

```go [Go]
result, _, err := line2d.ThicknessAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = line2d.thickness_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = line2d.thickness_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `number`: Sample the 2d line's thickness at a time.
