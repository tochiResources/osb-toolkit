---
title: Models · N
outline: [2]
---

# Models · N

## Node2d {#Node2d}

A node in a plain 2D scene tree.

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

## Node2dAddChildrenRequest {#Node2dAddChildrenRequest}

Append several child nodes, sprites and sprite groups to a 2D group node and
return the updated node.

| Name                                                                                | Type                                                 | Required | Description                                                                 |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node2dChild](/reference/sdk/models/n#Node2dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go)         | [Node2d](/reference/sdk/models/n#Node2d)             | yes      | The node to update.                                                         |

## Node2dAddChildRequest {#Node2dAddChildRequest}

Append a child node, sprite or sprite group to a 2D group node and return
the updated node.

| Name                                                                          | Type                                               | Required | Description                                                            |
| ----------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go) | [Node2dChild](/reference/sdk/models/n#Node2dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go)   | [Node2d](/reference/sdk/models/n#Node2d)           | yes      | The node to update.                                                    |

## Node2dBoundsRequest {#Node2dBoundsRequest}

A node screen-bounds query.

| Name                                                                                                           | Type                                                 | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------- |
| `bounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bounds` (C#, Go)                                | [Box2](/reference/sdk/models/b#Box2) \| `null`       |          | A custom bounds rectangle.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                | [Object2d](/reference/sdk/models/o#Object2d)         | yes      | The 2D object to inspect.        |
| `originOffset` (TypeScript, WebAssembly, Java, Python) · `OriginOffset` (C#, Go) · `origin_offset` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | An additional origin offset.     |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                    | [Vector3](/reference/sdk/models/v#Vector3)           | yes      | The sprite size including depth. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number`                                             | yes      | The sample time in milliseconds. |

## Node2dChild {#Node2dChild}

A child accepted by the 2D scene node operations (`addChild`/`addChildren`).

A generic storyboard sprite is converted into a 2D sprite node and a
storyboard layer/group becomes a group node containing its converted
sprites.

One of [StoryboardSprite](/reference/sdk/models/s#StoryboardSprite), [StoryboardLayer](/reference/sdk/models/s#StoryboardLayer), [Node2d](/reference/sdk/models/n#Node2d).

## Node2dClearRequest {#Node2dClearRequest}

A node command-clear request.

| Name                                                                                               | Type                                                                             | Required | Description                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ----------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether overlapping commands are trimmed. |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                               |          | The range start in milliseconds.          |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The optional command kind to clear.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                    | [Object2d](/reference/sdk/models/o#Object2d) \| `null`                           |          | The 2D object to update.                  |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                               |          | The range end in milliseconds.            |

## Node2dCommandRequest {#Node2dCommandRequest}

A 2D node command request (also used by scene-embedded nodes).

| Name                                                                                                  | Type                                                                   | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)                     |          | The easing function.                        |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The command's end value payload.            |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                               |          | The command end time in milliseconds.       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) |          | The command kind.                           |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null`                 |          | The 2D object to update.                    |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null`       |          | The parameter kind for a parameter command. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The command's start value payload.          |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                               |          | The command start time in milliseconds.     |

## Node2dConfigureRequest {#Node2dConfigureRequest}

Set a 2D node's static configuration (the shared object configuration plus its origin).

A `object`.

## Node2dCreateRequest {#Node2dCreateRequest}

Create an empty 2D group node with an optional name and layer.

| Name                                                                                                        | Type                                                   | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An existing storyboard layer handle to bind the node to.                 |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | A label for debugging.                                                   |

## Node2dInfo {#Node2dInfo}

Identity and transform information for a 2D node.

A `object`.

## Node2dLoopRequest {#Node2dLoopRequest}

A node loop-group start request.

| Name                                                                                                  | Type                                                   | Required | Description                          |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------ |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `number`                                               |          | The number of iterations.            |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The loop start time in milliseconds. |

## Node2dNameRequest {#Node2dNameRequest}

A node name update request.

| Name                                                                            | Type                                                   | Required | Description              |
| ------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------ |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)     | `string`                                               |          | The new display name.    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update. |

## Node2dOrientationRequest {#Node2dOrientationRequest}

An orientation command request for a 2D node using quaternion interpolation.

| Name                                                                                                     | Type                                                   | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------ |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                          | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                             |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                | [Vector4](/reference/sdk/models/v#Vector4)             |          | The ending orientation quaternion.               |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)          | `number`                                               |          | The command end time in milliseconds.            |
| `lockedAxes` (TypeScript, WebAssembly, Java, Python) · `LockedAxes` (C#, Go) · `locked_axes` (Rust, C++) | [ChannelAxis](/reference/sdk/models/c#ChannelAxis)[]   |          | The axes locked during quaternion interpolation. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                          | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                            | [Vector4](/reference/sdk/models/v#Vector4)             |          | The starting orientation quaternion.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)    | `number`                                               |          | The command start time in milliseconds.          |

## Node2dParameterCommandRequest {#Node2dParameterCommandRequest}

A parameter command request for a 2D node.

| Name                                                                                                  | Type                                                             | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)               |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                                         |          | The ending scalar amount.               |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null`           |          | The 2D object to update.                |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null` |          | The parameter kind.                     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                                         |          | The starting scalar amount.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The command start time in milliseconds. |

## Node2dRequest {#Node2dRequest}

A node command-list request.

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object2d](/reference/sdk/models/o#Object2d) | yes      | The 2D object to inspect. |

## Node2dScalarCommandRequest {#Node2dScalarCommandRequest}

A scalar command request for a 2D node.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Node2dState {#Node2dState}

Sampled state of a 2D node.

A `object`.

## Node2dTimeRangeRequest {#Node2dTimeRangeRequest}

Return the 2D node subtree's keyframed time span.

| Name                                                                        | Type                                     | Required | Description          |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node2d](/reference/sdk/models/n#Node2d) | yes      | The node to inspect. |

## Node2dToggleCommandRequest {#Node2dToggleCommandRequest}

A toggle command request (additive, flipH, flipV) for a 2D node.

| Name                                                                                                  | Type                                                   | Required | Description                                                                           |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                                                              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The time the toggle starts in milliseconds.                                           |

## Node2dTriggerRequest {#Node2dTriggerRequest}

A node trigger-group start request.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The trigger end time in milliseconds.   |
| `group` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Group` (C#, Go)                         | `integer`                                              |          | The trigger group index.                |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string`                                               |          | The trigger name.                       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The trigger start time in milliseconds. |

## Node2dVectorCommandRequest {#Node2dVectorCommandRequest}

A vector command request for a 2D node.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector2](/reference/sdk/models/v#Vector2)             |          | The ending vector value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The 2D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector2](/reference/sdk/models/v#Vector2)             | yes      | The starting vector value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Node3d {#Node3d}

An object node in a plain 3D scene tree.

A sprite-only node (`sprite` plus optional sprite fields) remains the
compatibility shape. Set `kind` or the corresponding primitive fields to
build a group, line, triangle or mesh.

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

## Node3dAddChildrenRequest {#Node3dAddChildrenRequest}

Append several child nodes, sprites and sprite groups to a 3D group node and
return the updated node.

| Name                                                                                | Type                                                 | Required | Description                                                                 |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `children` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Children` (C#, Go) | [Node3dChild](/reference/sdk/models/n#Node3dChild)[] | yes      | The child nodes, storyboard sprites and storyboard layers/groups to append. |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go)         | [Node3d](/reference/sdk/models/n#Node3d)             | yes      | The node to update.                                                         |

## Node3dAddChildRequest {#Node3dAddChildRequest}

Append a child node, sprite or sprite group to a 3D group node and return
the updated node.

| Name                                                                          | Type                                               | Required | Description                                                            |
| ----------------------------------------------------------------------------- | -------------------------------------------------- | -------- | ---------------------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go) | [Node3dChild](/reference/sdk/models/n#Node3dChild) | yes      | The child node, storyboard sprite or storyboard layer/group to append. |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go)   | [Node3d](/reference/sdk/models/n#Node3d)           | yes      | The node to update.                                                    |

## Node3dBoundsRequest {#Node3dBoundsRequest}

A node screen-bounds query in 3D.

| Name                                                                                                           | Type                                                 | Required | Description                      |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | -------------------------------- |
| `bounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bounds` (C#, Go)                                | [Box2](/reference/sdk/models/b#Box2) \| `null`       |          | A custom bounds rectangle.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                                | [Object3d](/reference/sdk/models/o#Object3d)         | yes      | The 3D object to inspect.        |
| `originOffset` (TypeScript, WebAssembly, Java, Python) · `OriginOffset` (C#, Go) · `origin_offset` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | An additional origin offset.     |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)                                    | [Vector3](/reference/sdk/models/v#Vector3)           | yes      | The sprite size including depth. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number`                                             | yes      | The sample time in milliseconds. |

## Node3dChild {#Node3dChild}

A child accepted by the 3D scene node operations (`addChild`/`addChildren`).

A generic storyboard sprite is converted into a 3D sprite node and a
storyboard layer/group becomes a group node containing its converted
sprites.

One of [StoryboardSprite](/reference/sdk/models/s#StoryboardSprite), [StoryboardLayer](/reference/sdk/models/s#StoryboardLayer), [Node3d](/reference/sdk/models/n#Node3d).

## Node3dClearRequest {#Node3dClearRequest}

A 3D node command-clear request.

| Name                                                                                               | Type                                                                             | Required | Description                               |
| -------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------- | -------- | ----------------------------------------- |
| `cleanCut` (TypeScript, WebAssembly, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                              |          | Whether overlapping commands are trimmed. |
| `fromTime` (TypeScript, WebAssembly, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                               |          | The range start in milliseconds.          |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) \| `null` |          | The optional command kind to clear.       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                    | [Object3d](/reference/sdk/models/o#Object3d) \| `null`                           |          | The 3D object to update.                  |
| `toTime` (TypeScript, WebAssembly, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                               |          | The range end in milliseconds.            |

## Node3dCommandRequest {#Node3dCommandRequest}

A 3D node command request.

| Name                                                                                                  | Type                                                                   | Required | Description                                 |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)                     |          | The easing function.                        |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The command's end value payload.            |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                               |          | The command end time in milliseconds.       |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) |          | The command kind.                           |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null`                 |          | The 3D object to update.                    |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null`       |          | The parameter kind for a parameter command. |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`         |          | The command's start value payload.          |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                               |          | The command start time in milliseconds.     |

## Node3dConfigureRequest {#Node3dConfigureRequest}

Set a 3D node's static configuration (the shared object configuration plus origin, pivot, depth and sorting).

A `object`.

## Node3dCreateRequest {#Node3dCreateRequest}

A `Node3d.create` request: an empty group node.

| Name                                                                                                        | Type                                                   | Required | Description                                                              |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                               | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The target layer: an osu! layer assignment or a storyboard layer handle. |
| `layerHandle` (TypeScript, WebAssembly, Java, Python) · `LayerHandle` (C#, Go) · `layer_handle` (Rust, C++) | `integer` \| `null`                                    |          | An existing storyboard layer handle to bind the node to.                 |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string` \| `null`                                     |          | A label for debugging.                                                   |

## Node3dInfo {#Node3dInfo}

Identity and transform information for a 3D node.

A `object`.

## Node3dKind {#Node3dKind}

The kind of object in a plain 3D scene tree.

One of `"group"`, `"sprite"`, `"line"`, `"lineEx"`, `"triangle"`, `"mesh"`.

## Node3dLoopRequest {#Node3dLoopRequest}

A 3D node loop-group start request.

| Name                                                                                                  | Type                                                   | Required | Description                          |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------ |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                         | `number`                                               |          | The number of iterations.            |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The loop start time in milliseconds. |

## Node3dNameRequest {#Node3dNameRequest}

A 3D node name update request.

| Name                                                                            | Type                                                   | Required | Description              |
| ------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------ |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)     | `string`                                               |          | The new display name.    |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update. |

## Node3dOrientationRequest {#Node3dOrientationRequest}

An orientation command request for a 3D node using quaternion interpolation.

| Name                                                                                                     | Type                                                   | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------ |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                          | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                             |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                | [Vector4](/reference/sdk/models/v#Vector4)             |          | The ending orientation quaternion.               |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)          | `number`                                               |          | The command end time in milliseconds.            |
| `lockedAxes` (TypeScript, WebAssembly, Java, Python) · `LockedAxes` (C#, Go) · `locked_axes` (Rust, C++) | [ChannelAxis](/reference/sdk/models/c#ChannelAxis)[]   |          | The axes locked during quaternion interpolation. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                          | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                            | [Vector4](/reference/sdk/models/v#Vector4)             |          | The starting orientation quaternion.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)    | `number`                                               |          | The command start time in milliseconds.          |

## Node3dParameterCommandRequest {#Node3dParameterCommandRequest}

A parameter command request for a 3D node.

| Name                                                                                                  | Type                                                             | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)               |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                                         |          | The ending scalar amount.               |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null`           |          | The 3D object to update.                |
| `parameter` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null` |          | The parameter kind.                     |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                                         |          | The starting scalar amount.             |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The command start time in milliseconds. |

## Node3dRequest {#Node3dRequest}

A 3D node request.

| Name                                                                            | Type                                         | Required | Description               |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------- |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) | yes      | The 3D object to inspect. |

## Node3dScalarCommandRequest {#Node3dScalarCommandRequest}

A scalar command request for a 3D node.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | `number`                                               |          | The ending scalar value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | `number`                                               | yes      | The starting scalar value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## Node3dState {#Node3dState}

Sampled state of a 3D node.

A `object`.

## Node3dTimeRangeRequest {#Node3dTimeRangeRequest}

Return the 3D node subtree's keyframed time span.

| Name                                                                        | Type                                     | Required | Description          |
| --------------------------------------------------------------------------- | ---------------------------------------- | -------- | -------------------- |
| `node` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Node` (C#, Go) | [Node3d](/reference/sdk/models/n#Node3d) | yes      | The node to inspect. |

## Node3dToggleCommandRequest {#Node3dToggleCommandRequest}

A toggle command request (additive, flipH, flipV) for a 3D node.

| Name                                                                                                  | Type                                                   | Required | Description                                                                           |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle. |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                                                              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The time the toggle starts in milliseconds.                                           |

## Node3dTriggerRequest {#Node3dTriggerRequest}

A 3D node trigger-group start request.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The trigger end time in milliseconds.   |
| `group` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Group` (C#, Go)                         | `integer`                                              |          | The trigger group index.                |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string`                                               |          | The trigger name.                       |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               |          | The trigger start time in milliseconds. |

## Node3dVectorCommandRequest {#Node3dVectorCommandRequest}

A vector command request for a 3D node.

| Name                                                                                                  | Type                                                   | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `easing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)     |          | The easing function.                    |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [Vector3](/reference/sdk/models/v#Vector3)             |          | The ending vector value.                |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                               |          | The command end time in milliseconds.   |
| `object` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Object` (C#, Go)                       | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The 3D object to update.                |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [Vector3](/reference/sdk/models/v#Vector3)             | yes      | The starting vector value.              |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                               | yes      | The command start time in milliseconds. |

## NumberListResult {#NumberListResult}

A list of scalar numbers.

| Name                                                                          | Type       | Required | Description         |
| ----------------------------------------------------------------------------- | ---------- | -------- | ------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `number`[] | yes      | The numeric values. |
