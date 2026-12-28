//go:build ignore

// Color helper client: adjustments, mixing, gradients, spaces and channels.
//
// Run from examples/go:
//   go run ./libraries/color.go

package main

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	rgb := helpers.RGB
	other := osb.Color4{R: 0, G: 0, B: 1, A: 1}
	channel := helpers.ColorChannel()

	stops := []osb.ColorStop{
		{Offset: 0, Color: osb.Color4{R: 0, G: 0, B: 0, A: 1}},
		{Offset: 1, Color: osb.Color4{R: 1, G: 1, B: 1, A: 1}},
	}

	// The typed Color.apply request `op` field shares the bridge operation key, so
	// `apply`/`applyChannel` report an error here; the working path is
	// `Helpers` (`color.lighten`, etc.) shown in the helpers example.
	results := map[string]any{
		"adjustHue": helpers.Call(func(o options.ColorAdjustHueOptions) (any, error) {
			v, _, e := client.Color.AdjustHue(ctx, o)
			return v, e
		}, options.ColorAdjustHueOptions{Color: rgb, Degrees: 120.0}),

		"apply": helpers.Call(func(o options.ColorApplyOptions) (any, error) {
			v, _, e := client.Color.Apply(ctx, o)
			return v, e
		}, options.ColorApplyOptions{Color: rgb,

			Op:     osb.COLORAPPLYOP_LIGHTEN,
			Amount: helpers.Ptr(0.2)}),

		"applyChannel": helpers.Call(func(o options.ColorApplyChannelOptions) (any, error) {
			v, _, e := client.Color.ApplyChannel(ctx, o)
			return v, e
		}, options.ColorApplyChannelOptions{Channel: channel,

			Op:     osb.COLORAPPLYOP_LIGHTEN,
			Amount: helpers.Ptr(0.2)}),

		"call": helpers.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Color.Call(ctx, options.HelperOptions{
				Name:  "color.grayscale",
				Input: map[string]any{"color": rgb},
			})

			return v, e
		}, options.HelperOptions{}),

		// `complement`, `grayscale` and `invert` need only the color.
		"complement": helpers.Call(func(o options.ColorComplementOptions) (any, error) {
			v, _, e := client.Color.Complement(ctx, o)
			return v, e
		}, options.ColorComplementOptions{Color: rgb}),

		// `lighten`, `darken`, `saturate` and `desaturate` move one HSL component by an amount from
		// 0 to 1.
		"darken": helpers.Call(func(o options.ColorDarkenOptions) (any, error) {
			v, _, e := client.Color.Darken(ctx, o)
			return v, e
		}, options.ColorDarkenOptions{Color: rgb, Amount: 0.2}),

		"desaturate": helpers.Call(func(o options.ColorDesaturateOptions) (any, error) {
			v, _, e := client.Color.Desaturate(ctx, o)
			return v, e
		}, options.ColorDesaturateOptions{Color: rgb, Amount: 0.2}),

		"fade": helpers.Call(func(o options.ColorFadeOptions) (any, error) {
			v, _, e := client.Color.Fade(ctx, o)
			return v, e
		}, options.ColorFadeOptions{Color: rgb, Alpha: 0.2}),

		// Alpha: `fade` and `withAlpha` set it, `fadeIn`/`opacify` raise it and
		// `fadeOut`/`transparentize` lower it.
		"fadeIn": helpers.Call(func(o options.ColorFadeInOptions) (any, error) {
			v, _, e := client.Color.FadeIn(ctx, o)
			return v, e
		}, options.ColorFadeInOptions{Color: rgb, Amount: 0.2}),

		"fadeOut": helpers.Call(func(o options.ColorFadeOutOptions) (any, error) {
			v, _, e := client.Color.FadeOut(ctx, o)
			return v, e
		}, options.ColorFadeOutOptions{Color: rgb, Amount: 0.2}),

		// Color spaces: `toSpace` converts to HSL or another space and `fromSpace` back, the
		// components held in x, y, z and w.
		"fromSpace": helpers.Call(func(o options.ColorFromSpaceOptions) (any, error) {
			v, _, e := client.Color.FromSpace(ctx, o)
			return v, e
		}, options.ColorFromSpaceOptions{Value: osb.Vector4{X: 1, Y: 0, Z: 0, W: 1},

			Space: helpers.Ptr(osb.COLORSPACE_RGB)}),

		// A gradient samples its color stops at a position from 0 to 1; `gradientChannel` bakes it
		// into keyframes over a time range.
		"gradient": helpers.Call(func(o options.ColorGradientOptions) (any, error) {
			v, _, e := client.Color.Gradient(ctx, o)
			return v, e
		}, options.ColorGradientOptions{Stops: stops,

			T:     0.5,
			Space: helpers.Ptr(osb.COLORSPACE_RGB)}),

		"gradientChannel": helpers.Call(func(o options.ColorGradientChannelOptions) (any, error) {
			v, _, e := client.Color.GradientChannel(ctx, o)
			return v, e
		}, options.ColorGradientChannelOptions{Stops: stops,

			Count: helpers.Ptr(int32(5)),
			Start: helpers.Ptr(0.0),
			End:   helpers.Ptr(100.0)}),

		"grayscale": helpers.Call(func(o options.ColorGrayscaleOptions) (any, error) {
			v, _, e := client.Color.Grayscale(ctx, o)
			return v, e
		}, options.ColorGrayscaleOptions{Color: rgb}),

		"invert": helpers.Call(func(o options.ColorInvertOptions) (any, error) {
			v, _, e := client.Color.Invert(ctx, o)
			return v, e
		}, options.ColorInvertOptions{Color: rgb}),

		"lighten": helpers.Call(func(o options.ColorLightenOptions) (any, error) {
			v, _, e := client.Color.Lighten(ctx, o)
			return v, e
		}, options.ColorLightenOptions{Color: rgb, Amount: 0.2}),

		// `mix` blends toward another color by a weight; `shade` and `tint` blend toward black and
		// white.
		"mix": helpers.Call(func(o options.ColorMixOptions) (any, error) {
			v, _, e := client.Color.Mix(ctx, o)
			return v, e
		}, options.ColorMixOptions{Color: rgb, Other: other, Weight: helpers.Ptr(0.5)}),

		// `offset` adds to and `scale` multiplies the components in the given space; the
		// `...Channel` forms change every keyframe of a color channel.
		"offset": helpers.Call(func(o options.ColorOffsetOptions) (any, error) {
			v, _, e := client.Color.Offset(ctx, o)
			return v, e
		}, options.ColorOffsetOptions{Color: rgb,

			Space: helpers.Ptr(osb.COLORSPACE_RGB),
			Delta: osb.Vector4{X: 0.1, Y: 0, Z: 0, W: 0}}),

		"offsetChannel": helpers.Call(func(o options.ColorOffsetChannelOptions) (any, error) {
			v, _, e := client.Color.OffsetChannel(ctx, o)
			return v, e
		}, options.ColorOffsetChannelOptions{Channel: channel,

			Space: helpers.Ptr(osb.COLORSPACE_RGB),
			Delta: osb.Vector4{X: 0.1, Y: 0, Z: 0, W: 0}}),

		"opacify": helpers.Call(func(o options.ColorOpacifyOptions) (any, error) {
			v, _, e := client.Color.Opacify(ctx, o)
			return v, e
		}, options.ColorOpacifyOptions{Color: rgb, Amount: 0.2}),

		// `randomize` picks each component between min and max from a seed, so the same seed gives
		// the same color.
		"randomize": helpers.Call(func(o options.ColorRandomizeOptions) (any, error) {
			v, _, e := client.Color.Randomize(ctx, o)
			return v, e
		}, options.ColorRandomizeOptions{Color: rgb,

			Seed: helpers.Ptr(int64(1)),
			Min:  helpers.Ptr(osb.Vector4{}),
			Max:  helpers.Ptr(osb.Vector4{X: 1, Y: 1, Z: 1, W: 1})}),

		"randomizeChannel": helpers.Call(func(o options.ColorRandomizeChannelOptions) (any, error) {
			v, _, e := client.Color.RandomizeChannel(ctx, o)
			return v, e
		}, options.ColorRandomizeChannelOptions{Channel: channel,

			Seed: helpers.Ptr(int64(1)),
			Min:  helpers.Ptr(osb.Vector4{}),
			Max:  helpers.Ptr(osb.Vector4{X: 1, Y: 1, Z: 1, W: 1})}),

		"rotateHue": helpers.Call(func(o options.ColorRotateHueOptions) (any, error) {
			v, _, e := client.Color.RotateHue(ctx, o)
			return v, e
		}, options.ColorRotateHueOptions{Color: rgb, Degrees: 45.0}),

		"saturate": helpers.Call(func(o options.ColorSaturateOptions) (any, error) {
			v, _, e := client.Color.Saturate(ctx, o)
			return v, e
		}, options.ColorSaturateOptions{Color: rgb, Amount: 0.2}),

		"scale": helpers.Call(func(o options.ColorScaleOptions) (any, error) {
			v, _, e := client.Color.Scale(ctx, o)
			return v, e
		}, options.ColorScaleOptions{Color: rgb,

			Space:  helpers.Ptr(osb.COLORSPACE_RGB),
			Factor: osb.Vector4{X: 1.1, Y: 1, Z: 1, W: 1}}),

		"scaleChannel": helpers.Call(func(o options.ColorScaleChannelOptions) (any, error) {
			v, _, e := client.Color.ScaleChannel(ctx, o)
			return v, e
		}, options.ColorScaleChannelOptions{Channel: channel,

			Space:  helpers.Ptr(osb.COLORSPACE_RGB),
			Factor: osb.Vector4{X: 1.1, Y: 1, Z: 1, W: 1}}),

		// `setComponent` replaces one component by index (0 = red).
		"setComponent": helpers.Call(func(o options.ColorSetComponentOptions) (any, error) {
			v, _, e := client.Color.SetComponent(ctx, o)
			return v, e
		}, options.ColorSetComponentOptions{Color: rgb, Component: int32(0), Value: 0.5}),

		"shade": helpers.Call(func(o options.ColorShadeOptions) (any, error) {
			v, _, e := client.Color.Shade(ctx, o)
			return v, e
		}, options.ColorShadeOptions{Color: rgb, Weight: helpers.Ptr(0.5)}),

		"tint": helpers.Call(func(o options.ColorTintOptions) (any, error) {
			v, _, e := client.Color.Tint(ctx, o)
			return v, e
		}, options.ColorTintOptions{Color: rgb, Weight: helpers.Ptr(0.5)}),

		"toSpace": helpers.Call(func(o options.ColorToSpaceOptions) (any, error) {
			v, _, e := client.Color.ToSpace(ctx, o)
			return v, e
		}, options.ColorToSpaceOptions{Color: rgb, Space: helpers.Ptr(osb.COLORSPACE_HSL)}),

		"transparentize": helpers.Call(func(o options.ColorTransparentizeOptions) (any, error) {
			v, _, e := client.Color.Transparentize(ctx, o)
			return v, e
		}, options.ColorTransparentizeOptions{Color: rgb, Amount: 0.2}),

		"withAlpha": helpers.Call(func(o options.ColorWithAlphaOptions) (any, error) {
			v, _, e := client.Color.WithAlpha(ctx, o)
			return v, e
		}, options.ColorWithAlphaOptions{Color: rgb, Alpha: 0.5}),
	}

	helpers.Print(results)
}
