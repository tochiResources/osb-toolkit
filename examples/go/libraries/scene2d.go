//go:build ignore

// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from examples/go:
//   go run ./libraries/scene2d.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()

	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		panic(err)
	}
	defer sb.Close()

	root, _, err := client.Scene2d.CreateNode(ctx, options.Scene2dCreateNodeOptions{Layer: shared.Ptr(osbtk.OSBLAYER_FOREGROUND), Name: shared.Ptr("root")})
	if err != nil {
		panic(err)
	}
	sprite, _, err := sb.CreateSprite(ctx, options.GeneratorSpriteCreateOptions{Dimension: osbtk.SCENEKIND_SCENE2D, TexturePath: "sb/dot.png", Origin: shared.Ptr(osbtk.OSBORIGIN_CENTRE)})
	if err != nil {
		panic(err)
	}
	camera, _, err := client.Scene2d.CreateCamera(ctx)
	if err != nil {
		panic(err)
	}
	line, _, err := client.Line2d.Create(ctx, options.Line2dCreateOptions{TexturePath: "sb/line.png", Origin: shared.Ptr(osbtk.OSBORIGIN_CENTRE_LEFT), BitmapSize: []float64{100, 100}})
	if err != nil {
		panic(err)
	}
	triangle, _, err := client.Triangle2d.Create(ctx, options.Triangle2dCreateOptions{TexturePath: "sb/tri.png", Origin: shared.Ptr(osbtk.OSBORIGIN_TOP_LEFT), BitmapSize: []float64{100, 100}})
	if err != nil {
		panic(err)
	}
	mesh, _, err := client.Mesh2d.Create(ctx, options.Mesh2dCreateOptions{TexturePath: shared.Ptr("sb/mesh.png"), Origin: shared.Ptr(osbtk.OSBORIGIN_TOP_LEFT), BitmapSize: []float64{100, 100}})
	if err != nil {
		panic(err)
	}
	withSprite, _, err := client.Scene2d.AddChild(ctx, options.Scene2dAddChildOptions{Child: sprite.GetNode2d(), Scene: osbtk.Scene2d{Root: root}})
	if err != nil {
		panic(err)
	}
	withLine, _, err := client.Scene2d.AddChild(ctx, options.Scene2dAddChildOptions{Child: *line, Scene: *withSprite})
	if err != nil {
		panic(err)
	}
	baked, _, err := client.Scene2d.Generate(ctx, options.Scene2dGenerateOptions{Input: *withLine})
	if err != nil {
		panic(err)
	}
	timeRange, _, err := client.Scene2d.TimeRange(ctx, options.Scene2dTimeRangeOptions{Scene: *withLine})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"created": map[string]any{
			"camera":   camera != nil,
			"triangle": triangle.Triangle.IsSet(),
			"mesh":     mesh.Mesh.IsSet(),
		},
		"layers": len(baked.Layers),
		"range":  timeRange,
	})
}
