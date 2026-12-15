package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// ImageGen is the OsbClient high-level client.
type ImageGen struct {
	api *osbtk.ImageGenService
}

// NewImageGen creates a ImageGen OsbClient.
func NewImageGen(api *osbtk.ImageGenService) *ImageGen {
	return &ImageGen{api: api}
}

// IsImageGen reports whether `value` is a `*ImageGen` client.
func IsImageGen(value any) bool {
	_, ok := value.(*ImageGen)
	return ok
}

// PackAtlas: Pack frame images into a sprite atlas and return its frames and output metadata.
//
// ctx: The request context.
// options: A sprite-atlas packing request.
//
// returns: The packed atlas
func (c *ImageGen) PackAtlas(ctx context.Context, options osbClient.AtlasOptions) (*osbtk.AtlasResult, *http.Response, error) {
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
func (c *ImageGen) RenderShapes(ctx context.Context, options osbClient.RenderShapesOptions) (*osbtk.ImageInfo, *http.Response, error) {
	body := osbtk.NewRenderShapesRequest(options.Height, options.Output, options.Shapes, options.Width)
	if options.Background != nil {
		body.SetBackground(*options.Background)
	}
	if options.Supersample != nil {
		body.SetSupersample(*options.Supersample)
	}
	return c.api.RenderShapes(ctx).RenderShapesRequest(*body).Execute()
}
