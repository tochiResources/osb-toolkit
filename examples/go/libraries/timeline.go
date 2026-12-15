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

	channel := map[string]any{
		"keys": []any{
			map[string]any{"time": 0.0, "value": []float64{0, 0}},
			map[string]any{"time": 1000.0, "value": []float64{100, 50}},
		},
	}
	timeline := map[string]any{
		"clips": []any{
			map[string]any{
				"start": 0.0,
				"channel": map[string]any{
					"keys": []any{
						map[string]any{"time": 0.0, "value": []float64{0}},
						map[string]any{"time": 100.0, "value": []float64{1}},
					},
				},
			},
			map[string]any{"start": 200.0, "channel": channel},
		},
	}
	call := func(fn func(options.TimelineOptions) (any, error), opts options.TimelineOptions) any {
		value, err := fn(opts)
		if err != nil {
			return map[string]any{"error": err.Error()}
		}
		return value
	}

	results := map[string]any{
		"add": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Add(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline, Channel: channel, Start: shared.Ptr(500.0)}),
		"allClips": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.AllClips(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline}),
		"childCount": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.ChildCount(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline}),
		"clipCount": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.ClipCount(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline}),
		"duration": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Duration(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline}),
		"flush": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Flush(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline}),
		"group": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Group(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline, Child: timeline}),
		"merge": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Merge(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline, Other: timeline}),
		"create": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.New(ctx, o)
			return v, e
		}, options.TimelineOptions{Channel: channel}),
		"repeat": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Repeat(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline, Count: shared.Ptr(int32(2))}),
		"reverse": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Reverse(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline}),
		"scale": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Scale(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline, Factor: shared.Ptr(2.0)}),
		"shift": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Shift(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline, Delta: shared.Ptr(100.0)}),
		"slice": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Slice(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline, Start: shared.Ptr(0.0), End: shared.Ptr(100.0)}),
		"stagger": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Stagger(ctx, o)
			return v, e
		}, options.TimelineOptions{
			Timeline: timeline, Start: shared.Ptr(0.0),
			Step: shared.Ptr(100.0), Count: shared.Ptr(int32(3)),
		}),
		"timeRange": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.TimeRange(ctx, o)
			return v, e
		}, options.TimelineOptions{Timeline: timeline}),
		"call": call(func(o options.TimelineOptions) (any, error) {
			v, _, e := client.Timeline.Call(ctx, options.HelperOptions{
				Name:  "timeline.durationOf",
				Input: map[string]any{"timeline": timeline},
			})
			return v, e
		}, options.TimelineOptions{}),
	}

	shared.Print(results)
}
