package runtime

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// storyboardObjectGeneratorBase is the abstract generated base client for StoryboardObjectGenerator.
type storyboardObjectGeneratorBase struct {
	api         *osb.StoryboardObjectGeneratorService
	value       any
	session     *osb.ClientSession
	ownsSession bool
	closed      bool
}

func newStoryboardObjectGeneratorBase(api *osb.StoryboardObjectGeneratorService, session *osb.ClientSession, owns bool, values ...any) *storyboardObjectGeneratorBase {
	var value any
	if len(values) > 0 {
		value = values[0]
	}
	return &storyboardObjectGeneratorBase{api: api, session: session, ownsSession: owns, value: value}
}

// Close releases this client's native bridge if it owns one.
func (c *storyboardObjectGeneratorBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *storyboardObjectGeneratorBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// GetLayer2d: Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
//
// ctx: The request context.
// options: Resolve or create a layer by name or index.
//
// returns: Resolve or create a storyboard layer by name or index and bind it to the 2D object model.
func (c *storyboardObjectGeneratorBase) GetLayer2d(ctx context.Context, options osbClient.LayerHandleOptions) (*Layer2d, *http.Response, error) {
	body := osb.NewLayerHandleRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.OsbLayer != nil {
		body.SetOsbLayer(*options.OsbLayer)
	}
	value, resp, err := c.api.GetLayer2d(ctx).LayerHandleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Layer2d", value).(*Layer2d), resp, nil
}

// GetLayer3d: Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
//
// ctx: The request context.
// options: Resolve or create a layer by name or index.
//
// returns: Resolve or create a storyboard layer by name or index and bind it to the 3D object model.
func (c *storyboardObjectGeneratorBase) GetLayer3d(ctx context.Context, options osbClient.LayerHandleOptions) (*Layer3d, *http.Response, error) {
	body := osb.NewLayerHandleRequest()
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Name != nil {
		body.SetName(*options.Name)
	}
	if options.OsbLayer != nil {
		body.SetOsbLayer(*options.OsbLayer)
	}
	value, resp, err := c.api.GetLayer3d(ctx).LayerHandleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return newRuntimeValueClient(c.session, "Layer3d", value).(*Layer3d), resp, nil
}
