package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Color is the OsbClient high-level client.
type Color struct {
	api *osbtk.ColorService
}

// NewColor creates a Color OsbClient.
func NewColor(api *osbtk.ColorService) *Color {
	return &Color{api: api}
}

// IsColor reports whether `value` is a `*Color` client.
func IsColor(value any) bool {
	_, ok := value.(*Color)
	return ok
}

// AdjustHue: Rotate a color's HSL hue by the given angle in degrees.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.adjustHue helper result
func (c *Color) AdjustHue(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Apply: Apply a named color operation to a single color.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.apply helper result
func (c *Color) Apply(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// ApplyChannel: Apply a named color operation to every keyframe in a color channel.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.applyChannel helper result
func (c *Color) ApplyChannel(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Call: Dispatch a raw color helper by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The color helper result
func (c *Color) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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

// Complement: Return the color with its HSL hue rotated by 180 degrees.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.complement helper result
func (c *Color) Complement(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Darken: Reduce a color's HSL lightness by the given amount.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.darken helper result
func (c *Color) Darken(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Desaturate: Reduce a color's HSL saturation by the given amount.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.desaturate helper result
func (c *Color) Desaturate(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Fade: Set a color's alpha channel to the given alpha value.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.fade helper result
func (c *Color) Fade(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// FadeIn: Raise a color's alpha channel by the given amount.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.fadeIn helper result
func (c *Color) FadeIn(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// FadeOut: Lower a color's alpha channel by the given amount.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.fadeOut helper result
func (c *Color) FadeOut(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// FromSpace: Convert an (x, y, z, w) tuple from the chosen color space back to a color.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.fromSpace helper result
func (c *Color) FromSpace(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Gradient: Sample a multi-stop gradient at a normalized time in the chosen color space.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.gradient helper result
func (c *Color) Gradient(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// GradientChannel: Build a color keyframe channel by sampling a gradient across a time range.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.gradientChannel helper result
func (c *Color) GradientChannel(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Grayscale: Drop HSL saturation to zero while preserving lightness and alpha.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.grayscale helper result
func (c *Color) Grayscale(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Invert: Invert RGB channels while keeping alpha unchanged.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.invert helper result
func (c *Color) Invert(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Lighten: Raise a color's HSL lightness by the given amount.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.lighten helper result
func (c *Color) Lighten(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Mix: Blend two colors using a weighted mix that accounts for alpha.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.mix helper result
func (c *Color) Mix(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Offset: Add a per-component (x, y, z, w) delta to a color in the chosen color space.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.offset helper result
func (c *Color) Offset(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// OffsetChannel: Offset every keyframe in a color channel by a per-component delta.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.offsetChannel helper result
func (c *Color) OffsetChannel(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Opacify: Increase a color's alpha channel by the given amount.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.opacify helper result
func (c *Color) Opacify(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Randomize: Jitter a color's components within seeded per-component ranges in the chosen space.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.randomize helper result
func (c *Color) Randomize(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// RandomizeChannel: Jitter every keyframe of a color channel within seeded per-component ranges.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.randomizeChannel helper result
func (c *Color) RandomizeChannel(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// RotateHue: Rotate a color's HSL hue by the given angle in degrees.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.rotateHue helper result
func (c *Color) RotateHue(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Saturate: Raise a color's HSL saturation by the given amount.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.saturate helper result
func (c *Color) Saturate(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Scale: Multiply a color's components by a per-component factor in the chosen color space.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.scale helper result
func (c *Color) Scale(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// ScaleChannel: Multiply every keyframe of a color channel by a per-component factor.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.scaleChannel helper result
func (c *Color) ScaleChannel(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// SetComponent: Replace one component of a color in the chosen color space.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.setComponent helper result
func (c *Color) SetComponent(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Shade: Mix a color toward black by the given weight.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.shade helper result
func (c *Color) Shade(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Tint: Mix a color toward white by the given weight.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.tint helper result
func (c *Color) Tint(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// ToSpace: Convert a color to an (x, y, z, w) tuple in the chosen color space.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.toSpace helper result
func (c *Color) ToSpace(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// Transparentize: Decrease a color's alpha channel by the given amount.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.transparentize helper result
func (c *Color) Transparentize(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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

// WithAlpha: Return a color with its alpha channel set to the given value.
//
// ctx: The request context.
// options: A color helper's typed input.
//
// returns: The Color.withAlpha helper result
func (c *Color) WithAlpha(ctx context.Context, options osbClient.ColorOptions) (any, *http.Response, error) {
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
