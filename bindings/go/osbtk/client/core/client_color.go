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
// options: A `Color.adjustHue` request.
//
// returns: The Color.adjustHue helper result
func (c *Color) AdjustHue(ctx context.Context, options osbClient.ColorAdjustHueOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorAdjustHueRequest(options.Color, options.Degrees)
	value, resp, err := c.api.AdjustHue(ctx).ColorAdjustHueRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Apply: Apply a named color operation to a single color.
//
// ctx: The request context.
// options: A `Color.apply` request.
//
// returns: The Color.apply helper result
func (c *Color) Apply(ctx context.Context, options osbClient.ColorApplyOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorApplyRequest(options.Color, options.Op)
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Apply(ctx).ColorApplyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ApplyChannel: Apply a named color operation to every keyframe in a color channel.
//
// ctx: The request context.
// options: A `Color.applyChannel` request.
//
// returns: The Color.applyChannel helper result
func (c *Color) ApplyChannel(ctx context.Context, options osbClient.ColorApplyChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
	body := osbtk.NewColorApplyChannelRequest(options.Channel, options.Op)
	if options.Alpha != nil {
		body.SetAlpha(*options.Alpha)
	}
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Component != nil {
		body.SetComponent(*options.Component)
	}
	if options.Degrees != nil {
		body.SetDegrees(*options.Degrees)
	}
	if options.Other != nil {
		body.SetOther(*options.Other)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.ApplyChannel(ctx).ColorApplyChannelRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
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
// options: A `Color.complement` request.
//
// returns: The Color.complement helper result
func (c *Color) Complement(ctx context.Context, options osbClient.ColorComplementOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorComplementRequest(options.Color)
	value, resp, err := c.api.Complement(ctx).ColorComplementRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Darken: Reduce a color's HSL lightness by the given amount.
//
// ctx: The request context.
// options: A `Color.darken` request.
//
// returns: The Color.darken helper result
func (c *Color) Darken(ctx context.Context, options osbClient.ColorDarkenOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorDarkenRequest(options.Amount, options.Color)
	value, resp, err := c.api.Darken(ctx).ColorDarkenRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Desaturate: Reduce a color's HSL saturation by the given amount.
//
// ctx: The request context.
// options: A `Color.desaturate` request.
//
// returns: The Color.desaturate helper result
func (c *Color) Desaturate(ctx context.Context, options osbClient.ColorDesaturateOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorDesaturateRequest(options.Amount, options.Color)
	value, resp, err := c.api.Desaturate(ctx).ColorDesaturateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Fade: Set a color's alpha channel to the given alpha value.
//
// ctx: The request context.
// options: A `Color.fade` request.
//
// returns: The Color.fade helper result
func (c *Color) Fade(ctx context.Context, options osbClient.ColorFadeOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorFadeRequest(options.Alpha, options.Color)
	value, resp, err := c.api.Fade(ctx).ColorFadeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// FadeIn: Raise a color's alpha channel by the given amount.
//
// ctx: The request context.
// options: A `Color.fadeIn` request.
//
// returns: The Color.fadeIn helper result
func (c *Color) FadeIn(ctx context.Context, options osbClient.ColorFadeInOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorFadeInRequest(options.Amount, options.Color)
	value, resp, err := c.api.FadeIn(ctx).ColorFadeInRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// FadeOut: Lower a color's alpha channel by the given amount.
//
// ctx: The request context.
// options: A `Color.fadeOut` request.
//
// returns: The Color.fadeOut helper result
func (c *Color) FadeOut(ctx context.Context, options osbClient.ColorFadeOutOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorFadeOutRequest(options.Amount, options.Color)
	value, resp, err := c.api.FadeOut(ctx).ColorFadeOutRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// FromSpace: Convert an (x, y, z, w) tuple from the chosen color space back to a color.
//
// ctx: The request context.
// options: A `Color.fromSpace` request.
//
// returns: The Color.fromSpace helper result
func (c *Color) FromSpace(ctx context.Context, options osbClient.ColorFromSpaceOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorFromSpaceRequest(options.Value)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.FromSpace(ctx).ColorFromSpaceRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Gradient: Sample a multi-stop gradient at a normalized time in the chosen color space.
//
// ctx: The request context.
// options: A `Color.gradient` request.
//
// returns: The Color.gradient helper result
func (c *Color) Gradient(ctx context.Context, options osbClient.ColorGradientOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorGradientRequest(options.Stops, options.T)
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.Gradient(ctx).ColorGradientRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// GradientChannel: Build a color keyframe channel by sampling a gradient across a time range.
//
// ctx: The request context.
// options: A `Color.gradientChannel` request.
//
// returns: The Color.gradientChannel helper result
func (c *Color) GradientChannel(ctx context.Context, options osbClient.ColorGradientChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
	body := osbtk.NewColorGradientChannelRequest(options.Stops)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Repeat != nil {
		body.SetRepeat(*options.Repeat)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api.GradientChannel(ctx).ColorGradientChannelRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Grayscale: Drop HSL saturation to zero while preserving lightness and alpha.
//
// ctx: The request context.
// options: A `Color.grayscale` request.
//
// returns: The Color.grayscale helper result
func (c *Color) Grayscale(ctx context.Context, options osbClient.ColorGrayscaleOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorGrayscaleRequest(options.Color)
	value, resp, err := c.api.Grayscale(ctx).ColorGrayscaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Invert: Invert RGB channels while keeping alpha unchanged.
//
// ctx: The request context.
// options: A `Color.invert` request.
//
// returns: The Color.invert helper result
func (c *Color) Invert(ctx context.Context, options osbClient.ColorInvertOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorInvertRequest(options.Color)
	value, resp, err := c.api.Invert(ctx).ColorInvertRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Lighten: Raise a color's HSL lightness by the given amount.
//
// ctx: The request context.
// options: A `Color.lighten` request.
//
// returns: The Color.lighten helper result
func (c *Color) Lighten(ctx context.Context, options osbClient.ColorLightenOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorLightenRequest(options.Amount, options.Color)
	value, resp, err := c.api.Lighten(ctx).ColorLightenRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Mix: Blend two colors using a weighted mix that accounts for alpha.
//
// ctx: The request context.
// options: A `Color.mix` request.
//
// returns: The Color.mix helper result
func (c *Color) Mix(ctx context.Context, options osbClient.ColorMixOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorMixRequest(options.Color, options.Other)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Mix(ctx).ColorMixRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Offset: Add a per-component (x, y, z, w) delta to a color in the chosen color space.
//
// ctx: The request context.
// options: A `Color.offset` request.
//
// returns: The Color.offset helper result
func (c *Color) Offset(ctx context.Context, options osbClient.ColorOffsetOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorOffsetRequest(options.Color, options.Delta)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.Offset(ctx).ColorOffsetRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// OffsetChannel: Offset every keyframe in a color channel by a per-component delta.
//
// ctx: The request context.
// options: A `Color.offsetChannel` request.
//
// returns: The Color.offsetChannel helper result
func (c *Color) OffsetChannel(ctx context.Context, options osbClient.ColorOffsetChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
	body := osbtk.NewColorOffsetChannelRequest(options.Channel, options.Delta)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.OffsetChannel(ctx).ColorOffsetChannelRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Opacify: Increase a color's alpha channel by the given amount.
//
// ctx: The request context.
// options: A `Color.opacify` request.
//
// returns: The Color.opacify helper result
func (c *Color) Opacify(ctx context.Context, options osbClient.ColorOpacifyOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorOpacifyRequest(options.Amount, options.Color)
	value, resp, err := c.api.Opacify(ctx).ColorOpacifyRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Randomize: Jitter a color's components within seeded per-component ranges in the chosen space.
//
// ctx: The request context.
// options: A `Color.randomize` request.
//
// returns: The Color.randomize helper result
func (c *Color) Randomize(ctx context.Context, options osbClient.ColorRandomizeOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorRandomizeRequest(options.Color)
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.Randomize(ctx).ColorRandomizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RandomizeChannel: Jitter every keyframe of a color channel within seeded per-component ranges.
//
// ctx: The request context.
// options: A `Color.randomizeChannel` request.
//
// returns: The Color.randomizeChannel helper result
func (c *Color) RandomizeChannel(ctx context.Context, options osbClient.ColorRandomizeChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
	body := osbtk.NewColorRandomizeChannelRequest(options.Channel)
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.RandomizeChannel(ctx).ColorRandomizeChannelRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RotateHue: Rotate a color's HSL hue by the given angle in degrees.
//
// ctx: The request context.
// options: A `Color.rotateHue` request.
//
// returns: The Color.rotateHue helper result
func (c *Color) RotateHue(ctx context.Context, options osbClient.ColorRotateHueOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorRotateHueRequest(options.Color, options.Degrees)
	value, resp, err := c.api.RotateHue(ctx).ColorRotateHueRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Saturate: Raise a color's HSL saturation by the given amount.
//
// ctx: The request context.
// options: A `Color.saturate` request.
//
// returns: The Color.saturate helper result
func (c *Color) Saturate(ctx context.Context, options osbClient.ColorSaturateOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorSaturateRequest(options.Amount, options.Color)
	value, resp, err := c.api.Saturate(ctx).ColorSaturateRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Scale: Multiply a color's components by a per-component factor in the chosen color space.
//
// ctx: The request context.
// options: A `Color.scale` request.
//
// returns: The Color.scale helper result
func (c *Color) Scale(ctx context.Context, options osbClient.ColorScaleOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorScaleRequest(options.Color, options.Factor)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.Scale(ctx).ColorScaleRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ScaleChannel: Multiply every keyframe of a color channel by a per-component factor.
//
// ctx: The request context.
// options: A `Color.scaleChannel` request.
//
// returns: The Color.scaleChannel helper result
func (c *Color) ScaleChannel(ctx context.Context, options osbClient.ColorScaleChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
	body := osbtk.NewColorScaleChannelRequest(options.Channel, options.Factor)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.ScaleChannel(ctx).ColorScaleChannelRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// SetComponent: Replace one component of a color in the chosen color space.
//
// ctx: The request context.
// options: A `Color.setComponent` request.
//
// returns: The Color.setComponent helper result
func (c *Color) SetComponent(ctx context.Context, options osbClient.ColorSetComponentOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorSetComponentRequest(options.Color, options.Component, options.Value)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.SetComponent(ctx).ColorSetComponentRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Shade: Mix a color toward black by the given weight.
//
// ctx: The request context.
// options: A `Color.shade` request.
//
// returns: The Color.shade helper result
func (c *Color) Shade(ctx context.Context, options osbClient.ColorShadeOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorShadeRequest(options.Color)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Shade(ctx).ColorShadeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Tint: Mix a color toward white by the given weight.
//
// ctx: The request context.
// options: A `Color.tint` request.
//
// returns: The Color.tint helper result
func (c *Color) Tint(ctx context.Context, options osbClient.ColorTintOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorTintRequest(options.Color)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	if options.Weight != nil {
		body.SetWeight(*options.Weight)
	}
	value, resp, err := c.api.Tint(ctx).ColorTintRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ToSpace: Convert a color to an (x, y, z, w) tuple in the chosen color space.
//
// ctx: The request context.
// options: A `Color.toSpace` request.
//
// returns: The Color.toSpace helper result
func (c *Color) ToSpace(ctx context.Context, options osbClient.ColorToSpaceOptions) ([]float64, *http.Response, error) {
	body := osbtk.NewColorToSpaceRequest(options.Color)
	if options.Space != nil {
		body.SetSpace(*options.Space)
	}
	value, resp, err := c.api.ToSpace(ctx).ColorToSpaceRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// Transparentize: Decrease a color's alpha channel by the given amount.
//
// ctx: The request context.
// options: A `Color.transparentize` request.
//
// returns: The Color.transparentize helper result
func (c *Color) Transparentize(ctx context.Context, options osbClient.ColorTransparentizeOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorTransparentizeRequest(options.Amount, options.Color)
	value, resp, err := c.api.Transparentize(ctx).ColorTransparentizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// WithAlpha: Return a color with its alpha channel set to the given value.
//
// ctx: The request context.
// options: A `Color.withAlpha` request.
//
// returns: The Color.withAlpha helper result
func (c *Color) WithAlpha(ctx context.Context, options osbClient.ColorWithAlphaOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorWithAlphaRequest(options.Alpha, options.Color)
	value, resp, err := c.api.WithAlpha(ctx).ColorWithAlphaRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
