package libraries

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// orientationBase is the abstract generated base client for Orientation.
type orientationBase struct {
	api *osbtk.OrientationService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newOrientationBase(api *osbtk.OrientationService, session *osbtk.ClientSession, owns bool) *orientationBase {
	return &orientationBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *orientationBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *orientationBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Resolve: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
//
// ctx: The request context.
// options: Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
//
// returns: The resolved screen rotation and scale
func (c *orientationBase) Resolve(ctx context.Context, options osbClient.OrientationResolveOptions) (*osbtk.ResolvedSpriteOutput, *http.Response, error) {
	body := osbtk.NewOrientationResolveRequest(options.Context, options.Orientation)
	return c.api.Resolve(ctx).OrientationResolveRequest(*body).Execute()
}
