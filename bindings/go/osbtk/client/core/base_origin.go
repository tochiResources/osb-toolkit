package core

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// originBase is the abstract generated base client for Origin.
type originBase struct {
	api *osbtk.OriginService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newOriginBase(api *osbtk.OriginService, session *osbtk.ClientSession, owns bool) *originBase {
	return &originBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *originBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *originBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// Call: Dispatch a raw origin helper by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The vector or boolean returned by the invoked origin helper
func (c *originBase) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
	body := osbtk.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api.Call(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// GetOriginVector: Return an anchor origin's offset vector for an image size.
//
// ctx: The request context.
// options: Return an anchor origin's offset vector for an image size.
//
// returns: The anchor offset vector for the origin
func (c *originBase) GetOriginVector(ctx context.Context, options osbClient.OriginGetOriginVectorOptions) (*osbtk.Vector2, *http.Response, error) {
	body := osbtk.NewOriginGetOriginVectorRequest(options.Height, options.Origin, options.Width)
	value, resp, err := c.api.GetOriginVector(ctx).OriginGetOriginVectorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// InScreenBounds: Check whether a rotated sprite's bounds intersect the screen.
//
// ctx: The request context.
// options: Check whether a rotated sprite's bounds intersect the screen.
//
// returns: Whether the sampled sprite bounds intersect the screen
func (c *originBase) InScreenBounds(ctx context.Context, options osbClient.OriginInScreenBoundsOptions) (bool, *http.Response, error) {
	body := osbtk.NewOriginInScreenBoundsRequest(options.Origin, options.Position, options.Rotation, options.Size)
	value, resp, err := c.api.InScreenBounds(ctx).OriginInScreenBoundsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// ResolveAnchor: Resolve a 2D anchor point relative to an image size and origin.
//
// ctx: The request context.
// options: Resolve a 2D anchor point relative to an image size and origin.
//
// returns: The resolved 2D anchor point
func (c *originBase) ResolveAnchor(ctx context.Context, options osbClient.OriginResolveAnchorOptions) (*osbtk.Vector2, *http.Response, error) {
	body := osbtk.NewOriginResolveAnchorRequest(options.Anchor, options.Height, options.Origin, options.Width)
	value, resp, err := c.api.ResolveAnchor(ctx).OriginResolveAnchorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ResolveAnchor3d: Resolve a 3D anchor point relative to an image size and origin.
//
// ctx: The request context.
// options: Resolve a 3D anchor point relative to an image size and origin.
//
// returns: The resolved 3D anchor point
func (c *originBase) ResolveAnchor3d(ctx context.Context, options osbClient.OriginResolveAnchor3dOptions) (*osbtk.Vector3, *http.Response, error) {
	body := osbtk.NewOriginResolveAnchor3dRequest(options.Anchor, options.Height, options.Origin, options.Width)
	value, resp, err := c.api.ResolveAnchor3d(ctx).OriginResolveAnchor3dRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
