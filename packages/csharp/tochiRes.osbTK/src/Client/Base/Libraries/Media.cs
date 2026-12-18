#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract stateless OsbClient `Media` base client.
/// </summary>
public abstract class Media
{
    /// <summary>The shared stateless native bridge configuration.</summary>
    protected static Configuration Configuration => ClientSessions.StatelessConfiguration;

    /// <summary>The generated `Media` API client bound to the stateless native bridge.</summary>
    protected static MediaAPI Api =>
        new MediaAPI(ClientSessions.StatelessTransport, ClientSessions.StatelessTransport, Configuration);

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="inputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="output">The output video path.</param>
    /// <param name="fps">The frame rate.</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(string inputPattern, string output, double fps) =>
        EncodeVideo(new EncodeVideoOptions { InputPattern = inputPattern, Output = output, Fps = fps });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="inputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="output">The output video path.</param>
    /// <param name="fps">The frame rate.</param>
    /// <param name="codec">The video codec (default `libx264`).</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(string inputPattern, string output, double fps, Model.VideoCodec? codec) =>
        EncodeVideo(new EncodeVideoOptions { InputPattern = inputPattern, Output = output, Fps = fps, Codec = codec });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="inputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="output">The output video path.</param>
    /// <param name="fps">The frame rate.</param>
    /// <param name="codec">The video codec (default `libx264`).</param>
    /// <param name="crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(string inputPattern, string output, double fps, Model.VideoCodec? codec, int? crf) =>
        EncodeVideo(new EncodeVideoOptions { InputPattern = inputPattern, Output = output, Fps = fps, Codec = codec, Crf = crf });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="inputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="output">The output video path.</param>
    /// <param name="fps">The frame rate.</param>
    /// <param name="codec">The video codec (default `libx264`).</param>
    /// <param name="crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(string inputPattern, string output, double fps, Model.VideoCodec? codec, int? crf, EncodeVideoOptions options)
    {
        options.InputPattern = inputPattern;
        options.Output = output;
        options.Fps = fps;
        options.Codec = codec;
        options.Crf = crf;
        return EncodeVideo(options);
    }

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="options">An image-sequence encoding request (frames -&gt; video).</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(EncodeVideoOptions options) => Api.EncodeVideo(new Model.EncodeVideoRequest(codec: options.Codec, crf: options.Crf, fps: options.Fps, inputPattern: options.InputPattern, output: options.Output, pixelFormat: options.PixelFormat));

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="resourceDir">The directory textures are resolved against.</param>
    /// <param name="output">The output video path.</param>
    /// <param name="width">The output width in pixels.</param>
    /// <param name="height">The output height in pixels.</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboardVideo(string text, string resourceDir, string output, int width, int height) =>
        ExportStoryboardVideo(new StoryboardVideoOptions { Text = text, ResourceDir = resourceDir, Output = output, Width = width, Height = height });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="resourceDir">The directory textures are resolved against.</param>
    /// <param name="output">The output video path.</param>
    /// <param name="width">The output width in pixels.</param>
    /// <param name="height">The output height in pixels.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboardVideo(string text, string resourceDir, string output, int width, int height, StoryboardVideoOptions options)
    {
        options.Text = text;
        options.ResourceDir = resourceDir;
        options.Output = output;
        options.Width = width;
        options.Height = height;
        return ExportStoryboardVideo(options);
    }

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="options">A storyboard-to-video export request.</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboardVideo(StoryboardVideoOptions options) => Api.ExportStoryboardVideo(new Model.StoryboardVideoRequest(audioPath: options.AudioPath, crf: options.Crf, end: options.End, fps: options.Fps, height: options.Height, output: options.Output, pixelFormat: options.PixelFormat, resolutionX: options.ResolutionX, resolutionY: options.ResolutionY, resourceDir: options.ResourceDir, start: options.Start, text: options.Text, width: options.Width));

    /// <summary>
    /// Extract the audio track from a media file to the requested output path.
    /// </summary>
    /// <param name="input">The input media path.</param>
    /// <param name="output">The output audio path (its extension selects the format).</param>
    public static void ExtractAudio(string input, string output) =>
        ExtractAudio(new ExtractAudioOptions { Input = input, Output = output });

    /// <summary>
    /// Extract the audio track from a media file to the requested output path.
    /// </summary>
    /// <param name="options">An audio-extraction request (media -&gt; audio file).</param>
    public static void ExtractAudio(ExtractAudioOptions options)
    {
        Api.ExtractAudio(new Model.ExtractAudioRequest(input: options.Input, output: options.Output));
    }

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="input">The input media path.</param>
    /// <param name="outputDir">The directory to write frames into.</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string input, string outputDir) =>
        ExtractFrames(new ExtractFramesOptions { Input = input, OutputDir = outputDir });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="input">The input media path.</param>
    /// <param name="outputDir">The directory to write frames into.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string input, string outputDir, ExtractFramesOptions options)
    {
        options.Input = input;
        options.OutputDir = outputDir;
        return ExtractFrames(options);
    }

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="options">A frame-extraction request (video -&gt; image sequence).</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(ExtractFramesOptions options) => Api.ExtractFrames(new Model.ExtractFramesRequest(count: options.Count, end: options.End, fps: options.Fps, height: options.Height, input: options.Input, outputDir: options.OutputDir, pixelFormat: options.PixelFormat, start: options.Start, width: options.Width));

    /// <summary>
    /// Read a media file's container, stream and duration metadata.
    /// </summary>
    /// <param name="path">The input file path.</param>
    /// <returns>The media metadata</returns>
    public static Model.MediaInfo Info(string path) =>
        Info(new PathOptions { Path = path });

    /// <summary>
    /// Read a media file's container, stream and duration metadata.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The media metadata</returns>
    public static Model.MediaInfo Info(PathOptions options) => Api.Info(new Model.PathRequest(path: options.Path));
}
