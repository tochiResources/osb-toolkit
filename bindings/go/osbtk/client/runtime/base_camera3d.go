package runtime

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// camera3dBase is the abstract generated base client for Camera3d.
type camera3dBase struct {
	api *osbtk.Camera3dService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newCamera3dBase(api *osbtk.Camera3dService, session *osbtk.ClientSession, owns bool) *camera3dBase {
	return &camera3dBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *camera3dBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *camera3dBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Create: Create an empty 3D camera value of the requested kind.
//
// ctx: The request context.
// options: Create an empty 3D camera value of the requested kind.
//
// returns: A new 3D camera value
func (c *camera3dBase) Create(ctx context.Context, options osbClient.Camera3dCreateOptions) (*osbtk.Camera3dInput, *http.Response, error) {
	body := osbtk.NewCamera3dCreateRequest()
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	return c.api.Create(ctx).Camera3dCreateRequest(*body).Execute()
}

// LinearizeZ: Linearize a normalized device depth value through the camera's clip planes.
//
// ctx: The request context.
// options: Linearize a normalized device depth value through the camera's clip planes.
//
// returns: The linearized depth
func (c *camera3dBase) LinearizeZ(ctx context.Context, options osbClient.Camera3dLinearizeZOptions) (float64, *http.Response, error) {
	body := osbtk.NewCamera3dLinearizeZRequest(options.Camera, options.Z)
	value, resp, err := c.api.LinearizeZ(ctx).Camera3dLinearizeZRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// OpacityAt: Evaluate the camera's near/far distance fade opacity at a depth.
//
// ctx: The request context.
// options: Evaluate the camera's near/far distance fade opacity at a depth.
//
// returns: The distance fade opacity
func (c *camera3dBase) OpacityAt(ctx context.Context, options osbClient.Camera3dOpacityAtOptions) (float64, *http.Response, error) {
	body := osbtk.NewCamera3dOpacityAtRequest(options.Camera, options.Distance)
	value, resp, err := c.api.OpacityAt(ctx).Camera3dOpacityAtRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// StateAt: Sample a 3D camera's projection and view state at a time.
//
// ctx: The request context.
// options: A request to sample a 3D camera.
//
// returns: The sampled 3D camera
func (c *camera3dBase) StateAt(ctx context.Context, options osbClient.Camera3dStateOptions) (*osbtk.Camera3dState, *http.Response, error) {
	body := osbtk.NewCamera3dStateRequest(options.Camera, options.Time)
	return c.api.StateAt(ctx).Camera3dStateRequest(*body).Execute()
}

// ToScreenSpace: Project a 3D point through the camera into screen-space x, y, depth and w.
//
// ctx: The request context.
// options: Project a 3D point through the camera into screen-space x, y, depth and w.
//
// returns: The projected screen-space point `(x, y, depth, w)`
func (c *camera3dBase) ToScreenSpace(ctx context.Context, options osbClient.Camera3dToScreenSpaceOptions) (*osbtk.Vector4, *http.Response, error) {
	body := osbtk.NewCamera3dToScreenSpaceRequest(options.Camera, options.Point, options.Transform)
	return c.api.ToScreenSpace(ctx).Camera3dToScreenSpaceRequest(*body).Execute()
}
