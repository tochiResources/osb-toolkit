//go:build ignore

// Timeline helper client: composition, slicing, transforms and generic call.
//
// Run from examples/go:
//   go run ./libraries/timeline.go

package main

import (
	"context"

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

	channel := shared.Channel()
	timeline := shared.Timeline()

	results := map[string]any{
		"add": shared.Call(func(o options.TimelineAddOptions) (any, error) {
			v, _, e := client.Timeline.Add(ctx, o)
			return v, e
		}, options.TimelineAddOptions{Timeline: timeline, Channel: channel, Start: shared.Ptr(500.0)}),
		"allClips": shared.Call(func(o options.TimelineAllClipsOptions) (any, error) {
			v, _, e := client.Timeline.AllClips(ctx, o)
			return v, e
		}, options.TimelineAllClipsOptions{Timeline: timeline}),
		"childCount": shared.Call(func(o options.TimelineChildCountOptions) (any, error) {
			v, _, e := client.Timeline.ChildCount(ctx, o)
			return v, e
		}, options.TimelineChildCountOptions{Timeline: timeline}),
		"clipCount": shared.Call(func(o options.TimelineClipCountOptions) (any, error) {
			v, _, e := client.Timeline.ClipCount(ctx, o)
			return v, e
		}, options.TimelineClipCountOptions{Timeline: timeline}),
		"duration": shared.Call(func(o options.TimelineDurationOptions) (any, error) {
			v, _, e := client.Timeline.Duration(ctx, o)
			return v, e
		}, options.TimelineDurationOptions{Timeline: timeline}),
		"flush": shared.Call(func(o options.TimelineFlushOptions) (any, error) {
			v, _, e := client.Timeline.Flush(ctx, o)
			return v, e
		}, options.TimelineFlushOptions{Timeline: timeline}),
		"group": shared.Call(func(o options.TimelineGroupOptions) (any, error) {
			v, _, e := client.Timeline.Group(ctx, o)
			return v, e
		}, options.TimelineGroupOptions{Timeline: timeline, Child: &timeline}),
		"merge": shared.Call(func(o options.TimelineMergeOptions) (any, error) {
			v, _, e := client.Timeline.Merge(ctx, o)
			return v, e
		}, options.TimelineMergeOptions{Timeline: timeline, Other: timeline}),
		"create": func() any {
			v, _, e := client.Timeline.New(ctx)
			if e != nil {
				return map[string]any{"error": e.Error()}
			}
			return v
		}(),
		"repeat": shared.Call(func(o options.TimelineRepeatOptions) (any, error) {
			v, _, e := client.Timeline.Repeat(ctx, o)
			return v, e
		}, options.TimelineRepeatOptions{Timeline: timeline, Count: shared.Ptr(int32(2))}),
		"reverse": shared.Call(func(o options.TimelineReverseOptions) (any, error) {
			v, _, e := client.Timeline.Reverse(ctx, o)
			return v, e
		}, options.TimelineReverseOptions{Timeline: timeline}),
		"scale": shared.Call(func(o options.TimelineScaleOptions) (any, error) {
			v, _, e := client.Timeline.Scale(ctx, o)
			return v, e
		}, options.TimelineScaleOptions{Timeline: timeline, Factor: 2.0}),
		"shift": shared.Call(func(o options.TimelineShiftOptions) (any, error) {
			v, _, e := client.Timeline.Shift(ctx, o)
			return v, e
		}, options.TimelineShiftOptions{Timeline: timeline, Delta: 100.0}),
		"slice": shared.Call(func(o options.TimelineSliceOptions) (any, error) {
			v, _, e := client.Timeline.Slice(ctx, o)
			return v, e
		}, options.TimelineSliceOptions{Timeline: timeline, Start: 0.0, End: shared.Ptr(100.0)}),
		"stagger": shared.Call(func(o options.TimelineStaggerOptions) (any, error) {
			v, _, e := client.Timeline.Stagger(ctx, o)
			return v, e
		}, options.TimelineStaggerOptions{Timeline: timeline, Step: 100.0}),
		"timeRange": shared.Call(func(o options.TimelineTimeRangeOptions) (any, error) {
			v, _, e := client.Timeline.TimeRange(ctx, o)
			return v, e
		}, options.TimelineTimeRangeOptions{Timeline: timeline}),
		"call": shared.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Timeline.Call(ctx, options.HelperOptions{Name: "timeline.durationOf", Input: map[string]any{"timeline": timeline}})
			return v, e
		}, options.HelperOptions{}),
	}

	shared.Print(results)
}
