package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// camera2dBase is the abstract generated base client for Camera2d.
type camera2dBase struct {
	api *osbtk.Camera2dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newCamera2dBase(api *osbtk.Camera2dService, session *osbtk.ClientSession, owns bool) *camera2dBase {
	return &camera2dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *camera2dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *camera2dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Create: Create an empty 2D camera value to keyframe in a scene.
//
// ctx: The request context.
//
// returns: A new 2D camera value
func (c *camera2dBase) Create(ctx context.Context) (*osbtk.Camera2dInput, *http.Response, error) {
	return c.api.Create(ctx).Execute()
}

// StateAt: Sample a 2D camera's position, zoom and rotation at a time.
//
// ctx: The request context.
// options: A request to sample a 2D camera.
//
// returns: The sampled 2D camera
func (c *camera2dBase) StateAt(ctx context.Context, options osbClient.Camera2dStateOptions) (*osbtk.Camera2dState, *http.Response, error) {
	body := osbtk.NewCamera2dStateRequest(options.Camera, options.Time)
	return c.api.StateAt(ctx).Camera2dStateRequest(*body).Execute()
}
