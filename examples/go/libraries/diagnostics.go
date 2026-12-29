//go:build ignore

// Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.
//
// Run from examples/go:
//   go run ./libraries/diagnostics.go

package main

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	beatmap, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{Text: helpers.OSU})
	if err != nil {
		panic(err)
	}

	// Diagnostics check text or parsed objects and return warnings and errors, such as missing
	// files or commands that never show.
	osuReport, _, err := client.Diagnostics.DiagnoseOsu(ctx, options.TextRequestOptions{
		Text: helpers.OSU,
	})

	if err != nil {
		panic(err)
	}

	osbReport, _, err := client.Diagnostics.DiagnoseOsb(ctx, options.TextRequestOptions{
		Text: helpers.OSB,
	})

	if err != nil {
		panic(err)
	}

	beatmapReport, _, err := client.Diagnostics.DiagnoseBeatmap(ctx, options.DiagnoseBeatmapOptions{
		Beatmap: *beatmap,
	})

	if err != nil {
		panic(err)
	}

	storyboardReport, _, err := client.Diagnostics.DiagnoseStoryboard(
		ctx,
		options.DiagnoseStoryboardOptions{Storyboard: osb.Storyboard{Layers: []osb.StoryboardLayer{}}},
	)

	if err != nil {
		panic(err)
	}

	helpers.Print(map[string]any{
		"osu":        osuReport,
		"osb":        osbReport,
		"beatmap":    beatmapReport,
		"storyboard": storyboardReport,
	})
}
