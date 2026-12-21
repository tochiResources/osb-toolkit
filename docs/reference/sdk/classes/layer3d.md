---
title: Layer3d
outline: [2]
---

# Layer3d

A runtime object: its methods are called on an instance, which holds its state in the native engine.

| Method                                                    | Summary                                                                                                                                                                                                                                                   |
| --------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [createAnimation](#createAnimation)                       | Create a 3D animation on the layer; the layer is assigned from this layer.                                                                                                                                                                                |
| [createGameplayCursor3d](#createGameplayCursor3d)         | Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.                                                     |
| [createGameplayHitobjects3d](#createGameplayHitobjects3d) | Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.                                            |
| [createGameplaySpinners3d](#createGameplaySpinners3d)     | Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.                                                                                |
| [createLine](#createLine)                                 | Create a 3D line on the layer; the layer is assigned from this layer.                                                                                                                                                                                     |
| [createLineEx](#createLineEx)                             | Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.                                                                                                                                                 |
| [createMesh](#createMesh)                                 | Create a 3D mesh on the layer; the layer is assigned from this layer.                                                                                                                                                                                     |
| [createSprite](#createSprite)                             | Create a 3D sprite on the layer; the layer is assigned from this layer.                                                                                                                                                                                   |
| [createText](#createText)                                 | Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units. |
| [createTriangle](#createTriangle)                         | Create a 3D triangle on the layer; the layer is assigned from this layer.                                                                                                                                                                                 |
| [getAnimation](#getAnimation)                             | Look up a 3D animation created on the layer by index or name.                                                                                                                                                                                             |
| [getLine](#getLine)                                       | Look up a 3D line created on the layer by index or name.                                                                                                                                                                                                  |
| [getMesh](#getMesh)                                       | Look up a 3D mesh created on the layer by index or name.                                                                                                                                                                                                  |
| [getSprite](#getSprite)                                   | Look up a 3D sprite created on the layer by index or name.                                                                                                                                                                                                |
| [getTriangle](#getTriangle)                               | Look up a 3D triangle created on the layer by index or name.                                                                                                                                                                                              |

## createAnimation {#createAnimation}

Create a 3D animation on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = await layer3d.createAnimation(texturePath);
const result = await layer3d.createAnimation(texturePath, origin);
const result = await layer3d.createAnimation(texturePath, origin, name);
const result = await layer3d.createAnimation(texturePath, origin, name, options);
```

```ts [WebAssembly]
const result = layer3d.createAnimation(options);
```

```csharp [C#]
var result = layer3d.CreateAnimation(texturePath);
var result = layer3d.CreateAnimation(texturePath, origin);
var result = layer3d.CreateAnimation(texturePath, origin, name);
var result = layer3d.CreateAnimation(texturePath, origin, name, options);
```

```java [Java]
var result = layer3d.createAnimation(texturePath);
var result = layer3d.createAnimation(texturePath, origin);
var result = layer3d.createAnimation(texturePath, origin, name);
var result = layer3d.createAnimation(texturePath, origin, name, options);
```

```python [Python]
result = layer3d.create_animation(texturePath)
result = layer3d.create_animation(texturePath, origin)
result = layer3d.create_animation(texturePath, origin, name)
result = layer3d.create_animation(texturePath, origin, name, options)
```

```go [Go]
result, _, err := layer3d.CreateAnimation(ctx, options.Layer3dSpriteCreateOptions{TexturePath: texturePath})
```

```rust [Rust]
let result = layer3d.create_animation(Layer3dSpriteCreateOptions::new(texture_path))?;
```

```cpp [C++]
auto result = layer3d.create_animation(texture_path);
auto result = layer3d.create_animation(texture_path, origin);
auto result = layer3d.create_animation(texture_path, origin, name);
auto result = layer3d.create_animation(texture_path, origin, name, options);
```

:::

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Create a 3D animation on the layer; the layer is assigned from this layer.

## createGameplayCursor3d {#createGameplayCursor3d}

Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

::: code-group

```ts [TypeScript]
const result = await layer3d.createGameplayCursor3d();
const result = await layer3d.createGameplayCursor3d(beatmap);
const result = await layer3d.createGameplayCursor3d(beatmap, replayPath);
const result = await layer3d.createGameplayCursor3d(beatmap, replayPath, replayMode);
const result = await layer3d.createGameplayCursor3d(beatmap, replayPath, replayMode, gameplay);
const result = await layer3d.createGameplayCursor3d(
  beatmap,
  replayPath,
  replayMode,
  gameplay,
  mods
);
const result = await layer3d.createGameplayCursor3d(
  beatmap,
  replayPath,
  replayMode,
  gameplay,
  mods,
  skinPath
);
const result = await layer3d.createGameplayCursor3d(
  beatmap,
  replayPath,
  replayMode,
  gameplay,
  mods,
  skinPath,
  directory
);
const result = await layer3d.createGameplayCursor3d(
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
const result = layer3d.createGameplayCursor3d(options);
```

```csharp [C#]
var result = layer3d.CreateGameplayCursor3d();
var result = layer3d.CreateGameplayCursor3d(beatmap);
var result = layer3d.CreateGameplayCursor3d(beatmap, replayPath);
var result = layer3d.CreateGameplayCursor3d(beatmap, replayPath, replayMode);
var result = layer3d.CreateGameplayCursor3d(beatmap, replayPath, replayMode, gameplay);
var result = layer3d.CreateGameplayCursor3d(beatmap, replayPath, replayMode, gameplay, mods);
var result = layer3d.CreateGameplayCursor3d(beatmap, replayPath, replayMode, gameplay, mods, skinPath);
var result = layer3d.CreateGameplayCursor3d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory);
var result = layer3d.CreateGameplayCursor3d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory, name);
```

```java [Java]
var result = layer3d.createGameplayCursor3d();
var result = layer3d.createGameplayCursor3d(beatmap);
var result = layer3d.createGameplayCursor3d(beatmap, replayPath);
var result = layer3d.createGameplayCursor3d(beatmap, replayPath, replayMode);
var result = layer3d.createGameplayCursor3d(beatmap, replayPath, replayMode, gameplay);
var result = layer3d.createGameplayCursor3d(beatmap, replayPath, replayMode, gameplay, mods);
var result = layer3d.createGameplayCursor3d(beatmap, replayPath, replayMode, gameplay, mods, skinPath);
var result = layer3d.createGameplayCursor3d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory);
var result = layer3d.createGameplayCursor3d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory, name);
```

```python [Python]
result = layer3d.create_gameplay_cursor3d()
result = layer3d.create_gameplay_cursor3d(beatmap)
result = layer3d.create_gameplay_cursor3d(beatmap, replayPath)
result = layer3d.create_gameplay_cursor3d(beatmap, replayPath, replayMode)
result = layer3d.create_gameplay_cursor3d(beatmap, replayPath, replayMode, gameplay)
result = layer3d.create_gameplay_cursor3d(beatmap, replayPath, replayMode, gameplay, mods)
result = layer3d.create_gameplay_cursor3d(beatmap, replayPath, replayMode, gameplay, mods, skinPath)
result = layer3d.create_gameplay_cursor3d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory)
result = layer3d.create_gameplay_cursor3d(beatmap, replayPath, replayMode, gameplay, mods, skinPath, directory, name)
```

```go [Go]
result, _, err := layer3d.CreateGameplayCursor3d(ctx, options.Layer3dAutopilotCursorCreateOptions{})
```

```rust [Rust]
let result = layer3d.create_gameplay_cursor3d(Layer3dAutopilotCursorCreateOptions::default())?;
```

```cpp [C++]
auto result = layer3d.create_gameplay_cursor3d();
auto result = layer3d.create_gameplay_cursor3d(beatmap);
auto result = layer3d.create_gameplay_cursor3d(beatmap, replay_path);
auto result = layer3d.create_gameplay_cursor3d(beatmap, replay_path, replay_mode);
auto result = layer3d.create_gameplay_cursor3d(beatmap, replay_path, replay_mode, gameplay);
auto result = layer3d.create_gameplay_cursor3d(beatmap, replay_path, replay_mode, gameplay, mods);
auto result = layer3d.create_gameplay_cursor3d(beatmap, replay_path, replay_mode, gameplay, mods, skin_path);
auto result = layer3d.create_gameplay_cursor3d(beatmap, replay_path, replay_mode, gameplay, mods, skin_path, directory);
auto result = layer3d.create_gameplay_cursor3d(beatmap, replay_path, replay_mode, gameplay, mods, skin_path, directory, name);
```

:::

**Returns** [Node3d](/reference/sdk/models/n#Node3d): Create an autopilot/replay cursor on the layer as one 3D node holding a sprite child per cursor, trail and Flashlight sprite with commands, using the shared gameplay options, skin and enabled mods.

## createGameplayHitobjects3d {#createGameplayHitobjects3d}

Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

::: code-group

```ts [TypeScript]
const result = await layer3d.createGameplayHitobjects3d();
const result = await layer3d.createGameplayHitobjects3d(beatmap);
const result = await layer3d.createGameplayHitobjects3d(beatmap, gameplay);
const result = await layer3d.createGameplayHitobjects3d(beatmap, gameplay, mods);
const result = await layer3d.createGameplayHitobjects3d(beatmap, gameplay, mods, skinPath);
const result = await layer3d.createGameplayHitobjects3d(
  beatmap,
  gameplay,
  mods,
  skinPath,
  directory
);
const result = await layer3d.createGameplayHitobjects3d(
  beatmap,
  gameplay,
  mods,
  skinPath,
  directory,
  name
);
```

```ts [WebAssembly]
const result = layer3d.createGameplayHitobjects3d(options);
```

```csharp [C#]
var result = layer3d.CreateGameplayHitobjects3d();
var result = layer3d.CreateGameplayHitobjects3d(beatmap);
var result = layer3d.CreateGameplayHitobjects3d(beatmap, gameplay);
var result = layer3d.CreateGameplayHitobjects3d(beatmap, gameplay, mods);
var result = layer3d.CreateGameplayHitobjects3d(beatmap, gameplay, mods, skinPath);
var result = layer3d.CreateGameplayHitobjects3d(beatmap, gameplay, mods, skinPath, directory);
var result = layer3d.CreateGameplayHitobjects3d(beatmap, gameplay, mods, skinPath, directory, name);
```

```java [Java]
var result = layer3d.createGameplayHitobjects3d();
var result = layer3d.createGameplayHitobjects3d(beatmap);
var result = layer3d.createGameplayHitobjects3d(beatmap, gameplay);
var result = layer3d.createGameplayHitobjects3d(beatmap, gameplay, mods);
var result = layer3d.createGameplayHitobjects3d(beatmap, gameplay, mods, skinPath);
var result = layer3d.createGameplayHitobjects3d(beatmap, gameplay, mods, skinPath, directory);
var result = layer3d.createGameplayHitobjects3d(beatmap, gameplay, mods, skinPath, directory, name);
```

```python [Python]
result = layer3d.create_gameplay_hitobjects3d()
result = layer3d.create_gameplay_hitobjects3d(beatmap)
result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay)
result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay, mods)
result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay, mods, skinPath)
result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay, mods, skinPath, directory)
result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay, mods, skinPath, directory, name)
```

```go [Go]
result, _, err := layer3d.CreateGameplayHitobjects3d(ctx, options.Layer3dHitobjectsCreateOptions{})
```

```rust [Rust]
let result = layer3d.create_gameplay_hitobjects3d(Layer3dHitobjectsCreateOptions::default())?;
```

```cpp [C++]
auto result = layer3d.create_gameplay_hitobjects3d();
auto result = layer3d.create_gameplay_hitobjects3d(beatmap);
auto result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay);
auto result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay, mods);
auto result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay, mods, skin_path);
auto result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay, mods, skin_path, directory);
auto result = layer3d.create_gameplay_hitobjects3d(beatmap, gameplay, mods, skin_path, directory, name);
```

:::

**Returns** [Node3d](/reference/sdk/models/n#Node3d): Create the beatmap's hit objects (circles, sliders and spinners) on the layer as one 3D node holding a sprite child per gameplay part with commands, using the shared gameplay options, skin and enabled mods.

## createGameplaySpinners3d {#createGameplaySpinners3d}

Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

::: code-group

```ts [TypeScript]
const result = await layer3d.createGameplaySpinners3d();
const result = await layer3d.createGameplaySpinners3d(beatmap);
const result = await layer3d.createGameplaySpinners3d(beatmap, gameplay);
const result = await layer3d.createGameplaySpinners3d(beatmap, gameplay, mods);
const result = await layer3d.createGameplaySpinners3d(beatmap, gameplay, mods, skinPath);
const result = await layer3d.createGameplaySpinners3d(beatmap, gameplay, mods, skinPath, directory);
const result = await layer3d.createGameplaySpinners3d(
  beatmap,
  gameplay,
  mods,
  skinPath,
  directory,
  name
);
```

```ts [WebAssembly]
const result = layer3d.createGameplaySpinners3d(options);
```

```csharp [C#]
var result = layer3d.CreateGameplaySpinners3d();
var result = layer3d.CreateGameplaySpinners3d(beatmap);
var result = layer3d.CreateGameplaySpinners3d(beatmap, gameplay);
var result = layer3d.CreateGameplaySpinners3d(beatmap, gameplay, mods);
var result = layer3d.CreateGameplaySpinners3d(beatmap, gameplay, mods, skinPath);
var result = layer3d.CreateGameplaySpinners3d(beatmap, gameplay, mods, skinPath, directory);
var result = layer3d.CreateGameplaySpinners3d(beatmap, gameplay, mods, skinPath, directory, name);
```

```java [Java]
var result = layer3d.createGameplaySpinners3d();
var result = layer3d.createGameplaySpinners3d(beatmap);
var result = layer3d.createGameplaySpinners3d(beatmap, gameplay);
var result = layer3d.createGameplaySpinners3d(beatmap, gameplay, mods);
var result = layer3d.createGameplaySpinners3d(beatmap, gameplay, mods, skinPath);
var result = layer3d.createGameplaySpinners3d(beatmap, gameplay, mods, skinPath, directory);
var result = layer3d.createGameplaySpinners3d(beatmap, gameplay, mods, skinPath, directory, name);
```

```python [Python]
result = layer3d.create_gameplay_spinners3d()
result = layer3d.create_gameplay_spinners3d(beatmap)
result = layer3d.create_gameplay_spinners3d(beatmap, gameplay)
result = layer3d.create_gameplay_spinners3d(beatmap, gameplay, mods)
result = layer3d.create_gameplay_spinners3d(beatmap, gameplay, mods, skinPath)
result = layer3d.create_gameplay_spinners3d(beatmap, gameplay, mods, skinPath, directory)
result = layer3d.create_gameplay_spinners3d(beatmap, gameplay, mods, skinPath, directory, name)
```

```go [Go]
result, _, err := layer3d.CreateGameplaySpinners3d(ctx, options.Layer3dSpinnerCreateOptions{})
```

```rust [Rust]
let result = layer3d.create_gameplay_spinners3d(Layer3dSpinnerCreateOptions::default())?;
```

```cpp [C++]
auto result = layer3d.create_gameplay_spinners3d();
auto result = layer3d.create_gameplay_spinners3d(beatmap);
auto result = layer3d.create_gameplay_spinners3d(beatmap, gameplay);
auto result = layer3d.create_gameplay_spinners3d(beatmap, gameplay, mods);
auto result = layer3d.create_gameplay_spinners3d(beatmap, gameplay, mods, skin_path);
auto result = layer3d.create_gameplay_spinners3d(beatmap, gameplay, mods, skin_path, directory);
auto result = layer3d.create_gameplay_spinners3d(beatmap, gameplay, mods, skin_path, directory, name);
```

:::

**Returns** [Node3d](/reference/sdk/models/n#Node3d): Create the beatmap's spinners on the layer as one 3D node holding a sprite child per spinner part with commands, using the shared gameplay options, skin and enabled mods.

## createLine {#createLine}

Create a 3D line on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = await layer3d.createLine(texturePath);
const result = await layer3d.createLine(texturePath, bitmapSize);
const result = await layer3d.createLine(texturePath, bitmapSize, origin);
const result = await layer3d.createLine(texturePath, bitmapSize, origin, name);
```

```ts [WebAssembly]
const result = layer3d.createLine(options);
```

```csharp [C#]
var result = layer3d.CreateLine(texturePath);
var result = layer3d.CreateLine(texturePath, bitmapSize);
var result = layer3d.CreateLine(texturePath, bitmapSize, origin);
var result = layer3d.CreateLine(texturePath, bitmapSize, origin, name);
```

```java [Java]
var result = layer3d.createLine(texturePath);
var result = layer3d.createLine(texturePath, bitmapSize);
var result = layer3d.createLine(texturePath, bitmapSize, origin);
var result = layer3d.createLine(texturePath, bitmapSize, origin, name);
```

```python [Python]
result = layer3d.create_line(texturePath)
result = layer3d.create_line(texturePath, bitmapSize)
result = layer3d.create_line(texturePath, bitmapSize, origin)
result = layer3d.create_line(texturePath, bitmapSize, origin, name)
```

```go [Go]
result, _, err := layer3d.CreateLine(ctx, options.Layer3dLineCreateOptions{TexturePath: texturePath})
```

```rust [Rust]
let result = layer3d.create_line(Layer3dLineCreateOptions::new(texture_path))?;
```

```cpp [C++]
auto result = layer3d.create_line(texture_path);
auto result = layer3d.create_line(texture_path, bitmap_size);
auto result = layer3d.create_line(texture_path, bitmap_size, origin);
auto result = layer3d.create_line(texture_path, bitmap_size, origin, name);
```

:::

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Create a 3D line on the layer; the layer is assigned from this layer.

## createLineEx {#createLineEx}

Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = await layer3d.createLineEx(texturePath);
const result = await layer3d.createLineEx(texturePath, edgeSprite);
const result = await layer3d.createLineEx(texturePath, edgeSprite, capSprite);
const result = await layer3d.createLineEx(texturePath, edgeSprite, capSprite, origin);
const result = await layer3d.createLineEx(texturePath, edgeSprite, capSprite, origin, options);
```

```ts [WebAssembly]
const result = layer3d.createLineEx(options);
```

```csharp [C#]
var result = layer3d.CreateLineEx(texturePath);
var result = layer3d.CreateLineEx(texturePath, edgeSprite);
var result = layer3d.CreateLineEx(texturePath, edgeSprite, capSprite);
var result = layer3d.CreateLineEx(texturePath, edgeSprite, capSprite, origin);
var result = layer3d.CreateLineEx(texturePath, edgeSprite, capSprite, origin, options);
```

```java [Java]
var result = layer3d.createLineEx(texturePath);
var result = layer3d.createLineEx(texturePath, edgeSprite);
var result = layer3d.createLineEx(texturePath, edgeSprite, capSprite);
var result = layer3d.createLineEx(texturePath, edgeSprite, capSprite, origin);
var result = layer3d.createLineEx(texturePath, edgeSprite, capSprite, origin, options);
```

```python [Python]
result = layer3d.create_line_ex(texturePath)
result = layer3d.create_line_ex(texturePath, edgeSprite)
result = layer3d.create_line_ex(texturePath, edgeSprite, capSprite)
result = layer3d.create_line_ex(texturePath, edgeSprite, capSprite, origin)
result = layer3d.create_line_ex(texturePath, edgeSprite, capSprite, origin, options)
```

```go [Go]
result, _, err := layer3d.CreateLineEx(ctx, options.Layer3dLineExCreateOptions{TexturePath: texturePath})
```

```rust [Rust]
let result = layer3d.create_line_ex(Layer3dLineExCreateOptions::new(texture_path))?;
```

```cpp [C++]
auto result = layer3d.create_line_ex(texture_path);
auto result = layer3d.create_line_ex(texture_path, edge_sprite);
auto result = layer3d.create_line_ex(texture_path, edge_sprite, cap_sprite);
auto result = layer3d.create_line_ex(texture_path, edge_sprite, cap_sprite, origin);
auto result = layer3d.create_line_ex(texture_path, edge_sprite, cap_sprite, origin, options);
```

:::

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Create an extended 3D line with edge and cap sprites on the layer; the layer is assigned from this layer.

## createMesh {#createMesh}

Create a 3D mesh on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = await layer3d.createMesh();
const result = await layer3d.createMesh(name);
```

```ts [WebAssembly]
const result = layer3d.createMesh(options);
```

```csharp [C#]
var result = layer3d.CreateMesh();
var result = layer3d.CreateMesh(name);
```

```java [Java]
var result = layer3d.createMesh();
var result = layer3d.createMesh(name);
```

```python [Python]
result = layer3d.create_mesh()
result = layer3d.create_mesh(name)
```

```go [Go]
result, _, err := layer3d.CreateMesh(ctx, options.Layer3dMeshCreateOptions{})
```

```rust [Rust]
let result = layer3d.create_mesh(Layer3dMeshCreateOptions::default())?;
```

```cpp [C++]
auto result = layer3d.create_mesh();
auto result = layer3d.create_mesh(name);
```

:::

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Create a 3D mesh on the layer; the layer is assigned from this layer.

## createSprite {#createSprite}

Create a 3D sprite on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = await layer3d.createSprite(texturePath);
const result = await layer3d.createSprite(texturePath, origin);
const result = await layer3d.createSprite(texturePath, origin, name);
const result = await layer3d.createSprite(texturePath, origin, name, options);
```

```ts [WebAssembly]
const result = layer3d.createSprite(options);
```

```csharp [C#]
var result = layer3d.CreateSprite(texturePath);
var result = layer3d.CreateSprite(texturePath, origin);
var result = layer3d.CreateSprite(texturePath, origin, name);
var result = layer3d.CreateSprite(texturePath, origin, name, options);
```

```java [Java]
var result = layer3d.createSprite(texturePath);
var result = layer3d.createSprite(texturePath, origin);
var result = layer3d.createSprite(texturePath, origin, name);
var result = layer3d.createSprite(texturePath, origin, name, options);
```

```python [Python]
result = layer3d.create_sprite(texturePath)
result = layer3d.create_sprite(texturePath, origin)
result = layer3d.create_sprite(texturePath, origin, name)
result = layer3d.create_sprite(texturePath, origin, name, options)
```

```go [Go]
result, _, err := layer3d.CreateSprite(ctx, options.Layer3dSpriteCreateOptions{TexturePath: texturePath})
```

```rust [Rust]
let result = layer3d.create_sprite(Layer3dSpriteCreateOptions::new(texture_path))?;
```

```cpp [C++]
auto result = layer3d.create_sprite(texture_path);
auto result = layer3d.create_sprite(texture_path, origin);
auto result = layer3d.create_sprite(texture_path, origin, name);
auto result = layer3d.create_sprite(texture_path, origin, name, options);
```

:::

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Create a 3D sprite on the layer; the layer is assigned from this layer.

## createText {#createText}

Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.

::: code-group

```ts [TypeScript]
const result = await layer3d.createText(text);
const result = await layer3d.createText(text, position);
const result = await layer3d.createText(text, position, unit);
const result = await layer3d.createText(text, position, unit, style);
const result = await layer3d.createText(text, position, unit, style, options);
```

```ts [WebAssembly]
const result = layer3d.createText(options);
```

```csharp [C#]
var result = layer3d.CreateText(text);
var result = layer3d.CreateText(text, position);
var result = layer3d.CreateText(text, position, unit);
var result = layer3d.CreateText(text, position, unit, style);
var result = layer3d.CreateText(text, position, unit, style, options);
```

```java [Java]
var result = layer3d.createText(text);
var result = layer3d.createText(text, position);
var result = layer3d.createText(text, position, unit);
var result = layer3d.createText(text, position, unit, style);
var result = layer3d.createText(text, position, unit, style, options);
```

```python [Python]
result = layer3d.create_text(text)
result = layer3d.create_text(text, position)
result = layer3d.create_text(text, position, unit)
result = layer3d.create_text(text, position, unit, style)
result = layer3d.create_text(text, position, unit, style, options)
```

```go [Go]
result, _, err := layer3d.CreateText(ctx, options.Layer3dTextCreateOptions{Text: text})
```

```rust [Rust]
let result = layer3d.create_text(Layer3dTextCreateOptions::new(text))?;
```

```cpp [C++]
auto result = layer3d.create_text(text);
auto result = layer3d.create_text(text, position);
auto result = layer3d.create_text(text, position, unit);
auto result = layer3d.create_text(text, position, unit, style);
auto result = layer3d.create_text(text, position, unit, style, options);
```

:::

**Parameters** (the fields of `Layer3dTextCreateOptions`)

| Name                                                                                  | Type                                           | Required | Description                                                   |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)       | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) |          | The point of the text placed at `position`.                   |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string`                                       |          | The mapset-relative directory the unit images are written to. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)         | [Layer3d](/reference/sdk/models/l#Layer3d)     | yes      | The layer to create the text on.                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)           | `string` \| `null`                             |          | An optional node name.                                        |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)   | [Vector3](/reference/sdk/models/v#Vector3)     |          | Where the text's anchor is placed.                            |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)         | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The text style.                                               |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)           | `string`                                       | yes      | The text to render.                                           |
| `unit` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unit` (C#, Go)           | [TextUnit](/reference/sdk/models/t#TextUnit)   |          | Which units become separate sprites.                          |

**Returns** [Node3d](/reference/sdk/models/n#Node3d): Create a text on the layer: a 3D node at `position` holding one sprite child per letter, word, sentence, line or paragraph in reading order on its XY plane (`getChild(index)`), so node commands animate the whole text and child commands single units.

## createTriangle {#createTriangle}

Create a 3D triangle on the layer; the layer is assigned from this layer.

::: code-group

```ts [TypeScript]
const result = await layer3d.createTriangle(texturePath);
const result = await layer3d.createTriangle(texturePath, bitmapSize);
const result = await layer3d.createTriangle(texturePath, bitmapSize, origin);
const result = await layer3d.createTriangle(texturePath, bitmapSize, origin, name);
```

```ts [WebAssembly]
const result = layer3d.createTriangle(options);
```

```csharp [C#]
var result = layer3d.CreateTriangle(texturePath);
var result = layer3d.CreateTriangle(texturePath, bitmapSize);
var result = layer3d.CreateTriangle(texturePath, bitmapSize, origin);
var result = layer3d.CreateTriangle(texturePath, bitmapSize, origin, name);
```

```java [Java]
var result = layer3d.createTriangle(texturePath);
var result = layer3d.createTriangle(texturePath, bitmapSize);
var result = layer3d.createTriangle(texturePath, bitmapSize, origin);
var result = layer3d.createTriangle(texturePath, bitmapSize, origin, name);
```

```python [Python]
result = layer3d.create_triangle(texturePath)
result = layer3d.create_triangle(texturePath, bitmapSize)
result = layer3d.create_triangle(texturePath, bitmapSize, origin)
result = layer3d.create_triangle(texturePath, bitmapSize, origin, name)
```

```go [Go]
result, _, err := layer3d.CreateTriangle(ctx, options.Layer3dTriangleCreateOptions{TexturePath: texturePath})
```

```rust [Rust]
let result = layer3d.create_triangle(Layer3dTriangleCreateOptions::new(texture_path))?;
```

```cpp [C++]
auto result = layer3d.create_triangle(texture_path);
auto result = layer3d.create_triangle(texture_path, bitmap_size);
auto result = layer3d.create_triangle(texture_path, bitmap_size, origin);
auto result = layer3d.create_triangle(texture_path, bitmap_size, origin, name);
```

:::

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Create a 3D triangle on the layer; the layer is assigned from this layer.

## getAnimation {#getAnimation}

Look up a 3D animation created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = await layer3d.getAnimation();
const result = await layer3d.getAnimation(index);
const result = await layer3d.getAnimation(index, options);
```

```ts [WebAssembly]
const result = layer3d.getAnimation(options);
```

```csharp [C#]
var result = layer3d.GetAnimation();
var result = layer3d.GetAnimation(index);
var result = layer3d.GetAnimation(index, options);
```

```java [Java]
var result = layer3d.getAnimation();
var result = layer3d.getAnimation(index);
var result = layer3d.getAnimation(index, options);
```

```python [Python]
result = layer3d.get_animation()
result = layer3d.get_animation(index)
result = layer3d.get_animation(index, options)
```

```go [Go]
result, _, err := layer3d.GetAnimation(ctx, options.Layer3dObjectOptions{})
```

```rust [Rust]
let result = layer3d.get_animation(Layer3dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer3d.get_animation();
auto result = layer3d.get_animation(index);
auto result = layer3d.get_animation(index, options);
```

:::

**Parameters** (the fields of `Layer3dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Look up a 3D animation created on the layer by index or name.

## getLine {#getLine}

Look up a 3D line created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = await layer3d.getLine();
const result = await layer3d.getLine(index);
const result = await layer3d.getLine(index, options);
```

```ts [WebAssembly]
const result = layer3d.getLine(options);
```

```csharp [C#]
var result = layer3d.GetLine();
var result = layer3d.GetLine(index);
var result = layer3d.GetLine(index, options);
```

```java [Java]
var result = layer3d.getLine();
var result = layer3d.getLine(index);
var result = layer3d.getLine(index, options);
```

```python [Python]
result = layer3d.get_line()
result = layer3d.get_line(index)
result = layer3d.get_line(index, options)
```

```go [Go]
result, _, err := layer3d.GetLine(ctx, options.Layer3dObjectOptions{})
```

```rust [Rust]
let result = layer3d.get_line(Layer3dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer3d.get_line();
auto result = layer3d.get_line(index);
auto result = layer3d.get_line(index, options);
```

:::

**Parameters** (the fields of `Layer3dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Look up a 3D line created on the layer by index or name.

## getMesh {#getMesh}

Look up a 3D mesh created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = await layer3d.getMesh();
const result = await layer3d.getMesh(index);
const result = await layer3d.getMesh(index, options);
```

```ts [WebAssembly]
const result = layer3d.getMesh(options);
```

```csharp [C#]
var result = layer3d.GetMesh();
var result = layer3d.GetMesh(index);
var result = layer3d.GetMesh(index, options);
```

```java [Java]
var result = layer3d.getMesh();
var result = layer3d.getMesh(index);
var result = layer3d.getMesh(index, options);
```

```python [Python]
result = layer3d.get_mesh()
result = layer3d.get_mesh(index)
result = layer3d.get_mesh(index, options)
```

```go [Go]
result, _, err := layer3d.GetMesh(ctx, options.Layer3dObjectOptions{})
```

```rust [Rust]
let result = layer3d.get_mesh(Layer3dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer3d.get_mesh();
auto result = layer3d.get_mesh(index);
auto result = layer3d.get_mesh(index, options);
```

:::

**Parameters** (the fields of `Layer3dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Look up a 3D mesh created on the layer by index or name.

## getSprite {#getSprite}

Look up a 3D sprite created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = await layer3d.getSprite();
const result = await layer3d.getSprite(index);
const result = await layer3d.getSprite(index, options);
```

```ts [WebAssembly]
const result = layer3d.getSprite(options);
```

```csharp [C#]
var result = layer3d.GetSprite();
var result = layer3d.GetSprite(index);
var result = layer3d.GetSprite(index, options);
```

```java [Java]
var result = layer3d.getSprite();
var result = layer3d.getSprite(index);
var result = layer3d.getSprite(index, options);
```

```python [Python]
result = layer3d.get_sprite()
result = layer3d.get_sprite(index)
result = layer3d.get_sprite(index, options)
```

```go [Go]
result, _, err := layer3d.GetSprite(ctx, options.Layer3dObjectOptions{})
```

```rust [Rust]
let result = layer3d.get_sprite(Layer3dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer3d.get_sprite();
auto result = layer3d.get_sprite(index);
auto result = layer3d.get_sprite(index, options);
```

:::

**Parameters** (the fields of `Layer3dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Look up a 3D sprite created on the layer by index or name.

## getTriangle {#getTriangle}

Look up a 3D triangle created on the layer by index or name.

::: code-group

```ts [TypeScript]
const result = await layer3d.getTriangle();
const result = await layer3d.getTriangle(index);
const result = await layer3d.getTriangle(index, options);
```

```ts [WebAssembly]
const result = layer3d.getTriangle(options);
```

```csharp [C#]
var result = layer3d.GetTriangle();
var result = layer3d.GetTriangle(index);
var result = layer3d.GetTriangle(index, options);
```

```java [Java]
var result = layer3d.getTriangle();
var result = layer3d.getTriangle(index);
var result = layer3d.getTriangle(index, options);
```

```python [Python]
result = layer3d.get_triangle()
result = layer3d.get_triangle(index)
result = layer3d.get_triangle(index, options)
```

```go [Go]
result, _, err := layer3d.GetTriangle(ctx, options.Layer3dObjectOptions{})
```

```rust [Rust]
let result = layer3d.get_triangle(Layer3dObjectOptions::default())?;
```

```cpp [C++]
auto result = layer3d.get_triangle();
auto result = layer3d.get_triangle(index);
auto result = layer3d.get_triangle(index, options);
```

:::

**Parameters** (the fields of `Layer3dObjectOptions`)

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

**Returns** [Object3d](/reference/sdk/models/o#Object3d): Look up a 3D triangle created on the layer by index or name.
