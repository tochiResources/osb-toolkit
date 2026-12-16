//go:build ignore

// End-to-end storyboard pipeline: beatmap parsing -> timeline context ->
// scene graph -> world bake -> diagnostics -> optimized `.osb` export ->
// parser round-trip -> host file output.
//
// Run from examples/go:
//   go run ./storyboard/full_pipeline.go

package main

import (
	"context"
	"os"
	"path/filepath"
	"strings"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	easy, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{
		Text: strings.ReplaceAll(shared.OSU, "Version:Normal", "Version:Easy"),
	})
	if err != nil {
		panic(err)
	}
	hard, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{
		Text: strings.Replace(
			strings.ReplaceAll(shared.OSU, "Version:Normal", "Version:Hard"),
			"0,500,4", "0,400,4", 1,
		),
	})
	if err != nil {
		panic(err)
	}

	timeline, _, err := client.TimelineContext.Create(ctx, options.TimelineContextCreateOptions{
		Name:      shared.Ptr("full-pipeline"),
		StartTime: shared.Ptr(0.0),
		EndTime:   shared.Ptr(1000.0),
	})
	if err != nil {
		panic(err)
	}
	timeline, _, err = client.TimelineContext.AssignMapset(ctx, options.TimelineContextAssignMapsetOptions{
		Timeline: *timeline,
		Mapset: osb.Mapset{
			Name:     "pipeline-mapset",
			Beatmaps: []osb.Beatmap{*easy, *hard},
		},
		Select: shared.Ptr(true),
	})
	if err != nil {
		panic(err)
	}
	timeline, _, err = client.TimelineContext.SelectDifficulty(ctx, options.TimelineContextSelectDifficultyOptions{
		Timeline:   *timeline,
		Difficulty: "Hard",
	})
	if err != nil {
		panic(err)
	}
	activeBeatmap, _, err := client.TimelineContext.ActiveBeatmap(ctx, options.TimelineContextOptions{Timeline: *timeline})
	if err != nil {
		panic(err)
	}
	info, _, err := client.TimelineContext.ContextInfo(ctx, options.TimelineContextTimeOptions{
		Timeline: *timeline,
		Time:     shared.Ptr(500.0),
	})
	if err != nil {
		panic(err)
	}

	root, _, err := client.Scene2d.CreateNode(ctx, options.Scene2dCreateNodeOptions{
		Name:  shared.Ptr("root"),
		Layer: shared.Ptr(osb.OSBLAYER_FOREGROUND),
	})
	if err != nil {
		panic(err)
	}
	backdrop, _, err := client.Scene2d.CreateSprite(ctx, options.Sprite2dCreateOptions{
		TexturePath: "sb/bg.png",
		Name:        shared.Ptr("backdrop"),
		Origin:      shared.Ptr(osb.OSBORIGIN_CENTRE),
	})
	if err != nil {
		panic(err)
	}
	backdropTransform := osb.Transform2d{
		Position: *osb.NewNullableChannel2d(&osb.Channel2d{Keys: []osb.ChannelKeyframe{
			{Time: 0, Value: []float64{427, 240}},
			{Time: 1000, Value: []float64{427, 230}},
		}}),
		Scale: *osb.NewNullableChannel2d(&osb.Channel2d{Keys: []osb.ChannelKeyframe{
			{Time: 0, Value: []float64{1.05, 1.05}},
			{Time: 1000, Value: []float64{1, 1}},
		}}),
		Opacity: *osb.NewNullableChannel2d(&osb.Channel2d{Keys: []osb.ChannelKeyframe{
			{Time: 0, Value: []float64{1}},
		}}),
	}
	backdrop.SetTransform(backdropTransform)

	title, _, err := client.Scene2d.CreateSprite(ctx, options.Sprite2dCreateOptions{
		TexturePath: "sb/title.png",
		Name:        shared.Ptr("title"),
		Origin:      shared.Ptr(osb.OSBORIGIN_CENTRE),
	})
	if err != nil {
		panic(err)
	}
	title.SetTransform(osb.Transform2d{
		Position: *osb.NewNullableChannel2d(&osb.Channel2d{Keys: []osb.ChannelKeyframe{
			{Time: 0, Value: []float64{427, 220}},
		}}),
		Opacity: *osb.NewNullableChannel2d(&osb.Channel2d{Keys: []osb.ChannelKeyframe{
			{Time: 0, Value: []float64{0}},
			{Time: 500, Value: []float64{1}},
		}}),
	})

	var sceneInput osb.Scene2d
	sceneInput.Root = root
	scene, _, err := client.Scene2d.AddChildren(ctx, options.Scene2dAddChildrenOptions{
		Children: []osb.Node2dChild{
			osb.Node2dAsNode2dChild(backdrop),
			osb.Node2dAsNode2dChild(title),
		},
		Scene: sceneInput,
	})
	if err != nil {
		panic(err)
	}
	var timelineScene osb.Scene
	timelineScene.SetScene2d(*scene)
	timeline, _, err = client.TimelineContext.AddScene(ctx, options.TimelineContextAddSceneOptions{
		Timeline: *timeline,
		Scene:    timelineScene,
	})
	if err != nil {
		panic(err)
	}

	world, _, err := client.World.Create(ctx, options.WorldCreateOptions{Name: shared.Ptr("pipeline-world")})
	if err != nil {
		panic(err)
	}
	world, _, err = client.World.AddTimeline(ctx, options.WorldAddTimelineOptions{
		World:    *world,
		Timeline: *timeline,
	})
	if err != nil {
		panic(err)
	}
	bakeOptions := osb.NewBakeOptions()
	bakeOptions.SetStartTime(0)
	bakeOptions.SetEndTime(1000)
	storyboard, _, err := client.World.Generate(ctx, options.WorldGenerateOptions{
		World:   *world,
		Options: bakeOptions,
	})
	if err != nil {
		panic(err)
	}
	report, _, err := client.Diagnostics.DiagnoseStoryboard(ctx, options.DiagnoseStoryboardOptions{
		Storyboard: *storyboard,
	})
	if err != nil {
		panic(err)
	}
	exportSettings := osb.NewExportSettings()
	exportSettings.SetUseFloatForTime(false)
	exportSettings.SetNumberPrecision(3)
	exported, _, err := client.Optimize.OptimizeStoryboard(ctx, options.OptimizeStoryboardOptions{
		Storyboard:     *storyboard,
		Options:        osb.OptimizeOptions{},
		ExportSettings: exportSettings,
	})
	if err != nil {
		panic(err)
	}
	parsed, _, err := client.Parsing.ParseOsb(ctx, options.TextRequestOptions{Text: exported.GetOsb()})
	if err != nil {
		panic(err)
	}

	rootDir := shared.CreateTempRoot("full-pipeline")
	defer shared.RemoveDirAll(rootDir)
	outputPath := filepath.Join(rootDir, "full-pipeline.osb")
	if err := os.WriteFile(outputPath, []byte(exported.GetOsb()), 0o644); err != nil {
		panic(err)
	}
	stat, err := os.Stat(outputPath)
	if err != nil {
		panic(err)
	}
	activeBeatmapValue := activeBeatmap.GetBeatmap()
	stats := exported.GetStats()
	sprites := 0
	for _, layer := range storyboard.Layers {
		sprites += len(layer.Sprites)
	}
	shared.Print(map[string]any{
		"difficulty":     info.GetActiveDifficulty(),
		"activeBeatmap":  activeBeatmapValue.GetVersion(),
		"bpm":            info.GetBpm(),
		"layers":         len(storyboard.Layers),
		"sprites":        sprites,
		"parsedSprites":  parsed.GetSpriteCount(),
		"diagnostics":    map[string]any{"errors": report.GetErrorCount(), "warnings": report.GetWarningCount()},
		"commandsBefore": stats.GetCommandsBefore(),
		"commandsAfter":  stats.GetCommandsAfter(),
		"bytes":          stat.Size(),
	})
}
