//go:build ignore

// Command helper client: selection, transforms, easing, quantization and generic call.
//
// Run from examples/go:
//   go run ./libraries/command.go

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

	fade := func(startTime, endTime, start, end float64) osbtk.StoryboardCommand {
		return osbtk.StoryboardCommand{
			Kind:      osbtk.STORYBOARDCOMMANDKIND_FADE,
			StartTime: startTime,
			EndTime:   endTime,
			Easing:    osbtk.EASING_NONE,
			Start:     shared.ScalarCommandValue(start),
			End:       shared.ScalarCommandValue(end),
		}
	}
	commands := []osbtk.StoryboardCommand{
		fade(0, 100, 0, 1),
		fade(200, 300, 1, 0),
	}
	kind := osbtk.STORYBOARDCOMMANDKIND_FADE
	easing := osbtk.EASING_OUT_QUAD
	call := func(fn func(options.CommandHelperOptions) (any, error), opts options.CommandHelperOptions) any {
		value, err := fn(opts)
		if err != nil {
			return map[string]any{"error": err.Error()}
		}
		return value
	}

	results := map[string]any{
		"align": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.AlignCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, Beat: shared.Ptr(500.0), Offset: shared.Ptr(0.0),
			Subdivision: shared.Ptr(int32(4)), ValueStep: shared.Ptr(0.0),
		}),
		"applyBezier": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.ApplyBezier(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, Kind: &kind,
			X1: shared.Ptr(0.42), Y1: shared.Ptr(0.0), X2: shared.Ptr(0.58), Y2: shared.Ptr(1.0),
			Samples: shared.Ptr(int32(4)),
		}),
		"applyEasing": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.ApplyEasing(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, Kind: &kind, Easing: &easing, Samples: shared.Ptr(int32(4)),
		}),
		"call": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.Call(ctx, options.HelperOptions{
				Name:  "command.shiftCommands",
				Input: map[string]any{"commands": commands, "delta": 50.0},
			})
			return v, e
		}, options.CommandHelperOptions{}),
		"duplicate": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.DuplicateCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, Offset: shared.Ptr(1000.0), Count: shared.Ptr(int32(2)),
		}),
		"filter": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.FilterCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, Kind: &kind, Start: shared.Ptr(0.0), End: shared.Ptr(150.0),
		}),
		"flatten": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.FlattenCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{Commands: commands, Mode: shared.Ptr("mean")}),
		"map": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.MapCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, Kind: &kind,
			ValueScale: shared.Ptr(2.0), ValueOffset: shared.Ptr(0.0),
		}),
		"merge": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.MergeCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{Commands: commands, Tolerance: shared.Ptr(0.0)}),
		"quantize": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.QuantizeCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, TimeStep: shared.Ptr(50.0), ValueStep: shared.Ptr(0.1),
		}),
		"randomize": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.RandomizeCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, Seed: shared.Ptr(int64(1)),
			Min: shared.Ptr(0.0), Max: shared.Ptr(1.0),
		}),
		"remove": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.RemoveCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, Kind: &kind, Start: shared.Ptr(0.0), End: shared.Ptr(100.0),
		}),
		"reverse": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.ReverseCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{Commands: commands}),
		"scale": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.ScaleCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{
			Commands: commands, Factor: shared.Ptr(2.0), Anchor: shared.Ptr(0.0),
		}),
		"select": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.SelectCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{Commands: commands, Start: shared.Ptr(150.0)}),
		"setEasing": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.SetEasing(ctx, o)
			return v, e
		}, options.CommandHelperOptions{Commands: commands, Easing: &easing}),
		"shift": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.ShiftCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{Commands: commands, Delta: shared.Ptr(100.0)}),
		"split": call(func(o options.CommandHelperOptions) (any, error) {
			v, _, e := client.Command.SplitCommands(ctx, o)
			return v, e
		}, options.CommandHelperOptions{Commands: commands, At: shared.Ptr(150.0)}),
	}

	shared.Print(results)
}
