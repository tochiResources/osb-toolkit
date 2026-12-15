package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// triangle2dBase is the abstract generated base client for Triangle2d.
type triangle2dBase struct {
	api *osbtk.Triangle2dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newTriangle2dBase(api *osbtk.Triangle2dService, session *osbtk.ClientSession, owns bool) *triangle2dBase {
	return &triangle2dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *triangle2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *triangle2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Create: Create a 2D triangle node with optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D triangle node with optional texture, origin and bitmap size.
//
// returns: A new 2D triangle node
func (c *triangle2dBase) Create(ctx context.Context, options osbClient.Triangle2dCreateOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewTriangle2dCreateRequest(options.TexturePath)
	if options.BitmapSize != nil {
		body.SetBitmapSize(options.BitmapSize)
	}
	if options.Origin != nil {
		body.SetOrigin(*options.Origin)
	}
	return c.api.Create(ctx).Triangle2dCreateRequest(*body).Execute()
}
