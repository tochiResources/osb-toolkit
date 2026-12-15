//go:build ignore

// Generator context, logging, dependencies, deterministic RNG and audio metadata.
//
// Run from examples/go:
//   go run ./runtime/generator_context.go

package main

import (
	"context"
	"path/filepath"

	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	root := shared.CreateTempRoot("runtime-context")
	defer shared.RemoveDirAll(root)
	wavPath := filepath.Join(root, "tone.wav")
	if err := shared.WriteWav(wavPath); err != nil {
		panic(err)
	}
	projectFile := filepath.Join(root, "project.txt")
	if err := shared.WriteText(projectFile, "project metadata"); err != nil {
		panic(err)
	}

	err := clientkit.CreateStoryboard(func(rt *clientkit.Runtime) error {

		configured, _, err := rt.Generator.ConfigureContext(ctx, options.GeneratorContextOptions{
			Name:             shared.Ptr("ExampleEffect"),
			BaseName:         shared.Ptr("map"),
			StoryboardFolder: shared.Ptr("sb"),
			Multithreaded:    shared.Ptr(false),
			RandomSeed:       shared.Ptr(int64(42)),
			ProjectPath:      shared.Ptr(root),
			MapsetPath:       shared.Ptr(root),
		})
		if err != nil {
			panic(err)
		}
		info, _, err := rt.Generator.ContextInfo(ctx)
		if err != nil {
			panic(err)
		}
		if _, err := rt.Generator.Log(ctx, options.TextOptions{Text: "runtime example"}); err != nil {
			panic(err)
		}
		if _, err := rt.Generator.Log(ctx, options.TextOptions{Text: "second line"}); err != nil {
			panic(err)
		}
		logText, _, err := rt.Generator.LogText(ctx)
		if err != nil {
			panic(err)
		}
		if _, err := rt.Generator.SetLog(ctx, options.TextOptions{Text: "reset"}); err != nil {
			panic(err)
		}
		if _, err := rt.Generator.AddDependency(ctx, options.PathOptions{Path: "dep.txt"}); err != nil {
			panic(err)
		}
		watched, _, err := rt.Generator.IsWatched(ctx, options.PathOptions{Path: "dep.txt"})
		if err != nil {
			panic(err)
		}
		seeded, _, err := rt.Generator.Seed(ctx, options.RandomSeedOptions{Seed: 123})
		if err != nil {
			panic(err)
		}
		seed, _, err := rt.Generator.RandomSeed(ctx)
		if err != nil {
			panic(err)
		}
		random, _, err := rt.Generator.Random(ctx, options.RandomOptions{Max: 10, Min: 0})
		if err != nil {
			panic(err)
		}
		randomInt, _, err := rt.Generator.RandomInt(ctx, options.RandomIntOptions{Max: 10, Min: 0})
		if err != nil {
			panic(err)
		}
		audioDuration := shared.Attempt("Generator.loadAudio", func() (float64, error) {
			value, _, err := rt.Generator.LoadAudio(ctx, options.PathOptions{Path: wavPath})
			return value, err
		})
		fft, _, err := rt.Generator.GetFft(ctx, options.GetFftOptions{Time: 0, Magnitudes: 4})
		if err != nil {
			panic(err)
		}
		fftFrequency, _, err := rt.Generator.GetFftFrequency(ctx, options.FftFrequencyOptions{
			CustomFrequency: shared.Ptr(800.0),
		})
		if err != nil {
			panic(err)
		}
		projectText := shared.Attempt("Generator.readProjectFile", func() (string, error) {
			value, _, err := rt.Generator.ReadProjectFile(ctx, options.PathOptions{Path: projectFile})
			return value, err
		})

		shared.Print(map[string]any{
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
