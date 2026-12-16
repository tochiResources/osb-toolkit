package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/bindings/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osb/client/options"
	"net/http"
)

// originBase is the stateless generated base client for Origin.
type originBase struct{}

// api returns the generated Origin service bound to the shared stateless native bridge.
func (c originBase) api() *osb.OriginService {
	return osb.StatelessAPI().OriginAPI
}

// Call: Dispatch a raw origin helper by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The vector or boolean returned by the invoked origin helper
func (c originBase) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
	body := osb.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api().Call(ctx).HelperRequest(*body).Execute()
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
func (c originBase) GetOriginVector(ctx context.Context, options osbClient.OriginGetOriginVectorOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewOriginGetOriginVectorRequest(options.Height, options.Origin, options.Width)
	value, resp, err := c.api().GetOriginVector(ctx).OriginGetOriginVectorRequest(*body).Execute()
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
func (c originBase) InScreenBounds(ctx context.Context, options osbClient.OriginInScreenBoundsOptions) (bool, *http.Response, error) {
	body := osb.NewOriginInScreenBoundsRequest(options.Origin, options.Position, options.Rotation, options.Size)
	value, resp, err := c.api().InScreenBounds(ctx).OriginInScreenBoundsRequest(*body).Execute()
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
func (c originBase) ResolveAnchor(ctx context.Context, options osbClient.OriginResolveAnchorOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewOriginResolveAnchorRequest(options.Anchor, options.Height, options.Origin, options.Width)
	value, resp, err := c.api().ResolveAnchor(ctx).OriginResolveAnchorRequest(*body).Execute()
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
func (c originBase) ResolveAnchor3d(ctx context.Context, options osbClient.OriginResolveAnchor3dOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewOriginResolveAnchor3dRequest(options.Anchor, options.Height, options.Origin, options.Width)
	value, resp, err := c.api().ResolveAnchor3d(ctx).OriginResolveAnchor3dRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
