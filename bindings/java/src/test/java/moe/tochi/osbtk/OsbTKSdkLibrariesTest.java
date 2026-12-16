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

/** The Java SDK (Libraries): generated models and clients driven through the native bridge. */
class OsbTKSdkLibrariesTest {
    @Test
    void readsBackTheBuiltStoryboard() throws Exception {
        final String[] captured = new String[2];

        class Effect extends osb.Generator {
            @Override
            public Storyboard generate() throws ApiException {
                Layer layer = getLayer("Foreground");
                Sprite sprite = layer.createSprite("sb/dot.png", OsbOrigin.CENTRE);
                sprite.fade(Easing.NONE, 0.0, 1000.0, 0.0, 1.0);
                moe.tochi.osbtk.model.Storyboard storyboard = super.generate();
                moe.tochi.osbtk.model.StoryboardLayer foreground =
                        storyboard.getLayers().stream()
                                .filter(entry -> "Foreground".equals(entry.getIdentifier()))
                                .findFirst()
                                .orElseThrow();
                captured[0] = foreground.getSprites().get(0).getTexturePath();
                captured[1] = foreground.getSprites().get(0).getCommands().get(0).getKind().getValue();
                return storyboard;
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

        class Effect extends osb.Generator {
            @Override
            public Storyboard generate() throws ApiException {
                Layer group = getLayer("Group");
                group.createSprite("sb/group.png", OsbOrigin.CENTRE);
                Group child = group.createGroup();
                child.createSprite("sb/child.png", OsbOrigin.CENTRE);
                child.reverseDepth(true);
                child.addIndex(3.0);
                child.addIndex(-1.0);
                var indexes = child.indexes();
                result[0] = indexes.getHighest();
                result[1] = indexes.getLowest();
                result[2] = spriteCount();
                child.discard();
                return super.generate();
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
                        moe.tochi.osbtk.client.runtime.Helpers.call(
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

}
