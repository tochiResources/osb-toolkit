//go:build ignore

// Live generator scene operations and file-backed mapset/project queries.
//
// Run from examples/go:
//   go run ./runtime/generator_scene_and_files.go

package main

import (
	"context"
	"path/filepath"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	root := shared.CreateTempRoot("runtime-generator")
	defer shared.RemoveDirAll(root)
	if err := shared.WriteText(filepath.Join(root, "map.osu"), shared.OSU); err != nil {
		panic(err)
	}
	projectFile := filepath.Join(root, "project.txt")
	if err := shared.WriteText(projectFile, "project metadata"); err != nil {
		panic(err)
	}

	err := clientkit.CreateStoryboard(func(sb *clientkit.OsbRuntime) error {

		generated, _, err := sb.Generator.Generate(ctx)
		if err != nil {
			panic(err)
		}
		layerHandle, _, err := sb.Generator.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Foreground")})
		if err != nil {
			panic(err)
		}
		groupHandle, _, err := sb.Generator.CreateGroup(ctx, options.GeneratorGroupOptions{
			Parent: osbtk.LayerHandle{Layer: layerHandle},
		})
		if err != nil {
			panic(err)
		}
		overlay := osbtk.OSBLAYER_OVERLAY
		createdLayer, _, err := sb.Generator.GetLayer(ctx, options.LayerHandleOptions{
			Name:     shared.Ptr("Lyrics"),
			OsbLayer: &overlay,
		})
		if err != nil {
			panic(err)
		}
		gotLayer, _, err := sb.Generator.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Lyrics")})
		if err != nil {
			panic(err)
		}
		imported, _, err := sb.Generator.ImportOsb(ctx, options.TextOptions{
			Text: "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n",
		})
		if err != nil {
			panic(err)
		}
		storyboard, _, err := sb.Generator.Storyboard(ctx)
		if err != nil {
			panic(err)
		}
		spriteCount, _, err := sb.Generator.SpriteCount(ctx)
		if err != nil {
			panic(err)
		}
		audioDuration, _, err := sb.Generator.AudioDuration(ctx)
		if err != nil {
			panic(err)
		}
		generatorFftFrequency, _, err := sb.Generator.GetFftFrequency(ctx, options.FftFrequencyOptions{
			CustomFrequency: shared.Ptr(1000.0),
		})
		if err != nil {
			panic(err)
		}
		mapset := shared.Attempt("Generator.loadMapset", func() (*osbtk.BeatmapsResult, error) {
			value, _, err := sb.Generator.LoadMapset(ctx, options.PathOptions{Path: root})
			return value, err
		})
		mapsetFile := shared.Attempt("Generator.readMapsetFile", func() (string, error) {
			value, _, err := sb.Generator.ReadMapsetFile(ctx, options.PathOptions{Path: "map.osu"})
			return value, err
		})
		mapsetBitmap := shared.Attempt("Generator.getMapsetBitmap", func() (*osbtk.BitmapInfo, error) {
			value, _, err := sb.Generator.GetMapsetBitmap(ctx, options.PathOptions{Path: "bg.png"})
			return value, err
		})
		projectBitmap := shared.Attempt("Generator.getProjectBitmap", func() (*osbtk.BitmapInfo, error) {
			value, _, err := sb.Generator.GetProjectBitmap(ctx, options.PathOptions{Path: projectFile})
			return value, err
		})
		anyBitmap := shared.Attempt("Generator.getBitmap", func() (*osbtk.BitmapInfo, error) {
			value, _, err := sb.Generator.GetBitmap(ctx, options.PathOptions{Path: projectFile})
			return value, err
		})

		shared.Print(map[string]any{
			"generated":             len(generated.Layers),
			"groupHandle":           groupHandle,
			"layerHandle":           layerHandle,
			"createdLayer":          createdLayer,
			"gotLayer":              gotLayer,
			"imported":              imported,
			"storyboard":            len(storyboard.Layers),
			"spriteCount":           spriteCount,
			"audioDuration":         audioDuration,
			"generatorFftFrequency": generatorFftFrequency,
			"mapset":                mapset,
			"mapsetFile":            mapsetFile,
			"mapsetBitmap":          mapsetBitmap,
			"projectBitmap":         projectBitmap,
			"anyBitmap":             anyBitmap,
		})
		return nil
	})
	if err != nil {
		panic(err)
	}
}
