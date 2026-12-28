package libraries;

import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.api.KeyframeAPI;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.FlattenMode;
import moe.tochi.osbtk.client.KeyframeAlignKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeEaseKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeFlattenOptions;
import moe.tochi.osbtk.client.KeyframeLoopKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeMergeKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeMirrorOptions;
import moe.tochi.osbtk.client.KeyframeOffsetKeyframesOptions;
import moe.tochi.osbtk.client.KeyframePulseOptions;
import moe.tochi.osbtk.client.KeyframeRandomizeOptions;
import moe.tochi.osbtk.client.KeyframeRepeatKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeResampleKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeReverseKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeScaleKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeScatterOptions;
import moe.tochi.osbtk.client.KeyframeSimplifyKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeSmoothKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeStaggerOptions;
import examples.Examples;

/** Keyframe helper client: constructors, channel transforms and generic call. */
public final class Keyframe {
    private Keyframe() {}

    public static void main(String[] args) throws Exception {
        Channel2d channel = Examples.channel();

        Map<String, Object> results =
                Examples.map(
                        // A channel is a list of timed values. `alignKeyframes` snaps the times to
                        // a beat length; `easeKeyframes` sets the easing between them.
                        "align",
                                moe.tochi.osbtk.client.core.Keyframe.alignKeyframes(
                                        KeyframeAlignKeyframesOptions.builder()
                                                .channel(channel)
                                                .beat(250.0)
                                                .build()),

                        "ease",
                                moe.tochi.osbtk.client.core.Keyframe.easeKeyframes(
                                        KeyframeEaseKeyframesOptions.builder()
                                                .channel(channel)
                                                .easing(OsbEasing.OUT_QUAD)
                                                .build()),

                        // `flatten` collapses the values to one (here their mean).
                        "flatten",
                                moe.tochi.osbtk.client.core.Keyframe.flatten(
                                        KeyframeFlattenOptions.builder()
                                                .channel(channel)
                                                .mode(FlattenMode.MEAN)
                                                .build()),

                        // `loopKeyframes` and `repeatKeyframes` play the channel `count` times;
                        // `mergeKeyframes` joins two channels; `mirror` reflects the times around a
                        // pivot.
                        "loop",
                                moe.tochi.osbtk.client.core.Keyframe.loopKeyframes(
                                        KeyframeLoopKeyframesOptions.builder()
                                                .channel(channel)
                                                .count(2)
                                                .build()),

                        "merge",
                                moe.tochi.osbtk.client.core.Keyframe.mergeKeyframes(
                                        KeyframeMergeKeyframesOptions.builder()
                                                .channel(channel)
                                                .other(channel)
                                                .build()),

                        "mirror",
                                moe.tochi.osbtk.client.core.Keyframe.mirror(
                                        KeyframeMirrorOptions.builder()
                                                .channel(channel)
                                                .pivot(100.0)
                                                .build()),

                        "offset",
                                moe.tochi.osbtk.client.core.Keyframe.offsetKeyframes(
                                        KeyframeOffsetKeyframesOptions.builder()
                                                .channel(channel)
                                                .delta(10.0)
                                                .build()),

                        // Generators: `pulse` builds a wave from an amplitude and frequency;
                        // `scatter` and `stagger` build seeded or evenly delayed values.
                        "pulse",
                                moe.tochi.osbtk.client.core.Keyframe.pulse(
                                        KeyframePulseOptions.builder()
                                                .amplitude(10.0)
                                                .frequency(2.0)
                                                .build()),

                        // `randomize` replaces the values with seeded random ones between min and
                        // max.
                        "randomize",
                                moe.tochi.osbtk.client.core.Keyframe.randomize(
                                        KeyframeRandomizeOptions.builder()
                                                .channel(channel)
                                                .seed(1L)
                                                .min(0.0)
                                                .max(10.0)
                                                .build()),

                        "repeat",
                                moe.tochi.osbtk.client.core.Keyframe.repeatKeyframes(
                                        KeyframeRepeatKeyframesOptions.builder()
                                                .channel(channel)
                                                .count(2)
                                                .build()),

                        // `resampleKeyframes` evaluates the channel at `count` even times;
                        // `simplifyKeyframes` drops keys the curve does not need within a
                        // tolerance; `smoothKeyframes` averages over a window.
                        "resample",
                                moe.tochi.osbtk.client.core.Keyframe.resampleKeyframes(
                                        KeyframeResampleKeyframesOptions.builder()
                                                .channel(channel)
                                                .count(5)
                                                .build()),

                        "reverse",
                                moe.tochi.osbtk.client.core.Keyframe.reverseKeyframes(
                                        KeyframeReverseKeyframesOptions.builder()
                                                .channel(channel)
                                                .build()),

                        "scale",
                                moe.tochi.osbtk.client.core.Keyframe.scaleKeyframes(
                                        KeyframeScaleKeyframesOptions.builder()
                                                .channel(channel)
                                                .factor(2.0)
                                                .build()),

                        "scatter",
                                moe.tochi.osbtk.client.core.Keyframe.scatter(
                                        KeyframeScatterOptions.builder().seed(1L).count(5).build()),

                        "simplify",
                                moe.tochi.osbtk.client.core.Keyframe.simplifyKeyframes(
                                        KeyframeSimplifyKeyframesOptions.builder()
                                                .channel(channel)
                                                .tolerance(0.5)
                                                .build()),

                        "smooth",
                                moe.tochi.osbtk.client.core.Keyframe.smoothKeyframes(
                                        KeyframeSmoothKeyframesOptions.builder()
                                                .channel(channel)
                                                .window(3)
                                                .build()),

                        "stagger",
                                moe.tochi.osbtk.client.core.Keyframe.stagger(
                                        KeyframeStaggerOptions.builder()
                                                .index(3)
                                                .step(100.0)
                                                .build()),

                        "call",
                                moe.tochi.osbtk.client.core.Keyframe.call(
                                        "keyframe.scaleKeyframes",
                                        Map.of("channel", channel, "factor", 2.0)));

        System.out.println(results);
    }
}
