// Types shared by the WASM media hosts (browser Mediabunny, Node ffmpeg).

/** A media file's metadata (the `MediaInfo` model). */
export interface MediaInfo {
  duration: number;
  width: number;
  height: number;
  format: string;
  videoCodec?: string;
  audioCodec?: string;
}

/**
 * A storyboard prepared for export by the native library (`StoryboardVideo` in
 * `osb_wasm.js`): it renders one frame at a time as RGBA bytes.
 */
export interface StoryboardVideoFrames {
  readonly frameCount: number;
  readonly fps: number;
  readonly width: number;
  readonly height: number;
  /** One frame's `width * height * 4` RGBA bytes. */
  render(index: number): Uint8Array;
  /** The browser encoder settings (`WebVideoSettings`) as JSON. */
  webSettings(): string;
  /** The `ffmpeg` arguments (no program name) that read the frames from stdin, as JSON. */
  ffmpegArgs(): string;
  free(): void;
}

/** The export settings, resolved by the native library for Mediabunny. */
export interface WebVideoSettings {
  output: string;
  container: 'mp4' | 'mov' | 'webm' | 'mkv';
  /** A Mediabunny video codec: `avc`, `hevc`, `vp8`, `vp9`, `av1` or `prores`. */
  videoCodec: string;
  /** A Mediabunny audio codec: `aac`, `opus`, `mp3`, `flac` or `pcm-s16`. */
  audioCodec: string;
  /** Bits per second. */
  videoBitrate?: number;
  /** Bits per second. */
  audioBitrate?: number;
  /** The `crf` value, as the encoder's quantizer. */
  quantizer?: number;
  audioPath?: string;
  /** Seconds into the storyboard (and audio) the video starts at. */
  start: number;
}

/** A `Media.info` request (the JS SDK's generated request body). */
export interface MediaInfoRequest {
  path: string;
  ffprobePath?: string | null;
}

/** A `Media.exportStoryboardVideo` request (the JS SDK's generated request body). */
export interface StoryboardVideoExportRequest {
  text: string;
  resourceDir: string;
  output: string;
  audioPath?: string | null;
  width: number;
  height: number;
  resolutionX?: number | null;
  resolutionY?: number | null;
  fps?: number | null;
  start?: number | null;
  end?: number | null;
  pixelFormat?: string | null;
  crf?: number | null;
  codec?: string | null;
  videoBitrate?: number | null;
  preset?: string | null;
  audioCodec?: string | null;
  audioBitrate?: number | null;
  ffmpegPath?: string | null;
  ffprobePath?: string | null;
}
