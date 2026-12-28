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

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()

	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {
		client, err := clientkit.New()
		if err != nil {
			panic(err)
		}

		// The background sprite fades in and slowly zooms and drifts.
		background, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{
			Name: helpers.Ptr("Background"),
		})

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

		if _, err := backdrop.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 0,
			EndTime:   800,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := backdrop.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_SCALE,
			StartTime: 0,
			EndTime:   4000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_SINE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1.05,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1.0,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := backdrop.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_MOVE,
			StartTime: 0,
			EndTime:   4000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD),
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 320, Y: 245},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 320, Y: 235},
			}},
		}); err != nil {
			panic(err)
		}

		// The title pops in on the foreground layer.
		foreground, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{
			Name: helpers.Ptr("Foreground"),
		})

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

		if _, err := title.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 500,
			EndTime:   1200,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_BACK),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := title.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_SCALE_VEC,
			StartTime: 0,
			EndTime:   0,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 0.8, Y: 0.8},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 0.8, Y: 0.8},
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := title.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_ANCHOR,
			StartTime: 500,
			EndTime:   1200,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD),
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 0, Y: 0},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 12, Y: 6},
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := title.StartLoopGroup(ctx, options.StartLoopGroupOptions{
			StartTime: 1500,
			Count:     3,
		}); err != nil {
			panic(err)
		}

		if _, err := title.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 0,
			EndTime:   250,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_QUAD),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0.35,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := title.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 250,
			EndTime:   500,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_IN_QUAD),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0.35,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := title.EndGroup(ctx); err != nil {
			panic(err)
		}

		if _, err := title.StartTriggerGroup(ctx, options.StartTriggerGroupOptions{
			Name: "Passing", StartTime: 2500, EndTime: 3200, Group: 1,
		}); err != nil {
			panic(err)
		}

		if _, err := title.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 0,
			EndTime:   150,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := title.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 150,
			EndTime:   300,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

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

		if _, err := particleRuntime.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_MOVE,
			StartTime: 0,
			EndTime:   3000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_OUT_EXPO),
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 160, Y: 320},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 500, Y: 120},
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := particleRuntime.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_SCALE,
			StartTime: 0,
			EndTime:   3000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_IN_QUAD),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := particleRuntime.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_ADDITIVE,
			StartTime: 0,
			EndTime:   3000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, _, err := foreground.CreateSample(ctx, options.CreateSampleOptions{
			Path: "audio/hit.wav", Time: 2500, Volume: helpers.Ptr(80.0),
		}); err != nil {
			panic(err)
		}

		group, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: helpers.Ptr("Group")})
		if err != nil {
			panic(err)
		}

		child, _, err := group.CreateGroup(ctx)
		if err != nil {
			panic(err)
		}

		if _, err := child.Command(ctx, options.GroupCommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_ROTATE,
			StartTime: 0,
			EndTime:   1500,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0.35,
			}},
		}); err != nil {
			panic(err)
		}

		if _, err := child.ReverseDepth(ctx, options.GroupReverseDepthOptions{
			Value: true,
		}); err != nil {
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

		if _, err := accent.Command(ctx, options.CommandOptions{
			Kind: osb.COMMANDREQUESTKIND_MOVE, StartTime: 0, EndTime: 1500,
			Start: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 320, Y: 360},
			}},

			End: &osb.CommandValue{CommandValueVector2: &osb.CommandValueVector2{
				Kind:  "vector2",
				Value: osb.Vector2{X: 320, Y: 300},
			}},

			Easing: osb.CubicBezierEasingValue(0.42, 0, 0.58, 1),
		}); err != nil {
			panic(err)
		}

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

		parsed, _, err := client.Parsing.ParseOsb(ctx, options.TextRequestOptions{
			Text: optimized.Osb,
		})

		if err != nil {
			panic(err)
		}

		beatmap, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{
			Text: helpers.OSU,
		})

		if err != nil {
			panic(err)
		}

		loaded, _, err := sb.LoadBeatmap(ctx, options.TextRequestOptions{Text: helpers.OSU})
		if err != nil {
			panic(err)
		}

		beatmapCount, _, err := sb.BeatmapCount(ctx)
		if err != nil {
			panic(err)
		}

		root := helpers.CreateTempRoot("simple-storyboard")
		defer helpers.RemoveDirAll(root)
		outputPath := filepath.Join(root, "output.osb")

		if err := helpers.WriteText(outputPath, optimized.Osb); err != nil {
			panic(err)
		}

		fileInfo, err := os.Stat(outputPath)
		if err != nil {
			panic(err)
		}

		helpers.Print(map[string]any{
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
