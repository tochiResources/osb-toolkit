package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.MediaAPI;
import moe.tochi.osbtk.model.EncodeVideoRequest;
import moe.tochi.osbtk.model.ExtractAudioRequest;
import moe.tochi.osbtk.model.ExtractFramesRequest;
import moe.tochi.osbtk.model.FrameResult;
import moe.tochi.osbtk.model.MediaInfo;
import moe.tochi.osbtk.model.PathRequest;
import moe.tochi.osbtk.model.StoryboardVideoRequest;
import moe.tochi.osbtk.client.EncodeVideoOptions;
import moe.tochi.osbtk.client.ExtractAudioOptions;
import moe.tochi.osbtk.client.ExtractFramesOptions;
import moe.tochi.osbtk.client.PathOptions;
import moe.tochi.osbtk.client.StoryboardVideoOptions;
import java.util.List;

/**
 * The abstract OsbClient `Media` base client.
 */
public abstract class Media implements AutoCloseable {
    private final MediaAPI api;

    /**
     * Creates a Media base client.
     *
     * @param api the Media API
     */
    protected Media(MediaAPI api) {
        this.api = api;
    }

    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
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
    public moe.tochi.osbtk.model.MediaInfo encodeVideo(String inputPattern, String output, Double fps) throws ApiException {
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
    public moe.tochi.osbtk.model.MediaInfo encodeVideo(String inputPattern, String output, Double fps, String codec) throws ApiException {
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
    public moe.tochi.osbtk.model.MediaInfo encodeVideo(String inputPattern, String output, Double fps, String codec, Integer crf) throws ApiException {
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
     * @param pixelFormat The output pixel format (default `yuv420p`).
     *
     * @return The encoded video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo encodeVideo(String inputPattern, String output, Double fps, String codec, Integer crf, String pixelFormat) throws ApiException {
        return encodeVideo(EncodeVideoOptions.builder().inputPattern(inputPattern).output(output).fps(fps).codec(codec).crf(crf).pixelFormat(pixelFormat).build());
    }

    /**
     * Encode an image sequence into a video file and return its media metadata.
     *
     * @param options An image-sequence encoding request (frames -> video).
     *
     * @return The encoded video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo encodeVideo(EncodeVideoOptions options) throws ApiException {
        return api.encodeVideo(new EncodeVideoRequest()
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
     * @param height The output height in pixels.
     * @param output The output video path.
     * @param resourceDir The directory textures are resolved against.
     * @param text The `.osb` storyboard text.
     * @param width The output width in pixels.
     *
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(Integer height, String output, String resourceDir, String text, Integer width) throws ApiException {
        return exportStoryboard(StoryboardVideoOptions.builder().height(height).output(output).resourceDir(resourceDir).text(text).width(width).build());
    }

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
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(Integer height, String output, String resourceDir, String text, Integer width, String audioPath) throws ApiException {
        return exportStoryboard(StoryboardVideoOptions.builder().height(height).output(output).resourceDir(resourceDir).text(text).width(width).audioPath(audioPath).build());
    }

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
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(Integer height, String output, String resourceDir, String text, Integer width, String audioPath, Integer crf) throws ApiException {
        return exportStoryboard(StoryboardVideoOptions.builder().height(height).output(output).resourceDir(resourceDir).text(text).width(width).audioPath(audioPath).crf(crf).build());
    }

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
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(Integer height, String output, String resourceDir, String text, Integer width, String audioPath, Integer crf, Double end) throws ApiException {
        return exportStoryboard(StoryboardVideoOptions.builder().height(height).output(output).resourceDir(resourceDir).text(text).width(width).audioPath(audioPath).crf(crf).end(end).build());
    }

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
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(Integer height, String output, String resourceDir, String text, Integer width, String audioPath, Integer crf, Double end, Double fps) throws ApiException {
        return exportStoryboard(StoryboardVideoOptions.builder().height(height).output(output).resourceDir(resourceDir).text(text).width(width).audioPath(audioPath).crf(crf).end(end).fps(fps).build());
    }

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
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(Integer height, String output, String resourceDir, String text, Integer width, String audioPath, Integer crf, Double end, Double fps, String pixelFormat) throws ApiException {
        return exportStoryboard(StoryboardVideoOptions.builder().height(height).output(output).resourceDir(resourceDir).text(text).width(width).audioPath(audioPath).crf(crf).end(end).fps(fps).pixelFormat(pixelFormat).build());
    }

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
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(Integer height, String output, String resourceDir, String text, Integer width, String audioPath, Integer crf, Double end, Double fps, String pixelFormat, Double resolutionX) throws ApiException {
        return exportStoryboard(StoryboardVideoOptions.builder().height(height).output(output).resourceDir(resourceDir).text(text).width(width).audioPath(audioPath).crf(crf).end(end).fps(fps).pixelFormat(pixelFormat).resolutionX(resolutionX).build());
    }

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
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(Integer height, String output, String resourceDir, String text, Integer width, String audioPath, Integer crf, Double end, Double fps, String pixelFormat, Double resolutionX, Double resolutionY) throws ApiException {
        return exportStoryboard(StoryboardVideoOptions.builder().height(height).output(output).resourceDir(resourceDir).text(text).width(width).audioPath(audioPath).crf(crf).end(end).fps(fps).pixelFormat(pixelFormat).resolutionX(resolutionX).resolutionY(resolutionY).build());
    }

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
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(Integer height, String output, String resourceDir, String text, Integer width, String audioPath, Integer crf, Double end, Double fps, String pixelFormat, Double resolutionX, Double resolutionY, Double start) throws ApiException {
        return exportStoryboard(StoryboardVideoOptions.builder().height(height).output(output).resourceDir(resourceDir).text(text).width(width).audioPath(audioPath).crf(crf).end(end).fps(fps).pixelFormat(pixelFormat).resolutionX(resolutionX).resolutionY(resolutionY).start(start).build());
    }

    /**
     * Render storyboard text or a model into a video file and return its media metadata.
     *
     * @param options A storyboard-to-video export request.
     *
     * @return The exported video's metadata
     */
    public moe.tochi.osbtk.model.MediaInfo exportStoryboard(StoryboardVideoOptions options) throws ApiException {
        return api.exportStoryboard(new StoryboardVideoRequest()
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
    public void extractAudio(String input, String output) throws ApiException {
        extractAudio(ExtractAudioOptions.builder().input(input).output(output).build());
    }

    /**
     * Extract the audio track from a media file to the requested output path.
     *
     * @param options An audio-extraction request (media -> audio file).
     */
    public void extractAudio(ExtractAudioOptions options) throws ApiException {
        api.extractAudio(new ExtractAudioRequest()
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
    public moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir) throws ApiException {
        return extractFrames(ExtractFramesOptions.builder().input(input).outputDir(outputDir).build());
    }

    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param count The maximum number of frames to extract.
     *
     * @return The extracted frame count
     */
    public moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir, Integer count) throws ApiException {
        return extractFrames(ExtractFramesOptions.builder().input(input).outputDir(outputDir).count(count).build());
    }

    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param count The maximum number of frames to extract.
     * @param end The end time in seconds (exclusive).
     *
     * @return The extracted frame count
     */
    public moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir, Integer count, Double end) throws ApiException {
        return extractFrames(ExtractFramesOptions.builder().input(input).outputDir(outputDir).count(count).end(end).build());
    }

    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param input The input media path.
     * @param outputDir The directory to write frames into.
     * @param count The maximum number of frames to extract.
     * @param end The end time in seconds (exclusive).
     * @param fps The sampling rate (frames per second); defaults to the source rate.
     *
     * @return The extracted frame count
     */
    public moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir, Integer count, Double end, Double fps) throws ApiException {
        return extractFrames(ExtractFramesOptions.builder().input(input).outputDir(outputDir).count(count).end(end).fps(fps).build());
    }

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
     * @return The extracted frame count
     */
    public moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir, Integer count, Double end, Double fps, Integer height) throws ApiException {
        return extractFrames(ExtractFramesOptions.builder().input(input).outputDir(outputDir).count(count).end(end).fps(fps).height(height).build());
    }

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
     * @return The extracted frame count
     */
    public moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir, Integer count, Double end, Double fps, Integer height, String pixelFormat) throws ApiException {
        return extractFrames(ExtractFramesOptions.builder().input(input).outputDir(outputDir).count(count).end(end).fps(fps).height(height).pixelFormat(pixelFormat).build());
    }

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
     * @return The extracted frame count
     */
    public moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir, Integer count, Double end, Double fps, Integer height, String pixelFormat, Double start) throws ApiException {
        return extractFrames(ExtractFramesOptions.builder().input(input).outputDir(outputDir).count(count).end(end).fps(fps).height(height).pixelFormat(pixelFormat).start(start).build());
    }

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
     * @return The extracted frame count
     */
    public moe.tochi.osbtk.model.FrameResult extractFrames(String input, String outputDir, Integer count, Double end, Double fps, Integer height, String pixelFormat, Double start, Integer width) throws ApiException {
        return extractFrames(ExtractFramesOptions.builder().input(input).outputDir(outputDir).count(count).end(end).fps(fps).height(height).pixelFormat(pixelFormat).start(start).width(width).build());
    }

    /**
     * Extract image frames from a video file and return the frame count.
     *
     * @param options A frame-extraction request (video -> image sequence).
     *
     * @return The extracted frame count
     */
    public moe.tochi.osbtk.model.FrameResult extractFrames(ExtractFramesOptions options) throws ApiException {
        return api.extractFrames(new ExtractFramesRequest()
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
    public moe.tochi.osbtk.model.MediaInfo info(String path) throws ApiException {
        return info(PathOptions.builder().path(path).build());
    }

    /**
     * Read a media file's container, stream and duration metadata.
     *
     * @param options A request carrying a single file path.
     *
     * @return The media metadata
     */
    public moe.tochi.osbtk.model.MediaInfo info(PathOptions options) throws ApiException {
        return api.info(new PathRequest()
            .path(options.path));
    }
}
