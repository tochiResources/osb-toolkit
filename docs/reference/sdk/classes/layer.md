---
title: Layer
outline: [2]
---

# Layer

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                                                | Summary                                                                                                                                                                                                                                                                                                           |
| ----------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [addIndex](#addIndex)                                 | Record a depth index on the layer or group for ordering diagnostics and exports.                                                                                                                                                                                                                                  |
| [changePosition](#changePosition)                     | Move the layer or group to a different standard osu! layer.                                                                                                                                                                                                                                                       |
| [configure](#configure)                               | Set the layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).                                                                                                                                                           |
| [createAnimation](#createAnimation)                   | Create an animation sprite on a layer or group and return its layer/sprite handle.                                                                                                                                                                                                                                |
| [createGameplayCursor](#createGameplayCursor)         | Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.                                   |
| [createGameplayHitobjects](#createGameplayHitobjects) | Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`. |
| [createGameplaySpinners](#createGameplaySpinners)     | Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.                                                                                                                                         |
| [createGroup](#createGroup)                           | Create a nested child group under this layer or group and return its handle.                                                                                                                                                                                                                                      |
| [createSample](#createSample)                         | Create a sound sample on a layer or group and return its layer/sample handle.                                                                                                                                                                                                                                     |
| [createSprite](#createSprite)                         | Create a sprite on a layer or group and return its layer/sprite handle.                                                                                                                                                                                                                                           |
| [createText](#createText)                             | Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.        |
| [discard](#discard)                                   | Discard the layer or group and its contents from the storyboard, returning the top-level layer count.                                                                                                                                                                                                             |
| [discardSprite](#discardSprite)                       | Exclude a sprite from storyboard output and report whether it existed.                                                                                                                                                                                                                                            |
| [flush](#flush)                                       | Flush zero-duration sprites from the layer or group and return the removed count.                                                                                                                                                                                                                                 |
| [getAnimation](#getAnimation)                         | Look up a animation on the layer by index.                                                                                                                                                                                                                                                                        |
| [getSample](#getSample)                               | Look up a sample on the layer by index.                                                                                                                                                                                                                                                                           |
| [getSprite](#getSprite)                               | Look up a sprite (animations excluded) on the layer by index.                                                                                                                                                                                                                                                     |
| [indexes](#indexes)                                   | Return the layer or group's recorded depth indexes with their lowest and highest bounds.                                                                                                                                                                                                                          |
| [moveToBottom](#moveToBottom)                         | Move the layer or group first among its siblings so it draws below them.                                                                                                                                                                                                                                          |
| [moveToTop](#moveToTop)                               | Move the layer or group last among its siblings so it draws above them.                                                                                                                                                                                                                                           |
| [reverseDepth](#reverseDepth)                         | Set whether the layer or group emits its children in reverse depth order.                                                                                                                                                                                                                                         |
| [samples](#samples)                                   | Return the sound samples attached to the layer or group.                                                                                                                                                                                                                                                          |
| [sprites](#sprites)                                   | Return the sprites attached to the layer or group.                                                                                                                                                                                                                                                                |

## addIndex {#addIndex}

Record a depth index on the layer or group for ordering diagnostics and exports.

::: code-group

```ts [TypeScript]
const result = await layer.addIndex(index);
```

```ts [WebAssembly]
const result = layer.addIndex(options);
```

```csharp [C#]
var result = layer.AddIndex(index);
```

```java [Java]
var result = layer.addIndex(index);
```

```python [Python]
result = layer.add_index(index)
```

```go [Go]
result, _, err := layer.AddIndex(ctx, options.GroupAddIndexOptions{Index: index})
```

```rust [Rust]
let result = layer.add_index(GroupAddIndexOptions::new(index))?;
```

```cpp [C++]
auto result = layer.add_index(index);
```

:::

**Parameters** (the fields of `GroupAddIndexOptions`)

| Name                                                                          | Type      | Required | Description          |
| ----------------------------------------------------------------------------- | --------- | -------- | -------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `number`  | yes      | The index to record. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle.    |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The depth index was recorded on the layer or group

## changePosition {#changePosition}

Move the layer or group to a different standard osu! layer.

::: code-group

```ts [TypeScript]
const result = await layer.changePosition(osbLayer);
```

```ts [WebAssembly]
const result = layer.changePosition(options);
```

```csharp [C#]
var result = layer.ChangePosition(osbLayer);
```

```java [Java]
var result = layer.changePosition(osbLayer);
```

```python [Python]
result = layer.change_position(osbLayer)
```

```go [Go]
result, _, err := layer.ChangePosition(ctx, options.GroupChangePositionOptions{OsbLayer: osbLayer})
```

```rust [Rust]
let result = layer.change_position(GroupChangePositionOptions::new(osb_layer))?;
```

```cpp [C++]
auto result = layer.change_position(osb_layer);
```

:::

**Parameters** (the fields of `GroupChangePositionOptions`)

| Name                                                                                               | Type                                         | Required | Description                 |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                    | yes      | The group handle.           |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer) | yes      | The destination osu! layer. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The layer or group was moved to the requested osu! layer

## configure {#configure}

Set the layer's or group's static configuration: reverse depth and in/out points applied to every sprite and sample in it (intersected with their own).

::: code-group

```ts [TypeScript]
const result = await layer.configure();
```

```ts [WebAssembly]
const result = layer.configure();
```

```csharp [C#]
var result = layer.Configure();
```

```java [Java]
var result = layer.configure();
```

```python [Python]
result = layer.configure()
```

```go [Go]
result, _, err := layer.Configure(ctx)
```

```rust [Rust]
let result = layer.configure()?;
```

```cpp [C++]
auto result = layer.configure();
```

:::

**Parameters**

| Name                                                                                                           | Type                                                         | Required | Description                                                                                                                                                                                                                                    |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)    | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them). Either point of a pair may be left open: it then runs to the first or last command. Pairs are resolved into ordered, merged timespans. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                  | `integer`                                                    | yes      | The layer or group handle.                                                                                                                                                                                                                     |
| `reverseDepth` (TypeScript, WebAssembly, Java, Python) · `ReverseDepth` (C#, Go) · `reverse_depth` (Rust, C++) | `boolean` \| `null`                                          |          | Whether children are emitted in reverse order.                                                                                                                                                                                                 |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The layer configuration was updated

## createAnimation {#createAnimation}

Create an animation sprite on a layer or group and return its layer/sprite handle.

::: code-group

```ts [TypeScript]
const result = await layer.createAnimation(path, frames, frameDelay, loopType, origin, position);
const result = await layer.createAnimation(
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
const result = layer.createAnimation(options);
```

```csharp [C#]
var result = layer.CreateAnimation(path, frames, frameDelay, loopType, origin, position);
var result = layer.CreateAnimation(path, frames, frameDelay, loopType, origin, position, layer);
```

```java [Java]
var result = layer.createAnimation(path, frames, frameDelay, loopType, origin, position);
var result = layer.createAnimation(path, frames, frameDelay, loopType, origin, position, layer);
```

```python [Python]
result = layer.create_animation(path, frames, frameDelay, loopType, origin, position)
result = layer.create_animation(path, frames, frameDelay, loopType, origin, position, layer)
```

```go [Go]
result, _, err := layer.CreateAnimation(ctx, options.CreateAnimationOptions{FrameDelay: frameDelay, Frames: frames, LoopType: loopType, Origin: origin, Path: path, Position: position})
```

```rust [Rust]
let result = layer.create_animation(CreateAnimationOptions::new(frame_delay, frames, loop_type, origin, path, position))?;
```

```cpp [C++]
auto result = layer.create_animation(path, frames, frame_delay, loop_type, origin, position);
auto result = layer.create_animation(path, frames, frame_delay, loop_type, origin, position, layer);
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

**Returns** [Handle](/reference/sdk/models/h#Handle): The new animation handle on the layer or group

## createGameplayCursor {#createGameplayCursor}

Create an autopilot/replay cursor (and its trail and Flashlight overlay) on this layer as a sprite group from an explicit replay, generated auto/autopilot replay or the enabled mods, using the shared gameplay options and skin. Used textures are written under `directory`.

::: code-group

```ts [TypeScript]
const result = await layer.createGameplayCursor();
const result = await layer.createGameplayCursor(beatmap);
const result = await layer.createGameplayCursor(beatmap, replayPath);
const result = await layer.createGameplayCursor(beatmap, replayPath, replayMode);
const result = await layer.createGameplayCursor(beatmap, replayPath, replayMode, gameplay);
const result = await layer.createGameplayCursor(beatmap, replayPath, replayMode, gameplay, mods);
const result = await layer.createGameplayCursor(
  beatmap,
  replayPath,
  replayMode,
  gameplay,
  mods,
  skinPath
);
const result = await layer.createGameplayCursor(
  beatmap,
  replayPath,
  replayMode,
  gameplay,
  mods,
  skinPath,
  directory
);
const result = await layer.createGameplayCursor(
  beatmap,
  replayPath,
  replayMode,
  gameplay,
  mods,
  skinPath,
  directory,
  name
);
```

```ts [WebAssembly]
const result = layer.createGameplayCursor(options);
```

```csharp [C#]
var result = layer.CreateGameplayCursor();
var result = layer.CreateGameplayCursor(beatmap);
var result = layer.CreateGameplayCursor(beatmap, replayPath);
var result = layer.CreateGameplayCursor(beatmap, replayPath, replayMode);
var result = layer.CreateGameplayCursor(beatmap, replayPath, replayMode, gameplay);
var result = layer.CreateGameplayCursor(beatmap, replayPath, replayMode, gameplay, mods);
var result = layer.CreateGameplayCursor(beatmap, replayPath, replayMode, gameplay, mods, skinPath);
var result = layer.CreateGameplayCursor(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory);
var result = layer.CreateGameplayCursor(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory, name);
```

```java [Java]
var result = layer.createGameplayCursor();
var result = layer.createGameplayCursor(beatmap);
var result = layer.createGameplayCursor(beatmap, replayPath);
var result = layer.createGameplayCursor(beatmap, replayPath, replayMode);
var result = layer.createGameplayCursor(beatmap, replayPath, replayMode, gameplay);
var result = layer.createGameplayCursor(beatmap, replayPath, replayMode, gameplay, mods);
var result = layer.createGameplayCursor(beatmap, replayPath, replayMode, gameplay, mods, skinPath);
var result = layer.createGameplayCursor(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory);
var result = layer.createGameplayCursor(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory, name);
```

```python [Python]
result = layer.create_gameplay_cursor()
result = layer.create_gameplay_cursor(beatmap)
result = layer.create_gameplay_cursor(beatmap, replayPath)
result = layer.create_gameplay_cursor(beatmap, replayPath, replayMode)
result = layer.create_gameplay_cursor(beatmap, replayPath, replayMode, gameplay)
result = layer.create_gameplay_cursor(beatmap, replayPath, replayMode, gameplay, mods)
result = layer.create_gameplay_cursor(beatmap, replayPath, replayMode, gameplay, mods, skinPath)
result = layer.create_gameplay_cursor(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory)
result = layer.create_gameplay_cursor(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory, name)
```

```go [Go]
result, _, err := layer.CreateGameplayCursor(ctx, options.LayerAutopilotCursorCreateOptions{})
```

```rust [Rust]
let result = layer.create_gameplay_cursor(LayerAutopilotCursorCreateOptions::default())?;
```

```cpp [C++]
auto result = layer.create_gameplay_cursor();
auto result = layer.create_gameplay_cursor(beatmap);
auto result = layer.create_gameplay_cursor(beatmap, replay_path);
auto result = layer.create_gameplay_cursor(beatmap, replay_path, replay_mode);
auto result = layer.create_gameplay_cursor(beatmap, replay_path, replay_mode, gameplay);
auto result = layer.create_gameplay_cursor(beatmap, replay_path, replay_mode, gameplay, mods);
auto result = layer.create_gameplay_cursor(beatmap, replay_path, replay_mode, gameplay, mods, skin_path);
auto result = layer.create_gameplay_cursor(beatmap, replay_path, replay_mode, gameplay, mods, skin_path, directory);
auto result = layer.create_gameplay_cursor(beatmap, replay_path, replay_mode, gameplay, mods, skin_path, directory, name);
```

:::

**Returns** [LayerHandle](/reference/sdk/models/l#LayerHandle): The group holding the cursor's sprites and commands

## createGameplayHitobjects {#createGameplayHitobjects}

Create the beatmap's hit objects (circles, sliders and spinners) on this layer as a sprite group: one sprite or animation per gameplay part with its move/scale/rotate/fade/color/parameter commands, using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

::: code-group

```ts [TypeScript]
const result = await layer.createGameplayHitobjects();
const result = await layer.createGameplayHitobjects(beatmap);
const result = await layer.createGameplayHitobjects(beatmap, gameplay);
const result = await layer.createGameplayHitobjects(beatmap, gameplay, mods);
const result = await layer.createGameplayHitobjects(beatmap, gameplay, mods, skinPath);
const result = await layer.createGameplayHitobjects(beatmap, gameplay, mods, skinPath, directory);
const result = await layer.createGameplayHitobjects(
  beatmap,
  gameplay,
  mods,
  skinPath,
  directory,
  name
);
```

```ts [WebAssembly]
const result = layer.createGameplayHitobjects(options);
```

```csharp [C#]
var result = layer.CreateGameplayHitobjects();
var result = layer.CreateGameplayHitobjects(beatmap);
var result = layer.CreateGameplayHitobjects(beatmap, gameplay);
var result = layer.CreateGameplayHitobjects(beatmap, gameplay, mods);
var result = layer.CreateGameplayHitobjects(beatmap, gameplay, mods, skinPath);
var result = layer.CreateGameplayHitobjects(beatmap, gameplay, mods, skinPath, directory);
var result = layer.CreateGameplayHitobjects(beatmap, gameplay, mods, skinPath, directory, name);
```

```java [Java]
var result = layer.createGameplayHitobjects();
var result = layer.createGameplayHitobjects(beatmap);
var result = layer.createGameplayHitobjects(beatmap, gameplay);
var result = layer.createGameplayHitobjects(beatmap, gameplay, mods);
var result = layer.createGameplayHitobjects(beatmap, gameplay, mods, skinPath);
var result = layer.createGameplayHitobjects(beatmap, gameplay, mods, skinPath, directory);
var result = layer.createGameplayHitobjects(beatmap, gameplay, mods, skinPath, directory, name);
```

```python [Python]
result = layer.create_gameplay_hitobjects()
result = layer.create_gameplay_hitobjects(beatmap)
result = layer.create_gameplay_hitobjects(beatmap, gameplay)
result = layer.create_gameplay_hitobjects(beatmap, gameplay, mods)
result = layer.create_gameplay_hitobjects(beatmap, gameplay, mods, skinPath)
result = layer.create_gameplay_hitobjects(beatmap, gameplay, mods, skinPath, directory)
result = layer.create_gameplay_hitobjects(beatmap, gameplay, mods, skinPath, directory, name)
```

```go [Go]
result, _, err := layer.CreateGameplayHitobjects(ctx, options.LayerHitobjectsCreateOptions{})
```

```rust [Rust]
let result = layer.create_gameplay_hitobjects(LayerHitobjectsCreateOptions::default())?;
```

```cpp [C++]
auto result = layer.create_gameplay_hitobjects();
auto result = layer.create_gameplay_hitobjects(beatmap);
auto result = layer.create_gameplay_hitobjects(beatmap, gameplay);
auto result = layer.create_gameplay_hitobjects(beatmap, gameplay, mods);
auto result = layer.create_gameplay_hitobjects(beatmap, gameplay, mods, skin_path);
auto result = layer.create_gameplay_hitobjects(beatmap, gameplay, mods, skin_path, directory);
auto result = layer.create_gameplay_hitobjects(beatmap, gameplay, mods, skin_path, directory, name);
```

:::

**Returns** [LayerHandle](/reference/sdk/models/l#LayerHandle): The group holding the gameplay's sprites and commands

## createGameplaySpinners {#createGameplaySpinners}

Create the beatmap's spinners on this layer as a sprite group using the shared gameplay options, skin and enabled mods. Used skin textures are written under `directory`.

::: code-group

```ts [TypeScript]
const result = await layer.createGameplaySpinners();
const result = await layer.createGameplaySpinners(beatmap);
const result = await layer.createGameplaySpinners(beatmap, gameplay);
const result = await layer.createGameplaySpinners(beatmap, gameplay, mods);
const result = await layer.createGameplaySpinners(beatmap, gameplay, mods, skinPath);
const result = await layer.createGameplaySpinners(beatmap, gameplay, mods, skinPath, directory);
const result = await layer.createGameplaySpinners(
  beatmap,
  gameplay,
  mods,
  skinPath,
  directory,
  name
);
```

```ts [WebAssembly]
const result = layer.createGameplaySpinners(options);
```

```csharp [C#]
var result = layer.CreateGameplaySpinners();
var result = layer.CreateGameplaySpinners(beatmap);
var result = layer.CreateGameplaySpinners(beatmap, gameplay);
var result = layer.CreateGameplaySpinners(beatmap, gameplay, mods);
var result = layer.CreateGameplaySpinners(beatmap, gameplay, mods, skinPath);
var result = layer.CreateGameplaySpinners(beatmap, gameplay, mods, skinPath, directory);
var result = layer.CreateGameplaySpinners(beatmap, gameplay, mods, skinPath, directory, name);
```

```java [Java]
var result = layer.createGameplaySpinners();
var result = layer.createGameplaySpinners(beatmap);
var result = layer.createGameplaySpinners(beatmap, gameplay);
var result = layer.createGameplaySpinners(beatmap, gameplay, mods);
var result = layer.createGameplaySpinners(beatmap, gameplay, mods, skinPath);
var result = layer.createGameplaySpinners(beatmap, gameplay, mods, skinPath, directory);
var result = layer.createGameplaySpinners(beatmap, gameplay, mods, skinPath, directory, name);
```

```python [Python]
result = layer.create_gameplay_spinners()
result = layer.create_gameplay_spinners(beatmap)
result = layer.create_gameplay_spinners(beatmap, gameplay)
result = layer.create_gameplay_spinners(beatmap, gameplay, mods)
result = layer.create_gameplay_spinners(beatmap, gameplay, mods, skinPath)
result = layer.create_gameplay_spinners(beatmap, gameplay, mods, skinPath, directory)
result = layer.create_gameplay_spinners(beatmap, gameplay, mods, skinPath, directory, name)
```

```go [Go]
result, _, err := layer.CreateGameplaySpinners(ctx, options.LayerSpinnerCreateOptions{})
```

```rust [Rust]
let result = layer.create_gameplay_spinners(LayerSpinnerCreateOptions::default())?;
```

```cpp [C++]
auto result = layer.create_gameplay_spinners();
auto result = layer.create_gameplay_spinners(beatmap);
auto result = layer.create_gameplay_spinners(beatmap, gameplay);
auto result = layer.create_gameplay_spinners(beatmap, gameplay, mods);
auto result = layer.create_gameplay_spinners(beatmap, gameplay, mods, skin_path);
auto result = layer.create_gameplay_spinners(beatmap, gameplay, mods, skin_path, directory);
auto result = layer.create_gameplay_spinners(beatmap, gameplay, mods, skin_path, directory, name);
```

:::

**Returns** [LayerHandle](/reference/sdk/models/l#LayerHandle): The group holding the spinner sprites and commands

## createGroup {#createGroup}

Create a nested child group under this layer or group and return its handle.

::: code-group

```ts [TypeScript]
const result = await layer.createGroup();
```

```ts [WebAssembly]
const result = layer.createGroup();
```

```csharp [C#]
var result = layer.CreateGroup();
```

```java [Java]
var result = layer.createGroup();
```

```python [Python]
result = layer.create_group()
```

```go [Go]
result, _, err := layer.CreateGroup(ctx)
```

```rust [Rust]
let result = layer.create_group()?;
```

```cpp [C++]
auto result = layer.create_group();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [LayerHandle](/reference/sdk/models/l#LayerHandle): The created group handle inside the parent group

## createSample {#createSample}

Create a sound sample on a layer or group and return its layer/sample handle.

::: code-group

```ts [TypeScript]
const result = await layer.createSample(path, time);
const result = await layer.createSample(path, time, volume);
const result = await layer.createSample(path, time, volume, layer);
```

```ts [WebAssembly]
const result = layer.createSample(options);
```

```csharp [C#]
var result = layer.CreateSample(path, time);
var result = layer.CreateSample(path, time, volume);
var result = layer.CreateSample(path, time, volume, layer);
```

```java [Java]
var result = layer.createSample(path, time);
var result = layer.createSample(path, time, volume);
var result = layer.createSample(path, time, volume, layer);
```

```python [Python]
result = layer.create_sample(path, time)
result = layer.create_sample(path, time, volume)
result = layer.create_sample(path, time, volume, layer)
```

```go [Go]
result, _, err := layer.CreateSample(ctx, options.CreateSampleOptions{Path: path, Time: time})
```

```rust [Rust]
let result = layer.create_sample(CreateSampleOptions::new(path, time))?;
```

```cpp [C++]
auto result = layer.create_sample(path, time);
auto result = layer.create_sample(path, time, volume);
auto result = layer.create_sample(path, time, volume, layer);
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

**Returns** [SampleHandle](/reference/sdk/models/s#SampleHandle): The new sample handle on the layer or group

## createSprite {#createSprite}

Create a sprite on a layer or group and return its layer/sprite handle.

::: code-group

```ts [TypeScript]
const result = await layer.createSprite(path, origin);
const result = await layer.createSprite(path, origin, position);
const result = await layer.createSprite(path, origin, position, layer);
```

```ts [WebAssembly]
const result = layer.createSprite(options);
```

```csharp [C#]
var result = layer.CreateSprite(path, origin);
var result = layer.CreateSprite(path, origin, position);
var result = layer.CreateSprite(path, origin, position, layer);
```

```java [Java]
var result = layer.createSprite(path, origin);
var result = layer.createSprite(path, origin, position);
var result = layer.createSprite(path, origin, position, layer);
```

```python [Python]
result = layer.create_sprite(path, origin)
result = layer.create_sprite(path, origin, position)
result = layer.create_sprite(path, origin, position, layer)
```

```go [Go]
result, _, err := layer.CreateSprite(ctx, options.CreateSpriteOptions{Origin: origin, Path: path})
```

```rust [Rust]
let result = layer.create_sprite(CreateSpriteOptions::new(origin, path))?;
```

```cpp [C++]
auto result = layer.create_sprite(path, origin);
auto result = layer.create_sprite(path, origin, position);
auto result = layer.create_sprite(path, origin, position, layer);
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

**Returns** [Handle](/reference/sdk/models/h#Handle): The new sprite handle on the layer or group

## createText {#createText}

Create a text as a sprite group on this layer: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.

::: code-group

```ts [TypeScript]
const result = await layer.createText(text);
const result = await layer.createText(text, position);
const result = await layer.createText(text, position, unit);
const result = await layer.createText(text, position, unit, style);
const result = await layer.createText(text, position, unit, style, options);
```

```ts [WebAssembly]
const result = layer.createText(options);
```

```csharp [C#]
var result = layer.CreateText(text);
var result = layer.CreateText(text, position);
var result = layer.CreateText(text, position, unit);
var result = layer.CreateText(text, position, unit, style);
var result = layer.CreateText(text, position, unit, style, options);
```

```java [Java]
var result = layer.createText(text);
var result = layer.createText(text, position);
var result = layer.createText(text, position, unit);
var result = layer.createText(text, position, unit, style);
var result = layer.createText(text, position, unit, style, options);
```

```python [Python]
result = layer.create_text(text)
result = layer.create_text(text, position)
result = layer.create_text(text, position, unit)
result = layer.create_text(text, position, unit, style)
result = layer.create_text(text, position, unit, style, options)
```

```go [Go]
result, _, err := layer.CreateText(ctx, options.LayerTextCreateOptions{Text: text})
```

```rust [Rust]
let result = layer.create_text(LayerTextCreateOptions::new(text))?;
```

```cpp [C++]
auto result = layer.create_text(text);
auto result = layer.create_text(text, position);
auto result = layer.create_text(text, position, unit);
auto result = layer.create_text(text, position, unit, style);
auto result = layer.create_text(text, position, unit, style, options);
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

Discard the layer or group and its contents from the storyboard, returning the top-level layer count.

::: code-group

```ts [TypeScript]
const result = await layer.discard();
```

```ts [WebAssembly]
const result = layer.discard();
```

```csharp [C#]
var result = layer.Discard();
```

```java [Java]
var result = layer.discard();
```

```python [Python]
result = layer.discard()
```

```go [Go]
result, _, err := layer.Discard(ctx)
```

```rust [Rust]
let result = layer.discard()?;
```

```cpp [C++]
auto result = layer.discard();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [GroupDiscardResult](/reference/sdk/models/g#GroupDiscardResult): The remaining top-level layer count

## discardSprite {#discardSprite}

Exclude a sprite from storyboard output and report whether it existed.

::: code-group

```ts [TypeScript]
const result = await layer.discardSprite();
```

```ts [WebAssembly]
const result = layer.discardSprite();
```

```csharp [C#]
var result = layer.DiscardSprite();
```

```java [Java]
var result = layer.discardSprite();
```

```python [Python]
result = layer.discard_sprite()
```

```go [Go]
result, _, err := layer.DiscardSprite(ctx)
```

```rust [Rust]
let result = layer.discard_sprite()?;
```

```cpp [C++]
auto result = layer.discard_sprite();
```

:::

**Parameters**

| Name                                                                            | Type      | Required | Description        |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)   | `integer` | yes      | The layer handle.  |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go) | `integer` | yes      | The sprite handle. |

**Returns** [BoolResult](/reference/sdk/models/b#BoolResult): Whether the sprite was discarded

## flush {#flush}

Flush zero-duration sprites from the layer or group and return the removed count.

::: code-group

```ts [TypeScript]
const result = await layer.flush();
```

```ts [WebAssembly]
const result = layer.flush();
```

```csharp [C#]
var result = layer.Flush();
```

```java [Java]
var result = layer.flush();
```

```python [Python]
result = layer.flush()
```

```go [Go]
result, _, err := layer.Flush(ctx)
```

```rust [Rust]
let result = layer.flush()?;
```

```cpp [C++]
auto result = layer.flush();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [GroupFlushResult](/reference/sdk/models/g#GroupFlushResult): The number of sprites removed

## getAnimation {#getAnimation}

Look up a animation on the layer by index.

::: code-group

```ts [TypeScript]
const result = await layer.getAnimation(index);
```

```ts [WebAssembly]
const result = layer.getAnimation(options);
```

```csharp [C#]
var result = layer.GetAnimation(index);
```

```java [Java]
var result = layer.getAnimation(index);
```

```python [Python]
result = layer.get_animation(index)
```

```go [Go]
result, _, err := layer.GetAnimation(ctx, options.LayerObjectOptions{Index: index})
```

```rust [Rust]
let result = layer.get_animation(LayerObjectOptions::new(index))?;
```

```cpp [C++]
auto result = layer.get_animation(index);
```

:::

**Parameters** (the fields of `LayerObjectOptions`)

| Name                                                                          | Type      | Required | Description                                                 |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The index among the layer's sprites, animations or samples. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer or group handle.                                  |

**Returns** [Handle](/reference/sdk/models/h#Handle): The animation handle

## getSample {#getSample}

Look up a sample on the layer by index.

::: code-group

```ts [TypeScript]
const result = await layer.getSample(index);
```

```ts [WebAssembly]
const result = layer.getSample(options);
```

```csharp [C#]
var result = layer.GetSample(index);
```

```java [Java]
var result = layer.getSample(index);
```

```python [Python]
result = layer.get_sample(index)
```

```go [Go]
result, _, err := layer.GetSample(ctx, options.LayerObjectOptions{Index: index})
```

```rust [Rust]
let result = layer.get_sample(LayerObjectOptions::new(index))?;
```

```cpp [C++]
auto result = layer.get_sample(index);
```

:::

**Parameters** (the fields of `LayerObjectOptions`)

| Name                                                                          | Type      | Required | Description                                                 |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The index among the layer's sprites, animations or samples. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer or group handle.                                  |

**Returns** [SampleHandle](/reference/sdk/models/s#SampleHandle): The sample handle

## getSprite {#getSprite}

Look up a sprite (animations excluded) on the layer by index.

::: code-group

```ts [TypeScript]
const result = await layer.getSprite(index);
```

```ts [WebAssembly]
const result = layer.getSprite(options);
```

```csharp [C#]
var result = layer.GetSprite(index);
```

```java [Java]
var result = layer.getSprite(index);
```

```python [Python]
result = layer.get_sprite(index)
```

```go [Go]
result, _, err := layer.GetSprite(ctx, options.LayerObjectOptions{Index: index})
```

```rust [Rust]
let result = layer.get_sprite(LayerObjectOptions::new(index))?;
```

```cpp [C++]
auto result = layer.get_sprite(index);
```

:::

**Parameters** (the fields of `LayerObjectOptions`)

| Name                                                                          | Type      | Required | Description                                                 |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The index among the layer's sprites, animations or samples. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer or group handle.                                  |

**Returns** [Handle](/reference/sdk/models/h#Handle): The sprite handle

## indexes {#indexes}

Return the layer or group's recorded depth indexes with their lowest and highest bounds.

::: code-group

```ts [TypeScript]
const result = await layer.indexes();
```

```ts [WebAssembly]
const result = layer.indexes();
```

```csharp [C#]
var result = layer.Indexes();
```

```java [Java]
var result = layer.indexes();
```

```python [Python]
result = layer.indexes()
```

```go [Go]
result, _, err := layer.Indexes(ctx)
```

```rust [Rust]
let result = layer.indexes()?;
```

```cpp [C++]
auto result = layer.indexes();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [GroupIndexesResult](/reference/sdk/models/g#GroupIndexesResult): The layer or group's indexes and bounds

## moveToBottom {#moveToBottom}

Move the layer or group first among its siblings so it draws below them.

::: code-group

```ts [TypeScript]
const result = await layer.moveToBottom();
```

```ts [WebAssembly]
const result = layer.moveToBottom();
```

```csharp [C#]
var result = layer.MoveToBottom();
```

```java [Java]
var result = layer.moveToBottom();
```

```python [Python]
result = layer.move_to_bottom()
```

```go [Go]
result, _, err := layer.MoveToBottom(ctx)
```

```rust [Rust]
let result = layer.move_to_bottom()?;
```

```cpp [C++]
auto result = layer.move_to_bottom();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The layer or group was moved to draw below its siblings

## moveToTop {#moveToTop}

Move the layer or group last among its siblings so it draws above them.

::: code-group

```ts [TypeScript]
const result = await layer.moveToTop();
```

```ts [WebAssembly]
const result = layer.moveToTop();
```

```csharp [C#]
var result = layer.MoveToTop();
```

```java [Java]
var result = layer.moveToTop();
```

```python [Python]
result = layer.move_to_top()
```

```go [Go]
result, _, err := layer.MoveToTop(ctx)
```

```rust [Rust]
let result = layer.move_to_top()?;
```

```cpp [C++]
auto result = layer.move_to_top();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The layer or group was moved to draw above its siblings

## reverseDepth {#reverseDepth}

Set whether the layer or group emits its children in reverse depth order.

::: code-group

```ts [TypeScript]
const result = await layer.reverseDepth(value);
```

```ts [WebAssembly]
const result = layer.reverseDepth(options);
```

```csharp [C#]
var result = layer.ReverseDepth(value);
```

```java [Java]
var result = layer.reverseDepth(value);
```

```python [Python]
result = layer.reverse_depth(value)
```

```go [Go]
result, _, err := layer.ReverseDepth(ctx, options.GroupReverseDepthOptions{Value: value})
```

```rust [Rust]
let result = layer.reverse_depth(GroupReverseDepthOptions::new(value))?;
```

```cpp [C++]
auto result = layer.reverse_depth(value);
```

:::

**Parameters** (the fields of `GroupReverseDepthOptions`)

| Name                                                                          | Type      | Required | Description                                    |
| ----------------------------------------------------------------------------- | --------- | -------- | ---------------------------------------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle.                              |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `boolean` | yes      | Whether children are emitted in reverse order. |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The layer or group reverse-depth flag was updated

## samples {#samples}

Return the sound samples attached to the layer or group.

::: code-group

```ts [TypeScript]
const result = await layer.samples();
```

```ts [WebAssembly]
const result = layer.samples();
```

```csharp [C#]
var result = layer.Samples();
```

```java [Java]
var result = layer.samples();
```

```python [Python]
result = layer.samples()
```

```go [Go]
result, _, err := layer.Samples(ctx)
```

```rust [Rust]
let result = layer.samples()?;
```

```cpp [C++]
auto result = layer.samples();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [SamplesResult](/reference/sdk/models/s#SamplesResult): The layer or group's sound samples

## sprites {#sprites}

Return the sprites attached to the layer or group.

::: code-group

```ts [TypeScript]
const result = await layer.sprites();
```

```ts [WebAssembly]
const result = layer.sprites();
```

```csharp [C#]
var result = layer.Sprites();
```

```java [Java]
var result = layer.sprites();
```

```python [Python]
result = layer.sprites()
```

```go [Go]
result, _, err := layer.Sprites(ctx)
```

```rust [Rust]
let result = layer.sprites()?;
```

```cpp [C++]
auto result = layer.sprites();
```

:::

**Parameters**

| Name                                                                          | Type      | Required | Description       |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

**Returns** [SpritesResult](/reference/sdk/models/s#SpritesResult): The layer or group's sprites
