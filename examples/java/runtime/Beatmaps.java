package runtime;

import java.nio.file.Files;
import java.nio.file.Path;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.osb;
import moe.tochi.osbtk.api.BeatmapAPI;
import moe.tochi.osbtk.api.ControlPointAPI;
import moe.tochi.osbtk.client.BeatmapTimeOptions;
import moe.tochi.osbtk.client.BeatmapValueOptions;
import moe.tochi.osbtk.client.ControlPointValueOptions;
import moe.tochi.osbtk.client.DifficultyRangeOptions;
import moe.tochi.osbtk.client.TimingTickOptions;
import moe.tochi.osbtk.client.TimingTickSpanOptions;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.BeatmapsResult;
import moe.tochi.osbtk.model.ControlPoint;
import moe.tochi.osbtk.model.ControlPointsResult;
import moe.tochi.osbtk.model.HitObjectsResult;
import moe.tochi.osbtk.model.LoadBeatmapResult;
import moe.tochi.osbtk.model.OptionalControlPointResult;
import moe.tochi.osbtk.model.TimingPointsResult;
import moe.tochi.osbtk.model.TimingTicksResult;
import shared.Examples;

/** Runtime beatmap loading, mapset context queries and the Beatmap/ControlPoint clients. */
public final class Beatmaps {
    private Beatmaps() {}

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("runtime-beatmaps");
        try {
            Path osuPath = root.resolve("map.osu");
            Files.writeString(osuPath, Examples.OSU);

            osb.Storyboarding.createStoryboard(
                    StoryboardOptions.builder().width(640.0).height(480.0).build(),
                    runtime -> {
                        LoadBeatmapResult loaded = runtime.generator().loadBeatmap(Examples.OSU);
                        Object loadedFile =
                                Examples.attempt(
                                        "Generator.loadBeatmapFile",
                                        () -> runtime.generator().loadBeatmapFile(osuPath.toString()));
                        double beatmapCount = runtime.generator().beatmapCount();
                        BeatmapsResult beatmaps = runtime.generator().beatmaps();
                        boolean selected = runtime.generator().selectBeatmap("Normal");
                        Beatmap beatmap = runtime.generator().getBeatmap("Normal");
                        Beatmap activeBeatmap = runtime.generator().beatmap();
                        HitObjectsResult hitObjects = runtime.generator().hitObjects();
                        ControlPointsResult controlPoints = runtime.generator().controlPoints();
                        TimingPointsResult timingPoints = runtime.generator().timingPoints();
                        TimingTicksResult timingTicks =
                                runtime.generator()
                                        .timingTicks(
                                                TimingTickSpanOptions.builder()
                                                        .startTime(0.0)
                                                        .endTime(2000.0)
                                                        .snapDivisor(4)
                                                        .build());
                        ControlPoint timingPointAt = runtime.generator().timingPointAt(1000.0);
                        ControlPoint controlPointAt = runtime.generator().controlPointAt(1000.0);

                        ApiClient client = Examples.statelessClient();
                        var beatmapClient =
                                new moe.tochi.osbtk.client.runtime.Beatmap(new BeatmapAPI(client));
                        Beatmap beatmapInfo =
                                beatmapClient.info(BeatmapValueOptions.builder().beatmap(beatmap).build());
                        double beatmapDifficulty =
                                beatmapClient.difficultyRange(
                                        DifficultyRangeOptions.builder()
                                                .difficulty(5.0)
                                                .max(10.0)
                                                .mid(6.0)
                                                .min(4.0)
                                                .build());
                        BeatmapTimeOptions at1000 =
                                BeatmapTimeOptions.builder().beatmap(beatmap).time(1000.0).build();
                        double bpmAt = beatmapClient.bpmAt(at1000);
                        double beatDurationAt = beatmapClient.beatDurationAt(at1000);
                        OptionalControlPointResult beatmapControlPoint =
                                beatmapClient.controlPointAt(at1000);
                        BeatmapValueOptions beatmapOptions =
                                BeatmapValueOptions.builder().beatmap(beatmap).build();
                        ControlPointsResult beatmapControlPoints =
                                beatmapClient.controlPoints(beatmapOptions);
                        ControlPoint beatmapTimingPoint = beatmapClient.timingPointAt(at1000);
                        TimingPointsResult beatmapTimingPoints =
                                beatmapClient.timingPoints(beatmapOptions);
                        HitObjectsResult beatmapHitObjects = beatmapClient.hitObjects(beatmapOptions);
                        double beatmapHitObjectCount = beatmapClient.hitObjectCount(beatmapOptions);
                        TimingTicksResult beatmapTicks =
                                beatmapClient.timingTicks(
                                        TimingTickOptions.builder()
                                                .beatmap(beatmap)
                                                .startTime(0.0)
                                                .endTime(1000.0)
                                                .snapDivisor(4)
                                                .build());

                        var controlPointClient =
                                new moe.tochi.osbtk.client.runtime.ControlPoint(
                                        new ControlPointAPI(client));
                        ControlPoint controlPoint = beatmap.getTimingPoints().get(0);
                        ControlPointValueOptions cpOptions =
                                ControlPointValueOptions.builder().controlPoint(controlPoint).build();
                        double cpBpm = controlPointClient.bpm(cpOptions);
                        boolean cpInherited = controlPointClient.isInherited(cpOptions);

                        System.out.println(
                                Examples.map(
                                        "loaded", loaded.getHitObjects(),
                                        "loadedFile", loadedFile,
                                        "beatmapCount", beatmapCount,
                                        "beatmaps", beatmaps.getCount(),
                                        "selected", selected,
                                        "title", beatmapInfo.getTitle(),
                                        "active", activeBeatmap.getVersion(),
                                        "hitObjects", hitObjects.getHitObjects().size(),
                                        "controlPoints", controlPoints.getControlPoints().size(),
                                        "timingPoints", timingPoints.getTimingPoints().size(),
                                        "timingTicks", timingTicks.getTicks().size(),
                                        "timingPointAt", timingPointAt.getTime(),
                                        "controlPointAt", controlPointAt.getTime(),
                                        "difficulty", beatmapDifficulty,
                                        "bpmAt", bpmAt,
                                        "beatDurationAt", beatDurationAt,
                                        "cp",
                                                beatmapControlPoint.getControlPoint() == null
                                                        ? null
                                                        : beatmapControlPoint.getControlPoint().getTime(),
                                        "cpCount", beatmapControlPoints.getControlPoints().size(),
                                        "timingPoint", beatmapTimingPoint.getTime(),
                                        "timingPointCount", beatmapTimingPoints.getTimingPoints().size(),
                                        "beatmapHitObjects", beatmapHitObjects.getHitObjects().size(),
                                        "hitObjectCount", beatmapHitObjectCount,
                                        "ticks", beatmapTicks.getTicks().size(),
                                        "cpBpm", cpBpm,
                                        "cpInherited", cpInherited));
            });
        } finally {
            Examples.removeDir(root);
        }
    }
}
