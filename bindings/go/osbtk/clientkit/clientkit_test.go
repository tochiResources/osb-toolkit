package clientkit_test

import (
	"context"
	"encoding/json"
	"math"
	"os"
	"testing"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	clean "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
)

func newClient(t *testing.T) *clientkit.Client {
	t.Helper()
	client, err := clientkit.New()
	if err != nil {
		t.Fatal(err)
	}
	return client
}

func TestScene2dValueOps(t *testing.T) {
	client := newClient(t)
	ctx := context.Background()

	name := "root"
	root, _, err := client.Scene2d.CreateNode(ctx, clean.Scene2dCreateNodeOptions{Name: &name})
	if err != nil {
		t.Fatal(err)
	}
	sprite, _, err := client.Scene2d.CreateSprite(ctx, clean.Scene2dCreateSpriteOptions{
		TexturePath: "sb/dot.png",
		Origin:      osbtk.OSBORIGIN_CENTRE,
	})
	if err != nil {
		t.Fatal(err)
	}
	scene, _, err := client.Scene2d.AddChild(ctx, clean.Scene2dAddChildOptions{
		Child: *sprite,
		Scene: osbtk.Scene2dInput{Root: root},
	})
	if err != nil {
		t.Fatal(err)
	}
	if _, _, err := client.Scene2d.TimeRange(ctx, clean.Scene2dTimeRangeOptions{Scene: *scene}); err != nil {
		t.Fatal(err)
	}
	storyboard, _, err := client.Scene2d.Generate(ctx, clean.Scene2dGenerateOptions{Input: *scene})
	if err != nil {
		t.Fatal(err)
	}
	sprites := 0
	for _, layer := range storyboard.Layers {
		sprites += len(layer.Sprites)
	}
	if sprites != 1 {
		t.Fatalf("2D sprites: %d", sprites)
	}
}

func TestTypedEasingAndTimelineHelpers(t *testing.T) {
	client := newClient(t)
	ctx := context.Background()

	amplified, err := client.Helpers.AmplifyEasing(ctx, "InQuad", 0.5, 0.0)
	if err != nil {
		t.Fatal(err)
	}
	if amplified < 0.5-1e-6 || amplified > 0.5+1e-6 {
		t.Fatalf("amplified easing: %f", amplified)
	}
	samples, err := client.Helpers.SampleEasing(ctx, "InQuad", 5)
	if err != nil {
		t.Fatal(err)
	}
	if len(samples) != 5 {
		t.Fatalf("easing samples: %+v", samples)
	}
	duration, err := client.Helpers.TimelineDuration(ctx, map[string]any{
		"clips": []any{map[string]any{
			"start": 0.0,
			"channel": map[string]any{"keys": []any{
				map[string]any{"time": 0.0, "value": []float64{0.0}},
				map[string]any{"time": 100.0, "value": []float64{1.0}},
			}},
		}},
	})
	if err != nil {
		t.Fatal(err)
	}
	if duration != 100 {
		t.Fatalf("timeline duration: %f", duration)
	}
	flushed, err := client.Helpers.FlushTimeline(ctx, map[string]any{"clips": []any{}})
	if err != nil {
		t.Fatal(err)
	}
	if _, ok := flushed["clips"]; !ok {
		t.Fatalf("flushed timeline: %+v", flushed)
	}

	scene := map[string]any{
		"nodes": []any{map[string]any{
			"sprite": "sb/dot.png",
			"position": []any{
				map[string]any{"time": 0.0, "value": []float64{0.0, 0.0, 0.0}},
				map[string]any{"time": 100.0, "value": []float64{100.0, 0.0, 0.0}},
			},
		}},
	}
	eased, err := client.Helpers.ApplyEasingToScene(ctx, scene, "InQuad", 4)
	if err != nil {
		t.Fatal(err)
	}
	nodes, ok := eased["nodes"].([]any)
	if !ok || len(nodes) != 1 {
		t.Fatalf("eased scene: %+v", eased)
	}
	retimed, err := client.Helpers.RetimeScene(ctx, eased, 2.0, 0.0)
	if err != nil {
		t.Fatal(err)
	}
	if _, ok := retimed["nodes"]; !ok {
		t.Fatalf("retimed scene: %+v", retimed)
	}

	look, err := client.Helpers.LookAt(
		ctx,
		[]float64{0.0, 0.0, 0.0},
		[]float64{0.0, 0.0, 10.0},
		[]float64{0.0, 1.0, 0.0},
	)
	if err != nil {
		t.Fatal(err)
	}
	for _, component := range look {
		if component < -1e-6 || component > 1e-6 {
			t.Fatalf("look at: %+v", look)
		}
	}
	trails, err := client.Helpers.Trail(ctx, map[string]any{
		"keys": []any{
			map[string]any{"time": 0.0, "value": []float64{0.0, 0.0, 0.0}},
			map[string]any{"time": 100.0, "value": []float64{10.0, 0.0, 0.0}},
		},
	}, 3, 100.0)
	if err != nil {
		t.Fatal(err)
	}
	if len(trails) != 3 {
		t.Fatalf("trails: %+v", trails)
	}
	text, err := client.Helpers.Text(ctx, "AB", map[string]any{
		"lineHeight": 16.0,
		"glyphs": map[string]any{
			"A": map[string]any{"sprite": "sb/a.png", "advance": 10.0, "width": 8.0, "height": 12.0},
			"B": map[string]any{"sprite": "sb/b.png", "advance": 9.0, "width": 8.0, "height": 12.0},
		},
	}, map[string]any{})
	if err != nil {
		t.Fatal(err)
	}
	if glyphs, ok := text["glyphs"].([]any); !ok || len(glyphs) != 2 {
		t.Fatalf("text: %+v", text)
	}
}

func TestGoldenEasingAndTimeline(t *testing.T) {
	data, err := os.ReadFile("../../../../crates/osb-runtime/tests/golden/helpers/easing_timeline.json")
	if err != nil {
		t.Fatal(err)
	}
	var corpus struct {
		Easing []struct {
			Name     string         `json:"name"`
			Input    map[string]any `json:"input"`
			Expected any            `json:"expected"`
		} `json:"easing"`
		Timeline struct {
			Input    map[string]any `json:"input"`
			Duration float64        `json:"duration"`
			Flush    map[string]any `json:"flush"`
		} `json:"timeline"`
	}
	if err := json.Unmarshal(data, &corpus); err != nil {
		t.Fatal(err)
	}
	client := newClient(t)
	ctx := context.Background()
	for _, testCase := range corpus.Easing {
		actual, _, err := client.Helpers.Call(ctx, clean.HelperOptions{
			Name:  "easing." + testCase.Name,
			Input: testCase.Input,
		})
		if err != nil {
			t.Fatalf("%s: %v", testCase.Name, err)
		}
		switch expected := testCase.Expected.(type) {
		case float64:
			value, ok := actual.(float64)
			if !ok || math.Abs(value-expected) > 1e-6 {
				t.Fatalf("%s: %v vs %v", testCase.Name, actual, expected)
			}
		case []any:
			values, ok := actual.([]any)
			if !ok || len(values) != len(expected) {
				t.Fatalf("%s: %v vs %v", testCase.Name, actual, expected)
			}
			for index, want := range expected {
				value, ok := values[index].(float64)
				if !ok || math.Abs(value-want.(float64)) > 1e-6 {
					t.Fatalf("%s[%d]: %v vs %v", testCase.Name, index, values[index], want)
				}
			}
		}
	}

	duration, _, err := client.Helpers.Call(ctx, clean.HelperOptions{
		Name:  "timeline.durationOf",
		Input: map[string]any{"timeline": corpus.Timeline.Input},
	})
	if err != nil {
		t.Fatal(err)
	}
	if value, ok := duration.(float64); !ok || math.Abs(value-corpus.Timeline.Duration) > 1e-6 {
		t.Fatalf("timeline duration: %v", duration)
	}
	flushed, _, err := client.Helpers.Call(ctx, clean.HelperOptions{
		Name:  "timeline.flushTimeline",
		Input: map[string]any{"timeline": corpus.Timeline.Input},
	})
	if err != nil {
		t.Fatal(err)
	}
	actualClips := flushed.(map[string]any)["clips"].([]any)
	expectedClips := corpus.Timeline.Flush["clips"].([]any)
	if len(actualClips) != len(expectedClips) {
		t.Fatalf("flushed clips: %v", actualClips)
	}
	for index, expected := range expectedClips {
		expectedKeys := expected.(map[string]any)["channel"].(map[string]any)["keys"].([]any)
		actualKeys := actualClips[index].(map[string]any)["channel"].(map[string]any)["keys"].([]any)
		if len(actualKeys) != len(expectedKeys) {
			t.Fatalf("clip %d keys: %v", index, actualKeys)
		}
		for key, expectedKey := range expectedKeys {
			want := expectedKey.(map[string]any)["time"].(float64)
			got := actualKeys[key].(map[string]any)["time"].(float64)
			if math.Abs(got-want) > 1e-6 {
				t.Fatalf("clip %d key %d: %f vs %f", index, key, got, want)
			}
		}
	}
}

func TestScene3dEmbedsScene2d(t *testing.T) {
	client := newClient(t)
	ctx := context.Background()

	leaf, _, err := client.Scene2d.CreateSprite(ctx, clean.Scene2dCreateSpriteOptions{
		TexturePath: "sb/2d.png",
		Origin:      osbtk.OSBORIGIN_CENTRE,
	})
	if err != nil {
		t.Fatal(err)
	}
	subtree, _, err := client.Scene2d.AddChild(ctx, clean.Scene2dAddChildOptions{
		Child: *leaf,
		Scene: osbtk.Scene2dInput{},
	})
	if err != nil {
		t.Fatal(err)
	}

	node, _, err := client.Scene3d.CreateSprite(ctx, clean.Scene3dCreateSpriteOptions{
		TexturePath: "sb/3d.png",
	})
	if err != nil {
		t.Fatal(err)
	}
	node.Scene2d = *osbtk.NewNullableScene2dInput(subtree)
	scene, _, err := client.Scene3d.AddChild(ctx, clean.Scene3dAddChildOptions{
		Child: *node,
		Scene: osbtk.Scene3dInput{Nodes: []osbtk.Node3dInput{}},
	})
	if err != nil {
		t.Fatal(err)
	}
	if _, _, err := client.Scene3d.TimeRange(ctx, clean.Scene3dTimeRangeOptions{Scene: *scene}); err != nil {
		t.Fatal(err)
	}
	five := 5.0
	baked, _, err := client.Scene3d.Generate(ctx, clean.Scene3dGenerateOptions{
		Input: osbtk.Scene3dInput{
			Nodes: scene.Nodes,
			Camera: &osbtk.Camera3dInput{
				Position: []osbtk.Keyframe3{{Time: 0, Value: []float64{0, 0, five}}},
			},
		},
	})
	if err != nil {
		t.Fatal(err)
	}
	paths := map[string]bool{}
	for _, sprite := range baked.Sprites {
		paths[sprite.SpritePath] = true
	}
	if !paths["sb/3d.png"] || !paths["sb/2d.png"] {
		t.Fatalf("baked sprites: %+v", baked.Sprites)
	}
}
