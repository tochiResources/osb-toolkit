package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// triangle3dBase is the stateless generated base client for Triangle3d.
type triangle3dBase struct {
	sprite3dBase
}

// api returns the generated Triangle3d service bound to the shared stateless native bridge.
func (c triangle3dBase) api() *osbtk.Triangle3dService {
	return osbtk.StatelessAPI().Triangle3dAPI
}

// Create: Create a 3D triangle node with optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 3D triangle node with optional texture, origin and bitmap size.
//
// returns: A new 3D triangle node
func (c triangle3dBase) Create(ctx context.Context, options osbClient.Triangle3dCreateOptions) (*osbtk.Node3d, *http.Response, error) {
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
	return c.api().Create(ctx).Triangle3dCreateRequest(*body).Execute()
}
