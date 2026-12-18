//go:build ignore

// Live generator scene operations and file-backed mapset/project queries.
//
// Run from examples/go:
//   go run ./runtime/generator_scene_and_files.go

package main

import (
	"context"
	"path/filepath"

	"github.com/tochiResources/osb-toolkit/examples/go/shared"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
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

	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {

		generated, _, err := sb.Generate(ctx, options.GeneratorGenerateOptions{})
		if err != nil {
			panic(err)
		}
		layerHandle, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Foreground")})
		if err != nil {
			panic(err)
		}
		groupHandle, _, err := sb.CreateGroup(ctx, options.LayerHandleOptions{Name: shared.Ptr("Foreground")})
		if err != nil {
			panic(err)
		}
		overlay := osb.OSBLAYER_OVERLAY
		createdLayer, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{
			Name:     shared.Ptr("Lyrics"),
			OsbLayer: &overlay,
		})
		if err != nil {
			panic(err)
		}
		gotLayer, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: shared.Ptr("Lyrics")})
		if err != nil {
			panic(err)
		}
		// ImportOsb reads a .osb file from disk.
		osbPath := filepath.Join(root, "import.osb")
		if err := shared.WriteText(osbPath, "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n"); err != nil {
			panic(err)
		}
		imported, _, err := sb.ImportOsb(ctx, options.PathOptions{Path: osbPath})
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
		audioDuration, _, err := sb.AudioDuration(ctx)
		if err != nil {
			panic(err)
		}
		generatorFftFrequency, _, err := sb.GetFftFrequency(ctx, options.FftFrequencyOptions{
			CustomFrequency: shared.Ptr(1000.0),
		})
		if err != nil {
			panic(err)
		}
		mapset := shared.Attempt("Generator.loadMapset", func() (*osb.BeatmapsResult, error) {
			value, _, err := sb.LoadMapset(ctx, options.PathOptions{Path: root})
			return value, err
		})
		mapsetFile := shared.Attempt("Generator.readMapsetFile", func() (string, error) {
			value, _, err := sb.ReadMapsetFile(ctx, options.PathOptions{Path: "map.osu"})
			return value, err
		})
		mapsetBitmap := shared.Attempt("Generator.getMapsetBitmap", func() (*osb.BitmapInfo, error) {
			value, _, err := sb.GetMapsetBitmap(ctx, options.PathOptions{Path: "bg.png"})
			return value, err
		})
		projectBitmap := shared.Attempt("Generator.getProjectBitmap", func() (*osb.BitmapInfo, error) {
			value, _, err := sb.GetProjectBitmap(ctx, options.PathOptions{Path: projectFile})
			return value, err
		})
		anyBitmap := shared.Attempt("Generator.getBitmap", func() (*osb.BitmapInfo, error) {
			value, _, err := sb.GetBitmap(ctx, options.PathOptions{Path: projectFile})
			return value, err
		})

		shared.Print(map[string]any{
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
