package clienttest

import (
	"context"
	"testing"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
)

func TestHandleBoundOsbClient(t *testing.T) {
	ctx := context.Background()
	sb, err := osbClientRuntime.NewGenerator(nil, 640, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()

	foreground := "Foreground"
	layer, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{Name: &foreground})
	if err != nil {
		t.Fatal(err)
	}
	if !osbClientRuntime.IsLayer(layer) {
		t.Fatal("not a layer")
	}

	sprite, _, err := layer.CreateSprite(
		ctx,
		options.CreateSpriteOptions{Path: "sb/dot.png", Origin: osbtk.OSBORIGIN_CENTRE},
	)
	if err != nil {
		t.Fatal(err)
	}
	if !osbClientRuntime.IsSprite(sprite) {
		t.Fatal("not a sprite")
	}

	_, err = sprite.Command(
		ctx,
		options.CommandOptions{
			Kind:       "move",
			StartTime:  0,
			EndTime:    1000,
			Easing:     osbtk.EASING_NONE,
			StartValue: ptr(vectorValue(0, 0)),
			EndValue:   ptr(vectorValue(100, 0)),
		},
	)
	if err != nil {
		t.Fatal(err)
	}

	if _, err := sprite.EndGroup(ctx); err != nil {
		t.Fatal(err)
	}
	if _, err := layer.AddIndex(
		ctx,
		options.GroupAddIndexOptions{Index: 1},
	); err != nil {
		t.Fatal(err)
	}
	if _, _, err := layer.Flush(ctx); err != nil {
		t.Fatal(err)
	}

	state, _, err := sprite.StateAt(ctx, options.SpriteTimeOptions{Time: 500})
	if err != nil {
		t.Fatal(err)
	}
	if state.Position.X < 49.9 || state.Position.X > 50.1 {
		t.Fatalf("state x: %v", state.Position.X)
	}
}

func ptr[T any](value T) *T { return &value }

func vectorValue(x, y float64) osbtk.CommandValue {
	return osbtk.BakedValueOneOf1AsCommandValue(
		osbtk.NewBakedValueOneOf1("vector2", osbtk.Vector2{X: x, Y: y}),
	)
}
