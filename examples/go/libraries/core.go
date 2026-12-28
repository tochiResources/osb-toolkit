//go:build ignore

// Core concepts: version, easing, origin vectors, bounds and typed math.
//
// Run from examples/go:
//   go run ./libraries/core.go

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

	version, _, err := client.Engine.Version(ctx)
	if err != nil {
		panic(err)
	}

	// Evaluate a named easing, or a custom cubic bezier one, at a progress from 0 to 1.
	eased, _, err := client.Easing.ApplyEasing(ctx, options.ApplyEasingOptions{
		Easing: osb.OSBEASING_IN_QUAD,
		T:      0.5,
	})

	if err != nil {
		panic(err)
	}

	customEased, _, err := client.Easing.EasingValue(ctx, options.EasingValueOptions{
		Easing: osb.CubicBezierEasingValue(0.42, 0, 0.58, 1),
		T:      0.5,
	})

	if err != nil {
		panic(err)
	}

	// Origins: the offset an origin puts on a sprite of a given size, and whether a sprite is on
	// screen.
	originVector, _, err := client.Origin.GetOriginVector(ctx, options.OriginGetOriginVectorOptions{
		Origin: osb.OSBORIGIN_CENTRE,
		Width:  100,
		Height: 100,
	})

	if err != nil {
		panic(err)
	}

	inBounds, _, err := client.Origin.InScreenBounds(ctx, options.OriginInScreenBoundsOptions{
		Position: osb.Vector2{X: 427, Y: 240},
		Size:     osb.Vector2{X: 100, Y: 100},
		Rotation: 0,
		Origin:   *originVector,
	})

	if err != nil {
		panic(err)
	}

	clamp, _, err := client.Math.Clamp(ctx, options.MathClampOptions{Value: 5, Min: 0, Max: 1})
	if err != nil {
		panic(err)
	}

	vec2Add, _, err := client.Vector2.Add(ctx, options.Vector2AddOptions{
		A: osb.Vector2One,
		B: osb.Vector2{X: 3, Y: 4},
	})

	if err != nil {
		panic(err)
	}

	colorLerp, _, err := client.Color.Lerp(ctx, options.ColorLerpOptions{
		A: osb.Color4Red,
		B: osb.Color4Blue,
		T: 0.5,
	})

	if err != nil {
		panic(err)
	}

	helpers.Print(map[string]any{
		"version":      version,
		"eased":        eased,
		"customEased":  customEased,
		"originVector": originVector,
		"inBounds":     inBounds,
		"clamp":        clamp,
		"vec2Add":      vec2Add,
		"vec2Dot":      osb.Vector2{X: 1, Y: 2}.Dot(osb.Vector2{X: 3, Y: 4}),
		"vec2Length":   osb.Vector2{X: 3, Y: 4}.Length(),
		"colorLerp":    colorLerp,
		"colorMix":     osb.Color4Red.Lerp(osb.Color4Blue, 0.5),
		"pi":           client.Math.PI(),
	})
}
