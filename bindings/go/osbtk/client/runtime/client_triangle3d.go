package runtime

import (
	"context"
	"net/http"

	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Triangle3d is the clean high-level client.
type Triangle3d struct {
	api *osbtk.Triangle3dService
}

// NewTriangle3d creates a Triangle3d clean client.
func NewTriangle3d(api *osbtk.Triangle3dService) *Triangle3d {
	return &Triangle3d{api: api}
}

// IsTriangle3d reports whether `value` is a `*Triangle3d` client.
func IsTriangle3d(value any) bool {
	_, ok := value.(*Triangle3d)
	return ok
}

// Create: A new 3D triangle node
//
// ctx: The request context.
// options: A `Triangle3d.create` request.
//
// returns: A new 3D triangle node
func (c *Triangle3d) Create(ctx context.Context, options clean.Triangle3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewTriangle3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Create(ctx).Triangle3dCreateRequest(*body).Execute()
}
