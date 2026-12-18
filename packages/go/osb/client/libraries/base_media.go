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
	if options.PixelFormat != nil {
		body.SetPixelFormat(*options.PixelFormat)
	}
	return c.api().EncodeVideo(ctx).EncodeVideoRequest(*body).Execute()
}

// ExportStoryboardVideo: Render storyboard text or a model into a video file and return its media metadata.
//
// ctx: The request context.
// options: A storyboard-to-video export request.
//
// returns: The exported video's metadata
func (c mediaBase) ExportStoryboardVideo(ctx context.Context, options osbClient.StoryboardVideoOptions) (*osb.MediaInfo, *http.Response, error) {
	body := osb.NewStoryboardVideoRequest(options.Height, options.Output, options.ResourceDir, options.Text, options.Width)
	if options.AudioPath != nil {
		body.SetAudioPath(*options.AudioPath)
	}
	if options.Crf != nil {
		body.SetCrf(*options.Crf)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Fps != nil {
		body.SetFps(*options.Fps)
	}
	if options.PixelFormat != nil {
		body.SetPixelFormat(*options.PixelFormat)
	}
	if options.ResolutionX != nil {
		body.SetResolutionX(*options.ResolutionX)
	}
	if options.ResolutionY != nil {
		body.SetResolutionY(*options.ResolutionY)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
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

// Info: Read a media file's container, stream and duration metadata.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The media metadata
func (c mediaBase) Info(ctx context.Context, options osbClient.PathOptions) (*osb.MediaInfo, *http.Response, error) {
	body := osb.NewPathRequest(options.Path)
	return c.api().Info(ctx).PathRequest(*body).Execute()
}
