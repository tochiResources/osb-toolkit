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
	root := shared.CreateTempRoot("libraries-parsing")
	defer shared.RemoveDirAll(root)
	osuPath := filepath.Join(root, "map.osu")
	if err := shared.WriteText(osuPath, shared.OSU); err != nil {
		panic(err)
	}
	oszPath := filepath.Join(root, "map.osz")
	oszDir := filepath.Join(root, "osz")
	if err := os.MkdirAll(oszDir, 0o755); err != nil {
		panic(err)
	}

	beatmap, _, err := client.Parsing.ParseOsu(ctx, options.TextOptions{Text: shared.OSU})
	if err != nil {
		panic(err)
	}
	parsedFile := shared.Attempt("Parsing.parseOsuFile", func() (*osbtk.Beatmap, error) {
		value, _, err := client.Parsing.ParseOsuFile(ctx, options.PathOptions{Path: osuPath})
		return value, err
	})
	parsedOsb, _, err := client.Parsing.ParseOsb(ctx, options.TextOptions{Text: shared.OSB})
	if err != nil {
		panic(err)
	}
	simplified, _, err := client.Parsing.Simplify(ctx, options.SimplifyOptions{
		Points: []osbtk.Vector2{
			{X: 0, Y: 0},
			{X: 1, Y: 0.05},
			{X: 2, Y: 0},
		},
		Tolerance: 0.1,
	})
	if err != nil {
		panic(err)
	}
	exportedOsu, _, err := client.Parsing.ExportOsu(ctx, options.ExportOsuOptions{Beatmap: *beatmap})
	if err != nil {
		panic(err)
	}
	exportArchive := shared.Attempt("Parsing.exportOsz", func() (*osbtk.OszManifest, error) {
		value, _, err := client.Parsing.ExportOsz(ctx, options.OszExportOptions{
			Output: oszPath,
			Files:  []string{osuPath},
		})
		return value, err
	})
	importArchive := shared.Attempt("Parsing.importOsz", func() (*osbtk.OszManifest, error) {
		value, _, err := client.Parsing.ImportOsz(ctx, options.OszImportOptions{
			Path:      oszPath,
			OutputDir: oszDir,
		})
		return value, err
	})

	shared.Print(map[string]any{
		"audio":         beatmap.AudioFilename,
		"parsedFile":    parsedFile,
		"parsedOsb":     parsedOsb.SpriteCount,
		"simplified":    len(simplified.Points),
		"exportedOsu":   len(exportedOsu.Text),
		"importArchive": importArchive,
		"exportArchive": exportArchive,
	})
}
