//go:build ignore

// Generator scene-value factories and stateless scene baking.
//
// Run from examples/go:
//   go run ./runtime/scene_values.go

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

	sprite, _, err := client.Scene2d.CreateSprite(ctx, options.Sprite2dCreateOptions{
		TexturePath: "sb/dot.png",
		Origin:      shared.Ptr(osbtk.OSBORIGIN_CENTRE),
	})
	if err != nil {
		panic(err)
	}
	line, _, err := client.Scene2d.CreateLine(ctx, options.Line2dCreateOptions{TexturePath: "sb/line.png"})
	if err != nil {
		panic(err)
	}
	triangle, _, err := client.Scene2d.CreateTriangle(ctx, options.Triangle2dCreateOptions{TexturePath: "sb/tri.png"})
	if err != nil {
		panic(err)
	}
	mesh, _, err := client.Scene2d.CreateMesh(ctx, options.Mesh2dCreateOptions{Name: shared.Ptr("mesh")})
	if err != nil {
		panic(err)
	}
	node, _, err := sb.CreateNode3d(ctx, options.Node3dCreateOptions{
		Name: shared.Ptr("root"),
	})
	if err != nil {
		panic(err)
	}
	camera, _, err := sb.CreateCamera3d(ctx, options.GeneratorCamera3dCreateOptions{})
	if err != nil {
		panic(err)
	}
	scene2d, _, err := sb.CreateScene2d(ctx, options.SceneCreateOptions{})
	if err != nil {
		panic(err)
	}
	world, _, err := sb.CreateWorld(ctx, options.WorldCreateOptions{
		Kind: shared.Ptr(osbtk.DIMENSIONKIND__3D),
	})
	if err != nil {
		panic(err)
	}

	var scene osbtk.Scene
	var scene2dInput osbtk.Scene2d
	var root osbtk.Node2d
	root.SetName("root")
	var child osbtk.Node2d
	child.SetSprite(osbtk.Sprite2d{
		TexturePath: "sb/dot.png",
		Origin:      osbtk.OSBORIGIN_CENTRE,
	})
	root.Children = []osbtk.Node2d{child}
	scene2dInput.Root = &root
	scene.SetScene2d(scene2dInput)
	generatedScene, _, err := sb.GenerateScene(ctx, options.SceneGenerateOptions{
		Scene: scene,
	})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"sprite":         sprite.Sprite.IsSet(),
		"line":           line.Line.IsSet(),
		"triangle":       triangle.Triangle.IsSet(),
		"mesh":           mesh.Mesh.IsSet(),
		"node":           node.Name.IsSet(),
		"camera":         camera != nil,
		"scene2d":        scene2d.Root != nil,
		"world":          world.HasSpace(),
		"generatedScene": len(generatedScene.Layers),
	})
}
