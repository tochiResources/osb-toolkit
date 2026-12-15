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
import moe.tochi.osbtk.client.GeneratorSpriteCreateOptions;
import moe.tochi.osbtk.client.HelperOptions;
import moe.tochi.osbtk.client.LayerHandleOptions;
import moe.tochi.osbtk.client.RandomIntOptions;
import moe.tochi.osbtk.client.SpriteTimeOptions;
import moe.tochi.osbtk.client.runtime.Animation;
import moe.tochi.osbtk.client.runtime.Layer;
import moe.tochi.osbtk.client.runtime.Sample;
import moe.tochi.osbtk.client.runtime.Sprite;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.BooleanOperation;
import moe.tochi.osbtk.model.BakeOptionsInput;
import moe.tochi.osbtk.model.BakedStoryboard;
import moe.tochi.osbtk.model.Camera3dInput;
import moe.tochi.osbtk.model.CommandRequest;
import moe.tochi.osbtk.model.CreateSpriteRequest;
import moe.tochi.osbtk.model.CurveKind;
import moe.tochi.osbtk.model.CurveSpec;
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.CubicBezierEasing;
import moe.tochi.osbtk.model.Easing;
import moe.tochi.osbtk.model.FftRequest;
import moe.tochi.osbtk.model.Handle;
import moe.tochi.osbtk.model.HitObjectKind;
import moe.tochi.osbtk.model.ImageInfo;
import moe.tochi.osbtk.model.IntResult;
import moe.tochi.osbtk.model.Keyframe3;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbLoopType;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.OptimizeOptionsInput;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.PointListResult;
import moe.tochi.osbtk.model.RenderShapesRequest;
import moe.tochi.osbtk.model.RgbaColor;
import moe.tochi.osbtk.model.Scene2dInput;
import moe.tochi.osbtk.model.Scene2dTimeRangeResult;
import moe.tochi.osbtk.model.Scene3dInput;
import moe.tochi.osbtk.model.SceneKind;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.Shape;
import moe.tochi.osbtk.model.ShapeKind;
import moe.tochi.osbtk.model.Sprite2dInput;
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

/** The Java SDK: generated OpenAPI models and clients driven through the native bridge. */
class OsbTKSdkTest {
    private static final String OSU =
            "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n"
                    + "[TimingPoints]\n0,500,4,2,1,100,1,0\n"
                    + "[HitObjects]\n256,192,1000,1,0\n";

    private static ApiClient statelessClient() {
        OkHttpClient httpClient =
                new OkHttpClient.Builder()
                        .addInterceptor(new BridgeInterceptor(NativeBridge::exec))
                        .build();
        ApiClient apiClient = new ApiClient(httpClient);
        apiClient.setBasePath("http://osbtk.invalid");
        return apiClient;
    }

    @Test
    void exposesTheNativeVersion() {
        assertFalse(osb.version().isEmpty());
    }

    @Test
    void parsesABeatmapIntoTheTypedModel() throws Exception {
        Beatmap beatmap = osb.Parsing.parseOsu(OSU);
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
        assertEquals(0.25, osb.Core.applyEasing(Easing.IN_QUAD, 0.5), 1e-6);
    }

    @Test
    void createStoryboardScopesAndClosesTheRuntime() throws Exception {
        OsbRuntime[] captured = new OsbRuntime[1];
        Storyboard storyboard =
                osb.Storyboarding.createStoryboard(
                        sb -> {
                            captured[0] = sb;
                            new Layer(
                                            sb.layerApi(),
                                            sb.sprite(),
                                            sb.generator().getLayer("Foreground"))
                                    .createSprite("sb/dot.png", OsbOrigin.CENTRE);
                        });
        assertTrue(storyboard.getLayers().stream().anyMatch(layer -> layer.getIdentifier().equals("Foreground")));
        assertTrue(captured[0].isClosed());

        OsbRuntime[] custom = new OsbRuntime[1];
        Storyboard customStoryboard =
                osb.Storyboarding.createStoryboard(
                        StoryboardOptions.builder().width(800).height(600).build(),
                        sb -> {
                            custom[0] = sb;
                            new Layer(
                                            sb.layerApi(),
                                            sb.sprite(),
                                            sb.generator().getLayer("Foreground"))
                                    .createSprite("sb/custom.png", OsbOrigin.CENTRE);
                        });
        assertTrue(customStoryboard.getLayers().stream().anyMatch(layer -> layer.getIdentifier().equals("Foreground")));
        assertTrue(custom[0].isClosed());

        OsbRuntime[] throwing = new OsbRuntime[1];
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
        OsbRuntime[] kept = new OsbRuntime[1];
        Storyboard storyboard =
                osb.Storyboarding.createStoryboard(
                        StoryboardOptions.builder()
                                .width(640)
                                .height(480)
                                .dispose(false)
                                .build(),
                        sb -> {
                            kept[0] = sb;
                            new Layer(
                                            sb.layerApi(),
                                            sb.sprite(),
                                            sb.generator().getLayer("Foreground"))
                                    .createSprite("sb/kept.png", OsbOrigin.CENTRE);
                        });
        assertTrue(storyboard.getLayers().stream().anyMatch(layer -> layer.getIdentifier().equals("Foreground")));
        assertFalse(kept[0].isClosed());
        kept[0].close();
        assertTrue(kept[0].isClosed());

        OsbRuntime[] thrown = new OsbRuntime[1];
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
        try (OsbRuntime sb = new OsbRuntime()) {
            int created = sb
                    .generator()
                    .getLayer(
                            LayerHandleOptions.builder()
                                    .name("Lyrics")
                                    .osbLayer(OsbLayer.OVERLAY)
                                    .build());
            assertTrue(created >= 0);
            Storyboard storyboard = sb.generator().storyboard();
            StoryboardLayer lyrics = storyboard.getLayers().stream()
                    .filter(layer -> layer.getIdentifier().equals("Lyrics"))
                    .findFirst()
                    .orElseThrow();
            assertEquals(OsbLayer.OVERLAY, lyrics.getOsbLayer());

            int again = sb.generator().getLayer("Lyrics", OsbLayer.PASS);
            assertEquals(created, again);
            Storyboard unchanged = sb.generator().storyboard();
            StoryboardLayer lyricsAgain = unchanged.getLayers().stream()
                    .filter(layer -> layer.getIdentifier().equals("Lyrics"))
                    .findFirst()
                    .orElseThrow();
            assertEquals(OsbLayer.OVERLAY, lyricsAgain.getOsbLayer());

            int hud = sb.generator().getLayer("Hud", OsbLayer.PASS);
            int hudAgain = sb.generator().getLayer("Hud", OsbLayer.FAIL);
            assertEquals(hud, hudAgain);
            StoryboardLayer hudLayer = sb.generator().storyboard().getLayers().stream()
                    .filter(layer -> layer.getIdentifier().equals("Hud"))
                    .findFirst()
                    .orElseThrow();
            assertEquals(OsbLayer.PASS, hudLayer.getOsbLayer());

            assertEquals(sb.generator().getLayer(0), sb.generator().getLayer("Background"));
            assertEquals(
                    sb.generator().getLayer(0, OsbLayer.FOREGROUND),
                    sb.generator().getLayer("Foreground"));
            moe.tochi.osbtk.osb.Layer foreground = sb.getLayer(0, OsbLayer.FOREGROUND);
            foreground.createSprite("sb/indexed.png", OsbOrigin.CENTRE);
            moe.tochi.osbtk.osb.Sprite named =
                    foreground.createSprite("sb/named.png", OsbOrigin.CENTRE);
            assertNotNull(named);
            assertEquals(1, named.sprite);
        }
    }

    @Test
    void drivesTheStoryboardThroughTheGeneratedClient() throws Exception {
        try (OsbRuntime sb = new OsbRuntime()) {
            Handle handle =
                    sb.layerApi()
                            .createSprite(
                                    new CreateSpriteRequest()
                                            .layer("Foreground")
                                            .path("sb/dot.png")
                                            .origin(OsbOrigin.CENTRE));
            sb.sprite()
                    .command(
                            new CommandRequest()
                                    .kind("move")
                                    .layer(handle.getLayer())
                                    .sprite(handle.getSprite())
                                    .startTime(0.0)
                                    .endTime(1000.0)
                                    .easing(Easing.NONE)
                                    .start(Map.of("x", 0.0, "y", 0.0))
                                    .end(Map.of("x", 100.0, "y", 0.0)));
                    sb.sprite()
                            .command(
                                    new CommandRequest()
                                            .kind("flipH")
                                            .layer(handle.getLayer())
                                            .sprite(handle.getSprite())
                                            .startTime(0.0)
                                            .endTime(1000.0)
                                            .easing(Easing.NONE)
                                            .start(1.0)
                                            .end(1.0));
                    sb.sprite()
                            .command(
                                    new CommandRequest()
                                            .kind("flipV")
                                            .layer(handle.getLayer())
                                            .sprite(handle.getSprite())
                                            .startTime(0.0)
                                            .endTime(1000.0)
                                            .easing(Easing.NONE)
                                            .start(1.0)
                                            .end(1.0));
            SpriteState state =
                    sb.sprite()
                            .stateAt(
                                    new SpriteTimeRequest()
                                            .layer(handle.getLayer())
                                            .sprite(handle.getSprite())
                                            .time(500.0));
            assertEquals(50.0, state.getPosition().getX(), 0.1);
                    assertTrue(state.getFlipH());
                    assertTrue(state.getFlipV());
        }
    }

    @Test
    void drivesTheHandleBoundOsbClient() throws Exception {
        try (OsbRuntime sb = new OsbRuntime()) {
            int handle = sb.generator().getLayer("Foreground");
            Layer layer = new Layer(sb.layerApi(), sb.sprite(), handle);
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
                            .kind("move")
                            .startTime(0.0)
                            .endTime(1000.0)
                            .easing(Easing.NONE)
                            .start(Map.of("x", 0.0, "y", 0.0))
                            .end(Map.of("x", 100.0, "y", 0.0))
                            .build());
            SpriteState state = sprite.stateAt(SpriteTimeOptions.builder().time(500.0).build());
            assertEquals(50.0, state.getPosition().getX(), 0.1);
        }
    }

    @Test
    void acceptsInlineAndAmplifiedCubicBezierCommandEasings() throws Exception {
        try (OsbRuntime sb = new OsbRuntime()) {
            int handle = sb.generator().getLayer("Foreground");
            Layer layer = new Layer(sb.layerApi(), sb.sprite(), handle);
            Sprite sprite =
                    layer.createSprite(
                            CreateSpriteOptions.builder()
                                    .path("sb/dot.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());
            CubicBezierEasing amplified = new CubicBezierEasing(0.42, 0.0, 0.58, 1.0, 2.0);
            assertEquals(0.42, amplified.getX1(), 1e-6);
            assertEquals(2.0, amplified.getAmplify(), 1e-6);
            sprite.fade(amplified, 0.0, 1000.0, 0.0, 1.0);
            sprite.moveX(new double[] {0.42, 0.0, 0.58, 1.0}, 0.0, 1000.0, 0.0, 1.0);
            SpriteState early =
                    sprite.stateAt(
                            SpriteTimeOptions.builder().time(250.0).build());
            assertTrue(early.getOpacity() < 0.05);
            assertTrue(early.getPosition().getX() > 0.1);
            assertTrue(early.getPosition().getX() < 0.16);
        }
    }

    @Test
    void drivesTypedAnimationAndSampleHandles() throws Exception {
        try (OsbRuntime sb = new OsbRuntime()) {
            int handle = sb.generator().getLayer("Foreground");
            Layer layer = new Layer(sb.layerApi(), sb.sprite(), handle);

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
    void handlesInt64FieldsAndReservedOperationNames() throws Exception {
        try (OsbRuntime sb = new OsbRuntime()) {
            long seed = 1234567890123L;
            assertEquals(seed, sb.generator().seed(seed).getSeed());
            assertEquals(seed, sb.generator().randomSeed().getSeed().longValue());
            long minimum = 1L << 40;
            IntResult random =
                    sb.generator()
                            .randomInt(
                                    RandomIntOptions.builder()
                                            .min(minimum)
                                            .max(minimum + 10)
                                            .build());
            assertTrue(random.getValue() >= minimum);
            assertTrue(random.getValue() < minimum + 10);
        }

        ApiClient client = statelessClient();
        Object contours =
                osb.Curve.booleanOp(
                        BooleanOptions.builder()
                                .subject(
                                        List.of(
                                                new Vector2().x(0.0).y(0.0),
                                                new Vector2().x(10.0).y(0.0),
                                                new Vector2().x(10.0).y(10.0)))
                                .clip(
                                        List.of(
                                                new Vector2().x(0.0).y(0.0),
                                                new Vector2().x(10.0).y(0.0),
                                                new Vector2().x(10.0).y(10.0)))
                                .operation(BooleanOperation.UNION)
                                .build());
        assertNotNull(contours);
        Object timeline =
                new moe.tochi.osbtk.client.core.Timeline(new TimelineAPI(client)).newOp();
        assertNotNull(timeline);
        Object eased =
                new moe.tochi.osbtk.client.core.Easing(new EasingAPI(client))
                        .stretchEasing(
                                EasingStretchEasingOptions.builder()
                                        .easing(Easing.IN_QUAD)
                                        .t(25.0)
                                        .from(0.0)
                                        .to(100.0)
                                        .build());
        assertEquals(0.0625, ((Number) eased).doubleValue(), 1e-6);
        assertThrows(
                ApiException.class,
                () -> osb.Audio.fft(new FftRequest().path("does-not-exist.wav")));
    }

    @Test
    void bakesATyped2dScene() throws Exception {
        Node2dInput root = osb.Scene2d.createNode(null, "root");
        Node2dInput sprite =
                new moe.tochi.osbtk.client.runtime.OsbGenerator(
                                new GeneratorAPI(statelessClient()))
                        .createSprite(
                                GeneratorSpriteCreateOptions.builder()
                                        .dimension(SceneKind.SCENE2D)
                                        .texturePath("sb/dot.png")
                                        .origin(OsbOrigin.CENTRE)
                                        .build())
                        .getNode2d();
        Node2dInput line =
                osb.Line2d.create(
                        "sb/line.png", java.util.List.of(100.0, 100.0), OsbOrigin.CENTRE_LEFT);
        assertNotNull(line.getLine());
        Node2dInput triangle =
                osb.Triangle2d.create(
                        "sb/tri.png", java.util.List.of(100.0, 100.0), OsbOrigin.TOP_LEFT);
        assertNotNull(triangle.getTriangle());
        Node2dInput mesh = osb.Mesh2d.create("sb/mesh.png");
        assertNotNull(mesh.getMesh());
        Scene2dInput scene =
                osb.Scene2d.addChild(sprite, new Scene2dInput().root(root));
        scene = osb.Scene2d.addChild(line, scene);
        scene = osb.Scene2d.addChild(triangle, scene);
        Scene2dTimeRangeResult range = osb.Scene2d.timeRange(scene);
        assertNotNull(range);
        Storyboard storyboard = osb.Scene2d.generate(scene);
        int sprites =
                storyboard.getLayers().stream()
                        .mapToInt(layer -> layer.getSprites().size())
                        .sum();
        assertEquals(4, sprites);
    }

    @Test
    void bakesA3dSceneThroughValueOps() throws Exception {
        Node3dInput node = osb.Scene3d.createNode();
        Node3dInput sprite =
                new moe.tochi.osbtk.client.runtime.OsbGenerator(
                                new GeneratorAPI(statelessClient()))
                        .createSprite(
                                GeneratorSpriteCreateOptions.builder()
                                        .dimension(SceneKind.SCENE3D)
                                        .texturePath("sb/dot.png")
                                        .origin3d(4)
                                        .build())
                        .getNode3d();
        Scene3dInput scene =
                osb.Scene3d.addChild(sprite, new Scene3dInput().nodes(List.of()));
        assertNotNull(osb.Scene3d.timeRange(scene));
        Scene3dInput bakedScene =
                new Scene3dInput()
                        .nodes(List.of(sprite))
                        .camera(
                                new Camera3dInput()
                                        .position(
                                                List.of(
                                                        new Keyframe3()
                                                                .time(0.0)
                                                                .value(List.of(0.0, 0.0, 5.0)))))
                        .options(new BakeOptionsInput().endTime(0.0));
        BakedStoryboard baked = osb.Scene3d.generate(bakedScene);
        assertEquals(1, baked.getSprites().size());
        assertNotNull(node);
    }

    @Test
    void drivesTheCurveLibrary() throws Exception {
        CurveSpec curve =
                new CurveSpec()
                        .kind(CurveKind.LINEAR)
                        .points(
                                List.of(
                                        new Vector2().x(0.0).y(0.0),
                                        new Vector2().x(100.0).y(0.0)));
        assertEquals(100.0, osb.Curve.length(curve), 1e-6);
        assertEquals(50.0, osb.Curve.point(curve, 0.5, false).getX(), 1e-6);
        assertEquals(3, osb.Curve.sample(3, curve, false).getPoints().size());
        assertEquals(100.0, osb.Curve.boundingBox(curve).getMax().getX(), 1e-6);

        PointListResult simplified =
                osb.Parsing.simplify(
                        List.of(
                                new Vector2().x(0.0).y(0.0),
                                new Vector2().x(1.0).y(0.05),
                                new Vector2().x(2.0).y(0.0),
                                new Vector2().x(3.0).y(0.0)),
                        0.1);
        assertEquals(2, simplified.getPoints().size());
        assertEquals(0.0, osb.Curve.normal(curve, 0.5).getX(), 1e-6);
        assertEquals(0.0, osb.Curve.curvature(curve, 0.5), 1e-6);
        assertEquals(10.0, osb.Curve.distanceTo(curve, new Vector2().x(50.0).y(10.0)), 1e-6);
        assertEquals(2, osb.Curve.offset(curve, 5.0).getPoints().size());
        assertEquals(3, osb.Curve.arc(new Vector2().x(0.0).y(0.0), 10.0, 0.0, 180.0, 3).getPoints().size());
        assertEquals(4, osb.Curve.ellipse(new Vector2().x(0.0).y(0.0), 4.0, 2.0, 4).getPoints().size());
        Vector2 hit =
                osb.Curve.lineIntersect(
                        new Vector2().x(0.0).y(0.0),
                        new Vector2().x(10.0).y(10.0),
                        new Vector2().x(0.0).y(10.0),
                        new Vector2().x(10.0).y(0.0));
        assertEquals(5.0, hit.getX(), 1e-6);
    }

    @Test
    void diagnosesArtifacts() throws Exception {
        DiagnosticReport report =
                osb.Diagnostics.diagnoseOsu(
                        "osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n");
        assertTrue(report.getErrorCount() >= 1);
    }

    @Test
    void optimizesStoryboards() throws Exception {
        OptimizeResult result =
                osb.Optimize.optimizeOsb(
                        "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n"
                                + " F,0,0,100,0,1\n F,0,0,100,0,1\n",
                        new OptimizeOptionsInput().deduplicate(true));
        assertEquals(1, result.getStats().getDeduplicated());
    }

    @Test
    void surfacesImageErrors() {
        assertThrows(ApiException.class, () -> osb.Image.info("does-not-exist.png"));
    }

    @Test
    void surfacesMediaErrors() {
        assertThrows(ApiException.class, () -> osb.Media.info("does-not-exist.mp4"));
    }

    @Test
    void runsAnEffectScript() throws Exception {
        Pulse effect = new Pulse();
        try {
            effect.generate();
            assertEquals(1, effect.spriteCount());
        } finally {
            effect.close();
        }
    }

    @Test
    void rendersShapes() throws Exception {
        ImageInfo info =
                osb.ImageGen.renderShapes(
                        new RenderShapesRequest()
                                .width(32)
                                .height(32)
                                .shapes(
                                        List.of(
                                                new Shape()
                                                        .kind(ShapeKind.RECT)
                                                        .center(new Vector2().x(16.0).y(16.0))
                                                        .size(new Vector2().x(20.0).y(20.0))
                                                        .fill(
                                                                new RgbaColor()
                                                                        .r(10)
                                                                        .g(20)
                                                                        .b(30)
                                                                        .a(255))))
                                .output("osbtk-java-render.png"));
        assertEquals(32, info.getWidth());
    }

    @Test
    void computesOriginVectorsAndScreenBounds() throws Exception {
        Vector2 origin = osb.Core.getOriginVector(OsbOrigin.CENTRE, 100.0, 100.0);
        assertEquals(50.0, origin.getX(), 1e-6);
        assertTrue(
                osb.Core.inScreenBounds(
                        new Vector2().x(427.0).y(240.0),
                        new Vector2().x(100.0).y(100.0),
                        0.0,
                        new Vector2().x(50.0).y(50.0)));
    }

    @Test
    void authorsASpriteThroughTheFacade() throws Exception {
        final double[] positionX = new double[1];

        class Effect extends osb.OsbGenerator {
            @Override
            public void generate() throws ApiException {
                osb.Layer layer = getLayer("Foreground");
                osb.Sprite sprite = layer.createSprite("sb/dot.png", OsbOrigin.CENTRE);
                sprite.move(
                        0,
                        1000,
                        new Vector2().x(0.0).y(0.0),
                        new Vector2().x(100.0).y(0.0),
                        Easing.NONE);
                sprite.startLoopGroup(1000, 2);
                sprite.fade(0, 100, 0.0, 1.0, Easing.NONE);
                sprite.endGroup();
                positionX[0] = sprite.positionAt(500).getX();
            }
        }

        Effect effect = new Effect();
        try {
            effect.generate();
            assertEquals(50.0, positionX[0], 0.1);
            assertEquals(1, effect.spriteCount());
        } finally {
            effect.close();
        }
    }

    @Test
    void readsBackTheBuiltStoryboard() throws Exception {
        final String[] captured = new String[2];

        class Effect extends osb.OsbGenerator {
            @Override
            public void generate() throws ApiException {
                osb.Layer layer = getLayer("Foreground");
                osb.Sprite sprite = layer.createSprite("sb/dot.png", OsbOrigin.CENTRE);
                sprite.fade(0, 1000, 0.0, 1.0, Easing.NONE);
                moe.tochi.osbtk.model.Storyboard storyboard = storyboard();
                moe.tochi.osbtk.model.StoryboardLayer foreground =
                        storyboard.getLayers().stream()
                                .filter(entry -> "Foreground".equals(entry.getIdentifier()))
                                .findFirst()
                                .orElseThrow();
                captured[0] = foreground.getSprites().get(0).getTexturePath();
                captured[1] = foreground.getSprites().get(0).getCommands().get(0).getKind().getValue();
            }
        }

        Effect effect = new Effect();
        try {
            effect.generate();
            assertEquals("sb/dot.png", captured[0]);
            assertEquals("fade", captured[1]);
        } finally {
            effect.close();
        }
    }

    @Test
    void nestsGroupsThroughTheFacade() throws Exception {
        final double[] result = new double[3];

        class Effect extends osb.OsbGenerator {
            @Override
            public void generate() throws ApiException {
                osb.Layer group = getLayer("Group");
                group.createSprite("sb/group.png", OsbOrigin.CENTRE);
                osb.Layer child = group.createGroup();
                child.createSprite("sb/child.png", OsbOrigin.CENTRE);
                child.setReverseDepth(true).addIndex(3).addIndex(-1);
                var indexes = child.indexes();
                result[0] = indexes.getHighest();
                result[1] = indexes.getLowest();
                result[2] = spriteCount();
                child.discard();
            }
        }

        Effect effect = new Effect();
        try {
            effect.generate();
            assertEquals(3.0, result[0], 1e-9);
            assertEquals(-1.0, result[1], 1e-9);
            assertEquals(2.0, result[2], 1e-9);
            assertEquals(1, effect.spriteCount());
        } finally {
            effect.close();
        }
    }

    @Test
    void runsTheMotionGraphicsHelpers() throws Exception {
        var channel =
                new osb.Storyboarding3d.Helpers.Channel(
                        List.of(
                                new osb.Storyboarding3d.Helpers.ChannelKey(
                                        0, List.of(1.0, 2.0)),
                                new osb.Storyboarding3d.Helpers.ChannelKey(
                                        100, List.of(3.0, 4.0))));
        var scaled = osb.Storyboarding3d.Helpers.scaleKeyframes(channel, 2);
        assertEquals(6.0, scaled.getKeys().get(1).getValue().get(0), 1e-9);
        assertEquals(8.0, scaled.getKeys().get(1).getValue().get(1), 1e-9);

        var orbit = osb.Storyboarding3d.Helpers.orbit(null, 10, 10, 0, 6.283185, 5);
        assertEquals(5, orbit.getKeys().size());

        var points = osb.Storyboarding3d.Helpers.scatter(1, 3, null, null, 0);
        assertEquals(3, points.size());

        assertEquals(300.0, osb.Storyboarding3d.Helpers.stagger(3, 100), 1e-9);
    }

    @Test
    void runsTheCommandHelpers() throws Exception {
        String raw =
                "[{\"kind\":\"fade\",\"startTime\":0,\"endTime\":100,\"easing\":\"None\","
                        + "\"start\":{\"kind\":\"scalar\",\"value\":0},\"end\":{\"kind\":\"scalar\",\"value\":1}},"
                        + "{\"kind\":\"fade\",\"startTime\":200,\"endTime\":300,\"easing\":\"None\","
                        + "\"start\":{\"kind\":\"scalar\",\"value\":1},\"end\":{\"kind\":\"scalar\",\"value\":0}}]";
        List<StoryboardCommand> commands =
                JSON.getGson()
                        .fromJson(
                                raw, new TypeToken<List<StoryboardCommand>>() {}.getType());

        var shifted = osb.Storyboarding.Commands.shiftCommands(commands, 50);
        assertEquals(50.0, shifted.get(0).getStartTime(), 1e-9);

        var selected =
                osb.Storyboarding.Commands.selectCommands(commands, null, 150.0, null);
        assertEquals(1, selected.size());
        assertEquals(200.0, selected.get(0).getStartTime(), 1e-9);

        var merged = osb.Storyboarding.Commands.mergeCommands(commands, 0);
        assertEquals(2, merged.size());

        var duplicated = osb.Storyboarding.Commands.duplicateCommands(commands, 1000, 2);
        assertEquals(4, duplicated.size());
    }

    @Test
    @SuppressWarnings("unchecked")
    void sharesTheMotionGraphicsHelpers() throws Exception {
        // A 2D channel (no Z): the Z axis is optional.
        var scaled =
                (Map<String, Object>)
                        osb.Helpers.call(
                                "keyframe.scaleKeyframes",
                                Map.of(
                                        "channel",
                                        Map.of(
                                                "keys",
                                                List.of(
                                                        Map.of("time", 0.0, "value", List.of(1.0, 2.0)),
                                                        Map.of("time", 100.0, "value", List.of(3.0, 4.0)))),
                                        "factor",
                                        2.0));
        var keys = (List<Map<String, Object>>) scaled.get("keys");
        var values = (List<Double>) keys.get(1).get("value");
        assertEquals(6.0, values.get(0), 1e-9);
        assertEquals(8.0, values.get(1), 1e-9);

        // The shared origin/anchor helper.
        var resolved =
                osb.Helpers.resolveAnchor(
                        OsbOrigin.CENTRE, new Vector2().x(10.0).y(-5.0), 100, 100);
        assertEquals(60.0, resolved.getX(), 1e-6);
        assertEquals(45.0, resolved.getY(), 1e-6);

        // The same keyframe helper applied to a 2D command channel.
        String raw =
                "[{\"kind\":\"fade\",\"startTime\":0,\"endTime\":100,\"easing\":\"None\","
                        + "\"start\":{\"kind\":\"scalar\",\"value\":0},\"end\":{\"kind\":\"scalar\",\"value\":1}},"
                        + "{\"kind\":\"fade\",\"startTime\":100,\"endTime\":200,\"easing\":\"None\","
                        + "\"start\":{\"kind\":\"scalar\",\"value\":1},\"end\":{\"kind\":\"scalar\",\"value\":0}}]";
        List<StoryboardCommand> commands =
                JSON.getGson().fromJson(raw, new TypeToken<List<StoryboardCommand>>() {}.getType());
        var flattened =
                osb.Helpers.transformCommands(
                        commands, StoryboardCommandKind.FADE, "keyframe.flatten", Map.of("mode", "mean"));
        assertEquals(1, flattened.size());
        assertEquals(0.0, flattened.get(0).getStartTime(), 1e-9);
        assertEquals(200.0, flattened.get(0).getEndTime(), 1e-9);
    }

    @Test
    @SuppressWarnings("unchecked")
    void osbClientHelpersAcceptStructuredInput() throws Exception {
        var scaled =
                (Map<String, Object>)
                        osb.HelpersClient.call(
                                HelperOptions.builder()
                                        .name("keyframe.scaleKeyframes")
                                        .input(
                                                Map.of(
                                                        "channel",
                                                        Map.of(
                                                                "keys",
                                                                List.of(
                                                                        Map.of(
                                                                                "time",
                                                                                0.0,
                                                                                "value",
                                                                                List.of(1.0, 2.0)),
                                                                        Map.of(
                                                                                "time",
                                                                                100.0,
                                                                                "value",
                                                                                List.of(3.0, 4.0)))),
                                                        "factor",
                                                        2.0))
                                        .build());
        var keys = (List<Map<String, Object>>) scaled.get("keys");
        var values = (List<Double>) keys.get(1).get("value");
        assertEquals(6.0, values.get(0), 1e-9);
        assertEquals(8.0, values.get(1), 1e-9);
    }

    @Test
    void manipulatesEasingsTimelinesAndDepthAnchors() throws Exception {
        // InQuad at 0.5 is 0.25; amplifying about linear gives 0.5 + (0.25-0.5)*2.
        var amplified =
                osb.Helpers.call(
                        "easing.amplifyEasing",
                        Map.<String, Object>of("easing", "InQuad", "t", 0.5, "amount", 2.0));
        assertEquals(0.0, ((Number) amplified).doubleValue(), 1e-6);

        var clip =
                Map.<String, Object>of(
                        "channel",
                        Map.of(
                                "keys",
                                List.of(
                                        Map.of("time", 0.0, "value", List.of(0.0)),
                                        Map.of("time", 100.0, "value", List.of(1.0)))));
        var timeline =
                Map.<String, Object>of(
                        "clips", List.of(clipWithStart(clip, 0.0), clipWithStart(clip, 200.0)));
        var duration =
                osb.Helpers.call(
                        "timeline.durationOf", Map.<String, Object>of("timeline", timeline));
        assertEquals(300.0, ((Number) duration).doubleValue(), 1e-6);

        assertEquals(0.0, osb.Helpers.amplifyEasing(Easing.IN_QUAD, 0.5, 2.0), 1e-6);
        assertEquals(5, osb.Helpers.sampleEasing(Easing.IN_QUAD, 5).size());

        var scene =
                Map.<String, Object>of(
                        "nodes",
                        List.of(
                                Map.of(
                                        "sprite",
                                        "sb/dot.png",
                                        "position",
                                        List.of(
                                                Map.of(
                                                        "time",
                                                        0.0,
                                                        "value",
                                                        List.of(0.0, 0.0, 0.0)),
                                                Map.of(
                                                        "time",
                                                        100.0,
                                                        "value",
                                                        List.of(100.0, 0.0, 0.0))))));
        var eased = osb.Helpers.applyEasingToScene(scene, Easing.IN_QUAD, 4);
        assertNotNull(eased);
        var retimed = osb.Helpers.retimeScene(eased, 2.0, 0.0);
        assertNotNull(retimed);
        var look =
                osb.Helpers.lookAt(
                        new Vector3().x(0.0).y(0.0).z(0.0),
                        new Vector3().x(0.0).y(0.0).z(10.0),
                        new Vector3().x(0.0).y(1.0).z(0.0));
        assertEquals(0.0, look.get(0), 1e-6);
        var trails = osb.Helpers.trail(clip.get("channel"), 3, 100.0);
        assertNotNull(trails);
        var glyphs =
                osb.Helpers.text(
                        "AB",
                        Map.of(
                                "lineHeight",
                                16.0,
                                "glyphs",
                                Map.of(
                                        "A",
                                        Map.of("sprite", "sb/a.png", "advance", 10.0),
                                        "B",
                                        Map.of("sprite", "sb/b.png", "advance", 9.0))),
                        Map.of());
        assertNotNull(glyphs);

        var anchor =
                osb.Helpers.call(
                        "origin.resolveAnchor3d",
                        Map.<String, Object>of(
                                "origin", "Centre",
                                "anchor", Map.of("x", 10.0, "y", -5.0, "z", 42.0),
                                "width", 100.0,
                                "height", 100.0));
        assertEquals(42.0, ((Number) ((Map<?, ?>) anchor).get("z")).doubleValue(), 1e-6);
    }

    private static Map<String, Object> clipWithStart(Map<String, Object> clip, double start) {
        return Map.of("start", start, "channel", clip.get("channel"));
    }

    private static final class Pulse extends osb.OsbGenerator {
        @Override
        public void generate() throws ApiException {
            createSprite("Foreground", "sb/dot.png", OsbOrigin.CENTRE);
        }
    }
}
