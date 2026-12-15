package libraries

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// imageGenBase is the abstract generated base client for ImageGen.
type imageGenBase struct {
	api *osbtk.ImageGenService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newImageGenBase(api *osbtk.ImageGenService, session *osbtk.ClientSession, owns bool) *imageGenBase {
	return &imageGenBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *imageGenBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *imageGenBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// PackAtlas: Pack frame images into a sprite atlas and return its frames and output metadata.
//
// ctx: The request context.
// options: A sprite-atlas packing request.
//
// returns: The packed atlas
func (c *imageGenBase) PackAtlas(ctx context.Context, options osbClient.AtlasOptions) (*osbtk.AtlasResult, *http.Response, error) {
	body := osbtk.NewAtlasRequest(options.MaxWidth, options.Output, options.Paths)
	if options.Padding != nil {
		body.SetPadding(*options.Padding)
	}
	return c.api.PackAtlas(ctx).AtlasRequest(*body).Execute()
}

// RenderShapes: Render vector shapes into an image and return its dimensions and metadata.
//
// ctx: The request context.
// options: A shape-rendering request: a canvas, a background and a shape list.
//
// returns: The rendered image's metadata
func (c *imageGenBase) RenderShapes(ctx context.Context, options osbClient.RenderShapesOptions) (*osbtk.ImageInfo, *http.Response, error) {
	body := osbtk.NewRenderShapesRequest(options.Height, options.Output, options.Shapes, options.Width)
	if options.Background != nil {
		body.SetBackground(*options.Background)
	}
	if options.Supersample != nil {
		body.SetSupersample(*options.Supersample)
	}
	return c.api.RenderShapes(ctx).RenderShapesRequest(*body).Execute()
}
