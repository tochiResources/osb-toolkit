package clientkit_test

import (
	"context"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
	"testing"
)

func TestTypedInt64RandomAndReservedOperations(t *testing.T) {
	ctx := context.Background()
	sb, err := osbClientRuntime.NewGenerator(nil, 640, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()

	const seed int64 = 1234567890123
	applied, _, err := sb.Seed(ctx, osbClient.RandomSeedOptions{Seed: seed})
	if err != nil {
		t.Fatal(err)
	}
	if applied.Seed != seed {
		t.Fatalf("seed: %d", applied.Seed)
	}
	current, _, err := sb.RandomSeed(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if current.Seed != seed {
		t.Fatalf("current seed: %d", current.Seed)
	}
	const minimum int64 = 1 << 40
	random, _, err := sb.RandomInt(
		ctx,
		osbClient.RandomIntOptions{Min: minimum, Max: minimum + 10},
	)
	if err != nil {
		t.Fatal(err)
	}
	if random.Value < minimum || random.Value >= minimum+10 {
		t.Fatalf("random int: %d", random.Value)
	}

	client := newClient(t)
	timeline, _, err := client.Timeline.New(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if timeline == nil {
		t.Fatalf("timeline: %#v", timeline)
	}
	result, _, err := client.Curve.Boolean(ctx, osbClient.BooleanOptions{
		Clip:      []osbtk.Vector2{{X: 0, Y: 0}, {X: 10, Y: 0}, {X: 10, Y: 10}},
		Operation: osbtk.BOOLEANOPERATION_UNION,
		Subject:   []osbtk.Vector2{{X: 0, Y: 0}, {X: 10, Y: 0}, {X: 10, Y: 10}},
	})
	if err != nil {
		t.Fatal(err)
	}
	if result == nil || len(result.Contours) == 0 {
		t.Fatalf("boolean result: %+v", result)
	}
}
