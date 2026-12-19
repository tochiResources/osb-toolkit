package moe.tochi.osbtk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import com.google.gson.reflect.TypeToken;
import moe.tochi.osbtk.api.EasingAPI;
import moe.tochi.osbtk.api.GeneratorAPI;
import moe.tochi.osbtk.api.TimelineAPI;
import moe.tochi.osbtk.bridge.BridgeInterceptor;
import moe.tochi.osbtk.bridge.NativeBridge;
import moe.tochi.osbtk.client.BooleanOptions;
import moe.tochi.osbtk.client.CommandOptions;
import moe.tochi.osbtk.client.CreateAnimationOptions;
import moe.tochi.osbtk.client.CreateSampleOptions;
import moe.tochi.osbtk.client.CreateSpriteOptions;
import moe.tochi.osbtk.client.EasingStretchEasingOptions;
import moe.tochi.osbtk.client.HelperOptions;
import moe.tochi.osbtk.client.LayerHandleOptions;
import moe.tochi.osbtk.client.RandomIntOptions;
import moe.tochi.osbtk.client.SpriteTimeOptions;
import moe.tochi.osbtk.client.runtime.Animation;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.Group;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sample;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.BooleanOperation;
import moe.tochi.osbtk.model.BakeOptions;
import moe.tochi.osbtk.model.BakedStoryboard;
import moe.tochi.osbtk.model.Camera3d;
import moe.tochi.osbtk.model.CommandRequest;
import moe.tochi.osbtk.model.CommandRequestKind;
import moe.tochi.osbtk.model.CommandValue;
import moe.tochi.osbtk.model.CreateSpriteRequest;
import moe.tochi.osbtk.model.CurveKind;
import moe.tochi.osbtk.model.CurveSpec;
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.FftRequest;
import moe.tochi.osbtk.model.Handle;
import moe.tochi.osbtk.model.HitObjectKind;
import moe.tochi.osbtk.model.ImageInfo;
import moe.tochi.osbtk.model.IntResult;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.Node3d;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.OptimizeOptions;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.RenderShapesRequest;
import moe.tochi.osbtk.model.RgbaColor;
import moe.tochi.osbtk.model.Scene2d;
import moe.tochi.osbtk.model.Scene2dTimeRangeResult;
import moe.tochi.osbtk.model.Scene3d;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Shape;
import moe.tochi.osbtk.model.ShapeKind;
import moe.tochi.osbtk.model.Sprite2d;
import moe.tochi.osbtk.model.SpriteInfo;
import moe.tochi.osbtk.model.SpriteState;
import moe.tochi.osbtk.model.SpriteTimeRequest;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.StoryboardLayer;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import okhttp3.OkHttpClient;
import org.junit.jupiter.api.Test;


import static moe.tochi.osbtk.SdkTestSupport.*;

/** The Java SDK (Core): generated models and clients driven through the native bridge. */
class OsbTKSdkCoreTest {
    @Test
    void exposesTheNativeVersion() {
        assertFalse(osb.version().isEmpty());
    }

    @Test
    void parsesABeatmapIntoTheTypedModel() throws Exception {
        Beatmap beatmap = moe.tochi.osbtk.client.core.Parsing.parseOsu(OSU);
        assertEquals("song.mp3", beatmap.getAudioFilename());
        assertEquals(HitObjectKind.CIRCLE, beatmap.getHitObjects().get(0).getKind());
    }

    @Test
    void storyboarding3dReusesTheStoryboardingSurface() throws Exception {
        Beatmap beatmap = osb.Storyboarding3d.parseOsu(OSU);
        assertEquals("song.mp3", beatmap.getAudioFilename());
    }

    @Test
    void appliesEasing() throws Exception {
        assertEquals(
                0.25,
                moe.tochi.osbtk.client.core.Easing.applyEasing(OsbEasing.IN_QUAD, 0.5),
                1e-6);
    }

    @Test
    void createStoryboardScopesAndClosesTheRuntime() throws Exception {
        Generator[] captured = new Generator[1];
        Storyboard storyboard =
                osb.Storyboarding.createStoryboard(
                        sb -> {
                            captured[0] = sb;
                            sb.getLayer("Foreground")
                                   .createSprite("sb/dot.png", OsbOrigin.CENTRE);
                        });
        assertTrue(storyboard.getLayers().stream().anyMatch(layer -> layer.getIdentifier().equals("Foreground")));
        assertTrue(captured[0].isClosed());

        Generator[] custom = new Generator[1];
        Storyboard customStoryboard =
                osb.Storyboarding.createStoryboard(
                        StoryboardOptions.builder().width(800.0).height(600.0).build(),
                        sb -> {
                            custom[0] = sb;
                            sb.getLayer("Foreground")
                                   .createSprite("sb/custom.png", OsbOrigin.CENTRE);
                        });
        assertTrue(customStoryboard.getLayers().stream().anyMatch(layer -> layer.getIdentifier().equals("Foreground")));
        assertTrue(custom[0].isClosed());

        Generator[] throwing = new Generator[1];
        assertThrows(
                IllegalStateException.class,
                () ->
                        osb.Storyboarding.createStoryboard(
                                sb -> {
                                    throwing[0] = sb;
                                    throw new IllegalStateException("callback failure");
                                }));
        assertTrue(throwing[0].isClosed());
    }

    @Test
    void createStoryboardCanLeaveTheRuntimeOpen() throws Exception {
        Generator[] kept = new Generator[1];
        Storyboard storyboard =
                osb.Storyboarding.createStoryboard(
                        StoryboardOptions.builder()
                                .width(640.0)
                                .height(480.0)
                                .dispose(false)
                                .build(),
                        sb -> {
                            kept[0] = sb;
                            sb.getLayer("Foreground")
                                   .createSprite("sb/kept.png", OsbOrigin.CENTRE);
                        });
        assertTrue(storyboard.getLayers().stream().anyMatch(layer -> layer.getIdentifier().equals("Foreground")));
        assertFalse(kept[0].isClosed());
        kept[0].close();
        assertTrue(kept[0].isClosed());

        Generator[] thrown = new Generator[1];
        assertThrows(
                IllegalStateException.class,
                () ->
                        osb.Storyboarding.createStoryboard(
                                StoryboardOptions.builder().dispose(false).build(),
                                sb -> {
                                    thrown[0] = sb;
                                    throw new IllegalStateException("kept failure");
                                }));
        assertFalse(thrown[0].isClosed());
        thrown[0].close();
    }

    @Test
    void resolvesLayersThroughGetLayer() throws Exception {
        try (Generator sb = new Generator()) {
            int created = sb
                    .getLayer(
                            LayerHandleOptions.builder()
                                    .name("Lyrics")
                                    .osbLayer(OsbLayer.OVERLAY)
                                    .build())
                    .handle();
            assertTrue(created >= 0);
            Storyboard storyboard = sb.storyboard();
            StoryboardLayer lyrics = storyboard.getLayers().stream()
                    .filter(layer -> layer.getIdentifier().equals("Lyrics"))
                    .findFirst()
                    .orElseThrow();
            assertEquals(OsbLayer.OVERLAY, lyrics.getOsbLayer());

            int again = sb.getLayer("Lyrics", OsbLayer.PASS).handle();
            assertEquals(created, again);
            Storyboard unchanged = sb.storyboard();
            StoryboardLayer lyricsAgain = unchanged.getLayers().stream()
                    .filter(layer -> layer.getIdentifier().equals("Lyrics"))
                    .findFirst()
                    .orElseThrow();
            assertEquals(OsbLayer.OVERLAY, lyricsAgain.getOsbLayer());

            int hud = sb.getLayer("Hud", OsbLayer.PASS).handle();
            int hudAgain = sb.getLayer("Hud", OsbLayer.FAIL).handle();
            assertEquals(hud, hudAgain);
            StoryboardLayer hudLayer = sb.storyboard().getLayers().stream()
                    .filter(layer -> layer.getIdentifier().equals("Hud"))
                    .findFirst()
                    .orElseThrow();
            assertEquals(OsbLayer.PASS, hudLayer.getOsbLayer());

            assertEquals(sb.getLayer(0).handle(), sb.getLayer("Background").handle());
            assertEquals(
                    sb.getLayer(0, OsbLayer.FOREGROUND).handle(),
                    sb.getLayer("Foreground").handle());
            Layer foreground = sb.getLayer(0, OsbLayer.FOREGROUND);
            foreground.createSprite("sb/indexed.png", OsbOrigin.CENTRE);
            Sprite named =
                    foreground.createSprite("sb/named.png", OsbOrigin.CENTRE);
            assertNotNull(named);
            assertEquals(1, named.sprite());
        }
    }

    @Test
    void drivesTheStoryboardThroughTheGeneratedClient() throws Exception {
        try (Generator sb = new Generator()) {
            Sprite sprite =
                    sb.getLayer("Foreground")
                            .createSprite("sb/dot.png", OsbOrigin.CENTRE);
            sprite.command(
                    CommandOptions.builder()
                            .kind(CommandRequestKind.MOVE)
                            .startTime(0.0)
                            .endTime(1000.0)
                            .easing(OsbEasing.NONE)
                            .start(CommandValue.vector2(new Vector2().x(0.0).y(0.0)))
                            .end(CommandValue.vector2(new Vector2().x(100.0).y(0.0)))
                            .build());
            sprite.flipH(0.0, 1000.0);
            sprite.flipV(0.0, 1000.0);
            SpriteState state = sprite.stateAt(500.0);
            assertEquals(50.0, state.getPosition().getX(), 0.1);
            assertTrue(state.getFlipH());
            assertTrue(state.getFlipV());
        }
    }

    @Test
    void drivesTheHandleBoundOsbClient() throws Exception {
        try (Generator sb = new Generator()) {
            Layer layer = sb.getLayer("Foreground");
            assertTrue(Layer.instanceOf(layer));

            Sprite sprite =
                    layer.createSprite(
                            CreateSpriteOptions.builder()
                                    .path("sb/dot.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());
            assertTrue(Sprite.instanceOf(sprite));

            sprite.command(
                    CommandOptions.builder()
                            .kind(CommandRequestKind.MOVE)
                            .startTime(0.0)
                            .endTime(1000.0)
                            .easing(OsbEasing.NONE)
                            .start(CommandValue.vector2(new Vector2().x(0.0).y(0.0)))
                            .end(CommandValue.vector2(new Vector2().x(100.0).y(0.0)))
                            .build());
            SpriteState state = sprite.stateAt(SpriteTimeOptions.builder().time(500.0).build());
            assertEquals(50.0, state.getPosition().getX(), 0.1);
        }
    }

    @Test
    void acceptsInlineAndAmplifiedCubicBezierCommandEasings() throws Exception {
        try (Generator sb = new Generator()) {
            Layer layer = sb.getLayer("Foreground");
            Sprite sprite =
                    layer.createSprite(
                            CreateSpriteOptions.builder()
                                    .path("sb/dot.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());
            CubicBezierEasing amplified = new CubicBezierEasing(0.42, 0.0, 0.58, 1.0, 2.0);
            assertEquals(0.42, amplified.getX1(), 1e-6);
            assertEquals(2.0, amplified.getIntensity(), 1e-6);
            sprite.fade(amplified, 0.0, 1000.0, 0.0, 1.0);
            sprite.moveX(new double[] {0.42, 0.0, 0.58, 1.0}, 0.0, 1000.0, 0.0, 1.0);
            SpriteState early =
                    sprite.stateAt(
                            SpriteTimeOptions.builder().time(250.0).build());
            assertTrue(early.getOpacity() < 0.05);
            assertTrue(early.getPosition().getX() > 0.15);
            assertTrue(early.getPosition().getX() < 0.16);
        }
    }

    @Test
    void drivesTypedAnimationAndSampleHandles() throws Exception {
        try (Generator sb = new Generator()) {
            Layer layer = sb.getLayer("Foreground");

            Animation animation =
                    layer.createAnimation(
                            CreateAnimationOptions.builder()
                                    .path("sb/anim.png")
                                    .frames(2)
                                    .frameDelay(100.0)
                                    .loopType(OsbLoopType.LOOP_FOREVER)
                                    .origin(OsbOrigin.CENTRE)
                                    .position(new Vector2().x(0.0).y(0.0))
                                    .build());
            assertTrue(Animation.instanceOf(animation));
            SpriteInfo info = animation.info();
            assertEquals("sb/anim.png", info.getTexturePath());
            assertNotNull(info.getAnimation());
            assertEquals(2, info.getAnimation().getFrames().intValue());
            assertEquals(1, animation.frameAt(125.0).getFrame().intValue());
            assertEquals(200.0, animation.loopDuration(), 1e-4);
            assertEquals(0.0, animation.endTime(), 1e-4);
            assertEquals("sb/anim1.png", animation.texturePathAt(100.0));

            Sample sample =
                    layer.createSample(
                            CreateSampleOptions.builder()
                                    .path("audio/hit.wav")
                                    .time(500.0)
                                    .volume(80.0)
                                    .build());
            assertTrue(Sample.instanceOf(sample));
            assertEquals("audio/hit.wav", sample.info().getPath());
            assertEquals(80.0, sample.info().getVolume(), 1e-4);
            assertFalse(sample.info().getExclude());
            sample.setExclude(true);
            assertEquals(1, layer.samples().getSamples().size());
            assertTrue(layer.samples().getSamples().get(0).getExclude());
            assertTrue(sample.writeOsb().contains("audio/hit.wav"));
            assertEquals(1, layer.sprites().getSprites().size());
            assertEquals("sb/anim.png", layer.sprites().getSprites().get(0).getTexturePath());
        }
    }

    @Test
    void exposesReadOnlyCollectionIndexes() throws Exception {
        try (Generator sb = new Generator()) {
            Layer layer = sb.getLayer("Foreground");
            layer.createSprite("sb/first.png", OsbOrigin.CENTRE);
            Sprite second = layer.createSprite("sb/second.png", OsbOrigin.CENTRE);
            assertEquals(0, layer.sprites().getSprites().get(0).getIndex().intValue());
            assertEquals(1, second.info().getIndex().intValue());
            Storyboard storyboard = sb.storyboard();
            for (int layerIndex = 0; layerIndex < storyboard.getLayers().size(); layerIndex++) {
                StoryboardLayer storyboardLayer = storyboard.getLayers().get(layerIndex);
                assertEquals(layerIndex, storyboardLayer.getIndex().intValue());
                for (int spriteIndex = 0; spriteIndex < storyboardLayer.getSprites().size(); spriteIndex++) {
                    assertEquals(
                            spriteIndex,
                            storyboardLayer.getSprites().get(spriteIndex).getIndex().intValue());
                }
            }
        }
        Node2d node = new Node2d().name("root");
        assertEquals(0, node.getIndex().intValue());
        Node2d parsed = Node2d.fromJson("{\"index\":3,\"name\":\"n\"}");
        assertEquals(3, parsed.getIndex().intValue());
    }

}
