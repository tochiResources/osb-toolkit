package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Command is the OsbClient high-level client.
type Command struct {
	api *osbtk.CommandService
}

// NewCommand creates a Command OsbClient.
func NewCommand(api *osbtk.CommandService) *Command {
	return &Command{api: api}
}

// IsCommand reports whether `value` is a `*Command` client.
func IsCommand(value any) bool {
	_, ok := value.(*Command)
	return ok
}

// AlignCommands: Snap command times to a beat grid and quantize scalar values to a step.
//
// ctx: The request context.
// options: A `Command.alignCommands` request.
//
// returns: The Command.alignCommands helper result
func (c *Command) AlignCommands(ctx context.Context, options osbClient.CommandAlignCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandAlignCommandsRequest(options.Commands)
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	value, resp, err := c.api.AlignCommands(ctx).CommandAlignCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ApplyBezier: Re-ease command spans using a cubic-bezier control curve.
//
// ctx: The request context.
// options: A `Command.applyBezier` request.
//
// returns: The Command.applyBezier helper result
func (c *Command) ApplyBezier(ctx context.Context, options osbClient.CommandApplyBezierOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandApplyBezierRequest(options.Commands, options.Kind, options.X1, options.X2, options.Y1, options.Y2)
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	value, resp, err := c.api.ApplyBezier(ctx).CommandApplyBezierRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ApplyEasing: Re-ease command spans using the requested easing function.
//
// ctx: The request context.
// options: A `Command.applyEasing` request.
//
// returns: The Command.applyEasing helper result
func (c *Command) ApplyEasing(ctx context.Context, options osbClient.CommandApplyEasingOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandApplyEasingRequest(options.Commands, options.Easing, options.Kind)
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	value, resp, err := c.api.ApplyEasing(ctx).CommandApplyEasingRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// Call: Dispatch a raw storyboard command helper by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The command helper result
func (c *Command) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
	body := osbtk.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api.Call(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// DuplicateCommands: Clone a command set several times, shifting each copy by an offset in milliseconds.
//
// ctx: The request context.
// options: A `Command.duplicateCommands` request.
//
// returns: The Command.duplicateCommands helper result
func (c *Command) DuplicateCommands(ctx context.Context, options osbClient.CommandDuplicateCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandDuplicateCommandsRequest(options.Commands)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	value, resp, err := c.api.DuplicateCommands(ctx).CommandDuplicateCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// FilterCommands: Keep only commands matching the kind or time range.
//
// ctx: The request context.
// options: A `Command.filterCommands` request.
//
// returns: The Command.filterCommands helper result
func (c *Command) FilterCommands(ctx context.Context, options osbClient.CommandFilterCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandFilterCommandsRequest(options.Commands)
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api.FilterCommands(ctx).CommandFilterCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// FlattenCommands: Collapse commands to a single constant span using the chosen flatten mode.
//
// ctx: The request context.
// options: A `Command.flattenCommands` request.
//
// returns: The Command.flattenCommands helper result
func (c *Command) FlattenCommands(ctx context.Context, options osbClient.CommandFlattenCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandFlattenCommandsRequest(options.Commands)
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	value, resp, err := c.api.FlattenCommands(ctx).CommandFlattenCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// MapCommands: Map scalar command values through a scale and offset transform.
//
// ctx: The request context.
// options: A `Command.mapCommands` request.
//
// returns: The Command.mapCommands helper result
func (c *Command) MapCommands(ctx context.Context, options osbClient.CommandMapCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandMapCommandsRequest(options.Commands)
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	value, resp, err := c.api.MapCommands(ctx).CommandMapCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// MergeCommands: Merge adjacent continuous commands of the same kind within a tolerance.
//
// ctx: The request context.
// options: A `Command.mergeCommands` request.
//
// returns: The Command.mergeCommands helper result
func (c *Command) MergeCommands(ctx context.Context, options osbClient.CommandMergeCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandMergeCommandsRequest(options.Commands)
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	value, resp, err := c.api.MergeCommands(ctx).CommandMergeCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// QuantizeCommands: Round command times and scalar values to the requested steps.
//
// ctx: The request context.
// options: A `Command.quantizeCommands` request.
//
// returns: The Command.quantizeCommands helper result
func (c *Command) QuantizeCommands(ctx context.Context, options osbClient.CommandQuantizeCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandQuantizeCommandsRequest(options.Commands)
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	value, resp, err := c.api.QuantizeCommands(ctx).CommandQuantizeCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// RandomizeCommands: Add seeded jitter to command endpoint values within a range.
//
// ctx: The request context.
// options: A `Command.randomizeCommands` request.
//
// returns: The Command.randomizeCommands helper result
func (c *Command) RandomizeCommands(ctx context.Context, options osbClient.CommandRandomizeCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandRandomizeCommandsRequest(options.Commands)
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	value, resp, err := c.api.RandomizeCommands(ctx).CommandRandomizeCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// RemoveCommands: Remove commands matching the kind or time range.
//
// ctx: The request context.
// options: A `Command.removeCommands` request.
//
// returns: The Command.removeCommands helper result
func (c *Command) RemoveCommands(ctx context.Context, options osbClient.CommandRemoveCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandRemoveCommandsRequest(options.Commands)
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api.RemoveCommands(ctx).CommandRemoveCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ReverseCommands: Reverse command order and values in time about a span.
//
// ctx: The request context.
// options: A `Command.reverseCommands` request.
//
// returns: The Command.reverseCommands helper result
func (c *Command) ReverseCommands(ctx context.Context, options osbClient.CommandReverseCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandReverseCommandsRequest(options.Commands, options.End, options.Start)
	value, resp, err := c.api.ReverseCommands(ctx).CommandReverseCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ScaleCommands: Scale command times about an anchor by a factor.
//
// ctx: The request context.
// options: A `Command.scaleCommands` request.
//
// returns: The Command.scaleCommands helper result
func (c *Command) ScaleCommands(ctx context.Context, options osbClient.CommandScaleCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandScaleCommandsRequest(options.Commands, options.Factor)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	value, resp, err := c.api.ScaleCommands(ctx).CommandScaleCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// SelectCommands: Select commands matching a kind and/or time range without mutating the input.
//
// ctx: The request context.
// options: A `Command.selectCommands` request.
//
// returns: The Command.selectCommands helper result
func (c *Command) SelectCommands(ctx context.Context, options osbClient.CommandSelectCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandSelectCommandsRequest(options.Commands)
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api.SelectCommands(ctx).CommandSelectCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// SetEasing: Set the easing function on every command in the set.
//
// ctx: The request context.
// options: A `Command.setEasing` request.
//
// returns: The Command.setEasing helper result
func (c *Command) SetEasing(ctx context.Context, options osbClient.CommandSetEasingOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandSetEasingRequest(options.Commands, options.Easing)
	value, resp, err := c.api.SetEasing(ctx).CommandSetEasingRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ShiftCommands: Shift every command's start and end time by a delta in milliseconds.
//
// ctx: The request context.
// options: A `Command.shiftCommands` request.
//
// returns: The Command.shiftCommands helper result
func (c *Command) ShiftCommands(ctx context.Context, options osbClient.CommandShiftCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandShiftCommandsRequest(options.Commands, options.Delta)
	value, resp, err := c.api.ShiftCommands(ctx).CommandShiftCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// SplitCommands: Split commands spanning a time into two linear pieces.
//
// ctx: The request context.
// options: A `Command.splitCommands` request.
//
// returns: The Command.splitCommands helper result
func (c *Command) SplitCommands(ctx context.Context, options osbClient.CommandSplitCommandsOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewCommandSplitCommandsRequest(options.At, options.Commands)
	value, resp, err := c.api.SplitCommands(ctx).CommandSplitCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}
