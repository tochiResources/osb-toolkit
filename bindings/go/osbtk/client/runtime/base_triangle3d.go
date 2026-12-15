package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// triangle3dBase is the abstract generated base client for Triangle3d.
type triangle3dBase struct {
	api *osbtk.Triangle3dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newTriangle3dBase(api *osbtk.Triangle3dService, session *osbtk.ClientSession, owns bool) *triangle3dBase {
	return &triangle3dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *triangle3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *triangle3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Create: Create a 3D triangle node with optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 3D triangle node with optional texture, origin and bitmap size.
//
// returns: A new 3D triangle node
func (c *triangle3dBase) Create(ctx context.Context, options osbClient.Triangle3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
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
	return c.api.Create(ctx).Triangle3dCreateRequest(*body).Execute()
}
