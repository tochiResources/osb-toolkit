//go:build ignore

// Command helper client: selection, transforms, easing, quantization and generic call.
//
// Run from examples/go:
//   go run ./libraries/command.go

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

	// Factories take the required start time and value; EndTime, End and Easing
	// are optional fields (unset end values make an instant command).
	create := func(command *osb.StoryboardCommand, _ any, err error) osb.StoryboardCommand {
		if err != nil {
			panic(err)
		}

		return *command
	}

	fadeIn := options.NewCommandScalarCreateOptions(0, 0)
	fadeIn.EndTime, fadeIn.End = helpers.Ptr(100.0), helpers.Ptr(1.0)
	fadeOut := options.NewCommandScalarCreateOptions(200, 1)
	fadeOut.EndTime, fadeOut.End = helpers.Ptr(300.0), helpers.Ptr(0.0)
	fadeOut.Easing = osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD)

	commands := []osb.StoryboardCommand{
		create(client.Command.CreateFade(ctx, fadeIn)),
		create(client.Command.CreateFade(ctx, fadeOut)),
	}

	kind := osb.STORYBOARDCOMMANDKIND_FADE
	easing := osb.OSBEASING_OUT_QUAD

	results := map[string]any{
		"align": helpers.Call(func(o options.CommandAlignCommandsOptions) (any, error) {
			// `alignCommands` snaps command times to a beat divided into subdivisions.
			v, _, e := client.Command.AlignCommands(ctx, o)
			return v, e
		}, options.CommandAlignCommandsOptions{Commands: commands,

			Beat:        helpers.Ptr(500.0),
			Offset:      helpers.Ptr(0.0),
			Subdivision: helpers.Ptr(int32(4)),
			ValueStep:   helpers.Ptr(0.0)}),

		// Bake an easing into a command: it is split into `samples` linear steps that follow the
		// curve.
		"applyBezier": helpers.Call(func(o options.CommandApplyBezierOptions) (any, error) {
			v, _, e := client.Command.ApplyBezier(ctx, o)
			return v, e
		}, options.CommandApplyBezierOptions{Commands: commands,

			Kind:    kind,
			X1:      0.42,
			Y1:      0.0,
			X2:      0.58,
			Y2:      1.0,
			Samples: helpers.Ptr(int32(4))}),

		"applyEasing": helpers.Call(func(o options.CommandApplyEasingOptions) (any, error) {
			v, _, e := client.Command.ApplyEasing(ctx, o)
			return v, e
		}, options.CommandApplyEasingOptions{Commands: commands,

			Kind:    kind,
			Easing:  *osb.OsbEasingValue(easing),
			Samples: helpers.Ptr(int32(4))}),

		"call": helpers.Call(func(o options.HelperOptions) (any, error) {
			v, _, e := client.Command.Call(ctx, options.HelperOptions{
				Name:  "command.shiftCommands",
				Input: map[string]any{"commands": commands, "delta": 50.0},
			})

			return v, e
		}, options.HelperOptions{}),

		"duplicate": helpers.Call(func(o options.CommandDuplicateCommandsOptions) (any, error) {
			// `duplicateCommands` repeats the commands `count` times, each copy `offset` ms later.
			v, _, e := client.Command.DuplicateCommands(ctx, o)
			return v, e
		}, options.CommandDuplicateCommandsOptions{Commands: commands,

			Offset: helpers.Ptr(1000.0),
			Count:  helpers.Ptr(int32(2))}),

		"filter": helpers.Call(func(o options.CommandFilterCommandsOptions) (any, error) {
			// `filterCommands` keeps and `removeCommands` drops the commands of a kind inside a
			// time window.
			v, _, e := client.Command.FilterCommands(ctx, o)
			return v, e
		}, options.CommandFilterCommandsOptions{Commands: commands,

			Kind:  &kind,
			Start: helpers.Ptr(0.0),
			End:   helpers.Ptr(150.0)}),

		"flatten": helpers.Call(func(o options.CommandFlattenCommandsOptions) (any, error) {
			// `flattenCommands` collapses the values to one (here their mean); `mapCommands` scales
			// them; `mergeCommands` joins neighbours that continue each other.
			v, _, e := client.Command.FlattenCommands(ctx, o)
			return v, e
		}, options.CommandFlattenCommandsOptions{Commands: commands,

			Mode: helpers.Ptr(osb.FLATTENMODE_MEAN)}),

		"map": helpers.Call(func(o options.CommandMapCommandsOptions) (any, error) {
			v, _, e := client.Command.MapCommands(ctx, o)
			return v, e
		}, options.CommandMapCommandsOptions{Commands: commands,

			ValueScale:  helpers.Ptr(2.0),
			ValueOffset: helpers.Ptr(0.0)}),

		"merge": helpers.Call(func(o options.CommandMergeCommandsOptions) (any, error) {
			v, _, e := client.Command.MergeCommands(ctx, o)
			return v, e
		}, options.CommandMergeCommandsOptions{Commands: commands, Tolerance: helpers.Ptr(0.0)}),

		"quantize": helpers.Call(func(o options.CommandQuantizeCommandsOptions) (any, error) {
			// `quantizeCommands` rounds times and values to steps; `randomizeCommands` replaces the
			// values with seeded random ones between min and max.
			v, _, e := client.Command.QuantizeCommands(ctx, o)
			return v, e
		}, options.CommandQuantizeCommandsOptions{Commands: commands,

			TimeStep:  helpers.Ptr(50.0),
			ValueStep: helpers.Ptr(0.1)}),

		"randomize": helpers.Call(func(o options.CommandRandomizeCommandsOptions) (any, error) {
			v, _, e := client.Command.RandomizeCommands(ctx, o)
			return v, e
		}, options.CommandRandomizeCommandsOptions{Commands: commands,

			Seed: helpers.Ptr(int64(1)),
			Min:  helpers.Ptr(0.0),
			Max:  helpers.Ptr(1.0)}),

		"remove": helpers.Call(func(o options.CommandRemoveCommandsOptions) (any, error) {
			v, _, e := client.Command.RemoveCommands(ctx, o)
			return v, e
		}, options.CommandRemoveCommandsOptions{Commands: commands,

			Kind:  &kind,
			Start: helpers.Ptr(0.0),
			End:   helpers.Ptr(100.0)}),

		"reverse": helpers.Call(func(o options.CommandReverseCommandsOptions) (any, error) {
			// Time edits: reverse inside a window, scale by a factor, change the easing, shift by a
			// delta or split at a time.
			v, _, e := client.Command.ReverseCommands(ctx, o)
			return v, e
		}, options.CommandReverseCommandsOptions{Commands: commands}),

		"scale": helpers.Call(func(o options.CommandScaleCommandsOptions) (any, error) {
			v, _, e := client.Command.ScaleCommands(ctx, o)
			return v, e
		}, options.CommandScaleCommandsOptions{Commands: commands,

			Factor: 2.0,
			Anchor: helpers.Ptr(0.0)}),

		"select": helpers.Call(func(o options.CommandSelectCommandsOptions) (any, error) {
			// Select the fade commands; most helpers below edit only these.
			v, _, e := client.Command.SelectCommands(ctx, o)
			return v, e
		}, options.CommandSelectCommandsOptions{Commands: commands, Start: helpers.Ptr(150.0)}),

		"setEasing": helpers.Call(func(o options.CommandSetEasingOptions) (any, error) {
			v, _, e := client.Command.SetEasing(ctx, o)
			return v, e
		}, options.CommandSetEasingOptions{Commands: commands,

			Easing: *osb.OsbEasingValue(easing)}),

		"shift": helpers.Call(func(o options.CommandShiftCommandsOptions) (any, error) {
			v, _, e := client.Command.ShiftCommands(ctx, o)
			return v, e
		}, options.CommandShiftCommandsOptions{Commands: commands, Delta: 100.0}),

		"split": helpers.Call(func(o options.CommandSplitCommandsOptions) (any, error) {
			v, _, e := client.Command.SplitCommands(ctx, o)
			return v, e
		}, options.CommandSplitCommandsOptions{Commands: commands, At: 150.0}),
	}

	helpers.Print(results)
}
