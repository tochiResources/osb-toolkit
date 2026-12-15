package runtime

import (
	"context"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"net/http"
)

// camera2dBase is the stateless generated base client for Camera2d.
type camera2dBase struct{}

// api returns the generated Camera2d service bound to the shared stateless native bridge.
func (c camera2dBase) api() *osbtk.Camera2dService {
	return osbtk.StatelessAPI().Camera2dAPI
}

// Create: Create an empty 2D camera value to keyframe in a scene.
//
// ctx: The request context.
//
// returns: A new 2D camera value
func (c camera2dBase) Create(ctx context.Context) (*osbtk.Camera2dInput, *http.Response, error) {
	return c.api().Create(ctx).Execute()
}

// StateAt: Sample a 2D camera's position, zoom and rotation at a time.
//
// ctx: The request context.
// options: A request to sample a 2D camera.
//
// returns: The sampled 2D camera
func (c camera2dBase) StateAt(ctx context.Context, options osbClient.Camera2dStateOptions) (*osbtk.Camera2dState, *http.Response, error) {
	body := osbtk.NewCamera2dStateRequest(options.Camera, options.Time)
	return c.api().StateAt(ctx).Camera2dStateRequest(*body).Execute()
}
