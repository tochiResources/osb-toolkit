import type { Configuration } from '../../../../runtime';
import { MediaAPI } from '../../../../api/media/MediaAPI';
import type { FrameResult } from '../../../../models/api/media/FrameResult';
import type { MediaInfo } from '../../../../models/media/MediaInfo';
import type { PixelFormat } from '../../../../models/media/PixelFormat';
import type { VideoCodec } from '../../../../models/media/VideoCodec';
import type { EncodeVideoOptions, ExtractAudioOptions, ExtractFramesOptions, PathOptions, StoryboardVideoOptions } from '../../../options';
import { isEncodeVideoOptions, isExtractAudioOptions, isExtractFramesOptions, isPathOptions, isStoryboardVideoOptions } from '../../../options';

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
     * @param pixelFormat The output pixel format (default `yuv420p`).
     *
     * @returns The encoded video's metadata
     */
    static async encodeVideo(inputPattern: string, output: string, fps: number, codec: VideoCodec | null, crf: number | null, pixelFormat: PixelFormat | null): Promise<MediaInfo>;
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
    static async encodeVideo(optionsOrInputPattern?: EncodeVideoOptions | string, output?: string, fps?: number, codec?: VideoCodec | null, crf?: number | null, pixelFormat?: PixelFormat | null): Promise<MediaInfo> {
        const options: EncodeVideoOptions = isEncodeVideoOptions(optionsOrInputPattern)
            ? optionsOrInputPattern
            : ({ inputPattern: optionsOrInputPattern, output: output, fps: fps, codec: codec, crf: crf, pixelFormat: pixelFormat } as EncodeVideoOptions);
        return new MediaAPI(this.configuration).encodeVideo(options);
    }

    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     * @param audioPath An optional audio track to mux.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     * @param audioPath An optional audio track to mux.
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     * @param audioPath An optional audio track to mux.
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     * @param end The end time in seconds (defaults to the storyboard's duration).
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     * @param audioPath An optional audio track to mux.
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     * @param end The end time in seconds (defaults to the storyboard's duration).
     * @param fps The frame rate (default `60`).
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     * @param audioPath An optional audio track to mux.
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     * @param end The end time in seconds (defaults to the storyboard's duration).
     * @param fps The frame rate (default `60`).
     * @param pixelFormat The output pixel format (default `yuv420p`).
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null, pixelFormat: PixelFormat | null): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     * @param audioPath An optional audio track to mux.
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     * @param end The end time in seconds (defaults to the storyboard's duration).
     * @param fps The frame rate (default `60`).
     * @param pixelFormat The output pixel format (default `yuv420p`).
     * @param resolutionX The storyboard playfield width (default `640`).
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null, pixelFormat: PixelFormat | null, resolutionX: number | null): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     * @param audioPath An optional audio track to mux.
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     * @param end The end time in seconds (defaults to the storyboard's duration).
     * @param fps The frame rate (default `60`).
     * @param pixelFormat The output pixel format (default `yuv420p`).
     * @param resolutionX The storyboard playfield width (default `640`).
     * @param resolutionY The storyboard playfield height (default `480`).
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null, pixelFormat: PixelFormat | null, resolutionX: number | null, resolutionY: number | null): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     * @param audioPath An optional audio track to mux.
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     * @param end The end time in seconds (defaults to the storyboard's duration).
     * @param fps The frame rate (default `60`).
     * @param pixelFormat The output pixel format (default `yuv420p`).
     * @param resolutionX The storyboard playfield width (default `640`).
     * @param resolutionY The storyboard playfield height (default `480`).
     * @param start The start time in seconds.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(height: number, output: string, resourceDir: string, text: string, width: number, audioPath: string | null, crf: number | null, end: number | null, fps: number | null, pixelFormat: PixelFormat | null, resolutionX: number | null, resolutionY: number | null, start: number | null): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(options: StoryboardVideoOptions): Promise<MediaInfo>;
    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param options A storyboard-to-video export request.
     *
     * @returns The exported video's metadata
     */
    static async exportStoryboard(optionsOrHeight?: StoryboardVideoOptions | number, output?: string, resourceDir?: string, text?: string, width?: number, audioPath?: string | null, crf?: number | null, end?: number | null, fps?: number | null, pixelFormat?: PixelFormat | null, resolutionX?: number | null, resolutionY?: number | null, start?: number | null): Promise<MediaInfo> {
        const options: StoryboardVideoOptions = isStoryboardVideoOptions(optionsOrHeight)
            ? optionsOrHeight
            : ({ height: optionsOrHeight, output: output, resourceDir: resourceDir, text: text, width: width, audioPath: audioPath, crf: crf, end: end, fps: fps, pixelFormat: pixelFormat, resolutionX: resolutionX, resolutionY: resolutionY, start: start } as StoryboardVideoOptions);
        return new MediaAPI(this.configuration).exportStoryboard(options);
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
    static async extractAudio(optionsOrInput?: ExtractAudioOptions | string, output?: string): Promise<void> {
        const options: ExtractAudioOptions = isExtractAudioOptions(optionsOrInput)
            ? optionsOrInput
            : ({ input: optionsOrInput, output: output } as ExtractAudioOptions);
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
     * @param count The maximum number of frames to extract.
     *
     * @returns The extracted frame count
     */
    static async extractFrames(input: string, outputDir: string, count: number | null): Promise<FrameResult>;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param count The maximum number of frames to extract.
     * @param end The end time in seconds (exclusive).
     *
     * @returns The extracted frame count
     */
    static async extractFrames(input: string, outputDir: string, count: number | null, end: number | null): Promise<FrameResult>;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param count The maximum number of frames to extract.
     * @param end The end time in seconds (exclusive).
     * @param fps The sampling rate (frames per second); defaults to the source rate.
     *
     * @returns The extracted frame count
     */
    static async extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null): Promise<FrameResult>;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param count The maximum number of frames to extract.
     * @param end The end time in seconds (exclusive).
     * @param fps The sampling rate (frames per second); defaults to the source rate.
     * @param height Scale frames to this height.
     *
     * @returns The extracted frame count
     */
    static async extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null, height: number | null): Promise<FrameResult>;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param count The maximum number of frames to extract.
     * @param end The end time in seconds (exclusive).
     * @param fps The sampling rate (frames per second); defaults to the source rate.
     * @param height Scale frames to this height.
     * @param pixelFormat The output pixel format (default `png` for frames).
     *
     * @returns The extracted frame count
     */
    static async extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null, height: number | null, pixelFormat: PixelFormat | null): Promise<FrameResult>;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param count The maximum number of frames to extract.
     * @param end The end time in seconds (exclusive).
     * @param fps The sampling rate (frames per second); defaults to the source rate.
     * @param height Scale frames to this height.
     * @param pixelFormat The output pixel format (default `png` for frames).
     * @param start The start time in seconds.
     *
     * @returns The extracted frame count
     */
    static async extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null, height: number | null, pixelFormat: PixelFormat | null, start: number | null): Promise<FrameResult>;
    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param count The maximum number of frames to extract.
     * @param end The end time in seconds (exclusive).
     * @param fps The sampling rate (frames per second); defaults to the source rate.
     * @param height Scale frames to this height.
     * @param pixelFormat The output pixel format (default `png` for frames).
     * @param start The start time in seconds.
     * @param width Scale frames to this width.
     *
     * @returns The extracted frame count
     */
    static async extractFrames(input: string, outputDir: string, count: number | null, end: number | null, fps: number | null, height: number | null, pixelFormat: PixelFormat | null, start: number | null, width: number | null): Promise<FrameResult>;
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
    static async extractFrames(optionsOrInput?: ExtractFramesOptions | string, outputDir?: string, count?: number | null, end?: number | null, fps?: number | null, height?: number | null, pixelFormat?: PixelFormat | null, start?: number | null, width?: number | null): Promise<FrameResult> {
        const options: ExtractFramesOptions = isExtractFramesOptions(optionsOrInput)
            ? optionsOrInput
            : ({ input: optionsOrInput, outputDir: outputDir, count: count, end: end, fps: fps, height: height, pixelFormat: pixelFormat, start: start, width: width } as ExtractFramesOptions);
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
    static async info(optionsOrPath?: PathOptions | string): Promise<MediaInfo> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return new MediaAPI(this.configuration).info(options);
    }
}
