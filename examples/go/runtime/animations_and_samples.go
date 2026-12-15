//go:build ignore

// Typed Animation and Sample handles: helpers, metadata and class guards.
//
// Run from examples/go:
//   go run ./runtime/animations_and_samples.go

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
	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {

		foreground, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Foreground")})
		if err != nil {
			panic(err)
		}

		animation, _, err := foreground.CreateAnimation(ctx, options.CreateAnimationOptions{
			Path:       "sb/frame.png",
			Frames:     4,
			FrameDelay: 50,
			LoopType:   osbtk.OSBLOOPTYPE_LOOP_FOREVER,
			Origin:     osbtk.OSBORIGIN_CENTRE,
			Position:   osbtk.Vector2{X: 100, Y: 100},
		})
		if err != nil {
			panic(err)
		}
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

		sample, _, err := foreground.CreateSample(ctx, options.CreateSampleOptions{
			Path:   "audio/hit.wav",
			Time:   500,
			Volume: shared.Ptr(80.0),
		})
		if err != nil {
			panic(err)
		}
		sampleInfo, _, err := sample.Info(ctx)
		if err != nil {
			panic(err)
		}
		if _, err := sample.SetExclude(ctx, options.SampleExcludeOptions{Exclude: false}); err != nil {
			panic(err)
		}
		var exportSettings osbtk.ExportSettingsInput
		exportSettings.SetNumberPrecision(2)
		sampleLine, _, err := sample.WriteOsb(ctx, options.SampleWriteOsbOptions{ExportSettings: &exportSettings})
		if err != nil {
			panic(err)
		}
		sample2, _, err := sample.Create(ctx, options.CreateSampleOptions{
			Path:   "audio/hit.wav",
			Time:   750,
			Volume: shared.Ptr(70.0),
			Layer:  shared.Ptr("Foreground"),
		})
		if err != nil {
			panic(err)
		}

		shared.Print(map[string]any{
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
