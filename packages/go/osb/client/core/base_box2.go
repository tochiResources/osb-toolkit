package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// box2Base is the stateless generated base client for Box2.
type box2Base struct{}

// api returns the generated Box2 service bound to the shared stateless native bridge.
func (c box2Base) api() *osb.Box2Service {
	return osb.StatelessAPI().Box2API
}

// Center: Return the center point of a 2D bounding box.
//
// ctx: The request context.
// options: Return the center point of a 2D bounding box.
//
// returns: Return the center point of a 2D bounding box.
func (c box2Base) Center(ctx context.Context, options osbClient.Box2CenterOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewBox2CenterRequest(options.Value)
	value, resp, err := c.api().Center(ctx).Box2CenterRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Contains: Return whether a point lies inside or on a 2D bounding box.
//
// ctx: The request context.
// options: Return whether a point lies inside or on a 2D bounding box.
//
// returns: Return whether a point lies inside or on a 2D bounding box.
func (c box2Base) Contains(ctx context.Context, options osbClient.Box2ContainsOptions) (bool, *http.Response, error) {
	body := osb.NewBox2ContainsRequest(options.Point, options.Value)
	value, resp, err := c.api().Contains(ctx).Box2ContainsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// FromCenterSize: Build a 2D bounding box from its center and size.
//
// ctx: The request context.
// options: Build a 2D bounding box from its center and size.
//
// returns: Build a 2D bounding box from its center and size.
func (c box2Base) FromCenterSize(ctx context.Context, options osbClient.Box2FromCenterSizeOptions) (*osb.Box2, *http.Response, error) {
	body := osb.NewBox2FromCenterSizeRequest(options.Center, options.Size)
	value, resp, err := c.api().FromCenterSize(ctx).Box2FromCenterSizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Size: Return the width and height of a 2D bounding box as a vector.
//
// ctx: The request context.
// options: Return the width and height of a 2D bounding box as a vector.
//
// returns: Return the width and height of a 2D bounding box as a vector.
func (c box2Base) Size(ctx context.Context, options osbClient.Box2SizeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewBox2SizeRequest(options.Value)
	value, resp, err := c.api().Size(ctx).Box2SizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
