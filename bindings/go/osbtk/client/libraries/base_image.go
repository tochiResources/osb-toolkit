package libraries

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// imageBase is the abstract generated base client for Image.
type imageBase struct {
	api *osbtk.ImageService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newImageBase(api *osbtk.ImageService, session *osbtk.ClientSession, owns bool) *imageBase {
	return &imageBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *imageBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *imageBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Info: Read an image's dimensions and format metadata from a file path.
//
// ctx: The request context.
// options: A request carrying a single file path.
//
// returns: The image's metadata
func (c *imageBase) Info(ctx context.Context, options osbClient.PathOptions) (*osbtk.ImageInfo, *http.Response, error) {
	body := osbtk.NewPathRequest(options.Path)
	return c.api.Info(ctx).PathRequest(*body).Execute()
}

// Process: Apply image filters, transforms and effects and write the result to an output path.
//
// ctx: The request context.
// options: An image processing request: read `path`, apply `options`, write `output`.
//
// returns: The processed image's metadata
func (c *imageBase) Process(ctx context.Context, options osbClient.ImageProcessOptions) (*osbtk.ImageInfo, *http.Response, error) {
	body := osbtk.NewImageProcessRequest(options.Options, options.Output, options.Path)
	return c.api.Process(ctx).ImageProcessRequest(*body).Execute()
}
