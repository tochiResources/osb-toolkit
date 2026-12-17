//go:build ignore

// Core concepts: version, easing, origin vectors, bounds and typed math.
//
// Run from examples/go:
//   go run ./libraries/core.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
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
	eased, _, err := client.Easing.ApplyEasing(ctx, options.ApplyEasingOptions{Easing: osb.EASING_IN_QUAD, T: 0.5})
	if err != nil {
		panic(err)
	}
	customEased, _, err := client.Easing.EasingValue(ctx, options.EasingValueOptions{CubicBezier: osb.NewCubicBezierEasing(0.42, 0, 0.58, 1), T: 0.5})
	if err != nil {
		panic(err)
	}
	originVector, _, err := client.Origin.GetOriginVector(ctx, options.OriginGetOriginVectorOptions{Origin: osb.OSBORIGIN_CENTRE, Width: 100, Height: 100})
	if err != nil {
		panic(err)
	}
	inBounds, _, err := client.Origin.InScreenBounds(ctx, options.OriginInScreenBoundsOptions{Position: osb.Vector2{X: 427, Y: 240}, Size: osb.Vector2{X: 100, Y: 100}, Rotation: 0, Origin: *originVector})
	if err != nil {
		panic(err)
	}
	clamp, _, err := client.Math.Clamp(ctx, options.MathClampOptions{Value: 5, Min: 0, Max: 1})
	if err != nil {
		panic(err)
	}
	vec2Add, _, err := client.Math.Vec2Add(ctx, options.MathVec2AddOptions{
		A: osb.Vector2{X: 1, Y: 2},
		B: osb.Vector2{X: 3, Y: 4},
	})
	if err != nil {
		panic(err)
	}
	colorLerp, _, err := client.Math.ColorLerp(ctx, options.MathColorLerpOptions{
		A: osb.Color4{R: 1, G: 0, B: 0, A: 1},
		B: osb.Color4{R: 0, G: 0, B: 1, A: 1},
		T: 0.5,
	})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"version":      version,
		"eased":        eased,
		"customEased":  customEased,
		"originVector": originVector,
		"inBounds":     inBounds,
		"clamp":        clamp,
		"vec2Add":      vec2Add,
		"colorLerp":    colorLerp,
		"pi":           client.Math.PI(),
	})
}
