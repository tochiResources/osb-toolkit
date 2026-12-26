// Types shared by the WASM media hosts (native Rust codecs, Node ffmpeg opt-in).
import type { ProgressCallback } from '../runtime/progress.js';

/** A media file's metadata (the `MediaInfo` model). */
export interface MediaInfo {
  duration: number;
  width: number;
  height: number;
  format: string;
  videoCodec?: string;
  audioCodec?: string;
}

/** Beatmap metadata embedded into an exported video. */
export interface WebVideoMetadata {
  title?: string;
  titleUnicode?: string;
  artist?: string;
  artistUnicode?: string;
  creator?: string;
  version?: string;
  source?: string;
  tags?: string;
  beatmapId?: number;
  beatmapSetId?: number;
}

/** Per-element gameplay visibility toggles. */
export interface GameplayElementTogglesRequest {
  hitcircle?: boolean;
  hitcircleOverlay?: boolean;
  comboNumbers?: boolean;
  approachCircle?: boolean;
  sliderBody?: boolean;
  sliderBall?: boolean;
  sliderTicks?: boolean;
  sliderReverseArrow?: boolean;
  sliderFollowCircle?: boolean;
  spinnerBackground?: boolean;
  spinnerCircle?: boolean;
  spinnerMetre?: boolean;
  cursor?: boolean;
  cursorTrail?: boolean;
  followPoints?: boolean;
}

/** Gameplay rendering options accepted by `Media.exportStoryboardVideo`. */
export interface GameplayOptionsRequest extends GameplayElementTogglesRequest {
  layer?: string | null;
  scale?: number | null;
  audioOffset?: number | null;
  storyboardDim?: number | null;
  elements?: GameplayElementTogglesRequest | null;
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

/** The export settings resolved by the native library (legacy browser helper). */
export interface WebVideoSettings {
  output: string;
  container: 'mp4' | 'mov' | 'webm' | 'mkv';
  /** Codec family: `avc`, `hevc`, `vp8`, `vp9`, `av1` or `prores`. */
  videoCodec: string;
  /** Audio codec: `aac`, `opus`, `mp3`, `flac` or `pcm-s16`. */
  audioCodec: string;
  /** Bits per second. */
  videoBitrate?: number;
  /** Bits per second. */
  audioBitrate?: number;
  /** The `crf` value, as the encoder's quantizer. */
  quantizer?: number;
  audioPath?: string;
  /** Seconds into the shifted storyboard (and audio) the video starts at. */
  start: number;
  /** Audio-file time in seconds mapping to video time zero (negative = delay). */
  audioStart?: number;
  /** Playback speed applied to the soundtrack by rate mods (DT/HT/NC/DC). */
  audioRate?: number;
  /** Whether the speed change also shifts pitch (Nightcore/Daycore). */
  audioPitchShift?: boolean;
  metadata?: WebVideoMetadata;
  thumbnailPath?: string;
  thumbnailMimeType?: string;
  /** A temporary WAV of the beatmap hitsounds aligned to the video. */
  hitsoundPath?: string;
  /** Optional hardware-acceleration hint. */
  hardwareAcceleration?: 'no-preference' | 'prefer-hardware' | 'prefer-software';
}

/** A `Media.info` request (the JS SDK's generated request body). */
export interface MediaInfoRequest {
  path: string;
  ffprobePath?: string | null;
  onProgress?: ProgressCallback;
}

/** A `Media.exportStoryboardVideo` request (the JS SDK's generated request body). */
export interface StoryboardVideoExportRequest {
  text: string;
  resourceDir: string;
  output: string;
  audioPath?: string | null;
  beatmap?: unknown;
  hitobjects?: boolean | null;
  skinPath?: string | null;
  replayPath?: string | null;
  hitsounds?: boolean | null;
  skinHitsounds?: boolean | null;
  mapsetPath?: string | null;
  storyboardDim?: number | null;
  /** Opacity of the flattened gameplay composite (`0`..`1`, default `1`). */
  gameplayOpacity?: number | null;
  /** Opacity of the flattened storyboard composite (`0`..`1`, default `1`). */
  storyboardOpacity?: number | null;
  gameplay?: GameplayOptionsRequest | null;
  mods?: string[] | null;
  replayMode?: string | null;
  thumbnailPath?: string | null;
  thumbnailTime?: number | null;
  embedThumbnail?: boolean | null;
  embedMetadata?: boolean | null;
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
  backend?: 'auto' | 'cpu' | 'gpu' | null;
  hardwareAcceleration?: boolean | null;
  maxCpuCores?: number | null;
  cpuCores?: number[] | null;
  maxGpuVramMb?: number | null;
  gpuIndex?: number | null;
  gpuAdapter?: string | null;
  maxGpuFrames?: number | null;
  maxMemoryMb?: number | null;
  onProgress?: ProgressCallback;
}
