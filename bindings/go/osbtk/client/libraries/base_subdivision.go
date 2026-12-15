package libraries

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// subdivisionBase is the abstract generated base client for Subdivision.
type subdivisionBase struct {
	api *osbtk.SubdivisionService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newSubdivisionBase(api *osbtk.SubdivisionService, session *osbtk.ClientSession, owns bool) *subdivisionBase {
	return &subdivisionBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *subdivisionBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *subdivisionBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Sprite: Subdivide a sprite into cells across a grid for rendering or spatial indexing.
//
// ctx: The request context.
// options: Subdivide a sprite into cells across a grid for rendering or spatial indexing.
//
// returns: The subdivision cells
func (c *subdivisionBase) Sprite(ctx context.Context, options osbClient.SubdivisionOptions) (*osbtk.SubdivisionResult, *http.Response, error) {
	body := osbtk.NewSubdivisionRequest(options.Anchor, options.BitmapSize, options.Context, options.Projection)
	return c.api.Sprite(ctx).SubdivisionRequest(*body).Execute()
}
