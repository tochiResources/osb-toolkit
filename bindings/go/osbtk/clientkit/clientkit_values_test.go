package clientkit_test

import (
	"context"
	"encoding/json"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
	"math"
	"os"
	"testing"
)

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
		actual, _, err := client.Helpers.Call(ctx, osbClient.HelperOptions{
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

	duration, _, err := client.Helpers.Call(ctx, osbClient.HelperOptions{
		Name:  "timeline.durationOf",
		Input: map[string]any{"timeline": corpus.Timeline.Input},
	})
	if err != nil {
		t.Fatal(err)
	}
	if value, ok := duration.(float64); !ok || math.Abs(value-corpus.Timeline.Duration) > 1e-6 {
		t.Fatalf("timeline duration: %v", duration)
	}
	flushed, _, err := client.Helpers.Call(ctx, osbClient.HelperOptions{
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
	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()

	origin := osbtk.OSBORIGIN_CENTRE
	leaf, _, err := sb.CreateSprite(ctx, osbClient.GeneratorSpriteCreateOptions{
		Dimension:   osbtk.SCENEKIND_SCENE2D,
		TexturePath: "sb/2d.png",
		Origin:      &origin,
	})
	if err != nil {
		t.Fatal(err)
	}
	subtree, _, err := client.Scene2d.AddChild(ctx, osbClient.Scene2dAddChildOptions{
		Child: leaf.GetNode2d(),
		Scene: osbtk.Scene2d{},
	})
	if err != nil {
		t.Fatal(err)
	}

	node, _, err := sb.CreateSprite(ctx, osbClient.GeneratorSpriteCreateOptions{
		Dimension:   osbtk.SCENEKIND_SCENE3D,
		TexturePath: "sb/3d.png",
	})
	if err != nil {
		t.Fatal(err)
	}
	node3d := node.GetNode3d()
	node3d.Scene2d = *osbtk.NewNullableScene2d(subtree)
	scene, _, err := client.Scene3d.AddChild(ctx, osbClient.Scene3dAddChildOptions{
		Child: node3d,
		Scene: osbtk.Scene3d{Nodes: []osbtk.Node3d{}},
	})
	if err != nil {
		t.Fatal(err)
	}
	if _, _, err := client.Scene3d.TimeRange(ctx, osbClient.Scene3dTimeRangeOptions{Scene: *scene}); err != nil {
		t.Fatal(err)
	}
	five := 5.0
	baked, _, err := client.Scene3d.Generate(ctx, osbClient.Scene3dGenerateOptions{
		Input: osbtk.Scene3d{
			Nodes: scene.Nodes,
			Camera: &osbtk.Camera3d{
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
