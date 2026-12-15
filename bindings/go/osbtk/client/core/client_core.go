package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Core is the OsbClient high-level client.
type Core struct {
	api *osbtk.CoreService
}

// NewCore creates a Core OsbClient.
func NewCore(api *osbtk.CoreService) *Core {
	return &Core{api: api}
}

// IsCore reports whether `value` is a `*Core` client.
func IsCore(value any) bool {
	_, ok := value.(*Core)
	return ok
}

// ApplyEasing: Evaluate a named easing function at a normalized time in 0..1.
//
// ctx: The request context.
// options: An easing evaluation request.
//
// returns: The eased value at `t`
func (c *Core) ApplyEasing(ctx context.Context, options osbClient.ApplyEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewApplyEasingRequest(options.Easing, options.T)
	value, resp, err := c.api.ApplyEasing(ctx).ApplyEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// EasingValue: Evaluate a named easing or cubic-bezier curve at a normalized time in 0..1.
//
// ctx: The request context.
// options: A named-or-custom easing evaluation request.
//
// returns: The eased value at `t` for the named or cubic-bezier easing
func (c *Core) EasingValue(ctx context.Context, options osbClient.EasingValueOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingValueRequest(options.T)
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	value, resp, err := c.api.EasingValue(ctx).EasingValueRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// GetOriginVector: Return the anchor offset vector for an osu! origin at the given image size.
//
// ctx: The request context.
// options: The anchor offset for an origin.
//
// returns: The anchor offset for the origin
func (c *Core) GetOriginVector(ctx context.Context, options osbClient.GetOriginVectorOptions) (*osbtk.Vector2, *http.Response, error) {
	body := osbtk.NewGetOriginVectorRequest(options.Height, options.Origin, options.Width)
	return c.api.GetOriginVector(ctx).GetOriginVectorRequest(*body).Execute()
}

// InScreenBounds: Check whether a rotated sprite's bounds intersect the screen.
//
// ctx: The request context.
// options: Whether a rotated sprite's bounding box intersects the widescreen storyboard area.
//
// returns: Whether the sprite's bounds intersect the screen
func (c *Core) InScreenBounds(ctx context.Context, options osbClient.InScreenBoundsOptions) (bool, *http.Response, error) {
	body := osbtk.NewInScreenBoundsRequest(options.Origin, options.Position, options.Rotation, options.Size)
	value, resp, err := c.api.InScreenBounds(ctx).InScreenBoundsRequest(*body).Execute()
	if err != nil {
		return false, resp, err
	}
	return value.Value, resp, nil
}

// Math: Evaluate a scalar or vector math operation through the stateless math surface.
//
// ctx: The request context.
// options: A stateless math operation: a function name plus its positional arguments.
//
// returns: The stateless math result
func (c *Core) Math(ctx context.Context, options osbClient.MathOptions) (*osbtk.MathResult, *http.Response, error) {
	body := osbtk.NewMathRequest(options.Name)
	if options.Args != nil {
		body.SetArgs(options.Args)
	}
	return c.api.Math(ctx).MathRequest(*body).Execute()
}

// Version: Return the native osbTK engine version string.
//
// ctx: The request context.
//
// returns: The runtime version
func (c *Core) Version(ctx context.Context) (string, *http.Response, error) {
	value, resp, err := c.api.Version(ctx).Execute()
	if err != nil {
		return "", resp, err
	}
	return value.Version, resp, nil
}
