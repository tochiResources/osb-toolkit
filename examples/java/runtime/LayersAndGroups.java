package runtime;

import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.osb;
import moe.tochi.osbtk.client.CreateAnimationOptions;
import moe.tochi.osbtk.client.runtime.Animation;
import moe.tochi.osbtk.client.runtime.Group;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.SamplesResult;
import moe.tochi.osbtk.model.GroupIndexesResult;
import moe.tochi.osbtk.model.SpritesResult;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.Vector2;
import examples.Examples;

/** Layer listings, depth/index controls, flush/discard and nested groups. */
public final class LayersAndGroups {
    private LayersAndGroups() {}

    public static void main(String[] args) throws Exception {
        osb.Storyboarding.createStoryboard(
                StoryboardOptions.builder().width(640.0).height(480.0).build(),
                sb -> {
                    Layer foreground =
                            sb.getLayer("Foreground");

                    // Layers hold sprites, animations and samples.
                    Sprite sprite =
                            foreground.createSprite(
                                    "sb/dot.png", OsbOrigin.CENTRE, new Vector2().x(320.0).y(240.0));

                    SpriteInfo spriteInfo = sprite.info();

                    Animation animation =
                            foreground.createAnimation(
                                    CreateAnimationOptions.builder()
                                            .path("sb/frame.png")
                                            .frames(4)
                                            .frameDelay(50.0)
                                            .loopType(OsbLoopType.LOOP_FOREVER)
                                            .origin(OsbOrigin.CENTRE)
                                            .position(new Vector2().x(100.0).y(100.0))
                                            .build());

                    SpriteInfo animationInfo = animation.info();

                    Sprite animationSprite =
                            sb.sprite(animationInfo.getLayer(), animationInfo.getSprite());

                    animationSprite.fade(OsbEasing.NONE, 0.0, 1000.0, 0.0, 1.0);
                    foreground.createSample("audio/hit.wav", 500.0, 80.0);

                    // List what the layer holds, then change its draw order among the other layers.
                    SpritesResult sprites = foreground.sprites();
                    SamplesResult samples = foreground.samples();
                    GroupIndexesResult indexesBefore = foreground.indexes();
                    foreground.moveToTop();
                    foreground.moveToBottom();
                    foreground.reverseDepth(true);
                    foreground.changePosition(OsbLayer.FOREGROUND);

                    // A group collects sprites inside the layer and is moved, flushed or discarded
                    // as one.
                    Group group = foreground.createGroup();
                    group.addIndex(2.0);
                    GroupIndexesResult groupIndexes = group.indexes();

                    // `flush` writes pending objects to the storyboard; `discardSprite` and
                    // `discard` remove them instead.
                    int flushed = foreground.flush();

                    Sprite discardTarget = foreground.createSprite(
                            "sb/extra.png", OsbOrigin.CENTRE);

                    SpriteInfo discardTargetInfo = discardTarget.info();
                    boolean discardedSprite = foreground.discardSprite(discardTargetInfo.getSprite());
                    Sprite groupChild = group.createSprite("sb/group.png", OsbOrigin.CENTRE);
                    SpriteInfo groupChildInfo = groupChild.info();
                    int discardedLayerCount = group.discard();

                    System.out.println(
                            Examples.map(
                                    "spriteName", spriteInfo.getName(),
                                    "animation", animationInfo.getTexturePath(),
                                    "sprites", sprites.getSprites().size(),
                                    "samples", samples.getSamples().size(),
                                    "indexesBefore", indexesBefore,
                                    "groupIndexes", groupIndexes,
                                    "flushed", flushed,
                                    "discardedSprite", discardedSprite,
                                    "groupChild", groupChildInfo.getTexturePath(),
                                    "discardedLayerCount", discardedLayerCount));
        });
    }
}
