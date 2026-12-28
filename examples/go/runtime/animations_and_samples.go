//go:build ignore

// Typed Animation and Sample handles: helpers, metadata and class guards.
//
// Run from examples/go:
//   go run ./runtime/animations_and_samples.go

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

	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {
		foreground, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{
			Name: helpers.Ptr("Foreground"),
		})

		if err != nil {
			panic(err)
		}

		// An animation is a sprite that cycles through numbered frame files (`frame0.png`,
		// `frame1.png`, ...).
		animation, _, err := foreground.CreateAnimation(ctx, options.CreateAnimationOptions{
			Path:       "sb/frame.png",
			Frames:     4,
			FrameDelay: 50,
			LoopType:   osb.OSBLOOPTYPE_LOOP_FOREVER,
			Origin:     osb.OSBORIGIN_CENTRE,
			Position:   osb.Vector2{X: 100, Y: 100},
		})

		if err != nil {
			panic(err)
		}

		// Query the animation: when it ends, which frame and texture show at a time, and its loop
		// length.
		animationEnd, _, err := animation.EndTime(ctx)
		if err != nil {
			panic(err)
		}

		animationFrame, _, err := animation.FrameAt(ctx, options.SpriteTimeOptions{Time: 100})
		if err != nil {
			panic(err)
		}

		animationInfo, _, err := animation.Info(ctx)
		if err != nil {
			panic(err)
		}

		loopDuration, _, err := animation.LoopDuration(ctx)
		if err != nil {
			panic(err)
		}

		texturePath, _, err := animation.TexturePathAt(ctx, options.SpriteTimeOptions{Time: 100})
		if err != nil {
			panic(err)
		}

		// A sample plays an audio file at a time and volume.
		sample, _, err := foreground.CreateSample(ctx, options.CreateSampleOptions{
			Path:   "audio/hit.wav",
			Time:   500,
			Volume: helpers.Ptr(80.0),
		})

		if err != nil {
			panic(err)
		}

		sampleInfo, _, err := sample.Info(ctx)
		if err != nil {
			panic(err)
		}

		if _, err := sample.SetExclude(ctx, options.SampleExcludeOptions{
			Exclude: false,
		}); err != nil {
			panic(err)
		}

		var exportSettings osb.ExportSettings
		exportSettings.SetNumberPrecision(2)

		sampleLine, _, err := sample.WriteOsb(ctx, options.SampleWriteOsbOptions{
			ExportSettings: &exportSettings,
		})

		if err != nil {
			panic(err)
		}

		sample2, _, err := sample.Create(ctx, options.CreateSampleOptions{
			Path:   "audio/hit.wav",
			Time:   750,
			Volume: helpers.Ptr(70.0),
			Layer:  helpers.Ptr("Foreground"),
		})

		if err != nil {
			panic(err)
		}

		helpers.Print(map[string]any{
			"animation": map[string]any{
				"end":          animationEnd,
				"frame":        animationFrame.Frame,
				"info":         animationInfo.Name,
				"loopDuration": loopDuration,
				"texturePath":  texturePath,
			},

			"sample": map[string]any{"info": sampleInfo.Path, "line": sampleLine},
			"guards": []bool{
				osbClientRuntime.IsAnimation(animation),
				osbClientRuntime.IsSample(sample),
				osbClientRuntime.IsSprite(animation),
				osbClientRuntime.IsSample(sample2),
			},
		})

		return nil
	})

	if err != nil {
		panic(err)
	}
}
