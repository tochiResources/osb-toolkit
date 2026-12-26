---
title: Models · B
outline: [2]
---

# Models · B

## BakedCommand {#BakedCommand}

A linear command span produced by the bake.

| Name                                                                                                  | Type                                               | Required | Description                       |
| ----------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | --------------------------------- |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                             | [BakedValue](/reference/sdk/models/b#BakedValue)   | yes      | The value at the span end time.   |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                           | yes      | The span end time.                |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [CommandKind](/reference/sdk/models/c#CommandKind) | yes      | The command kind.                 |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [BakedValue](/reference/sdk/models/b#BakedValue)   | yes      | The value at the span start time. |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                           | yes      | The span start time.              |

## BakedSprite {#BakedSprite}

A baked sprite: a texture plus its `.osb`-compatible command spans.

| Name                                                                                                     | Type                                                   | Required | Description                             |
| -------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | --------------------------------------- |
| `additive` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Additive` (C#, Go)                      | `boolean`                                              | yes      | Whether the sprite is additive.         |
| `commands` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Commands` (C#, Go)                      | [BakedCommand](/reference/sdk/models/b#BakedCommand)[] | yes      | The command spans.                      |
| `depth` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Depth` (C#, Go)                            | `number`                                               | yes      | The sprite's depth.                     |
| `layer` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layer` (C#, Go)                            | `integer`                                              | yes      | The osu! layer bucket (`0..4`).         |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                          | `integer`                                              | yes      | The sprite anchor origin id (`0..8`).   |
| `spritePath` (TypeScript, WebAssembly, Java, Python) · `SpritePath` (C#, Go) · `sprite_path` (Rust, C++) | `string`                                               | yes      | The sprite texture path.                |
| `zDepth` (TypeScript, WebAssembly, Java, Python) · `ZDepth` (C#, Go) · `z_depth` (Rust, C++)             | `number`                                               | yes      | The sprite's painter's-algorithm depth. |

## BakedStoryboard {#BakedStoryboard}

A baked storyboard: the 2D result of a 3D bake.

| Name                                                                              | Type                                                 | Required | Description        |
| --------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------ |
| `sprites` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprites` (C#, Go) | [BakedSprite](/reference/sdk/models/b#BakedSprite)[] | yes      | The baked sprites. |

## BakedValue {#BakedValue}

A baked command's endpoint value.

One of `object`, `object`, `object`.

## BakeFormat {#BakeFormat}

A frame format.

One of `"png"`, `"jpg"`.

## BakeOptions {#BakeOptions}

Bake options.

| Name                                                                                                                                 | Type                                                                   | Required | Description                                         |
| ------------------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------- | -------- | --------------------------------------------------- |
| `adaptiveSampling` (TypeScript, WebAssembly, Java, Python) · `AdaptiveSampling` (C#, Go) · `adaptive_sampling` (Rust, C++)           | `boolean` \| `null`                                                    |          | Use adaptive time sampling (default).               |
| `adaptiveTolerancePx` (TypeScript, WebAssembly, Java, Python) · `AdaptiveTolerancePx` (C#, Go) · `adaptive_tolerance_px` (Rust, C++) | `number` \| `null`                                                     |          | Adaptive-sampling pixel tolerance.                  |
| `decimals` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Decimals` (C#, Go)                                                  | `integer` \| `null`                                                    |          | Decimal places in the output.                       |
| `depthBuckets` (TypeScript, WebAssembly, Java, Python) · `DepthBuckets` (C#, Go) · `depth_buckets` (Rust, C++)                       | `integer` \| `null`                                                    |          | Number of depth buckets.                            |
| `depthSort` (TypeScript, WebAssembly, Java, Python) · `DepthSort` (C#, Go) · `depth_sort` (Rust, C++)                                | `boolean` \| `null`                                                    |          | Sort sprites by depth.                              |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)                                      | `number` \| `null`                                                     |          | Bake end time.                                      |
| `multithreaded` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Multithreaded` (C#, Go)                                        | `boolean` \| `null`                                                    |          | Bake with multiple threads.                         |
| `occlusion` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Occlusion` (C#, Go)                                                | [OcclusionOptions](/reference/sdk/models/o#OcclusionOptions) \| `null` |          | Occlusion culling / hidden-surface removal options. |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++)                                | `number` \| `null`                                                     |          | Bake start time.                                    |
| `timeStep` (TypeScript, WebAssembly, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                                   | `number` \| `null`                                                     |          | Fixed time step (when adaptive sampling is off).    |
| `tolerance1d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance1d` (C#, Go)                                            | `number` \| `null`                                                     |          | 1D simplification tolerance.                        |
| `tolerance2d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tolerance2d` (C#, Go)                                            | `number` \| `null`                                                     |          | 2D simplification tolerance.                        |

## BakeOutput {#BakeOutput}

The storyboard object a bake becomes.

| Name                                                                                                        | Type                                               | Required | Description                                                     |
| ----------------------------------------------------------------------------------------------------------- | -------------------------------------------------- | -------- | --------------------------------------------------------------- |
| `frameCount` (TypeScript, WebAssembly, Java, Python) · `FrameCount` (C#, Go) · `frame_count` (Rust, C++)    | `integer`                                          | yes      | The frame count (`1` for a single-frame `Sprite`).              |
| `frameDelay` (TypeScript, WebAssembly, Java, Python) · `FrameDelay` (C#, Go) · `frame_delay` (Rust, C++)    | `number`                                           | yes      | The frame delay in milliseconds.                                |
| `loopType` (TypeScript, WebAssembly, Java, Python) · `LoopType` (C#, Go) · `loop_type` (Rust, C++)          | [OsbLoopType](/reference/sdk/models/o#OsbLoopType) | yes      | The loop type for animations.                                   |
| `origin` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Origin` (C#, Go)                             | [OsbOrigin](/reference/sdk/models/o#OsbOrigin)     | yes      | The origin.                                                     |
| `osbLayer` (TypeScript, WebAssembly, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++)          | [OsbLayer](/reference/sdk/models/o#OsbLayer)       | yes      | The osu! layer.                                                 |
| `texturePath` (TypeScript, WebAssembly, Java, Python) · `TexturePath` (C#, Go) · `texture_path` (Rust, C++) | `string`                                           | yes      | The texture path: a single frame, or the `Animation` base path. |

## BakePlan {#BakePlan}

The bake plan of a project.

| Name                                                                                                           | Type                                                     | Required | Description                                                                       |
| -------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | --------------------------------------------------------------------------------- |
| `bakeCount` (TypeScript, WebAssembly, Java, Python) · `BakeCount` (C#, Go) · `bake_count` (Rust, C++)          | `integer`                                                | yes      | How many layers are baked.                                                        |
| `frameCount` (TypeScript, WebAssembly, Java, Python) · `FrameCount` (C#, Go) · `frame_count` (Rust, C++)       | `integer`                                                | yes      | How many frames are rendered in total.                                            |
| `layers` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Layers` (C#, Go)                                | [BakePlanLayer](/reference/sdk/models/b#BakePlanLayer)[] | yes      | Every considered layer, in composition then layer order.                          |
| `skipped` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Skipped` (C#, Go)                              | `string`[]                                               | yes      | Layers/effects skipped by the active backend (e.g. GPU-only effects in CPU mode). |
| `skippedCount` (TypeScript, WebAssembly, Java, Python) · `SkippedCount` (C#, Go) · `skipped_count` (Rust, C++) | `integer`                                                | yes      | How many layers were skipped for backend/resource reasons.                        |

## BakePlanLayer {#BakePlanLayer}

One classified layer.

| Name                                                                                                           | Type                                                       | Required | Description                                                                   |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ----------------------------------------------------------------------------- |
| `aerenderArgs` (TypeScript, WebAssembly, Java, Python) · `AerenderArgs` (C#, Go) · `aerender_args` (Rust, C++) | `string`[]                                                 | yes      | The `aerender` arguments after `-project <aep>` (bakes only).                 |
| `composition` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Composition` (C#, Go)                      | `string`                                                   | yes      | The composition name.                                                         |
| `endFrame` (TypeScript, WebAssembly, Java, Python) · `EndFrame` (C#, Go) · `end_frame` (Rust, C++)             | `integer` \| `null`                                        |          | The last composition frame to render, inclusive (bakes only).                 |
| `layerId` (TypeScript, WebAssembly, Java, Python) · `LayerId` (C#, Go) · `layer_id` (Rust, C++)                | `integer`                                                  | yes      | The layer id.                                                                 |
| `layerName` (TypeScript, WebAssembly, Java, Python) · `LayerName` (C#, Go) · `layer_name` (Rust, C++)          | `string`                                                   | yes      | The layer name.                                                               |
| `layerType` (TypeScript, WebAssembly, Java, Python) · `LayerType` (C#, Go) · `layer_type` (Rust, C++)          | [AeLayerType](/reference/sdk/models/a#AeLayerType)         | yes      | The layer type.                                                               |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                                | [BakeOutput](/reference/sdk/models/b#BakeOutput) \| `null` |          | The storyboard object the frames become (bakes only).                         |
| `outputPath` (TypeScript, WebAssembly, Java, Python) · `OutputPath` (C#, Go) · `output_path` (Rust, C++)       | `string` \| `null`                                         |          | The output file pattern, `[####]` standing for the frame number (bakes only). |
| `reasons` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Reasons` (C#, Go)                              | `string`[]                                                 | yes      | Why it is baked, synthesized or skipped.                                      |
| `startFrame` (TypeScript, WebAssembly, Java, Python) · `StartFrame` (C#, Go) · `start_frame` (Rust, C++)       | `integer` \| `null`                                        |          | The first composition frame to render (bakes only).                           |
| `treatment` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Treatment` (C#, Go)                          | [LayerTreatment](/reference/sdk/models/l#LayerTreatment)   | yes      | How the layer reaches the storyboard.                                         |

## BakePlanOptions {#BakePlanOptions}

Options for [`plan_bakes`].

| Name                                                                                                                       | Type                                                             | Required | Description                                                  |
| -------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ------------------------------------------------------------ |
| `assetRoot` (TypeScript, WebAssembly, Java, Python) · `AssetRoot` (C#, Go) · `asset_root` (Rust, C++)                      | `string` \| `null`                                               |          | The project asset folder the frames go to (`assets`).        |
| `bake3dModels` (TypeScript, WebAssembly, Java, Python) · `Bake3dModels` (C#, Go) · `bake3d_models` (Rust, C++)             | `boolean`                                                        |          | Bake 3D model layers instead of synthesizing them.           |
| `composition` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Composition` (C#, Go)                                  | `string` \| `null`                                               |          | Only plan this composition (every composition when omitted). |
| `format` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Format` (C#, Go)                                            | [BakeFormat](/reference/sdk/models/b#BakeFormat)                 |          | The frame format.                                            |
| `frameRate` (TypeScript, WebAssembly, Java, Python) · `FrameRate` (C#, Go) · `frame_rate` (Rust, C++)                      | `number` \| `null`                                               |          | Render at this frame rate instead of the composition's.      |
| `includeInvisible` (TypeScript, WebAssembly, Java, Python) · `IncludeInvisible` (C#, Go) · `include_invisible` (Rust, C++) | `boolean`                                                        |          | Include hidden layers.                                       |
| `processing` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Processing` (C#, Go)                                    | [ProcessingSettings](/reference/sdk/models/p#ProcessingSettings) |          | Processing backend, resource and cache settings.             |
| `sbPrefix` (TypeScript, WebAssembly, Java, Python) · `SbPrefix` (C#, Go) · `sb_prefix` (Rust, C++)                         | `string` \| `null`                                               |          | The storyboard folder the frames are referenced from (`sb`). |

## Beatmap {#Beatmap}

A parsed beatmap: metadata, difficulty, control points and hit objects.

| Name                                                                                                                          | Type                                                   | Required | Description                                                                   |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------------------------------------- |
| `approachRate` (TypeScript, WebAssembly, Java, Python) · `ApproachRate` (C#, Go) · `approach_rate` (Rust, C++)                | `number`                                               | yes      | Approach rate.                                                                |
| `artist` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Artist` (C#, Go)                                               | `string`                                               | yes      | The map artist.                                                               |
| `artistUnicode` (TypeScript, WebAssembly, Java, Python) · `ArtistUnicode` (C#, Go) · `artist_unicode` (Rust, C++)             | `string`                                               |          | The map artist in its original script.                                        |
| `audioFilename` (TypeScript, WebAssembly, Java, Python) · `AudioFilename` (C#, Go) · `audio_filename` (Rust, C++)             | `string`                                               | yes      | The audio filename referenced by the map.                                     |
| `audioLeadIn` (TypeScript, WebAssembly, Java, Python) · `AudioLeadIn` (C#, Go) · `audio_lead_in` (Rust, C++)                  | `number`                                               |          | `[General]` `AudioLeadIn` in milliseconds.                                    |
| `backgroundPath` (TypeScript, WebAssembly, Java, Python) · `BackgroundPath` (C#, Go) · `background_path` (Rust, C++)          | `string` \| `null`                                     |          | The map's background filename from `[Events]`, if any.                        |
| `beatmapSetId` (TypeScript, WebAssembly, Java, Python) · `BeatmapSetId` (C#, Go) · `beatmap_set_id` (Rust, C++)               | `integer`                                              |          | The beatmap set id from `[Metadata]`.                                         |
| `bookmarks` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bookmarks` (C#, Go)                                         | `number`[]                                             | yes      | Editor bookmark timestamps in milliseconds.                                   |
| `breaks` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Breaks` (C#, Go)                                               | [BeatmapBreak](/reference/sdk/models/b#BeatmapBreak)[] | yes      | Break intervals from `[Events]`.                                              |
| `circleSize` (TypeScript, WebAssembly, Java, Python) · `CircleSize` (C#, Go) · `circle_size` (Rust, C++)                      | `number`                                               | yes      | Circle size.                                                                  |
| `comboColors` (TypeScript, WebAssembly, Java, Python) · `ComboColors` (C#, Go) · `combo_colors` (Rust, C++)                   | [Color4](/reference/sdk/models/c#Color4)[]             | yes      | Combo colors from `[Colours]` (empty when the map has none).                  |
| `creator` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Creator` (C#, Go)                                             | `string`                                               | yes      | The map creator.                                                              |
| `formatVersion` (TypeScript, WebAssembly, Java, Python) · `FormatVersion` (C#, Go) · `format_version` (Rust, C++)             | `integer`                                              | yes      | The `.osu` format version.                                                    |
| `hitObjects` (TypeScript, WebAssembly, Java, Python) · `HitObjects` (C#, Go) · `hit_objects` (Rust, C++)                      | [HitObject](/reference/sdk/models/h#HitObject)[]       | yes      | The map's hit objects.                                                        |
| `hpDrainRate` (TypeScript, WebAssembly, Java, Python) · `HpDrainRate` (C#, Go) · `hp_drain_rate` (Rust, C++)                  | `number`                                               | yes      | HP drain rate.                                                                |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                                                       | `integer`                                              | yes      | The beatmap id from `[Metadata]`.                                             |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)                                                   | `integer`                                              | yes      | The ruleset mode (`0` = osu!standard, `1` = taiko, `2` = catch, `3` = mania). |
| `overallDifficulty` (TypeScript, WebAssembly, Java, Python) · `OverallDifficulty` (C#, Go) · `overall_difficulty` (Rust, C++) | `number`                                               | yes      | Overall difficulty.                                                           |
| `previewTime` (TypeScript, WebAssembly, Java, Python) · `PreviewTime` (C#, Go) · `preview_time` (Rust, C++)                   | `number`                                               |          | `[General]` `PreviewTime` in milliseconds (`-1` when unset).                  |
| `sliderMultiplier` (TypeScript, WebAssembly, Java, Python) · `SliderMultiplier` (C#, Go) · `slider_multiplier` (Rust, C++)    | `number`                                               | yes      | Slider velocity multiplier.                                                   |
| `sliderTickRate` (TypeScript, WebAssembly, Java, Python) · `SliderTickRate` (C#, Go) · `slider_tick_rate` (Rust, C++)         | `number`                                               | yes      | Slider tick rate.                                                             |
| `source` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Source` (C#, Go)                                               | `string`                                               |          | The map's source.                                                             |
| `stackLeniency` (TypeScript, WebAssembly, Java, Python) · `StackLeniency` (C#, Go) · `stack_leniency` (Rust, C++)             | `number`                                               | yes      | Stack leniency.                                                               |
| `tags` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tags` (C#, Go)                                                   | `string`                                               |          | The map's tags.                                                               |
| `timingPoints` (TypeScript, WebAssembly, Java, Python) · `TimingPoints` (C#, Go) · `timing_points` (Rust, C++)                | [ControlPoint](/reference/sdk/models/c#ControlPoint)[] | yes      | The map's control points.                                                     |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                                 | `string`                                               | yes      | The map title.                                                                |
| `titleUnicode` (TypeScript, WebAssembly, Java, Python) · `TitleUnicode` (C#, Go) · `title_unicode` (Rust, C++)                | `string`                                               |          | The map title in its original script.                                         |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go)                                             | `string`                                               | yes      | The difficulty name.                                                          |

## BeatmapBreak {#BeatmapBreak}

A break interval from the `.osu` `[Events]` section.

| Name                                                                                                  | Type     | Required | Description                           |
| ----------------------------------------------------------------------------------------------------- | -------- | -------- | ------------------------------------- |
| `endTime` (TypeScript, WebAssembly, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number` | yes      | The break end time in milliseconds.   |
| `startTime` (TypeScript, WebAssembly, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number` | yes      | The break start time in milliseconds. |

## BeatmapConfigureRequest {#BeatmapConfigureRequest}

A beatmap update request.

| Name                                                                                                              | Type                                                 | Required | Description            |
| ----------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ---------------------- |
| `artist` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Artist` (C#, Go)                                   | `string` \| `null`                                   |          | The map artist.        |
| `audioFilename` (TypeScript, WebAssembly, Java, Python) · `AudioFilename` (C#, Go) · `audio_filename` (Rust, C++) | `string` \| `null`                                   |          | The audio filename.    |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                                 | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null` |          | The beatmap to update. |
| `creator` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Creator` (C#, Go)                                 | `string` \| `null`                                   |          | The map creator.       |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                     | `string` \| `null`                                   |          | The map title.         |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go)                                 | `string` \| `null`                                   |          | The difficulty name.   |

## BeatmapCreateRequest {#BeatmapCreateRequest}

A `Sprite2d.create` / `Sprite3d.create` request (used by generator factories).

| Name                                                                                                                          | Type                                                   | Required | Description                                                  |
| ----------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------------ |
| `approachRate` (TypeScript, WebAssembly, Java, Python) · `ApproachRate` (C#, Go) · `approach_rate` (Rust, C++)                | `number`                                               |          | Approach rate.                                               |
| `artist` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Artist` (C#, Go)                                               | `string`                                               |          | The map artist.                                              |
| `artistUnicode` (TypeScript, WebAssembly, Java, Python) · `ArtistUnicode` (C#, Go) · `artist_unicode` (Rust, C++)             | `string`                                               |          | The map artist in its original script.                       |
| `audioFilename` (TypeScript, WebAssembly, Java, Python) · `AudioFilename` (C#, Go) · `audio_filename` (Rust, C++)             | `string`                                               |          | The audio filename.                                          |
| `audioLeadIn` (TypeScript, WebAssembly, Java, Python) · `AudioLeadIn` (C#, Go) · `audio_lead_in` (Rust, C++)                  | `number`                                               |          | `[General]` `AudioLeadIn` in milliseconds.                   |
| `backgroundPath` (TypeScript, WebAssembly, Java, Python) · `BackgroundPath` (C#, Go) · `background_path` (Rust, C++)          | `string` \| `null`                                     |          | The mapset background filename.                              |
| `beatmapSetId` (TypeScript, WebAssembly, Java, Python) · `BeatmapSetId` (C#, Go) · `beatmap_set_id` (Rust, C++)               | `integer`                                              |          | The beatmap set id.                                          |
| `bookmarks` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bookmarks` (C#, Go)                                         | `number`[]                                             |          | Editor bookmark timestamps.                                  |
| `breaks` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Breaks` (C#, Go)                                               | [BeatmapBreak](/reference/sdk/models/b#BeatmapBreak)[] |          | Break intervals.                                             |
| `circleSize` (TypeScript, WebAssembly, Java, Python) · `CircleSize` (C#, Go) · `circle_size` (Rust, C++)                      | `number`                                               |          | Circle size.                                                 |
| `comboColors` (TypeScript, WebAssembly, Java, Python) · `ComboColors` (C#, Go) · `combo_colors` (Rust, C++)                   | [Color4](/reference/sdk/models/c#Color4)[]             |          | Combo colors.                                                |
| `creator` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Creator` (C#, Go)                                             | `string`                                               |          | The map creator.                                             |
| `formatVersion` (TypeScript, WebAssembly, Java, Python) · `FormatVersion` (C#, Go) · `format_version` (Rust, C++)             | `integer`                                              |          | The `.osu` format version.                                   |
| `hitObjects` (TypeScript, WebAssembly, Java, Python) · `HitObjects` (C#, Go) · `hit_objects` (Rust, C++)                      | [HitObject](/reference/sdk/models/h#HitObject)[]       |          | Hit objects.                                                 |
| `hpDrainRate` (TypeScript, WebAssembly, Java, Python) · `HpDrainRate` (C#, Go) · `hp_drain_rate` (Rust, C++)                  | `number`                                               |          | HP drain rate.                                               |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)                                                       | `integer`                                              |          | The beatmap id.                                              |
| `mode` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mode` (C#, Go)                                                   | `integer`                                              |          | The ruleset mode.                                            |
| `overallDifficulty` (TypeScript, WebAssembly, Java, Python) · `OverallDifficulty` (C#, Go) · `overall_difficulty` (Rust, C++) | `number`                                               |          | Overall difficulty.                                          |
| `previewTime` (TypeScript, WebAssembly, Java, Python) · `PreviewTime` (C#, Go) · `preview_time` (Rust, C++)                   | `number`                                               |          | `[General]` `PreviewTime` in milliseconds (`-1` when unset). |
| `sliderMultiplier` (TypeScript, WebAssembly, Java, Python) · `SliderMultiplier` (C#, Go) · `slider_multiplier` (Rust, C++)    | `number`                                               |          | Slider velocity multiplier.                                  |
| `sliderTickRate` (TypeScript, WebAssembly, Java, Python) · `SliderTickRate` (C#, Go) · `slider_tick_rate` (Rust, C++)         | `number`                                               |          | Slider tick rate.                                            |
| `source` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Source` (C#, Go)                                               | `string`                                               |          | The map's source.                                            |
| `stackLeniency` (TypeScript, WebAssembly, Java, Python) · `StackLeniency` (C#, Go) · `stack_leniency` (Rust, C++)             | `number`                                               |          | Stack leniency.                                              |
| `tags` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tags` (C#, Go)                                                   | `string`                                               |          | The map's tags.                                              |
| `timingPoints` (TypeScript, WebAssembly, Java, Python) · `TimingPoints` (C#, Go) · `timing_points` (Rust, C++)                | [ControlPoint](/reference/sdk/models/c#ControlPoint)[] |          | Timing points.                                               |
| `title` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Title` (C#, Go)                                                 | `string`                                               |          | The map title.                                               |
| `titleUnicode` (TypeScript, WebAssembly, Java, Python) · `TitleUnicode` (C#, Go) · `title_unicode` (Rust, C++)                | `string`                                               |          | The map title in its original script.                        |
| `version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Version` (C#, Go)                                             | `string`                                               |          | The difficulty name.                                         |

## BeatmapHitsoundRequest {#BeatmapHitsoundRequest}

A request to resolve a beatmap's hitsound timeline.

| Name                                                                                                              | Type                                       | Required | Description                                                                                                             |
| ----------------------------------------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------- |
| `audioOffset` (TypeScript, WebAssembly, Java, Python) · `AudioOffset` (C#, Go) · `audio_offset` (Rust, C++)       | `number` \| `null`                         |          | osu!'s audio offset in milliseconds: a positive value moves every event that much earlier relative to the music.        |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                                 | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap whose hit objects are resolved.                                                                             |
| `mapsetPath` (TypeScript, WebAssembly, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)          | `string` \| `null`                         |          | The mapset folder (or `.osz` archive / `.osu` file) used for beatmap hitsound samples that select a custom sample bank. |
| `skinHitsounds` (TypeScript, WebAssembly, Java, Python) · `SkinHitsounds` (C#, Go) · `skin_hitsounds` (Rust, C++) | `boolean` \| `null`                        |          | Prefer the skin's samples over the mapset's samples.                                                                    |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++)                | `string` \| `null`                         |          | A skin folder path or `.osk` archive (default: the bundled skin).                                                       |

## BeatmapNameRequest {#BeatmapNameRequest}

A request naming a beatmap difficulty.

| Name                                                                        | Type     | Required | Description                              |
| --------------------------------------------------------------------------- | -------- | -------- | ---------------------------------------- |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go) | `string` | yes      | The beatmap difficulty name (`version`). |

## BeatmapsResult {#BeatmapsResult}

The loaded beatmaps and their count.

| Name                                                                                | Type                                         | Required | Description                    |
| ----------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ------------------------------ |
| `beatmaps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmaps` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap)[] | yes      | The loaded beatmaps.           |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)       | `integer`                                    | yes      | The number of loaded beatmaps. |

## BeatmapTimeRequest {#BeatmapTimeRequest}

A timing query against a beatmap model.

| Name                                                                              | Type                                       | Required | Description                                |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model whose timing is queried. |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)       | `number`                                   | yes      | The query time in milliseconds.            |

## BeatmapValueRequest {#BeatmapValueRequest}

A request that carries a beatmap model for property inspection.

| Name                                                                              | Type                                       | Required | Description        |
| --------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go) | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The beatmap model. |

## BillboardKind {#BillboardKind}

The billboard orientation taxonomy for [`SpriteOrientation`].

One of `"screenAligned"`, `"viewAligned"`, `"axisY"`, `"axisX"`, `"fixed"`.

## BitmapInfo {#BitmapInfo}

Image dimensions looked up from disk.

| Name                                                                            | Type      | Required | Description                                      |
| ------------------------------------------------------------------------------- | --------- | -------- | ------------------------------------------------ |
| `found` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Found` (C#, Go)   | `boolean` | yes      | Whether the image file was found and decoded.    |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`  | yes      | The image height in pixels (`0` when not found). |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`  | yes      | The image width in pixels (`0` when not found).  |

## BooleanOperation {#BooleanOperation}

The boolean operation to apply.

One of `"union"`, `"intersection"`, `"difference"`.

## BooleanRequest {#BooleanRequest}

A polygon boolean request.

| Name                                                                                  | Type                                                         | Required | Description             |
| ------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------- |
| `clip` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Clip` (C#, Go)           | [Vector2](/reference/sdk/models/v#Vector2)[]                 | yes      | The clip polygon.       |
| `operation` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Operation` (C#, Go) | [BooleanOperation](/reference/sdk/models/b#BooleanOperation) | yes      | The operation to apply. |
| `subject` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Subject` (C#, Go)     | [Vector2](/reference/sdk/models/v#Vector2)[]                 | yes      | The subject polygon.    |

## BoolResult {#BoolResult}

A single boolean value.

| Name                                                                          | Type      | Required | Description            |
| ----------------------------------------------------------------------------- | --------- | -------- | ---------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | `boolean` | yes      | The resulting boolean. |

## Box2 {#Box2}

An axis-aligned 2D bounding box.

| Name                                                                      | Type                                       | Required | Description         |
| ------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------- |
| `max` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Max` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The maximum corner. |
| `min` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Min` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The minimum corner. |

## Box2CenterRequest {#Box2CenterRequest}

Return the center point of a 2D bounding box.

| Name                                                                          | Type                                 | Required | Description    |
| ----------------------------------------------------------------------------- | ------------------------------------ | -------- | -------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Box2](/reference/sdk/models/b#Box2) | yes      | The input box. |

## Box2ContainsRequest {#Box2ContainsRequest}

Return whether a point lies inside or on a 2D bounding box.

| Name                                                                          | Type                                       | Required | Description        |
| ----------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------ |
| `point` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Point` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The point to test. |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Box2](/reference/sdk/models/b#Box2)       | yes      | The input box.     |

## Box2FromCenterSizeRequest {#Box2FromCenterSizeRequest}

Build a 2D bounding box from its center and size.

| Name                                                                            | Type                                       | Required | Description               |
| ------------------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------- |
| `center` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Center` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The box center.           |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)     | [Vector2](/reference/sdk/models/v#Vector2) | yes      | The box width and height. |

## Box2Result {#Box2Result}

A single 2D box value.

| Name                                                                          | Type                                 | Required | Description          |
| ----------------------------------------------------------------------------- | ------------------------------------ | -------- | -------------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Box2](/reference/sdk/models/b#Box2) | yes      | The computed result. |

## Box2SizeRequest {#Box2SizeRequest}

Return the width and height of a 2D bounding box as a vector.

| Name                                                                          | Type                                 | Required | Description    |
| ----------------------------------------------------------------------------- | ------------------------------------ | -------- | -------------- |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go) | [Box2](/reference/sdk/models/b#Box2) | yes      | The input box. |
