package clientkit_test

import (
	"context"
	"github.com/tochiResources/osb-toolkit/bindings/go/osbtk"
	osbClient "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/bindings/go/osbtk/client/runtime"
	"strings"
	"testing"
)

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
