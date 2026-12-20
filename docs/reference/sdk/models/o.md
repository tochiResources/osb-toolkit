---
title: Models · O
outline: [2]
---

# Models · O

## Object2d {#Object2d}

The base wire value for every 2D scene object.

A [Node2d](/reference/sdk/models/n#Node2d).

## Object2dAddChildrenRequest {#Object2dAddChildrenRequest}

Append several children to a 2D object.

| Name                                                                   | Type                                                 | Required | Description                                                                 |
| ---------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node2dChild](/reference/sdk/models/n#Node2dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)     | [Object2d](/reference/sdk/models/o#Object2d)         | yes      | The 2D object to update.                                                    |

## Object2dAddChildRequest {#Object2dAddChildRequest}

Append a child to a 2D object.

| Name                                                               | Type                                               | Required | Description                                                            |
| ------------------------------------------------------------------ | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, Java, Python, Rust, C++) · `Child` (C#, Go)   | [Node2dChild](/reference/sdk/models/n#Node2dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d)       | yes      | The 2D object to update.                                               |

## Object2dAdditiveRequest {#Object2dAdditiveRequest}

An additive-blend mutation request for a 2D sprite.

| Name                                                                                     | Type                                                   | Required | Description                             |
| ---------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `additive` (TypeScript, Java, Python, Rust, C++) · `Additive` (C#, Go)                   | `boolean` \| `null`                                    |          | Whether additive blending is enabled.   |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D sprite to update.                |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The command start time in milliseconds. |

## Object2dColorRequest {#Object2dColorRequest}

A 2D object color mutation request.

| Name                                                                                     | Type                                                   | Required | Description                             |
| ---------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | A constant color value.                 |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the end.                   |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the start.                 |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Object2dConfiguration {#Object2dConfiguration}

The static (non-animated) configuration shared by every 2D object and scene.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.

| Name                                                                                                                          | Type                                                         | Required | Description                                                                                                                                                                                                                               |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                           |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                          |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                          |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `exclude` (TypeScript, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                          |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`       |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                          |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                          |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                           |          | A label for debugging.                                                                                                                                                                                                                    |

## Object2dConfigureRequest {#Object2dConfigureRequest}

Set a 2D object's static configuration and return its information.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.

A `object`.

## Object2dExcludeRequest {#Object2dExcludeRequest}

A 2D object exclusion mutation request.

| Name                                                                 | Type                                         | Required | Description                                 |
| -------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean`                                    | yes      | Whether the object is excluded from output. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to update.                    |

## Object2dFadeRequest {#Object2dFadeRequest}

A 2D object fade-opacity mutation request.

| Name                                                                                     | Type                                                   | Required | Description                             |
| ---------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                     |          | The opacity at the end.                 |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `opacity` (TypeScript, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | `number` \| `null`                                     |          | A constant opacity value.               |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number` \| `null`                                     |          | The opacity at the start.               |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Object2dGetChildRequest {#Object2dGetChildRequest}

Look up a child of a 2D object by index.

| Name                                                               | Type                                         | Required | Description                 |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D parent object.       |

## Object2dInfo {#Object2dInfo}

Shared identity and hierarchy information for a 2D object.

| Name                                                                                                                          | Type                                                   | Required | Description                                                             |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object2dInfo](/reference/sdk/models/o#Object2dInfo)[] |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                               |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                              |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                              | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                     |          | A label for debugging.                                                  |

## Object2dRemoveChildrenRequest {#Object2dRemoveChildrenRequest}

Remove several children from a 2D object by index.

| Name                                                                 | Type                                         | Required | Description                   |
| -------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------- |
| `indexes` (TypeScript, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[]                                  | yes      | The zero-based child indexes. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to update.      |

## Object2dRemoveChildRequest {#Object2dRemoveChildRequest}

Remove a child from a 2D object by index.

| Name                                                               | Type                                         | Required | Description                 |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to update.    |

## Object2dRequest {#Object2dRequest}

A request targeting a 2D object value.

| Name                                                               | Type                                         | Required | Description          |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object value. |

## Object2dState {#Object2dState}

Sampled state of a 2D object.

| Name                                                                                           | Type                                       | Required | Description                                     |
| ---------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------- |
| `anchor` (TypeScript, Java, Python, Rust, C++) · `Anchor` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2) |          | Sampled anchor offset.                          |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                               | [Color4](/reference/sdk/models/c#Color4)   |          | Sampled tint.                                   |
| `dofDisabled` (TypeScript, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++) | `boolean`                                  |          | Whether depth-of-field processing is disabled.  |
| `dofLevel` (TypeScript, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)          | `integer`                                  |          | The active depth-of-field level.                |
| `lodDisabled` (TypeScript, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++) | `boolean`                                  |          | Whether level-of-detail processing is disabled. |
| `lodLevel` (TypeScript, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)          | `integer`                                  |          | The active level-of-detail level.               |
| `opacity` (TypeScript, Java, Python, Rust, C++) · `Opacity` (C#, Go)                           | `number`                                   |          | Sampled opacity.                                |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2) |          | Sampled translation.                            |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go)                         | `number`                                   |          | Sampled rotation in radians.                    |
| `scale` (TypeScript, Java, Python, Rust, C++) · `Scale` (C#, Go)                               | [Vector2](/reference/sdk/models/v#Vector2) |          | Sampled per-axis scale.                         |

## Object2dStateRequest {#Object2dStateRequest}

A request to sample a 2D node.

| Name                                                           | Type                                     | Required | Description                      |
| -------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d) | yes      | The node to sample.              |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

## Object2dTimeRangeRequest {#Object2dTimeRangeRequest}

A 2D object time-range query.

| Name                                                               | Type                                         | Required | Description               |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect. |

## Object2dTimeRequest {#Object2dTimeRequest}

An active-state query for a 2D object.

| Name                                                               | Type                                         | Required | Description                      |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect.        |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

## Object2dWriteOsbRequest {#Object2dWriteOsbRequest}

A `.osb` write request for a 2D object.

| Name                                                                                                    | Type                                                               | Required | Description                      |
| ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)                                      | [Object2d](/reference/sdk/models/o#Object2d) \| `null`             |          | The 2D object to write.          |

## Object3d {#Object3d}

The base wire value for every 3D scene object.

A [Node3d](/reference/sdk/models/n#Node3d).

## Object3dAddChildrenRequest {#Object3dAddChildrenRequest}

Append several children to a 3D object.

| Name                                                                   | Type                                                 | Required | Description                                                                 |
| ---------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node3dChild](/reference/sdk/models/n#Node3dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)     | [Object3d](/reference/sdk/models/o#Object3d)         | yes      | The 3D object to update.                                                    |

## Object3dAddChildRequest {#Object3dAddChildRequest}

Append a child to a 3D object.

| Name                                                               | Type                                               | Required | Description                                                            |
| ------------------------------------------------------------------ | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, Java, Python, Rust, C++) · `Child` (C#, Go)   | [Node3dChild](/reference/sdk/models/n#Node3dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d)       | yes      | The 3D object to update.                                               |

## Object3dAdditiveRequest {#Object3dAdditiveRequest}

An additive-blend mutation request for a 3D sprite.

| Name                                                                                     | Type                                                   | Required | Description                             |
| ---------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `additive` (TypeScript, Java, Python, Rust, C++) · `Additive` (C#, Go)                   | `boolean` \| `null`                                    |          | Whether additive blending is enabled.   |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D sprite to update.                |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The command start time in milliseconds. |

## Object3dColorRequest {#Object3dColorRequest}

A 3D object color mutation request.

| Name                                                                                     | Type                                                   | Required | Description                             |
| ---------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | A constant color value.                 |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the end.                   |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Color4](/reference/sdk/models/c#Color4) \| `null`     |          | The color at the start.                 |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Object3dConfiguration {#Object3dConfiguration}

The static (non-animated) configuration shared by every 3D object and scene.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.

| Name                                                                                                                          | Type                                                         | Required | Description                                                                                                                                                                                                                               |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activeSpans` (TypeScript, Java, Python) · `ActiveSpans` (C#, Go) · `active_spans` (Rust, C++)                                | [ActiveSpan](/reference/sdk/models/a#ActiveSpan)[] \| `null` |          | The in/out point pairs the object is active in, replacing the current ones (an empty list clears them): its sprites start and end exactly at each resolved span, one sprite per span, like an After Effects layer. Children inherit them. |
| `commandSplitThreshold` (TypeScript, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number` \| `null`                                           |          | The command split threshold for `.osb` export.                                                                                                                                                                                            |
| `dofDisabled` (TypeScript, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean` \| `null`                                          |          | Whether depth-of-field processing is disabled.                                                                                                                                                                                            |
| `dofLevel` (TypeScript, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                                         | `integer` \| `null`                                          |          | The active depth-of-field level.                                                                                                                                                                                                          |
| `exclude` (TypeScript, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean` \| `null`                                          |          | Whether the object is excluded from output.                                                                                                                                                                                               |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`       |          | The osu! layer assignment.                                                                                                                                                                                                                |
| `lodDisabled` (TypeScript, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean` \| `null`                                          |          | Whether level-of-detail processing is disabled.                                                                                                                                                                                           |
| `lodLevel` (TypeScript, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                                         | `integer` \| `null`                                          |          | The active level-of-detail level.                                                                                                                                                                                                         |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                           |          | A label for debugging.                                                                                                                                                                                                                    |

## Object3dConfigureRequest {#Object3dConfigureRequest}

Set a 3D object's static configuration and return its information.

Static properties only: animated state (position, scale, rotation, opacity, color, flips, additive) is driven by the command operations.

A `object`.

## Object3dExcludeRequest {#Object3dExcludeRequest}

A 3D object exclusion mutation request.

| Name                                                                 | Type                                         | Required | Description                                 |
| -------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------------------- |
| `exclude` (TypeScript, Java, Python, Rust, C++) · `Exclude` (C#, Go) | `boolean`                                    | yes      | Whether the object is excluded from output. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to update.                    |

## Object3dFadeRequest {#Object3dFadeRequest}

A 3D object fade-opacity mutation request.

| Name                                                                                     | Type                                                   | Required | Description                             |
| ---------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number` \| `null`                                     |          | The opacity at the end.                 |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `opacity` (TypeScript, Java, Python, Rust, C++) · `Opacity` (C#, Go)                     | `number` \| `null`                                     |          | A constant opacity value.               |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number` \| `null`                                     |          | The opacity at the start.               |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Object3dGetChildRequest {#Object3dGetChildRequest}

Look up a child of a 3D object by index.

| Name                                                               | Type                                         | Required | Description                 |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D parent object.       |

## Object3dInfo {#Object3dInfo}

Shared identity and hierarchy information for a 3D object.

| Name                                                                                                                          | Type                                                   | Required | Description                                                             |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------------------------------- |
| `children` (TypeScript, Java, Python, Rust, C++) · `Children` (C#, Go)                                                        | [Object3dInfo](/reference/sdk/models/o#Object3dInfo)[] |          | The child objects.                                                      |
| `commandSplitThreshold` (TypeScript, Java, Python) · `CommandSplitThreshold` (C#, Go) · `command_split_threshold` (Rust, C++) | `number`                                               |          | The command split threshold for `.osb` export (`0` disables splitting). |
| `dofDisabled` (TypeScript, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether depth-of-field processing is disabled for this object.          |
| `exclude` (TypeScript, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                          | `boolean`                                              |          | Whether the object is excluded from output.                             |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)                                                              | `integer`                                              | yes      | The object's zero-based index among its siblings.                       |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The osu! layer this object writes to.                                   |
| `lodDisabled` (TypeScript, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)                                | `boolean`                                              |          | Whether level-of-detail processing is disabled for this object.         |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                | `string` \| `null`                                     |          | A label for debugging.                                                  |

## Object3dRemoveChildrenRequest {#Object3dRemoveChildrenRequest}

Remove several children from a 3D object by index.

| Name                                                                 | Type                                         | Required | Description                   |
| -------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------------------------- |
| `indexes` (TypeScript, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `integer`[]                                  | yes      | The zero-based child indexes. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)   | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to update.      |

## Object3dRemoveChildRequest {#Object3dRemoveChildRequest}

Remove a child from a 3D object by index.

| Name                                                               | Type                                         | Required | Description                 |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | --------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)   | `integer`                                    | yes      | The zero-based child index. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to update.    |

## Object3dRequest {#Object3dRequest}

A request targeting a 3D object value.

| Name                                                               | Type                                         | Required | Description          |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | -------------------- |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object value. |

## Object3dRotationFlipRequest {#Object3dRotationFlipRequest}

An `Object3d.rotationFlip` request: optionally negates a state's rotation.

| Name                                                             | Type                                                   | Required | Description                     |
| ---------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------- |
| `flip` (TypeScript, Java, Python, Rust, C++) · `Flip` (C#, Go)   | `boolean` \| `null`                                    |          | Whether to negate the rotation. |
| `state` (TypeScript, Java, Python, Rust, C++) · `State` (C#, Go) | [Object3dState](/reference/sdk/models/o#Object3dState) | yes      | The state to update.            |

## Object3dState {#Object3dState}

Sampled state of a 3D object.

| Name                                                                                                    | Type                                       | Required | Description                                                           |
| ------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------------------------------------------------- |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                                        | [Color4](/reference/sdk/models/c#Color4)   |          | The inherited tint.                                                   |
| `determinant` (TypeScript, Java, Python, Rust, C++) · `Determinant` (C#, Go)                            | `number`                                   |          | The world-transform determinant (negative means mirrored).            |
| `dofDisabled` (TypeScript, Java, Python) · `DofDisabled` (C#, Go) · `dof_disabled` (Rust, C++)          | `boolean`                                  |          | Whether depth-of-field processing is disabled.                        |
| `dofLevel` (TypeScript, Java, Python) · `DofLevel` (C#, Go) · `dof_level` (Rust, C++)                   | `integer`                                  |          | The active depth-of-field level.                                      |
| `lodDisabled` (TypeScript, Java, Python) · `LodDisabled` (C#, Go) · `lod_disabled` (Rust, C++)          | `boolean`                                  |          | Whether level-of-detail processing is disabled.                       |
| `lodLevel` (TypeScript, Java, Python) · `LodLevel` (C#, Go) · `lod_level` (Rust, C++)                   | `integer`                                  |          | The active level-of-detail level.                                     |
| `opacity` (TypeScript, Java, Python, Rust, C++) · `Opacity` (C#, Go)                                    | `number`                                   |          | The inherited opacity.                                                |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3) |          | Sampled local position.                                               |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                  | [Vector3](/reference/sdk/models/v#Vector3) |          | Sampled local Euler rotation.                                         |
| `rotationBefore` (TypeScript, Java, Python) · `RotationBefore` (C#, Go) · `rotation_before` (Rust, C++) | [Vector3](/reference/sdk/models/v#Vector3) |          | Accumulated Euler rotation sampled one frame earlier (`time - 33.3`). |
| `rotationXyz` (TypeScript, Java, Python) · `RotationXyz` (C#, Go) · `rotation_xyz` (Rust, C++)          | [Vector3](/reference/sdk/models/v#Vector3) |          | Accumulated Euler rotation in radians.                                |
| `scale` (TypeScript, Java, Python, Rust, C++) · `Scale` (C#, Go)                                        | [Vector3](/reference/sdk/models/v#Vector3) |          | Sampled local scale.                                                  |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)                                          | `number`                                   |          | The sample time in milliseconds.                                      |
| `worldTransform` (TypeScript, Java, Python) · `WorldTransform` (C#, Go) · `world_transform` (Rust, C++) | [Matrix4](/reference/sdk/models/m#Matrix4) |          | The accumulated world transform.                                      |
| `zDepth` (TypeScript, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)                         | `number`                                   |          | Accumulated painter's-algorithm depth.                                |

## Object3dStateRequest {#Object3dStateRequest}

A request to sample a 3D node.

| Name                                                           | Type                                     | Required | Description                      |
| -------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------------------- |
| `node` (TypeScript, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to sample.              |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go) | `number`                                 | yes      | The sample time in milliseconds. |

## Object3dTimeRangeRequest {#Object3dTimeRangeRequest}

A 3D object time-range query.

| Name                                                               | Type                                         | Required | Description               |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect. |

## Object3dTimeRequest {#Object3dTimeRequest}

An active-state query for a 3D object.

| Name                                                               | Type                                         | Required | Description                      |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | -------------------------------- |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect.        |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                     | yes      | The sample time in milliseconds. |

## Object3dWriteOsbRequest {#Object3dWriteOsbRequest}

A `.osb` write request for a 3D object.

| Name                                                                                                    | Type                                                               | Required | Description                      |
| ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------- |
| `exportSettings` (TypeScript, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings. |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go)                                      | [Object3d](/reference/sdk/models/o#Object3d) \| `null`             |          | The 3D object to write.          |

## ObjParseOptions {#ObjParseOptions}

Fine-grained mesh parsing/material options.

| Name                                                                                        | Type                                               | Required | Description                                       |
| ------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ------------------------------------------------- |
| `bitmapSize` (TypeScript, Java, Python) · `BitmapSize` (C#, Go) · `bitmap_size` (Rust, C++) | `number`[] \| `null`                               |          | The sprite bitmap size used for scale conversion. |
| `materials` (TypeScript, Java, Python, Rust, C++) · `Materials` (C#, Go)                    | map<string, `string`>                              |          | Material name -&gt; sprite path.                  |
| `scale` (TypeScript, Java, Python, Rust, C++) · `Scale` (C#, Go)                            | `number` \| `null`                                 |          | Uniform vertex scale.                             |
| `spritePath` (TypeScript, Java, Python) · `SpritePath` (C#, Go) · `sprite_path` (Rust, C++) | `string` \| `null`                                 |          | The sprite path used by untextured faces.         |
| `upAxis` (TypeScript, Java, Python) · `UpAxis` (C#, Go) · `up_axis` (Rust, C++)             | [UpAxis](/reference/sdk/models/u#UpAxis) \| `null` |          | Source up-axis.                                   |

## OkResult {#OkResult}

A generic acknowledgement.

| Name                                                       | Type      | Required | Description               |
| ---------------------------------------------------------- | --------- | -------- | ------------------------- |
| `ok` (TypeScript, Java, Python, Rust, C++) · `Ok` (C#, Go) | `boolean` | yes      | Always `true` on success. |

## OptimizeOptions {#OptimizeOptions}

The knobs controlling an optimization pass (all default to `false`/none).

| Name                                                                                                                             | Type                | Required | Description                                                                                                          |
| -------------------------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------------------------------------------------------------- |
| `deduplicate` (TypeScript, Java, Python, Rust, C++) · `Deduplicate` (C#, Go)                                                     | `boolean` \| `null` |          | Remove commands identical to an earlier command of the same type.                                                    |
| `deduplicateSprites` (TypeScript, Java, Python) · `DeduplicateSprites` (C#, Go) · `deduplicate_sprites` (Rust, C++)              | `boolean` \| `null` |          | Remove sprites identical to an earlier sprite on the same layer.                                                     |
| `flattenLoops` (TypeScript, Java, Python) · `FlattenLoops` (C#, Go) · `flatten_loops` (Rust, C++)                                | `boolean` \| `null` |          | Expand loop groups into repeated top-level commands.                                                                 |
| `flattenTriggers` (TypeScript, Java, Python) · `FlattenTriggers` (C#, Go) · `flatten_triggers` (Rust, C++)                       | `boolean` \| `null` |          | Expand trigger groups into top-level commands.                                                                       |
| `mergeAdjacent` (TypeScript, Java, Python) · `MergeAdjacent` (C#, Go) · `merge_adjacent` (Rust, C++)                             | `boolean` \| `null` |          | Merge a command with the next when they are continuous.                                                              |
| `removeInvisibleSprites` (TypeScript, Java, Python) · `RemoveInvisibleSprites` (C#, Go) · `remove_invisible_sprites` (Rust, C++) | `boolean` \| `null` |          | Remove sprites that are never drawn (always transparent, zero-scaled or additive black; see `osb.sprite.invisible`). |
| `removeRedundant` (TypeScript, Java, Python) · `RemoveRedundant` (C#, Go) · `remove_redundant` (Rust, C++)                       | `boolean` \| `null` |          | Remove zero-duration commands whose value does not change.                                                           |
| `sortSprites` (TypeScript, Java, Python) · `SortSprites` (C#, Go) · `sort_sprites` (Rust, C++)                                   | `boolean` \| `null` |          | Stable-sort each layer's sprites by their earliest command time.                                                     |
| `splitThreshold` (TypeScript, Java, Python) · `SplitThreshold` (C#, Go) · `split_threshold` (Rust, C++)                          | `number` \| `null`  |          | Split commands longer than this many milliseconds (into linear pieces).                                              |

## OptimizeOsuRequest {#OptimizeOsuRequest}

An `.osu` optimization request.

| Name                                                           | Type     | Required | Description              |
| -------------------------------------------------------------- | -------- | -------- | ------------------------ |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go) | `string` | yes      | The `.osu` beatmap text. |

## OptimizeOsuResult {#OptimizeOsuResult}

The optimized `.osu` text plus the stats.

| Name                                                             | Type                                                         | Required | Description                |
| ---------------------------------------------------------------- | ------------------------------------------------------------ | -------- | -------------------------- |
| `stats` (TypeScript, Java, Python, Rust, C++) · `Stats` (C#, Go) | [OptimizeOsuStats](/reference/sdk/models/o#OptimizeOsuStats) | yes      | The effect of the pass.    |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)   | `string`                                                     | yes      | The optimized `.osu` text. |

## OptimizeOsuStats {#OptimizeOsuStats}

The effect of an `.osu` optimization pass.

| Name                                                                                                                    | Type      | Required | Description                      |
| ----------------------------------------------------------------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `timingPointsAfter` (TypeScript, Java, Python) · `TimingPointsAfter` (C#, Go) · `timing_points_after` (Rust, C++)       | `integer` | yes      | Timing points after optimizing.  |
| `timingPointsBefore` (TypeScript, Java, Python) · `TimingPointsBefore` (C#, Go) · `timing_points_before` (Rust, C++)    | `integer` | yes      | Timing points before optimizing. |
| `timingPointsRemoved` (TypeScript, Java, Python) · `TimingPointsRemoved` (C#, Go) · `timing_points_removed` (Rust, C++) | `integer` | yes      | Duplicate timing points removed. |

## OptimizeReduceCommandsRequest {#OptimizeReduceCommandsRequest}

`Optimize.reduceCommands`: resample and simplify an existing storyboard's
commands with the generate sampling (per kind; loops and triggers kept).

| Name                                                                                        | Type                                                                 | Required | Description                                                                   |
| ------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------- |
| `easingBake` (TypeScript, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++) | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`           |          | Converts selected easings into sampled linear commands (disabled by default). |
| `sampling` (TypeScript, Java, Python, Rust, C++) · `Sampling` (C#, Go)                      | [CommandSampling](/reference/sdk/models/c#CommandSampling) \| `null` |          | The per-kind sampling (the generate defaults when absent).                    |
| `storyboard` (TypeScript, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                  | [Storyboard](/reference/sdk/models/s#Storyboard)                     | yes      | The storyboard model.                                                         |
| `timeStep` (TypeScript, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)       | `number` \| `null`                                                   |          | The sample step in milliseconds when the sampling sets none (default `16`).   |

## OptimizeReduceCommandsResult {#OptimizeReduceCommandsResult}

The reduced storyboard plus what changed.

| Name                                                                                                       | Type                                             | Required | Description                             |
| ---------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | --------------------------------------- |
| `channelsReduced` (TypeScript, Java, Python) · `ChannelsReduced` (C#, Go) · `channels_reduced` (Rust, C++) | `integer`                                        | yes      | Sprite command kinds that were reduced. |
| `commandsAfter` (TypeScript, Java, Python) · `CommandsAfter` (C#, Go) · `commands_after` (Rust, C++)       | `integer`                                        | yes      | Commands after.                         |
| `commandsBefore` (TypeScript, Java, Python) · `CommandsBefore` (C#, Go) · `commands_before` (Rust, C++)    | `integer`                                        | yes      | Commands before.                        |
| `storyboard` (TypeScript, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                                 | [Storyboard](/reference/sdk/models/s#Storyboard) | yes      | The storyboard with reduced commands.   |

## OptimizeReduceKeyframesRequest {#OptimizeReduceKeyframesRequest}

`Optimize.reduceKeyframes`: simplify a keyframe list on its own.

| Name                                                                                        | Type                                                                   | Required | Description                                                                    |
| ------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `easingBake` (TypeScript, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++) | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`             |          | Converts selected easings into sampled linear keyframes (disabled by default). |
| `keyframes` (TypeScript, Java, Python, Rust, C++) · `Keyframes` (C#, Go)                    | [ChannelKeyframe](/reference/sdk/models/c#ChannelKeyframe)[]           | yes      | The keyframes (any number of value components).                                |
| `sampling` (TypeScript, Java, Python, Rust, C++) · `Sampling` (C#, Go)                      | [KeyframeSampling](/reference/sdk/models/k#KeyframeSampling) \| `null` |          | How they are reduced.                                                          |

## OptimizeRequest {#OptimizeRequest}

An `.osb` optimization request.

| Name                                                                                                    | Type                                                               | Required | Description                                                    |
| ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------------- |
| `exportSettings` (TypeScript, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings for the optimized `.osb` text. |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go)                                    | [OptimizeOptions](/reference/sdk/models/o#OptimizeOptions)         | yes      | The optimization options.                                      |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)                                          | `string`                                                           | yes      | The `.osb` storyboard text.                                    |

## OptimizeResult {#OptimizeResult}

The optimized `.osb` text plus the stats.

| Name                                                             | Type                                                   | Required | Description                           |
| ---------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------- |
| `osb` (TypeScript, Java, Python, Rust, C++) · `Osb` (C#, Go)     | `string`                                               | yes      | The optimized `.osb` storyboard text. |
| `stats` (TypeScript, Java, Python, Rust, C++) · `Stats` (C#, Go) | [OptimizeStats](/reference/sdk/models/o#OptimizeStats) | yes      | The effect of the pass.               |

## OptimizeSmoothKeyframesRequest {#OptimizeSmoothKeyframesRequest}

`Optimize.smoothKeyframes`: remove jitter from a keyframe list without
reducing it.

| Name                                                                                        | Type                                                                 | Required | Description                                                                    |
| ------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `easingBake` (TypeScript, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++) | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`           |          | Converts selected easings into sampled linear keyframes (disabled by default). |
| `keyframes` (TypeScript, Java, Python, Rust, C++) · `Keyframes` (C#, Go)                    | [ChannelKeyframe](/reference/sdk/models/c#ChannelKeyframe)[]         | yes      | The keyframes (any number of value components).                                |
| `smoothing` (TypeScript, Java, Python, Rust, C++) · `Smoothing` (C#, Go)                    | [MotionSmoothing](/reference/sdk/models/m#MotionSmoothing) \| `null` |          | The One Euro filter settings (defaults when absent).                           |

## OptimizeStats {#OptimizeStats}

The effect of an optimization pass.

| Name                                                                                                                   | Type      | Required | Description                                       |
| ---------------------------------------------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------------- |
| `commandsAfter` (TypeScript, Java, Python) · `CommandsAfter` (C#, Go) · `commands_after` (Rust, C++)                   | `integer` | yes      | The command count after optimizing.               |
| `commandsBefore` (TypeScript, Java, Python) · `CommandsBefore` (C#, Go) · `commands_before` (Rust, C++)                | `integer` | yes      | The command count before optimizing.              |
| `deduplicated` (TypeScript, Java, Python, Rust, C++) · `Deduplicated` (C#, Go)                                         | `integer` | yes      | Commands removed as duplicates.                   |
| `loopsFlattened` (TypeScript, Java, Python) · `LoopsFlattened` (C#, Go) · `loops_flattened` (Rust, C++)                | `integer` | yes      | Loop groups flattened into top-level commands.    |
| `merged` (TypeScript, Java, Python, Rust, C++) · `Merged` (C#, Go)                                                     | `integer` | yes      | Commands merged into a neighbour.                 |
| `removed` (TypeScript, Java, Python, Rust, C++) · `Removed` (C#, Go)                                                   | `integer` | yes      | Commands removed as redundant.                    |
| `split` (TypeScript, Java, Python, Rust, C++) · `Split` (C#, Go)                                                       | `integer` | yes      | Extra commands introduced by splitting.           |
| `spritesDeduplicated` (TypeScript, Java, Python) · `SpritesDeduplicated` (C#, Go) · `sprites_deduplicated` (Rust, C++) | `integer` | yes      | Sprites removed as duplicates.                    |
| `spritesInvisible` (TypeScript, Java, Python) · `SpritesInvisible` (C#, Go) · `sprites_invisible` (Rust, C++)          | `integer` | yes      | Sprites removed because they are never drawn.     |
| `spritesSorted` (TypeScript, Java, Python) · `SpritesSorted` (C#, Go) · `sprites_sorted` (Rust, C++)                   | `integer` | yes      | Sprites reordered by their earliest command time. |
| `triggersFlattened` (TypeScript, Java, Python) · `TriggersFlattened` (C#, Go) · `triggers_flattened` (Rust, C++)       | `integer` | yes      | Trigger groups flattened into top-level commands. |

## OptimizeStoryboardRequest {#OptimizeStoryboardRequest}

A live-model optimization/export request.

| Name                                                                                                    | Type                                                               | Required | Description                                                    |
| ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------------- |
| `exportSettings` (TypeScript, Java, Python) · `ExportSettings` (C#, Go) · `export_settings` (Rust, C++) | [ExportSettings](/reference/sdk/models/e#ExportSettings) \| `null` |          | Optional writer/export settings for the optimized `.osb` text. |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go)                                    | [OptimizeOptions](/reference/sdk/models/o#OptimizeOptions)         | yes      | The optimization options.                                      |
| `storyboard` (TypeScript, Java, Python, Rust, C++) · `Storyboard` (C#, Go)                              | [Storyboard](/reference/sdk/models/s#Storyboard)                   | yes      | The storyboard model (`Generator.storyboard` shape).           |

## OptionalBeatmapResult {#OptionalBeatmapResult}

An optional beatmap result.

| Name                                                                 | Type                                                 | Required | Description                    |
| -------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------ |
| `beatmap` (TypeScript, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null` |          | The beatmap, if one is active. |

## OptionalControlPointResult {#OptionalControlPointResult}

An optional control point result.

| Name                                                                                              | Type                                                           | Required | Description                          |
| ------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ------------------------------------ |
| `controlPoint` (TypeScript, Java, Python) · `ControlPoint` (C#, Go) · `control_point` (Rust, C++) | [ControlPoint](/reference/sdk/models/c#ControlPoint) \| `null` |          | The control point, if one is active. |

## OptionalObject2dResult {#OptionalObject2dResult}

An optional 2D object result.

| Name                                                               | Type                                                   | Required | Description                        |
| ------------------------------------------------------------------ | ------------------------------------------------------ | -------- | ---------------------------------- |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The matched parent object, if any. |

## OptionalObject3dResult {#OptionalObject3dResult}

An optional 3D object result.

| Name                                                               | Type                                                   | Required | Description                        |
| ------------------------------------------------------------------ | ------------------------------------------------------ | -------- | ---------------------------------- |
| `object` (TypeScript, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The matched parent object, if any. |

## OptionalPointResult {#OptionalPointResult}

An optional point result.

| Name                                                             | Type                                                 | Required | Description                              |
| ---------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------------------------- |
| `point` (TypeScript, Java, Python, Rust, C++) · `Point` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The point, or `null` when there is none. |

## OptionalStringResult {#OptionalStringResult}

An optional string result.

| Name                                                             | Type               | Required | Description                |
| ---------------------------------------------------------------- | ------------------ | -------- | -------------------------- |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go) | `string` \| `null` |          | The optional string value. |

## OptionalTimeRangeResult {#OptionalTimeRangeResult}

An optional occupied time range.

| Name                                                             | Type                                                                 | Required | Description                                  |
| ---------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | -------------------------------------------- |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go) | [TimeRangeResult](/reference/sdk/models/t#TimeRangeResult) \| `null` |          | The occupied time range, or null when empty. |

## OptionalWorldResult {#OptionalWorldResult}

An optional world result (the generator runtime has zero or one world).

| Name                                                             | Type                                             | Required | Description                                |
| ---------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------------------------ |
| `world` (TypeScript, Java, Python, Rust, C++) · `World` (C#, Go) | [World](/reference/sdk/models/w#World) \| `null` |          | The generator's world, if one was created. |

## OrientationResolveRequest {#OrientationResolveRequest}

Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.

| Name                                                                         | Type                                                           | Required | Description                   |
| ---------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ----------------------------- |
| `context` (TypeScript, Java, Python, Rust, C++) · `Context` (C#, Go)         | [ProjectionContext](/reference/sdk/models/p#ProjectionContext) | yes      | The projected sprite context. |
| `orientation` (TypeScript, Java, Python, Rust, C++) · `Orientation` (C#, Go) | [SpriteOrientation](/reference/sdk/models/s#SpriteOrientation) | yes      | The orientation algorithm.    |

## OriginGetOriginVectorRequest {#OriginGetOriginVectorRequest}

Return an anchor origin's offset vector for an image size.

| Name                                                               | Type                                           | Required | Description        |
| ------------------------------------------------------------------ | ---------------------------------------------- | -------- | ------------------ |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The image height.  |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The anchor origin. |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The image width.   |

## OriginInScreenBoundsRequest {#OriginInScreenBoundsRequest}

Check whether a rotated sprite's bounds intersect the screen.

| Name                                                                   | Type                                       | Required | Description                 |
| ---------------------------------------------------------------------- | ------------------------------------------ | -------- | --------------------------- |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go)     | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The resolved origin offset. |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The sprite centre.          |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go) | `number`                                   | yes      | The rotation in radians.    |
| `size` (TypeScript, Java, Python, Rust, C++) · `Size` (C#, Go)         | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The sprite size.            |

## OriginResolveAnchor3dRequest {#OriginResolveAnchor3dRequest}

Resolve a 3D anchor point relative to an image size and origin.

| Name                                                               | Type                                           | Required | Description                          |
| ------------------------------------------------------------------ | ---------------------------------------------- | -------- | ------------------------------------ |
| `anchor` (TypeScript, Java, Python, Rust, C++) · `Anchor` (C#, Go) | [Vector3](/reference/sdk/models/v#Vector3)     | yes      | The anchor offset in texture pixels. |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The image height.                    |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The anchor origin.                   |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The image width.                     |

## OriginResolveAnchorRequest {#OriginResolveAnchorRequest}

Resolve a 2D anchor point relative to an image size and origin.

| Name                                                               | Type                                           | Required | Description                          |
| ------------------------------------------------------------------ | ---------------------------------------------- | -------- | ------------------------------------ |
| `anchor` (TypeScript, Java, Python, Rust, C++) · `Anchor` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2)     | yes      | The anchor offset in texture pixels. |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The image height.                    |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The anchor origin.                   |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The image width.                     |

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

| Name                                                               | Type       | Required | Description                                                 |
| ------------------------------------------------------------------ | ---------- | -------- | ----------------------------------------------------------- |
| `files` (TypeScript, Java, Python, Rust, C++) · `Files` (C#, Go)   | `string`[] | yes      | The files to pack (they are stored under their base names). |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go) | `string`   | yes      | The output `.osz` path.                                     |

## OszImportRequest {#OszImportRequest}

An `.osz` import request.

| Name                                                                                     | Type     | Required | Description                    |
| ---------------------------------------------------------------------------------------- | -------- | -------- | ------------------------------ |
| `outputDir` (TypeScript, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++) | `string` | yes      | The directory to extract into. |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                           | `string` | yes      | The `.osz` path.               |

## OszManifest {#OszManifest}

The result of importing or exporting an `.osz`.

| Name                                                                               | Type               | Required | Description                                                            |
| ---------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------------------------------------------------------- |
| `files` (TypeScript, Java, Python, Rust, C++) · `Files` (C#, Go)                   | `string`[]         | yes      | The archive entries (or exported files).                               |
| `osbText` (TypeScript, Java, Python) · `OsbText` (C#, Go) · `osb_text` (Rust, C++) | `string` \| `null` |          | The extracted/imported storyboard text, when the archive has a `.osb`. |
| `osuText` (TypeScript, Java, Python) · `OsuText` (C#, Go) · `osu_text` (Rust, C++) | `string` \| `null` |          | The extracted/imported beatmap text, when the archive has a `.osu`.    |
