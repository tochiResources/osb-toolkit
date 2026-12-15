package runtime

import (
	"context"
	"fmt"
	"net/http"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
)

// Helpers is the OsbClient high-level client.
type Helpers struct {
	api *osbtk.HelpersService
}

// NewHelpers creates a Helpers OsbClient.
func NewHelpers(api *osbtk.HelpersService) *Helpers {
	return &Helpers{api: api}
}

// IsHelpers reports whether `value` is a `*Helpers` client.
func IsHelpers(value any) bool {
	_, ok := value.(*Helpers)
	return ok
}

// Call: Dispatch a shared motion-graphics helper by name with a raw input object.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
func (c *Helpers) Call(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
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

// Commands: Dispatch a storyboard command helper such as select, shift or merge by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The transformed command list
func (c *Helpers) Commands(ctx context.Context, options osbClient.HelperOptions) ([]osbtk.StoryboardCommand, *http.Response, error) {
	body := osbtk.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api.Commands(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.GetValue(), resp, nil
}

// Keyframes: Dispatch a keyframe channel helper such as flatten, scale or align by name.
//
// ctx: The request context.
// options: A motion-graphics helper call: a helper `name` plus its input.
//
// returns: The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
func (c *Helpers) Keyframes(ctx context.Context, options osbClient.HelperOptions) (any, *http.Response, error) {
	body := osbtk.NewHelperRequest(options.Name)
	if options.Input != nil {
		body.SetInput(options.Input)
	}
	value, resp, err := c.api.Keyframes(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, resp, err
	}
	return value.Value, resp, nil
}

// helperValue calls one helper and returns its raw value.
func (c *Helpers) helperValue(ctx context.Context, name string, input map[string]any) (any, error) {
	body := osbtk.NewHelperRequest(name)
	body.SetInput(input)
	value, _, err := c.api.Call(ctx).HelperRequest(*body).Execute()
	if err != nil {
		return nil, err
	}
	return value.Value, nil
}

func (c *Helpers) helperScalar(ctx context.Context, name string, input map[string]any) (float64, error) {
	value, err := c.helperValue(ctx, name, input)
	if err != nil {
		return 0, err
	}
	number, ok := value.(float64)
	if !ok {
		return 0, fmt.Errorf("helper %s returned %T, want a number", name, value)
	}
	return number, nil
}

func (c *Helpers) helperMap(ctx context.Context, name string, input map[string]any) (map[string]any, error) {
	value, err := c.helperValue(ctx, name, input)
	if err != nil {
		return nil, err
	}
	object, ok := value.(map[string]any)
	if !ok {
		return nil, fmt.Errorf("helper %s returned %T, want an object", name, value)
	}
	return object, nil
}

func (c *Helpers) helperVector(ctx context.Context, name string, input map[string]any) ([]float64, error) {
	value, err := c.helperValue(ctx, name, input)
	if err != nil {
		return nil, err
	}
	items, ok := value.([]any)
	if !ok {
		return nil, fmt.Errorf("helper %s returned %T, want a vector", name, value)
	}
	vector := make([]float64, len(items))
	for index, item := range items {
		number, ok := item.(float64)
		if !ok {
			return nil, fmt.Errorf("helper %s vector item %d is %T", name, index, item)
		}
		vector[index] = number
	}
	return vector, nil
}

// AmplifyEasing strengthens `easing` at `t` by `amount`.
func (c *Helpers) AmplifyEasing(ctx context.Context, easing string, t float64, amount float64) (float64, error) {
	return c.helperScalar(ctx, "easing.amplifyEasing", map[string]any{"easing": easing, "t": t, "amount": amount})
}

// StretchEasing stretches `easing` over `[from, to]` at `t`.
func (c *Helpers) StretchEasing(ctx context.Context, easing string, t float64, from float64, to float64) (float64, error) {
	return c.helperScalar(ctx, "easing.stretchEasing", map[string]any{"easing": easing, "t": t, "from": from, "to": to})
}

// SampleEasing samples `easing` into `count` evenly spaced values.
func (c *Helpers) SampleEasing(ctx context.Context, easing string, count int) ([]float64, error) {
	return c.helperVector(ctx, "easing.sampleEasing", map[string]any{"easing": easing, "count": count})
}

// BezierEasing samples the cubic-bezier `(x1, y1, x2, y2)` into `count` values.
func (c *Helpers) BezierEasing(ctx context.Context, x1 float64, y1 float64, x2 float64, y2 float64, count int) ([]float64, error) {
	return c.helperVector(ctx, "easing.sampleBezier", map[string]any{"x1": x1, "y1": y1, "x2": x2, "y2": y2, "count": count})
}

// TimelineDuration returns a timeline's natural duration.
func (c *Helpers) TimelineDuration(ctx context.Context, timeline map[string]any) (float64, error) {
	return c.helperScalar(ctx, "timeline.durationOf", map[string]any{"timeline": timeline})
}

// FlushTimeline flattens a timeline (groups included) to absolute-time clips.
func (c *Helpers) FlushTimeline(ctx context.Context, timeline map[string]any) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.flushTimeline", map[string]any{"timeline": timeline})
}

// MergeTimelines appends `other` to `timeline`.
func (c *Helpers) MergeTimelines(ctx context.Context, timeline map[string]any, other map[string]any) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.mergeTimelines", map[string]any{"timeline": timeline, "other": other})
}

// ShiftTimeline shifts every clip by `delta` ms.
func (c *Helpers) ShiftTimeline(ctx context.Context, timeline map[string]any, delta float64) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.shiftTimeline", map[string]any{"timeline": timeline, "delta": delta})
}

// ScaleTimeline scales the timeline in time about `anchor`.
func (c *Helpers) ScaleTimeline(ctx context.Context, timeline map[string]any, factor float64, anchor float64) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.scaleTimeline", map[string]any{"timeline": timeline, "factor": factor, "anchor": anchor})
}

// ReverseTimeline reverses the timeline.
func (c *Helpers) ReverseTimeline(ctx context.Context, timeline map[string]any) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.reverseTimeline", map[string]any{"timeline": timeline})
}

// RepeatTimeline repeats the timeline `count` times (optionally ping-ponging).
func (c *Helpers) RepeatTimeline(ctx context.Context, timeline map[string]any, count int, pingPong bool) (map[string]any, error) {
	return c.helperMap(ctx, "timeline.repeatTimeline", map[string]any{"timeline": timeline, "count": count, "pingPong": pingPong})
}

// ApplyEasingToScene re-eases every node/camera channel in a 3D scene.
func (c *Helpers) ApplyEasingToScene(ctx context.Context, scene map[string]any, easing string, samples int) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.applyEasing", map[string]any{"scene": scene, "easing": easing, "samples": samples})
}

// RetimeScene scales a whole 3D scene in time about `anchor`.
func (c *Helpers) RetimeScene(ctx context.Context, scene map[string]any, factor float64, anchor float64) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.retime", map[string]any{"scene": scene, "factor": factor, "anchor": anchor})
}

// LookAt returns the Euler rotation pointing local +Z at `target`.
func (c *Helpers) LookAt(ctx context.Context, eye []float64, target []float64, up []float64) ([]float64, error) {
	return c.helperVector(ctx, "scene3d.lookAt", map[string]any{"eye": eye, "target": target, "up": up})
}

// LookAtChannel returns a look-at rotation channel (one key per position key).
func (c *Helpers) LookAtChannel(ctx context.Context, positions map[string]any, target []float64, up []float64) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.lookAtChannel", map[string]any{"positions": positions, "target": target, "up": up})
}

// Billboard turns `position` towards `camera`.
func (c *Helpers) Billboard(ctx context.Context, position []float64, camera []float64, up []float64) ([]float64, error) {
	return c.helperVector(ctx, "scene3d.billboard", map[string]any{"position": position, "camera": camera, "up": up})
}

// BillboardChannel returns a billboard rotation channel.
func (c *Helpers) BillboardChannel(ctx context.Context, positions map[string]any, camera map[string]any, up []float64) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.billboardChannel", map[string]any{"positions": positions, "camera": camera, "up": up})
}

// Trail returns `count` copies of `channel`, each lagging by `spacing` ms.
func (c *Helpers) Trail(ctx context.Context, channel map[string]any, count int, spacing float64) ([]any, error) {
	value, err := c.helperValue(ctx, "scene3d.trail", map[string]any{"channel": channel, "count": count, "spacing": spacing})
	if err != nil {
		return nil, err
	}
	trails, ok := value.([]any)
	if !ok {
		return nil, fmt.Errorf("helper scene3d.trail returned %T, want a list", value)
	}
	return trails, nil
}

// Text lays `text` out against a bitmap glyph atlas.
func (c *Helpers) Text(ctx context.Context, text string, atlas map[string]any, options map[string]any) (map[string]any, error) {
	return c.helperMap(ctx, "scene3d.text", map[string]any{"text": text, "atlas": atlas, "options": options})
}
