---
title: Layer2d
outline: [2]
---

# Layer2d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

Derived classes: [EffectLayer2d](/reference/sdk/classes/effectlayer2d).

| Method                                                    | Summary                                                                                                                                                                                                                                   |
| --------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [createAnimation](#createAnimation)                       | Create a 2D animation on the layer; the layer is assigned from this layer.                                                                                                                                                                |
| [createGameplayCursor2d](#createGameplayCursor2d)         | Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.                                     |
| [createGameplayHitobjects2d](#createGameplayHitobjects2d) | Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.                            |
| [createGameplaySpinners2d](#createGameplaySpinners2d)     | Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.                                                                |
| [createLine](#createLine)                                 | Create a 2D line on the layer; the layer is assigned from this layer.                                                                                                                                                                     |
| [createMesh](#createMesh)                                 | Create a 2D mesh on the layer; the layer is assigned from this layer.                                                                                                                                                                     |
| [createSprite](#createSprite)                             | Create a 2D sprite on the layer; the layer is assigned from this layer.                                                                                                                                                                   |
| [createText](#createText)                                 | Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units. |
| [createTriangle](#createTriangle)                         | Create a 2D triangle on the layer; the layer is assigned from this layer.                                                                                                                                                                 |
| [getAnimation](#getAnimation)                             | Look up a 2D animation created on the layer by index or name.                                                                                                                                                                             |
| [getLine](#getLine)                                       | Look up a 2D line created on the layer by index or name.                                                                                                                                                                                  |
| [getMesh](#getMesh)                                       | Look up a 2D mesh created on the layer by index or name.                                                                                                                                                                                  |
| [getSprite](#getSprite)                                   | Look up a 2D sprite created on the layer by index or name.                                                                                                                                                                                |
| [getTriangle](#getTriangle)                               | Look up a 2D triangle created on the layer by index or name.                                                                                                                                                                              |

## createAnimation {#createAnimation}

Create a 2D animation on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = layer2d.createAnimation(texturePath);
const result = layer2d.createAnimation(texturePath, origin);
const result = layer2d.createAnimation(texturePath, origin, name);
const result = layer2d.createAnimation(texturePath, origin, name, options);
```

```ts [WebAssembly]
const result = layer2d.createAnimation(options);
```

```csharp [C#]
var result = layer2d.CreateAnimation(texturePath);
var result = layer2d.CreateAnimation(texturePath, origin);
var result = layer2d.CreateAnimation(texturePath, origin, name);
var result = layer2d.CreateAnimation(texturePath, origin, name, options);
```

```java [Java]
var result = layer2d.createAnimation(texturePath);
var result = layer2d.createAnimation(texturePath, origin);
var result = layer2d.createAnimation(texturePath, origin, name);
var result = layer2d.createAnimation(texturePath, origin, name, options);
```

```python [Python]
result = layer2d.create_animation(texturePath)
result = layer2d.create_animation(texturePath, origin)
result = layer2d.create_animation(texturePath, origin, name)
result = layer2d.create_animation(texturePath, origin, name, options)
```

```go [Go]
result, _, err := layer2d.CreateAnimation(ctx, options.Layer2dSpriteCreateOptions{TexturePath: texturePath})
```

```rust [Rust]
let result = layer2d.create_animation(Layer2dSpriteCreateOptions::new(texture_path))?;
```

```cpp [C++]
auto result = layer2d.create_animation(texture_path);
auto result = layer2d.create_animation(texture_path, origin);
auto result = layer2d.create_animation(texture_path, origin, name);
auto result = layer2d.create_animation(texture_path, origin, name, options);
```

:::

**Parameters** (the fields of `Layer2dSpriteCreateOptions`)

| Name                                                                                                        | Type                                                         | Required | Description                                         |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | --------------------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                         | `boolean` \| `null`                                          |          | Whether the sprite composites additively.           |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++) | `boolean`                                                    |          | Whether depth-of-field fallbacks are disabled.      |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)          | `integer`                                                    |          | The active depth-of-field level.                    |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)    | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]     |          | Depth-of-field fallback textures.                   |
| `frameDelay` (TypeScript, WebAssembly, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++)    | `number` \| `null`                                           |          | Optional animation frame delay in milliseconds.     |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)                             | `integer` \| `null`                                          |          | Optional animation frame count.                     |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++) | `boolean`                                                    |          | Whether level-of-detail fallbacks are disabled.     |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)          | `integer`                                                    |          | The active level-of-detail level.                   |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)    | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]     |          | Level-of-detail fallback textures.                  |
| `loopType` (TypeScript, WebAssembly, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)          | [OsbLoopType](/reference/sdk/models/o#OsbLoopType) \| `null` |          | Optional animation loop mode.                       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                           |          | An optional sprite node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null`     |          | The 2D anchor origin.                               |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                     | yes      | The sprite texture path.                            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer2d](/reference/sdk/models/l#Layer2d)                   | yes      | The layer the object is created on.                 |

**Returns** [Animation2d](/reference/sdk/classes/animation2d): Create a 2D animation on the layer; the layer is assigned from this layer.

## createGameplayCursor2d {#createGameplayCursor2d}

Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

::: code-group

```ts [TypeScript]
const result = layer2d.createGameplayCursor2d();
const result = layer2d.createGameplayCursor2d(beatmap);
const result = layer2d.createGameplayCursor2d(beatmap, replayPath);
const result = layer2d.createGameplayCursor2d(beatmap, replayPath, replayMode);
const result = layer2d.createGameplayCursor2d(beatmap, replayPath, replayMode, gameplay);
const result = layer2d.createGameplayCursor2d(beatmap, replayPath, replayMode, gameplay, mods);
const result = layer2d.createGameplayCursor2d(
    beatmap,
    replayPath,
    replayMode,
    gameplay,
    mods,
    skinPath
);
const result = layer2d.createGameplayCursor2d(
    beatmap,
    replayPath,
    replayMode,
    gameplay,
    mods,
    skinPath,
    directory
);
const result = layer2d.createGameplayCursor2d(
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
const result = layer2d.createGameplayCursor2d(options);
```

```csharp [C#]
var result = layer2d.CreateGameplayCursor2d();
var result = layer2d.CreateGameplayCursor2d(beatmap);
var result = layer2d.CreateGameplayCursor2d(beatmap, replayPath);
var result = layer2d.CreateGameplayCursor2d(beatmap, replayPath, replayMode);
var result = layer2d.CreateGameplayCursor2d(beatmap, replayPath, replayMode, gameplay);
var result = layer2d.CreateGameplayCursor2d(beatmap, replayPath, replayMode, gameplay, mods);
var result = layer2d.CreateGameplayCursor2d(beatmap, replayPath, replayMode, gameplay, mods, skinPath);
var result = layer2d.CreateGameplayCursor2d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory);
var result = layer2d.CreateGameplayCursor2d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory, name);
```

```java [Java]
var result = layer2d.createGameplayCursor2d();
var result = layer2d.createGameplayCursor2d(beatmap);
var result = layer2d.createGameplayCursor2d(beatmap, replayPath);
var result = layer2d.createGameplayCursor2d(beatmap, replayPath, replayMode);
var result = layer2d.createGameplayCursor2d(beatmap, replayPath, replayMode, gameplay);
var result = layer2d.createGameplayCursor2d(beatmap, replayPath, replayMode, gameplay, mods);
var result = layer2d.createGameplayCursor2d(beatmap, replayPath, replayMode, gameplay, mods, skinPath);
var result = layer2d.createGameplayCursor2d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory);
var result = layer2d.createGameplayCursor2d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory, name);
```

```python [Python]
result = layer2d.create_gameplay_cursor2d()
result = layer2d.create_gameplay_cursor2d(beatmap)
result = layer2d.create_gameplay_cursor2d(beatmap, replayPath)
result = layer2d.create_gameplay_cursor2d(beatmap, replayPath, replayMode)
result = layer2d.create_gameplay_cursor2d(beatmap, replayPath, replayMode, gameplay)
result = layer2d.create_gameplay_cursor2d(beatmap, replayPath, replayMode, gameplay, mods)
result = layer2d.create_gameplay_cursor2d(beatmap, replayPath, replayMode, gameplay, mods, skinPath)
result = layer2d.create_gameplay_cursor2d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory)
result = layer2d.create_gameplay_cursor2d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory, name)
```

```go [Go]
result, _, err := layer2d.CreateGameplayCursor2d(ctx, options.Layer2dAutopilotCursorCreateOptions{})
```

```rust [Rust]
let result = layer2d.create_gameplay_cursor2d(Layer2dAutopilotCursorCreateOptions::default())?;
```

```cpp [C++]
auto result = layer2d.create_gameplay_cursor2d();
auto result = layer2d.create_gameplay_cursor2d(beatmap);
auto result = layer2d.create_gameplay_cursor2d(beatmap, replay_path);
auto result = layer2d.create_gameplay_cursor2d(beatmap, replay_path, replay_mode);
auto result = layer2d.create_gameplay_cursor2d(beatmap, replay_path, replay_mode, gameplay);
auto result = layer2d.create_gameplay_cursor2d(beatmap, replay_path, replay_mode, gameplay, mods);
auto result = layer2d.create_gameplay_cursor2d(beatmap, replay_path, replay_mode, gameplay, mods, skin_path);
auto result = layer2d.create_gameplay_cursor2d(beatmap, replay_path, replay_mode, gameplay, mods, skin_path, directory);
auto result = layer2d.create_gameplay_cursor2d(beatmap, replay_path, replay_mode, gameplay, mods, skin_path, directory, name);
```

:::

**Parameters** (the fields of `Layer2dAutopilotCursorCreateOptions`)

| Name                                                                                                     | Type                                                                 | Required | Description                                                                                                                                     |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                        | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                                               |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go)                    | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                                       |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                      | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                                          |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                              | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.                       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                              | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                                                |
| `replayMode` (TypeScript, WebAssembly, Java, Python) · `ReplayMode` (C#, Go) · `replay_mode` (Rust, C++) | [ReplayMode](/reference/sdk/models/r#ReplayMode) \| `null`           |          | How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor). |
| `replayPath` (TypeScript, WebAssembly, Java, Python) · `ReplayPath` (C#, Go) · `replay_path` (Rust, C++) | `string` \| `null`                                                   |          | An `.osr` replay file whose cursor is drawn; wins over `replayMode`.                                                                            |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++)       | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                                                 |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                            | [Layer2d](/reference/sdk/models/l#Layer2d)                           | yes      | The layer to create the cursor on.                                                                                                              |

**Returns** [Node2d](/reference/sdk/classes/node2d): Create an autopilot/replay cursor on the layer as one 2D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

## createGameplayHitobjects2d {#createGameplayHitobjects2d}

Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

::: code-group

```ts [TypeScript]
const result = layer2d.createGameplayHitobjects2d();
const result = layer2d.createGameplayHitobjects2d(beatmap);
const result = layer2d.createGameplayHitobjects2d(beatmap, gameplay);
const result = layer2d.createGameplayHitobjects2d(beatmap, gameplay, mods);
const result = layer2d.createGameplayHitobjects2d(beatmap, gameplay, mods, skinPath);
const result = layer2d.createGameplayHitobjects2d(beatmap, gameplay, mods, skinPath, directory);
const result = layer2d.createGameplayHitobjects2d(
    beatmap,
    gameplay,
    mods,
    skinPath,
    directory,
    name
);
```

```ts [WebAssembly]
const result = layer2d.createGameplayHitobjects2d(options);
```

```csharp [C#]
var result = layer2d.CreateGameplayHitobjects2d();
var result = layer2d.CreateGameplayHitobjects2d(beatmap);
var result = layer2d.CreateGameplayHitobjects2d(beatmap, gameplay);
var result = layer2d.CreateGameplayHitobjects2d(beatmap, gameplay, mods);
var result = layer2d.CreateGameplayHitobjects2d(beatmap, gameplay, mods, skinPath);
var result = layer2d.CreateGameplayHitobjects2d(beatmap, gameplay, mods, skinPath, directory);
var result = layer2d.CreateGameplayHitobjects2d(beatmap, gameplay, mods, skinPath, directory, name);
```

```java [Java]
var result = layer2d.createGameplayHitobjects2d();
var result = layer2d.createGameplayHitobjects2d(beatmap);
var result = layer2d.createGameplayHitobjects2d(beatmap, gameplay);
var result = layer2d.createGameplayHitobjects2d(beatmap, gameplay, mods);
var result = layer2d.createGameplayHitobjects2d(beatmap, gameplay, mods, skinPath);
var result = layer2d.createGameplayHitobjects2d(beatmap, gameplay, mods, skinPath, directory);
var result = layer2d.createGameplayHitobjects2d(beatmap, gameplay, mods, skinPath, directory, name);
```

```python [Python]
result = layer2d.create_gameplay_hitobjects2d()
result = layer2d.create_gameplay_hitobjects2d(beatmap)
result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay)
result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay, mods)
result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay, mods, skinPath)
result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay, mods, skinPath, directory)
result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay, mods, skinPath, directory, name)
```

```go [Go]
result, _, err := layer2d.CreateGameplayHitobjects2d(ctx, options.Layer2dHitobjectsCreateOptions{})
```

```rust [Rust]
let result = layer2d.create_gameplay_hitobjects2d(Layer2dHitobjectsCreateOptions::default())?;
```

```cpp [C++]
auto result = layer2d.create_gameplay_hitobjects2d();
auto result = layer2d.create_gameplay_hitobjects2d(beatmap);
auto result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay);
auto result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay, mods);
auto result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay, mods, skin_path);
auto result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay, mods, skin_path, directory);
auto result = layer2d.create_gameplay_hitobjects2d(beatmap, gameplay, mods, skin_path, directory, name);
```

:::

**Parameters** (the fields of `Layer2dHitobjectsCreateOptions`)

| Name                                                                                               | Type                                                                 | Required | Description                                                                                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                  | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                         |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go)              | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                 |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                    |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                        | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                          |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++) | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                           |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | [Layer2d](/reference/sdk/models/l#Layer2d)                           | yes      | The layer to create the objects on.                                                                                       |

**Returns** [Node2d](/reference/sdk/classes/node2d): Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 2D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

## createGameplaySpinners2d {#createGameplaySpinners2d}

Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

::: code-group

```ts [TypeScript]
const result = layer2d.createGameplaySpinners2d();
const result = layer2d.createGameplaySpinners2d(beatmap);
const result = layer2d.createGameplaySpinners2d(beatmap, gameplay);
const result = layer2d.createGameplaySpinners2d(beatmap, gameplay, mods);
const result = layer2d.createGameplaySpinners2d(beatmap, gameplay, mods, skinPath);
const result = layer2d.createGameplaySpinners2d(beatmap, gameplay, mods, skinPath, directory);
const result = layer2d.createGameplaySpinners2d(beatmap, gameplay, mods, skinPath, directory, name);
```

```ts [WebAssembly]
const result = layer2d.createGameplaySpinners2d(options);
```

```csharp [C#]
var result = layer2d.CreateGameplaySpinners2d();
var result = layer2d.CreateGameplaySpinners2d(beatmap);
var result = layer2d.CreateGameplaySpinners2d(beatmap, gameplay);
var result = layer2d.CreateGameplaySpinners2d(beatmap, gameplay, mods);
var result = layer2d.CreateGameplaySpinners2d(beatmap, gameplay, mods, skinPath);
var result = layer2d.CreateGameplaySpinners2d(beatmap, gameplay, mods, skinPath, directory);
var result = layer2d.CreateGameplaySpinners2d(beatmap, gameplay, mods, skinPath, directory, name);
```

```java [Java]
var result = layer2d.createGameplaySpinners2d();
var result = layer2d.createGameplaySpinners2d(beatmap);
var result = layer2d.createGameplaySpinners2d(beatmap, gameplay);
var result = layer2d.createGameplaySpinners2d(beatmap, gameplay, mods);
var result = layer2d.createGameplaySpinners2d(beatmap, gameplay, mods, skinPath);
var result = layer2d.createGameplaySpinners2d(beatmap, gameplay, mods, skinPath, directory);
var result = layer2d.createGameplaySpinners2d(beatmap, gameplay, mods, skinPath, directory, name);
```

```python [Python]
result = layer2d.create_gameplay_spinners2d()
result = layer2d.create_gameplay_spinners2d(beatmap)
result = layer2d.create_gameplay_spinners2d(beatmap, gameplay)
result = layer2d.create_gameplay_spinners2d(beatmap, gameplay, mods)
result = layer2d.create_gameplay_spinners2d(beatmap, gameplay, mods, skinPath)
result = layer2d.create_gameplay_spinners2d(beatmap, gameplay, mods, skinPath, directory)
result = layer2d.create_gameplay_spinners2d(beatmap, gameplay, mods, skinPath, directory, name)
```

```go [Go]
result, _, err := layer2d.CreateGameplaySpinners2d(ctx, options.Layer2dSpinnerCreateOptions{})
```

```rust [Rust]
let result = layer2d.create_gameplay_spinners2d(Layer2dSpinnerCreateOptions::default())?;
```

```cpp [C++]
auto result = layer2d.create_gameplay_spinners2d();
auto result = layer2d.create_gameplay_spinners2d(beatmap);
auto result = layer2d.create_gameplay_spinners2d(beatmap, gameplay);
auto result = layer2d.create_gameplay_spinners2d(beatmap, gameplay, mods);
auto result = layer2d.create_gameplay_spinners2d(beatmap, gameplay, mods, skin_path);
auto result = layer2d.create_gameplay_spinners2d(beatmap, gameplay, mods, skin_path, directory);
auto result = layer2d.create_gameplay_spinners2d(beatmap, gameplay, mods, skin_path, directory, name);
```

:::

**Parameters** (the fields of `Layer2dSpinnerCreateOptions`)

| Name                                                                                               | Type                                                                 | Required | Description                                                                                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                  | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                         |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go)              | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                 |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                    |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                        | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                          |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++) | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                           |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | [Layer2d](/reference/sdk/models/l#Layer2d)                           | yes      | The layer to create the spinners on.                                                                                      |

**Returns** [Node2d](/reference/sdk/classes/node2d): Create the beatmap's spinners on the layer as one 2D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

## createLine {#createLine}

Create a 2D line on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = layer2d.createLine(texturePath);
const result = layer2d.createLine(texturePath, bitmapSize);
const result = layer2d.createLine(texturePath, bitmapSize, origin);
const result = layer2d.createLine(texturePath, bitmapSize, origin, name);
```

```ts [WebAssembly]
const result = layer2d.createLine(options);
```

```csharp [C#]
var result = layer2d.CreateLine(texturePath);
var result = layer2d.CreateLine(texturePath, bitmapSize);
var result = layer2d.CreateLine(texturePath, bitmapSize, origin);
var result = layer2d.CreateLine(texturePath, bitmapSize, origin, name);
```

```java [Java]
var result = layer2d.createLine(texturePath);
var result = layer2d.createLine(texturePath, bitmapSize);
var result = layer2d.createLine(texturePath, bitmapSize, origin);
var result = layer2d.createLine(texturePath, bitmapSize, origin, name);
```

```python [Python]
result = layer2d.create_line(texturePath)
result = layer2d.create_line(texturePath, bitmapSize)
result = layer2d.create_line(texturePath, bitmapSize, origin)
result = layer2d.create_line(texturePath, bitmapSize, origin, name)
```

```go [Go]
result, _, err := layer2d.CreateLine(ctx, options.Layer2dLineCreateOptions{TexturePath: texturePath})
```

```rust [Rust]
let result = layer2d.create_line(Layer2dLineCreateOptions::new(texture_path))?;
```

```cpp [C++]
auto result = layer2d.create_line(texture_path);
auto result = layer2d.create_line(texture_path, bitmap_size);
auto result = layer2d.create_line(texture_path, bitmap_size, origin);
auto result = layer2d.create_line(texture_path, bitmap_size, origin, name);
```

:::

**Parameters** (the fields of `Layer2dLineCreateOptions`)

| Name                                                                                                        | Type                                                     | Required | Description                                       |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion.       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | An optional line node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The line anchor origin.                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                 | yes      | The line texture path.                            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer2d](/reference/sdk/models/l#Layer2d)               | yes      | The layer the object is created on.               |

**Returns** [Line2d](/reference/sdk/classes/line2d): Create a 2D line on the layer; the layer is assigned from this layer.

## createMesh {#createMesh}

Create a 2D mesh on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = layer2d.createMesh();
const result = layer2d.createMesh(texturePath);
const result = layer2d.createMesh(texturePath, origin);
const result = layer2d.createMesh(texturePath, origin, name);
const result = layer2d.createMesh(texturePath, origin, name, options);
```

```ts [WebAssembly]
const result = layer2d.createMesh(options);
```

```csharp [C#]
var result = layer2d.CreateMesh();
var result = layer2d.CreateMesh(texturePath);
var result = layer2d.CreateMesh(texturePath, origin);
var result = layer2d.CreateMesh(texturePath, origin, name);
var result = layer2d.CreateMesh(texturePath, origin, name, options);
```

```java [Java]
var result = layer2d.createMesh();
var result = layer2d.createMesh(texturePath);
var result = layer2d.createMesh(texturePath, origin);
var result = layer2d.createMesh(texturePath, origin, name);
var result = layer2d.createMesh(texturePath, origin, name, options);
```

```python [Python]
result = layer2d.create_mesh()
result = layer2d.create_mesh(texturePath)
result = layer2d.create_mesh(texturePath, origin)
result = layer2d.create_mesh(texturePath, origin, name)
result = layer2d.create_mesh(texturePath, origin, name, options)
```

```go [Go]
result, _, err := layer2d.CreateMesh(ctx, options.Layer2dMeshCreateOptions{})
```

```rust [Rust]
let result = layer2d.create_mesh(Layer2dMeshCreateOptions::default())?;
```

```cpp [C++]
auto result = layer2d.create_mesh();
auto result = layer2d.create_mesh(texture_path);
auto result = layer2d.create_mesh(texture_path, origin);
auto result = layer2d.create_mesh(texture_path, origin, name);
auto result = layer2d.create_mesh(texture_path, origin, name, options);
```

:::

**Parameters** (the fields of `Layer2dMeshCreateOptions`)

| Name                                                                                                        | Type                                                     | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | A label for debugging.                      |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The texture anchor origin.                  |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string` \| `null`                                       |          | The default texture path.                   |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer2d](/reference/sdk/models/l#Layer2d)               | yes      | The layer the object is created on.         |

**Returns** [Mesh2d](/reference/sdk/classes/mesh2d): Create a 2D mesh on the layer; the layer is assigned from this layer.

## createSprite {#createSprite}

Create a 2D sprite on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = layer2d.createSprite(texturePath);
const result = layer2d.createSprite(texturePath, origin);
const result = layer2d.createSprite(texturePath, origin, name);
const result = layer2d.createSprite(texturePath, origin, name, options);
```

```ts [WebAssembly]
const result = layer2d.createSprite(options);
```

```csharp [C#]
var result = layer2d.CreateSprite(texturePath);
var result = layer2d.CreateSprite(texturePath, origin);
var result = layer2d.CreateSprite(texturePath, origin, name);
var result = layer2d.CreateSprite(texturePath, origin, name, options);
```

```java [Java]
var result = layer2d.createSprite(texturePath);
var result = layer2d.createSprite(texturePath, origin);
var result = layer2d.createSprite(texturePath, origin, name);
var result = layer2d.createSprite(texturePath, origin, name, options);
```

```python [Python]
result = layer2d.create_sprite(texturePath)
result = layer2d.create_sprite(texturePath, origin)
result = layer2d.create_sprite(texturePath, origin, name)
result = layer2d.create_sprite(texturePath, origin, name, options)
```

```go [Go]
result, _, err := layer2d.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{TexturePath: texturePath})
```

```rust [Rust]
let result = layer2d.create_sprite(Layer2dSpriteCreateOptions::new(texture_path))?;
```

```cpp [C++]
auto result = layer2d.create_sprite(texture_path);
auto result = layer2d.create_sprite(texture_path, origin);
auto result = layer2d.create_sprite(texture_path, origin, name);
auto result = layer2d.create_sprite(texture_path, origin, name, options);
```

:::

**Parameters** (the fields of `Layer2dSpriteCreateOptions`)

| Name                                                                                                        | Type                                                         | Required | Description                                         |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | --------------------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                         | `boolean` \| `null`                                          |          | Whether the sprite composites additively.           |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++) | `boolean`                                                    |          | Whether depth-of-field fallbacks are disabled.      |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)          | `integer`                                                    |          | The active depth-of-field level.                    |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)    | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]     |          | Depth-of-field fallback textures.                   |
| `frameDelay` (TypeScript, WebAssembly, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++)    | `number` \| `null`                                           |          | Optional animation frame delay in milliseconds.     |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)                             | `integer` \| `null`                                          |          | Optional animation frame count.                     |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++) | `boolean`                                                    |          | Whether level-of-detail fallbacks are disabled.     |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)          | `integer`                                                    |          | The active level-of-detail level.                   |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)    | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]     |          | Level-of-detail fallback textures.                  |
| `loopType` (TypeScript, WebAssembly, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)          | [OsbLoopType](/reference/sdk/models/o#OsbLoopType) \| `null` |          | Optional animation loop mode.                       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                           |          | An optional sprite node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null`     |          | The 2D anchor origin.                               |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                     | yes      | The sprite texture path.                            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer2d](/reference/sdk/models/l#Layer2d)                   | yes      | The layer the object is created on.                 |

**Returns** [Sprite2d](/reference/sdk/classes/sprite2d): Create a 2D sprite on the layer; the layer is assigned from this layer.

## createText {#createText}

Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

::: code-group

```ts [TypeScript]
const result = layer2d.createText(text);
const result = layer2d.createText(text, position);
const result = layer2d.createText(text, position, unit);
const result = layer2d.createText(text, position, unit, style);
const result = layer2d.createText(text, position, unit, style, options);
```

```ts [WebAssembly]
const result = layer2d.createText(options);
```

```csharp [C#]
var result = layer2d.CreateText(text);
var result = layer2d.CreateText(text, position);
var result = layer2d.CreateText(text, position, unit);
var result = layer2d.CreateText(text, position, unit, style);
var result = layer2d.CreateText(text, position, unit, style, options);
```

```java [Java]
var result = layer2d.createText(text);
var result = layer2d.createText(text, position);
var result = layer2d.createText(text, position, unit);
var result = layer2d.createText(text, position, unit, style);
var result = layer2d.createText(text, position, unit, style, options);
```

```python [Python]
result = layer2d.create_text(text)
result = layer2d.create_text(text, position)
result = layer2d.create_text(text, position, unit)
result = layer2d.create_text(text, position, unit, style)
result = layer2d.create_text(text, position, unit, style, options)
```

```go [Go]
result, _, err := layer2d.CreateText(ctx, options.Layer2dTextCreateOptions{Text: text})
```

```rust [Rust]
let result = layer2d.create_text(Layer2dTextCreateOptions::new(text))?;
```

```cpp [C++]
auto result = layer2d.create_text(text);
auto result = layer2d.create_text(text, position);
auto result = layer2d.create_text(text, position, unit);
auto result = layer2d.create_text(text, position, unit, style);
auto result = layer2d.create_text(text, position, unit, style, options);
```

:::

**Parameters** (the fields of `Layer2dTextCreateOptions`)

| Name                                                                                  | Type                                           | Required | Description                                                   |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)       | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) |          | The point of the text placed at `position`.                   |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string`                                       |          | The mapset-relative directory the unit images are written to. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)         | [Layer2d](/reference/sdk/models/l#Layer2d)     | yes      | The layer to create the text on.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)           | `string` \| `null`                             |          | An optional node name.                                        |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2)     |          | Where the text's anchor is placed.                            |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)         | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The text style.                                               |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)           | `string`                                       | yes      | The text to render.                                           |
| `unit` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unit` (C#, Go)           | [TextUnit](/reference/sdk/models/t#TextUnit)   |          | Which units become separate sprites.                          |

**Returns** [Node2d](/reference/sdk/classes/node2d): Create a text on the layer: a 2D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order (`getChild(index)`), so node commands animate the whole text and child commands single units.

## createTriangle {#createTriangle}

Create a 2D triangle on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = layer2d.createTriangle(texturePath);
const result = layer2d.createTriangle(texturePath, bitmapSize);
const result = layer2d.createTriangle(texturePath, bitmapSize, origin);
const result = layer2d.createTriangle(texturePath, bitmapSize, origin, name);
```

```ts [WebAssembly]
const result = layer2d.createTriangle(options);
```

```csharp [C#]
var result = layer2d.CreateTriangle(texturePath);
var result = layer2d.CreateTriangle(texturePath, bitmapSize);
var result = layer2d.CreateTriangle(texturePath, bitmapSize, origin);
var result = layer2d.CreateTriangle(texturePath, bitmapSize, origin, name);
```

```java [Java]
var result = layer2d.createTriangle(texturePath);
var result = layer2d.createTriangle(texturePath, bitmapSize);
var result = layer2d.createTriangle(texturePath, bitmapSize, origin);
var result = layer2d.createTriangle(texturePath, bitmapSize, origin, name);
```

```python [Python]
result = layer2d.create_triangle(texturePath)
result = layer2d.create_triangle(texturePath, bitmapSize)
result = layer2d.create_triangle(texturePath, bitmapSize, origin)
result = layer2d.create_triangle(texturePath, bitmapSize, origin, name)
```

```go [Go]
result, _, err := layer2d.CreateTriangle(ctx, options.Layer2dTriangleCreateOptions{TexturePath: texturePath})
```

```rust [Rust]
let result = layer2d.create_triangle(Layer2dTriangleCreateOptions::new(texture_path))?;
```

```cpp [C++]
auto result = layer2d.create_triangle(texture_path);
auto result = layer2d.create_triangle(texture_path, bitmap_size);
auto result = layer2d.create_triangle(texture_path, bitmap_size, origin);
auto result = layer2d.create_triangle(texture_path, bitmap_size, origin, name);
```

:::

**Parameters** (the fields of `Layer2dTriangleCreateOptions`)

| Name                                                                                                        | Type                                                     | Required | Description                                           |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ----------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion.           |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | An optional triangle node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The triangle anchor origin.                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                 | yes      | The triangle texture path.                            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer2d](/reference/sdk/models/l#Layer2d)               | yes      | The layer the object is created on.                   |

**Returns** [Triangle2d](/reference/sdk/classes/triangle2d): Create a 2D triangle on the layer; the layer is assigned from this layer.

## getAnimation {#getAnimation}

Look up a 2D animation created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = layer2d.getAnimation();
const result = layer2d.getAnimation(index);
const result = layer2d.getAnimation(index, options);
```

```ts [WebAssembly]
const result = layer2d.getAnimation(options);
```

```csharp [C#]
var result = layer2d.GetAnimation();
var result = layer2d.GetAnimation(index);
var result = layer2d.GetAnimation(index, options);
```

```java [Java]
var result = layer2d.getAnimation();
var result = layer2d.getAnimation(index);
var result = layer2d.getAnimation(index, options);
```

```python [Python]
result = layer2d.get_animation()
result = layer2d.get_animation(index)
result = layer2d.get_animation(index, options)
```

```go [Go]
result, _, err := layer2d.GetAnimation(ctx, options.Layer2dObjectOptions{})
```

```rust [Rust]
let result = layer2d.get_animation(Layer2dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer2d.get_animation();
auto result = layer2d.get_animation(index);
auto result = layer2d.get_animation(index, options);
```

:::

**Parameters** (the fields of `Layer2dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Animation2d](/reference/sdk/classes/animation2d): Look up a 2D animation created on the layer by index or name.

## getLine {#getLine}

Look up a 2D line created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = layer2d.getLine();
const result = layer2d.getLine(index);
const result = layer2d.getLine(index, options);
```

```ts [WebAssembly]
const result = layer2d.getLine(options);
```

```csharp [C#]
var result = layer2d.GetLine();
var result = layer2d.GetLine(index);
var result = layer2d.GetLine(index, options);
```

```java [Java]
var result = layer2d.getLine();
var result = layer2d.getLine(index);
var result = layer2d.getLine(index, options);
```

```python [Python]
result = layer2d.get_line()
result = layer2d.get_line(index)
result = layer2d.get_line(index, options)
```

```go [Go]
result, _, err := layer2d.GetLine(ctx, options.Layer2dObjectOptions{})
```

```rust [Rust]
let result = layer2d.get_line(Layer2dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer2d.get_line();
auto result = layer2d.get_line(index);
auto result = layer2d.get_line(index, options);
```

:::

**Parameters** (the fields of `Layer2dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Line2d](/reference/sdk/classes/line2d): Look up a 2D line created on the layer by index or name.

## getMesh {#getMesh}

Look up a 2D mesh created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = layer2d.getMesh();
const result = layer2d.getMesh(index);
const result = layer2d.getMesh(index, options);
```

```ts [WebAssembly]
const result = layer2d.getMesh(options);
```

```csharp [C#]
var result = layer2d.GetMesh();
var result = layer2d.GetMesh(index);
var result = layer2d.GetMesh(index, options);
```

```java [Java]
var result = layer2d.getMesh();
var result = layer2d.getMesh(index);
var result = layer2d.getMesh(index, options);
```

```python [Python]
result = layer2d.get_mesh()
result = layer2d.get_mesh(index)
result = layer2d.get_mesh(index, options)
```

```go [Go]
result, _, err := layer2d.GetMesh(ctx, options.Layer2dObjectOptions{})
```

```rust [Rust]
let result = layer2d.get_mesh(Layer2dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer2d.get_mesh();
auto result = layer2d.get_mesh(index);
auto result = layer2d.get_mesh(index, options);
```

:::

**Parameters** (the fields of `Layer2dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Mesh2d](/reference/sdk/classes/mesh2d): Look up a 2D mesh created on the layer by index or name.

## getSprite {#getSprite}

Look up a 2D sprite created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = layer2d.getSprite();
const result = layer2d.getSprite(index);
const result = layer2d.getSprite(index, options);
```

```ts [WebAssembly]
const result = layer2d.getSprite(options);
```

```csharp [C#]
var result = layer2d.GetSprite();
var result = layer2d.GetSprite(index);
var result = layer2d.GetSprite(index, options);
```

```java [Java]
var result = layer2d.getSprite();
var result = layer2d.getSprite(index);
var result = layer2d.getSprite(index, options);
```

```python [Python]
result = layer2d.get_sprite()
result = layer2d.get_sprite(index)
result = layer2d.get_sprite(index, options)
```

```go [Go]
result, _, err := layer2d.GetSprite(ctx, options.Layer2dObjectOptions{})
```

```rust [Rust]
let result = layer2d.get_sprite(Layer2dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer2d.get_sprite();
auto result = layer2d.get_sprite(index);
auto result = layer2d.get_sprite(index, options);
```

:::

**Parameters** (the fields of `Layer2dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Sprite2d](/reference/sdk/classes/sprite2d): Look up a 2D sprite created on the layer by index or name.

## getTriangle {#getTriangle}

Look up a 2D triangle created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = layer2d.getTriangle();
const result = layer2d.getTriangle(index);
const result = layer2d.getTriangle(index, options);
```

```ts [WebAssembly]
const result = layer2d.getTriangle(options);
```

```csharp [C#]
var result = layer2d.GetTriangle();
var result = layer2d.GetTriangle(index);
var result = layer2d.GetTriangle(index, options);
```

```java [Java]
var result = layer2d.getTriangle();
var result = layer2d.getTriangle(index);
var result = layer2d.getTriangle(index, options);
```

```python [Python]
result = layer2d.get_triangle()
result = layer2d.get_triangle(index)
result = layer2d.get_triangle(index, options)
```

```go [Go]
result, _, err := layer2d.GetTriangle(ctx, options.Layer2dObjectOptions{})
```

```rust [Rust]
let result = layer2d.get_triangle(Layer2dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer2d.get_triangle();
auto result = layer2d.get_triangle(index);
auto result = layer2d.get_triangle(index, options);
```

:::

**Parameters** (the fields of `Layer2dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Triangle2d](/reference/sdk/classes/triangle2d): Look up a 2D triangle created on the layer by index or name.
