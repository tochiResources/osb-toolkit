package clientkit_test

import (
	"context"
	"encoding/json"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"math"
	"os"
	"strings"
	"testing"
)

func TestReadOnlyCollectionIndexesAndSortIndex(t *testing.T) {
	ctx := context.Background()
	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()
	name := "Foreground"
	layer, _, err := sb.GetLayer(ctx, osbClient.LayerHandleOptions{Name: &name})
	if err != nil {
		t.Fatal(err)
	}
	if _, _, err := layer.CreateSprite(ctx, osbClient.CreateSpriteOptions{Path: "sb/first.png", Origin: osb.OSBORIGIN_CENTRE}); err != nil {
		t.Fatal(err)
	}
	second, _, err := layer.CreateSprite(ctx, osbClient.CreateSpriteOptions{Path: "sb/second.png", Origin: osb.OSBORIGIN_CENTRE})
	if err != nil {
		t.Fatal(err)
	}
	info, _, err := second.Info(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if info.Index != 1 || info.Sprite != 1 {
		t.Fatalf("sprite info indexes: %+v", info)
	}
	listed, _, err := layer.Sprites(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if listed.Sprites[0].Index != 0 || listed.Sprites[1].Index != 1 {
		t.Fatalf("layer sprites indexes: %+v", listed.Sprites)
	}
	storyboard, _, err := sb.Storyboard(ctx)
	if err != nil {
		t.Fatal(err)
	}
	for layerIndex, storyboardLayer := range storyboard.Layers {
		if int(storyboardLayer.Index) != layerIndex {
			t.Fatalf("layer %d index: %d", layerIndex, storyboardLayer.Index)
		}
		for spriteIndex, sprite := range storyboardLayer.Sprites {
			if int(sprite.Index) != spriteIndex {
				t.Fatalf("layer %d sprite %d index: %d", layerIndex, spriteIndex, sprite.Index)
			}
		}
	}

	node := osb.NewNode2d()
	node.SetName("root")
	if node.Index != 0 {
		t.Fatalf("node index: %d", node.Index)
	}
	encoded, err := json.Marshal(node)
	if err != nil {
		t.Fatal(err)
	}
	if strings.Contains(string(encoded), "\"index\"") {
		t.Fatalf("readonly index was serialized: %s", encoded)
	}
	parsed := osb.Node2d{}
	if err := json.Unmarshal([]byte(`{"index":3}`), &parsed); err != nil {
		t.Fatal(err)
	}
	if parsed.Index != 3 {
		t.Fatalf("parsed node index: %d", parsed.Index)
	}
	node3d := osb.NewNode3d()
	node3d.SetSortIndex(7)
	encoded, err = json.Marshal(node3d)
	if err != nil {
		t.Fatal(err)
	}
	if !strings.Contains(string(encoded), `"sortIndex":7`) {
		t.Fatalf("sortIndex was not serialized: %s", encoded)
	}
}

func TestStoryboardFieldAndPlayfieldConventions(t *testing.T) {
	client := newClient(t)
	ctx := context.Background()
	if got := client.StoryboardField.SizeCompact(); got.X != 640 || got.Y != 480 {
		t.Fatalf("compact size: %+v", got)
	}
	if got := client.StoryboardField.SizeWidescreen(); got.X != 854 || got.Y != 480 {
		t.Fatalf("widescreen size: %+v", got)
	}
	if got := client.OsuPlayfield.Size(); got.X != 512 || got.Y != 384 {
		t.Fatalf("playfield size: %+v", got)
	}
	if got := client.OsuPlayfield.StoryboardSize(); got.X != 640 || got.Y != 480 {
		t.Fatalf("storyboard size: %+v", got)
	}
	if got := client.OsuPlayfield.StoryboardWidescreenSize(); got.X != 854 || got.Y != 480 {
		t.Fatalf("widescreen storyboard size: %+v", got)
	}
	if got := client.OsuPlayfield.StoryboardOffset(); got.X != 64 || got.Y != 56 {
		t.Fatalf("storyboard offset: %+v", got)
	}
	if got := client.OsuPlayfield.HitobjectStackingOffset(); got != 6.4 {
		t.Fatalf("stacking offset: %v", got)
	}
	if got := client.OsuPlayfield.StoryboardWidescreenBounds(); got.Min.X != -107 || got.Max.X != 747 {
		t.Fatalf("widescreen bounds: %+v", got)
	}
	offset, _, err := client.OsuPlayfield.GetStoryboardOffset(ctx)
	if err != nil || offset.X != 64 || offset.Y != 56 {
		t.Fatalf("storyboard offset op: %+v, %v", offset, err)
	}
	stacking, _, err := client.OsuPlayfield.GetHitobjectStackingOffset(ctx)
	if err != nil || stacking != 6.4 {
		t.Fatalf("stacking offset op: %v, %v", stacking, err)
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
	ctx := context.Background()
	scene2dClient := osbClientRuntime.NewScene2d()
	defer scene2dClient.Close()
	origin := osb.OSBORIGIN_CENTRE
	foreground := "Foreground"
	scene2dClientLayer, _, err := scene2dClient.GetLayer2d(ctx, osbClient.LayerHandleOptions{Name: &foreground})
	if err != nil {
		t.Fatal(err)
	}
	leaf, _, err := scene2dClientLayer.CreateSprite(ctx, osbClient.Layer2dSpriteCreateOptions{
		TexturePath: "sb/2d.png",
		Origin:      &origin,
	})
	if err != nil {
		t.Fatal(err)
	}
	subtreeClient, _, err := scene2dClient.CreateNode(ctx, osbClient.Node2dCreateOptions{Name: stringPtr("root")})
	if err != nil {
		t.Fatal(err)
	}
	withLeaf, _, err := subtreeClient.AddChild(ctx, osbClient.Object2dAddChildOptions{
		Child: osb.Node2dAsNode2dChild(node2dFromValue(t, leaf.Value())),
	})
	if err != nil {
		t.Fatal(err)
	}
	subtree := osb.Scene2d{Root: node2dFromValue(t, withLeaf.Value())}

	scene3dClient := osbClientRuntime.NewScene3d()
	defer scene3dClient.Close()
	foreground = "Foreground"
	scene3dClientLayer, _, err := scene3dClient.GetLayer3d(ctx, osbClient.LayerHandleOptions{Name: &foreground})
	if err != nil {
		t.Fatal(err)
	}
	nodeClient, _, err := scene3dClientLayer.CreateSprite(ctx, osbClient.Layer3dSpriteCreateOptions{
		TexturePath: "sb/3d.png",
	})
	if err != nil {
		t.Fatal(err)
	}
	node3d := *node3dFromValue(t, nodeClient.Value())
	node3d.SetScene2d(subtree)
	sceneRoot, _, err := scene3dClient.AddChild(ctx, osbClient.Object3dAddChildOptions{
		Child: osb.Node3dAsNode3dChild(&node3d),
	})
	if err != nil {
		t.Fatal(err)
	}
	sceneRootValue, ok := sceneRoot.Value().(*osb.Object3d)
	if !ok {
		t.Fatalf("scene3d root value: %T", sceneRoot.Value())
	}
	sceneModel := osb.Scene3d{Nodes: sceneRootValue.Children}
	sceneWithValue := osbClientRuntime.NewScene3dWithValue(sceneModel)
	defer sceneWithValue.Close()
	if _, _, err := sceneWithValue.TimeRange(ctx); err != nil {
		t.Fatal(err)
	}
	generator, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer generator.Close()
	baked, _, err := generator.GenerateScene(ctx, osbClient.SceneGenerateOptions{
		Scene: sceneValue(nil, &sceneModel),
	})
	if err != nil {
		t.Fatal(err)
	}
	paths := map[string]bool{}
	for _, layer := range baked.Layers {
		for _, sprite := range layer.Sprites {
			paths[sprite.TexturePath] = true
		}
	}
	if !paths["sb/3d.png"] || !paths["sb/2d.png"] {
		t.Fatalf("baked sprites: %+v", baked.Layers)
	}
}
