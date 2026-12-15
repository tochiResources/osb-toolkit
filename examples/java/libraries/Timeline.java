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
import shared.Examples;

/** Timeline helper client: composition, slicing, transforms and generic call. */
public final class Timeline {
    private Timeline() {}

    public static void main(String[] args) throws Exception {
        var timelineClient =
                new moe.tochi.osbtk.client.core.Timeline(
                        new TimelineAPI(Examples.statelessClient()));
        Channel2d channel = Examples.channel();
        TimelineTree timeline = Examples.timeline();

        Map<String, Object> results =
                Examples.map(
                        "add",
                                timelineClient.add(
                                        TimelineAddOptions.builder()
                                                .timeline(timeline)
                                                .channel(channel)
                                                .start(500.0)
                                                .build()),
                        "allClips",
                                timelineClient.allClips(
                                        TimelineAllClipsOptions.builder().timeline(timeline).build()),
                        "childCount",
                                timelineClient.childCount(
                                        TimelineChildCountOptions.builder().timeline(timeline).build()),
                        "clipCount",
                                timelineClient.clipCount(
                                        TimelineClipCountOptions.builder().timeline(timeline).build()),
                        "duration",
                                timelineClient.duration(
                                        TimelineDurationOptions.builder().timeline(timeline).build()),
                        "flush",
                                timelineClient.flush(
                                        TimelineFlushOptions.builder().timeline(timeline).build()),
                        "group",
                                timelineClient.group(
                                        TimelineGroupOptions.builder()
                                                .timeline(timeline)
                                                .child(timeline)
                                                .build()),
                        "merge",
                                timelineClient.merge(
                                        TimelineMergeOptions.builder()
                                                .timeline(timeline)
                                                .other(timeline)
                                                .build()),
                        "create", timelineClient.newOp(),
                        "repeat",
                                timelineClient.repeat(
                                        TimelineRepeatOptions.builder()
                                                .timeline(timeline)
                                                .count(2)
                                                .build()),
                        "reverse",
                                timelineClient.reverse(
                                        TimelineReverseOptions.builder().timeline(timeline).build()),
                        "scale",
                                timelineClient.scale(
                                        TimelineScaleOptions.builder()
                                                .timeline(timeline)
                                                .factor(2.0)
                                                .build()),
                        "shift",
                                timelineClient.shift(
                                        TimelineShiftOptions.builder()
                                                .timeline(timeline)
                                                .delta(100.0)
                                                .build()),
                        "slice",
                                timelineClient.slice(
                                        TimelineSliceOptions.builder()
                                                .timeline(timeline)
                                                .start(0.0)
                                                .end(100.0)
                                                .build()),
                        "stagger",
                                timelineClient.stagger(
                                        TimelineStaggerOptions.builder()
                                                .timeline(timeline)
                                                .step(100.0)
                                                .build()),
                        "timeRange",
                                timelineClient.timeRange(
                                        TimelineTimeRangeOptions.builder().timeline(timeline).build()),
                        "call",
                                timelineClient.call(
                                        "timeline.durationOf", Map.of("timeline", timeline)));

        System.out.println(results);
    }
}
