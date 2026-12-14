package runtime

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Camera3d is the clean high-level client.
type Camera3d struct {
	api *osbtk.Camera3dService
}

func NewCamera3d(api *osbtk.Camera3dService) *Camera3d {
	return &Camera3d{api: api}
}

func IsCamera3d(value any) bool {
	_, ok := value.(*Camera3d)
	return ok
}

// Create: A `Camera3d.create` request.
//
// ctx: The request context.
// options: A `Camera3d.create` request.
//
// returns: A new 3D camera value
func (c *Camera3d) Create(ctx context.Context, options clean.Camera3dCreateOptions) (*osbtk.Camera3dInput, *http.Response, error) {
	body := osbtk.NewCamera3dCreateRequest()
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	return c.api.Create(ctx).Camera3dCreateRequest(*body).Execute()
}

// StateAt: A request to sample a 3D camera.
//
// ctx: The request context.
// options: A request to sample a 3D camera.
//
// returns: The sampled 3D camera
func (c *Camera3d) StateAt(ctx context.Context, options clean.Camera3dStateOptions) (*osbtk.Camera3dState, *http.Response, error) {
	body := osbtk.NewCamera3dStateRequest(options.Camera, options.Time)
	return c.api.StateAt(ctx).Camera3dStateRequest(*body).Execute()
}
