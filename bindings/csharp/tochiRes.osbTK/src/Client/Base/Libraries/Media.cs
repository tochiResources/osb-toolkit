#nullable disable
using System;
using tochiRes.osbTK.Api;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Model = tochiRes.osbTK.Model;


namespace tochiRes.osbTK.Client.Base.Libraries;

/// <summary>
/// The abstract OsbClient `Media` base client.
/// </summary>
public abstract class Media : IDisposable
{
    private readonly MediaAPI api;

    /// <summary>
    /// Creates a new abstract `Media` base client.
    /// </summary>
    protected Media(MediaAPI api)
    {
        this.api = api;
    }
    private IDisposable _clientLifetime;

    /// <summary>
    /// The client configuration used to construct child clients.
    /// </summary>
    protected Configuration ClientConfiguration { get; private set; }

    /// <summary>
    /// Whether <see cref="Dispose"/> has released this client's native bridge.
    /// </summary>
    public bool IsDisposed { get; private set; }

    /// <summary>
    /// Registers the bridge session owned by this client.
    /// </summary>
    protected void InitializeClient(Configuration configuration, IDisposable lifetime)
    {
        ClientConfiguration = configuration;
        _clientLifetime = lifetime;
    }

    /// <summary>
    /// Releases the client's native bridge.
    /// </summary>
    public void Dispose()
    {
        if (IsDisposed)
        {
            return;
        }
        IsDisposed = true;
        _clientLifetime?.Dispose();
        _clientLifetime = null!;
        GC.SuppressFinalize(this);
    }

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="InputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="Fps">The frame rate.</param>
    /// <returns>The encoded video's metadata</returns>
    public Model.MediaInfo EncodeVideo(string InputPattern, string Output, double Fps) =>
        this.EncodeVideo(new EncodeVideoOptions { InputPattern = InputPattern, Output = Output, Fps = Fps });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="InputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="Fps">The frame rate.</param>
    /// <param name="Codec">The video codec (default `libx264`).</param>
    /// <returns>The encoded video's metadata</returns>
    public Model.MediaInfo EncodeVideo(string InputPattern, string Output, double Fps, string Codec) =>
        this.EncodeVideo(new EncodeVideoOptions { InputPattern = InputPattern, Output = Output, Fps = Fps, Codec = Codec });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="InputPattern">The input filename pattern (e.g. `frames/frame_%04d.png`).</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="Fps">The frame rate.</param>
    /// <param name="Codec">The video codec (default `libx264`).</param>
    /// <param name="Crf">The constant-rate-factor quality (`0`-`51`; lower is better).</param>
    /// <returns>The encoded video's metadata</returns>
    public Model.MediaInfo EncodeVideo(string InputPattern, string Output, double Fps, string Codec, int? Crf) =>
        this.EncodeVideo(new EncodeVideoOptions { InputPattern = InputPattern, Output = Output, Fps = Fps, Codec = Codec, Crf = Crf });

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
    public Model.MediaInfo EncodeVideo(string InputPattern, string Output, double Fps, string Codec, int? Crf, string PixelFormat) =>
        this.EncodeVideo(new EncodeVideoOptions { InputPattern = InputPattern, Output = Output, Fps = Fps, Codec = Codec, Crf = Crf, PixelFormat = PixelFormat });

    /// <summary>
    /// Encode an image sequence into a video file and return its media metadata.
    /// </summary>
    /// <param name="options">An image-sequence encoding request (frames -&gt; video).</param>
    /// <returns>The encoded video's metadata</returns>
    public Model.MediaInfo EncodeVideo(EncodeVideoOptions options) => api.EncodeVideo(new Model.EncodeVideoRequest(options.Codec, options.Crf, options.Fps, options.InputPattern, options.Output, options.PixelFormat));

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="Height">The output height in pixels.</param>
    /// <param name="Output">The output video path.</param>
    /// <param name="ResourceDir">The directory textures are resolved against.</param>
    /// <param name="Text">The `.osb` storyboard text.</param>
    /// <param name="Width">The output width in pixels.</param>
    /// <returns>The exported video's metadata</returns>
    public Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width) =>
        this.ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width });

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
    public Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath) =>
        this.ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath });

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
    public Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf) =>
        this.ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf });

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
    public Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End) =>
        this.ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End });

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
    public Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps) =>
        this.ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps });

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
    public Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, string PixelFormat) =>
        this.ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps, PixelFormat = PixelFormat });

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
    public Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, string PixelFormat, double? ResolutionX) =>
        this.ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps, PixelFormat = PixelFormat, ResolutionX = ResolutionX });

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
    public Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, string PixelFormat, double? ResolutionX, double? ResolutionY) =>
        this.ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps, PixelFormat = PixelFormat, ResolutionX = ResolutionX, ResolutionY = ResolutionY });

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
    public Model.MediaInfo ExportStoryboard(int Height, string Output, string ResourceDir, string Text, int Width, string AudioPath, int? Crf, double? End, double? Fps, string PixelFormat, double? ResolutionX, double? ResolutionY, double? Start) =>
        this.ExportStoryboard(new StoryboardVideoOptions { Height = Height, Output = Output, ResourceDir = ResourceDir, Text = Text, Width = Width, AudioPath = AudioPath, Crf = Crf, End = End, Fps = Fps, PixelFormat = PixelFormat, ResolutionX = ResolutionX, ResolutionY = ResolutionY, Start = Start });

    /// <summary>
    /// Render storyboard text or a model into a video file and return its media metadata.
    /// </summary>
    /// <param name="options">A storyboard-to-video export request.</param>
    /// <returns>The exported video's metadata</returns>
    public Model.MediaInfo ExportStoryboard(StoryboardVideoOptions options) => api.ExportStoryboard(new Model.StoryboardVideoRequest(options.AudioPath, options.Crf, options.End, options.Fps, options.Height, options.Output, options.PixelFormat, options.ResolutionX, options.ResolutionY, options.ResourceDir, options.Start, options.Text, options.Width));

    /// <summary>
    /// Extract the audio track from a media file to the requested output path.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="Output">The output audio path (its extension selects the format).</param>
    public void ExtractAudio(string Input, string Output) =>
        this.ExtractAudio(new ExtractAudioOptions { Input = Input, Output = Output });

    /// <summary>
    /// Extract the audio track from a media file to the requested output path.
    /// </summary>
    /// <param name="options">An audio-extraction request (media -&gt; audio file).</param>
    public void ExtractAudio(ExtractAudioOptions options)
    {
        api.ExtractAudio(new Model.ExtractAudioRequest(options.Input, options.Output));
    }

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <returns>The extracted frame count</returns>
    public Model.FrameResult ExtractFrames(string Input, string OutputDir) =>
        this.ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <returns>The extracted frame count</returns>
    public Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count) =>
        this.ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <param name="End">The end time in seconds (exclusive).</param>
    /// <returns>The extracted frame count</returns>
    public Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End) =>
        this.ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="Input">The input media path.</param>
    /// <param name="OutputDir">The directory to write frames into.</param>
    /// <param name="Count">The maximum number of frames to extract.</param>
    /// <param name="End">The end time in seconds (exclusive).</param>
    /// <param name="Fps">The sampling rate (frames per second); defaults to the source rate.</param>
    /// <returns>The extracted frame count</returns>
    public Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps) =>
        this.ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps });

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
    public Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height) =>
        this.ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps, Height = Height });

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
    public Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height, string PixelFormat) =>
        this.ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps, Height = Height, PixelFormat = PixelFormat });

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
    public Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height, string PixelFormat, double? Start) =>
        this.ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps, Height = Height, PixelFormat = PixelFormat, Start = Start });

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
    public Model.FrameResult ExtractFrames(string Input, string OutputDir, int? Count, double? End, double? Fps, int? Height, string PixelFormat, double? Start, int? Width) =>
        this.ExtractFrames(new ExtractFramesOptions { Input = Input, OutputDir = OutputDir, Count = Count, End = End, Fps = Fps, Height = Height, PixelFormat = PixelFormat, Start = Start, Width = Width });

    /// <summary>
    /// Extract image frames from a video file and return the frame count.
    /// </summary>
    /// <param name="options">A frame-extraction request (video -&gt; image sequence).</param>
    /// <returns>The extracted frame count</returns>
    public Model.FrameResult ExtractFrames(ExtractFramesOptions options) => api.ExtractFrames(new Model.ExtractFramesRequest(options.Count, options.End, options.Fps, options.Height, options.Input, options.OutputDir, options.PixelFormat, options.Start, options.Width));

    /// <summary>
    /// Read a media file's container, stream and duration metadata.
    /// </summary>
    /// <param name="Path">The input file path.</param>
    /// <returns>The media metadata</returns>
    public Model.MediaInfo Info(string Path) =>
        this.Info(new PathOptions { Path = Path });

    /// <summary>
    /// Read a media file's container, stream and duration metadata.
    /// </summary>
    /// <param name="options">A request carrying a single file path.</param>
    /// <returns>The media metadata</returns>
    public Model.MediaInfo Info(PathOptions options) => api.Info(new Model.PathRequest(options.Path));
}
