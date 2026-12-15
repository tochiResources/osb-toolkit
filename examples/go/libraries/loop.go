//go:build ignore

// Loop library: detecting periodic signals in sampled values.
//
// Run from examples/go:
//   go run ./libraries/loop.go

package main

import (
	"context"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"github.com/tochiResources/osb-toolkit/examples/go/shared"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	loop, _, err := client.Loop.Detect(ctx, options.LoopDetectOptions{
		Samples: []osbtk.LoopSampleInput{
			{Time: 0, Value: 0},
			{Time: 10, Value: 0.5},
			{Time: 20, Value: 0},
			{Time: 30, Value: 0.5},
			{Time: 40, Value: 0},
		},
		MinPeriod: 10,
		MaxPeriod: 40,
		Tolerance: 0.01,
	})
	if err != nil {
		panic(err)
	}

	shared.Print(loop)
}
