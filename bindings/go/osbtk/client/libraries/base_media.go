package libraries

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// mediaBase is the abstract generated base client for Media.
type mediaBase struct {
	api *osbtk.MediaService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newMediaBase(api *osbtk.MediaService, session *osbtk.ClientSession, owns bool) *mediaBase {
	return &mediaBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *mediaBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *mediaBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// EncodeVideo: Encode an image sequence into a video file and return its media metadata.
//
// ctx: The request context.
// options: An image-sequence encoding request (frames -> video).
//
// returns: The encoded video's metadata
func (c *mediaBase) EncodeVideo(ctx context.Context, options osbClient.EncodeVideoOptions) (*osbtk.MediaInfo, *http.Response, error) {
	body := osbtk.NewEncodeVideoRequest(options.Fps, options.InputPattern, options.Output)
	if options.Codec != nil {
		body.SetCodec(*options.Codec)
	}
	if options.Crf != nil {
		body.SetCrf(*options.Crf)
	}
	if options.PixelFormat != nil {
		body.SetPixelFormat(*options.PixelFormat)
	}
	return c.api.EncodeVideo(ctx).EncodeVideoRequest(*body).Execute()
}

// ExportStoryboard: Render storyboard text or a model into a video file and return its media metadata.
//
// ctx: The request context.
// options: A storyboard-to-video export request.
//
// returns: The exported video's metadata
func (c *mediaBase) ExportStoryboard(ctx context.Context, options osbClient.StoryboardVideoOptions) (*osbtk.MediaInfo, *http.Response, error) {
	body := osbtk.NewStoryboardVideoRequest(options.Height, options.Output, options.ResourceDir, options.Text, options.Width)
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
	return c.api.ExportStoryboard(ctx).StoryboardVideoRequest(*body).Execute()
}

// ExtractAudio: Extract the audio track from a media file to the requested output path.
//
// ctx: The request context.
// options: An audio-extraction request (media -> audio file).
//
// returns: The audio track was extracted to the requested output path
func (c *mediaBase) ExtractAudio(ctx context.Context, options osbClient.ExtractAudioOptions) (*http.Response, error) {
	body := osbtk.NewExtractAudioRequest(options.Input, options.Output)
	_, resp, err := c.api.ExtractAudio(ctx).ExtractAudioRequest(*body).Execute()
	return resp, err
}

// ExtractFrames: Extract image frames from a video file and return the frame count.
//
// ctx: The request context.
// options: A frame-extraction request (video -> image sequence).
//
// returns: The extracted frame count
func (c *mediaBase) ExtractFrames(ctx context.Context, options osbClient.ExtractFramesOptions) (*osbtk.FrameResult, *http.Response, error) {
	body := osbtk.NewExtractFramesRequest(options.Input, options.OutputDir)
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
	return c.api.ExtractFrames(ctx).ExtractFramesRequest(*body).Execute()
}

// Info: Read a media file's container, stream and duration metadata.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The media metadata
func (c *mediaBase) Info(ctx context.Context, options osbClient.PathOptions) (*osbtk.MediaInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.Info(ctx).PathRequest(*body).Execute()
}
