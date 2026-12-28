//go:build ignore

// 2D sprites and scene leaves: sprite, triangle, line, mesh, node and object.
//
// Run from examples/go:
//   go run ./runtime/sprites3d.go

package main

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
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

	origin := int32(4)

	layer3d, _, err := sb.GetLayer3d(ctx, options.LayerHandleOptions{
		Name: helpers.Ptr("Foreground"),
	})

	if err != nil {
		panic(err)
	}

	// Every 3D object is created on a 3D layer and projected through the camera when baked.
	sprite3d, _, err := layer3d.CreateSprite(ctx, options.Layer3dSpriteCreateOptions{
		TexturePath: "sb/3d.png",
		Origin:      &origin,
	})

	if err != nil {
		panic(err)
	}

	// Triangles, lines and meshes are drawn with stretched sprites.
	triangle3d, _, err := layer3d.CreateTriangle(ctx, options.Layer3dTriangleCreateOptions{
		TexturePath: "sb/tri3d.png",
	})

	if err != nil {
		panic(err)
	}

	line3dNode, _, err := layer3d.CreateLine(ctx, options.Layer3dLineCreateOptions{
		TexturePath: "sb/body3d.png",
	})

	if err != nil {
		panic(err)
	}

	edge := "sb/edge.png"
	capSprite := "sb/cap.png"
	startThickness := 1.0
	endThickness := 3.0
	orientedCaps := true

	line3dEx, _, err := layer3d.CreateLineEx(ctx, options.Layer3dLineExCreateOptions{
		TexturePath:    "sb/body3d.png",
		EdgeSprite:     &edge,
		CapSprite:      &capSprite,
		StartThickness: &startThickness,
		EndThickness:   &endThickness,
		OrientedCaps:   &orientedCaps,
	})

	if err != nil {
		panic(err)
	}

	meshName := "mesh"

	// Meshes take their faces from an OBJ, STL or glTF model.
	mesh3d, _, err := layer3d.CreateMesh(ctx, options.Layer3dMeshCreateOptions{
		Name: &meshName,
	})

	if err != nil {
		panic(err)
	}

	rootName := "root3d"
	layer := osb.OSBLAYER_FOREGROUND

	// Nodes group objects and pass their transform on to their children.
	node3d, _, err := sb.CreateNode3d(ctx, options.Node3dCreateOptions{
		Name:  &rootName,
		Layer: &layer,
	})

	if err != nil {
		panic(err)
	}

	spriteModel := helpers.AsModel[osb.Node3d](sprite3d.Value())
	triangleModel := helpers.AsModel[osb.Node3d](triangle3d.Value())
	lineModel := helpers.AsModel[osb.Node3d](line3dNode.Value())
	lineExModel := helpers.AsModel[osb.Node3d](line3dEx.Value())
	meshModel := helpers.AsModel[osb.Node3d](mesh3d.Value())

	root := osbClientRuntime.NewObject3dWithValue(helpers.AsModel[osb.Object3d](node3d.Value()))
	defer root.Close()

	withChild, _, err := root.AddChild(ctx, options.Object3dAddChildOptions{
		Child: osb.Node3dAsNode3dChild(&spriteModel),
	})

	if err != nil {
		panic(err)
	}

	node3dRange, _, err := withChild.TimeRange(ctx)
	if err != nil {
		panic(err)
	}

	object3dState, _, err := withChild.StateAt(ctx, options.Object3dStateOptions{Time: 0})
	if err != nil {
		panic(err)
	}

	flip := true

	flipped, _, err := mesh3d.RotationFlip(ctx, options.Mesh3dRotationFlipOptions{
		State: *object3dState,
		Flip:  &flip,
	})

	if err != nil {
		panic(err)
	}

	parsedObj, _, err := client.Parsing.ParseObj(ctx, options.ParseObjOptions{
		Text: "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n",
	})

	if err != nil {
		panic(err)
	}

	parsedStl := helpers.Attempt("Parsing.parseStl", func() (*osb.Node3d, error) {
		value, _, err := client.Parsing.ParseStl(ctx, options.ParseBytesOptions{Bytes: []int32{0}})
		return value, err
	})

	gltfJSON := `{"asset":{"version":"2.0"},"scenes":[{"nodes":[0]}],"nodes":[{"mesh":0}],"meshes":[{"primitives":[{"attributes":{"POSITION":0}}]}],"buffers":[{"byteLength":36,"uri":"data:application/octet-stream;base64,AAAAAAAAAAAAAAAAAACAPwAAAAAAAAAAAAAAAAAAgD8AAAAAAA=="}],"bufferViews":[{"buffer":0,"byteOffset":0,"byteLength":36}],"accessors":[{"bufferView":0,"componentType":5126,"count":3,"type":"VEC3"}]}`
	bytes := make([]int32, len(gltfJSON))

	for i := 0; i < len(gltfJSON); i++ {
		bytes[i] = int32(gltfJSON[i])
	}

	parsedGltf := helpers.Attempt("Parsing.parseGltf", func() (*osb.Node3d, error) {
		value, _, err := client.Parsing.ParseGltf(ctx, options.ParseBytesOptions{Bytes: bytes})
		return value, err
	})

	helpers.Print(map[string]any{
		"created": map[string]any{
			"sprite":   spriteModel.Kind.IsSet(),
			"triangle": triangleModel.Kind.IsSet(),
			"line":     lineModel.Kind.IsSet(),
			"lineEx":   lineExModel.Kind.IsSet(),
			"mesh":     meshModel.Kind.IsSet(),
		},

		"node3dRange":   node3dRange,
		"object3dState": object3dState,
		"flipped":       flipped,
		"parsedObj":     parsedObj.Kind,
		"parsedStl":     parsedStl,
		"parsedGltf":    parsedGltf,
	})
}
