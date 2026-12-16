//go:build ignore

// Audio library: FFT magnitudes and frequency queries.
//
// Run from examples/go:
//   go run ./libraries/audio.go

package main

import (
	"context"
	"path/filepath"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	root := shared.CreateTempRoot("libraries-audio")
	defer shared.RemoveDirAll(root)
	wavPath := filepath.Join(root, "tone.wav")
	if err := shared.WriteWav(wavPath); err != nil {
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

	audioFft := shared.Attempt("Audio.fft", func() (*osbtk.FftResult, error) {
		value, _, err := audio.Fft(ctx, options.FftOptions{Path: wavPath, Magnitudes: shared.Ptr(int32(4))})
		return value, err
	})
	audioFrequency := shared.Attempt("Audio.getFftFrequency", func() (float64, error) {
		value, _, err := audio.GetFftFrequency(ctx, options.FftFrequencyOptions{CustomFrequency: shared.Ptr(800.0)})
		return value, err
	})

	shared.Print(map[string]any{
		"audioFft":       audioFft,
		"audioFrequency": audioFrequency,
	})
}
