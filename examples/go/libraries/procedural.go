//go:build ignore

// Procedural library: generating projected sprite cells from a source bitmap.
//
// Run from examples/go:
//   go run ./libraries/procedural.go

package main

import (
	"context"
	"path/filepath"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	root := shared.CreateTempRoot("libraries-procedural")
	defer shared.RemoveDirAll(root)
	shapeOutput := filepath.Join(root, "shape.png")

	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	procedural := shared.Attempt("Procedural.generate", func() (map[string]any, error) {
		var shape osbtk.Shape
		shape.SetKind(osbtk.SHAPEKIND_RECT)
		shape.SetCenter(osbtk.Vector2{X: 16, Y: 16})
		shape.SetSize(osbtk.Vector2{X: 16, Y: 16})
		shape.SetFill(osbtk.RgbaColor{R: 255, G: 80, B: 40, A: 255})
		if _, _, err := client.ImageGen.RenderShapes(ctx, options.RenderShapesOptions{
			Width:  32,
			Height: 32,
			Output: shapeOutput,
			Shapes: []osbtk.Shape{shape},
		}); err != nil {
			return nil, err
		}
		projection := osbtk.SpriteProjectionInputOneOf2AsSpriteProjectionInput(&osbtk.SpriteProjectionInputOneOf2{
			Mode:    "grid",
			SlicesX: shared.Ptr(int32(2)),
			SlicesY: shared.Ptr(int32(2)),
		})
		result, _, err := client.Procedural.Generate(ctx, options.SpriteGenerateOptions{
			Anchor:     []float64{0.5, 0.5},
			BitmapSize: osbtk.Vector2{X: 100, Y: 100},
			Context:    shared.CameraContext(),
			Projection: projection,
			SourcePath: shapeOutput,
			OutDir:     filepath.Join(root, "procedural"),
		})
		if err != nil {
			return nil, err
		}
		return map[string]any{"cells": len(result.Cells)}, nil
	})

	shared.Print(map[string]any{"procedural": procedural})
}
