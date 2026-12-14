package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Mesh3d is the clean high-level client.
type Mesh3d struct {
	api *osbtk.Mesh3dService
}

func NewMesh3d(api *osbtk.Mesh3dService) *Mesh3d {
	return &Mesh3d{api: api}
}

func IsMesh3d(value any) bool {
	_, ok := value.(*Mesh3d)
	return ok
}

// Create: A `Mesh3d.create` request.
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
