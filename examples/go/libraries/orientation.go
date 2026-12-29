//go:build ignore

// Orientation library: resolving sprite orientation against a 3D camera context.
//
// Run from examples/go:
//   go run ./libraries/orientation.go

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

	axis := osb.LEGACYAXIS_UNIT_X

	orientation := osb.SpriteOrientationLegacyAsSpriteOrientation(&osb.SpriteOrientationLegacy{
		Mode: "legacy",
		Axis: &axis,
	})

	// Resolve the camera's orientation (where it looks and which way is up) from its context.
	resolved, _, err := client.Orientation.Resolve(ctx, options.OrientationResolveOptions{
		Orientation: orientation,
		Context:     helpers.CameraContext(),
	})

	if err != nil {
		panic(err)
	}

	helpers.Print(resolved)
}
