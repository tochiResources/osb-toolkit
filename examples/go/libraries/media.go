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

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	root := helpers.CreateTempRoot("libraries-media")
	defer helpers.RemoveDirAll(root)
	shapeOutput := filepath.Join(root, "shape.png")

	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	results := helpers.Attempt("Media", func() (map[string]any, error) {
		var shape osb.Shape
		shape.SetKind(osb.SHAPEKIND_RECT)
		shape.SetCenter(osb.Vector2{X: 16, Y: 16})
		shape.SetSize(osb.Vector2{X: 16, Y: 16})
		shape.SetFill(osb.RgbaColor{R: 255, G: 80, B: 40, A: 255})

		if _, _, err := client.ImageGen.RenderShapes(ctx, options.RenderShapesOptions{
			Width:  32,
			Height: 32,
			Output: shapeOutput,
			Shapes: []osb.Shape{shape},
		}); err != nil {
			return nil, err
		}

		// Media helpers use ffmpeg: file info, frame extraction, encoding frames to video and
		// extracting audio.
		info, _, err := client.Media.Info(ctx, options.NewMediaInfoOptions(shapeOutput))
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

		audio := helpers.Attempt("Media.extractAudio", func() (string, error) {
			_, err := client.Media.ExtractAudio(ctx, options.ExtractAudioOptions{
				Input:  clipPath,
				Output: audioPath,
			})

			return "ok", err
		})

		// Render storyboard text to a video, here only its first 0.1 s at 2 frames per second.
		storyboard, _, err := client.Media.ExportStoryboardVideo(
			ctx,
			options.StoryboardVideoOptions{
				Text:        helpers.OSB,
				ResourceDir: root,
				Output:      filepath.Join(root, "storyboard.mp4"),
				Width:       320,
				Height:      180,
				End:         helpers.Ptr(0.1),
				Fps:         helpers.Ptr(2.0),
			},
		)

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

	helpers.Print(results)
}
