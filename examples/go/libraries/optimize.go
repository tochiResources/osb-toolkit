//go:build ignore

// Optimize library: storyboard/beatmap optimization, export and live-model export.
//
// Run from examples/go:
//   go run ./libraries/optimize.go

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

	var optimizeOptions osbtk.OptimizeOptionsInput
	optimizeOptions.SetDeduplicate(true)
	optimizeOptions.SetRemoveRedundant(false)
	optimizeOptions.SetMergeAdjacent(false)
	optimizeOptions.SetFlattenLoops(false)
	optimizeOptions.SetFlattenTriggers(false)
	optimizeOptions.SetDeduplicateSprites(false)
	optimizeOptions.SetSortSprites(false)

	var precisionSettings osbtk.ExportSettingsInput
	precisionSettings.SetNumberPrecision(3)
	var floatSettings osbtk.ExportSettingsInput
	floatSettings.SetUseFloatForMove(true)

	optimizedOsb, _, err := client.Optimize.OptimizeOsb(ctx, options.OptimizeOptions{
		Text:    shared.OSB,
		Options: optimizeOptions,
	})
	if err != nil {
		panic(err)
	}
	optimizedOsu, _, err := client.Optimize.OptimizeOsu(ctx, options.OptimizeOsuOptions{Text: shared.OSU})
	if err != nil {
		panic(err)
	}
	exportedOsb, _, err := client.Optimize.ExportOsb(ctx, options.ExportOsbOptions{
		Text:           shared.OSB,
		ExportSettings: &precisionSettings,
	})
	if err != nil {
		panic(err)
	}
	emptyStoryboard := osbtk.Storyboard{Layers: []osbtk.StoryboardLayer{}}
	exportedStoryboard, _, err := client.Optimize.ExportStoryboard(ctx, options.ExportStoryboardOptions{
		Storyboard:     emptyStoryboard,
		ExportSettings: &floatSettings,
	})
	if err != nil {
		panic(err)
	}
	optimizedStoryboard, _, err := client.Optimize.OptimizeStoryboard(ctx, options.OptimizeStoryboardOptions{
		Storyboard:     emptyStoryboard,
		Options:        optimizeOptions,
		ExportSettings: &precisionSettings,
	})
	if err != nil {
		panic(err)
	}

	shared.Print(map[string]any{
		"osb":                 len(optimizedOsb.Osb),
		"osu":                 len(optimizedOsu.Text),
		"exportedOsb":         len(exportedOsb),
		"exportedStoryboard":  len(exportedStoryboard),
		"optimizedStoryboard": len(optimizedStoryboard.Osb),
	})
}
