//go:build ignore

// Color helper client: adjustments, mixing, gradients, spaces and channels.
//
// Run from examples/go:
//   go run ./libraries/color.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	rgb := shared.RGB
	other := osb.Color4{R: 0, G: 0, B: 1, A: 1}
	channel := shared.ColorChannel()
	stops := []osb.ColorStop{
		{Offset: 0, Color: osb.Color4{R: 0, G: 0, B: 0, A: 1}},
		{Offset: 1, Color: osb.Color4{R: 1, G: 1, B: 1, A: 1}},
	}

	// The typed Color.apply request `op` field shares the bridge operation key, so
	// `apply`/`applyChannel` report an error here; the working path is
	// `Helpers` (`color.lighten`, etc.) shown in the helpers example.
	results := map[string]any{
		"adjustHue": shared.Call(func(o options.ColorAdjustHueOptions) (any, error) {
			v, _, e := client.Color.AdjustHue(ctx, o)
			return v, e
		}, options.ColorAdjustHueOptions{Color: rgb, Degrees: 120.0}),
		"apply": shared.Call(func(o options.ColorApplyOptions) (any, error) {
			v, _, e := client.Color.Apply(ctx, o)
			return v, e
		}, options.ColorApplyOptions{Color: rgb, Op: osb.COLORAPPLYOP_LIGHTEN, Amount: shared.Ptr(0.2)}),
		"applyChannel": shared.Call(func(o options.ColorApplyChannelOptions) (any, error) {
			v, _, e := client.Color.ApplyChannel(ctx, o)
			return v, e
		}, options.ColorApplyChannelOptions{Channel: channel, Op: osb.COLORAPPLYOP_LIGHTEN, Amount: shared.Ptr(0.2)}),
		"call": shared.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Color.Call(ctx, options.HelperOptions{Name: "color.grayscale", Input: map[string]any{"color": rgb}})
			return v, e
		}, options.HelperOptions{}),
		"complement": shared.Call(func(o options.ColorComplementOptions) (any, error) {
			v, _, e := client.Color.Complement(ctx, o)
			return v, e
		}, options.ColorComplementOptions{Color: rgb}),
		"darken": shared.Call(func(o options.ColorDarkenOptions) (any, error) {
			v, _, e := client.Color.Darken(ctx, o)
			return v, e
		}, options.ColorDarkenOptions{Color: rgb, Amount: 0.2}),
		"desaturate": shared.Call(func(o options.ColorDesaturateOptions) (any, error) {
			v, _, e := client.Color.Desaturate(ctx, o)
			return v, e
		}, options.ColorDesaturateOptions{Color: rgb, Amount: 0.2}),
		"fade": shared.Call(func(o options.ColorFadeOptions) (any, error) {
			v, _, e := client.Color.Fade(ctx, o)
			return v, e
		}, options.ColorFadeOptions{Color: rgb, Alpha: 0.2}),
		"fadeIn": shared.Call(func(o options.ColorFadeInOptions) (any, error) {
			v, _, e := client.Color.FadeIn(ctx, o)
			return v, e
		}, options.ColorFadeInOptions{Color: rgb, Amount: 0.2}),
		"fadeOut": shared.Call(func(o options.ColorFadeOutOptions) (any, error) {
			v, _, e := client.Color.FadeOut(ctx, o)
			return v, e
		}, options.ColorFadeOutOptions{Color: rgb, Amount: 0.2}),
		"fromSpace": shared.Call(func(o options.ColorFromSpaceOptions) (any, error) {
			v, _, e := client.Color.FromSpace(ctx, o)
			return v, e
		}, options.ColorFromSpaceOptions{Value: osb.Vector4{X: 1, Y: 0, Z: 0, W: 1}, Space: shared.Ptr(osb.COLORSPACE_RGB)}),
		"gradient": shared.Call(func(o options.ColorGradientOptions) (any, error) {
			v, _, e := client.Color.Gradient(ctx, o)
			return v, e
		}, options.ColorGradientOptions{Stops: stops, T: 0.5, Space: shared.Ptr(osb.COLORSPACE_RGB)}),
		"gradientChannel": shared.Call(func(o options.ColorGradientChannelOptions) (any, error) {
			v, _, e := client.Color.GradientChannel(ctx, o)
			return v, e
		}, options.ColorGradientChannelOptions{Stops: stops, Count: shared.Ptr(int32(5)), Start: shared.Ptr(0.0), End: shared.Ptr(100.0)}),
		"grayscale": shared.Call(func(o options.ColorGrayscaleOptions) (any, error) {
			v, _, e := client.Color.Grayscale(ctx, o)
			return v, e
		}, options.ColorGrayscaleOptions{Color: rgb}),
		"invert": shared.Call(func(o options.ColorInvertOptions) (any, error) {
			v, _, e := client.Color.Invert(ctx, o)
			return v, e
		}, options.ColorInvertOptions{Color: rgb}),
		"lighten": shared.Call(func(o options.ColorLightenOptions) (any, error) {
			v, _, e := client.Color.Lighten(ctx, o)
			return v, e
		}, options.ColorLightenOptions{Color: rgb, Amount: 0.2}),
		"mix": shared.Call(func(o options.ColorMixOptions) (any, error) {
			v, _, e := client.Color.Mix(ctx, o)
			return v, e
		}, options.ColorMixOptions{Color: rgb, Other: other, Weight: shared.Ptr(0.5)}),
		"offset": shared.Call(func(o options.ColorOffsetOptions) (any, error) {
			v, _, e := client.Color.Offset(ctx, o)
			return v, e
		}, options.ColorOffsetOptions{Color: rgb, Space: shared.Ptr(osb.COLORSPACE_RGB), Delta: osb.Vector4{X: 0.1, Y: 0, Z: 0, W: 0}}),
		"offsetChannel": shared.Call(func(o options.ColorOffsetChannelOptions) (any, error) {
			v, _, e := client.Color.OffsetChannel(ctx, o)
			return v, e
		}, options.ColorOffsetChannelOptions{Channel: channel, Space: shared.Ptr(osb.COLORSPACE_RGB), Delta: osb.Vector4{X: 0.1, Y: 0, Z: 0, W: 0}}),
		"opacify": shared.Call(func(o options.ColorOpacifyOptions) (any, error) {
			v, _, e := client.Color.Opacify(ctx, o)
			return v, e
		}, options.ColorOpacifyOptions{Color: rgb, Amount: 0.2}),
		"randomize": shared.Call(func(o options.ColorRandomizeOptions) (any, error) {
			v, _, e := client.Color.Randomize(ctx, o)
			return v, e
		}, options.ColorRandomizeOptions{Color: rgb, Seed: shared.Ptr(int64(1)), Min: shared.Ptr(osb.Vector4{}), Max: shared.Ptr(osb.Vector4{X: 1, Y: 1, Z: 1, W: 1})}),
		"randomizeChannel": shared.Call(func(o options.ColorRandomizeChannelOptions) (any, error) {
			v, _, e := client.Color.RandomizeChannel(ctx, o)
			return v, e
		}, options.ColorRandomizeChannelOptions{Channel: channel, Seed: shared.Ptr(int64(1)), Min: shared.Ptr(osb.Vector4{}), Max: shared.Ptr(osb.Vector4{X: 1, Y: 1, Z: 1, W: 1})}),
		"rotateHue": shared.Call(func(o options.ColorRotateHueOptions) (any, error) {
			v, _, e := client.Color.RotateHue(ctx, o)
			return v, e
		}, options.ColorRotateHueOptions{Color: rgb, Degrees: 45.0}),
		"saturate": shared.Call(func(o options.ColorSaturateOptions) (any, error) {
			v, _, e := client.Color.Saturate(ctx, o)
			return v, e
		}, options.ColorSaturateOptions{Color: rgb, Amount: 0.2}),
		"scale": shared.Call(func(o options.ColorScaleOptions) (any, error) {
			v, _, e := client.Color.Scale(ctx, o)
			return v, e
		}, options.ColorScaleOptions{Color: rgb, Space: shared.Ptr(osb.COLORSPACE_RGB), Factor: osb.Vector4{X: 1.1, Y: 1, Z: 1, W: 1}}),
		"scaleChannel": shared.Call(func(o options.ColorScaleChannelOptions) (any, error) {
			v, _, e := client.Color.ScaleChannel(ctx, o)
			return v, e
		}, options.ColorScaleChannelOptions{Channel: channel, Space: shared.Ptr(osb.COLORSPACE_RGB), Factor: osb.Vector4{X: 1.1, Y: 1, Z: 1, W: 1}}),
		"setComponent": shared.Call(func(o options.ColorSetComponentOptions) (any, error) {
			v, _, e := client.Color.SetComponent(ctx, o)
			return v, e
		}, options.ColorSetComponentOptions{Color: rgb, Component: int32(0), Value: 0.5}),
		"shade": shared.Call(func(o options.ColorShadeOptions) (any, error) {
			v, _, e := client.Color.Shade(ctx, o)
			return v, e
		}, options.ColorShadeOptions{Color: rgb, Weight: shared.Ptr(0.5)}),
		"tint": shared.Call(func(o options.ColorTintOptions) (any, error) {
			v, _, e := client.Color.Tint(ctx, o)
			return v, e
		}, options.ColorTintOptions{Color: rgb, Weight: shared.Ptr(0.5)}),
		"toSpace": shared.Call(func(o options.ColorToSpaceOptions) (any, error) {
			v, _, e := client.Color.ToSpace(ctx, o)
			return v, e
		}, options.ColorToSpaceOptions{Color: rgb, Space: shared.Ptr(osb.COLORSPACE_HSL)}),
		"transparentize": shared.Call(func(o options.ColorTransparentizeOptions) (any, error) {
			v, _, e := client.Color.Transparentize(ctx, o)
			return v, e
		}, options.ColorTransparentizeOptions{Color: rgb, Amount: 0.2}),
		"withAlpha": shared.Call(func(o options.ColorWithAlphaOptions) (any, error) {
			v, _, e := client.Color.WithAlpha(ctx, o)
			return v, e
		}, options.ColorWithAlphaOptions{Color: rgb, Alpha: 0.5}),
	}

	shared.Print(results)
}
