//go:build ignore

// Optimize library: storyboard/beatmap optimization, export and live-model export.
//
// Run from examples/go:
//   go run ./libraries/optimize.go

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

	var optimizeOptions osb.OptimizeOptions
	optimizeOptions.SetDeduplicate(true)
	optimizeOptions.SetRemoveRedundant(false)
	optimizeOptions.SetMergeAdjacent(false)
	optimizeOptions.SetFlattenLoops(false)
	optimizeOptions.SetFlattenTriggers(false)
	optimizeOptions.SetDeduplicateSprites(false)
	optimizeOptions.SetSortSprites(false)

	var precisionSettings osb.ExportSettings
	precisionSettings.SetNumberPrecision(3)
	var floatSettings osb.ExportSettings
	floatSettings.SetUseFloatForMove(true)

	// Each flag turns on one optimization pass; the rest stay off for this example.
	optimizedOsb, _, err := client.Optimize.OptimizeOsb(ctx, options.OptimizeRequestOptions{
		Text:    helpers.OSB,
		Options: optimizeOptions,
	})

	if err != nil {
		panic(err)
	}

	optimizedOsu, _, err := client.Optimize.OptimizeOsu(ctx, options.OptimizeOsuOptions{
		Text: helpers.OSU,
	})

	if err != nil {
		panic(err)
	}

	exportedOsb, _, err := client.IO.ExportOsb(ctx, options.ExportOsbOptions{
		Text:           helpers.OSB,
		ExportSettings: &precisionSettings,
	})

	if err != nil {
		panic(err)
	}

	emptyStoryboard := osb.Storyboard{Layers: []osb.StoryboardLayer{}}

	exportedStoryboard, _, err := client.IO.ExportStoryboard(ctx, options.ExportStoryboardOptions{
		Storyboard:     emptyStoryboard,
		ExportSettings: &floatSettings,
	})

	if err != nil {
		panic(err)
	}

	// `optimizeStoryboard` optimizes a storyboard object and writes it as `.osb` text.
	optimizedStoryboard, _, err := client.Optimize.OptimizeStoryboard(
		ctx,
		options.OptimizeStoryboardOptions{
			Storyboard:     emptyStoryboard,
			Options:        optimizeOptions,
			ExportSettings: &precisionSettings,
		},
	)

	if err != nil {
		panic(err)
	}

	helpers.Print(map[string]any{
		"osb":                 len(optimizedOsb.Osb),
		"osu":                 len(optimizedOsu.Text),
		"exportedOsb":         len(exportedOsb),
		"exportedStoryboard":  len(exportedStoryboard),
		"optimizedStoryboard": len(optimizedStoryboard.Osb),
	})
}
