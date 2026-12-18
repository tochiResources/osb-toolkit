//go:build ignore

// Command helper client: selection, transforms, easing, quantization and generic call.
//
// Run from examples/go:
//   go run ./libraries/command.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/examples/go/shared"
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

	// Factories take the required start time and value; EndTime, End and Easing
	// are optional fields (unset end values make an instant command).
	create := func(command *osb.StoryboardCommand, _ any, err error) osb.StoryboardCommand {
		if err != nil {
			panic(err)
		}
		return *command
	}
	fadeIn := options.NewCommandScalarCreateOptions(0, 0)
	fadeIn.EndTime, fadeIn.End = shared.Ptr(100.0), shared.Ptr(1.0)
	fadeOut := options.NewCommandScalarCreateOptions(200, 1)
	fadeOut.EndTime, fadeOut.End = shared.Ptr(300.0), shared.Ptr(0.0)
	fadeOut.Easing = osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD)
	commands := []osb.StoryboardCommand{
		create(client.Command.CreateFade(ctx, fadeIn)),
		create(client.Command.CreateFade(ctx, fadeOut)),
	}
	kind := osb.STORYBOARDCOMMANDKIND_FADE
	easing := osb.OSBEASING_OUT_QUAD

	results := map[string]any{
		"align": shared.Call(func(o options.CommandAlignCommandsOptions) (any, error) {
			v, _, e := client.Command.AlignCommands(ctx, o)
			return v, e
		}, options.CommandAlignCommandsOptions{Commands: commands, Beat: shared.Ptr(500.0), Offset: shared.Ptr(0.0), Subdivision: shared.Ptr(int32(4)), ValueStep: shared.Ptr(0.0)}),
		"applyBezier": shared.Call(func(o options.CommandApplyBezierOptions) (any, error) {
			v, _, e := client.Command.ApplyBezier(ctx, o)
			return v, e
		}, options.CommandApplyBezierOptions{Commands: commands, Kind: kind, X1: 0.42, Y1: 0.0, X2: 0.58, Y2: 1.0, Samples: shared.Ptr(int32(4))}),
		"applyEasing": shared.Call(func(o options.CommandApplyEasingOptions) (any, error) {
			v, _, e := client.Command.ApplyEasing(ctx, o)
			return v, e
		}, options.CommandApplyEasingOptions{Commands: commands, Kind: kind, Easing: *osb.OsbEasingValue(easing), Samples: shared.Ptr(int32(4))}),
		"call": shared.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Command.Call(ctx, options.HelperOptions{Name: "command.shiftCommands", Input: map[string]any{"commands": commands, "delta": 50.0}})
			return v, e
		}, options.HelperOptions{}),
		"duplicate": shared.Call(func(o options.CommandDuplicateCommandsOptions) (any, error) {
			v, _, e := client.Command.DuplicateCommands(ctx, o)
			return v, e
		}, options.CommandDuplicateCommandsOptions{Commands: commands, Offset: shared.Ptr(1000.0), Count: shared.Ptr(int32(2))}),
		"filter": shared.Call(func(o options.CommandFilterCommandsOptions) (any, error) {
			v, _, e := client.Command.FilterCommands(ctx, o)
			return v, e
		}, options.CommandFilterCommandsOptions{Commands: commands, Kind: &kind, Start: shared.Ptr(0.0), End: shared.Ptr(150.0)}),
		"flatten": shared.Call(func(o options.CommandFlattenCommandsOptions) (any, error) {
			v, _, e := client.Command.FlattenCommands(ctx, o)
			return v, e
		}, options.CommandFlattenCommandsOptions{Commands: commands, Mode: shared.Ptr(osb.FLATTENMODE_MEAN)}),
		"map": shared.Call(func(o options.CommandMapCommandsOptions) (any, error) {
			v, _, e := client.Command.MapCommands(ctx, o)
			return v, e
		}, options.CommandMapCommandsOptions{Commands: commands, ValueScale: shared.Ptr(2.0), ValueOffset: shared.Ptr(0.0)}),
		"merge": shared.Call(func(o options.CommandMergeCommandsOptions) (any, error) {
			v, _, e := client.Command.MergeCommands(ctx, o)
			return v, e
		}, options.CommandMergeCommandsOptions{Commands: commands, Tolerance: shared.Ptr(0.0)}),
		"quantize": shared.Call(func(o options.CommandQuantizeCommandsOptions) (any, error) {
			v, _, e := client.Command.QuantizeCommands(ctx, o)
			return v, e
		}, options.CommandQuantizeCommandsOptions{Commands: commands, TimeStep: shared.Ptr(50.0), ValueStep: shared.Ptr(0.1)}),
		"randomize": shared.Call(func(o options.CommandRandomizeCommandsOptions) (any, error) {
			v, _, e := client.Command.RandomizeCommands(ctx, o)
			return v, e
		}, options.CommandRandomizeCommandsOptions{Commands: commands, Seed: shared.Ptr(int64(1)), Min: shared.Ptr(0.0), Max: shared.Ptr(1.0)}),
		"remove": shared.Call(func(o options.CommandRemoveCommandsOptions) (any, error) {
			v, _, e := client.Command.RemoveCommands(ctx, o)
			return v, e
		}, options.CommandRemoveCommandsOptions{Commands: commands, Kind: &kind, Start: shared.Ptr(0.0), End: shared.Ptr(100.0)}),
		"reverse": shared.Call(func(o options.CommandReverseCommandsOptions) (any, error) {
			v, _, e := client.Command.ReverseCommands(ctx, o)
			return v, e
		}, options.CommandReverseCommandsOptions{Commands: commands}),
		"scale": shared.Call(func(o options.CommandScaleCommandsOptions) (any, error) {
			v, _, e := client.Command.ScaleCommands(ctx, o)
			return v, e
		}, options.CommandScaleCommandsOptions{Commands: commands, Factor: 2.0, Anchor: shared.Ptr(0.0)}),
		"select": shared.Call(func(o options.CommandSelectCommandsOptions) (any, error) {
			v, _, e := client.Command.SelectCommands(ctx, o)
			return v, e
		}, options.CommandSelectCommandsOptions{Commands: commands, Start: shared.Ptr(150.0)}),
		"setEasing": shared.Call(func(o options.CommandSetEasingOptions) (any, error) {
			v, _, e := client.Command.SetEasing(ctx, o)
			return v, e
		}, options.CommandSetEasingOptions{Commands: commands, Easing: *osb.OsbEasingValue(easing)}),
		"shift": shared.Call(func(o options.CommandShiftCommandsOptions) (any, error) {
			v, _, e := client.Command.ShiftCommands(ctx, o)
			return v, e
		}, options.CommandShiftCommandsOptions{Commands: commands, Delta: 100.0}),
		"split": shared.Call(func(o options.CommandSplitCommandsOptions) (any, error) {
			v, _, e := client.Command.SplitCommands(ctx, o)
			return v, e
		}, options.CommandSplitCommandsOptions{Commands: commands, At: 150.0}),
	}

	shared.Print(results)
}
