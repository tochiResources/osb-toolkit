package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// line2dBase is the stateless generated base client for Line2d.
type line2dBase struct {
	sprite2dBase
}

// api returns the generated Line2d service bound to the shared stateless native bridge.
func (c line2dBase) api() *osb.Line2dService {
	return osb.StatelessAPI().Line2dAPI
}

// Create: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// returns: A new 2D line node
func (c line2dBase) Create(ctx context.Context, options osbClient.Line2dCreateOptions) (*osb.Node2d, *http.Response, error) {
	body := osb.NewLine2dCreateRequest(options.TexturePath)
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
