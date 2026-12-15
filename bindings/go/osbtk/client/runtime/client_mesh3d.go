package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Mesh3d is the OsbClient high-level client.
type Mesh3d struct {
	api *osbtk.Mesh3dService
}

// NewMesh3d creates a Mesh3d OsbClient.
func NewMesh3d(api *osbtk.Mesh3dService) *Mesh3d {
	return &Mesh3d{api: api}
}

// IsMesh3d reports whether `value` is a `*Mesh3d` client.
func IsMesh3d(value any) bool {
	_, ok := value.(*Mesh3d)
	return ok
}

// Create: Create a 3D mesh node with optional name, texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 3D mesh node with optional name, texture, origin and bitmap size.
//
// returns: A new 3D mesh node
func (c *Mesh3d) Create(ctx context.Context, options osbClient.Mesh3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewMesh3dCreateRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.Create(ctx).Mesh3dCreateRequest(*body).Execute()
}
