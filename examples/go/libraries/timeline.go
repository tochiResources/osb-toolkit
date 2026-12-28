//go:build ignore

// Timeline helper client: composition, slicing, transforms and generic call.
//
// Run from examples/go:
//   go run ./libraries/timeline.go

package main

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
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
	timeline := helpers.Timeline()

	// A timeline holds clips (channels placed at a start time) and child timelines. `add` places a
	// channel at 500 ms.
	results := map[string]any{
		"add": helpers.Call(func(o options.TimelineAddOptions) (any, error) {
			v, _, e := client.Timeline.Add(ctx, o)
			return v, e
		}, options.TimelineAddOptions{Timeline: timeline,

			Channel: channel,
			Start:   helpers.Ptr(500.0)}),

		// Queries: every clip (children included), the child and clip counts and the total
		// duration.
		"allClips": helpers.Call(func(o options.TimelineAllClipsOptions) (any, error) {
			v, _, e := client.Timeline.AllClips(ctx, o)
			return v, e
		}, options.TimelineAllClipsOptions{Timeline: timeline}),

		"childCount": helpers.Call(func(o options.TimelineChildCountOptions) (any, error) {
			v, _, e := client.Timeline.ChildCount(ctx, o)
			return v, e
		}, options.TimelineChildCountOptions{Timeline: timeline}),

		"clipCount": helpers.Call(func(o options.TimelineClipCountOptions) (any, error) {
			v, _, e := client.Timeline.ClipCount(ctx, o)
			return v, e
		}, options.TimelineClipCountOptions{Timeline: timeline}),

		"duration": helpers.Call(func(o options.TimelineDurationOptions) (any, error) {
			v, _, e := client.Timeline.Duration(ctx, o)
			return v, e
		}, options.TimelineDurationOptions{Timeline: timeline}),

		// `flush` bakes the clips into a single timeline; `group` nests one as a child and `merge`
		// joins two.
		"flush": helpers.Call(func(o options.TimelineFlushOptions) (any, error) {
			v, _, e := client.Timeline.Flush(ctx, o)
			return v, e
		}, options.TimelineFlushOptions{Timeline: timeline}),

		"group": helpers.Call(func(o options.TimelineGroupOptions) (any, error) {
			v, _, e := client.Timeline.Group(ctx, o)
			return v, e
		}, options.TimelineGroupOptions{Timeline: timeline, Child: &timeline}),

		"merge": helpers.Call(func(o options.TimelineMergeOptions) (any, error) {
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

		// Time edits on the whole tree: repeat, reverse, scale, shift, slice a window and stagger
		// the clips `step` ms apart.
		"repeat": helpers.Call(func(o options.TimelineRepeatOptions) (any, error) {
			v, _, e := client.Timeline.Repeat(ctx, o)
			return v, e
		}, options.TimelineRepeatOptions{Timeline: timeline, Count: helpers.Ptr(int32(2))}),

		"reverse": helpers.Call(func(o options.TimelineReverseOptions) (any, error) {
			v, _, e := client.Timeline.Reverse(ctx, o)
			return v, e
		}, options.TimelineReverseOptions{Timeline: timeline}),

		"scale": helpers.Call(func(o options.TimelineScaleOptions) (any, error) {
			v, _, e := client.Timeline.Scale(ctx, o)
			return v, e
		}, options.TimelineScaleOptions{Timeline: timeline, Factor: 2.0}),

		"shift": helpers.Call(func(o options.TimelineShiftOptions) (any, error) {
			v, _, e := client.Timeline.Shift(ctx, o)
			return v, e
		}, options.TimelineShiftOptions{Timeline: timeline, Delta: 100.0}),

		"slice": helpers.Call(func(o options.TimelineSliceOptions) (any, error) {
			v, _, e := client.Timeline.Slice(ctx, o)
			return v, e
		}, options.TimelineSliceOptions{Timeline: timeline, Start: 0.0, End: helpers.Ptr(100.0)}),

		"stagger": helpers.Call(func(o options.TimelineStaggerOptions) (any, error) {
			v, _, e := client.Timeline.Stagger(ctx, o)
			return v, e
		}, options.TimelineStaggerOptions{Timeline: timeline, Step: 100.0}),

		"timeRange": helpers.Call(func(o options.TimelineTimeRangeOptions) (any, error) {
			v, _, e := client.Timeline.TimeRange(ctx, o)
			return v, e
		}, options.TimelineTimeRangeOptions{Timeline: timeline}),

		"call": helpers.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Timeline.Call(ctx, options.HelperOptions{
				Name:  "timeline.durationOf",
				Input: map[string]any{"timeline": timeline},
			})

			return v, e
		}, options.HelperOptions{}),
	}

	helpers.Print(results)
}
