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
import moe.tochi.osbtk.model.Easing;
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
import moe.tochi.osbtk.model.SceneKind;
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

/** The Java SDK (Scenes): generated models and clients driven through the native bridge. */
class OsbTKSdkScenesTest {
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

}
