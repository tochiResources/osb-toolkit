//go:build ignore

// Audio library: FFT magnitudes and frequency queries.
//
// Run from examples/go:
//   go run ./libraries/audio.go

package main

import (
	"context"
	"path/filepath"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

func main() {
	ctx := context.Background()
	root := helpers.CreateTempRoot("libraries-audio")
	defer helpers.RemoveDirAll(root)
	wavPath := filepath.Join(root, "tone.wav")

	if err := helpers.WriteWav(wavPath); err != nil {
		panic(err)
	}

	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		panic(err)
	}

	defer sb.Close()
	audio, _, err := sb.CreateAudio(ctx)
	if err != nil {
		panic(err)
	}

	// The audio spectrum (FFT) of a file, reduced to a few magnitudes.
	audioFft := helpers.Attempt("Audio.fft", func() (*osb.FftResult, error) {
		value, _, err := audio.Fft(ctx, options.FftOptions{
			Path:       wavPath,
			Magnitudes: helpers.Ptr(int32(4)),
		})

		return value, err
	})

	// The frequency, in Hz, that the FFT bins are measured against.
	audioFrequency := helpers.Attempt("Audio.getFftFrequency", func() (float64, error) {
		value, _, err := audio.GetFftFrequency(ctx, options.FftFrequencyOptions{
			CustomFrequency: helpers.Ptr(800.0),
		})

		return value, err
	})

	helpers.Print(map[string]any{
		"audioFft":       audioFft,
		"audioFrequency": audioFrequency,
	})
}
