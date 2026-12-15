package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Easing is the clean high-level client.
type Easing struct {
	api *osbtk.EasingService
}

func NewEasing(api *osbtk.EasingService) *Easing {
	return &Easing{api: api}
}

func IsEasing(value any) bool {
	_, ok := value.(*Easing)
	return ok
}

// AmplifyBezier: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.amplifyBezier helper result
func (c *Easing) AmplifyBezier(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// AmplifyEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.amplifyEasing helper result
func (c *Easing) AmplifyEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// BezierValue: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.bezierValue helper result
func (c *Easing) BezierValue(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// BlendEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.blendEasing helper result
func (c *Easing) BlendEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// Call: A motion-graphics helper call: a helper `name` plus its input.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The easing helper result
func (c *Easing) Call(ctx context.Context, options clean.HelperOptions) (any, *http.Response, error) {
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

// ComposeEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.composeEasing helper result
func (c *Easing) ComposeEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// MirrorEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.mirrorEasing helper result
func (c *Easing) MirrorEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// PingPongEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.pingPongEasing helper result
func (c *Easing) PingPongEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// RemapEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.remapEasing helper result
func (c *Easing) RemapEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// RepeatEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.repeatEasing helper result
func (c *Easing) RepeatEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// ReverseEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.reverseEasing helper result
func (c *Easing) ReverseEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// SampleBezier: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.sampleBezier helper result
func (c *Easing) SampleBezier(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// SampleEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.sampleEasing helper result
func (c *Easing) SampleEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// StaggerEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.staggerEasing helper result
func (c *Easing) StaggerEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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

// StretchEasing: An easing helper's typed input.
//
// ctx: The request context.
// options: An easing helper's typed input.
//
// returns: The Easing.stretchEasing helper result
func (c *Easing) StretchEasing(ctx context.Context, options clean.EasingHelperOptions) (any, *http.Response, error) {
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
