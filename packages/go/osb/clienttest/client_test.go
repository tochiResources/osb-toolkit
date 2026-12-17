package clienttest

import (
	"context"
	"testing"

	osb "github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
)

func TestHandleBoundOsbClient(t *testing.T) {
	ctx := context.Background()
	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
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
		options.CreateSpriteOptions{Path: "sb/dot.png", Origin: osb.OSBORIGIN_CENTRE},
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
			Kind:      osb.COMMANDREQUESTKIND_MOVE,
			StartTime: 0,
			EndTime:   1000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start:     ptr(vectorValue(0, 0)),
			End:       ptr(vectorValue(100, 0)),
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

func vectorValue(x, y float64) osb.CommandValue {
	return osb.CommandValueVector2AsCommandValue(
		osb.NewCommandValueVector2("vector2", osb.Vector2{X: x, Y: y}),
	)
}
