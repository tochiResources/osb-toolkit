//go:build ignore

// Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.
//
// Run from examples/go:
//   go run ./libraries/diagnostics.go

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
	beatmap, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{Text: shared.OSU})
	if err != nil {
		panic(err)
	}
	osuReport, _, err := client.Diagnostics.DiagnoseOsu(ctx, options.TextRequestOptions{Text: shared.OSU})
	if err != nil {
		panic(err)
	}
	osbReport, _, err := client.Diagnostics.DiagnoseOsb(ctx, options.TextRequestOptions{Text: shared.OSB})
	if err != nil {
		panic(err)
	}
	beatmapReport, _, err := client.Diagnostics.DiagnoseBeatmap(ctx, options.DiagnoseBeatmapOptions{Beatmap: *beatmap})
	if err != nil {
		panic(err)
	}
	storyboardReport, _, err := client.Diagnostics.DiagnoseStoryboard(ctx, options.DiagnoseStoryboardOptions{Storyboard: osbtk.Storyboard{Layers: []osbtk.StoryboardLayer{}}})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"osu":        osuReport,
		"osb":        osbReport,
		"beatmap":    beatmapReport,
		"storyboard": storyboardReport,
	})
}
