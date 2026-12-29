//go:build ignore

// Image and ImageGen libraries: shapes, effects, processing, info and atlases.
//
// Run from examples/go:
//   go run ./libraries/image.go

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
	root := helpers.CreateTempRoot("libraries-image")
	defer helpers.RemoveDirAll(root)
	shapeOutput := filepath.Join(root, "shape.png")
	processedPath := filepath.Join(root, "processed.png")

	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	results := helpers.Attempt("Image/ImageGen", func() (map[string]any, error) {
		var shape osb.Shape
		shape.SetKind(osb.SHAPEKIND_RECT)
		shape.SetCenter(osb.Vector2{X: 16, Y: 16})
		shape.SetSize(osb.Vector2{X: 16, Y: 16})
		shape.SetFill(osb.RgbaColor{R: 255, G: 80, B: 40, A: 255})

		// Draw a shape to a PNG to work on.
		rendered, _, err := client.ImageGen.RenderShapes(ctx, options.RenderShapesOptions{
			Width:       32,
			Height:      32,
			Output:      shapeOutput,
			Shapes:      []osb.Shape{shape},
			Background:  &osb.RgbaColor{A: 0},
			Supersample: helpers.Ptr(int32(2)),
		})

		if err != nil {
			return nil, err
		}
		// Each effect has its own operation: source, output, then the effect's values.
		black := osb.ImageColor{A: 255}
		white := osb.ImageColor{R: 255, G: 255, B: 255, A: 255}
		out := func(name string) string { return filepath.Join(root, name+".png") }

		glow, _, err := client.Image.Glow(
			ctx,
			options.NewImageGlowOptions(shapeOutput, out("glow"), 6, osb.ImageColor{
				R: 255,
				G: 200,
				B: 80,
				A: 255,
			}),
		)

		if err != nil {
			return nil, err
		}

		shadow, _, err := client.Image.DropShadow(
			ctx,
			options.NewImageDropShadowOptions(shapeOutput, out("shadow"), 3, 3, 4, black),
		)

		if err != nil {
			return nil, err
		}

		bevel, _, err := client.Image.Bevel(
			ctx,
			options.NewImageBevelOptions(shapeOutput, out("bevel"), 160, white, black),
		)

		if err != nil {
			return nil, err
		}

		// Effect values can also be built once and combined in a single Process call.
		outline, _, err := client.Image.CreateOutline(
			ctx,
			options.NewImageOutlineCreateOptions(1, black),
		)

		if err != nil {
			return nil, err
		}

		var imageOptions osb.ImageOptions
		imageOptions.SetOutline(*outline)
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

		// Pack several images into one atlas texture, with the position of each.
		atlas, _, err := client.ImageGen.PackAtlas(ctx, options.AtlasOptions{
			MaxWidth: 64,
			Output:   filepath.Join(root, "atlas.png"),
			Paths:    []string{shapeOutput, processedPath},
			Padding:  helpers.Ptr(int32(1)),
		})

		if err != nil {
			return nil, err
		}

		return map[string]any{
			"rendered":  rendered.Width,
			"effects":   []int32{glow.Width, shadow.Width, bevel.Width},
			"processed": processed.Format,
			"info":      info.Width,
			"atlas":     atlas,
		}, nil
	})

	helpers.Print(results)
}
