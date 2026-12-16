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
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()

	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		panic(err)
	}
	defer sb.Close()

	sprite, _, err := sb.CreateSprite(ctx, options.GeneratorSpriteCreateOptions{
		Dimension:   osbtk.SCENEKIND_SCENE2D,
		TexturePath: "sb/dot.png",
		Origin:      shared.Ptr(osbtk.OSBORIGIN_CENTRE),
	})
	if err != nil {
		panic(err)
	}
	line, _, err := sb.CreateLine(ctx, options.Line3dCreateOptions{
		TexturePath: "sb/line.png",
	})
	if err != nil {
		panic(err)
	}
	triangle, _, err := sb.CreateTriangle(ctx, options.Triangle3dCreateOptions{
		TexturePath: "sb/tri.png",
	})
	if err != nil {
		panic(err)
	}
	mesh, _, err := sb.CreateMesh(ctx, options.Mesh3dCreateOptions{
		Name: shared.Ptr("mesh"),
	})
	if err != nil {
		panic(err)
	}
	node, _, err := sb.CreateNode(ctx, options.GeneratorNodeCreateOptions{
		Dimension: osbtk.SCENEKIND_SCENE3D,
		Name:      shared.Ptr("root"),
	})
	if err != nil {
		panic(err)
	}
	camera, _, err := sb.CreateCamera(ctx, options.GeneratorCameraCreateOptions{
		Dimension: osbtk.SCENEKIND_SCENE3D,
	})
	if err != nil {
		panic(err)
	}
	scene2d, _, err := sb.CreateScene(ctx, options.SceneCreateOptions{
		Kind: osbtk.SCENEKIND_SCENE2D,
	})
	if err != nil {
		panic(err)
	}
	world, _, err := sb.CreateWorld(ctx, options.WorldCreateOptions{
		Kind: shared.Ptr(osbtk.SCENEKIND_SCENE3D),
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
