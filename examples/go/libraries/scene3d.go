//go:build ignore

// 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from examples/go:
//   go run ./libraries/scene3d.go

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

	sceneClient := osbClientRuntime.NewScene3d()
	defer sceneClient.Close()

	layer := osb.OSBLAYER_FOREGROUND
	rootName := "root3d"

	// A 3D scene is a tree of nodes; each passes its transform on to its children.
	node, _, err := sceneClient.CreateNode(ctx, options.Node3dCreateOptions{
		Layer: &layer,
		Name:  &rootName,
	})

	if err != nil {
		panic(err)
	}

	origin := int32(4)

	// Leaves come from one of the scene's 3D layers and are projected through the camera when
	// baked.
	layer3d, _, err := sceneClient.GetLayer3d(ctx, options.LayerHandleOptions{
		Name: helpers.Ptr("main"),
	})

	if err != nil {
		panic(err)
	}

	sprite, _, err := layer3d.CreateSprite(ctx, options.Layer3dSpriteCreateOptions{
		TexturePath: "sb/dot3d.png",
		Origin:      &origin,
	})

	if err != nil {
		panic(err)
	}

	line, _, err := layer3d.CreateLine(ctx, options.Layer3dLineCreateOptions{
		TexturePath: "sb/line3d.png",
	})

	if err != nil {
		panic(err)
	}

	triangle, _, err := layer3d.CreateTriangle(ctx, options.Layer3dTriangleCreateOptions{
		TexturePath: "sb/tri3d.png",
	})

	if err != nil {
		panic(err)
	}

	meshName := "mesh3d"
	mesh, _, err := layer3d.CreateMesh(ctx, options.Layer3dMeshCreateOptions{Name: &meshName})
	if err != nil {
		panic(err)
	}

	nodeModel := helpers.AsModel[osb.Node3d](node.Value())
	spriteModel := helpers.AsModel[osb.Node3d](sprite.Value())
	lineModel := helpers.AsModel[osb.Node3d](line.Value())
	triangleModel := helpers.AsModel[osb.Node3d](triangle.Value())
	meshModel := helpers.AsModel[osb.Node3d](mesh.Value())

	rootValue := osb.Object3d{Children: []osb.Node3d{nodeModel}}
	rootObject := osbClientRuntime.NewObject3dWithValue(rootValue)
	defer rootObject.Close()

	withSprite, _, err := rootObject.AddChild(ctx, options.Object3dAddChildOptions{
		Child: osb.Node3dAsNode3dChild(&spriteModel),
	})

	if err != nil {
		panic(err)
	}

	withLine, _, err := withSprite.AddChild(ctx, options.Object3dAddChildOptions{
		Child: osb.Node3dAsNode3dChild(&lineModel),
	})

	if err != nil {
		panic(err)
	}

	withTriangle, _, err := withLine.AddChild(ctx, options.Object3dAddChildOptions{
		Child: osb.Node3dAsNode3dChild(&triangleModel),
	})

	if err != nil {
		panic(err)
	}

	withChildren, _, err := withTriangle.AddChild(ctx, options.Object3dAddChildOptions{
		Child: osb.Node3dAsNode3dChild(&meshModel),
	})

	if err != nil {
		panic(err)
	}

	nodes := helpers.AsModel[osb.Object3d](withChildren.Value()).Children

	sceneValue := osb.Scene3d{
		Nodes:   nodes,
		Options: &osb.BakeOptions{EndTime: *osb.NewNullableFloat64(helpers.Ptr(100.0))},
	}

	bound := osbClientRuntime.NewScene3dWithValue(sceneValue)
	defer bound.Close()
	timeRange, _, err := bound.TimeRange(ctx)
	if err != nil {
		panic(err)
	}

	var scene osb.Scene
	scene.SetScene3d(sceneValue)

	// Bake the scene into storyboard sprites.
	baked, _, err := sb.GenerateScene(ctx, options.SceneGenerateOptions{Scene: scene})
	if err != nil {
		panic(err)
	}

	sprites := 0

	for _, layer := range baked.Layers {
		sprites += len(layer.Sprites)
	}

	helpers.Print(map[string]any{
		"sprites": sprites,
		"range":   timeRange,
	})
}
