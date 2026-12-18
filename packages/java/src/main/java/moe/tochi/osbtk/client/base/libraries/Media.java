package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.MediaAPI;
import moe.tochi.osbtk.model.EncodeVideoRequest;
import moe.tochi.osbtk.model.ExtractAudioRequest;
import moe.tochi.osbtk.model.ExtractFramesRequest;
import moe.tochi.osbtk.model.FrameResult;
import moe.tochi.osbtk.model.MediaInfo;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.model.PixelFormat;
import moe.tochi.osbtk.model.StoryboardVideoRequest;
import moe.tochi.osbtk.model.VideoCodec;
import moe.tochi.osbtk.client.EncodeVideoOptions;
import moe.tochi.osbtk.client.ExtractAudioOptions;
import moe.tochi.osbtk.client.ExtractFramesOptions;
import moe.tochi.osbtk.client.PathOptions;
import moe.tochi.osbtk.client.StoryboardVideoOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Media` base client.
 */
public abstract class Media {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     *
     * @return The encoded video's metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo encodeVideo(String inputPattern, String output, Double fps) throws ApiException {
        return encodeVideo(EncodeVideoOptions.builder().inputPattern(inputPattern).output(output).fps(fps).build());
    }

    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     * @param codec The video codec (default `libx264`).
     *
     * @return The encoded video's metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo encodeVideo(String inputPattern, String output, Double fps, VideoCodec codec) throws ApiException {
        return encodeVideo(EncodeVideoOptions.builder().inputPattern(inputPattern).output(output).fps(fps).codec(codec).build());
    }

    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     * @param codec The video codec (default `libx264`).
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     *
     * @return The encoded video's metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo encodeVideo(String inputPattern, String output, Double fps, VideoCodec codec, Integer crf) throws ApiException {
        return encodeVideo(EncodeVideoOptions.builder().inputPattern(inputPattern).output(output).fps(fps).codec(codec).crf(crf).build());
    }

    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param inputPattern The input filename pattern (e.g. `frames/frame_%04d.png`).
     * @param output The output video path.
     * @param fps The frame rate.
     * @param codec The video codec (default `libx264`).
     * @param crf The constant-rate-factor quality (`0`-`51`; lower is better).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The encoded video's metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo encodeVideo(String inputPattern, String output, Double fps, VideoCodec codec, Integer crf, EncodeVideoOptions.Builder options) throws ApiException {
        return encodeVideo(options.inputPattern(inputPattern).output(output).fps(fps).codec(codec).crf(crf).build());
    }

    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param options An image-sequence encoding request (frames -> video).
     *
     * @return The encoded video's metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo encodeVideo(EncodeVideoOptions options) throws ApiException {
        return new MediaAPI(configuration()).encodeVideo(new EncodeVideoRequest()
            .codec(options.codec)
            .crf(options.crf)
            .fps(options.fps)
            .inputPattern(options.inputPattern)
            .output(options.output)
            .pixelFormat(options.pixelFormat));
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
     * @return The exported video's metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo exportStoryboardVideo(String text, String resourceDir, String output, Integer width, Integer height) throws ApiException {
        return exportStoryboardVideo(StoryboardVideoOptions.builder().text(text).resourceDir(resourceDir).output(output).width(width).height(height).build());
    }

    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param text The `.osb` storyboard text.
     * @param resourceDir The directory textures are resolved against.
     * @param output The output video path.
     * @param width The output width in pixels.
     * @param height The output height in pixels.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The exported video's metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo exportStoryboardVideo(String text, String resourceDir, String output, Integer width, Integer height, StoryboardVideoOptions.Builder options) throws ApiException {
        return exportStoryboardVideo(options.text(text).resourceDir(resourceDir).output(output).width(width).height(height).build());
    }

    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param options A storyboard-to-video export request.
     *
     * @return The exported video's metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo exportStoryboardVideo(StoryboardVideoOptions options) throws ApiException {
        return new MediaAPI(configuration()).exportStoryboardVideo(new StoryboardVideoRequest()
            .audioPath(options.audioPath)
            .crf(options.crf)
            .end(options.end)
            .fps(options.fps)
            .height(options.height)
            .output(options.output)
            .pixelFormat(options.pixelFormat)
            .resolutionX(options.resolutionX)
            .resolutionY(options.resolutionY)
            .resourceDir(options.resourceDir)
            .start(options.start)
            .text(options.text)
            .width(options.width));
    }

    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param input The input media path.
     * @param output The output audio path (its extension selects the format).
     */
    public static void extractAudio(String input, String output) throws ApiException {
        extractAudio(ExtractAudioOptions.builder().input(input).output(output).build());
    }

    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param options An audio-extraction request (media -> audio file).
     */
    public static void extractAudio(ExtractAudioOptions options) throws ApiException {
        new MediaAPI(configuration()).extractAudio(new ExtractAudioRequest()
            .input(options.input)
            .output(options.output));
    }

    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     *
     * @return The extracted frame count
     */
    public static moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir) throws ApiException {
        return extractFrames(ExtractFramesOptions.builder().input(input).outputDir(outputDir).build());
    }

    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The extracted frame count
     */
    public static moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir, ExtractFramesOptions.Builder options) throws ApiException {
        return extractFrames(options.input(input).outputDir(outputDir).build());
    }

    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param options A frame-extraction request (video -> image sequence).
     *
     * @return The extracted frame count
     */
    public static moe.tochi.osbtk.model.FrameResult extractFrames(ExtractFramesOptions options) throws ApiException {
        return new MediaAPI(configuration()).extractFrames(new ExtractFramesRequest()
            .count(options.count)
            .end(options.end)
            .fps(options.fps)
            .height(options.height)
            .input(options.input)
            .outputDir(options.outputDir)
            .pixelFormat(options.pixelFormat)
            .start(options.start)
            .width(options.width));
    }

    /**
     * Read a media file's container, stream and duration metadata.
     *
     * @param path The input file path.
     *
     * @return The media metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo info(String path) throws ApiException {
        return info(PathOptions.builder().path(path).build());
    }

    /**
     * Read a media file's container, stream and duration metadata.
     *
     * @param options A request carrying a single file path.
     *
     * @return The media metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo info(PathOptions options) throws ApiException {
        return new MediaAPI(configuration()).info(new PathRequest()
            .path(options.path));
    }
}
