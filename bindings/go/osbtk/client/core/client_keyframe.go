package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Keyframe is the clean high-level client.
type Keyframe struct {
	api *osbtk.KeyframeService
}

func NewKeyframe(api *osbtk.KeyframeService) *Keyframe {
	return &Keyframe{api: api}
}

func IsKeyframe(value any) bool {
	_, ok := value.(*Keyframe)
	return ok
}

// AlignKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.alignKeyframes helper result
func (c *Keyframe) AlignKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.AlignKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Call: A motion-graphics helper call: a helper `name` plus its input.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The keyframe helper result
func (c *Keyframe) Call(ctx context.Context, options clean.HelperOptions) (any, *http.Response, error) {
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

// EaseKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.easeKeyframes helper result
func (c *Keyframe) EaseKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.EaseKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Flatten: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.flatten helper result
func (c *Keyframe) Flatten(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.Flatten(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// LoopKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.loopKeyframes helper result
func (c *Keyframe) LoopKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.LoopKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// MergeKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.mergeKeyframes helper result
func (c *Keyframe) MergeKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.MergeKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Mirror: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.mirror helper result
func (c *Keyframe) Mirror(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.Mirror(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// OffsetKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.offsetKeyframes helper result
func (c *Keyframe) OffsetKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.OffsetKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Pulse: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.pulse helper result
func (c *Keyframe) Pulse(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.Pulse(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Randomize: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.randomize helper result
func (c *Keyframe) Randomize(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.Randomize(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// RepeatKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.repeatKeyframes helper result
func (c *Keyframe) RepeatKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.RepeatKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ResampleKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.resampleKeyframes helper result
func (c *Keyframe) ResampleKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.ResampleKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ReverseKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.reverseKeyframes helper result
func (c *Keyframe) ReverseKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.ReverseKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// ScaleKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.scaleKeyframes helper result
func (c *Keyframe) ScaleKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.ScaleKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Scatter: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.scatter helper result
func (c *Keyframe) Scatter(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.Scatter(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// SimplifyKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.simplifyKeyframes helper result
func (c *Keyframe) SimplifyKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.SimplifyKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// SmoothKeyframes: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.smoothKeyframes helper result
func (c *Keyframe) SmoothKeyframes(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.SmoothKeyframes(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// Stagger: A keyframe helper's typed input (channel/command transforms and constructors).
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.stagger helper result
func (c *Keyframe) Stagger(ctx context.Context, options clean.KeyframeOptions) (any, *http.Response, error) {
	body := osbtk.NewKeyframeRequest()
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(options.DeltaChannel)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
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
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Index != nil {
		body.SetIndex(*options.Index)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Other != nil {
		body.SetOther(options.Other)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.Stagger(ctx).KeyframeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}
