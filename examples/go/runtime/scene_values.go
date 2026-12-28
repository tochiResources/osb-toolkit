//go:build ignore

// Generator scene-value factories and stateless scene baking.
//
// Run from examples/go:
//   go run ./runtime/scene_values.go

package main

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

func main() {
	ctx := context.Background()

	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		panic(err)
	}

	defer sb.Close()

	centre := osb.OSBORIGIN_CENTRE

	// 2D layers create sprites, lines, triangles and meshes that are baked when the storyboard is
	// generated.
	layer2d, _, err := sb.GetLayer2d(ctx, options.LayerHandleOptions{
		Name: helpers.Ptr("Foreground"),
	})

	if err != nil {
		panic(err)
	}

	sprite, _, err := layer2d.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
		TexturePath: "sb/dot.png",
		Origin:      &centre,
	})

	if err != nil {
		panic(err)
	}

	line, _, err := layer2d.CreateLine(ctx, options.Layer2dLineCreateOptions{
		TexturePath: "sb/line.png",
	})

	if err != nil {
		panic(err)
	}

	triangle, _, err := layer2d.CreateTriangle(ctx, options.Layer2dTriangleCreateOptions{
		TexturePath: "sb/tri.png",
	})

	if err != nil {
		panic(err)
	}

	meshName := "mesh"
	mesh, _, err := layer2d.CreateMesh(ctx, options.Layer2dMeshCreateOptions{Name: &meshName})
	if err != nil {
		panic(err)
	}

	rootName := "root"

	// Scene values: 3D nodes, a camera, a 2D scene and the world that hosts them.
	node, _, err := sb.CreateNode3d(ctx, options.Node3dCreateOptions{
		Name: &rootName,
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

	world, _, err := sb.CreateWorld3d(ctx, options.WorldCreateOptions{})
	if err != nil {
		panic(err)
	}

	spriteModel := helpers.AsModel[osb.Node2d](sprite.Value())
	lineModel := helpers.AsModel[osb.Node2d](line.Value())
	triangleModel := helpers.AsModel[osb.Node2d](triangle.Value())
	meshModel := helpers.AsModel[osb.Node2d](mesh.Value())
	nodeModel := helpers.AsModel[osb.Node3d](node.Value())
	scene2dModel := helpers.AsModel[osb.Scene2d](scene2d.Value())
	worldModel := helpers.AsModel[osb.World](world.Value())

	var scene osb.Scene
	var scene2dInput osb.Scene2d
	var root osb.Node2d
	root.SetName("root")
	var child osb.Node2d

	child.SetSprite(osb.Sprite2d{
		TexturePath: "sb/dot.png",
		Origin:      osb.OSBORIGIN_CENTRE,
	})

	root.Children = []osb.Node2d{child}
	scene2dInput.Root = &root
	scene.SetScene2d(scene2dInput)

	// Bake a scene into storyboard sprites.
	generatedScene, _, err := sb.GenerateScene(ctx, options.SceneGenerateOptions{
		Scene: scene,
	})

	if err != nil {
		panic(err)
	}

	helpers.Print(map[string]any{
		"sprite":         spriteModel.Sprite.IsSet(),
		"line":           lineModel.Line.IsSet(),
		"triangle":       triangleModel.Triangle.IsSet(),
		"mesh":           meshModel.Mesh.IsSet(),
		"node":           nodeModel.HasName(),
		"camera":         camera.Value() != nil,
		"scene2d":        scene2dModel.HasRoot(),
		"world":          worldModel.HasSpace(),
		"generatedScene": len(generatedScene.Layers),
	})
}
