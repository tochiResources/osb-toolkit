package libraries;

import java.util.Map;

import moe.tochi.osbtk.api.TimelineAPI;
import moe.tochi.osbtk.client.TimelineAddOptions;
import moe.tochi.osbtk.client.TimelineAllClipsOptions;
import moe.tochi.osbtk.client.TimelineChildCountOptions;
import moe.tochi.osbtk.client.TimelineClipCountOptions;
import moe.tochi.osbtk.client.TimelineDurationOptions;
import moe.tochi.osbtk.client.TimelineFlushOptions;
import moe.tochi.osbtk.client.TimelineGroupOptions;
import moe.tochi.osbtk.client.TimelineMergeOptions;
import moe.tochi.osbtk.client.TimelineRepeatOptions;
import moe.tochi.osbtk.client.TimelineReverseOptions;
import moe.tochi.osbtk.client.TimelineScaleOptions;
import moe.tochi.osbtk.client.TimelineShiftOptions;
import moe.tochi.osbtk.client.TimelineSliceOptions;
import moe.tochi.osbtk.client.TimelineStaggerOptions;
import moe.tochi.osbtk.client.TimelineTimeRangeOptions;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.TimelineTree;
import examples.Examples;

/** Timeline helper client: composition, slicing, transforms and generic call. */
public final class Timeline {
    private Timeline() {}

    public static void main(String[] args) throws Exception {
        Channel2d channel = Examples.channel();
        TimelineTree timeline = Examples.timeline();

        // A timeline holds clips (channels placed at a start time) and child timelines. `add`
        // places a channel at 500 ms.
        Map<String, Object> results =
                Examples.map(
                        "add",
                                moe.tochi.osbtk.client.core.Timeline.add(
                                        TimelineAddOptions.builder()
                                                .timeline(timeline)
                                                .channel(channel)
                                                .start(500.0)
                                                .build()),

                        // Queries: every clip (children included), the child and clip counts and
                        // the total duration.
                        "allClips",
                                moe.tochi.osbtk.client.core.Timeline.allClips(
                                        TimelineAllClipsOptions.builder()
                                                .timeline(timeline)
                                                .build()),

                        "childCount",
                                moe.tochi.osbtk.client.core.Timeline.childCount(
                                        TimelineChildCountOptions.builder()
                                                .timeline(timeline)
                                                .build()),

                        "clipCount",
                                moe.tochi.osbtk.client.core.Timeline.clipCount(
                                        TimelineClipCountOptions.builder()
                                                .timeline(timeline)
                                                .build()),

                        "duration",
                                moe.tochi.osbtk.client.core.Timeline.duration(
                                        TimelineDurationOptions.builder()
                                                .timeline(timeline)
                                                .build()),

                        // `flush` bakes the clips into a single timeline; `group` nests one as a
                        // child and `merge` joins two.
                        "flush",
                                moe.tochi.osbtk.client.core.Timeline.flush(
                                        TimelineFlushOptions.builder().timeline(timeline).build()),

                        "group",
                                moe.tochi.osbtk.client.core.Timeline.group(
                                        TimelineGroupOptions.builder()
                                                .timeline(timeline)
                                                .child(timeline)
                                                .build()),

                        "merge",
                                moe.tochi.osbtk.client.core.Timeline.merge(
                                        TimelineMergeOptions.builder()
                                                .timeline(timeline)
                                                .other(timeline)
                                                .build()),

                        "create", moe.tochi.osbtk.client.core.Timeline.newOp(),

                        // Time edits on the whole tree: repeat, reverse, scale, shift, slice a
                        // window and stagger the clips `step` ms apart.
                        "repeat",
                                moe.tochi.osbtk.client.core.Timeline.repeat(
                                        TimelineRepeatOptions.builder()
                                                .timeline(timeline)
                                                .count(2)
                                                .build()),

                        "reverse",
                                moe.tochi.osbtk.client.core.Timeline.reverse(
                                        TimelineReverseOptions.builder()
                                                .timeline(timeline)
                                                .build()),

                        "scale",
                                moe.tochi.osbtk.client.core.Timeline.scale(
                                        TimelineScaleOptions.builder()
                                                .timeline(timeline)
                                                .factor(2.0)
                                                .build()),

                        "shift",
                                moe.tochi.osbtk.client.core.Timeline.shift(
                                        TimelineShiftOptions.builder()
                                                .timeline(timeline)
                                                .delta(100.0)
                                                .build()),

                        "slice",
                                moe.tochi.osbtk.client.core.Timeline.slice(
                                        TimelineSliceOptions.builder()
                                                .timeline(timeline)
                                                .start(0.0)
                                                .end(100.0)
                                                .build()),

                        "stagger",
                                moe.tochi.osbtk.client.core.Timeline.stagger(
                                        TimelineStaggerOptions.builder()
                                                .timeline(timeline)
                                                .step(100.0)
                                                .build()),

                        "timeRange",
                                moe.tochi.osbtk.client.core.Timeline.timeRange(
                                        TimelineTimeRangeOptions.builder()
                                                .timeline(timeline)
                                                .build()),

                        "call",
                                moe.tochi.osbtk.client.core.Timeline.call(
                                        "timeline.durationOf", Map.of("timeline", timeline)));

        System.out.println(results);
    }
}
