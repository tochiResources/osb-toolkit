//go:build ignore

// Loop library: detecting periodic signals in sampled values.
//
// Run from examples/go:
//   go run ./libraries/loop.go

package main

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()
	client, err := clientkit.New()
	if err != nil {
		panic(err)
	}

	// Look for a repeating pattern in sampled values: the shortest period between min and max that
	// repeats within the tolerance, so the commands can become a loop.
	loop, _, err := client.Loop.Detect(ctx, options.LoopDetectOptions{Samples: []osb.LoopSample{
		{Time: 0, Value: 0},
		{Time: 10, Value: 0.5},
		{Time: 20, Value: 0},
		{Time: 30, Value: 0.5},
		{Time: 40, Value: 0},
	}, MinPeriod: 10, MaxPeriod: 40, Tolerance: 0.01})

	if err != nil {
		panic(err)
	}

	helpers.Print(loop)
}
