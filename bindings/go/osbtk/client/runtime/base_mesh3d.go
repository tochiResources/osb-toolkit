package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// mesh3dBase is the stateless generated base client for Mesh3d.
type mesh3dBase struct {
	sprite3dBase
}

// api returns the generated Mesh3d service bound to the shared stateless native bridge.
func (c mesh3dBase) api() *osbtk.Mesh3dService {
	return osbtk.StatelessAPI().Mesh3dAPI
}

// Create: Create a 3D mesh node with optional name, texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 3D mesh node with optional name, texture, origin and bitmap size.
//
// returns: A new 3D mesh node
func (c mesh3dBase) Create(ctx context.Context, options osbClient.Mesh3dCreateOptions) (*osbtk.Node3d, *http.Response, error) {
	body := osbtk.NewMesh3dCreateRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api().Create(ctx).Mesh3dCreateRequest(*body).Execute()
}
