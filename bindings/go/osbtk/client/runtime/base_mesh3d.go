package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// mesh3dBase is the abstract generated base client for Mesh3d.
type mesh3dBase struct {
	api *osbtk.Mesh3dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newMesh3dBase(api *osbtk.Mesh3dService, session *osbtk.ClientSession, owns bool) *mesh3dBase {
	return &mesh3dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *mesh3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *mesh3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Create: Create a 3D mesh node with optional name, texture, origin and bitmap size.
//
// ctx: The request context.
// options: Create a 3D mesh node with optional name, texture, origin and bitmap size.
//
// returns: A new 3D mesh node
func (c *mesh3dBase) Create(ctx context.Context, options osbClient.Mesh3dCreateOptions) (*osbtk.Node3dInput, *http.Response, error) {
	body := osbtk.NewMesh3dCreateRequest()
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	return c.api.Create(ctx).Mesh3dCreateRequest(*body).Execute()
}
