---
title: Animation
outline: [2]
---

# Animation

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                          | Summary                                                                                                                         |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| [configure](#configure)         | Set the animation's static configuration (name, export flags and After Effects-style in/out points) and return its information. |
| [endTime](#endTime)             | Return the effective end time of the animation sprite in milliseconds.                                                          |
| [frameAt](#frameAt)             | Return the frame index active at the requested time.                                                                            |
| [info](#info)                   | Return the animation sprite's initial state and frame metadata.                                                                 |
| [loopDuration](#loopDuration)   | Return the duration of one complete animation loop in milliseconds.                                                             |
| [stateAt](#stateAt)             | Sample the animation sprite's state at a time.                                                                                  |
| [texturePathAt](#texturePathAt) | Return the frame-numbered texture path active at the requested time.                                                            |

## configure {#configure}

Set the animation's static configuration (name, export flags and After Effects-style in/out points) and return its information.

::: code-group

```ts [TypeScript]
const result = await animation.configure();
```

```ts [WebAssembly]
const result = animation.configure();
```

```csharp [C#]
var result = animation.Configure();
```

```java [Java]
var result = animation.configure();
```

```python [Python]
result = animation.configure()
```

```go [Go]
result, _, err := animation.Configure(ctx)
```

```rust [Rust]
let result = animation.configure()?;
```

```cpp [C++]
auto result = animation.configure();
```

:::

**Parameters**

| Name                                                                                                                                       | Type                                                         | Required | Description                                                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them). Either point of a pair may be left open: it then runs to the first or last command. Pairs are resolved into ordered, merged timespans. |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                           |          | The command split threshold for `.osb` export.                                                                                                                                                                                                 |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                          |          | Whether the sprite is excluded from output.                                                                                                                                                                                                    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | `integer`                                                    | yes      | The layer handle.                                                                                                                                                                                                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                           |          | The sprite's name.                                                                                                                                                                                                                             |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                                            | `integer`                                                    | yes      | The sprite handle.                                                                                                                                                                                                                             |

**Returns** [AnimationInfo](/reference/sdk/models/a#AnimationInfo): The configured animation information

## endTime {#endTime}

Return the effective end time of the animation sprite in milliseconds.

::: code-group

```ts [TypeScript]
const result = await animation.endTime();
```

```ts [WebAssembly]
const result = animation.endTime();
```

```csharp [C#]
var result = animation.EndTime();
```

```java [Java]
var result = animation.endTime();
```

```python [Python]
result = animation.end_time()
```

```go [Go]
result, _, err := animation.EndTime(ctx)
```

```rust [Rust]
let result = animation.end_time()?;
```

```cpp [C++]
auto result = animation.end_time();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The animation's effective end time in milliseconds

## frameAt {#frameAt}

Return the frame index active at the requested time.

::: code-group

```ts [TypeScript]
const result = await animation.frameAt(time);
```

```ts [WebAssembly]
const result = animation.frameAt(options);
```

```csharp [C#]
var result = animation.FrameAt(time);
```

```java [Java]
var result = animation.frameAt(time);
```

```python [Python]
result = animation.frame_at(time)
```

```go [Go]
result, _, err := animation.FrameAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = animation.frame_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation.frame_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [FrameIndexResult](/reference/sdk/models/f#FrameIndexResult): The active animation frame

## info {#info}

Return the animation sprite's initial state and frame metadata.

::: code-group

```ts [TypeScript]
const result = await animation.info();
```

```ts [WebAssembly]
const result = animation.info();
```

```csharp [C#]
var result = animation.Info();
```

```java [Java]
var result = animation.info();
```

```python [Python]
result = animation.info()
```

```go [Go]
result, _, err := animation.Info(ctx)
```

```rust [Rust]
let result = animation.info()?;
```

```cpp [C++]
auto result = animation.info();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [AnimationInfo](/reference/sdk/models/a#AnimationInfo): The animation sprite's initial state and animation metadata

## loopDuration {#loopDuration}

Return the duration of one complete animation loop in milliseconds.

::: code-group

```ts [TypeScript]
const result = await animation.loopDuration();
```

```ts [WebAssembly]
const result = animation.loopDuration();
```

```csharp [C#]
var result = animation.LoopDuration();
```

```java [Java]
var result = animation.loopDuration();
```

```python [Python]
result = animation.loop_duration()
```

```go [Go]
result, _, err := animation.LoopDuration(ctx)
```

```rust [Rust]
let result = animation.loop_duration()?;
```

```cpp [C++]
auto result = animation.loop_duration();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [ScalarResult](/reference/sdk/models/s#ScalarResult): The duration of one animation loop in milliseconds

## stateAt {#stateAt}

Sample the animation sprite's state at a time.

::: code-group

```ts [TypeScript]
const result = await animation.stateAt(time);
```

```ts [WebAssembly]
const result = animation.stateAt(options);
```

```csharp [C#]
var result = animation.StateAt(time);
```

```java [Java]
var result = animation.stateAt(time);
```

```python [Python]
result = animation.state_at(time)
```

```go [Go]
result, _, err := animation.StateAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = animation.state_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation.state_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [AnimationState](/reference/sdk/models/a#AnimationState): The sampled animation sprite state

## texturePathAt {#texturePathAt}

Return the frame-numbered texture path active at the requested time.

::: code-group

```ts [TypeScript]
const result = await animation.texturePathAt(time);
```

```ts [WebAssembly]
const result = animation.texturePathAt(options);
```

```csharp [C#]
var result = animation.TexturePathAt(time);
```

```java [Java]
var result = animation.texturePathAt(time);
```

```python [Python]
result = animation.texture_path_at(time)
```

```go [Go]
result, _, err := animation.TexturePathAt(ctx, options.SpriteTimeOptions{Time: time})
```

```rust [Rust]
let result = animation.texture_path_at(SpriteTimeOptions::new(time))?;
```

```cpp [C++]
auto result = animation.texture_path_at(time);
```

:::

**Parameters** (the fields of `SpriteTimeOptions`)

| Name                                                                            | Type      | Required | Description                      |
| ------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.                |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle.               |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`  | yes      | The sample time in milliseconds. |

**Returns** [StringResult](/reference/sdk/models/s#StringResult): The frame-numbered texture path at the time
