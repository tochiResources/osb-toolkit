package libraries;

import java.util.List;
import java.util.Map;

import com.google.gson.reflect.TypeToken;

import moe.tochi.osbtk.JSON;
import moe.tochi.osbtk.api.HelpersAPI;
import moe.tochi.osbtk.model.Color4;
import moe.tochi.osbtk.model.OsbOrigin;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.osb;
import shared.Examples;

/** Typed motion-graphics helper namespaces and the generated Helpers client. */
public final class Helpers {
    private Helpers() {}

    public static void main(String[] args) throws Exception {
        Map<String, Object> channel =
                Map.of(
                        "keys",
                        List.of(
                                Map.of("time", 0.0, "value", List.of(0.0, 0.0)),
                                Map.of("time", 1000.0, "value", List.of(100.0, 50.0))));
        String raw =
                "[{\"kind\":\"fade\",\"startTime\":0,\"endTime\":100,\"easing\":\"None\","
                        + "\"start\":{\"kind\":\"scalar\",\"value\":0},\"end\":{\"kind\":\"scalar\",\"value\":1}}]";
        List<StoryboardCommand> commands =
                JSON.getGson()
                        .fromJson(
                                raw, new TypeToken<List<StoryboardCommand>>() {}.getType());
        Map<String, Object> timeline = Map.of("clips", List.of());
        Color4 rgb = Examples.rgb();

        Map<String, Object> helperResults =
                Examples.map(
                        "call",
                                osb.Helpers.call(
                                        "easing.stretchEasing",
                                        Map.of(
                                                "easing",
                                                "InQuad",
                                                "t",
                                                50.0,
                                                "from",
                                                0.0,
                                                "to",
                                                100.0)),
                        "keyframeCall",
                                osb.Helpers.call(
                                        "keyframe.scaleKeyframes",
                                        Map.of("channel", channel, "factor", 2.0)),
                        "commandCall",
                                osb.Helpers.call(
                                        "command.shiftCommands",
                                        Map.of("commands", commands, "delta", 50.0)),
                        "colorCall", osb.Helpers.lighten(rgb, 0.2),
                        "originCall",
                                osb.Helpers.resolveAnchor(
                                        OsbOrigin.CENTRE,
                                        new Vector2().x(10.0).y(-5.0),
                                        100.0,
                                        100.0),
                        "easingCall",
                                osb.Helpers.call(
                                        "easing.stretchEasing",
                                        Map.of(
                                                "easing",
                                                "InQuad",
                                                "t",
                                                50.0,
                                                "from",
                                                0.0,
                                                "to",
                                                100.0)),
                        "timelineCall", osb.Helpers.timelineDuration(timeline),
                        "scene2dCall",
                                osb.Helpers.resolveScene2d(
                                        Map.of(
                                                "root",
                                                Map.of("name", "root", "children", List.of())),
                                        Map.of()),
                        "scene3dCall",
                                osb.Helpers.call(
                                        "scene3d.orbit",
                                        Map.of("radius", 10.0, "count", 5)));

        var helperClient =
                new moe.tochi.osbtk.client.runtime.Helpers(
                        new HelpersAPI(Examples.statelessClient()));
        Map<String, Object> helperService =
                Examples.map(
                        "call",
                                helperClient.call(
                                        "easing.stretchEasing",
                                        Map.of(
                                                "easing",
                                                "InQuad",
                                                "t",
                                                50.0,
                                                "from",
                                                0.0,
                                                "to",
                                                100.0)),
                        "commands",
                                helperClient.commands(
                                        "command.shiftCommands",
                                        Map.of("commands", commands, "delta", 50.0)),
                        "keyframes",
                                helperClient.keyframes(
                                        "keyframe.scaleKeyframes",
                                        Map.of("channel", channel, "factor", 2.0)));

        System.out.println(
                Examples.map(
                        "helperResults", helperResults,
                        "helperService", helperService));
    }
}
