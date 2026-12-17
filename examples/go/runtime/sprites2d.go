//go:build ignore

// 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.
//
// Run from examples/go:
//   go run ./runtime/sprites2d.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()

	scene, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		panic(err)
	}
	defer scene.Close()

	scene2d := osbClientRuntime.NewScene2d()
	defer scene2d.Close()

	centre := osb.OSBORIGIN_CENTRE
	sprite2d, _, err := scene2d.CreateSprite(ctx, options.Sprite2dCreateOptions{
		TexturePath: "sb/dot.png",
		Origin:      &centre,
	})
	if err != nil {
		panic(err)
	}
	topLeft := osb.OSBORIGIN_TOP_LEFT
	triangle2d, _, err := scene2d.CreateTriangle(ctx, options.Triangle2dCreateOptions{
		TexturePath: "sb/tri.png",
		Origin:      &topLeft,
		BitmapSize:  []float64{100, 100},
	})
	if err != nil {
		panic(err)
	}
	left := osb.OSBORIGIN_CENTRE_LEFT
	line2d, _, err := scene2d.CreateLine(ctx, options.Line2dCreateOptions{
		TexturePath: "sb/line.png",
		Origin:      &left,
		BitmapSize:  []float64{100, 100},
	})
	if err != nil {
		panic(err)
	}
	meshPath := "sb/mesh.png"
	mesh2d, _, err := scene2d.CreateMesh(ctx, options.Mesh2dCreateOptions{
		TexturePath: &meshPath,
		Origin:      &topLeft,
		BitmapSize:  []float64{100, 100},
	})
	if err != nil {
		panic(err)
	}

	layer := osb.OSBLAYER_FOREGROUND
	rootName := "root"
	node2d, _, err := scene2d.CreateNode(ctx, options.Node2dCreateOptions{
		Layer: &layer,
		Name:  &rootName,
	})
	if err != nil {
		panic(err)
	}

	spriteModel := shared.AsModel[osb.Node2d](sprite2d.Value())
	triangleModel := shared.AsModel[osb.Node2d](triangle2d.Value())
	lineModel := shared.AsModel[osb.Node2d](line2d.Value())
	meshModel := shared.AsModel[osb.Node2d](mesh2d.Value())

	root := osbClientRuntime.NewObject2dWithValue(shared.AsModel[osb.Object2d](node2d.Value()))
	defer root.Close()
	withChild, _, err := root.AddChild(ctx, options.Object2dAddChildOptions{
		Child: osb.Node2dAsNode2dChild(&spriteModel),
	})
	if err != nil {
		panic(err)
	}
	node2dRange, _, err := withChild.TimeRange(ctx)
	if err != nil {
		panic(err)
	}
	object2dState, _, err := withChild.StateAt(ctx, options.Object2dStateOptions{Time: 0})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"created": map[string]any{
			"sprite":   spriteModel.Sprite.IsSet(),
			"triangle": triangleModel.Triangle.IsSet(),
			"line":     lineModel.Line.IsSet(),
			"mesh":     meshModel.Mesh.IsSet(),
		},
		"node2dRange":   node2dRange,
		"object2dState": object2dState,
	})
}
