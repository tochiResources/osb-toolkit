package libraries

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// imageBase is the stateless generated base client for Image.
type imageBase struct{}

// api returns the generated Image service bound to the shared stateless native bridge.
func (c imageBase) api() *osbtk.ImageService {
	return osbtk.StatelessAPI().ImageAPI
}

// Info: Read an image's dimensions and format metadata from a file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The image's metadata
func (c imageBase) Info(ctx context.Context, options osbClient.PathOptions) (*osbtk.ImageInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api().Info(ctx).PathRequest(*body).Execute()
}

// Process: Apply image filters, transforms and effects and write the result to an output path.
//
// ctx: The request context.
// options: An image processing request: read `path`, apply `options`, write `output`.
//
// returns: The processed image's metadata
func (c imageBase) Process(ctx context.Context, options osbClient.ImageProcessOptions) (*osbtk.ImageInfo, *http.Response, error) {
	body := osbtk.NewImageProcessRequest(options.Options, options.Output, options.Path)
	return c.api().Process(ctx).ImageProcessRequest(*body).Execute()
}
