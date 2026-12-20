package clientkit_test

import (
	"context"
	"errors"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	osbClient "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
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
			Origin: osb.OSBORIGIN_CENTRE,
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
	options := osbClient.NewCreateSpriteOptions("sb/dot.png", osb.OSBORIGIN_CENTRE)
	if options.Path != "sb/dot.png" || options.Origin != osb.OSBORIGIN_CENTRE {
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
	ctx := context.Background()
	scene2d := osbClientRuntime.NewScene2d()
	defer scene2d.Close()
	name := "root"
	root, _, err := scene2d.CreateNode(ctx, osbClient.Node2dCreateOptions{Name: &name})
	if err != nil {
		t.Fatal(err)
	}
	origin := osb.OSBORIGIN_CENTRE
	foreground := "Foreground"
	scene2dLayer, _, err := scene2d.GetLayer2d(ctx, osbClient.LayerHandleOptions{Name: &foreground})
	if err != nil {
		t.Fatal(err)
	}
	sprite, _, err := scene2dLayer.CreateSprite(ctx, osbClient.Layer2dSpriteCreateOptions{
		TexturePath: "sb/dot.png",
		Origin:      &origin,
	})
	if err != nil {
		t.Fatal(err)
	}
	child := node2dFromValue(t, sprite.Value())
	added, _, err := root.AddChild(ctx, osbClient.Object2dAddChildOptions{
		Child: osb.Node2dAsNode2dChild(child),
	})
	if err != nil {
		t.Fatal(err)
	}
	sceneModel := osb.Scene2d{Root: node2dFromValue(t, added.Value())}
	sceneClient := osbClientRuntime.NewScene2dWithValue(sceneModel)
	defer sceneClient.Close()
	if _, _, err := sceneClient.TimeRange(ctx); err != nil {
		t.Fatal(err)
	}
	generator, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer generator.Close()
	storyboard, _, err := generator.GenerateScene(ctx, osbClient.SceneGenerateOptions{
		Scene: sceneValue(&sceneModel, nil),
	})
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
	ctx := context.Background()
	sb, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	createdLayer, _, err := sb.GetLayer(ctx, osbClient.LayerHandleOptions{Name: stringPtr("Foreground")})
	if err != nil {
		t.Fatal(err)
	}
	origin := osb.OSBORIGIN_CENTRE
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
	var genericLayer osb.StoryboardLayer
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
	node2dChild := osb.StoryboardSpriteAsNode2dChild(&genericSprite)
	layer2dChild := osb.StoryboardLayerAsNode2dChild(&genericLayer)
	node3dChild := osb.StoryboardSpriteAsNode3dChild(&genericSprite)
	layer3dChild := osb.StoryboardLayerAsNode3dChild(&genericLayer)

	rootName := "root"
	scene2dClient := osbClientRuntime.NewScene2d()
	defer scene2dClient.Close()
	rootClient, _, err := scene2dClient.CreateNode(ctx, osbClient.Node2dCreateOptions{Name: &rootName})
	if err != nil {
		t.Fatal(err)
	}
	withChildren, _, err := rootClient.AddChildren(ctx, osbClient.Object2dAddChildrenOptions{
		Children: []osb.Node2dChild{node2dChild, layer2dChild},
	})
	if err != nil {
		t.Fatal(err)
	}
	rootValue, ok := withChildren.Value().(*osb.Object2d)
	if !ok || rootValue == nil {
		t.Fatalf("scene2d root value: %T", withChildren.Value())
	}
	if len(rootValue.Children) != 2 {
		t.Fatalf("scene2d children: %+v", rootValue.Children)
	}
	if rootValue.Children[0].Index != 0 || rootValue.Children[1].Index != 1 {
		t.Fatalf("scene2d indexes: %+v", rootValue.Children)
	}
	if rootValue.Children[0].GetSprite().TexturePath != "sb/dot.png" {
		t.Fatalf("scene2d sprite: %+v", rootValue.Children[0])
	}
	if rootValue.Children[1].GetLayer() != osb.OSBLAYER_FOREGROUND ||
		len(rootValue.Children[1].Children) != 1 {
		t.Fatalf("scene2d group: %+v", rootValue.Children[1])
	}
	scene2dModel := osb.Scene2d{Root: node2dFromValue(t, rootValue)}
	generator, err := osbClientRuntime.NewGenerator(640.0, 480)
	if err != nil {
		t.Fatal(err)
	}
	defer generator.Close()
	baked2d, _, err := generator.GenerateScene(ctx, osbClient.SceneGenerateOptions{
		Scene: sceneValue(&scene2dModel, nil),
	})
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
	node2dClient := osbClientRuntime.NewNode2dWithValue(osb.Node2d{Name: *osb.NewNullableString(&rootName)})
	defer node2dClient.Close()
	node2d, _, err := node2dClient.AddChild(ctx, osbClient.Object2dAddChildOptions{Child: node2dChild})
	if err != nil {
		t.Fatal(err)
	}
	node2dValue, ok := node2d.Value().(*osb.Object2d)
	if !ok || len(node2dValue.Children) != 1 {
		t.Fatalf("node2d children: %+v", node2d.Value())
	}
	object2dClient := osbClientRuntime.NewObject2dWithValue(*osb.NewObject2dWithDefaults())
	defer object2dClient.Close()
	object2d, _, err := object2dClient.AddChildren(ctx, osbClient.Object2dAddChildrenOptions{
		Children: []osb.Node2dChild{layer2dChild},
	})
	if err != nil {
		t.Fatal(err)
	}
	object2dValue, ok := object2d.Value().(*osb.Object2d)
	if !ok || len(object2dValue.Children) != 1 || len(object2dValue.Children[0].Children) != 1 {
		t.Fatalf("object2d children: %+v", object2d.Value())
	}

	scene3dClient := osbClientRuntime.NewScene3dWithValue(osb.Scene3d{Nodes: []osb.Node3d{}})
	defer scene3dClient.Close()
	scene3dRoot, _, err := scene3dClient.AddChildren(ctx, osbClient.Object3dAddChildrenOptions{
		Children: []osb.Node3dChild{node3dChild, layer3dChild},
	})
	if err != nil {
		t.Fatal(err)
	}
	scene3dValue, ok := scene3dRoot.Value().(*osb.Object3d)
	if !ok || len(scene3dValue.Children) != 2 {
		t.Fatalf("scene3d nodes: %+v", scene3dRoot.Value())
	}
	if scene3dValue.Children[0].Index != 0 || scene3dValue.Children[0].GetKind() != osb.NODE3DKIND_SPRITE ||
		scene3dValue.Children[0].GetSprite() != "sb/dot.png" {
		t.Fatalf("scene3d sprite: %+v", scene3dValue.Children[0])
	}
	if scene3dValue.Children[1].GetKind() != osb.NODE3DKIND_GROUP ||
		scene3dValue.Children[1].GetLayer() != osb.OSBLAYER_FOREGROUND ||
		!scene3dValue.Children[1].GetChildrenInheritLayer() ||
		len(scene3dValue.Children[1].Children) != 1 {
		t.Fatalf("scene3d group: %+v", scene3dValue.Children[1])
	}
	bakeOptions := osb.NewBakeOptions()
	bakeOptions.SetEndTime(0)
	scene3dModel := osb.Scene3d{Nodes: scene3dValue.Children, Options: bakeOptions}
	baked3d, _, err := generator.GenerateScene(ctx, osbClient.SceneGenerateOptions{
		Scene: sceneValue(nil, &scene3dModel),
	})
	if err != nil {
		t.Fatal(err)
	}
	found3d := false
	for _, layer := range baked3d.Layers {
		for _, sprite := range layer.Sprites {
			found3d = found3d || sprite.TexturePath == "sb/dot.png"
		}
	}
	if !found3d {
		t.Fatalf("baked 3d sprites: %+v", baked3d.Layers)
	}
	node3dClient := osbClientRuntime.NewNode3dWithValue(osb.Node3d{})
	defer node3dClient.Close()
	node3d, _, err := node3dClient.AddChildren(ctx, osbClient.Object3dAddChildrenOptions{
		Children: []osb.Node3dChild{node3dChild},
	})
	if err != nil {
		t.Fatal(err)
	}
	node3dValue, ok := node3d.Value().(*osb.Object3d)
	if !ok || len(node3dValue.Children) != 1 || node3dValue.Children[0].GetKind() != osb.NODE3DKIND_SPRITE {
		t.Fatalf("node3d children: %+v", node3d.Value())
	}
	object3dClient := osbClientRuntime.NewObject3dWithValue(osb.Object3d{})
	defer object3dClient.Close()
	object3d, _, err := object3dClient.AddChild(ctx, osbClient.Object3dAddChildOptions{
		Child: layer3dChild,
	})
	if err != nil {
		t.Fatal(err)
	}
	object3dValue, ok := object3d.Value().(*osb.Object3d)
	if !ok || len(object3dValue.Children) != 1 || object3dValue.Children[0].GetKind() != osb.NODE3DKIND_GROUP {
		t.Fatalf("object3d children: %+v", object3d.Value())
	}
	camera := osb.Node3d{}
	camera.SetIsCamera(true)
	cameraClient := osbClientRuntime.NewNode3dWithValue(osb.Node3d{})
	defer cameraClient.Close()
	if _, _, err := cameraClient.AddChildren(ctx, osbClient.Object3dAddChildrenOptions{
		Children: []osb.Node3dChild{osb.Node3dAsNode3dChild(&camera)},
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
