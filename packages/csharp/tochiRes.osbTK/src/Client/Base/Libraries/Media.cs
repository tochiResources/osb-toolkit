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
    public static Model.MediaInfo EncodeVideo(EncodeVideoOptions options) => Api.EncodeVideo(new Model.EncodeVideoRequest(codec: options.Codec, crf: options.Crf, ffmpegPath: options.FfmpegPath, ffprobePath: options.FfprobePath, fps: options.Fps, inputPattern: options.InputPattern, output: options.Output, pixelFormat: options.PixelFormat));

    /// <summary>
    /// Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="resourceDir">The directory textures are resolved against.</param>
    /// <param name="output">The output path: the video/GIF file, or the output directory for exported frames.</param>
    /// <param name="width">The output width in pixels.</param>
    /// <param name="height">The output height in pixels.</param>
    /// <returns>The exported frame count, directory and filename pattern</returns>
    public static Model.FrameResult ExportStoryboardFrames(string text, string resourceDir, string output, int width, int height) =>
        ExportStoryboardFrames(new StoryboardVideoOptions { Text = text, ResourceDir = resourceDir, Output = output, Width = width, Height = height });

    /// <summary>
    /// Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="resourceDir">The directory textures are resolved against.</param>
    /// <param name="output">The output path: the video/GIF file, or the output directory for exported frames.</param>
    /// <param name="width">The output width in pixels.</param>
    /// <param name="height">The output height in pixels.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The exported frame count, directory and filename pattern</returns>
    public static Model.FrameResult ExportStoryboardFrames(string text, string resourceDir, string output, int width, int height, StoryboardVideoOptions options)
    {
        options.Text = text;
        options.ResourceDir = resourceDir;
        options.Output = output;
        options.Width = width;
        options.Height = height;
        return ExportStoryboardFrames(options);
    }

    /// <summary>
    /// Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
    /// </summary>
    /// <param name="options">A storyboard-to-video export request.</param>
    /// <returns>The exported frame count, directory and filename pattern</returns>
    public static Model.FrameResult ExportStoryboardFrames(StoryboardVideoOptions options) => Api.ExportStoryboardFrames(new Model.StoryboardVideoRequest(audioBitrate: options.AudioBitrate, audioCodec: options.AudioCodec, audioPath: options.AudioPath, backend: options.Backend, beatmap: options.Beatmap, codec: options.Codec, cpuCores: options.CpuCores, crf: options.Crf, embedMetadata: options.EmbedMetadata, embedThumbnail: options.EmbedThumbnail, end: options.End, ffmpegPath: options.FfmpegPath, ffprobePath: options.FfprobePath, format: options.Format, fps: options.Fps, gameplay: options.Gameplay, gameplayOpacity: options.GameplayOpacity, gpuAdapter: options.GpuAdapter, gpuIndex: options.GpuIndex, hardwareAcceleration: options.HardwareAcceleration, height: options.Height, hitobjects: options.Hitobjects, hitsounds: options.Hitsounds, jpegQuality: options.JpegQuality, mapsetPath: options.MapsetPath, maxCpuCores: options.MaxCpuCores, maxGpuFrames: options.MaxGpuFrames, maxGpuVramMb: options.MaxGpuVramMb, maxMemoryMb: options.MaxMemoryMb, mods: options.Mods, output: options.Output, outputDir: options.OutputDir, pixelFormat: options.PixelFormat, preset: options.Preset, replayMode: options.ReplayMode, replayPath: options.ReplayPath, resolutionX: options.ResolutionX, resolutionY: options.ResolutionY, resourceDir: options.ResourceDir, segments: options.Segments, skinHitsounds: options.SkinHitsounds, skinPath: options.SkinPath, start: options.Start, storyboardDim: options.StoryboardDim, storyboardOpacity: options.StoryboardOpacity, text: options.Text, thumbnailPath: options.ThumbnailPath, thumbnailTime: options.ThumbnailTime, time: options.Time, times: options.Times, videoBitrate: options.VideoBitrate, width: options.Width));

    /// <summary>
    /// Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="resourceDir">The directory textures are resolved against.</param>
    /// <param name="output">The output path: the video/GIF file, or the output directory for exported frames.</param>
    /// <param name="width">The output width in pixels.</param>
    /// <param name="height">The output height in pixels.</param>
    /// <returns>The exported GIF's metadata</returns>
    public static Model.MediaInfo ExportStoryboardGIF(string text, string resourceDir, string output, int width, int height) =>
        ExportStoryboardGIF(new StoryboardVideoOptions { Text = text, ResourceDir = resourceDir, Output = output, Width = width, Height = height });

    /// <summary>
    /// Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="resourceDir">The directory textures are resolved against.</param>
    /// <param name="output">The output path: the video/GIF file, or the output directory for exported frames.</param>
    /// <param name="width">The output width in pixels.</param>
    /// <param name="height">The output height in pixels.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The exported GIF's metadata</returns>
    public static Model.MediaInfo ExportStoryboardGIF(string text, string resourceDir, string output, int width, int height, StoryboardVideoOptions options)
    {
        options.Text = text;
        options.ResourceDir = resourceDir;
        options.Output = output;
        options.Width = width;
        options.Height = height;
        return ExportStoryboardGIF(options);
    }

    /// <summary>
    /// Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
    /// </summary>
    /// <param name="options">A storyboard-to-video export request.</param>
    /// <returns>The exported GIF's metadata</returns>
    public static Model.MediaInfo ExportStoryboardGIF(StoryboardVideoOptions options) => Api.ExportStoryboardGIF(new Model.StoryboardVideoRequest(audioBitrate: options.AudioBitrate, audioCodec: options.AudioCodec, audioPath: options.AudioPath, backend: options.Backend, beatmap: options.Beatmap, codec: options.Codec, cpuCores: options.CpuCores, crf: options.Crf, embedMetadata: options.EmbedMetadata, embedThumbnail: options.EmbedThumbnail, end: options.End, ffmpegPath: options.FfmpegPath, ffprobePath: options.FfprobePath, format: options.Format, fps: options.Fps, gameplay: options.Gameplay, gameplayOpacity: options.GameplayOpacity, gpuAdapter: options.GpuAdapter, gpuIndex: options.GpuIndex, hardwareAcceleration: options.HardwareAcceleration, height: options.Height, hitobjects: options.Hitobjects, hitsounds: options.Hitsounds, jpegQuality: options.JpegQuality, mapsetPath: options.MapsetPath, maxCpuCores: options.MaxCpuCores, maxGpuFrames: options.MaxGpuFrames, maxGpuVramMb: options.MaxGpuVramMb, maxMemoryMb: options.MaxMemoryMb, mods: options.Mods, output: options.Output, outputDir: options.OutputDir, pixelFormat: options.PixelFormat, preset: options.Preset, replayMode: options.ReplayMode, replayPath: options.ReplayPath, resolutionX: options.ResolutionX, resolutionY: options.ResolutionY, resourceDir: options.ResourceDir, segments: options.Segments, skinHitsounds: options.SkinHitsounds, skinPath: options.SkinPath, start: options.Start, storyboardDim: options.StoryboardDim, storyboardOpacity: options.StoryboardOpacity, text: options.Text, thumbnailPath: options.ThumbnailPath, thumbnailTime: options.ThumbnailTime, time: options.Time, times: options.Times, videoBitrate: options.VideoBitrate, width: options.Width));

    /// <summary>
    /// Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="resourceDir">The directory textures are resolved against.</param>
    /// <param name="output">The output path: the video/GIF file, or the output directory for exported frames.</param>
    /// <param name="width">The output width in pixels.</param>
    /// <param name="height">The output height in pixels.</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboardVideo(string text, string resourceDir, string output, int width, int height) =>
        ExportStoryboardVideo(new StoryboardVideoOptions { Text = text, ResourceDir = resourceDir, Output = output, Width = width, Height = height });

    /// <summary>
    /// Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.
    /// </summary>
    /// <param name="text">The `.osb` storyboard text.</param>
    /// <param name="resourceDir">The directory textures are resolved against.</param>
    /// <param name="output">The output path: the video/GIF file, or the output directory for exported frames.</param>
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
    /// Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.
    /// </summary>
    /// <param name="options">A storyboard-to-video export request.</param>
    /// <returns>The exported video's metadata</returns>
    public static Model.MediaInfo ExportStoryboardVideo(StoryboardVideoOptions options) => Api.ExportStoryboardVideo(new Model.StoryboardVideoRequest(audioBitrate: options.AudioBitrate, audioCodec: options.AudioCodec, audioPath: options.AudioPath, backend: options.Backend, beatmap: options.Beatmap, codec: options.Codec, cpuCores: options.CpuCores, crf: options.Crf, embedMetadata: options.EmbedMetadata, embedThumbnail: options.EmbedThumbnail, end: options.End, ffmpegPath: options.FfmpegPath, ffprobePath: options.FfprobePath, format: options.Format, fps: options.Fps, gameplay: options.Gameplay, gameplayOpacity: options.GameplayOpacity, gpuAdapter: options.GpuAdapter, gpuIndex: options.GpuIndex, hardwareAcceleration: options.HardwareAcceleration, height: options.Height, hitobjects: options.Hitobjects, hitsounds: options.Hitsounds, jpegQuality: options.JpegQuality, mapsetPath: options.MapsetPath, maxCpuCores: options.MaxCpuCores, maxGpuFrames: options.MaxGpuFrames, maxGpuVramMb: options.MaxGpuVramMb, maxMemoryMb: options.MaxMemoryMb, mods: options.Mods, output: options.Output, outputDir: options.OutputDir, pixelFormat: options.PixelFormat, preset: options.Preset, replayMode: options.ReplayMode, replayPath: options.ReplayPath, resolutionX: options.ResolutionX, resolutionY: options.ResolutionY, resourceDir: options.ResourceDir, segments: options.Segments, skinHitsounds: options.SkinHitsounds, skinPath: options.SkinPath, start: options.Start, storyboardDim: options.StoryboardDim, storyboardOpacity: options.StoryboardOpacity, text: options.Text, thumbnailPath: options.ThumbnailPath, thumbnailTime: options.ThumbnailTime, time: options.Time, times: options.Times, videoBitrate: options.VideoBitrate, width: options.Width));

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
    /// <param name="input">The input media path.</param>
    /// <param name="output">The output audio path (its extension selects the format).</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    public static void ExtractAudio(string input, string output, ExtractAudioOptions options)
    {
        options.Input = input;
        options.Output = output;
        ExtractAudio(options);
    }

    /// <summary>
    /// Extract the audio track from a media file to the requested output path.
    /// </summary>
    /// <param name="options">An audio-extraction request (media -&gt; audio file).</param>
    public static void ExtractAudio(ExtractAudioOptions options)
    {
        Api.ExtractAudio(new Model.ExtractAudioRequest(ffmpegPath: options.FfmpegPath, input: options.Input, output: options.Output));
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
    public static Model.FrameResult ExtractFrames(ExtractFramesOptions options) => Api.ExtractFrames(new Model.ExtractFramesRequest(count: options.Count, end: options.End, ffmpegPath: options.FfmpegPath, fps: options.Fps, height: options.Height, input: options.Input, outputDir: options.OutputDir, pixelFormat: options.PixelFormat, start: options.Start, width: options.Width));

    /// <summary>
    /// Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.
    /// </summary>
    /// <returns>The executables found</returns>
    public static Model.ResolvedMediaTools FindTools() => Api.FindTools();

    /// <summary>
    /// List the GPU adapters visible to the toolkit's compute compositor (including software adapters), for the `gpuIndex` and `gpuAdapter` processing options of media and generator operations. Auto mode only selects hardware adapters; a software adapter is used only when explicitly selected by index or name. Returns an empty list where GPU compute is unavailable.
    /// </summary>
    /// <returns>The visible GPU adapters</returns>
    public static Model.MediaGpuAdaptersResult GpuAdapters() => Api.GpuAdapters();

    /// <summary>
    /// Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.
    /// </summary>
    /// <param name="path">The media file to read.</param>
    /// <returns>The media metadata</returns>
    public static Model.MediaInfo Info(string path) =>
        Info(new MediaInfoOptions { Path = path });

    /// <summary>
    /// Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.
    /// </summary>
    /// <param name="path">The media file to read.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The media metadata</returns>
    public static Model.MediaInfo Info(string path, MediaInfoOptions options)
    {
        options.Path = path;
        return Info(options);
    }

    /// <summary>
    /// Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.
    /// </summary>
    /// <param name="options">A media probe request (`Media.info`).</param>
    /// <returns>The media metadata</returns>
    public static Model.MediaInfo Info(MediaInfoOptions options) => Api.Info(new Model.MediaInfoRequest(ffprobePath: options.FfprobePath, path: options.Path));

    /// <summary>
    /// Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.
    /// </summary>
    /// <returns>The executables now set (none)</returns>
    public static Model.MediaTools ResetTools() => Api.ResetTools();

    /// <summary>
    /// Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
    /// </summary>
    /// <returns>The executables now set</returns>
    public static Model.MediaTools SetTools() =>
        SetTools(new MediaSetToolsOptions {  });

    /// <summary>
    /// Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
    /// </summary>
    /// <param name="ffmpeg">The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.</param>
    /// <returns>The executables now set</returns>
    public static Model.MediaTools SetTools(string ffmpeg) =>
        SetTools(new MediaSetToolsOptions { Ffmpeg = ffmpeg });

    /// <summary>
    /// Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
    /// </summary>
    /// <param name="ffmpeg">The `ffmpeg` executable; unset, `ffmpeg` on `PATH`.</param>
    /// <param name="options">The remaining options; the positional values above take precedence.</param>
    /// <returns>The executables now set</returns>
    public static Model.MediaTools SetTools(string ffmpeg, MediaSetToolsOptions options)
    {
        options.Ffmpeg = ffmpeg;
        return SetTools(options);
    }

    /// <summary>
    /// Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
    /// </summary>
    /// <param name="options">A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).</param>
    /// <returns>The executables now set</returns>
    public static Model.MediaTools SetTools(MediaSetToolsOptions options) => Api.SetTools(new Model.MediaSetToolsRequest(ffmpeg: options.Ffmpeg, ffprobe: options.Ffprobe));

    /// <summary>
    /// Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).
    /// </summary>
    /// <returns>The executables set for the process</returns>
    public static Model.MediaTools Tools() => Api.Tools();
}
