package libraries;

import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.api.EasingAPI;
import moe.tochi.osbtk.model.EasingSegmentInput;
import moe.tochi.osbtk.client.EasingAmplifyBezierOptions;
import moe.tochi.osbtk.client.EasingAmplifyEasingOptions;
import moe.tochi.osbtk.client.EasingBezierValueOptions;
import moe.tochi.osbtk.client.EasingBlendEasingOptions;
import moe.tochi.osbtk.client.EasingComposeEasingOptions;
import moe.tochi.osbtk.client.EasingMirrorEasingOptions;
import moe.tochi.osbtk.client.EasingPingPongEasingOptions;
import moe.tochi.osbtk.client.EasingRemapEasingOptions;
import moe.tochi.osbtk.client.EasingRepeatEasingOptions;
import moe.tochi.osbtk.client.EasingReverseEasingOptions;
import moe.tochi.osbtk.client.EasingSampleBezierOptions;
import moe.tochi.osbtk.client.EasingSampleEasingOptions;
import moe.tochi.osbtk.client.EasingStaggerEasingOptions;
import moe.tochi.osbtk.client.EasingStretchEasingOptions;
import shared.Examples;

/** Easing helper client: amplification, blending, remapping, sampling and generic call. */
public final class Easing {
    private Easing() {}

    public static void main(String[] args) throws Exception {

        var inQuad = moe.tochi.osbtk.model.Easing.IN_QUAD;
        var outQuad = moe.tochi.osbtk.model.Easing.OUT_QUAD;

        Map<String, Object> results =
                Examples.map(
                        "amplify",
                                moe.tochi.osbtk.client.core.Easing.amplifyEasing(
                                        EasingAmplifyEasingOptions.builder()
                                                .easing(inQuad)
                                                .t(0.5)
                                                .amount(2.0)
                                                .build()),
                        "amplifyBezier",
                                moe.tochi.osbtk.client.core.Easing.amplifyBezier(
                                        EasingAmplifyBezierOptions.builder()
                                                .x1(0.42)
                                                .y1(0.0)
                                                .x2(0.58)
                                                .y2(1.0)
                                                .t(0.5)
                                                .amount(2.0)
                                                .build()),
                        "bezier",
                                moe.tochi.osbtk.client.core.Easing.bezierValue(
                                        EasingBezierValueOptions.builder()
                                                .x1(0.42)
                                                .y1(0.0)
                                                .x2(0.58)
                                                .y2(1.0)
                                                .t(0.5)
                                                .build()),
                        "blend",
                                moe.tochi.osbtk.client.core.Easing.blendEasing(
                                        EasingBlendEasingOptions.builder()
                                                .a(inQuad)
                                                .b(outQuad)
                                                .t(0.5)
                                                .amount(0.5)
                                                .build()),
                        "call",
                                moe.tochi.osbtk.client.core.Easing.call(
                                        "moe.tochi.osbtk.client.core.Easing.reverseEasing",
                                        Map.of("easing", "InQuad", "t", 0.5)),
                        "compose",
                                moe.tochi.osbtk.client.core.Easing.composeEasing(
                                        EasingComposeEasingOptions.builder()
                                                .outer(outQuad)
                                                .inner(inQuad)
                                                .t(0.5)
                                                .build()),
                        "mirror",
                                moe.tochi.osbtk.client.core.Easing.mirrorEasing(
                                        EasingMirrorEasingOptions.builder()
                                                .easing(inQuad)
                                                .t(0.25)
                                                .build()),
                        "pingPong",
                                moe.tochi.osbtk.client.core.Easing.pingPongEasing(
                                        EasingPingPongEasingOptions.builder()
                                                .easing(inQuad)
                                                .t(0.75)
                                                .build()),
                        "remap",
                                moe.tochi.osbtk.client.core.Easing.remapEasing(
                                        EasingRemapEasingOptions.builder()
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
                                moe.tochi.osbtk.client.core.Easing.repeatEasing(
                                        EasingRepeatEasingOptions.builder()
                                                .easing(inQuad)
                                                .t(1.25)
                                                .count(2)
                                                .build()),
                        "reverse",
                                moe.tochi.osbtk.client.core.Easing.reverseEasing(
                                        EasingReverseEasingOptions.builder()
                                                .easing(inQuad)
                                                .t(0.25)
                                                .build()),
                        "sample",
                                moe.tochi.osbtk.client.core.Easing.sampleEasing(
                                        EasingSampleEasingOptions.builder()
                                                .easing(inQuad)
                                                .count(5)
                                                .build()),
                        "sampleBezier",
                                moe.tochi.osbtk.client.core.Easing.sampleBezier(
                                        EasingSampleBezierOptions.builder()
                                                .x1(0.42)
                                                .y1(0.0)
                                                .x2(0.58)
                                                .y2(1.0)
                                                .count(5)
                                                .build()),
                        "stagger",
                                moe.tochi.osbtk.client.core.Easing.staggerEasing(
                                        EasingStaggerEasingOptions.builder()
                                                .index(3)
                                                .step(100.0)
                                                .build()),
                        "stretch",
                                moe.tochi.osbtk.client.core.Easing.stretchEasing(
                                        EasingStretchEasingOptions.builder()
                                                .easing(inQuad)
                                                .t(50.0)
                                                .from(0.0)
                                                .to(100.0)
                                                .build()));

        System.out.println(results);
    }
}
