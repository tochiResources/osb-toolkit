//go:build ignore

// A minimal, runnable storyboard authored entirely through the osbClient Go
// runtime client. No texture/audio files are required to author the model; the
// storyboard is read back, exported to `.osb` text, diagnosed, and round-tripped
// through the parser.
//
// Run from examples/go:
//   go run ./storyboard/simple_storyboard.go

package main

import (
	"context"
	"os"
	"path/filepath"

	"github.com/tochiResources/osb-toolkit/bindings/go/osb"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/bindings/go/osb/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {

		client, err := clientkit.New()
		if err != nil {
			panic(err)
		}

		command := func(sprite *osbClientRuntime.Sprite, opts options.CommandOptions) {
			if _, err := sprite.Command(ctx, opts); err != nil {
				panic(err)
			}
		}

		background, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Background")})
		if err != nil {
			panic(err)
		}
		backdrop, _, err := background.CreateSprite(ctx, options.CreateSpriteOptions{
			Path:     "sb/bg.png",
			Origin:   osb.OSBORIGIN_CENTRE,
			Position: &osb.Vector2{X: 320, Y: 240},
		})
		if err != nil {
			panic(err)
		}
		command(backdrop, options.CommandOptions{
			Kind: "fade", StartTime: 0, EndTime: 800, Easing: osb.EASING_OUT_QUAD,
			StartValue: shared.Ptr(shared.ScalarCommandValue(0)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(1)),
		})
		command(backdrop, options.CommandOptions{
			Kind: "scale", StartTime: 0, EndTime: 4000, Easing: osb.EASING_OUT_SINE,
			StartValue: shared.Ptr(shared.ScalarCommandValue(1.05)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(1.0)),
		})
		command(backdrop, options.CommandOptions{
			Kind: "move", StartTime: 0, EndTime: 4000, Easing: osb.EASING_OUT_QUAD,
			StartValue: shared.Ptr(shared.VectorCommandValue(320, 245)),
			EndValue:   shared.Ptr(shared.VectorCommandValue(320, 235)),
		})

		foreground, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Foreground")})
		if err != nil {
			panic(err)
		}
		title, _, err := foreground.CreateSprite(ctx, options.CreateSpriteOptions{
			Path:     "sb/title.png",
			Origin:   osb.OSBORIGIN_CENTRE,
			Position: &osb.Vector2{X: 320, Y: 220},
		})
		if err != nil {
			panic(err)
		}
		command(title, options.CommandOptions{
			Kind: "fade", StartTime: 500, EndTime: 1200, Easing: osb.EASING_OUT_BACK,
			StartValue: shared.Ptr(shared.ScalarCommandValue(0)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(1)),
		})
		command(title, options.CommandOptions{
			Kind: "scaleVec", StartTime: 0, EndTime: 0, Easing: osb.EASING_NONE,
			StartValue: shared.Ptr(shared.VectorCommandValue(0.8, 0.8)),
			EndValue:   shared.Ptr(shared.VectorCommandValue(0.8, 0.8)),
		})
		command(title, options.CommandOptions{
			Kind: "anchor", StartTime: 500, EndTime: 1200, Easing: osb.EASING_OUT_QUAD,
			StartValue: shared.Ptr(shared.VectorCommandValue(0, 0)),
			EndValue:   shared.Ptr(shared.VectorCommandValue(12, 6)),
		})

		if _, err := title.StartLoopGroup(ctx, options.StartLoopGroupOptions{StartTime: 1500, Count: 3}); err != nil {
			panic(err)
		}
		command(title, options.CommandOptions{
			Kind: "fade", StartTime: 0, EndTime: 250, Easing: osb.EASING_OUT_QUAD,
			StartValue: shared.Ptr(shared.ScalarCommandValue(1)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(0.35)),
		})
		command(title, options.CommandOptions{
			Kind: "fade", StartTime: 250, EndTime: 500, Easing: osb.EASING_IN_QUAD,
			StartValue: shared.Ptr(shared.ScalarCommandValue(0.35)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(1)),
		})
		if _, err := title.EndGroup(ctx); err != nil {
			panic(err)
		}

		if _, err := title.StartTriggerGroup(ctx, options.StartTriggerGroupOptions{
			Name: "Passing", StartTime: 2500, EndTime: 3200, Group: 1,
		}); err != nil {
			panic(err)
		}
		command(title, options.CommandOptions{
			Kind: "fade", StartTime: 0, EndTime: 150, Easing: osb.EASING_NONE,
			StartValue: shared.Ptr(shared.ScalarCommandValue(1)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(0)),
		})
		command(title, options.CommandOptions{
			Kind: "fade", StartTime: 150, EndTime: 300, Easing: osb.EASING_NONE,
			StartValue: shared.Ptr(shared.ScalarCommandValue(0)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(1)),
		})
		if _, err := title.EndGroup(ctx); err != nil {
			panic(err)
		}

		particle, _, err := foreground.CreateAnimation(ctx, options.CreateAnimationOptions{
			Path:       "sb/particle.png",
			Frames:     4,
			FrameDelay: 50,
			LoopType:   osb.OSBLOOPTYPE_LOOP_FOREVER,
			Origin:     osb.OSBORIGIN_CENTRE,
			Position:   osb.Vector2{X: 160, Y: 320},
		})
		if err != nil {
			panic(err)
		}
		particleInfo, _, err := particle.Info(ctx)
		if err != nil {
			panic(err)
		}
		particleRuntime := sb.Sprite(particleInfo.Layer, particleInfo.Sprite)
		command(particleRuntime, options.CommandOptions{
			Kind: "move", StartTime: 0, EndTime: 3000, Easing: osb.EASING_OUT_EXPO,
			StartValue: shared.Ptr(shared.VectorCommandValue(160, 320)),
			EndValue:   shared.Ptr(shared.VectorCommandValue(500, 120)),
		})
		command(particleRuntime, options.CommandOptions{
			Kind: "scale", StartTime: 0, EndTime: 3000, Easing: osb.EASING_IN_QUAD,
			StartValue: shared.Ptr(shared.ScalarCommandValue(1)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(0)),
		})
		command(particleRuntime, options.CommandOptions{
			Kind: "additive", StartTime: 0, EndTime: 3000, Easing: osb.EASING_NONE,
			StartValue: shared.Ptr(shared.ScalarCommandValue(1)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(1)),
		})
		if _, _, err := foreground.CreateSample(ctx, options.CreateSampleOptions{
			Path: "audio/hit.wav", Time: 2500, Volume: shared.Ptr(80.0),
		}); err != nil {
			panic(err)
		}

		group, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Group")})
		if err != nil {
			panic(err)
		}
		child, _, err := group.CreateGroup(ctx)
		if err != nil {
			panic(err)
		}
		if _, err := child.Command(ctx, options.GroupCommandOptions{
			Kind:       "rotate",
			StartTime:  0,
			EndTime:    1500,
			Easing:     osb.EASING_NONE,
			StartValue: shared.Ptr(shared.ScalarCommandValue(0)),
			EndValue:   shared.Ptr(shared.ScalarCommandValue(0.35)),
		}); err != nil {
			panic(err)
		}
		if _, err := child.ReverseDepth(ctx, options.GroupReverseDepthOptions{Value: true}); err != nil {
			panic(err)
		}
		if _, err := child.AddIndex(ctx, options.GroupAddIndexOptions{Index: 3}); err != nil {
			panic(err)
		}
		if _, err := child.AddIndex(ctx, options.GroupAddIndexOptions{Index: -1}); err != nil {
			panic(err)
		}
		accent, _, err := child.CreateSprite(ctx, options.CreateSpriteOptions{
			Path:     "sb/accent.png",
			Origin:   osb.OSBORIGIN_CENTRE,
			Position: &osb.Vector2{X: 320, Y: 360},
		})
		if err != nil {
			panic(err)
		}
		command(accent, options.CommandOptions{
			Kind: "move", StartTime: 0, EndTime: 1500, Easing: osb.EASING_NONE,
			StartValue:  shared.Ptr(shared.VectorCommandValue(320, 360)),
			EndValue:    shared.Ptr(shared.VectorCommandValue(320, 300)),
			CubicBezier: osb.NewCubicBezierEasing(0.42, 0, 0.58, 1),
		})

		storyboard, _, err := sb.Storyboard(ctx)
		if err != nil {
			panic(err)
		}
		spriteCount, _, err := sb.SpriteCount(ctx)
		if err != nil {
			panic(err)
		}
		report, _, err := client.Diagnostics.DiagnoseStoryboard(ctx, options.DiagnoseStoryboardOptions{
			Storyboard: *storyboard,
		})
		if err != nil {
			panic(err)
		}

		var exportSettings osb.ExportSettings
		exportSettings.SetUseFloatForTime(false)
		exportSettings.SetNumberPrecision(3)
		optimized, _, err := client.Optimize.OptimizeStoryboard(ctx, options.OptimizeStoryboardOptions{
			Storyboard:     *storyboard,
			Options:        osb.OptimizeOptions{},
			ExportSettings: &exportSettings,
		})
		if err != nil {
			panic(err)
		}
		parsed, _, err := client.Parsing.ParseOsb(ctx, options.TextRequestOptions{Text: optimized.Osb})
		if err != nil {
			panic(err)
		}

		beatmap, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{Text: shared.OSU})
		if err != nil {
			panic(err)
		}
		loaded, _, err := sb.LoadBeatmap(ctx, options.TextRequestOptions{Text: shared.OSU})
		if err != nil {
			panic(err)
		}
		beatmapCount, _, err := sb.BeatmapCount(ctx)
		if err != nil {
			panic(err)
		}

		root := shared.CreateTempRoot("simple-storyboard")
		defer shared.RemoveDirAll(root)
		outputPath := filepath.Join(root, "output.osb")
		if err := shared.WriteText(outputPath, optimized.Osb); err != nil {
			panic(err)
		}
		fileInfo, err := os.Stat(outputPath)
		if err != nil {
			panic(err)
		}

		shared.Print(map[string]any{
			"outputPath":       outputPath,
			"sprites":          spriteCount,
			"parsedSprites":    parsed.SpriteCount,
			"parsedBeatmap":    beatmap.AudioFilename,
			"loadedHitObjects": loaded.HitObjects,
			"beatmapCount":     beatmapCount,
			"diagnostics": map[string]any{
				"errors":   report.ErrorCount,
				"warnings": report.WarningCount,
			},
			"stats": optimized.Stats,
			"bytes": fileInfo.Size(),
		})
		return nil
	})
	if err != nil {
		panic(err)
	}
}
