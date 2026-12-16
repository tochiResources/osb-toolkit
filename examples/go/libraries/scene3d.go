//go:build ignore

// 3D scene value library: nodes, sprites, lines, triangles, meshes and baking.
//
// Run from examples/go:
//   go run ./libraries/scene3d.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/bindings/go/osb"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/bindings/go/osb/clientkit"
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

	node, _, err := client.Scene3d.CreateNode(ctx, options.Node3dCreateOptions{Layer: shared.Ptr(osb.OSBLAYER_FOREGROUND), Name: shared.Ptr("root3d")})
	if err != nil {
		panic(err)
	}
	sprite, _, err := client.Scene3d.CreateSprite(ctx, options.Sprite3dCreateOptions{TexturePath: "sb/dot3d.png", Origin: shared.Ptr(int32(4))})
	if err != nil {
		panic(err)
	}
	_ = sb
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
	scene := osb.Scene3d{
		Nodes: []osb.Node3d{*node},
	}
	withSprite, _, err := client.Scene3d.AddChild(ctx, options.Scene3dAddChildOptions{Child: osb.Node3dAsNode3dChild(sprite), Scene: scene})
	if err != nil {
		panic(err)
	}
	withLine, _, err := client.Scene3d.AddChild(ctx, options.Scene3dAddChildOptions{Child: osb.Node3dAsNode3dChild(line), Scene: *withSprite})
	if err != nil {
		panic(err)
	}
	withTriangle, _, err := client.Scene3d.AddChild(ctx, options.Scene3dAddChildOptions{Child: osb.Node3dAsNode3dChild(triangle), Scene: *withLine})
	if err != nil {
		panic(err)
	}
	complete, _, err := client.Scene3d.AddChild(ctx, options.Scene3dAddChildOptions{Child: osb.Node3dAsNode3dChild(mesh), Scene: *withTriangle})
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
