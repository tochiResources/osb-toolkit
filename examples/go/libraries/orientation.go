//go:build ignore

// Orientation library: resolving sprite orientation against a 3D camera context.
//
// Run from examples/go:
//   go run ./libraries/orientation.go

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

	axis := osbtk.LEGACYAXISINPUT_UNIT_X
	orientation := osbtk.SpriteOrientationInputOneOfAsSpriteOrientationInput(&osbtk.SpriteOrientationInputOneOf{
		Mode: "legacy",
		Axis: &axis,
	})
	resolved, _, err := client.Orientation.Resolve(ctx, options.OrientationResolveOptions{
		Orientation: orientation,
		Context:     shared.CameraContext(),
	})
	if err != nil {
		panic(err)
	}

	shared.Print(resolved)
}
