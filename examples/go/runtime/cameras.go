//go:build ignore

// 2D and 3D camera value clients: creation, sampling and projections.
//
// Run from examples/go:
//   go run ./runtime/cameras.go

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

	// A 2D camera: its state (position, zoom, rotation) at a time.
	camera2dValue, _, err := sb.CreateCamera2d(ctx, options.GeneratorCamera2dCreateOptions{})
	if err != nil {
		panic(err)
	}

	var camera2dInput osb.Camera2d

	camera2dInput.SetPosition(osb.Channel2d{Keys: []osb.ChannelKeyframe{
		{Time: 0, Value: []float64{0, 0}},
	}})

	camera2dInput.SetZoom(osb.Channel2d{Keys: []osb.ChannelKeyframe{
		{Time: 0, Value: []float64{1, 1}},
	}})

	camera2dInput.SetRotation(osb.Channel2d{Keys: []osb.ChannelKeyframe{
		{Time: 0, Value: []float64{0}},
	}})

	camera2dInput.SetAnchor(osb.Channel2d{Keys: []osb.ChannelKeyframe{
		{Time: 0, Value: []float64{0, 0}},
	}})

	camera2dClient := osbClientRuntime.NewCamera2dWithValue(camera2dInput)
	defer camera2dClient.Close()
	camera2dState, _, err := camera2dClient.StateAt(ctx, options.Camera2dStateOptions{Time: 0})
	if err != nil {
		panic(err)
	}

	// A 3D camera projects world points to the screen and reports depth and fade at a time.
	camera3dValue, _, err := sb.CreateCamera3d(ctx, options.GeneratorCamera3dCreateOptions{})
	if err != nil {
		panic(err)
	}

	camera3dState, _, err := camera3dValue.StateAt(ctx, options.Camera3dStateOptions{Time: 0})
	if err != nil {
		panic(err)
	}

	screen, _, err := camera3dValue.ToScreenSpace(ctx, options.Camera3dToScreenSpaceOptions{
		Camera:    *camera3dState,
		Point:     osb.Vector3{X: 0, Y: 0, Z: 0},
		Transform: *camera3dState.ViewProjection,
	})

	if err != nil {
		panic(err)
	}

	linearZ, _, err := camera3dValue.LinearizeZ(ctx, options.Camera3dLinearizeZOptions{
		Camera: *camera3dState,
		Z:      0.5,
	})

	if err != nil {
		panic(err)
	}

	cameraOpacity, _, err := camera3dValue.OpacityAt(ctx, options.Camera3dTimeOptions{Time: 0})
	if err != nil {
		panic(err)
	}

	helpers.Print(map[string]any{
		"camera2d": map[string]any{
			"created": camera2dValue.Value() != nil,
			"state":   camera2dState,
		},

		"camera3d": map[string]any{
			"created":       camera3dValue.Value() != nil,
			"screen":        screen,
			"linearZ":       linearZ,
			"cameraOpacity": cameraOpacity,
		},
	})
}
