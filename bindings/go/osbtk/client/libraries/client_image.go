package libraries

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Image is the OsbClient high-level client.
type Image struct {
	api *osbtk.ImageService
}

// NewImage creates a Image OsbClient.
func NewImage(api *osbtk.ImageService) *Image {
	return &Image{api: api}
}

// IsImage reports whether `value` is a `*Image` client.
func IsImage(value any) bool {
	_, ok := value.(*Image)
	return ok
}

// Info: Read an image's dimensions and format metadata from a file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The image's metadata
func (c *Image) Info(ctx context.Context, options osbClient.PathOptions) (*osbtk.ImageInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.Info(ctx).PathRequest(*body).Execute()
}

// Process: Apply image filters, transforms and effects and write the result to an output path.
//
// ctx: The request context.
// options: An image processing request: read `path`, apply `options`, write `output`.
//
// returns: The processed image's metadata
func (c *Image) Process(ctx context.Context, options osbClient.ImageProcessOptions) (*osbtk.ImageInfo, *http.Response, error) {
	body := osbtk.NewImageProcessRequest(options.Options, options.Output, options.Path)
	return c.api.Process(ctx).ImageProcessRequest(*body).Execute()
}
