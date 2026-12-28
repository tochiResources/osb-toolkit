//go:build ignore

// Origin helper client: vectors, bounds, anchor resolution and 3D anchors.
//
// Run from examples/go:
//   go run ./libraries/origin.go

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

	centre := osb.OSBORIGIN_CENTRE
	width := 100.0
	height := 100.0

	callResult := helpers.Attempt("Origin.call", func() (any, error) {
		// Resolve an origin to an anchor point (0 to 1 on each axis), in 2D and 3D.
		value, _, err := client.Origin.Call(ctx, options.HelperOptions{Name: "origin.resolveAnchor", Input: map[string]any{
			"origin":       osb.OSBORIGIN_CENTRE,
			"anchorOffset": map[string]any{"x": 10.0, "y": -5.0},
			"width":        100.0,
			"height":       100.0,
		}})

		return value, err
	})

	// The offset from a sprite's top-left corner to its origin point, for a sprite of the given
	// size.
	getOriginVector, _, err := client.Origin.GetOriginVector(
		ctx,
		options.OriginGetOriginVectorOptions{Origin: centre, Width: width, Height: height},
	)

	if err != nil {
		panic(err)
	}

	// Whether a sprite at a position, size and rotation shows on the widescreen playfield.
	inScreenBounds, _, err := client.Origin.InScreenBounds(ctx, options.OriginInScreenBoundsOptions{
		Origin:   osb.Vector2{X: 50, Y: 50},
		Position: osb.Vector2{X: 427, Y: 240},
		Size:     osb.Vector2{X: 100, Y: 100},
		Rotation: 0.0,
	})

	if err != nil {
		panic(err)
	}

	resolveAnchor, _, err := client.Origin.ResolveAnchor(ctx, options.OriginResolveAnchorOptions{
		Origin: centre,
		Anchor: osb.Vector2{X: 10, Y: -5},
		Width:  width,
		Height: height,
	})

	if err != nil {
		panic(err)
	}

	resolveAnchor3d, _, err := client.Origin.ResolveAnchor3d(
		ctx,
		options.OriginResolveAnchor3dOptions{
			Origin: centre,
			Anchor: osb.Vector3{X: 10, Y: -5, Z: 42},
			Width:  width,
			Height: height,
		},
	)

	if err != nil {
		panic(err)
	}

	helpers.Print(map[string]any{
		"call":            callResult,
		"getOriginVector": getOriginVector,
		"inScreenBounds":  inScreenBounds,
		"resolveAnchor":   resolveAnchor,
		"resolveAnchor3d": resolveAnchor3d,
	})
}
