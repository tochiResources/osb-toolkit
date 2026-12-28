//go:build ignore

// Full storyboard pipeline: recreates the "Angelic layer (Kurubukko Remix)"
// storyboard by [tochiii](https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the Go SDK, then
// diagnoses it, optimizes/exports the `.osb`, parses the result and writes it
// through the host filesystem.
//
// Run from examples/go:
//   go run ./storyboard/full_pipeline.go

package main

import (
	"context"
	"os"
	"path/filepath"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/examples/go/storyboard"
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

	storyboardModel, err := storyboard.BuildAngelicLayer(ctx, client)
	if err != nil {
		panic(err)
	}

	report, _, err := client.Diagnostics.DiagnoseStoryboard(ctx, options.DiagnoseStoryboardOptions{
		Storyboard: storyboardModel,
	})

	if err != nil {
		panic(err)
	}

	exportSettings := osb.NewExportSettings()
	exportSettings.SetUseFloatForTime(false)
	exportSettings.SetNumberPrecision(4)

	exported, _, err := client.Optimize.OptimizeStoryboard(ctx, options.OptimizeStoryboardOptions{
		Storyboard:     storyboardModel,
		Options:        osb.OptimizeOptions{},
		ExportSettings: exportSettings,
	})

	if err != nil {
		panic(err)
	}

	parsed, _, err := client.Parsing.ParseOsb(ctx, options.TextRequestOptions{
		Text: exported.GetOsb(),
	})

	if err != nil {
		panic(err)
	}

	rootDir := helpers.CreateTempRoot("full-pipeline")
	defer helpers.RemoveDirAll(rootDir)
	outputPath := filepath.Join(rootDir, "2301567.osb")

	if err := os.WriteFile(outputPath, []byte(exported.GetOsb()), 0o644); err != nil {
		panic(err)
	}

	stat, err := os.Stat(outputPath)
	if err != nil {
		panic(err)
	}

	stats := exported.GetStats()
	sprites := 0

	for _, layer := range storyboardModel.Layers {
		sprites += len(layer.Sprites)
	}

	helpers.Print(map[string]any{
		"layers":        len(storyboardModel.Layers),
		"sprites":       sprites,
		"parsedSprites": parsed.GetSpriteCount(),
		"diagnostics": map[string]any{
			"errors":   report.GetErrorCount(),
			"warnings": report.GetWarningCount(),
		},

		"commandsBefore": stats.GetCommandsBefore(),
		"commandsAfter":  stats.GetCommandsAfter(),
		"bytes":          stat.Size(),
	})
}
