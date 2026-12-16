//go:build ignore

// 3D scene value library: nodes, sprites, lines, triangles, meshes, cameras and baking.
//
// Run from examples/go:
//   go run ./libraries/scene3d.go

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

	node, _, err := client.Scene3d.CreateNode(ctx, options.Node3dCreateOptions{Layer: shared.Ptr(osbtk.OSBLAYER_FOREGROUND), Name: shared.Ptr("root3d")})
	if err != nil {
		panic(err)
	}
	sprite, _, err := sb.CreateSprite(ctx, options.GeneratorSpriteCreateOptions{Dimension: osbtk.SCENEKIND_SCENE3D, TexturePath: "sb/dot3d.png", Origin3d: shared.Ptr(int32(4))})
	if err != nil {
		panic(err)
	}
	line, _, err := client.Scene3d.CreateLine(ctx, options.Line3dCreateOptions{TexturePath: "sb/line3d.png"})
	if err != nil {
		panic(err)
	}
	triangle, _, err := client.Scene3d.CreateTriangle(ctx, options.Triangle3dCreateOptions{TexturePath: "sb/tri3d.png"})
	if err != nil {
		panic(err)
	}
	mesh, _, err := client.Scene3d.CreateMesh(ctx, options.Mesh3dCreateOptions{Name: shared.Ptr("mesh3d")})
	if err != nil {
		panic(err)
	}
	camera, _, err := client.Scene3d.CreateCamera(ctx, options.Camera3dCreateOptions{})
	if err != nil {
		panic(err)
	}

	scene := osbtk.Scene3d{
		Nodes:  []osbtk.Node3d{*node},
		Camera: camera,
	}
	withSprite, _, err := client.Scene3d.AddChild(ctx, options.Scene3dAddChildOptions{Child: sprite.GetNode3d(), Scene: scene})
	if err != nil {
		panic(err)
	}
	withLine, _, err := client.Scene3d.AddChild(ctx, options.Scene3dAddChildOptions{Child: *line, Scene: *withSprite})
	if err != nil {
		panic(err)
	}
	withTriangle, _, err := client.Scene3d.AddChild(ctx, options.Scene3dAddChildOptions{Child: *triangle, Scene: *withLine})
	if err != nil {
		panic(err)
	}
	complete, _, err := client.Scene3d.AddChild(ctx, options.Scene3dAddChildOptions{Child: *mesh, Scene: *withTriangle})
	if err != nil {
		panic(err)
	}
	baked, _, err := client.Scene3d.Generate(ctx, options.Scene3dGenerateOptions{Input: *complete})
	if err != nil {
		panic(err)
	}
	timeRange, _, err := client.Scene3d.TimeRange(ctx, options.Scene3dTimeRangeOptions{Scene: *complete})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"sprites": len(baked.Sprites),
		"range":   timeRange,
	})
}
