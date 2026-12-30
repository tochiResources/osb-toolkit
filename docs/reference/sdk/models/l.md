---
title: Models · L
outline: [2]
---

# Models · L

## Layer2d {#Layer2d}

A storyboard layer bound to the 2D object model.

| Name                                                                                               | Type                                         | Required | Description                                                                                                             |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                  | [Effect](/reference/sdk/models/e#Effect)[]   |          | The effects attached to this layer (an effect layer applies them recursively to its sprites, groups and scene objects). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                    | yes      | The storyboard layer handle.                                                                                            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string`                                     |          | The layer name.                                                                                                         |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer) |          | The osu! layer the layer's objects are written to.                                                                      |

## Layer2dAutopilotCursorCreateRequest {#Layer2dAutopilotCursorCreateRequest}

Create an autopilot/replay cursor on a 2D layer as one node of sprite children.

Inherits [GameplayCursorCreateOptions](/reference/sdk/models/g#GameplayCursorCreateOptions).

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

## Layer2dHitobjectsCreateRequest {#Layer2dHitobjectsCreateRequest}

Create the beatmap's hit objects on a 2D layer as one node of sprite children.

Inherits [GameplayCreateOptions](/reference/sdk/models/g#GameplayCreateOptions).

| Name                                                                                               | Type                                                                 | Required | Description                                                                                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                  | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                         |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go)              | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                 |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                    |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                        | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                          |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++) | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                           |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | [Layer2d](/reference/sdk/models/l#Layer2d)                           | yes      | The layer to create the objects on.                                                                                       |

## Layer2dLineCreateRequest {#Layer2dLineCreateRequest}

Create a 2D line on a layer.

Inherits [Line2dCreateRequest](/reference/sdk/models/l#Line2dCreateRequest).

| Name                                                                                                        | Type                                                     | Required | Description                                       |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion.       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | An optional line node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The line anchor origin.                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                 | yes      | The line texture path.                            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer2d](/reference/sdk/models/l#Layer2d)               | yes      | The layer the object is created on.               |

## Layer2dMeshCreateRequest {#Layer2dMeshCreateRequest}

Create a 2D mesh on a layer.

Inherits [Mesh2dCreateRequest](/reference/sdk/models/m#Mesh2dCreateRequest).

| Name                                                                                                        | Type                                                     | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | A label for debugging.                      |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The texture anchor origin.                  |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string` \| `null`                                       |          | The default texture path.                   |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer2d](/reference/sdk/models/l#Layer2d)               | yes      | The layer the object is created on.         |

## Layer2dObjectRequest {#Layer2dObjectRequest}

Look up a 2D object created on a layer by index or name.

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer2d](/reference/sdk/models/l#Layer2d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

## Layer2dSpinnerCreateRequest {#Layer2dSpinnerCreateRequest}

Create the beatmap's spinners on a 2D layer as one node of sprite children.

Inherits [GameplayCreateOptions](/reference/sdk/models/g#GameplayCreateOptions).

| Name                                                                                               | Type                                                                 | Required | Description                                                                                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                  | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                         |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go)              | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                 |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                    |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                        | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                          |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++) | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                           |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | [Layer2d](/reference/sdk/models/l#Layer2d)                           | yes      | The layer to create the spinners on.                                                                                      |

## Layer2dSpriteCreateRequest {#Layer2dSpriteCreateRequest}

Create a 2D sprite or animation on a layer.

Inherits [Sprite2dCreateRequest](/reference/sdk/models/s#Sprite2dCreateRequest).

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

## Layer2dTextCreateRequest {#Layer2dTextCreateRequest}

Create a text on a 2D layer: a parent node at `position` holding one centred
sprite child per letter, word, sentence, line or paragraph, in reading order.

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

## Layer2dTriangleCreateRequest {#Layer2dTriangleCreateRequest}

Create a 2D triangle on a layer.

Inherits [Triangle2dCreateRequest](/reference/sdk/models/t#Triangle2dCreateRequest).

| Name                                                                                                        | Type                                                     | Required | Description                                           |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ----------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion.           |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | An optional triangle node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The triangle anchor origin.                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                 | yes      | The triangle texture path.                            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer2d](/reference/sdk/models/l#Layer2d)               | yes      | The layer the object is created on.                   |

## Layer3d {#Layer3d}

A storyboard layer bound to the 3D object model.

| Name                                                                                               | Type                                         | Required | Description                                                                                                             |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                  | [Effect](/reference/sdk/models/e#Effect)[]   |          | The effects attached to this layer (an effect layer applies them recursively to its sprites, groups and scene objects). |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                    | yes      | The storyboard layer handle.                                                                                            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string`                                     |          | The layer name.                                                                                                         |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer) |          | The osu! layer the layer's objects are written to.                                                                      |

## Layer3dAutopilotCursorCreateRequest {#Layer3dAutopilotCursorCreateRequest}

Create an autopilot/replay cursor on a 3D layer as one node of sprite children.

Inherits [GameplayCursorCreateOptions](/reference/sdk/models/g#GameplayCursorCreateOptions).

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
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                            | [Layer3d](/reference/sdk/models/l#Layer3d)                           | yes      | The layer to create the cursor on.                                                                                                              |

## Layer3dHitobjectsCreateRequest {#Layer3dHitobjectsCreateRequest}

Create the beatmap's hit objects on a 3D layer as one node of sprite children.

Inherits [GameplayCreateOptions](/reference/sdk/models/g#GameplayCreateOptions).

| Name                                                                                               | Type                                                                 | Required | Description                                                                                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                  | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                         |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go)              | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                 |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                    |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                        | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                          |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++) | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                           |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | [Layer3d](/reference/sdk/models/l#Layer3d)                           | yes      | The layer to create the objects on.                                                                                       |

## Layer3dLineCreateRequest {#Layer3dLineCreateRequest}

Create a 3D line on a layer.

Inherits [Line3dCreateRequest](/reference/sdk/models/l#Line3dCreateRequest).

| Name                                                                                                        | Type                                       | Required | Description                                       |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                       |          | The texture size used for scale conversion.       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                         |          | An optional line node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | `integer` \| `null`                        |          | The line anchor origin id (`0..8`).               |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                   | yes      | The line texture path.                            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer the object is created on.               |

## Layer3dLineExCreateRequest {#Layer3dLineExCreateRequest}

Create an extended 3D line (edge/cap sprites) on a layer.

Inherits [Line3dExCreateRequest](/reference/sdk/models/l#Line3dExCreateRequest).

| Name                                                                                                                  | Type                                       | Required | Description                                  |
| --------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)              | `number`[] \| `null`                       |          | The texture size used for scale conversion.  |
| `capOverlap` (TypeScript, WebAssembly, Java, Python) · `CapOverlap` (C#, Go) · `cap_overlap` (Rust, C++)              | `number` \| `null`                         |          | Cap overlap distance.                        |
| `capSprite` (TypeScript, WebAssembly, Java, Python) · `CapSprite` (C#, Go) · `cap_sprite` (Rust, C++)                 | `string` \| `null`                         |          | Optional cap texture path.                   |
| `edgeOverlap` (TypeScript, WebAssembly, Java, Python) · `EdgeOverlap` (C#, Go) · `edge_overlap` (Rust, C++)           | `number` \| `null`                         |          | Minimum visible edge height.                 |
| `edgeSprite` (TypeScript, WebAssembly, Java, Python) · `EdgeSprite` (C#, Go) · `edge_sprite` (Rust, C++)              | `string` \| `null`                         |          | Optional edge texture path.                  |
| `enableEndCap` (TypeScript, WebAssembly, Java, Python) · `EnableEndCap` (C#, Go) · `enable_end_cap` (Rust, C++)       | `boolean` \| `null`                        |          | Whether the end cap is enabled.              |
| `enableStartCap` (TypeScript, WebAssembly, Java, Python) · `EnableStartCap` (C#, Go) · `enable_start_cap` (Rust, C++) | `boolean` \| `null`                        |          | Whether the start cap is enabled.            |
| `endThickness` (TypeScript, WebAssembly, Java, Python) · `EndThickness` (C#, Go) · `end_thickness` (Rust, C++)        | `number` \| `null`                         |          | Initial end thickness multiplier.            |
| `orientedCaps` (TypeScript, WebAssembly, Java, Python) · `OrientedCaps` (C#, Go) · `oriented_caps` (Rust, C++)        | `boolean` \| `null`                        |          | Whether caps rotate with the line direction. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                       | `integer` \| `null`                        |          | The line anchor origin id (`0..8`).          |
| `startThickness` (TypeScript, WebAssembly, Java, Python) · `StartThickness` (C#, Go) · `start_thickness` (Rust, C++)  | `number` \| `null`                         |          | Initial start thickness multiplier.          |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)           | `string`                                   | yes      | The body texture path.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                         | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer the object is created on.          |

## Layer3dMeshCreateRequest {#Layer3dMeshCreateRequest}

Create a 3D mesh on a layer.

Inherits [Mesh3dCreateRequest](/reference/sdk/models/m#Mesh3dCreateRequest).

| Name                                                                          | Type                                       | Required | Description                         |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | A label for debugging.              |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer the object is created on. |

## Layer3dObjectRequest {#Layer3dObjectRequest}

Look up a 3D object created on a layer by index or name.

| Name                                                                          | Type                                       | Required | Description                                                       |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                        |          | The object index among the layer's objects of the requested kind. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer to search.                                              |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                         |          | The object name. Objects without a name never match.              |

## Layer3dSpinnerCreateRequest {#Layer3dSpinnerCreateRequest}

Create the beatmap's spinners on a 3D layer as one node of sprite children.

Inherits [GameplayCreateOptions](/reference/sdk/models/g#GameplayCreateOptions).

| Name                                                                                               | Type                                                                 | Required | Description                                                                                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                  | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                         |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go)              | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                 |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                    |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                        | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                          |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++) | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                           |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | [Layer3d](/reference/sdk/models/l#Layer3d)                           | yes      | The layer to create the spinners on.                                                                                      |

## Layer3dSpriteCreateRequest {#Layer3dSpriteCreateRequest}

Create a 3D sprite or animation on a layer.

Inherits [Sprite3dCreateRequest](/reference/sdk/models/s#Sprite3dCreateRequest).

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
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | `integer` \| `null`                                          |          | The 3D anchor origin id (`0..8`).                   |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                     | yes      | The sprite texture path.                            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer3d](/reference/sdk/models/l#Layer3d)                   | yes      | The layer the object is created on.                 |

## Layer3dTextCreateRequest {#Layer3dTextCreateRequest}

Create a text on a 3D layer: a parent node at `position` holding one centred
sprite child per letter, word, sentence, line or paragraph, in reading order,
laid out on the node's XY plane.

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

## Layer3dTriangleCreateRequest {#Layer3dTriangleCreateRequest}

Create a 3D triangle on a layer.

Inherits [Triangle3dCreateRequest](/reference/sdk/models/t#Triangle3dCreateRequest).

| Name                                                                                                        | Type                                       | Required | Description                                           |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                       |          | The texture size used for scale conversion.           |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                         |          | An optional triangle node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | `integer` \| `null`                        |          | The triangle anchor origin id (`0..8`).               |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                   | yes      | The triangle texture path.                            |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [Layer3d](/reference/sdk/models/l#Layer3d) | yes      | The layer the object is created on.                   |

## LayerAutopilotCursorCreateRequest {#LayerAutopilotCursorCreateRequest}

Create an autopilot/replay cursor on a layer.

Inherits [GameplayCursorCreateOptions](/reference/sdk/models/g#GameplayCursorCreateOptions).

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
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                            | `integer`                                                            | yes      | The layer (or group) handle to create the sprites in.                                                                                           |

## LayerConfigureRequest {#LayerConfigureRequest}

Set a layer's or group's static configuration: reverse depth and in/out
points applied to every sprite and sample in it (intersected with their own).

| Name                                                                                                           | Type                                                         | Required | Description                                                                                                                                                                                                                                    |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)    | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them). Either point of a pair may be left open: it then runs to the first or last command. Pairs are resolved into ordered, merged timespans. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                  | `integer`                                                    | yes      | The layer or group handle.                                                                                                                                                                                                                     |
| `reverseDepth` (TypeScript, WebAssembly, Java, Python) · `ReverseDepth` (C#, Go) · `reverse_depth` (Rust, C++) | `boolean` \| `null`                                          |          | Whether children are emitted in reverse order.                                                                                                                                                                                                 |

## LayerHandle {#LayerHandle}

A stable handle to a layer in a runtime's storyboard.

| Name                                                                          | Type      | Required | Description      |
| ----------------------------------------------------------------------------- | --------- | -------- | ---------------- |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer index. |

## LayerHandleRequest {#LayerHandleRequest}

Resolve or create a layer by name or index.

| Name                                                                                                        | Type                                                   | Required | Description                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                               | `integer` \| `null`                                    |          | The layer index to look up, optionally constrained by `osbLayer`.                                                                                                                                                                    |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An already-resolved layer handle supplied by clients when binding a layer value.                                                                                                                                                     |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | The layer name. When supplied without an index, the layer is created on first use.                                                                                                                                                   |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The standard osu! layer to assign when creating a custom layer, or to constrain an index lookup to layers on that osu! layer. When omitted, standard layer names keep their matching layer and custom names default to `Foreground`. |

## LayerHitobjectsCreateRequest {#LayerHitobjectsCreateRequest}

Create the beatmap's hit objects (circles, sliders and spinners) on a layer.

Inherits [GameplayCreateOptions](/reference/sdk/models/g#GameplayCreateOptions).

| Name                                                                                               | Type                                                                 | Required | Description                                                                                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                  | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                         |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go)              | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                 |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                    |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                        | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                          |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++) | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                           |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                                            | yes      | The layer (or group) handle to create the sprites in.                                                                     |

## LayerObjectRequest {#LayerObjectRequest}

Look up a sprite, animation or sample on a layer or group by index.

| Name                                                                          | Type      | Required | Description                                                 |
| ----------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` | yes      | The index among the layer's sprites, animations or samples. |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The layer or group handle.                                  |

## LayerSpinnerCreateRequest {#LayerSpinnerCreateRequest}

Create the beatmap's spinners on a layer.

Inherits [GameplayCreateOptions](/reference/sdk/models/g#GameplayCreateOptions).

| Name                                                                                               | Type                                                                 | Required | Description                                                                                                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                  | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                         |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go)              | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                 |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                    |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                        | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations. |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                          |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++) | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                           |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                                            | yes      | The layer (or group) handle to create the sprites in.                                                                     |

## LayerTextCreateRequest {#LayerTextCreateRequest}

A request to create a text as a sprite group on a layer: one sprite per
unit inside a group positioned at `position`, so group commands move the
whole text and sprite commands move single units.

| Name                                                                                  | Type                                           | Required | Description                                       |
| ------------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)       | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) |          | Which point of the text block sits at `position`. |
| `directory` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string`                                       |          | The unit image folder, relative to the mapset.    |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)         | `integer`                                      | yes      | The layer (or group) handle.                      |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2)     |          | The group position in storyboard pixels.          |
| `style` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Style` (C#, Go)         | [TextStyle](/reference/sdk/models/t#TextStyle) |          | The style.                                        |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)           | `string`                                       | yes      | The text.                                         |
| `unit` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Unit` (C#, Go)           | [TextUnit](/reference/sdk/models/t#TextUnit)   |          | How the text is split into sprites.               |

## LayerTreatment {#LayerTreatment}

How a layer reaches the storyboard.

One of `"native"`, `"bake"`, `"synthesize"`, `"skip"`.

## LegacyAxis {#LegacyAxis}

The legacy screen-orientation axis for [`SpriteOrientation`].

One of `"fixed"`, `"unitX"`, `"unitY"`.

## Line2d {#Line2d}

A line/capsule leaf inside a 2D scene.

| Name                                                                                                        | Type                                                     | Required | Description                                     |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ----------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion.     |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                   | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | The line end point in local coordinates.        |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)           | yes      | The texture anchor origin.                      |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                               | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | The line start point in local coordinates.      |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                 | yes      | The line texture path (relative to the mapset). |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                       | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          | The line thickness in pixels.                   |

## Line2dConfigureRequest {#Line2dConfigureRequest}

Set a 2D line's static configuration and geometry.

Inherits [Sprite2dConfigureRequest](/reference/sdk/models/s#Sprite2dConfigureRequest) → [Node2dConfigureRequest](/reference/sdk/models/n#Node2dConfigureRequest) → [Object2dConfigureRequest](/reference/sdk/models/o#Object2dConfigureRequest) → [Object2dConfiguration](/reference/sdk/models/o#Object2dConfiguration).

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

## Line2dCreateRequest {#Line2dCreateRequest}

Create a 2D line node referencing a line texture with optional origin and bitmap size.

Derived models: [Layer2dLineCreateRequest](/reference/sdk/models/l#Layer2dLineCreateRequest).

| Name                                                                                                        | Type                                                     | Required | Description                                       |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null`                                     |          | The texture size used for scale conversion.       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                       |          | An optional line node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) \| `null` |          | The line anchor origin.                           |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                                 | yes      | The line texture path.                            |

## Line2dInfo {#Line2dInfo}

Identity information for a 2D line leaf.

Inherits [Sprite2dInfo](/reference/sdk/models/s#Sprite2dInfo) → [Node2dInfo](/reference/sdk/models/n#Node2dInfo) → [Object2dInfo](/reference/sdk/models/o#Object2dInfo).

| Name                                                                                                                                       | Type                                                     | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object2dInfo](/reference/sdk/models/o#Object2dInfo)[]   |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                 |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                                |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`   |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                                |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                       |          | A label for debugging.                                                  |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                                            | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial anchor offset.                                              |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number`                                                 |          | The latest command time, or `0` when the object has none.               |
| `flipH` (TypeScript, WebAssembly, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++)                                                  | `boolean`                                                |          | Whether the initial sprite is horizontally flipped.                     |
| `flipV` (TypeScript, WebAssembly, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++)                                                  | `boolean`                                                |          | Whether the initial sprite is vertically flipped.                       |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                      | `integer`                                                |          | The number of loop groups.                                              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                 |          | The initial opacity in `0..=1`.                                         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)           |          | The sprite anchor origin.                                               |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial position.                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | `number`                                                 |          | The initial rotation in radians.                                        |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector2](/reference/sdk/models/v#Vector2)               |          | The initial scale.                                                      |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number`                                                 |          | The earliest command time, or `0` when the object has none.             |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                             | `integer`                                                |          | The number of trigger groups.                                           |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                |          | Whether the sprite starts additive.                                     |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                 |          | The sprite tint color.                                                  |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[] |          | Depth-of-field fallback sprites.                                        |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[] |          | Level-of-detail fallback sprites.                                       |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                 |          | The sprite texture path.                                                |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                     |          | The texture size used for scale conversion.                             |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                                  | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          |                                                                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                              | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          |                                                                         |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                      | [Channel2d](/reference/sdk/models/c#Channel2d) \| `null` |          |                                                                         |

## Line2dState {#Line2dState}

Sampled state of a 2D line.

Inherits [Sprite2dState](/reference/sdk/models/s#Sprite2dState) → [Node2dState](/reference/sdk/models/n#Node2dState) → [Object2dState](/reference/sdk/models/o#Object2dState).

| Name                                                                                                              | Type                                                   | Required | Description                                     |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                                   | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled anchor offset.                          |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                     | [Color4](/reference/sdk/models/c#Color4)               |          | Sampled tint.                                   |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)       | `boolean`                                              |          | Whether depth-of-field processing is disabled.  |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                | `integer`                                              |          | The active depth-of-field level.                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)       | `boolean`                                              |          | Whether level-of-detail processing is disabled. |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                | `integer`                                              |          | The active level-of-detail level.               |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                 | `number`                                               |          | Sampled opacity.                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                               | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled translation.                            |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                               | `number`                                               |          | Sampled rotation in radians.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                     | [Vector2](/reference/sdk/models/v#Vector2)             |          | Sampled per-axis scale.                         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                   | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)         |          | The sampled origin anchor.                      |
| `worldAnchor` (TypeScript, WebAssembly, Java, Python) · `WorldAnchor` (C#, Go) · `world_anchor` (Rust, C++)       | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space anchor offset.                  |
| `worldColor` (TypeScript, WebAssembly, Java, Python) · `WorldColor` (C#, Go) · `world_color` (Rust, C++)          | [Color4](/reference/sdk/models/c#Color4)               |          | The world-space tint.                           |
| `worldOpacity` (TypeScript, WebAssembly, Java, Python) · `WorldOpacity` (C#, Go) · `world_opacity` (Rust, C++)    | `number`                                               |          | The world-space opacity.                        |
| `worldPosition` (TypeScript, WebAssembly, Java, Python) · `WorldPosition` (C#, Go) · `world_position` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space position.                       |
| `worldRotation` (TypeScript, WebAssembly, Java, Python) · `WorldRotation` (C#, Go) · `world_rotation` (Rust, C++) | `number`                                               |          | The world-space rotation in radians.            |
| `worldScale` (TypeScript, WebAssembly, Java, Python) · `WorldScale` (C#, Go) · `world_scale` (Rust, C++)          | [Vector2](/reference/sdk/models/v#Vector2)             |          | The world-space scale.                          |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                               | `boolean`                                              |          | Whether the sprite composites additively.       |
| `dof` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dof` (C#, Go)                                         | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo) |          | The depth-of-field fallback sprite state.       |
| `lod` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lod` (C#, Go)                                         | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo) |          | The level-of-detail fallback sprite state.      |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)       | `string`                                               |          | The active texture path.                        |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)          | `number`[] \| `null`                                   |          | The texture size used for scale conversion.     |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                         | [Vector2](/reference/sdk/models/v#Vector2)             |          | The sampled end point.                          |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                     | [Vector2](/reference/sdk/models/v#Vector2)             |          | The sampled start point.                        |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                             | `number`                                               |          | The sampled thickness.                          |

## Line3dConfigureRequest {#Line3dConfigureRequest}

Set a 3D line's static configuration and geometry.

Inherits [Sprite3dConfigureRequest](/reference/sdk/models/s#Sprite3dConfigureRequest) → [Node3dConfigureRequest](/reference/sdk/models/n#Node3dConfigureRequest) → [Object3dConfigureRequest](/reference/sdk/models/o#Object3dConfigureRequest) → [Object3dConfiguration](/reference/sdk/models/o#Object3dConfiguration).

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
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                               |          | The texture size used for scale conversion.                                                                                                                                                                                               |
| `capOverlap` (TypeScript, WebAssembly, Java, Python) · `CapOverlap` (C#, Go) · `cap_overlap` (Rust, C++)                                   | `number` \| `null`                                                 |          | The extended-line cap overlap.                                                                                                                                                                                                            |
| `capSprite` (TypeScript, WebAssembly, Java, Python) · `CapSprite` (C#, Go) · `cap_sprite` (Rust, C++)                                      | `string` \| `null`                                                 |          | The optional extended-line cap sprite.                                                                                                                                                                                                    |
| `edgeOverlap` (TypeScript, WebAssembly, Java, Python) · `EdgeOverlap` (C#, Go) · `edge_overlap` (Rust, C++)                                | `number` \| `null`                                                 |          | The extended-line edge overlap.                                                                                                                                                                                                           |
| `edgeSprite` (TypeScript, WebAssembly, Java, Python) · `EdgeSprite` (C#, Go) · `edge_sprite` (Rust, C++)                                   | `string` \| `null`                                                 |          | The optional extended-line edge sprite.                                                                                                                                                                                                   |
| `enableEndCap` (TypeScript, WebAssembly, Java, Python) · `EnableEndCap` (C#, Go) · `enable_end_cap` (Rust, C++)                            | `boolean` \| `null`                                                |          | Whether the extended-line end cap is enabled.                                                                                                                                                                                             |
| `enableStartCap` (TypeScript, WebAssembly, Java, Python) · `EnableStartCap` (C#, Go) · `enable_start_cap` (Rust, C++)                      | `boolean` \| `null`                                                |          | Whether the extended-line start cap is enabled.                                                                                                                                                                                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                                  | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                   |          | The line end keyframes.                                                                                                                                                                                                                   |
| `endThickness` (TypeScript, WebAssembly, Java, Python) · `EndThickness` (C#, Go) · `end_thickness` (Rust, C++)                             | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                   |          | Extended-line end thickness keyframes.                                                                                                                                                                                                    |
| `orientedCaps` (TypeScript, WebAssembly, Java, Python) · `OrientedCaps` (C#, Go) · `oriented_caps` (Rust, C++)                             | `boolean` \| `null`                                                |          | Whether extended-line caps rotate with the line direction.                                                                                                                                                                                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                              | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                   |          | The line start keyframes.                                                                                                                                                                                                                 |
| `startThickness` (TypeScript, WebAssembly, Java, Python) · `StartThickness` (C#, Go) · `start_thickness` (Rust, C++)                       | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                   |          | Extended-line start thickness keyframes.                                                                                                                                                                                                  |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                      | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                   |          | The line thickness keyframes.                                                                                                                                                                                                             |

## Line3dCreateRequest {#Line3dCreateRequest}

Create a 3D line node referencing a line texture with optional origin and bitmap size.

Derived models: [Layer3dLineCreateRequest](/reference/sdk/models/l#Layer3dLineCreateRequest).

| Name                                                                                                        | Type                 | Required | Description                                       |
| ----------------------------------------------------------------------------------------------------------- | -------------------- | -------- | ------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)    | `number`[] \| `null` |          | The texture size used for scale conversion.       |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`   |          | An optional line node name for generator lookups. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | `integer` \| `null`  |          | The line anchor origin id (`0..8`).               |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`             | yes      | The line texture path.                            |

## Line3dExCreateRequest {#Line3dExCreateRequest}

A `Line3d.createEx` request (extended line with separate start/end thickness).

Derived models: [Layer3dLineExCreateRequest](/reference/sdk/models/l#Layer3dLineExCreateRequest).

| Name                                                                                                                  | Type                 | Required | Description                                  |
| --------------------------------------------------------------------------------------------------------------------- | -------------------- | -------- | -------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)              | `number`[] \| `null` |          | The texture size used for scale conversion.  |
| `capOverlap` (TypeScript, WebAssembly, Java, Python) · `CapOverlap` (C#, Go) · `cap_overlap` (Rust, C++)              | `number` \| `null`   |          | Cap overlap distance.                        |
| `capSprite` (TypeScript, WebAssembly, Java, Python) · `CapSprite` (C#, Go) · `cap_sprite` (Rust, C++)                 | `string` \| `null`   |          | Optional cap texture path.                   |
| `edgeOverlap` (TypeScript, WebAssembly, Java, Python) · `EdgeOverlap` (C#, Go) · `edge_overlap` (Rust, C++)           | `number` \| `null`   |          | Minimum visible edge height.                 |
| `edgeSprite` (TypeScript, WebAssembly, Java, Python) · `EdgeSprite` (C#, Go) · `edge_sprite` (Rust, C++)              | `string` \| `null`   |          | Optional edge texture path.                  |
| `enableEndCap` (TypeScript, WebAssembly, Java, Python) · `EnableEndCap` (C#, Go) · `enable_end_cap` (Rust, C++)       | `boolean` \| `null`  |          | Whether the end cap is enabled.              |
| `enableStartCap` (TypeScript, WebAssembly, Java, Python) · `EnableStartCap` (C#, Go) · `enable_start_cap` (Rust, C++) | `boolean` \| `null`  |          | Whether the start cap is enabled.            |
| `endThickness` (TypeScript, WebAssembly, Java, Python) · `EndThickness` (C#, Go) · `end_thickness` (Rust, C++)        | `number` \| `null`   |          | Initial end thickness multiplier.            |
| `orientedCaps` (TypeScript, WebAssembly, Java, Python) · `OrientedCaps` (C#, Go) · `oriented_caps` (Rust, C++)        | `boolean` \| `null`  |          | Whether caps rotate with the line direction. |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                       | `integer` \| `null`  |          | The line anchor origin id (`0..8`).          |
| `startThickness` (TypeScript, WebAssembly, Java, Python) · `StartThickness` (C#, Go) · `start_thickness` (Rust, C++)  | `number` \| `null`   |          | Initial start thickness multiplier.          |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)           | `string`             | yes      | The body texture path.                       |

## Line3dInfo {#Line3dInfo}

Identity information for a 3D line leaf.

Inherits [Sprite3dInfo](/reference/sdk/models/s#Sprite3dInfo) → [Node3dInfo](/reference/sdk/models/n#Node3dInfo) → [Object3dInfo](/reference/sdk/models/o#Object3dInfo).

| Name                                                                                                                                       | Type                                                       | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object3dInfo](/reference/sdk/models/o#Object3dInfo)[]     |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                                   |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                                  |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                                  | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`     |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                                  |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                         |          | A label for debugging.                                                  |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                                                    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The object dimensions.                                                  |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                            | `number`                                                   |          | The latest command time, or `0` when the object has none.               |
| `loopCount` (TypeScript, WebAssembly, Java, Python) · `LoopCount` (C#, Go) · `loop_count` (Rust, C++)                                      | `integer`                                                  |          | The number of loop groups.                                              |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                          | `number`                                                   |          | The initial opacity in `0..=1`.                                         |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)                                                  | [Vector4](/reference/sdk/models/v#Vector4)                 |          | Quaternion rotation `[x, y, z, w]`.                                     |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                            | `integer` \| `null`                                        |          | The sprite anchor origin id (`0..8`).                                   |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The local pivot.                                                        |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial position.                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial Euler rotation in radians.                                  |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++)                                      | `number`                                                   |          | Independent X-axis rotation in radians.                                 |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++)                                      | `number`                                                   |          | Independent Y-axis rotation in radians.                                 |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++)                                      | `number`                                                   |          | Independent Z-axis rotation in radians.                                 |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The initial scale.                                                      |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                                      | `number` \| `null`                                         |          | The sort key used by index sorters.                                     |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                                            | [SorterType](/reference/sdk/models/s#SorterType) \| `null` |          |                                                                         |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                      | `number`                                                   |          | The earliest command time, or `0` when the object has none.             |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)                                | `string`                                                   |          | The sprite texture path.                                                |
| `triggerCount` (TypeScript, WebAssembly, Java, Python) · `TriggerCount` (C#, Go) · `trigger_count` (Rust, C++)                             | `integer`                                                  |          | The number of trigger groups.                                           |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                                               | `number`                                                   |          | The painter's-algorithm depth.                                          |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                        | `boolean`                                                  |          | Whether the sprite starts additive.                                     |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                              | [Color4](/reference/sdk/models/c#Color4)                   |          | The sprite tint color.                                                  |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                   | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]   |          | Depth-of-field fallback sprites.                                        |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                   | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]   |          | Level-of-detail fallback sprites.                                       |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                   | `number`[] \| `null`                                       |          | The texture size used for scale conversion.                             |
| `capOverlap` (TypeScript, WebAssembly, Java, Python) · `CapOverlap` (C#, Go) · `cap_overlap` (Rust, C++)                                   | `number` \| `null`                                         |          | The extended-line cap overlap.                                          |
| `capSprite` (TypeScript, WebAssembly, Java, Python) · `CapSprite` (C#, Go) · `cap_sprite` (Rust, C++)                                      | `string` \| `null`                                         |          | The optional extended-line cap sprite.                                  |
| `edgeOverlap` (TypeScript, WebAssembly, Java, Python) · `EdgeOverlap` (C#, Go) · `edge_overlap` (Rust, C++)                                | `number` \| `null`                                         |          | The extended-line edge overlap.                                         |
| `edgeSprite` (TypeScript, WebAssembly, Java, Python) · `EdgeSprite` (C#, Go) · `edge_sprite` (Rust, C++)                                   | `string` \| `null`                                         |          | The optional extended-line edge sprite.                                 |
| `enableEndCap` (TypeScript, WebAssembly, Java, Python) · `EnableEndCap` (C#, Go) · `enable_end_cap` (Rust, C++)                            | `boolean` \| `null`                                        |          | Whether the extended-line end cap is enabled.                           |
| `enableStartCap` (TypeScript, WebAssembly, Java, Python) · `EnableStartCap` (C#, Go) · `enable_start_cap` (Rust, C++)                      | `boolean` \| `null`                                        |          | Whether the extended-line start cap is enabled.                         |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                                  | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]           |          | The line end keyframes.                                                 |
| `endThickness` (TypeScript, WebAssembly, Java, Python) · `EndThickness` (C#, Go) · `end_thickness` (Rust, C++)                             | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]           |          | Extended-line end thickness keyframes.                                  |
| `orientedCaps` (TypeScript, WebAssembly, Java, Python) · `OrientedCaps` (C#, Go) · `oriented_caps` (Rust, C++)                             | `boolean` \| `null`                                        |          | Whether extended-line caps rotate with the line direction.              |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                              | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]           |          | The line start keyframes.                                               |
| `startThickness` (TypeScript, WebAssembly, Java, Python) · `StartThickness` (C#, Go) · `start_thickness` (Rust, C++)                       | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]           |          | Extended-line start thickness keyframes.                                |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                      | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]           |          | The line thickness keyframes.                                           |

## Line3dState {#Line3dState}

Sampled state of a 3D line.

Inherits [Sprite3dState](/reference/sdk/models/s#Sprite3dState) → [Node3dState](/reference/sdk/models/n#Node3dState) → [Object3dState](/reference/sdk/models/o#Object3dState).

| Name                                                                                                                 | Type                                                       | Required | Description                                                           |
| -------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [Color4](/reference/sdk/models/c#Color4)                   |          | The inherited tint.                                                   |
| `determinant` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Determinant` (C#, Go)                            | `number`                                                   |          | The world-transform determinant (negative means mirrored).            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)          | `boolean`                                                  |          | Whether depth-of-field processing is disabled.                        |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                   | `integer`                                                  |          | The active depth-of-field level.                                      |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)          | `boolean`                                                  |          | Whether level-of-detail processing is disabled.                       |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                   | `integer`                                                  |          | The active level-of-detail level.                                     |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                    | `number`                                                   |          | The inherited opacity.                                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local position.                                               |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local Euler rotation.                                         |
| `rotationBefore` (TypeScript, WebAssembly, Java, Python) · `RotationBefore` (C#, Go) · `rotation_before` (Rust, C++) | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Accumulated Euler rotation sampled one frame earlier (`time - 33.3`). |
| `rotationXyz` (TypeScript, WebAssembly, Java, Python) · `RotationXyz` (C#, Go) · `rotation_xyz` (Rust, C++)          | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Accumulated Euler rotation in radians.                                |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | Sampled local scale.                                                  |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                          | `number`                                                   |          | The sample time in milliseconds.                                      |
| `worldTransform` (TypeScript, WebAssembly, Java, Python) · `WorldTransform` (C#, Go) · `world_transform` (Rust, C++) | [Matrix4](/reference/sdk/models/m#Matrix4)                 |          | The accumulated world transform.                                      |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                         | `number`                                                   |          | Accumulated painter's-algorithm depth.                                |
| `dimensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                              | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The object dimensions.                                                |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                      | `integer` \| `null`                                        |          | The sampled anchor origin id.                                         |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                | `number` \| `null`                                         |          | The sort key used by index sorters.                                   |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                      | [SorterType](/reference/sdk/models/s#SorterType) \| `null` |          |                                                                       |
| `worldPosition` (TypeScript, WebAssembly, Java, Python) · `WorldPosition` (C#, Go) · `world_position` (Rust, C++)    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space position.                                             |
| `worldRotation` (TypeScript, WebAssembly, Java, Python) · `WorldRotation` (C#, Go) · `world_rotation` (Rust, C++)    | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space rotation.                                             |
| `worldScale` (TypeScript, WebAssembly, Java, Python) · `WorldScale` (C#, Go) · `world_scale` (Rust, C++)             | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The world-space scale.                                                |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                  | `boolean`                                                  |          | Whether the sprite composites additively.                             |
| `dof` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Dof` (C#, Go)                                            | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)     |          | The depth-of-field fallback sprite state.                             |
| `lod` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Lod` (C#, Go)                                            | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)     |          | The level-of-detail fallback sprite state.                            |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++)          | `string`                                                   |          | The active texture path.                                              |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)             | `number`[] \| `null`                                       |          | The texture size used for scale conversion.                           |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                            | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The sampled end point.                                                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                        | [Vector3](/reference/sdk/models/v#Vector3)                 |          | The sampled start point.                                              |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                | `number`                                                   |          | The sampled thickness.                                                |

## LinearGradient {#LinearGradient}

A two-colour linear gradient.

| Name                                                                          | Type                                           | Required | Description                                            |
| ----------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------ |
| `angle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Angle` (C#, Go) | `number`                                       | yes      | The gradient direction in degrees (0 = left-to-right). |
| `from` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `From` (C#, Go)   | [RgbaColor](/reference/sdk/models/r#RgbaColor) | yes      | The colour at the gradient's start.                    |
| `to` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `To` (C#, Go)       | [RgbaColor](/reference/sdk/models/r#RgbaColor) | yes      | The colour at the gradient's end.                      |

## LineCap {#LineCap}

A line cap applied to stroke ends.

One of `"Butt"`, `"Round"`, `"Square"`.

## LineIntersectRequest {#LineIntersectRequest}

A line-segment intersection request.

| Name                                                                    | Type                                       | Required | Description                 |
| ----------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `a1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A1` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first segment's start.  |
| `a2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `A2` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The first segment's end.    |
| `b1` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B1` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second segment's start. |
| `b2` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `B2` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The second segment's end.   |

## LineJoin {#LineJoin}

A line join applied to stroke corners.

One of `"Miter"`, `"Bevel"`, `"Round"`.

## LoadBeatmapResult {#LoadBeatmapResult}

A summary of a loaded beatmap.

| Name                                                                                                           | Type      | Required | Description                   |
| -------------------------------------------------------------------------------------------------------------- | --------- | -------- | ----------------------------- |
| `hitObjects` (TypeScript, WebAssembly, Java, Python) · `HitObjects` (C#, Go) · `hit_objects` (Rust, C++)       | `integer` | yes      | The number of hit objects.    |
| `timingPoints` (TypeScript, WebAssembly, Java, Python) · `TimingPoints` (C#, Go) · `timing_points` (Rust, C++) | `integer` | yes      | The number of control points. |

## LodSampleResult {#LodSampleResult}

The LOD selected for a camera distance.

| Name                                                                                                                  | Type               | Required | Description                                                          |
| --------------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------------- |
| `detailScale` (TypeScript, WebAssembly, Java, Python) · `DetailScale` (C#, Go) · `detail_scale` (Rust, C++)           | `number`           | yes      | The detail scale for the selected level.                             |
| `distance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Distance` (C#, Go)                                   | `number`           | yes      | The queried distance in world units.                                 |
| `distanceToNext` (TypeScript, WebAssembly, Java, Python) · `DistanceToNext` (C#, Go) · `distance_to_next` (Rust, C++) | `number` \| `null` |          | Distance to the next LOD threshold, or `null` at the coarsest level. |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)                                         | `integer`          | yes      | The zero-based LOD level (0 is full detail).                         |
| `ratio` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ratio` (C#, Go)                                         | `number`           | yes      | The normalized distance relative to the camera extent.               |

## LODSpriteInfo {#LODSpriteInfo}

Level-of-detail fallback sprite metadata.

| Name                                                                                                        | Type      | Required | Description                                  |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------------- |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)                               | `integer` |          | The LOD level at which the fallback applies. |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                           | `number`  |          | The fallback opacity multiplier.             |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`  |          | The fallback texture path.                   |

## LoopDetectionOutput {#LoopDetectionOutput}

The detected fundamental period of a sampled signal.

| Name                                                                            | Type     | Required | Description                               |
| ------------------------------------------------------------------------------- | -------- | -------- | ----------------------------------------- |
| `error` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Error` (C#, Go)   | `number` | yes      | Maximum mismatch for the detected period. |
| `period` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Period` (C#, Go) | `number` | yes      | The fundamental period.                   |
| `phase` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Phase` (C#, Go)   | `number` | yes      | Phase offset (the first sample time).     |

## LoopDetectRequest {#LoopDetectRequest}

Detect a repeating loop period in a channel or sample sequence.

| Name                                                                                                  | Type                                               | Required | Description               |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------- |
| `maxPeriod` (TypeScript, WebAssembly, Java, Python) · `MaxPeriod` (C#, Go) · `max_period` (Rust, C++) | `number`                                           | yes      | Maximum candidate period. |
| `minPeriod` (TypeScript, WebAssembly, Java, Python) · `MinPeriod` (C#, Go) · `min_period` (Rust, C++) | `number`                                           | yes      | Minimum candidate period. |
| `samples` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Samples` (C#, Go)                     | [LoopSample](/reference/sdk/models/l#LoopSample)[] | yes      | The sampled signal.       |
| `tolerance` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance` (C#, Go)                 | `number`                                           | yes      | Maximum allowed mismatch. |

## LoopDetectResult {#LoopDetectResult}

The `Loop.detect` result.

| Name                                                                                  | Type                                                                         | Required | Description                                          |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ---------------------------------------------------- |
| `detection` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Detection` (C#, Go) | [LoopDetectionOutput](/reference/sdk/models/l#LoopDetectionOutput) \| `null` |          | The detected loop, or `null` when no period matched. |

## LoopSample {#LoopSample}

One sampled signal point used by loop detection.

| Name                                                                          | Type     | Required | Description    |
| ----------------------------------------------------------------------------- | -------- | -------- | -------------- |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number` | yes      | Sample time.   |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number` | yes      | Sampled value. |
