//go:build ignore

// 2D scene value clients: sprite, triangle, line, mesh, node and object.
//
// Run from examples/go:
//   go run ./runtime/value_clients_2d.go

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

	sprite2dResult, _, err := sb.CreateSprite(ctx, options.GeneratorSpriteCreateOptions{
		Dimension:   osbtk.SCENEKIND_SCENE2D,
		TexturePath: "sb/dot.png",
		Origin:      shared.Ptr(osbtk.OSBORIGIN_CENTRE),
	})
	if err != nil {
		panic(err)
	}
	sprite2d := sprite2dResult.GetNode2d()
	triangle2d, _, err := client.Triangle2d.Create(ctx, options.Triangle2dCreateOptions{
		TexturePath: "sb/tri.png",
		Origin:      shared.Ptr(osbtk.OSBORIGIN_TOP_LEFT),
		BitmapSize:  []float64{100, 100},
	})
	if err != nil {
		panic(err)
	}
	line2d, _, err := client.Line2d.Create(ctx, options.Line2dCreateOptions{
		TexturePath: "sb/line.png",
		Origin:      shared.Ptr(osbtk.OSBORIGIN_CENTRE_LEFT),
		BitmapSize:  []float64{100, 100},
	})
	if err != nil {
		panic(err)
	}
	mesh2d, _, err := client.Mesh2d.Create(ctx, options.Mesh2dCreateOptions{
		TexturePath: shared.Ptr("sb/mesh.png"),
		Origin:      shared.Ptr(osbtk.OSBORIGIN_TOP_LEFT),
		BitmapSize:  []float64{100, 100},
	})
	if err != nil {
		panic(err)
	}

	node2d, _, err := client.Node2d.Create(ctx, options.Node2dCreateOptions{
		Layer: shared.Ptr(osbtk.OSBLAYER_FOREGROUND),
		Name:  shared.Ptr("root"),
	})
	if err != nil {
		panic(err)
	}
	node2dWithChild, _, err := client.Node2d.AddChild(ctx, options.Node2dAddChildOptions{
		Child: sprite2d,
		Node:  *node2d,
	})
	if err != nil {
		panic(err)
	}
	node2dRange, _, err := client.Node2d.TimeRange(ctx, options.Node2dTimeRangeOptions{
		Node: *node2dWithChild,
	})
	if err != nil {
		panic(err)
	}
	object2dWithChild, _, err := client.Object2d.AddChild(ctx, options.Node2dAddChildOptions{
		Child: sprite2d,
		Node:  *node2d,
	})
	if err != nil {
		panic(err)
	}
	object2dState, _, err := client.Object2d.StateAt(ctx, options.Object2dStateOptions{
		Node: *object2dWithChild,
		Time: 0,
	})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"created": map[string]any{
			"sprite":   sprite2d.Sprite.IsSet(),
			"triangle": triangle2d.Triangle.IsSet(),
			"line":     line2d.Line.IsSet(),
			"mesh":     mesh2d.Mesh.IsSet(),
		},
		"node2dRange":   node2dRange,
		"object2dState": object2dState,
	})
}
