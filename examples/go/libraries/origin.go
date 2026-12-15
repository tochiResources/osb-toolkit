//go:build ignore

// Origin helper client: vectors, bounds, anchor resolution and 3D anchors.
//
// Run from examples/go:
//   go run ./libraries/origin.go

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

	centre := osbtk.OSBORIGIN_CENTRE
	width := 100.0
	height := 100.0
	callResult := shared.Attempt("Origin.call", func() (any, error) {
		value, _, err := client.Origin.Call(ctx, options.HelperOptions{
			Name: "origin.resolveAnchor",
			Input: map[string]any{
				"origin":       osbtk.OSBORIGIN_CENTRE,
				"anchorOffset": map[string]any{"x": 10.0, "y": -5.0},
				"width":        100.0,
				"height":       100.0,
			},
		})
		return value, err
	})
	getOriginVector, _, err := client.Origin.GetOriginVector(ctx, options.OriginHelperOptions{
		Origin: &centre,
		Width:  &width,
		Height: &height,
	})
	if err != nil {
		panic(err)
	}
	inScreenBounds, _, err := client.Origin.InScreenBounds(ctx, options.OriginHelperOptions{
		Position:     &osbtk.Vector2{X: 427, Y: 240},
		Size:         &osbtk.Vector2{X: 100, Y: 100},
		Rotation:     shared.Ptr(0.0),
		OriginOffset: &osbtk.Vector2{X: 50, Y: 50},
	})
	if err != nil {
		panic(err)
	}
	resolveAnchor, _, err := client.Origin.ResolveAnchor(ctx, options.OriginHelperOptions{
		Origin: &centre,
		Anchor: &osbtk.Vector3{X: 10, Y: -5, Z: 0},
		Width:  &width,
		Height: &height,
	})
	if err != nil {
		panic(err)
	}
	resolveAnchor3d, _, err := client.Origin.ResolveAnchor3d(ctx, options.OriginHelperOptions{
		Origin: &centre,
		Anchor: &osbtk.Vector3{X: 10, Y: -5, Z: 42},
		Width:  &width,
		Height: &height,
	})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"call":            callResult,
		"getOriginVector": getOriginVector,
		"inScreenBounds":  inScreenBounds,
		"resolveAnchor":   resolveAnchor,
		"resolveAnchor3d": resolveAnchor3d,
	})
}
