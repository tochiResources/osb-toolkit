package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Triangle2d is the OsbClient high-level client.
type Triangle2d struct {
	api *osbtk.Triangle2dService
}

// NewTriangle2d creates a Triangle2d OsbClient.
func NewTriangle2d(api *osbtk.Triangle2dService) *Triangle2d {
	return &Triangle2d{api: api}
}

// IsTriangle2d reports whether `value` is a `*Triangle2d` client.
func IsTriangle2d(value any) bool {
	_, ok := value.(*Triangle2d)
	return ok
}

// Create: Create a 2D triangle node with optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D triangle node with optional texture, origin and bitmap size.
//
// returns: A new 2D triangle node
func (c *Triangle2d) Create(ctx context.Context, options osbClient.Triangle2dCreateOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewTriangle2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Create(ctx).Triangle2dCreateRequest(*body).Execute()
}
