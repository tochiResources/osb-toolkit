package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Line2d is the OsbClient high-level client.
type Line2d struct {
	api *osbtk.Line2dService
}

// NewLine2d creates a Line2d OsbClient.
func NewLine2d(api *osbtk.Line2dService) *Line2d {
	return &Line2d{api: api}
}

// IsLine2d reports whether `value` is a `*Line2d` client.
func IsLine2d(value any) bool {
	_, ok := value.(*Line2d)
	return ok
}

// Create: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// returns: A new 2D line node
func (c *Line2d) Create(ctx context.Context, options osbClient.Line2dCreateOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewLine2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Create(ctx).Line2dCreateRequest(*body).Execute()
}
