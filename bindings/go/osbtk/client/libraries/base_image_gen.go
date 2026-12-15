package libraries

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// imageGenBase is the stateless generated base client for ImageGen.
type imageGenBase struct{}

// api returns the generated ImageGen service bound to the shared stateless native bridge.
func (c imageGenBase) api() *osbtk.ImageGenService {
	return osbtk.StatelessAPI().ImageGenAPI
}

// PackAtlas: Pack frame images into a sprite atlas and return its frames and output metadata.
//
// ctx: The request context.
// options: A sprite-atlas packing request.
//
// returns: The packed atlas
func (c imageGenBase) PackAtlas(ctx context.Context, options osbClient.AtlasOptions) (*osbtk.AtlasResult, *http.Response, error) {
	body := osbtk.NewAtlasRequest(options.MaxWidth, options.Output, options.Paths)
	if options.Padding != nil {
		body.SetPadding(*options.Padding)
	}
	return c.api().PackAtlas(ctx).AtlasRequest(*body).Execute()
}

// RenderShapes: Render vector shapes into an image and return its dimensions and metadata.
//
// ctx: The request context.
// options: A shape-rendering request: a canvas, a background and a shape list.
//
// returns: The rendered image's metadata
func (c imageGenBase) RenderShapes(ctx context.Context, options osbClient.RenderShapesOptions) (*osbtk.ImageInfo, *http.Response, error) {
	body := osbtk.NewRenderShapesRequest(options.Height, options.Output, options.Shapes, options.Width)
	if options.Background != nil {
		body.SetBackground(*options.Background)
	}
	if options.Supersample != nil {
		body.SetSupersample(*options.Supersample)
	}
	return c.api().RenderShapes(ctx).RenderShapesRequest(*body).Execute()
}
