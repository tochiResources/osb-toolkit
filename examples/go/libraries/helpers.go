//go:build ignore

// Typed motion-graphics helper namespaces and the generated Helpers client.
//
// Run from examples/go:
//   go run ./libraries/helpers.go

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

	channel := map[string]any{
		"keys": []any{
			map[string]any{"time": 0.0, "value": []float64{0, 0}},
			map[string]any{"time": 1000.0, "value": []float64{100, 50}},
		},
	}
	commands := []osbtk.StoryboardCommand{{
		Kind:      osbtk.STORYBOARDCOMMANDKIND_FADE,
		StartTime: 0,
		EndTime:   100,
		Easing:    osbtk.EASING_NONE,
		Start:     shared.ScalarCommandValue(0),
		End:       shared.ScalarCommandValue(1),
	}}
	timeline := map[string]any{"clips": []any{}}

	call := func(name string, input map[string]any) any {
		value, _, err := client.Helpers.Call(ctx, options.HelperOptions{Name: name, Input: input})
		if err != nil {
			return map[string]any{"error": err.Error()}
		}
		return value
	}
	keyframes := func(name string, input map[string]any) any {
		value, _, err := client.Helpers.Keyframes(ctx, options.HelperOptions{Name: name, Input: input})
		if err != nil {
			return map[string]any{"error": err.Error()}
		}
		return value
	}
	commandsResult := func(name string, input map[string]any) any {
		value, _, err := client.Helpers.Commands(ctx, options.HelperOptions{Name: name, Input: input})
		if err != nil {
			return map[string]any{"error": err.Error()}
		}
		return value
	}

	stretchInput := map[string]any{
		"easing": osbtk.EASING_IN_QUAD, "t": 50.0, "from": 0.0, "to": 100.0,
	}
	helperResults := map[string]any{
		"call":         call("easing.stretchEasing", stretchInput),
		"keyframeCall": keyframes("keyframe.scaleKeyframes", map[string]any{"channel": channel, "factor": 2.0}),
		"commandCall":  commandsResult("command.shiftCommands", map[string]any{"commands": commands, "delta": 50.0}),
		"colorCall":    call("color.lighten", map[string]any{"color": shared.RGB, "amount": 0.2}),
		"originCall": call("origin.resolveAnchor", map[string]any{
			"origin": osbtk.OSBORIGIN_CENTRE,
			"anchor": map[string]any{"x": 10.0, "y": -5.0},
			"width":  100.0,
			"height": 100.0,
		}),
		"easingCall":   call("easing.stretchEasing", stretchInput),
		"timelineCall": call("timeline.durationOf", map[string]any{"timeline": timeline}),
		"scene2dCall": call("scene2d.resolve", map[string]any{
			"scene": map[string]any{"root": map[string]any{"name": "root", "children": []any{}}},
		}),
		"scene3dCall": call("scene3d.orbit", map[string]any{"radius": 10.0, "count": 5}),
	}

	typedAmplify, err := osbtk.Helpers.AmplifyEasing(osbtk.EASING_IN_QUAD, 50, 0)
	if err != nil {
		panic(err)
	}
	typedLighten, err := osbtk.Helpers.Lighten(shared.RGB, 0.2)
	if err != nil {
		panic(err)
	}
	typedDuration, err := osbtk.Helpers.TimelineDuration(timeline)
	if err != nil {
		panic(err)
	}

	helperClient := map[string]any{
		"call": call("easing.stretchEasing", map[string]any{
			"easing": osbtk.EASING_IN_QUAD, "t": 50.0, "from": 0.0, "to": 100.0,
		}),
		"commands":  commandsResult("command.shiftCommands", map[string]any{"commands": commands, "delta": 50.0}),
		"keyframes": keyframes("keyframe.scaleKeyframes", map[string]any{"channel": channel, "factor": 2.0}),
	}

	shared.Print(map[string]any{
		"helperResults": helperResults,
		"helperService": helperClient,
		"typedFacade": map[string]any{
			"amplify":  typedAmplify,
			"lighten":  typedLighten,
			"duration": typedDuration,
		},
	})
}
