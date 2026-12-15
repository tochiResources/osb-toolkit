//go:build ignore

// Keyframe helper client: constructors, channel transforms and generic call.
//
// Run from examples/go:
//   go run ./libraries/keyframe.go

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

	channel := map[string]any{
		"keys": []any{
			map[string]any{"time": 0.0, "value": []float64{0, 0}},
			map[string]any{"time": 1000.0, "value": []float64{100, 50}},
		},
	}
	outQuad := osbtk.EASING_OUT_QUAD
	call := func(fn func(options.KeyframeOptions) (any, error), opts options.KeyframeOptions) any {
		value, err := fn(opts)
		if err != nil {
			return map[string]any{"error": err.Error()}
		}
		return value
	}

	results := map[string]any{
		"align": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.AlignKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Beat: shared.Ptr(250.0)}),
		"ease": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.EaseKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Easing: &outQuad}),
		"flatten": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.Flatten(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Mode: shared.Ptr("mean")}),
		"loop": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.LoopKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Count: shared.Ptr(int32(2))}),
		"merge": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.MergeKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Other: channel}),
		"mirror": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.Mirror(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Pivot: shared.Ptr(100.0)}),
		"offset": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.OffsetKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Delta: shared.Ptr(10.0)}),
		"pulse": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.Pulse(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Amplitude: shared.Ptr(10.0), Frequency: shared.Ptr(2.0)}),
		"randomize": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.Randomize(ctx, o)
			return v, e
		}, options.KeyframeOptions{
			Channel: channel, Seed: shared.Ptr(int64(1)),
			Min: []float64{0}, Max: []float64{10},
		}),
		"repeat": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.RepeatKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Count: shared.Ptr(int32(2))}),
		"resample": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.ResampleKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Count: shared.Ptr(int32(5))}),
		"reverse": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.ReverseKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel}),
		"scale": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.ScaleKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Factor: shared.Ptr(2.0)}),
		"scatter": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.Scatter(ctx, o)
			return v, e
		}, options.KeyframeOptions{Seed: shared.Ptr(int64(1)), Count: shared.Ptr(int32(5))}),
		"simplify": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.SimplifyKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Tolerance: shared.Ptr(0.5)}),
		"smooth": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.SmoothKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOptions{Channel: channel, Window: shared.Ptr(int32(3))}),
		"stagger": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.Stagger(ctx, o)
			return v, e
		}, options.KeyframeOptions{Index: shared.Ptr(int32(3)), Step: shared.Ptr(100.0)}),
		"call": call(func(o options.KeyframeOptions) (any, error) {
			v, _, e := client.Keyframe.Call(ctx, options.HelperOptions{
				Name:  "keyframe.scaleKeyframes",
				Input: map[string]any{"channel": channel, "factor": 2.0},
			})
			return v, e
		}, options.KeyframeOptions{}),
	}

	shared.Print(results)
}
