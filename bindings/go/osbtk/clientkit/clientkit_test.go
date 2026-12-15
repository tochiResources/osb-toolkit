package clientkit_test

import (
	"context"
	"encoding/json"
	"errors"
	"math"
	"os"
	"strings"
	"testing"

	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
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

func TestCreateStoryboardScopesAndClosesRuntime(t *testing.T) {
	ctx := context.Background()
	var captured *osbClientRuntime.Generator
	err := clientkit.CreateStoryboard(func(instance *osbClientRuntime.Generator) error {
		captured = instance
		layer, _, err := instance.GetLayer(ctx, osbClient.LayerHandleOptions{Name: stringPtr("Foreground")})
		if err != nil {
			return err
		}
		_, _, err = layer.CreateSprite(ctx, osbClient.CreateSpriteOptions{
			Path:   "sb/dot.png",
			Origin: osbtk.OSBORIGIN_CENTRE,
		})
		return err
	})
	if err != nil {
		t.Fatal(err)
	}
	if captured == nil || !captured.Closed() {
		t.Fatal("runtime was not closed after clientkit.CreateStoryboard")
	}

	var custom *osbClientRuntime.Generator
	err = clientkit.CreateStoryboardWithOptions(
		clientkit.StoryboardOptions{Width: 800, Height: 600},
		func(instance *osbClientRuntime.Generator) error {
			custom = instance
			return nil
		},
	)
	if err != nil {
		t.Fatal(err)
	}
	if custom == nil || !custom.Closed() {
		t.Fatal("runtime was not closed after CreateStoryboardWithOptions")
	}

	var throwing *osbClientRuntime.Generator
	sentinel := errors.New("callback failure")
	err = clientkit.CreateStoryboard(func(instance *osbClientRuntime.Generator) error {
		throwing = instance
		return sentinel
	})
	if !errors.Is(err, sentinel) {
		t.Fatalf("callback error: %v", err)
	}
	if throwing == nil || !throwing.Closed() {
		t.Fatal("runtime was not closed after callback error")
	}

	keepDispose := false
	var kept *osbClientRuntime.Generator
	err = clientkit.CreateStoryboardWithOptions(
		clientkit.StoryboardOptions{Width: 640, Height: 480, Dispose: &keepDispose},
		func(instance *osbClientRuntime.Generator) error {
			kept = instance
			var disposable clientkit.Disposable = instance
			_ = disposable
			return nil
		},
	)
	if err != nil {
		t.Fatal(err)
	}
	if kept == nil || kept.Closed() {
		t.Fatal("runtime was closed despite Dispose=false")
	}
	kept.Close()
	if !kept.Closed() {
		t.Fatal("runtime was not closed manually")
	}

	var keptOnError *osbClientRuntime.Generator
	err = clientkit.CreateStoryboardWithOptions(
		clientkit.StoryboardOptions{Dispose: &keepDispose},
		func(instance *osbClientRuntime.Generator) error {
			keptOnError = instance
			return sentinel
		},
	)
	if !errors.Is(err, sentinel) {
		t.Fatalf("keep callback error: %v", err)
	}
	if keptOnError == nil || keptOnError.Closed() {
		t.Fatal("runtime was closed on error despite Dispose=false")
	}
	keptOnError.Close()
}

func TestScene2dValueOps(t *testing.T) {
	client := newClient(t)
	ctx := context.Background()

	name := "root"
	root, _, err := client.Scene2d.CreateNode(ctx, osbClient.Scene2dCreateNodeOptions{Name: &name})
	if err != nil {
		t.Fatal(err)
	}
	origin := osbtk.OSBORIGIN_CENTRE
	sprite, _, err := client.Generator.CreateSprite(ctx, osbClient.GeneratorSpriteCreateOptions{
		Dimension:   osbtk.SCENEKIND_SCENE2D,
		TexturePath: "sb/dot.png",
		Origin:      &origin,
	})
	if err != nil {
		t.Fatal(err)
	}
	scene, _, err := client.Scene2d.AddChild(ctx, osbClient.Scene2dAddChildOptions{
		Child: sprite.GetNode2d(),
		Scene: osbtk.Scene2dInput{Root: root},
	})
	if err != nil {
		t.Fatal(err)
	}
	if _, _, err := client.Scene2d.TimeRange(ctx, osbClient.Scene2dTimeRangeOptions{Scene: *scene}); err != nil {
		t.Fatal(err)
	}
	storyboard, _, err := client.Scene2d.Generate(ctx, osbClient.Scene2dGenerateOptions{Input: *scene})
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

	origin := osbtk.OSBORIGIN_CENTRE
	leaf, _, err := client.Generator.CreateSprite(ctx, osbClient.GeneratorSpriteCreateOptions{
		Dimension:   osbtk.SCENEKIND_SCENE2D,
		TexturePath: "sb/2d.png",
		Origin:      &origin,
	})
	if err != nil {
		t.Fatal(err)
	}
	subtree, _, err := client.Scene2d.AddChild(ctx, osbClient.Scene2dAddChildOptions{
		Child: leaf.GetNode2d(),
		Scene: osbtk.Scene2dInput{},
	})
	if err != nil {
		t.Fatal(err)
	}

	node, _, err := client.Generator.CreateSprite(ctx, osbClient.GeneratorSpriteCreateOptions{
		Dimension:   osbtk.SCENEKIND_SCENE3D,
		TexturePath: "sb/3d.png",
	})
	if err != nil {
		t.Fatal(err)
	}
	node3d := node.GetNode3d()
	node3d.Scene2d = *osbtk.NewNullableScene2dInput(subtree)
	scene, _, err := client.Scene3d.AddChild(ctx, osbClient.Scene3dAddChildOptions{
		Child: node3d,
		Scene: osbtk.Scene3dInput{Nodes: []osbtk.Node3dInput{}},
	})
	if err != nil {
		t.Fatal(err)
	}
	if _, _, err := client.Scene3d.TimeRange(ctx, osbClient.Scene3dTimeRangeOptions{Scene: *scene}); err != nil {
		t.Fatal(err)
	}
	five := 5.0
	baked, _, err := client.Scene3d.Generate(ctx, osbClient.Scene3dGenerateOptions{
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

func TestResolvesLayersThroughGetLayer(t *testing.T) {
	ctx := context.Background()
	sb, err := osbClientRuntime.NewGenerator(nil, 640, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()

	overlay := osbtk.OSBLAYER_OVERLAY
	layer, _, err := sb.GetLayer(ctx, osbClient.LayerHandleOptions{Name: stringPtr("Lyrics"), OsbLayer: &overlay})
	if err != nil {
		t.Fatal(err)
	}
	if _, _, err := layer.CreateSprite(
		ctx,
		osbClient.CreateSpriteOptions{Path: "sb/lyrics.png", Origin: osbtk.OSBORIGIN_CENTRE},
	); err != nil {
		t.Fatal(err)
	}
	storyboard, _, err := sb.Storyboard(ctx)
	if err != nil {
		t.Fatal(err)
	}
	var lyrics *osbtk.StoryboardLayer
	for index := range storyboard.Layers {
		if storyboard.Layers[index].Identifier == "Lyrics" {
			lyrics = &storyboard.Layers[index]
			break
		}
	}
	if lyrics == nil || lyrics.OsbLayer != osbtk.OSBLAYER_OVERLAY || len(lyrics.Sprites) != 1 {
		t.Fatalf("created layer: %+v", lyrics)
	}

	pass := osbtk.OSBLAYER_PASS
	hud, _, err := sb.GetLayer(
		ctx,
		osbClient.LayerHandleOptions{Name: stringPtr("Hud"), OsbLayer: &pass},
	)
	if err != nil {
		t.Fatal(err)
	}
	fail := osbtk.OSBLAYER_FAIL
	hudAgain, _, err := sb.GetLayer(
		ctx,
		osbClient.LayerHandleOptions{Name: stringPtr("Hud"), OsbLayer: &fail},
	)
	if err != nil {
		t.Fatal(err)
	}
	if hud.Handle() != hudAgain.Handle() {
		t.Fatalf("layer handles: %d vs %d", hud.Handle(), hudAgain.Handle())
	}
	storyboard, _, err = sb.Storyboard(ctx)
	if err != nil {
		t.Fatal(err)
	}
	var hudLayer *osbtk.StoryboardLayer
	for index := range storyboard.Layers {
		if storyboard.Layers[index].Identifier == "Hud" {
			hudLayer = &storyboard.Layers[index]
			break
		}
	}
	if hudLayer == nil || hudLayer.OsbLayer != osbtk.OSBLAYER_PASS {
		t.Fatalf("resolved layer: %+v", hudLayer)
	}
	background, _, err := sb.GetLayer(ctx, osbClient.LayerHandleOptions{Index: int32Ptr(0)})
	if err != nil {
		t.Fatal(err)
	}
	backgroundByName, _, err := sb.GetLayer(
		ctx,
		osbClient.LayerHandleOptions{Name: stringPtr("Background")},
	)
	if err != nil {
		t.Fatal(err)
	}
	if background.Handle() != backgroundByName.Handle() {
		t.Fatalf("index lookup: %d vs %d", background.Handle(), backgroundByName.Handle())
	}
	foreground, _, err := sb.GetLayer(
		ctx,
		osbClient.LayerHandleOptions{Index: int32Ptr(0), OsbLayer: &[]osbtk.OsbLayer{osbtk.OSBLAYER_FOREGROUND}[0]},
	)
	if err != nil {
		t.Fatal(err)
	}
	foregroundByName, _, err := sb.GetLayer(
		ctx,
		osbClient.LayerHandleOptions{Name: stringPtr("Foreground")},
	)
	if err != nil {
		t.Fatal(err)
	}
	if foreground.Handle() != foregroundByName.Handle() {
		t.Fatalf("filtered index lookup: %d vs %d", foreground.Handle(), foregroundByName.Handle())
	}
}

func stringPtr(value string) *string { return &value }
func int32Ptr(value int32) *int32    { return &value }

func TestTypedAnimationAndSampleHandles(t *testing.T) {
	ctx := context.Background()
	sb, err := osbClientRuntime.NewGenerator(nil, 640, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()

	layer, _, err := sb.GetLayer(ctx, osbClient.LayerHandleOptions{Name: stringPtr("Foreground")})
	if err != nil {
		t.Fatal(err)
	}
	animation, _, err := layer.CreateAnimation(ctx, osbClient.CreateAnimationOptions{
		Path:       "sb/anim.png",
		Frames:     2,
		FrameDelay: 100.0,
		LoopType:   osbtk.OSBLOOPTYPE_LOOP_FOREVER,
		Origin:     osbtk.OSBORIGIN_CENTRE,
		Position:   osbtk.Vector2{X: 0, Y: 0},
	})
	if err != nil {
		t.Fatal(err)
	}
	if !osbClientRuntime.IsAnimation(animation) {
		t.Fatal("not an animation")
	}
	info, _, err := animation.Info(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if info.TexturePath != "sb/anim.png" || !info.HasAnimation() {
		t.Fatalf("animation info: %+v", info)
	}
	if meta := info.GetAnimation(); meta.Frames != 2 || meta.FrameDelay != 100.0 {
		t.Fatalf("animation meta: %+v", meta)
	}
	frame, _, err := animation.FrameAt(ctx, osbClient.SpriteTimeOptions{Time: 125.0})
	if err != nil {
		t.Fatal(err)
	}
	if frame.Frame != 1 {
		t.Fatalf("frame at 125: %d", frame.Frame)
	}
	loopDuration, _, err := animation.LoopDuration(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if loopDuration != 200.0 {
		t.Fatalf("loop duration: %f", loopDuration)
	}
	endTime, _, err := animation.EndTime(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if endTime != 0.0 {
		t.Fatalf("end time: %f", endTime)
	}
	texture, _, err := animation.TexturePathAt(ctx, osbClient.SpriteTimeOptions{Time: 100.0})
	if err != nil {
		t.Fatal(err)
	}
	if texture != "sb/anim1.png" {
		t.Fatalf("texture path: %s", texture)
	}

	volume := 80.0
	sample, _, err := layer.CreateSample(ctx, osbClient.CreateSampleOptions{
		Path:   "audio/hit.wav",
		Time:   500.0,
		Volume: &volume,
	})
	if err != nil {
		t.Fatal(err)
	}
	if !osbClientRuntime.IsSample(sample) {
		t.Fatal("not a sample")
	}
	sampleInfo, _, err := sample.Info(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if sampleInfo.Path != "audio/hit.wav" || sampleInfo.Volume != 80.0 || sampleInfo.Exclude {
		t.Fatalf("sample info: %+v", sampleInfo)
	}
	if _, err := sample.SetExclude(ctx, osbClient.SampleExcludeOptions{Exclude: true}); err != nil {
		t.Fatal(err)
	}
	samples, _, err := layer.Samples(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if len(samples.Samples) != 1 || !samples.Samples[0].Exclude {
		t.Fatalf("samples: %+v", samples.Samples)
	}
	line, _, err := sample.WriteOsb(ctx, osbClient.SampleWriteOsbOptions{})
	if err != nil {
		t.Fatal(err)
	}
	if !strings.Contains(line, "audio/hit.wav") {
		t.Fatalf("sample line: %s", line)
	}
	sprites, _, err := layer.Sprites(ctx)
	if err != nil {
		t.Fatal(err)
	}
	if len(sprites.Sprites) != 1 || sprites.Sprites[0].TexturePath != "sb/anim.png" {
		t.Fatalf("sprites: %+v", sprites.Sprites)
	}
}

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
