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
    /// <param name="InputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="Fps">The frame rate.</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(string InputPattern, string Output, double Fps) =>
        EncodeVideo(new EncodeVideoOptions { InputPattern = InputPattern, Output = Output, Fps = Fps });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="InputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="Fps">The frame rate.</param>
    /// <param name="Codec">The video codec (default `libx264`).</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(string InputPattern, string Output, double Fps, Model.VideoCodec? Codec) =>
        EncodeVideo(new EncodeVideoOptions { InputPattern = InputPattern, Output = Output, Fps = Fps, Codec = Codec });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="InputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="Fps">The frame rate.</param>
    /// <param name="Codec">The video codec (default `libx264`).</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(string InputPattern, string Output, double Fps, Model.VideoCodec? Codec, int? Crf) =>
        EncodeVideo(new EncodeVideoOptions { InputPattern = InputPattern, Output = Output, Fps = Fps, Codec = Codec, Crf = Crf });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="InputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="Fps">The frame rate.</param>
    /// <param name="Codec">The video codec (default `libx264`).</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <param name="PixelFormat">The output pixel format (default `yuv420p`).</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(string InputPattern, string Output, double Fps, Model.VideoCodec? Codec, int? Crf, Model.PixelFormat? PixelFormat) =>
        EncodeVideo(new EncodeVideoOptions { InputPattern = InputPattern, Output = Output, Fps = Fps, Codec = Codec, Crf = Crf, PixelFormat = PixelFormat });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="options">An image-sequence encoding request (frames -&gt; video).</param>
    /// <returns>The encoded video's metadata</returns>
    public static Model.MediaInfo EncodeVideo(EncodeVideoOptions options) => Api.EncodeVideo(new Model.EncodeVideoRequest(options.Codec, options.Crf, options.Fps, options.InputPattern, options.Output, options.PixelFormat));

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width) =>
        ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <param name="AudioPath">An optional audio track to mux.</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath) =>
        ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <param name="AudioPath">An optional audio track to mux.</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf) =>
        ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <param name="AudioPath">An optional audio track to mux.</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <param name="End">The end time in seconds (defaults to the storyboard's duration).</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End) =>
        ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <param name="AudioPath">An optional audio track to mux.</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <param name="End">The end time in seconds (defaults to the storyboard's duration).</param>
    /// <param name="Fps">The frame rate (default `60`).</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps) =>
        ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <param name="AudioPath">An optional audio track to mux.</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <param name="End">The end time in seconds (defaults to the storyboard's duration).</param>
    /// <param name="Fps">The frame rate (default `60`).</param>
    /// <param name="PixelFormat">The output pixel format (default `yuv420p`).</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, Model.PixelFormat? PixelFormat) =>
        ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps, PixelFormat = PixelFormat });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <param name="AudioPath">An optional audio track to mux.</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <param name="End">The end time in seconds (defaults to the storyboard's duration).</param>
    /// <param name="Fps">The frame rate (default `60`).</param>
    /// <param name="PixelFormat">The output pixel format (default `yuv420p`).</param>
    /// <param name="ResolutionX">The storyboard playfield width (default `640`).</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, Model.PixelFormat? PixelFormat, double? ResolutionX) =>
        ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps, PixelFormat = PixelFormat, ResolutionX = ResolutionX });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <param name="AudioPath">An optional audio track to mux.</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <param name="End">The end time in seconds (defaults to the storyboard's duration).</param>
    /// <param name="Fps">The frame rate (default `60`).</param>
    /// <param name="PixelFormat">The output pixel format (default `yuv420p`).</param>
    /// <param name="ResolutionX">The storyboard playfield width (default `640`).</param>
    /// <param name="ResolutionY">The storyboard playfield height (default `480`).</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, Model.PixelFormat? PixelFormat, double? ResolutionX, double? ResolutionY) =>
        ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps, PixelFormat = PixelFormat, ResolutionX = ResolutionX, ResolutionY = ResolutionY });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <param name="AudioPath">An optional audio track to mux.</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <param name="End">The end time in seconds (defaults to the storyboard's duration).</param>
    /// <param name="Fps">The frame rate (default `60`).</param>
    /// <param name="PixelFormat">The output pixel format (default `yuv420p`).</param>
    /// <param name="ResolutionX">The storyboard playfield width (default `640`).</param>
    /// <param name="ResolutionY">The storyboard playfield height (default `480`).</param>
    /// <param name="Start">The start time in seconds.</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, Model.PixelFormat? PixelFormat, double? ResolutionX, double? ResolutionY, double? Start) =>
        ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps, PixelFormat = PixelFormat, ResolutionX = ResolutionX, ResolutionY = ResolutionY, Start = Start });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="options">A storyboard-to-video export request.</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboard(StoryboardVideoOptions options) => Api.ExportStoryboard(new Model.StoryboardVideoRequest(options.AudioPath, options.Crf, options.End, options.Fps, options.Height, options.Output, options.PixelFormat, options.ResolutionX, options.ResolutionY, options.ResourceDir, options.Start, options.Text, options.Width));

    /// <summary>
    /// Extract the audio track from a media file to the requested output path.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="Output">The output audio path (its extension selects the format).</param>
    public static void ExtractAudio(string Input, string Output) =>
        ExtractAudio(new ExtractAudioOptions { Input = Input, Output = Output });

    /// <summary>
    /// Extract the audio track from a media file to the requested output path.
    /// </summary>
    /// <param name="options">An audio-extraction request (media -&gt; audio file).</param>
    public static void ExtractAudio(ExtractAudioOptions options)
    {
        Api.ExtractAudio(new Model.ExtractAudioRequest(options.Input, options.Output));
    }

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string Input, string OutputDir) =>
        ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count) =>
        ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <param name="End">The end time in seconds (exclusive).</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End) =>
        ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <param name="End">The end time in seconds (exclusive).</param>
    /// <param name="Fps">The sampling rate (frames per second); defaults to the source rate.</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps) =>
        ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <param name="End">The end time in seconds (exclusive).</param>
    /// <param name="Fps">The sampling rate (frames per second); defaults to the source rate.</param>
    /// <param name="Height">Scale frames to this height.</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height) =>
        ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps, Height = Height });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <param name="End">The end time in seconds (exclusive).</param>
    /// <param name="Fps">The sampling rate (frames per second); defaults to the source rate.</param>
    /// <param name="Height">Scale frames to this height.</param>
    /// <param name="PixelFormat">The output pixel format (default `png` for frames).</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height, Model.PixelFormat? PixelFormat) =>
        ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps, Height = Height, PixelFormat = PixelFormat });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <param name="End">The end time in seconds (exclusive).</param>
    /// <param name="Fps">The sampling rate (frames per second); defaults to the source rate.</param>
    /// <param name="Height">Scale frames to this height.</param>
    /// <param name="PixelFormat">The output pixel format (default `png` for frames).</param>
    /// <param name="Start">The start time in seconds.</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height, Model.PixelFormat? PixelFormat, double? Start) =>
        ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps, Height = Height, PixelFormat = PixelFormat, Start = Start });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <param name="End">The end time in seconds (exclusive).</param>
    /// <param name="Fps">The sampling rate (frames per second); defaults to the source rate.</param>
    /// <param name="Height">Scale frames to this height.</param>
    /// <param name="PixelFormat">The output pixel format (default `png` for frames).</param>
    /// <param name="Start">The start time in seconds.</param>
    /// <param name="Width">Scale frames to this width.</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height, Model.PixelFormat? PixelFormat, double? Start, int? Width) =>
        ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps, Height = Height, PixelFormat = PixelFormat, Start = Start, Width = Width });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="options">A frame-extraction request (video -&gt; image sequence).</param>
    /// <returns>The extracted frame count</returns>
    public static Model.FrameResult ExtractFrames(ExtractFramesOptions options) => Api.ExtractFrames(new Model.ExtractFramesRequest(options.Count, options.End, options.Fps, options.Height, options.Input, options.OutputDir, options.PixelFormat, options.Start, options.Width));

    /// <summary>
    /// Read a media file's container, stream and duration metadata.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The media metadata</returns>
    public static Model.MediaInfo Info(string Path) =>
        Info(new PathOptions { Path = Path });

    /// <summary>
    /// Read a media file's container, stream and duration metadata.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The media metadata</returns>
    public static Model.MediaInfo Info(PathOptions options) => Api.Info(new Model.PathRequest(options.Path));
}
