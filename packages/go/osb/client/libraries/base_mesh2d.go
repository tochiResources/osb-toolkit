package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// mesh2dBase is the stateless generated base client for Mesh2d.
type mesh2dBase struct {
	sprite2dBase
}

// api returns the generated Mesh2d service bound to the shared stateless native bridge.
func (c mesh2dBase) api() *osb.Mesh2dService {
	return osb.StatelessAPI().Mesh2dAPI
}

// Create: Create a 2D mesh node with optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D mesh node with optional texture, origin and bitmap size.
//
// returns: A new 2D mesh node
func (c mesh2dBase) Create(ctx context.Context, options osbClient.Mesh2dCreateOptions) (*osb.Node2d, *http.Response, error) {
	body := osb.NewMesh2dCreateRequest()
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
	return c.api().Create(ctx).Mesh2dCreateRequest(*body).Execute()
}
