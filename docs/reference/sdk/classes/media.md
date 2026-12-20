---
title: Media
outline: [2]
---

# Media

A library class: its methods are called on the class itself.

| Method                                          | Summary                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [encodeVideo](#encodeVideo)                     | Encode an image sequence into a video file and return its media metadata.                                                                                                                                                                                                                                                                                                                                                                    |
| [exportStoryboardVideo](#exportStoryboardVideo) | Render storyboard text into a video file and return its media metadata. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`). |
| [extractAudio](#extractAudio)                   | Extract the audio track from a media file to the requested output path.                                                                                                                                                                                                                                                                                                                                                                      |
| [extractFrames](#extractFrames)                 | Extract image frames from a video file and return the frame count.                                                                                                                                                                                                                                                                                                                                                                           |
| [findTools](#findTools)                         | Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.                                                                                                                                                                                                                              |
| [info](#info)                                   | Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).                                                                                                                                                                                                                                                                                                                            |
| [resetTools](#resetTools)                       | Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.                                                                                                                                                                                                                                                                                                                                       |
| [setTools](#setTools)                           | Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.                                                                                                                                                                                                                            |
| [tools](#tools)                                 | Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).                                                                                                                                                                                                                                                                                                                                   |

## encodeVideo {#encodeVideo}

Encode an image sequence into a video file and return its media metadata.

::: code-group

```ts [TypeScript]
const result = await Media.encodeVideo(inputPattern, output, fps);
const result = await Media.encodeVideo(inputPattern, output, fps, codec);
const result = await Media.encodeVideo(inputPattern, output, fps, codec, crf);
const result = await Media.encodeVideo(inputPattern, output, fps, codec, crf, options);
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

| Name                                                                                              | Type                                                         | Required | Description                                                                                             |
| ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------- |
| `codec` (TypeScript, Java, Python, Rust, C++) · `Codec` (C#, Go)                                  | [VideoCodec](/reference/sdk/models/v#VideoCodec) \| `null`   |          | The video codec (default `libx264`).                                                                    |
| `crf` (TypeScript, Java, Python, Rust, C++) · `Crf` (C#, Go)                                      | `integer` \| `null`                                          |          | The constant-rate-factor quality (`0`-`51`; lower is better).                                           |
| `ffmpegPath` (TypeScript, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)       | `string` \| `null`                                           |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).                         |
| `ffprobePath` (TypeScript, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++)    | `string` \| `null`                                           |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`). |
| `fps` (TypeScript, Java, Python, Rust, C++) · `Fps` (C#, Go)                                      | `number`                                                     | yes      | The frame rate.                                                                                         |
| `inputPattern` (TypeScript, Java, Python) · `InputPattern` (C#, Go) · `input_pattern` (Rust, C++) | `string`                                                     | yes      | The input filename pattern (e.g. `frames/frame_%04d.png`).                                              |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go)                                | `string`                                                     | yes      | The output video path.                                                                                  |
| `pixelFormat` (TypeScript, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++)    | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `yuv420p`).                                                            |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The encoded video's metadata

## exportStoryboardVideo {#exportStoryboardVideo}

Render storyboard text into a video file and return its media metadata. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`).

::: code-group

```ts [TypeScript]
const result = await Media.exportStoryboardVideo(text, resourceDir, output, width, height);
const result = await Media.exportStoryboardVideo(text, resourceDir, output, width, height, options);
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

| Name                                                                                              | Type                                                         | Required | Description                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `audioBitrate` (TypeScript, Java, Python) · `AudioBitrate` (C#, Go) · `audio_bitrate` (Rust, C++) | `integer` \| `null`                                          |          | The audio bitrate in kbit/s (unset: the encoder's default).                                                                                                                                                                                                  |
| `audioCodec` (TypeScript, Java, Python) · `AudioCodec` (C#, Go) · `audio_codec` (Rust, C++)       | [AudioCodec](/reference/sdk/models/a#AudioCodec) \| `null`   |          | The audio codec. Default: `aac`, or `opus` for `.webm` and `.mkv`.                                                                                                                                                                                           |
| `audioPath` (TypeScript, Java, Python) · `AudioPath` (C#, Go) · `audio_path` (Rust, C++)          | `string` \| `null`                                           |          | An optional audio track to mux.                                                                                                                                                                                                                              |
| `codec` (TypeScript, Java, Python, Rust, C++) · `Codec` (C#, Go)                                  | [VideoCodec](/reference/sdk/models/v#VideoCodec) \| `null`   |          | The video codec. Default: `libx264` (H.264), or `libvpx-vp9` for `.webm`. The container follows the output's extension (`.mp4`, `.mov`, `.webm`, `.mkv`, ...). In the browser the codec maps to its WebCodecs family (H.264, HEVC, VP8, VP9, AV1 or ProRes). |
| `crf` (TypeScript, Java, Python, Rust, C++) · `Crf` (C#, Go)                                      | `integer` \| `null`                                          |          | The constant-rate-factor quality (`0`-`51`; lower is better). In the browser it is the encoder's quantizer.                                                                                                                                                  |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                                      | `number` \| `null`                                           |          | The end time in seconds (defaults to the storyboard's duration).                                                                                                                                                                                             |
| `ffmpegPath` (TypeScript, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)       | `string` \| `null`                                           |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`).                                                                                                                                                                              |
| `ffprobePath` (TypeScript, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++)    | `string` \| `null`                                           |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`).                                                                                                                                                      |
| `fps` (TypeScript, Java, Python, Rust, C++) · `Fps` (C#, Go)                                      | `number` \| `null`                                           |          | The frame rate (default `60`).                                                                                                                                                                                                                               |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                                | `integer`                                                    | yes      | The output height in pixels.                                                                                                                                                                                                                                 |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go)                                | `string`                                                     | yes      | The output video path.                                                                                                                                                                                                                                       |
| `pixelFormat` (TypeScript, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++)    | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `yuv420p`).                                                                                                                                                                                                                 |
| `preset` (TypeScript, Java, Python, Rust, C++) · `Preset` (C#, Go)                                | [VideoPreset](/reference/sdk/models/v#VideoPreset) \| `null` |          | The encoder speed/size trade-off (ffmpeg `-preset`; native only).                                                                                                                                                                                            |
| `resolutionX` (TypeScript, Java, Python) · `ResolutionX` (C#, Go) · `resolution_x` (Rust, C++)    | `number` \| `null`                                           |          | The storyboard playfield width (default `640`).                                                                                                                                                                                                              |
| `resolutionY` (TypeScript, Java, Python) · `ResolutionY` (C#, Go) · `resolution_y` (Rust, C++)    | `number` \| `null`                                           |          | The storyboard playfield height (default `480`).                                                                                                                                                                                                             |
| `resourceDir` (TypeScript, Java, Python) · `ResourceDir` (C#, Go) · `resource_dir` (Rust, C++)    | `string`                                                     | yes      | The directory textures are resolved against.                                                                                                                                                                                                                 |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                                  | `number` \| `null`                                           |          | The start time in seconds.                                                                                                                                                                                                                                   |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)                                    | `string`                                                     | yes      | The `.osb` storyboard text.                                                                                                                                                                                                                                  |
| `videoBitrate` (TypeScript, Java, Python) · `VideoBitrate` (C#, Go) · `video_bitrate` (Rust, C++) | `integer` \| `null`                                          |          | The video bitrate in kbit/s (unset: quality-based, from `crf`).                                                                                                                                                                                              |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                                  | `integer`                                                    | yes      | The output width in pixels.                                                                                                                                                                                                                                  |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The exported video's metadata

## extractAudio {#extractAudio}

Extract the audio track from a media file to the requested output path.

::: code-group

```ts [TypeScript]
const result = await Media.extractAudio(input, output);
const result = await Media.extractAudio(input, output, options);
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

| Name                                                                                        | Type               | Required | Description                                                                     |
| ------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------- |
| `ffmpegPath` (TypeScript, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++) | `string` \| `null` |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`). |
| `input` (TypeScript, Java, Python, Rust, C++) · `Input` (C#, Go)                            | `string`           | yes      | The input media path.                                                           |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go)                          | `string`           | yes      | The output audio path (its extension selects the format).                       |

**Returns** [OkResult](/reference/sdk/models/o#OkResult): The audio track was extracted to the requested output path

## extractFrames {#extractFrames}

Extract image frames from a video file and return the frame count.

::: code-group

```ts [TypeScript]
const result = await Media.extractFrames(input, outputDir);
const result = await Media.extractFrames(input, outputDir, options);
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

| Name                                                                                           | Type                                                         | Required | Description                                                                     |
| ---------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------------------- |
| `count` (TypeScript, Java, Python, Rust, C++) · `Count` (C#, Go)                               | `integer` \| `null`                                          |          | The maximum number of frames to extract.                                        |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                                   | `number` \| `null`                                           |          | The end time in seconds (exclusive).                                            |
| `ffmpegPath` (TypeScript, Java, Python) · `FfmpegPath` (C#, Go) · `ffmpeg_path` (Rust, C++)    | `string` \| `null`                                           |          | The `ffmpeg` executable for this call (default: `Media.setTools`, then `PATH`). |
| `fps` (TypeScript, Java, Python, Rust, C++) · `Fps` (C#, Go)                                   | `number` \| `null`                                           |          | The sampling rate (frames per second); defaults to the source rate.             |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                             | `integer` \| `null`                                          |          | Scale frames to this height.                                                    |
| `input` (TypeScript, Java, Python, Rust, C++) · `Input` (C#, Go)                               | `string`                                                     | yes      | The input media path.                                                           |
| `outputDir` (TypeScript, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++)       | `string`                                                     | yes      | The directory to write frames into.                                             |
| `pixelFormat` (TypeScript, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++) | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `png` for frames).                             |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                               | `number` \| `null`                                           |          | The start time in seconds.                                                      |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                               | `integer` \| `null`                                          |          | Scale frames to this width.                                                     |

**Returns** [FrameResult](/reference/sdk/models/f#FrameResult): The extracted frame count

## findTools {#findTools}

Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.

::: code-group

```ts [TypeScript]
const result = await Media.findTools();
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

## info {#info}

Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).

::: code-group

```ts [TypeScript]
const result = await Media.info(path);
const result = await Media.info(path, options);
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

| Name                                                                                           | Type               | Required | Description                                                                                             |
| ---------------------------------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------------------------------- |
| `ffprobePath` (TypeScript, Java, Python) · `FfprobePath` (C#, Go) · `ffprobe_path` (Rust, C++) | `string` \| `null` |          | The `ffprobe` executable for this call (default: `Media.setTools`, then next to `ffmpeg`, then `PATH`). |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go)                                 | `string`           | yes      | The media file to read.                                                                                 |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The media metadata

## resetTools {#resetTools}

Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.

::: code-group

```ts [TypeScript]
const result = await Media.resetTools();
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
const result = await Media.setTools();
const result = await Media.setTools(ffmpeg);
const result = await Media.setTools(ffmpeg, options);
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

| Name                                                                 | Type               | Required | Description                                                                          |
| -------------------------------------------------------------------- | ------------------ | -------- | ------------------------------------------------------------------------------------ |
| `ffmpeg` (TypeScript, Java, Python, Rust, C++) · `Ffmpeg` (C#, Go)   | `string` \| `null` |          | The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.                                  |
| `ffprobe` (TypeScript, Java, Python, Rust, C++) · `Ffprobe` (C#, Go) | `string` \| `null` |          | The `ffprobe` executable; unset, the one next to `ffmpeg`, then `ffprobe` on `PATH`. |

**Returns** [MediaTools](/reference/sdk/models/m#MediaTools): The executables now set

## tools {#tools}

Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).

::: code-group

```ts [TypeScript]
const result = await Media.tools();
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
