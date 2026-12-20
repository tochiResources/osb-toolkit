---
title: Media
outline: [2]
---

# Media

A library class: its methods are called on the class itself.

| Method                                          | Summary                                                                            |
| ----------------------------------------------- | ---------------------------------------------------------------------------------- |
| [encodeVideo](#encodeVideo)                     | Encode an image sequence into a video file and return its media metadata.          |
| [exportStoryboardVideo](#exportStoryboardVideo) | Render storyboard text or a model into a video file and return its media metadata. |
| [extractAudio](#extractAudio)                   | Extract the audio track from a media file to the requested output path.            |
| [extractFrames](#extractFrames)                 | Extract image frames from a video file and return the frame count.                 |
| [info](#info)                                   | Read a media file's container, stream and duration metadata.                       |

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

| Name                                                                                              | Type                                                         | Required | Description                                                   |
| ------------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------- |
| `codec` (TypeScript, Java, Python, Rust, C++) · `Codec` (C#, Go)                                  | [VideoCodec](/reference/sdk/models/v#VideoCodec) \| `null`   |          | The video codec (default `libx264`).                          |
| `crf` (TypeScript, Java, Python, Rust, C++) · `Crf` (C#, Go)                                      | `integer` \| `null`                                          |          | The constant-rate-factor quality (`0`-`51`; lower is better). |
| `fps` (TypeScript, Java, Python, Rust, C++) · `Fps` (C#, Go)                                      | `number`                                                     | yes      | The frame rate.                                               |
| `inputPattern` (TypeScript, Java, Python) · `InputPattern` (C#, Go) · `input_pattern` (Rust, C++) | `string`                                                     | yes      | The input filename pattern (e.g. `frames/frame_%04d.png`).    |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go)                                | `string`                                                     | yes      | The output video path.                                        |
| `pixelFormat` (TypeScript, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++)    | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `yuv420p`).                  |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The encoded video's metadata

## exportStoryboardVideo {#exportStoryboardVideo}

Render storyboard text or a model into a video file and return its media metadata.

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

| Name                                                                                           | Type                                                         | Required | Description                                                      |
| ---------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ---------------------------------------------------------------- |
| `audioPath` (TypeScript, Java, Python) · `AudioPath` (C#, Go) · `audio_path` (Rust, C++)       | `string` \| `null`                                           |          | An optional audio track to mux.                                  |
| `crf` (TypeScript, Java, Python, Rust, C++) · `Crf` (C#, Go)                                   | `integer` \| `null`                                          |          | The constant-rate-factor quality (`0`-`51`; lower is better).    |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                                   | `number` \| `null`                                           |          | The end time in seconds (defaults to the storyboard's duration). |
| `fps` (TypeScript, Java, Python, Rust, C++) · `Fps` (C#, Go)                                   | `number` \| `null`                                           |          | The frame rate (default `60`).                                   |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                             | `integer`                                                    | yes      | The output height in pixels.                                     |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go)                             | `string`                                                     | yes      | The output video path.                                           |
| `pixelFormat` (TypeScript, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++) | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `yuv420p`).                     |
| `resolutionX` (TypeScript, Java, Python) · `ResolutionX` (C#, Go) · `resolution_x` (Rust, C++) | `number` \| `null`                                           |          | The storyboard playfield width (default `640`).                  |
| `resolutionY` (TypeScript, Java, Python) · `ResolutionY` (C#, Go) · `resolution_y` (Rust, C++) | `number` \| `null`                                           |          | The storyboard playfield height (default `480`).                 |
| `resourceDir` (TypeScript, Java, Python) · `ResourceDir` (C#, Go) · `resource_dir` (Rust, C++) | `string`                                                     | yes      | The directory textures are resolved against.                     |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                               | `number` \| `null`                                           |          | The start time in seconds.                                       |
| `text` (TypeScript, Java, Python, Rust, C++) · `Text` (C#, Go)                                 | `string`                                                     | yes      | The `.osb` storyboard text.                                      |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                               | `integer`                                                    | yes      | The output width in pixels.                                      |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The exported video's metadata

## extractAudio {#extractAudio}

Extract the audio track from a media file to the requested output path.

::: code-group

```ts [TypeScript]
const result = await Media.extractAudio(input, output);
```

```csharp [C#]
var result = Media.ExtractAudio(input, output);
```

```java [Java]
var result = Media.extractAudio(input, output);
```

```python [Python]
result = Media.extract_audio(input, output)
```

```go [Go]
result, _, err := client.Media.ExtractAudio(ctx, options.ExtractAudioOptions{Input: input, Output: output})
```

```rust [Rust]
let result = Media::extract_audio(ExtractAudioOptions::new(input, output))?;
```

```cpp [C++]
auto result = Media::extract_audio(input, output);
```

:::

**Parameters** (the fields of `ExtractAudioOptions`)

| Name                                                               | Type     | Required | Description                                               |
| ------------------------------------------------------------------ | -------- | -------- | --------------------------------------------------------- |
| `input` (TypeScript, Java, Python, Rust, C++) · `Input` (C#, Go)   | `string` | yes      | The input media path.                                     |
| `output` (TypeScript, Java, Python, Rust, C++) · `Output` (C#, Go) | `string` | yes      | The output audio path (its extension selects the format). |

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

| Name                                                                                           | Type                                                         | Required | Description                                                         |
| ---------------------------------------------------------------------------------------------- | ------------------------------------------------------------ | -------- | ------------------------------------------------------------------- |
| `count` (TypeScript, Java, Python, Rust, C++) · `Count` (C#, Go)                               | `integer` \| `null`                                          |          | The maximum number of frames to extract.                            |
| `end` (TypeScript, Java, Python, Rust, C++) · `End` (C#, Go)                                   | `number` \| `null`                                           |          | The end time in seconds (exclusive).                                |
| `fps` (TypeScript, Java, Python, Rust, C++) · `Fps` (C#, Go)                                   | `number` \| `null`                                           |          | The sampling rate (frames per second); defaults to the source rate. |
| `height` (TypeScript, Java, Python, Rust, C++) · `Height` (C#, Go)                             | `integer` \| `null`                                          |          | Scale frames to this height.                                        |
| `input` (TypeScript, Java, Python, Rust, C++) · `Input` (C#, Go)                               | `string`                                                     | yes      | The input media path.                                               |
| `outputDir` (TypeScript, Java, Python) · `OutputDir` (C#, Go) · `output_dir` (Rust, C++)       | `string`                                                     | yes      | The directory to write frames into.                                 |
| `pixelFormat` (TypeScript, Java, Python) · `PixelFormat` (C#, Go) · `pixel_format` (Rust, C++) | [PixelFormat](/reference/sdk/models/p#PixelFormat) \| `null` |          | The output pixel format (default `png` for frames).                 |
| `start` (TypeScript, Java, Python, Rust, C++) · `Start` (C#, Go)                               | `number` \| `null`                                           |          | The start time in seconds.                                          |
| `width` (TypeScript, Java, Python, Rust, C++) · `Width` (C#, Go)                               | `integer` \| `null`                                          |          | Scale frames to this width.                                         |

**Returns** [FrameResult](/reference/sdk/models/f#FrameResult): The extracted frame count

## info {#info}

Read a media file's container, stream and duration metadata.

::: code-group

```ts [TypeScript]
const result = await Media.info(path);
```

```csharp [C#]
var result = Media.Info(path);
```

```java [Java]
var result = Media.info(path);
```

```python [Python]
result = Media.info(path)
```

```go [Go]
result, _, err := client.Media.Info(ctx, options.PathOptions{Path: path})
```

```rust [Rust]
let result = Media::info(PathOptions::new(path))?;
```

```cpp [C++]
auto result = Media::info(path);
```

:::

**Parameters** (the fields of `PathOptions`)

| Name                                                           | Type     | Required | Description          |
| -------------------------------------------------------------- | -------- | -------- | -------------------- |
| `path` (TypeScript, Java, Python, Rust, C++) · `Path` (C#, Go) | `string` | yes      | The input file path. |

**Returns** [MediaInfo](/reference/sdk/models/m#MediaInfo): The media metadata
