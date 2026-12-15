package runtime

import (
	"context"
	"net/http"

	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// Mesh3d is the clean high-level client.
type Mesh3d struct {
	api *osbtk.Mesh3dService
}

// NewMesh3d creates a Mesh3d clean client.
func NewMesh3d(api *osbtk.Mesh3dService) *Mesh3d {
	return &Mesh3d{api: api}
}

// IsMesh3d reports whether `value` is a `*Mesh3d` client.
func IsMesh3d(value any) bool {
	_, ok := value.(*Mesh3d)
	return ok
}

// Create: A new 3D mesh node
//
// ctx: The request context.
// options: A `Mesh3d.create` request.
//
// returns: A new 3D mesh node
func (c *Mesh3d) Create(ctx context.Context, options clean.Mesh3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewMesh3dCreateRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.Create(ctx).Mesh3dCreateRequest(*body).Execute()
}
