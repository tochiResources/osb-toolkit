//go:build ignore

// Easing helper client: amplification, blending, remapping, sampling and generic call.
//
// Run from examples/go:
//   go run ./libraries/easing.go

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

	inQuad := osbtk.EASING_IN_QUAD
	outQuad := osbtk.EASING_OUT_QUAD
	call := func(fn func(options.EasingHelperOptions) (any, error), opts options.EasingHelperOptions) any {
		value, err := fn(opts)
		if err != nil {
			return map[string]any{"error": err.Error()}
		}
		return value
	}

	segments := []osbtk.EasingSegmentInput{
		{
			Start: 0, End: 0.5, From: 0, To: 0.5,
			Easing: *osbtk.NewNullableEasing(&inQuad),
		},
		{
			Start: 0.5, End: 1, From: 0.5, To: 1,
			Easing: *osbtk.NewNullableEasing(&outQuad),
		},
	}

	results := map[string]any{
		"amplify": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.AmplifyEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{
			Easing: &inQuad, T: shared.Ptr(0.5), Amount: shared.Ptr(2.0),
		}),
		"amplifyBezier": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.AmplifyBezier(ctx, o)
			return v, e
		}, options.EasingHelperOptions{
			X1: shared.Ptr(0.42), Y1: shared.Ptr(0.0), X2: shared.Ptr(0.58), Y2: shared.Ptr(1.0),
			T: shared.Ptr(0.5), Amount: shared.Ptr(2.0),
		}),
		"bezier": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.BezierValue(ctx, o)
			return v, e
		}, options.EasingHelperOptions{
			X1: shared.Ptr(0.42), Y1: shared.Ptr(0.0), X2: shared.Ptr(0.58), Y2: shared.Ptr(1.0),
			T: shared.Ptr(0.5),
		}),
		"blend": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.BlendEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{
			A: &inQuad, B: &outQuad, T: shared.Ptr(0.5), Amount: shared.Ptr(0.5),
		}),
		"call": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.Call(ctx, options.HelperOptions{
				Name:  "easing.reverseEasing",
				Input: map[string]any{"easing": osbtk.EASING_IN_QUAD, "t": 0.5},
			})
			return v, e
		}, options.EasingHelperOptions{}),
		"compose": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.ComposeEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{
			Outer: &outQuad, Inner: &inQuad, T: shared.Ptr(0.5),
		}),
		"mirror": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.MirrorEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{Easing: &inQuad, T: shared.Ptr(0.25)}),
		"pingPong": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.PingPongEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{Easing: &inQuad, T: shared.Ptr(0.75)}),
		"remap": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.RemapEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{Segments: segments, T: shared.Ptr(0.5)}),
		"repeat": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.RepeatEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{Easing: &inQuad, T: shared.Ptr(1.25), Count: shared.Ptr(int32(2))}),
		"reverse": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.ReverseEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{Easing: &inQuad, T: shared.Ptr(0.25)}),
		"sample": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.SampleEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{Easing: &inQuad, Count: shared.Ptr(int32(5))}),
		"sampleBezier": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.SampleBezier(ctx, o)
			return v, e
		}, options.EasingHelperOptions{
			X1: shared.Ptr(0.42), Y1: shared.Ptr(0.0), X2: shared.Ptr(0.58), Y2: shared.Ptr(1.0),
			Count: shared.Ptr(int32(5)),
		}),
		"stagger": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.StaggerEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{Index: shared.Ptr(int32(3)), Step: shared.Ptr(100.0)}),
		"stretch": call(func(o options.EasingHelperOptions) (any, error) {
			v, _, e := client.Easing.StretchEasing(ctx, o)
			return v, e
		}, options.EasingHelperOptions{
			Easing: &inQuad, T: shared.Ptr(50.0), From: shared.Ptr(0.0), To: shared.Ptr(100.0),
		}),
	}

	shared.Print(results)
}
