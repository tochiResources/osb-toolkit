package core

import (
	"context"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Keyframe is the OsbClient high-level client.
type Keyframe struct {
	api *osbtk.KeyframeService
}

// NewKeyframe creates a Keyframe OsbClient.
func NewKeyframe(api *osbtk.KeyframeService) *Keyframe {
	return &Keyframe{api: api}
}

// IsKeyframe reports whether `value` is a `*Keyframe` client.
func IsKeyframe(value any) bool {
	_, ok := value.(*Keyframe)
	return ok
}

// AlignKeyframes: Snap keyframe times to a beat grid with optional offset and subdivision.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.alignKeyframes helper result
func (c *Keyframe) AlignKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// Call: Dispatch a raw keyframe helper by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The keyframe helper result
func (c *Keyframe) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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

// EaseKeyframes: Re-ease keyframe spans by inserting intermediate samples for the requested easing.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.easeKeyframes helper result
func (c *Keyframe) EaseKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// Flatten: Collapse a keyframe channel to a constant value using the chosen mode.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.flatten helper result
func (c *Keyframe) Flatten(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// LoopKeyframes: Repeat a keyframe channel several times, optionally ping-ponging copies.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.loopKeyframes helper result
func (c *Keyframe) LoopKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// MergeKeyframes: Blend a second keyframe channel into the first by the requested amount.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.mergeKeyframes helper result
func (c *Keyframe) MergeKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// Mirror: Reflect keyframe values about a pivot value.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.mirror helper result
func (c *Keyframe) Mirror(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// OffsetKeyframes: Offset keyframe values by a scalar delta or a delta channel.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.offsetKeyframes helper result
func (c *Keyframe) OffsetKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// Pulse: Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.pulse helper result
func (c *Keyframe) Pulse(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// Randomize: Add seeded jitter to keyframe values within the requested range and step.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.randomize helper result
func (c *Keyframe) Randomize(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// RepeatKeyframes: Repeat a keyframe channel several times across a time span.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.repeatKeyframes helper result
func (c *Keyframe) RepeatKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// ResampleKeyframes: Resample a keyframe channel to a fixed time step or sample count.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.resampleKeyframes helper result
func (c *Keyframe) ResampleKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// ReverseKeyframes: Reverse keyframe timing within a time range while preserving values.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.reverseKeyframes helper result
func (c *Keyframe) ReverseKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// ScaleKeyframes: Multiply keyframe values by a scaling factor.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.scaleKeyframes helper result
func (c *Keyframe) ScaleKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// Scatter: Generate seeded scattered 3D points around a center with a spread.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.scatter helper result
func (c *Keyframe) Scatter(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// SimplifyKeyframes: Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.simplifyKeyframes helper result
func (c *Keyframe) SimplifyKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// SmoothKeyframes: Smooth keyframe values with a moving-average window.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.smoothKeyframes helper result
func (c *Keyframe) SmoothKeyframes(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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

// Stagger: Return the stagger offset for an element index and step.
//
// ctx: The request context.
// options: A keyframe helper's typed input (channel/command transforms and constructors).
//
// returns: The Keyframe.stagger helper result
func (c *Keyframe) Stagger(ctx context.Context, options osbClient.KeyframeOptions) (any, *http.Response, error) {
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
