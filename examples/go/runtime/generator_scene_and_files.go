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

	err := clientkit.CreateStoryboard(func(rt *clientkit.Runtime) error {

		generated, _, err := rt.Generator.Generate(ctx)
		if err != nil {
			panic(err)
		}
		layerHandle, _, err := rt.Generator.LayerHandle(ctx, options.LayerHandleOptions{Name: "Foreground"})
		if err != nil {
			panic(err)
		}
		groupHandle, _, err := rt.Generator.CreateGroup(ctx, options.GeneratorGroupOptions{
			Parent: osbtk.LayerHandle{Layer: layerHandle},
		})
		if err != nil {
			panic(err)
		}
		overlay := osbtk.OSBLAYER_OVERLAY
		createdLayer, _, err := rt.Generator.CreateLayer(ctx, options.LayerHandleOptions{
			Name:     "Lyrics",
			OsbLayer: &overlay,
		})
		if err != nil {
			panic(err)
		}
		gotLayer, _, err := rt.Generator.GetLayer(ctx, options.LayerHandleOptions{Name: "Lyrics"})
		if err != nil {
			panic(err)
		}
		imported, _, err := rt.Generator.ImportOsb(ctx, options.TextOptions{
			Text: "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n",
		})
		if err != nil {
			panic(err)
		}
		storyboard, _, err := rt.Generator.Storyboard(ctx)
		if err != nil {
			panic(err)
		}
		spriteCount, _, err := rt.Generator.SpriteCount(ctx)
		if err != nil {
			panic(err)
		}
		audioDuration, _, err := rt.Generator.AudioDuration(ctx)
		if err != nil {
			panic(err)
		}
		generatorFftFrequency, _, err := rt.Generator.GetFftFrequency(ctx, options.FftFrequencyOptions{
			CustomFrequency: shared.Ptr(1000.0),
		})
		if err != nil {
			panic(err)
		}
		mapset := shared.Attempt("Generator.loadMapset", func() (*osbtk.BeatmapsResult, error) {
			value, _, err := rt.Generator.LoadMapset(ctx, options.PathOptions{Path: root})
			return value, err
		})
		mapsetFile := shared.Attempt("Generator.readMapsetFile", func() (string, error) {
			value, _, err := rt.Generator.ReadMapsetFile(ctx, options.PathOptions{Path: "map.osu"})
			return value, err
		})
		mapsetBitmap := shared.Attempt("Generator.getMapsetBitmap", func() (*osbtk.BitmapInfo, error) {
			value, _, err := rt.Generator.GetMapsetBitmap(ctx, options.PathOptions{Path: "bg.png"})
			return value, err
		})
		projectBitmap := shared.Attempt("Generator.getProjectBitmap", func() (*osbtk.BitmapInfo, error) {
			value, _, err := rt.Generator.GetProjectBitmap(ctx, options.PathOptions{Path: projectFile})
			return value, err
		})
		anyBitmap := shared.Attempt("Generator.getBitmap", func() (*osbtk.BitmapInfo, error) {
			value, _, err := rt.Generator.GetBitmap(ctx, options.PathOptions{Path: projectFile})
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
