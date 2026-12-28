//go:build ignore

// Typed motion-graphics helper namespaces and the generated Helpers client.
//
// Run from examples/go:
//   go run ./libraries/helpers.go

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

	channel := helpers.Channel()

	commands := []osb.StoryboardCommand{{
		Kind:      osb.STORYBOARDCOMMANDKIND_FADE,
		StartTime: 0,
		EndTime:   100,
		Easing:    *osb.OsbEasingValue(osb.OSBEASING_NONE),
		Start:     osb.CommandValueScalarAsCommandValue(osb.NewCommandValueScalar("scalar", 0)),
		End:       osb.CommandValueScalarAsCommandValue(osb.NewCommandValueScalar("scalar", 1)),
	}}

	timeline := osb.TimelineTree{}

	call := func(name string, input map[string]any) any {
		// `call` runs any helper by its operation name; the typed helpers below call one directly.
		value, _, err := client.Helpers.Call(ctx, options.HelperOptions{Name: name, Input: input})
		if err != nil {
			return map[string]any{"error": err.Error()}
		}

		return value
	}

	keyframes := func(name string, input map[string]any) any {
		value, _, err := client.Helpers.Keyframes(ctx, options.HelperOptions{
			Name:  name,
			Input: input,
		})

		if err != nil {
			return map[string]any{"error": err.Error()}
		}

		return value
	}

	commandsResult := func(name string, input map[string]any) any {
		value, _, err := client.Helpers.Commands(ctx, options.HelperOptions{
			Name:  name,
			Input: input,
		})

		if err != nil {
			return map[string]any{"error": err.Error()}
		}

		return value
	}

	stretchInput := map[string]any{
		"easing": osb.OSBEASING_IN_QUAD, "t": 50.0, "from": 0.0, "to": 100.0,
	}

	helperResults := map[string]any{
		"call": call("easing.stretchEasing", stretchInput),
		"keyframeCall": keyframes("keyframe.scaleKeyframes", map[string]any{
			"channel": channel,
			"factor":  2.0,
		}),

		"commandCall": commandsResult("command.shiftCommands", map[string]any{
			"commands": commands,
			"delta":    50.0,
		}),

		"colorCall": call("color.lighten", map[string]any{"color": helpers.RGB, "amount": 0.2}),
		"originCall": call("origin.resolveAnchor", map[string]any{
			"origin": osb.OSBORIGIN_CENTRE,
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

	typedAmplify, err := osb.Helpers.AmplifyEasing(osb.OSBEASING_IN_QUAD, 50, 0)
	if err != nil {
		panic(err)
	}

	typedLighten, err := osb.Helpers.Lighten(helpers.RGB, 0.2)
	if err != nil {
		panic(err)
	}

	typedDuration, err := osb.Helpers.TimelineDuration(timeline)
	if err != nil {
		panic(err)
	}

	helperService := map[string]any{
		"call": call("easing.stretchEasing", map[string]any{
			"easing": osb.OSBEASING_IN_QUAD, "t": 50.0, "from": 0.0, "to": 100.0,
		}),

		"commands": commandsResult("command.shiftCommands", map[string]any{
			"commands": commands,
			"delta":    50.0,
		}),

		"keyframes": keyframes("keyframe.scaleKeyframes", map[string]any{
			"channel": channel,
			"factor":  2.0,
		}),
	}

	helpers.Print(map[string]any{
		"helperResults": helperResults,
		"helperService": helperService,
		"typedFacade": map[string]any{
			"amplify":  typedAmplify,
			"lighten":  typedLighten,
			"duration": typedDuration,
		},
	})
}
