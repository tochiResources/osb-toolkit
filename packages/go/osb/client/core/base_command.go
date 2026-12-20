package core

import (
	"context"
	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"net/http"
)

// commandBase is the stateless generated base client for Command.
type commandBase struct{}

// api returns the generated Command service bound to the shared stateless native bridge.
func (c commandBase) api() *osb.CommandService {
	return osb.StatelessAPI().CommandAPI
}

// AlignCommands: Snap command times to a beat grid and quantize scalar values to a step.
//
// ctx: The request context.
// options: Snap command times to a beat grid and quantize scalar values to a step.
//
// returns: The command list aligned to the beat grid and value step
func (c commandBase) AlignCommands(ctx context.Context, options osbClient.CommandAlignCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandAlignCommandsRequest(options.Commands)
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
	value, resp, err := c.api().AlignCommands(ctx).CommandAlignCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ApplyBezier: Re-ease command spans using a cubic-bezier control curve.
//
// ctx: The request context.
// options: Re-ease command spans using a cubic-bezier control curve.
//
// returns: The command list re-eased with the cubic-bezier curve
func (c commandBase) ApplyBezier(ctx context.Context, options osbClient.CommandApplyBezierOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandApplyBezierRequest(options.Commands, options.Kind, options.X1, options.X2, options.Y1, options.Y2)
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	value, resp, err := c.api().ApplyBezier(ctx).CommandApplyBezierRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ApplyEasing: Re-ease command spans using the requested easing function.
//
// ctx: The request context.
// options: Re-ease command spans using the requested easing function.
//
// returns: The command list re-eased across the requested spans
func (c commandBase) ApplyEasing(ctx context.Context, options osbClient.CommandApplyEasingOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandApplyEasingRequest(options.Commands, options.Easing, options.Kind)
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	value, resp, err := c.api().ApplyEasing(ctx).CommandApplyEasingRequest(*body).Execute()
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
// returns: The transformed command list
func (c commandBase) Call(ctx context.Context, options osbClient.HelperOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api().Call(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// CreateAnchor: Build an `anchor` command from start and end anchor offsets.
//
// ctx: The request context.
// options: A request to build a vector command (move, scaleVec, anchor).
//
// returns: The new `anchor` command
func (c commandBase) CreateAnchor(ctx context.Context, options osbClient.CommandVectorCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandVectorCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateAnchor(ctx).CommandVectorCreateRequest(*body).Execute()
}

// CreateColor: Build a `color` command from start and end RGB colors.
//
// ctx: The request context.
// options: A request to build a color command (color, colorHsb).
//
// returns: The new `color` command
func (c commandBase) CreateColor(ctx context.Context, options osbClient.CommandColorCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandColorCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateColor(ctx).CommandColorCreateRequest(*body).Execute()
}

// CreateColorHsb: Build a `colorHsb` command from start and end HSB colors.
//
// ctx: The request context.
// options: A request to build a color command (color, colorHsb).
//
// returns: The new `colorHsb` command
func (c commandBase) CreateColorHsb(ctx context.Context, options osbClient.CommandColorCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandColorCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateColorHsb(ctx).CommandColorCreateRequest(*body).Execute()
}

// CreateCommand: Build a storyboard command of any kind from typed start and end values.
//
// ctx: The request context.
// options: A request to build a command of any kind from typed endpoint values.
//
// returns: The new command
func (c commandBase) CreateCommand(ctx context.Context, options osbClient.CommandCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandCreateRequest(options.Kind, options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateCommand(ctx).CommandCreateRequest(*body).Execute()
}

// CreateFade: Build a `fade` command from start and end opacities.
//
// ctx: The request context.
// options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).
//
// returns: The new `fade` command
func (c commandBase) CreateFade(ctx context.Context, options osbClient.CommandScalarCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandScalarCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateFade(ctx).CommandScalarCreateRequest(*body).Execute()
}

// CreateMove: Build a `move` command from start and end positions.
//
// ctx: The request context.
// options: A request to build a vector command (move, scaleVec, anchor).
//
// returns: The new `move` command
func (c commandBase) CreateMove(ctx context.Context, options osbClient.CommandVectorCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandVectorCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateMove(ctx).CommandVectorCreateRequest(*body).Execute()
}

// CreateMoveX: Build a `moveX` command from start and end X positions.
//
// ctx: The request context.
// options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).
//
// returns: The new `moveX` command
func (c commandBase) CreateMoveX(ctx context.Context, options osbClient.CommandScalarCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandScalarCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateMoveX(ctx).CommandScalarCreateRequest(*body).Execute()
}

// CreateMoveY: Build a `moveY` command from start and end Y positions.
//
// ctx: The request context.
// options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).
//
// returns: The new `moveY` command
func (c commandBase) CreateMoveY(ctx context.Context, options osbClient.CommandScalarCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandScalarCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateMoveY(ctx).CommandScalarCreateRequest(*body).Execute()
}

// CreateParameter: Build a `parameter` command (additive, flipH or flipV) over a time range.
//
// ctx: The request context.
// options: A request to build a parameter command (additive, flipH, flipV).
//
// returns: The new parameter command
func (c commandBase) CreateParameter(ctx context.Context, options osbClient.CommandParameterCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandParameterCreateRequest(options.Parameter, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateParameter(ctx).CommandParameterCreateRequest(*body).Execute()
}

// CreateRotate: Build a `rotate` command from start and end rotations in radians.
//
// ctx: The request context.
// options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).
//
// returns: The new `rotate` command
func (c commandBase) CreateRotate(ctx context.Context, options osbClient.CommandScalarCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandScalarCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateRotate(ctx).CommandScalarCreateRequest(*body).Execute()
}

// CreateScale: Build a uniform `scale` command from start and end scales.
//
// ctx: The request context.
// options: A request to build a scalar command (moveX, moveY, scale, rotate, fade).
//
// returns: The new `scale` command
func (c commandBase) CreateScale(ctx context.Context, options osbClient.CommandScalarCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandScalarCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateScale(ctx).CommandScalarCreateRequest(*body).Execute()
}

// CreateScaleVec: Build a `scaleVec` command from start and end per-axis scales.
//
// ctx: The request context.
// options: A request to build a vector command (move, scaleVec, anchor).
//
// returns: The new `scaleVec` command
func (c commandBase) CreateScaleVec(ctx context.Context, options osbClient.CommandVectorCreateOptions) (*osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandVectorCreateRequest(options.Start, options.StartTime)
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.EndTime != nil {
		body.SetEndTime(*options.EndTime)
	}
	return c.api().CreateScaleVec(ctx).CommandVectorCreateRequest(*body).Execute()
}

// DuplicateCommands: Clone a command set several times, shifting each copy by an offset in milliseconds.
//
// ctx: The request context.
// options: Clone a command set several times, shifting each copy by an offset in milliseconds.
//
// returns: The command list with duplicated copies appended
func (c commandBase) DuplicateCommands(ctx context.Context, options osbClient.CommandDuplicateCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandDuplicateCommandsRequest(options.Commands)
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	value, resp, err := c.api().DuplicateCommands(ctx).CommandDuplicateCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// FilterCommands: Keep only commands matching the kind or time range.
//
// ctx: The request context.
// options: Keep only commands matching the kind or time range.
//
// returns: The command list after filtering matches
func (c commandBase) FilterCommands(ctx context.Context, options osbClient.CommandFilterCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandFilterCommandsRequest(options.Commands)
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api().FilterCommands(ctx).CommandFilterCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// FlattenCommands: Collapse commands to a single constant span using the chosen flatten mode.
//
// ctx: The request context.
// options: Collapse commands to a single constant span using the chosen flatten mode.
//
// returns: The commands flattened to a constant value or mode
func (c commandBase) FlattenCommands(ctx context.Context, options osbClient.CommandFlattenCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandFlattenCommandsRequest(options.Commands)
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	value, resp, err := c.api().FlattenCommands(ctx).CommandFlattenCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// MapCommands: Map scalar command values through a scale and offset transform.
//
// ctx: The request context.
// options: Map scalar command values through a scale and offset transform.
//
// returns: The command list with scalar values mapped
func (c commandBase) MapCommands(ctx context.Context, options osbClient.CommandMapCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandMapCommandsRequest(options.Commands)
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	value, resp, err := c.api().MapCommands(ctx).CommandMapCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// MergeCommands: Merge adjacent continuous commands of the same kind within a tolerance.
//
// ctx: The request context.
// options: Merge adjacent continuous commands of the same kind within a tolerance.
//
// returns: The command list with adjacent compatible commands merged
func (c commandBase) MergeCommands(ctx context.Context, options osbClient.CommandMergeCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandMergeCommandsRequest(options.Commands)
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	value, resp, err := c.api().MergeCommands(ctx).CommandMergeCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// QuantizeCommands: Round command times and scalar values to the requested steps.
//
// ctx: The request context.
// options: Round command times and scalar values to the requested steps.
//
// returns: The command list quantized in time and value
func (c commandBase) QuantizeCommands(ctx context.Context, options osbClient.CommandQuantizeCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandQuantizeCommandsRequest(options.Commands)
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	value, resp, err := c.api().QuantizeCommands(ctx).CommandQuantizeCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// RandomizeCommands: Add seeded jitter to command endpoint values within a range.
//
// ctx: The request context.
// options: Add seeded jitter to command endpoint values within a range.
//
// returns: The command list with seeded value jitter applied
func (c commandBase) RandomizeCommands(ctx context.Context, options osbClient.CommandRandomizeCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandRandomizeCommandsRequest(options.Commands)
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	value, resp, err := c.api().RandomizeCommands(ctx).CommandRandomizeCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// RemoveCommands: Remove commands matching the kind or time range.
//
// ctx: The request context.
// options: Remove commands matching the kind or time range.
//
// returns: The command list with matching commands removed
func (c commandBase) RemoveCommands(ctx context.Context, options osbClient.CommandRemoveCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandRemoveCommandsRequest(options.Commands)
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api().RemoveCommands(ctx).CommandRemoveCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ReverseCommands: Reverse command order and values in time about a span.
//
// ctx: The request context.
// options: Reverse command order and values in time about a span.
//
// returns: The reversed command list
func (c commandBase) ReverseCommands(ctx context.Context, options osbClient.CommandReverseCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandReverseCommandsRequest(options.Commands, options.End, options.Start)
	value, resp, err := c.api().ReverseCommands(ctx).CommandReverseCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ScaleCommands: Scale command times about an anchor by a factor.
//
// ctx: The request context.
// options: Scale command times about an anchor by a factor.
//
// returns: The commands with times scaled around the anchor
func (c commandBase) ScaleCommands(ctx context.Context, options osbClient.CommandScaleCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandScaleCommandsRequest(options.Commands, options.Factor)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	value, resp, err := c.api().ScaleCommands(ctx).CommandScaleCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// SelectCommands: Select commands matching a kind and/or time range without mutating the input.
//
// ctx: The request context.
// options: Select commands matching a kind and/or time range without mutating the input.
//
// returns: The commands matching the kind and time filter
func (c commandBase) SelectCommands(ctx context.Context, options osbClient.CommandSelectCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandSelectCommandsRequest(options.Commands)
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api().SelectCommands(ctx).CommandSelectCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// SetEasing: Set the easing function on every command in the set.
//
// ctx: The request context.
// options: Set the easing function on every command in the set.
//
// returns: The command list with the easing updated
func (c commandBase) SetEasing(ctx context.Context, options osbClient.CommandSetEasingOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandSetEasingRequest(options.Commands, options.Easing)
	value, resp, err := c.api().SetEasing(ctx).CommandSetEasingRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// ShiftCommands: Shift every command's start and end time by a delta in milliseconds.
//
// ctx: The request context.
// options: Shift every command's start and end time by a delta in milliseconds.
//
// returns: The commands with start and end times shifted
func (c commandBase) ShiftCommands(ctx context.Context, options osbClient.CommandShiftCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandShiftCommandsRequest(options.Commands, options.Delta)
	value, resp, err := c.api().ShiftCommands(ctx).CommandShiftCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// SplitCommands: Split commands spanning a time into two linear pieces.
//
// ctx: The request context.
// options: Split commands spanning a time into two linear pieces.
//
// returns: The command list split at the requested time
func (c commandBase) SplitCommands(ctx context.Context, options osbClient.CommandSplitCommandsOptions) ([]osb.StoryboardCommand, *http.Response, error) {
	body := osb.NewCommandSplitCommandsRequest(options.At, options.Commands)
	value, resp, err := c.api().SplitCommands(ctx).CommandSplitCommandsRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}
