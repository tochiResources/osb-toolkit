//go:build ignore

// Easing helper client: amplification, blending, remapping, sampling and generic call.
//
// Run from examples/go:
//   go run ./libraries/easing.go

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

	inQuad := osb.OSBEASING_IN_QUAD
	outQuad := osb.OSBEASING_OUT_QUAD

	segments := []osb.EasingSegment{
		{
			Start: 0, End: 0.5, From: 0, To: 0.5,
			Easing: *osb.NewNullableOsbEasing(&inQuad),
		},

		{
			Start: 0.5, End: 1, From: 0.5, To: 1,
			Easing: *osb.NewNullableOsbEasing(&outQuad),
		},
	}

	results := map[string]any{
		"amplify": helpers.Call(func(o options.EasingAmplifyEasingOptions) (any, error) {
			// Every helper evaluates an easing at progress `t` (0 to 1) and returns the eased
			// value. `amplify` exaggerates the curve by an amount.
			v, _, e := client.Easing.AmplifyEasing(ctx, o)
			return v, e
		}, options.EasingAmplifyEasingOptions{Easing: inQuad, T: 0.5, Amount: 2.0}),

		"amplifyBezier": helpers.Call(func(o options.EasingAmplifyBezierOptions) (any, error) {
			v, _, e := client.Easing.AmplifyBezier(ctx, o)
			return v, e
		}, options.EasingAmplifyBezierOptions{X1: 0.42,

			Y1:     0.0,
			X2:     0.58,
			Y2:     1.0,
			T:      0.5,
			Amount: helpers.Ptr(2.0)}),

		"bezier": helpers.Call(func(o options.EasingBezierValueOptions) (any, error) {
			// Cubic bezier easing from its two control points (x1, y1, x2, y2), like CSS
			// `cubic-bezier`.
			v, _, e := client.Easing.BezierValue(ctx, o)
			return v, e
		}, options.EasingBezierValueOptions{X1: 0.42, Y1: 0.0, X2: 0.58, Y2: 1.0, T: 0.5}),

		"blend": helpers.Call(func(o options.EasingBlendEasingOptions) (any, error) {
			// `blendEasing` mixes two easings by an amount; `composeEasing` feeds the inner
			// easing's result into the outer one.
			v, _, e := client.Easing.BlendEasing(ctx, o)
			return v, e
		}, options.EasingBlendEasingOptions{A: inQuad,

			B:      outQuad,
			T:      0.5,
			Amount: helpers.Ptr(0.5)}),

		"call": helpers.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Easing.Call(ctx, options.HelperOptions{
				Name:  "easing.reverseEasing",
				Input: map[string]any{"easing": osb.OSBEASING_IN_QUAD, "t": 0.5},
			})

			return v, e
		}, options.HelperOptions{}),

		"compose": helpers.Call(func(o options.EasingComposeEasingOptions) (any, error) {
			v, _, e := client.Easing.ComposeEasing(ctx, o)
			return v, e
		}, options.EasingComposeEasingOptions{Outer: outQuad, Inner: inQuad, T: 0.5}),

		"mirror": helpers.Call(func(o options.EasingMirrorEasingOptions) (any, error) {
			// `mirrorEasing` plays the easing forward then back; `pingPongEasing` keeps bouncing
			// past t = 1; `repeatEasing` restarts it `count` times.
			v, _, e := client.Easing.MirrorEasing(ctx, o)
			return v, e
		}, options.EasingMirrorEasingOptions{Easing: inQuad, T: 0.25}),

		"pingPong": helpers.Call(func(o options.EasingPingPongEasingOptions) (any, error) {
			v, _, e := client.Easing.PingPongEasing(ctx, o)
			return v, e
		}, options.EasingPingPongEasingOptions{Easing: inQuad, T: 0.75}),

		"remap": helpers.Call(func(o options.EasingRemapEasingOptions) (any, error) {
			// `remapEasing` builds one curve from segments, each mapping a slice of progress to a
			// value range with its own easing.
			v, _, e := client.Easing.RemapEasing(ctx, o)
			return v, e
		}, options.EasingRemapEasingOptions{Segments: segments, T: 0.5}),

		"repeat": helpers.Call(func(o options.EasingRepeatEasingOptions) (any, error) {
			v, _, e := client.Easing.RepeatEasing(ctx, o)
			return v, e
		}, options.EasingRepeatEasingOptions{Easing: inQuad,

			T:     1.25,
			Count: helpers.Ptr(int32(2))}),

		"reverse": helpers.Call(func(o options.EasingReverseEasingOptions) (any, error) {
			v, _, e := client.Easing.ReverseEasing(ctx, o)
			return v, e
		}, options.EasingReverseEasingOptions{Easing: inQuad, T: 0.25}),

		"sample": helpers.Call(func(o options.EasingSampleEasingOptions) (any, error) {
			// `sampleEasing` and `sampleBezier` return `count` evenly spaced values of the curve.
			v, _, e := client.Easing.SampleEasing(ctx, o)
			return v, e
		}, options.EasingSampleEasingOptions{Easing: inQuad, Count: helpers.Ptr(int32(5))}),

		"sampleBezier": helpers.Call(func(o options.EasingSampleBezierOptions) (any, error) {
			v, _, e := client.Easing.SampleBezier(ctx, o)
			return v, e
		}, options.EasingSampleBezierOptions{X1: 0.42,

			Y1:    0.0,
			X2:    0.58,
			Y2:    1.0,
			Count: helpers.Ptr(int32(5))}),

		"stagger": helpers.Call(func(o options.EasingStaggerEasingOptions) (any, error) {
			// `staggerEasing` gives the delay of item `index` when items start `step` ms apart;
			// `stretchEasing` evaluates the easing over a from..to range instead of 0..1.
			v, _, e := client.Easing.StaggerEasing(ctx, o)
			return v, e
		}, options.EasingStaggerEasingOptions{Index: int32(3), Step: 100.0}),

		"stretch": helpers.Call(func(o options.EasingStretchEasingOptions) (any, error) {
			v, _, e := client.Easing.StretchEasing(ctx, o)
			return v, e
		}, options.EasingStretchEasingOptions{Easing: inQuad, T: 50.0, From: 0.0, To: 100.0}),
	}

	helpers.Print(results)
}
