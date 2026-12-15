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
		"amplify": shared.Call(func(o options.EasingAmplifyEasingOptions) (any, error) {
			v, _, e := client.Easing.AmplifyEasing(ctx, o)
			return v, e
		}, options.EasingAmplifyEasingOptions{Easing: inQuad, T: 0.5, Amount: 2.0}),
		"amplifyBezier": shared.Call(func(o options.EasingAmplifyBezierOptions) (any, error) {
			v, _, e := client.Easing.AmplifyBezier(ctx, o)
			return v, e
		}, options.EasingAmplifyBezierOptions{X1: 0.42, Y1: 0.0, X2: 0.58, Y2: 1.0, T: 0.5, Amount: shared.Ptr(2.0)}),
		"bezier": shared.Call(func(o options.EasingBezierValueOptions) (any, error) {
			v, _, e := client.Easing.BezierValue(ctx, o)
			return v, e
		}, options.EasingBezierValueOptions{X1: 0.42, Y1: 0.0, X2: 0.58, Y2: 1.0, T: 0.5}),
		"blend": shared.Call(func(o options.EasingBlendEasingOptions) (any, error) {
			v, _, e := client.Easing.BlendEasing(ctx, o)
			return v, e
		}, options.EasingBlendEasingOptions{A: inQuad, B: outQuad, T: 0.5, Amount: shared.Ptr(0.5)}),
		"call": shared.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Easing.Call(ctx, options.HelperOptions{Name: "easing.reverseEasing", Input: map[string]any{"easing": osbtk.EASING_IN_QUAD, "t": 0.5}})
			return v, e
		}, options.HelperOptions{}),
		"compose": shared.Call(func(o options.EasingComposeEasingOptions) (any, error) {
			v, _, e := client.Easing.ComposeEasing(ctx, o)
			return v, e
		}, options.EasingComposeEasingOptions{Outer: outQuad, Inner: inQuad, T: 0.5}),
		"mirror": shared.Call(func(o options.EasingMirrorEasingOptions) (any, error) {
			v, _, e := client.Easing.MirrorEasing(ctx, o)
			return v, e
		}, options.EasingMirrorEasingOptions{Easing: inQuad, T: 0.25}),
		"pingPong": shared.Call(func(o options.EasingPingPongEasingOptions) (any, error) {
			v, _, e := client.Easing.PingPongEasing(ctx, o)
			return v, e
		}, options.EasingPingPongEasingOptions{Easing: inQuad, T: 0.75}),
		"remap": shared.Call(func(o options.EasingRemapEasingOptions) (any, error) {
			v, _, e := client.Easing.RemapEasing(ctx, o)
			return v, e
		}, options.EasingRemapEasingOptions{Segments: segments, T: 0.5}),
		"repeat": shared.Call(func(o options.EasingRepeatEasingOptions) (any, error) {
			v, _, e := client.Easing.RepeatEasing(ctx, o)
			return v, e
		}, options.EasingRepeatEasingOptions{Easing: inQuad, T: 1.25, Count: shared.Ptr(int32(2))}),
		"reverse": shared.Call(func(o options.EasingReverseEasingOptions) (any, error) {
			v, _, e := client.Easing.ReverseEasing(ctx, o)
			return v, e
		}, options.EasingReverseEasingOptions{Easing: inQuad, T: 0.25}),
		"sample": shared.Call(func(o options.EasingSampleEasingOptions) (any, error) {
			v, _, e := client.Easing.SampleEasing(ctx, o)
			return v, e
		}, options.EasingSampleEasingOptions{Easing: inQuad, Count: shared.Ptr(int32(5))}),
		"sampleBezier": shared.Call(func(o options.EasingSampleBezierOptions) (any, error) {
			v, _, e := client.Easing.SampleBezier(ctx, o)
			return v, e
		}, options.EasingSampleBezierOptions{X1: 0.42, Y1: 0.0, X2: 0.58, Y2: 1.0, Count: shared.Ptr(int32(5))}),
		"stagger": shared.Call(func(o options.EasingStaggerEasingOptions) (any, error) {
			v, _, e := client.Easing.StaggerEasing(ctx, o)
			return v, e
		}, options.EasingStaggerEasingOptions{Index: int32(3), Step: 100.0}),
		"stretch": shared.Call(func(o options.EasingStretchEasingOptions) (any, error) {
			v, _, e := client.Easing.StretchEasing(ctx, o)
			return v, e
		}, options.EasingStretchEasingOptions{Easing: inQuad, T: 50.0, From: 0.0, To: 100.0}),
	}

	shared.Print(results)
}
