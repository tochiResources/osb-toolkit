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

| Name                                                                                       | Type                | Required | Description                                                   |
| ------------------------------------------------------------------------------------------ | ------------------- | -------- | ------------------------------------------------------------- |
| `comp_id` (TypeScript, Java, Python, Rust, C++) · `Comp_id` (C#, Go)                       | `integer`           |          | The After Effects item id.                                    |
| `duration_ms` (TypeScript, Java, Python, Rust, C++) · `Duration_ms` (C#, Go)               | `number`            |          | The duration in milliseconds.                                 |
| `end_ms` (TypeScript, Java, Python, Rust, C++) · `End_ms` (C#, Go)                         | `number`            |          | The work-area end in milliseconds.                            |
| `frame_duration_ms` (TypeScript, Java, Python, Rust, C++) · `Frame_duration_ms` (C#, Go)   | `number`            |          | The frame duration in milliseconds.                           |
| `frame_rate` (TypeScript, Java, Python, Rust, C++) · `Frame_rate` (C#, Go)                 | `number`            |          | The frame rate.                                               |
| `has_camera` (TypeScript, Java, Python, Rust, C++) · `Has_camera` (C#, Go)                 | `boolean`           |          | Whether the composition has a camera.                         |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                         | `integer`           |          | The height in pixels.                                         |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                 | `integer`           |          | The row id (referenced by `AeLayerRow.comp_id`).              |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                             | `string`            |          | The composition name.                                         |
| `parent_layer_id` (TypeScript, Java, Python, Rust, C++) · `Parent_layer_id` (C#, Go)       | `integer` \| `null` |          | The parent layer row id, when nested.                         |
| `project` (TypeScript, Java, Python, Rust, C++) · `Project` (C#, Go)                       | `string`            |          | The project name.                                             |
| `start_ms` (TypeScript, Java, Python, Rust, C++) · `Start_ms` (C#, Go)                     | `number`            |          | The work-area start in milliseconds.                          |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                           | `integer`           |          | The width in pixels.                                          |
| `within_composition` (TypeScript, Java, Python, Rust, C++) · `Within_composition` (C#, Go) | `boolean`           |          | Whether the composition is nested inside another composition. |

## AeDocument {#AeDocument}

An owned, lossless After Effects project document.

| Name                                                                 | Type                                                         | Required | Description                                                      |
| -------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------- |
| `chunks` (TypeScript, Java, Python, Rust, C++) · `Chunks` (C#, Go)   | [AeDocumentChunk](/reference/sdk/models/a#AeDocumentChunk)[] | yes      | The top-level chunks (`nhed`, `Fold`, ...).                      |
| `trailer` (TypeScript, Java, Python, Rust, C++) · `Trailer` (C#, Go) | `integer`[]                                                  |          | Bytes after the declared container end (usually the XMP packet). |

## AeDocumentChunk {#AeDocumentChunk}

A lossless chunk of an [`AeDocument`].

| Name                                                                                  | Type                                                         | Required | Description                                                                                 |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------- |
| `children` (TypeScript, Java, Python, Rust, C++) · `Children` (C#, Go)                | [AeDocumentChunk](/reference/sdk/models/a#AeDocumentChunk)[] |          | Child chunks of a parsed list or nested chunk.                                              |
| `data` (TypeScript, Java, Python, Rust, C++) · `Data` (C#, Go)                        | `integer`[]                                                  |          | Raw body bytes of a data chunk, or bytes after a list type of an opaque list.               |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                            | `string`                                                     | yes      | The four-character chunk id (trailing spaces trimmed).                                      |
| `listType` (TypeScript, Java, Python) · `ListType` (C#, Go) · `list_type` (Rust, C++) | `string` \| `null`                                           |          | The `LIST` list type, when this is a parsed or opaque list.                                 |
| `nested` (TypeScript, Java, Python, Rust, C++) · `Nested` (C#, Go)                    | `boolean`                                                    |          | True when this is a non-`LIST` chunk whose body is a chunk sequence (`tdsn`/`pdnm`/`fnam`). |
| `opaque` (TypeScript, Java, Python, Rust, C++) · `Opaque` (C#, Go)                    | `boolean`                                                    |          | True when this is an opaque list whose body could not be parsed as chunks.                  |
| `pad` (TypeScript, Java, Python, Rust, C++) · `Pad` (C#, Go)                          | `integer` \| `null`                                          |          | The optional odd-size pad byte.                                                             |

## AeDocumentFormat {#AeDocumentFormat}

The on-disk form of a document request (`aep` or `aepx`).

One of `"aep"`, `"aepx"`.

## AeDocumentParseRequest {#AeDocumentParseRequest}

`AfterEffects.parseDocument`: parse a lossless `.aep`/`.aepx` chunk tree.

| Name                                                               | Type                                                                   | Required | Description                                                          |
| ------------------------------------------------------------------ | ---------------------------------------------------------------------- | -------- | -------------------------------------------------------------------- |
| `bytes` (TypeScript, Java, Python, Rust, C++) · `Bytes` (C#, Go)   | `integer`[]                                                            |          | The file bytes.                                                      |
| `format` (TypeScript, Java, Python, Rust, C++) · `Format` (C#, Go) | [AeDocumentFormat](/reference/sdk/models/a#AeDocumentFormat) \| `null` |          | The format; inferred from the path extension or content when absent. |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)     | `string` \| `null`                                                     |          | The file path (used when `bytes` is empty).                          |

## AeEffect {#AeEffect}

A supported After Effects effect on a layer.

| Name                                                                                           | Type               | Required | Description                                                        |
| ---------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------ |
| `effectIndex` (TypeScript, Java, Python) · `EffectIndex` (C#, Go) · `effect_index` (Rust, C++) | `integer`          |          | The 1-based effect index in the effect stack.                      |
| `effectType` (TypeScript, Java, Python) · `EffectType` (C#, Go) · `effect_type` (Rust, C++)    | `string`           |          | The effect family (`fill`, `audioSpectrum`, `audioWaveform`, ...). |
| `matchName` (TypeScript, Java, Python) · `MatchName` (C#, Go) · `match_name` (Rust, C++)       | `string`           |          | The After Effects match name (e.g. `ADBE Fill`).                   |
| `params` (TypeScript, Java, Python, Rust, C++) · `Params` (C#, Go)                             | `object` \| `null` |          | The effect parameters, including color keyframes for `fill`.       |

## AeEffectRow {#AeEffectRow}

An `effects` row of a live After Effects extraction.

| Name                                                                           | Type      | Required | Description                            |
| ------------------------------------------------------------------------------ | --------- | -------- | -------------------------------------- |
| `effect_index` (TypeScript, Java, Python, Rust, C++) · `Effect_index` (C#, Go) | `integer` |          | The effect_index field of AeEffectRow. |
| `effect_type` (TypeScript, Java, Python, Rust, C++) · `Effect_type` (C#, Go)   | `string`  |          | The effect_type field of AeEffectRow.  |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                     | `integer` |          | The id field of AeEffectRow.           |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)         | `integer` |          | The layer_id field of AeEffectRow.     |
| `match_name` (TypeScript, Java, Python, Rust, C++) · `Match_name` (C#, Go)     | `string`  |          | The match_name field of AeEffectRow.   |
| `params_json` (TypeScript, Java, Python, Rust, C++) · `Params_json` (C#, Go)   | `string`  |          | The params_json field of AeEffectRow.  |

## AeItem {#AeItem}

A project item: a folder, composition or footage.

| Name                                                                                                             | Type                                             | Required | Description                                                  |
| ---------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------------------------------------------ |
| `duration` (TypeScript, Java, Python, Rust, C++) · `Duration` (C#, Go)                                           | `number`                                         |          | The duration in milliseconds (compositions and footage).     |
| `frameRate` (TypeScript, Java, Python) · `FrameRate` (C#, Go) · `frame_rate` (Rust, C++)                         | `number`                                         |          | The frame rate (compositions and footage).                   |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                                               | `integer`                                        |          | The height in pixels (compositions and footage).             |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                                       | `integer`                                        | yes      | The project-wide item id.                                    |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)                                                   | [AeItemKind](/reference/sdk/models/a#AeItemKind) | yes      | The item kind.                                               |
| `layers` (TypeScript, Java, Python, Rust, C++) · `Layers` (C#, Go)                                               | [AeLayer](/reference/sdk/models/a#AeLayer)[]     |          | The composition's layers, top to bottom.                     |
| `markers` (TypeScript, Java, Python, Rust, C++) · `Markers` (C#, Go)                                             | [AeMarker](/reference/sdk/models/a#AeMarker)[]   |          | Composition markers.                                         |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                                   | `string`                                         | yes      | The item name.                                               |
| `parentId` (TypeScript, Java, Python) · `ParentId` (C#, Go) · `parent_id` (Rust, C++)                            | `integer` \| `null`                              |          | The containing folder's id.                                  |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                                   | `string` \| `null`                               |          | The footage file path or source item path, when known.       |
| `solid` (TypeScript, Java, Python, Rust, C++) · `Solid` (C#, Go)                                                 | `boolean`                                        |          | Whether the footage is a solid.                              |
| `solidColor` (TypeScript, Java, Python) · `SolidColor` (C#, Go) · `solid_color` (Rust, C++)                      | `string` \| `null`                               |          | The solid fill color (`#rrggbb`), for solid footage.         |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                                                 | `integer`                                        |          | The width in pixels (compositions and footage).              |
| `withinComposition` (TypeScript, Java, Python) · `WithinComposition` (C#, Go) · `within_composition` (Rust, C++) | `boolean`                                        |          | Whether a live extraction marked this composition as nested. |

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
| `effect_id` (TypeScript, Java, Python, Rust, C++) · `Effect_id` (C#, Go)       | `integer` \| `null`                            |          | The effect row id, for effect keyframes.                                       |
| `hold` (TypeScript, Java, Python, Rust, C++) · `Hold` (C#, Go)                 | `boolean`                                      |          | Whether the segment holds.                                                     |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                     | `integer`                                      |          | The row id.                                                                    |
| `key_index` (TypeScript, Java, Python, Rust, C++) · `Key_index` (C#, Go)       | `integer`                                      |          | The keyframe's index in its channel.                                           |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)         | `integer`                                      |          | The layer row id.                                                              |
| `property` (TypeScript, Java, Python, Rust, C++) · `Property` (C#, Go)         | `string`                                       |          | The property name.                                                             |
| `time_ms` (TypeScript, Java, Python, Rust, C++) · `Time_ms` (C#, Go)           | `number`                                       |          | The time in milliseconds.                                                      |
| `value_num` (TypeScript, Java, Python, Rust, C++) · `Value_num` (C#, Go)       | `number` \| `null`                             |          | The keyframe value as AE stores it (`null` when the key has no numeric value). |
| `value_text` (TypeScript, Java, Python, Rust, C++) · `Value_text` (C#, Go)     | `string` \| `null`                             |          | The text value (`#rrggbb` colors).                                             |

## AeLayer {#AeLayer}

A composition layer.

| Name                                                                                                        | Type                                                   | Required | Description                                                                |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | -------------------------------------------------------------------------- |
| `additive` (TypeScript, Java, Python, Rust, C++) · `Additive` (C#, Go)                                      | `boolean`                                              |          | Whether the layer blends additively.                                       |
| `audioEnabled` (TypeScript, Java, Python) · `AudioEnabled` (C#, Go) · `audio_enabled` (Rust, C++)           | `boolean`                                              |          | Whether the layer's audio is enabled.                                      |
| `audioLevelLeft` (TypeScript, Java, Python) · `AudioLevelLeft` (C#, Go) · `audio_level_left` (Rust, C++)    | `number` \| `null`                                     |          | The left audio level in decibels (audio layers).                           |
| `audioLevelRight` (TypeScript, Java, Python) · `AudioLevelRight` (C#, Go) · `audio_level_right` (Rust, C++) | `number` \| `null`                                     |          | The right audio level in decibels (audio layers).                          |
| `autoGen` (TypeScript, Java, Python) · `AutoGen` (C#, Go) · `auto_gen` (Rust, C++)                          | `boolean`                                              |          | Whether the layer's frames are auto-generated (written as an `Animation`). |
| `blendingMode` (TypeScript, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)           | `string`                                               |          | The normalized After Effects blending mode (`Normal`, `Add`, ...).         |
| `channels` (TypeScript, Java, Python, Rust, C++) · `Channels` (C#, Go)                                      | [AeChannel](/reference/sdk/models/a#AeChannel)[]       |          | The animatable property axes.                                              |
| `comment` (TypeScript, Java, Python, Rust, C++) · `Comment` (C#, Go)                                        | `string` \| `null`                                     |          | The layer comment, when set.                                               |
| `effects` (TypeScript, Java, Python, Rust, C++) · `Effects` (C#, Go)                                        | [AeEffect](/reference/sdk/models/a#AeEffect)[]         |          | Supported effects on this layer.                                           |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                          | `number`                                               | yes      | The composition out point in milliseconds.                                 |
| `frameRate` (TypeScript, Java, Python) · `FrameRate` (C#, Go) · `frame_rate` (Rust, C++)                    | `number` \| `null`                                     |          | The source frame rate, for sequences.                                      |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                                  | `integer`                                              | yes      | The layer id (unique within the project).                                  |
| `ignore` (TypeScript, Java, Python, Rust, C++) · `Ignore` (C#, Go)                                          | `boolean`                                              |          | Whether an AeToOsb `ignore` marker asks to skip this layer.                |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)                                            | `integer`                                              | yes      | The 1-based layer index in its composition.                                |
| `layerGroup` (TypeScript, Java, Python) · `LayerGroup` (C#, Go) · `layer_group` (Rust, C++)                 | `string` \| `null`                                     |          | AeToOsb's `group;<name>;` marker comment, when present.                    |
| `layerType` (TypeScript, Java, Python) · `LayerType` (C#, Go) · `layer_type` (Rust, C++)                    | [AeLayerType](/reference/sdk/models/a#AeLayerType)     | yes      | The layer type.                                                            |
| `markers` (TypeScript, Java, Python, Rust, C++) · `Markers` (C#, Go)                                        | [AeMarker](/reference/sdk/models/a#AeMarker)[]         |          | The layer markers.                                                         |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                              | `string`                                               | yes      | The layer name.                                                            |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go)                                          | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)         |          | The sprite origin.                                                         |
| `osbLayer` (TypeScript, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)                       | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The storyboard layer assigned to this layer, when one was assigned.        |
| `parentId` (TypeScript, Java, Python) · `ParentId` (C#, Go) · `parent_id` (Rust, C++)                       | `integer` \| `null`                                    |          | The parent layer id.                                                       |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                              | `string` \| `null`                                     |          | The source asset path (relative to the project), when known.               |
| `shapes` (TypeScript, Java, Python, Rust, C++) · `Shapes` (C#, Go)                                          | [AeShape](/reference/sdk/models/a#AeShape)[]           |          | Shape layer geometries.                                                    |
| `solid` (TypeScript, Java, Python, Rust, C++) · `Solid` (C#, Go)                                            | [AeSolid](/reference/sdk/models/a#AeSolid) \| `null`   |          | Solid layer details.                                                       |
| `sourceId` (TypeScript, Java, Python) · `SourceId` (C#, Go) · `source_id` (Rust, C++)                       | `integer` \| `null`                                    |          | The source item id, when the layer draws one.                              |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                    | `number`                                               | yes      | The composition in point in milliseconds.                                  |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)                                              | [AeText](/reference/sdk/models/a#AeText) \| `null`     |          | Text layer details.                                                        |
| `threeD` (TypeScript, Java, Python) · `ThreeD` (C#, Go) · `three_d` (Rust, C++)                             | `boolean`                                              |          | Whether the layer is a 3D layer.                                           |
| `visible` (TypeScript, Java, Python, Rust, C++) · `Visible` (C#, Go)                                        | `boolean`                                              |          | Whether the layer is visible (video enabled).                              |

## AeLayerRow {#AeLayerRow}

A `layers` row of a live After Effects extraction.

| Name                                                                                           | Type                                                   | Required | Description                                          |
| ---------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------------------------- |
| `additive` (TypeScript, Java, Python, Rust, C++) · `Additive` (C#, Go)                         | `boolean`                                              |          | Whether the layer blends additively.                 |
| `audio_enabled` (TypeScript, Java, Python, Rust, C++) · `Audio_enabled` (C#, Go)               | `boolean`                                              |          | Whether the layer's audio is enabled.                |
| `audio_level_left` (TypeScript, Java, Python, Rust, C++) · `Audio_level_left` (C#, Go)         | `number` \| `null`                                     |          | The left audio level in decibels.                    |
| `audio_level_right` (TypeScript, Java, Python, Rust, C++) · `Audio_level_right` (C#, Go)       | `number` \| `null`                                     |          | The right audio level in decibels.                   |
| `auto_gen` (TypeScript, Java, Python, Rust, C++) · `Auto_gen` (C#, Go)                         | `boolean`                                              |          | Whether the frames are auto-generated.               |
| `comment` (TypeScript, Java, Python, Rust, C++) · `Comment` (C#, Go)                           | `string` \| `null`                                     |          | The layer comment.                                   |
| `comp_id` (TypeScript, Java, Python, Rust, C++) · `Comp_id` (C#, Go)                           | `integer`                                              |          | The composition row id.                              |
| `dimensions_separated` (TypeScript, Java, Python, Rust, C++) · `Dimensions_separated` (C#, Go) | `boolean`                                              |          | Whether the position dimensions are separated.       |
| `duration_ms` (TypeScript, Java, Python, Rust, C++) · `Duration_ms` (C#, Go)                   | `number`                                               |          | The duration in milliseconds.                        |
| `end_ms` (TypeScript, Java, Python, Rust, C++) · `End_ms` (C#, Go)                             | `number`                                               |          | The out point in milliseconds.                       |
| `frame_rate` (TypeScript, Java, Python, Rust, C++) · `Frame_rate` (C#, Go)                     | `number` \| `null`                                     |          | The source frame rate.                               |
| `has_key_at_end` (TypeScript, Java, Python, Rust, C++) · `Has_key_at_end` (C#, Go)             | `boolean`                                              |          | Whether a transform property has a key at the end.   |
| `has_key_at_start` (TypeScript, Java, Python, Rust, C++) · `Has_key_at_start` (C#, Go)         | `boolean`                                              |          | Whether a transform property has a key at the start. |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                     | `integer`                                              |          | The row id (referenced by `AeKeyframeRow.layer_id`). |
| `layer_bitmap_height` (TypeScript, Java, Python, Rust, C++) · `Layer_bitmap_height` (C#, Go)   | `integer` \| `null`                                    |          | The source bitmap height.                            |
| `layer_bitmap_width` (TypeScript, Java, Python, Rust, C++) · `Layer_bitmap_width` (C#, Go)     | `integer` \| `null`                                    |          | The source bitmap width.                             |
| `layer_group` (TypeScript, Java, Python, Rust, C++) · `Layer_group` (C#, Go)                   | `string` \| `null`                                     |          | AeToOsb's `group;<name>;` marker comment.            |
| `layer_index` (TypeScript, Java, Python, Rust, C++) · `Layer_index` (C#, Go)                   | `number`                                               |          | The layer index.                                     |
| `layer_kind` (TypeScript, Java, Python, Rust, C++) · `Layer_kind` (C#, Go)                     | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The assigned storyboard layer.                       |
| `layer_name` (TypeScript, Java, Python, Rust, C++) · `Layer_name` (C#, Go)                     | `string`                                               |          | The layer name.                                      |
| `layer_type` (TypeScript, Java, Python, Rust, C++) · `Layer_type` (C#, Go)                     | [AeLayerType](/reference/sdk/models/a#AeLayerType)     |          | The layer type.                                      |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                 | `string`                                               |          | The source name.                                     |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)         |          | The sprite origin.                                   |
| `parent_index` (TypeScript, Java, Python, Rust, C++) · `Parent_index` (C#, Go)                 | `number` \| `null`                                     |          | The parent layer index.                              |
| `parent_layer_id` (TypeScript, Java, Python, Rust, C++) · `Parent_layer_id` (C#, Go)           | `integer` \| `null`                                    |          | The parent layer row id.                             |
| `parent_name` (TypeScript, Java, Python, Rust, C++) · `Parent_name` (C#, Go)                   | `string` \| `null`                                     |          | The parent layer name.                               |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string` \| `null`                                     |          | The stored asset path.                               |
| `start_ms` (TypeScript, Java, Python, Rust, C++) · `Start_ms` (C#, Go)                         | `number`                                               |          | The in point in milliseconds.                        |
| `three_d` (TypeScript, Java, Python, Rust, C++) · `Three_d` (C#, Go)                           | `boolean`                                              |          | Whether the layer is 3D.                             |
| `three_d_per_char` (TypeScript, Java, Python, Rust, C++) · `Three_d_per_char` (C#, Go)         | `boolean`                                              |          | Whether text is 3D per character.                    |
| `visible` (TypeScript, Java, Python, Rust, C++) · `Visible` (C#, Go)                           | `boolean`                                              |          | Whether the layer is visible.                        |
| `was_three_d` (TypeScript, Java, Python, Rust, C++) · `Was_three_d` (C#, Go)                   | `boolean`                                              |          | Whether the layer was 3D (before conversion).        |

## AeLayerType {#AeLayerType}

An After Effects layer type (the `layer_type` values of a project database).

One of `"Composition"`, `"Shape"`, `"Text"`, `"NullLayer"`, `"Adjustment"`, `"Camera"`, `"Light"`, `"Solid"`, `"Placeholder"`, `"Image"`, `"Video"`, `"Sequence"`, `"3D"`, `"Audio"`, `"Vector"`, `"Script"`, `"JSON"`, `"mgJSON"`, `"CSV"`, `"TXT"`.

## AeLiveSnapshot {#AeLiveSnapshot}

The rows of a live After Effects extraction (a project database).

| Name                                                                           | Type                                                           | Required | Description                             |
| ------------------------------------------------------------------------------ | -------------------------------------------------------------- | -------- | --------------------------------------- |
| `compositions` (TypeScript, Java, Python, Rust, C++) · `Compositions` (C#, Go) | [AeCompositionRow](/reference/sdk/models/a#AeCompositionRow)[] |          | The `compositions` rows.                |
| `effects` (TypeScript, Java, Python, Rust, C++) · `Effects` (C#, Go)           | [AeEffectRow](/reference/sdk/models/a#AeEffectRow)[]           |          | The `effects` rows.                     |
| `keyframes` (TypeScript, Java, Python, Rust, C++) · `Keyframes` (C#, Go)       | [AeKeyframeRow](/reference/sdk/models/a#AeKeyframeRow)[]       |          | The `keyframes` rows.                   |
| `layers` (TypeScript, Java, Python, Rust, C++) · `Layers` (C#, Go)             | [AeLayerRow](/reference/sdk/models/a#AeLayerRow)[]             |          | The `layers` rows, in extraction order. |
| `markers` (TypeScript, Java, Python, Rust, C++) · `Markers` (C#, Go)           | [AeMarkerRow](/reference/sdk/models/a#AeMarkerRow)[]           |          | The `markers` rows.                     |
| `shape` (TypeScript, Java, Python, Rust, C++) · `Shape` (C#, Go)               | [AeShapeRow](/reference/sdk/models/a#AeShapeRow)[]             |          | The `shape` rows.                       |
| `solid` (TypeScript, Java, Python, Rust, C++) · `Solid` (C#, Go)               | [AeSolidRow](/reference/sdk/models/a#AeSolidRow)[]             |          | The `solid` rows.                       |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)                 | [AeTextRow](/reference/sdk/models/a#AeTextRow)[]               |          | The `text` rows.                        |

## AeMarker {#AeMarker}

A layer or composition marker.

| Name                                                                 | Type               | Required | Description                                                                 |
| -------------------------------------------------------------------- | ------------------ | -------- | --------------------------------------------------------------------------- |
| `comment` (TypeScript, Java, Python, Rust, C++) · `Comment` (C#, Go) | `string`           |          | The marker comment.                                                         |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)       | `string` \| `null` |          | The marker kind, when known (`origin`, `layer`, `group`, `ignore`, `bool`). |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)       | `number`           |          | The composition time in milliseconds.                                       |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go)     | `string` \| `null` |          | The classified marker value, when known.                                    |

## AeMarkerRow {#AeMarkerRow}

A `markers` row of a live After Effects extraction.

| Name                                                                   | Type                | Required | Description                        |
| ---------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------- |
| `comment` (TypeScript, Java, Python, Rust, C++) · `Comment` (C#, Go)   | `string`            |          | The comment field of AeMarkerRow.  |
| `comp_id` (TypeScript, Java, Python, Rust, C++) · `Comp_id` (C#, Go)   | `integer` \| `null` |          | The comp_id field of AeMarkerRow.  |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)             | `integer`           |          | The id field of AeMarkerRow.       |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)         | `string`            |          | The kind field of AeMarkerRow.     |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go) | `integer` \| `null` |          | The layer_id field of AeMarkerRow. |
| `time_ms` (TypeScript, Java, Python, Rust, C++) · `Time_ms` (C#, Go)   | `number`            |          | The time_ms field of AeMarkerRow.  |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go)       | `string` \| `null`  |          | The value field of AeMarkerRow.    |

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

| Name                                                                                                       | Type                | Required | Description                                                                                                                           |
| ---------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `customEasing` (TypeScript, Java, Python) · `CustomEasing` (C#, Go) · `custom_easing` (Rust, C++)          | `boolean` \| `null` |          | Whether segments keep their exact After Effects curve (`true` by default); `false` uses the named easing instead (linear when none).  |
| `easingIntensity` (TypeScript, Java, Python) · `EasingIntensity` (C#, Go) · `easing_intensity` (Rust, C++) | `number` \| `null`  |          | The intensity of custom (bezier) easings; [`AE_EASING_INTENSITY`] by default. `1` keeps the exact speed/influence cubic-bezier curve. |
| `projectRoot` (TypeScript, Java, Python) · `ProjectRoot` (C#, Go) · `project_root` (Rust, C++)             | `string` \| `null`  |          | The project root used to turn absolute footage paths into relative ones.                                                              |

## AeProject {#AeProject}

An After Effects project in storyboard units.

| Name                                                                                                          | Type                                       | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | -------------------------------------------------------------------- |
| `bitDepth` (TypeScript, Java, Python) · `BitDepth` (C#, Go) · `bit_depth` (Rust, C++)                         | `integer`                                  |          | Bits per channel (8, 16 or 32).                                      |
| `expressionEngine` (TypeScript, Java, Python) · `ExpressionEngine` (C#, Go) · `expression_engine` (Rust, C++) | `string`                                   |          | The expression engine (`javascript-1.0`/`extendscript`), when known. |
| `items` (TypeScript, Java, Python, Rust, C++) · `Items` (C#, Go)                                              | [AeItem](/reference/sdk/models/a#AeItem)[] | yes      | Every item, depth-first; folders, compositions and footage.          |

## AeReport {#AeReport}

What a document conversion or write would change or drop.

| Name                                                                         | Type                                                   | Required | Description                                                       |
| ---------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `categories` (TypeScript, Java, Python, Rust, C++) · `Categories` (C#, Go)   | map<string, `integer`>                                 |          | Loss counts by category.                                          |
| `limitations` (TypeScript, Java, Python, Rust, C++) · `Limitations` (C#, Go) | `string`[]                                             |          | Standing limitations of the writer (not losses of this document). |
| `losses` (TypeScript, Java, Python, Rust, C++) · `Losses` (C#, Go)           | [AeReportLoss](/reference/sdk/models/a#AeReportLoss)[] |          | Every loss in discovery order.                                    |
| `lossless` (TypeScript, Java, Python, Rust, C++) · `Lossless` (C#, Go)       | `boolean`                                              | yes      | True when there are no losses.                                    |
| `total` (TypeScript, Java, Python, Rust, C++) · `Total` (C#, Go)             | `integer`                                              | yes      | The total number of losses.                                       |

## AeReportLoss {#AeReportLoss}

One loss or limitation in an [`AeReport`].

| Name                                                                   | Type     | Required | Description                                               |
| ---------------------------------------------------------------------- | -------- | -------- | --------------------------------------------------------- |
| `category` (TypeScript, Java, Python, Rust, C++) · `Category` (C#, Go) | `string` | yes      | A stable short category (`pad-byte`, `opaque-list`, ...). |
| `detail` (TypeScript, Java, Python, Rust, C++) · `Detail` (C#, Go)     | `string` | yes      | A human-readable detail.                                  |

## AeShape {#AeShape}

A shape geometry item with its paint details.

| Name                                                                                                     | Type               | Required | Description                                                    |
| -------------------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------- |
| `dashGap` (TypeScript, Java, Python) · `DashGap` (C#, Go) · `dash_gap` (Rust, C++)                       | `number` \| `null` |          | The dashGap field of AeShape.                                  |
| `dashOffset` (TypeScript, Java, Python) · `DashOffset` (C#, Go) · `dash_offset` (Rust, C++)              | `number` \| `null` |          | The dashOffset field of AeShape.                               |
| `dashSpacing` (TypeScript, Java, Python) · `DashSpacing` (C#, Go) · `dash_spacing` (Rust, C++)           | `number` \| `null` |          | The dashSpacing field of AeShape.                              |
| `fillColor` (TypeScript, Java, Python) · `FillColor` (C#, Go) · `fill_color` (Rust, C++)                 | `string` \| `null` |          | The fill color (`#rrggbb`), when read from the vector paint.   |
| `fillComposite` (TypeScript, Java, Python) · `FillComposite` (C#, Go) · `fill_composite` (Rust, C++)     | `string` \| `null` |          | The fillComposite field of AeShape.                            |
| `hasDash` (TypeScript, Java, Python) · `HasDash` (C#, Go) · `has_dash` (Rust, C++)                       | `boolean`          |          | The hasDash field of AeShape.                                  |
| `hasFill` (TypeScript, Java, Python) · `HasFill` (C#, Go) · `has_fill` (Rust, C++)                       | `boolean`          |          | The hasFill field of AeShape.                                  |
| `hasStroke` (TypeScript, Java, Python) · `HasStroke` (C#, Go) · `has_stroke` (Rust, C++)                 | `boolean`          |          | The hasStroke field of AeShape.                                |
| `innerRadius` (TypeScript, Java, Python) · `InnerRadius` (C#, Go) · `inner_radius` (Rust, C++)           | `number` \| `null` |          | The innerRadius field of AeShape.                              |
| `innerRoundness` (TypeScript, Java, Python) · `InnerRoundness` (C#, Go) · `inner_roundness` (Rust, C++)  | `number` \| `null` |          | The innerRoundness field of AeShape.                           |
| `lineCap` (TypeScript, Java, Python) · `LineCap` (C#, Go) · `line_cap` (Rust, C++)                       | `string` \| `null` |          | The lineCap field of AeShape.                                  |
| `lineJoin` (TypeScript, Java, Python) · `LineJoin` (C#, Go) · `line_join` (Rust, C++)                    | `string` \| `null` |          | The lineJoin field of AeShape.                                 |
| `lineMiterLimit` (TypeScript, Java, Python) · `LineMiterLimit` (C#, Go) · `line_miter_limit` (Rust, C++) | `number` \| `null` |          | The lineMiterLimit field of AeShape.                           |
| `outerRadius` (TypeScript, Java, Python) · `OuterRadius` (C#, Go) · `outer_radius` (Rust, C++)           | `number` \| `null` |          | The outerRadius field of AeShape.                              |
| `outerRoundness` (TypeScript, Java, Python) · `OuterRoundness` (C#, Go) · `outer_roundness` (Rust, C++)  | `number` \| `null` |          | The outerRoundness field of AeShape.                           |
| `polyPoints` (TypeScript, Java, Python) · `PolyPoints` (C#, Go) · `poly_points` (Rust, C++)              | `number` \| `null` |          | The polyPoints field of AeShape.                               |
| `posOffsetX` (TypeScript, Java, Python) · `PosOffsetX` (C#, Go) · `pos_offset_x` (Rust, C++)             | `number` \| `null` |          | The posOffsetX field of AeShape.                               |
| `posOffsetY` (TypeScript, Java, Python) · `PosOffsetY` (C#, Go) · `pos_offset_y` (Rust, C++)             | `number` \| `null` |          | The posOffsetY field of AeShape.                               |
| `rectRoundness` (TypeScript, Java, Python) · `RectRoundness` (C#, Go) · `rect_roundness` (Rust, C++)     | `number` \| `null` |          | The rectRoundness field of AeShape.                            |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                   | `number` \| `null` |          | The rotation field of AeShape.                                 |
| `shapeSizeX` (TypeScript, Java, Python) · `ShapeSizeX` (C#, Go) · `shape_size_x` (Rust, C++)             | `number` \| `null` |          | The shapeSizeX field of AeShape.                               |
| `shapeSizeY` (TypeScript, Java, Python) · `ShapeSizeY` (C#, Go) · `shape_size_y` (Rust, C++)             | `number` \| `null` |          | The shapeSizeY field of AeShape.                               |
| `shapeType` (TypeScript, Java, Python) · `ShapeType` (C#, Go) · `shape_type` (Rust, C++)                 | `string`           |          | The geometry kind (`rect`, `ellipse`, `star`, `path`).         |
| `skew` (TypeScript, Java, Python, Rust, C++) · `Skew` (C#, Go)                                           | `number` \| `null` |          | The skew field of AeShape.                                     |
| `skewAxis` (TypeScript, Java, Python) · `SkewAxis` (C#, Go) · `skew_axis` (Rust, C++)                    | `number` \| `null` |          | The skewAxis field of AeShape.                                 |
| `strokeColor` (TypeScript, Java, Python) · `StrokeColor` (C#, Go) · `stroke_color` (Rust, C++)           | `string` \| `null` |          | The stroke color (`#rrggbb`), when read from the vector paint. |
| `strokeWidth` (TypeScript, Java, Python) · `StrokeWidth` (C#, Go) · `stroke_width` (Rust, C++)           | `number` \| `null` |          | The strokeWidth field of AeShape.                              |
| `verticesJson` (TypeScript, Java, Python) · `VerticesJson` (C#, Go) · `vertices_json` (Rust, C++)        | `string` \| `null` |          | The verticesJson field of AeShape.                             |

## AeShapeRow {#AeShapeRow}

A `shape` row of a live After Effects extraction.

| Name                                                                                   | Type               | Required | Description                               |
| -------------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------------- |
| `dash_gap` (TypeScript, Java, Python, Rust, C++) · `Dash_gap` (C#, Go)                 | `number` \| `null` |          | The dash_gap field of AeShapeRow.         |
| `dash_offset` (TypeScript, Java, Python, Rust, C++) · `Dash_offset` (C#, Go)           | `number` \| `null` |          | The dash_offset field of AeShapeRow.      |
| `dash_spacing` (TypeScript, Java, Python, Rust, C++) · `Dash_spacing` (C#, Go)         | `number` \| `null` |          | The dash_spacing field of AeShapeRow.     |
| `fill_composite` (TypeScript, Java, Python, Rust, C++) · `Fill_composite` (C#, Go)     | `string` \| `null` |          | The fill_composite field of AeShapeRow.   |
| `has_dash` (TypeScript, Java, Python, Rust, C++) · `Has_dash` (C#, Go)                 | `boolean`          |          | The has_dash field of AeShapeRow.         |
| `has_fill` (TypeScript, Java, Python, Rust, C++) · `Has_fill` (C#, Go)                 | `boolean`          |          | The has_fill field of AeShapeRow.         |
| `has_stroke` (TypeScript, Java, Python, Rust, C++) · `Has_stroke` (C#, Go)             | `boolean`          |          | The has_stroke field of AeShapeRow.       |
| `inner_radius` (TypeScript, Java, Python, Rust, C++) · `Inner_radius` (C#, Go)         | `number` \| `null` |          | The inner_radius field of AeShapeRow.     |
| `inner_roundness` (TypeScript, Java, Python, Rust, C++) · `Inner_roundness` (C#, Go)   | `number` \| `null` |          | The inner_roundness field of AeShapeRow.  |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)                 | `integer`          |          | The layer_id field of AeShapeRow.         |
| `line_cap` (TypeScript, Java, Python, Rust, C++) · `Line_cap` (C#, Go)                 | `string` \| `null` |          | The line_cap field of AeShapeRow.         |
| `line_join` (TypeScript, Java, Python, Rust, C++) · `Line_join` (C#, Go)               | `string` \| `null` |          | The line_join field of AeShapeRow.        |
| `line_miter_limit` (TypeScript, Java, Python, Rust, C++) · `Line_miter_limit` (C#, Go) | `number` \| `null` |          | The line_miter_limit field of AeShapeRow. |
| `outer_radius` (TypeScript, Java, Python, Rust, C++) · `Outer_radius` (C#, Go)         | `number` \| `null` |          | The outer_radius field of AeShapeRow.     |
| `outer_roundness` (TypeScript, Java, Python, Rust, C++) · `Outer_roundness` (C#, Go)   | `number` \| `null` |          | The outer_roundness field of AeShapeRow.  |
| `poly_points` (TypeScript, Java, Python, Rust, C++) · `Poly_points` (C#, Go)           | `number` \| `null` |          | The poly_points field of AeShapeRow.      |
| `pos_offset_x` (TypeScript, Java, Python, Rust, C++) · `Pos_offset_x` (C#, Go)         | `number` \| `null` |          | The pos_offset_x field of AeShapeRow.     |
| `pos_offset_y` (TypeScript, Java, Python, Rust, C++) · `Pos_offset_y` (C#, Go)         | `number` \| `null` |          | The pos_offset_y field of AeShapeRow.     |
| `rect_roundness` (TypeScript, Java, Python, Rust, C++) · `Rect_roundness` (C#, Go)     | `number` \| `null` |          | The rect_roundness field of AeShapeRow.   |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go)                 | `number` \| `null` |          | The rotation field of AeShapeRow.         |
| `shape_size_x` (TypeScript, Java, Python, Rust, C++) · `Shape_size_x` (C#, Go)         | `number` \| `null` |          | The shape_size_x field of AeShapeRow.     |
| `shape_size_y` (TypeScript, Java, Python, Rust, C++) · `Shape_size_y` (C#, Go)         | `number` \| `null` |          | The shape_size_y field of AeShapeRow.     |
| `shape_type` (TypeScript, Java, Python, Rust, C++) · `Shape_type` (C#, Go)             | `string`           |          | The shape_type field of AeShapeRow.       |
| `skew` (TypeScript, Java, Python, Rust, C++) · `Skew` (C#, Go)                         | `number` \| `null` |          | The skew field of AeShapeRow.             |
| `skew_axis` (TypeScript, Java, Python, Rust, C++) · `Skew_axis` (C#, Go)               | `number` \| `null` |          | The skew_axis field of AeShapeRow.        |
| `stroke_width` (TypeScript, Java, Python, Rust, C++) · `Stroke_width` (C#, Go)         | `number` \| `null` |          | The stroke_width field of AeShapeRow.     |
| `vertices_json` (TypeScript, Java, Python, Rust, C++) · `Vertices_json` (C#, Go)       | `string` \| `null` |          | The vertices_json field of AeShapeRow.    |

## AeSolid {#AeSolid}

A solid layer's source details.

| Name                                                                                              | Type      | Required | Description                        |
| ------------------------------------------------------------------------------------------------- | --------- | -------- | ---------------------------------- |
| `bitmapHeight` (TypeScript, Java, Python) · `BitmapHeight` (C#, Go) · `bitmap_height` (Rust, C++) | `integer` |          | The bitmapHeight field of AeSolid. |
| `bitmapWidth` (TypeScript, Java, Python) · `BitmapWidth` (C#, Go) · `bitmap_width` (Rust, C++)    | `integer` |          | The bitmapWidth field of AeSolid.  |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                                  | `string`  |          | The solid color (`#rrggbb`).       |
| `hide` (TypeScript, Java, Python, Rust, C++) · `Hide` (C#, Go)                                    | `boolean` |          | The hide field of AeSolid.         |

## AeSolidRow {#AeSolidRow}

A `solid` row of a live After Effects extraction.

| Name                                                                             | Type      | Required | Description                            |
| -------------------------------------------------------------------------------- | --------- | -------- | -------------------------------------- |
| `bitmap_height` (TypeScript, Java, Python, Rust, C++) · `Bitmap_height` (C#, Go) | `integer` |          | The bitmap_height field of AeSolidRow. |
| `bitmap_width` (TypeScript, Java, Python, Rust, C++) · `Bitmap_width` (C#, Go)   | `integer` |          | The bitmap_width field of AeSolidRow.  |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                 | `string`  |          | The color field of AeSolidRow.         |
| `hide` (TypeScript, Java, Python, Rust, C++) · `Hide` (C#, Go)                   | `boolean` |          | The hide field of AeSolidRow.          |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)           | `integer` |          | The layer_id field of AeSolidRow.      |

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

## AeText {#AeText}

A text layer's document details.

| Name                                                                                                       | Type               | Required | Description                          |
| ---------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------ |
| `allCaps` (TypeScript, Java, Python) · `AllCaps` (C#, Go) · `all_caps` (Rust, C++)                         | `boolean`          |          | The allCaps field of AeText.         |
| `baselineLocs` (TypeScript, Java, Python) · `BaselineLocs` (C#, Go) · `baseline_locs` (Rust, C++)          | `string` \| `null` |          | The baselineLocs field of AeText.    |
| `baselineShift` (TypeScript, Java, Python) · `BaselineShift` (C#, Go) · `baseline_shift` (Rust, C++)       | `number` \| `null` |          | The baselineShift field of AeText.   |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                                           | `string` \| `null` |          | The color field of AeText.           |
| `fontFamily` (TypeScript, Java, Python) · `FontFamily` (C#, Go) · `font_family` (Rust, C++)                | `string` \| `null` |          | The fontFamily field of AeText.      |
| `fontLocation` (TypeScript, Java, Python) · `FontLocation` (C#, Go) · `font_location` (Rust, C++)          | `string` \| `null` |          | The fontLocation field of AeText.    |
| `fontName` (TypeScript, Java, Python) · `FontName` (C#, Go) · `font_name` (Rust, C++)                      | `string` \| `null` |          | The fontName field of AeText.        |
| `fontSize` (TypeScript, Java, Python) · `FontSize` (C#, Go) · `font_size` (Rust, C++)                      | `number` \| `null` |          | The fontSize field of AeText.        |
| `fontStyle` (TypeScript, Java, Python) · `FontStyle` (C#, Go) · `font_style` (Rust, C++)                   | `string` \| `null` |          | The fontStyle field of AeText.       |
| `hasColorFill` (TypeScript, Java, Python) · `HasColorFill` (C#, Go) · `has_color_fill` (Rust, C++)         | `boolean`          |          | The hasColorFill field of AeText.    |
| `hasStroke` (TypeScript, Java, Python) · `HasStroke` (C#, Go) · `has_stroke` (Rust, C++)                   | `boolean`          |          | The hasStroke field of AeText.       |
| `horizontal` (TypeScript, Java, Python, Rust, C++) · `Horizontal` (C#, Go)                                 | `boolean`          |          | The horizontal field of AeText.      |
| `input` (TypeScript, Java, Python, Rust, C++) · `Input` (C#, Go)                                           | `string`           |          | The input field of AeText.           |
| `lineHeight` (TypeScript, Java, Python) · `LineHeight` (C#, Go) · `line_height` (Rust, C++)                | `number` \| `null` |          | The lineHeight field of AeText.      |
| `scaleX` (TypeScript, Java, Python) · `ScaleX` (C#, Go) · `scale_x` (Rust, C++)                            | `number` \| `null` |          | The scaleX field of AeText.          |
| `scaleY` (TypeScript, Java, Python) · `ScaleY` (C#, Go) · `scale_y` (Rust, C++)                            | `number` \| `null` |          | The scaleY field of AeText.          |
| `strokeColor` (TypeScript, Java, Python) · `StrokeColor` (C#, Go) · `stroke_color` (Rust, C++)             | `string` \| `null` |          | The strokeColor field of AeText.     |
| `strokeThickness` (TypeScript, Java, Python) · `StrokeThickness` (C#, Go) · `stroke_thickness` (Rust, C++) | `number` \| `null` |          | The strokeThickness field of AeText. |
| `tracking` (TypeScript, Java, Python, Rust, C++) · `Tracking` (C#, Go)                                     | `number` \| `null` |          | The tracking field of AeText.        |
| `tsume` (TypeScript, Java, Python, Rust, C++) · `Tsume` (C#, Go)                                           | `number` \| `null` |          | The tsume field of AeText.           |

## AeTextRow {#AeTextRow}

A `text` row of a live After Effects extraction.

| Name                                                                                   | Type               | Required | Description                              |
| -------------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------------------------- |
| `all_caps` (TypeScript, Java, Python, Rust, C++) · `All_caps` (C#, Go)                 | `boolean`          |          | The all_caps field of AeTextRow.         |
| `baseline_locs` (TypeScript, Java, Python, Rust, C++) · `Baseline_locs` (C#, Go)       | `string` \| `null` |          | The baseline_locs field of AeTextRow.    |
| `baseline_shift` (TypeScript, Java, Python, Rust, C++) · `Baseline_shift` (C#, Go)     | `number` \| `null` |          | The baseline_shift field of AeTextRow.   |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                       | `string` \| `null` |          | The color field of AeTextRow.            |
| `font_family` (TypeScript, Java, Python, Rust, C++) · `Font_family` (C#, Go)           | `string` \| `null` |          | The font_family field of AeTextRow.      |
| `font_location` (TypeScript, Java, Python, Rust, C++) · `Font_location` (C#, Go)       | `string` \| `null` |          | The font_location field of AeTextRow.    |
| `font_name` (TypeScript, Java, Python, Rust, C++) · `Font_name` (C#, Go)               | `string` \| `null` |          | The font_name field of AeTextRow.        |
| `font_size` (TypeScript, Java, Python, Rust, C++) · `Font_size` (C#, Go)               | `number` \| `null` |          | The font_size field of AeTextRow.        |
| `font_style` (TypeScript, Java, Python, Rust, C++) · `Font_style` (C#, Go)             | `string` \| `null` |          | The font_style field of AeTextRow.       |
| `has_color_fill` (TypeScript, Java, Python, Rust, C++) · `Has_color_fill` (C#, Go)     | `boolean`          |          | The has_color_fill field of AeTextRow.   |
| `has_stroke` (TypeScript, Java, Python, Rust, C++) · `Has_stroke` (C#, Go)             | `boolean`          |          | The has_stroke field of AeTextRow.       |
| `horizontal` (TypeScript, Java, Python, Rust, C++) · `Horizontal` (C#, Go)             | `boolean`          |          | The horizontal field of AeTextRow.       |
| `input` (TypeScript, Java, Python, Rust, C++) · `Input` (C#, Go)                       | `string`           |          | The input field of AeTextRow.            |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)                 | `integer`          |          | The layer_id field of AeTextRow.         |
| `line_height` (TypeScript, Java, Python, Rust, C++) · `Line_height` (C#, Go)           | `number` \| `null` |          | The line_height field of AeTextRow.      |
| `scale_x` (TypeScript, Java, Python, Rust, C++) · `Scale_x` (C#, Go)                   | `number` \| `null` |          | The scale_x field of AeTextRow.          |
| `scale_y` (TypeScript, Java, Python, Rust, C++) · `Scale_y` (C#, Go)                   | `number` \| `null` |          | The scale_y field of AeTextRow.          |
| `stroke_color` (TypeScript, Java, Python, Rust, C++) · `Stroke_color` (C#, Go)         | `string` \| `null` |          | The stroke_color field of AeTextRow.     |
| `stroke_thickness` (TypeScript, Java, Python, Rust, C++) · `Stroke_thickness` (C#, Go) | `number` \| `null` |          | The stroke_thickness field of AeTextRow. |
| `tracking` (TypeScript, Java, Python, Rust, C++) · `Tracking` (C#, Go)                 | `number` \| `null` |          | The tracking field of AeTextRow.         |
| `tsume` (TypeScript, Java, Python, Rust, C++) · `Tsume` (C#, Go)                       | `number` \| `null` |          | The tsume field of AeTextRow.            |

## AeWriteDocumentRequest {#AeWriteDocumentRequest}

`AfterEffects.writeAep` / `AfterEffects.writeAepx`: serialise a document.

| Name                                                                                           | Type                                             | Required | Description                                                       |
| ---------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ----------------------------------------------------------------- |
| `allowLosses` (TypeScript, Java, Python) · `AllowLosses` (C#, Go) · `allow_losses` (Rust, C++) | `boolean`                                        |          | Write even when the target format reports losses (default false). |
| `document` (TypeScript, Java, Python, Rust, C++) · `Document` (C#, Go)                         | [AeDocument](/reference/sdk/models/a#AeDocument) | yes      | The document to serialise.                                        |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string` \| `null`                               |          | Optional file path to write the bytes to as well.                 |

## AeWriteResult {#AeWriteResult}

The result of writing an [`AeDocument`].

| Name                                                               | Type                                         | Required | Description                                             |
| ------------------------------------------------------------------ | -------------------------------------------- | -------- | ------------------------------------------------------- |
| `bytes` (TypeScript, Java, Python, Rust, C++) · `Bytes` (C#, Go)   | `integer`[]                                  |          | The written bytes.                                      |
| `report` (TypeScript, Java, Python, Rust, C++) · `Report` (C#, Go) | [AeReport](/reference/sdk/models/a#AeReport) | yes      | What the write changed, dropped or could not represent. |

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
