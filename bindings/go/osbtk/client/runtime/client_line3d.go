package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Line3d is the clean high-level client.
type Line3d struct {
	api *osbtk.Line3dService
}

func NewLine3d(api *osbtk.Line3dService) *Line3d {
	return &Line3d{api: api}
}

func IsLine3d(value any) bool {
	_, ok := value.(*Line3d)
	return ok
}

// Create: A `Line3d.create` request.
//
// ctx: The request context.
// options: A `Line3d.create` request.
//
// returns: A new 3D line node
func (c *Line3d) Create(ctx context.Context, options clean.Line3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewLine3dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Create(ctx).Line3dCreateRequest(*body).Execute()
}
