import type { Configuration } from '../../../runtime';
import { MediaAPI } from '../../../api/media/MediaAPI';
import type { FrameResult } from '../../../models/api/media/FrameResult';
import type { MediaGpuAdaptersResult } from '../../../models/api/media/MediaGpuAdaptersResult';
import type { MediaInfo } from '../../../models/media/MediaInfo';
import type { MediaTools } from '../../../models/media/MediaTools';
import type { ResolvedMediaTools } from '../../../models/media/ResolvedMediaTools';
import type { VideoCodec } from '../../../models/media/VideoCodec';
import type { EncodeVideoOptions, ExtractAudioOptions, ExtractFramesOptions, MediaInfoOptions, MediaSetToolsOptions, StoryboardVideoOptions } from '../../options';
import { isEncodeVideoOptions, isExtractAudioOptions, isExtractFramesOptions, isMediaInfoOptions, isMediaSetToolsOptions, isStoryboardVideoOptions } from '../../options';

/**
 * The stateless osbClient `Media` base client.
 */
export abstract class Media {
    /** The stateless native bridge configuration resolved by the `Media` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Media` must be bound to a stateless native bridge.');
    }

    /** The generated `Media` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Media` must be bound to a stateless native bridge.');
    }

    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     *
     * @returns The encoded video's metadata
     */
    static encodeVideo(inputPattern: string, output: string, fps: number): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     * @param codec The video codec (default `libx264`).
     *
     * @returns The encoded video's metadata
     */
    static encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     * @param codec The video codec (default `libx264`).
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     *
     * @returns The encoded video's metadata
     */
    static encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null, crf: number | null): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     * @param codec The video codec (default `libx264`).
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     * @param options The remaining options (`ffmpegPath`, `ffprobePath`, `pixelFormat`).
     *
     * @returns The encoded video's metadata
     */
    static encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null, crf: number | null, options?: Omit<EncodeVideoOptions, 'inputPattern' | 'output' | 'fps' | 'codec' | 'crf'>): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param options An image-sequence encoding request (frames -> video).
     *
     * @returns The encoded video's metadata
     */
    static encodeVideo(options: EncodeVideoOptions): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param options An image-sequence encoding request (frames -> video).
     *
     * @returns The encoded video's metadata
     */
    static encodeVideo(...args: unknown[]): MediaInfo {
        const options: EncodeVideoOptions =
            args.length === 1 && isEncodeVideoOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ inputPattern: args[0], output: args[1], fps: args[2] } as EncodeVideoOptions)
            : args.length === 4
            ? ({ inputPattern: args[0], output: args[1], fps: args[2], codec: args[3] } as EncodeVideoOptions)
            : args.length === 5
            ? ({ inputPattern: args[0], output: args[1], fps: args[2], codec: args[3], crf: args[4] } as EncodeVideoOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), inputPattern: args[0], output: args[1], fps: args[2], codec: args[3], crf: args[4] } as EncodeVideoOptions)
            : (() => {
                  throw new TypeError(`encodeVideo: unsupported arguments`);
              })();
        return new MediaAPI(this.configuration).encodeVideo(options);
    }

    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static exportStoryboardFrames(text: string, resourceDir: string, output: string, width: number, height: number): FrameResult;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options The remaining options (`audioBitrate`, `audioCodec`, `audioPath`, `backend`, `beatmap`, `codec`, `cpuCores`, `crf`, `embedMetadata`, `embedThumbnail`, `end`, `ffmpegPath`, `ffprobePath`, `format`, `fps`, `gameplay`, `gameplayOpacity`, `gpuAdapter`, `gpuIndex`, `hardwareAcceleration`, `hitobjects`, `hitsounds`, `jpegQuality`, `mapsetPath`, `maxCpuCores`, `maxGpuFrames`, `maxGpuVramMb`, `maxMemoryMb`, `mods`, `outputDir`, `pixelFormat`, `preset`, `replayMode`, `replayPath`, `resolutionX`, `resolutionY`, `segments`, `skinHitsounds`, `skinPath`, `start`, `storyboardDim`, `storyboardOpacity`, `thumbnailPath`, `thumbnailTime`, `time`, `times`, `videoBitrate`).
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static exportStoryboardFrames(text: string, resourceDir: string, output: string, width: number, height: number, options?: Omit<StoryboardVideoOptions, 'text' | 'resourceDir' | 'output' | 'width' | 'height'>): FrameResult;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static exportStoryboardFrames(options: StoryboardVideoOptions): FrameResult;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static exportStoryboardFrames(...args: unknown[]): FrameResult {
        const options: StoryboardVideoOptions =
            args.length === 1 && isStoryboardVideoOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ text: args[0], resourceDir: args[1], output: args[2], width: args[3], height: args[4] } as StoryboardVideoOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), text: args[0], resourceDir: args[1], output: args[2], width: args[3], height: args[4] } as StoryboardVideoOptions)
            : (() => {
                  throw new TypeError(`exportStoryboardFrames: unsupported arguments`);
              })();
        return new MediaAPI(this.configuration).exportStoryboardFrames(options);
    }

    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     *
     * @returns The exported GIF's metadata
     */
    static exportStoryboardGIF(text: string, resourceDir: string, output: string, width: number, height: number): MediaInfo;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options The remaining options (`audioBitrate`, `audioCodec`, `audioPath`, `backend`, `beatmap`, `codec`, `cpuCores`, `crf`, `embedMetadata`, `embedThumbnail`, `end`, `ffmpegPath`, `ffprobePath`, `format`, `fps`, `gameplay`, `gameplayOpacity`, `gpuAdapter`, `gpuIndex`, `hardwareAcceleration`, `hitobjects`, `hitsounds`, `jpegQuality`, `mapsetPath`, `maxCpuCores`, `maxGpuFrames`, `maxGpuVramMb`, `maxMemoryMb`, `mods`, `outputDir`, `pixelFormat`, `preset`, `replayMode`, `replayPath`, `resolutionX`, `resolutionY`, `segments`, `skinHitsounds`, `skinPath`, `start`, `storyboardDim`, `storyboardOpacity`, `thumbnailPath`, `thumbnailTime`, `time`, `times`, `videoBitrate`).
     *
     * @returns The exported GIF's metadata
     */
    static exportStoryboardGIF(text: string, resourceDir: string, output: string, width: number, height: number, options?: Omit<StoryboardVideoOptions, 'text' | 'resourceDir' | 'output' | 'width' | 'height'>): MediaInfo;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported GIF's metadata
     */
    static exportStoryboardGIF(options: StoryboardVideoOptions): MediaInfo;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported GIF's metadata
     */
    static exportStoryboardGIF(...args: unknown[]): MediaInfo {
        const options: StoryboardVideoOptions =
            args.length === 1 && isStoryboardVideoOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ text: args[0], resourceDir: args[1], output: args[2], width: args[3], height: args[4] } as StoryboardVideoOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), text: args[0], resourceDir: args[1], output: args[2], width: args[3], height: args[4] } as StoryboardVideoOptions)
            : (() => {
                  throw new TypeError(`exportStoryboardGIF: unsupported arguments`);
              })();
        return new MediaAPI(this.configuration).exportStoryboardGIF(options);
    }

    /**
     * Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboardVideo(text: string, resourceDir: string, output: string, width: number, height: number): Promise<MediaInfo>;
    /**
     * Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options The remaining options (`audioBitrate`, `audioCodec`, `audioPath`, `backend`, `beatmap`, `codec`, `cpuCores`, `crf`, `embedMetadata`, `embedThumbnail`, `end`, `ffmpegPath`, `ffprobePath`, `format`, `fps`, `gameplay`, `gameplayOpacity`, `gpuAdapter`, `gpuIndex`, `hardwareAcceleration`, `hitobjects`, `hitsounds`, `jpegQuality`, `mapsetPath`, `maxCpuCores`, `maxGpuFrames`, `maxGpuVramMb`, `maxMemoryMb`, `mods`, `outputDir`, `pixelFormat`, `preset`, `replayMode`, `replayPath`, `resolutionX`, `resolutionY`, `segments`, `skinHitsounds`, `skinPath`, `start`, `storyboardDim`, `storyboardOpacity`, `thumbnailPath`, `thumbnailTime`, `time`, `times`, `videoBitrate`).
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboardVideo(text: string, resourceDir: string, output: string, width: number, height: number, options?: Omit<StoryboardVideoOptions, 'text' | 'resourceDir' | 'output' | 'width' | 'height'>): Promise<MediaInfo>;
    /**
     * Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboardVideo(options: StoryboardVideoOptions): Promise<MediaInfo>;
    /**
     * Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboardVideo(...args: unknown[]): Promise<MediaInfo> {
        const options: StoryboardVideoOptions =
            args.length === 1 && isStoryboardVideoOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ text: args[0], resourceDir: args[1], output: args[2], width: args[3], height: args[4] } as StoryboardVideoOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), text: args[0], resourceDir: args[1], output: args[2], width: args[3], height: args[4] } as StoryboardVideoOptions)
            : (() => {
                  throw new TypeError(`exportStoryboardVideo: unsupported arguments`);
              })();
        return new MediaAPI(this.configuration).exportStoryboardVideo(options);
    }

    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param input The input media path.
     * @param output The output audio path (its extension selects the format).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static extractAudio(input: string, output: string): void;
    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param input The input media path.
     * @param output The output audio path (its extension selects the format).
     * @param options The remaining options (`ffmpegPath`).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static extractAudio(input: string, output: string, options?: Omit<ExtractAudioOptions, 'input' | 'output'>): void;
    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param options An audio-extraction request (media -> audio file).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static extractAudio(options: ExtractAudioOptions): void;
    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param options An audio-extraction request (media -> audio file).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static extractAudio(...args: unknown[]): void {
        const options: ExtractAudioOptions =
            args.length === 1 && isExtractAudioOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ input: args[0], output: args[1] } as ExtractAudioOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), input: args[0], output: args[1] } as ExtractAudioOptions)
            : (() => {
                  throw new TypeError(`extractAudio: unsupported arguments`);
              })();
        new MediaAPI(this.configuration).extractAudio(options);
    }

    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     *
     * @returns The extracted frame count
     */
    static extractFrames(input: string, outputDir: string): FrameResult;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param options The remaining options (`count`, `end`, `ffmpegPath`, `fps`, `height`, `pixelFormat`, `start`, `width`).
     *
     * @returns The extracted frame count
     */
    static extractFrames(input: string, outputDir: string, options?: Omit<ExtractFramesOptions, 'input' | 'outputDir'>): FrameResult;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param options A frame-extraction request (video -> image sequence).
     *
     * @returns The extracted frame count
     */
    static extractFrames(options: ExtractFramesOptions): FrameResult;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param options A frame-extraction request (video -> image sequence).
     *
     * @returns The extracted frame count
     */
    static extractFrames(...args: unknown[]): FrameResult {
        const options: ExtractFramesOptions =
            args.length === 1 && isExtractFramesOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ input: args[0], outputDir: args[1] } as ExtractFramesOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), input: args[0], outputDir: args[1] } as ExtractFramesOptions)
            : (() => {
                  throw new TypeError(`extractFrames: unsupported arguments`);
              })();
        return new MediaAPI(this.configuration).extractFrames(options);
    }

    /**
     * Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.
     *
     * @returns The executables found
     */
    static findTools(): ResolvedMediaTools {
        return new MediaAPI(this.configuration).findTools();
    }

    /**
     * List the GPU adapters visible to the toolkit's compute compositor (including software adapters), for the `gpuIndex` and `gpuAdapter` processing options of media and generator operations. Auto mode only selects hardware adapters; a software adapter is used only when explicitly selected by index or name. Returns an empty list where GPU compute is unavailable.
     *
     * @returns The visible GPU adapters
     */
    static gpuAdapters(): MediaGpuAdaptersResult {
        return new MediaAPI(this.configuration).gpuAdapters();
    }

    /**
     * Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.
     *
     * @param path The media file to read.
     *
     * @returns The media metadata
     */
    static async info(path: string): Promise<MediaInfo>;
    /**
     * Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.
     *
     * @param path The media file to read.
     * @param options The remaining options (`ffprobePath`).
     *
     * @returns The media metadata
     */
    static async info(path: string, options?: Omit<MediaInfoOptions, 'path'>): Promise<MediaInfo>;
    /**
     * Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.
     *
     * @param options A media probe request (`Media.info`).
     *
     * @returns The media metadata
     */
    static async info(options: MediaInfoOptions): Promise<MediaInfo>;
    /**
     * Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.
     *
     * @param options A media probe request (`Media.info`).
     *
     * @returns The media metadata
     */
    static async info(...args: unknown[]): Promise<MediaInfo> {
        const options: MediaInfoOptions =
            args.length === 1 && isMediaInfoOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as MediaInfoOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), path: args[0] } as MediaInfoOptions)
            : (() => {
                  throw new TypeError(`info: unsupported arguments`);
              })();
        return new MediaAPI(this.configuration).info(options);
    }

    /**
     * Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.
     *
     * @returns The executables now set (none)
     */
    static resetTools(): MediaTools {
        return new MediaAPI(this.configuration).resetTools();
    }

    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @returns The executables now set
     */
    static setTools(): MediaTools;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param ffmpeg The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     *
     * @returns The executables now set
     */
    static setTools(ffmpeg: string | null): MediaTools;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param ffmpeg The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     * @param options The remaining options (`ffprobe`).
     *
     * @returns The executables now set
     */
    static setTools(ffmpeg: string | null, options?: Omit<MediaSetToolsOptions, 'ffmpeg'>): MediaTools;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param options A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
     *
     * @returns The executables now set
     */
    static setTools(options: MediaSetToolsOptions): MediaTools;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param options A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
     *
     * @returns The executables now set
     */
    static setTools(...args: unknown[]): MediaTools {
        const options: MediaSetToolsOptions =
            args.length === 1 && isMediaSetToolsOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as MediaSetToolsOptions)
            : args.length === 1
            ? ({ ffmpeg: args[0] } as MediaSetToolsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), ffmpeg: args[0] } as MediaSetToolsOptions)
            : (() => {
                  throw new TypeError(`setTools: unsupported arguments`);
              })();
        return new MediaAPI(this.configuration).setTools(options);
    }

    /**
     * Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).
     *
     * @returns The executables set for the process
     */
    static tools(): MediaTools {
        return new MediaAPI(this.configuration).tools();
    }
}
