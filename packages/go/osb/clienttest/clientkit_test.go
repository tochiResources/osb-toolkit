package clienttest

import (
	"context"
	"encoding/json"
	"testing"

	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func node2dFromValue(t *testing.T, value any) *osb.Node2d {
	t.Helper()
	if node, ok := value.(*osb.Node2d); ok {
		return node
	}
	raw, err := json.Marshal(value)
	if err != nil {
		t.Fatal(err)
	}
	var node osb.Node2d
	if err := json.Unmarshal(raw, &node); err != nil {
		t.Fatal(err)
	}
	return &node
}

func TestComposedStatelessClient(t *testing.T) {
	client, err := clientkit.New()
	if err != nil {
		t.Fatal(err)
	}
	curve := osb.CurveSpec{
		Kind:   osb.CURVEKIND_LINEAR,
		Points: []osb.Vector2{{X: 0, Y: 0}, {X: 100, Y: 0}},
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
	ctx := context.Background()
	scene2d := osbClientRuntime.NewScene2d()
	defer scene2d.Close()
	origin := osb.OSBORIGIN_CENTRE
	foreground := "Foreground"
	scene2dLayer, _, err := scene2d.GetLayer2d(ctx, osbClient.LayerHandleOptions{Name: &foreground})
	if err != nil {
		t.Fatal(err)
	}
	sprite, _, err := scene2dLayer.CreateSprite(ctx, osbClient.Layer2dSpriteCreateOptions{
		Origin:      &origin,
		TexturePath: "sb/dot.png",
	},
	)
	if err != nil {
		t.Fatal(err)
	}
	name := "root"
	root, _, err := scene2d.CreateNode(
		ctx,
		osbClient.Node2dCreateOptions{Name: &name},
	)
	if err != nil {
		t.Fatal(err)
	}
	child := node2dFromValue(t, sprite.Value())
	added, _, err := root.AddChild(
		ctx,
		osbClient.Object2dAddChildOptions{
			Child: osb.Node2dAsNode2dChild(child),
		},
	)
	if err != nil {
		t.Fatal(err)
	}
	sceneModel := osb.Scene2d{
		Root: node2dFromValue(t, added.Value()),
	}
	sceneClient := osbClientRuntime.NewScene2dWithValue(sceneModel)
	defer sceneClient.Close()
	if _, _, err := sceneClient.TimeRange(ctx); err != nil {
		t.Fatal(err)
	}
	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()
	sceneValue := osb.NewScene()
	sceneValue.SetScene2d(sceneModel)
	storyboard, _, err := sb.GenerateScene(
		ctx,
		osbClient.SceneGenerateOptions{Scene: *sceneValue},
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
		osbClient.CreateSpriteOptions{Path: "sb/dot.png", Origin: osb.OSBORIGIN_CENTRE},
	)
	if err != nil {
		t.Fatal(err)
	}
	if _, err := sprite.Command(
		context.Background(),
		osbClient.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_MOVE,
			StartTime: 0,
			EndTime:   1000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start:     ptr(vectorValue(0, 0)),
			End:       ptr(vectorValue(100, 0)),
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
