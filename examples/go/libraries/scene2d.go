//go:build ignore

// 2D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from examples/go:
//   go run ./libraries/scene2d.go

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

	sceneClient := osbClientRuntime.NewScene2d()
	defer sceneClient.Close()

	layer := osb.OSBLAYER_FOREGROUND
	rootName := "root"

	// A 2D scene is a tree of nodes; each passes its transform on to its children.
	root, _, err := sceneClient.CreateNode(ctx, options.Node2dCreateOptions{
		Layer: &layer,
		Name:  &rootName,
	})

	if err != nil {
		panic(err)
	}

	centre := osb.OSBORIGIN_CENTRE

	layer2d, _, err := sceneClient.GetLayer2d(ctx, options.LayerHandleOptions{
		Name: helpers.Ptr("main"),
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

	left := osb.OSBORIGIN_CENTRE_LEFT

	line, _, err := layer2d.CreateLine(ctx, options.Layer2dLineCreateOptions{
		TexturePath: "sb/line.png",
		Origin:      &left,
		BitmapSize:  []float64{100, 100},
	})

	if err != nil {
		panic(err)
	}

	topLeft := osb.OSBORIGIN_TOP_LEFT

	triangle, _, err := layer2d.CreateTriangle(ctx, options.Layer2dTriangleCreateOptions{
		TexturePath: "sb/tri.png",
		Origin:      &topLeft,
		BitmapSize:  []float64{100, 100},
	})

	if err != nil {
		panic(err)
	}

	meshPath := "sb/mesh.png"

	mesh, _, err := layer2d.CreateMesh(ctx, options.Layer2dMeshCreateOptions{
		TexturePath: &meshPath,
		Origin:      &topLeft,
		BitmapSize:  []float64{100, 100},
	})

	if err != nil {
		panic(err)
	}

	spriteModel := helpers.AsModel[osb.Node2d](sprite.Value())
	lineModel := helpers.AsModel[osb.Node2d](line.Value())
	triangleModel := helpers.AsModel[osb.Node2d](triangle.Value())
	meshModel := helpers.AsModel[osb.Node2d](mesh.Value())

	rootObject := osbClientRuntime.NewObject2dWithValue(helpers.AsModel[osb.Object2d](root.Value()))
	defer rootObject.Close()

	withSprite, _, err := rootObject.AddChild(ctx, options.Object2dAddChildOptions{
		Child: osb.Node2dAsNode2dChild(&spriteModel),
	})

	if err != nil {
		panic(err)
	}

	withLine, _, err := withSprite.AddChild(ctx, options.Object2dAddChildOptions{
		Child: osb.Node2dAsNode2dChild(&lineModel),
	})

	if err != nil {
		panic(err)
	}

	withTriangle, _, err := withLine.AddChild(ctx, options.Object2dAddChildOptions{
		Child: osb.Node2dAsNode2dChild(&triangleModel),
	})

	if err != nil {
		panic(err)
	}

	withChildren, _, err := withTriangle.AddChild(ctx, options.Object2dAddChildOptions{
		Child: osb.Node2dAsNode2dChild(&meshModel),
	})

	if err != nil {
		panic(err)
	}

	rootModel := helpers.AsModel[osb.Node2d](withChildren.Value())
	sceneValue := osb.Scene2d{Root: &rootModel}
	bound := osbClientRuntime.NewScene2dWithValue(sceneValue)
	defer bound.Close()
	timeRange, _, err := bound.TimeRange(ctx)
	if err != nil {
		panic(err)
	}

	var scene osb.Scene
	scene.SetScene2d(sceneValue)

	// Bake the scene into storyboard sprites.
	baked, _, err := sb.GenerateScene(ctx, options.SceneGenerateOptions{Scene: scene})
	if err != nil {
		panic(err)
	}

	helpers.Print(map[string]any{
		"created": map[string]any{
			"triangle": triangleModel.Triangle.IsSet(),
			"mesh":     meshModel.Mesh.IsSet(),
		},

		"layers": len(baked.Layers),
		"range":  timeRange,
	})
}
