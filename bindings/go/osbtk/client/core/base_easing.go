package core

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// easingBase is the abstract generated base client for Easing.
type easingBase struct {
	api *osbtk.EasingService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newEasingBase(api *osbtk.EasingService, session *osbtk.ClientSession, owns bool) *easingBase {
	return &easingBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *easingBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *easingBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AmplifyBezier: Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
//
// ctx: The request context.
// options: Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
//
// returns: The amplified cubic-bezier easing value at `t`
func (c *easingBase) AmplifyBezier(ctx context.Context, options osbClient.EasingAmplifyBezierOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingAmplifyBezierRequest(options.T, options.X1, options.X2, options.Y1, options.Y2)
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	value, resp, err := c.api.AmplifyBezier(ctx).EasingAmplifyBezierRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// AmplifyEasing: Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
//
// ctx: The request context.
// options: Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
//
// returns: The amplified easing value
func (c *easingBase) AmplifyEasing(ctx context.Context, options osbClient.EasingAmplifyEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingAmplifyEasingRequest(options.Amount, options.Easing, options.T)
	value, resp, err := c.api.AmplifyEasing(ctx).EasingAmplifyEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// BezierValue: Evaluate a cubic-bezier easing curve at normalized time t.
//
// ctx: The request context.
// options: Evaluate a cubic-bezier easing curve at normalized time t.
//
// returns: The cubic-bezier easing value at `t`
func (c *easingBase) BezierValue(ctx context.Context, options osbClient.EasingBezierValueOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingBezierValueRequest(options.T, options.X1, options.X2, options.Y1, options.Y2)
	value, resp, err := c.api.BezierValue(ctx).EasingBezierValueRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// BlendEasing: Blend the outputs of two easing functions by an amount in 0..1.
//
// ctx: The request context.
// options: Blend the outputs of two easing functions by an amount in 0..1.
//
// returns: The blended easing value
func (c *easingBase) BlendEasing(ctx context.Context, options osbClient.EasingBlendEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingBlendEasingRequest(options.A, options.B, options.T)
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	value, resp, err := c.api.BlendEasing(ctx).EasingBlendEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// Call: Dispatch a raw easing helper by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The scalar easing value or sample list returned by the invoked easing helper
func (c *easingBase) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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

// ComposeEasing: Compose two easing functions as outer(inner(t)).
//
// ctx: The request context.
// options: Compose two easing functions as outer(inner(t)).
//
// returns: The composed easing value
func (c *easingBase) ComposeEasing(ctx context.Context, options osbClient.EasingComposeEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingComposeEasingRequest(options.Inner, options.Outer, options.T)
	value, resp, err := c.api.ComposeEasing(ctx).EasingComposeEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// MirrorEasing: Mirror an easing about t = 0.5 while keeping the endpoints fixed.
//
// ctx: The request context.
// options: Mirror an easing about t = 0.5 while keeping the endpoints fixed.
//
// returns: The mirrored easing value
func (c *easingBase) MirrorEasing(ctx context.Context, options osbClient.EasingMirrorEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingMirrorEasingRequest(options.Easing, options.T)
	value, resp, err := c.api.MirrorEasing(ctx).EasingMirrorEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// PingPongEasing: Run an easing forward over the first half and backward over the second.
//
// ctx: The request context.
// options: Run an easing forward over the first half and backward over the second.
//
// returns: The ping-ponged easing value
func (c *easingBase) PingPongEasing(ctx context.Context, options osbClient.EasingPingPongEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingPingPongEasingRequest(options.Easing, options.T)
	value, resp, err := c.api.PingPongEasing(ctx).EasingPingPongEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RemapEasing: Evaluate a piecewise easing remap defined by segments.
//
// ctx: The request context.
// options: Evaluate a piecewise easing remap defined by segments.
//
// returns: The remapped easing value
func (c *easingBase) RemapEasing(ctx context.Context, options osbClient.EasingRemapEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingRemapEasingRequest(options.Segments, options.T)
	value, resp, err := c.api.RemapEasing(ctx).EasingRemapEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// RepeatEasing: Tile an easing function a number of times across normalized time.
//
// ctx: The request context.
// options: Tile an easing function a number of times across normalized time.
//
// returns: The repeated easing value
func (c *easingBase) RepeatEasing(ctx context.Context, options osbClient.EasingRepeatEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingRepeatEasingRequest(options.Easing, options.T)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	value, resp, err := c.api.RepeatEasing(ctx).EasingRepeatEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ReverseEasing: Time-reverse an easing function while keeping the endpoints fixed.
//
// ctx: The request context.
// options: Time-reverse an easing function while keeping the endpoints fixed.
//
// returns: The time-reversed easing value
func (c *easingBase) ReverseEasing(ctx context.Context, options osbClient.EasingReverseEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingReverseEasingRequest(options.Easing, options.T)
	value, resp, err := c.api.ReverseEasing(ctx).EasingReverseEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// SampleBezier: Sample a cubic-bezier easing curve into a list of values.
//
// ctx: The request context.
// options: Sample a cubic-bezier easing curve into a list of values.
//
// returns: The evenly spaced cubic-bezier samples
func (c *easingBase) SampleBezier(ctx context.Context, options osbClient.EasingSampleBezierOptions) ([]float64, *http.Response, error) {
	body := osbtk.NewEasingSampleBezierRequest(options.X1, options.X2, options.Y1, options.Y2)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	value, resp, err := c.api.SampleBezier(ctx).EasingSampleBezierRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// SampleEasing: Sample a named easing function into a list of evenly spaced values.
//
// ctx: The request context.
// options: Sample a named easing function into a list of evenly spaced values.
//
// returns: The evenly spaced easing samples
func (c *easingBase) SampleEasing(ctx context.Context, options osbClient.EasingSampleEasingOptions) ([]float64, *http.Response, error) {
	body := osbtk.NewEasingSampleEasingRequest(options.Easing)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	value, resp, err := c.api.SampleEasing(ctx).EasingSampleEasingRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// StaggerEasing: Return the stagger offset for an element index and step.
//
// ctx: The request context.
// options: Return the stagger offset for an element index and step.
//
// returns: The stagger offset in milliseconds
func (c *easingBase) StaggerEasing(ctx context.Context, options osbClient.EasingStaggerEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingStaggerEasingRequest(options.Index, options.Step)
	value, resp, err := c.api.StaggerEasing(ctx).EasingStaggerEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// StretchEasing: Evaluate an easing over a subrange by remapping normalized time before applying it.
//
// ctx: The request context.
// options: Evaluate an easing over a subrange by remapping normalized time before applying it.
//
// returns: The eased value over the remapped subrange
func (c *easingBase) StretchEasing(ctx context.Context, options osbClient.EasingStretchEasingOptions) (float64, *http.Response, error) {
	body := osbtk.NewEasingStretchEasingRequest(options.Easing, options.From, options.T, options.To)
	value, resp, err := c.api.StretchEasing(ctx).EasingStretchEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}
