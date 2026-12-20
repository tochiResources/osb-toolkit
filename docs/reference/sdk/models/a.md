---
title: Models · A
outline: [2]
---

# Models · A

## ActiveItemResult {#ActiveItemResult}

The active item and selection metadata for cameras, scenes or timelines.

| Name                                                                                                    | Type                                                             | Required | Description                                                 |
| ------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ----------------------------------------------------------- |
| `activeCommands` (TypeScript, Java, Python) · `ActiveCommands` (C#, Go) · `active_commands` (Rust, C++) | `boolean`                                                        | yes      | Whether the selected item has active commands at `time`.    |
| `dimension` (TypeScript, Java, Python, Rust, C++) · `Dimension` (C#, Go)                                | [DimensionKind](/reference/sdk/models/d#DimensionKind) \| `null` |          | The selected item's dimension (`2d`/`3d`), when applicable. |
| `found` (TypeScript, Java, Python, Rust, C++) · `Found` (C#, Go)                                        | `boolean`                                                        | yes      | Whether an active item was found.                           |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)                                        | `integer` \| `null`                                              |          | The selected item's explicit or list-position index.        |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)                                          | `string`                                                         | yes      | The item kind (`camera`, `scene` or `timeline`).            |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                          | `string` \| `null`                                               |          | The selected item's name, when labelled.                    |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go)                                  | `integer` \| `null`                                              |          | The selected item's list position.                          |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)                                          | `number` \| `null`                                               |          | The queried time in milliseconds, when supplied.            |

## ActiveSpan {#ActiveSpan}

One in/out point pair in milliseconds; `None` leaves that side open.

| Name                                                                                  | Type               | Required | Description                                                |
| ------------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------------------------------------------- |
| `inPoint` (TypeScript, Java, Python) · `InPoint` (C#, Go) · `in_point` (Rust, C++)    | `number` \| `null` |          | The in point; `None` starts at the object's first command. |
| `outPoint` (TypeScript, Java, Python) · `OutPoint` (C#, Go) · `out_point` (Rust, C++) | `number` \| `null` |          | The out point; `None` ends at the object's last command.   |

## AdapterCapability {#AdapterCapability}

One format an adapter reads or writes.

| Name                                                                         | Type                                                         | Required | Description                                                      |
| ---------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------- |
| `description` (TypeScript, Java, Python, Rust, C++) · `Description` (C#, Go) | `string`                                                     |          | What the capability does.                                        |
| `direction` (TypeScript, Java, Python, Rust, C++) · `Direction` (C#, Go)     | [AdapterDirection](/reference/sdk/models/a#AdapterDirection) | yes      | Whether it reads or writes the format.                           |
| `format` (TypeScript, Java, Python, Rust, C++) · `Format` (C#, Go)           | `string`                                                     | yes      | The format: a file extension (`.osb`) or a source name (`live`). |
| `operation` (TypeScript, Java, Python, Rust, C++) · `Operation` (C#, Go)     | `string`                                                     | yes      | The bridge operation that does it (`Parsing.parseStoryboard`).   |

## AdapterDescriptor {#AdapterDescriptor}

An adapter descriptor.

| Name                                                                                              | Type                                                             | Required | Description                                                                                   |
| ------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------- |
| `capabilities` (TypeScript, Java, Python, Rust, C++) · `Capabilities` (C#, Go)                    | [AdapterCapability](/reference/sdk/models/a#AdapterCapability)[] |          | The formats it reads and writes.                                                              |
| `description` (TypeScript, Java, Python, Rust, C++) · `Description` (C#, Go)                      | `string`                                                         |          | What the adapter connects.                                                                    |
| `extensionKey` (TypeScript, Java, Python) · `ExtensionKey` (C#, Go) · `extension_key` (Rust, C++) | `string` \| `null`                                               |          | The project-manifest `extensions` key the adapter keeps its data under (its id when omitted). |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                        | `string`                                                         | yes      | The unique id (`osb`, `ae`, ...).                                                             |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                    | `string`                                                         | yes      | The display name.                                                                             |
| `official` (TypeScript, Java, Python, Rust, C++) · `Official` (C#, Go)                            | `boolean`                                                        |          | Whether the adapter ships with osb-toolkit (set by the registry).                             |
| `version` (TypeScript, Java, Python, Rust, C++) · `Version` (C#, Go)                              | `string`                                                         | yes      | The adapter version.                                                                          |

## AdapterDirection {#AdapterDirection}

Whether a capability reads or writes its format.

One of `"import"`, `"export"`.

## AdapterIdRequest {#AdapterIdRequest}

`Adapter.get` / `Adapter.unregister`.

| Name                                                       | Type     | Required | Description     |
| ---------------------------------------------------------- | -------- | -------- | --------------- |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go) | `string` | yes      | The adapter id. |

## AdapterList {#AdapterList}

The registered adapters.

| Name                                                                   | Type                                                             | Required | Description                                                      |
| ---------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------------------------------------------- |
| `adapters` (TypeScript, Java, Python, Rust, C++) · `Adapters` (C#, Go) | [AdapterDescriptor](/reference/sdk/models/a#AdapterDescriptor)[] | yes      | The adapters: the official ones first, then the registered ones. |

## AdapterRegisterRequest {#AdapterRegisterRequest}

`Adapter.register`.

| Name                                                                 | Type                                                           | Required | Description              |
| -------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ------------------------ |
| `adapter` (TypeScript, Java, Python, Rust, C++) · `Adapter` (C#, Go) | [AdapterDescriptor](/reference/sdk/models/a#AdapterDescriptor) | yes      | The adapter to register. |

## AeBrewComposition {#AeBrewComposition}

A composition the AeBrew entry selects through AeBrew's composition data API.

| Name                                                           | Type      | Required | Description           |
| -------------------------------------------------------------- | --------- | -------- | --------------------- |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)     | `integer` | yes      | The composition id.   |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go) | `string`  | yes      | The composition name. |

## AeBrewScriptOptions {#AeBrewScriptOptions}

Options for [`aebrew`].

| Name                                                                                                          | Type                                                             | Required | Description                                                              |
| ------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------------------------------------------------------------ |
| `className` (TypeScript, Java, Python) · `ClassName` (C#, Go) · `class_name` (Rust, C++)                      | `string` \| `null`                                               |          | The entry class name (`OsbScript`).                                      |
| `compositions` (TypeScript, Java, Python, Rust, C++) · `Compositions` (C#, Go)                                | [AeBrewComposition](/reference/sdk/models/a#AeBrewComposition)[] |          | The compositions to select.                                              |
| `includeSelection` (TypeScript, Java, Python) · `IncludeSelection` (C#, Go) · `include_selection` (Rust, C++) | `boolean`                                                        |          | Emit a composition-selection region using AeBrew's composition data API. |
| `includeSource` (TypeScript, Java, Python) · `IncludeSource` (C#, Go) · `include_source` (Rust, C++)          | `boolean` \| `null`                                              |          | Emit the editable source files into `scriptslibrary/` (default `true`).  |
| `namespace` (TypeScript, Java, Python, Rust, C++) · `Namespace` (C#, Go)                                      | `string` \| `null`                                               |          | The entry namespace (`AeBrewScripts`).                                   |
| `sourceClassName` (TypeScript, Java, Python) · `SourceClassName` (C#, Go) · `source_class_name` (Rust, C++)   | `string` \| `null`                                               |          | The source class name (`OsbScriptSource`).                               |
| `sourceNamespace` (TypeScript, Java, Python) · `SourceNamespace` (C#, Go) · `source_namespace` (Rust, C++)    | `string` \| `null`                                               |          | The source namespace (`OsbScripts.Generated`).                           |

## AeChannel {#AeChannel}

An animatable layer property axis (`position`/`x`, `opacity`, `fillColor`, ...).

| Name                                                                     | Type                                               | Required | Description                                                                                                                           |
| ------------------------------------------------------------------------ | -------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `axis` (TypeScript, Java, Python, Rust, C++) · `Axis` (C#, Go)           | `string`                                           |          | The axis (`""`, `x`, `y` or `z`).                                                                                                     |
| `keyframes` (TypeScript, Java, Python, Rust, C++) · `Keyframes` (C#, Go) | [AeKeyframe](/reference/sdk/models/a#AeKeyframe)[] | yes      | The keyframes in time order; a static property has a single keyframe.                                                                 |
| `property` (TypeScript, Java, Python, Rust, C++) · `Property` (C#, Go)   | `string`                                           | yes      | The property (`anchorPoint`, `position`, `scale`, `rotation`, `opacity`, `fillColor`, `strokeColor`, or an After Effects match name). |

## AeCompositionRow {#AeCompositionRow}

A `compositions` row of a live After Effects extraction.

| Name                                                                         | Type      | Required | Description                                      |
| ---------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------------ |
| `comp_id` (TypeScript, Java, Python, Rust, C++) · `Comp_id` (C#, Go)         | `integer` |          | The After Effects item id.                       |
| `duration_ms` (TypeScript, Java, Python, Rust, C++) · `Duration_ms` (C#, Go) | `number`  |          | The duration in milliseconds.                    |
| `frame_rate` (TypeScript, Java, Python, Rust, C++) · `Frame_rate` (C#, Go)   | `number`  |          | The frame rate.                                  |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)           | `integer` |          | The height in pixels.                            |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                   | `integer` |          | The row id (referenced by `AeLayerRow.comp_id`). |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)               | `string`  |          | The composition name.                            |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)             | `integer` |          | The width in pixels.                             |

## AeItem {#AeItem}

A project item: a folder, composition or footage.

| Name                                                                                     | Type                                             | Required | Description                                              |
| ---------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | -------------------------------------------------------- |
| `duration` (TypeScript, Java, Python, Rust, C++) · `Duration` (C#, Go)                   | `number`                                         |          | The duration in milliseconds (compositions and footage). |
| `frameRate` (TypeScript, Java, Python) · `FrameRate` (C#, Go) · `frame_rate` (Rust, C++) | `number`                                         |          | The frame rate (compositions and footage).               |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                       | `integer`                                        |          | The height in pixels (compositions and footage).         |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                               | `integer`                                        | yes      | The project-wide item id.                                |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [AeItemKind](/reference/sdk/models/a#AeItemKind) | yes      | The item kind.                                           |
| `layers` (TypeScript, Java, Python, Rust, C++) · `Layers` (C#, Go)                       | [AeLayer](/reference/sdk/models/a#AeLayer)[]     |          | The composition's layers, top to bottom.                 |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                           | `string`                                         | yes      | The item name.                                           |
| `parentId` (TypeScript, Java, Python) · `ParentId` (C#, Go) · `parent_id` (Rust, C++)    | `integer` \| `null`                              |          | The containing folder's id.                              |
| `solid` (TypeScript, Java, Python, Rust, C++) · `Solid` (C#, Go)                         | `boolean`                                        |          | Whether the footage is a solid.                          |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                         | `integer`                                        |          | The width in pixels (compositions and footage).          |

## AeItemKind {#AeItemKind}

The kind of a project item.

One of `"folder"`, `"composition"`, `"footage"`.

## AeKeyframe {#AeKeyframe}

One keyframe of an [`AeChannel`], in storyboard units.

| Name                                                               | Type                                                                     | Required | Description                                                                        |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------ | -------- | ---------------------------------------------------------------------------------- |
| `bezier` (TypeScript, Java, Python, Rust, C++) · `Bezier` (C#, Go) | [CubicBezierEasing](/reference/sdk/models/c#CubicBezierEasing) \| `null` |          | The exact After Effects temporal ease of that segment, when known.                 |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing)                           |          | The named easing of the segment that starts at this keyframe.                      |
| `hold` (TypeScript, Java, Python, Rust, C++) · `Hold` (C#, Go)     | `boolean`                                                                |          | Whether the segment holds its value (no interpolation).                            |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)     | `string` \| `null`                                                       |          | The text value (`#rrggbb` for colors), when the channel is not numeric.            |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                                                 | yes      | The composition time in milliseconds.                                              |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go)   | `number`                                                                 |          | The keyframe value in storyboard units (pixels, scale factor, radians or opacity). |

## AeKeyframeRow {#AeKeyframeRow}

A `keyframes` row of a live After Effects extraction.

| Name                                                                           | Type                                           | Required | Description                                                                    |
| ------------------------------------------------------------------------------ | ---------------------------------------------- | -------- | ------------------------------------------------------------------------------ |
| `ae_easing_x1` (TypeScript, Java, Python, Rust, C++) · `Ae_easing_x1` (C#, Go) | `number` \| `null`                             |          | The After Effects cubic-bezier ease, first control point x.                    |
| `ae_easing_x2` (TypeScript, Java, Python, Rust, C++) · `Ae_easing_x2` (C#, Go) | `number` \| `null`                             |          | Second control point x.                                                        |
| `ae_easing_y1` (TypeScript, Java, Python, Rust, C++) · `Ae_easing_y1` (C#, Go) | `number` \| `null`                             |          | First control point y.                                                         |
| `ae_easing_y2` (TypeScript, Java, Python, Rust, C++) · `Ae_easing_y2` (C#, Go) | `number` \| `null`                             |          | Second control point y.                                                        |
| `axis` (TypeScript, Java, Python, Rust, C++) · `Axis` (C#, Go)                 | `string`                                       |          | The axis (`""`, `x`, `y`, `z`).                                                |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go)             | [OsbEasing](/reference/sdk/models/o#OsbEasing) |          | The named easing.                                                              |
| `hold` (TypeScript, Java, Python, Rust, C++) · `Hold` (C#, Go)                 | `boolean`                                      |          | Whether the segment holds.                                                     |
| `key_index` (TypeScript, Java, Python, Rust, C++) · `Key_index` (C#, Go)       | `integer`                                      |          | The keyframe's index in its channel.                                           |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)         | `integer`                                      |          | The layer row id.                                                              |
| `property` (TypeScript, Java, Python, Rust, C++) · `Property` (C#, Go)         | `string`                                       |          | The property name.                                                             |
| `time_ms` (TypeScript, Java, Python, Rust, C++) · `Time_ms` (C#, Go)           | `number`                                       |          | The time in milliseconds.                                                      |
| `value_num` (TypeScript, Java, Python, Rust, C++) · `Value_num` (C#, Go)       | `number` \| `null`                             |          | The keyframe value as AE stores it (`null` when the key has no numeric value). |
| `value_text` (TypeScript, Java, Python, Rust, C++) · `Value_text` (C#, Go)     | `string` \| `null`                             |          | The text value (`#rrggbb` colors).                                             |

## AeLayer {#AeLayer}

A composition layer.

| Name                                                                                              | Type                                                   | Required | Description                                                                |
| ------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | -------------------------------------------------------------------------- |
| `additive` (TypeScript, Java, Python, Rust, C++) · `Additive` (C#, Go)                            | `boolean`                                              |          | Whether the layer blends additively.                                       |
| `audioEnabled` (TypeScript, Java, Python) · `AudioEnabled` (C#, Go) · `audio_enabled` (Rust, C++) | `boolean`                                              |          | Whether the layer's audio is enabled.                                      |
| `autoGen` (TypeScript, Java, Python) · `AutoGen` (C#, Go) · `auto_gen` (Rust, C++)                | `boolean`                                              |          | Whether the layer's frames are auto-generated (written as an `Animation`). |
| `blendingMode` (TypeScript, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++) | `integer`                                              |          | The raw After Effects blending-mode code (static projects only).           |
| `channels` (TypeScript, Java, Python, Rust, C++) · `Channels` (C#, Go)                            | [AeChannel](/reference/sdk/models/a#AeChannel)[]       |          | The animatable property axes.                                              |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                | `number`                                               | yes      | The composition out point in milliseconds.                                 |
| `frameRate` (TypeScript, Java, Python) · `FrameRate` (C#, Go) · `frame_rate` (Rust, C++)          | `number` \| `null`                                     |          | The source frame rate, for sequences.                                      |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                        | `integer`                                              | yes      | The layer id (unique within the project).                                  |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)                                  | `integer`                                              | yes      | The 1-based layer index in its composition.                                |
| `layerType` (TypeScript, Java, Python) · `LayerType` (C#, Go) · `layer_type` (Rust, C++)          | [AeLayerType](/reference/sdk/models/a#AeLayerType)     | yes      | The layer type.                                                            |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                    | `string`                                               | yes      | The layer name.                                                            |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go)                                | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)         |          | The sprite origin.                                                         |
| `osbLayer` (TypeScript, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)             | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The storyboard layer assigned to this layer, when one was assigned.        |
| `parentId` (TypeScript, Java, Python) · `ParentId` (C#, Go) · `parent_id` (Rust, C++)             | `integer` \| `null`                                    |          | The parent layer id.                                                       |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                    | `string` \| `null`                                     |          | The source asset path (relative to the project), when known.               |
| `sourceId` (TypeScript, Java, Python) · `SourceId` (C#, Go) · `source_id` (Rust, C++)             | `integer` \| `null`                                    |          | The source item id, when the layer draws one.                              |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)          | `number`                                               | yes      | The composition in point in milliseconds.                                  |
| `threeD` (TypeScript, Java, Python) · `ThreeD` (C#, Go) · `three_d` (Rust, C++)                   | `boolean`                                              |          | Whether the layer is a 3D layer.                                           |
| `visible` (TypeScript, Java, Python, Rust, C++) · `Visible` (C#, Go)                              | `boolean`                                              |          | Whether the layer is visible (video enabled).                              |

## AeLayerRow {#AeLayerRow}

A `layers` row of a live After Effects extraction.

| Name                                                                                 | Type                                                   | Required | Description                                          |
| ------------------------------------------------------------------------------------ | ------------------------------------------------------ | -------- | ---------------------------------------------------- |
| `additive` (TypeScript, Java, Python, Rust, C++) · `Additive` (C#, Go)               | `boolean`                                              |          | Whether the layer blends additively.                 |
| `audio_enabled` (TypeScript, Java, Python, Rust, C++) · `Audio_enabled` (C#, Go)     | `boolean`                                              |          | Whether the layer's audio is enabled.                |
| `auto_gen` (TypeScript, Java, Python, Rust, C++) · `Auto_gen` (C#, Go)               | `boolean`                                              |          | Whether the frames are auto-generated.               |
| `comp_id` (TypeScript, Java, Python, Rust, C++) · `Comp_id` (C#, Go)                 | `integer`                                              |          | The composition row id.                              |
| `end_ms` (TypeScript, Java, Python, Rust, C++) · `End_ms` (C#, Go)                   | `number`                                               |          | The out point in milliseconds.                       |
| `frame_rate` (TypeScript, Java, Python, Rust, C++) · `Frame_rate` (C#, Go)           | `number` \| `null`                                     |          | The source frame rate.                               |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                           | `integer`                                              |          | The row id (referenced by `AeKeyframeRow.layer_id`). |
| `layer_index` (TypeScript, Java, Python, Rust, C++) · `Layer_index` (C#, Go)         | `number`                                               |          | The layer index.                                     |
| `layer_kind` (TypeScript, Java, Python, Rust, C++) · `Layer_kind` (C#, Go)           | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The assigned storyboard layer.                       |
| `layer_name` (TypeScript, Java, Python, Rust, C++) · `Layer_name` (C#, Go)           | `string`                                               |          | The layer name.                                      |
| `layer_type` (TypeScript, Java, Python, Rust, C++) · `Layer_type` (C#, Go)           | [AeLayerType](/reference/sdk/models/a#AeLayerType)     |          | The layer type.                                      |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                       | `string`                                               |          | The source name.                                     |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go)                   | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)         |          | The sprite origin.                                   |
| `parent_layer_id` (TypeScript, Java, Python, Rust, C++) · `Parent_layer_id` (C#, Go) | `integer` \| `null`                                    |          | The parent layer row id.                             |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                       | `string` \| `null`                                     |          | The stored asset path.                               |
| `start_ms` (TypeScript, Java, Python, Rust, C++) · `Start_ms` (C#, Go)               | `number`                                               |          | The in point in milliseconds.                        |
| `three_d` (TypeScript, Java, Python, Rust, C++) · `Three_d` (C#, Go)                 | `boolean`                                              |          | Whether the layer is 3D.                             |
| `visible` (TypeScript, Java, Python, Rust, C++) · `Visible` (C#, Go)                 | `boolean`                                              |          | Whether the layer is visible.                        |

## AeLayerType {#AeLayerType}

An After Effects layer type (the `layer_type` values of a project database).

One of `"Composition"`, `"Shape"`, `"Text"`, `"NullLayer"`, `"Adjustment"`, `"Camera"`, `"Light"`, `"Solid"`, `"Placeholder"`, `"Image"`, `"Video"`, `"Sequence"`, `"3D"`, `"Audio"`, `"Vector"`, `"Script"`, `"JSON"`, `"mgJSON"`, `"CSV"`, `"TXT"`.

## AeLiveSnapshot {#AeLiveSnapshot}

The rows of a live After Effects extraction (a project database).

| Name                                                                           | Type                                                           | Required | Description                             |
| ------------------------------------------------------------------------------ | -------------------------------------------------------------- | -------- | --------------------------------------- |
| `compositions` (TypeScript, Java, Python, Rust, C++) · `Compositions` (C#, Go) | [AeCompositionRow](/reference/sdk/models/a#AeCompositionRow)[] |          | The `compositions` rows.                |
| `keyframes` (TypeScript, Java, Python, Rust, C++) · `Keyframes` (C#, Go)       | [AeKeyframeRow](/reference/sdk/models/a#AeKeyframeRow)[]       |          | The `keyframes` rows.                   |
| `layers` (TypeScript, Java, Python, Rust, C++) · `Layers` (C#, Go)             | [AeLayerRow](/reference/sdk/models/a#AeLayerRow)[]             | yes      | The `layers` rows, in extraction order. |

## AeParseAepRequest {#AeParseAepRequest}

`AfterEffects.parseAep`: a binary `.aep` project, from a file or its bytes.

| Name                                                                 | Type                                                               | Required | Description                                              |
| -------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------- |
| `bytes` (TypeScript, Java, Python, Rust, C++) · `Bytes` (C#, Go)     | `integer`[]                                                        |          | The `.aep` file bytes.                                   |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go) | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null` |          | How keyframes are parsed (custom easing intensity, ...). |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` \| `null`                                                 |          | The `.aep` file path (used when `bytes` is empty).       |

## AeParseAepxRequest {#AeParseAepxRequest}

`AfterEffects.parseAepx`: an XML `.aepx` project, from a file or its text.

| Name                                                                 | Type                                                               | Required | Description                                              |
| -------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------- |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go) | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null` |          | How keyframes are parsed (custom easing intensity, ...). |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)       | `string` \| `null`                                                 |          | The `.aepx` file path (used when `text` is absent).      |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)       | `string` \| `null`                                                 |          | The `.aepx` document text.                               |

## AeParseLiveRequest {#AeParseLiveRequest}

`AfterEffects.parseLive`: the live-extraction rows of a project database.

| Name                                                                   | Type                                                               | Required | Description                                                |
| ---------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ---------------------------------------------------------- |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go)   | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null` |          | How keyframes are parsed (custom easing intensity, ...).   |
| `snapshot` (TypeScript, Java, Python, Rust, C++) · `Snapshot` (C#, Go) | [AeLiveSnapshot](/reference/sdk/models/a#AeLiveSnapshot)           | yes      | The rows (from `Project.snapshotAe` or a live extraction). |

## AeParseOptions {#AeParseOptions}

How After Effects keyframes are turned into toolkit keyframes.

| Name                                                                                                       | Type                | Required | Description                                                                                                                          |
| ---------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `customEasing` (TypeScript, Java, Python) · `CustomEasing` (C#, Go) · `custom_easing` (Rust, C++)          | `boolean` \| `null` |          | Whether segments keep their exact After Effects curve (`true` by default); `false` uses the named easing instead (linear when none). |
| `easingIntensity` (TypeScript, Java, Python) · `EasingIntensity` (C#, Go) · `easing_intensity` (Rust, C++) | `number` \| `null`  |          | The intensity of custom (bezier) easings; [`AE_EASING_INTENSITY`] by default. `1` keeps the plain bezier curve.                      |

## AeProject {#AeProject}

An After Effects project in storyboard units.

| Name                                                                                                          | Type                                       | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------------------------------------------- |
| `bitDepth` (TypeScript, Java, Python) · `BitDepth` (C#, Go) · `bit_depth` (Rust, C++)                         | `integer`                                  |          | Bits per channel (8, 16 or 32).                                      |
| `expressionEngine` (TypeScript, Java, Python) · `ExpressionEngine` (C#, Go) · `expression_engine` (Rust, C++) | `string`                                   |          | The expression engine (`javascript-1.0`/`extendscript`), when known. |
| `items` (TypeScript, Java, Python, Rust, C++) · `Items` (C#, Go)                                              | [AeItem](/reference/sdk/models/a#AeItem)[] | yes      | Every item, depth-first; folders, compositions and footage.          |

## AeStoryboardOptions {#AeStoryboardOptions}

Options for [`from_ae_project`].

| Name                                                                                                           | Type                                                   | Required | Description                                                              |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------------------ |
| `assetPrefix` (TypeScript, Java, Python) · `AssetPrefix` (C#, Go) · `asset_prefix` (Rust, C++)                 | `string`                                               |          | Prepended to each asset path (e.g. `sb/`).                               |
| `assetStripPrefix` (TypeScript, Java, Python) · `AssetStripPrefix` (C#, Go) · `asset_strip_prefix` (Rust, C++) | `string`                                               |          | Removed from the start of each asset path when present (e.g. `assets/`). |
| `clipToLayer` (TypeScript, Java, Python) · `ClipToLayer` (C#, Go) · `clip_to_layer` (Rust, C++)                | `boolean`                                              |          | Clip each sprite's commands to its layer's in/out points.                |
| `composition` (TypeScript, Java, Python, Rust, C++) · `Composition` (C#, Go)                                   | `string` \| `null`                                     |          | Bake only the composition with this name (every composition when unset). |
| `defaultLayer` (TypeScript, Java, Python) · `DefaultLayer` (C#, Go) · `default_layer` (Rust, C++)              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The osu! layer for layers without an assigned one (`Background`).        |
| `includeInvisible` (TypeScript, Java, Python) · `IncludeInvisible` (C#, Go) · `include_invisible` (Rust, C++)  | `boolean`                                              |          | Include layers that are not visible.                                     |

## Animation2dConfigureRequest {#Animation2dConfigureRequest}

Set a 2D animation's static configuration.

A [Sprite2dConfigureRequest](/reference/sdk/models/s#Sprite2dConfigureRequest).

## Animation2dInfo {#Animation2dInfo}

Identity and animation information for a 2D animation sprite.

A `object`.

## Animation2dState {#Animation2dState}

Sampled state of a 2D animation sprite.

A `object`.

## Animation3dConfigureRequest {#Animation3dConfigureRequest}

Set a 3D animation's static configuration.

A [Sprite3dConfigureRequest](/reference/sdk/models/s#Sprite3dConfigureRequest).

## Animation3dInfo {#Animation3dInfo}

Identity and animation information for a 3D animation sprite.

A `object`.

## Animation3dState {#Animation3dState}

Sampled state of a 3D animation sprite.

A `object`.

## AnimationInfo {#AnimationInfo}

A sprite's initial state and metadata for an animation sprite.

A [SpriteInfo](/reference/sdk/models/s#SpriteInfo).

## AnimationMeta {#AnimationMeta}

Frame-cycling metadata for an animation sprite.

| Name                                                                                        | Type                                               | Required | Description                            |
| ------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | -------------------------------------- |
| `frameDelay` (TypeScript, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++) | `number`                                           | yes      | Delay between frames, in milliseconds. |
| `frames` (TypeScript, Java, Python, Rust, C++) · `Frames` (C#, Go)                          | `integer`                                          | yes      | Number of frames in the animation.     |
| `loopType` (TypeScript, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)       | [OsbLoopType](/reference/sdk/models/o#OsbLoopType) | yes      | How the animation loops.               |

## AnimationState {#AnimationState}

A sprite's sampled state for an animation sprite.

A `object`.

## ApplyEasingRequest {#ApplyEasingRequest}

An easing evaluation request.

| Name                                                               | Type                                           | Required | Description                         |
| ------------------------------------------------------------------ | ---------------------------------------------- | -------- | ----------------------------------- |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) | yes      | The easing function.                |
| `t` (TypeScript, Java, Python, Rust, C++) · `T` (C#, Go)           | `number`                                       | yes      | The normalized time in `0.0..=1.0`. |

## ArchiveEntry {#ArchiveEntry}

A file inside an archive.

| Name                                                             | Type        | Required | Description                                             |
| ---------------------------------------------------------------- | ----------- | -------- | ------------------------------------------------------- |
| `bytes` (TypeScript, Java, Python, Rust, C++) · `Bytes` (C#, Go) | `integer`[] | yes      | The file bytes.                                         |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)   | `string`    | yes      | The relative path inside the archive (forward slashes). |

## ArchiveEntryInfo {#ArchiveEntryInfo}

An archive entry's path and size.

| Name                                                           | Type      | Required | Description                           |
| -------------------------------------------------------------- | --------- | -------- | ------------------------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string`  | yes      | The relative path inside the archive. |
| `size` (TypeScript, Java, Python, Rust, C++) · `Size` (C#, Go) | `integer` | yes      | The size in bytes.                    |

## ArcRequest {#ArcRequest}

A circular-arc sampling request.

| Name                                                                                        | Type                                       | Required | Description                          |
| ------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------ |
| `center` (TypeScript, Java, Python, Rust, C++) · `Center` (C#, Go)                          | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The arc centre.                      |
| `count` (TypeScript, Java, Python, Rust, C++) · `Count` (C#, Go)                            | `integer` \| `null`                        |          | The number of points (default `64`). |
| `radius` (TypeScript, Java, Python, Rust, C++) · `Radius` (C#, Go)                          | `number`                                   | yes      | The radius.                          |
| `startAngle` (TypeScript, Java, Python) · `StartAngle` (C#, Go) · `start_angle` (Rust, C++) | `number`                                   | yes      | The start angle in degrees.          |
| `sweepAngle` (TypeScript, Java, Python) · `SweepAngle` (C#, Go) · `sweep_angle` (Rust, C++) | `number`                                   | yes      | The sweep angle in degrees.          |

## AssetCopyEntry {#AssetCopyEntry}

One file copy.

| Name                                                               | Type     | Required | Description               |
| ------------------------------------------------------------------ | -------- | -------- | ------------------------- |
| `source` (TypeScript, Java, Python, Rust, C++) · `Source` (C#, Go) | `string` | yes      | The absolute source path. |
| `target` (TypeScript, Java, Python, Rust, C++) · `Target` (C#, Go) | `string` | yes      | The absolute target path. |

## AssetCopyPlan {#AssetCopyPlan}

Absolute file copies.

| Name                                                                 | Type                                                       | Required | Description |
| -------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ----------- |
| `entries` (TypeScript, Java, Python, Rust, C++) · `Entries` (C#, Go) | [AssetCopyEntry](/reference/sdk/models/a#AssetCopyEntry)[] | yes      | The copies. |

## AssetCopyPlanRequest {#AssetCopyPlanRequest}

`Assets.copyPlan`.

| Name                                                                                           | Type                                                               | Required | Description                |
| ---------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------- |
| `entries` (TypeScript, Java, Python, Rust, C++) · `Entries` (C#, Go)                           | [AssetManifestEntry](/reference/sdk/models/a#AssetManifestEntry)[] | yes      | The manifest entries.      |
| `mapsetRoot` (TypeScript, Java, Python) · `MapsetRoot` (C#, Go) · `mapset_root` (Rust, C++)    | `string`                                                           | yes      | The absolute mapset root.  |
| `projectRoot` (TypeScript, Java, Python) · `ProjectRoot` (C#, Go) · `project_root` (Rust, C++) | `string`                                                           | yes      | The absolute project root. |

## AssetCopyRequest {#AssetCopyRequest}

`Assets.copy`.

| Name                                                                 | Type                                                       | Required | Description                                 |
| -------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------- |
| `entries` (TypeScript, Java, Python, Rust, C++) · `Entries` (C#, Go) | [AssetCopyEntry](/reference/sdk/models/a#AssetCopyEntry)[] | yes      | The copies to run (from `Assets.copyPlan`). |

## AssetKind {#AssetKind}

What an asset is.

One of `"image"`, `"audio"`, `"sequence"`, `"other"`.

## AssetManifest {#AssetManifest}

Where each asset goes, sorted by target.

| Name                                                                 | Type                                                               | Required | Description                           |
| -------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ------------------------------------- |
| `entries` (TypeScript, Java, Python, Rust, C++) · `Entries` (C#, Go) | [AssetManifestEntry](/reference/sdk/models/a#AssetManifestEntry)[] | yes      | The entries, one per distinct target. |

## AssetManifestEntry {#AssetManifestEntry}

Where one asset goes.

| Name                                                               | Type                                           | Required | Description                                              |
| ------------------------------------------------------------------ | ---------------------------------------------- | -------- | -------------------------------------------------------- |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)     | [AssetKind](/reference/sdk/models/a#AssetKind) | yes      | What the asset is.                                       |
| `source` (TypeScript, Java, Python, Rust, C++) · `Source` (C#, Go) | `string`                                       | yes      | The path relative to the project root.                   |
| `target` (TypeScript, Java, Python, Rust, C++) · `Target` (C#, Go) | `string`                                       | yes      | The path relative to the mapset root (e.g. `sb/bg.png`). |

## AssetManifestRequest {#AssetManifestRequest}

`Assets.manifest`.

| Name                                                                                  | Type                                                 | Required | Description                                                 |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------- |
| `assets` (TypeScript, Java, Python, Rust, C++) · `Assets` (C#, Go)                    | [AssetSource](/reference/sdk/models/a#AssetSource)[] | yes      | The project assets.                                         |
| `sbPrefix` (TypeScript, Java, Python) · `SbPrefix` (C#, Go) · `sb_prefix` (Rust, C++) | `string` \| `null`                                   |          | The storyboard folder inside the mapset (`sb/` by default). |

## AssetSource {#AssetSource}

A project asset.

| Name                                                           | Type                                           | Required | Description                                                   |
| -------------------------------------------------------------- | ---------------------------------------------- | -------- | ------------------------------------------------------------- |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go) | [AssetKind](/reference/sdk/models/a#AssetKind) |          | What the asset is.                                            |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go) | `string`                                       |          | The display name.                                             |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string`                                       | yes      | The path relative to the project root (e.g. `assets/bg.png`). |

## AtlasFrame {#AtlasFrame}

A packed atlas frame.

| Name                                                               | Type      | Required | Description                         |
| ------------------------------------------------------------------ | --------- | -------- | ----------------------------------- |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go) | `integer` | yes      | The frame height.                   |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string`  | yes      | The source frame path.              |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)   | `integer` | yes      | The frame width.                    |
| `x` (TypeScript, Java, Python, Rust, C++) · `X` (C#, Go)           | `integer` | yes      | The frame's left edge in the atlas. |
| `y` (TypeScript, Java, Python, Rust, C++) · `Y` (C#, Go)           | `integer` | yes      | The frame's top edge in the atlas.  |

## AtlasRequest {#AtlasRequest}

A sprite-atlas packing request.

| Name                                                                                  | Type                | Required | Description                                         |
| ------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------- |
| `maxWidth` (TypeScript, Java, Python) · `MaxWidth` (C#, Go) · `max_width` (Rust, C++) | `integer`           | yes      | The maximum atlas width in pixels.                  |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go)                    | `string`            | yes      | The atlas output path.                              |
| `padding` (TypeScript, Java, Python, Rust, C++) · `Padding` (C#, Go)                  | `integer` \| `null` |          | The padding between frames in pixels (default `0`). |
| `paths` (TypeScript, Java, Python, Rust, C++) · `Paths` (C#, Go)                      | `string`[]          | yes      | The frame image paths.                              |

## AtlasResult {#AtlasResult}

The packed atlas.

| Name                                                               | Type                                               | Required | Description        |
| ------------------------------------------------------------------ | -------------------------------------------------- | -------- | ------------------ |
| `frames` (TypeScript, Java, Python, Rust, C++) · `Frames` (C#, Go) | [AtlasFrame](/reference/sdk/models/a#AtlasFrame)[] | yes      | The packed frames. |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go) | `integer`                                          | yes      | The atlas height.  |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)   | `integer`                                          | yes      | The atlas width.   |

## AudioCodec {#AudioCodec}

An audio codec for an exported video's soundtrack.

One of `"aac"`, `"opus"`, `"mp3"`, `"flac"`, `"pcm"`.

## AudioDurationResult {#AudioDurationResult}

The loaded audio duration.

| Name                                                                                                 | Type     | Required | Description                                                       |
| ---------------------------------------------------------------------------------------------------- | -------- | -------- | ----------------------------------------------------------------- |
| `audioDuration` (TypeScript, Java, Python) · `AudioDuration` (C#, Go) · `audio_duration` (Rust, C++) | `number` | yes      | The audio duration in milliseconds (`0` when no audio is loaded). |

## AutoFlipSettings {#AutoFlipSettings}

Auto-flip controls for the auto-flip orientation mode.

| Name                                                                     | Type      | Required | Description                                    |
| ------------------------------------------------------------------------ | --------- | -------- | ---------------------------------------------- |
| `enabled` (TypeScript, Java, Python, Rust, C++) · `Enabled` (C#, Go)     | `boolean` |          | Whether automatic sign flipping is enabled.    |
| `threshold` (TypeScript, Java, Python, Rust, C++) · `Threshold` (C#, Go) | `number`  |          | Degrees past 90 in which the scale sign flips. |

## AxisAnchor {#AxisAnchor}

The axis used by the free decomposition orientation mode.

One of `"auto"`, `"x"`, `"y"`.
