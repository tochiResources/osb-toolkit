import type { Configuration } from '../../../runtime';
import { MediaAPI } from '../../../api/media/MediaAPI';
import { syncBridgeCall } from '../../../bridge';
import type { FrameResult } from '../../../models/api/media/FrameResult';
import type { MediaInfo } from '../../../models/media/MediaInfo';
import type { MediaTools } from '../../../models/media/MediaTools';
import type { ResolvedMediaTools } from '../../../models/media/ResolvedMediaTools';
import type { VideoCodec } from '../../../models/media/VideoCodec';
import { EncodeVideoRequestToJSON } from '../../../models/api/media/EncodeVideoRequest';
import { ExtractAudioRequestToJSON } from '../../../models/api/media/ExtractAudioRequest';
import { ExtractFramesRequestToJSON } from '../../../models/api/media/ExtractFramesRequest';
import { FrameResultFromJSON } from '../../../models/api/media/FrameResult';
import { MediaInfoFromJSON } from '../../../models/media/MediaInfo';
import { MediaSetToolsRequestToJSON } from '../../../models/api/media/MediaSetToolsRequest';
import { MediaToolsFromJSON } from '../../../models/media/MediaTools';
import { OkResultFromJSON } from '../../../models/api/core/OkResult';
import { ResolvedMediaToolsFromJSON } from '../../../models/media/ResolvedMediaTools';
import { StoryboardVideoRequestToJSON } from '../../../models/api/media/StoryboardVideoRequest';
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
    static async encodeVideo(inputPattern: string, output: string, fps: number): Promise<MediaInfo>;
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
    static async encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null): Promise<MediaInfo>;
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
    static async encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null, crf: number | null): Promise<MediaInfo>;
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
    static async encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null, crf: number | null, options?: Omit<EncodeVideoOptions, 'inputPattern' | 'output' | 'fps' | 'codec' | 'crf'>): Promise<MediaInfo>;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param options An image-sequence encoding request (frames -> video).
     *
     * @returns The encoded video's metadata
     */
    static async encodeVideo(options: EncodeVideoOptions): Promise<MediaInfo>;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param options An image-sequence encoding request (frames -> video).
     *
     * @returns The encoded video's metadata
     */
    static async encodeVideo(...args: unknown[]): Promise<MediaInfo> {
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
     * Encode an image sequence into a video file and return its media metadata.
     *
     * Synchronous variant of `encodeVideo`.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     *
     * @returns The encoded video's metadata
     */
    static encodeVideoSync(inputPattern: string, output: string, fps: number): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * Synchronous variant of `encodeVideo`.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     * @param codec The video codec (default `libx264`).
     *
     * @returns The encoded video's metadata
     */
    static encodeVideoSync(inputPattern: string, output: string, fps: number, codec: VideoCodec | null): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * Synchronous variant of `encodeVideo`.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     * @param codec The video codec (default `libx264`).
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     *
     * @returns The encoded video's metadata
     */
    static encodeVideoSync(inputPattern: string, output: string, fps: number, codec: VideoCodec | null, crf: number | null): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * Synchronous variant of `encodeVideo`.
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
    static encodeVideoSync(inputPattern: string, output: string, fps: number, codec: VideoCodec | null, crf: number | null, options?: Omit<EncodeVideoOptions, 'inputPattern' | 'output' | 'fps' | 'codec' | 'crf'>): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * Synchronous variant of `encodeVideo`.
     *
     * @param options An image-sequence encoding request (frames -> video).
     *
     * @returns The encoded video's metadata
     */
    static encodeVideoSync(options: EncodeVideoOptions): MediaInfo;
    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * Synchronous variant of `encodeVideo`.
     *
     * @param options An image-sequence encoding request (frames -> video).
     *
     * @returns The encoded video's metadata
     */
    static encodeVideoSync(...args: unknown[]): MediaInfo {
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
        return syncBridgeCall(this.configuration, 'Media.encodeVideo', EncodeVideoRequestToJSON(options), MediaInfoFromJSON);
    }

    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static async exportStoryboardFrames(text: string, resourceDir: string, output: string, width: number, height: number): Promise<FrameResult>;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options The remaining options (`audioBitrate`, `audioCodec`, `audioPath`, `beatmap`, `codec`, `crf`, `embedMetadata`, `embedThumbnail`, `end`, `ffmpegPath`, `ffprobePath`, `format`, `fps`, `gameplay`, `hitobjects`, `hitsounds`, `jpegQuality`, `mapsetPath`, `mods`, `outputDir`, `pixelFormat`, `preset`, `replayMode`, `replayPath`, `resolutionX`, `resolutionY`, `skinHitsounds`, `skinPath`, `start`, `storyboardDim`, `thumbnailPath`, `thumbnailTime`, `videoBitrate`).
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static async exportStoryboardFrames(text: string, resourceDir: string, output: string, width: number, height: number, options?: Omit<StoryboardVideoOptions, 'text' | 'resourceDir' | 'output' | 'width' | 'height'>): Promise<FrameResult>;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static async exportStoryboardFrames(options: StoryboardVideoOptions): Promise<FrameResult>;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static async exportStoryboardFrames(...args: unknown[]): Promise<FrameResult> {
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
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern.
     *
     * Synchronous variant of `exportStoryboardFrames`.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static exportStoryboardFramesSync(text: string, resourceDir: string, output: string, width: number, height: number): FrameResult;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern.
     *
     * Synchronous variant of `exportStoryboardFrames`.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options The remaining options (`audioBitrate`, `audioCodec`, `audioPath`, `beatmap`, `codec`, `crf`, `embedMetadata`, `embedThumbnail`, `end`, `ffmpegPath`, `ffprobePath`, `format`, `fps`, `gameplay`, `hitobjects`, `hitsounds`, `jpegQuality`, `mapsetPath`, `mods`, `outputDir`, `pixelFormat`, `preset`, `replayMode`, `replayPath`, `resolutionX`, `resolutionY`, `skinHitsounds`, `skinPath`, `start`, `storyboardDim`, `thumbnailPath`, `thumbnailTime`, `videoBitrate`).
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static exportStoryboardFramesSync(text: string, resourceDir: string, output: string, width: number, height: number, options?: Omit<StoryboardVideoOptions, 'text' | 'resourceDir' | 'output' | 'width' | 'height'>): FrameResult;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern.
     *
     * Synchronous variant of `exportStoryboardFrames`.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static exportStoryboardFramesSync(options: StoryboardVideoOptions): FrameResult;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern.
     *
     * Synchronous variant of `exportStoryboardFrames`.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported frame count, directory and filename pattern
     */
    static exportStoryboardFramesSync(...args: unknown[]): FrameResult {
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
        return syncBridgeCall(this.configuration, 'Media.exportStoryboardFrames', StoryboardVideoRequestToJSON(options), FrameResultFromJSON);
    }

    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     *
     * @returns The exported GIF's metadata
     */
    static async exportStoryboardGIF(text: string, resourceDir: string, output: string, width: number, height: number): Promise<MediaInfo>;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options The remaining options (`audioBitrate`, `audioCodec`, `audioPath`, `beatmap`, `codec`, `crf`, `embedMetadata`, `embedThumbnail`, `end`, `ffmpegPath`, `ffprobePath`, `format`, `fps`, `gameplay`, `hitobjects`, `hitsounds`, `jpegQuality`, `mapsetPath`, `mods`, `outputDir`, `pixelFormat`, `preset`, `replayMode`, `replayPath`, `resolutionX`, `resolutionY`, `skinHitsounds`, `skinPath`, `start`, `storyboardDim`, `thumbnailPath`, `thumbnailTime`, `videoBitrate`).
     *
     * @returns The exported GIF's metadata
     */
    static async exportStoryboardGIF(text: string, resourceDir: string, output: string, width: number, height: number, options?: Omit<StoryboardVideoOptions, 'text' | 'resourceDir' | 'output' | 'width' | 'height'>): Promise<MediaInfo>;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported GIF's metadata
     */
    static async exportStoryboardGIF(options: StoryboardVideoOptions): Promise<MediaInfo>;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported GIF's metadata
     */
    static async exportStoryboardGIF(...args: unknown[]): Promise<MediaInfo> {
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
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`.
     *
     * Synchronous variant of `exportStoryboardGIF`.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     *
     * @returns The exported GIF's metadata
     */
    static exportStoryboardGIFSync(text: string, resourceDir: string, output: string, width: number, height: number): MediaInfo;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`.
     *
     * Synchronous variant of `exportStoryboardGIF`.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options The remaining options (`audioBitrate`, `audioCodec`, `audioPath`, `beatmap`, `codec`, `crf`, `embedMetadata`, `embedThumbnail`, `end`, `ffmpegPath`, `ffprobePath`, `format`, `fps`, `gameplay`, `hitobjects`, `hitsounds`, `jpegQuality`, `mapsetPath`, `mods`, `outputDir`, `pixelFormat`, `preset`, `replayMode`, `replayPath`, `resolutionX`, `resolutionY`, `skinHitsounds`, `skinPath`, `start`, `storyboardDim`, `thumbnailPath`, `thumbnailTime`, `videoBitrate`).
     *
     * @returns The exported GIF's metadata
     */
    static exportStoryboardGIFSync(text: string, resourceDir: string, output: string, width: number, height: number, options?: Omit<StoryboardVideoOptions, 'text' | 'resourceDir' | 'output' | 'width' | 'height'>): MediaInfo;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`.
     *
     * Synchronous variant of `exportStoryboardGIF`.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported GIF's metadata
     */
    static exportStoryboardGIFSync(options: StoryboardVideoOptions): MediaInfo;
    /**
     * Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`.
     *
     * Synchronous variant of `exportStoryboardGIF`.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported GIF's metadata
     */
    static exportStoryboardGIFSync(...args: unknown[]): MediaInfo {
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
        return syncBridgeCall(this.configuration, 'Media.exportStoryboardGIF', StoryboardVideoRequestToJSON(options), MediaInfoFromJSON);
    }

    /**
     * Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`).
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
     * Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`).
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output path: the video/GIF file, or the output directory for exported frames.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options The remaining options (`audioBitrate`, `audioCodec`, `audioPath`, `beatmap`, `codec`, `crf`, `embedMetadata`, `embedThumbnail`, `end`, `ffmpegPath`, `ffprobePath`, `format`, `fps`, `gameplay`, `hitobjects`, `hitsounds`, `jpegQuality`, `mapsetPath`, `mods`, `outputDir`, `pixelFormat`, `preset`, `replayMode`, `replayPath`, `resolutionX`, `resolutionY`, `skinHitsounds`, `skinPath`, `start`, `storyboardDim`, `thumbnailPath`, `thumbnailTime`, `videoBitrate`).
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboardVideo(text: string, resourceDir: string, output: string, width: number, height: number, options?: Omit<StoryboardVideoOptions, 'text' | 'resourceDir' | 'output' | 'width' | 'height'>): Promise<MediaInfo>;
    /**
     * Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`).
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboardVideo(options: StoryboardVideoOptions): Promise<MediaInfo>;
    /**
     * Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`).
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
    static async extractAudio(input: string, output: string): Promise<void>;
    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param input The input media path.
     * @param output The output audio path (its extension selects the format).
     * @param options The remaining options (`ffmpegPath`).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static async extractAudio(input: string, output: string, options?: Omit<ExtractAudioOptions, 'input' | 'output'>): Promise<void>;
    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param options An audio-extraction request (media -> audio file).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static async extractAudio(options: ExtractAudioOptions): Promise<void>;
    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param options An audio-extraction request (media -> audio file).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static async extractAudio(...args: unknown[]): Promise<void> {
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
        await new MediaAPI(this.configuration).extractAudio(options);
    }

    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * Synchronous variant of `extractAudio`.
     *
     * @param input The input media path.
     * @param output The output audio path (its extension selects the format).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static extractAudioSync(input: string, output: string): void;
    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * Synchronous variant of `extractAudio`.
     *
     * @param input The input media path.
     * @param output The output audio path (its extension selects the format).
     * @param options The remaining options (`ffmpegPath`).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static extractAudioSync(input: string, output: string, options?: Omit<ExtractAudioOptions, 'input' | 'output'>): void;
    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * Synchronous variant of `extractAudio`.
     *
     * @param options An audio-extraction request (media -> audio file).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static extractAudioSync(options: ExtractAudioOptions): void;
    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * Synchronous variant of `extractAudio`.
     *
     * @param options An audio-extraction request (media -> audio file).
     *
     * @returns The audio track was extracted to the requested output path
     */
    static extractAudioSync(...args: unknown[]): void {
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
        syncBridgeCall(this.configuration, 'Media.extractAudio', ExtractAudioRequestToJSON(options), OkResultFromJSON);
    }

    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     *
     * @returns The extracted frame count
     */
    static async extractFrames(input: string, outputDir: string): Promise<FrameResult>;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param options The remaining options (`count`, `end`, `ffmpegPath`, `fps`, `height`, `pixelFormat`, `start`, `width`).
     *
     * @returns The extracted frame count
     */
    static async extractFrames(input: string, outputDir: string, options?: Omit<ExtractFramesOptions, 'input' | 'outputDir'>): Promise<FrameResult>;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param options A frame-extraction request (video -> image sequence).
     *
     * @returns The extracted frame count
     */
    static async extractFrames(options: ExtractFramesOptions): Promise<FrameResult>;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param options A frame-extraction request (video -> image sequence).
     *
     * @returns The extracted frame count
     */
    static async extractFrames(...args: unknown[]): Promise<FrameResult> {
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
     * Extract image frames from a video file and return the frame count.
     *
     * Synchronous variant of `extractFrames`.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     *
     * @returns The extracted frame count
     */
    static extractFramesSync(input: string, outputDir: string): FrameResult;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * Synchronous variant of `extractFrames`.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param options The remaining options (`count`, `end`, `ffmpegPath`, `fps`, `height`, `pixelFormat`, `start`, `width`).
     *
     * @returns The extracted frame count
     */
    static extractFramesSync(input: string, outputDir: string, options?: Omit<ExtractFramesOptions, 'input' | 'outputDir'>): FrameResult;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * Synchronous variant of `extractFrames`.
     *
     * @param options A frame-extraction request (video -> image sequence).
     *
     * @returns The extracted frame count
     */
    static extractFramesSync(options: ExtractFramesOptions): FrameResult;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * Synchronous variant of `extractFrames`.
     *
     * @param options A frame-extraction request (video -> image sequence).
     *
     * @returns The extracted frame count
     */
    static extractFramesSync(...args: unknown[]): FrameResult {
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
        return syncBridgeCall(this.configuration, 'Media.extractFrames', ExtractFramesRequestToJSON(options), FrameResultFromJSON);
    }

    /**
     * Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.
     *
     * @returns The executables found
     */
    static async findTools(): Promise<ResolvedMediaTools> {
        return new MediaAPI(this.configuration).findTools();
    }

    /**
     * Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.
     *
     * Synchronous variant of `findTools`.
     *
     * @returns The executables found
     */
    static findToolsSync(): ResolvedMediaTools {
        return syncBridgeCall(this.configuration, 'Media.findTools', {}, ResolvedMediaToolsFromJSON);
    }

    /**
     * Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).
     *
     * @param path The media file to read.
     *
     * @returns The media metadata
     */
    static async info(path: string): Promise<MediaInfo>;
    /**
     * Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).
     *
     * @param path The media file to read.
     * @param options The remaining options (`ffprobePath`).
     *
     * @returns The media metadata
     */
    static async info(path: string, options?: Omit<MediaInfoOptions, 'path'>): Promise<MediaInfo>;
    /**
     * Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).
     *
     * @param options A media probe request (`Media.info`).
     *
     * @returns The media metadata
     */
    static async info(options: MediaInfoOptions): Promise<MediaInfo>;
    /**
     * Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).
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
    static async resetTools(): Promise<MediaTools> {
        return new MediaAPI(this.configuration).resetTools();
    }

    /**
     * Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.
     *
     * Synchronous variant of `resetTools`.
     *
     * @returns The executables now set (none)
     */
    static resetToolsSync(): MediaTools {
        return syncBridgeCall(this.configuration, 'Media.resetTools', {}, MediaToolsFromJSON);
    }

    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @returns The executables now set
     */
    static async setTools(): Promise<MediaTools>;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param ffmpeg The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     *
     * @returns The executables now set
     */
    static async setTools(ffmpeg: string | null): Promise<MediaTools>;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param ffmpeg The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     * @param options The remaining options (`ffprobe`).
     *
     * @returns The executables now set
     */
    static async setTools(ffmpeg: string | null, options?: Omit<MediaSetToolsOptions, 'ffmpeg'>): Promise<MediaTools>;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param options A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
     *
     * @returns The executables now set
     */
    static async setTools(options: MediaSetToolsOptions): Promise<MediaTools>;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param options A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
     *
     * @returns The executables now set
     */
    static async setTools(...args: unknown[]): Promise<MediaTools> {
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
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * Synchronous variant of `setTools`.
     *
     * @returns The executables now set
     */
    static setToolsSync(): MediaTools;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * Synchronous variant of `setTools`.
     *
     * @param ffmpeg The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     *
     * @returns The executables now set
     */
    static setToolsSync(ffmpeg: string | null): MediaTools;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * Synchronous variant of `setTools`.
     *
     * @param ffmpeg The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     * @param options The remaining options (`ffprobe`).
     *
     * @returns The executables now set
     */
    static setToolsSync(ffmpeg: string | null, options?: Omit<MediaSetToolsOptions, 'ffmpeg'>): MediaTools;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * Synchronous variant of `setTools`.
     *
     * @param options A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
     *
     * @returns The executables now set
     */
    static setToolsSync(options: MediaSetToolsOptions): MediaTools;
    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * Synchronous variant of `setTools`.
     *
     * @param options A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
     *
     * @returns The executables now set
     */
    static setToolsSync(...args: unknown[]): MediaTools {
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
        return syncBridgeCall(this.configuration, 'Media.setTools', MediaSetToolsRequestToJSON(options), MediaToolsFromJSON);
    }

    /**
     * Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).
     *
     * @returns The executables set for the process
     */
    static async tools(): Promise<MediaTools> {
        return new MediaAPI(this.configuration).tools();
    }

    /**
     * Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).
     *
     * Synchronous variant of `tools`.
     *
     * @returns The executables set for the process
     */
    static toolsSync(): MediaTools {
        return syncBridgeCall(this.configuration, 'Media.tools', {}, MediaToolsFromJSON);
    }
}
