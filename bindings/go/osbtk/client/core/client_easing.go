package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Easing is the OsbClient high-level client.
type Easing struct {
	api *osbtk.EasingService
}

// NewEasing creates a Easing OsbClient.
func NewEasing(api *osbtk.EasingService) *Easing {
	return &Easing{api: api}
}

// IsEasing reports whether `value` is a `*Easing` client.
func IsEasing(value any) bool {
	_, ok := value.(*Easing)
	return ok
}

// AmplifyBezier: Evaluate a cubic-bezier curve with its deviation from linear scaled by amount.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.amplifyBezier helper result
func (c *Easing) AmplifyBezier(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.AmplifyBezier(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// AmplifyEasing: Strengthen or relax an easing curve toward linear while keeping its endpoints fixed.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.amplifyEasing helper result
func (c *Easing) AmplifyEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.AmplifyEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// BezierValue: Evaluate a cubic-bezier easing curve at normalized time t.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.bezierValue helper result
func (c *Easing) BezierValue(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.BezierValue(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// BlendEasing: Blend the outputs of two easing functions by an amount in 0..1.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.blendEasing helper result
func (c *Easing) BlendEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.BlendEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Call: Dispatch a raw easing helper by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The easing helper result
func (c *Easing) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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
// options: An easing helper's typed input.
//
// returns: The Easing.composeEasing helper result
func (c *Easing) ComposeEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.ComposeEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// MirrorEasing: Mirror an easing about t = 0.5 while keeping the endpoints fixed.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.mirrorEasing helper result
func (c *Easing) MirrorEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.MirrorEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// PingPongEasing: Run an easing forward over the first half and backward over the second.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.pingPongEasing helper result
func (c *Easing) PingPongEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.PingPongEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// RemapEasing: Evaluate a piecewise easing remap defined by segments.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.remapEasing helper result
func (c *Easing) RemapEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.RemapEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// RepeatEasing: Tile an easing function a number of times across normalized time.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.repeatEasing helper result
func (c *Easing) RepeatEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.RepeatEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ReverseEasing: Time-reverse an easing function while keeping the endpoints fixed.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.reverseEasing helper result
func (c *Easing) ReverseEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.ReverseEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// SampleBezier: Sample a cubic-bezier easing curve into a list of values.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.sampleBezier helper result
func (c *Easing) SampleBezier(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.SampleBezier(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// SampleEasing: Sample a named easing function into a list of evenly spaced values.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.sampleEasing helper result
func (c *Easing) SampleEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.SampleEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// StaggerEasing: Return the stagger offset for an element index and step.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.staggerEasing helper result
func (c *Easing) StaggerEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.StaggerEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// StretchEasing: Evaluate an easing over a subrange by remapping normalized time before applying it.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.stretchEasing helper result
func (c *Easing) StretchEasing(ctx context.Context, options osbClient.EasingHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewEasingHelperRequest()
	if options.A != nil {
		body.SetA(*options.A)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.B != nil {
		body.SetB(*options.B)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.From != nil {
		body.SetFrom(*options.From)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Inner != nil {
		body.SetInner(*options.Inner)
	}
	if options.Outer != nil {
		body.SetOuter(*options.Outer)
	}
	if options.Segments != nil {
		body.SetSegments(options.Segments)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.To != nil {
		body.SetTo(*options.To)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.StretchEasing(ctx).EasingHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}
