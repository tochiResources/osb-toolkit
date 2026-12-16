package clienttest

import (
	"context"
	"testing"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
)

func TestComposedStatelessClient(t *testing.T) {
	client, err := clientkit.New()
	if err != nil {
		t.Fatal(err)
	}
	curve := osbtk.CurveSpec{
		Kind:   osbtk.CURVEKIND_LINEAR,
		Points: []osbtk.Vector2{{X: 0, Y: 0}, {X: 100, Y: 0}},
	}
	length, _, err := client.Curve.Length(
		context.Background(),
		osbClient.CurveOptions{Curve: curve},
	)
	if err != nil {
		t.Fatal(err)
	}
	if length < 99.9 || length > 100.1 {
		t.Fatalf("length: %v", length)
	}
}

func TestComposedScene2dClient(t *testing.T) {
	client, err := clientkit.New()
	if err != nil {
		t.Fatal(err)
	}
	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()
	origin := osbtk.OSBORIGIN_CENTRE
	sprite, _, err := sb.CreateSprite(
		context.Background(),
		osbClient.GeneratorSpriteCreateOptions{
			Dimension:   osbtk.SCENEKIND_SCENE2D,
			Origin:      &origin,
			TexturePath: "sb/dot.png",
		},
	)
	if err != nil {
		t.Fatal(err)
	}
	name := "root"
	root, _, err := client.Scene2d.CreateNode(
		context.Background(),
		osbClient.Scene2dCreateNodeOptions{Name: &name},
	)
	if err != nil {
		t.Fatal(err)
	}
	scene, _, err := client.Scene2d.AddChild(
		context.Background(),
		osbClient.Scene2dAddChildOptions{
			Child: sprite.GetNode2d(),
			Scene: osbtk.Scene2d{Root: root},
		},
	)
	if err != nil {
		t.Fatal(err)
	}
	if _, _, err := client.Scene2d.TimeRange(
		context.Background(),
		osbClient.Scene2dTimeRangeOptions{Scene: *scene},
	); err != nil {
		t.Fatal(err)
	}
	storyboard, _, err := client.Scene2d.Generate(
		context.Background(),
		osbClient.Scene2dGenerateOptions{Input: *scene},
	)
	if err != nil {
		t.Fatal(err)
	}
	sprites := 0
	for _, layer := range storyboard.Layers {
		sprites += len(layer.Sprites)
	}
	if sprites != 1 {
		t.Fatalf("sprites: %d", sprites)
	}
}

func TestComposedHelpersAcceptStructuredInput(t *testing.T) {
	client, err := clientkit.New()
	if err != nil {
		t.Fatal(err)
	}
	value, _, err := client.Helpers.Call(
		context.Background(),
		osbClient.HelperOptions{
			Name: "keyframe.scaleKeyframes",
			Input: map[string]interface{}{
				"channel": map[string]interface{}{
					"keys": []interface{}{
						map[string]interface{}{"time": 0.0, "value": []float64{1, 2}},
						map[string]interface{}{"time": 100.0, "value": []float64{3, 4}},
					},
				},
				"factor": 2.0,
			},
		},
	)
	if err != nil {
		t.Fatal(err)
	}
	channel, ok := value.(map[string]interface{})
	if !ok {
		t.Fatalf("helper result: %T", value)
	}
	keys, ok := channel["keys"].([]interface{})
	if !ok || len(keys) != 2 {
		t.Fatalf("keys: %+v", channel["keys"])
	}
	last, ok := keys[1].(map[string]interface{})
	if !ok {
		t.Fatalf("key: %T", keys[1])
	}
	values, ok := last["value"].([]interface{})
	if !ok || len(values) != 2 {
		t.Fatalf("values: %+v", last["value"])
	}
	if values[0].(float64) != 6 || values[1].(float64) != 8 {
		t.Fatalf("scaled: %+v", values)
	}
}

func TestComposedRuntimeBindsLayers(t *testing.T) {
	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()

	foreground := "Foreground"
	layer, _, err := sb.GetLayer(context.Background(), osbClient.LayerHandleOptions{Name: &foreground})
	if err != nil {
		t.Fatal(err)
	}
	sprite, _, err := layer.CreateSprite(
		context.Background(),
		osbClient.CreateSpriteOptions{Path: "sb/dot.png", Origin: osbtk.OSBORIGIN_CENTRE},
	)
	if err != nil {
		t.Fatal(err)
	}
	if _, err := sprite.Command(
		context.Background(),
		osbClient.CommandOptions{
			Kind:      "move",
			StartTime: 0,
			EndTime:   1000,
			Easing:    osbtk.EASING_NONE,
			Start:     map[string]interface{}{"x": 0.0, "y": 0.0},
			End:       map[string]interface{}{"x": 100.0, "y": 0.0},
		},
	); err != nil {
		t.Fatal(err)
	}

	state, _, err := sprite.StateAt(context.Background(), osbClient.SpriteTimeOptions{Time: 500})
	if err != nil {
		t.Fatal(err)
	}
	if state.Position.X < 49.9 || state.Position.X > 50.1 {
		t.Fatalf("state x: %v", state.Position.X)
	}
}
