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

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	easy, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{
		Text: strings.ReplaceAll(helpers.OSU, "Version:Normal", "Version:Easy"),
	})

	if err != nil {
		panic(err)
	}

	hard, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{
		Text: strings.Replace(
			strings.ReplaceAll(helpers.OSU, "Version:Normal", "Version:Hard"),
			"0,500,4", "0,400,4", 1,
		),
	})

	if err != nil {
		panic(err)
	}

	timeline, _, err := client.TimelineContext.Create(ctx, options.TimelineContextCreateOptions{
		Name:      helpers.Ptr("runtime-timeline"),
		StartTime: helpers.Ptr(0.0),
		EndTime:   helpers.Ptr(4000.0),
	})

	if err != nil {
		panic(err)
	}

	// Assign a mapset to the timeline and select the difficulty its queries read.
	timeline, _, err = client.TimelineContext.AssignMapset(ctx, options.TimelineContextAssignMapsetOptions{
		Timeline: *timeline,
		Mapset: osb.Mapset{
			Name:     "demo-mapset",
			Beatmaps: []osb.Beatmap{*easy, *hard},
		},

		Select: helpers.Ptr(true),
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

	active, _, err := client.TimelineContext.ActiveBeatmap(ctx, options.TimelineContextOptions{
		Timeline: *timeline,
	})

	if err != nil {
		panic(err)
	}

	info, _, err := client.TimelineContext.ContextInfo(ctx, options.TimelineContextTimeOptions{
		Timeline: *timeline,
		Time:     helpers.Ptr(1000.0),
	})

	if err != nil {
		panic(err)
	}

	sceneClient := osbClientRuntime.NewScene2d()
	defer sceneClient.Close()
	rootName := "root"
	root, _, err := sceneClient.CreateNode(ctx, options.Node2dCreateOptions{Name: &rootName})
	if err != nil {
		panic(err)
	}

	layer2d, _, err := sceneClient.GetLayer2d(ctx, options.LayerHandleOptions{
		Name: helpers.Ptr("main"),
	})

	if err != nil {
		panic(err)
	}

	sprite, _, err := layer2d.CreateSprite(ctx, options.Layer2dSpriteCreateOptions{
		TexturePath: "sb/dot.png",
		Name:        helpers.Ptr("dot"),
		Origin:      helpers.Ptr(osb.OSBORIGIN_CENTRE),
	})

	if err != nil {
		panic(err)
	}

	spriteModel := helpers.AsModel[osb.Node2d](sprite.Value())
	rootObject := osbClientRuntime.NewObject2dWithValue(helpers.AsModel[osb.Object2d](root.Value()))
	defer rootObject.Close()

	withChild, _, err := rootObject.AddChild(ctx, options.Object2dAddChildOptions{
		Child: osb.Node2dAsNode2dChild(&spriteModel),
	})

	if err != nil {
		panic(err)
	}

	rootModel := helpers.AsModel[osb.Node2d](withChild.Value())
	sceneName := "timeline-scene"
	var sceneInput osb.Scene2d
	sceneInput.SetName(sceneName)
	sceneInput.Root = &rootModel
	var timelineScene osb.Scene
	timelineScene.SetScene2d(sceneInput)

	// Timelines host scenes, and worlds host timelines.
	timeline, _, err = client.TimelineContext.AddScene(ctx, options.TimelineContextAddSceneOptions{
		Timeline: *timeline,
		Scene:    timelineScene,
	})

	if err != nil {
		panic(err)
	}

	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		panic(err)
	}

	defer sb.Close()

	world, _, err := sb.CreateWorld(ctx, options.WorldCreateOptions{
		Name: helpers.Ptr("timeline-world"),
	})

	if err != nil {
		panic(err)
	}

	withTimeline, _, err := world.AddTimeline(ctx, options.WorldAddTimelineOptions{
		Timeline: *timeline,
	})

	if err != nil {
		panic(err)
	}

	activeTimeline, _, err := withTimeline.ActiveTimeline(ctx, options.WorldTimeOptions{
		Time: helpers.Ptr(1000.0),
	})

	if err != nil {
		panic(err)
	}

	// Generate the world, then reduce the generated commands.
	baked, _, err := withTimeline.Generate(ctx, options.WorldGenerateOptions{
		Options: &osb.BakeOptions{
			StartTime: *osb.NewNullableFloat64(helpers.Ptr(0.0)),
			EndTime:   *osb.NewNullableFloat64(helpers.Ptr(0.0)),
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

	helpers.Print(map[string]any{
		"timeline":      timeline.Name,
		"mapset":        info.GetActiveMapset(),
		"difficulty":    info.GetActiveDifficulty(),
		"activeBeatmap": activeBeatmapValue.GetVersion(),
		"bpm":           info.GetBpm(),
		"activeTimeline": map[string]any{
			"found": activeTimeline.GetFound(),
			"name":  activeTimeline.GetName(),
		},

		"sprites": sprites,
	})
}
