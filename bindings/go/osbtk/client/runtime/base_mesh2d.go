package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// mesh2dBase is the abstract generated base client for Mesh2d.
type mesh2dBase struct {
	api *osbtk.Mesh2dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newMesh2dBase(api *osbtk.Mesh2dService, session *osbtk.ClientSession, owns bool) *mesh2dBase {
	return &mesh2dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *mesh2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *mesh2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Create: Create a 2D mesh node with optional texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 2D mesh node with optional texture, origin and bitmap size.
//
// returns: A new 2D mesh node
func (c *mesh2dBase) Create(ctx context.Context, options osbClient.Mesh2dCreateOptions) (*osbtk.Node2dInput, *http.Response, error) {
	body := osbtk.NewMesh2dCreateRequest()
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
	return c.api.Create(ctx).Mesh2dCreateRequest(*body).Execute()
}
