package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Mesh2d is the OsbClient high-level client.
type Mesh2d struct {
	api *osbtk.Mesh2dService
}

// NewMesh2d creates a Mesh2d OsbClient.
func NewMesh2d(api *osbtk.Mesh2dService) *Mesh2d {
	return &Mesh2d{api: api}
}

// IsMesh2d reports whether `value` is a `*Mesh2d` client.
func IsMesh2d(value any) bool {
	_, ok := value.(*Mesh2d)
	return ok
}

// Create: Create a 2D mesh node with optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D mesh node with optional texture, origin and bitmap size.
//
// returns: A new 2D mesh node
func (c *Mesh2d) Create(ctx context.Context, options osbClient.Mesh2dCreateOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewMesh2dCreateRequest()
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	if options.TexturePath != nil {
		body.SetTexturePath(*options.TexturePath)
	}
	return c.api.Create(ctx).Mesh2dCreateRequest(*body).Execute()
}
