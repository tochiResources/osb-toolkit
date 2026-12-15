package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Color is the clean high-level client.
type Color struct {
	api *osbtk.ColorService
}

func NewColor(api *osbtk.ColorService) *Color {
	return &Color{api: api}
}

func IsColor(value any) bool {
	_, ok := value.(*Color)
	return ok
}

// AdjustHue: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.adjustHue helper result
func (c *Color) AdjustHue(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.AdjustHue(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Apply: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.apply helper result
func (c *Color) Apply(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Apply(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ApplyChannel: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.applyChannel helper result
func (c *Color) ApplyChannel(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.ApplyChannel(ctx).ColorRequest(*body).Execute()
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
// returns: The color helper result
func (c *Color) Call(ctx context.Context, options clean.HelperOptions) (any, *http.Response, error) {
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

// Complement: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.complement helper result
func (c *Color) Complement(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Complement(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Darken: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.darken helper result
func (c *Color) Darken(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Darken(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Desaturate: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.desaturate helper result
func (c *Color) Desaturate(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Desaturate(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Fade: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.fade helper result
func (c *Color) Fade(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Fade(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// FadeIn: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.fadeIn helper result
func (c *Color) FadeIn(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.FadeIn(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// FadeOut: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.fadeOut helper result
func (c *Color) FadeOut(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.FadeOut(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// FromSpace: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.fromSpace helper result
func (c *Color) FromSpace(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.FromSpace(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Gradient: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.gradient helper result
func (c *Color) Gradient(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Gradient(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// GradientChannel: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.gradientChannel helper result
func (c *Color) GradientChannel(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.GradientChannel(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Grayscale: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.grayscale helper result
func (c *Color) Grayscale(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Grayscale(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Invert: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.invert helper result
func (c *Color) Invert(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Invert(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Lighten: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.lighten helper result
func (c *Color) Lighten(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Lighten(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Mix: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.mix helper result
func (c *Color) Mix(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Mix(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Offset: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.offset helper result
func (c *Color) Offset(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Offset(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// OffsetChannel: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.offsetChannel helper result
func (c *Color) OffsetChannel(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.OffsetChannel(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Opacify: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.opacify helper result
func (c *Color) Opacify(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Opacify(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Randomize: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.randomize helper result
func (c *Color) Randomize(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Randomize(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// RandomizeChannel: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.randomizeChannel helper result
func (c *Color) RandomizeChannel(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.RandomizeChannel(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// RotateHue: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.rotateHue helper result
func (c *Color) RotateHue(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.RotateHue(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Saturate: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.saturate helper result
func (c *Color) Saturate(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Saturate(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Scale: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.scale helper result
func (c *Color) Scale(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Scale(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ScaleChannel: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.scaleChannel helper result
func (c *Color) ScaleChannel(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.ScaleChannel(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// SetComponent: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.setComponent helper result
func (c *Color) SetComponent(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.SetComponent(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Shade: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.shade helper result
func (c *Color) Shade(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Shade(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Tint: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.tint helper result
func (c *Color) Tint(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Tint(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ToSpace: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.toSpace helper result
func (c *Color) ToSpace(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.ToSpace(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Transparentize: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.transparentize helper result
func (c *Color) Transparentize(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Transparentize(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// WithAlpha: A color helper's typed input.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.withAlpha helper result
func (c *Color) WithAlpha(ctx context.Context, options clean.ColorOptions) (any, *http.Response, error) {
	body := osbtk.NewColorRequest()
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Color != nil {
		body.SetColor(*options.Color)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Delta != nil {
		body.SetDelta(options.Delta)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(options.Factor)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Op != nil {
		body.SetOp(*options.Op)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Stops != nil {
		body.SetStops(options.Stops)
	}
	if options.T != nil {
		body.SetT(*options.T)
	}
	if options.Value != nil {
		body.SetValue(options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.WithAlpha(ctx).ColorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}
