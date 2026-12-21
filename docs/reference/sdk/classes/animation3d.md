---
title: Animation3d
outline: [2]
---

# Animation3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                                                      | Summary                                                                                                                                                                                                                                               |
| ----------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [animationFrameAt](#animationFrameAt)                       | Return the 3d animation's active frame index at a time.                                                                                                                                                                                               |
| [animationFrameTexturePathAt](#animationFrameTexturePathAt) | Return the 3d animation's active frame texture path at a time.                                                                                                                                                                                        |
| [configure](#configure)                                     | Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations. |
| [endTime](#endTime)                                         | Return the effective end time of the 3d animation sprite.                                                                                                                                                                                             |
| [frameAt](#frameAt)                                         | Return the 3d animation frame active at a time.                                                                                                                                                                                                       |
| [info](#info)                                               | Return the 3d animation sprite's identity, animation and frame information.                                                                                                                                                                           |
| [loopDuration](#loopDuration)                               | Return one 3d animation loop duration in milliseconds.                                                                                                                                                                                                |
| [stateAt](#stateAt)                                         | Sample the 3d animation sprite's state at a time.                                                                                                                                                                                                     |
| [texturePathAt](#texturePathAt)                             | Return the 3d animation frame texture path active at a time.                                                                                                                                                                                          |

## animationFrameAt {#animationFrameAt}

Return the 3d animation's active frame index at a time.

::: code-group

```ts [TypeScript]
const result = await animation3d.animationFrameAt(time);
```

```ts [WebAssembly]
const result = animation3d.animationFrameAt(options);
```

```csharp [C#]
var result = animation3d.AnimationFrameAt(time);
```

```java [Java]
var result = animation3d.animationFrameAt(time);
```

```python [Python]
result = animation3d.animation_frame_at(time)
```

```go [Go]
result, _, err := animation3d.AnimationFrameAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = animation3d.animation_frame_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation3d.animation_frame_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [IntResult](/reference/sdk/models/i#IntResult): Return the 3d animation's active frame index at a time.

## animationFrameTexturePathAt {#animationFrameTexturePathAt}

Return the 3d animation's active frame texture path at a time.

::: code-group

```ts [TypeScript]
const result = await animation3d.animationFrameTexturePathAt(time);
```

```ts [WebAssembly]
const result = animation3d.animationFrameTexturePathAt(options);
```

```csharp [C#]
var result = animation3d.AnimationFrameTexturePathAt(time);
```

```java [Java]
var result = animation3d.animationFrameTexturePathAt(time);
```

```python [Python]
result = animation3d.animation_frame_texture_path_at(time)
```

```go [Go]
result, _, err := animation3d.AnimationFrameTexturePathAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = animation3d.animation_frame_texture_path_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation3d.animation_frame_texture_path_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [OptionalStringResult](/reference/sdk/models/o#OptionalStringResult): Return the 3d animation's active frame texture path at a time.

## configure {#configure}

Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

::: code-group

```ts [TypeScript]
const result = await animation3d.configure();
```

```ts [WebAssembly]
const result = animation3d.configure();
```

```csharp [C#]
var result = animation3d.Configure();
```

```java [Java]
var result = animation3d.configure();
```

```python [Python]
result = animation3d.configure()
```

```go [Go]
result, _, err := animation3d.Configure(ctx)
```

```rust [Rust]
let result = animation3d.configure()?;
```

```cpp [C++]
auto result = animation3d.configure();
```

:::

**Returns** [Animation3dInfo](/reference/sdk/models/a#Animation3dInfo): Set the 3d animation sprite's static configuration (name, layer, export flags, texture) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.

## endTime {#endTime}

Return the effective end time of the 3d animation sprite.

::: code-group

```ts [TypeScript]
const result = await animation3d.endTime();
```

```ts [WebAssembly]
const result = animation3d.endTime();
```

```csharp [C#]
var result = animation3d.EndTime();
```

```java [Java]
var result = animation3d.endTime();
```

```python [Python]
result = animation3d.end_time()
```

```go [Go]
result, _, err := animation3d.EndTime(ctx)
```

```rust [Rust]
let result = animation3d.end_time()?;
```

```cpp [C++]
auto result = animation3d.end_time();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return the effective end time of the 3d animation sprite.

## frameAt {#frameAt}

Return the 3d animation frame active at a time.

::: code-group

```ts [TypeScript]
const result = await animation3d.frameAt(time);
```

```ts [WebAssembly]
const result = animation3d.frameAt(options);
```

```csharp [C#]
var result = animation3d.FrameAt(time);
```

```java [Java]
var result = animation3d.frameAt(time);
```

```python [Python]
result = animation3d.frame_at(time)
```

```go [Go]
result, _, err := animation3d.FrameAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = animation3d.frame_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation3d.frame_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [IntResult](/reference/sdk/models/i#IntResult): Return the 3d animation frame active at a time.

## info {#info}

Return the 3d animation sprite's identity, animation and frame information.

::: code-group

```ts [TypeScript]
const result = await animation3d.info();
```

```ts [WebAssembly]
const result = animation3d.info();
```

```csharp [C#]
var result = animation3d.Info();
```

```java [Java]
var result = animation3d.info();
```

```python [Python]
result = animation3d.info()
```

```go [Go]
result, _, err := animation3d.Info(ctx)
```

```rust [Rust]
let result = animation3d.info()?;
```

```cpp [C++]
auto result = animation3d.info();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [Animation3dInfo](/reference/sdk/models/a#Animation3dInfo): Return the 3d animation sprite's identity, animation and frame information.

## loopDuration {#loopDuration}

Return one 3d animation loop duration in milliseconds.

::: code-group

```ts [TypeScript]
const result = await animation3d.loopDuration();
```

```ts [WebAssembly]
const result = animation3d.loopDuration();
```

```csharp [C#]
var result = animation3d.LoopDuration();
```

```java [Java]
var result = animation3d.loopDuration();
```

```python [Python]
result = animation3d.loop_duration()
```

```go [Go]
result, _, err := animation3d.LoopDuration(ctx)
```

```rust [Rust]
let result = animation3d.loop_duration()?;
```

```cpp [C++]
auto result = animation3d.loop_duration();
```

:::

**Parameters**

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): Return one 3d animation loop duration in milliseconds.

## stateAt {#stateAt}

Sample the 3d animation sprite's state at a time.

::: code-group

```ts [TypeScript]
const result = await animation3d.stateAt(time);
```

```ts [WebAssembly]
const result = animation3d.stateAt(options);
```

```csharp [C#]
var result = animation3d.StateAt(time);
```

```java [Java]
var result = animation3d.stateAt(time);
```

```python [Python]
result = animation3d.state_at(time)
```

```go [Go]
result, _, err := animation3d.StateAt(ctx, options.Object3dStateOptions{Time: time})
```

```rust [Rust]
let result = animation3d.state_at(Object3dStateOptions::new(time))?;
```

```cpp [C++]
auto result = animation3d.state_at(time);
```

:::

**Parameters** (the fields of `Object3dStateOptions`)

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

**Returns** [Animation3dState](/reference/sdk/models/a#Animation3dState): Sample the 3d animation sprite's state at a time.

## texturePathAt {#texturePathAt}

Return the 3d animation frame texture path active at a time.

::: code-group

```ts [TypeScript]
const result = await animation3d.texturePathAt(time);
```

```ts [WebAssembly]
const result = animation3d.texturePathAt(options);
```

```csharp [C#]
var result = animation3d.TexturePathAt(time);
```

```java [Java]
var result = animation3d.texturePathAt(time);
```

```python [Python]
result = animation3d.texture_path_at(time)
```

```go [Go]
result, _, err := animation3d.TexturePathAt(ctx, options.Object3dTimeOptions{Time: time})
```

```rust [Rust]
let result = animation3d.texture_path_at(Object3dTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation3d.texture_path_at(time);
```

:::

**Parameters** (the fields of `Object3dTimeOptions`)

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): Return the 3d animation frame texture path active at a time.
