//go:build ignore

// Core concepts: version, easing, origin vectors, bounds and raw math.
//
// Run from examples/go:
//   go run ./libraries/core.go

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

	version, _, err := client.Core.Version(ctx)
	if err != nil {
		panic(err)
	}
	eased, _, err := client.Core.ApplyEasing(ctx, options.ApplyEasingOptions{
		Easing: osbtk.EASING_IN_QUAD,
		T:      0.5,
	})
	if err != nil {
		panic(err)
	}
	customEased, _, err := client.Core.EasingValue(ctx, options.EasingValueOptions{
		CubicBezier: []float64{0.42, 0, 0.58, 1},
		T:           0.5,
	})
	if err != nil {
		panic(err)
	}
	originVector, _, err := client.Core.GetOriginVector(ctx, options.GetOriginVectorOptions{
		Origin: osbtk.OSBORIGIN_CENTRE,
		Width:  100,
		Height: 100,
	})
	if err != nil {
		panic(err)
	}
	inBounds, _, err := client.Core.InScreenBounds(ctx, options.InScreenBoundsOptions{
		Position: osbtk.Vector2{X: 427, Y: 240},
		Size:     osbtk.Vector2{X: 100, Y: 100},
		Rotation: 0,
		Origin:   *originVector,
	})
	if err != nil {
		panic(err)
	}
	mathResult, _, err := client.Core.Math(ctx, options.MathOptions{
		Name: "vec2.add",
		Args: []interface{}{
			map[string]any{"x": 1.0, "y": 2.0},
			map[string]any{"x": 3.0, "y": 4.0},
		},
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
		"math":         mathResult.Value,
	})
}
