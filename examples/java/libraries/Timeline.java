package libraries;

import java.util.List;
import java.util.Map;

import moe.tochi.osbtk.api.TimelineAPI;
import moe.tochi.osbtk.client.TimelineOptions;
import shared.Examples;

/** Timeline helper client: composition, slicing, transforms and generic call. */
public final class Timeline {
    private Timeline() {}

    public static void main(String[] args) throws Exception {
        var timelineClient =
                new moe.tochi.osbtk.client.core.Timeline(
                        new TimelineAPI(Examples.statelessClient()));
        Map<String, Object> channel =
                Map.of(
                        "keys",
                        List.of(
                                Map.of("time", 0.0, "value", List.of(0.0, 0.0)),
                                Map.of("time", 1000.0, "value", List.of(100.0, 50.0))));
        Map<String, Object> timeline =
                Map.of(
                        "clips",
                        List.of(
                                Map.of(
                                        "start",
                                        0.0,
                                        "channel",
                                        Map.of(
                                                "keys",
                                                List.of(
                                                        Map.of(
                                                                "time",
                                                                0.0,
                                                                "value",
                                                                List.of(0.0)),
                                                        Map.of(
                                                                "time",
                                                                100.0,
                                                                "value",
                                                                List.of(1.0))))),
                                Map.of("start", 200.0, "channel", channel)));
        TimelineOptions timelineOption =
                TimelineOptions.builder().timeline(timeline).build();

        Map<String, Object> results =
                Examples.map(
                        "add",
                                timelineClient.add(
                                        TimelineOptions.builder()
                                                .timeline(timeline)
                                                .channel(channel)
                                                .start(500.0)
                                                .build()),
                        "allClips", timelineClient.allClips(timelineOption),
                        "childCount", timelineClient.childCount(timelineOption),
                        "clipCount", timelineClient.clipCount(timelineOption),
                        "duration", timelineClient.duration(timelineOption),
                        "flush", timelineClient.flush(timelineOption),
                        "group",
                                timelineClient.group(
                                        TimelineOptions.builder().child(timeline).build()),
                        "merge",
                                timelineClient.merge(
                                        TimelineOptions.builder()
                                                .timeline(timeline)
                                                .other(timeline)
                                                .build()),
                        "create",
                                timelineClient.newOp(
                                        TimelineOptions.builder().channel(channel).build()),
                        "repeat",
                                timelineClient.repeat(
                                        TimelineOptions.builder()
                                                .timeline(timeline)
                                                .count(2)
                                                .build()),
                        "reverse", timelineClient.reverse(timelineOption),
                        "scale",
                                timelineClient.scale(
                                        TimelineOptions.builder()
                                                .timeline(timeline)
                                                .factor(2.0)
                                                .build()),
                        "shift",
                                timelineClient.shift(
                                        TimelineOptions.builder()
                                                .timeline(timeline)
                                                .delta(100.0)
                                                .build()),
                        "slice",
                                timelineClient.slice(
                                        TimelineOptions.builder()
                                                .timeline(timeline)
                                                .start(0.0)
                                                .end(100.0)
                                                .build()),
                        "stagger",
                                timelineClient.stagger(
                                        TimelineOptions.builder()
                                                .timeline(timeline)
                                                .start(0.0)
                                                .step(100.0)
                                                .count(3)
                                                .build()),
                        "timeRange", timelineClient.timeRange(timelineOption),
                        "call",
                                timelineClient.call(
                                        "timeline.durationOf", Map.of("timeline", timeline)));

        System.out.println(results);
    }
}
