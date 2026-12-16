//go:build ignore

// 3D scene value clients: sprite, triangle, line, mesh, node and object.
//
// Run from examples/go:
//   go run ./runtime/value_clients_3d.go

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

	sprite3dResult, _, err := sb.CreateSprite(ctx, options.GeneratorSpriteCreateOptions{
		Dimension:   osbtk.SCENEKIND_SCENE3D,
		TexturePath: "sb/3d.png",
		Origin3d:    shared.Ptr(int32(4)),
	})
	if err != nil {
		panic(err)
	}
	sprite3d := sprite3dResult.GetNode3d()
	triangle3d, _, err := client.Triangle3d.Create(ctx, options.Triangle3dCreateOptions{
		TexturePath: "sb/tri3d.png",
	})
	if err != nil {
		panic(err)
	}
	line3dNode, _, err := client.Line3d.Create(ctx, options.Line3dCreateOptions{
		TexturePath: "sb/body3d.png",
	})
	if err != nil {
		panic(err)
	}
	line3dEx, _, err := client.Line3d.CreateEx(ctx, options.Line3dExCreateOptions{
		TexturePath:    "sb/body3d.png",
		EdgeSprite:     shared.Ptr("sb/edge.png"),
		CapSprite:      shared.Ptr("sb/cap.png"),
		StartThickness: shared.Ptr(1.0),
		EndThickness:   shared.Ptr(3.0),
		OrientedCaps:   shared.Ptr(true),
	})
	if err != nil {
		panic(err)
	}
	mesh3d, _, err := client.Mesh3d.Create(ctx, options.Mesh3dCreateOptions{
		Name: shared.Ptr("mesh"),
	})
	if err != nil {
		panic(err)
	}

	node3d, _, err := client.Node3d.Create(ctx, options.Node3dCreateOptions{
		Name:  shared.Ptr("root3d"),
		Layer: shared.Ptr(osbtk.OSBLAYER_FOREGROUND),
	})
	if err != nil {
		panic(err)
	}
	node3dWithChild, _, err := client.Node3d.AddChild(ctx, options.Node3dAddChildOptions{
		Child: sprite3d,
		Node:  *node3d,
	})
	if err != nil {
		panic(err)
	}
	node3dRange, _, err := client.Node3d.TimeRange(ctx, options.Node3dTimeRangeOptions{
		Node: *node3dWithChild,
	})
	if err != nil {
		panic(err)
	}
	object3dWithChild, _, err := client.Object3d.AddChild(ctx, options.Node3dAddChildOptions{
		Child: sprite3d,
		Node:  *node3d,
	})
	if err != nil {
		panic(err)
	}
	object3dState, _, err := client.Object3d.StateAt(ctx, options.Object3dStateOptions{
		Node: *object3dWithChild,
		Time: 0,
	})
	if err != nil {
		panic(err)
	}
	flipped, _, err := client.Object3d.RotationFlip(ctx, options.Object3dRotationFlipOptions{
		State: *object3dState,
		Flip:  shared.Ptr(true),
	})
	if err != nil {
		panic(err)
	}
	parsedObj, _, err := client.Object3d.ParseObj(ctx, options.ParseObjOptions{
		Text: "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n",
	})
	if err != nil {
		panic(err)
	}
	parsedStl := shared.Attempt("Object3d.parseStl", func() (*osbtk.Node3d, error) {
		value, _, err := client.Object3d.ParseStl(ctx, options.ParseBytesOptions{Bytes: []int32{0}})
		return value, err
	})
	gltfJSON := `{"asset":{"version":"2.0"},"scenes":[{"nodes":[0]}],"nodes":[{"mesh":0}],"meshes":[{"primitives":[{"attributes":{"POSITION":0}}]}],"buffers":[{"byteLength":36,"uri":"data:application/octet-stream;base64,AAAAAAAAAAAAAAAAAACAPwAAAAAAAAAAAAAAAAAAgD8AAAAAAA=="}],"bufferViews":[{"buffer":0,"byteOffset":0,"byteLength":36}],"accessors":[{"bufferView":0,"componentType":5126,"count":3,"type":"VEC3"}]}`
	bytes := make([]int32, len(gltfJSON))
	for i := 0; i < len(gltfJSON); i++ {
		bytes[i] = int32(gltfJSON[i])
	}
	parsedGltf := shared.Attempt("Object3d.parseGltf", func() (*osbtk.Node3d, error) {
		value, _, err := client.Object3d.ParseGltf(ctx, options.ParseBytesOptions{Bytes: bytes})
		return value, err
	})

	shared.Print(map[string]any{
		"created": map[string]any{
			"sprite":   sprite3d.Kind.IsSet(),
			"triangle": triangle3d.Kind.IsSet(),
			"line":     line3dNode.Kind.IsSet(),
			"lineEx":   line3dEx.Kind.IsSet(),
			"mesh":     mesh3d.Kind.IsSet(),
		},
		"node3dRange":   node3dRange,
		"object3dState": object3dState,
		"flipped":       flipped,
		"parsedObj":     parsedObj.Kind,
		"parsedStl":     parsedStl,
		"parsedGltf":    parsedGltf,
	})
}
