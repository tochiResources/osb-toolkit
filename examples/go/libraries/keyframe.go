//go:build ignore

// Keyframe helper client: constructors, channel transforms and generic call.
//
// Run from examples/go:
//   go run ./libraries/keyframe.go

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

	channel := helpers.Channel()
	outQuad := osb.OSBEASING_OUT_QUAD

	results := map[string]any{
		"align": helpers.Call(func(o options.KeyframeAlignKeyframesOptions) (any, error) {
			// A channel is a list of timed values. `alignKeyframes` snaps the times to a beat
			// length; `easeKeyframes` sets the easing between them.
			v, _, e := client.Keyframe.AlignKeyframes(ctx, o)
			return v, e
		}, options.KeyframeAlignKeyframesOptions{Channel: helpers.Ptr(channel),

			Beat: helpers.Ptr(250.0)}),

		"ease": helpers.Call(func(o options.KeyframeEaseKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.EaseKeyframes(ctx, o)
			return v, e
		}, options.KeyframeEaseKeyframesOptions{Channel: helpers.Ptr(channel),

			Easing: *osb.OsbEasingValue(outQuad)}),

		// `flatten` collapses the values to one (here their mean).
		"flatten": helpers.Call(func(o options.KeyframeFlattenOptions) (any, error) {
			v, _, e := client.Keyframe.Flatten(ctx, o)
			return v, e
		}, options.KeyframeFlattenOptions{Channel: helpers.Ptr(channel),

			Mode: helpers.Ptr(osb.FLATTENMODE_MEAN)}),

		"loop": helpers.Call(func(o options.KeyframeLoopKeyframesOptions) (any, error) {
			// `loopKeyframes` and `repeatKeyframes` play the channel `count` times;
			// `mergeKeyframes` joins two channels; `mirror` reflects the times around a pivot.
			v, _, e := client.Keyframe.LoopKeyframes(ctx, o)
			return v, e
		}, options.KeyframeLoopKeyframesOptions{Channel: helpers.Ptr(channel),

			Count: helpers.Ptr(int32(2))}),

		"merge": helpers.Call(func(o options.KeyframeMergeKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.MergeKeyframes(ctx, o)
			return v, e
		}, options.KeyframeMergeKeyframesOptions{Channel: helpers.Ptr(channel), Other: channel}),

		"mirror": helpers.Call(func(o options.KeyframeMirrorOptions) (any, error) {
			v, _, e := client.Keyframe.Mirror(ctx, o)
			return v, e
		}, options.KeyframeMirrorOptions{Channel: helpers.Ptr(channel), Pivot: helpers.Ptr(100.0)}),

		"offset": helpers.Call(func(o options.KeyframeOffsetKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.OffsetKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOffsetKeyframesOptions{Channel: helpers.Ptr(channel),

			Delta: helpers.Ptr(10.0)}),

		// Generators: `pulse` builds a wave from an amplitude and frequency; `scatter` and
		// `stagger` build seeded or evenly delayed values.
		"pulse": helpers.Call(func(o options.KeyframePulseOptions) (any, error) {
			v, _, e := client.Keyframe.Pulse(ctx, o)
			return v, e
		}, options.KeyframePulseOptions{Amplitude: helpers.Ptr(10.0), Frequency: helpers.Ptr(2.0)}),

		// `randomize` replaces the values with seeded random ones between min and max.
		"randomize": helpers.Call(func(o options.KeyframeRandomizeOptions) (any, error) {
			v, _, e := client.Keyframe.Randomize(ctx, o)
			return v, e
		}, options.KeyframeRandomizeOptions{Channel: helpers.Ptr(channel),

			Seed: helpers.Ptr(int64(1)),
			Min:  helpers.Ptr(0.0),
			Max:  helpers.Ptr(10.0)}),

		"repeat": helpers.Call(func(o options.KeyframeRepeatKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.RepeatKeyframes(ctx, o)
			return v, e
		}, options.KeyframeRepeatKeyframesOptions{Channel: helpers.Ptr(channel),

			Count: helpers.Ptr(int32(2))}),

		"resample": helpers.Call(func(o options.KeyframeResampleKeyframesOptions) (any, error) {
			// `resampleKeyframes` evaluates the channel at `count` even times; `simplifyKeyframes`
			// drops keys the curve does not need within a tolerance; `smoothKeyframes` averages
			// over a window.
			v, _, e := client.Keyframe.ResampleKeyframes(ctx, o)
			return v, e
		}, options.KeyframeResampleKeyframesOptions{Channel: helpers.Ptr(channel),

			Count: helpers.Ptr(int32(5))}),

		"reverse": helpers.Call(func(o options.KeyframeReverseKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.ReverseKeyframes(ctx, o)
			return v, e
		}, options.KeyframeReverseKeyframesOptions{Channel: helpers.Ptr(channel)}),

		"scale": helpers.Call(func(o options.KeyframeScaleKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.ScaleKeyframes(ctx, o)
			return v, e
		}, options.KeyframeScaleKeyframesOptions{Channel: helpers.Ptr(channel), Factor: 2.0}),

		"scatter": helpers.Call(func(o options.KeyframeScatterOptions) (any, error) {
			v, _, e := client.Keyframe.Scatter(ctx, o)
			return v, e
		}, options.KeyframeScatterOptions{Seed: helpers.Ptr(int64(1)),

			Count: helpers.Ptr(int32(5))}),

		"simplify": helpers.Call(func(o options.KeyframeSimplifyKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.SimplifyKeyframes(ctx, o)
			return v, e
		}, options.KeyframeSimplifyKeyframesOptions{Channel: helpers.Ptr(channel),

			Tolerance: helpers.Ptr(0.5)}),

		"smooth": helpers.Call(func(o options.KeyframeSmoothKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.SmoothKeyframes(ctx, o)
			return v, e
		}, options.KeyframeSmoothKeyframesOptions{Channel: helpers.Ptr(channel),

			Window: helpers.Ptr(int32(3))}),

		"stagger": helpers.Call(func(o options.KeyframeStaggerOptions) (any, error) {
			v, _, e := client.Keyframe.Stagger(ctx, o)
			return v, e
		}, options.KeyframeStaggerOptions{Index: int32(3), Step: 100.0}),

		"call": helpers.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Keyframe.Call(ctx, options.HelperOptions{
				Name:  "keyframe.scaleKeyframes",
				Input: map[string]any{"channel": channel, "factor": 2.0},
			})

			return v, e
		}, options.HelperOptions{}),
	}

	helpers.Print(results)
}
