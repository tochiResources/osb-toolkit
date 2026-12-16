package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// line2dBase is the stateless generated base client for Line2d.
type line2dBase struct {
	sprite2dBase
}

// api returns the generated Line2d service bound to the shared stateless native bridge.
func (c line2dBase) api() *osbtk.Line2dService {
	return osbtk.StatelessAPI().Line2dAPI
}

// Create: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// returns: A new 2D line node
func (c line2dBase) Create(ctx context.Context, options osbClient.Line2dCreateOptions) (*osbtk.Node2d, *http.Response, error) {
	body := osbtk.NewLine2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api().Create(ctx).Line2dCreateRequest(*body).Execute()
}
