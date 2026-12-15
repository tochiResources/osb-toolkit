package core

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// colorBase is the abstract generated base client for Color.
type colorBase struct {
	api *osbtk.ColorService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newColorBase(api *osbtk.ColorService, session *osbtk.ClientSession, owns bool) *colorBase {
	return &colorBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *colorBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *colorBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AdjustHue: Rotate a color's HSL hue by the given angle in degrees.
//
// ctx: The request context.
// options: Rotate a color's HSL hue by the given angle in degrees.
//
// returns: The color with its HSL hue rotated
func (c *colorBase) AdjustHue(ctx context.Context, options osbClient.ColorAdjustHueOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Apply a named color operation to a single color.
//
// returns: The color after applying the named operation
func (c *colorBase) Apply(ctx context.Context, options osbClient.ColorApplyOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Apply a named color operation to every keyframe in a color channel.
//
// returns: The color channel after applying the named operation to every keyframe
func (c *colorBase) ApplyChannel(ctx context.Context, options osbClient.ColorApplyChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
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
// returns: The color, color channel, or component tuple returned by the invoked color helper
func (c *colorBase) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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
// options: Return the color with its HSL hue rotated by 180 degrees.
//
// returns: The complementary color, 180 degrees around the hue wheel
func (c *colorBase) Complement(ctx context.Context, options osbClient.ColorComplementOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Reduce a color's HSL lightness by the given amount.
//
// returns: The color with its HSL lightness reduced
func (c *colorBase) Darken(ctx context.Context, options osbClient.ColorDarkenOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Reduce a color's HSL saturation by the given amount.
//
// returns: The color with its HSL saturation reduced
func (c *colorBase) Desaturate(ctx context.Context, options osbClient.ColorDesaturateOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Set a color's alpha channel to the given alpha value.
//
// returns: The color with alpha set to the requested value
func (c *colorBase) Fade(ctx context.Context, options osbClient.ColorFadeOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Raise a color's alpha channel by the given amount.
//
// returns: The color with raised alpha
func (c *colorBase) FadeIn(ctx context.Context, options osbClient.ColorFadeInOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Lower a color's alpha channel by the given amount.
//
// returns: The color with lowered alpha
func (c *colorBase) FadeOut(ctx context.Context, options osbClient.ColorFadeOutOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Convert an (x, y, z, w) tuple from the chosen color space back to a color.
//
// returns: The color converted from the requested color space
func (c *colorBase) FromSpace(ctx context.Context, options osbClient.ColorFromSpaceOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Sample a multi-stop gradient at a normalized time in the chosen color space.
//
// returns: The color sampled from the gradient at the requested time
func (c *colorBase) Gradient(ctx context.Context, options osbClient.ColorGradientOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Build a color keyframe channel by sampling a gradient across a time range.
//
// returns: The color channel sampled from the gradient over the requested range
func (c *colorBase) GradientChannel(ctx context.Context, options osbClient.ColorGradientChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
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
// options: Drop HSL saturation to zero while preserving lightness and alpha.
//
// returns: The color with HSL saturation removed
func (c *colorBase) Grayscale(ctx context.Context, options osbClient.ColorGrayscaleOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Invert RGB channels while keeping alpha unchanged.
//
// returns: The color with RGB channels inverted
func (c *colorBase) Invert(ctx context.Context, options osbClient.ColorInvertOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Raise a color's HSL lightness by the given amount.
//
// returns: The color with its HSL lightness raised
func (c *colorBase) Lighten(ctx context.Context, options osbClient.ColorLightenOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Blend two colors using a weighted mix that accounts for alpha.
//
// returns: The blended color
func (c *colorBase) Mix(ctx context.Context, options osbClient.ColorMixOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Add a per-component (x, y, z, w) delta to a color in the chosen color space.
//
// returns: The color with the component delta applied
func (c *colorBase) Offset(ctx context.Context, options osbClient.ColorOffsetOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Offset every keyframe in a color channel by a per-component delta.
//
// returns: The color channel with the delta applied to every keyframe
func (c *colorBase) OffsetChannel(ctx context.Context, options osbClient.ColorOffsetChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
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
// options: Increase a color's alpha channel by the given amount.
//
// returns: The color with increased alpha
func (c *colorBase) Opacify(ctx context.Context, options osbClient.ColorOpacifyOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Jitter a color's components within seeded per-component ranges in the chosen space.
//
// returns: The color with seeded jitter applied
func (c *colorBase) Randomize(ctx context.Context, options osbClient.ColorRandomizeOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Jitter every keyframe of a color channel within seeded per-component ranges.
//
// returns: The color channel with seeded jitter applied to every keyframe
func (c *colorBase) RandomizeChannel(ctx context.Context, options osbClient.ColorRandomizeChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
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
// options: Rotate a color's HSL hue by the given angle in degrees.
//
// returns: The color with its HSL hue rotated
func (c *colorBase) RotateHue(ctx context.Context, options osbClient.ColorRotateHueOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Raise a color's HSL saturation by the given amount.
//
// returns: The color with its HSL saturation raised
func (c *colorBase) Saturate(ctx context.Context, options osbClient.ColorSaturateOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Multiply a color's components by a per-component factor in the chosen color space.
//
// returns: The color with the component factors applied
func (c *colorBase) Scale(ctx context.Context, options osbClient.ColorScaleOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Multiply every keyframe of a color channel by a per-component factor.
//
// returns: The color channel with the factors applied to every keyframe
func (c *colorBase) ScaleChannel(ctx context.Context, options osbClient.ColorScaleChannelOptions) (*osbtk.Channel2d, *http.Response, error) {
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
// options: Replace one component of a color in the chosen color space.
//
// returns: The color with the selected component replaced
func (c *colorBase) SetComponent(ctx context.Context, options osbClient.ColorSetComponentOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Mix a color toward black by the given weight.
//
// returns: The color mixed toward black
func (c *colorBase) Shade(ctx context.Context, options osbClient.ColorShadeOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Mix a color toward white by the given weight.
//
// returns: The color mixed toward white
func (c *colorBase) Tint(ctx context.Context, options osbClient.ColorTintOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Convert a color to an (x, y, z, w) tuple in the chosen color space.
//
// returns: The color components in the requested color space
func (c *colorBase) ToSpace(ctx context.Context, options osbClient.ColorToSpaceOptions) ([]float64, *http.Response, error) {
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
// options: Decrease a color's alpha channel by the given amount.
//
// returns: The color with decreased alpha
func (c *colorBase) Transparentize(ctx context.Context, options osbClient.ColorTransparentizeOptions) (*osbtk.Color4, *http.Response, error) {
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
// options: Return a color with its alpha channel set to the given value.
//
// returns: The color with alpha set to the requested value
func (c *colorBase) WithAlpha(ctx context.Context, options osbClient.ColorWithAlphaOptions) (*osbtk.Color4, *http.Response, error) {
	body := osbtk.NewColorWithAlphaRequest(options.Alpha, options.Color)
	value, resp, err := c.api.WithAlpha(ctx).ColorWithAlphaRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}
