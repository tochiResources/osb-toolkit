# Media

The abstract stateless osbClient `Media` client. Call its static members directly; it resolves the generated API against the shared stateless native bridge and cannot be instantiated.

Its overloads take positional values from the
smallest required arity upward, then the `<X>Options` form; results are
unwrapped into ordinary values.

## Methods

### `encodeVideo`

Encode an image sequence into a video file and return its media metadata.

```ts
static encodeVideo(inputPattern: string, output: string, fps: number): MediaInfo
static encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null): MediaInfo
static encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null, crf: number | null): MediaInfo
static encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null, crf: number | null, pixelFormat: PixelFormat | null): MediaInfo
static encodeVideo(options: EncodeVideoOptions): MediaInfo
```

**Options — `EncodeVideoOptions`**

An image-sequence encoding request (frames -> video).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `inputPattern` | `string` | yes | The input filename pattern (e.g. `frames/frame_%04d.png`). |
| `output` | `string` | yes | The output video path. |
| `fps` | `number` | yes | The frame rate. |
| `codec` | `VideoCodec | null` | no | The video codec (default `libx264`). |
| `crf` | `number | null` | no | The constant-rate-factor quality (`0`-`51`; lower is better). |
| `pixelFormat` | `PixelFormat | null` | no | The output pixel format (default `yuv420p`). |

### `exportStoryboard`

Render storyboard text or a model into a video file and return its media metadata.

```ts
static exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number): MediaInfo
static exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null): MediaInfo
static exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null): MediaInfo
static exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null): MediaInfo
static exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null): MediaInfo
static exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null, pixelFormat: PixelFormat | null): MediaInfo
static exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null, pixelFormat: PixelFormat | null, resolutionX: number | null): MediaInfo
static exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null, pixelFormat: PixelFormat | null, resolutionX: number | null, resolutionY: number | null): MediaInfo
static exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null, pixelFormat: PixelFormat | null, resolutionX: number | null, resolutionY: number | null, start: number | null): MediaInfo
static exportStoryboard(options: StoryboardVideoOptions): MediaInfo
```

**Options — `StoryboardVideoOptions`**

A storyboard-to-video export request.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `height` | `number` | yes | The output height in pixels. |
| `output` | `string` | yes | The output video path. |
| `resourceDir` | `string` | yes | The directory textures are resolved against. |
| `text` | `string` | yes | The `.osb` storyboard text. |
| `width` | `number` | yes | The output width in pixels. |
| `audioPath` | `string | null` | no | An optional audio track to mux. |
| `crf` | `number | null` | no | The constant-rate-factor quality (`0`-`51`; lower is better). |
| `end` | `number | null` | no | The end time in seconds (defaults to the storyboard's duration). |
| `fps` | `number | null` | no | The frame rate (default `60`). |
| `pixelFormat` | `PixelFormat | null` | no | The output pixel format (default `yuv420p`). |
| `resolutionX` | `number | null` | no | The storyboard playfield width (default `640`). |
| `resolutionY` | `number | null` | no | The storyboard playfield height (default `480`). |
| `start` | `number | null` | no | The start time in seconds. |

### `extractAudio`

Extract the audio track from a media file to the requested output path.

```ts
static extractAudio(input: string, output: string): void
static extractAudio(options: ExtractAudioOptions): void
```

**Options — `ExtractAudioOptions`**

An audio-extraction request (media -> audio file).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `input` | `string` | yes | The input media path. |
| `output` | `string` | yes | The output audio path (its extension selects the format). |

### `extractFrames`

Extract image frames from a video file and return the frame count.

```ts
static extractFrames(input: string, outputDir: string): FrameResult
static extractFrames(input: string, outputDir: string, count: number | null): FrameResult
static extractFrames(input: string, outputDir: string, count: number | null, end: number | null): FrameResult
static extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null): FrameResult
static extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null, height: number | null): FrameResult
static extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null, height: number | null, pixelFormat: PixelFormat | null): FrameResult
static extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null, height: number | null, pixelFormat: PixelFormat | null, start: number | null): FrameResult
static extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null, height: number | null, pixelFormat: PixelFormat | null, start: number | null, width: number | null): FrameResult
static extractFrames(options: ExtractFramesOptions): FrameResult
```

**Options — `ExtractFramesOptions`**

A frame-extraction request (video -> image sequence).

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `input` | `string` | yes | The input media path. |
| `outputDir` | `string` | yes | The directory to write frames into. |
| `count` | `number | null` | no | The maximum number of frames to extract. |
| `end` | `number | null` | no | The end time in seconds (exclusive). |
| `fps` | `number | null` | no | The sampling rate (frames per second); defaults to the source rate. |
| `height` | `number | null` | no | Scale frames to this height. |
| `pixelFormat` | `PixelFormat | null` | no | The output pixel format (default `png` for frames). |
| `start` | `number | null` | no | The start time in seconds. |
| `width` | `number | null` | no | Scale frames to this width. |

### `info`

Read a media file's container, stream and duration metadata.

```ts
static info(path: string): MediaInfo
static info(options: PathOptions): MediaInfo
```

**Options — `PathOptions`**

A request carrying a single file path.

| Property | Type | Required | Description |
| --- | --- | --- | --- |
| `path` | `string` | yes | The input file path. |
