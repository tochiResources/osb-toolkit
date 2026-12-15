package libraries;

import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.api.KeyframeAPI;
import moe.tochi.osbtk.client.KeyframeOptions;
import moe.tochi.osbtk.model.Easing;
import shared.Examples;

/** Keyframe helper client: constructors, channel transforms and generic call. */
public final class Keyframe {
    private Keyframe() {}

    public static void main(String[] args) throws Exception {
        var keyframe =
                new moe.tochi.osbtk.client.core.Keyframe(
                        new KeyframeAPI(Examples.statelessClient()));
        Map<String, Object> channel =
                Map.of(
                        "keys",
                        List.of(
                                Map.of("time", 0.0, "value", List.of(0.0, 0.0)),
                                Map.of("time", 1000.0, "value", List.of(100.0, 50.0))));

        Map<String, Object> results =
                Examples.map(
                        "align",
                                keyframe.alignKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .beat(250.0)
                                                .build()),
                        "ease",
                                keyframe.easeKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .easing(Easing.OUT_QUAD)
                                                .build()),
                        "flatten",
                                keyframe.flatten(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .mode("mean")
                                                .build()),
                        "loop",
                                keyframe.loopKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .count(2)
                                                .build()),
                        "merge",
                                keyframe.mergeKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .other(channel)
                                                .build()),
                        "mirror",
                                keyframe.mirror(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .pivot(100.0)
                                                .build()),
                        "offset",
                                keyframe.offsetKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .delta(10.0)
                                                .build()),
                        "pulse",
                                keyframe.pulse(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .amplitude(10.0)
                                                .frequency(2.0)
                                                .build()),
                        "randomize",
                                keyframe.randomize(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .seed(1L)
                                                .min(List.of(0.0))
                                                .max(List.of(10.0))
                                                .build()),
                        "repeat",
                                keyframe.repeatKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .count(2)
                                                .build()),
                        "resample",
                                keyframe.resampleKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .count(5)
                                                .build()),
                        "reverse",
                                keyframe.reverseKeyframes(
                                        KeyframeOptions.builder().channel(channel).build()),
                        "scale",
                                keyframe.scaleKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .factor(2.0)
                                                .build()),
                        "scatter",
                                keyframe.scatter(
                                        KeyframeOptions.builder().seed(1L).count(5).build()),
                        "simplify",
                                keyframe.simplifyKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .tolerance(0.5)
                                                .build()),
                        "smooth",
                                keyframe.smoothKeyframes(
                                        KeyframeOptions.builder()
                                                .channel(channel)
                                                .window(3)
                                                .build()),
                        "stagger",
                                keyframe.stagger(
                                        KeyframeOptions.builder().index(3).step(100.0).build()),
                        "call",
                                keyframe.call(
                                        "keyframe.scaleKeyframes",
                                        Map.of("channel", channel, "factor", 2.0)));

        System.out.println(results);
    }
}
