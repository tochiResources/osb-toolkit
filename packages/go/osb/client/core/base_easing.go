package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// easingBase is the stateless generated base client for Easing.
type easingBase struct{}

// api returns the generated Easing service bound to the shared stateless native bridge.
func (c easingBase) api() *osb.EasingService {
	return osb.StatelessAPI().EasingAPI
}

// AmplifyBezier: Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
//
// ctx: The request context.
// options: Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
//
// returns: The amplified cubic-bezier easing value at `t`
func (c easingBase) AmplifyBezier(ctx context.Context, options osbClient.EasingAmplifyBezierOptions) (float64, *http.Response, error) {
	body := osb.NewEasingAmplifyBezierRequest(options.T, options.X1, options.X2, options.Y1, options.Y2)
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	value, resp, err := c.api().AmplifyBezier(ctx).EasingAmplifyBezierRequest(*body).Execute()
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
func (c easingBase) AmplifyEasing(ctx context.Context, options osbClient.EasingAmplifyEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingAmplifyEasingRequest(options.Amount, options.Easing, options.T)
	value, resp, err := c.api().AmplifyEasing(ctx).EasingAmplifyEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}

// ApplyEasing: Evaluate a named easing function at a normalized time in 0..1.
//
// ctx: The request context.
// options: An easing evaluation request.
//
// returns: The eased value at `t`
func (c easingBase) ApplyEasing(ctx context.Context, options osbClient.ApplyEasingOptions) (float64, *http.Response, error) {
	body := osb.NewApplyEasingRequest(options.Easing, options.T)
	value, resp, err := c.api().ApplyEasing(ctx).ApplyEasingRequest(*body).Execute()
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
func (c easingBase) BezierValue(ctx context.Context, options osbClient.EasingBezierValueOptions) (float64, *http.Response, error) {
	body := osb.NewEasingBezierValueRequest(options.T, options.X1, options.X2, options.Y1, options.Y2)
	value, resp, err := c.api().BezierValue(ctx).EasingBezierValueRequest(*body).Execute()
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
func (c easingBase) BlendEasing(ctx context.Context, options osbClient.EasingBlendEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingBlendEasingRequest(options.A, options.B, options.T)
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	value, resp, err := c.api().BlendEasing(ctx).EasingBlendEasingRequest(*body).Execute()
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
func (c easingBase) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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

// ComposeEasing: Compose two easing functions as outer(inner(t)).
//
// ctx: The request context.
// options: Compose two easing functions as outer(inner(t)).
//
// returns: The composed easing value
func (c easingBase) ComposeEasing(ctx context.Context, options osbClient.EasingComposeEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingComposeEasingRequest(options.Inner, options.Outer, options.T)
	value, resp, err := c.api().ComposeEasing(ctx).EasingComposeEasingRequest(*body).Execute()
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
func (c easingBase) EasingValue(ctx context.Context, options osbClient.EasingValueOptions) (float64, *http.Response, error) {
	body := osb.NewEasingValueRequest(options.T)
	if options.CubicBezier != nil {
		body.SetCubicBezier(*options.CubicBezier)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	value, resp, err := c.api().EasingValue(ctx).EasingValueRequest(*body).Execute()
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
func (c easingBase) MirrorEasing(ctx context.Context, options osbClient.EasingMirrorEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingMirrorEasingRequest(options.Easing, options.T)
	value, resp, err := c.api().MirrorEasing(ctx).EasingMirrorEasingRequest(*body).Execute()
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
func (c easingBase) PingPongEasing(ctx context.Context, options osbClient.EasingPingPongEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingPingPongEasingRequest(options.Easing, options.T)
	value, resp, err := c.api().PingPongEasing(ctx).EasingPingPongEasingRequest(*body).Execute()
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
func (c easingBase) RemapEasing(ctx context.Context, options osbClient.EasingRemapEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingRemapEasingRequest(options.Segments, options.T)
	value, resp, err := c.api().RemapEasing(ctx).EasingRemapEasingRequest(*body).Execute()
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
func (c easingBase) RepeatEasing(ctx context.Context, options osbClient.EasingRepeatEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingRepeatEasingRequest(options.Easing, options.T)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	value, resp, err := c.api().RepeatEasing(ctx).EasingRepeatEasingRequest(*body).Execute()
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
func (c easingBase) ReverseEasing(ctx context.Context, options osbClient.EasingReverseEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingReverseEasingRequest(options.Easing, options.T)
	value, resp, err := c.api().ReverseEasing(ctx).EasingReverseEasingRequest(*body).Execute()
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
func (c easingBase) SampleBezier(ctx context.Context, options osbClient.EasingSampleBezierOptions) ([]float64, *http.Response, error) {
	body := osb.NewEasingSampleBezierRequest(options.X1, options.X2, options.Y1, options.Y2)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	value, resp, err := c.api().SampleBezier(ctx).EasingSampleBezierRequest(*body).Execute()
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
func (c easingBase) SampleEasing(ctx context.Context, options osbClient.EasingSampleEasingOptions) ([]float64, *http.Response, error) {
	body := osb.NewEasingSampleEasingRequest(options.Easing)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	value, resp, err := c.api().SampleEasing(ctx).EasingSampleEasingRequest(*body).Execute()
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
func (c easingBase) StaggerEasing(ctx context.Context, options osbClient.EasingStaggerEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingStaggerEasingRequest(options.Index, options.Step)
	value, resp, err := c.api().StaggerEasing(ctx).EasingStaggerEasingRequest(*body).Execute()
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
func (c easingBase) StretchEasing(ctx context.Context, options osbClient.EasingStretchEasingOptions) (float64, *http.Response, error) {
	body := osb.NewEasingStretchEasingRequest(options.Easing, options.From, options.T, options.To)
	value, resp, err := c.api().StretchEasing(ctx).EasingStretchEasingRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}
