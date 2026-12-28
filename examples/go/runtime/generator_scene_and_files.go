//go:build ignore

// Live generator scene operations and file-backed mapset/project queries.
//
// Run from examples/go:
//   go run ./runtime/generator_scene_and_files.go

package main

import (
	"context"
	"path/filepath"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	root := helpers.CreateTempRoot("runtime-generator")
	defer helpers.RemoveDirAll(root)

	if err := helpers.WriteText(filepath.Join(root, "map.osu"), helpers.OSU); err != nil {
		panic(err)
	}

	projectFile := filepath.Join(root, "project.txt")

	if err := helpers.WriteText(projectFile, "project metadata"); err != nil {
		panic(err)
	}

	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {
		generated, _, err := sb.Generate(ctx, options.GeneratorGenerateOptions{})
		if err != nil {
			panic(err)
		}

		layerHandle, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{
			Name: helpers.Ptr("Foreground"),
		})

		if err != nil {
			panic(err)
		}

		groupHandle, _, err := sb.CreateGroup(ctx, options.LayerHandleOptions{
			Name: helpers.Ptr("Foreground"),
		})

		if err != nil {
			panic(err)
		}

		overlay := osb.OSBLAYER_OVERLAY

		createdLayer, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{
			Name:     helpers.Ptr("Lyrics"),
			OsbLayer: &overlay,
		})

		if err != nil {
			panic(err)
		}

		gotLayer, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{
			Name: helpers.Ptr("Lyrics"),
		})

		if err != nil {
			panic(err)
		}
		// ImportOsb reads a .osb file from disk.
		osbPath := filepath.Join(root, "import.osb")

		if err := helpers.WriteText(
			osbPath,
			"[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n",
		); err != nil {
			panic(err)
		}

		// Import an existing `.osb` into the storyboard being built.
		imported, _, err := sb.ImportOsb(ctx, options.ImportOsbOptions{Path: osbPath})
		if err != nil {
			panic(err)
		}

		storyboard, _, err := sb.Storyboard(ctx)
		if err != nil {
			panic(err)
		}

		spriteCount, _, err := sb.SpriteCount(ctx)
		if err != nil {
			panic(err)
		}

		// Audio helpers: the track length and its spectrum.
		audioDuration, _, err := sb.AudioDuration(ctx)
		if err != nil {
			panic(err)
		}

		generatorFftFrequency, _, err := sb.GetFftFrequency(ctx, options.FftFrequencyOptions{
			CustomFrequency: helpers.Ptr(1000.0),
		})

		if err != nil {
			panic(err)
		}

		// Mapset and project files: read text files and load bitmaps relative to each folder.
		mapset := helpers.Attempt("Generator.loadMapset", func() (*osb.BeatmapsResult, error) {
			value, _, err := sb.LoadMapset(ctx, options.PathOptions{Path: root})
			return value, err
		})

		mapsetFile := helpers.Attempt("Generator.readMapsetFile", func() (string, error) {
			value, _, err := sb.ReadMapsetFile(ctx, options.PathOptions{Path: "map.osu"})
			return value, err
		})

		mapsetBitmap := helpers.Attempt("Generator.getMapsetBitmap", func() (
			*osb.BitmapInfo,
			error,
		) {
			value, _, err := sb.GetMapsetBitmap(ctx, options.PathOptions{Path: "bg.png"})
			return value, err
		})

		projectBitmap := helpers.Attempt("Generator.getProjectBitmap", func() (
			*osb.BitmapInfo,
			error,
		) {
			value, _, err := sb.GetProjectBitmap(ctx, options.PathOptions{Path: projectFile})
			return value, err
		})

		anyBitmap := helpers.Attempt("Generator.getBitmap", func() (*osb.BitmapInfo, error) {
			value, _, err := sb.GetBitmap(ctx, options.PathOptions{Path: projectFile})
			return value, err
		})

		helpers.Print(map[string]any{
			"generated":             len(generated.Layers),
			"groupHandle":           groupHandle.Handle(),
			"layerHandle":           layerHandle.Handle(),
			"createdLayer":          createdLayer.Handle(),
			"gotLayer":              gotLayer.Handle(),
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
