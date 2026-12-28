//go:build ignore

// Subdivision library: tessellating a quad sprite against a projected grid.
//
// Run from examples/go:
//   go run ./libraries/subdivision.go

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

	projection := osb.SpriteProjectionGridAsSpriteProjection(&osb.SpriteProjectionGrid{
		Mode:    "grid",
		SlicesX: helpers.Ptr(int32(2)),
		SlicesY: helpers.Ptr(int32(2)),
	})

	// Split a sprite into a grid of smaller sprites, so each piece can be projected on its own (for
	// 3D or warps).
	subdivided := helpers.Attempt("Subdivision.sprite", func() (int, error) {
		result, _, err := client.Subdivision.Sprite(ctx, options.SubdivisionOptions{
			Anchor:     []float64{0.5, 0.5},
			BitmapSize: osb.Vector2{X: 100, Y: 100},
			Context:    helpers.CameraContext(),
			Projection: projection,
		})

		if err != nil {
			return 0, err
		}

		return len(result.Cells), nil
	})

	helpers.Print(map[string]any{"subdivided": subdivided})
}
