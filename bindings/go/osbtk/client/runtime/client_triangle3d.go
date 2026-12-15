package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Triangle3d is the OsbClient high-level client.
type Triangle3d struct {
	api *osbtk.Triangle3dService
}

// NewTriangle3d creates a Triangle3d OsbClient.
func NewTriangle3d(api *osbtk.Triangle3dService) *Triangle3d {
	return &Triangle3d{api: api}
}

// IsTriangle3d reports whether `value` is a `*Triangle3d` client.
func IsTriangle3d(value any) bool {
	_, ok := value.(*Triangle3d)
	return ok
}

// Create: Create a 3D triangle node with optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 3D triangle node with optional texture, origin and bitmap size.
//
// returns: A new 3D triangle node
func (c *Triangle3d) Create(ctx context.Context, options osbClient.Triangle3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewTriangle3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Create(ctx).Triangle3dCreateRequest(*body).Execute()
}
