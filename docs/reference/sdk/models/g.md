---
title: Models · G
outline: [2]
---

# Models · G

## GameplayCreateOptions {#GameplayCreateOptions}

Shared gameplay creation options for a layer operation.

| Name                                                                                  | Type                                                                 | Required | Description                                                                                                               |
| ------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                  | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                         |
| `directory` (TypeScript, Java, Python, Rust, C++) · `Directory` (C#, Go)              | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                 |
| `gameplay` (TypeScript, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                    |
| `mods` (TypeScript, Java, Python, Rust, C++) · `Mods` (C#, Go)                        | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["HD", "DT"]`). Omitting them uses NoMod for layer operations. |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                        | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                          |
| `skinPath` (TypeScript, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++) | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                           |

## GameplayCursorCreateOptions {#GameplayCursorCreateOptions}

Shared gameplay creation options for an autopilot/replay cursor operation.

| Name                                                                                        | Type                                                                 | Required | Description                                                                                                                                     |
| ------------------------------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `beatmap` (TypeScript, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                        | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                 |          | The beatmap whose gameplay is created; omitted uses the runtime's active beatmap.                                                               |
| `directory` (TypeScript, Java, Python, Rust, C++) · `Directory` (C#, Go)                    | `string`                                                             |          | The mapset-relative directory where used skin and generated textures are written (default `sb/gameplay`).                                       |
| `gameplay` (TypeScript, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                      | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null` |          | Gameplay appearance options shared with `Media.exportStoryboardVideo`.                                                                          |
| `mods` (TypeScript, Java, Python, Rust, C++) · `Mods` (C#, Go)                              | `string`[] \| `null`                                                 |          | Enabled osu!standard mods by acronym or name (for example `["AP", "DT"]`). Omitting them uses NoMod for layer operations.                       |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                              | `string` \| `null`                                                   |          | An optional group/node label for `Layer2d`/`Layer3d` operations.                                                                                |
| `replayMode` (TypeScript, Java, Python) · `ReplayMode` (C#, Go) · `replay_mode` (Rust, C++) | [ReplayMode](/reference/sdk/models/r#ReplayMode) \| `null`           |          | How the cursor replay is produced when no `replayPath` is given (default `auto`; `none` without autoplay/autopilot/relax mods draws no cursor). |
| `replayPath` (TypeScript, Java, Python) · `ReplayPath` (C#, Go) · `replay_path` (Rust, C++) | `string` \| `null`                                                   |          | An `.osr` replay file whose cursor is drawn; wins over `replayMode`.                                                                            |
| `skinPath` (TypeScript, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++)       | `string` \| `null`                                                   |          | A skin folder path or `.osk` archive (default: the bundled Crystler -reloaded- [mapping] skin).                                                 |

## GameplayElementToggles {#GameplayElementToggles}

Visibility toggles for the individual osu! gameplay elements.

| Name                                                                                                                 | Type      | Required | Description                         |
| -------------------------------------------------------------------------------------------------------------------- | --------- | -------- | ----------------------------------- |
| `approachCircle` (TypeScript, Java, Python) · `ApproachCircle` (C#, Go) · `approach_circle` (Rust, C++)              | `boolean` |          | Draw approach circles.              |
| `comboNumbers` (TypeScript, Java, Python) · `ComboNumbers` (C#, Go) · `combo_numbers` (Rust, C++)                    | `boolean` |          | Draw combo numbers.                 |
| `cursor` (TypeScript, Java, Python, Rust, C++) · `Cursor` (C#, Go)                                                   | `boolean` |          | Draw the replay cursor.             |
| `cursorTrail` (TypeScript, Java, Python) · `CursorTrail` (C#, Go) · `cursor_trail` (Rust, C++)                       | `boolean` |          | Draw the replay cursor trail.       |
| `hitcircle` (TypeScript, Java, Python, Rust, C++) · `Hitcircle` (C#, Go)                                             | `boolean` |          | Draw hit circles.                   |
| `hitcircleOverlay` (TypeScript, Java, Python) · `HitcircleOverlay` (C#, Go) · `hitcircle_overlay` (Rust, C++)        | `boolean` |          | Draw the hit-circle overlay.        |
| `sliderBall` (TypeScript, Java, Python) · `SliderBall` (C#, Go) · `slider_ball` (Rust, C++)                          | `boolean` |          | Draw slider balls.                  |
| `sliderBody` (TypeScript, Java, Python) · `SliderBody` (C#, Go) · `slider_body` (Rust, C++)                          | `boolean` |          | Draw slider bodies.                 |
| `sliderFollowCircle` (TypeScript, Java, Python) · `SliderFollowCircle` (C#, Go) · `slider_follow_circle` (Rust, C++) | `boolean` |          | Draw slider follow circles.         |
| `sliderReverseArrow` (TypeScript, Java, Python) · `SliderReverseArrow` (C#, Go) · `slider_reverse_arrow` (Rust, C++) | `boolean` |          | Draw slider reverse arrows.         |
| `sliderTicks` (TypeScript, Java, Python) · `SliderTicks` (C#, Go) · `slider_ticks` (Rust, C++)                       | `boolean` |          | Draw slider ticks.                  |
| `spinnerBackground` (TypeScript, Java, Python) · `SpinnerBackground` (C#, Go) · `spinner_background` (Rust, C++)     | `boolean` |          | Draw the legacy spinner background. |
| `spinnerCircle` (TypeScript, Java, Python) · `SpinnerCircle` (C#, Go) · `spinner_circle` (Rust, C++)                 | `boolean` |          | Draw spinner circles and discs.     |
| `spinnerMetre` (TypeScript, Java, Python) · `SpinnerMetre` (C#, Go) · `spinner_metre` (Rust, C++)                    | `boolean` |          | Draw the spinner metre.             |

## GameplayOptions {#GameplayOptions}

Options for rendering the beatmap's osu! hit objects and replay over a video.

| Name                                                                                                                 | Type                                                                     | Required | Description                                                                |
| -------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | -------------------------------------------------------------------------- |
| `approachCircle` (TypeScript, Java, Python) · `ApproachCircle` (C#, Go) · `approach_circle` (Rust, C++)              | `boolean`                                                                |          | Whether to draw approach circles.                                          |
| `audioOffset` (TypeScript, Java, Python) · `AudioOffset` (C#, Go) · `audio_offset` (Rust, C++)                       | `number`                                                                 |          | Additional audio/timing offset in milliseconds applied to all hit objects. |
| `comboNumbers` (TypeScript, Java, Python) · `ComboNumbers` (C#, Go) · `combo_numbers` (Rust, C++)                    | `boolean`                                                                |          | Whether to draw combo numbers.                                             |
| `cursor` (TypeScript, Java, Python, Rust, C++) · `Cursor` (C#, Go)                                                   | `boolean`                                                                |          | Whether to draw the replay cursor.                                         |
| `cursorTrail` (TypeScript, Java, Python) · `CursorTrail` (C#, Go) · `cursor_trail` (Rust, C++)                       | `boolean`                                                                |          | Whether to draw the replay cursor trail.                                   |
| `elements` (TypeScript, Java, Python, Rust, C++) · `Elements` (C#, Go)                                               | [GameplayElementToggles](/reference/sdk/models/g#GameplayElementToggles) |          | Per-element visibility toggles.                                            |
| `hitcircle` (TypeScript, Java, Python, Rust, C++) · `Hitcircle` (C#, Go)                                             | `boolean`                                                                |          | Whether to draw hit circles.                                               |
| `hitcircleOverlay` (TypeScript, Java, Python) · `HitcircleOverlay` (C#, Go) · `hitcircle_overlay` (Rust, C++)        | `boolean`                                                                |          | Whether to draw the hit-circle overlay.                                    |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                                                     | [OsbLayer](/reference/sdk/models/o#OsbLayer) \| `null`                   |          | The storyboard layer the gameplay is drawn on (default `Foreground`).      |
| `scale` (TypeScript, Java, Python, Rust, C++) · `Scale` (C#, Go)                                                     | `number`                                                                 |          | Global hit-object scale multiplier (default `1`).                          |
| `sliderBall` (TypeScript, Java, Python) · `SliderBall` (C#, Go) · `slider_ball` (Rust, C++)                          | `boolean`                                                                |          | Whether to draw slider balls.                                              |
| `sliderBody` (TypeScript, Java, Python) · `SliderBody` (C#, Go) · `slider_body` (Rust, C++)                          | `boolean`                                                                |          | Whether to draw slider bodies.                                             |
| `sliderFollowCircle` (TypeScript, Java, Python) · `SliderFollowCircle` (C#, Go) · `slider_follow_circle` (Rust, C++) | `boolean`                                                                |          | Whether to draw slider follow circles.                                     |
| `sliderReverseArrow` (TypeScript, Java, Python) · `SliderReverseArrow` (C#, Go) · `slider_reverse_arrow` (Rust, C++) | `boolean`                                                                |          | Whether to draw slider reverse arrows.                                     |
| `sliderTicks` (TypeScript, Java, Python) · `SliderTicks` (C#, Go) · `slider_ticks` (Rust, C++)                       | `boolean`                                                                |          | Whether to draw slider ticks.                                              |
| `spinnerBackground` (TypeScript, Java, Python) · `SpinnerBackground` (C#, Go) · `spinner_background` (Rust, C++)     | `boolean`                                                                |          | Whether to draw the spinner background.                                    |
| `spinnerCircle` (TypeScript, Java, Python) · `SpinnerCircle` (C#, Go) · `spinner_circle` (Rust, C++)                 | `boolean`                                                                |          | Whether to draw spinner circles and discs.                                 |
| `spinnerMetre` (TypeScript, Java, Python) · `SpinnerMetre` (C#, Go) · `spinner_metre` (Rust, C++)                    | `boolean`                                                                |          | Whether to draw the spinner metre.                                         |
| `storyboardDim` (TypeScript, Java, Python) · `StoryboardDim` (C#, Go) · `storyboard_dim` (Rust, C++)                 | `number` \| `null`                                                       |          | Darken the storyboard by this amount (`0` = none, `1` = fully black).      |

## GeneratedFile {#GeneratedFile}

A generated source file.

| Name                                                                   | Type     | Required | Description                                   |
| ---------------------------------------------------------------------- | -------- | -------- | --------------------------------------------- |
| `contents` (TypeScript, Java, Python, Rust, C++) · `Contents` (C#, Go) | `string` | yes      | The file contents.                            |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)         | `string` | yes      | The file path, relative to the output folder. |

## GeneratedFiles {#GeneratedFiles}

Generated source files.

| Name                                                             | Type                                                     | Required | Description |
| ---------------------------------------------------------------- | -------------------------------------------------------- | -------- | ----------- |
| `files` (TypeScript, Java, Python, Rust, C++) · `Files` (C#, Go) | [GeneratedFile](/reference/sdk/models/g#GeneratedFile)[] | yes      | The files.  |

## GeneratedSpriteOutput {#GeneratedSpriteOutput}

One generated sub-sprite entry.

| Name                                                                                        | Type         | Required | Description                    |
| ------------------------------------------------------------------------------------------- | ------------ | -------- | ------------------------------ |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go)                            | `integer`[]  | yes      | The cell index.                |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go)                      | `number`[]   | yes      | The screen position.           |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go)                      | `number`     | yes      | The screen rotation.           |
| `scale` (TypeScript, Java, Python, Rust, C++) · `Scale` (C#, Go)                            | `number`[]   | yes      | The screen scale.              |
| `spritePath` (TypeScript, Java, Python) · `SpritePath` (C#, Go) · `sprite_path` (Rust, C++) | `string`     | yes      | The generated sprite path.     |
| `uv` (TypeScript, Java, Python, Rust, C++) · `Uv` (C#, Go)                                  | `number`[][] | yes      | The `[min, max]` UV rectangle. |

## GenerateFilter {#GenerateFilter}

Selects generated layers, sprites, objects and command kinds.

As `include`, a sprite is kept when it matches every non-empty list and only
the listed command kinds are kept. As `exclude`, a sprite is dropped when it
matches any non-empty list and the listed command kinds are dropped.

| Name                                                                                              | Type                                                                     | Required | Description                                                                                                    |
| ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------- |
| `ids` (TypeScript, Java, Python, Rust, C++) · `Ids` (C#, Go)                                      | `integer`[]                                                              |          | Stored object ids (`Node2d.id`/`Node3d.id`; an object matches its sprites and children).                       |
| `kinds` (TypeScript, Java, Python, Rust, C++) · `Kinds` (C#, Go)                                  | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | Command kinds.                                                                                                 |
| `layers` (TypeScript, Java, Python, Rust, C++) · `Layers` (C#, Go)                                | `string`[]                                                               |          | Storyboard layer identifiers (`Foreground`, or a named layer).                                                 |
| `names` (TypeScript, Java, Python, Rust, C++) · `Names` (C#, Go)                                  | `string`[]                                                               |          | Sprite or object names (a sprite's `setName`, an object's `name`; an object matches its sprites and children). |
| `texturePaths` (TypeScript, Java, Python) · `TexturePaths` (C#, Go) · `texture_paths` (Rust, C++) | `string`[]                                                               |          | Sprite texture paths.                                                                                          |

## GenerateFilterCreateRequest {#GenerateFilterCreateRequest}

`Generator.createGenerateFilter`: build an include or exclude filter.

| Name                                                                                              | Type                                                                     | Required | Description                   |
| ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ----------------------------- |
| `ids` (TypeScript, Java, Python, Rust, C++) · `Ids` (C#, Go)                                      | `integer`[]                                                              |          | Stored object ids.            |
| `kinds` (TypeScript, Java, Python, Rust, C++) · `Kinds` (C#, Go)                                  | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind)[] |          | Command kinds.                |
| `layers` (TypeScript, Java, Python, Rust, C++) · `Layers` (C#, Go)                                | `string`[]                                                               |          | Storyboard layer identifiers. |
| `names` (TypeScript, Java, Python, Rust, C++) · `Names` (C#, Go)                                  | `string`[]                                                               |          | Sprite or object names.       |
| `texturePaths` (TypeScript, Java, Python) · `TexturePaths` (C#, Go) · `texture_paths` (Rust, C++) | `string`[]                                                               |          | Sprite texture paths.         |

## GenerateOptions {#GenerateOptions}

Options for `Generator.generate` and `Generator.generateScene`.

| Name                                                                                                                                       | Type                                                                 | Required | Description                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `adobeDiskCache` (TypeScript, Java, Python) · `AdobeDiskCache` (C#, Go) · `adobe_disk_cache` (Rust, C++)                                   | `boolean`                                                            |          | Use Adobe After Effects disk-cache composition frames when the project stores disk-cache settings/data or Adobe cache directories are supplied (true by default; only full-resolution complete composition frames are used). |
| `adobeDiskCacheDirectories` (TypeScript, Java, Python) · `AdobeDiskCacheDirectories` (C#, Go) · `adobe_disk_cache_directories` (Rust, C++) | `string`[]                                                           |          | Additional Adobe After Effects disk-cache folders to search.                                                                                                                                                                 |
| `adobeDiskCacheDirectory` (TypeScript, Java, Python) · `AdobeDiskCacheDirectory` (C#, Go) · `adobe_disk_cache_directory` (Rust, C++)       | `string` \| `null`                                                   |          | Adobe After Effects disk-cache folder (created when missing).                                                                                                                                                                |
| `animationScale` (TypeScript, Java, Python) · `AnimationScale` (C#, Go) · `animation_scale` (Rust, C++)                                    | `number` \| `null`                                                   |          | Render resolution multiplier for generated animation frames.                                                                                                                                                                 |
| `backend` (TypeScript, Java, Python, Rust, C++) · `Backend` (C#, Go)                                                                       | [ProcessingBackend](/reference/sdk/models/p#ProcessingBackend)       |          | Processing backend preference (`auto`/`cpu`/`gpu`; `auto` by default).                                                                                                                                                       |
| `cache` (TypeScript, Java, Python, Rust, C++) · `Cache` (C#, Go)                                                                           | `boolean`                                                            |          | Cache generated results in the shared memory/disk cache (true by default; false disables cache reads and writes).                                                                                                            |
| `cacheDirectories` (TypeScript, Java, Python) · `CacheDirectories` (C#, Go) · `cache_directories` (Rust, C++)                              | `string`[]                                                           |          | Cache folder paths (created when missing; writes go to the first).                                                                                                                                                           |
| `cpuCores` (TypeScript, Java, Python) · `CpuCores` (C#, Go) · `cpu_cores` (Rust, C++)                                                      | `integer`[]                                                          |          | Explicit logical CPU core indices to use.                                                                                                                                                                                    |
| `diskCache` (TypeScript, Java, Python) · `DiskCache` (C#, Go) · `disk_cache` (Rust, C++)                                                   | `boolean`                                                            |          | Store generated artifacts in a disk cache instead of only memory.                                                                                                                                                            |
| `easingBake` (TypeScript, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)                                                | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`           |          | Converts selected easings into sampled linear commands (disabled by default).                                                                                                                                                |
| `easingIntensities` (TypeScript, Java, Python) · `EasingIntensities` (C#, Go) · `easing_intensities` (Rust, C++)                           | [EasingIntensity](/reference/sdk/models/e#EasingIntensity)[]         |          | Easing intensities applied to the generated commands.                                                                                                                                                                        |
| `exclude` (TypeScript, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                                       | [GenerateFilter](/reference/sdk/models/g#GenerateFilter) \| `null`   |          | What to drop (nothing when absent).                                                                                                                                                                                          |
| `gpuAdapter` (TypeScript, Java, Python) · `GpuAdapter` (C#, Go) · `gpu_adapter` (Rust, C++)                                                | `string` \| `null`                                                   |          | Preferred GPU adapter name substring.                                                                                                                                                                                        |
| `gpuIndex` (TypeScript, Java, Python) · `GpuIndex` (C#, Go) · `gpu_index` (Rust, C++)                                                      | `integer` \| `null`                                                  |          | Explicit GPU adapter index.                                                                                                                                                                                                  |
| `hardwareAcceleration` (TypeScript, Java, Python) · `HardwareAcceleration` (C#, Go) · `hardware_acceleration` (Rust, C++)                  | `boolean`                                                            |          | Enable GPU hardware acceleration where available (default true; false forces CPU processing and reports GPU-only effects as skipped).                                                                                        |
| `include` (TypeScript, Java, Python, Rust, C++) · `Include` (C#, Go)                                                                       | [GenerateFilter](/reference/sdk/models/g#GenerateFilter) \| `null`   |          | What to keep (everything when absent).                                                                                                                                                                                       |
| `loops` (TypeScript, Java, Python, Rust, C++) · `Loops` (C#, Go)                                                                           | [CommandLoop](/reference/sdk/models/c#CommandLoop)[]                 |          | Loop groups wrapping the generated commands.                                                                                                                                                                                 |
| `maxCpuCores` (TypeScript, Java, Python) · `MaxCpuCores` (C#, Go) · `max_cpu_cores` (Rust, C++)                                            | `integer` \| `null`                                                  |          | Maximum CPU worker threads.                                                                                                                                                                                                  |
| `maxGpuFrames` (TypeScript, Java, Python) · `MaxGpuFrames` (C#, Go) · `max_gpu_frames` (Rust, C++)                                         | `integer` \| `null`                                                  |          | Maximum GPU frames allowed in flight.                                                                                                                                                                                        |
| `maxGpuVramMb` (TypeScript, Java, Python) · `MaxGpuVramMb` (C#, Go) · `max_gpu_vram_mb` (Rust, C++)                                        | `integer` \| `null`                                                  |          | Maximum GPU VRAM budget in MiB.                                                                                                                                                                                              |
| `maxMemoryMb` (TypeScript, Java, Python) · `MaxMemoryMb` (C#, Go) · `max_memory_mb` (Rust, C++)                                            | `integer` \| `null`                                                  |          | Maximum CPU memory budget in MiB.                                                                                                                                                                                            |
| `multithreaded` (TypeScript, Java, Python, Rust, C++) · `Multithreaded` (C#, Go)                                                           | `boolean`                                                            |          | Generate concurrently with multiple threads (default `true`).                                                                                                                                                                |
| `offsets` (TypeScript, Java, Python, Rust, C++) · `Offsets` (C#, Go)                                                                       | [CommandOffset](/reference/sdk/models/c#CommandOffset)[]             |          | Time offsets applied to the generated commands.                                                                                                                                                                              |
| `projection` (TypeScript, Java, Python, Rust, C++) · `Projection` (C#, Go)                                                                 | [AeProjectionMode](/reference/sdk/models/a#AeProjectionMode)         |          | How 3D layers and cameras are projected (`auto`/`flat2d`/ `orthographic`/`perspective`).                                                                                                                                     |
| `projectionDepthFade` (TypeScript, Java, Python) · `ProjectionDepthFade` (C#, Go) · `projection_depth_fade` (Rust, C++)                    | `boolean`                                                            |          | Fade/clip layers near or behind the camera (default true).                                                                                                                                                                   |
| `projectionWarp` (TypeScript, Java, Python) · `ProjectionWarp` (C#, Go) · `projection_warp` (Rust, C++)                                    | `boolean`                                                            |          | Perspective-correctly warp baked 3D textures into screen space (default true).                                                                                                                                               |
| `sampling` (TypeScript, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                                                     | [CommandSampling](/reference/sdk/models/c#CommandSampling) \| `null` |          | The command sampling, layered over the generator's configured sampling.                                                                                                                                                      |
| `spriteScale` (TypeScript, Java, Python) · `SpriteScale` (C#, Go) · `sprite_scale` (Rust, C++)                                             | `number` \| `null`                                                   |          | Render resolution multiplier for generated sprite textures.                                                                                                                                                                  |
| `timeStep` (TypeScript, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                                                      | `number` \| `null`                                                   |          | The sample step in milliseconds for baked objects (default `16`).                                                                                                                                                            |

## GenerateOptionsCreateRequest {#GenerateOptionsCreateRequest}

`Generator.createGenerateOptions`: build generate options.

| Name                                                                                                                                       | Type                                                                 | Required | Description                                                                                                                           |
| ------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `adobeDiskCache` (TypeScript, Java, Python) · `AdobeDiskCache` (C#, Go) · `adobe_disk_cache` (Rust, C++)                                   | `boolean`                                                            |          | Use Adobe After Effects disk-cache composition frames (default true).                                                                 |
| `adobeDiskCacheDirectories` (TypeScript, Java, Python) · `AdobeDiskCacheDirectories` (C#, Go) · `adobe_disk_cache_directories` (Rust, C++) | `string`[]                                                           |          | Additional Adobe After Effects disk-cache folders to search.                                                                          |
| `adobeDiskCacheDirectory` (TypeScript, Java, Python) · `AdobeDiskCacheDirectory` (C#, Go) · `adobe_disk_cache_directory` (Rust, C++)       | `string` \| `null`                                                   |          | Adobe After Effects disk-cache folder (created when missing).                                                                         |
| `animationScale` (TypeScript, Java, Python) · `AnimationScale` (C#, Go) · `animation_scale` (Rust, C++)                                    | `number` \| `null`                                                   |          | Render resolution multiplier for generated animation frames.                                                                          |
| `backend` (TypeScript, Java, Python, Rust, C++) · `Backend` (C#, Go)                                                                       | [ProcessingBackend](/reference/sdk/models/p#ProcessingBackend)       |          | Processing backend preference (`auto`/`cpu`/`gpu`).                                                                                   |
| `cache` (TypeScript, Java, Python, Rust, C++) · `Cache` (C#, Go)                                                                           | `boolean`                                                            |          | Cache generated results in the shared memory/disk cache (true by default; false disables cache reads and writes).                     |
| `cacheDirectories` (TypeScript, Java, Python) · `CacheDirectories` (C#, Go) · `cache_directories` (Rust, C++)                              | `string`[]                                                           |          | Cache folder paths.                                                                                                                   |
| `cpuCores` (TypeScript, Java, Python) · `CpuCores` (C#, Go) · `cpu_cores` (Rust, C++)                                                      | `integer`[]                                                          |          | Explicit logical CPU core indices.                                                                                                    |
| `diskCache` (TypeScript, Java, Python) · `DiskCache` (C#, Go) · `disk_cache` (Rust, C++)                                                   | `boolean`                                                            |          | Store generated artifacts in a disk cache.                                                                                            |
| `easingBake` (TypeScript, Java, Python) · `EasingBake` (C#, Go) · `easing_bake` (Rust, C++)                                                | [EasingBake](/reference/sdk/models/e#EasingBake) \| `null`           |          | Converts selected easings into sampled linear commands (disabled by default).                                                         |
| `easingIntensities` (TypeScript, Java, Python) · `EasingIntensities` (C#, Go) · `easing_intensities` (Rust, C++)                           | [EasingIntensity](/reference/sdk/models/e#EasingIntensity)[]         |          | Easing intensities, from `Generator.createEasingIntensity`.                                                                           |
| `exclude` (TypeScript, Java, Python, Rust, C++) · `Exclude` (C#, Go)                                                                       | [GenerateFilter](/reference/sdk/models/g#GenerateFilter) \| `null`   |          | What to drop, from `Generator.createGenerateFilter`.                                                                                  |
| `gpuAdapter` (TypeScript, Java, Python) · `GpuAdapter` (C#, Go) · `gpu_adapter` (Rust, C++)                                                | `string` \| `null`                                                   |          | Preferred GPU adapter name substring.                                                                                                 |
| `gpuIndex` (TypeScript, Java, Python) · `GpuIndex` (C#, Go) · `gpu_index` (Rust, C++)                                                      | `integer` \| `null`                                                  |          | Explicit GPU adapter index.                                                                                                           |
| `hardwareAcceleration` (TypeScript, Java, Python) · `HardwareAcceleration` (C#, Go) · `hardware_acceleration` (Rust, C++)                  | `boolean`                                                            |          | Enable GPU hardware acceleration where available (default true; false forces CPU processing and reports GPU-only effects as skipped). |
| `include` (TypeScript, Java, Python, Rust, C++) · `Include` (C#, Go)                                                                       | [GenerateFilter](/reference/sdk/models/g#GenerateFilter) \| `null`   |          | What to keep, from `Generator.createGenerateFilter`.                                                                                  |
| `loops` (TypeScript, Java, Python, Rust, C++) · `Loops` (C#, Go)                                                                           | [CommandLoop](/reference/sdk/models/c#CommandLoop)[]                 |          | Loop groups, from `Generator.createCommandLoop`.                                                                                      |
| `maxCpuCores` (TypeScript, Java, Python) · `MaxCpuCores` (C#, Go) · `max_cpu_cores` (Rust, C++)                                            | `integer` \| `null`                                                  |          | Maximum CPU worker threads.                                                                                                           |
| `maxGpuFrames` (TypeScript, Java, Python) · `MaxGpuFrames` (C#, Go) · `max_gpu_frames` (Rust, C++)                                         | `integer` \| `null`                                                  |          | Maximum GPU frames allowed in flight.                                                                                                 |
| `maxGpuVramMb` (TypeScript, Java, Python) · `MaxGpuVramMb` (C#, Go) · `max_gpu_vram_mb` (Rust, C++)                                        | `integer` \| `null`                                                  |          | Maximum GPU VRAM budget in MiB.                                                                                                       |
| `maxMemoryMb` (TypeScript, Java, Python) · `MaxMemoryMb` (C#, Go) · `max_memory_mb` (Rust, C++)                                            | `integer` \| `null`                                                  |          | Maximum CPU memory budget in MiB.                                                                                                     |
| `multithreaded` (TypeScript, Java, Python, Rust, C++) · `Multithreaded` (C#, Go)                                                           | `boolean`                                                            |          | Generate concurrently with multiple threads (default `true`).                                                                         |
| `offsets` (TypeScript, Java, Python, Rust, C++) · `Offsets` (C#, Go)                                                                       | [CommandOffset](/reference/sdk/models/c#CommandOffset)[]             |          | Time offsets, from `Generator.createCommandOffset`.                                                                                   |
| `projection` (TypeScript, Java, Python, Rust, C++) · `Projection` (C#, Go)                                                                 | [AeProjectionMode](/reference/sdk/models/a#AeProjectionMode)         |          | How 3D layers and cameras are projected (`auto`/`flat2d`/ `orthographic`/`perspective`).                                              |
| `projectionDepthFade` (TypeScript, Java, Python) · `ProjectionDepthFade` (C#, Go) · `projection_depth_fade` (Rust, C++)                    | `boolean`                                                            |          | Fade/clip layers near or behind the camera (default true).                                                                            |
| `projectionWarp` (TypeScript, Java, Python) · `ProjectionWarp` (C#, Go) · `projection_warp` (Rust, C++)                                    | `boolean`                                                            |          | Perspective-correctly warp baked 3D textures into screen space (default true).                                                        |
| `sampling` (TypeScript, Java, Python, Rust, C++) · `Sampling` (C#, Go)                                                                     | [CommandSampling](/reference/sdk/models/c#CommandSampling) \| `null` |          | The command sampling, from `Generator.createSampling`.                                                                                |
| `spriteScale` (TypeScript, Java, Python) · `SpriteScale` (C#, Go) · `sprite_scale` (Rust, C++)                                             | `number` \| `null`                                                   |          | Render resolution multiplier for generated sprites.                                                                                   |
| `timeStep` (TypeScript, Java, Python) · `TimeStep` (C#, Go) · `time_step` (Rust, C++)                                                      | `number` \| `null`                                                   |          | The sample step in milliseconds for baked objects.                                                                                    |

## GeneratorAssignDifficultyRequest {#GeneratorAssignDifficultyRequest}

A generator runtime difficulty assignment request.

| Name                                                                   | Type                                       | Required | Description                                                  |
| ---------------------------------------------------------------------- | ------------------------------------------ | -------- | ------------------------------------------------------------ |
| `beatmap` (TypeScript, Java, Python, Rust, C++) · `Beatmap` (C#, Go)   | [Beatmap](/reference/sdk/models/b#Beatmap) | yes      | The `.osu` beatmap difficulty to assign.                     |
| `mapset` (TypeScript, Java, Python, Rust, C++) · `Mapset` (C#, Go)     | `string` \| `null`                         |          | The target mapset name (defaults to the active mapset).      |
| `select` (TypeScript, Java, Python, Rust, C++) · `Select` (C#, Go)     | `boolean` \| `null`                        |          | Whether to activate the difficulty (default `true`).         |
| `timeline` (TypeScript, Java, Python, Rust, C++) · `Timeline` (C#, Go) | `integer` \| `null`                        |          | The target timeline index (defaults to the active timeline). |

## GeneratorAssignMapsetRequest {#GeneratorAssignMapsetRequest}

A generator runtime mapset assignment request.

| Name                                                                   | Type                                     | Required | Description                                                  |
| ---------------------------------------------------------------------- | ---------------------------------------- | -------- | ------------------------------------------------------------ |
| `mapset` (TypeScript, Java, Python, Rust, C++) · `Mapset` (C#, Go)     | [Mapset](/reference/sdk/models/m#Mapset) | yes      | The mapset to assign.                                        |
| `select` (TypeScript, Java, Python, Rust, C++) · `Select` (C#, Go)     | `boolean` \| `null`                      |          | Whether to activate the mapset (default `true`).             |
| `timeline` (TypeScript, Java, Python, Rust, C++) · `Timeline` (C#, Go) | `integer` \| `null`                      |          | The target timeline index (defaults to the active timeline). |

## GeneratorCamera2dCreateRequest {#GeneratorCamera2dCreateRequest}

Create a 2D camera value for a generator runtime.

| Name                                                             | Type                | Required | Description                                    |
| ---------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | An optional camera selection index.            |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | An optional camera name for generator lookups. |

## GeneratorCamera3dCreateRequest {#GeneratorCamera3dCreateRequest}

Create a 3D camera value for a generator runtime.

| Name                                                             | Type                                                           | Required | Description                                    |
| ---------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ---------------------------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null`                                            |          | An optional camera selection index.            |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)   | [Camera3dKind](/reference/sdk/models/c#Camera3dKind) \| `null` |          | The 3D projection kind (default perspective).  |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`                                             |          | An optional camera name for generator lookups. |

## GeneratorContextInfo {#GeneratorContextInfo}

The generator context's paths, metadata, RNG seed, dependencies and log.

| Name                                                                                                          | Type       | Required | Description                                                          |
| ------------------------------------------------------------------------------------------------------------- | ---------- | -------- | -------------------------------------------------------------------- |
| `assetPath` (TypeScript, Java, Python) · `AssetPath` (C#, Go) · `asset_path` (Rust, C++)                      | `string`   | yes      | The project asset directory.                                         |
| `audioDuration` (TypeScript, Java, Python) · `AudioDuration` (C#, Go) · `audio_duration` (Rust, C++)          | `number`   | yes      | The loaded audio duration in milliseconds.                           |
| `audioSampleRate` (TypeScript, Java, Python) · `AudioSampleRate` (C#, Go) · `audio_sample_rate` (Rust, C++)   | `number`   | yes      | The loaded audio sample rate in hertz (`0` when no audio is loaded). |
| `baseName` (TypeScript, Java, Python) · `BaseName` (C#, Go) · `base_name` (Rust, C++)                         | `string`   | yes      | The script base identifier.                                          |
| `dependencies` (TypeScript, Java, Python, Rust, C++) · `Dependencies` (C#, Go)                                | `string`[] | yes      | Registered dependency paths.                                         |
| `log` (TypeScript, Java, Python, Rust, C++) · `Log` (C#, Go)                                                  | `string`   | yes      | The generator log text.                                              |
| `mapsetPath` (TypeScript, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)                   | `string`   | yes      | The mapset root directory.                                           |
| `multithreaded` (TypeScript, Java, Python, Rust, C++) · `Multithreaded` (C#, Go)                              | `boolean`  | yes      | Whether the effect is marked multithreaded (default `true`).         |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                                | `string`   | yes      | The script name.                                                     |
| `projectPath` (TypeScript, Java, Python) · `ProjectPath` (C#, Go) · `project_path` (Rust, C++)                | `string`   | yes      | The project root directory.                                          |
| `randomSeed` (TypeScript, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                   | `integer`  | yes      | The current deterministic RNG seed.                                  |
| `storyboardFolder` (TypeScript, Java, Python) · `StoryboardFolder` (C#, Go) · `storyboard_folder` (Rust, C++) | `string`   | yes      | The storyboard folder name.                                          |

## GeneratorContextRequest {#GeneratorContextRequest}

Configure generator context paths and metadata.

| Name                                                                                                          | Type                                                                     | Required | Description                                                      |
| ------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | -------- | ---------------------------------------------------------------- |
| `baseName` (TypeScript, Java, Python) · `BaseName` (C#, Go) · `base_name` (Rust, C++)                         | `string` \| `null`                                                       |          | The script base identifier.                                      |
| `filesystem` (TypeScript, Java, Python, Rust, C++) · `Filesystem` (C#, Go)                                    | [FilesystemContext](/reference/sdk/models/f#FilesystemContext) \| `null` |          | The filesystem context (`native` or `memory`; default `native`). |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                                            | `number` \| `null`                                                       |          | The storyboard height in pixels (default `480`).                 |
| `mapsetPath` (TypeScript, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)                   | `string` \| `null`                                                       |          | The mapset root directory.                                       |
| `multithreaded` (TypeScript, Java, Python, Rust, C++) · `Multithreaded` (C#, Go)                              | `boolean` \| `null`                                                      |          | Whether the effect is marked multithreaded (default `true`).     |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)                                                | `string` \| `null`                                                       |          | The script name.                                                 |
| `projectPath` (TypeScript, Java, Python) · `ProjectPath` (C#, Go) · `project_path` (Rust, C++)                | `string` \| `null`                                                       |          | The project root directory.                                      |
| `randomSeed` (TypeScript, Java, Python) · `RandomSeed` (C#, Go) · `random_seed` (Rust, C++)                   | `integer` \| `null`                                                      |          | Optionally reseed the deterministic RNG.                         |
| `storyboardFolder` (TypeScript, Java, Python) · `StoryboardFolder` (C#, Go) · `storyboard_folder` (Rust, C++) | `string` \| `null`                                                       |          | The storyboard folder name.                                      |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                                              | `number` \| `null`                                                       |          | The storyboard width in pixels (default `640`).                  |

## GeneratorGenerateRequest {#GeneratorGenerateRequest}

`Generator.generate`: options for the built storyboard.

| Name                                                                 | Type                                                                 | Required | Description                                                                                                                         |
| -------------------------------------------------------------------- | -------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `options` (TypeScript, Java, Python, Rust, C++) · `Options` (C#, Go) | [GenerateOptions](/reference/sdk/models/g#GenerateOptions) \| `null` |          | The generate options (time step, sampling, filters, easing intensities, offsets and loops), from `Generator.createGenerateOptions`. |

## GeneratorObjectRequest {#GeneratorObjectRequest}

Locate a generator layer, sprite, node, scene or camera by index or name.

| Name                                                             | Type                | Required | Description                                                     |
| ---------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The object index to look up.                                    |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The object name to look up. Objects without a name never match. |

## GeneratorSelectDifficultyRequest {#GeneratorSelectDifficultyRequest}

A generator runtime difficulty selection request.

| Name                                                                       | Type                | Required | Description                                                  |
| -------------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------ |
| `difficulty` (TypeScript, Java, Python, Rust, C++) · `Difficulty` (C#, Go) | `string`            | yes      | The difficulty name (`.osu` `version`) to activate.          |
| `mapset` (TypeScript, Java, Python, Rust, C++) · `Mapset` (C#, Go)         | `string` \| `null`  |          | The mapset name (defaults to the active mapset).             |
| `timeline` (TypeScript, Java, Python, Rust, C++) · `Timeline` (C#, Go)     | `integer` \| `null` |          | The target timeline index (defaults to the active timeline). |

## GeneratorSelectMapsetRequest {#GeneratorSelectMapsetRequest}

A generator runtime mapset selection request.

| Name                                                                   | Type                | Required | Description                                                  |
| ---------------------------------------------------------------------- | ------------------- | -------- | ------------------------------------------------------------ |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)         | `string`            | yes      | The mapset name to activate.                                 |
| `timeline` (TypeScript, Java, Python, Rust, C++) · `Timeline` (C#, Go) | `integer` \| `null` |          | The target timeline index (defaults to the active timeline). |

## GeneratorTimelineCreateRequest {#GeneratorTimelineCreateRequest}

Wire request for `Generator.createTimeline` with its payload fields.

| Name                                                             | Type                | Required | Description                         |
| ---------------------------------------------------------------- | ------------------- | -------- | ----------------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The timeline's selection index.     |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | An optional label for the timeline. |

## GeneratorTimelineInfoRequest {#GeneratorTimelineInfoRequest}

A generator runtime timeline context info query.

| Name                                                                   | Type                | Required | Description                                                     |
| ---------------------------------------------------------------------- | ------------------- | -------- | --------------------------------------------------------------- |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)         | `number` \| `null`  |          | The time in milliseconds used for the BPM sample (default `0`). |
| `timeline` (TypeScript, Java, Python, Rust, C++) · `Timeline` (C#, Go) | `integer` \| `null` |          | The target timeline index (defaults to the active timeline).    |

## GeneratorTimelineSelectRequest {#GeneratorTimelineSelectRequest}

A generator runtime timeline reference/selection request.

| Name                                                             | Type                | Required | Description                                                            |
| ---------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go) | `integer` \| `null` |          | The timeline index to select (by list position when `name` is absent). |
| `name` (TypeScript, Java, Python, Rust, C++) · `Name` (C#, Go)   | `string` \| `null`  |          | The timeline name to select.                                           |

## GetFftRequest {#GetFftRequest}

An FFT request against the runtime's loaded audio.

| Name                                                                                                                    | Type                                                     | Required | Description                                                                              |
| ----------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | -------- | ---------------------------------------------------------------------------------------- |
| `cutoff` (TypeScript, Java, Python, Rust, C++) · `Cutoff` (C#, Go)                                                      | `number` \| `null`                                       |          | A normalization cut-off fraction in `0..=1`.                                             |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go)                                                      | [OsbEasing](/reference/sdk/models/o#OsbEasing) \| `null` |          | The easing applied across the bins.                                                      |
| `floatingPointValues` (TypeScript, Java, Python) · `FloatingPointValues` (C#, Go) · `floating_point_values` (Rust, C++) | `integer` \| `null`                                      |          | Number of raw FFT floating-point values (default 1024).                                  |
| `frequencyCutoff` (TypeScript, Java, Python) · `FrequencyCutoff` (C#, Go) · `frequency_cutoff` (Rust, C++)              | `number` \| `null`                                       |          | A frequency cut-off in hertz (enables advanced spectrum sampling).                       |
| `lengthMultiplier` (TypeScript, Java, Python) · `LengthMultiplier` (C#, Go) · `length_multiplier` (Rust, C++)           | `integer` \| `null`                                      |          | Output length multiplier (source default 10 for advanced sampling).                      |
| `magnitudes` (TypeScript, Java, Python, Rust, C++) · `Magnitudes` (C#, Go)                                              | `integer`                                                | yes      | Number of frequency bins.                                                                |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                                          | `string` \| `null`                                       |          | Optional audio path (relative to the mapset root) to sample instead of the loaded audio. |
| `splitChannels` (TypeScript, Java, Python) · `SplitChannels` (C#, Go) · `split_channels` (Rust, C++)                    | `boolean` \| `null`                                      |          | Whether to duplicate each bin into separate channel values.                              |
| `stretch` (TypeScript, Java, Python, Rust, C++) · `Stretch` (C#, Go)                                                    | `number` \| `null`                                       |          | Spectrum stretch factor (1.0 by default).                                                |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)                                                          | `number`                                                 | yes      | Sample time in milliseconds.                                                             |

## GetOriginVectorRequest {#GetOriginVectorRequest}

The anchor offset for an origin.

| Name                                                               | Type                                           | Required | Description               |
| ------------------------------------------------------------------ | ---------------------------------------------- | -------- | ------------------------- |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go) | `number`                                       | yes      | The sprite height.        |
| `origin` (TypeScript, Java, Python, Rust, C++) · `Origin` (C#, Go) | [OsbOrigin](/reference/sdk/models/o#OsbOrigin) | yes      | The sprite anchor origin. |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)   | `number`                                       | yes      | The sprite width.         |

## Glyph {#Glyph}

One glyph in a bitmap atlas.

| Name                                                                               | Type     | Required | Description             |
| ---------------------------------------------------------------------------------- | -------- | -------- | ----------------------- |
| `advance` (TypeScript, Java, Python, Rust, C++) · `Advance` (C#, Go)               | `number` |          | The horizontal advance. |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                 | `number` |          | The draw height.        |
| `offsetX` (TypeScript, Java, Python) · `OffsetX` (C#, Go) · `offset_x` (Rust, C++) | `number` |          | The horizontal bearing. |
| `offsetY` (TypeScript, Java, Python) · `OffsetY` (C#, Go) · `offset_y` (Rust, C++) | `number` |          | The vertical bearing.   |
| `sprite` (TypeScript, Java, Python, Rust, C++) · `Sprite` (C#, Go)                 | `string` | yes      | The glyph sprite path.  |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                   | `number` |          | The draw width.         |

## GlyphAtlas {#GlyphAtlas}

A bitmap glyph atlas keyed by character.

| Name                                                                                        | Type                                                | Required | Description                    |
| ------------------------------------------------------------------------------------------- | --------------------------------------------------- | -------- | ------------------------------ |
| `glyphs` (TypeScript, Java, Python, Rust, C++) · `Glyphs` (C#, Go)                          | map<string, [Glyph](/reference/sdk/models/g#Glyph)> |          | The glyphs keyed by character. |
| `lineHeight` (TypeScript, Java, Python) · `LineHeight` (C#, Go) · `line_height` (Rust, C++) | `number`                                            |          | The line height.               |

## GradientFill {#GradientFill}

A multi-stop linear or radial gradient fill, in offsets from the shape center.

| Name                                                             | Type                                                   | Required | Description                                                                  |
| ---------------------------------------------------------------- | ------------------------------------------------------ | -------- | ---------------------------------------------------------------------------- |
| `from` (TypeScript, Java, Python, Rust, C++) · `From` (C#, Go)   | [Vector2](/reference/sdk/models/v#Vector2)             | yes      | The start point (linear) or center (radial), relative to the shape center.   |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)   | [GradientKind](/reference/sdk/models/g#GradientKind)   | yes      | Linear or radial.                                                            |
| `stops` (TypeScript, Java, Python, Rust, C++) · `Stops` (C#, Go) | [GradientStop](/reference/sdk/models/g#GradientStop)[] | yes      | The color stops (offset `0..=1`); unsorted stops are sorted by offset.       |
| `to` (TypeScript, Java, Python, Rust, C++) · `To` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2)             | yes      | The end point (linear) or edge point (radial), relative to the shape center. |

## GradientKind {#GradientKind}

The geometry of a multi-stop gradient fill.

One of `"Linear"`, `"Radial"`.

## GradientStop {#GradientStop}

A multi-stop gradient color stop.

| Name                                                               | Type                                           | Required | Description                       |
| ------------------------------------------------------------------ | ---------------------------------------------- | -------- | --------------------------------- |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)   | [RgbaColor](/reference/sdk/models/r#RgbaColor) | yes      | The stop color.                   |
| `offset` (TypeScript, Java, Python, Rust, C++) · `Offset` (C#, Go) | `number`                                       | yes      | The stop position in `0.0..=1.0`. |

## GroupAddIndexRequest {#GroupAddIndexRequest}

Record a depth index on a group.

| Name                                                             | Type      | Required | Description          |
| ---------------------------------------------------------------- | --------- | -------- | -------------------- |
| `index` (TypeScript, Java, Python, Rust, C++) · `Index` (C#, Go) | `number`  | yes      | The index to record. |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle.    |

## GroupBoundsRequest {#GroupBoundsRequest}

Check whether a group's sampled bounds intersect the screen.

| Name                                                                                              | Type                                                 | Required | Description                                                             |
| ------------------------------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `bounds` (TypeScript, Java, Python, Rust, C++) · `Bounds` (C#, Go)                                | [Box2](/reference/sdk/models/b#Box2) \| `null`       |          | A custom storyboard bounds rectangle (defaults to the widescreen area). |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                                  | `integer`                                            | yes      | The group handle.                                                       |
| `originOffset` (TypeScript, Java, Python) · `OriginOffset` (C#, Go) · `origin_offset` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | An additional origin offset in texture pixels.                          |
| `size` (TypeScript, Java, Python, Rust, C++) · `Size` (C#, Go)                                    | [Vector2](/reference/sdk/models/v#Vector2)           | yes      | The group bitmap size in pixels.                                        |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)                                    | `number`                                             | yes      | The sample time in milliseconds.                                        |

## GroupChangePositionRequest {#GroupChangePositionRequest}

Move a group to another osu! layer (`ChangePosition`).

| Name                                                                                  | Type                                         | Required | Description                 |
| ------------------------------------------------------------------------------------- | -------------------------------------------- | -------- | --------------------------- |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                    | yes      | The group handle.           |
| `osbLayer` (TypeScript, Java, Python) · `OsbLayer` (C#, Go) · `osb_layer` (Rust, C++) | [OsbLayer](/reference/sdk/models/o#OsbLayer) | yes      | The destination osu! layer. |

## GroupClearCommandsRequest {#GroupClearCommandsRequest}

Clear commands of one kind on a group, optionally within a time range.

| Name                                                                                  | Type                                                                   | Required | Description                                                             |
| ------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | ----------------------------------------------------------------------- |
| `cleanCut` (TypeScript, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null`                                                    |          | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` (TypeScript, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`                                                     |          | The range start in milliseconds (unbounded when omitted).               |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)                        | [StoryboardCommandKind](/reference/sdk/models/s#StoryboardCommandKind) | yes      | The command kind to clear.                                              |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`                                                              | yes      | The group handle.                                                       |
| `toTime` (TypeScript, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`                                                     |          | The range end in milliseconds (unbounded when omitted).                 |

## GroupClearRequest {#GroupClearRequest}

Clear all commands on a group, optionally within a time range.

| Name                                                                                  | Type                | Required | Description                                                             |
| ------------------------------------------------------------------------------------- | ------------------- | -------- | ----------------------------------------------------------------------- |
| `cleanCut` (TypeScript, Java, Python) · `CleanCut` (C#, Go) · `clean_cut` (Rust, C++) | `boolean` \| `null` |          | Split/trim overlapping commands at the cut boundaries (default `true`). |
| `fromTime` (TypeScript, Java, Python) · `FromTime` (C#, Go) · `from_time` (Rust, C++) | `number` \| `null`  |          | The range start in milliseconds (unbounded when omitted).               |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                      | `integer`           | yes      | The group handle.                                                       |
| `toTime` (TypeScript, Java, Python) · `ToTime` (C#, Go) · `to_time` (Rust, C++)       | `number` \| `null`  |          | The range end in milliseconds (unbounded when omitted).                 |

## GroupCommandRequest {#GroupCommandRequest}

Append a transform command to a group.

| Name                                                                                     | Type                                                             | Required | Description                                                |
| ---------------------------------------------------------------------------------------- | ---------------------------------------------------------------- | -------- | ---------------------------------------------------------- |
| `easing` (TypeScript, Java, Python, Rust, C++) · `Easing` (C#, Go)                       | [EasingValue](/reference/sdk/models/e#EasingValue)               |          | The easing function or custom cubic-bezier curve.          |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                             | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`   |          | The typed end value (scalar, point, color or parameter).   |
| `endTime` (TypeScript, Java, Python) · `EndTime` (C#, Go) · `end_time` (Rust, C++)       | `number`                                                         | yes      | The command end time in milliseconds.                      |
| `kind` (TypeScript, Java, Python, Rust, C++) · `Kind` (C#, Go)                           | [CommandRequestKind](/reference/sdk/models/c#CommandRequestKind) | yes      | The command kind.                                          |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)                         | `integer`                                                        | yes      | The group handle.                                          |
| `parameter` (TypeScript, Java, Python, Rust, C++) · `Parameter` (C#, Go)                 | [ParameterType](/reference/sdk/models/p#ParameterType) \| `null` |          | The parameter kind for a `parameter` command.              |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                         | [CommandValue](/reference/sdk/models/c#CommandValue) \| `null`   |          | The typed start value (scalar, point, color or parameter). |
| `startTime` (TypeScript, Java, Python) · `StartTime` (C#, Go) · `start_time` (Rust, C++) | `number`                                                         | yes      | The command start time in milliseconds.                    |

## GroupDiscardResult {#GroupDiscardResult}

The result of discarding a group.

| Name                                                                                        | Type      | Required | Description                               |
| ------------------------------------------------------------------------------------------- | --------- | -------- | ----------------------------------------- |
| `layerCount` (TypeScript, Java, Python) · `LayerCount` (C#, Go) · `layer_count` (Rust, C++) | `integer` | yes      | The number of remaining top-level layers. |

## GroupFlushResult {#GroupFlushResult}

The result of flushing a group.

| Name                                                                 | Type      | Required | Description                                  |
| -------------------------------------------------------------------- | --------- | -------- | -------------------------------------------- |
| `removed` (TypeScript, Java, Python, Rust, C++) · `Removed` (C#, Go) | `integer` | yes      | The number of zero-duration sprites removed. |

## GroupIndexesResult {#GroupIndexesResult}

A group's depth indexes and bounds.

| Name                                                                 | Type       | Required | Description                               |
| -------------------------------------------------------------------- | ---------- | -------- | ----------------------------------------- |
| `highest` (TypeScript, Java, Python, Rust, C++) · `Highest` (C#, Go) | `number`   | yes      | The highest recorded index.               |
| `indexes` (TypeScript, Java, Python, Rust, C++) · `Indexes` (C#, Go) | `number`[] | yes      | The recorded indexes, in insertion order. |
| `lowest` (TypeScript, Java, Python, Rust, C++) · `Lowest` (C#, Go)   | `number`   | yes      | The lowest recorded index.                |

## GroupInitialStateRequest {#GroupInitialStateRequest}

Update a group's initial transform state.

| Name                                                                         | Type                                                 | Required | Description                           |
| ---------------------------------------------------------------------------- | ---------------------------------------------------- | -------- | ------------------------------------- |
| `additive` (TypeScript, Java, Python, Rust, C++) · `Additive` (C#, Go)       | `boolean` \| `null`                                  |          | The new initial additive flag.        |
| `anchor` (TypeScript, Java, Python, Rust, C++) · `Anchor` (C#, Go)           | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The new initial origin anchor offset. |
| `color` (TypeScript, Java, Python, Rust, C++) · `Color` (C#, Go)             | [Color4](/reference/sdk/models/c#Color4) \| `null`   |          | The new initial color tint.           |
| `flipH` (TypeScript, Java, Python) · `FlipH` (C#, Go) · `flip_h` (Rust, C++) | `boolean` \| `null`                                  |          | The new initial horizontal-flip flag. |
| `flipV` (TypeScript, Java, Python) · `FlipV` (C#, Go) · `flip_v` (Rust, C++) | `boolean` \| `null`                                  |          | The new initial vertical-flip flag.   |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go)             | `integer`                                            | yes      | The group handle.                     |
| `opacity` (TypeScript, Java, Python, Rust, C++) · `Opacity` (C#, Go)         | `number` \| `null`                                   |          | The new initial opacity in `0..=1`.   |
| `position` (TypeScript, Java, Python, Rust, C++) · `Position` (C#, Go)       | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The new initial position.             |
| `rotation` (TypeScript, Java, Python, Rust, C++) · `Rotation` (C#, Go)       | `number` \| `null`                                   |          | The new initial rotation in radians.  |
| `scale` (TypeScript, Java, Python, Rust, C++) · `Scale` (C#, Go)             | [Vector2](/reference/sdk/models/v#Vector2) \| `null` |          | The new initial scale.                |

## GroupRequest {#GroupRequest}

A group (or layer) handle request.

| Name                                                             | Type      | Required | Description       |
| ---------------------------------------------------------------- | --------- | -------- | ----------------- |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle. |

## GroupReverseDepthRequest {#GroupReverseDepthRequest}

Set a group's reverse-depth flag.

| Name                                                             | Type      | Required | Description                                    |
| ---------------------------------------------------------------- | --------- | -------- | ---------------------------------------------- |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle.                              |
| `value` (TypeScript, Java, Python, Rust, C++) · `Value` (C#, Go) | `boolean` | yes      | Whether children are emitted in reverse order. |

## GroupTimeRequest {#GroupTimeRequest}

Sample a group's transform at a time.

| Name                                                             | Type      | Required | Description                      |
| ---------------------------------------------------------------- | --------- | -------- | -------------------------------- |
| `layer` (TypeScript, Java, Python, Rust, C++) · `Layer` (C#, Go) | `integer` | yes      | The group handle.                |
| `time` (TypeScript, Java, Python, Rust, C++) · `Time` (C#, Go)   | `number`  | yes      | The sample time in milliseconds. |
