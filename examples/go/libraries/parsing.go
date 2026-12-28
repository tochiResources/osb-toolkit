//go:build ignore

// Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives.
//
// Run from examples/go:
//   go run ./libraries/parsing.go

package main

import (
	"context"
	"os"
	"path/filepath"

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

	root := helpers.CreateTempRoot("libraries-parsing")
	defer helpers.RemoveDirAll(root)
	osuPath := filepath.Join(root, "map.osu")

	if err := helpers.WriteText(osuPath, helpers.OSU); err != nil {
		panic(err)
	}

	oszPath := filepath.Join(root, "map.osz")
	oszDir := filepath.Join(root, "osz")

	if err := os.MkdirAll(oszDir, 0o755); err != nil {
		panic(err)
	}

	// Parse `.osu` and `.osb` text into objects.
	beatmap, _, err := client.Parsing.ParseOsu(ctx, options.TextRequestOptions{Text: helpers.OSU})
	if err != nil {
		panic(err)
	}

	parsedOsb, _, err := client.Parsing.ParseOsb(ctx, options.TextRequestOptions{Text: helpers.OSB})
	if err != nil {
		panic(err)
	}

	simplified, _, err := client.Curve.Simplify(ctx, options.SimplifyOptions{Points: []osb.Vector2{
		{X: 0, Y: 0},
		{X: 1, Y: 0.05},
		{X: 2, Y: 0},
	}, Tolerance: 0.1})

	if err != nil {
		panic(err)
	}

	// Write the beatmap back as `.osu` text.
	exportedOsu, _, err := client.IO.ExportOsu(ctx, options.ExportOsuOptions{Beatmap: *beatmap})
	if err != nil {
		panic(err)
	}
	// Curve simplification lives on Curve; .osu export and .osz archives on IO.
	exportArchive := helpers.Attempt("IO.exportOsz", func() (*osb.OszManifest, error) {
		value, _, err := client.IO.ExportOsz(ctx, options.OszExportOptions{
			Output: oszPath,
			Files:  []string{osuPath},
		})

		return value, err
	})

	importArchive := helpers.Attempt("IO.importOsz", func() (*osb.OszManifest, error) {
		value, _, err := client.IO.ImportOsz(ctx, options.OszImportOptions{
			Path:      oszPath,
			OutputDir: oszDir,
		})

		return value, err
	})

	helpers.Print(map[string]any{
		"audio":         beatmap.AudioFilename,
		"parsedOsb":     parsedOsb.SpriteCount,
		"simplified":    len(simplified.Points),
		"exportedOsu":   len(exportedOsu.Text),
		"importArchive": importArchive,
		"exportArchive": exportArchive,
	})
}
