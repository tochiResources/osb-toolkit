import type { Configuration } from '../../../runtime';
import { MediaAPI } from '../../../api/media/MediaAPI';
import type { FrameResult } from '../../../models/api/media/FrameResult';
import type { MediaInfo } from '../../../models/media/MediaInfo';
import type { PixelFormat } from '../../../models/media/PixelFormat';
import type { VideoCodec } from '../../../models/media/VideoCodec';
import type { EncodeVideoOptions, ExtractAudioOptions, ExtractFramesOptions, PathOptions, StoryboardVideoOptions } from '../../options';
import { isEncodeVideoOptions, isExtractAudioOptions, isExtractFramesOptions, isPathOptions, isStoryboardVideoOptions } from '../../options';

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
     * @param options The remaining options (`pixelFormat`).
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
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output video path.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboardVideo(text: string, resourceDir: string, output: string, width: number, height: number): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output video path.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options The remaining options (`audioPath`, `crf`, `end`, `fps`, `pixelFormat`, `resolutionX`, `resolutionY`, `start`).
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboardVideo(text: string, resourceDir: string, output: string, width: number, height: number, options?: Omit<StoryboardVideoOptions, 'text' | 'resourceDir' | 'output' | 'width' | 'height'>): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboardVideo(options: StoryboardVideoOptions): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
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
            : (() => {
                  throw new TypeError(`extractAudio: unsupported arguments`);
              })();
        await new MediaAPI(this.configuration).extractAudio(options);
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
     * @param options The remaining options (`count`, `end`, `fps`, `height`, `pixelFormat`, `start`, `width`).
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
     * Read a media file's container, stream and duration metadata.
     *
     * @param path The input file path.
     *
     * @returns The media metadata
     */
    static async info(path: string): Promise<MediaInfo>;
    /**
     * Read a media file's container, stream and duration metadata.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The media metadata
     */
    static async info(options: PathOptions): Promise<MediaInfo>;
    /**
     * Read a media file's container, stream and duration metadata.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The media metadata
     */
    static async info(...args: unknown[]): Promise<MediaInfo> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`info: unsupported arguments`);
              })();
        return new MediaAPI(this.configuration).info(options);
    }
}
