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
import moe.tochi.osbtk.model.Node3dChild;
import moe.tochi.osbtk.model.Node3dKind;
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
import moe.tochi.osbtk.model.Node2dChild;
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
import moe.tochi.osbtk.model.StoryboardSprite;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.model.Vector3;
import okhttp3.OkHttpClient;
import org.junit.jupiter.api.Test;


import static moe.tochi.osbtk.SdkTestSupport.*;

/** The Java SDK (Scenes): generated models and clients driven through the native bridge. */
class OsbTKSdkScenesTest {
    @Test
    void addsGenericStoryboardSpritesAndLayersAsChildren() throws Exception {
        try (Generator sb = new Generator()) {
            Layer runtimeLayer = sb.getLayer("Foreground");
            runtimeLayer.createSprite("sb/dot.png", OsbOrigin.CENTRE);
            Storyboard storyboard = sb.storyboard();
            StoryboardLayer genericLayer =
                    storyboard.getLayers().stream()
                            .filter(entry -> "Foreground".equals(entry.getIdentifier()))
                            .findFirst()
                            .orElseThrow();
            StoryboardSprite genericSprite = genericLayer.getSprites().get(0);

            try (moe.tochi.osbtk.client.runtime.Scene2d scene2dClient =
                    new moe.tochi.osbtk.client.runtime.Scene2d()) {
                moe.tochi.osbtk.client.runtime.Node2d rootClient =
                        scene2dClient.createNode(null, "root");
                try (moe.tochi.osbtk.client.runtime.Object2d root =
                        new moe.tochi.osbtk.client.runtime.Object2d(rootClient.value())) {
                    moe.tochi.osbtk.client.runtime.Object2d withChildren =
                            root.addChildren(
                                    List.of(
                                            new Node2dChild(genericSprite),
                                            new Node2dChild(genericLayer)));
                    Node2d rootModel = convertModel(withChildren.value(), Node2d.class);
                    List<Node2d> children2d = rootModel.getChildren();
                    assertEquals(2, children2d.size());
                    assertEquals(0, children2d.get(0).getIndex().intValue());
                    assertEquals("sb/dot.png", children2d.get(0).getSprite().getTexturePath());
                    assertEquals(1, children2d.get(1).getIndex().intValue());
                    assertEquals(OsbLayer.FOREGROUND, children2d.get(1).getLayer());
                    assertEquals(1, children2d.get(1).getChildren().size());
                    Scene2d scene2d = new Scene2d().root(rootModel);
                    Storyboard baked2d =
                            sb.generateScene(
                                    new moe.tochi.osbtk.model.Scene().scene2d(scene2d));
                    assertTrue(
                            baked2d.getLayers().stream()
                                    .flatMap(layer -> layer.getSprites().stream())
                                    .anyMatch(
                                            sprite ->
                                                    "sb/dot.png"
                                                            .equals(sprite.getTexturePath())));
                    try (moe.tochi.osbtk.client.runtime.Node2d node2dClient =
                            new moe.tochi.osbtk.client.runtime.Node2d(
                                    new Node2d().name("root"))) {
                        moe.tochi.osbtk.client.runtime.Object2d node2dResult =
                                node2dClient.addChild(genericSprite);
                        Node2d node2d = convertModel(node2dResult.value(), Node2d.class);
                        assertEquals(1, node2d.getChildren().size());
                    }
                    try (moe.tochi.osbtk.client.runtime.Object2d object2dClient =
                            new moe.tochi.osbtk.client.runtime.Object2d(
                                    convertModel(
                                            new Node2d().name("object"),
                                            moe.tochi.osbtk.model.Object2d.class))) {
                        moe.tochi.osbtk.client.runtime.Object2d object2dResult =
                                object2dClient.addChildren(
                                        List.of(new Node2dChild(genericLayer)));
                        Node2d object2d = convertModel(object2dResult.value(), Node2d.class);
                        assertEquals(
                                1, object2d.getChildren().get(0).getChildren().size());
                    }
                }
            }

            try (moe.tochi.osbtk.client.runtime.Scene3d scene3dClient =
                    new moe.tochi.osbtk.client.runtime.Scene3d(
                            new Scene3d().nodes(List.of()))) {
                moe.tochi.osbtk.client.runtime.Object3d scene3dResult =
                        scene3dClient.addChildren(
                                List.of(
                                        new Node3dChild(genericSprite),
                                        new Node3dChild(genericLayer)));
                moe.tochi.osbtk.model.Object3d scene3dValue =
                        convertModel(
                                scene3dResult.value(), moe.tochi.osbtk.model.Object3d.class);
                List<Node3d> nodes = scene3dValue.getChildren();
                assertEquals(2, nodes.size());
                assertEquals(Node3dKind.SPRITE, nodes.get(0).getKind());
                assertEquals("sb/dot.png", nodes.get(0).getSprite());
                assertEquals(Node3dKind.GROUP, nodes.get(1).getKind());
                assertEquals(true, nodes.get(1).getChildrenInheritLayer());
                assertEquals(1, nodes.get(1).getChildren().size());
                Scene3d scene3d =
                        new Scene3d()
                                .nodes(nodes)
                                .options(new BakeOptions().endTime(0.0));
                Storyboard baked3d =
                        sb.generateScene(
                                new moe.tochi.osbtk.model.Scene().scene3d(scene3d));
                assertTrue(
                        baked3d.getLayers().stream()
                                .flatMap(layer -> layer.getSprites().stream())
                                .anyMatch(
                                        sprite ->
                                                "sb/dot.png"
                                                        .equals(sprite.getTexturePath())));
                try (moe.tochi.osbtk.client.runtime.Node3d node3dClient =
                        new moe.tochi.osbtk.client.runtime.Node3d(
                                new Node3d().kind(Node3dKind.GROUP))) {
                    moe.tochi.osbtk.client.runtime.Object3d node3dResult =
                            node3dClient.addChildren(
                                    List.of(new Node3dChild(genericSprite)));
                    moe.tochi.osbtk.model.Object3d node3d =
                            convertModel(
                                    node3dResult.value(),
                                    moe.tochi.osbtk.model.Object3d.class);
                    assertEquals(Node3dKind.SPRITE, node3d.getChildren().get(0).getKind());
                }
                try (moe.tochi.osbtk.client.runtime.Object3d object3dClient =
                        new moe.tochi.osbtk.client.runtime.Object3d(
                                convertModel(new Node3d(), moe.tochi.osbtk.model.Object3d.class))) {
                    moe.tochi.osbtk.client.runtime.Object3d object3dResult =
                            object3dClient.addChild(genericLayer);
                    moe.tochi.osbtk.model.Object3d object3d =
                            convertModel(
                                    object3dResult.value(),
                                    moe.tochi.osbtk.model.Object3d.class);
                    assertEquals(Node3dKind.GROUP, object3d.getChildren().get(0).getKind());
                }
                try (moe.tochi.osbtk.client.runtime.Node3d cameraClient =
                        new moe.tochi.osbtk.client.runtime.Node3d(new Node3d())) {
                    assertThrows(
                            Exception.class,
                            () ->
                                    cameraClient.addChildren(
                                            List.of(
                                                    new Node3dChild(
                                                            new Node3d().isCamera(true)))));
                }
            }
        }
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

        assertEquals(0.0, osb.Helpers.amplifyEasing(OsbEasing.IN_QUAD, 0.5, 2.0), 1e-6);
        assertEquals(5, osb.Helpers.sampleEasing(OsbEasing.IN_QUAD, 5).size());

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
        var eased = osb.Helpers.applyEasingToScene(scene, OsbEasing.IN_QUAD, 4);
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

}
