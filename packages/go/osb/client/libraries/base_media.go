package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// mediaBase is the stateless generated base client for Media.
type mediaBase struct{}

// api returns the generated Media service bound to the shared stateless native bridge.
func (c mediaBase) api() *osb.MediaService {
	return osb.StatelessAPI().MediaAPI
}

// EncodeVideo: Encode an image sequence into a video file and return its media metadata.
//
// ctx: The request context.
// options: An image-sequence encoding request (frames -> video).
//
// returns: The encoded video's metadata
func (c mediaBase) EncodeVideo(ctx context.Context, options osbClient.EncodeVideoOptions) (*osb.MediaInfo, *http.Response, error) {
	body := osb.NewEncodeVideoRequest(options.Fps, options.InputPattern, options.Output)
	if options.Codec != nil {
		body.SetCodec(*options.Codec)
	}
	if options.Crf != nil {
		body.SetCrf(*options.Crf)
	}
	if options.FfmpegPath != nil {
		body.SetFfmpegPath(*options.FfmpegPath)
	}
	if options.FfprobePath != nil {
		body.SetFfprobePath(*options.FfprobePath)
	}
	if options.PixelFormat != nil {
		body.SetPixelFormat(*options.PixelFormat)
	}
	return c.api().EncodeVideo(ctx).EncodeVideoRequest(*body).Execute()
}

// ExportStoryboardFrames: Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) to a sequence of PNG or JPEG frames in the output directory (`frame_0000.png` / `frame_0000.jpg`) and return the frame count and pattern. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges, one frame directory each, or `time`/`times` to export only the frames at those times (listed in the result's `files`). Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
//
// ctx: The request context.
// options: A storyboard-to-video export request.
//
// returns: The exported frame count, directory and filename pattern
func (c mediaBase) ExportStoryboardFrames(ctx context.Context, options osbClient.StoryboardVideoOptions) (*osb.FrameResult, *http.Response, error) {
	body := osb.NewStoryboardVideoRequest(options.Height, options.Output, options.ResourceDir, options.Text, options.Width)
	if options.AudioBitrate != nil {
		body.SetAudioBitrate(*options.AudioBitrate)
	}
	if options.AudioCodec != nil {
		body.SetAudioCodec(*options.AudioCodec)
	}
	if options.AudioPath != nil {
		body.SetAudioPath(*options.AudioPath)
	}
	if options.Backend != nil {
		body.SetBackend(*options.Backend)
	}
	if options.Beatmap != nil {
		body.SetBeatmap(*options.Beatmap)
	}
	if options.Codec != nil {
		body.SetCodec(*options.Codec)
	}
	if options.CpuCores != nil {
		body.SetCpuCores(options.CpuCores)
	}
	if options.Crf != nil {
		body.SetCrf(*options.Crf)
	}
	if options.EmbedMetadata != nil {
		body.SetEmbedMetadata(*options.EmbedMetadata)
	}
	if options.EmbedThumbnail != nil {
		body.SetEmbedThumbnail(*options.EmbedThumbnail)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.FfmpegPath != nil {
		body.SetFfmpegPath(*options.FfmpegPath)
	}
	if options.FfprobePath != nil {
		body.SetFfprobePath(*options.FfprobePath)
	}
	if options.Format != nil {
		body.SetFormat(*options.Format)
	}
	if options.Fps != nil {
		body.SetFps(*options.Fps)
	}
	if options.Gameplay != nil {
		body.SetGameplay(*options.Gameplay)
	}
	if options.GameplayOpacity != nil {
		body.SetGameplayOpacity(*options.GameplayOpacity)
	}
	if options.GpuAdapter != nil {
		body.SetGpuAdapter(*options.GpuAdapter)
	}
	if options.GpuIndex != nil {
		body.SetGpuIndex(*options.GpuIndex)
	}
	if options.HardwareAcceleration != nil {
		body.SetHardwareAcceleration(*options.HardwareAcceleration)
	}
	if options.Hitobjects != nil {
		body.SetHitobjects(*options.Hitobjects)
	}
	if options.Hitsounds != nil {
		body.SetHitsounds(*options.Hitsounds)
	}
	if options.JpegQuality != nil {
		body.SetJpegQuality(*options.JpegQuality)
	}
	if options.MapsetPath != nil {
		body.SetMapsetPath(*options.MapsetPath)
	}
	if options.MaxCpuCores != nil {
		body.SetMaxCpuCores(*options.MaxCpuCores)
	}
	if options.MaxGpuFrames != nil {
		body.SetMaxGpuFrames(*options.MaxGpuFrames)
	}
	if options.MaxGpuVramMb != nil {
		body.SetMaxGpuVramMb(*options.MaxGpuVramMb)
	}
	if options.MaxMemoryMb != nil {
		body.SetMaxMemoryMb(*options.MaxMemoryMb)
	}
	if options.Mods != nil {
		body.SetMods(options.Mods)
	}
	if options.OutputDir != nil {
		body.SetOutputDir(*options.OutputDir)
	}
	if options.PixelFormat != nil {
		body.SetPixelFormat(*options.PixelFormat)
	}
	if options.Preset != nil {
		body.SetPreset(*options.Preset)
	}
	if options.ReplayMode != nil {
		body.SetReplayMode(*options.ReplayMode)
	}
	if options.ReplayPath != nil {
		body.SetReplayPath(*options.ReplayPath)
	}
	if options.ResolutionX != nil {
		body.SetResolutionX(*options.ResolutionX)
	}
	if options.ResolutionY != nil {
		body.SetResolutionY(*options.ResolutionY)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.SkinHitsounds != nil {
		body.SetSkinHitsounds(*options.SkinHitsounds)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StoryboardDim != nil {
		body.SetStoryboardDim(*options.StoryboardDim)
	}
	if options.StoryboardOpacity != nil {
		body.SetStoryboardOpacity(*options.StoryboardOpacity)
	}
	if options.ThumbnailPath != nil {
		body.SetThumbnailPath(*options.ThumbnailPath)
	}
	if options.ThumbnailTime != nil {
		body.SetThumbnailTime(*options.ThumbnailTime)
	}
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	if options.Times != nil {
		body.SetTimes(options.Times)
	}
	if options.VideoBitrate != nil {
		body.SetVideoBitrate(*options.VideoBitrate)
	}
	return c.api().ExportStoryboardFrames(ctx).StoryboardVideoRequest(*body).Execute()
}

// ExportStoryboardGIF: Render storyboard text (with optional beatmap gameplay, skin, replay and beatmap-aware timing) into an animated GIF file and return its media metadata. The output path should end in `.gif`. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one GIF each, listed in the result's `segments`. Uses the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available.
//
// ctx: The request context.
// options: A storyboard-to-video export request.
//
// returns: The exported GIF's metadata
func (c mediaBase) ExportStoryboardGIF(ctx context.Context, options osbClient.StoryboardVideoOptions) (*osb.MediaInfo, *http.Response, error) {
	body := osb.NewStoryboardVideoRequest(options.Height, options.Output, options.ResourceDir, options.Text, options.Width)
	if options.AudioBitrate != nil {
		body.SetAudioBitrate(*options.AudioBitrate)
	}
	if options.AudioCodec != nil {
		body.SetAudioCodec(*options.AudioCodec)
	}
	if options.AudioPath != nil {
		body.SetAudioPath(*options.AudioPath)
	}
	if options.Backend != nil {
		body.SetBackend(*options.Backend)
	}
	if options.Beatmap != nil {
		body.SetBeatmap(*options.Beatmap)
	}
	if options.Codec != nil {
		body.SetCodec(*options.Codec)
	}
	if options.CpuCores != nil {
		body.SetCpuCores(options.CpuCores)
	}
	if options.Crf != nil {
		body.SetCrf(*options.Crf)
	}
	if options.EmbedMetadata != nil {
		body.SetEmbedMetadata(*options.EmbedMetadata)
	}
	if options.EmbedThumbnail != nil {
		body.SetEmbedThumbnail(*options.EmbedThumbnail)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.FfmpegPath != nil {
		body.SetFfmpegPath(*options.FfmpegPath)
	}
	if options.FfprobePath != nil {
		body.SetFfprobePath(*options.FfprobePath)
	}
	if options.Format != nil {
		body.SetFormat(*options.Format)
	}
	if options.Fps != nil {
		body.SetFps(*options.Fps)
	}
	if options.Gameplay != nil {
		body.SetGameplay(*options.Gameplay)
	}
	if options.GameplayOpacity != nil {
		body.SetGameplayOpacity(*options.GameplayOpacity)
	}
	if options.GpuAdapter != nil {
		body.SetGpuAdapter(*options.GpuAdapter)
	}
	if options.GpuIndex != nil {
		body.SetGpuIndex(*options.GpuIndex)
	}
	if options.HardwareAcceleration != nil {
		body.SetHardwareAcceleration(*options.HardwareAcceleration)
	}
	if options.Hitobjects != nil {
		body.SetHitobjects(*options.Hitobjects)
	}
	if options.Hitsounds != nil {
		body.SetHitsounds(*options.Hitsounds)
	}
	if options.JpegQuality != nil {
		body.SetJpegQuality(*options.JpegQuality)
	}
	if options.MapsetPath != nil {
		body.SetMapsetPath(*options.MapsetPath)
	}
	if options.MaxCpuCores != nil {
		body.SetMaxCpuCores(*options.MaxCpuCores)
	}
	if options.MaxGpuFrames != nil {
		body.SetMaxGpuFrames(*options.MaxGpuFrames)
	}
	if options.MaxGpuVramMb != nil {
		body.SetMaxGpuVramMb(*options.MaxGpuVramMb)
	}
	if options.MaxMemoryMb != nil {
		body.SetMaxMemoryMb(*options.MaxMemoryMb)
	}
	if options.Mods != nil {
		body.SetMods(options.Mods)
	}
	if options.OutputDir != nil {
		body.SetOutputDir(*options.OutputDir)
	}
	if options.PixelFormat != nil {
		body.SetPixelFormat(*options.PixelFormat)
	}
	if options.Preset != nil {
		body.SetPreset(*options.Preset)
	}
	if options.ReplayMode != nil {
		body.SetReplayMode(*options.ReplayMode)
	}
	if options.ReplayPath != nil {
		body.SetReplayPath(*options.ReplayPath)
	}
	if options.ResolutionX != nil {
		body.SetResolutionX(*options.ResolutionX)
	}
	if options.ResolutionY != nil {
		body.SetResolutionY(*options.ResolutionY)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.SkinHitsounds != nil {
		body.SetSkinHitsounds(*options.SkinHitsounds)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StoryboardDim != nil {
		body.SetStoryboardDim(*options.StoryboardDim)
	}
	if options.StoryboardOpacity != nil {
		body.SetStoryboardOpacity(*options.StoryboardOpacity)
	}
	if options.ThumbnailPath != nil {
		body.SetThumbnailPath(*options.ThumbnailPath)
	}
	if options.ThumbnailTime != nil {
		body.SetThumbnailTime(*options.ThumbnailTime)
	}
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	if options.Times != nil {
		body.SetTimes(options.Times)
	}
	if options.VideoBitrate != nil {
		body.SetVideoBitrate(*options.VideoBitrate)
	}
	return c.api().ExportStoryboardGIF(ctx).StoryboardVideoRequest(*body).Execute()
}

// ExportStoryboardVideo: Render storyboard text (and an optional beatmap model's hit objects, skin and replay) into a video file and return its media metadata. With a beatmap, timing follows the beatmap audio timeline (preserving negative storyboard pre-roll by shifting command/loop/trigger/sample times and delaying the soundtrack), metadata and the background/preview-frame thumbnail are embedded, and audio defaults to the mapset audio. The container follows the output's extension; `codec`, `crf`, `videoBitrate`, `preset`, `pixelFormat`, `audioCodec` and `audioBitrate` tune the encode. Pure-Rust codecs encode MP4/MOV (H.264, HEVC, AV1, ProRes; AAC/PCM) and WebM/Matroska (VP8, VP9, AV1; Opus), embed metadata and cover art, and use the GPU compositor when `hardwareAcceleration` is enabled and a hardware adapter is available; `ffmpeg` is an explicit opt-in fallback (`ffmpegPath` or `Media.setTools`) for unsupported combinations. Pass `segments` (a list of `{ start, end, output }`) to export several time ranges at once, one file each, listed in the result's `segments`.
//
// ctx: The request context.
// options: A storyboard-to-video export request.
//
// returns: The exported video's metadata
func (c mediaBase) ExportStoryboardVideo(ctx context.Context, options osbClient.StoryboardVideoOptions) (*osb.MediaInfo, *http.Response, error) {
	body := osb.NewStoryboardVideoRequest(options.Height, options.Output, options.ResourceDir, options.Text, options.Width)
	if options.AudioBitrate != nil {
		body.SetAudioBitrate(*options.AudioBitrate)
	}
	if options.AudioCodec != nil {
		body.SetAudioCodec(*options.AudioCodec)
	}
	if options.AudioPath != nil {
		body.SetAudioPath(*options.AudioPath)
	}
	if options.Backend != nil {
		body.SetBackend(*options.Backend)
	}
	if options.Beatmap != nil {
		body.SetBeatmap(*options.Beatmap)
	}
	if options.Codec != nil {
		body.SetCodec(*options.Codec)
	}
	if options.CpuCores != nil {
		body.SetCpuCores(options.CpuCores)
	}
	if options.Crf != nil {
		body.SetCrf(*options.Crf)
	}
	if options.EmbedMetadata != nil {
		body.SetEmbedMetadata(*options.EmbedMetadata)
	}
	if options.EmbedThumbnail != nil {
		body.SetEmbedThumbnail(*options.EmbedThumbnail)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.FfmpegPath != nil {
		body.SetFfmpegPath(*options.FfmpegPath)
	}
	if options.FfprobePath != nil {
		body.SetFfprobePath(*options.FfprobePath)
	}
	if options.Format != nil {
		body.SetFormat(*options.Format)
	}
	if options.Fps != nil {
		body.SetFps(*options.Fps)
	}
	if options.Gameplay != nil {
		body.SetGameplay(*options.Gameplay)
	}
	if options.GameplayOpacity != nil {
		body.SetGameplayOpacity(*options.GameplayOpacity)
	}
	if options.GpuAdapter != nil {
		body.SetGpuAdapter(*options.GpuAdapter)
	}
	if options.GpuIndex != nil {
		body.SetGpuIndex(*options.GpuIndex)
	}
	if options.HardwareAcceleration != nil {
		body.SetHardwareAcceleration(*options.HardwareAcceleration)
	}
	if options.Hitobjects != nil {
		body.SetHitobjects(*options.Hitobjects)
	}
	if options.Hitsounds != nil {
		body.SetHitsounds(*options.Hitsounds)
	}
	if options.JpegQuality != nil {
		body.SetJpegQuality(*options.JpegQuality)
	}
	if options.MapsetPath != nil {
		body.SetMapsetPath(*options.MapsetPath)
	}
	if options.MaxCpuCores != nil {
		body.SetMaxCpuCores(*options.MaxCpuCores)
	}
	if options.MaxGpuFrames != nil {
		body.SetMaxGpuFrames(*options.MaxGpuFrames)
	}
	if options.MaxGpuVramMb != nil {
		body.SetMaxGpuVramMb(*options.MaxGpuVramMb)
	}
	if options.MaxMemoryMb != nil {
		body.SetMaxMemoryMb(*options.MaxMemoryMb)
	}
	if options.Mods != nil {
		body.SetMods(options.Mods)
	}
	if options.OutputDir != nil {
		body.SetOutputDir(*options.OutputDir)
	}
	if options.PixelFormat != nil {
		body.SetPixelFormat(*options.PixelFormat)
	}
	if options.Preset != nil {
		body.SetPreset(*options.Preset)
	}
	if options.ReplayMode != nil {
		body.SetReplayMode(*options.ReplayMode)
	}
	if options.ReplayPath != nil {
		body.SetReplayPath(*options.ReplayPath)
	}
	if options.ResolutionX != nil {
		body.SetResolutionX(*options.ResolutionX)
	}
	if options.ResolutionY != nil {
		body.SetResolutionY(*options.ResolutionY)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.SkinHitsounds != nil {
		body.SetSkinHitsounds(*options.SkinHitsounds)
	}
	if options.SkinPath != nil {
		body.SetSkinPath(*options.SkinPath)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.StoryboardDim != nil {
		body.SetStoryboardDim(*options.StoryboardDim)
	}
	if options.StoryboardOpacity != nil {
		body.SetStoryboardOpacity(*options.StoryboardOpacity)
	}
	if options.ThumbnailPath != nil {
		body.SetThumbnailPath(*options.ThumbnailPath)
	}
	if options.ThumbnailTime != nil {
		body.SetThumbnailTime(*options.ThumbnailTime)
	}
	if options.Time != nil {
		body.SetTime(*options.Time)
	}
	if options.Times != nil {
		body.SetTimes(options.Times)
	}
	if options.VideoBitrate != nil {
		body.SetVideoBitrate(*options.VideoBitrate)
	}
	return c.api().ExportStoryboardVideo(ctx).StoryboardVideoRequest(*body).Execute()
}

// ExtractAudio: Extract the audio track from a media file to the requested output path.
//
// ctx: The request context.
// options: An audio-extraction request (media -> audio file).
//
// returns: The audio track was extracted to the requested output path
func (c mediaBase) ExtractAudio(ctx context.Context, options osbClient.ExtractAudioOptions) (*http.Response, error) {
	body := osb.NewExtractAudioRequest(options.Input, options.Output)
	if options.FfmpegPath != nil {
		body.SetFfmpegPath(*options.FfmpegPath)
	}
	_, resp, err := c.api().ExtractAudio(ctx).ExtractAudioRequest(*body).Execute()
	return resp, err
}

// ExtractFrames: Extract image frames from a video file and return the frame count.
//
// ctx: The request context.
// options: A frame-extraction request (video -> image sequence).
//
// returns: The extracted frame count
func (c mediaBase) ExtractFrames(ctx context.Context, options osbClient.ExtractFramesOptions) (*osb.FrameResult, *http.Response, error) {
	body := osb.NewExtractFramesRequest(options.Input, options.OutputDir)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.FfmpegPath != nil {
		body.SetFfmpegPath(*options.FfmpegPath)
	}
	if options.Fps != nil {
		body.SetFps(*options.Fps)
	}
	if options.Height != nil {
		body.SetHeight(*options.Height)
	}
	if options.PixelFormat != nil {
		body.SetPixelFormat(*options.PixelFormat)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Width != nil {
		body.SetWidth(*options.Width)
	}
	return c.api().ExtractFrames(ctx).ExtractFramesRequest(*body).Execute()
}

// FindTools: Return the `ffmpeg`/`ffprobe` executables media operations would run now: the ones set with `Media.setTools`, else `ffprobe` next to `ffmpeg`, else the ones on `PATH`. A missing field means it was not found.
//
// ctx: The request context.
//
// returns: The executables found
func (c mediaBase) FindTools(ctx context.Context) (*osb.ResolvedMediaTools, *http.Response, error) {
	return c.api().FindTools(ctx).Execute()
}

// GpuAdapters: List the GPU adapters visible to the toolkit's compute compositor (including software adapters), for the `gpuIndex` and `gpuAdapter` processing options of media and generator operations. Auto mode only selects hardware adapters; a software adapter is used only when explicitly selected by index or name. Returns an empty list where GPU compute is unavailable.
//
// ctx: The request context.
//
// returns: The visible GPU adapters
func (c mediaBase) GpuAdapters(ctx context.Context) (*osb.MediaGpuAdaptersResult, *http.Response, error) {
	return c.api().GpuAdapters(ctx).Execute()
}

// Info: Read a media file's container, stream and duration metadata. Native pure-Rust probing covers ISO BMFF (MP4/MOV), Matroska/WebM, Ogg, WAV, AIFF, FLAC, MP3, ADTS/AAC and images; `ffprobe` is an explicit opt-in fallback when `ffprobePath` is set or `Media.setTools` configures a tool for formats the native probe does not recognize.
//
// ctx: The request context.
// options: A media probe request (`Media.info`).
//
// returns: The media metadata
func (c mediaBase) Info(ctx context.Context, options osbClient.MediaInfoOptions) (*osb.MediaInfo, *http.Response, error) {
	body := osb.NewMediaInfoRequest(options.Path)
	if options.FfprobePath != nil {
		body.SetFfprobePath(*options.FfprobePath)
	}
	return c.api().Info(ctx).MediaInfoRequest(*body).Execute()
}

// ResetTools: Forget the executables set with `Media.setTools`: `ffmpeg` and `ffprobe` are searched on `PATH` again.
//
// ctx: The request context.
//
// returns: The executables now set (none)
func (c mediaBase) ResetTools(ctx context.Context) (*osb.MediaTools, *http.Response, error) {
	return c.api().ResetTools(ctx).Execute()
}

// SetTools: Point every later media operation at these `ffmpeg`/`ffprobe` executables (for when they are not on `PATH`); a request's own `ffmpegPath`/`ffprobePath` still wins. An unset field goes back to searching `PATH`.
//
// ctx: The request context.
// options: A `Media.setTools` request: the `ffmpeg`/`ffprobe` executables every later media operation uses (a request's own `ffmpegPath`/`ffprobePath` still wins).
//
// returns: The executables now set
func (c mediaBase) SetTools(ctx context.Context, options osbClient.MediaSetToolsOptions) (*osb.MediaTools, *http.Response, error) {
	body := osb.NewMediaSetToolsRequest()
	if options.Ffmpeg != nil {
		body.SetFfmpeg(*options.Ffmpeg)
	}
	if options.Ffprobe != nil {
		body.SetFfprobe(*options.Ffprobe)
	}
	return c.api().SetTools(ctx).MediaSetToolsRequest(*body).Execute()
}

// Tools: Return the `ffmpeg`/`ffprobe` executables set with `Media.setTools` (unset fields are searched on `PATH`).
//
// ctx: The request context.
//
// returns: The executables set for the process
func (c mediaBase) Tools(ctx context.Context) (*osb.MediaTools, *http.Response, error) {
	return c.api().Tools(ctx).Execute()
}
