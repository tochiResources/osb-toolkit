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
// options: A 2D command helper's typed input.
//
// returns: The Command.alignCommands helper result
func (c *Command) AlignCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.AlignCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ApplyBezier: Re-ease command spans using a cubic-bezier control curve.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.applyBezier helper result
func (c *Command) ApplyBezier(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.ApplyBezier(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ApplyEasing: Re-ease command spans using the requested easing function.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.applyEasing helper result
func (c *Command) ApplyEasing(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.ApplyEasing(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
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
// options: A 2D command helper's typed input.
//
// returns: The Command.duplicateCommands helper result
func (c *Command) DuplicateCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.DuplicateCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// FilterCommands: Keep only commands matching the kind or time range.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.filterCommands helper result
func (c *Command) FilterCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.FilterCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// FlattenCommands: Collapse commands to a single constant span using the chosen flatten mode.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.flattenCommands helper result
func (c *Command) FlattenCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.FlattenCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// MapCommands: Map scalar command values through a scale and offset transform.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.mapCommands helper result
func (c *Command) MapCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.MapCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// MergeCommands: Merge adjacent continuous commands of the same kind within a tolerance.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.mergeCommands helper result
func (c *Command) MergeCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.MergeCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// QuantizeCommands: Round command times and scalar values to the requested steps.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.quantizeCommands helper result
func (c *Command) QuantizeCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.QuantizeCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// RandomizeCommands: Add seeded jitter to command endpoint values within a range.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.randomizeCommands helper result
func (c *Command) RandomizeCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.RandomizeCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// RemoveCommands: Remove commands matching the kind or time range.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.removeCommands helper result
func (c *Command) RemoveCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.RemoveCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ReverseCommands: Reverse command order and values in time about a span.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.reverseCommands helper result
func (c *Command) ReverseCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.ReverseCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ScaleCommands: Scale command times about an anchor by a factor.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.scaleCommands helper result
func (c *Command) ScaleCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.ScaleCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// SelectCommands: Select commands matching a kind and/or time range without mutating the input.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.selectCommands helper result
func (c *Command) SelectCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.SelectCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// SetEasing: Set the easing function on every command in the set.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.setEasing helper result
func (c *Command) SetEasing(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.SetEasing(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ShiftCommands: Shift every command's start and end time by a delta in milliseconds.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.shiftCommands helper result
func (c *Command) ShiftCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.ShiftCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// SplitCommands: Split commands spanning a time into two linear pieces.
//
// ctx: The request context.
// options: A 2D command helper's typed input.
//
// returns: The Command.splitCommands helper result
func (c *Command) SplitCommands(ctx context.Context, options osbClient.CommandHelperOptions) (any, *http.Response, error) {
	body := osbtk.NewCommandHelperRequest(options.Commands)
	if options.Anchor != nil {
		body.SetAnchor(*options.Anchor)
	}
	if options.At != nil {
		body.SetAt(*options.At)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.Easing != nil {
		body.SetEasing(*options.Easing)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Factor != nil {
		body.SetFactor(*options.Factor)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(*options.Max)
	}
	if options.Min != nil {
		body.SetMin(*options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.TimeStep != nil {
		body.SetTimeStep(*options.TimeStep)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.ValueOffset != nil {
		body.SetValueOffset(*options.ValueOffset)
	}
	if options.ValueScale != nil {
		body.SetValueScale(*options.ValueScale)
	}
	if options.ValueStep != nil {
		body.SetValueStep(*options.ValueStep)
	}
	if options.X1 != nil {
		body.SetX1(*options.X1)
	}
	if options.X2 != nil {
		body.SetX2(*options.X2)
	}
	if options.Y1 != nil {
		body.SetY1(*options.Y1)
	}
	if options.Y2 != nil {
		body.SetY2(*options.Y2)
	}
	value, resp, err := c.api.SplitCommands(ctx).CommandHelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}
