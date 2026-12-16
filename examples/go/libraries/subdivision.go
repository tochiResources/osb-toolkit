//go:build ignore

// Subdivision library: tessellating a quad sprite against a projected grid.
//
// Run from examples/go:
//   go run ./libraries/subdivision.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/bindings/go/osb"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osb/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	projection := osb.SpriteProjectionOneOf2AsSpriteProjection(&osb.SpriteProjectionOneOf2{
		Mode:    "grid",
		SlicesX: shared.Ptr(int32(2)),
		SlicesY: shared.Ptr(int32(2)),
	})
	subdivided := shared.Attempt("Subdivision.sprite", func() (int, error) {
		result, _, err := client.Subdivision.Sprite(ctx, options.SubdivisionOptions{Anchor: []float64{0.5, 0.5}, BitmapSize: osb.Vector2{X: 100, Y: 100}, Context: shared.CameraContext(), Projection: projection})
		if err != nil {
			return 0, err
		}
		return len(result.Cells), nil
	})

	shared.Print(map[string]any{"subdivided": subdivided})
}
