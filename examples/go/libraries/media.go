//go:build ignore

// Media library: probing, frame extraction, encoding, audio extraction and video export.
//
// Run from examples/go:
//   go run ./libraries/media.go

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
	root := shared.CreateTempRoot("libraries-media")
	defer shared.RemoveDirAll(root)
	shapeOutput := filepath.Join(root, "shape.png")

	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	results := shared.Attempt("Media", func() (map[string]any, error) {
		var shape osbtk.Shape
		shape.SetKind(osbtk.SHAPEKIND_RECT)
		shape.SetCenter(osbtk.Vector2{X: 16, Y: 16})
		shape.SetSize(osbtk.Vector2{X: 16, Y: 16})
		shape.SetFill(osbtk.RgbaColor{R: 255, G: 80, B: 40, A: 255})
		if _, _, err := client.ImageGen.RenderShapes(ctx, options.RenderShapesOptions{
			Width:  32,
			Height: 32,
			Output: shapeOutput,
			Shapes: []osbtk.Shape{shape},
		}); err != nil {
			return nil, err
		}

		info, _, err := client.Media.Info(ctx, options.PathOptions{Path: shapeOutput})
		if err != nil {
			return nil, err
		}
		framesDir := filepath.Join(root, "frames")
		if err := os.MkdirAll(framesDir, 0o755); err != nil {
			return nil, err
		}
		frames, _, err := client.Media.ExtractFrames(ctx, options.ExtractFramesOptions{
			Input:     shapeOutput,
			OutputDir: framesDir,
		})
		if err != nil {
			return nil, err
		}
		clipPath := filepath.Join(root, "clip.mp4")
		clip, _, err := client.Media.EncodeVideo(ctx, options.EncodeVideoOptions{
			InputPattern: filepath.Join(framesDir, "frame_%04d.png"),
			Output:       clipPath,
			Fps:          2,
		})
		if err != nil {
			return nil, err
		}
		audioPath := filepath.Join(root, "extracted.wav")
		audio := shared.Attempt("Media.extractAudio", func() (string, error) {
			_, err := client.Media.ExtractAudio(ctx, options.ExtractAudioOptions{
				Input:  clipPath,
				Output: audioPath,
			})
			return "ok", err
		})
		storyboard, _, err := client.Media.ExportStoryboard(ctx, options.StoryboardVideoOptions{
			Text:        shared.OSB,
			ResourceDir: root,
			Output:      filepath.Join(root, "storyboard.mp4"),
			Width:       320,
			Height:      180,
			End:         shared.Ptr(0.1),
			Fps:         shared.Ptr(2.0),
		})
		if err != nil {
			return nil, err
		}
		return map[string]any{
			"info":       info.Format,
			"frames":     frames.Count,
			"clip":       clip.Duration,
			"audio":      audio,
			"storyboard": storyboard.Duration,
		}, nil
	})

	shared.Print(results)
}
