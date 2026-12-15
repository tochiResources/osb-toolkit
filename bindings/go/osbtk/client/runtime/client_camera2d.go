package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Camera2d is the OsbClient high-level client.
type Camera2d struct {
	api *osbtk.Camera2dService
}

// NewCamera2d creates a Camera2d OsbClient.
func NewCamera2d(api *osbtk.Camera2dService) *Camera2d {
	return &Camera2d{api: api}
}

// IsCamera2d reports whether `value` is a `*Camera2d` client.
func IsCamera2d(value any) bool {
	_, ok := value.(*Camera2d)
	return ok
}

// Create: Create an empty 2D camera value to keyframe in a scene.
//
// ctx: The request context.
//
// returns: A new 2D camera value
func (c *Camera2d) Create(ctx context.Context) (*osbtk.Camera2dInput, *http.Response, error) {
	return c.api.Create(ctx).Execute()
}

// StateAt: Sample a 2D camera's position, zoom and rotation at a time.
//
// ctx: The request context.
// options: A request to sample a 2D camera.
//
// returns: The sampled 2D camera
func (c *Camera2d) StateAt(ctx context.Context, options osbClient.Camera2dStateOptions) (*osbtk.Camera2dState, *http.Response, error) {
	body := osbtk.NewCamera2dStateRequest(options.Camera, options.Time)
	return c.api.StateAt(ctx).Camera2dStateRequest(*body).Execute()
}
