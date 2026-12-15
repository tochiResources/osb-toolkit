package clienttest

import (
	"context"
	"testing"

	osbtk "github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	options "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
)

func TestHandleBoundOsbClient(t *testing.T) {
	sb, err := osbtk.NewOsbRuntime(640, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()

	request := osbtk.NewLayerHandleRequest()
	request.SetName("Foreground")
	handle, _, err := sb.Generator().
		GetLayer(context.Background()).
		LayerHandleRequest(*request).
		Execute()
	if err != nil {
		t.Fatal(err)
	}

	layer := osbClientRuntime.NewLayer(sb.LayerAPI(), sb.Sprite(), handle.Layer)
	if !osbClientRuntime.IsLayer(layer) {
		t.Fatal("not a layer")
	}

	sprite, _, err := layer.CreateSprite(
		context.Background(),
		options.CreateSpriteOptions{Path: "sb/dot.png", Origin: osbtk.OSBORIGIN_CENTRE},
	)
	if err != nil {
		t.Fatal(err)
	}
	if !osbClientRuntime.IsSprite(sprite) {
		t.Fatal("not a sprite")
	}

	_, err = sprite.Command(
		context.Background(),
		options.CommandOptions{
			Kind:      "move",
			StartTime: 0,
			EndTime:   1000,
			Easing:    osbtk.EASING_NONE,
			Start:     map[string]any{"x": 0.0, "y": 0.0},
			End:       map[string]any{"x": 100.0, "y": 0.0},
		},
	)
	if err != nil {
		t.Fatal(err)
	}

	if _, err := sprite.EndGroup(context.Background()); err != nil {
		t.Fatal(err)
	}
	if _, err := layer.AddIndex(
		context.Background(),
		options.GroupAddIndexOptions{Index: 1},
	); err != nil {
		t.Fatal(err)
	}
	if _, _, err := layer.Flush(context.Background()); err != nil {
		t.Fatal(err)
	}

	state, _, err := sprite.StateAt(context.Background(), options.SpriteTimeOptions{Time: 500})
	if err != nil {
		t.Fatal(err)
	}
	if state.Position.X < 49.9 || state.Position.X > 50.1 {
		t.Fatalf("state x: %v", state.Position.X)
	}
}
