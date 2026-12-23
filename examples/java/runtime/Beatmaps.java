package runtime;

import java.nio.file.Files;
import java.nio.file.Path;

import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.osb;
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
import examples.Examples;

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
                    sb -> {
                        LoadBeatmapResult loaded = sb.loadBeatmap(Examples.OSU);
                        Object loadedFile =
                                Examples.attempt(
                                        "Generator.loadBeatmapFile",
                                        () -> sb.loadBeatmapFile(osuPath.toString()));
                        double beatmapCount = sb.beatmapCount();
                        BeatmapsResult beatmaps = sb.beatmaps();
                        boolean selected = sb.selectBeatmap("Normal");
                        moe.tochi.osbtk.client.runtime.Beatmap beatmap =
                                sb.getBeatmap("Normal");
                        Beatmap activeBeatmap = sb.beatmap();
                        HitObjectsResult hitObjects = sb.hitObjects();
                        ControlPointsResult controlPoints = sb.controlPoints();
                        TimingPointsResult timingPoints = sb.timingPoints();
                        TimingTicksResult timingTicks =
                                sb
                                        .timingTicks(
                                                TimingTickSpanOptions.builder()
                                                        .startTime(0.0)
                                                        .endTime(2000.0)
                                                        .snapDivisor(4)
                                                        .build());
                        ControlPoint timingPointAt = sb.timingPointAt(1000.0);
                        ControlPoint controlPointAt = sb.controlPointAt(1000.0);

                        Beatmap beatmapInfo = beatmap.info().value() instanceof Beatmap value
                                ? value
                                : Examples.asModel(beatmap.info().value(), Beatmap.class);
                        double beatmapDifficulty =
                                beatmap.difficultyRange(
                                        DifficultyRangeOptions.builder()
                                                .difficulty(5.0)
                                                .max(10.0)
                                                .mid(6.0)
                                                .min(4.0)
                                                .build());
                        double bpmAt = beatmap.bpmAt(1000.0);
                        double beatDurationAt = beatmap.beatDurationAt(1000.0);
                        OptionalControlPointResult beatmapControlPoint =
                                beatmap.controlPointAt(1000.0);
                        ControlPointsResult beatmapControlPoints = beatmap.controlPoints();
                        moe.tochi.osbtk.client.runtime.ControlPoint beatmapTimingPoint =
                                beatmap.timingPointAt(1000.0);
                        TimingPointsResult beatmapTimingPoints = beatmap.timingPoints();
                        HitObjectsResult beatmapHitObjects = beatmap.hitObjects();
                        double beatmapHitObjectCount = beatmap.hitObjectCount();
                        TimingTicksResult beatmapTicks =
                                beatmap.timingTicks(
                                        TimingTickOptions.builder()
                                                .startTime(0.0)
                                                .endTime(1000.0)
                                                .snapDivisor(4)
                                                .build());

                        ControlPoint controlPoint =
                                controlPoints.getControlPoints().get(0);
                        try (moe.tochi.osbtk.client.runtime.ControlPoint cp =
                                new moe.tochi.osbtk.client.runtime.ControlPoint(
                                        controlPoint)) {
                            double cpBpm = cp.bpm();
                            boolean cpInherited = cp.isInherited();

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
                                            "controlPoints",
                                                    controlPoints.getControlPoints().size(),
                                            "timingPoints",
                                                    timingPoints.getTimingPoints().size(),
                                            "timingTicks", timingTicks.getTicks().size(),
                                            "timingPointAt", timingPointAt.getTime(),
                                            "controlPointAt", controlPointAt.getTime(),
                                            "difficulty", beatmapDifficulty,
                                            "bpmAt", bpmAt,
                                            "beatDurationAt", beatDurationAt,
                                            "cp",
                                                    beatmapControlPoint.getControlPoint() == null
                                                            ? null
                                                            : beatmapControlPoint
                                                                    .getControlPoint()
                                                                    .getTime(),
                                            "cpCount",
                                                    beatmapControlPoints
                                                            .getControlPoints()
                                                            .size(),
                                            "timingPoint",
                                                    Examples.asModel(
                                                                    beatmapTimingPoint.value(),
                                                                    ControlPoint.class)
                                                            .getTime(),
                                            "timingPointCount",
                                                    beatmapTimingPoints
                                                            .getTimingPoints()
                                                            .size(),
                                            "beatmapHitObjects",
                                                    beatmapHitObjects.getHitObjects().size(),
                                            "hitObjectCount", beatmapHitObjectCount,
                                            "ticks", beatmapTicks.getTicks().size(),
                                            "cpBpm", cpBpm,
                                            "cpInherited", cpInherited));
                        }
                    });
        } finally {
            Examples.removeDir(root);
        }
    }
}
