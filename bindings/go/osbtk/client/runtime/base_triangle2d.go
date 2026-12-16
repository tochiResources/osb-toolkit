package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// triangle2dBase is the stateless generated base client for Triangle2d.
type triangle2dBase struct {
	sprite2dBase
}

// api returns the generated Triangle2d service bound to the shared stateless native bridge.
func (c triangle2dBase) api() *osbtk.Triangle2dService {
	return osbtk.StatelessAPI().Triangle2dAPI
}

// Create: Create a 2D triangle node with optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D triangle node with optional texture, origin and bitmap size.
//
// returns: A new 2D triangle node
func (c triangle2dBase) Create(ctx context.Context, options osbClient.Triangle2dCreateOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewTriangle2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api().Create(ctx).Triangle2dCreateRequest(*body).Execute()
}
