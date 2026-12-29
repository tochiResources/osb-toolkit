package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// vector2Base is the stateless generated base client for Vector2.
type vector2Base struct{}

// api returns the generated Vector2 service bound to the shared stateless native bridge.
func (c vector2Base) api() *osb.Vector2Service {
	return osb.StatelessAPI().Vector2API
}

// Add: Add two 2D vectors.
//
// ctx: The request context.
// options: Add two 2D vectors.
//
// returns: Add two 2D vectors.
func (c vector2Base) Add(ctx context.Context, options osbClient.Vector2AddOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2AddRequest(options.A, options.B)
	value, resp, err := c.api().Add(ctx).Vector2AddRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Distance: Return the distance between two 2D vectors.
//
// ctx: The request context.
// options: Return the distance between two 2D vectors.
//
// returns: Return the distance between two 2D vectors.
func (c vector2Base) Distance(ctx context.Context, options osbClient.Vector2DistanceOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2DistanceRequest(options.A, options.B)
	value, resp, err := c.api().Distance(ctx).Vector2DistanceRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Dot: Compute the dot product of two 2D vectors.
//
// ctx: The request context.
// options: Compute the dot product of two 2D vectors.
//
// returns: Compute the dot product of two 2D vectors.
func (c vector2Base) Dot(ctx context.Context, options osbClient.Vector2DotOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2DotRequest(options.A, options.B)
	value, resp, err := c.api().Dot(ctx).Vector2DotRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Length: Return the length of a 2D vector.
//
// ctx: The request context.
// options: Return the length of a 2D vector.
//
// returns: Return the length of a 2D vector.
func (c vector2Base) Length(ctx context.Context, options osbClient.Vector2LengthOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2LengthRequest(options.Value)
	value, resp, err := c.api().Length(ctx).Vector2LengthRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// LengthSquared: Return the squared length of a 2D vector.
//
// ctx: The request context.
// options: Return the squared length of a 2D vector.
//
// returns: Return the squared length of a 2D vector.
func (c vector2Base) LengthSquared(ctx context.Context, options osbClient.Vector2LengthSquaredOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2LengthSquaredRequest(options.Value)
	value, resp, err := c.api().LengthSquared(ctx).Vector2LengthSquaredRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Lerp: Linearly interpolate between two 2D vectors.
//
// ctx: The request context.
// options: Linearly interpolate between two 2D vectors.
//
// returns: Linearly interpolate between two 2D vectors.
func (c vector2Base) Lerp(ctx context.Context, options osbClient.Vector2LerpOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2LerpRequest(options.A, options.B, options.T)
	value, resp, err := c.api().Lerp(ctx).Vector2LerpRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Max: Return the component-wise maximum of two 2D vectors.
//
// ctx: The request context.
// options: Return the component-wise maximum of two 2D vectors.
//
// returns: Return the component-wise maximum of two 2D vectors.
func (c vector2Base) Max(ctx context.Context, options osbClient.Vector2MaxOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2MaxRequest(options.A, options.B)
	value, resp, err := c.api().Max(ctx).Vector2MaxRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Min: Return the component-wise minimum of two 2D vectors.
//
// ctx: The request context.
// options: Return the component-wise minimum of two 2D vectors.
//
// returns: Return the component-wise minimum of two 2D vectors.
func (c vector2Base) Min(ctx context.Context, options osbClient.Vector2MinOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2MinRequest(options.A, options.B)
	value, resp, err := c.api().Min(ctx).Vector2MinRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Multiply: Multiply two 2D vectors component-wise.
//
// ctx: The request context.
// options: Multiply two 2D vectors component-wise.
//
// returns: Multiply two 2D vectors component-wise.
func (c vector2Base) Multiply(ctx context.Context, options osbClient.Vector2MultiplyOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2MultiplyRequest(options.A, options.B)
	value, resp, err := c.api().Multiply(ctx).Vector2MultiplyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Negate: Negate a 2D vector.
//
// ctx: The request context.
// options: Negate a 2D vector.
//
// returns: Negate a 2D vector.
func (c vector2Base) Negate(ctx context.Context, options osbClient.Vector2NegateOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2NegateRequest(options.Value)
	value, resp, err := c.api().Negate(ctx).Vector2NegateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Normalize: Normalize a 2D vector to unit length.
//
// ctx: The request context.
// options: Normalize a 2D vector to unit length.
//
// returns: Normalize a 2D vector to unit length.
func (c vector2Base) Normalize(ctx context.Context, options osbClient.Vector2NormalizeOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2NormalizeRequest(options.Value)
	value, resp, err := c.api().Normalize(ctx).Vector2NormalizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Perpendicular: Return a 2D vector rotated 90 degrees counter-clockwise.
//
// ctx: The request context.
// options: Return a 2D vector rotated 90 degrees counter-clockwise.
//
// returns: Return a 2D vector rotated 90 degrees counter-clockwise.
func (c vector2Base) Perpendicular(ctx context.Context, options osbClient.Vector2PerpendicularOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2PerpendicularRequest(options.Value)
	value, resp, err := c.api().Perpendicular(ctx).Vector2PerpendicularRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Reflect: Reflect a 2D vector about a normal.
//
// ctx: The request context.
// options: Reflect a 2D vector about a normal.
//
// returns: Reflect a 2D vector about a normal.
func (c vector2Base) Reflect(ctx context.Context, options osbClient.Vector2ReflectOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2ReflectRequest(options.Normal, options.Vector)
	value, resp, err := c.api().Reflect(ctx).Vector2ReflectRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Scale: Scale a 2D vector by a scalar.
//
// ctx: The request context.
// options: Scale a 2D vector by a scalar.
//
// returns: Scale a 2D vector by a scalar.
func (c vector2Base) Scale(ctx context.Context, options osbClient.Vector2ScaleOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2ScaleRequest(options.Factor, options.Value)
	value, resp, err := c.api().Scale(ctx).Vector2ScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Subtract: Subtract two 2D vectors.
//
// ctx: The request context.
// options: Subtract two 2D vectors.
//
// returns: Subtract two 2D vectors.
func (c vector2Base) Subtract(ctx context.Context, options osbClient.Vector2SubtractOptions) (*osb.Vector2, *http.Response, error) {
	body := osb.NewVector2SubtractRequest(options.A, options.B)
	value, resp, err := c.api().Subtract(ctx).Vector2SubtractRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
