package clientkit_test

import (
	"context"
	"errors"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk/clientkit"
	"testing"
)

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
		clientkit.StoryboardOptions{GeneratorContextOptions: osbClient.GeneratorContextOptions{Width: float64Ptr(800), Height: float64Ptr(600)}},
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
		clientkit.StoryboardOptions{GeneratorContextOptions: osbClient.GeneratorContextOptions{Width: float64Ptr(640), Height: float64Ptr(480)}, Dispose: &keepDispose},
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

func TestPositionalOverloads(t *testing.T) {
	options := osbClient.NewCreateSpriteOptions("sb/dot.png", osbtk.OSBORIGIN_CENTRE)
	if options.Path != "sb/dot.png" || options.Origin != osbtk.OSBORIGIN_CENTRE {
		t.Fatalf("positional options: %+v", options)
	}
	var captured *osbClientRuntime.Generator
	err := clientkit.CreateStoryboardWithSize(800, 600, func(instance *osbClientRuntime.Generator) error {
		captured = instance
		return nil
	})
	if err != nil {
		t.Fatal(err)
	}
	if captured == nil || !captured.Closed() {
		t.Fatal("runtime was not closed after CreateStoryboardWithSize")
	}
	err = clientkit.CreateStoryboardWithWidth(640, func(instance *osbClientRuntime.Generator) error {
		return nil
	})
	if err != nil {
		t.Fatal(err)
	}
}

func TestScene2dValueOps(t *testing.T) {
	client := newClient(t)
	ctx := context.Background()
	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer sb.Close()

	name := "root"
	root, _, err := client.Scene2d.CreateNode(ctx, osbClient.Scene2dCreateNodeOptions{Name: &name})
	if err != nil {
		t.Fatal(err)
	}
	origin := osbtk.OSBORIGIN_CENTRE
	sprite, _, err := client.Scene2d.CreateSprite(ctx, osbClient.Sprite2dCreateOptions{
		TexturePath: "sb/dot.png",
		Origin:      &origin,
	})
	if err != nil {
		t.Fatal(err)
	}
	_ = sb
	scene, _, err := client.Scene2d.AddChild(ctx, osbClient.Scene2dAddChildOptions{
		Child: *sprite,
		Scene: osbtk.Scene2d{Root: root},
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
