package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.MediaAPI;
import moe.tochi.osbtk.model.AudioCodec;
import moe.tochi.osbtk.model.EncodeVideoRequest;
import moe.tochi.osbtk.model.ExtractAudioRequest;
import moe.tochi.osbtk.model.ExtractFramesRequest;
import moe.tochi.osbtk.model.FrameResult;
import moe.tochi.osbtk.model.MediaInfo;
import moe.tochi.osbtk.model.MediaInfoRequest;
import moe.tochi.osbtk.model.MediaSetToolsRequest;
import moe.tochi.osbtk.model.MediaTools;
import moe.tochi.osbtk.model.PixelFormat;
import moe.tochi.osbtk.model.ResolvedMediaTools;
import moe.tochi.osbtk.model.StoryboardVideoRequest;
import moe.tochi.osbtk.model.VideoCodec;
import moe.tochi.osbtk.model.VideoPreset;
import moe.tochi.osbtk.client.EncodeVideoOptions;
import moe.tochi.osbtk.client.ExtractAudioOptions;
import moe.tochi.osbtk.client.ExtractFramesOptions;
import moe.tochi.osbtk.client.MediaInfoOptions;
import moe.tochi.osbtk.client.MediaSetToolsOptions;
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
            .ffmpegPath(options.ffmpegPath)
            .ffprobePath(options.ffprobePath)
            .fps(options.fps)
            .inputPattern(options.inputPattern)
            .output(options.output)
            .pixelFormat(options.pixelFormat));
    }

    /**
     * Render storyboard text into a video file and return its media metadata. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`).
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
     * Render storyboard text into a video file and return its media metadata. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`).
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
     * Render storyboard text into a video file and return its media metadata. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Native SDKs (and the JavaScript SDK on Node) pipe the frames into the system `ffmpeg`; the JavaScript SDK in the browser encodes them with WebCodecs through Mediabunny (`.mp4`, `.mov`, `.webm` or `.mkv`).
     *
     * @param options A storyboard-to-video export request.
     *
     * @return The exported video's metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo exportStoryboardVideo(StoryboardVideoOptions options) throws ApiException {
        return new MediaAPI(configuration()).exportStoryboardVideo(new StoryboardVideoRequest()
            .audioBitrate(options.audioBitrate)
            .audioCodec(options.audioCodec)
            .audioPath(options.audioPath)
            .codec(options.codec)
            .crf(options.crf)
            .end(options.end)
            .ffmpegPath(options.ffmpegPath)
            .ffprobePath(options.ffprobePath)
            .fps(options.fps)
            .height(options.height)
            .output(options.output)
            .pixelFormat(options.pixelFormat)
            .preset(options.preset)
            .resolutionX(options.resolutionX)
            .resolutionY(options.resolutionY)
            .resourceDir(options.resourceDir)
            .start(options.start)
            .text(options.text)
            .videoBitrate(options.videoBitrate)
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
     * @param input The input media path.
     * @param output The output audio path (its extension selects the format).
     * @param options A builder holding the remaining options; the positional values above take precedence.
     */
    public static void extractAudio(String input, String output, ExtractAudioOptions.Builder options) throws ApiException {
        extractAudio(options.input(input).output(output).build());
    }

    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param options An audio-extraction request (media -> audio file).
     */
    public static void extractAudio(ExtractAudioOptions options) throws ApiException {
        new MediaAPI(configuration()).extractAudio(new ExtractAudioRequest()
            .ffmpegPath(options.ffmpegPath)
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
            .ffmpegPath(options.ffmpegPath)
            .fps(options.fps)
            .height(options.height)
            .input(options.input)
            .outputDir(options.outputDir)
            .pixelFormat(options.pixelFormat)
            .start(options.start)
            .width(options.width));
    }

    /**
     * Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.
     *
     * @return The executables found
     */
    public static moe.tochi.osbtk.model.ResolvedMediaTools findTools() throws ApiException {
        return new MediaAPI(configuration()).findTools();
    }

    /**
     * Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).
     *
     * @param path The media file to read.
     *
     * @return The media metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo info(String path) throws ApiException {
        return info(MediaInfoOptions.builder().path(path).build());
    }

    /**
     * Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).
     *
     * @param path The media file to read.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The media metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo info(String path, MediaInfoOptions.Builder options) throws ApiException {
        return info(options.path(path).build());
    }

    /**
     * Read a media file's container, stream and duration metadata (with `ffprobe` natively, Mediabunny in the browser).
     *
     * @param options A media probe request (`Media.info`).
     *
     * @return The media metadata
     */
    public static moe.tochi.osbtk.model.MediaInfo info(MediaInfoOptions options) throws ApiException {
        return new MediaAPI(configuration()).info(new MediaInfoRequest()
            .ffprobePath(options.ffprobePath)
            .path(options.path));
    }

    /**
     * Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.
     *
     * @return The executables now set (none)
     */
    public static moe.tochi.osbtk.model.MediaTools resetTools() throws ApiException {
        return new MediaAPI(configuration()).resetTools();
    }

    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @return The executables now set
     */
    public static moe.tochi.osbtk.model.MediaTools setTools() throws ApiException {
        return setTools(MediaSetToolsOptions.builder().build());
    }

    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param ffmpeg The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     *
     * @return The executables now set
     */
    public static moe.tochi.osbtk.model.MediaTools setTools(String ffmpeg) throws ApiException {
        return setTools(MediaSetToolsOptions.builder().ffmpeg(ffmpeg).build());
    }

    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param ffmpeg The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The executables now set
     */
    public static moe.tochi.osbtk.model.MediaTools setTools(String ffmpeg, MediaSetToolsOptions.Builder options) throws ApiException {
        return setTools(options.ffmpeg(ffmpeg).build());
    }

    /**
     * Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
     *
     * @param options A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
     *
     * @return The executables now set
     */
    public static moe.tochi.osbtk.model.MediaTools setTools(MediaSetToolsOptions options) throws ApiException {
        return new MediaAPI(configuration()).setTools(new MediaSetToolsRequest()
            .ffmpeg(options.ffmpeg)
            .ffprobe(options.ffprobe));
    }

    /**
     * Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).
     *
     * @return The executables set for the process
     */
    public static moe.tochi.osbtk.model.MediaTools tools() throws ApiException {
        return new MediaAPI(configuration()).tools();
    }
}
