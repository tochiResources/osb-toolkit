package core

import (
	"context"
	"net/http"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
)

// keyframeBase is the abstract generated base client for Keyframe.
type keyframeBase struct {
	api *osbtk.KeyframeService
	session     *osbtk.ClientSession
	ownsSession bool
	closed      bool
}

func newKeyframeBase(api *osbtk.KeyframeService, session *osbtk.ClientSession, owns bool) *keyframeBase {
	return &keyframeBase{api: api, session: session, ownsSession: owns}
}

// Close releases this client's native bridge if it owns one.
func (c *keyframeBase) Close() {
	if c.closed {
		return
	}
	c.closed = true
	if c.ownsSession && c.session != nil {
		c.session.Close()
	}
}

// Closed reports whether this client has been closed.
func (c *keyframeBase) Closed() bool {
	if c.closed {
		return true
	}
	return c.session != nil && c.session.Closed()
}

// AlignKeyframes: Snap keyframe times to a beat grid with optional offset and subdivision.
//
// ctx: The request context.
// options: Snap keyframe times to a beat grid with optional offset and subdivision.
//
// returns: The aligned keyframe channel or command list
func (c *keyframeBase) AlignKeyframes(ctx context.Context, options osbClient.KeyframeAlignKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeAlignKeyframesRequest()
	if options.Beat != nil {
		body.SetBeat(*options.Beat)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Offset != nil {
		body.SetOffset(*options.Offset)
	}
	if options.Subdivision != nil {
		body.SetSubdivision(*options.Subdivision)
	}
	value, resp, err := c.api.AlignKeyframes(ctx).KeyframeAlignKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Call: Dispatch a raw keyframe helper by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
func (c *keyframeBase) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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
// options: Re-ease keyframe spans by inserting intermediate samples for the requested easing.
//
// returns: The re-eased keyframe channel or command list
func (c *keyframeBase) EaseKeyframes(ctx context.Context, options osbClient.KeyframeEaseKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeEaseKeyframesRequest(options.Easing)
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Samples != nil {
		body.SetSamples(*options.Samples)
	}
	value, resp, err := c.api.EaseKeyframes(ctx).KeyframeEaseKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Flatten: Collapse a keyframe channel to a constant value using the chosen mode.
//
// ctx: The request context.
// options: Collapse a keyframe channel to a constant value using the chosen mode.
//
// returns: The flattened keyframe channel or command list
func (c *keyframeBase) Flatten(ctx context.Context, options osbClient.KeyframeFlattenOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeFlattenRequest()
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Mode != nil {
		body.SetMode(*options.Mode)
	}
	if options.Value != nil {
		body.SetValue(*options.Value)
	}
	value, resp, err := c.api.Flatten(ctx).KeyframeFlattenRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// LoopKeyframes: Repeat a keyframe channel several times, optionally ping-ponging copies.
//
// ctx: The request context.
// options: Repeat a keyframe channel several times, optionally ping-ponging copies.
//
// returns: The looped keyframe channel or command list
func (c *keyframeBase) LoopKeyframes(ctx context.Context, options osbClient.KeyframeLoopKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeLoopKeyframesRequest()
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api.LoopKeyframes(ctx).KeyframeLoopKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// MergeKeyframes: Blend a second keyframe channel into the first by the requested amount.
//
// ctx: The request context.
// options: Blend a second keyframe channel into the first by the requested amount.
//
// returns: The merged keyframe channel or command list
func (c *keyframeBase) MergeKeyframes(ctx context.Context, options osbClient.KeyframeMergeKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeMergeKeyframesRequest(options.Other)
	if options.Amount != nil {
		body.SetAmount(*options.Amount)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	value, resp, err := c.api.MergeKeyframes(ctx).KeyframeMergeKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Mirror: Reflect keyframe values about a pivot value.
//
// ctx: The request context.
// options: Reflect keyframe values about a pivot value.
//
// returns: The mirrored keyframe channel or command list
func (c *keyframeBase) Mirror(ctx context.Context, options osbClient.KeyframeMirrorOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeMirrorRequest()
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Pivot != nil {
		body.SetPivot(*options.Pivot)
	}
	value, resp, err := c.api.Mirror(ctx).KeyframeMirrorRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// OffsetKeyframes: Offset keyframe values by a scalar delta or a delta channel.
//
// ctx: The request context.
// options: Offset keyframe values by a scalar delta or a delta channel.
//
// returns: The offset keyframe channel or command list
func (c *keyframeBase) OffsetKeyframes(ctx context.Context, options osbClient.KeyframeOffsetKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeOffsetKeyframesRequest()
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Delta != nil {
		body.SetDelta(*options.Delta)
	}
	if options.DeltaChannel != nil {
		body.SetDeltaChannel(*options.DeltaChannel)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	value, resp, err := c.api.OffsetKeyframes(ctx).KeyframeOffsetKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Pulse: Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
//
// ctx: The request context.
// options: Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
//
// returns: The generated pulse channel
func (c *keyframeBase) Pulse(ctx context.Context, options osbClient.KeyframePulseOptions) (*osbtk.Channel2d, *http.Response, error) {
	body := osbtk.NewKeyframePulseRequest()
	if options.Amplitude != nil {
		body.SetAmplitude(*options.Amplitude)
	}
	if options.Base != nil {
		body.SetBase(*options.Base)
	}
	if options.Duration != nil {
		body.SetDuration(*options.Duration)
	}
	if options.Frequency != nil {
		body.SetFrequency(*options.Frequency)
	}
	if options.Phase != nil {
		body.SetPhase(*options.Phase)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	value, resp, err := c.api.Pulse(ctx).KeyframePulseRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Randomize: Add seeded jitter to keyframe values within the requested range and step.
//
// ctx: The request context.
// options: Add seeded jitter to keyframe values within the requested range and step.
//
// returns: The randomized keyframe channel or command list
func (c *keyframeBase) Randomize(ctx context.Context, options osbClient.KeyframeRandomizeOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeRandomizeRequest()
	if options.Axis != nil {
		body.SetAxis(*options.Axis)
	}
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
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
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	value, resp, err := c.api.Randomize(ctx).KeyframeRandomizeRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// RepeatKeyframes: Repeat a keyframe channel several times across a time span.
//
// ctx: The request context.
// options: Repeat a keyframe channel several times across a time span.
//
// returns: The repeated keyframe channel or command list
func (c *keyframeBase) RepeatKeyframes(ctx context.Context, options osbClient.KeyframeRepeatKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeRepeatKeyframesRequest()
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.PingPong != nil {
		body.SetPingPong(*options.PingPong)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api.RepeatKeyframes(ctx).KeyframeRepeatKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ResampleKeyframes: Resample a keyframe channel to a fixed time step or sample count.
//
// ctx: The request context.
// options: Resample a keyframe channel to a fixed time step or sample count.
//
// returns: The resampled keyframe channel or command list
func (c *keyframeBase) ResampleKeyframes(ctx context.Context, options osbClient.KeyframeResampleKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeResampleKeyframesRequest()
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Step != nil {
		body.SetStep(*options.Step)
	}
	value, resp, err := c.api.ResampleKeyframes(ctx).KeyframeResampleKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ReverseKeyframes: Reverse keyframe timing within a time range while preserving values.
//
// ctx: The request context.
// options: Reverse keyframe timing within a time range while preserving values.
//
// returns: The reversed keyframe channel or command list
func (c *keyframeBase) ReverseKeyframes(ctx context.Context, options osbClient.KeyframeReverseKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeReverseKeyframesRequest()
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.End != nil {
		body.SetEnd(*options.End)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Start != nil {
		body.SetStart(*options.Start)
	}
	value, resp, err := c.api.ReverseKeyframes(ctx).KeyframeReverseKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// ScaleKeyframes: Multiply keyframe values by a scaling factor.
//
// ctx: The request context.
// options: Multiply keyframe values by a scaling factor.
//
// returns: The scaled keyframe channel or command list
func (c *keyframeBase) ScaleKeyframes(ctx context.Context, options osbClient.KeyframeScaleKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeScaleKeyframesRequest(options.Factor)
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	value, resp, err := c.api.ScaleKeyframes(ctx).KeyframeScaleKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Scatter: Generate seeded scattered 3D points around a center with a spread.
//
// ctx: The request context.
// options: Generate seeded scattered 3D points around a center with a spread.
//
// returns: The seeded scattered 3D points
func (c *keyframeBase) Scatter(ctx context.Context, options osbClient.KeyframeScatterOptions) ([]osbtk.Vector3, *http.Response, error) {
	body := osbtk.NewKeyframeScatterRequest()
	if options.Count != nil {
		body.SetCount(*options.Count)
	}
	if options.Max != nil {
		body.SetMax(options.Max)
	}
	if options.Min != nil {
		body.SetMin(options.Min)
	}
	if options.Seed != nil {
		body.SetSeed(*options.Seed)
	}
	if options.Spread != nil {
		body.SetSpread(*options.Spread)
	}
	value, resp, err := c.api.Scatter(ctx).KeyframeScatterRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// SimplifyKeyframes: Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
//
// ctx: The request context.
// options: Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
//
// returns: The simplified keyframe channel or command list
func (c *keyframeBase) SimplifyKeyframes(ctx context.Context, options osbClient.KeyframeSimplifyKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeSimplifyKeyframesRequest()
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Decimals != nil {
		body.SetDecimals(*options.Decimals)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Tolerance != nil {
		body.SetTolerance(*options.Tolerance)
	}
	value, resp, err := c.api.SimplifyKeyframes(ctx).KeyframeSimplifyKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// SmoothKeyframes: Smooth keyframe values with a moving-average window.
//
// ctx: The request context.
// options: Smooth keyframe values with a moving-average window.
//
// returns: The smoothed keyframe channel or command list
func (c *keyframeBase) SmoothKeyframes(ctx context.Context, options osbClient.KeyframeSmoothKeyframesOptions) (*osbtk.KeyframeTransformValue, *http.Response, error) {
	body := osbtk.NewKeyframeSmoothKeyframesRequest()
	if options.Channel != nil {
		body.SetChannel(*options.Channel)
	}
	if options.Commands != nil {
		body.SetCommands(options.Commands)
	}
	if options.Kind != nil {
		body.SetKind(*options.Kind)
	}
	if options.Window != nil {
		body.SetWindow(*options.Window)
	}
	value, resp, err := c.api.SmoothKeyframes(ctx).KeyframeSmoothKeyframesRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	result := value.GetValue()
	return &result, resp, nil
}

// Stagger: Return the stagger offset for an element index and step.
//
// ctx: The request context.
// options: Return the stagger offset for an element index and step.
//
// returns: The stagger offset in milliseconds
func (c *keyframeBase) Stagger(ctx context.Context, options osbClient.KeyframeStaggerOptions) (float64, *http.Response, error) {
	body := osbtk.NewKeyframeStaggerRequest(options.Index, options.Step)
	value, resp, err := c.api.Stagger(ctx).KeyframeStaggerRequest(*body).Execute()
	if err != nil {
		return 0, resp, err
	}
	return value.Value, resp, nil
}
