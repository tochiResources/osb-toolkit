//go:build ignore

// Runtime timeline context: mapset assignment, difficulty selection,
// timeline-hosted scenes and world baking.
//
// Run from examples/go:
//   go run ./runtime/timeline_context.go

package main

import (
	"context"
	"strings"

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
		Name:      shared.Ptr("runtime-timeline"),
		StartTime: shared.Ptr(0.0),
		EndTime:   shared.Ptr(4000.0),
	})
	if err != nil {
		panic(err)
	}
	timeline, _, err = client.TimelineContext.AssignMapset(ctx, options.TimelineContextAssignMapsetOptions{
		Timeline: *timeline,
		Mapset: osbtk.Mapset{
			Name:     "demo-mapset",
			Beatmaps: []osbtk.Beatmap{*easy, *hard},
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
	active, _, err := client.TimelineContext.ActiveBeatmap(ctx, options.TimelineContextOptions{Timeline: *timeline})
	if err != nil {
		panic(err)
	}
	info, _, err := client.TimelineContext.ContextInfo(ctx, options.TimelineContextTimeOptions{
		Timeline: *timeline,
		Time:     shared.Ptr(1000.0),
	})
	if err != nil {
		panic(err)
	}

	sprite, _, err := client.Scene2d.CreateSprite(ctx, options.Sprite2dCreateOptions{
		TexturePath: "sb/dot.png",
		Name:        shared.Ptr("dot"),
		Origin:      shared.Ptr(osbtk.OSBORIGIN_CENTRE),
	})
	if err != nil {
		panic(err)
	}
	sceneName := "timeline-scene"
	var sceneInput osbtk.Scene2d
	sceneInput.SetName(sceneName)
	scene, _, err := client.Scene2d.AddChild(ctx, options.Scene2dAddChildOptions{
		Child: osbtk.Node2dAsNode2dChild(sprite),
		Scene: sceneInput,
	})
	if err != nil {
		panic(err)
	}
	var timelineScene osbtk.Scene
	timelineScene.SetScene2d(*scene)
	timeline, _, err = client.TimelineContext.AddScene(ctx, options.TimelineContextAddSceneOptions{
		Timeline: *timeline,
		Scene:    timelineScene,
	})
	if err != nil {
		panic(err)
	}

	world, _, err := client.World.Create(ctx, options.WorldCreateOptions{Name: shared.Ptr("timeline-world")})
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
	activeTimeline, _, err := client.World.ActiveTimeline(ctx, options.WorldTimeOptions{
		World: *world,
		Time:  shared.Ptr(1000.0),
	})
	if err != nil {
		panic(err)
	}
	baked, _, err := client.World.Generate(ctx, options.WorldGenerateOptions{
		World: *world,
		Options: &osbtk.BakeOptions{
			StartTime: *osbtk.NewNullableFloat64(shared.Ptr(0.0)),
			EndTime:   *osbtk.NewNullableFloat64(shared.Ptr(0.0)),
		},
	})
	if err != nil {
		panic(err)
	}

	activeBeatmapValue := active.GetBeatmap()
	sprites := 0
	for _, layer := range baked.Layers {
		sprites += len(layer.Sprites)
	}
	shared.Print(map[string]any{
		"timeline":       timeline.Name,
		"mapset":         info.GetActiveMapset(),
		"difficulty":     info.GetActiveDifficulty(),
		"activeBeatmap":  activeBeatmapValue.GetVersion(),
		"bpm":            info.GetBpm(),
		"activeTimeline": map[string]any{"found": activeTimeline.GetFound(), "name": activeTimeline.GetName()},
		"sprites":        sprites,
	})
}
