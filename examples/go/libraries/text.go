//go:build ignore

// Text library: laying out glyphs into a layout and a 3D plane.
//
// Run from examples/go:
//   go run ./libraries/text.go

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

	atlas := osbtk.GlyphAtlasInput{
		LineHeight: shared.Ptr(16.0),
		Glyphs: map[string]osbtk.GlyphInput{
			"A": {
				Sprite:  "sb/a.png",
				Advance: shared.Ptr(12.0),
				Width:   shared.Ptr(10.0),
				Height:  shared.Ptr(12.0),
			},
			"B": {
				Sprite:  "sb/b.png",
				Advance: shared.Ptr(11.0),
				Width:   shared.Ptr(10.0),
				Height:  shared.Ptr(12.0),
			},
		},
	}
	layout, _, err := client.Text.Layout(ctx, options.TextLayoutOptions{Atlas: atlas, Text: "AB"})
	if err != nil {
		panic(err)
	}
	plane, _, err := client.Text.Plane(ctx, options.TextLayoutOptions{Atlas: atlas, Text: "AB"})
	if err != nil {
		panic(err)
	}
	var planeKind any
	if plane.HasKind() {
		planeKind = plane.GetKind()
	}

	shared.Print(map[string]any{
		"layout": len(layout.Glyphs),
		"plane":  planeKind,
	})
}
