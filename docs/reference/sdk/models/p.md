---
title: Models · P
outline: [2]
---

# Models · P

## ParameterType {#ParameterType}

A sprite parameter command kind (`P` in `.osb`).

One of `"FlipHorizontal"`, `"FlipVertical"`, `"Additive"`.

## ParameterValue {#ParameterValue}

A parameter command's numeric payload.

One of `object`, `object`, `object`.

## ParentRequest {#ParentRequest}

A request for the current object's parent in a tree.

| Name                                                                              | Type                                                   | Required | Description                                             |
| --------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ------------------------------------------------------- |
| `child` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child` (C#, Go)     | [Object2d](/reference/sdk/models/o#Object2d) \| `null` |          | The child object.                                       |
| `child3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Child3d` (C#, Go) | [Object3d](/reference/sdk/models/o#Object3d) \| `null` |          | The child 3D object.                                    |
| `scene` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene` (C#, Go)     | [Scene2d](/reference/sdk/models/s#Scene2d) \| `null`   |          | The root scene, when resolving a scene child parent.    |
| `scene3d` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Scene3d` (C#, Go) | [Scene3d](/reference/sdk/models/s#Scene3d) \| `null`   |          | The root 3D scene, when resolving a scene child parent. |

## ParseBytesRequest {#ParseBytesRequest}

A binary STL/GLB parsing request.

| Name                                                                                                           | Type                                                       | Required | Description               |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------- |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go)                                  | `integer`[]                                                | yes      | The file bytes.           |
| `parseOptions` (TypeScript, WebAssembly, Java, Python) · `ParseOptions` (C#, Go) · `parse_options` (Rust, C++) | [ObjParseOptions](/reference/sdk/models/o#ObjParseOptions) |          | Parsing/material options. |

## ParseObjRequest {#ParseObjRequest}

A text-based OBJ parsing request.

| Name                                                                                                           | Type                                                       | Required | Description               |
| -------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------- |
| `parseOptions` (TypeScript, WebAssembly, Java, Python) · `ParseOptions` (C#, Go) · `parse_options` (Rust, C++) | [ObjParseOptions](/reference/sdk/models/o#ObjParseOptions) |          | Parsing/material options. |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                    | `string`                                                   | yes      | The OBJ text.             |

## ParseOsbResult {#ParseOsbResult}

A summary of a parsed `.osb` storyboard.

| Name                                                                                                        | Type      | Required | Description            |
| ----------------------------------------------------------------------------------------------------------- | --------- | -------- | ---------------------- |
| `layerCount` (TypeScript, WebAssembly, Java, Python) · `LayerCount` (C#, Go) · `layer_count` (Rust, C++)    | `integer` | yes      | The number of layers.  |
| `spriteCount` (TypeScript, WebAssembly, Java, Python) · `SpriteCount` (C#, Go) · `sprite_count` (Rust, C++) | `integer` | yes      | The number of sprites. |

## ParseStoryboardRequest {#ParseStoryboardRequest}

A request parsing storyboard text into the storyboard model.

| Name                                                                                                        | Type                | Required | Description                                                                                                                        |
| ----------------------------------------------------------------------------------------------------------- | ------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `detectLoops` (TypeScript, WebAssembly, Java, Python) · `DetectLoops` (C#, Go) · `detect_loops` (Rust, C++) | `boolean` \| `null` |          | Detect consistently repeating commands and turn them into loop groups (default `true`; `false` keeps the authored command layout). |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                 | `string`            | yes      | The `.osb` or `.osu [Events]` text payload.                                                                                        |

## PathRequest {#PathRequest}

A request carrying a single file path.

| Name                                                                        | Type     | Required | Description          |
| --------------------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

## PatternFill {#PatternFill}

A pattern fill.

| Name                                                                              | Type                                                         | Required | Description                         |
| --------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ----------------------------------- |
| `color` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Color` (C#, Go)     | [RgbaColor](/reference/sdk/models/r#RgbaColor)               | yes      | The pattern colour.                 |
| `kind` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Kind` (C#, Go)       | [ShapePatternKind](/reference/sdk/models/s#ShapePatternKind) | yes      | The pattern kind.                   |
| `opacity` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Opacity` (C#, Go) | `number`                                                     | yes      | The pattern opacity in `0.0..=1.0`. |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)       | `number`                                                     | yes      | The cell size in pixels.            |

## PixelFormat {#PixelFormat}

A pixel format accepted by the ffmpeg frame/video pipeline.

One of `"yuv420p"`, `"yuv422p"`, `"yuv444p"`, `"yuv420p10le"`, `"yuv422p10le"`, `"yuv444p10le"`, `"nv12"`, `"rgb24"`, `"rgba"`, `"bgra"`, `"gray"`, `"gray16le"`, `"png"`.

## PlacedGlyphOutput {#PlacedGlyphOutput}

One laid-out glyph.

| Name                                                                                  | Type       | Required | Description            |
| ------------------------------------------------------------------------------------- | ---------- | -------- | ---------------------- |
| `character` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Character` (C#, Go) | `string`   | yes      | The source character.  |
| `position` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Position` (C#, Go)   | `number`[] | yes      | The local position.    |
| `size` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Size` (C#, Go)           | `number`[] | yes      | The draw size.         |
| `sprite` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Sprite` (C#, Go)       | `string`   | yes      | The glyph sprite path. |

## PointListResult {#PointListResult}

A list of points.

| Name                                                                            | Type                                         | Required | Description |
| ------------------------------------------------------------------------------- | -------------------------------------------- | -------- | ----------- |
| `points` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Points` (C#, Go) | [Vector2](/reference/sdk/models/v#Vector2)[] | yes      | The points. |

## ProcessingBackend {#ProcessingBackend}

Which processing backend to prefer.

One of `"auto"`, `"cpu"`, `"gpu"`.

## ProcessingSettings {#ProcessingSettings}

The resource fields common to AE baking and generator options.

| Name                                                                                                                                   | Type                                                           | Required | Description                                                                                                                                        |
| -------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `backend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Backend` (C#, Go)                                                      | [ProcessingBackend](/reference/sdk/models/p#ProcessingBackend) |          | Backend preference (`auto`, `cpu` or `gpu`).                                                                                                       |
| `cacheDirectories` (TypeScript, WebAssembly, Java, Python) · `CacheDirectories` (C#, Go) · `cache_directories` (Rust, C++)             | `string`[]                                                     |          | Cache folder paths. All are created when missing and searched on read; writes go to the first folder.                                              |
| `cpuCores` (TypeScript, WebAssembly, Java, Python) · `CpuCores` (C#, Go) · `cpu_cores` (Rust, C++)                                     | `integer`[]                                                    |          | Explicit logical core/worker slot indices to use (`[]` = all detected).                                                                            |
| `diskCache` (TypeScript, WebAssembly, Java, Python) · `DiskCache` (C#, Go) · `disk_cache` (Rust, C++)                                  | `boolean`                                                      |          | Store generated textures/frames on disk instead of only in memory.                                                                                 |
| `gpuAdapter` (TypeScript, WebAssembly, Java, Python) · `GpuAdapter` (C#, Go) · `gpu_adapter` (Rust, C++)                               | `string` \| `null`                                             |          | Preferred GPU adapter name substring.                                                                                                              |
| `gpuIndex` (TypeScript, WebAssembly, Java, Python) · `GpuIndex` (C#, Go) · `gpu_index` (Rust, C++)                                     | `integer` \| `null`                                            |          | Explicit GPU adapter index.                                                                                                                        |
| `hardwareAcceleration` (TypeScript, WebAssembly, Java, Python) · `HardwareAcceleration` (C#, Go) · `hardware_acceleration` (Rust, C++) | `boolean`                                                      |          | Enable GPU hardware acceleration where available (default true). When false, processing uses the CPU and GPU-only effects are reported as skipped. |
| `maxCpuCores` (TypeScript, WebAssembly, Java, Python) · `MaxCpuCores` (C#, Go) · `max_cpu_cores` (Rust, C++)                           | `integer` \| `null`                                            |          | Maximum CPU worker threads (clamped to the detected core count).                                                                                   |
| `maxGpuFrames` (TypeScript, WebAssembly, Java, Python) · `MaxGpuFrames` (C#, Go) · `max_gpu_frames` (Rust, C++)                        | `integer` \| `null`                                            |          | Maximum number of GPU frames allowed in flight.                                                                                                    |
| `maxGpuVramMb` (TypeScript, WebAssembly, Java, Python) · `MaxGpuVramMb` (C#, Go) · `max_gpu_vram_mb` (Rust, C++)                       | `integer` \| `null`                                            |          | Maximum GPU VRAM budget in MiB for working textures.                                                                                               |
| `maxMemoryMb` (TypeScript, WebAssembly, Java, Python) · `MaxMemoryMb` (C#, Go) · `max_memory_mb` (Rust, C++)                           | `integer` \| `null`                                            |          | Maximum CPU memory budget in MiB (advisory; used for cache/worker caps).                                                                           |

## ProjectArchive {#ProjectArchive}

An archive's bytes, or the file it was written to.

| Name                                                                          | Type               | Required | Description                                       |
| ----------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------- |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go) | `integer`[]        |          | The archive bytes (empty when written to `path`). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)   | `string` \| `null` |          | The file the archive was written to.              |

## ProjectArchiveEntries {#ProjectArchiveEntries}

The files of an archive.

| Name                                                                              | Type                                                   | Required | Description |
| --------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------- |
| `entries` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Entries` (C#, Go) | [ArchiveEntry](/reference/sdk/models/a#ArchiveEntry)[] | yes      | The files.  |

## ProjectArchiveListing {#ProjectArchiveListing}

The listing of an archive.

| Name                                                                              | Type                                                           | Required | Description                   |
| --------------------------------------------------------------------------------- | -------------------------------------------------------------- | -------- | ----------------------------- |
| `entries` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Entries` (C#, Go) | [ArchiveEntryInfo](/reference/sdk/models/a#ArchiveEntryInfo)[] | yes      | The entries' paths and sizes. |

## ProjectBytesRequest {#ProjectBytesRequest}

An archive's bytes.

| Name                                                                          | Type        | Required | Description        |
| ----------------------------------------------------------------------------- | ----------- | -------- | ------------------ |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go) | `integer`[] | yes      | The archive bytes. |

## ProjectClearDataRequest {#ProjectClearDataRequest}

`Project.clearData`: a project folder and the tables whose rows stay.

| Name                                                                                                           | Type               | Required | Description                                                                |
| -------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | -------------------------------------------------------------------------- |
| `keep` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Keep` (C#, Go)                                    | `string`[]         |          | Tables to leave untouched (ignoring ASCII case), such as a settings table. |
| `manifestFile` (TypeScript, WebAssembly, Java, Python) · `ManifestFile` (C#, Go) · `manifest_file` (Rust, C++) | `string` \| `null` |          | The manifest file name (`osbp.yaml` by default).                           |
| `root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Root` (C#, Go)                                    | `string`           | yes      | The project root.                                                          |

## ProjectClearDataResult {#ProjectClearDataResult}

What `Project.clearData` removed.

| Name                                                                            | Type       | Required | Description                          |
| ------------------------------------------------------------------------------- | ---------- | -------- | ------------------------------------ |
| `rows` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Rows` (C#, Go)     | `integer`  | yes      | The rows deleted across them.        |
| `tables` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Tables` (C#, Go) | `string`[] | yes      | The tables emptied, in schema order. |

## ProjectComposition {#ProjectComposition}

A composition listed in the manifest.

| Name                                                                        | Type      | Required | Description           |
| --------------------------------------------------------------------------- | --------- | -------- | --------------------- |
| `id` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Id` (C#, Go)     | `integer` |          | The composition id.   |
| `name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Name` (C#, Go) | `string`  |          | The composition name. |

## ProjectFolderRequest {#ProjectFolderRequest}

A project folder.

| Name                                                                                                           | Type               | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------ |
| `manifestFile` (TypeScript, WebAssembly, Java, Python) · `ManifestFile` (C#, Go) · `manifest_file` (Rust, C++) | `string` \| `null` |          | The manifest file name (`osbp.yaml` by default). |
| `root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Root` (C#, Go)                                    | `string`           | yes      | The project root.                                |

## ProjectInfo {#ProjectInfo}

An opened project folder.

| Name                                                                                                        | Type                                                       | Required | Description                                            |
| ----------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------------------------------------------------ |
| `assets` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Assets` (C#, Go)                             | `string`[]                                                 | yes      | The asset files, relative to the project root, sorted. |
| `hasDatabase` (TypeScript, WebAssembly, Java, Python) · `HasDatabase` (C#, Go) · `has_database` (Rust, C++) | `boolean`                                                  | yes      | Whether the project database exists.                   |
| `manifest` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Manifest` (C#, Go)                         | [ProjectManifest](/reference/sdk/models/p#ProjectManifest) | yes      | The manifest.                                          |

## ProjectionContext {#ProjectionContext}

The projected sprite context used by subdivision and orientation.

| Name                                                                                                        | Type                                                   | Required | Description                                                    |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | -------------------------------------------------------------- |
| `camera` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Camera` (C#, Go)                             | [Camera3dState](/reference/sdk/models/c#Camera3dState) | yes      | The sampled camera.                                            |
| `rotationXyz` (TypeScript, WebAssembly, Java, Python) · `RotationXyz` (C#, Go) · `rotation_xyz` (Rust, C++) | [Vector3](/reference/sdk/models/v#Vector3)             | yes      | The node's Euler rotation in radians.                          |
| `spriteScale` (TypeScript, WebAssembly, Java, Python) · `SpriteScale` (C#, Go) · `sprite_scale` (Rust, C++) | [Vector2](/reference/sdk/models/v#Vector2)             | yes      | The sprite's own scale.                                        |
| `w` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `W` (C#, Go)                                       | `number`                                               | yes      | The projected `w` at the sprite origin.                        |
| `worldScale` (TypeScript, WebAssembly, Java, Python) · `WorldScale` (C#, Go) · `world_scale` (Rust, C++)    | [Vector3](/reference/sdk/models/v#Vector3)             | yes      | The node's world scale.                                        |
| `wvp` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Wvp` (C#, Go)                                   | [Matrix4](/reference/sdk/models/m#Matrix4)             | yes      | The world-view-projection matrix for the sprite's local space. |

## ProjectManifest {#ProjectManifest}

A project manifest.

| Name                                                                                              | Type                                                               | Required | Description                                               |
| ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------ | -------- | --------------------------------------------------------- |
| `apps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Apps` (C#, Go)                       | map<string, `string`>                                              |          | The application versions that wrote the project.          |
| `asset_root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Asset_root` (C#, Go)           | `string`                                                           |          | The asset folder.                                         |
| `compositions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Compositions` (C#, Go)       | [ProjectComposition](/reference/sdk/models/p#ProjectComposition)[] |          | The project's compositions.                               |
| `db_file` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Db_file` (C#, Go)                 | `string`                                                           |          | The project database file.                                |
| `export_settings` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Export_settings` (C#, Go) | `object`                                                           |          | The export settings.                                      |
| `exported_at` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Exported_at` (C#, Go)         | `string` \| `null`                                                 |          | When the project was last exported (ISO 8601).            |
| `extensions` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Extensions` (C#, Go)           | `object`                                                           |          | Adapter data, keyed by adapter id.                        |
| `extra` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Extra` (C#, Go)                     | `object`                                                           |          | Top-level fields this model does not know, kept verbatim. |
| `project_name` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Project_name` (C#, Go)       | `string`                                                           |          | The project name.                                         |
| `schema_version` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Schema_version` (C#, Go)   | `integer`                                                          |          | The manifest schema version.                              |
| `slug` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Slug` (C#, Go)                       | `string`                                                           |          | The project slug (also the archive's file name).          |
| `targets` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Targets` (C#, Go)                 | [ProjectTargets](/reference/sdk/models/p#ProjectTargets)           |          | The export targets.                                       |

## ProjectManifestRequest {#ProjectManifestRequest}

A manifest.

| Name                                                                                | Type                                                       | Required | Description   |
| ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | ------------- |
| `manifest` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Manifest` (C#, Go) | [ProjectManifest](/reference/sdk/models/p#ProjectManifest) | yes      | The manifest. |

## ProjectPackFolderRequest {#ProjectPackFolderRequest}

`Project.packFolder`.

| Name                                                                                                           | Type                                                   | Required | Description                                                                                                                                                                         |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `extraEntries` (TypeScript, WebAssembly, Java, Python) · `ExtraEntries` (C#, Go) · `extra_entries` (Rust, C++) | [ArchiveEntry](/reference/sdk/models/a#ArchiveEntry)[] |          | Extra files (e.g. the After Effects project), replacing collected files with the same path.                                                                                         |
| `extraFiles` (TypeScript, WebAssembly, Java, Python) · `ExtraFiles` (C#, Go) · `extra_files` (Rust, C++)       | [ArchiveFile](/reference/sdk/models/a#ArchiveFile)[]   |          | Extra files read from disk (e.g. a large After Effects project), so their bytes are not sent with the request. They replace collected files and `extra_entries` with the same path. |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)                                  | `integer` \| `null`                                    |          | The gzip level (0-9, default 6).                                                                                                                                                    |
| `manifestFile` (TypeScript, WebAssembly, Java, Python) · `ManifestFile` (C#, Go) · `manifest_file` (Rust, C++) | `string` \| `null`                                     |          | The manifest file name (`osbp.yaml` by default).                                                                                                                                    |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                                | `string` \| `null`                                     |          | Write the archive to this file instead of returning its bytes.                                                                                                                      |
| `root` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Root` (C#, Go)                                    | `string`                                               | yes      | The project root.                                                                                                                                                                   |

## ProjectPackRequest {#ProjectPackRequest}

`Project.pack`: archive entries.

| Name                                                                              | Type                                                   | Required | Description                      |
| --------------------------------------------------------------------------------- | ------------------------------------------------------ | -------- | -------------------------------- |
| `entries` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Entries` (C#, Go) | [ArchiveEntry](/reference/sdk/models/a#ArchiveEntry)[] | yes      | The files to archive.            |
| `level` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Level` (C#, Go)     | `integer` \| `null`                                    |          | The gzip level (0-9, default 6). |

## ProjectSetExtensionRequest {#ProjectSetExtensionRequest}

`Project.setExtension`.

| Name                                                                                                  | Type                                                       | Required | Description                             |
| ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------- | --------------------------------------- |
| `adapterId` (TypeScript, WebAssembly, Java, Python) · `AdapterId` (C#, Go) · `adapter_id` (Rust, C++) | `string`                                                   | yes      | The adapter id.                         |
| `manifest` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Manifest` (C#, Go)                   | [ProjectManifest](/reference/sdk/models/p#ProjectManifest) | yes      | The manifest.                           |
| `value` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Value` (C#, Go)                         | `object`                                                   | yes      | The adapter's data (`null` removes it). |

## ProjectTargets {#ProjectTargets}

Where the project exports to.

| Name                                                                      | Type               | Required | Description      |
| ------------------------------------------------------------------------- | ------------------ | -------- | ---------------- |
| `osb` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Osb` (C#, Go) | `string` \| `null` |          | The `.osb` file. |
| `osu` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Osu` (C#, Go) | `string` \| `null` |          | The `.osu` file. |

## ProjectUnpackFolderRequest {#ProjectUnpackFolderRequest}

`Project.unpackFolder`.

| Name                                                                                                           | Type               | Required | Description                                      |
| -------------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------ |
| `bytes` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Bytes` (C#, Go)                                  | `integer`[]        |          | The archive bytes (used when `path` is absent).  |
| `manifestFile` (TypeScript, WebAssembly, Java, Python) · `ManifestFile` (C#, Go) · `manifest_file` (Rust, C++) | `string` \| `null` |          | The manifest file name (`osbp.yaml` by default). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                    | `string` \| `null` |          | The archive file.                                |
| `target` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Target` (C#, Go)                                | `string`           | yes      | The folder to extract into.                      |
