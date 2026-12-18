//go:build ignore

// Keyframe helper client: constructors, channel transforms and generic call.
//
// Run from examples/go:
//   go run ./libraries/keyframe.go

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

	channel := shared.Channel()
	outQuad := osb.OSBEASING_OUT_QUAD

	results := map[string]any{
		"align": shared.Call(func(o options.KeyframeAlignKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.AlignKeyframes(ctx, o)
			return v, e
		}, options.KeyframeAlignKeyframesOptions{Channel: shared.Ptr(channel), Beat: shared.Ptr(250.0)}),
		"ease": shared.Call(func(o options.KeyframeEaseKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.EaseKeyframes(ctx, o)
			return v, e
		}, options.KeyframeEaseKeyframesOptions{Channel: shared.Ptr(channel), Easing: *osb.OsbEasingValue(outQuad)}),
		"flatten": shared.Call(func(o options.KeyframeFlattenOptions) (any, error) {
			v, _, e := client.Keyframe.Flatten(ctx, o)
			return v, e
		}, options.KeyframeFlattenOptions{Channel: shared.Ptr(channel), Mode: shared.Ptr(osb.FLATTENMODE_MEAN)}),
		"loop": shared.Call(func(o options.KeyframeLoopKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.LoopKeyframes(ctx, o)
			return v, e
		}, options.KeyframeLoopKeyframesOptions{Channel: shared.Ptr(channel), Count: shared.Ptr(int32(2))}),
		"merge": shared.Call(func(o options.KeyframeMergeKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.MergeKeyframes(ctx, o)
			return v, e
		}, options.KeyframeMergeKeyframesOptions{Channel: shared.Ptr(channel), Other: channel}),
		"mirror": shared.Call(func(o options.KeyframeMirrorOptions) (any, error) {
			v, _, e := client.Keyframe.Mirror(ctx, o)
			return v, e
		}, options.KeyframeMirrorOptions{Channel: shared.Ptr(channel), Pivot: shared.Ptr(100.0)}),
		"offset": shared.Call(func(o options.KeyframeOffsetKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.OffsetKeyframes(ctx, o)
			return v, e
		}, options.KeyframeOffsetKeyframesOptions{Channel: shared.Ptr(channel), Delta: shared.Ptr(10.0)}),
		"pulse": shared.Call(func(o options.KeyframePulseOptions) (any, error) {
			v, _, e := client.Keyframe.Pulse(ctx, o)
			return v, e
		}, options.KeyframePulseOptions{Amplitude: shared.Ptr(10.0), Frequency: shared.Ptr(2.0)}),
		"randomize": shared.Call(func(o options.KeyframeRandomizeOptions) (any, error) {
			v, _, e := client.Keyframe.Randomize(ctx, o)
			return v, e
		}, options.KeyframeRandomizeOptions{Channel: shared.Ptr(channel), Seed: shared.Ptr(int64(1)), Min: shared.Ptr(0.0), Max: shared.Ptr(10.0)}),
		"repeat": shared.Call(func(o options.KeyframeRepeatKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.RepeatKeyframes(ctx, o)
			return v, e
		}, options.KeyframeRepeatKeyframesOptions{Channel: shared.Ptr(channel), Count: shared.Ptr(int32(2))}),
		"resample": shared.Call(func(o options.KeyframeResampleKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.ResampleKeyframes(ctx, o)
			return v, e
		}, options.KeyframeResampleKeyframesOptions{Channel: shared.Ptr(channel), Count: shared.Ptr(int32(5))}),
		"reverse": shared.Call(func(o options.KeyframeReverseKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.ReverseKeyframes(ctx, o)
			return v, e
		}, options.KeyframeReverseKeyframesOptions{Channel: shared.Ptr(channel)}),
		"scale": shared.Call(func(o options.KeyframeScaleKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.ScaleKeyframes(ctx, o)
			return v, e
		}, options.KeyframeScaleKeyframesOptions{Channel: shared.Ptr(channel), Factor: 2.0}),
		"scatter": shared.Call(func(o options.KeyframeScatterOptions) (any, error) {
			v, _, e := client.Keyframe.Scatter(ctx, o)
			return v, e
		}, options.KeyframeScatterOptions{Seed: shared.Ptr(int64(1)), Count: shared.Ptr(int32(5))}),
		"simplify": shared.Call(func(o options.KeyframeSimplifyKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.SimplifyKeyframes(ctx, o)
			return v, e
		}, options.KeyframeSimplifyKeyframesOptions{Channel: shared.Ptr(channel), Tolerance: shared.Ptr(0.5)}),
		"smooth": shared.Call(func(o options.KeyframeSmoothKeyframesOptions) (any, error) {
			v, _, e := client.Keyframe.SmoothKeyframes(ctx, o)
			return v, e
		}, options.KeyframeSmoothKeyframesOptions{Channel: shared.Ptr(channel), Window: shared.Ptr(int32(3))}),
		"stagger": shared.Call(func(o options.KeyframeStaggerOptions) (any, error) {
			v, _, e := client.Keyframe.Stagger(ctx, o)
			return v, e
		}, options.KeyframeStaggerOptions{Index: int32(3), Step: 100.0}),
		"call": shared.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Keyframe.Call(ctx, options.HelperOptions{Name: "keyframe.scaleKeyframes", Input: map[string]any{"channel": channel, "factor": 2.0}})
			return v, e
		}, options.HelperOptions{}),
	}

	shared.Print(results)
}
