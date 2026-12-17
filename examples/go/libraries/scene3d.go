//go:build ignore

// 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from examples/go:
//   go run ./libraries/scene3d.go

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

	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		panic(err)
	}
	defer sb.Close()

	sceneClient := osbClientRuntime.NewScene3d()
	defer sceneClient.Close()

	layer := osb.OSBLAYER_FOREGROUND
	rootName := "root3d"
	node, _, err := sceneClient.CreateNode(ctx, options.Node3dCreateOptions{Layer: &layer, Name: &rootName})
	if err != nil {
		panic(err)
	}
	origin := int32(4)
	sprite, _, err := sceneClient.CreateSprite(ctx, options.Sprite3dCreateOptions{TexturePath: "sb/dot3d.png", Origin: &origin})
	if err != nil {
		panic(err)
	}
	line, _, err := sceneClient.CreateLine(ctx, options.Line3dCreateOptions{TexturePath: "sb/line3d.png"})
	if err != nil {
		panic(err)
	}
	triangle, _, err := sceneClient.CreateTriangle(ctx, options.Triangle3dCreateOptions{TexturePath: "sb/tri3d.png"})
	if err != nil {
		panic(err)
	}
	meshName := "mesh3d"
	mesh, _, err := sceneClient.CreateMesh(ctx, options.Mesh3dCreateOptions{Name: &meshName})
	if err != nil {
		panic(err)
	}

	nodeModel := shared.AsModel[osb.Node3d](node.Value())
	spriteModel := shared.AsModel[osb.Node3d](sprite.Value())
	lineModel := shared.AsModel[osb.Node3d](line.Value())
	triangleModel := shared.AsModel[osb.Node3d](triangle.Value())
	meshModel := shared.AsModel[osb.Node3d](mesh.Value())

	rootValue := osb.Object3d{Children: []osb.Node3d{nodeModel}}
	rootObject := osbClientRuntime.NewObject3dWithValue(rootValue)
	defer rootObject.Close()
	withSprite, _, err := rootObject.AddChild(ctx, options.Object3dAddChildOptions{Child: osb.Node3dAsNode3dChild(&spriteModel)})
	if err != nil {
		panic(err)
	}
	withLine, _, err := withSprite.AddChild(ctx, options.Object3dAddChildOptions{Child: osb.Node3dAsNode3dChild(&lineModel)})
	if err != nil {
		panic(err)
	}
	withTriangle, _, err := withLine.AddChild(ctx, options.Object3dAddChildOptions{Child: osb.Node3dAsNode3dChild(&triangleModel)})
	if err != nil {
		panic(err)
	}
	withChildren, _, err := withTriangle.AddChild(ctx, options.Object3dAddChildOptions{Child: osb.Node3dAsNode3dChild(&meshModel)})
	if err != nil {
		panic(err)
	}
	nodes := shared.AsModel[osb.Object3d](withChildren.Value()).Children
	sceneValue := osb.Scene3d{
		Nodes:   nodes,
		Options: &osb.BakeOptions{EndTime: *osb.NewNullableFloat64(shared.Ptr(100.0))},
	}
	bound := osbClientRuntime.NewScene3dWithValue(sceneValue)
	defer bound.Close()
	timeRange, _, err := bound.TimeRange(ctx)
	if err != nil {
		panic(err)
	}
	var scene osb.Scene
	scene.SetScene3d(sceneValue)
	baked, _, err := sb.GenerateScene(ctx, options.SceneGenerateOptions{Scene: scene})
	if err != nil {
		panic(err)
	}
	sprites := 0
	for _, layer := range baked.Layers {
		sprites += len(layer.Sprites)
	}

	shared.Print(map[string]any{
		"sprites": sprites,
		"range":   timeRange,
	})
}
