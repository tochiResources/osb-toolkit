---
title: Group
outline: [2]
---

# Group

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                                | Summary                                                                                                                                                                                                                                                                                                    |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [addIndex](#addIndex)                 | Record a depth index on the group for ordering diagnostics and exports.                                                                                                                                                                                                                                    |
| [changePosition](#changePosition)     | Move the group to a different standard osu! layer.                                                                                                                                                                                                                                                         |
| [clearAllCommands](#clearAllCommands) | Remove all transform commands from the group and report whether any were cleared.                                                                                                                                                                                                                          |
| [clearCommands](#clearCommands)       | Clear group transform commands matching a kind or time range.                                                                                                                                                                                                                                              |
| [command](#command)                   | Append a transform command to the group that applies vector math to all descendant sprites.                                                                                                                                                                                                                |
| [commands](#commands)                 | Return the group's transform commands, loops and triggers.                                                                                                                                                                                                                                                 |
| [commandStats](#commandStats)         | Return command counts, costs, bounds and diagnostics for the group transform.                                                                                                                                                                                                                              |
| [createAnimation](#createAnimation)   | Create an animation sprite inside this group and return its layer/sprite handle.                                                                                                                                                                                                                           |
| [createGroup](#createGroup)           | Create a nested child group inside this group and return its handle.                                                                                                                                                                                                                                       |
| [createSample](#createSample)         | Create a sound sample inside this group and return its layer/sample handle.                                                                                                                                                                                                                                |
| [createSprite](#createSprite)         | Create a sprite inside this group and return its layer/sprite handle.                                                                                                                                                                                                                                      |
| [createText](#createText)             | Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units. |
| [discard](#discard)                   | Discard the group and its contents from the storyboard, returning the top-level layer count.                                                                                                                                                                                                               |
| [discardSprite](#discardSprite)       | Exclude a direct child sprite of the group from output and report whether it existed.                                                                                                                                                                                                                      |
| [flush](#flush)                       | Flush zero-duration sprites from the group and return the removed count.                                                                                                                                                                                                                                   |
| [getAnimation](#getAnimation)         | Look up a animation on the group by index.                                                                                                                                                                                                                                                                 |
| [getSample](#getSample)               | Look up a sample on the group by index.                                                                                                                                                                                                                                                                    |
| [getSprite](#getSprite)               | Look up a sprite (animations excluded) on the group by index.                                                                                                                                                                                                                                              |
| [indexes](#indexes)                   | Return the group's recorded depth indexes with their lowest and highest bounds.                                                                                                                                                                                                                            |
| [inScreenBounds](#inScreenBounds)     | Check whether the group's sampled bounds intersect the screen at a time.                                                                                                                                                                                                                                   |
| [isActive](#isActive)                 | Return whether any group transform command is active at the requested time.                                                                                                                                                                                                                                |
| [moveToBottom](#moveToBottom)         | Move the group first among its siblings so it draws below them.                                                                                                                                                                                                                                            |
| [moveToTop](#moveToTop)               | Move the group last among its siblings so it draws above them.                                                                                                                                                                                                                                             |
| [reverseDepth](#reverseDepth)         | Set whether the group's children are emitted in reverse depth order.                                                                                                                                                                                                                                       |
| [samples](#samples)                   | Return the sound samples directly attached to this group.                                                                                                                                                                                                                                                  |
| [setInitialState](#setInitialState)   | Update the group's initial position, scale, rotation, opacity, color, anchor or flags.                                                                                                                                                                                                                     |
| [sprites](#sprites)                   | Return the sprites directly attached to this group.                                                                                                                                                                                                                                                        |
| [stateAt](#stateAt)                   | Sample the group's transform state at a time.                                                                                                                                                                                                                                                              |
| [timeRange](#timeRange)               | Return the group's transform command time span.                                                                                                                                                                                                                                                            |

## addIndex {#addIndex}

Record a depth index on the group for ordering diagnostics and exports.

::: code-group

```ts [TypeScript]
const result = await group.addIndex(index);
```

```ts [WebAssembly]
const result = group.addIndex(options);
```

```csharp [C#]
var result = group.AddIndex(index);
```

```java [Java]
var result = group.addIndex(index);
```

```python [Python]
result = group.add_index(index)
```

```go [Go]
result, _, err := group.AddIndex(ctx, options.GroupAddIndexOptions{Index: index})
```

```rust [Rust]
let result = group.add_index(GroupAddIndexOptions::new(index))?;
```

```cpp [C++]
auto result = group.add_index(index);
```

:::

**Parameters** (the fields of `GroupAddIndexOptions`)

| Name                                                                          | Type      | Required | Description          |
| ----------------------------------------------------------------------------- | --------- | -------- | -------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `number`  | yes      | The index to record. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle.    |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The depth index was recorded on the group

## changePosition {#changePosition}

Move the group to a different standard osu! layer.

::: code-group

```ts [TypeScript]
const result = await group.changePosition(osbLayer);
```

```ts [WebAssembly]
const result = group.changePosition(options);
```

```csharp [C#]
var result = group.ChangePosition(osbLayer);
```

```java [Java]
var result = group.changePosition(osbLayer);
```

```python [Python]
result = group.change_position(osbLayer)
```

```go [Go]
result, _, err := group.ChangePosition(ctx, options.GroupChangePositionOptions{OsbLayer: osbLayer})
```

```rust [Rust]
let result = group.change_position(GroupChangePositionOptions::new(osb_layer))?;
```

```cpp [C++]
auto result = group.change_position(osb_layer);
```

:::

**Parameters** (the fields of `GroupChangePositionOptions`)

| Name                                                                                               | Type                                         | Required | Description                 |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                    | yes      | The group handle.           |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer) | yes      | The destination osu! layer. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The group was moved to the requested osu! layer

## clearAllCommands {#clearAllCommands}

Remove all transform commands from the group and report whether any were cleared.

::: code-group

```ts [TypeScript]
const result = await group.clearAllCommands();
const result = await group.clearAllCommands(cleanCut);
const result = await group.clearAllCommands(cleanCut, options);
```

```ts [WebAssembly]
const result = group.clearAllCommands(options);
```

```csharp [C#]
var result = group.ClearAllCommands();
var result = group.ClearAllCommands(cleanCut);
var result = group.ClearAllCommands(cleanCut, options);
```

```java [Java]
var result = group.clearAllCommands();
var result = group.clearAllCommands(cleanCut);
var result = group.clearAllCommands(cleanCut, options);
```

```python [Python]
result = group.clear_all_commands()
result = group.clear_all_commands(cleanCut)
result = group.clear_all_commands(cleanCut, options)
```

```go [Go]
result, _, err := group.ClearAllCommands(ctx, options.GroupClearOptions{})
```

```rust [Rust]
let result = group.clear_all_commands(GroupClearOptions::default())?;
```

```cpp [C++]
auto result = group.clear_all_commands();
auto result = group.clear_all_commands(clean_cut);
auto result = group.clear_all_commands(clean_cut, options);
```

:::

**Parameters** (the fields of `GroupClearOptions`)

| Name                                                                                               | Type                | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null` |          | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`  |          | The range start in milliseconds (unbounded when omitted).               |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`           | yes      | The group handle.                                                       |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`  |          | The range end in milliseconds (unbounded when omitted).                 |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether any commands were cleared

## clearCommands {#clearCommands}

Clear group transform commands matching a kind or time range.

::: code-group

```ts [TypeScript]
const result = await group.clearCommands(kind);
const result = await group.clearCommands(kind, options);
```

```ts [WebAssembly]
const result = group.clearCommands(options);
```

```csharp [C#]
var result = group.ClearCommands(kind);
var result = group.ClearCommands(kind, options);
```

```java [Java]
var result = group.clearCommands(kind);
var result = group.clearCommands(kind, options);
```

```python [Python]
result = group.clear_commands(kind)
result = group.clear_commands(kind, options)
```

```go [Go]
result, _, err := group.ClearCommands(ctx, options.GroupClearCommandsOptions{Kind: kind})
```

```rust [Rust]
let result = group.clear_commands(GroupClearCommandsOptions::new(kind))?;
```

```cpp [C++]
auto result = group.clear_commands(kind);
auto result = group.clear_commands(kind, options);
```

:::

**Parameters** (the fields of `GroupClearCommandsOptions`)

| Name                                                                                               | Type                                                                   | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                    |          | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                     |          | The range start in milliseconds (unbounded when omitted).               |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind to clear.                                              |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                                              | yes      | The group handle.                                                       |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                     |          | The range end in milliseconds (unbounded when omitted).                 |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether any commands were cleared

## command {#command}

Append a transform command to the group that applies vector math to all descendant sprites.

::: code-group

```ts [TypeScript]
const result = await group.command(kind, time, value);
const result = await group.command(kind, startTime, endTime, startValue, endValue);
const result = await group.command(kind, easing, startTime, endTime, startValue, endValue);
const result = await group.command(kind, easing, startTime, endTime, startValue, endValue, options);
```

```ts [WebAssembly]
const result = group.command(options);
```

```csharp [C#]
var result = group.Command(kind, time, value);
var result = group.Command(kind, startTime, endTime, startValue, endValue);
var result = group.Command(kind, easing, startTime, endTime, startValue, endValue);
var result = group.Command(kind, easing, startTime, endTime, startValue, endValue, options);
```

```java [Java]
var result = group.command(kind, time, value);
var result = group.command(kind, startTime, endTime, startValue, endValue);
var result = group.command(kind, easing, startTime, endTime, startValue, endValue);
var result = group.command(kind, easing, startTime, endTime, startValue, endValue, options);
```

```python [Python]
result = group.command(kind, time, value)
result = group.command(kind, startTime, endTime, startValue, endValue)
result = group.command(kind, easing, startTime, endTime, startValue, endValue)
result = group.command(kind, easing, startTime, endTime, startValue, endValue, options)
```

```go [Go]
result, _, err := group.Command(ctx, options.GroupCommandOptions{EndTime: endTime, Kind: kind, StartTime: startTime})
```

```rust [Rust]
let result = group.command(GroupCommandOptions::new(end_time, kind, start_time))?;
```

```cpp [C++]
auto result = group.command(kind, time, value);
auto result = group.command(kind, start_time, end_time, start_value, end_value);
auto result = group.command(kind, easing, start_time, end_time, start_value, end_value);
auto result = group.command(kind, easing, start_time, end_time, start_value, end_value, options);
```

:::

**Parameters** (the fields of `GroupCommandOptions`)

| Name                                                                                                  | Type                                                             | Required | Description                                                |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)               |          | The easing function or custom cubic-bezier curve.          |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`   |          | The typed end value (scalar, point, color or parameter).   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         | yes      | The command end time in milliseconds.                      |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [CommandRequestKind](/reference/sdk/models/c#CommandRequestKind) | yes      | The command kind.                                          |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                         | `integer`                                                        | yes      | The group handle.                                          |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null` |          | The parameter kind for a `parameter` command.              |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`   |          | The typed start value (scalar, point, color or parameter). |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The command start time in milliseconds.                    |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The transform command was appended to the group

## commands {#commands}

Return the group's transform commands, loops and triggers.

::: code-group

```ts [TypeScript]
const result = await group.commands();
```

```ts [WebAssembly]
const result = group.commands();
```

```csharp [C#]
var result = group.Commands();
```

```java [Java]
var result = group.commands();
```

```python [Python]
result = group.commands()
```

```go [Go]
result, _, err := group.Commands(ctx)
```

```rust [Rust]
let result = group.commands()?;
```

```cpp [C++]
auto result = group.commands();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [SpriteCommandsResult](/reference/sdk/models/s#SpriteCommandsResult): The group's commands, loops and triggers

## commandStats {#commandStats}

Return command counts, costs, bounds and diagnostics for the group transform.

::: code-group

```ts [TypeScript]
const result = await group.commandStats();
```

```ts [WebAssembly]
const result = group.commandStats();
```

```csharp [C#]
var result = group.CommandStats();
```

```java [Java]
var result = group.commandStats();
```

```python [Python]
result = group.command_stats()
```

```go [Go]
result, _, err := group.CommandStats(ctx)
```

```rust [Rust]
let result = group.command_stats()?;
```

```cpp [C++]
auto result = group.command_stats();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [SpriteCommandStats](/reference/sdk/models/s#SpriteCommandStats): The group's command statistics

## createAnimation {#createAnimation}

Create an animation sprite inside this group and return its layer/sprite handle.

::: code-group

```ts [TypeScript]
const result = await group.createAnimation(path, frames, frameDelay, loopType, origin, position);
const result = await group.createAnimation(
  path,
  frames,
  frameDelay,
  loopType,
  origin,
  position,
  layer
);
```

```ts [WebAssembly]
const result = group.createAnimation(options);
```

```csharp [C#]
var result = group.CreateAnimation(path, frames, frameDelay, loopType, origin, position);
var result = group.CreateAnimation(path, frames, frameDelay, loopType, origin, position, layer);
```

```java [Java]
var result = group.createAnimation(path, frames, frameDelay, loopType, origin, position);
var result = group.createAnimation(path, frames, frameDelay, loopType, origin, position, layer);
```

```python [Python]
result = group.create_animation(path, frames, frameDelay, loopType, origin, position)
result = group.create_animation(path, frames, frameDelay, loopType, origin, position, layer)
```

```go [Go]
result, _, err := group.CreateAnimation(ctx, options.CreateAnimationOptions{FrameDelay: frameDelay, Frames: frames, LoopType: loopType, Origin: origin, Path: path, Position: position})
```

```rust [Rust]
let result = group.create_animation(CreateAnimationOptions::new(frame_delay, frames, loop_type, origin, path, position))?;
```

```cpp [C++]
auto result = group.create_animation(path, frames, frame_delay, loop_type, origin, position);
auto result = group.create_animation(path, frames, frame_delay, loop_type, origin, position, layer);
```

:::

**Parameters** (the fields of `CreateAnimationOptions`)

| Name                                                                                                        | Type                                               | Required | Description                                              |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------------------------- |
| `frameDelay` (TypeScript, WebAssembly, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++)    | `number`                                           | yes      | Delay between frames, in milliseconds.                   |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)                             | `integer`                                          | yes      | The number of frames.                                    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `string` \| `null`                                 |          | The target layer name.                                   |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                |          | The target group handle (takes precedence over `layer`). |
| `loopType` (TypeScript, WebAssembly, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)          | [OsbLoopType](/reference/sdk/models/o#OsbLoopType) | yes      | How the animation loops.                                 |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)     | yes      | The sprite anchor origin.                                |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`                                           | yes      | The texture path (relative to the mapset).               |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)         | yes      | The initial position.                                    |

**Returns** [Handle](/reference/sdk/models/h#Handle): The new animation handle inside the group

## createGroup {#createGroup}

Create a nested child group inside this group and return its handle.

::: code-group

```ts [TypeScript]
const result = await group.createGroup();
```

```ts [WebAssembly]
const result = group.createGroup();
```

```csharp [C#]
var result = group.CreateGroup();
```

```java [Java]
var result = group.createGroup();
```

```python [Python]
result = group.create_group()
```

```go [Go]
result, _, err := group.CreateGroup(ctx)
```

```rust [Rust]
let result = group.create_group()?;
```

```cpp [C++]
auto result = group.create_group();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [LayerHandle](/reference/sdk/models/l#LayerHandle): The created nested group handle under the layer or group

## createSample {#createSample}

Create a sound sample inside this group and return its layer/sample handle.

::: code-group

```ts [TypeScript]
const result = await group.createSample(path, time);
const result = await group.createSample(path, time, volume);
const result = await group.createSample(path, time, volume, layer);
```

```ts [WebAssembly]
const result = group.createSample(options);
```

```csharp [C#]
var result = group.CreateSample(path, time);
var result = group.CreateSample(path, time, volume);
var result = group.CreateSample(path, time, volume, layer);
```

```java [Java]
var result = group.createSample(path, time);
var result = group.createSample(path, time, volume);
var result = group.createSample(path, time, volume, layer);
```

```python [Python]
result = group.create_sample(path, time)
result = group.create_sample(path, time, volume)
result = group.create_sample(path, time, volume, layer)
```

```go [Go]
result, _, err := group.CreateSample(ctx, options.CreateSampleOptions{Path: path, Time: time})
```

```rust [Rust]
let result = group.create_sample(CreateSampleOptions::new(path, time))?;
```

```cpp [C++]
auto result = group.create_sample(path, time);
auto result = group.create_sample(path, time, volume);
auto result = group.create_sample(path, time, volume, layer);
```

:::

**Parameters** (the fields of `CreateSampleOptions`)

| Name                                                                                                        | Type                | Required | Description                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `string` \| `null`  |          | The target layer name.                                   |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null` |          | The target group handle (takes precedence over `layer`). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`            | yes      | The sample path (relative to the mapset).                |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                 | `number`            | yes      | The sample time in milliseconds.                         |
| `volume` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Volume` (C#, Go)                             | `number` \| `null`  |          | The sample volume (`0..=100`).                           |

**Returns** [SampleHandle](/reference/sdk/models/s#SampleHandle): The new sample handle inside the group

## createSprite {#createSprite}

Create a sprite inside this group and return its layer/sprite handle.

::: code-group

```ts [TypeScript]
const result = await group.createSprite(path, origin);
const result = await group.createSprite(path, origin, position);
const result = await group.createSprite(path, origin, position, layer);
```

```ts [WebAssembly]
const result = group.createSprite(options);
```

```csharp [C#]
var result = group.CreateSprite(path, origin);
var result = group.CreateSprite(path, origin, position);
var result = group.CreateSprite(path, origin, position, layer);
```

```java [Java]
var result = group.createSprite(path, origin);
var result = group.createSprite(path, origin, position);
var result = group.createSprite(path, origin, position, layer);
```

```python [Python]
result = group.create_sprite(path, origin)
result = group.create_sprite(path, origin, position)
result = group.create_sprite(path, origin, position, layer)
```

```go [Go]
result, _, err := group.CreateSprite(ctx, options.CreateSpriteOptions{Origin: origin, Path: path})
```

```rust [Rust]
let result = group.create_sprite(CreateSpriteOptions::new(origin, path))?;
```

```cpp [C++]
auto result = group.create_sprite(path, origin);
auto result = group.create_sprite(path, origin, position);
auto result = group.create_sprite(path, origin, position, layer);
```

:::

**Parameters** (the fields of `CreateSpriteOptions`)

| Name                                                                                                        | Type                                                 | Required | Description                                               |
| ----------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | `string` \| `null`                                   |          | The target layer name.                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                  |          | The target group handle (takes precedence over `layer`).  |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)       | yes      | The sprite anchor origin.                                 |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`                                             | yes      | The texture path (relative to the mapset).                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The initial position; omitted means the sprite's default. |

**Returns** [Handle](/reference/sdk/models/h#Handle): The new sprite handle inside the group

## createText {#createText}

Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

::: code-group

```ts [TypeScript]
const result = await group.createText(text);
const result = await group.createText(text, position);
const result = await group.createText(text, position, unit);
const result = await group.createText(text, position, unit, style);
const result = await group.createText(text, position, unit, style, options);
```

```ts [WebAssembly]
const result = group.createText(options);
```

```csharp [C#]
var result = group.CreateText(text);
var result = group.CreateText(text, position);
var result = group.CreateText(text, position, unit);
var result = group.CreateText(text, position, unit, style);
var result = group.CreateText(text, position, unit, style, options);
```

```java [Java]
var result = group.createText(text);
var result = group.createText(text, position);
var result = group.createText(text, position, unit);
var result = group.createText(text, position, unit, style);
var result = group.createText(text, position, unit, style, options);
```

```python [Python]
result = group.create_text(text)
result = group.create_text(text, position)
result = group.create_text(text, position, unit)
result = group.create_text(text, position, unit, style)
result = group.create_text(text, position, unit, style, options)
```

```go [Go]
result, _, err := group.CreateText(ctx, options.LayerTextCreateOptions{Text: text})
```

```rust [Rust]
let result = group.create_text(LayerTextCreateOptions::new(text))?;
```

```cpp [C++]
auto result = group.create_text(text);
auto result = group.create_text(text, position);
auto result = group.create_text(text, position, unit);
auto result = group.create_text(text, position, unit, style);
auto result = group.create_text(text, position, unit, style, options);
```

:::

**Parameters** (the fields of `LayerTextCreateOptions`)

| Name                                                                                  | Type                                           | Required | Description                                       |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)       | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) |          | Which point of the text block sits at `position`. |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string`                                       |          | The unit image folder, relative to the mapset.    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)         | `integer`                                      | yes      | The layer (or group) handle.                      |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2)     |          | The group position in storyboard pixels.          |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)         | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The style.                                        |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)           | `string`                                       | yes      | The text.                                         |
| `unit` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unit` (C#, Go)           | [TextUnit](/reference/sdk/models/t#TextUnit)   |          | How the text is split into sprites.               |

**Returns** [LayerHandle](/reference/sdk/models/l#LayerHandle): The group holding the text's unit sprites, in reading order

## discard {#discard}

Discard the group and its contents from the storyboard, returning the top-level layer count.

::: code-group

```ts [TypeScript]
const result = await group.discard();
```

```ts [WebAssembly]
const result = group.discard();
```

```csharp [C#]
var result = group.Discard();
```

```java [Java]
var result = group.discard();
```

```python [Python]
result = group.discard()
```

```go [Go]
result, _, err := group.Discard(ctx)
```

```rust [Rust]
let result = group.discard()?;
```

```cpp [C++]
auto result = group.discard();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [GroupDiscardResult](/reference/sdk/models/g#GroupDiscardResult): The remaining top-level layer count

## discardSprite {#discardSprite}

Exclude a direct child sprite of the group from output and report whether it existed.

::: code-group

```ts [TypeScript]
const result = await group.discardSprite();
```

```ts [WebAssembly]
const result = group.discardSprite();
```

```csharp [C#]
var result = group.DiscardSprite();
```

```java [Java]
var result = group.discardSprite();
```

```python [Python]
result = group.discard_sprite()
```

```go [Go]
result, _, err := group.DiscardSprite(ctx)
```

```rust [Rust]
let result = group.discard_sprite()?;
```

```cpp [C++]
auto result = group.discard_sprite();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the sprite was discarded

## flush {#flush}

Flush zero-duration sprites from the group and return the removed count.

::: code-group

```ts [TypeScript]
const result = await group.flush();
```

```ts [WebAssembly]
const result = group.flush();
```

```csharp [C#]
var result = group.Flush();
```

```java [Java]
var result = group.flush();
```

```python [Python]
result = group.flush()
```

```go [Go]
result, _, err := group.Flush(ctx)
```

```rust [Rust]
let result = group.flush()?;
```

```cpp [C++]
auto result = group.flush();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [GroupFlushResult](/reference/sdk/models/g#GroupFlushResult): The number of sprites removed

## getAnimation {#getAnimation}

Look up a animation on the group by index.

::: code-group

```ts [TypeScript]
const result = await group.getAnimation(index);
```

```ts [WebAssembly]
const result = group.getAnimation(options);
```

```csharp [C#]
var result = group.GetAnimation(index);
```

```java [Java]
var result = group.getAnimation(index);
```

```python [Python]
result = group.get_animation(index)
```

```go [Go]
result, _, err := group.GetAnimation(ctx, options.LayerObjectOptions{Index: index})
```

```rust [Rust]
let result = group.get_animation(LayerObjectOptions::new(index))?;
```

```cpp [C++]
auto result = group.get_animation(index);
```

:::

**Parameters** (the fields of `LayerObjectOptions`)

| Name                                                                          | Type      | Required | Description                                                 |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The index among the layer's sprites, animations or samples. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer or group handle.                                  |

**Returns** [Handle](/reference/sdk/models/h#Handle): The animation handle

## getSample {#getSample}

Look up a sample on the group by index.

::: code-group

```ts [TypeScript]
const result = await group.getSample(index);
```

```ts [WebAssembly]
const result = group.getSample(options);
```

```csharp [C#]
var result = group.GetSample(index);
```

```java [Java]
var result = group.getSample(index);
```

```python [Python]
result = group.get_sample(index)
```

```go [Go]
result, _, err := group.GetSample(ctx, options.LayerObjectOptions{Index: index})
```

```rust [Rust]
let result = group.get_sample(LayerObjectOptions::new(index))?;
```

```cpp [C++]
auto result = group.get_sample(index);
```

:::

**Parameters** (the fields of `LayerObjectOptions`)

| Name                                                                          | Type      | Required | Description                                                 |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The index among the layer's sprites, animations or samples. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer or group handle.                                  |

**Returns** [SampleHandle](/reference/sdk/models/s#SampleHandle): The sample handle

## getSprite {#getSprite}

Look up a sprite (animations excluded) on the group by index.

::: code-group

```ts [TypeScript]
const result = await group.getSprite(index);
```

```ts [WebAssembly]
const result = group.getSprite(options);
```

```csharp [C#]
var result = group.GetSprite(index);
```

```java [Java]
var result = group.getSprite(index);
```

```python [Python]
result = group.get_sprite(index)
```

```go [Go]
result, _, err := group.GetSprite(ctx, options.LayerObjectOptions{Index: index})
```

```rust [Rust]
let result = group.get_sprite(LayerObjectOptions::new(index))?;
```

```cpp [C++]
auto result = group.get_sprite(index);
```

:::

**Parameters** (the fields of `LayerObjectOptions`)

| Name                                                                          | Type      | Required | Description                                                 |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The index among the layer's sprites, animations or samples. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer or group handle.                                  |

**Returns** [Handle](/reference/sdk/models/h#Handle): The sprite handle

## indexes {#indexes}

Return the group's recorded depth indexes with their lowest and highest bounds.

::: code-group

```ts [TypeScript]
const result = await group.indexes();
```

```ts [WebAssembly]
const result = group.indexes();
```

```csharp [C#]
var result = group.Indexes();
```

```java [Java]
var result = group.indexes();
```

```python [Python]
result = group.indexes()
```

```go [Go]
result, _, err := group.Indexes(ctx)
```

```rust [Rust]
let result = group.indexes()?;
```

```cpp [C++]
auto result = group.indexes();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [GroupIndexesResult](/reference/sdk/models/g#GroupIndexesResult): The group's indexes and bounds

## inScreenBounds {#inScreenBounds}

Check whether the group's sampled bounds intersect the screen at a time.

::: code-group

```ts [TypeScript]
const result = await group.inScreenBounds(time, size);
const result = await group.inScreenBounds(time, size, options);
```

```ts [WebAssembly]
const result = group.inScreenBounds(options);
```

```csharp [C#]
var result = group.InScreenBounds(time, size);
var result = group.InScreenBounds(time, size, options);
```

```java [Java]
var result = group.inScreenBounds(time, size);
var result = group.inScreenBounds(time, size, options);
```

```python [Python]
result = group.in_screen_bounds(time, size)
result = group.in_screen_bounds(time, size, options)
```

```go [Go]
result, _, err := group.InScreenBounds(ctx, options.GroupBoundsOptions{Size: size, Time: time})
```

```rust [Rust]
let result = group.in_screen_bounds(GroupBoundsOptions::new(size, time))?;
```

```cpp [C++]
auto result = group.in_screen_bounds(time, size);
auto result = group.in_screen_bounds(time, size, options);
```

:::

**Parameters** (the fields of `GroupBoundsOptions`)

| Name                                                                                                           | Type                                                 | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `bounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bounds` (C#, Go)                                | [Box2](/reference/sdk/models/b#Box2) \| `null`       |          | A custom storyboard bounds rectangle (defaults to the widescreen area). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                  | `integer`                                            | yes      | The group handle.                                                       |
| `originOffset` (TypeScript, WebAssembly, Java, Python) · `OriginOffset` (C#, Go) · `origin_offset` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | An additional origin offset in texture pixels.                          |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                    | [Vector2](/reference/sdk/models/v#Vector2)           | yes      | The group bitmap size in pixels.                                        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number`                                             | yes      | The sample time in milliseconds.                                        |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the group's bounds intersect the screen

## isActive {#isActive}

Return whether any group transform command is active at the requested time.

::: code-group

```ts [TypeScript]
const result = await group.isActive(time);
```

```ts [WebAssembly]
const result = group.isActive(options);
```

```csharp [C#]
var result = group.IsActive(time);
```

```java [Java]
var result = group.isActive(time);
```

```python [Python]
result = group.is_active(time)
```

```go [Go]
result, _, err := group.IsActive(ctx, options.GroupTimeOptions{Time: time})
```

```rust [Rust]
let result = group.is_active(GroupTimeOptions::new(time))?;
```

```cpp [C++]
auto result = group.is_active(time);
```

:::

**Parameters** (the fields of `GroupTimeOptions`)

| Name                                                                          | Type      | Required | Description                      |
| ----------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle.                |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`  | yes      | The sample time in milliseconds. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether a group command is active

## moveToBottom {#moveToBottom}

Move the group first among its siblings so it draws below them.

::: code-group

```ts [TypeScript]
const result = await group.moveToBottom();
```

```ts [WebAssembly]
const result = group.moveToBottom();
```

```csharp [C#]
var result = group.MoveToBottom();
```

```java [Java]
var result = group.moveToBottom();
```

```python [Python]
result = group.move_to_bottom()
```

```go [Go]
result, _, err := group.MoveToBottom(ctx)
```

```rust [Rust]
let result = group.move_to_bottom()?;
```

```cpp [C++]
auto result = group.move_to_bottom();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The group was moved to draw below its siblings

## moveToTop {#moveToTop}

Move the group last among its siblings so it draws above them.

::: code-group

```ts [TypeScript]
const result = await group.moveToTop();
```

```ts [WebAssembly]
const result = group.moveToTop();
```

```csharp [C#]
var result = group.MoveToTop();
```

```java [Java]
var result = group.moveToTop();
```

```python [Python]
result = group.move_to_top()
```

```go [Go]
result, _, err := group.MoveToTop(ctx)
```

```rust [Rust]
let result = group.move_to_top()?;
```

```cpp [C++]
auto result = group.move_to_top();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The group was moved to draw above its siblings

## reverseDepth {#reverseDepth}

Set whether the group's children are emitted in reverse depth order.

::: code-group

```ts [TypeScript]
const result = await group.reverseDepth(value);
```

```ts [WebAssembly]
const result = group.reverseDepth(options);
```

```csharp [C#]
var result = group.ReverseDepth(value);
```

```java [Java]
var result = group.reverseDepth(value);
```

```python [Python]
result = group.reverse_depth(value)
```

```go [Go]
result, _, err := group.ReverseDepth(ctx, options.GroupReverseDepthOptions{Value: value})
```

```rust [Rust]
let result = group.reverse_depth(GroupReverseDepthOptions::new(value))?;
```

```cpp [C++]
auto result = group.reverse_depth(value);
```

:::

**Parameters** (the fields of `GroupReverseDepthOptions`)

| Name                                                                          | Type      | Required | Description                                    |
| ----------------------------------------------------------------------------- | --------- | -------- | ---------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle.                              |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `boolean` | yes      | Whether children are emitted in reverse order. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The group reverse-depth flag was updated

## samples {#samples}

Return the sound samples directly attached to this group.

::: code-group

```ts [TypeScript]
const result = await group.samples();
```

```ts [WebAssembly]
const result = group.samples();
```

```csharp [C#]
var result = group.Samples();
```

```java [Java]
var result = group.samples();
```

```python [Python]
result = group.samples()
```

```go [Go]
result, _, err := group.Samples(ctx)
```

```rust [Rust]
let result = group.samples()?;
```

```cpp [C++]
auto result = group.samples();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [SamplesResult](/reference/sdk/models/s#SamplesResult): The group's sound samples

## setInitialState {#setInitialState}

Update the group's initial position, scale, rotation, opacity, color, anchor or flags.

::: code-group

```ts [TypeScript]
const result = await group.setInitialState();
const result = await group.setInitialState(additive);
const result = await group.setInitialState(additive, options);
```

```ts [WebAssembly]
const result = group.setInitialState(options);
```

```csharp [C#]
var result = group.SetInitialState();
var result = group.SetInitialState(additive);
var result = group.SetInitialState(additive, options);
```

```java [Java]
var result = group.setInitialState();
var result = group.setInitialState(additive);
var result = group.setInitialState(additive, options);
```

```python [Python]
result = group.set_initial_state()
result = group.set_initial_state(additive)
result = group.set_initial_state(additive, options)
```

```go [Go]
result, _, err := group.SetInitialState(ctx, options.GroupInitialStateOptions{})
```

```rust [Rust]
let result = group.set_initial_state(GroupInitialStateOptions::default())?;
```

```cpp [C++]
auto result = group.set_initial_state();
auto result = group.set_initial_state(additive);
auto result = group.set_initial_state(additive, options);
```

:::

**Parameters** (the fields of `GroupInitialStateOptions`)

| Name                                                                                      | Type                                                 | Required | Description                           |
| ----------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)       | `boolean` \| `null`                                  |          | The new initial additive flag.        |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)           | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The new initial origin anchor offset. |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | The new initial color tint.           |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++) | `boolean` \| `null`                                  |          | The new initial horizontal-flip flag. |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++) | `boolean` \| `null`                                  |          | The new initial vertical-flip flag.   |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)             | `integer`                                            | yes      | The group handle.                     |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)         | `number` \| `null`                                   |          | The new initial opacity in `0..=1`.   |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The new initial position.             |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)       | `number` \| `null`                                   |          | The new initial rotation in radians.  |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The new initial scale.                |

**Returns** [SpriteState](/reference/sdk/models/s#SpriteState): The updated group state

## sprites {#sprites}

Return the sprites directly attached to this group.

::: code-group

```ts [TypeScript]
const result = await group.sprites();
```

```ts [WebAssembly]
const result = group.sprites();
```

```csharp [C#]
var result = group.Sprites();
```

```java [Java]
var result = group.sprites();
```

```python [Python]
result = group.sprites()
```

```go [Go]
result, _, err := group.Sprites(ctx)
```

```rust [Rust]
let result = group.sprites()?;
```

```cpp [C++]
auto result = group.sprites();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [SpritesResult](/reference/sdk/models/s#SpritesResult): The group's sprites

## stateAt {#stateAt}

Sample the group's transform state at a time.

::: code-group

```ts [TypeScript]
const result = await group.stateAt(time);
```

```ts [WebAssembly]
const result = group.stateAt(options);
```

```csharp [C#]
var result = group.StateAt(time);
```

```java [Java]
var result = group.stateAt(time);
```

```python [Python]
result = group.state_at(time)
```

```go [Go]
result, _, err := group.StateAt(ctx, options.GroupTimeOptions{Time: time})
```

```rust [Rust]
let result = group.state_at(GroupTimeOptions::new(time))?;
```

```cpp [C++]
auto result = group.state_at(time);
```

:::

**Parameters** (the fields of `GroupTimeOptions`)

| Name                                                                          | Type      | Required | Description                      |
| ----------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle.                |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`  | yes      | The sample time in milliseconds. |

**Returns** [SpriteState](/reference/sdk/models/s#SpriteState): The sampled group state

## timeRange {#timeRange}

Return the group's transform command time span.

::: code-group

```ts [TypeScript]
const result = await group.timeRange();
```

```ts [WebAssembly]
const result = group.timeRange();
```

```csharp [C#]
var result = group.TimeRange();
```

```java [Java]
var result = group.timeRange();
```

```python [Python]
result = group.time_range()
```

```go [Go]
result, _, err := group.TimeRange(ctx)
```

```rust [Rust]
let result = group.time_range()?;
```

```cpp [C++]
auto result = group.time_range();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [TimeRangeResult](/reference/sdk/models/t#TimeRangeResult): The group's transform time span
