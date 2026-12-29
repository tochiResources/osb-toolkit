package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// vector3Base is the stateless generated base client for Vector3.
type vector3Base struct{}

// api returns the generated Vector3 service bound to the shared stateless native bridge.
func (c vector3Base) api() *osb.Vector3Service {
	return osb.StatelessAPI().Vector3API
}

// Add: Add two 3D vectors.
//
// ctx: The request context.
// options: Add two 3D vectors.
//
// returns: Add two 3D vectors.
func (c vector3Base) Add(ctx context.Context, options osbClient.Vector3AddOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3AddRequest(options.A, options.B)
	value, resp, err := c.api().Add(ctx).Vector3AddRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Cross: Compute the cross product of two 3D vectors.
//
// ctx: The request context.
// options: Compute the cross product of two 3D vectors.
//
// returns: Compute the cross product of two 3D vectors.
func (c vector3Base) Cross(ctx context.Context, options osbClient.Vector3CrossOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3CrossRequest(options.A, options.B)
	value, resp, err := c.api().Cross(ctx).Vector3CrossRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Dot: Compute the dot product of two 3D vectors.
//
// ctx: The request context.
// options: Compute the dot product of two 3D vectors.
//
// returns: Compute the dot product of two 3D vectors.
func (c vector3Base) Dot(ctx context.Context, options osbClient.Vector3DotOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3DotRequest(options.A, options.B)
	value, resp, err := c.api().Dot(ctx).Vector3DotRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Length: Return the length of a 3D vector.
//
// ctx: The request context.
// options: Return the length of a 3D vector.
//
// returns: Return the length of a 3D vector.
func (c vector3Base) Length(ctx context.Context, options osbClient.Vector3LengthOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3LengthRequest(options.Value)
	value, resp, err := c.api().Length(ctx).Vector3LengthRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Lerp: Linearly interpolate between two 3D vectors.
//
// ctx: The request context.
// options: Linearly interpolate between two 3D vectors.
//
// returns: Linearly interpolate between two 3D vectors.
func (c vector3Base) Lerp(ctx context.Context, options osbClient.Vector3LerpOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3LerpRequest(options.A, options.B, options.T)
	value, resp, err := c.api().Lerp(ctx).Vector3LerpRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Multiply: Multiply two 3D vectors component-wise.
//
// ctx: The request context.
// options: Multiply two 3D vectors component-wise.
//
// returns: Multiply two 3D vectors component-wise.
func (c vector3Base) Multiply(ctx context.Context, options osbClient.Vector3MultiplyOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3MultiplyRequest(options.A, options.B)
	value, resp, err := c.api().Multiply(ctx).Vector3MultiplyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Negate: Negate a 3D vector.
//
// ctx: The request context.
// options: Negate a 3D vector.
//
// returns: Negate a 3D vector.
func (c vector3Base) Negate(ctx context.Context, options osbClient.Vector3NegateOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3NegateRequest(options.Value)
	value, resp, err := c.api().Negate(ctx).Vector3NegateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Normalize: Normalize a 3D vector to unit length.
//
// ctx: The request context.
// options: Normalize a 3D vector to unit length.
//
// returns: Normalize a 3D vector to unit length.
func (c vector3Base) Normalize(ctx context.Context, options osbClient.Vector3NormalizeOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3NormalizeRequest(options.Value)
	value, resp, err := c.api().Normalize(ctx).Vector3NormalizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Scale: Scale a 3D vector by a scalar.
//
// ctx: The request context.
// options: Scale a 3D vector by a scalar.
//
// returns: Scale a 3D vector by a scalar.
func (c vector3Base) Scale(ctx context.Context, options osbClient.Vector3ScaleOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3ScaleRequest(options.Factor, options.Value)
	value, resp, err := c.api().Scale(ctx).Vector3ScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Subtract: Subtract two 3D vectors.
//
// ctx: The request context.
// options: Subtract two 3D vectors.
//
// returns: Subtract two 3D vectors.
func (c vector3Base) Subtract(ctx context.Context, options osbClient.Vector3SubtractOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3SubtractRequest(options.A, options.B)
	value, resp, err := c.api().Subtract(ctx).Vector3SubtractRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Xy: Return the XY components of a 3D vector.
//
// ctx: The request context.
// options: Return the XY components of a 3D vector.
//
// returns: Return the XY components of a 3D vector.
func (c vector3Base) Xy(ctx context.Context, options osbClient.Vector3XyOptions) (*osb.Vector3, *http.Response, error) {
	body := osb.NewVector3XyRequest(options.Value)
	value, resp, err := c.api().Xy(ctx).Vector3XyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
