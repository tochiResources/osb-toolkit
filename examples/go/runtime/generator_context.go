//go:build ignore

// Generator context, logging, dependencies, deterministic RNG and audio metadata.
//
// Run from examples/go:
//   go run ./runtime/generator_context.go

package main

import (
	"context"
	"path/filepath"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	root := helpers.CreateTempRoot("runtime-context")
	defer helpers.RemoveDirAll(root)
	wavPath := filepath.Join(root, "tone.wav")

	if err := helpers.WriteWav(wavPath); err != nil {
		panic(err)
	}

	projectFile := filepath.Join(root, "project.txt")

	if err := helpers.WriteText(projectFile, "project metadata"); err != nil {
		panic(err)
	}

	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {
		// The context names the effect and sets its folders, threading and random seed.
		configured, _, err := sb.ConfigureContext(ctx, options.GeneratorContextOptions{
			Name:             helpers.Ptr("ExampleEffect"),
			BaseName:         helpers.Ptr("map"),
			StoryboardFolder: helpers.Ptr("sb"),
			Multithreaded:    helpers.Ptr(false),
			RandomSeed:       helpers.Ptr(int64(42)),
			ProjectPath:      helpers.Ptr(root),
			MapsetPath:       helpers.Ptr(root),
		})

		if err != nil {
			panic(err)
		}

		info, _, err := sb.ContextInfo(ctx)
		if err != nil {
			panic(err)
		}

		// Log lines are collected on the generator and can be read back or replaced.
		if _, err := sb.Log(ctx, options.TextRequestOptions{Text: "runtime example"}); err != nil {
			panic(err)
		}

		if _, err := sb.Log(ctx, options.TextRequestOptions{Text: "second line"}); err != nil {
			panic(err)
		}

		logText, _, err := sb.LogText(ctx)
		if err != nil {
			panic(err)
		}

		if _, err := sb.SetLog(ctx, options.TextRequestOptions{Text: "reset"}); err != nil {
			panic(err)
		}

		// Declare files the effect depends on, so a watcher can rebuild it when they change.
		if _, err := sb.AddDependency(ctx, options.PathOptions{Path: "dep.txt"}); err != nil {
			panic(err)
		}

		watched, _, err := sb.IsWatched(ctx, options.PathOptions{Path: "dep.txt"})
		if err != nil {
			panic(err)
		}

		// Seeded random numbers: the same seed always gives the same sequence.
		seeded, _, err := sb.Seed(ctx, options.RandomSeedOptions{Seed: 123})
		if err != nil {
			panic(err)
		}

		seed, _, err := sb.RandomSeed(ctx)
		if err != nil {
			panic(err)
		}

		random, _, err := sb.Random(ctx, options.RandomOptions{Max: 10, Min: 0})
		if err != nil {
			panic(err)
		}

		randomInt, _, err := sb.RandomInt(ctx, options.RandomIntOptions{Max: 10, Min: 0})
		if err != nil {
			panic(err)
		}

		// Load the audio track and sample its spectrum (FFT) at a time.
		audioDuration := helpers.Attempt("Generator.loadAudio", func() (float64, error) {
			value, _, err := sb.LoadAudio(ctx, options.PathOptions{Path: wavPath})
			return value, err
		})

		fft, _, err := sb.GetFft(ctx, options.GetFftOptions{Time: 0, Magnitudes: 4})
		if err != nil {
			panic(err)
		}

		fftFrequency, _, err := sb.GetFftFrequency(ctx, options.FftFrequencyOptions{
			CustomFrequency: helpers.Ptr(800.0),
		})

		if err != nil {
			panic(err)
		}

		// Read a file relative to the project folder.
		projectText := helpers.Attempt("Generator.readProjectFile", func() (string, error) {
			value, _, err := sb.ReadProjectFile(ctx, options.PathOptions{Path: projectFile})
			return value, err
		})

		helpers.Print(map[string]any{
			"context":       configured.Name,
			"info":          info.Name,
			"logText":       logText,
			"watched":       watched,
			"seeded":        seeded.Seed,
			"seed":          seed.Seed,
			"random":        random,
			"randomInt":     randomInt.Value,
			"audioDuration": audioDuration,
			"fftBins":       len(fft.Magnitudes),
			"fftFrequency":  fftFrequency,
			"projectText":   projectText,
		})

		return nil
	})

	if err != nil {
		panic(err)
	}
}
