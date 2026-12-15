package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// line2dBase is the abstract generated base client for Line2d.
type line2dBase struct {
	api *osbtk.Line2dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newLine2dBase(api *osbtk.Line2dService, session *osbtk.ClientSession, owns bool) *line2dBase {
	return &line2dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *line2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *line2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Create: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D line node referencing a line texture with optional origin and bitmap size.
//
// returns: A new 2D line node
func (c *line2dBase) Create(ctx context.Context, options osbClient.Line2dCreateOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewLine2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Create(ctx).Line2dCreateRequest(*body).Execute()
}
