package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// vector4Base is the stateless generated base client for Vector4.
type vector4Base struct{}

// api returns the generated Vector4 service bound to the shared stateless native bridge.
func (c vector4Base) api() *osb.Vector4Service {
	return osb.StatelessAPI().Vector4API
}

// Add: Add two 4D vectors.
//
// ctx: The request context.
// options: Add two 4D vectors.
//
// returns: Add two 4D vectors.
func (c vector4Base) Add(ctx context.Context, options osbClient.Vector4AddOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewVector4AddRequest(options.A, options.B)
	value, resp, err := c.api().Add(ctx).Vector4AddRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Dot: Compute the dot product of two 4D vectors.
//
// ctx: The request context.
// options: Compute the dot product of two 4D vectors.
//
// returns: Compute the dot product of two 4D vectors.
func (c vector4Base) Dot(ctx context.Context, options osbClient.Vector4DotOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewVector4DotRequest(options.A, options.B)
	value, resp, err := c.api().Dot(ctx).Vector4DotRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Length: Return the length of a 4D vector.
//
// ctx: The request context.
// options: Return the length of a 4D vector.
//
// returns: Return the length of a 4D vector.
func (c vector4Base) Length(ctx context.Context, options osbClient.Vector4LengthOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewVector4LengthRequest(options.Value)
	value, resp, err := c.api().Length(ctx).Vector4LengthRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Normalize: Normalize a 4D vector to unit length.
//
// ctx: The request context.
// options: Normalize a 4D vector to unit length.
//
// returns: Normalize a 4D vector to unit length.
func (c vector4Base) Normalize(ctx context.Context, options osbClient.Vector4NormalizeOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewVector4NormalizeRequest(options.Value)
	value, resp, err := c.api().Normalize(ctx).Vector4NormalizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Scale: Scale a 4D vector by a scalar.
//
// ctx: The request context.
// options: Scale a 4D vector by a scalar.
//
// returns: Scale a 4D vector by a scalar.
func (c vector4Base) Scale(ctx context.Context, options osbClient.Vector4ScaleOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewVector4ScaleRequest(options.Factor, options.Value)
	value, resp, err := c.api().Scale(ctx).Vector4ScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Subtract: Subtract two 4D vectors.
//
// ctx: The request context.
// options: Subtract two 4D vectors.
//
// returns: Subtract two 4D vectors.
func (c vector4Base) Subtract(ctx context.Context, options osbClient.Vector4SubtractOptions) (*osb.Vector4, *http.Response, error) {
	body := osb.NewVector4SubtractRequest(options.A, options.B)
	value, resp, err := c.api().Subtract(ctx).Vector4SubtractRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
