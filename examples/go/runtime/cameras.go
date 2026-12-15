//go:build ignore

// 2D and 3D camera value clients: creation, sampling and projections.
//
// Run from examples/go:
//   go run ./runtime/cameras.go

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

	camera2dValue, _, err := client.Camera2d.Create(ctx)
	if err != nil {
		panic(err)
	}
	var camera2dInput osbtk.Camera2dInput
	camera2dInput.SetPosition(osbtk.Channel2d{Keys: []osbtk.Keyframe2d{{Time: 0, Value: []float64{0, 0}}}})
	camera2dInput.SetZoom(osbtk.Channel2d{Keys: []osbtk.Keyframe2d{{Time: 0, Value: []float64{1, 1}}}})
	camera2dInput.SetRotation(osbtk.Channel2d{Keys: []osbtk.Keyframe2d{{Time: 0, Value: []float64{0}}}})
	camera2dInput.SetAnchor(osbtk.Channel2d{Keys: []osbtk.Keyframe2d{{Time: 0, Value: []float64{0, 0}}}})
	camera2dState, _, err := client.Camera2d.StateAt(ctx, options.Camera2dStateOptions{
		Camera: camera2dInput,
		Time:   0,
	})
	if err != nil {
		panic(err)
	}

	camera3dValue, _, err := client.Camera3d.Create(ctx, options.Camera3dCreateOptions{})
	if err != nil {
		panic(err)
	}
	camera3dState, _, err := client.Camera3d.StateAt(ctx, options.Camera3dStateOptions{
		Camera: *camera3dValue,
		Time:   0,
	})
	if err != nil {
		panic(err)
	}
	screen, _, err := client.Camera3d.ToScreenSpace(ctx, options.Camera3dToScreenSpaceOptions{
		Camera:    *camera3dState,
		Point:     osbtk.Vector3{X: 0, Y: 0, Z: 0},
		Transform: camera3dState.ViewProjection,
	})
	if err != nil {
		panic(err)
	}
	linearZ, _, err := client.Camera3d.LinearizeZ(ctx, options.Camera3dLinearizeZOptions{
		Camera: *camera3dState,
		Z:      0.5,
	})
	if err != nil {
		panic(err)
	}
	cameraOpacity, _, err := client.Camera3d.OpacityAt(ctx, options.Camera3dOpacityAtOptions{
		Camera:   *camera3dState,
		Distance: 5,
	})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"camera2d": map[string]any{
			"created": camera2dValue != nil,
			"state":   camera2dState,
		},
		"camera3d": map[string]any{
			"created":       camera3dValue != nil,
			"screen":        screen,
			"linearZ":       linearZ,
			"cameraOpacity": cameraOpacity,
		},
	})
}
