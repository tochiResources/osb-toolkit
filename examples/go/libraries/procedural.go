//go:build ignore

// Procedural library: generating projected sprite cells from a source bitmap.
//
// Run from examples/go:
//   go run ./libraries/procedural.go

package main

import (
	"context"
	"path/filepath"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	root := helpers.CreateTempRoot("libraries-procedural")
	defer helpers.RemoveDirAll(root)
	shapeOutput := filepath.Join(root, "shape.png")

	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	// Generate procedural sprite pieces from a source image: here a 2x2 grid projected through the
	// camera, written to the output folder.
	procedural := helpers.Attempt("Procedural.generate", func() (map[string]any, error) {
		var shape osb.Shape
		shape.SetKind(osb.SHAPEKIND_RECT)
		shape.SetCenter(osb.Vector2{X: 16, Y: 16})
		shape.SetSize(osb.Vector2{X: 16, Y: 16})
		shape.SetFill(osb.RgbaColor{R: 255, G: 80, B: 40, A: 255})

		if _, _, err := client.ImageGen.RenderShapes(ctx, options.RenderShapesOptions{
			Width:  32,
			Height: 32,
			Output: shapeOutput,
			Shapes: []osb.Shape{shape},
		}); err != nil {
			return nil, err
		}

		projection := osb.SpriteProjectionGridAsSpriteProjection(&osb.SpriteProjectionGrid{
			Mode:    "grid",
			SlicesX: helpers.Ptr(int32(2)),
			SlicesY: helpers.Ptr(int32(2)),
		})

		result, _, err := client.Procedural.Generate(ctx, options.SpriteGenerateOptions{
			Anchor:     []float64{0.5, 0.5},
			BitmapSize: osb.Vector2{X: 100, Y: 100},
			Context:    helpers.CameraContext(),
			Projection: projection,
			SourcePath: shapeOutput,
			OutDir:     filepath.Join(root, "procedural"),
		})

		if err != nil {
			return nil, err
		}

		return map[string]any{"cells": len(result.Cells)}, nil
	})

	helpers.Print(map[string]any{"procedural": procedural})
}
