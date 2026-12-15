//go:build ignore

// Image and ImageGen libraries: shape rendering, processing, info and atlases.
//
// Run from examples/go:
//   go run ./libraries/image.go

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
	root := shared.CreateTempRoot("libraries-image")
	defer shared.RemoveDirAll(root)
	shapeOutput := filepath.Join(root, "shape.png")
	processedPath := filepath.Join(root, "processed.png")

	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	results := shared.Attempt("Image/ImageGen", func() (map[string]any, error) {
		var shape osbtk.Shape
		shape.SetKind(osbtk.SHAPEKIND_RECT)
		shape.SetCenter(osbtk.Vector2{X: 16, Y: 16})
		shape.SetSize(osbtk.Vector2{X: 16, Y: 16})
		shape.SetFill(osbtk.RgbaColor{R: 255, G: 80, B: 40, A: 255})
		rendered, _, err := client.ImageGen.RenderShapes(ctx, options.RenderShapesOptions{
			Width:       32,
			Height:      32,
			Output:      shapeOutput,
			Shapes:      []osbtk.Shape{shape},
			Background:  &osbtk.RgbaColor{A: 0},
			Supersample: shared.Ptr(int32(2)),
		})
		if err != nil {
			return nil, err
		}
		var imageOptions osbtk.ImageOptions
		imageOptions.SetGrayscale(true)
		processed, _, err := client.Image.Process(ctx, options.ImageProcessOptions{
			Path:    shapeOutput,
			Output:  processedPath,
			Options: imageOptions,
		})
		if err != nil {
			return nil, err
		}
		info, _, err := client.Image.Info(ctx, options.PathOptions{Path: processedPath})
		if err != nil {
			return nil, err
		}
		atlas, _, err := client.ImageGen.PackAtlas(ctx, options.AtlasOptions{
			MaxWidth: 64,
			Output:   filepath.Join(root, "atlas.png"),
			Paths:    []string{shapeOutput, processedPath},
			Padding:  shared.Ptr(int32(1)),
		})
		if err != nil {
			return nil, err
		}
		return map[string]any{
			"rendered":  rendered.Width,
			"processed": processed.Format,
			"info":      info.Width,
			"atlas":     atlas,
		}, nil
	})

	shared.Print(results)
}
