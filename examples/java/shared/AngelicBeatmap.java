package shared;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import moe.tochi.osbtk.model.OsbEasing;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.OsbOrigin;

/** Synthetic beatmap, lyric glyph metrics and particle presets for the pipeline. */
final class AngelicBeatmap {
    private AngelicBeatmap() {}

    static final int[][] FOLLOW_WINDOWS = {
        {75431, 77022},
        {79976, 80772},
        {82704, 84181},
        {86795, 88045},
        {91795, 92590},
        {92704, 93499},
        {93613, 94408},
        {94522, 95317},
        {95431, 96795},
        {106340, 107135},
        {107249, 108044},
        {108158, 108953},
        {109067, 109862},
        {109976, 111340},
        {262704, 284522},
        {284522, 285885},
        {285885, 291795},
    };

    private static final int[] FOLLOW_COUNTS = {8, 4, 8, 6, 6, 5, 6, 4, 8, 10, 5, 6, 5, 4, 138, 3, 18};

    private static final int[][] HIGHLIGHT_WINDOWS = {
        {233613, 236795},
        {237249, 240431},
        {240886, 244067},
        {244522, 247931},
        {248158, 251340},
        {251795, 254976},
        {255431, 258613},
        {259067, 262476},
    };

    private static final int[] HIGHLIGHT_ITERATIONS = {67, 67, 67, 67, 67, 67, 67, 65};

    private record HitLine(double time, String line) {}

    private static void addHit(
            List<HitLine> hits,
            double x,
            double y,
            double time,
            boolean circle,
            double length) {
        long cx = (long) AngelicCore.jsRound(x);
        long cy = (long) AngelicCore.jsRound(y);
        long roundedTime = (long) AngelicCore.jsRound(time);
        if (circle) {
            hits.add(new HitLine(time, cx + "," + cy + "," + roundedTime + ",1,0,0:0:0:0:"));
            return;
        }
        long ex = (long) AngelicCore.jsRound(x + length);
        hits.add(
                new HitLine(
                        time,
                        cx
                                + ","
                                + cy
                                + ","
                                + roundedTime
                                + ",2,0,L|"
                                + ex
                                + ":"
                                + cy
                                + ",1,"
                                + AngelicCore.toFixed6(length)
                                + ",0|0,2:0|0,0:0:0:"));
    }

    /** Builds the synthetic beatmap: one timing point plus the follow/highlight objects. */
    static String syntheticBeatmap() {
        List<String> lines = new ArrayList<>();
        lines.add("osu file format v14");
        lines.add("");
        lines.add("[General]");
        lines.add("AudioFilename: audio.ogg");
        lines.add("Mode: 0");
        lines.add("StackLeniency: 0.1");
        lines.add("");
        lines.add("[Metadata]");
        lines.add("Title:Angelic layer (Kurubukko Remix)");
        lines.add("Artist:SHIKI");
        lines.add("Creator:Lince Cosmico");
        lines.add("Version:Astral Voyager");
        lines.add("BeatmapSetID:2301567");
        lines.add("");
        lines.add("[Difficulty]");
        lines.add("CircleSize:4");
        lines.add("OverallDifficulty:8.4");
        lines.add("ApproachRate:9");
        lines.add("SliderMultiplier:1.6");
        lines.add("SliderTickRate:1");
        lines.add("");
        lines.add("[TimingPoints]");
        lines.add("482,454.545454545455,4,2,1,30,1,0");
        lines.add("");
        lines.add("[HitObjects]");

        List<HitLine> hits = new ArrayList<>();
        boolean first = true;
        for (int windowIndex = 0; windowIndex < FOLLOW_WINDOWS.length; windowIndex++) {
            int start = FOLLOW_WINDOWS[windowIndex][0];
            int end = FOLLOW_WINDOWS[windowIndex][1];
            int count = FOLLOW_COUNTS[windowIndex];
            int span = end - start - 12;
            for (int index = 0; index < count; index++) {
                double time = start + 6 + (span * index) / (double) Math.max(1, count);
                int x = 80 + ((index * 37 + windowIndex * 23) % 440);
                int y = 80 + ((index * 29 + windowIndex * 17) % 300);
                addHit(hits, x, y, time, first, 8.0);
                first = false;
            }
        }
        for (int windowIndex = 0; windowIndex < HIGHLIGHT_WINDOWS.length; windowIndex++) {
            int start = HIGHLIGHT_WINDOWS[windowIndex][0];
            int iterations = HIGHLIGHT_ITERATIONS[windowIndex];
            double timestep = AngelicCore.BEAT / 16.0;
            double duration = 5.0 + (iterations - 1) * timestep + timestep / 2.0;
            double pixelLength = (duration * 1.6 * 100.0) / AngelicCore.BEAT;
            addHit(
                    hits,
                    120 + windowIndex * 20,
                    140 + windowIndex * 24,
                    start + 100,
                    false,
                    pixelLength);
        }
        hits.sort(Comparator.comparingDouble(HitLine::time));
        for (HitLine hit : hits) {
            lines.add(hit.line());
        }
        return String.join("\n", lines) + "\n";
    }

    record GlyphMetric(String path, int advance, int offsetY) {}

    static Map<String, GlyphMetric> glyphMetrics() {
        Object[][] entries = {
            {'b', 45, 16},
            {'e', 42, 33},
            {'a', 39, 33},
            {'t', 31, 20},
            {'m', 55, 33},
            {'p', 45, 33},
            {':', 15, 35},
            {'l', 17, 16},
            {'i', 13, 16},
            {'n', 44, 33},
            {'c', 41, 33},
            {'o', 44, 33},
            {'s', 37, 33},
            {'r', 29, 33},
            {'y', 39, 20},
            {'d', 45, 16},
            {'h', 44, 16},
            {'u', 44, 33},
            {'z', 37, 33},
            {'k', 39, 16},
        };
        Map<String, GlyphMetric> metrics = new LinkedHashMap<>();
        for (Object[] entry : entries) {
            char character = (Character) entry[0];
            String hex = String.format(Locale.ROOT, "%04x", (int) character);
            metrics.put(
                    String.valueOf(character),
                    new GlyphMetric(
                            "sb/lyrics/" + hex + ".png",
                            (Integer) entry[1],
                            (Integer) entry[2]));
        }
        return metrics;
    }

    record ParticleOptions(
            String path,
            OsbOrigin origin,
            AngelicCore.Vec2 scale,
            double rotation,
            AngelicCore.Color color,
            double colorVariance,
            boolean additive,
            int particleCount,
            double lifetime,
            AngelicCore.Vec2 spawnOrigin,
            double spawnSpread,
            double angle,
            double cutoffAtY,
            double angleSpread,
            double speed,
            OsbEasing easing,
            String layerName,
            OsbLayer osbLayer,
            boolean varyingSpeed,
            boolean feather) {}

    static final ParticleOptions FEATHER_A =
            new ParticleOptions(
                    "sb/feather/feather1.png",
                    OsbOrigin.CENTRE,
                    new AngelicCore.Vec2(0.05, 0.05),
                    360.0,
                    AngelicCore.FEATHER_A_COLOR,
                    0.2,
                    true,
                    200,
                    5000.0,
                    new AngelicCore.Vec2(320.0, 200.0),
                    100.0,
                    -20.0,
                    0.0,
                    20.0,
                    50.0,
                    OsbEasing.NONE,
                    "feathers",
                    OsbLayer.FOREGROUND,
                    true,
                    true);

    static final ParticleOptions FEATHER_B =
            new ParticleOptions(
                    "sb/feather/feather1.png",
                    OsbOrigin.CENTRE,
                    new AngelicCore.Vec2(0.05, 0.05),
                    360.0,
                    AngelicCore.FEATHER_B_COLOR,
                    0.6,
                    true,
                    200,
                    5000.0,
                    new AngelicCore.Vec2(320.0, 200.0),
                    100.0,
                    -160.0,
                    0.0,
                    20.0,
                    50.0,
                    OsbEasing.NONE,
                    "feathers",
                    OsbLayer.FOREGROUND,
                    true,
                    true);

    static final ParticleOptions SLOW_OPTIONS =
            new ParticleOptions(
                    "sb/p.png",
                    OsbOrigin.CENTRE,
                    new AngelicCore.Vec2(0.01, 0.01),
                    0.0,
                    AngelicCore.WHITE,
                    0.0,
                    true,
                    150,
                    10000.0,
                    new AngelicCore.Vec2(320.0, 480.0),
                    360.0,
                    -90.0,
                    300.0,
                    60.0,
                    10.0,
                    OsbEasing.NONE,
                    "",
                    OsbLayer.BACKGROUND,
                    false,
                    false);

    static final ParticleOptions PARTICLE_BOTTOM =
            new ParticleOptions(
                    "sb/p.png",
                    OsbOrigin.CENTRE,
                    new AngelicCore.Vec2(0.005, 0.005),
                    0.0,
                    AngelicCore.WHITE,
                    0.0,
                    true,
                    200,
                    10000.0,
                    new AngelicCore.Vec2(320.0, 480.0),
                    360.0,
                    -90.0,
                    300.0,
                    60.0,
                    50.0,
                    OsbEasing.NONE,
                    "particles bottom",
                    OsbLayer.BACKGROUND,
                    false,
                    false);

    static final ParticleOptions PARTICLE_TOP =
            new ParticleOptions(
                    "sb/p.png",
                    OsbOrigin.CENTRE,
                    new AngelicCore.Vec2(0.01, 0.01),
                    0.0,
                    AngelicCore.WHITE,
                    0.0,
                    true,
                    100,
                    10000.0,
                    new AngelicCore.Vec2(320.0, 480.0),
                    360.0,
                    -90.0,
                    300.0,
                    60.0,
                    50.0,
                    OsbEasing.NONE,
                    "particles top",
                    OsbLayer.OVERLAY,
                    false,
                    false);

    static double[] bitmapSize(String path) {
        return switch (path) {
            case "sb/p.png" -> new double[] {530.0, 534.0};
            case "sb/feather/feather1.png" -> new double[] {365.0, 1021.0};
            case "sb/feather/feather2.png" -> new double[] {137.0, 397.0};
            case "sb/feather/feather3.png" -> new double[] {105.0, 329.0};
            default -> throw new IllegalArgumentException("Unknown bitmap: " + path);
        };
    }
}
