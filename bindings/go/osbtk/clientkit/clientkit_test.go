package clientkit_test

import (
	"context"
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
