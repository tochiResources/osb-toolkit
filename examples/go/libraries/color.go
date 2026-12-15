//go:build ignore

// Color helper client: adjustments, mixing, gradients, spaces and channels.
//
// Run from examples/go:
//   go run ./libraries/color.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	rgb := shared.RGB
	other := osbtk.Color4{R: 0, G: 0, B: 1, A: 1}
	channel := map[string]any{
		"keys": []any{
			map[string]any{"time": 0.0, "value": []float64{1, 0, 0, 1}},
			map[string]any{"time": 100.0, "value": []float64{0, 0, 1, 1}},
		},
	}
	stops := []osbtk.ColorStopInput{
		{Offset: 0, Color: osbtk.Color4{R: 0, G: 0, B: 0, A: 1}},
		{Offset: 1, Color: osbtk.Color4{R: 1, G: 1, B: 1, A: 1}},
	}
	call := func(fn func(options.ColorOptions) (any, error), opts options.ColorOptions) any {
		value, err := fn(opts)
		if err != nil {
			return map[string]any{"error": err.Error()}
		}
		return value
	}

	// The typed ColorRequest `op` field shares the bridge operation key, so
	// `apply`/`applyChannel` report an error here; the working path is
	// `Helpers` (`color.lighten`, etc.) shown in the helpers example.
	results := map[string]any{
		"adjustHue": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.AdjustHue(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Degrees: shared.Ptr(120.0)}),
		"apply": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Apply(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Op: shared.Ptr("lighten"), Amount: shared.Ptr(0.2)}),
		"applyChannel": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.ApplyChannel(ctx, o)
			return v, e
		}, options.ColorOptions{Channel: channel, Op: shared.Ptr("lighten"), Amount: shared.Ptr(0.2)}),
		"call": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Call(ctx, options.HelperOptions{
				Name: "color.grayscale", Input: map[string]any{"color": rgb},
			})
			return v, e
		}, options.ColorOptions{}),
		"complement": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Complement(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb}),
		"darken": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Darken(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Amount: shared.Ptr(0.2)}),
		"desaturate": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Desaturate(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Amount: shared.Ptr(0.2)}),
		"fade": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Fade(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Amount: shared.Ptr(0.2)}),
		"fadeIn": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.FadeIn(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Amount: shared.Ptr(0.2)}),
		"fadeOut": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.FadeOut(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Amount: shared.Ptr(0.2)}),
		"fromSpace": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.FromSpace(ctx, o)
			return v, e
		}, options.ColorOptions{Value: []float64{1, 0, 0, 1}, Space: shared.Ptr("rgb")}),
		"gradient": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Gradient(ctx, o)
			return v, e
		}, options.ColorOptions{Stops: stops, T: shared.Ptr(0.5), Space: shared.Ptr("rgb")}),
		"gradientChannel": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.GradientChannel(ctx, o)
			return v, e
		}, options.ColorOptions{
			Stops: stops, Count: shared.Ptr(int32(5)),
			Start: shared.Ptr(0.0), End: shared.Ptr(100.0),
		}),
		"grayscale": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Grayscale(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb}),
		"invert": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Invert(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb}),
		"lighten": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Lighten(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Amount: shared.Ptr(0.2)}),
		"mix": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Mix(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Other: &other, Weight: shared.Ptr(0.5)}),
		"offset": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Offset(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Space: shared.Ptr("rgb"), Delta: []float64{0.1, 0, 0, 0}}),
		"offsetChannel": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.OffsetChannel(ctx, o)
			return v, e
		}, options.ColorOptions{Channel: channel, Space: shared.Ptr("rgb"), Delta: []float64{0.1, 0, 0, 0}}),
		"opacify": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Opacify(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Amount: shared.Ptr(0.2)}),
		"randomize": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Randomize(ctx, o)
			return v, e
		}, options.ColorOptions{
			Color: &rgb, Seed: shared.Ptr(int64(1)),
			Min: []float64{0, 0, 0, 0}, Max: []float64{1, 1, 1, 1},
		}),
		"randomizeChannel": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.RandomizeChannel(ctx, o)
			return v, e
		}, options.ColorOptions{
			Channel: channel, Seed: shared.Ptr(int64(1)),
			Min: []float64{0, 0, 0, 0}, Max: []float64{1, 1, 1, 1},
		}),
		"rotateHue": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.RotateHue(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Degrees: shared.Ptr(45.0)}),
		"saturate": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Saturate(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Amount: shared.Ptr(0.2)}),
		"scale": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Scale(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Space: shared.Ptr("rgb"), Factor: []float64{1.1, 1, 1, 1}}),
		"scaleChannel": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.ScaleChannel(ctx, o)
			return v, e
		}, options.ColorOptions{Channel: channel, Space: shared.Ptr("rgb"), Factor: []float64{1.1, 1, 1, 1}}),
		"setComponent": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.SetComponent(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Component: shared.Ptr(int32(0)), Value: 0.5}),
		"shade": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Shade(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Weight: shared.Ptr(0.5)}),
		"tint": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Tint(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Weight: shared.Ptr(0.5)}),
		"toSpace": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.ToSpace(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Space: shared.Ptr("hsl")}),
		"transparentize": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.Transparentize(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Amount: shared.Ptr(0.2)}),
		"withAlpha": call(func(o options.ColorOptions) (any, error) {
			v, _, e := client.Color.WithAlpha(ctx, o)
			return v, e
		}, options.ColorOptions{Color: &rgb, Alpha: shared.Ptr(0.5)}),
	}

	shared.Print(results)
}
