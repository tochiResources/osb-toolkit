package libraries

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// camera2dBase is the stateless generated base client for Camera2d.
type camera2dBase struct{}

// api returns the generated Camera2d service bound to the shared stateless native bridge.
func (c camera2dBase) api() *osb.Camera2dService {
	return osb.StatelessAPI().Camera2dAPI
}

// Create: Create an empty 2D camera value to add to a world.
//
// ctx: The request context.
//
// returns: A new 2D camera value
func (c camera2dBase) Create(ctx context.Context) (*osb.Camera2d, *http.Response, error) {
	return c.api().Create(ctx).Execute()
}

// StateAt: Sample a 2D camera's position, zoom and rotation at a time.
//
// ctx: The request context.
// options: A request to sample a 2D camera.
//
// returns: The sampled 2D camera
func (c camera2dBase) StateAt(ctx context.Context, options osbClient.Camera2dStateOptions) (*osb.Camera2dState, *http.Response, error) {
	body := osb.NewCamera2dStateRequest(options.Camera, options.Time)
	return c.api().StateAt(ctx).Camera2dStateRequest(*body).Execute()
}
