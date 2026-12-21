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

/** The Java SDK (Runtime): generated models and clients driven through the native bridge. */
class OsbTKSdkRuntimeTest {
    @Test
    void handlesInt64FieldsAndReservedOperationNames() throws Exception {
        try (Generator sb = new Generator()) {
            long seed = 1234567890123L;
            assertEquals(seed, sb.seed(seed).getSeed());
            assertEquals(seed, sb.randomSeed().getSeed().longValue());
            long minimum = 1L << 40;
            IntResult random =
                    sb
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
                moe.tochi.osbtk.client.core.Curve.booleanOp(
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
                moe.tochi.osbtk.client.core.Timeline.newOp();
        assertNotNull(timeline);
        Object eased =
                moe.tochi.osbtk.client.core.Easing
                        .stretchEasing(
                                EasingStretchEasingOptions.builder()
                                        .easing(OsbEasing.IN_QUAD)
                                        .t(25.0)
                                        .from(0.0)
                                        .to(100.0)
                                        .build());
        assertEquals(0.0625, ((Number) eased).doubleValue(), 1e-6);
        assertThrows(
                ApiException.class,
                () ->
                        new Generator(
                                        moe.tochi.osbtk.client.GeneratorOptions.builder()
                                                .configuration(statelessClient())
                                                .build())
                                .createAudio()
                                .fft("does-not-exist.wav"));
    }

    @Test
    void bakesATyped2dScene() throws Exception {
        try (moe.tochi.osbtk.client.runtime.Scene2d scene2d =
                new moe.tochi.osbtk.client.runtime.Scene2d()) {
            moe.tochi.osbtk.client.runtime.Node2d root = scene2d.createNode(null, "root");
            moe.tochi.osbtk.client.runtime.Sprite2d sprite =
                    scene2d.getLayer2d("Foreground").createSprite(
                            moe.tochi.osbtk.client.Layer2dSpriteCreateOptions.builder()
                                    .texturePath("sb/dot.png")
                                    .origin(OsbOrigin.CENTRE)
                                    .build());
            Node2d spriteModel = convertModel(sprite.value(), Node2d.class);
            moe.tochi.osbtk.client.runtime.Line2d line =
                    scene2d.getLayer2d("Foreground").createLine(
                            "sb/line.png",
                            java.util.List.of(100.0, 100.0),
                            OsbOrigin.CENTRE_LEFT);
            Node2d lineModel = convertModel(line.value(), Node2d.class);
            assertNotNull(lineModel.getLine());
            moe.tochi.osbtk.client.runtime.Triangle2d triangle =
                    scene2d.getLayer2d("Foreground").createTriangle(
                            "sb/tri.png",
                            java.util.List.of(100.0, 100.0),
                            OsbOrigin.TOP_LEFT);
            Node2d triangleModel = convertModel(triangle.value(), Node2d.class);
            assertNotNull(triangleModel.getTriangle());
            moe.tochi.osbtk.client.runtime.Mesh2d mesh =
                    scene2d.getLayer2d("Foreground").createMesh(
                            moe.tochi.osbtk.client.Layer2dMeshCreateOptions.builder()
                                    .texturePath("sb/mesh.png")
                                    .build());
            Node2d meshModel = convertModel(mesh.value(), Node2d.class);
            assertNotNull(meshModel.getMesh());
            try (moe.tochi.osbtk.client.runtime.Object2d rootObject =
                    new moe.tochi.osbtk.client.runtime.Object2d(root.value())) {
                moe.tochi.osbtk.client.runtime.Object2d sceneObject =
                        rootObject
                                .addChild(spriteModel)
                                .addChild(lineModel)
                                .addChild(triangleModel)
                                .addChild(meshModel);
                Scene2d scene =
                        new Scene2d()
                                .root(convertModel(sceneObject.value(), Node2d.class));
                try (moe.tochi.osbtk.client.runtime.Scene2d sceneClient =
                        new moe.tochi.osbtk.client.runtime.Scene2d(scene)) {
                    assertNotNull(sceneClient.timeRange());
                }
                try (Generator generator = new Generator()) {
                    Storyboard storyboard =
                            generator.generateScene(
                                    new moe.tochi.osbtk.model.Scene().scene2d(scene));
                    int sprites =
                            storyboard.getLayers().stream()
                                    .mapToInt(layer -> layer.getSprites().size())
                                    .sum();
                    assertEquals(4, sprites);
                }
            }
        }
    }

    @Test
    void bakesA3dSceneThroughValueOps() throws Exception {
        try (moe.tochi.osbtk.client.runtime.Scene3d sceneClient =
                new moe.tochi.osbtk.client.runtime.Scene3d()) {
            assertNotNull(sceneClient.createNode());
            moe.tochi.osbtk.client.runtime.Sprite3d sprite =
                    sceneClient.getLayer3d("Foreground").createSprite(
                            moe.tochi.osbtk.client.Layer3dSpriteCreateOptions.builder()
                                    .texturePath("sb/dot.png")
                                    .origin(4)
                                    .build());
            Node3d spriteModel = convertModel(sprite.value(), Node3d.class);
            try (moe.tochi.osbtk.client.runtime.Object3d root =
                    new moe.tochi.osbtk.client.runtime.Object3d(new Node3d())) {
                moe.tochi.osbtk.client.runtime.Object3d added =
                        root.addChild(spriteModel);
                List<Node3d> nodes =
                        convertModel(
                                        added.value(), moe.tochi.osbtk.model.Object3d.class)
                                .getChildren();
                Scene3d scene = new Scene3d().nodes(nodes);
                try (moe.tochi.osbtk.client.runtime.Scene3d bound =
                        new moe.tochi.osbtk.client.runtime.Scene3d(scene)) {
                    assertNotNull(bound.timeRange());
                }
                Scene3d bakedScene =
                        new Scene3d()
                                .nodes(nodes)
                                .options(new BakeOptions().endTime(0.0));
                try (Generator generator = new Generator()) {
                    Storyboard baked =
                            generator.generateScene(
                                    new moe.tochi.osbtk.model.Scene()
                                            .scene3d(bakedScene));
                    int sprites =
                            baked.getLayers().stream()
                                    .mapToInt(layer -> layer.getSprites().size())
                                    .sum();
                    assertEquals(1, sprites);
                }
            }
        }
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
        assertEquals(100.0, moe.tochi.osbtk.client.core.Curve.length(curve), 1e-6);
        assertEquals(50.0, moe.tochi.osbtk.client.core.Curve.point(curve, 0.5, moe.tochi.osbtk.client.CurvePointOptions.builder().byArcLength(false)).getX(), 1e-6);
        assertEquals(3, moe.tochi.osbtk.client.core.Curve.sample(curve, 3, moe.tochi.osbtk.client.CurveSampleOptions.builder().byArcLength(false)).getPoints().size());
        assertEquals(100.0, moe.tochi.osbtk.client.core.Curve.boundingBox(curve).getMax().getX(), 1e-6);

        PointListResult simplified =
                moe.tochi.osbtk.client.core.Curve.simplify(
                        List.of(
                                new Vector2().x(0.0).y(0.0),
                                new Vector2().x(1.0).y(0.05),
                                new Vector2().x(2.0).y(0.0),
                                new Vector2().x(3.0).y(0.0)),
                        0.1);
        assertEquals(2, simplified.getPoints().size());
        assertEquals(0.0, moe.tochi.osbtk.client.core.Curve.normal(curve, 0.5).getX(), 1e-6);
        assertEquals(0.0, moe.tochi.osbtk.client.core.Curve.curvature(curve, 0.5), 1e-6);
        assertEquals(10.0, moe.tochi.osbtk.client.core.Curve.distanceTo(curve, new Vector2().x(50.0).y(10.0)), 1e-6);
        assertEquals(2, moe.tochi.osbtk.client.core.Curve.offset(curve, 5.0).getPoints().size());
        assertEquals(3, moe.tochi.osbtk.client.core.Curve.arc(new Vector2().x(0.0).y(0.0), 10.0, 0.0, 180.0, 3).getPoints().size());
        assertEquals(4, moe.tochi.osbtk.client.core.Curve.ellipse(new Vector2().x(0.0).y(0.0), 4.0, 2.0, 4).getPoints().size());
        Vector2 hit =
                moe.tochi.osbtk.client.core.Curve.lineIntersect(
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
                        new OptimizeOptions().deduplicate(true));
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
        String output =
                System.getProperty("java.io.tmpdir")
                        + "/osbtk-java-render-"
                        + System.nanoTime()
                        + ".png";
        try {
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
                                    .output(output));
            assertEquals(32, info.getWidth());
        } finally {
            new java.io.File(output).delete();
        }
    }

    @Test
    void computesOriginVectorsAndScreenBounds() throws Exception {
        Vector2 origin =
                moe.tochi.osbtk.client.core.Origin.getOriginVector(
                        OsbOrigin.CENTRE, 100.0, 100.0);
        assertEquals(50.0, origin.getX(), 1e-6);
        assertTrue(
                moe.tochi.osbtk.client.core.Origin.inScreenBounds(
                        new Vector2().x(427.0).y(240.0),
                        new Vector2().x(100.0).y(100.0),
                        0.0,
                        new Vector2().x(50.0).y(50.0)));
    }

    @Test
    void authorsASpriteThroughTheFacade() throws Exception {
        final double[] positionX = new double[1];

        class Effect extends osb.Generator {
            @Override
            public Storyboard generate() throws ApiException {
                Layer layer = getLayer("Foreground");
                Sprite sprite = layer.createSprite("sb/dot.png", OsbOrigin.CENTRE);
                sprite.move(
                        OsbEasing.NONE,
                        0.0,
                        1000.0,
                        new Vector2().x(0.0).y(0.0),
                        new Vector2().x(100.0).y(0.0));
                sprite.startLoopGroup(1000.0, 2.0);
                sprite.fade(OsbEasing.NONE, 0.0, 100.0, 0.0, 1.0);
                sprite.endGroup();
                positionX[0] = sprite.stateAt(500.0).getPosition().getX();
                return super.generate();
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

}
