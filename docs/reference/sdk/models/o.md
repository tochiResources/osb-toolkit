---
title: Models · O
outline: [2]
---

# Models · O

## Object2d {#Object2d}

The base wire value for every 2D scene object.

Inherits [Node2d](/reference/sdk/models/n#Node2d).

| Name                                                                                                                          | Type                                                                         | Required | Description                                                                                                                                                                                                                                                                                 |
| ----------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                   | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[]                           |          | The in/out point pairs the object is active in: its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer (commands are clipped and the state there is held). Children inherit them.                                                        |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                           | [Node2d](/reference/sdk/models/n#Node2d)[]                                   |          | Child nodes.                                                                                                                                                                                                                                                                                |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                   | `boolean`                                                                    |          | Whether depth-of-field fallbacks are disabled for this node.                                                                                                                                                                                                                                |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                            | `integer`                                                                    |          | The active depth-of-field level used to select fallbacks.                                                                                                                                                                                                                                   |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                      | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]                     |          | Depth-of-field fallback textures.                                                                                                                                                                                                                                                           |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                             | [Effect](/reference/sdk/models/e#Effect)[]                                   |          | The effects applied to this node and its descendants (inherited from an effect layer or configured directly).                                                                                                                                                                               |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                                                       | `integer` \| `null`                                                          |          | The id a live runtime gives an object it stores (layer objects, created values and their children). Operations on a value with an id update and read the stored object, so the value never needs refreshing. Kept serializable so stored-object requests keep addressing the runtime value. |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                 | `integer`                                                                    | yes      | The node's zero-based index among its parent's children (`0` for a root node).                                                                                                                                                                                                              |
| `inheritsColor` (TypeScript, WebAssembly, Java, Python) · `InheritsColor` (C#, Go) · `inherits_color` (Rust, C++)             | `boolean` \| `null`                                                          |          | Whether children inherit this node's tint.                                                                                                                                                                                                                                                  |
| `inheritsOpacity` (TypeScript, WebAssembly, Java, Python) · `InheritsOpacity` (C#, Go) · `inherits_opacity` (Rust, C++)       | `boolean` \| `null`                                                          |          | Whether children inherit this node's opacity.                                                                                                                                                                                                                                               |
| `inheritsTransform` (TypeScript, WebAssembly, Java, Python) · `InheritsTransform` (C#, Go) · `inherits_transform` (Rust, C++) | `boolean` \| `null`                                                          |          | Whether children inherit this node's transform.                                                                                                                                                                                                                                             |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                 | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`                       |          | The osu! layer this node's sprites are written to.                                                                                                                                                                                                                                          |
| `line` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Line` (C#, Go)                                                   | [Line2d](/reference/sdk/models/l#Line2d) \| `null`                           |          | A line leaf; absent for other node kinds.                                                                                                                                                                                                                                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                   | `boolean`                                                                    |          | Whether level-of-detail fallbacks are disabled for this node.                                                                                                                                                                                                                               |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                            | `integer`                                                                    |          | The active level-of-detail level used to select fallbacks.                                                                                                                                                                                                                                  |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                      | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]                     |          | Level-of-detail fallback textures.                                                                                                                                                                                                                                                          |
| `mesh` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mesh` (C#, Go)                                                   | [Mesh2d](/reference/sdk/models/m#Mesh2d) \| `null`                           |          | A mesh leaf; absent for other node kinds.                                                                                                                                                                                                                                                   |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                   | `string` \| `null`                                                           |          | A label for debugging.                                                                                                                                                                                                                                                                      |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                               | [Sprite2d](/reference/sdk/models/s#Sprite2d) \| `null`                       |          | A sprite leaf; absent for a group node.                                                                                                                                                                                                                                                     |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                                           | [TransformTimeline2d](/reference/sdk/models/t#TransformTimeline2d) \| `null` |          | The node's per-field transform timeline.                                                                                                                                                                                                                                                    |
| `transform` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Transform` (C#, Go)                                         | [Transform2d](/reference/sdk/models/t#Transform2d) \| `null`                 |          | The node's static transform channels.                                                                                                                                                                                                                                                       |
| `triangle` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Triangle` (C#, Go)                                           | [Triangle2d](/reference/sdk/models/t#Triangle2d) \| `null`                   |          | A triangle leaf; absent for other node kinds.                                                                                                                                                                                                                                               |

## Object2dAddChildrenRequest {#Object2dAddChildrenRequest}

Append several children to a 2D object.

| Name                                                                                | Type                                                 | Required | Description                                                                 |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node2dChild](/reference/sdk/models/n#Node2dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)     | [Object2d](/reference/sdk/models/o#Object2d)         | yes      | The 2D object to update.                                                    |

## Object2dAddChildRequest {#Object2dAddChildRequest}

Append a child to a 2D object.

| Name                                                                            | Type                                               | Required | Description                                                            |
| ------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go)   | [Node2dChild](/reference/sdk/models/n#Node2dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d)       | yes      | The 2D object to update.                                               |

## Object2dAdditiveRequest {#Object2dAdditiveRequest}

An additive-blend mutation request for a 2D sprite.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                   | `boolean` \| `null`                                    |          | Whether additive blending is enabled.   |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D sprite to update.                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The command start time in milliseconds. |

## Object2dColorRequest {#Object2dColorRequest}

A 2D object color mutation request.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | A constant color value.                 |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the end.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the start.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Object2dConfiguration {#Object2dConfiguration}

The static (non-animated) configuration shared by every 2D object and scene.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.

Derived models: [Object2dConfigureRequest](/reference/sdk/models/o#Object2dConfigureRequest), [Scene2dConfigureRequest](/reference/sdk/models/s#Scene2dConfigureRequest).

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

## Object2dConfigureRequest {#Object2dConfigureRequest}

Set a 2D object's static configuration and return its information.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.

Inherits [Object2dConfiguration](/reference/sdk/models/o#Object2dConfiguration).

Derived models: [Node2dConfigureRequest](/reference/sdk/models/n#Node2dConfigureRequest).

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

## Object2dExcludeRequest {#Object2dExcludeRequest}

A 2D object exclusion mutation request.

| Name                                                                              | Type                                         | Required | Description                                 |
| --------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean`                                    | yes      | Whether the object is excluded from output. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to update.                    |

## Object2dFadeRequest {#Object2dFadeRequest}

A 2D object fade-opacity mutation request.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                     |          | The opacity at the end.                 |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | `number` \| `null`                                     |          | A constant opacity value.               |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number` \| `null`                                     |          | The opacity at the start.               |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Object2dGetChildRequest {#Object2dGetChildRequest}

Look up a child of a 2D object by index.

| Name                                                                            | Type                                         | Required | Description                 |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D parent object.       |

## Object2dInfo {#Object2dInfo}

Shared identity and hierarchy information for a 2D object.

Derived models: [Node2dInfo](/reference/sdk/models/n#Node2dInfo), [Scene2dInfo](/reference/sdk/models/s#Scene2dInfo).

| Name                                                                                                                                       | Type                                                   | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------ | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object2dInfo](/reference/sdk/models/o#Object2dInfo)[] |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                               |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                              |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                              | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                     |          | A label for debugging.                                                  |

## Object2dRemoveChildrenRequest {#Object2dRemoveChildrenRequest}

Remove several children from a 2D object by index.

| Name                                                                              | Type                                         | Required | Description                   |
| --------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------- |
| `indexes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[]                                  | yes      | The zero-based child indexes. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to update.      |

## Object2dRemoveChildRequest {#Object2dRemoveChildRequest}

Remove a child from a 2D object by index.

| Name                                                                            | Type                                         | Required | Description                 |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to update.    |

## Object2dRequest {#Object2dRequest}

A request targeting a 2D object value.

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

## Object2dState {#Object2dState}

Sampled state of a 2D object.

Derived models: [Node2dState](/reference/sdk/models/n#Node2dState), [Scene2dState](/reference/sdk/models/s#Scene2dState).

| Name                                                                                                        | Type                                       | Required | Description                                     |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------- |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2) |          | Sampled anchor offset.                          |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                               | [Color4](/reference/sdk/models/c#Color4)   |          | Sampled tint.                                   |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++) | `boolean`                                  |          | Whether depth-of-field processing is disabled.  |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)          | `integer`                                  |          | The active depth-of-field level.                |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++) | `boolean`                                  |          | Whether level-of-detail processing is disabled. |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)          | `integer`                                  |          | The active level-of-detail level.               |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                           | `number`                                   |          | Sampled opacity.                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2) |          | Sampled translation.                            |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                         | `number`                                   |          | Sampled rotation in radians.                    |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                               | [Vector2](/reference/sdk/models/v#Vector2) |          | Sampled per-axis scale.                         |

## Object2dStateRequest {#Object2dStateRequest}

A request to sample a 2D node.

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

## Object2dTimeRangeRequest {#Object2dTimeRangeRequest}

A 2D object time-range query.

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect. |

## Object2dTimeRequest {#Object2dTimeRequest}

An active-state query for a 2D object.

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

## Object2dWriteOsbRequest {#Object2dWriteOsbRequest}

A `.osb` write request for a 2D object.

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                      | [Object2d](/reference/sdk/models/o#Object2d) \| `null`             |          | The 2D object to write.          |

## Object3d {#Object3d}

The base wire value for every 3D scene object.

Inherits [Node3d](/reference/sdk/models/n#Node3d).

| Name                                                                                                                                    | Type                                                                         | Required | Description                                                                                                                                                                                                                                                                                 |
| --------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, WebAssembly, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                             | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[]                           |          | The in/out point pairs the object is active in: its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer (commands are clipped and the state there is held). Children inherit them.                                                        |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                     | `boolean` \| `null`                                                          |          | Whether the sprite composites additively.                                                                                                                                                                                                                                                   |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++)                                | `number`[] \| `null`                                                         |          | The sprite bitmap size used for primitive scale conversion.                                                                                                                                                                                                                                 |
| `capOverlap` (TypeScript, WebAssembly, Java, Python) · `CapOverlap` (C#, Go) · `cap_overlap` (Rust, C++)                                | `number` \| `null`                                                           |          | Cap overlap distance for Line3dEx.                                                                                                                                                                                                                                                          |
| `capSprite` (TypeScript, WebAssembly, Java, Python) · `CapSprite` (C#, Go) · `cap_sprite` (Rust, C++)                                   | `string` \| `null`                                                           |          | Optional Line3dEx cap sprite path.                                                                                                                                                                                                                                                          |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                     | [Node3d](/reference/sdk/models/n#Node3d)[]                                   |          | Child nodes.                                                                                                                                                                                                                                                                                |
| `childrenInheritLayer` (TypeScript, WebAssembly, Java, Python) · `ChildrenInheritLayer` (C#, Go) · `children_inherit_layer` (Rust, C++) | `boolean` \| `null`                                                          |          | Whether this object's children inherit its osu! layer.                                                                                                                                                                                                                                      |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                                           | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | Tint colour keyframes.                                                                                                                                                                                                                                                                      |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                             | `boolean`                                                                    |          | Whether depth-of-field fallbacks are disabled for this node.                                                                                                                                                                                                                                |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                      | `integer`                                                                    |          | The active depth-of-field level used to select fallbacks.                                                                                                                                                                                                                                   |
| `dofSprites` (TypeScript, WebAssembly, Java, Python) · `DofSprites` (C#, Go) · `dof_sprites` (Rust, C++)                                | [DOFSpriteInfo](/reference/sdk/models/d#DOFSpriteInfo)[]                     |          | Depth-of-field fallback textures.                                                                                                                                                                                                                                                           |
| `drawBelowParent` (TypeScript, WebAssembly, Java, Python) · `DrawBelowParent` (C#, Go) · `draw_below_parent` (Rust, C++)                | `boolean` \| `null`                                                          |          | Whether this object draws below its parent sprite.                                                                                                                                                                                                                                          |
| `edgeOverlap` (TypeScript, WebAssembly, Java, Python) · `EdgeOverlap` (C#, Go) · `edge_overlap` (Rust, C++)                             | `number` \| `null`                                                           |          | Minimum visible edge height for Line3dEx.                                                                                                                                                                                                                                                   |
| `edgeSprite` (TypeScript, WebAssembly, Java, Python) · `EdgeSprite` (C#, Go) · `edge_sprite` (Rust, C++)                                | `string` \| `null`                                                           |          | Optional Line3dEx edge sprite path.                                                                                                                                                                                                                                                         |
| `effects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                       | [Effect](/reference/sdk/models/e#Effect)[]                                   |          | The effects applied to this node and its descendants (inherited from an effect layer or configured directly).                                                                                                                                                                               |
| `enableEndCap` (TypeScript, WebAssembly, Java, Python) · `EnableEndCap` (C#, Go) · `enable_end_cap` (Rust, C++)                         | `boolean` \| `null`                                                          |          | Whether the Line3dEx end cap is enabled.                                                                                                                                                                                                                                                    |
| `enableStartCap` (TypeScript, WebAssembly, Java, Python) · `EnableStartCap` (C#, Go) · `enable_start_cap` (Rust, C++)                   | `boolean` \| `null`                                                          |          | Whether the Line3dEx start cap is enabled.                                                                                                                                                                                                                                                  |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                               | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | The line end point.                                                                                                                                                                                                                                                                         |
| `endThickness` (TypeScript, WebAssembly, Java, Python) · `EndThickness` (C#, Go) · `end_thickness` (Rust, C++)                          | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Line3dEx thickness multiplier near the end.                                                                                                                                                                                                                                                 |
| `faces` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Faces` (C#, Go)                                                           | [MeshFace](/reference/sdk/models/m#MeshFace)[]                               |          | Mesh faces.                                                                                                                                                                                                                                                                                 |
| `frameDelay` (TypeScript, WebAssembly, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++)                                | `number` \| `null`                                                           |          | Delay between animation frames, in milliseconds.                                                                                                                                                                                                                                            |
| `frames` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Frames` (C#, Go)                                                         | `string`[]                                                                   |          | Animation frame paths (empty = a still sprite).                                                                                                                                                                                                                                             |
| `has3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Has3d` (C#, Go)                                                           | `boolean` \| `null`                                                          |          | Whether this node carries 3D content.                                                                                                                                                                                                                                                       |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                                                                 | `integer` \| `null`                                                          |          | The id a live runtime gives an object it stores (layer objects, created values and their children). Operations on a value with an id update and read the stored object, so the value never needs refreshing. Kept serializable so stored-object requests keep addressing the runtime value. |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                           | `integer`                                                                    | yes      | The node's zero-based index among its parent's children (`0` for a root node).                                                                                                                                                                                                              |
| `inheritsColor` (TypeScript, WebAssembly, Java, Python) · `InheritsColor` (C#, Go) · `inherits_color` (Rust, C++)                       | `boolean` \| `null`                                                          |          | Whether the node inherits its parent's tint.                                                                                                                                                                                                                                                |
| `inheritsOpacity` (TypeScript, WebAssembly, Java, Python) · `InheritsOpacity` (C#, Go) · `inherits_opacity` (Rust, C++)                 | `boolean` \| `null`                                                          |          | Whether the node inherits its parent's opacity.                                                                                                                                                                                                                                             |
| `inheritsRotation` (TypeScript, WebAssembly, Java, Python) · `InheritsRotation` (C#, Go) · `inherits_rotation` (Rust, C++)              | `boolean` \| `null`                                                          |          | Whether the node inherits its parent's rotation.                                                                                                                                                                                                                                            |
| `inheritsZDepth` (TypeScript, WebAssembly, Java, Python) · `InheritsZDepth` (C#, Go) · `inherits_z_depth` (Rust, C++)                   | `boolean` \| `null`                                                          |          | Whether the node inherits its parent's depth.                                                                                                                                                                                                                                               |
| `isCamera` (TypeScript, WebAssembly, Java, Python) · `IsCamera` (C#, Go) · `is_camera` (Rust, C++)                                      | `boolean` \| `null`                                                          |          | Whether this node is a camera (not itself drawn).                                                                                                                                                                                                                                           |
| `isScene` (TypeScript, WebAssembly, Java, Python) · `IsScene` (C#, Go) · `is_scene` (Rust, C++)                                         | `boolean` \| `null`                                                          |          | Whether this node is a scene root (not itself drawn).                                                                                                                                                                                                                                       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                                                             | [Node3dKind](/reference/sdk/models/n#Node3dKind) \| `null`                   |          | The object kind; omitted inputs are inferred from their fields.                                                                                                                                                                                                                             |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                           | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`                       |          | The osu! layer this object's sprites are written to.                                                                                                                                                                                                                                        |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                             | `boolean`                                                                    |          | Whether level-of-detail fallbacks are disabled for this node.                                                                                                                                                                                                                               |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                      | `integer`                                                                    |          | The active level-of-detail level used to select fallbacks.                                                                                                                                                                                                                                  |
| `lodSprites` (TypeScript, WebAssembly, Java, Python) · `LodSprites` (C#, Go) · `lod_sprites` (Rust, C++)                                | [LODSpriteInfo](/reference/sdk/models/l#LODSpriteInfo)[]                     |          | Level-of-detail fallback textures.                                                                                                                                                                                                                                                          |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                                                   | map<string, `string`>                                                        |          | Material name -&gt; sprite path.                                                                                                                                                                                                                                                            |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                             | `string` \| `null`                                                           |          | A label for debugging.                                                                                                                                                                                                                                                                      |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                                       | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Opacity keyframes.                                                                                                                                                                                                                                                                          |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go)                                               | [Keyframe4](/reference/sdk/models/k#Keyframe4)[]                             |          | Quaternion rotation keyframes `[x, y, z, w]` (replaces Euler rotation when non-empty).                                                                                                                                                                                                      |
| `orientedCaps` (TypeScript, WebAssembly, Java, Python) · `OrientedCaps` (C#, Go) · `oriented_caps` (Rust, C++)                          | `boolean` \| `null`                                                          |          | Whether Line3dEx caps rotate with the line direction.                                                                                                                                                                                                                                       |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                         | `integer` \| `null`                                                          |          | The sprite anchor origin id (`0..8`).                                                                                                                                                                                                                                                       |
| `pivot` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Pivot` (C#, Go)                                                           | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | The local pivot rotation/scale act about.                                                                                                                                                                                                                                                   |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go)                                                         | [Keyframe3](/reference/sdk/models/k#Keyframe3)[][]                           |          | The triangle points `[p0, p1, p2]`.                                                                                                                                                                                                                                                         |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                                     | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World position keyframes.                                                                                                                                                                                                                                                                   |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                                     | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | Euler rotation keyframes in radians.                                                                                                                                                                                                                                                        |
| `rotationMode` (TypeScript, WebAssembly, Java, Python) · `RotationMode` (C#, Go) · `rotation_mode` (Rust, C++)                          | [LegacyAxis](/reference/sdk/models/l#LegacyAxis) \| `null`                   |          | The legacy orientation axis (`fixed`, `unitX`, `unitY`).                                                                                                                                                                                                                                    |
| `rotationX` (TypeScript, WebAssembly, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++)                                   | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Independent X-axis rotation keyframes in radians (overrides `rotation.x`).                                                                                                                                                                                                                  |
| `rotationY` (TypeScript, WebAssembly, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++)                                   | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Independent Y-axis rotation keyframes in radians (overrides `rotation.y`).                                                                                                                                                                                                                  |
| `rotationZ` (TypeScript, WebAssembly, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++)                                   | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Independent Z-axis rotation keyframes in radians (overrides `rotation.z`).                                                                                                                                                                                                                  |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                           | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | World scale keyframes.                                                                                                                                                                                                                                                                      |
| `scene2d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene2d` (C#, Go)                                                       | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null`                         |          | A 2D scene drawn in this node's local space.                                                                                                                                                                                                                                                |
| `sortIndex` (TypeScript, WebAssembly, Java, Python) · `SortIndex` (C#, Go) · `sort_index` (Rust, C++)                                   | `number` \| `null`                                                           |          | The node's sort key used by index sorters.                                                                                                                                                                                                                                                  |
| `sorter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sorter` (C#, Go)                                                         | [SorterType](/reference/sdk/models/s#SorterType) \| `null`                   |          | The child ordering strategy used during traversal.                                                                                                                                                                                                                                          |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)                                                         | `string`                                                                     |          | The sprite texture path (required for a sprite, optional otherwise).                                                                                                                                                                                                                        |
| `spriteRotation` (TypeScript, WebAssembly, Java, Python) · `SpriteRotation` (C#, Go) · `sprite_rotation` (Rust, C++)                    | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Per-sprite rotation keyframes (radians).                                                                                                                                                                                                                                                    |
| `spriteScale` (TypeScript, WebAssembly, Java, Python) · `SpriteScale` (C#, Go) · `sprite_scale` (Rust, C++)                             | [Keyframe2](/reference/sdk/models/k#Keyframe2)[]                             |          | Per-sprite scale keyframes.                                                                                                                                                                                                                                                                 |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                           | [Keyframe3](/reference/sdk/models/k#Keyframe3)[]                             |          | The line start point.                                                                                                                                                                                                                                                                       |
| `startThickness` (TypeScript, WebAssembly, Java, Python) · `StartThickness` (C#, Go) · `start_thickness` (Rust, C++)                    | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Line3dEx thickness multiplier near the start.                                                                                                                                                                                                                                               |
| `thickness` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Thickness` (C#, Go)                                                   | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | The line thickness.                                                                                                                                                                                                                                                                         |
| `timeline` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Timeline` (C#, Go)                                                     | [TransformTimeline3d](/reference/sdk/models/t#TransformTimeline3d) \| `null` |          | The node's per-field transform timeline.                                                                                                                                                                                                                                                    |
| `useDistanceFade` (TypeScript, WebAssembly, Java, Python) · `UseDistanceFade` (C#, Go) · `use_distance_fade` (Rust, C++)                | `boolean` \| `null`                                                          |          | Whether distance fade applies to the node's sprite leaves.                                                                                                                                                                                                                                  |
| `vertices` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Vertices` (C#, Go)                                                     | [Vector3](/reference/sdk/models/v#Vector3)[]                                 |          | Mesh vertices.                                                                                                                                                                                                                                                                              |
| `was3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Was3d` (C#, Go)                                                           | `boolean` \| `null`                                                          |          | Whether this node was authored as 3D (used by sorter strategies).                                                                                                                                                                                                                           |
| `withinComposition` (TypeScript, WebAssembly, Java, Python) · `WithinComposition` (C#, Go) · `within_composition` (Rust, C++)           | `boolean` \| `null`                                                          |          | Whether this object belongs to a composition group.                                                                                                                                                                                                                                         |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                                            | [Keyframe1](/reference/sdk/models/k#Keyframe1)[]                             |          | Painter's-algorithm depth keyframes.                                                                                                                                                                                                                                                        |

## Object3dAddChildrenRequest {#Object3dAddChildrenRequest}

Append several children to a 3D object.

| Name                                                                                | Type                                                 | Required | Description                                                                 |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node3dChild](/reference/sdk/models/n#Node3dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)     | [Object3d](/reference/sdk/models/o#Object3d)         | yes      | The 3D object to update.                                                    |

## Object3dAddChildRequest {#Object3dAddChildRequest}

Append a child to a 3D object.

| Name                                                                            | Type                                               | Required | Description                                                            |
| ------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go)   | [Node3dChild](/reference/sdk/models/n#Node3dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d)       | yes      | The 3D object to update.                                               |

## Object3dAdditiveRequest {#Object3dAdditiveRequest}

An additive-blend mutation request for a 3D sprite.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                   | `boolean` \| `null`                                    |          | Whether additive blending is enabled.   |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D sprite to update.                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The command start time in milliseconds. |

## Object3dColorRequest {#Object3dColorRequest}

A 3D object color mutation request.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | A constant color value.                 |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the end.                   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the start.                 |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Object3dConfiguration {#Object3dConfiguration}

The static (non-animated) configuration shared by every 3D object and scene.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.

Derived models: [Object3dConfigureRequest](/reference/sdk/models/o#Object3dConfigureRequest), [Scene3dConfigureRequest](/reference/sdk/models/s#Scene3dConfigureRequest).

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

## Object3dConfigureRequest {#Object3dConfigureRequest}

Set a 3D object's static configuration and return its information.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.

Inherits [Object3dConfiguration](/reference/sdk/models/o#Object3dConfiguration).

Derived models: [Node3dConfigureRequest](/reference/sdk/models/n#Node3dConfigureRequest).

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

## Object3dExcludeRequest {#Object3dExcludeRequest}

A 3D object exclusion mutation request.

| Name                                                                              | Type                                         | Required | Description                                 |
| --------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean`                                    | yes      | Whether the object is excluded from output. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to update.                    |

## Object3dFadeRequest {#Object3dFadeRequest}

A 3D object fade-opacity mutation request.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                     |          | The opacity at the end.                 |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | `number` \| `null`                                     |          | A constant opacity value.               |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number` \| `null`                                     |          | The opacity at the start.               |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Object3dGetChildRequest {#Object3dGetChildRequest}

Look up a child of a 3D object by index.

| Name                                                                            | Type                                         | Required | Description                 |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D parent object.       |

## Object3dInfo {#Object3dInfo}

Shared identity and hierarchy information for a 3D object.

Derived models: [Node3dInfo](/reference/sdk/models/n#Node3dInfo), [Scene3dInfo](/reference/sdk/models/s#Scene3dInfo).

| Name                                                                                                                                       | Type                                                   | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------ | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object3dInfo](/reference/sdk/models/o#Object3dInfo)[] |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, WebAssembly, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                               |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                              |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                              | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                     |          | A label for debugging.                                                  |

## Object3dRemoveChildrenRequest {#Object3dRemoveChildrenRequest}

Remove several children from a 3D object by index.

| Name                                                                              | Type                                         | Required | Description                   |
| --------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------- |
| `indexes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[]                                  | yes      | The zero-based child indexes. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to update.      |

## Object3dRemoveChildRequest {#Object3dRemoveChildRequest}

Remove a child from a 3D object by index.

| Name                                                                            | Type                                         | Required | Description                 |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to update.    |

## Object3dRequest {#Object3dRequest}

A request targeting a 3D object value.

| Name                                                                            | Type                                         | Required | Description          |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

## Object3dRotationFlipRequest {#Object3dRotationFlipRequest}

An `Object3d.rotationFlip` request: optionally negates a state's rotation.

| Name                                                                          | Type                                                   | Required | Description                     |
| ----------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------- |
| `flip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Flip` (C#, Go)   | `boolean` \| `null`                                    |          | Whether to negate the rotation. |
| `state` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `State` (C#, Go) | [Object3dState](/reference/sdk/models/o#Object3dState) | yes      | The state to update.            |

## Object3dState {#Object3dState}

Sampled state of a 3D object.

Derived models: [Node3dState](/reference/sdk/models/n#Node3dState), [Scene3dState](/reference/sdk/models/s#Scene3dState).

| Name                                                                                                                 | Type                                       | Required | Description                                                           |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------------------------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [Color4](/reference/sdk/models/c#Color4)   |          | The inherited tint.                                                   |
| `determinant` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Determinant` (C#, Go)                            | `number`                                   |          | The world-transform determinant (negative means mirrored).            |
| `dofDisabled` (TypeScript, WebAssembly, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)          | `boolean`                                  |          | Whether depth-of-field processing is disabled.                        |
| `dofLevel` (TypeScript, WebAssembly, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                   | `integer`                                  |          | The active depth-of-field level.                                      |
| `lodDisabled` (TypeScript, WebAssembly, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)          | `boolean`                                  |          | Whether level-of-detail processing is disabled.                       |
| `lodLevel` (TypeScript, WebAssembly, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                   | `integer`                                  |          | The active level-of-detail level.                                     |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                    | `number`                                   |          | The inherited opacity.                                                |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3) |          | Sampled local position.                                               |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3) |          | Sampled local Euler rotation.                                         |
| `rotationBefore` (TypeScript, WebAssembly, Java, Python) · `RotationBefore` (C#, Go) · `rotation_before` (Rust, C++) | [Vector3](/reference/sdk/models/v#Vector3) |          | Accumulated Euler rotation sampled one frame earlier (`time - 33.3`). |
| `rotationXyz` (TypeScript, WebAssembly, Java, Python) · `RotationXyz` (C#, Go) · `rotation_xyz` (Rust, C++)          | [Vector3](/reference/sdk/models/v#Vector3) |          | Accumulated Euler rotation in radians.                                |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [Vector3](/reference/sdk/models/v#Vector3) |          | Sampled local scale.                                                  |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                          | `number`                                   |          | The sample time in milliseconds.                                      |
| `worldTransform` (TypeScript, WebAssembly, Java, Python) · `WorldTransform` (C#, Go) · `world_transform` (Rust, C++) | [Matrix4](/reference/sdk/models/m#Matrix4) |          | The accumulated world transform.                                      |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                         | `number`                                   |          | Accumulated painter's-algorithm depth.                                |

## Object3dStateRequest {#Object3dStateRequest}

A request to sample a 3D node.

| Name                                                                        | Type                                     | Required | Description                      |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

## Object3dTimeRangeRequest {#Object3dTimeRangeRequest}

A 3D object time-range query.

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect. |

## Object3dTimeRequest {#Object3dTimeRequest}

An active-state query for a 3D object.

| Name                                                                            | Type                                         | Required | Description                      |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

## Object3dWriteOsbRequest {#Object3dWriteOsbRequest}

A `.osb` write request for a 3D object.

| Name                                                                                                                 | Type                                                               | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                      | [Object3d](/reference/sdk/models/o#Object3d) \| `null`             |          | The 3D object to write.          |

## ObjParseOptions {#ObjParseOptions}

Fine-grained mesh parsing/material options.

| Name                                                                                                     | Type                                               | Required | Description                                       |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------------- |
| `bitmapSize` (TypeScript, WebAssembly, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++) | `number`[] \| `null`                               |          | The sprite bitmap size used for scale conversion. |
| `materials` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Materials` (C#, Go)                    | map<string, `string`>                              |          | Material name -&gt; sprite path.                  |
| `scale` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scale` (C#, Go)                            | `number` \| `null`                                 |          | Uniform vertex scale.                             |
| `spritePath` (TypeScript, WebAssembly, Java, Python) · `SpritePath` (C#, Go) · `sprite_path` (Rust, C++) | `string` \| `null`                                 |          | The sprite path used by untextured faces.         |
| `upAxis` (TypeScript, WebAssembly, Java, Python) · `UpAxis` (C#, Go) · `up_axis` (Rust, C++)             | [UpAxis](/reference/sdk/models/u#UpAxis) \| `null` |          | Source up-axis.                                   |

## OcclusionMethod {#OcclusionMethod}

How hidden surfaces are removed during the 3D bake.

One of `"auto"`, `"none"`, `"painter"`, `"zBuffer"`, `"visibility"`, `"invertedHull"`.

## OcclusionOptions {#OcclusionOptions}

Configurable occlusion culling / hidden-surface removal options.

The same options can be set globally, per sprite (`sprites`/`spriteNames` or
`allSprites`) and per dimension (`2d`/`3d` overrides).

| Name                                                                                                                                                         | Type                                                                   | Required | Description                                                        |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------- | -------- | ------------------------------------------------------------------ |
| `2d`                                                                                                                                                         | [OcclusionOptions](/reference/sdk/models/o#OcclusionOptions) \| `null` |          | Overrides for 2D content.                                          |
| `3d`                                                                                                                                                         | [OcclusionOptions](/reference/sdk/models/o#OcclusionOptions) \| `null` |          | Overrides for 3D content.                                          |
| `allSprites` (TypeScript, WebAssembly, Java, Python) · `AllSprites` (C#, Go) · `all_sprites` (Rust, C++)                                                     | `boolean` \| `null`                                                    |          | Apply to every sprite (default true when no sprite list is given). |
| `backfaceCulling` (TypeScript, WebAssembly, Java, Python) · `BackfaceCulling` (C#, Go) · `backface_culling` (Rust, C++)                                      | `boolean` \| `null`                                                    |          | Cull back-facing polygons (default true).                          |
| `enabled` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Enabled` (C#, Go)                                                                            | `boolean`                                                              |          | Enable occlusion processing (default true).                        |
| `frontFaceCulling` (TypeScript, WebAssembly, Java, Python) · `FrontFaceCulling` (C#, Go) · `front_face_culling` (Rust, C++)                                  | `boolean` \| `null`                                                    |          | Cull front-facing polygons.                                        |
| `hiddenSurfaceRemoval` (TypeScript, WebAssembly, Java, Python) · `HiddenSurfaceRemoval` (C#, Go) · `hidden_surface_removal` (Rust, C++)                      | `boolean` \| `null`                                                    |          | Enable/disable hidden-surface removal.                             |
| `invertedHull` (TypeScript, WebAssembly, Java, Python) · `InvertedHull` (C#, Go) · `inverted_hull` (Rust, C++)                                               | `boolean` \| `null`                                                    |          | Use the inverted-hull technique.                                   |
| `method` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Method` (C#, Go)                                                                              | [OcclusionMethod](/reference/sdk/models/o#OcclusionMethod)             |          | The hidden-surface removal method (`auto` by default).             |
| `occlusionCulling` (TypeScript, WebAssembly, Java, Python) · `OcclusionCulling` (C#, Go) · `occlusion_culling` (Rust, C++)                                   | `boolean` \| `null`                                                    |          | Enable/disable occlusion culling.                                  |
| `painter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Painter` (C#, Go)                                                                            | `boolean` \| `null`                                                    |          | Use the painter's algorithm for ordering.                          |
| `spriteNames` (TypeScript, WebAssembly, Java, Python) · `SpriteNames` (C#, Go) · `sprite_names` (Rust, C++)                                                  | `string`[]                                                             |          | Individual sprite names the options apply to.                      |
| `sprites` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprites` (C#, Go)                                                                            | `integer`[]                                                            |          | Individual sprite indexes the options apply to.                    |
| `visibility` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Visibility` (C#, Go)                                                                      | `boolean` \| `null`                                                    |          | Use visibility analysis.                                           |
| `visibleSurfaceDetermination` (TypeScript, WebAssembly, Java, Python) · `VisibleSurfaceDetermination` (C#, Go) · `visible_surface_determination` (Rust, C++) | `boolean` \| `null`                                                    |          | Enable/disable visible-surface determination.                      |
| `zBuffering` (TypeScript, WebAssembly, Java, Python) · `ZBuffering` (C#, Go) · `z_buffering` (Rust, C++)                                                     | `boolean` \| `null`                                                    |          | Use z-buffering for hidden-surface removal.                        |

## OkResult {#OkResult}

A generic acknowledgement.

| Name                                                                    | Type      | Required | Description               |
| ----------------------------------------------------------------------- | --------- | -------- | ------------------------- |
| `ok` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ok` (C#, Go) | `boolean` | yes      | Always `true` on success. |

## OptimizeOptions {#OptimizeOptions}

The knobs controlling an optimization pass (all default to `false`/none).

| Name                                                                                                                                          | Type                | Required | Description                                                                                                          |
| --------------------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------- |
| `deduplicate` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Deduplicate` (C#, Go)                                                     | `boolean` \| `null` |          | Remove commands identical to an earlier command of the same type.                                                    |
| `deduplicateSprites` (TypeScript, WebAssembly, Java, Python) · `DeduplicateSprites` (C#, Go) · `deduplicate_sprites` (Rust, C++)              | `boolean` \| `null` |          | Remove sprites identical to an earlier sprite on the same layer.                                                     |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++)                                   | `boolean` \| `null` |          | Detect consistently repeating commands and turn them into loop groups.                                               |
| `flattenLoops` (TypeScript, WebAssembly, Java, Python) · `FlattenLoops` (C#, Go) · `flatten_loops` (Rust, C++)                                | `boolean` \| `null` |          | Expand loop groups into repeated top-level commands.                                                                 |
| `flattenTriggers` (TypeScript, WebAssembly, Java, Python) · `FlattenTriggers` (C#, Go) · `flatten_triggers` (Rust, C++)                       | `boolean` \| `null` |          | Expand trigger groups into top-level commands.                                                                       |
| `mergeAdjacent` (TypeScript, WebAssembly, Java, Python) · `MergeAdjacent` (C#, Go) · `merge_adjacent` (Rust, C++)                             | `boolean` \| `null` |          | Merge a command with the next when they are continuous.                                                              |
| `removeInvisibleSprites` (TypeScript, WebAssembly, Java, Python) · `RemoveInvisibleSprites` (C#, Go) · `remove_invisible_sprites` (Rust, C++) | `boolean` \| `null` |          | Remove sprites that are never drawn (always transparent, zero-scaled or additive black; see `osb.sprite.invisible`). |
| `removeRedundant` (TypeScript, WebAssembly, Java, Python) · `RemoveRedundant` (C#, Go) · `remove_redundant` (Rust, C++)                       | `boolean` \| `null` |          | Remove zero-duration commands whose value does not change.                                                           |
| `sortSprites` (TypeScript, WebAssembly, Java, Python) · `SortSprites` (C#, Go) · `sort_sprites` (Rust, C++)                                   | `boolean` \| `null` |          | Stable-sort each layer's sprites by their earliest command time.                                                     |
| `splitThreshold` (TypeScript, WebAssembly, Java, Python) · `SplitThreshold` (C#, Go) · `split_threshold` (Rust, C++)                          | `number` \| `null`  |          | Split commands longer than this many milliseconds (into linear pieces).                                              |

## OptimizeOsuRequest {#OptimizeOsuRequest}

An `.osu` optimization request.

| Name                                                                        | Type     | Required | Description              |
| --------------------------------------------------------------------------- | -------- | -------- | ------------------------ |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The `.osu` beatmap text. |

## OptimizeOsuResult {#OptimizeOsuResult}

The optimized `.osu` text plus the stats.

| Name                                                                          | Type                                                         | Required | Description                |
| ----------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | -------------------------- |
| `stats` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stats` (C#, Go) | [OptimizeOsuStats](/reference/sdk/models/o#OptimizeOsuStats) | yes      | The effect of the pass.    |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)   | `string`                                                     | yes      | The optimized `.osu` text. |

## OptimizeOsuStats {#OptimizeOsuStats}

The effect of an `.osu` optimization pass.

| Name                                                                                                                                 | Type      | Required | Description                      |
| ------------------------------------------------------------------------------------------------------------------------------------ | --------- | -------- | -------------------------------- |
| `timingPointsAfter` (TypeScript, WebAssembly, Java, Python) · `TimingPointsAfter` (C#, Go) · `timing_points_after` (Rust, C++)       | `integer` | yes      | Timing points after optimizing.  |
| `timingPointsBefore` (TypeScript, WebAssembly, Java, Python) · `TimingPointsBefore` (C#, Go) · `timing_points_before` (Rust, C++)    | `integer` | yes      | Timing points before optimizing. |
| `timingPointsRemoved` (TypeScript, WebAssembly, Java, Python) · `TimingPointsRemoved` (C#, Go) · `timing_points_removed` (Rust, C++) | `integer` | yes      | Duplicate timing points removed. |

## OptimizeReduceCommandsRequest {#OptimizeReduceCommandsRequest}

`Optimize.reduceCommands`: resample and simplify an existing storyboard's
commands with the generate sampling (per kind; loops and triggers kept).

| Name                                                                                                                 | Type                                                                 | Required | Description                                                                                                |
| -------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------- |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++)          | `boolean` \| `null`                                                  |          | Detect repeating commands as loops when parsing `text` (default `true`).                                   |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)             | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`           |          | Converts selected easings into sampled linear commands (disabled by default).                              |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null`   |          | Export the reduced storyboard as `.osb` text with these settings and return `osb` instead of `storyboard`. |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                  | [CommandSampling](/reference/sdk/models/c#CommandSampling) \| `null` |          | The per-kind sampling (the generate defaults when absent).                                                 |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null`           |          | The storyboard model. Give `text` instead to parse, reduce and (with `exportSettings`) export in one call. |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                          | `string` \| `null`                                                   |          | `.osb` or `.osu` text to parse (alternative to `storyboard`).                                              |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                   | `number` \| `null`                                                   |          | The sample step in milliseconds when the sampling sets none (default `16`).                                |

## OptimizeReduceCommandsResult {#OptimizeReduceCommandsResult}

The reduced storyboard plus what changed.

| Name                                                                                                                    | Type                                                       | Required | Description                                                                          |
| ----------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------ |
| `channelsReduced` (TypeScript, WebAssembly, Java, Python) · `ChannelsReduced` (C#, Go) · `channels_reduced` (Rust, C++) | `integer`                                                  | yes      | Sprite command kinds that were reduced.                                              |
| `commandsAfter` (TypeScript, WebAssembly, Java, Python) · `CommandsAfter` (C#, Go) · `commands_after` (Rust, C++)       | `integer`                                                  | yes      | Commands after.                                                                      |
| `commandsBefore` (TypeScript, WebAssembly, Java, Python) · `CommandsBefore` (C#, Go) · `commands_before` (Rust, C++)    | `integer`                                                  | yes      | Commands before.                                                                     |
| `osb` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Osb` (C#, Go)                                               | `string` \| `null`                                         |          | The reduced storyboard as `.osb` text, when `exportSettings` was given.              |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                                 | [Storyboard](/reference/sdk/models/s#Storyboard) \| `null` |          | The storyboard with reduced commands (absent when `exportSettings` asked for `osb`). |

## OptimizeReduceKeyframesRequest {#OptimizeReduceKeyframesRequest}

`Optimize.reduceKeyframes`: simplify a keyframe list on its own.

| Name                                                                                                     | Type                                                                   | Required | Description                                                                    |
| -------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++) | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`             |          | Converts selected easings into sampled linear keyframes (disabled by default). |
| `keyframes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Keyframes` (C#, Go)                    | [ChannelKeyframe](/reference/sdk/models/c#ChannelKeyframe)[]           | yes      | The keyframes (any number of value components).                                |
| `sampling` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sampling` (C#, Go)                      | [KeyframeSampling](/reference/sdk/models/k#KeyframeSampling) \| `null` |          | How they are reduced.                                                          |

## OptimizeRequest {#OptimizeRequest}

An `.osb` optimization request.

| Name                                                                                                                 | Type                                                               | Required | Description                                                    |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings for the optimized `.osb` text. |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)                                    | [OptimizeOptions](/reference/sdk/models/o#OptimizeOptions)         | yes      | The optimization options.                                      |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                          | `string`                                                           | yes      | The `.osb` storyboard text.                                    |

## OptimizeResult {#OptimizeResult}

The optimized `.osb` text plus the stats.

| Name                                                                          | Type                                                   | Required | Description                           |
| ----------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------- |
| `osb` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Osb` (C#, Go)     | `string`                                               | yes      | The optimized `.osb` storyboard text. |
| `stats` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Stats` (C#, Go) | [OptimizeStats](/reference/sdk/models/o#OptimizeStats) | yes      | The effect of the pass.               |

## OptimizeSmoothKeyframesRequest {#OptimizeSmoothKeyframesRequest}

`Optimize.smoothKeyframes`: remove jitter from a keyframe list without
reducing it.

| Name                                                                                                     | Type                                                                 | Required | Description                                                                    |
| -------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `easingBake` (TypeScript, WebAssembly, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++) | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`           |          | Converts selected easings into sampled linear keyframes (disabled by default). |
| `keyframes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Keyframes` (C#, Go)                    | [ChannelKeyframe](/reference/sdk/models/c#ChannelKeyframe)[]         | yes      | The keyframes (any number of value components).                                |
| `smoothing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                    | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null` |          | The One Euro filter settings (defaults when absent).                           |

## OptimizeStats {#OptimizeStats}

The effect of an optimization pass.

| Name                                                                                                                                | Type      | Required | Description                                                  |
| ----------------------------------------------------------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------------------------ |
| `commandsAfter` (TypeScript, WebAssembly, Java, Python) · `CommandsAfter` (C#, Go) · `commands_after` (Rust, C++)                   | `integer` | yes      | The command count after optimizing.                          |
| `commandsBefore` (TypeScript, WebAssembly, Java, Python) · `CommandsBefore` (C#, Go) · `commands_before` (Rust, C++)                | `integer` | yes      | The command count before optimizing.                         |
| `deduplicated` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Deduplicated` (C#, Go)                                         | `integer` | yes      | Commands removed as duplicates.                              |
| `loopsDetected` (TypeScript, WebAssembly, Java, Python) · `LoopsDetected` (C#, Go) · `loops_detected` (Rust, C++)                   | `integer` | yes      | Repeating command runs detected and turned into loop groups. |
| `loopsFlattened` (TypeScript, WebAssembly, Java, Python) · `LoopsFlattened` (C#, Go) · `loops_flattened` (Rust, C++)                | `integer` | yes      | Loop groups flattened into top-level commands.               |
| `merged` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Merged` (C#, Go)                                                     | `integer` | yes      | Commands merged into a neighbour.                            |
| `removed` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Removed` (C#, Go)                                                   | `integer` | yes      | Commands removed as redundant.                               |
| `split` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Split` (C#, Go)                                                       | `integer` | yes      | Extra commands introduced by splitting.                      |
| `spritesDeduplicated` (TypeScript, WebAssembly, Java, Python) · `SpritesDeduplicated` (C#, Go) · `sprites_deduplicated` (Rust, C++) | `integer` | yes      | Sprites removed as duplicates.                               |
| `spritesInvisible` (TypeScript, WebAssembly, Java, Python) · `SpritesInvisible` (C#, Go) · `sprites_invisible` (Rust, C++)          | `integer` | yes      | Sprites removed because they are never drawn.                |
| `spritesSorted` (TypeScript, WebAssembly, Java, Python) · `SpritesSorted` (C#, Go) · `sprites_sorted` (Rust, C++)                   | `integer` | yes      | Sprites reordered by their earliest command time.            |
| `triggersFlattened` (TypeScript, WebAssembly, Java, Python) · `TriggersFlattened` (C#, Go) · `triggers_flattened` (Rust, C++)       | `integer` | yes      | Trigger groups flattened into top-level commands.            |

## OptimizeStoryboardRequest {#OptimizeStoryboardRequest}

A live-model optimization/export request.

| Name                                                                                                                 | Type                                                               | Required | Description                                                    |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------------- |
| `exportSettings` (TypeScript, WebAssembly, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings for the optimized `.osb` text. |
| `options` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Options` (C#, Go)                                    | [OptimizeOptions](/reference/sdk/models/o#OptimizeOptions)         | yes      | The optimization options.                                      |
| `storyboard` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard)                   | yes      | The storyboard model (`Generator.storyboard` shape).           |

## OptionalBeatmapResult {#OptionalBeatmapResult}

An optional beatmap result.

| Name                                                                              | Type                                                 | Required | Description                    |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null` |          | The beatmap, if one is active. |

## OptionalControlPointResult {#OptionalControlPointResult}

An optional control point result.

| Name                                                                                                           | Type                                                           | Required | Description                          |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ------------------------------------ |
| `controlPoint` (TypeScript, WebAssembly, Java, Python) · `ControlPoint` (C#, Go) · `control_point` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint) \| `null` |          | The control point, if one is active. |

## OptionalObject2dResult {#OptionalObject2dResult}

An optional 2D object result.

| Name                                                                            | Type                                                   | Required | Description                        |
| ------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The matched parent object, if any. |

## OptionalObject3dResult {#OptionalObject3dResult}

An optional 3D object result.

| Name                                                                            | Type                                                   | Required | Description                        |
| ------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The matched parent object, if any. |

## OptionalPointResult {#OptionalPointResult}

An optional point result.

| Name                                                                          | Type                                                 | Required | Description                              |
| ----------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------- |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The point, or `null` when there is none. |

## OptionalStringResult {#OptionalStringResult}

An optional string result.

| Name                                                                          | Type               | Required | Description                |
| ----------------------------------------------------------------------------- | ------------------ | -------- | -------------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `string` \| `null` |          | The optional string value. |

## OptionalTimeRangeResult {#OptionalTimeRangeResult}

An optional occupied time range.

| Name                                                                          | Type                                                                 | Required | Description                                  |
| ----------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | -------------------------------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [TimeRangeResult](/reference/sdk/models/t#TimeRangeResult) \| `null` |          | The occupied time range, or null when empty. |

## OptionalWorldResult {#OptionalWorldResult}

An optional world result (the generator runtime has zero or one world).

| Name                                                                          | Type                                             | Required | Description                                |
| ----------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------------------------ |
| `world` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) \| `null` |          | The generator's world, if one was created. |

## OrientationResolveRequest {#OrientationResolveRequest}

Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

| Name                                                                                      | Type                                                           | Required | Description                   |
| ----------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ----------------------------- |
| `context` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Context` (C#, Go)         | [ProjectionContext](/reference/sdk/models/p#ProjectionContext) | yes      | The projected sprite context. |
| `orientation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Orientation` (C#, Go) | [SpriteOrientation](/reference/sdk/models/s#SpriteOrientation) | yes      | The orientation algorithm.    |

## OriginGetOriginVectorRequest {#OriginGetOriginVectorRequest}

Return an anchor origin's offset vector for an image size.

| Name                                                                            | Type                                           | Required | Description        |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------ |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The image height.  |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The anchor origin. |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The image width.   |

## OriginInScreenBoundsRequest {#OriginInScreenBoundsRequest}

Check whether a rotated sprite's bounds intersect the screen.

| Name                                                                                | Type                                       | Required | Description                 |
| ----------------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)     | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The resolved origin offset. |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The sprite centre.          |
| `rotation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rotation` (C#, Go) | `number`                                   | yes      | The rotation in radians.    |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)         | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The sprite size.            |

## OriginResolveAnchor3dRequest {#OriginResolveAnchor3dRequest}

Resolve a 3D anchor point relative to an image size and origin.

| Name                                                                            | Type                                           | Required | Description                          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------ |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3)     | yes      | The anchor offset in texture pixels. |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The image height.                    |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The anchor origin.                   |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The image width.                     |

## OriginResolveAnchorRequest {#OriginResolveAnchorRequest}

Resolve a 2D anchor point relative to an image size and origin.

| Name                                                                            | Type                                           | Required | Description                          |
| ------------------------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------ |
| `anchor` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Anchor` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2)     | yes      | The anchor offset in texture pixels. |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The image height.                    |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The anchor origin.                   |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The image width.                     |

## OsbEasing {#OsbEasing}

The 35 osu! storyboard easing functions.

One of `"None"`, `"Out"`, `"In"`, `"InQuad"`, `"OutQuad"`, `"InOutQuad"`, `"InCubic"`, `"OutCubic"`, `"InOutCubic"`, `"InQuart"`, `"OutQuart"`, `"InOutQuart"`, `"InQuint"`, `"OutQuint"`, `"InOutQuint"`, `"InSine"`, `"OutSine"`, `"InOutSine"`, `"InExpo"`, `"OutExpo"`, `"InOutExpo"`, `"InCirc"`, `"OutCirc"`, `"InOutCirc"`, `"InElastic"`, `"OutElastic"`, `"OutElasticHalf"`, `"OutElasticQuarter"`, `"InOutElastic"`, `"InBack"`, `"OutBack"`, `"InOutBack"`, `"InBounce"`, `"OutBounce"`, `"InOutBounce"`.

## OsbLayer {#OsbLayer}

A standard osu! storyboard layer.

One of `"Background"`, `"Fail"`, `"Pass"`, `"Foreground"`, `"Overlay"`.

## OsbLoopType {#OsbLoopType}

How an animation advances after its final frame.

One of `"LoopOnce"`, `"LoopForever"`.

## OsbOrigin {#OsbOrigin}

Sprite anchor origin (osu! `.osb` origin ids 0..8).

One of `"TopLeft"`, `"TopCentre"`, `"TopRight"`, `"CentreLeft"`, `"Centre"`, `"CentreRight"`, `"BottomLeft"`, `"BottomCentre"`, `"BottomRight"`.

## OszExportRequest {#OszExportRequest}

An `.osz` export request.

| Name                                                                            | Type       | Required | Description                                                 |
| ------------------------------------------------------------------------------- | ---------- | -------- | ----------------------------------------------------------- |
| `files` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Files` (C#, Go)   | `string`[] | yes      | The files to pack (they are stored under their base names). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`   | yes      | The output `.osz` path.                                     |

## OszImportRequest {#OszImportRequest}

An `.osz` import request.

| Name                                                                                                  | Type     | Required | Description                    |
| ----------------------------------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `outputDir` (TypeScript, WebAssembly, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++) | `string` | yes      | The directory to extract into. |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                           | `string` | yes      | The `.osz` path.               |

## OszManifest {#OszManifest}

The result of importing or exporting an `.osz`.

| Name                                                                                            | Type               | Required | Description                                                            |
| ----------------------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------------------------------------------------------- |
| `files` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Files` (C#, Go)                   | `string`[]         | yes      | The archive entries (or exported files).                               |
| `osbText` (TypeScript, WebAssembly, Java, Python) · `OsbText` (C#, Go) · `osb_text` (Rust, C++) | `string` \| `null` |          | The extracted/imported storyboard text, when the archive has a `.osb`. |
| `osuText` (TypeScript, WebAssembly, Java, Python) · `OsuText` (C#, Go) · `osu_text` (Rust, C++) | `string` \| `null` |          | The extracted/imported beatmap text, when the archive has a `.osu`.    |
