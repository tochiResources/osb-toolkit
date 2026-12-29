---
title: Media
outline: [2]
---

# Media

A library class: its methods are called on the class itself.

| Method                                            | Summary                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [encodeVideo](#encodeVideo)                       | Encode an image sequence into a video file and return its media metadata.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| [exportStoryboardFrames](#exportStoryboardFrames) | Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| [exportStoryboardGIF](#exportStoryboardGIF)       | Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| [exportStoryboardVideo](#exportStoryboardVideo)   | Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`. |
| [extractAudio](#extractAudio)                     | Extract the audio track from a media file to the requested output path.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| [extractFrames](#extractFrames)                   | Extract image frames from a video file and return the frame count.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| [findTools](#findTools)                           | Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| [gpuAdapters](#gpuAdapters)                       | List the GPU adapters visible to the toolkit's compute compositor (including software adapters), for the `gpuIndex` and `gpuAdapter` processing options of media and generator operations. Auto mode only selects hardware adapters; a software adapter is used only when explicitly selected by index or name. Returns an empty list where GPU compute is unavailable.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| [info](#info)                                     | Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| [resetTools](#resetTools)                         | Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| [setTools](#setTools)                             | Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| [tools](#tools)                                   | Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

## encodeVideo {#encodeVideo}

Encode an image sequence into a video file and return its media metadata.

::: code-group

```ts [TypeScript]
const result = Media.encodeVideo(inputPattern, output, fps);
const result = Media.encodeVideo(inputPattern, output, fps, codec);
const result = Media.encodeVideo(inputPattern, output, fps, codec, crf);
const result = Media.encodeVideo(inputPattern, output, fps, codec, crf, options);
```

```ts [WebAssembly]
const result = Media.encodeVideo(options);
```

```csharp [C#]
var result = Media.EncodeVideo(inputPattern, output, fps);
var result = Media.EncodeVideo(inputPattern, output, fps, codec);
var result = Media.EncodeVideo(inputPattern, output, fps, codec, crf);
var result = Media.EncodeVideo(inputPattern, output, fps, codec, crf, options);
```

```java [Java]
var result = Media.encodeVideo(inputPattern, output, fps);
var result = Media.encodeVideo(inputPattern, output, fps, codec);
var result = Media.encodeVideo(inputPattern, output, fps, codec, crf);
var result = Media.encodeVideo(inputPattern, output, fps, codec, crf, options);
```

```python [Python]
result = Media.encode_video(inputPattern, output, fps)
result = Media.encode_video(inputPattern, output, fps, codec)
result = Media.encode_video(inputPattern, output, fps, codec, crf)
result = Media.encode_video(inputPattern, output, fps, codec, crf, options)
```

```go [Go]
result, _, err := client.Media.EncodeVideo(ctx, options.EncodeVideoOptions{Fps: fps, InputPattern: inputPattern, Output: output})
```

```rust [Rust]
let result = Media::encode_video(EncodeVideoOptions::new(fps, input_pattern, output))?;
```

```cpp [C++]
auto result = Media::encode_video(input_pattern, output, fps);
auto result = Media::encode_video(input_pattern, output, fps, codec);
auto result = Media::encode_video(input_pattern, output, fps, codec, crf);
auto result = Media::encode_video(input_pattern, output, fps, codec, crf, options);
```

:::

**Parameters** (the fields of `EncodeVideoOptions`)

| Name                                                                                                           | Type                                                         | Required | Description                                                                                             |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------- |
| `codec` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Codec` (C#, Go)                                  | [VideoCodec](/reference/sdk/models/v#VideoCodec) \| `null`   |          | The video codec (default `libx264`).                                                                    |
| `crf` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Crf` (C#, Go)                                      | `integer` \| `null`                                          |          | The constant-rate-factor quality (`0`-`51`; lower is better).                                           |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)       | `string` \| `null`                                           |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).                         |
| `ffprobePath` (TypeScript, WebAssembly, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++)    | `string` \| `null`                                           |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`). |
| `fps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fps` (C#, Go)                                      | `number`                                                     | yes      | The frame rate.                                                                                         |
| `inputPattern` (TypeScript, WebAssembly, Java, Python) · `InputPattern` (C#, Go) · `input_pattern` (Rust, C++) | `string`                                                     | yes      | The input filename pattern (e.g. `frames/frame_%04d.png`).                                              |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                                | `string`                                                     | yes      | The output video path.                                                                                  |
| `pixelFormat` (TypeScript, WebAssembly, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++)    | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `yuv420p`).                                                            |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The encoded video's metadata

## exportStoryboardFrames {#exportStoryboardFrames}

Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

::: code-group

```ts [TypeScript]
const result = Media.exportStoryboardFrames(text, resourceDir, output, width, height);
const result = Media.exportStoryboardFrames(text, resourceDir, output, width, height, options);
```

```ts [WebAssembly]
const result = Media.exportStoryboardFrames(options);
```

```csharp [C#]
var result = Media.ExportStoryboardFrames(text, resourceDir, output, width, height);
var result = Media.ExportStoryboardFrames(text, resourceDir, output, width, height, options);
```

```java [Java]
var result = Media.exportStoryboardFrames(text, resourceDir, output, width, height);
var result = Media.exportStoryboardFrames(text, resourceDir, output, width, height, options);
```

```python [Python]
result = Media.export_storyboard_frames(text, resourceDir, output, width, height)
result = Media.export_storyboard_frames(text, resourceDir, output, width, height, options)
```

```go [Go]
result, _, err := client.Media.ExportStoryboardFrames(ctx, options.StoryboardVideoOptions{Height: height, Output: output, ResourceDir: resourceDir, Text: text, Width: width})
```

```rust [Rust]
let result = Media::export_storyboard_frames(StoryboardVideoOptions::new(height, output, resource_dir, text, width))?;
```

```cpp [C++]
auto result = Media::export_storyboard_frames(text, resource_dir, output, width, height);
auto result = Media::export_storyboard_frames(text, resource_dir, output, width, height, options);
```

:::

**Parameters** (the fields of `StoryboardVideoOptions`)

| Name                                                                                                                                   | Type                                                                   | Required | Description                                                                                                                                                                                                                                                                 |
| -------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `audioBitrate` (TypeScript, WebAssembly, Java, Python) · `AudioBitrate` (C#, Go) · `audio_bitrate` (Rust, C++)                         | `integer` \| `null`                                                    |          | The audio bitrate in kbit/s (unset: the encoder's default).                                                                                                                                                                                                                 |
| `audioCodec` (TypeScript, WebAssembly, Java, Python) · `AudioCodec` (C#, Go) · `audio_codec` (Rust, C++)                               | [AudioCodec](/reference/sdk/models/a#AudioCodec) \| `null`             |          | The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.                                                                                                                                                                                                          |
| `audioPath` (TypeScript, WebAssembly, Java, Python) · `AudioPath` (C#, Go) · `audio_path` (Rust, C++)                                  | `string` \| `null`                                                     |          | An optional audio track to mux.                                                                                                                                                                                                                                             |
| `backend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Backend` (C#, Go)                                                      | [ProcessingBackend](/reference/sdk/models/p#ProcessingBackend)         |          | Processing backend preference for frame rendering (`auto`/`cpu`/`gpu`).                                                                                                                                                                                                     |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                                                      | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                   |          | An optional beatmap model: its audio timeline, metadata, background, hit objects and replay timing are used for the export.                                                                                                                                                 |
| `codec` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Codec` (C#, Go)                                                          | [VideoCodec](/reference/sdk/models/v#VideoCodec) \| `null`             |          | The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`. The container follows the output's extension (`.mp4`, `.mov`, `.webm`, `.mkv`, ...).                                                                                                              |
| `cpuCores` (TypeScript, WebAssembly, Java, Python) · `CpuCores` (C#, Go) · `cpu_cores` (Rust, C++)                                     | `integer`[]                                                            |          | Explicit logical CPU core indices to use.                                                                                                                                                                                                                                   |
| `crf` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Crf` (C#, Go)                                                              | `integer` \| `null`                                                    |          | The constant-rate-factor quality (`0`-`51`; lower is better). In the browser it is the encoder's quantizer.                                                                                                                                                                 |
| `embedMetadata` (TypeScript, WebAssembly, Java, Python) · `EmbedMetadata` (C#, Go) · `embed_metadata` (Rust, C++)                      | `boolean` \| `null`                                                    |          | Embed the beatmap metadata as video metadata (default when a beatmap is given).                                                                                                                                                                                             |
| `embedThumbnail` (TypeScript, WebAssembly, Java, Python) · `EmbedThumbnail` (C#, Go) · `embed_thumbnail` (Rust, C++)                   | `boolean` \| `null`                                                    |          | Embed a thumbnail in the video (default when a beatmap or thumbnail is available).                                                                                                                                                                                          |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                              | `number` \| `null`                                                     |          | The end time in seconds (default: the last command's end time, even past the soundtrack).                                                                                                                                                                                   |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)                               | `string` \| `null`                                                     |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).                                                                                                                                                                                             |
| `ffprobePath` (TypeScript, WebAssembly, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++)                            | `string` \| `null`                                                     |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`).                                                                                                                                                                     |
| `format` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Format` (C#, Go)                                                        | [FrameImageFormat](/reference/sdk/models/f#FrameImageFormat) \| `null` |          | The image format for `Media.exportStoryboardFrames` (default PNG).                                                                                                                                                                                                          |
| `fps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fps` (C#, Go)                                                              | `number` \| `null`                                                     |          | The frame rate (default `60`).                                                                                                                                                                                                                                              |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                                                    | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null`   |          | Gameplay rendering options and per-element visibility toggles.                                                                                                                                                                                                              |
| `gameplayOpacity` (TypeScript, WebAssembly, Java, Python) · `GameplayOpacity` (C#, Go) · `gameplay_opacity` (Rust, C++)                | `number` \| `null`                                                     |          | Opacity of the whole gameplay composite (all hit objects, follow points, overlays and the replay cursor grouped together), from `0` (transparent) to `1` (opaque; default). The composite is flattened before fading, so hit-object pieces never show through each other.   |
| `gpuAdapter` (TypeScript, WebAssembly, Java, Python) · `GpuAdapter` (C#, Go) · `gpu_adapter` (Rust, C++)                               | `string` \| `null`                                                     |          | Preferred GPU adapter name substring.                                                                                                                                                                                                                                       |
| `gpuIndex` (TypeScript, WebAssembly, Java, Python) · `GpuIndex` (C#, Go) · `gpu_index` (Rust, C++)                                     | `integer` \| `null`                                                    |          | Explicit GPU adapter index.                                                                                                                                                                                                                                                 |
| `hardwareAcceleration` (TypeScript, WebAssembly, Java, Python) · `HardwareAcceleration` (C#, Go) · `hardware_acceleration` (Rust, C++) | `boolean`                                                              |          | Use GPU hardware acceleration for frame rendering when available (default `true`).                                                                                                                                                                                          |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                                        | `integer`                                                              | yes      | The output height in pixels.                                                                                                                                                                                                                                                |
| `hitobjects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hitobjects` (C#, Go)                                                | `boolean` \| `null`                                                    |          | Draw the beatmap's osu! hit objects (default when a beatmap is given).                                                                                                                                                                                                      |
| `hitsounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hitsounds` (C#, Go)                                                  | `boolean` \| `null`                                                    |          | Enable gameplay hitsounds mixed into the soundtrack (default: enabled when a beatmap is supplied). Samples come from `mapsetPath` when given, otherwise from the skin.                                                                                                      |
| `jpegQuality` (TypeScript, WebAssembly, Java, Python) · `JpegQuality` (C#, Go) · `jpeg_quality` (Rust, C++)                            | `integer` \| `null`                                                    |          | The JPEG quality for exported frames (`1`-`100`, default `90`).                                                                                                                                                                                                             |
| `mapsetPath` (TypeScript, WebAssembly, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)                               | `string` \| `null`                                                     |          | The mapset folder (or `.osz` archive / `.osu` file) used to load beatmap hitsound samples and default audio/background assets.                                                                                                                                              |
| `maxCpuCores` (TypeScript, WebAssembly, Java, Python) · `MaxCpuCores` (C#, Go) · `max_cpu_cores` (Rust, C++)                           | `integer` \| `null`                                                    |          | Maximum CPU worker threads used while rendering frames.                                                                                                                                                                                                                     |
| `maxGpuFrames` (TypeScript, WebAssembly, Java, Python) · `MaxGpuFrames` (C#, Go) · `max_gpu_frames` (Rust, C++)                        | `integer` \| `null`                                                    |          | Maximum number of GPU frames in flight.                                                                                                                                                                                                                                     |
| `maxGpuVramMb` (TypeScript, WebAssembly, Java, Python) · `MaxGpuVramMb` (C#, Go) · `max_gpu_vram_mb` (Rust, C++)                       | `integer` \| `null`                                                    |          | Maximum GPU VRAM budget in MiB.                                                                                                                                                                                                                                             |
| `maxMemoryMb` (TypeScript, WebAssembly, Java, Python) · `MaxMemoryMb` (C#, Go) · `max_memory_mb` (Rust, C++)                           | `integer` \| `null`                                                    |          | Maximum CPU memory budget in MiB.                                                                                                                                                                                                                                           |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                                                            | `string`[] \| `null`                                                   |          | Enabled osu!standard mods by acronym or name (for example `["HD", "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides gameplay for storyboard showcases) when neither `replayPath` nor `replayMode` is given; an empty list enables NoMod (visible gameplay). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                                                        | `string`                                                               | yes      | The output path: the video/GIF file, or the output directory for exported frames.                                                                                                                                                                                           |
| `outputDir` (TypeScript, WebAssembly, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++)                                  | `string` \| `null`                                                     |          | The output directory for `Media.exportStoryboardFrames` (overrides `output` when set).                                                                                                                                                                                      |
| `pixelFormat` (TypeScript, WebAssembly, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++)                            | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null`           |          | The output pixel format (default `yuv420p`).                                                                                                                                                                                                                                |
| `preset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Preset` (C#, Go)                                                        | [VideoPreset](/reference/sdk/models/v#VideoPreset) \| `null`           |          | The encoder speed/size trade-off (ffmpeg `-preset`; native only).                                                                                                                                                                                                           |
| `replayMode` (TypeScript, WebAssembly, Java, Python) · `ReplayMode` (C#, Go) · `replay_mode` (Rust, C++)                               | [ReplayMode](/reference/sdk/models/r#ReplayMode) \| `null`             |          | How to produce cursor input when no `replayPath` is given (default: generated by the active automation mod; an explicit `replayPath` wins).                                                                                                                                 |
| `replayPath` (TypeScript, WebAssembly, Java, Python) · `ReplayPath` (C#, Go) · `replay_path` (Rust, C++)                               | `string` \| `null`                                                     |          | An `.osr` replay file whose cursor is rendered over the gameplay.                                                                                                                                                                                                           |
| `resolutionX` (TypeScript, WebAssembly, Java, Python) · `ResolutionX` (C#, Go) · `resolution_x` (Rust, C++)                            | `number` \| `null`                                                     |          | The storyboard playfield width in pixels (default `854`, the widescreen field centered on `x = 320` with bounds `-107..747`).                                                                                                                                               |
| `resolutionY` (TypeScript, WebAssembly, Java, Python) · `ResolutionY` (C#, Go) · `resolution_y` (Rust, C++)                            | `number` \| `null`                                                     |          | The storyboard playfield height in pixels (default `480`).                                                                                                                                                                                                                  |
| `resourceDir` (TypeScript, WebAssembly, Java, Python) · `ResourceDir` (C#, Go) · `resource_dir` (Rust, C++)                            | `string`                                                               | yes      | The directory textures are resolved against.                                                                                                                                                                                                                                |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go)                                                    | [ExportSegment](/reference/sdk/models/e#ExportSegment)[] \| `null`     |          | Export several time ranges at once: one video/GIF file or frame directory per segment. Each segment's missing `start`/`end` falls back to the request's.                                                                                                                    |
| `skinHitsounds` (TypeScript, WebAssembly, Java, Python) · `SkinHitsounds` (C#, Go) · `skin_hitsounds` (Rust, C++)                      | `boolean` \| `null`                                                    |          | Use the skin's hitsound samples instead of samples from `mapsetPath` (default `false`).                                                                                                                                                                                     |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++)                                     | `string` \| `null`                                                     |          | A skin folder path or `.osk` archive used to draw hit objects and resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).                                                                                                                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                          | `number` \| `null`                                                     |          | The start time in seconds in the beatmap/audio timeline (default: the beatmap's `PreviewTime` when set, otherwise `0` for a beatmap/audio timeline or the storyboard's first command without one; negative storyboard pre-roll is preserved by shifting).                   |
| `storyboardDim` (TypeScript, WebAssembly, Java, Python) · `StoryboardDim` (C#, Go) · `storyboard_dim` (Rust, C++)                      | `number` \| `null`                                                     |          | How much to darken the storyboard under the gameplay (`0` = none, `1` = fully black); values above `1` are treated as percentages.                                                                                                                                          |
| `storyboardOpacity` (TypeScript, WebAssembly, Java, Python) · `StoryboardOpacity` (C#, Go) · `storyboard_opacity` (Rust, C++)          | `number` \| `null`                                                     |          | Opacity of the storyboard composite (all storyboard sprites grouped together, above and below the gameplay layer), from `0` (transparent) to `1` (opaque; default). The composite is flattened before fading.                                                               |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                                            | `string`                                                               | yes      | The `.osb` storyboard text.                                                                                                                                                                                                                                                 |
| `thumbnailPath` (TypeScript, WebAssembly, Java, Python) · `ThumbnailPath` (C#, Go) · `thumbnail_path` (Rust, C++)                      | `string` \| `null`                                                     |          | An explicit thumbnail image path (default: the beatmap background, or a frame at `PreviewTime + 5s` when available).                                                                                                                                                        |
| `thumbnailTime` (TypeScript, WebAssembly, Java, Python) · `ThumbnailTime` (C#, Go) · `thumbnail_time` (Rust, C++)                      | `number` \| `null`                                                     |          | The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).                                                                                                                                                                                                         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                            | `number` \| `null`                                                     |          | `Media.exportStoryboardFrames` only: export just the frame at this time in seconds (same timeline as `start`).                                                                                                                                                              |
| `times` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Times` (C#, Go)                                                          | `number`[] \| `null`                                                   |          | `Media.exportStoryboardFrames` only: export just the frames at these times in seconds (same timeline as `start`), one file each.                                                                                                                                            |
| `videoBitrate` (TypeScript, WebAssembly, Java, Python) · `VideoBitrate` (C#, Go) · `video_bitrate` (Rust, C++)                         | `integer` \| `null`                                                    |          | The video bitrate in kbit/s (unset: quality-based, from `crf`).                                                                                                                                                                                                             |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                          | `integer`                                                              | yes      | The output width in pixels.                                                                                                                                                                                                                                                 |

**Returns** [FrameResult](/reference/sdk/models/f#FrameResult): The exported frame count, directory and filename pattern

## exportStoryboardGIF {#exportStoryboardGIF}

Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.

::: code-group

```ts [TypeScript]
const result = Media.exportStoryboardGIF(text, resourceDir, output, width, height);
const result = Media.exportStoryboardGIF(text, resourceDir, output, width, height, options);
```

```ts [WebAssembly]
const result = Media.exportStoryboardGIF(options);
```

```csharp [C#]
var result = Media.ExportStoryboardGIF(text, resourceDir, output, width, height);
var result = Media.ExportStoryboardGIF(text, resourceDir, output, width, height, options);
```

```java [Java]
var result = Media.exportStoryboardGIF(text, resourceDir, output, width, height);
var result = Media.exportStoryboardGIF(text, resourceDir, output, width, height, options);
```

```python [Python]
result = Media.export_storyboard_gif(text, resourceDir, output, width, height)
result = Media.export_storyboard_gif(text, resourceDir, output, width, height, options)
```

```go [Go]
result, _, err := client.Media.ExportStoryboardGIF(ctx, options.StoryboardVideoOptions{Height: height, Output: output, ResourceDir: resourceDir, Text: text, Width: width})
```

```rust [Rust]
let result = Media::export_storyboard_gif(StoryboardVideoOptions::new(height, output, resource_dir, text, width))?;
```

```cpp [C++]
auto result = Media::export_storyboard_gif(text, resource_dir, output, width, height);
auto result = Media::export_storyboard_gif(text, resource_dir, output, width, height, options);
```

:::

**Parameters** (the fields of `StoryboardVideoOptions`)

| Name                                                                                                                                   | Type                                                                   | Required | Description                                                                                                                                                                                                                                                                 |
| -------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `audioBitrate` (TypeScript, WebAssembly, Java, Python) · `AudioBitrate` (C#, Go) · `audio_bitrate` (Rust, C++)                         | `integer` \| `null`                                                    |          | The audio bitrate in kbit/s (unset: the encoder's default).                                                                                                                                                                                                                 |
| `audioCodec` (TypeScript, WebAssembly, Java, Python) · `AudioCodec` (C#, Go) · `audio_codec` (Rust, C++)                               | [AudioCodec](/reference/sdk/models/a#AudioCodec) \| `null`             |          | The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.                                                                                                                                                                                                          |
| `audioPath` (TypeScript, WebAssembly, Java, Python) · `AudioPath` (C#, Go) · `audio_path` (Rust, C++)                                  | `string` \| `null`                                                     |          | An optional audio track to mux.                                                                                                                                                                                                                                             |
| `backend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Backend` (C#, Go)                                                      | [ProcessingBackend](/reference/sdk/models/p#ProcessingBackend)         |          | Processing backend preference for frame rendering (`auto`/`cpu`/`gpu`).                                                                                                                                                                                                     |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                                                      | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                   |          | An optional beatmap model: its audio timeline, metadata, background, hit objects and replay timing are used for the export.                                                                                                                                                 |
| `codec` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Codec` (C#, Go)                                                          | [VideoCodec](/reference/sdk/models/v#VideoCodec) \| `null`             |          | The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`. The container follows the output's extension (`.mp4`, `.mov`, `.webm`, `.mkv`, ...).                                                                                                              |
| `cpuCores` (TypeScript, WebAssembly, Java, Python) · `CpuCores` (C#, Go) · `cpu_cores` (Rust, C++)                                     | `integer`[]                                                            |          | Explicit logical CPU core indices to use.                                                                                                                                                                                                                                   |
| `crf` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Crf` (C#, Go)                                                              | `integer` \| `null`                                                    |          | The constant-rate-factor quality (`0`-`51`; lower is better). In the browser it is the encoder's quantizer.                                                                                                                                                                 |
| `embedMetadata` (TypeScript, WebAssembly, Java, Python) · `EmbedMetadata` (C#, Go) · `embed_metadata` (Rust, C++)                      | `boolean` \| `null`                                                    |          | Embed the beatmap metadata as video metadata (default when a beatmap is given).                                                                                                                                                                                             |
| `embedThumbnail` (TypeScript, WebAssembly, Java, Python) · `EmbedThumbnail` (C#, Go) · `embed_thumbnail` (Rust, C++)                   | `boolean` \| `null`                                                    |          | Embed a thumbnail in the video (default when a beatmap or thumbnail is available).                                                                                                                                                                                          |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                              | `number` \| `null`                                                     |          | The end time in seconds (default: the last command's end time, even past the soundtrack).                                                                                                                                                                                   |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)                               | `string` \| `null`                                                     |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).                                                                                                                                                                                             |
| `ffprobePath` (TypeScript, WebAssembly, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++)                            | `string` \| `null`                                                     |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`).                                                                                                                                                                     |
| `format` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Format` (C#, Go)                                                        | [FrameImageFormat](/reference/sdk/models/f#FrameImageFormat) \| `null` |          | The image format for `Media.exportStoryboardFrames` (default PNG).                                                                                                                                                                                                          |
| `fps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fps` (C#, Go)                                                              | `number` \| `null`                                                     |          | The frame rate (default `60`).                                                                                                                                                                                                                                              |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                                                    | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null`   |          | Gameplay rendering options and per-element visibility toggles.                                                                                                                                                                                                              |
| `gameplayOpacity` (TypeScript, WebAssembly, Java, Python) · `GameplayOpacity` (C#, Go) · `gameplay_opacity` (Rust, C++)                | `number` \| `null`                                                     |          | Opacity of the whole gameplay composite (all hit objects, follow points, overlays and the replay cursor grouped together), from `0` (transparent) to `1` (opaque; default). The composite is flattened before fading, so hit-object pieces never show through each other.   |
| `gpuAdapter` (TypeScript, WebAssembly, Java, Python) · `GpuAdapter` (C#, Go) · `gpu_adapter` (Rust, C++)                               | `string` \| `null`                                                     |          | Preferred GPU adapter name substring.                                                                                                                                                                                                                                       |
| `gpuIndex` (TypeScript, WebAssembly, Java, Python) · `GpuIndex` (C#, Go) · `gpu_index` (Rust, C++)                                     | `integer` \| `null`                                                    |          | Explicit GPU adapter index.                                                                                                                                                                                                                                                 |
| `hardwareAcceleration` (TypeScript, WebAssembly, Java, Python) · `HardwareAcceleration` (C#, Go) · `hardware_acceleration` (Rust, C++) | `boolean`                                                              |          | Use GPU hardware acceleration for frame rendering when available (default `true`).                                                                                                                                                                                          |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                                        | `integer`                                                              | yes      | The output height in pixels.                                                                                                                                                                                                                                                |
| `hitobjects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hitobjects` (C#, Go)                                                | `boolean` \| `null`                                                    |          | Draw the beatmap's osu! hit objects (default when a beatmap is given).                                                                                                                                                                                                      |
| `hitsounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hitsounds` (C#, Go)                                                  | `boolean` \| `null`                                                    |          | Enable gameplay hitsounds mixed into the soundtrack (default: enabled when a beatmap is supplied). Samples come from `mapsetPath` when given, otherwise from the skin.                                                                                                      |
| `jpegQuality` (TypeScript, WebAssembly, Java, Python) · `JpegQuality` (C#, Go) · `jpeg_quality` (Rust, C++)                            | `integer` \| `null`                                                    |          | The JPEG quality for exported frames (`1`-`100`, default `90`).                                                                                                                                                                                                             |
| `mapsetPath` (TypeScript, WebAssembly, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)                               | `string` \| `null`                                                     |          | The mapset folder (or `.osz` archive / `.osu` file) used to load beatmap hitsound samples and default audio/background assets.                                                                                                                                              |
| `maxCpuCores` (TypeScript, WebAssembly, Java, Python) · `MaxCpuCores` (C#, Go) · `max_cpu_cores` (Rust, C++)                           | `integer` \| `null`                                                    |          | Maximum CPU worker threads used while rendering frames.                                                                                                                                                                                                                     |
| `maxGpuFrames` (TypeScript, WebAssembly, Java, Python) · `MaxGpuFrames` (C#, Go) · `max_gpu_frames` (Rust, C++)                        | `integer` \| `null`                                                    |          | Maximum number of GPU frames in flight.                                                                                                                                                                                                                                     |
| `maxGpuVramMb` (TypeScript, WebAssembly, Java, Python) · `MaxGpuVramMb` (C#, Go) · `max_gpu_vram_mb` (Rust, C++)                       | `integer` \| `null`                                                    |          | Maximum GPU VRAM budget in MiB.                                                                                                                                                                                                                                             |
| `maxMemoryMb` (TypeScript, WebAssembly, Java, Python) · `MaxMemoryMb` (C#, Go) · `max_memory_mb` (Rust, C++)                           | `integer` \| `null`                                                    |          | Maximum CPU memory budget in MiB.                                                                                                                                                                                                                                           |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                                                            | `string`[] \| `null`                                                   |          | Enabled osu!standard mods by acronym or name (for example `["HD", "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides gameplay for storyboard showcases) when neither `replayPath` nor `replayMode` is given; an empty list enables NoMod (visible gameplay). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                                                        | `string`                                                               | yes      | The output path: the video/GIF file, or the output directory for exported frames.                                                                                                                                                                                           |
| `outputDir` (TypeScript, WebAssembly, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++)                                  | `string` \| `null`                                                     |          | The output directory for `Media.exportStoryboardFrames` (overrides `output` when set).                                                                                                                                                                                      |
| `pixelFormat` (TypeScript, WebAssembly, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++)                            | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null`           |          | The output pixel format (default `yuv420p`).                                                                                                                                                                                                                                |
| `preset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Preset` (C#, Go)                                                        | [VideoPreset](/reference/sdk/models/v#VideoPreset) \| `null`           |          | The encoder speed/size trade-off (ffmpeg `-preset`; native only).                                                                                                                                                                                                           |
| `replayMode` (TypeScript, WebAssembly, Java, Python) · `ReplayMode` (C#, Go) · `replay_mode` (Rust, C++)                               | [ReplayMode](/reference/sdk/models/r#ReplayMode) \| `null`             |          | How to produce cursor input when no `replayPath` is given (default: generated by the active automation mod; an explicit `replayPath` wins).                                                                                                                                 |
| `replayPath` (TypeScript, WebAssembly, Java, Python) · `ReplayPath` (C#, Go) · `replay_path` (Rust, C++)                               | `string` \| `null`                                                     |          | An `.osr` replay file whose cursor is rendered over the gameplay.                                                                                                                                                                                                           |
| `resolutionX` (TypeScript, WebAssembly, Java, Python) · `ResolutionX` (C#, Go) · `resolution_x` (Rust, C++)                            | `number` \| `null`                                                     |          | The storyboard playfield width in pixels (default `854`, the widescreen field centered on `x = 320` with bounds `-107..747`).                                                                                                                                               |
| `resolutionY` (TypeScript, WebAssembly, Java, Python) · `ResolutionY` (C#, Go) · `resolution_y` (Rust, C++)                            | `number` \| `null`                                                     |          | The storyboard playfield height in pixels (default `480`).                                                                                                                                                                                                                  |
| `resourceDir` (TypeScript, WebAssembly, Java, Python) · `ResourceDir` (C#, Go) · `resource_dir` (Rust, C++)                            | `string`                                                               | yes      | The directory textures are resolved against.                                                                                                                                                                                                                                |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go)                                                    | [ExportSegment](/reference/sdk/models/e#ExportSegment)[] \| `null`     |          | Export several time ranges at once: one video/GIF file or frame directory per segment. Each segment's missing `start`/`end` falls back to the request's.                                                                                                                    |
| `skinHitsounds` (TypeScript, WebAssembly, Java, Python) · `SkinHitsounds` (C#, Go) · `skin_hitsounds` (Rust, C++)                      | `boolean` \| `null`                                                    |          | Use the skin's hitsound samples instead of samples from `mapsetPath` (default `false`).                                                                                                                                                                                     |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++)                                     | `string` \| `null`                                                     |          | A skin folder path or `.osk` archive used to draw hit objects and resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).                                                                                                                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                          | `number` \| `null`                                                     |          | The start time in seconds in the beatmap/audio timeline (default: the beatmap's `PreviewTime` when set, otherwise `0` for a beatmap/audio timeline or the storyboard's first command without one; negative storyboard pre-roll is preserved by shifting).                   |
| `storyboardDim` (TypeScript, WebAssembly, Java, Python) · `StoryboardDim` (C#, Go) · `storyboard_dim` (Rust, C++)                      | `number` \| `null`                                                     |          | How much to darken the storyboard under the gameplay (`0` = none, `1` = fully black); values above `1` are treated as percentages.                                                                                                                                          |
| `storyboardOpacity` (TypeScript, WebAssembly, Java, Python) · `StoryboardOpacity` (C#, Go) · `storyboard_opacity` (Rust, C++)          | `number` \| `null`                                                     |          | Opacity of the storyboard composite (all storyboard sprites grouped together, above and below the gameplay layer), from `0` (transparent) to `1` (opaque; default). The composite is flattened before fading.                                                               |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                                            | `string`                                                               | yes      | The `.osb` storyboard text.                                                                                                                                                                                                                                                 |
| `thumbnailPath` (TypeScript, WebAssembly, Java, Python) · `ThumbnailPath` (C#, Go) · `thumbnail_path` (Rust, C++)                      | `string` \| `null`                                                     |          | An explicit thumbnail image path (default: the beatmap background, or a frame at `PreviewTime + 5s` when available).                                                                                                                                                        |
| `thumbnailTime` (TypeScript, WebAssembly, Java, Python) · `ThumbnailTime` (C#, Go) · `thumbnail_time` (Rust, C++)                      | `number` \| `null`                                                     |          | The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).                                                                                                                                                                                                         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                            | `number` \| `null`                                                     |          | `Media.exportStoryboardFrames` only: export just the frame at this time in seconds (same timeline as `start`).                                                                                                                                                              |
| `times` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Times` (C#, Go)                                                          | `number`[] \| `null`                                                   |          | `Media.exportStoryboardFrames` only: export just the frames at these times in seconds (same timeline as `start`), one file each.                                                                                                                                            |
| `videoBitrate` (TypeScript, WebAssembly, Java, Python) · `VideoBitrate` (C#, Go) · `video_bitrate` (Rust, C++)                         | `integer` \| `null`                                                    |          | The video bitrate in kbit/s (unset: quality-based, from `crf`).                                                                                                                                                                                                             |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                          | `integer`                                                              | yes      | The output width in pixels.                                                                                                                                                                                                                                                 |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The exported GIF's metadata

## exportStoryboardVideo {#exportStoryboardVideo}

Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.

::: code-group

```ts [TypeScript]
const result = await Media.exportStoryboardVideo(text, resourceDir, output, width, height);
const result = await Media.exportStoryboardVideo(text, resourceDir, output, width, height, options);
```

```ts [WebAssembly]
const result = Media.exportStoryboardVideo(options);
```

```csharp [C#]
var result = Media.ExportStoryboardVideo(text, resourceDir, output, width, height);
var result = Media.ExportStoryboardVideo(text, resourceDir, output, width, height, options);
```

```java [Java]
var result = Media.exportStoryboardVideo(text, resourceDir, output, width, height);
var result = Media.exportStoryboardVideo(text, resourceDir, output, width, height, options);
```

```python [Python]
result = Media.export_storyboard_video(text, resourceDir, output, width, height)
result = Media.export_storyboard_video(text, resourceDir, output, width, height, options)
```

```go [Go]
result, _, err := client.Media.ExportStoryboardVideo(ctx, options.StoryboardVideoOptions{Height: height, Output: output, ResourceDir: resourceDir, Text: text, Width: width})
```

```rust [Rust]
let result = Media::export_storyboard_video(StoryboardVideoOptions::new(height, output, resource_dir, text, width))?;
```

```cpp [C++]
auto result = Media::export_storyboard_video(text, resource_dir, output, width, height);
auto result = Media::export_storyboard_video(text, resource_dir, output, width, height, options);
```

:::

**Parameters** (the fields of `StoryboardVideoOptions`)

| Name                                                                                                                                   | Type                                                                   | Required | Description                                                                                                                                                                                                                                                                 |
| -------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `audioBitrate` (TypeScript, WebAssembly, Java, Python) · `AudioBitrate` (C#, Go) · `audio_bitrate` (Rust, C++)                         | `integer` \| `null`                                                    |          | The audio bitrate in kbit/s (unset: the encoder's default).                                                                                                                                                                                                                 |
| `audioCodec` (TypeScript, WebAssembly, Java, Python) · `AudioCodec` (C#, Go) · `audio_codec` (Rust, C++)                               | [AudioCodec](/reference/sdk/models/a#AudioCodec) \| `null`             |          | The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.                                                                                                                                                                                                          |
| `audioPath` (TypeScript, WebAssembly, Java, Python) · `AudioPath` (C#, Go) · `audio_path` (Rust, C++)                                  | `string` \| `null`                                                     |          | An optional audio track to mux.                                                                                                                                                                                                                                             |
| `backend` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Backend` (C#, Go)                                                      | [ProcessingBackend](/reference/sdk/models/p#ProcessingBackend)         |          | Processing backend preference for frame rendering (`auto`/`cpu`/`gpu`).                                                                                                                                                                                                     |
| `beatmap` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Beatmap` (C#, Go)                                                      | [Beatmap](/reference/sdk/models/b#Beatmap) \| `null`                   |          | An optional beatmap model: its audio timeline, metadata, background, hit objects and replay timing are used for the export.                                                                                                                                                 |
| `codec` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Codec` (C#, Go)                                                          | [VideoCodec](/reference/sdk/models/v#VideoCodec) \| `null`             |          | The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`. The container follows the output's extension (`.mp4`, `.mov`, `.webm`, `.mkv`, ...).                                                                                                              |
| `cpuCores` (TypeScript, WebAssembly, Java, Python) · `CpuCores` (C#, Go) · `cpu_cores` (Rust, C++)                                     | `integer`[]                                                            |          | Explicit logical CPU core indices to use.                                                                                                                                                                                                                                   |
| `crf` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Crf` (C#, Go)                                                              | `integer` \| `null`                                                    |          | The constant-rate-factor quality (`0`-`51`; lower is better). In the browser it is the encoder's quantizer.                                                                                                                                                                 |
| `embedMetadata` (TypeScript, WebAssembly, Java, Python) · `EmbedMetadata` (C#, Go) · `embed_metadata` (Rust, C++)                      | `boolean` \| `null`                                                    |          | Embed the beatmap metadata as video metadata (default when a beatmap is given).                                                                                                                                                                                             |
| `embedThumbnail` (TypeScript, WebAssembly, Java, Python) · `EmbedThumbnail` (C#, Go) · `embed_thumbnail` (Rust, C++)                   | `boolean` \| `null`                                                    |          | Embed a thumbnail in the video (default when a beatmap or thumbnail is available).                                                                                                                                                                                          |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                                              | `number` \| `null`                                                     |          | The end time in seconds (default: the last command's end time, even past the soundtrack).                                                                                                                                                                                   |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)                               | `string` \| `null`                                                     |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).                                                                                                                                                                                             |
| `ffprobePath` (TypeScript, WebAssembly, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++)                            | `string` \| `null`                                                     |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`).                                                                                                                                                                     |
| `format` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Format` (C#, Go)                                                        | [FrameImageFormat](/reference/sdk/models/f#FrameImageFormat) \| `null` |          | The image format for `Media.exportStoryboardFrames` (default PNG).                                                                                                                                                                                                          |
| `fps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fps` (C#, Go)                                                              | `number` \| `null`                                                     |          | The frame rate (default `60`).                                                                                                                                                                                                                                              |
| `gameplay` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Gameplay` (C#, Go)                                                    | [GameplayOptions](/reference/sdk/models/g#GameplayOptions) \| `null`   |          | Gameplay rendering options and per-element visibility toggles.                                                                                                                                                                                                              |
| `gameplayOpacity` (TypeScript, WebAssembly, Java, Python) · `GameplayOpacity` (C#, Go) · `gameplay_opacity` (Rust, C++)                | `number` \| `null`                                                     |          | Opacity of the whole gameplay composite (all hit objects, follow points, overlays and the replay cursor grouped together), from `0` (transparent) to `1` (opaque; default). The composite is flattened before fading, so hit-object pieces never show through each other.   |
| `gpuAdapter` (TypeScript, WebAssembly, Java, Python) · `GpuAdapter` (C#, Go) · `gpu_adapter` (Rust, C++)                               | `string` \| `null`                                                     |          | Preferred GPU adapter name substring.                                                                                                                                                                                                                                       |
| `gpuIndex` (TypeScript, WebAssembly, Java, Python) · `GpuIndex` (C#, Go) · `gpu_index` (Rust, C++)                                     | `integer` \| `null`                                                    |          | Explicit GPU adapter index.                                                                                                                                                                                                                                                 |
| `hardwareAcceleration` (TypeScript, WebAssembly, Java, Python) · `HardwareAcceleration` (C#, Go) · `hardware_acceleration` (Rust, C++) | `boolean`                                                              |          | Use GPU hardware acceleration for frame rendering when available (default `true`).                                                                                                                                                                                          |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                                                        | `integer`                                                              | yes      | The output height in pixels.                                                                                                                                                                                                                                                |
| `hitobjects` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hitobjects` (C#, Go)                                                | `boolean` \| `null`                                                    |          | Draw the beatmap's osu! hit objects (default when a beatmap is given).                                                                                                                                                                                                      |
| `hitsounds` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Hitsounds` (C#, Go)                                                  | `boolean` \| `null`                                                    |          | Enable gameplay hitsounds mixed into the soundtrack (default: enabled when a beatmap is supplied). Samples come from `mapsetPath` when given, otherwise from the skin.                                                                                                      |
| `jpegQuality` (TypeScript, WebAssembly, Java, Python) · `JpegQuality` (C#, Go) · `jpeg_quality` (Rust, C++)                            | `integer` \| `null`                                                    |          | The JPEG quality for exported frames (`1`-`100`, default `90`).                                                                                                                                                                                                             |
| `mapsetPath` (TypeScript, WebAssembly, Java, Python) · `MapsetPath` (C#, Go) · `mapset_path` (Rust, C++)                               | `string` \| `null`                                                     |          | The mapset folder (or `.osz` archive / `.osu` file) used to load beatmap hitsound samples and default audio/background assets.                                                                                                                                              |
| `maxCpuCores` (TypeScript, WebAssembly, Java, Python) · `MaxCpuCores` (C#, Go) · `max_cpu_cores` (Rust, C++)                           | `integer` \| `null`                                                    |          | Maximum CPU worker threads used while rendering frames.                                                                                                                                                                                                                     |
| `maxGpuFrames` (TypeScript, WebAssembly, Java, Python) · `MaxGpuFrames` (C#, Go) · `max_gpu_frames` (Rust, C++)                        | `integer` \| `null`                                                    |          | Maximum number of GPU frames in flight.                                                                                                                                                                                                                                     |
| `maxGpuVramMb` (TypeScript, WebAssembly, Java, Python) · `MaxGpuVramMb` (C#, Go) · `max_gpu_vram_mb` (Rust, C++)                       | `integer` \| `null`                                                    |          | Maximum GPU VRAM budget in MiB.                                                                                                                                                                                                                                             |
| `maxMemoryMb` (TypeScript, WebAssembly, Java, Python) · `MaxMemoryMb` (C#, Go) · `max_memory_mb` (Rust, C++)                           | `integer` \| `null`                                                    |          | Maximum CPU memory budget in MiB.                                                                                                                                                                                                                                           |
| `mods` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Mods` (C#, Go)                                                            | `string`[] \| `null`                                                   |          | Enabled osu!standard mods by acronym or name (for example `["HD", "HR"]`). Defaults to `["CN"]` (Cinema, which auto-plays and hides gameplay for storyboard showcases) when neither `replayPath` nor `replayMode` is given; an empty list enables NoMod (visible gameplay). |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                                                        | `string`                                                               | yes      | The output path: the video/GIF file, or the output directory for exported frames.                                                                                                                                                                                           |
| `outputDir` (TypeScript, WebAssembly, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++)                                  | `string` \| `null`                                                     |          | The output directory for `Media.exportStoryboardFrames` (overrides `output` when set).                                                                                                                                                                                      |
| `pixelFormat` (TypeScript, WebAssembly, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++)                            | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null`           |          | The output pixel format (default `yuv420p`).                                                                                                                                                                                                                                |
| `preset` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Preset` (C#, Go)                                                        | [VideoPreset](/reference/sdk/models/v#VideoPreset) \| `null`           |          | The encoder speed/size trade-off (ffmpeg `-preset`; native only).                                                                                                                                                                                                           |
| `replayMode` (TypeScript, WebAssembly, Java, Python) · `ReplayMode` (C#, Go) · `replay_mode` (Rust, C++)                               | [ReplayMode](/reference/sdk/models/r#ReplayMode) \| `null`             |          | How to produce cursor input when no `replayPath` is given (default: generated by the active automation mod; an explicit `replayPath` wins).                                                                                                                                 |
| `replayPath` (TypeScript, WebAssembly, Java, Python) · `ReplayPath` (C#, Go) · `replay_path` (Rust, C++)                               | `string` \| `null`                                                     |          | An `.osr` replay file whose cursor is rendered over the gameplay.                                                                                                                                                                                                           |
| `resolutionX` (TypeScript, WebAssembly, Java, Python) · `ResolutionX` (C#, Go) · `resolution_x` (Rust, C++)                            | `number` \| `null`                                                     |          | The storyboard playfield width in pixels (default `854`, the widescreen field centered on `x = 320` with bounds `-107..747`).                                                                                                                                               |
| `resolutionY` (TypeScript, WebAssembly, Java, Python) · `ResolutionY` (C#, Go) · `resolution_y` (Rust, C++)                            | `number` \| `null`                                                     |          | The storyboard playfield height in pixels (default `480`).                                                                                                                                                                                                                  |
| `resourceDir` (TypeScript, WebAssembly, Java, Python) · `ResourceDir` (C#, Go) · `resource_dir` (Rust, C++)                            | `string`                                                               | yes      | The directory textures are resolved against.                                                                                                                                                                                                                                |
| `segments` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Segments` (C#, Go)                                                    | [ExportSegment](/reference/sdk/models/e#ExportSegment)[] \| `null`     |          | Export several time ranges at once: one video/GIF file or frame directory per segment. Each segment's missing `start`/`end` falls back to the request's.                                                                                                                    |
| `skinHitsounds` (TypeScript, WebAssembly, Java, Python) · `SkinHitsounds` (C#, Go) · `skin_hitsounds` (Rust, C++)                      | `boolean` \| `null`                                                    |          | Use the skin's hitsound samples instead of samples from `mapsetPath` (default `false`).                                                                                                                                                                                     |
| `skinPath` (TypeScript, WebAssembly, Java, Python) · `SkinPath` (C#, Go) · `skin_path` (Rust, C++)                                     | `string` \| `null`                                                     |          | A skin folder path or `.osk` archive used to draw hit objects and resolve skin hitsounds (default: the bundled Crystler -reloaded- [mapping] skin).                                                                                                                         |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                                                          | `number` \| `null`                                                     |          | The start time in seconds in the beatmap/audio timeline (default: the beatmap's `PreviewTime` when set, otherwise `0` for a beatmap/audio timeline or the storyboard's first command without one; negative storyboard pre-roll is preserved by shifting).                   |
| `storyboardDim` (TypeScript, WebAssembly, Java, Python) · `StoryboardDim` (C#, Go) · `storyboard_dim` (Rust, C++)                      | `number` \| `null`                                                     |          | How much to darken the storyboard under the gameplay (`0` = none, `1` = fully black); values above `1` are treated as percentages.                                                                                                                                          |
| `storyboardOpacity` (TypeScript, WebAssembly, Java, Python) · `StoryboardOpacity` (C#, Go) · `storyboard_opacity` (Rust, C++)          | `number` \| `null`                                                     |          | Opacity of the storyboard composite (all storyboard sprites grouped together, above and below the gameplay layer), from `0` (transparent) to `1` (opaque; default). The composite is flattened before fading.                                                               |
| `text` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Text` (C#, Go)                                                            | `string`                                                               | yes      | The `.osb` storyboard text.                                                                                                                                                                                                                                                 |
| `thumbnailPath` (TypeScript, WebAssembly, Java, Python) · `ThumbnailPath` (C#, Go) · `thumbnail_path` (Rust, C++)                      | `string` \| `null`                                                     |          | An explicit thumbnail image path (default: the beatmap background, or a frame at `PreviewTime + 5s` when available).                                                                                                                                                        |
| `thumbnailTime` (TypeScript, WebAssembly, Java, Python) · `ThumbnailTime` (C#, Go) · `thumbnail_time` (Rust, C++)                      | `number` \| `null`                                                     |          | The thumbnail frame time in seconds (overrides `PreviewTime + 5s`).                                                                                                                                                                                                         |
| `time` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Time` (C#, Go)                                                            | `number` \| `null`                                                     |          | `Media.exportStoryboardFrames` only: export just the frame at this time in seconds (same timeline as `start`).                                                                                                                                                              |
| `times` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Times` (C#, Go)                                                          | `number`[] \| `null`                                                   |          | `Media.exportStoryboardFrames` only: export just the frames at these times in seconds (same timeline as `start`), one file each.                                                                                                                                            |
| `videoBitrate` (TypeScript, WebAssembly, Java, Python) · `VideoBitrate` (C#, Go) · `video_bitrate` (Rust, C++)                         | `integer` \| `null`                                                    |          | The video bitrate in kbit/s (unset: quality-based, from `crf`).                                                                                                                                                                                                             |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                                                          | `integer`                                                              | yes      | The output width in pixels.                                                                                                                                                                                                                                                 |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The exported video's metadata

## extractAudio {#extractAudio}

Extract the audio track from a media file to the requested output path.

::: code-group

```ts [TypeScript]
const result = Media.extractAudio(input, output);
const result = Media.extractAudio(input, output, options);
```

```ts [WebAssembly]
const result = Media.extractAudio(options);
```

```csharp [C#]
var result = Media.ExtractAudio(input, output);
var result = Media.ExtractAudio(input, output, options);
```

```java [Java]
var result = Media.extractAudio(input, output);
var result = Media.extractAudio(input, output, options);
```

```python [Python]
result = Media.extract_audio(input, output)
result = Media.extract_audio(input, output, options)
```

```go [Go]
result, _, err := client.Media.ExtractAudio(ctx, options.ExtractAudioOptions{Input: input, Output: output})
```

```rust [Rust]
let result = Media::extract_audio(ExtractAudioOptions::new(input, output))?;
```

```cpp [C++]
auto result = Media::extract_audio(input, output);
auto result = Media::extract_audio(input, output, options);
```

:::

**Parameters** (the fields of `ExtractAudioOptions`)

| Name                                                                                                     | Type               | Required | Description                                                                     |
| -------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------- |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++) | `string` \| `null` |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`). |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go)                            | `string`           | yes      | The input media path.                                                           |
| `output` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Output` (C#, Go)                          | `string`           | yes      | The output audio path (its extension selects the format).                       |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The audio track was extracted to the requested output path

## extractFrames {#extractFrames}

Extract image frames from a video file and return the frame count.

::: code-group

```ts [TypeScript]
const result = Media.extractFrames(input, outputDir);
const result = Media.extractFrames(input, outputDir, options);
```

```ts [WebAssembly]
const result = Media.extractFrames(options);
```

```csharp [C#]
var result = Media.ExtractFrames(input, outputDir);
var result = Media.ExtractFrames(input, outputDir, options);
```

```java [Java]
var result = Media.extractFrames(input, outputDir);
var result = Media.extractFrames(input, outputDir, options);
```

```python [Python]
result = Media.extract_frames(input, outputDir)
result = Media.extract_frames(input, outputDir, options)
```

```go [Go]
result, _, err := client.Media.ExtractFrames(ctx, options.ExtractFramesOptions{Input: input, OutputDir: outputDir})
```

```rust [Rust]
let result = Media::extract_frames(ExtractFramesOptions::new(input, output_dir))?;
```

```cpp [C++]
auto result = Media::extract_frames(input, output_dir);
auto result = Media::extract_frames(input, output_dir, options);
```

:::

**Parameters** (the fields of `ExtractFramesOptions`)

| Name                                                                                                        | Type                                                         | Required | Description                                                                     |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------- |
| `count` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Count` (C#, Go)                               | `integer` \| `null`                                          |          | The maximum number of frames to extract.                                        |
| `end` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `End` (C#, Go)                                   | `number` \| `null`                                           |          | The end time in seconds (exclusive).                                            |
| `ffmpegPath` (TypeScript, WebAssembly, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)    | `string` \| `null`                                           |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`). |
| `fps` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Fps` (C#, Go)                                   | `number` \| `null`                                           |          | The sampling rate (frames per second); defaults to the source rate.             |
| `height` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Height` (C#, Go)                             | `integer` \| `null`                                          |          | Scale frames to this height.                                                    |
| `input` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Input` (C#, Go)                               | `string`                                                     | yes      | The input media path.                                                           |
| `outputDir` (TypeScript, WebAssembly, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++)       | `string`                                                     | yes      | The directory to write frames into.                                             |
| `pixelFormat` (TypeScript, WebAssembly, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++) | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `png` for frames).                             |
| `start` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Start` (C#, Go)                               | `number` \| `null`                                           |          | The start time in seconds.                                                      |
| `width` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Width` (C#, Go)                               | `integer` \| `null`                                          |          | Scale frames to this width.                                                     |

**Returns** [FrameResult](/reference/sdk/models/f#FrameResult): The extracted frame count

## findTools {#findTools}

Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.

::: code-group

```ts [TypeScript]
const result = Media.findTools();
```

```ts [WebAssembly]
const result = Media.findTools();
```

```csharp [C#]
var result = Media.FindTools();
```

```java [Java]
var result = Media.findTools();
```

```python [Python]
result = Media.find_tools()
```

```go [Go]
result, _, err := client.Media.FindTools(ctx)
```

```rust [Rust]
let result = Media::find_tools()?;
```

```cpp [C++]
auto result = Media::find_tools();
```

:::

**Returns** [ResolvedMediaTools](/reference/sdk/models/r#ResolvedMediaTools): The executables found

## gpuAdapters {#gpuAdapters}

List the GPU adapters visible to the toolkit's compute compositor (including software adapters), for the `gpuIndex` and `gpuAdapter` processing options of media and generator operations. Auto mode only selects hardware adapters; a software adapter is used only when explicitly selected by index or name. Returns an empty list where GPU compute is unavailable.

::: code-group

```ts [TypeScript]
const result = Media.gpuAdapters();
```

```ts [WebAssembly]
const result = Media.gpuAdapters();
```

```csharp [C#]
var result = Media.GpuAdapters();
```

```java [Java]
var result = Media.gpuAdapters();
```

```python [Python]
result = Media.gpu_adapters()
```

```go [Go]
result, _, err := client.Media.GpuAdapters(ctx)
```

```rust [Rust]
let result = Media::gpu_adapters()?;
```

```cpp [C++]
auto result = Media::gpu_adapters();
```

:::

**Returns** [MediaGpuAdaptersResult](/reference/sdk/models/m#MediaGpuAdaptersResult): The visible GPU adapters

## info {#info}

Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.

::: code-group

```ts [TypeScript]
const result = await Media.info(path);
const result = await Media.info(path, options);
```

```ts [WebAssembly]
const result = Media.info(options);
```

```csharp [C#]
var result = Media.Info(path);
var result = Media.Info(path, options);
```

```java [Java]
var result = Media.info(path);
var result = Media.info(path, options);
```

```python [Python]
result = Media.info(path)
result = Media.info(path, options)
```

```go [Go]
result, _, err := client.Media.Info(ctx, options.MediaInfoOptions{Path: path})
```

```rust [Rust]
let result = Media::info(MediaInfoOptions::new(path))?;
```

```cpp [C++]
auto result = Media::info(path);
auto result = Media::info(path, options);
```

:::

**Parameters** (the fields of `MediaInfoOptions`)

| Name                                                                                                        | Type               | Required | Description                                                                                             |
| ----------------------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------------------------------- |
| `ffprobePath` (TypeScript, WebAssembly, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++) | `string` \| `null` |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`). |
| `path` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`           | yes      | The media file to read.                                                                                 |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The media metadata

## resetTools {#resetTools}

Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.

::: code-group

```ts [TypeScript]
const result = Media.resetTools();
```

```ts [WebAssembly]
const result = Media.resetTools();
```

```csharp [C#]
var result = Media.ResetTools();
```

```java [Java]
var result = Media.resetTools();
```

```python [Python]
result = Media.reset_tools()
```

```go [Go]
result, _, err := client.Media.ResetTools(ctx)
```

```rust [Rust]
let result = Media::reset_tools()?;
```

```cpp [C++]
auto result = Media::reset_tools();
```

:::

**Returns** [MediaTools](/reference/sdk/models/m#MediaTools): The executables now set (none)

## setTools {#setTools}

Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.

::: code-group

```ts [TypeScript]
const result = Media.setTools();
const result = Media.setTools(ffmpeg);
const result = Media.setTools(ffmpeg, options);
```

```ts [WebAssembly]
const result = Media.setTools(options);
```

```csharp [C#]
var result = Media.SetTools();
var result = Media.SetTools(ffmpeg);
var result = Media.SetTools(ffmpeg, options);
```

```java [Java]
var result = Media.setTools();
var result = Media.setTools(ffmpeg);
var result = Media.setTools(ffmpeg, options);
```

```python [Python]
result = Media.set_tools()
result = Media.set_tools(ffmpeg)
result = Media.set_tools(ffmpeg, options)
```

```go [Go]
result, _, err := client.Media.SetTools(ctx, options.MediaSetToolsOptions{})
```

```rust [Rust]
let result = Media::set_tools(MediaSetToolsOptions::default())?;
```

```cpp [C++]
auto result = Media::set_tools();
auto result = Media::set_tools(ffmpeg);
auto result = Media::set_tools(ffmpeg, options);
```

:::

**Parameters** (the fields of `MediaSetToolsOptions`)

| Name                                                                              | Type               | Required | Description                                                                          |
| --------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------------ |
| `ffmpeg` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ffmpeg` (C#, Go)   | `string` \| `null` |          | The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.                                  |
| `ffprobe` (TypeScript, WebAssembly, Java, Python, Rust, C++) · `Ffprobe` (C#, Go) | `string` \| `null` |          | The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`. |

**Returns** [MediaTools](/reference/sdk/models/m#MediaTools): The executables now set

## tools {#tools}

Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).

::: code-group

```ts [TypeScript]
const result = Media.tools();
```

```ts [WebAssembly]
const result = Media.tools();
```

```csharp [C#]
var result = Media.Tools();
```

```java [Java]
var result = Media.tools();
```

```python [Python]
result = Media.tools()
```

```go [Go]
result, _, err := client.Media.Tools(ctx)
```

```rust [Rust]
let result = Media::tools()?;
```

```cpp [C++]
auto result = Media::tools();
```

:::

**Returns** [MediaTools](/reference/sdk/models/m#MediaTools): The executables set for the process
