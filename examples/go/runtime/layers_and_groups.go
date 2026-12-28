//go:build ignore

// Layer listings, depth/index controls, flush/discard and nested groups.
//
// Run from examples/go:
//   go run ./runtime/layers_and_groups.go

package main

import (
	"context"

	helpers "github.com/tochiResources/osb-toolkit/examples/go"
	"github.com/tochiResources/osb-toolkit/packages/go/osb"
	options "github.com/tochiResources/osb-toolkit/packages/go/osb/client/options"
	osbClientRuntime "github.com/tochiResources/osb-toolkit/packages/go/osb/client/runtime"
	"github.com/tochiResources/osb-toolkit/packages/go/osb/clientkit"
)

func main() {
	ctx := context.Background()

	err := clientkit.CreateStoryboard(func(sb *osbClientRuntime.Generator) error {
		foreground, _, err := sb.GetLayer(ctx, options.LayerHandleOptions{
			Name: helpers.Ptr("Foreground"),
		})

		if err != nil {
			panic(err)
		}

		// Layers hold sprites, animations and samples.
		sprite, _, err := foreground.CreateSprite(ctx, options.CreateSpriteOptions{
			Path:     "sb/dot.png",
			Origin:   osb.OSBORIGIN_CENTRE,
			Position: &osb.Vector2{X: 320, Y: 240},
		})

		if err != nil {
			panic(err)
		}

		spriteInfo, _, err := sprite.Info(ctx)
		if err != nil {
			panic(err)
		}

		animation, _, err := foreground.CreateAnimation(ctx, options.CreateAnimationOptions{
			Path:       "sb/frame.png",
			Frames:     4,
			FrameDelay: 50,
			LoopType:   osb.OSBLOOPTYPE_LOOP_FOREVER,
			Origin:     osb.OSBORIGIN_CENTRE,
			Position:   osb.Vector2{X: 100, Y: 100},
		})

		if err != nil {
			panic(err)
		}

		animationInfo, _, err := animation.Info(ctx)
		if err != nil {
			panic(err)
		}

		animationSprite := sb.Sprite(animationInfo.Layer, animationInfo.Sprite)

		if _, err := animationSprite.Command(ctx, options.CommandOptions{
			Kind:      osb.COMMANDREQUESTKIND_FADE,
			StartTime: 0,
			EndTime:   1000,
			Easing:    osb.OsbEasingValue(osb.OSBEASING_NONE),
			Start: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 0,
			}},

			End: &osb.CommandValue{CommandValueScalar: &osb.CommandValueScalar{
				Kind:  "scalar",
				Value: 1,
			}},
		}); err != nil {
			panic(err)
		}

		if _, _, err := foreground.CreateSample(ctx, options.CreateSampleOptions{
			Path: "audio/hit.wav", Time: 500, Volume: helpers.Ptr(80.0),
		}); err != nil {
			panic(err)
		}

		// List what the layer holds, then change its draw order among the other layers.
		sprites, _, err := foreground.Sprites(ctx)
		if err != nil {
			panic(err)
		}

		samples, _, err := foreground.Samples(ctx)
		if err != nil {
			panic(err)
		}

		indexesBefore, _, err := foreground.Indexes(ctx)
		if err != nil {
			panic(err)
		}

		if _, err := foreground.MoveToTop(ctx); err != nil {
			panic(err)
		}

		if _, err := foreground.MoveToBottom(ctx); err != nil {
			panic(err)
		}

		if _, err := foreground.ReverseDepth(ctx, options.GroupReverseDepthOptions{
			Value: true,
		}); err != nil {
			panic(err)
		}

		if _, err := foreground.ChangePosition(ctx, options.GroupChangePositionOptions{
			OsbLayer: osb.OSBLAYER_FOREGROUND,
		}); err != nil {
			panic(err)
		}

		// A group collects sprites inside the layer and is moved, flushed or discarded as one.
		group, _, err := foreground.CreateGroup(ctx)
		if err != nil {
			panic(err)
		}

		if _, err := group.AddIndex(ctx, options.GroupAddIndexOptions{Index: 2}); err != nil {
			panic(err)
		}

		groupIndexes, _, err := group.Indexes(ctx)
		if err != nil {
			panic(err)
		}

		// `flush` writes pending objects to the storyboard; `discardSprite` and `discard` remove
		// them instead.
		flushed, _, err := foreground.Flush(ctx)
		if err != nil {
			panic(err)
		}

		discardTarget, _, err := foreground.CreateSprite(ctx, options.CreateSpriteOptions{
			Path: "sb/extra.png", Origin: osb.OSBORIGIN_CENTRE,
		})

		if err != nil {
			panic(err)
		}

		discardTargetInfo, _, err := discardTarget.Info(ctx)
		if err != nil {
			panic(err)
		}

		discardedSprite, _, err := foreground.DiscardSprite(ctx, discardTargetInfo.Sprite)
		if err != nil {
			panic(err)
		}

		groupChild, _, err := group.CreateSprite(ctx, options.CreateSpriteOptions{
			Path: "sb/group.png", Origin: osb.OSBORIGIN_CENTRE,
		})

		if err != nil {
			panic(err)
		}

		groupChildInfo, _, err := groupChild.Info(ctx)
		if err != nil {
			panic(err)
		}

		discardedLayerCount, _, err := group.Discard(ctx)
		if err != nil {
			panic(err)
		}

		helpers.Print(map[string]any{
			"spriteName":          spriteInfo.Name,
			"animation":           animationInfo.TexturePath,
			"sprites":             len(sprites.Sprites),
			"samples":             len(samples.Samples),
			"indexesBefore":       indexesBefore,
			"groupIndexes":        groupIndexes,
			"flushed":             flushed,
			"discardedSprite":     discardedSprite,
			"groupChild":          groupChildInfo.TexturePath,
			"discardedLayerCount": discardedLayerCount,
		})

		return nil
	})

	if err != nil {
		panic(err)
	}
}
