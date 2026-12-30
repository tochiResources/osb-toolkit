---
title: Animation2d
outline: [2]
---

# Animation2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Inherits [Sprite2d](/reference/sdk/classes/sprite2d) → [Node2d](/reference/sdk/classes/node2d) → [Object2d](/reference/sdk/classes/object2d).

| Method                                                      | Summary                                                                                                                                                                                                                                               |
| ----------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [animationFrameAt](#animationFrameAt)                       | Return the 2d animation's active frame index at a time.                                                                                                                                                                                               |
| [animationFrameTexturePathAt](#animationFrameTexturePathAt) | Return the 2d animation's active frame texture path at a time.                                                                                                                                                                                        |
| [configure](#configure)                                     | Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [endTime](#endTime)                                         | Return the effective end time of the 2d animation sprite.                                                                                                                                                                                             |
| [frameAt](#frameAt)                                         | Return the 2d animation frame active at a time.                                                                                                                                                                                                       |
| [info](#info)                                               | Return the 2d animation sprite's identity, animation and frame information.                                                                                                                                                                           |
| [loopDuration](#loopDuration)                               | Return one 2d animation loop duration in milliseconds.                                                                                                                                                                                                |
| [stateAt](#stateAt)                                         | Sample the 2d animation sprite's state at a time.                                                                                                                                                                                                     |
| [texturePathAt](#texturePathAt)                             | Return the 2d animation frame texture path active at a time.                                                                                                                                                                                          |

## animationFrameAt {#animationFrameAt}

Return the 2d animation's active frame index at a time.

::: code-group

```ts [TypeScript]
const result = animation2d.animationFrameAt(time);
```

```ts [WebAssembly]
const result = animation2d.animationFrameAt(options);
```

```csharp [C#]
var result = animation2d.AnimationFrameAt(time);
```

```java [Java]
var result = animation2d.animationFrameAt(time);
```

```python [Python]
result = animation2d.animation_frame_at(time)
```

```go [Go]
result, _, err := animation2d.AnimationFrameAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = animation2d.animation_frame_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation2d.animation_frame_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [IntResult](/reference/sdk/models/i#IntResult): Return the 2d animation's active frame index at a time.

## animationFrameTexturePathAt {#animationFrameTexturePathAt}

Return the 2d animation's active frame texture path at a time.

::: code-group

```ts [TypeScript]
const result = animation2d.animationFrameTexturePathAt(time);
```

```ts [WebAssembly]
const result = animation2d.animationFrameTexturePathAt(options);
```

```csharp [C#]
var result = animation2d.AnimationFrameTexturePathAt(time);
```

```java [Java]
var result = animation2d.animationFrameTexturePathAt(time);
```

```python [Python]
result = animation2d.animation_frame_texture_path_at(time)
```

```go [Go]
result, _, err := animation2d.AnimationFrameTexturePathAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = animation2d.animation_frame_texture_path_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation2d.animation_frame_texture_path_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [OptionalStringResult](/reference/sdk/models/o#OptionalStringResult): Return the 2d animation's active frame texture path at a time.

## configure {#configure}

Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = animation2d.configure();
```

```ts [WebAssembly]
const result = animation2d.configure();
```

```csharp [C#]
var result = animation2d.Configure();
```

```java [Java]
var result = animation2d.configure();
```

```python [Python]
result = animation2d.configure()
```

```go [Go]
result, _, err := animation2d.Configure(ctx)
```

```rust [Rust]
let result = animation2d.configure()?;
```

```cpp [C++]
auto result = animation2d.configure();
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

**Returns** [Animation2dInfo](/reference/sdk/models/a#Animation2dInfo): Set the 2d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## endTime {#endTime}

Return the effective end time of the 2d animation sprite.

::: code-group

```ts [TypeScript]
const result = animation2d.endTime();
```

```ts [WebAssembly]
const result = animation2d.endTime();
```

```csharp [C#]
var result = animation2d.EndTime();
```

```java [Java]
var result = animation2d.endTime();
```

```python [Python]
result = animation2d.end_time()
```

```go [Go]
result, _, err := animation2d.EndTime(ctx)
```

```rust [Rust]
let result = animation2d.end_time()?;
```

```cpp [C++]
auto result = animation2d.end_time();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

**Returns** `number`: Return the effective end time of the 2d animation sprite.

## frameAt {#frameAt}

Return the 2d animation frame active at a time.

::: code-group

```ts [TypeScript]
const result = animation2d.frameAt(time);
```

```ts [WebAssembly]
const result = animation2d.frameAt(options);
```

```csharp [C#]
var result = animation2d.FrameAt(time);
```

```java [Java]
var result = animation2d.frameAt(time);
```

```python [Python]
result = animation2d.frame_at(time)
```

```go [Go]
result, _, err := animation2d.FrameAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = animation2d.frame_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation2d.frame_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [IntResult](/reference/sdk/models/i#IntResult): Return the 2d animation frame active at a time.

## info {#info}

Return the 2d animation sprite's identity, animation and frame information.

::: code-group

```ts [TypeScript]
const result = animation2d.info();
```

```ts [WebAssembly]
const result = animation2d.info();
```

```csharp [C#]
var result = animation2d.Info();
```

```java [Java]
var result = animation2d.info();
```

```python [Python]
result = animation2d.info()
```

```go [Go]
result, _, err := animation2d.Info(ctx)
```

```rust [Rust]
let result = animation2d.info()?;
```

```cpp [C++]
auto result = animation2d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

**Returns** [Animation2dInfo](/reference/sdk/models/a#Animation2dInfo): Return the 2d animation sprite's identity, animation and frame information.

## loopDuration {#loopDuration}

Return one 2d animation loop duration in milliseconds.

::: code-group

```ts [TypeScript]
const result = animation2d.loopDuration();
```

```ts [WebAssembly]
const result = animation2d.loopDuration();
```

```csharp [C#]
var result = animation2d.LoopDuration();
```

```java [Java]
var result = animation2d.loopDuration();
```

```python [Python]
result = animation2d.loop_duration()
```

```go [Go]
result, _, err := animation2d.LoopDuration(ctx)
```

```rust [Rust]
let result = animation2d.loop_duration()?;
```

```cpp [C++]
auto result = animation2d.loop_duration();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

**Returns** `number`: Return one 2d animation loop duration in milliseconds.

## stateAt {#stateAt}

Sample the 2d animation sprite's state at a time.

::: code-group

```ts [TypeScript]
const result = animation2d.stateAt(time);
```

```ts [WebAssembly]
const result = animation2d.stateAt(options);
```

```csharp [C#]
var result = animation2d.StateAt(time);
```

```java [Java]
var result = animation2d.stateAt(time);
```

```python [Python]
result = animation2d.state_at(time)
```

```go [Go]
result, _, err := animation2d.StateAt(ctx, options.Object2dStateOptions{Time: time})
```

```rust [Rust]
let result = animation2d.state_at(Object2dStateOptions::new(time))?;
```

```cpp [C++]
auto result = animation2d.state_at(time);
```

:::

**Parameters** (the fields of `Object2dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Animation2dState](/reference/sdk/models/a#Animation2dState): Sample the 2d animation sprite's state at a time.

## texturePathAt {#texturePathAt}

Return the 2d animation frame texture path active at a time.

::: code-group

```ts [TypeScript]
const result = animation2d.texturePathAt(time);
```

```ts [WebAssembly]
const result = animation2d.texturePathAt(options);
```

```csharp [C#]
var result = animation2d.TexturePathAt(time);
```

```java [Java]
var result = animation2d.texturePathAt(time);
```

```python [Python]
result = animation2d.texture_path_at(time)
```

```go [Go]
result, _, err := animation2d.TexturePathAt(ctx, options.Object2dTimeOptions{Time: time})
```

```rust [Rust]
let result = animation2d.texture_path_at(Object2dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation2d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object2dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** `string`: Return the 2d animation frame texture path active at a time.
