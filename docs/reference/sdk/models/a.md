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

## AeAdobeCache {#AeAdobeCache}

Adobe After Effects disk-cache settings/data stored with a project.

| Name                                                                     | Type                                                             | Required | Description                                                                 |
| ------------------------------------------------------------------------ | ---------------------------------------------------------------- | -------- | --------------------------------------------------------------------------- |
| `directory` (TypeScript, Java, Python, Rust, C++) · `Directory` (C#, Go) | `string` \| `null`                                               |          | The cache directory, when the project records one.                          |
| `frames` (TypeScript, Java, Python, Rust, C++) · `Frames` (C#, Go)       | [AeAdobeCacheFrame](/reference/sdk/models/a#AeAdobeCacheFrame)[] |          | Explicit composition-frame cache entries (full-resolution complete frames). |

## AeAdobeCacheFrame {#AeAdobeCacheFrame}

One cached composition frame reference stored with a project.

| Name                                                                         | Type                | Required | Description                                                                  |
| ---------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------- |
| `composition` (TypeScript, Java, Python, Rust, C++) · `Composition` (C#, Go) | `string` \| `null`  |          | The composition name (or id as text).                                        |
| `file` (TypeScript, Java, Python, Rust, C++) · `File` (C#, Go)               | `string`            |          | Cache file name or path (relative to the cache directory when not absolute). |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)           | `integer` \| `null` |          | Full-resolution height, when pinned.                                         |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)               | `number` \| `null`  |          | Frame time in milliseconds.                                                  |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)             | `integer` \| `null` |          | Full-resolution width, when pinned.                                          |

## AeBakeFilter {#AeBakeFilter}

Fine-grained import/export selection for After Effects baking.

| Name                                                                                                              | Type       | Required | Description                                                                     |
| ----------------------------------------------------------------------------------------------------------------- | ---------- | -------- | ------------------------------------------------------------------------------- |
| `compositions` (TypeScript, Java, Python, Rust, C++) · `Compositions` (C#, Go)                                    | `string`[] |          | Composition names/patterns to include (empty includes all).                     |
| `dimensions` (TypeScript, Java, Python, Rust, C++) · `Dimensions` (C#, Go)                                        | `string`[] |          | Vector axes/dimensions to include (`x`, `y`, `z`; empty includes all).          |
| `excludeChannels` (TypeScript, Java, Python) · `ExcludeChannels` (C#, Go) · `exclude_channels` (Rust, C++)        | `string`[] |          | Channel/property names to exclude.                                              |
| `excludeEffects` (TypeScript, Java, Python) · `ExcludeEffects` (C#, Go) · `exclude_effects` (Rust, C++)           | `string`[] |          | Effect match/display names or effect types to exclude.                          |
| `excludeLayerTypes` (TypeScript, Java, Python) · `ExcludeLayerTypes` (C#, Go) · `exclude_layer_types` (Rust, C++) | `string`[] |          | Layer types to exclude.                                                         |
| `excludeLayers` (TypeScript, Java, Python) · `ExcludeLayers` (C#, Go) · `exclude_layers` (Rust, C++)              | `string`[] |          | Layer names/patterns to exclude.                                                |
| `excludeOsbLayers` (TypeScript, Java, Python) · `ExcludeOsbLayers` (C#, Go) · `exclude_osb_layers` (Rust, C++)    | `string`[] |          | Storyboard layer identifiers to exclude.                                        |
| `includeChannels` (TypeScript, Java, Python) · `IncludeChannels` (C#, Go) · `include_channels` (Rust, C++)        | `string`[] |          | Channel/property names to include (e.g. `position`, `opacity`).                 |
| `includeEffects` (TypeScript, Java, Python) · `IncludeEffects` (C#, Go) · `include_effects` (Rust, C++)           | `string`[] |          | Effect match/display names or effect types to include (empty includes all).     |
| `includeLayerTypes` (TypeScript, Java, Python) · `IncludeLayerTypes` (C#, Go) · `include_layer_types` (Rust, C++) | `string`[] |          | Layer types to include (`shape`, `text`, `image`, `solid`, `composition`, ...). |
| `includeLayers` (TypeScript, Java, Python) · `IncludeLayers` (C#, Go) · `include_layers` (Rust, C++)              | `string`[] |          | Layer names/patterns (`*`/`?` wildcards; `id:<n>` / `ae:<n>` ids).              |
| `includeOsbLayers` (TypeScript, Java, Python) · `IncludeOsbLayers` (C#, Go) · `include_osb_layers` (Rust, C++)    | `string`[] |          | Storyboard layer identifiers (`Background`, `Foreground`, ...) to include.      |

## AeBakeReport {#AeBakeReport}

Details collected while baking an AE project into a storyboard.

| Name                                                                                                                   | Type       | Required | Description                                                                            |
| ---------------------------------------------------------------------------------------------------------------------- | ---------- | -------- | -------------------------------------------------------------------------------------- |
| `animations` (TypeScript, Java, Python, Rust, C++) · `Animations` (C#, Go)                                             | `string`[] |          | Automatically baked animation base storyboard paths (unique).                          |
| `bakedFrames` (TypeScript, Java, Python) · `BakedFrames` (C#, Go) · `baked_frames` (Rust, C++)                         | `integer`  |          | Number of generated automatic animation frame images.                                  |
| `cacheHits` (TypeScript, Java, Python) · `CacheHits` (C#, Go) · `cache_hits` (Rust, C++)                               | `integer`  |          | Textures/frames served from the disk or memory cache.                                  |
| `cacheWrites` (TypeScript, Java, Python) · `CacheWrites` (C#, Go) · `cache_writes` (Rust, C++)                         | `integer`  |          | Textures/frames written to the cache.                                                  |
| `markers` (TypeScript, Java, Python, Rust, C++) · `Markers` (C#, Go)                                                   | `string`[] |          | Layer markers mapped to loop/trigger groups.                                           |
| `notes` (TypeScript, Java, Python, Rust, C++) · `Notes` (C#, Go)                                                       | `string`[] |          | Resolved backend, adapter and resource notes.                                          |
| `parentLoops` (TypeScript, Java, Python) · `ParentLoops` (C#, Go) · `parent_loops` (Rust, C++)                         | `string`[] |          | Parenting cycles that were broken during flattening.                                   |
| `precompositionLoops` (TypeScript, Java, Python) · `PrecompositionLoops` (C#, Go) · `precomposition_loops` (Rust, C++) | `string`[] |          | Precomposition cycles that were skipped.                                               |
| `skipped` (TypeScript, Java, Python, Rust, C++) · `Skipped` (C#, Go)                                                   | `string`[] |          | Features skipped by the active backend or options (e.g. GPU-only effects in CPU mode). |
| `textures` (TypeScript, Java, Python, Rust, C++) · `Textures` (C#, Go)                                                 | `string`[] |          | Generated texture storyboard paths (unique).                                           |
| `timeRemaps` (TypeScript, Java, Python) · `TimeRemaps` (C#, Go) · `time_remaps` (Rust, C++)                            | `string`[] |          | Time remaps that were resampled.                                                       |
| `unsupported` (TypeScript, Java, Python, Rust, C++) · `Unsupported` (C#, Go)                                           | `string`[] |          | Unsupported features or renderer errors (reported, not fatal).                         |

## AeBakeResult {#AeBakeResult}

The result of `ImportPlan.bakeAeProject`: the storyboard plus the bake report.

| Name                                                                       | Type                                                 | Required | Description                                                         |
| -------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------------------------------------- |
| `report` (TypeScript, Java, Python, Rust, C++) · `Report` (C#, Go)         | [AeBakeReport](/reference/sdk/models/a#AeBakeReport) | yes      | Generated textures, unsupported features, loops and mapped markers. |
| `storyboard` (TypeScript, Java, Python, Rust, C++) · `Storyboard` (C#, Go) | [Storyboard](/reference/sdk/models/s#Storyboard)     | yes      | The baked storyboard.                                               |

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

## AeCamera {#AeCamera}

A normalized camera layer's properties.

| Name                                                                                                        | Type               | Required | Description                               |
| ----------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------------- |
| `aperture` (TypeScript, Java, Python, Rust, C++) · `Aperture` (C#, Go)                                      | `number` \| `null` |          | The aperture in pixels.                   |
| `autoFocus` (TypeScript, Java, Python) · `AutoFocus` (C#, Go) · `auto_focus` (Rust, C++)                    | `boolean`          |          | Whether the camera auto-focuses.          |
| `blurLevel` (TypeScript, Java, Python) · `BlurLevel` (C#, Go) · `blur_level` (Rust, C++)                    | `number` \| `null` |          | The depth-of-field blur level in percent. |
| `depthOfField` (TypeScript, Java, Python) · `DepthOfField` (C#, Go) · `depth_of_field` (Rust, C++)          | `boolean`          |          | Whether depth of field is enabled.        |
| `focusDistance` (TypeScript, Java, Python) · `FocusDistance` (C#, Go) · `focus_distance` (Rust, C++)        | `number` \| `null` |          | The focus distance in pixels.             |
| `orientation` (TypeScript, Java, Python, Rust, C++) · `Orientation` (C#, Go)                                | `object` \| `null` |          | The orientation `[x, y, z]` in degrees.   |
| `pointOfInterest` (TypeScript, Java, Python) · `PointOfInterest` (C#, Go) · `point_of_interest` (Rust, C++) | `object` \| `null` |          | The point of interest `[x, y, z]`.        |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go)                                      | `object` \| `null` |          | The position `[x, y, z]`.                 |
| `properties` (TypeScript, Java, Python, Rust, C++) · `Properties` (C#, Go)                                  | `object` \| `null` |          | Any remaining properties.                 |
| `zoom` (TypeScript, Java, Python, Rust, C++) · `Zoom` (C#, Go)                                              | `number` \| `null` |          | The zoom in pixels.                       |

## AeCameraRow {#AeCameraRow}

A `cameras` row of a live After Effects extraction.

| Name                                                                                     | Type               | Required | Description                                    |
| ---------------------------------------------------------------------------------------- | ------------------ | -------- | ---------------------------------------------- |
| `aperture` (TypeScript, Java, Python, Rust, C++) · `Aperture` (C#, Go)                   | `number` \| `null` |          | The aperture in pixels.                        |
| `auto_focus` (TypeScript, Java, Python, Rust, C++) · `Auto_focus` (C#, Go)               | `boolean`          |          | Whether the camera auto-focuses.               |
| `blur_level` (TypeScript, Java, Python, Rust, C++) · `Blur_level` (C#, Go)               | `number` \| `null` |          | The depth-of-field blur level in percent.      |
| `depth_of_field` (TypeScript, Java, Python, Rust, C++) · `Depth_of_field` (C#, Go)       | `boolean`          |          | Whether depth of field is enabled.             |
| `focus_distance` (TypeScript, Java, Python, Rust, C++) · `Focus_distance` (C#, Go)       | `number` \| `null` |          | The focus distance in pixels.                  |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)                   | `integer`          |          | The layer row id.                              |
| `orientation` (TypeScript, Java, Python, Rust, C++) · `Orientation` (C#, Go)             | `string` \| `null` |          | The orientation (`[x, y, z]` degrees) as JSON. |
| `point_of_interest` (TypeScript, Java, Python, Rust, C++) · `Point_of_interest` (C#, Go) | `string` \| `null` |          | The point of interest (`[x, y, z]`) as JSON.   |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go)                   | `string` \| `null` |          | The position (`[x, y, z]`) as JSON.            |
| `properties_json` (TypeScript, Java, Python, Rust, C++) · `Properties_json` (C#, Go)     | `string` \| `null` |          | Any remaining camera properties as JSON.       |
| `zoom` (TypeScript, Java, Python, Rust, C++) · `Zoom` (C#, Go)                           | `number` \| `null` |          | The camera zoom in pixels.                     |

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
| `background_color` (TypeScript, Java, Python, Rust, C++) · `Background_color` (C#, Go)     | `string` \| `null`  |          | The background color (`#rrggbb`).                             |
| `comp_id` (TypeScript, Java, Python, Rust, C++) · `Comp_id` (C#, Go)                       | `integer`           |          | The After Effects item id.                                    |
| `duration_ms` (TypeScript, Java, Python, Rust, C++) · `Duration_ms` (C#, Go)               | `number`            |          | The duration in milliseconds.                                 |
| `end_ms` (TypeScript, Java, Python, Rust, C++) · `End_ms` (C#, Go)                         | `number`            |          | The work-area end in milliseconds.                            |
| `frame_duration` (TypeScript, Java, Python, Rust, C++) · `Frame_duration` (C#, Go)         | `integer` \| `null` |          | The frame duration in time-base units.                        |
| `frame_duration_ms` (TypeScript, Java, Python, Rust, C++) · `Frame_duration_ms` (C#, Go)   | `number`            |          | The frame duration in milliseconds.                           |
| `frame_rate` (TypeScript, Java, Python, Rust, C++) · `Frame_rate` (C#, Go)                 | `number`            |          | The frame rate.                                               |
| `has_camera` (TypeScript, Java, Python, Rust, C++) · `Has_camera` (C#, Go)                 | `boolean`           |          | Whether the composition has a camera.                         |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                         | `integer`           |          | The height in pixels.                                         |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                 | `integer`           |          | The row id (referenced by `AeLayerRow.comp_id`).              |
| `motion_blur` (TypeScript, Java, Python, Rust, C++) · `Motion_blur` (C#, Go)               | `boolean`           |          | Whether composition motion blur is enabled.                   |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                             | `string`            |          | The composition name.                                         |
| `parent_layer_id` (TypeScript, Java, Python, Rust, C++) · `Parent_layer_id` (C#, Go)       | `integer` \| `null` |          | The parent layer row id, when nested.                         |
| `pixel_aspect_x` (TypeScript, Java, Python, Rust, C++) · `Pixel_aspect_x` (C#, Go)         | `number` \| `null`  |          | The pixel aspect x component.                                 |
| `pixel_aspect_y` (TypeScript, Java, Python, Rust, C++) · `Pixel_aspect_y` (C#, Go)         | `number` \| `null`  |          | The pixel aspect y component.                                 |
| `project` (TypeScript, Java, Python, Rust, C++) · `Project` (C#, Go)                       | `string`            |          | The project name.                                             |
| `renderer` (TypeScript, Java, Python, Rust, C++) · `Renderer` (C#, Go)                     | `string` \| `null`  |          | The renderer name.                                            |
| `shutter_angle` (TypeScript, Java, Python, Rust, C++) · `Shutter_angle` (C#, Go)           | `number` \| `null`  |          | The shutter angle in degrees.                                 |
| `start_ms` (TypeScript, Java, Python, Rust, C++) · `Start_ms` (C#, Go)                     | `number`            |          | The work-area start in milliseconds.                          |
| `time_scale` (TypeScript, Java, Python, Rust, C++) · `Time_scale` (C#, Go)                 | `integer` \| `null` |          | The composition time scale (units per second).                |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                           | `integer`           |          | The width in pixels.                                          |
| `within_composition` (TypeScript, Java, Python, Rust, C++) · `Within_composition` (C#, Go) | `boolean`           |          | Whether the composition is nested inside another composition. |
| `work_area_end_ms` (TypeScript, Java, Python, Rust, C++) · `Work_area_end_ms` (C#, Go)     | `number` \| `null`  |          | The work-area end in milliseconds.                            |
| `work_area_start_ms` (TypeScript, Java, Python, Rust, C++) · `Work_area_start_ms` (C#, Go) | `number` \| `null`  |          | The work-area start in milliseconds.                          |

## AeCryptomatte {#AeCryptomatte}

A Cryptomatte effect's arbitrary data.

| Name                                                                     | Type     | Required | Description                                                        |
| ------------------------------------------------------------------------ | -------- | -------- | ------------------------------------------------------------------ |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)         | `string` |          | The Cryptomatte layer name.                                        |
| `selection` (TypeScript, Java, Python, Rust, C++) · `Selection` (C#, Go) | `string` |          | The selection expression (names, wildcards or quoted comma lists). |

## AeCurvePoint {#AeCurvePoint}

One point of a curves LUT.

| Name                                                     | Type      | Required | Description               |
| -------------------------------------------------------- | --------- | -------- | ------------------------- |
| `x` (TypeScript, Java, Python, Rust, C++) · `X` (C#, Go) | `integer` |          | The input value (0-255).  |
| `y` (TypeScript, Java, Python, Rust, C++) · `Y` (C#, Go) | `integer` |          | The output value (0-255). |

## AeCurves {#AeCurves}

A Curves effect's arbitrary data.

| Name                                                               | Type                                                     | Required | Description                                                             |
| ------------------------------------------------------------------ | -------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `curves` (TypeScript, Java, Python, Rust, C++) · `Curves` (C#, Go) | [AeCurvePoint](/reference/sdk/models/a#AeCurvePoint)[][] |          | The RGB, Red, Green, Blue and Alpha curves as `(input, output)` points. |

## AeDiagnostic {#AeDiagnostic}

One diagnostic from optional static enrichment or row normalization.

| Name                                                                                      | Type                | Required | Description                                                                    |
| ----------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------ |
| `aeLayerId` (TypeScript, Java, Python) · `AeLayerId` (C#, Go) · `ae_layer_id` (Rust, C++) | `integer` \| `null` |          | The After Effects layer id, when applicable.                                   |
| `compId` (TypeScript, Java, Python) · `CompId` (C#, Go) · `comp_id` (Rust, C++)           | `integer` \| `null` |          | The After Effects composition item id, when applicable.                        |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)                            | `string`            |          | A stable short category (`stale-static-source`, `merged-layer-metadata`, ...). |
| `message` (TypeScript, Java, Python, Rust, C++) · `Message` (C#, Go)                      | `string`            |          | A human-readable detail.                                                       |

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

| Name                                                                                                             | Type                                                                 | Required | Description                                                                                    |
| ---------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------- |
| `arbitrary` (TypeScript, Java, Python, Rust, C++) · `Arbitrary` (C#, Go)                                         | `object` \| `null`                                                   |          | The effect's arbitrary data as JSON.                                                           |
| `category` (TypeScript, Java, Python, Rust, C++) · `Category` (C#, Go)                                           | `string` \| `null`                                                   |          | The effect category.                                                                           |
| `cryptomatte` (TypeScript, Java, Python, Rust, C++) · `Cryptomatte` (C#, Go)                                     | [AeCryptomatte](/reference/sdk/models/a#AeCryptomatte) \| `null`     |          | Decoded Cryptomatte layer and selection, when present.                                         |
| `curves` (TypeScript, Java, Python, Rust, C++) · `Curves` (C#, Go)                                               | [AeCurves](/reference/sdk/models/a#AeCurves) \| `null`               |          | Decoded Curves arbitrary data, when present.                                                   |
| `defaults` (TypeScript, Java, Python, Rust, C++) · `Defaults` (C#, Go)                                           | `object` \| `null`                                                   |          | The parameter default values.                                                                  |
| `definitionSource` (TypeScript, Java, Python) · `DefinitionSource` (C#, Go) · `definition_source` (Rust, C++)    | `string` \| `null`                                                   |          | Where the parameter definitions come from (`instance`, `project`, `otherInstance`, `missing`). |
| `displayName` (TypeScript, Java, Python) · `DisplayName` (C#, Go) · `display_name` (Rust, C++)                   | `string` \| `null`                                                   |          | The effect display name.                                                                       |
| `effectIndex` (TypeScript, Java, Python) · `EffectIndex` (C#, Go) · `effect_index` (Rust, C++)                   | `integer`                                                            |          | The 1-based effect index in the effect stack.                                                  |
| `effectType` (TypeScript, Java, Python) · `EffectType` (C#, Go) · `effect_type` (Rust, C++)                      | `string`                                                             |          | The effect family (`fill`, `audioSpectrum`, `audioWaveform`, ...).                             |
| `enabled` (TypeScript, Java, Python, Rust, C++) · `Enabled` (C#, Go)                                             | `boolean`                                                            |          | Whether the effect is enabled.                                                                 |
| `expressions` (TypeScript, Java, Python, Rust, C++) · `Expressions` (C#, Go)                                     | [AeExpression](/reference/sdk/models/a#AeExpression)[]               |          | Expressions on this effect's parameters.                                                       |
| `extractor` (TypeScript, Java, Python, Rust, C++) · `Extractor` (C#, Go)                                         | [AeExtractor](/reference/sdk/models/a#AeExtractor) \| `null`         |          | Decoded EXtractoR channel names, when present.                                                 |
| `hueSaturation` (TypeScript, Java, Python) · `HueSaturation` (C#, Go) · `hue_saturation` (Rust, C++)             | [AeHueSaturation](/reference/sdk/models/a#AeHueSaturation) \| `null` |          | Decoded Hue/Saturation arbitrary data, when present.                                           |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                                       | `integer` \| `null`                                                  |          | The effect row id from a live extraction.                                                      |
| `identifierChannel` (TypeScript, Java, Python) · `IdentifierChannel` (C#, Go) · `identifier_channel` (Rust, C++) | `string` \| `null`                                                   |          | Decoded IDentifier channel type, when present.                                                 |
| `levels` (TypeScript, Java, Python, Rust, C++) · `Levels` (C#, Go)                                               | [AeLevels](/reference/sdk/models/a#AeLevels) \| `null`               |          | Decoded Levels arbitrary data, when present.                                                   |
| `matchName` (TypeScript, Java, Python) · `MatchName` (C#, Go) · `match_name` (Rust, C++)                         | `string`                                                             |          | The After Effects match name (e.g. `ADBE Fill`).                                               |
| `meshWarp` (TypeScript, Java, Python) · `MeshWarp` (C#, Go) · `mesh_warp` (Rust, C++)                            | [AeMeshWarp](/reference/sdk/models/a#AeMeshWarp) \| `null`           |          | Decoded Mesh Warp arbitrary data, when present.                                                |
| `paramDefinitions` (TypeScript, Java, Python) · `ParamDefinitions` (C#, Go) · `param_definitions` (Rust, C++)    | `object` \| `null`                                                   |          | The parameter definitions (name, kind, options, range, default).                               |
| `params` (TypeScript, Java, Python, Rust, C++) · `Params` (C#, Go)                                               | `object` \| `null`                                                   |          | The effect parameters, including color keyframes for `fill`.                                   |

## AeEffectRow {#AeEffectRow}

An `effects` row of a live After Effects extraction.

| Name                                                                                               | Type               | Required | Description                                                             |
| -------------------------------------------------------------------------------------------------- | ------------------ | -------- | ----------------------------------------------------------------------- |
| `arbitrary_json` (TypeScript, Java, Python, Rust, C++) · `Arbitrary_json` (C#, Go)                 | `string` \| `null` |          | The arbitrary data as JSON (Curves, Levels, Hue/Saturation, Mesh Warp). |
| `category` (TypeScript, Java, Python, Rust, C++) · `Category` (C#, Go)                             | `string` \| `null` |          | The effect category.                                                    |
| `defaults_json` (TypeScript, Java, Python, Rust, C++) · `Defaults_json` (C#, Go)                   | `string` \| `null` |          | The parameter default values as JSON.                                   |
| `definition_source` (TypeScript, Java, Python, Rust, C++) · `Definition_source` (C#, Go)           | `string` \| `null` |          | Where the parameter definitions come from.                              |
| `display_name` (TypeScript, Java, Python, Rust, C++) · `Display_name` (C#, Go)                     | `string` \| `null` |          | The effect display name.                                                |
| `effect_index` (TypeScript, Java, Python, Rust, C++) · `Effect_index` (C#, Go)                     | `integer`          |          | The effect_index field of AeEffectRow.                                  |
| `effect_type` (TypeScript, Java, Python, Rust, C++) · `Effect_type` (C#, Go)                       | `string`           |          | The effect_type field of AeEffectRow.                                   |
| `enabled` (TypeScript, Java, Python, Rust, C++) · `Enabled` (C#, Go)                               | `boolean`          |          | Whether the effect is enabled.                                          |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                         | `integer`          |          | The id field of AeEffectRow.                                            |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)                             | `integer`          |          | The layer_id field of AeEffectRow.                                      |
| `match_name` (TypeScript, Java, Python, Rust, C++) · `Match_name` (C#, Go)                         | `string`           |          | The match_name field of AeEffectRow.                                    |
| `param_definitions_json` (TypeScript, Java, Python, Rust, C++) · `Param_definitions_json` (C#, Go) | `string` \| `null` |          | The parameter definitions as JSON.                                      |
| `params_json` (TypeScript, Java, Python, Rust, C++) · `Params_json` (C#, Go)                       | `string`           |          | The params_json field of AeEffectRow.                                   |

## AeExpression {#AeExpression}

A normalized property expression on a layer or effect.

| Name                                                                                           | Type                | Required | Description                                                |
| ---------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------- |
| `axis` (TypeScript, Java, Python, Rust, C++) · `Axis` (C#, Go)                                 | `string`            |          | The property axis (`""`, `x`, `y`, `z`).                   |
| `disabled` (TypeScript, Java, Python, Rust, C++) · `Disabled` (C#, Go)                         | `boolean`           |          | Whether the expression is explicitly disabled.             |
| `effectIndex` (TypeScript, Java, Python) · `EffectIndex` (C#, Go) · `effect_index` (Rust, C++) | `integer` \| `null` |          | The 1-based effect index, for effect property expressions. |
| `enabled` (TypeScript, Java, Python, Rust, C++) · `Enabled` (C#, Go)                           | `boolean`           |          | Whether the expression is enabled.                         |
| `error` (TypeScript, Java, Python, Rust, C++) · `Error` (C#, Go)                               | `string` \| `null`  |          | The expression error reported by After Effects, when any.  |
| `matchName` (TypeScript, Java, Python) · `MatchName` (C#, Go) · `match_name` (Rust, C++)       | `string` \| `null`  |          | The After Effects match name, when known.                  |
| `property` (TypeScript, Java, Python, Rust, C++) · `Property` (C#, Go)                         | `string`            |          | The property name or match name.                           |
| `source` (TypeScript, Java, Python, Rust, C++) · `Source` (C#, Go)                             | `string`            |          | The expression source.                                     |

## AeExpressionErrorMode {#AeExpressionErrorMode}

How expression errors are handled when baking.

One of `"fallback"`, `"ignore"`.

## AeExpressionRow {#AeExpressionRow}

An `expressions` row of a live After Effects extraction.

| Name                                                                       | Type                | Required | Description                                                               |
| -------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------- |
| `axis` (TypeScript, Java, Python, Rust, C++) · `Axis` (C#, Go)             | `string`            |          | The property axis (`""`, `x`, `y`, `z`).                                  |
| `disabled` (TypeScript, Java, Python, Rust, C++) · `Disabled` (C#, Go)     | `boolean`           |          | The explicit disabled flag (`tdb4` byte 119 / `expressionEnabled` false). |
| `effect_id` (TypeScript, Java, Python, Rust, C++) · `Effect_id` (C#, Go)   | `integer` \| `null` |          | The effect row id, for effect property expressions.                       |
| `enabled` (TypeScript, Java, Python, Rust, C++) · `Enabled` (C#, Go)       | `boolean`           |          | Whether the expression is enabled.                                        |
| `error` (TypeScript, Java, Python, Rust, C++) · `Error` (C#, Go)           | `string` \| `null`  |          | The expression error reported by After Effects, when any.                 |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                 | `integer`           |          | The row id.                                                               |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)     | `integer`           |          | The layer row id.                                                         |
| `match_name` (TypeScript, Java, Python, Rust, C++) · `Match_name` (C#, Go) | `string` \| `null`  |          | The After Effects match name of the property, when known.                 |
| `property` (TypeScript, Java, Python, Rust, C++) · `Property` (C#, Go)     | `string`            |          | The property name or match name.                                          |
| `source` (TypeScript, Java, Python, Rust, C++) · `Source` (C#, Go)         | `string`            |          | The expression source (`property.expression`).                            |

## AeExtractor {#AeExtractor}

An EXtractoR effect's channel names (arbitrary data).

| Name                                                             | Type     | Required | Description                                    |
| ---------------------------------------------------------------- | -------- | -------- | ---------------------------------------------- |
| `alpha` (TypeScript, Java, Python, Rust, C++) · `Alpha` (C#, Go) | `string` |          | The alpha output channel name.                 |
| `blue` (TypeScript, Java, Python, Rust, C++) · `Blue` (C#, Go)   | `string` |          | The blue output channel name.                  |
| `green` (TypeScript, Java, Python, Rust, C++) · `Green` (C#, Go) | `string` |          | The green output channel name.                 |
| `red` (TypeScript, Java, Python, Rust, C++) · `Red` (C#, Go)     | `string` |          | The red output channel name (`R` or `(copy)`). |

## AeHueSaturation {#AeHueSaturation}

A Hue/Saturation effect's arbitrary data.

| Name                                                               | Type                                                                   | Required | Description                               |
| ------------------------------------------------------------------ | ---------------------------------------------------------------------- | -------- | ----------------------------------------- |
| `master` (TypeScript, Java, Python, Rust, C++) · `Master` (C#, Go) | `integer`[]                                                            |          | The master hue, saturation and lightness. |
| `ranges` (TypeScript, Java, Python, Rust, C++) · `Ranges` (C#, Go) | [AeHueSaturationRange](/reference/sdk/models/a#AeHueSaturationRange)[] |          | The six color ranges.                     |

## AeHueSaturationRange {#AeHueSaturationRange}

One Hue/Saturation color range.

| Name                                                               | Type        | Required | Description                                      |
| ------------------------------------------------------------------ | ----------- | -------- | ------------------------------------------------ |
| `hsl` (TypeScript, Java, Python, Rust, C++) · `Hsl` (C#, Go)       | `integer`[] |          | The hue, saturation and lightness offsets.       |
| `points` (TypeScript, Java, Python, Rust, C++) · `Points` (C#, Go) | `integer`[] |          | The four boundary values (two lower, two upper). |

## AeItem {#AeItem}

A project item: a folder, composition or footage.

| Name                                                                                                             | Type                                             | Required | Description                                                  |
| ---------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------- | ------------------------------------------------------------ |
| `aeItemId` (TypeScript, Java, Python) · `AeItemId` (C#, Go) · `ae_item_id` (Rust, C++)                           | `integer` \| `null`                              |          | The After Effects item id (`Item.id`), when known.           |
| `backgroundColor` (TypeScript, Java, Python) · `BackgroundColor` (C#, Go) · `background_color` (Rust, C++)       | `string` \| `null`                               |          | The composition background color (`#rrggbb`).                |
| `duration` (TypeScript, Java, Python, Rust, C++) · `Duration` (C#, Go)                                           | `number`                                         |          | The duration in milliseconds (compositions and footage).     |
| `frameDuration` (TypeScript, Java, Python) · `FrameDuration` (C#, Go) · `frame_duration` (Rust, C++)             | `integer` \| `null`                              |          | The composition frame duration in time-base units.           |
| `frameRate` (TypeScript, Java, Python) · `FrameRate` (C#, Go) · `frame_rate` (Rust, C++)                         | `number`                                         |          | The frame rate (compositions and footage).                   |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                                               | `integer`                                        |          | The height in pixels (compositions and footage).             |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                                       | `integer`                                        | yes      | The project-wide item id.                                    |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)                                                   | [AeItemKind](/reference/sdk/models/a#AeItemKind) | yes      | The item kind.                                               |
| `layers` (TypeScript, Java, Python, Rust, C++) · `Layers` (C#, Go)                                               | [AeLayer](/reference/sdk/models/a#AeLayer)[]     |          | The composition's layers, top to bottom.                     |
| `markers` (TypeScript, Java, Python, Rust, C++) · `Markers` (C#, Go)                                             | [AeMarker](/reference/sdk/models/a#AeMarker)[]   |          | Composition markers.                                         |
| `motionBlur` (TypeScript, Java, Python) · `MotionBlur` (C#, Go) · `motion_blur` (Rust, C++)                      | `boolean`                                        |          | Whether composition motion blur is enabled.                  |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                                   | `string`                                         | yes      | The item name.                                               |
| `parentId` (TypeScript, Java, Python) · `ParentId` (C#, Go) · `parent_id` (Rust, C++)                            | `integer` \| `null`                              |          | The containing folder's id.                                  |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                                   | `string` \| `null`                               |          | The footage file path or source item path, when known.       |
| `pixelAspectX` (TypeScript, Java, Python) · `PixelAspectX` (C#, Go) · `pixel_aspect_x` (Rust, C++)               | `number` \| `null`                               |          | The composition pixel aspect x component.                    |
| `pixelAspectY` (TypeScript, Java, Python) · `PixelAspectY` (C#, Go) · `pixel_aspect_y` (Rust, C++)               | `number` \| `null`                               |          | The composition pixel aspect y component.                    |
| `renderer` (TypeScript, Java, Python, Rust, C++) · `Renderer` (C#, Go)                                           | `string` \| `null`                               |          | The composition renderer name.                               |
| `shutterAngle` (TypeScript, Java, Python) · `ShutterAngle` (C#, Go) · `shutter_angle` (Rust, C++)                | `number` \| `null`                               |          | The composition shutter angle in degrees.                    |
| `solid` (TypeScript, Java, Python, Rust, C++) · `Solid` (C#, Go)                                                 | `boolean`                                        |          | Whether the footage is a solid.                              |
| `solidColor` (TypeScript, Java, Python) · `SolidColor` (C#, Go) · `solid_color` (Rust, C++)                      | `string` \| `null`                               |          | The solid fill color (`#rrggbb`), for solid footage.         |
| `timeScale` (TypeScript, Java, Python) · `TimeScale` (C#, Go) · `time_scale` (Rust, C++)                         | `integer` \| `null`                              |          | The composition time scale (units per second).               |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                                                 | `integer`                                        |          | The width in pixels (compositions and footage).              |
| `withinComposition` (TypeScript, Java, Python) · `WithinComposition` (C#, Go) · `within_composition` (Rust, C++) | `boolean`                                        |          | Whether a live extraction marked this composition as nested. |
| `workAreaEnd` (TypeScript, Java, Python) · `WorkAreaEnd` (C#, Go) · `work_area_end` (Rust, C++)                  | `number` \| `null`                               |          | The work-area end in milliseconds.                           |
| `workAreaStart` (TypeScript, Java, Python) · `WorkAreaStart` (C#, Go) · `work_area_start` (Rust, C++)            | `number` \| `null`                               |          | The work-area start in milliseconds.                         |

## AeItemKind {#AeItemKind}

The kind of a project item.

One of `"folder"`, `"composition"`, `"footage"`.

## AeKernRun {#AeKernRun}

One manual kerning run of a text document.

| Name                                                               | Type               | Required | Description                   |
| ------------------------------------------------------------------ | ------------------ | -------- | ----------------------------- |
| `amount` (TypeScript, Java, Python, Rust, C++) · `Amount` (C#, Go) | `number` \| `null` |          | The kerning amount.           |
| `length` (TypeScript, Java, Python, Rust, C++) · `Length` (C#, Go) | `integer`          |          | The run length in characters. |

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

| Name                                                                                                                               | Type                                                             | Required | Description                                                                |
| ---------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | -------------------------------------------------------------------------- |
| `additive` (TypeScript, Java, Python, Rust, C++) · `Additive` (C#, Go)                                                             | `boolean`                                                        |          | Whether the layer blends additively.                                       |
| `adjustment` (TypeScript, Java, Python, Rust, C++) · `Adjustment` (C#, Go)                                                         | `boolean`                                                        |          | Whether this is an adjustment layer.                                       |
| `aeLayerId` (TypeScript, Java, Python) · `AeLayerId` (C#, Go) · `ae_layer_id` (Rust, C++)                                          | `integer` \| `null`                                              |          | The After Effects layer id (`Layer.id`), when known.                       |
| `audioEnabled` (TypeScript, Java, Python) · `AudioEnabled` (C#, Go) · `audio_enabled` (Rust, C++)                                  | `boolean`                                                        |          | Whether the layer's audio is enabled.                                      |
| `audioLevelLeft` (TypeScript, Java, Python) · `AudioLevelLeft` (C#, Go) · `audio_level_left` (Rust, C++)                           | `number` \| `null`                                               |          | The left audio level in decibels (audio layers).                           |
| `audioLevelRight` (TypeScript, Java, Python) · `AudioLevelRight` (C#, Go) · `audio_level_right` (Rust, C++)                        | `number` \| `null`                                               |          | The right audio level in decibels (audio layers).                          |
| `autoGen` (TypeScript, Java, Python) · `AutoGen` (C#, Go) · `auto_gen` (Rust, C++)                                                 | `boolean`                                                        |          | Whether the layer's frames are auto-generated (written as an `Animation`). |
| `blendingMode` (TypeScript, Java, Python) · `BlendingMode` (C#, Go) · `blending_mode` (Rust, C++)                                  | `string`                                                         |          | The normalized After Effects blending mode (`Normal`, `Add`, ...).         |
| `camera` (TypeScript, Java, Python, Rust, C++) · `Camera` (C#, Go)                                                                 | [AeCamera](/reference/sdk/models/a#AeCamera) \| `null`           |          | Camera properties, for camera layers.                                      |
| `channels` (TypeScript, Java, Python, Rust, C++) · `Channels` (C#, Go)                                                             | [AeChannel](/reference/sdk/models/a#AeChannel)[]                 |          | The animatable property axes.                                              |
| `collapseTransformations` (TypeScript, Java, Python) · `CollapseTransformations` (C#, Go) · `collapse_transformations` (Rust, C++) | `boolean`                                                        |          | Whether transformations are collapsed.                                     |
| `comment` (TypeScript, Java, Python, Rust, C++) · `Comment` (C#, Go)                                                               | `string` \| `null`                                               |          | The layer comment, when set.                                               |
| `effects` (TypeScript, Java, Python, Rust, C++) · `Effects` (C#, Go)                                                               | [AeEffect](/reference/sdk/models/a#AeEffect)[]                   |          | Supported effects on this layer.                                           |
| `effectsEnabled` (TypeScript, Java, Python) · `EffectsEnabled` (C#, Go) · `effects_enabled` (Rust, C++)                            | `boolean`                                                        |          | Whether effects are enabled.                                               |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                                 | `number`                                                         | yes      | The composition out point in milliseconds.                                 |
| `expressions` (TypeScript, Java, Python, Rust, C++) · `Expressions` (C#, Go)                                                       | [AeExpression](/reference/sdk/models/a#AeExpression)[]           |          | Property expressions on this layer.                                        |
| `frameBlending` (TypeScript, Java, Python) · `FrameBlending` (C#, Go) · `frame_blending` (Rust, C++)                               | `string` \| `null`                                               |          | The frame-blending mode (`frameMix`, `pixelMotion`).                       |
| `frameRate` (TypeScript, Java, Python) · `FrameRate` (C#, Go) · `frame_rate` (Rust, C++)                                           | `number` \| `null`                                               |          | The source frame rate, for sequences.                                      |
| `guide` (TypeScript, Java, Python, Rust, C++) · `Guide` (C#, Go)                                                                   | `boolean`                                                        |          | Whether this is a guide layer.                                             |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                                                         | `integer`                                                        | yes      | The layer id (unique within the project).                                  |
| `ignore` (TypeScript, Java, Python, Rust, C++) · `Ignore` (C#, Go)                                                                 | `boolean`                                                        |          | Whether an AeToOsb `ignore` marker asks to skip this layer.                |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)                                                                   | `integer`                                                        | yes      | The 1-based layer index in its composition.                                |
| `label` (TypeScript, Java, Python, Rust, C++) · `Label` (C#, Go)                                                                   | `integer` \| `null`                                              |          | The layer label color index.                                               |
| `layerGroup` (TypeScript, Java, Python) · `LayerGroup` (C#, Go) · `layer_group` (Rust, C++)                                        | `string` \| `null`                                               |          | AeToOsb's `group;<name>;` marker comment, when present.                    |
| `layerStyles` (TypeScript, Java, Python) · `LayerStyles` (C#, Go) · `layer_styles` (Rust, C++)                                     | [AeLayerStyle](/reference/sdk/models/a#AeLayerStyle)[]           |          | Layer styles (drop shadow, stroke, glows, bevel, overlays).                |
| `layerType` (TypeScript, Java, Python) · `LayerType` (C#, Go) · `layer_type` (Rust, C++)                                           | [AeLayerType](/reference/sdk/models/a#AeLayerType)               | yes      | The layer type.                                                            |
| `light` (TypeScript, Java, Python, Rust, C++) · `Light` (C#, Go)                                                                   | [AeLight](/reference/sdk/models/a#AeLight) \| `null`             |          | Light properties, for light layers.                                        |
| `locked` (TypeScript, Java, Python, Rust, C++) · `Locked` (C#, Go)                                                                 | `boolean`                                                        |          | Whether the layer is locked.                                               |
| `markers` (TypeScript, Java, Python, Rust, C++) · `Markers` (C#, Go)                                                               | [AeMarker](/reference/sdk/models/a#AeMarker)[]                   |          | The layer markers.                                                         |
| `masks` (TypeScript, Java, Python, Rust, C++) · `Masks` (C#, Go)                                                                   | [AeMask](/reference/sdk/models/a#AeMask)[]                       |          | Layer masks.                                                               |
| `matte` (TypeScript, Java, Python, Rust, C++) · `Matte` (C#, Go)                                                                   | [AeTrackMatte](/reference/sdk/models/a#AeTrackMatte) \| `null`   |          | The track matte, when present.                                             |
| `motionBlur` (TypeScript, Java, Python) · `MotionBlur` (C#, Go) · `motion_blur` (Rust, C++)                                        | `boolean`                                                        |          | Whether motion blur is enabled.                                            |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                                                     | `string`                                                         | yes      | The layer name.                                                            |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go)                                                                 | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)                   |          | The sprite origin.                                                         |
| `osbLayer` (TypeScript, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)                                              | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`           |          | The storyboard layer assigned to this layer, when one was assigned.        |
| `parentId` (TypeScript, Java, Python) · `ParentId` (C#, Go) · `parent_id` (Rust, C++)                                              | `integer` \| `null`                                              |          | The parent layer id.                                                       |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                                                     | `string` \| `null`                                               |          | The source asset path (relative to the project), when known.               |
| `primitive` (TypeScript, Java, Python, Rust, C++) · `Primitive` (C#, Go)                                                           | [AePrimitive3d](/reference/sdk/models/a#AePrimitive3d) \| `null` |          | A parametric 3D primitive rendered with CPU 3D projection.                 |
| `puppet` (TypeScript, Java, Python, Rust, C++) · `Puppet` (C#, Go)                                                                 | [AePuppet](/reference/sdk/models/a#AePuppet) \| `null`           |          | Puppet pin deformation data.                                               |
| `quality` (TypeScript, Java, Python, Rust, C++) · `Quality` (C#, Go)                                                               | `string` \| `null`                                               |          | The render quality (`best`, `draft`, `wireframe`).                         |
| `sampling` (TypeScript, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                                             | `string` \| `null`                                               |          | The sampling mode (`bilinear`, `bicubic`).                                 |
| `shapes` (TypeScript, Java, Python, Rust, C++) · `Shapes` (C#, Go)                                                                 | [AeShape](/reference/sdk/models/a#AeShape)[]                     |          | Shape layer geometries.                                                    |
| `shy` (TypeScript, Java, Python, Rust, C++) · `Shy` (C#, Go)                                                                       | `boolean`                                                        |          | Whether the layer is shy.                                                  |
| `solid` (TypeScript, Java, Python, Rust, C++) · `Solid` (C#, Go)                                                                   | [AeSolid](/reference/sdk/models/a#AeSolid) \| `null`             |          | Solid layer details.                                                       |
| `solo` (TypeScript, Java, Python, Rust, C++) · `Solo` (C#, Go)                                                                     | `boolean`                                                        |          | Whether the layer is soloed.                                               |
| `sourceAeItemId` (TypeScript, Java, Python) · `SourceAeItemId` (C#, Go) · `source_ae_item_id` (Rust, C++)                          | `integer` \| `null`                                              |          | The After Effects source item id, when known.                              |
| `sourceId` (TypeScript, Java, Python) · `SourceId` (C#, Go) · `source_id` (Rust, C++)                                              | `integer` \| `null`                                              |          | The source item id, when the layer draws one.                              |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                           | `number`                                                         | yes      | The composition in point in milliseconds.                                  |
| `stretch` (TypeScript, Java, Python, Rust, C++) · `Stretch` (C#, Go)                                                               | `number` \| `null`                                               |          | The layer stretch in percent (100 = normal, negative = reversed).          |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)                                                                     | [AeText](/reference/sdk/models/a#AeText) \| `null`               |          | Text layer details.                                                        |
| `threeD` (TypeScript, Java, Python) · `ThreeD` (C#, Go) · `three_d` (Rust, C++)                                                    | `boolean`                                                        |          | Whether the layer is a 3D layer.                                           |
| `timeRemap` (TypeScript, Java, Python) · `TimeRemap` (C#, Go) · `time_remap` (Rust, C++)                                           | `object` \| `null`                                               |          | The time remap property, when present.                                     |
| `visible` (TypeScript, Java, Python, Rust, C++) · `Visible` (C#, Go)                                                               | `boolean`                                                        |          | Whether the layer is visible (video enabled).                              |

## AeLayerRow {#AeLayerRow}

A `layers` row of a live After Effects extraction.

| Name                                                                                                   | Type                                                   | Required | Description                                           |
| ------------------------------------------------------------------------------------------------------ | ------------------------------------------------------ | -------- | ----------------------------------------------------- |
| `additive` (TypeScript, Java, Python, Rust, C++) · `Additive` (C#, Go)                                 | `boolean`                                              |          | Whether the layer blends additively.                  |
| `adjustment_layer` (TypeScript, Java, Python, Rust, C++) · `Adjustment_layer` (C#, Go)                 | `boolean`                                              |          | Whether this is an adjustment layer.                  |
| `ae_layer_id` (TypeScript, Java, Python, Rust, C++) · `Ae_layer_id` (C#, Go)                           | `integer` \| `null`                                    |          | The After Effects layer id (`Layer.id`).              |
| `audio_enabled` (TypeScript, Java, Python, Rust, C++) · `Audio_enabled` (C#, Go)                       | `boolean`                                              |          | Whether the layer's audio is enabled.                 |
| `audio_level_left` (TypeScript, Java, Python, Rust, C++) · `Audio_level_left` (C#, Go)                 | `number` \| `null`                                     |          | The left audio level in decibels.                     |
| `audio_level_right` (TypeScript, Java, Python, Rust, C++) · `Audio_level_right` (C#, Go)               | `number` \| `null`                                     |          | The right audio level in decibels.                    |
| `auto_gen` (TypeScript, Java, Python, Rust, C++) · `Auto_gen` (C#, Go)                                 | `boolean`                                              |          | Whether the frames are auto-generated.                |
| `collapse_transformations` (TypeScript, Java, Python, Rust, C++) · `Collapse_transformations` (C#, Go) | `boolean`                                              |          | Whether transformations are collapsed.                |
| `comment` (TypeScript, Java, Python, Rust, C++) · `Comment` (C#, Go)                                   | `string` \| `null`                                     |          | The layer comment.                                    |
| `comp_id` (TypeScript, Java, Python, Rust, C++) · `Comp_id` (C#, Go)                                   | `integer`                                              |          | The composition row id.                               |
| `dimensions_separated` (TypeScript, Java, Python, Rust, C++) · `Dimensions_separated` (C#, Go)         | `boolean`                                              |          | Whether the position dimensions are separated.        |
| `duration_ms` (TypeScript, Java, Python, Rust, C++) · `Duration_ms` (C#, Go)                           | `number`                                               |          | The duration in milliseconds.                         |
| `effects_enabled` (TypeScript, Java, Python, Rust, C++) · `Effects_enabled` (C#, Go)                   | `boolean`                                              |          | Whether effects are enabled.                          |
| `end_ms` (TypeScript, Java, Python, Rust, C++) · `End_ms` (C#, Go)                                     | `number`                                               |          | The out point in milliseconds.                        |
| `frame_blending` (TypeScript, Java, Python, Rust, C++) · `Frame_blending` (C#, Go)                     | `string` \| `null`                                     |          | The frame-blending mode (`frameMix`, `pixelMotion`).  |
| `frame_rate` (TypeScript, Java, Python, Rust, C++) · `Frame_rate` (C#, Go)                             | `number` \| `null`                                     |          | The source frame rate.                                |
| `guide_layer` (TypeScript, Java, Python, Rust, C++) · `Guide_layer` (C#, Go)                           | `boolean`                                              |          | Whether this is a guide layer.                        |
| `has_key_at_end` (TypeScript, Java, Python, Rust, C++) · `Has_key_at_end` (C#, Go)                     | `boolean`                                              |          | Whether a transform property has a key at the end.    |
| `has_key_at_start` (TypeScript, Java, Python, Rust, C++) · `Has_key_at_start` (C#, Go)                 | `boolean`                                              |          | Whether a transform property has a key at the start.  |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                                             | `integer`                                              |          | The row id (referenced by `AeKeyframeRow.layer_id`).  |
| `label` (TypeScript, Java, Python, Rust, C++) · `Label` (C#, Go)                                       | `integer` \| `null`                                    |          | The layer label color index.                          |
| `layer_bitmap_height` (TypeScript, Java, Python, Rust, C++) · `Layer_bitmap_height` (C#, Go)           | `integer` \| `null`                                    |          | The source bitmap height.                             |
| `layer_bitmap_width` (TypeScript, Java, Python, Rust, C++) · `Layer_bitmap_width` (C#, Go)             | `integer` \| `null`                                    |          | The source bitmap width.                              |
| `layer_group` (TypeScript, Java, Python, Rust, C++) · `Layer_group` (C#, Go)                           | `string` \| `null`                                     |          | AeToOsb's `group;<name>;` marker comment.             |
| `layer_index` (TypeScript, Java, Python, Rust, C++) · `Layer_index` (C#, Go)                           | `number`                                               |          | The layer index.                                      |
| `layer_kind` (TypeScript, Java, Python, Rust, C++) · `Layer_kind` (C#, Go)                             | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null` |          | The assigned storyboard layer.                        |
| `layer_name` (TypeScript, Java, Python, Rust, C++) · `Layer_name` (C#, Go)                             | `string`                                               |          | The layer name.                                       |
| `layer_type` (TypeScript, Java, Python, Rust, C++) · `Layer_type` (C#, Go)                             | [AeLayerType](/reference/sdk/models/a#AeLayerType)     |          | The layer type.                                       |
| `locked` (TypeScript, Java, Python, Rust, C++) · `Locked` (C#, Go)                                     | `boolean`                                              |          | Whether the layer is locked.                          |
| `motion_blur` (TypeScript, Java, Python, Rust, C++) · `Motion_blur` (C#, Go)                           | `boolean`                                              |          | Whether motion blur is enabled.                       |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                         | `string`                                               |          | The source name.                                      |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go)                                     | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)         |          | The sprite origin.                                    |
| `parent_index` (TypeScript, Java, Python, Rust, C++) · `Parent_index` (C#, Go)                         | `number` \| `null`                                     |          | The parent layer index.                               |
| `parent_layer_id` (TypeScript, Java, Python, Rust, C++) · `Parent_layer_id` (C#, Go)                   | `integer` \| `null`                                    |          | The parent layer row id.                              |
| `parent_name` (TypeScript, Java, Python, Rust, C++) · `Parent_name` (C#, Go)                           | `string` \| `null`                                     |          | The parent layer name.                                |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                         | `string` \| `null`                                     |          | The stored asset path.                                |
| `quality` (TypeScript, Java, Python, Rust, C++) · `Quality` (C#, Go)                                   | `string` \| `null`                                     |          | The layer quality (`best`, `draft`, `wireframe`).     |
| `sampling` (TypeScript, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                 | `string` \| `null`                                     |          | The layer sampling (`bilinear`, `bicubic`).           |
| `shy` (TypeScript, Java, Python, Rust, C++) · `Shy` (C#, Go)                                           | `boolean`                                              |          | Whether the layer is shy.                             |
| `solo` (TypeScript, Java, Python, Rust, C++) · `Solo` (C#, Go)                                         | `boolean`                                              |          | Whether the layer is soloed.                          |
| `source_item_id` (TypeScript, Java, Python, Rust, C++) · `Source_item_id` (C#, Go)                     | `integer` \| `null`                                    |          | The After Effects source item id (`Layer.source.id`). |
| `start_ms` (TypeScript, Java, Python, Rust, C++) · `Start_ms` (C#, Go)                                 | `number`                                               |          | The in point in milliseconds.                         |
| `stretch` (TypeScript, Java, Python, Rust, C++) · `Stretch` (C#, Go)                                   | `number` \| `null`                                     |          | The layer stretch in percent.                         |
| `three_d` (TypeScript, Java, Python, Rust, C++) · `Three_d` (C#, Go)                                   | `boolean`                                              |          | Whether the layer is 3D.                              |
| `three_d_per_char` (TypeScript, Java, Python, Rust, C++) · `Three_d_per_char` (C#, Go)                 | `boolean`                                              |          | Whether text is 3D per character.                     |
| `time_remap_json` (TypeScript, Java, Python, Rust, C++) · `Time_remap_json` (C#, Go)                   | `string` \| `null`                                     |          | The time remap property as JSON.                      |
| `visible` (TypeScript, Java, Python, Rust, C++) · `Visible` (C#, Go)                                   | `boolean`                                              |          | Whether the layer is visible.                         |
| `was_three_d` (TypeScript, Java, Python, Rust, C++) · `Was_three_d` (C#, Go)                           | `boolean`                                              |          | Whether the layer was 3D (before conversion).         |

## AeLayerStyle {#AeLayerStyle}

One layer style (Drop Shadow, Outer Glow, Bevel and Emboss, ...).

| Name                                                                       | Type               | Required | Description                                             |
| -------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------- |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)             | `string`           |          | The style name (`Drop Shadow`, `Stroke`, ...).          |
| `properties` (TypeScript, Java, Python, Rust, C++) · `Properties` (C#, Go) | `object` \| `null` |          | The style properties keyed by After Effects match name. |

## AeLayerType {#AeLayerType}

An After Effects layer type (the `layer_type` values of a project database).

One of `"Composition"`, `"Shape"`, `"Text"`, `"NullLayer"`, `"Adjustment"`, `"Camera"`, `"Light"`, `"Environment"`, `"Solid"`, `"Placeholder"`, `"Image"`, `"Video"`, `"Sequence"`, `"3D"`, `"Audio"`, `"Vector"`, `"Script"`, `"JSON"`, `"mgJSON"`, `"CSV"`, `"TXT"`.

## AeLevels {#AeLevels}

A Levels effect's arbitrary data.

| Name                                                                   | Type         | Required | Description                                                                               |
| ---------------------------------------------------------------------- | ------------ | -------- | ----------------------------------------------------------------------------------------- |
| `channels` (TypeScript, Java, Python, Rust, C++) · `Channels` (C#, Go) | `number`[][] |          | RGB, Red, Green, Blue and Alpha channels: input black, white, gamma, output black, white. |
| `header` (TypeScript, Java, Python, Rust, C++) · `Header` (C#, Go)     | `integer`[]  |          | The stored header words.                                                                  |

## AeLight {#AeLight}

A normalized light layer's properties.

| Name                                                                                                       | Type               | Required | Description                                              |
| ---------------------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------- |
| `castsShadows` (TypeScript, Java, Python) · `CastsShadows` (C#, Go) · `casts_shadows` (Rust, C++)          | `boolean`          |          | Whether the light casts shadows.                         |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                                           | `string` \| `null` |          | The color (`#rrggbb`).                                   |
| `falloff` (TypeScript, Java, Python, Rust, C++) · `Falloff` (C#, Go)                                       | `number` \| `null` |          | The falloff distance in pixels.                          |
| `intensity` (TypeScript, Java, Python, Rust, C++) · `Intensity` (C#, Go)                                   | `number` \| `null` |          | The intensity in percent.                                |
| `lightType` (TypeScript, Java, Python) · `LightType` (C#, Go) · `light_type` (Rust, C++)                   | `string`           |          | The light type (`parallel`, `spot`, `point`, `ambient`). |
| `properties` (TypeScript, Java, Python, Rust, C++) · `Properties` (C#, Go)                                 | `object` \| `null` |          | Any remaining properties.                                |
| `radius` (TypeScript, Java, Python, Rust, C++) · `Radius` (C#, Go)                                         | `number` \| `null` |          | The radius in pixels.                                    |
| `shadowDarkness` (TypeScript, Java, Python) · `ShadowDarkness` (C#, Go) · `shadow_darkness` (Rust, C++)    | `number` \| `null` |          | The shadow darkness in percent.                          |
| `shadowDiffusion` (TypeScript, Java, Python) · `ShadowDiffusion` (C#, Go) · `shadow_diffusion` (Rust, C++) | `number` \| `null` |          | The shadow diffusion in pixels.                          |

## AeLightRow {#AeLightRow}

A `lights` row of a live After Effects extraction.

| Name                                                                                   | Type               | Required | Description                                              |
| -------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------- |
| `casts_shadows` (TypeScript, Java, Python, Rust, C++) · `Casts_shadows` (C#, Go)       | `boolean`          |          | Whether the light casts shadows.                         |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                       | `string` \| `null` |          | The light color (`#rrggbb`).                             |
| `falloff` (TypeScript, Java, Python, Rust, C++) · `Falloff` (C#, Go)                   | `number` \| `null` |          | The light falloff distance in pixels.                    |
| `intensity` (TypeScript, Java, Python, Rust, C++) · `Intensity` (C#, Go)               | `number` \| `null` |          | The light intensity in percent.                          |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)                 | `integer`          |          | The layer row id.                                        |
| `light_type` (TypeScript, Java, Python, Rust, C++) · `Light_type` (C#, Go)             | `string`           |          | The light type (`parallel`, `spot`, `point`, `ambient`). |
| `properties_json` (TypeScript, Java, Python, Rust, C++) · `Properties_json` (C#, Go)   | `string` \| `null` |          | Any remaining light properties as JSON.                  |
| `radius` (TypeScript, Java, Python, Rust, C++) · `Radius` (C#, Go)                     | `number` \| `null` |          | The light radius in pixels.                              |
| `shadow_darkness` (TypeScript, Java, Python, Rust, C++) · `Shadow_darkness` (C#, Go)   | `number` \| `null` |          | The shadow darkness in percent.                          |
| `shadow_diffusion` (TypeScript, Java, Python, Rust, C++) · `Shadow_diffusion` (C#, Go) | `number` \| `null` |          | The shadow diffusion in pixels.                          |

## AeLiveEnrichment {#AeLiveEnrichment}

An optional static `.aep`/`.aepx` project supplied to enrich live rows.

| Name                                                                               | Type                                                               | Required | Description                                                               |
| ---------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | ------------------------------------------------------------------------- |
| `bytes` (TypeScript, Java, Python, Rust, C++) · `Bytes` (C#, Go)                   | `integer`[]                                                        |          | The static project bytes.                                                 |
| `checksum` (TypeScript, Java, Python, Rust, C++) · `Checksum` (C#, Go)             | `string` \| `null`                                                 |          | The static file's checksum, for the stale guard.                          |
| `format` (TypeScript, Java, Python, Rust, C++) · `Format` (C#, Go)                 | [AeStaticFormat](/reference/sdk/models/a#AeStaticFormat) \| `null` |          | The format; inferred from the path or content when absent.                |
| `mtimeMs` (TypeScript, Java, Python) · `MtimeMs` (C#, Go) · `mtime_ms` (Rust, C++) | `number` \| `null`                                                 |          | The static file's modification time in milliseconds, for the stale guard. |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                     | `string` \| `null`                                                 |          | The static project file path (used when `bytes` is empty).                |
| `version` (TypeScript, Java, Python, Rust, C++) · `Version` (C#, Go)               | `string` \| `null`                                                 |          | The static file's version/save stamp, for the stale guard.                |

## AeLiveSnapshot {#AeLiveSnapshot}

The rows of a live After Effects extraction (a project database).

| Name                                                                                                    | Type                                                           | Required | Description                                                                  |
| ------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------- |
| `cameras` (TypeScript, Java, Python, Rust, C++) · `Cameras` (C#, Go)                                    | [AeCameraRow](/reference/sdk/models/a#AeCameraRow)[]           |          | The `cameras` rows.                                                          |
| `compositions` (TypeScript, Java, Python, Rust, C++) · `Compositions` (C#, Go)                          | [AeCompositionRow](/reference/sdk/models/a#AeCompositionRow)[] |          | The `compositions` rows.                                                     |
| `effects` (TypeScript, Java, Python, Rust, C++) · `Effects` (C#, Go)                                    | [AeEffectRow](/reference/sdk/models/a#AeEffectRow)[]           |          | The `effects` rows.                                                          |
| `expressions` (TypeScript, Java, Python, Rust, C++) · `Expressions` (C#, Go)                            | [AeExpressionRow](/reference/sdk/models/a#AeExpressionRow)[]   |          | The `expressions` rows.                                                      |
| `keyframes` (TypeScript, Java, Python, Rust, C++) · `Keyframes` (C#, Go)                                | [AeKeyframeRow](/reference/sdk/models/a#AeKeyframeRow)[]       |          | The `keyframes` rows.                                                        |
| `layers` (TypeScript, Java, Python, Rust, C++) · `Layers` (C#, Go)                                      | [AeLayerRow](/reference/sdk/models/a#AeLayerRow)[]             |          | The `layers` rows, in extraction order.                                      |
| `lights` (TypeScript, Java, Python, Rust, C++) · `Lights` (C#, Go)                                      | [AeLightRow](/reference/sdk/models/a#AeLightRow)[]             |          | The `lights` rows.                                                           |
| `markers` (TypeScript, Java, Python, Rust, C++) · `Markers` (C#, Go)                                    | [AeMarkerRow](/reference/sdk/models/a#AeMarkerRow)[]           |          | The `markers` rows.                                                          |
| `masks` (TypeScript, Java, Python, Rust, C++) · `Masks` (C#, Go)                                        | [AeMaskRow](/reference/sdk/models/a#AeMaskRow)[]               |          | The `masks` rows.                                                            |
| `mattes` (TypeScript, Java, Python, Rust, C++) · `Mattes` (C#, Go)                                      | [AeMatteRow](/reference/sdk/models/a#AeMatteRow)[]             |          | The `mattes` rows.                                                           |
| `schemaVersion` (TypeScript, Java, Python) · `SchemaVersion` (C#, Go) · `schema_version` (Rust, C++)    | `integer` \| `null`                                            |          | The extraction schema version.                                               |
| `shape` (TypeScript, Java, Python, Rust, C++) · `Shape` (C#, Go)                                        | [AeShapeRow](/reference/sdk/models/a#AeShapeRow)[]             |          | The `shape` rows.                                                            |
| `solid` (TypeScript, Java, Python, Rust, C++) · `Solid` (C#, Go)                                        | [AeSolidRow](/reference/sdk/models/a#AeSolidRow)[]             |          | The `solid` rows.                                                            |
| `sourceChecksum` (TypeScript, Java, Python) · `SourceChecksum` (C#, Go) · `source_checksum` (Rust, C++) | `string` \| `null`                                             |          | The static project's checksum, for the stale guard.                          |
| `sourceFile` (TypeScript, Java, Python) · `SourceFile` (C#, Go) · `source_file` (Rust, C++)             | `string` \| `null`                                             |          | The static project file the extraction came from, when known.                |
| `sourceMtimeMs` (TypeScript, Java, Python) · `SourceMtimeMs` (C#, Go) · `source_mtime_ms` (Rust, C++)   | `number` \| `null`                                             |          | The static project's modification time in milliseconds, for the stale guard. |
| `sourceVersion` (TypeScript, Java, Python) · `SourceVersion` (C#, Go) · `source_version` (Rust, C++)    | `string` \| `null`                                             |          | The static project's version/save stamp, for the stale guard.                |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)                                          | [AeTextRow](/reference/sdk/models/a#AeTextRow)[]               |          | The `text` rows.                                                             |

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

## AeMask {#AeMask}

A normalized layer mask.

| Name                                                                                  | Type                                                     | Required | Description                                                                                |
| ------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------ |
| `expansion` (TypeScript, Java, Python, Rust, C++) · `Expansion` (C#, Go)              | `number`                                                 |          | The mask expansion in pixels.                                                              |
| `featherX` (TypeScript, Java, Python) · `FeatherX` (C#, Go) · `feather_x` (Rust, C++) | `number`                                                 |          | The horizontal feather in pixels.                                                          |
| `featherY` (TypeScript, Java, Python) · `FeatherY` (C#, Go) · `feather_y` (Rust, C++) | `number`                                                 |          | The vertical feather in pixels.                                                            |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)                      | `integer`                                                |          | The 1-based mask index.                                                                    |
| `inverted` (TypeScript, Java, Python, Rust, C++) · `Inverted` (C#, Go)                | `boolean`                                                |          | Whether the mask is inverted.                                                              |
| `mode` (TypeScript, Java, Python, Rust, C++) · `Mode` (C#, Go)                        | `string`                                                 |          | The mask mode (`add`, `subtract`, `intersect`, `lighten`, `darken`, `difference`, `none`). |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                       |          | The mask name.                                                                             |
| `opacity` (TypeScript, Java, Python, Rust, C++) · `Opacity` (C#, Go)                  | `number`                                                 |          | The mask opacity in percent.                                                               |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                        | `object` \| `null`                                       |          | The mask path (static or first key).                                                       |
| `pathKeys` (TypeScript, Java, Python) · `PathKeys` (C#, Go) · `path_keys` (Rust, C++) | [AeMaskPathKey](/reference/sdk/models/a#AeMaskPathKey)[] |          | The animated path keys.                                                                    |

## AeMaskPathKey {#AeMaskPathKey}

One key of an animated mask path.

| Name                                                               | Type                                           | Required | Description                                           |
| ------------------------------------------------------------------ | ---------------------------------------------- | -------- | ----------------------------------------------------- |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go) | [OsbEasing](/reference/sdk/models/o#OsbEasing) |          | The named easing of the segment starting at this key. |
| `hold` (TypeScript, Java, Python, Rust, C++) · `Hold` (C#, Go)     | `boolean`                                      |          | Whether the segment holds.                            |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)     | `number`                                       |          | The composition time in milliseconds.                 |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go)   | `object` \| `null`                             |          | The path at this key.                                 |

## AeMaskRow {#AeMaskRow}

A `masks` row of a live After Effects extraction.

| Name                                                                               | Type               | Required | Description                                                                                |
| ---------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------------------ |
| `expansion` (TypeScript, Java, Python, Rust, C++) · `Expansion` (C#, Go)           | `number`           |          | The mask expansion in pixels.                                                              |
| `feather_x` (TypeScript, Java, Python, Rust, C++) · `Feather_x` (C#, Go)           | `number`           |          | The horizontal feather in pixels.                                                          |
| `feather_y` (TypeScript, Java, Python, Rust, C++) · `Feather_y` (C#, Go)           | `number`           |          | The vertical feather in pixels.                                                            |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                         | `integer`          |          | The row id.                                                                                |
| `inverted` (TypeScript, Java, Python, Rust, C++) · `Inverted` (C#, Go)             | `boolean`          |          | Whether the mask is inverted.                                                              |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)             | `integer`          |          | The layer row id.                                                                          |
| `mask_index` (TypeScript, Java, Python, Rust, C++) · `Mask_index` (C#, Go)         | `integer`          |          | The 1-based mask index in the mask parade.                                                 |
| `mode` (TypeScript, Java, Python, Rust, C++) · `Mode` (C#, Go)                     | `string`           |          | The mask mode (`add`, `subtract`, `intersect`, `lighten`, `darken`, `difference`, `none`). |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                     | `string` \| `null` |          | The mask name.                                                                             |
| `opacity` (TypeScript, Java, Python, Rust, C++) · `Opacity` (C#, Go)               | `number`           |          | The mask opacity in percent.                                                               |
| `path_json` (TypeScript, Java, Python, Rust, C++) · `Path_json` (C#, Go)           | `string` \| `null` |          | The mask path as JSON (`{ "vertices": [...], "closed": true }`, or an array of subpaths).  |
| `path_keys_json` (TypeScript, Java, Python, Rust, C++) · `Path_keys_json` (C#, Go) | `string` \| `null` |          | The animated mask path keys as JSON (`[{ "time": 0, "value": {...} }]` or ms).             |

## AeMatteRow {#AeMatteRow}

A `mattes` row of a live After Effects extraction.

| Name                                                                                     | Type                | Required | Description                                                        |
| ---------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------ |
| `id` (TypeScript, Java, Python, Rust, C++) · `Id` (C#, Go)                               | `integer`           |          | The row id.                                                        |
| `inverted` (TypeScript, Java, Python, Rust, C++) · `Inverted` (C#, Go)                   | `boolean`           |          | Whether the matte is inverted.                                     |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)                   | `integer`           |          | The layer row id the matte applies to.                             |
| `linked` (TypeScript, Java, Python, Rust, C++) · `Linked` (C#, Go)                       | `boolean`           |          | Whether the matte is linked to the source layer (`setTrackMatte`). |
| `matte_ae_layer_id` (TypeScript, Java, Python, Rust, C++) · `Matte_ae_layer_id` (C#, Go) | `integer` \| `null` |          | The After Effects layer id of the matte layer.                     |
| `matte_layer_id` (TypeScript, Java, Python, Rust, C++) · `Matte_layer_id` (C#, Go)       | `integer` \| `null` |          | The matte layer row id.                                            |
| `matte_layer_index` (TypeScript, Java, Python, Rust, C++) · `Matte_layer_index` (C#, Go) | `number` \| `null`  |          | The matte layer index in the composition.                          |
| `matte_layer_name` (TypeScript, Java, Python, Rust, C++) · `Matte_layer_name` (C#, Go)   | `string` \| `null`  |          | The matte layer name.                                              |
| `mode` (TypeScript, Java, Python, Rust, C++) · `Mode` (C#, Go)                           | `string`            |          | The matte mode (`alpha`, `alphaInverted`, `luma`, `lumaInverted`). |

## AeMeshVertex {#AeMeshVertex}

One Mesh Warp vertex.

| Name                                                                   | Type       | Required | Description          |
| ---------------------------------------------------------------------- | ---------- | -------- | -------------------- |
| `bottom` (TypeScript, Java, Python, Rust, C++) · `Bottom` (C#, Go)     | `number`[] |          | The bottom handle.   |
| `left` (TypeScript, Java, Python, Rust, C++) · `Left` (C#, Go)         | `number`[] |          | The left handle.     |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go) | `number`[] |          | The vertex position. |
| `right` (TypeScript, Java, Python, Rust, C++) · `Right` (C#, Go)       | `number`[] |          | The right handle.    |
| `top` (TypeScript, Java, Python, Rust, C++) · `Top` (C#, Go)           | `number`[] |          | The top handle.      |

## AeMeshWarp {#AeMeshWarp}

A Mesh Warp effect's arbitrary data.

| Name                                                                   | Type                                                   | Required | Description                                |
| ---------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------ |
| `columns` (TypeScript, Java, Python, Rust, C++) · `Columns` (C#, Go)   | `integer`                                              |          | The number of grid columns (vertices - 1). |
| `rows` (TypeScript, Java, Python, Rust, C++) · `Rows` (C#, Go)         | `integer`                                              |          | The number of grid rows (vertices - 1).    |
| `tail` (TypeScript, Java, Python, Rust, C++) · `Tail` (C#, Go)         | `integer`[]                                            |          | The stored tail bytes.                     |
| `vertices` (TypeScript, Java, Python, Rust, C++) · `Vertices` (C#, Go) | [AeMeshVertex](/reference/sdk/models/a#AeMeshVertex)[] |          | Per-vertex position and four tangents.     |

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

| Name                                                                       | Type                                                                   | Required | Description                                                                                                                                      |
| -------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enrichment` (TypeScript, Java, Python, Rust, C++) · `Enrichment` (C#, Go) | [AeLiveEnrichment](/reference/sdk/models/a#AeLiveEnrichment) \| `null` |          | An optional static `.aep`/`.aepx` project used to fill missing structural metadata and act as a differential oracle; live values and timing win. |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go)       | [AeParseOptions](/reference/sdk/models/a#AeParseOptions) \| `null`     |          | How keyframes are parsed (custom easing intensity, ...).                                                                                         |
| `snapshot` (TypeScript, Java, Python, Rust, C++) · `Snapshot` (C#, Go)     | [AeLiveSnapshot](/reference/sdk/models/a#AeLiveSnapshot)               | yes      | The rows (from `Project.snapshotAe` or a live extraction).                                                                                       |

## AeParseOptions {#AeParseOptions}

How After Effects keyframes are turned into toolkit keyframes.

| Name                                                                                                       | Type                | Required | Description                                                                                                                           |
| ---------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `customEasing` (TypeScript, Java, Python) · `CustomEasing` (C#, Go) · `custom_easing` (Rust, C++)          | `boolean` \| `null` |          | Whether segments keep their exact After Effects curve (`true` by default); `false` uses the named easing instead (linear when none).  |
| `easingIntensity` (TypeScript, Java, Python) · `EasingIntensity` (C#, Go) · `easing_intensity` (Rust, C++) | `number` \| `null`  |          | The intensity of custom (bezier) easings; [`AE_EASING_INTENSITY`] by default. `1` keeps the exact speed/influence cubic-bezier curve. |
| `projectRoot` (TypeScript, Java, Python) · `ProjectRoot` (C#, Go) · `project_root` (Rust, C++)             | `string` \| `null`  |          | The project root used to turn absolute footage paths into relative ones.                                                              |

## AePrimitive3d {#AePrimitive3d}

A native parametric 3D primitive layer rendered with CPU 3D projection.

| Name                                                                                     | Type               | Required | Description                                               |
| ---------------------------------------------------------------------------------------- | ------------------ | -------- | --------------------------------------------------------- |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                         | `string` \| `null` |          | Base color (`#rrggbb`).                                   |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | `string`           |          | `cube`, `sphere`, `plane`, `torus`, `cone` or `cylinder`. |
| `rings` (TypeScript, Java, Python, Rust, C++) · `Rings` (C#, Go)                         | `integer`          |          | Latitude/ring segments.                                   |
| `rotationX` (TypeScript, Java, Python) · `RotationX` (C#, Go) · `rotation_x` (Rust, C++) | `number`           |          | X rotation in degrees.                                    |
| `rotationY` (TypeScript, Java, Python) · `RotationY` (C#, Go) · `rotation_y` (Rust, C++) | `number`           |          | Y rotation in degrees.                                    |
| `rotationZ` (TypeScript, Java, Python) · `RotationZ` (C#, Go) · `rotation_z` (Rust, C++) | `number`           |          | Z rotation in degrees.                                    |
| `segments` (TypeScript, Java, Python, Rust, C++) · `Segments` (C#, Go)                   | `integer`          |          | Longitude/radial segments.                                |
| `sizeX` (TypeScript, Java, Python) · `SizeX` (C#, Go) · `size_x` (Rust, C++)             | `number`           |          | Width in composition pixels.                              |
| `sizeY` (TypeScript, Java, Python) · `SizeY` (C#, Go) · `size_y` (Rust, C++)             | `number`           |          | Height in composition pixels.                             |
| `sizeZ` (TypeScript, Java, Python) · `SizeZ` (C#, Go) · `size_z` (Rust, C++)             | `number`           |          | Depth in composition pixels.                              |
| `wireframe` (TypeScript, Java, Python, Rust, C++) · `Wireframe` (C#, Go)                 | `boolean`          |          | Draw face outlines instead of filled faces.               |

## AeProject {#AeProject}

An After Effects project in storyboard units.

| Name                                                                                                          | Type                                                           | Required | Description                                                                         |
| ------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------- |
| `adobeCache` (TypeScript, Java, Python) · `AdobeCache` (C#, Go) · `adobe_cache` (Rust, C++)                   | [AeAdobeCache](/reference/sdk/models/a#AeAdobeCache) \| `null` |          | Adobe disk-cache settings/data stored in the `.aep`/`.aepx` document, when present. |
| `bitDepth` (TypeScript, Java, Python) · `BitDepth` (C#, Go) · `bit_depth` (Rust, C++)                         | `integer`                                                      |          | Bits per channel (8, 16 or 32).                                                     |
| `diagnostics` (TypeScript, Java, Python, Rust, C++) · `Diagnostics` (C#, Go)                                  | [AeDiagnostic](/reference/sdk/models/a#AeDiagnostic)[]         |          | Diagnostics from optional static enrichment or row normalization.                   |
| `expressionEngine` (TypeScript, Java, Python) · `ExpressionEngine` (C#, Go) · `expression_engine` (Rust, C++) | `string`                                                       |          | The expression engine (`javascript-1.0`/`extendscript`), when known.                |
| `items` (TypeScript, Java, Python, Rust, C++) · `Items` (C#, Go)                                              | [AeItem](/reference/sdk/models/a#AeItem)[]                     | yes      | Every item, depth-first; folders, compositions and footage.                         |

## AeProjectionMode {#AeProjectionMode}

How 3D layers and cameras are projected into storyboard sprites.

One of `"auto"`, `"flat2d"`, `"orthographic"`, `"perspective"`.

## AePuppet {#AePuppet}

Puppet pin data on a layer.

| Name                                                                 | Type                                                 | Required | Description                           |
| -------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------- |
| `enabled` (TypeScript, Java, Python, Rust, C++) · `Enabled` (C#, Go) | `boolean`                                            |          | Whether the puppet effect is enabled. |
| `mesh` (TypeScript, Java, Python, Rust, C++) · `Mesh` (C#, Go)       | `object` \| `null`                                   |          | Raw mesh/advanced data as JSON.       |
| `pins` (TypeScript, Java, Python, Rust, C++) · `Pins` (C#, Go)       | [AePuppetPin](/reference/sdk/models/a#AePuppetPin)[] |          | The pins.                             |

## AePuppetPin {#AePuppetPin}

One Puppet pin with position, starch, bend and advanced/overlap data.

| Name                                                                                              | Type                 | Required | Description                                                              |
| ------------------------------------------------------------------------------------------------- | -------------------- | -------- | ------------------------------------------------------------------------ |
| `advanced` (TypeScript, Java, Python, Rust, C++) · `Advanced` (C#, Go)                            | `object` \| `null`   |          | Advanced puppet options as JSON.                                         |
| `bend` (TypeScript, Java, Python, Rust, C++) · `Bend` (C#, Go)                                    | `number`             |          | Bend amount in percent/degrees.                                          |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                    | `string` \| `null`   |          | Pin name.                                                                |
| `overlap` (TypeScript, Java, Python, Rust, C++) · `Overlap` (C#, Go)                              | `object` \| `null`   |          | Overlap/overlay options as JSON.                                         |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go)                            | `number`[]           |          | Current pin position `[x, y]` (normalized `0..1` or pixels when &gt; 2). |
| `restPosition` (TypeScript, Java, Python) · `RestPosition` (C#, Go) · `rest_position` (Rust, C++) | `number`[] \| `null` |          | Rest position `[x, y]` at binding time.                                  |
| `starch` (TypeScript, Java, Python, Rust, C++) · `Starch` (C#, Go)                                | `number`             |          | Starch amount in percent.                                                |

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

| Name                                                                                                          | Type                | Required | Description                                                    |
| ------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | -------------------------------------------------------------- |
| `dashGap` (TypeScript, Java, Python) · `DashGap` (C#, Go) · `dash_gap` (Rust, C++)                            | `number` \| `null`  |          | The dashGap field of AeShape.                                  |
| `dashOffset` (TypeScript, Java, Python) · `DashOffset` (C#, Go) · `dash_offset` (Rust, C++)                   | `number` \| `null`  |          | The dashOffset field of AeShape.                               |
| `dashSpacing` (TypeScript, Java, Python) · `DashSpacing` (C#, Go) · `dash_spacing` (Rust, C++)                | `number` \| `null`  |          | The dashSpacing field of AeShape.                              |
| `fillColor` (TypeScript, Java, Python) · `FillColor` (C#, Go) · `fill_color` (Rust, C++)                      | `string` \| `null`  |          | The fill color (`#rrggbb`), when read from the vector paint.   |
| `fillComposite` (TypeScript, Java, Python) · `FillComposite` (C#, Go) · `fill_composite` (Rust, C++)          | `string` \| `null`  |          | The fillComposite field of AeShape.                            |
| `fillOpacity` (TypeScript, Java, Python) · `FillOpacity` (C#, Go) · `fill_opacity` (Rust, C++)                | `number` \| `null`  |          | The fill opacity in percent.                                   |
| `gradientEndX` (TypeScript, Java, Python) · `GradientEndX` (C#, Go) · `gradient_end_x` (Rust, C++)            | `number` \| `null`  |          | The gradient end point.                                        |
| `gradientEndY` (TypeScript, Java, Python) · `GradientEndY` (C#, Go) · `gradient_end_y` (Rust, C++)            | `number` \| `null`  |          | The gradient end point.                                        |
| `gradientStartX` (TypeScript, Java, Python) · `GradientStartX` (C#, Go) · `gradient_start_x` (Rust, C++)      | `number` \| `null`  |          | The gradient start point.                                      |
| `gradientStartY` (TypeScript, Java, Python) · `GradientStartY` (C#, Go) · `gradient_start_y` (Rust, C++)      | `number` \| `null`  |          | The gradient start point.                                      |
| `gradientType` (TypeScript, Java, Python) · `GradientType` (C#, Go) · `gradient_type` (Rust, C++)             | `string` \| `null`  |          | The gradient type (`linear`, `radial`).                        |
| `groupAnchorX` (TypeScript, Java, Python) · `GroupAnchorX` (C#, Go) · `group_anchor_x` (Rust, C++)            | `number` \| `null`  |          | Shape group transform anchor x.                                |
| `groupAnchorY` (TypeScript, Java, Python) · `GroupAnchorY` (C#, Go) · `group_anchor_y` (Rust, C++)            | `number` \| `null`  |          | Shape group transform anchor y.                                |
| `groupOpacity` (TypeScript, Java, Python) · `GroupOpacity` (C#, Go) · `group_opacity` (Rust, C++)             | `number` \| `null`  |          | Shape group opacity in percent.                                |
| `groupPath` (TypeScript, Java, Python) · `GroupPath` (C#, Go) · `group_path` (Rust, C++)                      | `string` \| `null`  |          | The shape group path (`name/name`), when nested.               |
| `groupPositionX` (TypeScript, Java, Python) · `GroupPositionX` (C#, Go) · `group_position_x` (Rust, C++)      | `number` \| `null`  |          | Shape group transform position x.                              |
| `groupPositionY` (TypeScript, Java, Python) · `GroupPositionY` (C#, Go) · `group_position_y` (Rust, C++)      | `number` \| `null`  |          | Shape group transform position y.                              |
| `groupRotation` (TypeScript, Java, Python) · `GroupRotation` (C#, Go) · `group_rotation` (Rust, C++)          | `number` \| `null`  |          | Shape group transform rotation in degrees.                     |
| `groupScaleX` (TypeScript, Java, Python) · `GroupScaleX` (C#, Go) · `group_scale_x` (Rust, C++)               | `number` \| `null`  |          | Shape group transform scale x (percent).                       |
| `groupScaleY` (TypeScript, Java, Python) · `GroupScaleY` (C#, Go) · `group_scale_y` (Rust, C++)               | `number` \| `null`  |          | Shape group transform scale y (percent).                       |
| `hasDash` (TypeScript, Java, Python) · `HasDash` (C#, Go) · `has_dash` (Rust, C++)                            | `boolean`           |          | The hasDash field of AeShape.                                  |
| `hasFill` (TypeScript, Java, Python) · `HasFill` (C#, Go) · `has_fill` (Rust, C++)                            | `boolean`           |          | The hasFill field of AeShape.                                  |
| `hasStroke` (TypeScript, Java, Python) · `HasStroke` (C#, Go) · `has_stroke` (Rust, C++)                      | `boolean`           |          | The hasStroke field of AeShape.                                |
| `innerRadius` (TypeScript, Java, Python) · `InnerRadius` (C#, Go) · `inner_radius` (Rust, C++)                | `number` \| `null`  |          | The innerRadius field of AeShape.                              |
| `innerRoundness` (TypeScript, Java, Python) · `InnerRoundness` (C#, Go) · `inner_roundness` (Rust, C++)       | `number` \| `null`  |          | The innerRoundness field of AeShape.                           |
| `lineCap` (TypeScript, Java, Python) · `LineCap` (C#, Go) · `line_cap` (Rust, C++)                            | `string` \| `null`  |          | The lineCap field of AeShape.                                  |
| `lineJoin` (TypeScript, Java, Python) · `LineJoin` (C#, Go) · `line_join` (Rust, C++)                         | `string` \| `null`  |          | The lineJoin field of AeShape.                                 |
| `lineMiterLimit` (TypeScript, Java, Python) · `LineMiterLimit` (C#, Go) · `line_miter_limit` (Rust, C++)      | `number` \| `null`  |          | The lineMiterLimit field of AeShape.                           |
| `mergeMode` (TypeScript, Java, Python) · `MergeMode` (C#, Go) · `merge_mode` (Rust, C++)                      | `integer` \| `null` |          | Merge Paths mode code.                                         |
| `offsetAmount` (TypeScript, Java, Python) · `OffsetAmount` (C#, Go) · `offset_amount` (Rust, C++)             | `number` \| `null`  |          | Offset Paths amount.                                           |
| `operators` (TypeScript, Java, Python, Rust, C++) · `Operators` (C#, Go)                                      | `object` \| `null`  |          | Any additional shape operators as JSON.                        |
| `outerRadius` (TypeScript, Java, Python) · `OuterRadius` (C#, Go) · `outer_radius` (Rust, C++)                | `number` \| `null`  |          | The outerRadius field of AeShape.                              |
| `outerRoundness` (TypeScript, Java, Python) · `OuterRoundness` (C#, Go) · `outer_roundness` (Rust, C++)       | `number` \| `null`  |          | The outerRoundness field of AeShape.                           |
| `polyPoints` (TypeScript, Java, Python) · `PolyPoints` (C#, Go) · `poly_points` (Rust, C++)                   | `number` \| `null`  |          | The polyPoints field of AeShape.                               |
| `posOffsetX` (TypeScript, Java, Python) · `PosOffsetX` (C#, Go) · `pos_offset_x` (Rust, C++)                  | `number` \| `null`  |          | The posOffsetX field of AeShape.                               |
| `posOffsetY` (TypeScript, Java, Python) · `PosOffsetY` (C#, Go) · `pos_offset_y` (Rust, C++)                  | `number` \| `null`  |          | The posOffsetY field of AeShape.                               |
| `puckerAmount` (TypeScript, Java, Python) · `PuckerAmount` (C#, Go) · `pucker_amount` (Rust, C++)             | `number` \| `null`  |          | Pucker & Bloat amount.                                         |
| `rectRoundness` (TypeScript, Java, Python) · `RectRoundness` (C#, Go) · `rect_roundness` (Rust, C++)          | `number` \| `null`  |          | The rectRoundness field of AeShape.                            |
| `repeaterCopies` (TypeScript, Java, Python) · `RepeaterCopies` (C#, Go) · `repeater_copies` (Rust, C++)       | `number` \| `null`  |          | Repeater copies.                                               |
| `repeaterOffsetX` (TypeScript, Java, Python) · `RepeaterOffsetX` (C#, Go) · `repeater_offset_x` (Rust, C++)   | `number` \| `null`  |          | Repeater offset x.                                             |
| `repeaterOffsetY` (TypeScript, Java, Python) · `RepeaterOffsetY` (C#, Go) · `repeater_offset_y` (Rust, C++)   | `number` \| `null`  |          | Repeater offset y.                                             |
| `repeaterRotation` (TypeScript, Java, Python) · `RepeaterRotation` (C#, Go) · `repeater_rotation` (Rust, C++) | `number` \| `null`  |          | Repeater rotation in degrees.                                  |
| `repeaterScale` (TypeScript, Java, Python) · `RepeaterScale` (C#, Go) · `repeater_scale` (Rust, C++)          | `number` \| `null`  |          | Repeater scale in percent.                                     |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go)                                        | `number` \| `null`  |          | The rotation field of AeShape.                                 |
| `roundRadius` (TypeScript, Java, Python) · `RoundRadius` (C#, Go) · `round_radius` (Rust, C++)                | `number` \| `null`  |          | Round Corners radius.                                          |
| `shapeSizeX` (TypeScript, Java, Python) · `ShapeSizeX` (C#, Go) · `shape_size_x` (Rust, C++)                  | `number` \| `null`  |          | The shapeSizeX field of AeShape.                               |
| `shapeSizeY` (TypeScript, Java, Python) · `ShapeSizeY` (C#, Go) · `shape_size_y` (Rust, C++)                  | `number` \| `null`  |          | The shapeSizeY field of AeShape.                               |
| `shapeType` (TypeScript, Java, Python) · `ShapeType` (C#, Go) · `shape_type` (Rust, C++)                      | `string`            |          | The geometry kind (`rect`, `ellipse`, `star`, `path`).         |
| `skew` (TypeScript, Java, Python, Rust, C++) · `Skew` (C#, Go)                                                | `number` \| `null`  |          | The skew field of AeShape.                                     |
| `skewAxis` (TypeScript, Java, Python) · `SkewAxis` (C#, Go) · `skew_axis` (Rust, C++)                         | `number` \| `null`  |          | The skewAxis field of AeShape.                                 |
| `strokeColor` (TypeScript, Java, Python) · `StrokeColor` (C#, Go) · `stroke_color` (Rust, C++)                | `string` \| `null`  |          | The stroke color (`#rrggbb`), when read from the vector paint. |
| `strokeOpacity` (TypeScript, Java, Python) · `StrokeOpacity` (C#, Go) · `stroke_opacity` (Rust, C++)          | `number` \| `null`  |          | The stroke opacity in percent.                                 |
| `strokeWidth` (TypeScript, Java, Python) · `StrokeWidth` (C#, Go) · `stroke_width` (Rust, C++)                | `number` \| `null`  |          | The strokeWidth field of AeShape.                              |
| `trimEnd` (TypeScript, Java, Python) · `TrimEnd` (C#, Go) · `trim_end` (Rust, C++)                            | `number` \| `null`  |          | Trim Paths end in percent.                                     |
| `trimOffset` (TypeScript, Java, Python) · `TrimOffset` (C#, Go) · `trim_offset` (Rust, C++)                   | `number` \| `null`  |          | Trim Paths offset in degrees.                                  |
| `trimStart` (TypeScript, Java, Python) · `TrimStart` (C#, Go) · `trim_start` (Rust, C++)                      | `number` \| `null`  |          | Trim Paths start in percent.                                   |
| `twistAngle` (TypeScript, Java, Python) · `TwistAngle` (C#, Go) · `twist_angle` (Rust, C++)                   | `number` \| `null`  |          | Twist angle in degrees.                                        |
| `verticesJson` (TypeScript, Java, Python) · `VerticesJson` (C#, Go) · `vertices_json` (Rust, C++)             | `string` \| `null`  |          | The verticesJson field of AeShape.                             |
| `wiggleAmount` (TypeScript, Java, Python) · `WiggleAmount` (C#, Go) · `wiggle_amount` (Rust, C++)             | `number` \| `null`  |          | Wiggle Paths size.                                             |
| `wiggleFrequency` (TypeScript, Java, Python) · `WiggleFrequency` (C#, Go) · `wiggle_frequency` (Rust, C++)    | `number` \| `null`  |          | Wiggle Paths frequency.                                        |
| `zigzagRidges` (TypeScript, Java, Python) · `ZigzagRidges` (C#, Go) · `zigzag_ridges` (Rust, C++)             | `number` \| `null`  |          | Zig Zag ridges per segment.                                    |
| `zigzagSize` (TypeScript, Java, Python) · `ZigzagSize` (C#, Go) · `zigzag_size` (Rust, C++)                   | `number` \| `null`  |          | Zig Zag size.                                                  |

## AeShapeRow {#AeShapeRow}

A `shape` row of a live After Effects extraction.

| Name                                                                                     | Type                | Required | Description                                |
| ---------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------ |
| `dash_gap` (TypeScript, Java, Python, Rust, C++) · `Dash_gap` (C#, Go)                   | `number` \| `null`  |          | The dash_gap field of AeShapeRow.          |
| `dash_offset` (TypeScript, Java, Python, Rust, C++) · `Dash_offset` (C#, Go)             | `number` \| `null`  |          | The dash_offset field of AeShapeRow.       |
| `dash_spacing` (TypeScript, Java, Python, Rust, C++) · `Dash_spacing` (C#, Go)           | `number` \| `null`  |          | The dash_spacing field of AeShapeRow.      |
| `fill_composite` (TypeScript, Java, Python, Rust, C++) · `Fill_composite` (C#, Go)       | `string` \| `null`  |          | The fill_composite field of AeShapeRow.    |
| `fill_opacity` (TypeScript, Java, Python, Rust, C++) · `Fill_opacity` (C#, Go)           | `number` \| `null`  |          | The fill_opacity field of AeShapeRow.      |
| `gradient_end_x` (TypeScript, Java, Python, Rust, C++) · `Gradient_end_x` (C#, Go)       | `number` \| `null`  |          | The gradient_end_x field of AeShapeRow.    |
| `gradient_end_y` (TypeScript, Java, Python, Rust, C++) · `Gradient_end_y` (C#, Go)       | `number` \| `null`  |          | The gradient_end_y field of AeShapeRow.    |
| `gradient_start_x` (TypeScript, Java, Python, Rust, C++) · `Gradient_start_x` (C#, Go)   | `number` \| `null`  |          | The gradient_start_x field of AeShapeRow.  |
| `gradient_start_y` (TypeScript, Java, Python, Rust, C++) · `Gradient_start_y` (C#, Go)   | `number` \| `null`  |          | The gradient_start_y field of AeShapeRow.  |
| `gradient_type` (TypeScript, Java, Python, Rust, C++) · `Gradient_type` (C#, Go)         | `string` \| `null`  |          | The gradient_type field of AeShapeRow.     |
| `group_path` (TypeScript, Java, Python, Rust, C++) · `Group_path` (C#, Go)               | `string` \| `null`  |          | The group_path field of AeShapeRow.        |
| `has_dash` (TypeScript, Java, Python, Rust, C++) · `Has_dash` (C#, Go)                   | `boolean`           |          | The has_dash field of AeShapeRow.          |
| `has_fill` (TypeScript, Java, Python, Rust, C++) · `Has_fill` (C#, Go)                   | `boolean`           |          | The has_fill field of AeShapeRow.          |
| `has_stroke` (TypeScript, Java, Python, Rust, C++) · `Has_stroke` (C#, Go)               | `boolean`           |          | The has_stroke field of AeShapeRow.        |
| `inner_radius` (TypeScript, Java, Python, Rust, C++) · `Inner_radius` (C#, Go)           | `number` \| `null`  |          | The inner_radius field of AeShapeRow.      |
| `inner_roundness` (TypeScript, Java, Python, Rust, C++) · `Inner_roundness` (C#, Go)     | `number` \| `null`  |          | The inner_roundness field of AeShapeRow.   |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)                   | `integer`           |          | The layer_id field of AeShapeRow.          |
| `line_cap` (TypeScript, Java, Python, Rust, C++) · `Line_cap` (C#, Go)                   | `string` \| `null`  |          | The line_cap field of AeShapeRow.          |
| `line_join` (TypeScript, Java, Python, Rust, C++) · `Line_join` (C#, Go)                 | `string` \| `null`  |          | The line_join field of AeShapeRow.         |
| `line_miter_limit` (TypeScript, Java, Python, Rust, C++) · `Line_miter_limit` (C#, Go)   | `number` \| `null`  |          | The line_miter_limit field of AeShapeRow.  |
| `merge_mode` (TypeScript, Java, Python, Rust, C++) · `Merge_mode` (C#, Go)               | `integer` \| `null` |          | The merge_mode field of AeShapeRow.        |
| `offset_amount` (TypeScript, Java, Python, Rust, C++) · `Offset_amount` (C#, Go)         | `number` \| `null`  |          | The offset_amount field of AeShapeRow.     |
| `operators_json` (TypeScript, Java, Python, Rust, C++) · `Operators_json` (C#, Go)       | `string` \| `null`  |          | The operators_json field of AeShapeRow.    |
| `outer_radius` (TypeScript, Java, Python, Rust, C++) · `Outer_radius` (C#, Go)           | `number` \| `null`  |          | The outer_radius field of AeShapeRow.      |
| `outer_roundness` (TypeScript, Java, Python, Rust, C++) · `Outer_roundness` (C#, Go)     | `number` \| `null`  |          | The outer_roundness field of AeShapeRow.   |
| `poly_points` (TypeScript, Java, Python, Rust, C++) · `Poly_points` (C#, Go)             | `number` \| `null`  |          | The poly_points field of AeShapeRow.       |
| `pos_offset_x` (TypeScript, Java, Python, Rust, C++) · `Pos_offset_x` (C#, Go)           | `number` \| `null`  |          | The pos_offset_x field of AeShapeRow.      |
| `pos_offset_y` (TypeScript, Java, Python, Rust, C++) · `Pos_offset_y` (C#, Go)           | `number` \| `null`  |          | The pos_offset_y field of AeShapeRow.      |
| `pucker_amount` (TypeScript, Java, Python, Rust, C++) · `Pucker_amount` (C#, Go)         | `number` \| `null`  |          | The pucker_amount field of AeShapeRow.     |
| `rect_roundness` (TypeScript, Java, Python, Rust, C++) · `Rect_roundness` (C#, Go)       | `number` \| `null`  |          | The rect_roundness field of AeShapeRow.    |
| `repeater_copies` (TypeScript, Java, Python, Rust, C++) · `Repeater_copies` (C#, Go)     | `number` \| `null`  |          | The repeater_copies field of AeShapeRow.   |
| `repeater_offset_x` (TypeScript, Java, Python, Rust, C++) · `Repeater_offset_x` (C#, Go) | `number` \| `null`  |          | The repeater_offset_x field of AeShapeRow. |
| `repeater_offset_y` (TypeScript, Java, Python, Rust, C++) · `Repeater_offset_y` (C#, Go) | `number` \| `null`  |          | The repeater_offset_y field of AeShapeRow. |
| `repeater_rotation` (TypeScript, Java, Python, Rust, C++) · `Repeater_rotation` (C#, Go) | `number` \| `null`  |          | The repeater_rotation field of AeShapeRow. |
| `repeater_scale` (TypeScript, Java, Python, Rust, C++) · `Repeater_scale` (C#, Go)       | `number` \| `null`  |          | The repeater_scale field of AeShapeRow.    |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go)                   | `number` \| `null`  |          | The rotation field of AeShapeRow.          |
| `round_radius` (TypeScript, Java, Python, Rust, C++) · `Round_radius` (C#, Go)           | `number` \| `null`  |          | The round_radius field of AeShapeRow.      |
| `shape_size_x` (TypeScript, Java, Python, Rust, C++) · `Shape_size_x` (C#, Go)           | `number` \| `null`  |          | The shape_size_x field of AeShapeRow.      |
| `shape_size_y` (TypeScript, Java, Python, Rust, C++) · `Shape_size_y` (C#, Go)           | `number` \| `null`  |          | The shape_size_y field of AeShapeRow.      |
| `shape_type` (TypeScript, Java, Python, Rust, C++) · `Shape_type` (C#, Go)               | `string`            |          | The shape_type field of AeShapeRow.        |
| `skew` (TypeScript, Java, Python, Rust, C++) · `Skew` (C#, Go)                           | `number` \| `null`  |          | The skew field of AeShapeRow.              |
| `skew_axis` (TypeScript, Java, Python, Rust, C++) · `Skew_axis` (C#, Go)                 | `number` \| `null`  |          | The skew_axis field of AeShapeRow.         |
| `stroke_opacity` (TypeScript, Java, Python, Rust, C++) · `Stroke_opacity` (C#, Go)       | `number` \| `null`  |          | The stroke_opacity field of AeShapeRow.    |
| `stroke_width` (TypeScript, Java, Python, Rust, C++) · `Stroke_width` (C#, Go)           | `number` \| `null`  |          | The stroke_width field of AeShapeRow.      |
| `trim_end` (TypeScript, Java, Python, Rust, C++) · `Trim_end` (C#, Go)                   | `number` \| `null`  |          | The trim_end field of AeShapeRow.          |
| `trim_offset` (TypeScript, Java, Python, Rust, C++) · `Trim_offset` (C#, Go)             | `number` \| `null`  |          | The trim_offset field of AeShapeRow.       |
| `trim_start` (TypeScript, Java, Python, Rust, C++) · `Trim_start` (C#, Go)               | `number` \| `null`  |          | The trim_start field of AeShapeRow.        |
| `twist_angle` (TypeScript, Java, Python, Rust, C++) · `Twist_angle` (C#, Go)             | `number` \| `null`  |          | The twist_angle field of AeShapeRow.       |
| `vertices_json` (TypeScript, Java, Python, Rust, C++) · `Vertices_json` (C#, Go)         | `string` \| `null`  |          | The vertices_json field of AeShapeRow.     |
| `wiggle_amount` (TypeScript, Java, Python, Rust, C++) · `Wiggle_amount` (C#, Go)         | `number` \| `null`  |          | The wiggle_amount field of AeShapeRow.     |
| `wiggle_frequency` (TypeScript, Java, Python, Rust, C++) · `Wiggle_frequency` (C#, Go)   | `number` \| `null`  |          | The wiggle_frequency field of AeShapeRow.  |
| `zigzag_ridges` (TypeScript, Java, Python, Rust, C++) · `Zigzag_ridges` (C#, Go)         | `number` \| `null`  |          | The zigzag_ridges field of AeShapeRow.     |
| `zigzag_size` (TypeScript, Java, Python, Rust, C++) · `Zigzag_size` (C#, Go)             | `number` \| `null`  |          | The zigzag_size field of AeShapeRow.       |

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

## AeStaticFormat {#AeStaticFormat}

The on-disk format of an optional static enrichment project.

One of `"aep"`, `"aepx"`.

## AeStoryboardOptions {#AeStoryboardOptions}

Options for [`from_ae_project`].

| Name                                                                                                                                       | Type                                                                             | Required | Description                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `adobeDiskCache` (TypeScript, Java, Python) · `AdobeDiskCache` (C#, Go) · `adobe_disk_cache` (Rust, C++)                                   | `boolean`                                                                        |          | Use Adobe After Effects disk-cache composition frames when the project stores disk-cache settings/data or Adobe cache directories are supplied (true by default; only full-resolution complete composition frames are used). |
| `adobeDiskCacheDirectories` (TypeScript, Java, Python) · `AdobeDiskCacheDirectories` (C#, Go) · `adobe_disk_cache_directories` (Rust, C++) | `string`[]                                                                       |          | Additional Adobe After Effects disk-cache folders to search for full-resolution `.aecache` composition frames (created when missing).                                                                                        |
| `adobeDiskCacheDirectory` (TypeScript, Java, Python) · `AdobeDiskCacheDirectory` (C#, Go) · `adobe_disk_cache_directory` (Rust, C++)       | `string` \| `null`                                                               |          | Adobe After Effects disk-cache folder (created when missing). When unset, the project's stored cache directory and/or the directory list below are used.                                                                     |
| `animationFrameRate` (TypeScript, Java, Python) · `AnimationFrameRate` (C#, Go) · `animation_frame_rate` (Rust, C++)                       | `number` \| `null`                                                               |          | Frame rate for automatically baked texture animations (default: the composition frame rate, then 30 fps).                                                                                                                    |
| `animationScale` (TypeScript, Java, Python) · `AnimationScale` (C#, Go) · `animation_scale` (Rust, C++)                                    | `number` \| `null`                                                               |          | Render resolution multiplier for animation frame sequences (default: `spriteScale`, then 1.0). Scale commands are compensated as well.                                                                                       |
| `assetPrefix` (TypeScript, Java, Python) · `AssetPrefix` (C#, Go) · `asset_prefix` (Rust, C++)                                             | `string`                                                                         |          | Prepended to each asset path (e.g. `sb/`).                                                                                                                                                                                   |
| `assetStripPrefix` (TypeScript, Java, Python) · `AssetStripPrefix` (C#, Go) · `asset_strip_prefix` (Rust, C++)                             | `string`                                                                         |          | Removed from the start of each asset path when present (e.g. `assets/`).                                                                                                                                                     |
| `autoBakeFrames` (TypeScript, Java, Python) · `AutoBakeFrames` (C#, Go) · `auto_bake_frames` (Rust, C++)                                   | `boolean`                                                                        |          | Rasterize per-frame texture animations (CPU, no aerender) for layers whose effects or animated content cannot be represented by commands (default true when a rasterizer is supplied).                                       |
| `backend` (TypeScript, Java, Python, Rust, C++) · `Backend` (C#, Go)                                                                       | [ProcessingBackend](/reference/sdk/models/p#ProcessingBackend)                   |          | Processing backend preference (`auto`/`cpu`/`gpu`; `auto` by default).                                                                                                                                                       |
| `bakeFilter` (TypeScript, Java, Python) · `BakeFilter` (C#, Go) · `bake_filter` (Rust, C++)                                                | [AeBakeFilter](/reference/sdk/models/a#AeBakeFilter) \| `null`                   |          | Fine-grained composition/layer/type/effect/channel/dimension selection.                                                                                                                                                      |
| `bakeTextures` (TypeScript, Java, Python) · `BakeTextures` (C#, Go) · `bake_textures` (Rust, C++)                                          | `boolean`                                                                        |          | Bake shape/text/solid layers into cached textures when a rasterizer is supplied (default true).                                                                                                                              |
| `cache` (TypeScript, Java, Python, Rust, C++) · `Cache` (C#, Go)                                                                           | `boolean`                                                                        |          | Cache generated results and textures in the shared memory/disk cache (true by default; false disables cache reads and writes).                                                                                               |
| `cacheDirectories` (TypeScript, Java, Python) · `CacheDirectories` (C#, Go) · `cache_directories` (Rust, C++)                              | `string`[]                                                                       |          | Cache folder paths (all created when missing; writes go to the first).                                                                                                                                                       |
| `clipToLayer` (TypeScript, Java, Python) · `ClipToLayer` (C#, Go) · `clip_to_layer` (Rust, C++)                                            | `boolean`                                                                        |          | Clip each sprite's commands to its layer's in/out points.                                                                                                                                                                    |
| `composition` (TypeScript, Java, Python, Rust, C++) · `Composition` (C#, Go)                                                               | `string` \| `null`                                                               |          | Bake only the composition with this name (every composition when unset).                                                                                                                                                     |
| `cpuCores` (TypeScript, Java, Python) · `CpuCores` (C#, Go) · `cpu_cores` (Rust, C++)                                                      | `integer`[]                                                                      |          | Explicit logical CPU core indices to use.                                                                                                                                                                                    |
| `defaultLayer` (TypeScript, Java, Python) · `DefaultLayer` (C#, Go) · `default_layer` (Rust, C++)                                          | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`                           |          | The osu! layer for layers without an assigned one (`Background`).                                                                                                                                                            |
| `diskCache` (TypeScript, Java, Python) · `DiskCache` (C#, Go) · `disk_cache` (Rust, C++)                                                   | `boolean`                                                                        |          | Store generated textures and frames on disk instead of only in memory.                                                                                                                                                       |
| `expandPrecompositions` (TypeScript, Java, Python) · `ExpandPrecompositions` (C#, Go) · `expand_precompositions` (Rust, C++)               | `boolean`                                                                        |          | Expand precomposition layers into their child layers (default true).                                                                                                                                                         |
| `expressionEnabled` (TypeScript, Java, Python) · `ExpressionEnabled` (C#, Go) · `expression_enabled` (Rust, C++)                           | `boolean`                                                                        |          | Evaluate enabled property expressions into sampled channels (default true).                                                                                                                                                  |
| `expressionErrors` (TypeScript, Java, Python) · `ExpressionErrors` (C#, Go) · `expression_errors` (Rust, C++)                              | [AeExpressionErrorMode](/reference/sdk/models/a#AeExpressionErrorMode) \| `null` |          | Expression error policy (`fallback` by default).                                                                                                                                                                             |
| `expressionMaxSteps` (TypeScript, Java, Python) · `ExpressionMaxSteps` (C#, Go) · `expression_max_steps` (Rust, C++)                       | `integer` \| `null`                                                              |          | Maximum expression samples per channel (default 10000).                                                                                                                                                                      |
| `expressionSampleStepMs` (TypeScript, Java, Python) · `ExpressionSampleStepMs` (C#, Go) · `expression_sample_step_ms` (Rust, C++)          | `number` \| `null`                                                               |          | Expression sampling step in milliseconds (default 1000 / 60).                                                                                                                                                                |
| `gpuAdapter` (TypeScript, Java, Python) · `GpuAdapter` (C#, Go) · `gpu_adapter` (Rust, C++)                                                | `string` \| `null`                                                               |          | Preferred GPU adapter name substring.                                                                                                                                                                                        |
| `gpuIndex` (TypeScript, Java, Python) · `GpuIndex` (C#, Go) · `gpu_index` (Rust, C++)                                                      | `integer` \| `null`                                                              |          | Explicit GPU adapter index.                                                                                                                                                                                                  |
| `hardwareAcceleration` (TypeScript, Java, Python) · `HardwareAcceleration` (C#, Go) · `hardware_acceleration` (Rust, C++)                  | `boolean`                                                                        |          | Enable GPU hardware acceleration where available (default true; false forces CPU processing and reports GPU-only effects as skipped).                                                                                        |
| `includeInvisible` (TypeScript, Java, Python) · `IncludeInvisible` (C#, Go) · `include_invisible` (Rust, C++)                              | `boolean`                                                                        |          | Include layers that are not visible.                                                                                                                                                                                         |
| `maxBakedFrames` (TypeScript, Java, Python) · `MaxBakedFrames` (C#, Go) · `max_baked_frames` (Rust, C++)                                   | `integer` \| `null`                                                              |          | Maximum number of frames generated for one layer (default 600).                                                                                                                                                              |
| `maxCpuCores` (TypeScript, Java, Python) · `MaxCpuCores` (C#, Go) · `max_cpu_cores` (Rust, C++)                                            | `integer` \| `null`                                                              |          | Maximum CPU worker threads.                                                                                                                                                                                                  |
| `maxGpuFrames` (TypeScript, Java, Python) · `MaxGpuFrames` (C#, Go) · `max_gpu_frames` (Rust, C++)                                         | `integer` \| `null`                                                              |          | Maximum GPU frames allowed in flight.                                                                                                                                                                                        |
| `maxGpuVramMb` (TypeScript, Java, Python) · `MaxGpuVramMb` (C#, Go) · `max_gpu_vram_mb` (Rust, C++)                                        | `integer` \| `null`                                                              |          | Maximum GPU VRAM budget in MiB.                                                                                                                                                                                              |
| `maxMemoryMb` (TypeScript, Java, Python) · `MaxMemoryMb` (C#, Go) · `max_memory_mb` (Rust, C++)                                            | `integer` \| `null`                                                              |          | Maximum CPU memory budget in MiB.                                                                                                                                                                                            |
| `perGlyphText` (TypeScript, Java, Python) · `PerGlyphText` (C#, Go) · `per_glyph_text` (Rust, C++)                                         | `boolean`                                                                        |          | Bake text layers as per-glyph sprites with M/S/R/F/C commands.                                                                                                                                                               |
| `projection` (TypeScript, Java, Python, Rust, C++) · `Projection` (C#, Go)                                                                 | [AeProjectionMode](/reference/sdk/models/a#AeProjectionMode)                     |          | How 3D layers and cameras are projected (`auto` uses perspective 3D for 3D layers/cameras and the flat 2D transform otherwise).                                                                                              |
| `projectionDepthFade` (TypeScript, Java, Python) · `ProjectionDepthFade` (C#, Go) · `projection_depth_fade` (Rust, C++)                    | `boolean`                                                                        |          | Fade/clip layers near or behind the camera (default true).                                                                                                                                                                   |
| `projectionWarp` (TypeScript, Java, Python) · `ProjectionWarp` (C#, Go) · `projection_warp` (Rust, C++)                                    | `boolean`                                                                        |          | Perspective-correctly warp baked 3D textures into screen space (default true). When false, 3D perspective is approximated by sprite channels.                                                                                |
| `segmentBleedMs` (TypeScript, Java, Python) · `SegmentBleedMs` (C#, Go) · `segment_bleed_ms` (Rust, C++)                                   | `number`                                                                         |          | Extra milliseconds rendered on each side of an unsupported-property span when splitting a layer into baked and supported segments.                                                                                           |
| `segmentOverlapMs` (TypeScript, Java, Python) · `SegmentOverlapMs` (C#, Go) · `segment_overlap_ms` (Rust, C++)                             | `number`                                                                         |          | Overlap in milliseconds between baked segments and supported rest segments; gaps smaller than this merge into one baked segment.                                                                                             |
| `spriteScale` (TypeScript, Java, Python) · `SpriteScale` (C#, Go) · `sprite_scale` (Rust, C++)                                             | `number` \| `null`                                                               |          | Render resolution multiplier for single (static) sprite textures (default 1.0). The sprite scale commands are compensated so on-screen size is unchanged.                                                                    |
| `textureDirectory` (TypeScript, Java, Python) · `TextureDirectory` (C#, Go) · `texture_directory` (Rust, C++)                              | `string` \| `null`                                                               |          | Output folder for generated texture PNGs. When unset the storyboard paths are produced without writing files.                                                                                                                |
| `texturePrefix` (TypeScript, Java, Python) · `TexturePrefix` (C#, Go) · `texture_prefix` (Rust, C++)                                       | `string` \| `null`                                                               |          | Storyboard path prefix for generated textures (default `assetPrefix` + `ae/`).                                                                                                                                               |
| `textureSupersample` (TypeScript, Java, Python) · `TextureSupersample` (C#, Go) · `texture_supersample` (Rust, C++)                        | `integer`                                                                        |          | Supersampling factor used for generated shape/solid textures.                                                                                                                                                                |

## AeText {#AeText}

A text layer's document details.

| Name                                                                                                       | Type                                                               | Required | Description                                              |
| ---------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | -------------------------------------------------------- |
| `allCaps` (TypeScript, Java, Python) · `AllCaps` (C#, Go) · `all_caps` (Rust, C++)                         | `boolean`                                                          |          | The allCaps field of AeText.                             |
| `animators` (TypeScript, Java, Python, Rust, C++) · `Animators` (C#, Go)                                   | [AeTextAnimator](/reference/sdk/models/a#AeTextAnimator)[]         |          | Text animators (per-character properties and selectors). |
| `applyFill` (TypeScript, Java, Python) · `ApplyFill` (C#, Go) · `apply_fill` (Rust, C++)                   | `boolean`                                                          |          | Whether fill is applied.                                 |
| `applyStroke` (TypeScript, Java, Python) · `ApplyStroke` (C#, Go) · `apply_stroke` (Rust, C++)             | `boolean`                                                          |          | Whether stroke is applied.                               |
| `baselineLocs` (TypeScript, Java, Python) · `BaselineLocs` (C#, Go) · `baseline_locs` (Rust, C++)          | `string` \| `null`                                                 |          | The baselineLocs field of AeText.                        |
| `baselineShift` (TypeScript, Java, Python) · `BaselineShift` (C#, Go) · `baseline_shift` (Rust, C++)       | `number` \| `null`                                                 |          | The baselineShift field of AeText.                       |
| `boxFrame` (TypeScript, Java, Python) · `BoxFrame` (C#, Go) · `box_frame` (Rust, C++)                      | [AeTextBox](/reference/sdk/models/a#AeTextBox) \| `null`           |          | The paragraph (box) text frame.                          |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                                           | `string` \| `null`                                                 |          | The color field of AeText.                               |
| `fauxBold` (TypeScript, Java, Python) · `FauxBold` (C#, Go) · `faux_bold` (Rust, C++)                      | `boolean`                                                          |          | Whether faux bold is on.                                 |
| `fauxItalic` (TypeScript, Java, Python) · `FauxItalic` (C#, Go) · `faux_italic` (Rust, C++)                | `boolean`                                                          |          | Whether faux italic is on.                               |
| `fontFamily` (TypeScript, Java, Python) · `FontFamily` (C#, Go) · `font_family` (Rust, C++)                | `string` \| `null`                                                 |          | The fontFamily field of AeText.                          |
| `fontIndex` (TypeScript, Java, Python) · `FontIndex` (C#, Go) · `font_index` (Rust, C++)                   | `integer` \| `null`                                                |          | The selected font index.                                 |
| `fontLocation` (TypeScript, Java, Python) · `FontLocation` (C#, Go) · `font_location` (Rust, C++)          | `string` \| `null`                                                 |          | The fontLocation field of AeText.                        |
| `fontName` (TypeScript, Java, Python) · `FontName` (C#, Go) · `font_name` (Rust, C++)                      | `string` \| `null`                                                 |          | The fontName field of AeText.                            |
| `fontSize` (TypeScript, Java, Python) · `FontSize` (C#, Go) · `font_size` (Rust, C++)                      | `number` \| `null`                                                 |          | The fontSize field of AeText.                            |
| `fontStyle` (TypeScript, Java, Python) · `FontStyle` (C#, Go) · `font_style` (Rust, C++)                   | `string` \| `null`                                                 |          | The fontStyle field of AeText.                           |
| `fonts` (TypeScript, Java, Python, Rust, C++) · `Fonts` (C#, Go)                                           | `string`[]                                                         |          | The document's font list.                                |
| `hasColorFill` (TypeScript, Java, Python) · `HasColorFill` (C#, Go) · `has_color_fill` (Rust, C++)         | `boolean`                                                          |          | The hasColorFill field of AeText.                        |
| `hasStroke` (TypeScript, Java, Python) · `HasStroke` (C#, Go) · `has_stroke` (Rust, C++)                   | `boolean`                                                          |          | The hasStroke field of AeText.                           |
| `horizontal` (TypeScript, Java, Python, Rust, C++) · `Horizontal` (C#, Go)                                 | `boolean`                                                          |          | The horizontal field of AeText.                          |
| `input` (TypeScript, Java, Python, Rust, C++) · `Input` (C#, Go)                                           | `string`                                                           |          | The input field of AeText.                               |
| `justification` (TypeScript, Java, Python, Rust, C++) · `Justification` (C#, Go)                           | `string` \| `null`                                                 |          | The paragraph justification.                             |
| `kerning` (TypeScript, Java, Python, Rust, C++) · `Kerning` (C#, Go)                                       | [AeKernRun](/reference/sdk/models/a#AeKernRun)[]                   |          | Manual kerning runs.                                     |
| `lineHeight` (TypeScript, Java, Python) · `LineHeight` (C#, Go) · `line_height` (Rust, C++)                | `number` \| `null`                                                 |          | The lineHeight field of AeText.                          |
| `lineOrientation` (TypeScript, Java, Python) · `LineOrientation` (C#, Go) · `line_orientation` (Rust, C++) | `string` \| `null`                                                 |          | The line orientation (`horizontal`/`vertical`).          |
| `paragraphRuns` (TypeScript, Java, Python) · `ParagraphRuns` (C#, Go) · `paragraph_runs` (Rust, C++)       | [AeTextParagraphRun](/reference/sdk/models/a#AeTextParagraphRun)[] |          | Paragraph runs.                                          |
| `scaleX` (TypeScript, Java, Python) · `ScaleX` (C#, Go) · `scale_x` (Rust, C++)                            | `number` \| `null`                                                 |          | The scaleX field of AeText.                              |
| `scaleY` (TypeScript, Java, Python) · `ScaleY` (C#, Go) · `scale_y` (Rust, C++)                            | `number` \| `null`                                                 |          | The scaleY field of AeText.                              |
| `strokeColor` (TypeScript, Java, Python) · `StrokeColor` (C#, Go) · `stroke_color` (Rust, C++)             | `string` \| `null`                                                 |          | The strokeColor field of AeText.                         |
| `strokeOverFill` (TypeScript, Java, Python) · `StrokeOverFill` (C#, Go) · `stroke_over_fill` (Rust, C++)   | `boolean`                                                          |          | Whether stroke draws over fill.                          |
| `strokeThickness` (TypeScript, Java, Python) · `StrokeThickness` (C#, Go) · `stroke_thickness` (Rust, C++) | `number` \| `null`                                                 |          | The strokeThickness field of AeText.                     |
| `styleRuns` (TypeScript, Java, Python) · `StyleRuns` (C#, Go) · `style_runs` (Rust, C++)                   | [AeTextStyleRun](/reference/sdk/models/a#AeTextStyleRun)[]         |          | Style runs.                                              |
| `textComposer` (TypeScript, Java, Python) · `TextComposer` (C#, Go) · `text_composer` (Rust, C++)          | `string` \| `null`                                                 |          | The text composer name.                                  |
| `tracking` (TypeScript, Java, Python, Rust, C++) · `Tracking` (C#, Go)                                     | `number` \| `null`                                                 |          | The tracking field of AeText.                            |
| `tsume` (TypeScript, Java, Python, Rust, C++) · `Tsume` (C#, Go)                                           | `number` \| `null`                                                 |          | The tsume field of AeText.                               |

## AeTextAnimator {#AeTextAnimator}

A text animator group: per-character properties and selectors.

| Name                                                                       | Type                                                       | Required | Description                                                                                                                                    |
| -------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)             | `string`                                                   |          | The animator name.                                                                                                                             |
| `properties` (TypeScript, Java, Python, Rust, C++) · `Properties` (C#, Go) | `object` \| `null`                                         |          | Animator properties keyed by After Effects match name (positions are pixels, scale/opacities percent, rotation/skew degrees, tracking pixels). |
| `selectors` (TypeScript, Java, Python, Rust, C++) · `Selectors` (C#, Go)   | [AeTextSelector](/reference/sdk/models/a#AeTextSelector)[] |          | The animator's selectors.                                                                                                                      |

## AeTextBox {#AeTextBox}

A paragraph (box) text frame.

| Name                                                               | Type     | Required | Description            |
| ------------------------------------------------------------------ | -------- | -------- | ---------------------- |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go) | `number` |          | The frame height.      |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number` |          | The frame width.       |
| `x` (TypeScript, Java, Python, Rust, C++) · `X` (C#, Go)           | `number` |          | The frame's left edge. |
| `y` (TypeScript, Java, Python, Rust, C++) · `Y` (C#, Go)           | `number` |          | The frame's top edge.  |

## AeTextParagraphRun {#AeTextParagraphRun}

One paragraph run of a text document.

| Name                                                                                                              | Type                | Required | Description                                                     |
| ----------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `autoHyphenate` (TypeScript, Java, Python) · `AutoHyphenate` (C#, Go) · `auto_hyphenate` (Rust, C++)              | `boolean`           |          | Whether auto-hyphenation is on.                                 |
| `direction` (TypeScript, Java, Python, Rust, C++) · `Direction` (C#, Go)                                          | `integer` \| `null` |          | The text direction code.                                        |
| `endIndent` (TypeScript, Java, Python) · `EndIndent` (C#, Go) · `end_indent` (Rust, C++)                          | `number`            |          | The end indent.                                                 |
| `everyLineComposer` (TypeScript, Java, Python) · `EveryLineComposer` (C#, Go) · `every_line_composer` (Rust, C++) | `boolean`           |          | Whether the every-line composer is on.                          |
| `firstLineIndent` (TypeScript, Java, Python) · `FirstLineIndent` (C#, Go) · `first_line_indent` (Rust, C++)       | `number`            |          | The first line indent.                                          |
| `hangingRoman` (TypeScript, Java, Python) · `HangingRoman` (C#, Go) · `hanging_roman` (Rust, C++)                 | `boolean`           |          | Whether hanging roman punctuation is on.                        |
| `justification` (TypeScript, Java, Python, Rust, C++) · `Justification` (C#, Go)                                  | `string` \| `null`  |          | The justification (`left`, `right`, `center`, `fullLeft`, ...). |
| `leadingType` (TypeScript, Java, Python) · `LeadingType` (C#, Go) · `leading_type` (Rust, C++)                    | `integer` \| `null` |          | The leading type code.                                          |
| `length` (TypeScript, Java, Python, Rust, C++) · `Length` (C#, Go)                                                | `integer`           |          | The run length in characters.                                   |
| `spaceAfter` (TypeScript, Java, Python) · `SpaceAfter` (C#, Go) · `space_after` (Rust, C++)                       | `number`            |          | Space after the paragraph.                                      |
| `spaceBefore` (TypeScript, Java, Python) · `SpaceBefore` (C#, Go) · `space_before` (Rust, C++)                    | `number`            |          | Space before the paragraph.                                     |
| `startIndent` (TypeScript, Java, Python) · `StartIndent` (C#, Go) · `start_indent` (Rust, C++)                    | `number`            |          | The start indent.                                               |

## AeTextRow {#AeTextRow}

A `text` row of a live After Effects extraction.

| Name                                                                                         | Type                | Required | Description                                 |
| -------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------- |
| `all_caps` (TypeScript, Java, Python, Rust, C++) · `All_caps` (C#, Go)                       | `boolean`           |          | The all_caps field of AeTextRow.            |
| `apply_fill` (TypeScript, Java, Python, Rust, C++) · `Apply_fill` (C#, Go)                   | `boolean`           |          | The apply_fill field of AeTextRow.          |
| `apply_stroke` (TypeScript, Java, Python, Rust, C++) · `Apply_stroke` (C#, Go)               | `boolean`           |          | The apply_stroke field of AeTextRow.        |
| `baseline_locs` (TypeScript, Java, Python, Rust, C++) · `Baseline_locs` (C#, Go)             | `string` \| `null`  |          | The baseline_locs field of AeTextRow.       |
| `baseline_shift` (TypeScript, Java, Python, Rust, C++) · `Baseline_shift` (C#, Go)           | `number` \| `null`  |          | The baseline_shift field of AeTextRow.      |
| `box_json` (TypeScript, Java, Python, Rust, C++) · `Box_json` (C#, Go)                       | `string` \| `null`  |          | The box_json field of AeTextRow.            |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)                             | `string` \| `null`  |          | The color field of AeTextRow.               |
| `faux_bold` (TypeScript, Java, Python, Rust, C++) · `Faux_bold` (C#, Go)                     | `boolean`           |          | The faux_bold field of AeTextRow.           |
| `faux_italic` (TypeScript, Java, Python, Rust, C++) · `Faux_italic` (C#, Go)                 | `boolean`           |          | The faux_italic field of AeTextRow.         |
| `font_family` (TypeScript, Java, Python, Rust, C++) · `Font_family` (C#, Go)                 | `string` \| `null`  |          | The font_family field of AeTextRow.         |
| `font_index` (TypeScript, Java, Python, Rust, C++) · `Font_index` (C#, Go)                   | `integer` \| `null` |          | The font_index field of AeTextRow.          |
| `font_location` (TypeScript, Java, Python, Rust, C++) · `Font_location` (C#, Go)             | `string` \| `null`  |          | The font_location field of AeTextRow.       |
| `font_name` (TypeScript, Java, Python, Rust, C++) · `Font_name` (C#, Go)                     | `string` \| `null`  |          | The font_name field of AeTextRow.           |
| `font_size` (TypeScript, Java, Python, Rust, C++) · `Font_size` (C#, Go)                     | `number` \| `null`  |          | The font_size field of AeTextRow.           |
| `font_style` (TypeScript, Java, Python, Rust, C++) · `Font_style` (C#, Go)                   | `string` \| `null`  |          | The font_style field of AeTextRow.          |
| `fonts_json` (TypeScript, Java, Python, Rust, C++) · `Fonts_json` (C#, Go)                   | `string` \| `null`  |          | The fonts_json field of AeTextRow.          |
| `has_color_fill` (TypeScript, Java, Python, Rust, C++) · `Has_color_fill` (C#, Go)           | `boolean`           |          | The has_color_fill field of AeTextRow.      |
| `has_stroke` (TypeScript, Java, Python, Rust, C++) · `Has_stroke` (C#, Go)                   | `boolean`           |          | The has_stroke field of AeTextRow.          |
| `horizontal` (TypeScript, Java, Python, Rust, C++) · `Horizontal` (C#, Go)                   | `boolean`           |          | The horizontal field of AeTextRow.          |
| `input` (TypeScript, Java, Python, Rust, C++) · `Input` (C#, Go)                             | `string`            |          | The input field of AeTextRow.               |
| `justification` (TypeScript, Java, Python, Rust, C++) · `Justification` (C#, Go)             | `string` \| `null`  |          | The justification field of AeTextRow.       |
| `kerning_json` (TypeScript, Java, Python, Rust, C++) · `Kerning_json` (C#, Go)               | `string` \| `null`  |          | The kerning_json field of AeTextRow.        |
| `layer_id` (TypeScript, Java, Python, Rust, C++) · `Layer_id` (C#, Go)                       | `integer`           |          | The layer_id field of AeTextRow.            |
| `line_height` (TypeScript, Java, Python, Rust, C++) · `Line_height` (C#, Go)                 | `number` \| `null`  |          | The line_height field of AeTextRow.         |
| `line_orientation` (TypeScript, Java, Python, Rust, C++) · `Line_orientation` (C#, Go)       | `string` \| `null`  |          | The line_orientation field of AeTextRow.    |
| `paragraph_runs_json` (TypeScript, Java, Python, Rust, C++) · `Paragraph_runs_json` (C#, Go) | `string` \| `null`  |          | The paragraph_runs_json field of AeTextRow. |
| `scale_x` (TypeScript, Java, Python, Rust, C++) · `Scale_x` (C#, Go)                         | `number` \| `null`  |          | The scale_x field of AeTextRow.             |
| `scale_y` (TypeScript, Java, Python, Rust, C++) · `Scale_y` (C#, Go)                         | `number` \| `null`  |          | The scale_y field of AeTextRow.             |
| `stroke_color` (TypeScript, Java, Python, Rust, C++) · `Stroke_color` (C#, Go)               | `string` \| `null`  |          | The stroke_color field of AeTextRow.        |
| `stroke_over_fill` (TypeScript, Java, Python, Rust, C++) · `Stroke_over_fill` (C#, Go)       | `boolean`           |          | The stroke_over_fill field of AeTextRow.    |
| `stroke_thickness` (TypeScript, Java, Python, Rust, C++) · `Stroke_thickness` (C#, Go)       | `number` \| `null`  |          | The stroke_thickness field of AeTextRow.    |
| `style_runs_json` (TypeScript, Java, Python, Rust, C++) · `Style_runs_json` (C#, Go)         | `string` \| `null`  |          | The style_runs_json field of AeTextRow.     |
| `text_composer` (TypeScript, Java, Python, Rust, C++) · `Text_composer` (C#, Go)             | `string` \| `null`  |          | The text_composer field of AeTextRow.       |
| `tracking` (TypeScript, Java, Python, Rust, C++) · `Tracking` (C#, Go)                       | `number` \| `null`  |          | The tracking field of AeTextRow.            |
| `tsume` (TypeScript, Java, Python, Rust, C++) · `Tsume` (C#, Go)                             | `number` \| `null`  |          | The tsume field of AeTextRow.               |

## AeTextSelector {#AeTextSelector}

A text animator selector (range, wiggly, expression).

| Name                                                                                  | Type               | Required | Description                                                                                            |
| ------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------------------------------ |
| `amount` (TypeScript, Java, Python, Rust, C++) · `Amount` (C#, Go)                    | `number`           |          | The selector amount in percent.                                                                        |
| `basedOn` (TypeScript, Java, Python) · `BasedOn` (C#, Go) · `based_on` (Rust, C++)    | `string`           |          | What the selector is based on (`characters`, `charactersExcludingSpaces`, `words`, `lines`, `glyphs`). |
| `easeHigh` (TypeScript, Java, Python) · `EaseHigh` (C#, Go) · `ease_high` (Rust, C++) | `number`           |          | Ease high in percent.                                                                                  |
| `easeLow` (TypeScript, Java, Python) · `EaseLow` (C#, Go) · `ease_low` (Rust, C++)    | `number`           |          | Ease low in percent.                                                                                   |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                          | `number`           |          | The selector end.                                                                                      |
| `expression` (TypeScript, Java, Python, Rust, C++) · `Expression` (C#, Go)            | `string` \| `null` |          | The expression selector source, when present.                                                          |
| `mode` (TypeScript, Java, Python, Rust, C++) · `Mode` (C#, Go)                        | `string`           |          | The combine mode (`add`, `subtract`, `intersect`, `min`, `max`, `difference`).                         |
| `offset` (TypeScript, Java, Python, Rust, C++) · `Offset` (C#, Go)                    | `number`           |          | The selector offset.                                                                                   |
| `properties` (TypeScript, Java, Python, Rust, C++) · `Properties` (C#, Go)            | `object` \| `null` |          | Additional raw selector properties.                                                                    |
| `randomize` (TypeScript, Java, Python, Rust, C++) · `Randomize` (C#, Go)              | `boolean`          |          | Whether the selector order is randomized.                                                              |
| `seed` (TypeScript, Java, Python, Rust, C++) · `Seed` (C#, Go)                        | `integer`          |          | The randomize seed.                                                                                    |
| `shape` (TypeScript, Java, Python, Rust, C++) · `Shape` (C#, Go)                      | `string`           |          | The range shape (`square`, `rampUp`, `rampDown`, `triangle`, `round`, `smooth`).                       |
| `smoothness` (TypeScript, Java, Python, Rust, C++) · `Smoothness` (C#, Go)            | `number`           |          | The selector smoothness in percent.                                                                    |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                      | `number`           |          | The selector start.                                                                                    |
| `units` (TypeScript, Java, Python, Rust, C++) · `Units` (C#, Go)                      | `string`           |          | The selector units (`percent`, `index`).                                                               |

## AeTextStyleRun {#AeTextStyleRun}

One style run of a text document.

| Name                                                                                                             | Type                | Required | Description                                               |
| ---------------------------------------------------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------- |
| `applyFill` (TypeScript, Java, Python) · `ApplyFill` (C#, Go) · `apply_fill` (Rust, C++)                         | `boolean`           |          | Whether fill is applied.                                  |
| `applyStroke` (TypeScript, Java, Python) · `ApplyStroke` (C#, Go) · `apply_stroke` (Rust, C++)                   | `boolean`           |          | Whether stroke is applied.                                |
| `autoKern` (TypeScript, Java, Python) · `AutoKern` (C#, Go) · `auto_kern` (Rust, C++)                            | `string` \| `null`  |          | The auto kerning mode (`none`, `metrics`, `optical`).     |
| `autoLeading` (TypeScript, Java, Python) · `AutoLeading` (C#, Go) · `auto_leading` (Rust, C++)                   | `boolean`           |          | Whether auto leading is on.                               |
| `baseline` (TypeScript, Java, Python, Rust, C++) · `Baseline` (C#, Go)                                           | `string` \| `null`  |          | The baseline mode (`normal`, `superscript`, `subscript`). |
| `baselineDirection` (TypeScript, Java, Python) · `BaselineDirection` (C#, Go) · `baseline_direction` (Rust, C++) | `integer` \| `null` |          | The baseline direction.                                   |
| `baselineShift` (TypeScript, Java, Python) · `BaselineShift` (C#, Go) · `baseline_shift` (Rust, C++)             | `number` \| `null`  |          | The baseline shift.                                       |
| `caps` (TypeScript, Java, Python, Rust, C++) · `Caps` (C#, Go)                                                   | `string` \| `null`  |          | The capitalisation (`normal`, `small`, `all`).            |
| `digitSet` (TypeScript, Java, Python) · `DigitSet` (C#, Go) · `digit_set` (Rust, C++)                            | `integer` \| `null` |          | The digit set.                                            |
| `fauxBold` (TypeScript, Java, Python) · `FauxBold` (C#, Go) · `faux_bold` (Rust, C++)                            | `boolean`           |          | Whether faux bold is on.                                  |
| `fauxItalic` (TypeScript, Java, Python) · `FauxItalic` (C#, Go) · `faux_italic` (Rust, C++)                      | `boolean`           |          | Whether faux italic is on.                                |
| `fillColor` (TypeScript, Java, Python) · `FillColor` (C#, Go) · `fill_color` (Rust, C++)                         | `string` \| `null`  |          | The fill color (`#rrggbb`).                               |
| `fontIndex` (TypeScript, Java, Python) · `FontIndex` (C#, Go) · `font_index` (Rust, C++)                         | `integer` \| `null` |          | The font index into the document's font list.             |
| `fontSize` (TypeScript, Java, Python) · `FontSize` (C#, Go) · `font_size` (Rust, C++)                            | `number` \| `null`  |          | The font size.                                            |
| `horizontalScale` (TypeScript, Java, Python) · `HorizontalScale` (C#, Go) · `horizontal_scale` (Rust, C++)       | `number` \| `null`  |          | The horizontal scale multiplier.                          |
| `leading` (TypeScript, Java, Python, Rust, C++) · `Leading` (C#, Go)                                             | `number` \| `null`  |          | The leading, when set.                                    |
| `length` (TypeScript, Java, Python, Rust, C++) · `Length` (C#, Go)                                               | `integer`           |          | The run length in characters.                             |
| `ligatures` (TypeScript, Java, Python, Rust, C++) · `Ligatures` (C#, Go)                                         | `boolean`           |          | Whether ligatures are on.                                 |
| `lineJoin` (TypeScript, Java, Python) · `LineJoin` (C#, Go) · `line_join` (Rust, C++)                            | `integer` \| `null` |          | The stroke line join.                                     |
| `noBreak` (TypeScript, Java, Python) · `NoBreak` (C#, Go) · `no_break` (Rust, C++)                               | `boolean`           |          | Whether line breaks are suppressed.                       |
| `strokeColor` (TypeScript, Java, Python) · `StrokeColor` (C#, Go) · `stroke_color` (Rust, C++)                   | `string` \| `null`  |          | The stroke color (`#rrggbb`).                             |
| `strokeOverFill` (TypeScript, Java, Python) · `StrokeOverFill` (C#, Go) · `stroke_over_fill` (Rust, C++)         | `boolean`           |          | Whether stroke draws over fill.                           |
| `strokeWidth` (TypeScript, Java, Python) · `StrokeWidth` (C#, Go) · `stroke_width` (Rust, C++)                   | `number` \| `null`  |          | The stroke width.                                         |
| `tracking` (TypeScript, Java, Python, Rust, C++) · `Tracking` (C#, Go)                                           | `number` \| `null`  |          | The tracking amount.                                      |
| `tsume` (TypeScript, Java, Python, Rust, C++) · `Tsume` (C#, Go)                                                 | `number` \| `null`  |          | The tsume setting.                                        |
| `verticalScale` (TypeScript, Java, Python) · `VerticalScale` (C#, Go) · `vertical_scale` (Rust, C++)             | `number` \| `null`  |          | The vertical scale multiplier.                            |

## AeTrackMatte {#AeTrackMatte}

A normalized track matte on a layer.

| Name                                                                                        | Type                | Required | Description                                                        |
| ------------------------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------------ |
| `aeLayerId` (TypeScript, Java, Python) · `AeLayerId` (C#, Go) · `ae_layer_id` (Rust, C++)   | `integer` \| `null` |          | The After Effects layer id of the matte layer.                     |
| `inverted` (TypeScript, Java, Python, Rust, C++) · `Inverted` (C#, Go)                      | `boolean`           |          | Whether the matte is inverted.                                     |
| `layerId` (TypeScript, Java, Python) · `LayerId` (C#, Go) · `layer_id` (Rust, C++)          | `integer` \| `null` |          | The matte layer row id.                                            |
| `layerIndex` (TypeScript, Java, Python) · `LayerIndex` (C#, Go) · `layer_index` (Rust, C++) | `number` \| `null`  |          | The matte layer index in the composition.                          |
| `layerName` (TypeScript, Java, Python) · `LayerName` (C#, Go) · `layer_name` (Rust, C++)    | `string` \| `null`  |          | The matte layer name.                                              |
| `mode` (TypeScript, Java, Python, Rust, C++) · `Mode` (C#, Go)                              | `string`            |          | The matte mode (`alpha`, `alphaInverted`, `luma`, `lumaInverted`). |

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
