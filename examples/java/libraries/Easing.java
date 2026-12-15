package libraries;

import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.api.EasingAPI;
import moe.tochi.osbtk.client.EasingHelperOptions;
import moe.tochi.osbtk.model.EasingSegmentInput;
import shared.Examples;

/** Easing helper client: amplification, blending, remapping, sampling and generic call. */
public final class Easing {
    private Easing() {}

    public static void main(String[] args) throws Exception {
        var easing =
                new moe.tochi.osbtk.client.core.Easing(
                        new EasingAPI(Examples.statelessClient()));
        var inQuad = moe.tochi.osbtk.model.Easing.IN_QUAD;
        var outQuad = moe.tochi.osbtk.model.Easing.OUT_QUAD;

        Map<String, Object> results =
                Examples.map(
                        "amplify",
                                easing.amplifyEasing(
                                        EasingHelperOptions.builder()
                                                .easing(inQuad)
                                                .t(0.5)
                                                .amount(2.0)
                                                .build()),
                        "amplifyBezier",
                                easing.amplifyBezier(
                                        EasingHelperOptions.builder()
                                                .x1(0.42)
                                                .y1(0.0)
                                                .x2(0.58)
                                                .y2(1.0)
                                                .t(0.5)
                                                .amount(2.0)
                                                .build()),
                        "bezier",
                                easing.bezierValue(
                                        EasingHelperOptions.builder()
                                                .x1(0.42)
                                                .y1(0.0)
                                                .x2(0.58)
                                                .y2(1.0)
                                                .t(0.5)
                                                .build()),
                        "blend",
                                easing.blendEasing(
                                        EasingHelperOptions.builder()
                                                .a(inQuad)
                                                .b(outQuad)
                                                .t(0.5)
                                                .amount(0.5)
                                                .build()),
                        "call",
                                easing.call(
                                        "easing.reverseEasing",
                                        Map.of("easing", "InQuad", "t", 0.5)),
                        "compose",
                                easing.composeEasing(
                                        EasingHelperOptions.builder()
                                                .outer(outQuad)
                                                .inner(inQuad)
                                                .t(0.5)
                                                .build()),
                        "mirror",
                                easing.mirrorEasing(
                                        EasingHelperOptions.builder()
                                                .easing(inQuad)
                                                .t(0.25)
                                                .build()),
                        "pingPong",
                                easing.pingPongEasing(
                                        EasingHelperOptions.builder()
                                                .easing(inQuad)
                                                .t(0.75)
                                                .build()),
                        "remap",
                                easing.remapEasing(
                                        EasingHelperOptions.builder()
                                                .segments(
                                                        List.of(
                                                                new EasingSegmentInput()
                                                                        .start(0.0)
                                                                        .end(0.5)
                                                                        .from(0.0)
                                                                        .to(0.5)
                                                                        .easing(inQuad),
                                                                new EasingSegmentInput()
                                                                        .start(0.5)
                                                                        .end(1.0)
                                                                        .from(0.5)
                                                                        .to(1.0)
                                                                        .easing(outQuad)))
                                                .t(0.5)
                                                .build()),
                        "repeat",
                                easing.repeatEasing(
                                        EasingHelperOptions.builder()
                                                .easing(inQuad)
                                                .t(1.25)
                                                .count(2)
                                                .build()),
                        "reverse",
                                easing.reverseEasing(
                                        EasingHelperOptions.builder()
                                                .easing(inQuad)
                                                .t(0.25)
                                                .build()),
                        "sample",
                                easing.sampleEasing(
                                        EasingHelperOptions.builder()
                                                .easing(inQuad)
                                                .count(5)
                                                .build()),
                        "sampleBezier",
                                easing.sampleBezier(
                                        EasingHelperOptions.builder()
                                                .x1(0.42)
                                                .y1(0.0)
                                                .x2(0.58)
                                                .y2(1.0)
                                                .count(5)
                                                .build()),
                        "stagger",
                                easing.staggerEasing(
                                        EasingHelperOptions.builder()
                                                .index(3)
                                                .step(100.0)
                                                .build()),
                        "stretch",
                                easing.stretchEasing(
                                        EasingHelperOptions.builder()
                                                .easing(inQuad)
                                                .t(50.0)
                                                .from(0.0)
                                                .to(100.0)
                                                .build()));

        System.out.println(results);
    }
}
