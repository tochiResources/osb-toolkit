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
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	sprite, _, err := client.Generator.CreateSprite(ctx, options.GeneratorSpriteCreateOptions{
		Dimension:   osbtk.SCENEKIND_SCENE2D,
		TexturePath: "sb/dot.png",
		Origin:      shared.Ptr(osbtk.OSBORIGIN_CENTRE),
	})
	if err != nil {
		panic(err)
	}
	line, _, err := client.Generator.CreateLine(ctx, options.Line3dCreateOptions{
		TexturePath: "sb/line.png",
	})
	if err != nil {
		panic(err)
	}
	triangle, _, err := client.Generator.CreateTriangle(ctx, options.Triangle3dCreateOptions{
		TexturePath: "sb/tri.png",
	})
	if err != nil {
		panic(err)
	}
	mesh, _, err := client.Generator.CreateMesh(ctx, options.Mesh3dCreateOptions{
		Name: shared.Ptr("mesh"),
	})
	if err != nil {
		panic(err)
	}
	node, _, err := client.Generator.CreateNode(ctx, options.GeneratorNodeCreateOptions{
		Dimension: osbtk.SCENEKIND_SCENE3D,
		Name:      shared.Ptr("root"),
	})
	if err != nil {
		panic(err)
	}
	camera, _, err := client.Generator.CreateCamera(ctx, options.GeneratorCameraCreateOptions{
		Dimension: osbtk.SCENEKIND_SCENE3D,
	})
	if err != nil {
		panic(err)
	}
	scene2d, _, err := client.Generator.CreateScene(ctx, options.SceneCreateOptions{
		Kind: osbtk.SCENEKIND_SCENE2D,
	})
	if err != nil {
		panic(err)
	}
	world, _, err := client.Generator.CreateWorld(ctx, options.WorldCreateOptions{
		Kind: shared.Ptr(osbtk.SCENEKIND_SCENE3D),
	})
	if err != nil {
		panic(err)
	}

	var scene osbtk.SceneInput
	var scene2dInput osbtk.Scene2dInput
	var root osbtk.Node2dInput
	root.SetName("root")
	var child osbtk.Node2dInput
	child.SetSprite(osbtk.Sprite2dInput{
		TexturePath: "sb/dot.png",
		Origin:      osbtk.OSBORIGIN_CENTRE,
	})
	root.Children = []osbtk.Node2dInput{child}
	scene2dInput.Root = &root
	scene.SetScene2d(scene2dInput)
	generatedScene, _, err := client.Generator.GenerateScene(ctx, options.SceneGenerateOptions{
		Scene: scene,
	})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"sprite":         sprite.HasNode2d(),
		"line":           line.Kind.IsSet(),
		"triangle":       triangle.Kind.IsSet(),
		"mesh":           mesh.Kind.IsSet(),
		"node":           node.HasNode3d(),
		"camera":         camera.HasCamera3d(),
		"scene2d":        scene2d.HasScene2d(),
		"world":          world.HasSpace(),
		"generatedScene": len(generatedScene.Layers),
	})
}
