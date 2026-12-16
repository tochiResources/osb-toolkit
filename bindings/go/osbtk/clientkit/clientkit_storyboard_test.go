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
		Child: osbtk.Node2dAsNode2dChild(sprite),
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

func TestAddChildrenWithGenericStoryboardSpritesAndLayers(t *testing.T) {
	client := newClient(t)
	ctx := context.Background()
	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	createdLayer, _, err := sb.GetLayer(ctx, osbClient.LayerHandleOptions{Name: stringPtr("Foreground")})
	if err != nil {
		t.Fatal(err)
	}
	origin := osbtk.OSBORIGIN_CENTRE
	if _, _, err := createdLayer.CreateSprite(ctx, osbClient.CreateSpriteOptions{
		Path:   "sb/dot.png",
		Origin: origin,
	}); err != nil {
		t.Fatal(err)
	}
	storyboard, _, err := sb.Storyboard(ctx)
	sb.Close()
	if err != nil {
		t.Fatal(err)
	}
	var genericLayer osbtk.StoryboardLayer
	for _, candidate := range storyboard.Layers {
		if candidate.Identifier == "Foreground" {
			genericLayer = candidate
			break
		}
	}
	if len(genericLayer.Sprites) != 1 {
		t.Fatalf("generic sprites: %+v", genericLayer.Sprites)
	}
	genericSprite := genericLayer.Sprites[0]
	node2dChild := osbtk.StoryboardSpriteAsNode2dChild(&genericSprite)
	layer2dChild := osbtk.StoryboardLayerAsNode2dChild(&genericLayer)
	node3dChild := osbtk.StoryboardSpriteAsNode3dChild(&genericSprite)
	layer3dChild := osbtk.StoryboardLayerAsNode3dChild(&genericLayer)

	rootName := "root"
	scene2d, _, err := client.Scene2d.AddChildren(ctx, osbClient.Scene2dAddChildrenOptions{
		Children: []osbtk.Node2dChild{node2dChild, layer2dChild},
		Scene:    osbtk.Scene2d{Root: &osbtk.Node2d{Name: *osbtk.NewNullableString(&rootName)}},
	})
	if err != nil {
		t.Fatal(err)
	}
	if scene2d.Root == nil || len(scene2d.Root.Children) != 2 {
		t.Fatalf("scene2d children: %+v", scene2d.Root)
	}
	if scene2d.Root.Children[0].Index != 0 || scene2d.Root.Children[1].Index != 1 {
		t.Fatalf("scene2d indexes: %+v", scene2d.Root.Children)
	}
	if scene2d.Root.Children[0].GetSprite().TexturePath != "sb/dot.png" {
		t.Fatalf("scene2d sprite: %+v", scene2d.Root.Children[0])
	}
	if scene2d.Root.Children[1].GetLayer() != osbtk.OSBLAYER_FOREGROUND ||
		len(scene2d.Root.Children[1].Children) != 1 {
		t.Fatalf("scene2d group: %+v", scene2d.Root.Children[1])
	}
	baked2d, _, err := client.Scene2d.Generate(ctx, osbClient.Scene2dGenerateOptions{Input: *scene2d})
	if err != nil {
		t.Fatal(err)
	}
	found2d := false
	for _, layer := range baked2d.Layers {
		for _, sprite := range layer.Sprites {
			found2d = found2d || sprite.TexturePath == "sb/dot.png"
		}
	}
	if !found2d {
		t.Fatalf("baked 2d sprites: %+v", baked2d.Layers)
	}
	node2d, _, err := client.Node2d.AddChild(ctx, osbClient.Node2dAddChildOptions{
		Child: node2dChild,
		Node:  osbtk.Node2d{Name: *osbtk.NewNullableString(&rootName)},
	})
	if err != nil {
		t.Fatal(err)
	}
	if len(node2d.Children) != 1 {
		t.Fatalf("node2d children: %+v", node2d.Children)
	}
	object2d, _, err := client.Object2d.AddChildren(ctx, osbClient.Node2dAddChildrenOptions{
		Children: []osbtk.Node2dChild{layer2dChild},
		Node:     osbtk.Node2d{Name: *osbtk.NewNullableString(&rootName)},
	})
	if err != nil {
		t.Fatal(err)
	}
	if len(object2d.Children) != 1 || len(object2d.Children[0].Children) != 1 {
		t.Fatalf("object2d children: %+v", object2d.Children)
	}

	scene3d, _, err := client.Scene3d.AddChildren(ctx, osbClient.Scene3dAddChildrenOptions{
		Children: []osbtk.Node3dChild{node3dChild, layer3dChild},
		Scene:    osbtk.Scene3d{Nodes: []osbtk.Node3d{}},
	})
	if err != nil {
		t.Fatal(err)
	}
	if len(scene3d.Nodes) != 2 {
		t.Fatalf("scene3d nodes: %+v", scene3d.Nodes)
	}
	if scene3d.Nodes[0].Index != 0 || scene3d.Nodes[0].GetKind() != osbtk.NODE3DKIND_SPRITE ||
		scene3d.Nodes[0].GetSprite() != "sb/dot.png" {
		t.Fatalf("scene3d sprite: %+v", scene3d.Nodes[0])
	}
	if scene3d.Nodes[1].GetKind() != osbtk.NODE3DKIND_GROUP ||
		scene3d.Nodes[1].GetLayer() != osbtk.OSBLAYER_FOREGROUND ||
		!scene3d.Nodes[1].GetChildrenInheritLayer() ||
		len(scene3d.Nodes[1].Children) != 1 {
		t.Fatalf("scene3d group: %+v", scene3d.Nodes[1])
	}
	bakeOptions := osbtk.NewBakeOptions()
	bakeOptions.SetEndTime(0)
	baked3d, _, err := client.Scene3d.Generate(ctx, osbClient.Scene3dGenerateOptions{
		Input: osbtk.Scene3d{Nodes: scene3d.Nodes, Options: bakeOptions},
	})
	if err != nil {
		t.Fatal(err)
	}
	found3d := false
	for _, sprite := range baked3d.Sprites {
		found3d = found3d || sprite.SpritePath == "sb/dot.png"
	}
	if !found3d {
		t.Fatalf("baked 3d sprites: %+v", baked3d.Sprites)
	}
	node3d, _, err := client.Node3d.AddChildren(ctx, osbClient.Node3dAddChildrenOptions{
		Children: []osbtk.Node3dChild{node3dChild},
		Node:     osbtk.Node3d{},
	})
	if err != nil {
		t.Fatal(err)
	}
	if len(node3d.Children) != 1 || node3d.Children[0].GetKind() != osbtk.NODE3DKIND_SPRITE {
		t.Fatalf("node3d children: %+v", node3d.Children)
	}
	object3d, _, err := client.Object3d.AddChild(ctx, osbClient.Node3dAddChildOptions{
		Child: layer3dChild,
		Node:  osbtk.Node3d{},
	})
	if err != nil {
		t.Fatal(err)
	}
	if len(object3d.Children) != 1 || object3d.Children[0].GetKind() != osbtk.NODE3DKIND_GROUP {
		t.Fatalf("object3d children: %+v", object3d.Children)
	}
	camera := osbtk.Node3d{}
	camera.SetIsCamera(true)
	if _, _, err := client.Scene3d.AddChildren(ctx, osbClient.Scene3dAddChildrenOptions{
		Children: []osbtk.Node3dChild{osbtk.Node3dAsNode3dChild(&camera)},
		Scene:    osbtk.Scene3d{Nodes: []osbtk.Node3d{}},
	}); err == nil {
		t.Fatal("expected camera child rejection")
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
