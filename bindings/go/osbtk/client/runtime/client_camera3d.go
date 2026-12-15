package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Camera3d is the OsbClient high-level client.
type Camera3d struct {
	api *osbtk.Camera3dService
}

// NewCamera3d creates a Camera3d OsbClient.
func NewCamera3d(api *osbtk.Camera3dService) *Camera3d {
	return &Camera3d{api: api}
}

// IsCamera3d reports whether `value` is a `*Camera3d` client.
func IsCamera3d(value any) bool {
	_, ok := value.(*Camera3d)
	return ok
}

// Create: Create an empty 3D camera value of the requested kind.
//
// ctx: The request context.
// options: Create an empty 3D camera value of the requested kind.
//
// returns: A new 3D camera value
func (c *Camera3d) Create(ctx context.Context, options osbClient.Camera3dCreateOptions) (*osbtk.Camera3dInput, *http.Response, error) {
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
func (c *Camera3d) LinearizeZ(ctx context.Context, options osbClient.Camera3dLinearizeZOptions) (float64, *http.Response, error) {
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
func (c *Camera3d) OpacityAt(ctx context.Context, options osbClient.Camera3dOpacityAtOptions) (float64, *http.Response, error) {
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
func (c *Camera3d) StateAt(ctx context.Context, options osbClient.Camera3dStateOptions) (*osbtk.Camera3dState, *http.Response, error) {
	body := osbtk.NewCamera3dStateRequest(options.Camera, options.Time)
	return c.api.StateAt(ctx).Camera3dStateRequest(*body).Execute()
}

// ToScreenSpace: Project a 3D point through the camera into screen-space x, y, depth and w.
//
// ctx: The request context.
// options: Project a 3D point through the camera into screen-space x, y, depth and w.
//
// returns: The projected screen-space point `(x, y, depth, w)`
func (c *Camera3d) ToScreenSpace(ctx context.Context, options osbClient.Camera3dToScreenSpaceOptions) (*osbtk.Vector4, *http.Response, error) {
	body := osbtk.NewCamera3dToScreenSpaceRequest(options.Camera, options.Point, options.Transform)
	return c.api.ToScreenSpace(ctx).Camera3dToScreenSpaceRequest(*body).Execute()
}
