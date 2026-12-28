package benchmark;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

import moe.tochi.osbtk.client.StoryboardVideoOptions;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.OptimizeOptions;
import moe.tochi.osbtk.model.VideoPreset;

/**
 * Benchmark: per-call transport cost and four storyboard-sized native operations.
 *
 * <p>Times {@code Engine.version} (the smallest call: what crossing into the native library and
 * decoding the result costs) and {@code Parsing.parseOsb}, {@code Diagnostics.diagnoseOsb},
 * {@code Optimize.optimizeOsb} and the export (the parsed {@code Storyboard} model back to {@code
 * .osb} text with {@code IO.exportStoryboard}, then written to a file) on one storyboard: the {@code .osb} file at {@code OSBTK_BENCH_OSB},
 * or a generated one of {@code OSBTK_BENCH_SPRITES} sprites (default 4,000) with {@code
 * OSBTK_BENCH_COMMANDS} commands each (default 24). {@code OSBTK_BENCH_RUNS} (default 7), {@code
 * OSBTK_BENCH_WARMUPS} (default 1) and {@code OSBTK_BENCH_VERSION_CALLS} (default 10,000) set the
 * timing. {@code OSBTK_BENCH_PIPELINE=1} builds the export model with the Angelic Layer pipeline
 * instead of parsing the fixture, and {@code OSBTK_BENCH_OPTIMIZE=1} also times the optimization
 * passes. Prints one {@code BENCH {json}} line; {@code yarn bench} runs every SDK's benchmark over
 * several scenarios and tabulates them.
 *
 * <p>Run from the repository root: {@code node examples/java/run.mjs benchmark/Benchmark.java}
 */
public final class Benchmark {
    private static final int RUNS = setting("OSBTK_BENCH_RUNS", 7);
    private static final int WARMUPS = setting("OSBTK_BENCH_WARMUPS", 1);
    private static final int VERSION_CALLS = setting("OSBTK_BENCH_VERSION_CALLS", 10000);

    private static final int VIDEO_WIDTH =
            Math.max(1, (int) Math.round(positiveSetting("OSBTK_BENCH_VIDEO_WIDTH", 320)));

    private static final int VIDEO_HEIGHT =
            Math.max(1, (int) Math.round(positiveSetting("OSBTK_BENCH_VIDEO_HEIGHT", 180)));

    private static final double VIDEO_FPS = positiveSetting("OSBTK_BENCH_VIDEO_FPS", 24);
    private static final double VIDEO_SECONDS = positiveSetting("OSBTK_BENCH_VIDEO_SECONDS", 0);

    private Benchmark() {}

    private static int setting(String name, int fallback) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? fallback : Integer.parseInt(value);
    }

    private static double positiveSetting(String name, double fallback) {
        String value = System.getenv(name);

        if (value == null || value.isEmpty()) {
            return fallback;
        }

        try {
            double parsed = Double.parseDouble(value);
            return parsed > 0 ? parsed : fallback;
        } catch (NumberFormatException error) {
            return fallback;
        }
    }

    /**
     * The benchmark storyboard: the {@code OSBTK_BENCH_OSB} file, or the generated one every SDK's
     * benchmark builds the same way.
     */
    private static String storyboard() throws Exception {
        String path = System.getenv("OSBTK_BENCH_OSB");

        if (path != null && !path.isEmpty()) {
            return Files.readString(Path.of(path), StandardCharsets.UTF_8);
        }

        int sprites = setting("OSBTK_BENCH_SPRITES", 4000);
        int commands = setting("OSBTK_BENCH_COMMANDS", 24);
        StringBuilder osb = new StringBuilder("[Events]\n");

        for (int i = 0; i < sprites; i++) {
            osb.append("Sprite,Foreground,Centre,\"sb/p").append(i % 50).append(".png\",320,240\n");

            for (int k = 0; k < commands; k++) {
                int c = k / 2;
                int s = i * 10 + c * 500;

                if (k % 2 == 0) {
                    osb.append(" F,0,").append(s).append(',').append(s + 500).append(",0,1\n");
                } else {
                    osb.append(" M,1,").append(s).append(',').append(s + 500).append(',').append(c)
                            .append(',').append(c * 2).append(',').append(c + 10).append(',')
                            .append(c * 3).append('\n');
                }
            }
        }

        return osb.toString();
    }

    @FunctionalInterface
    private interface Action {
        void run() throws Exception;
    }

    /** The median of {@code RUNS} timed runs after the warm-ups, in milliseconds. */
    private static double median(Action action) throws Exception {
        for (int i = 0; i < WARMUPS; i++) {
            action.run();
        }

        double[] runs = new double[RUNS];

        for (int i = 0; i < RUNS; i++) {
            long start = System.nanoTime();
            action.run();
            runs[i] = (System.nanoTime() - start) / 1e6;
        }

        Arrays.sort(runs);
        return runs[RUNS / 2];
    }

    /** Exports from the beatmap preview time (full length unless OSBTK_BENCH_VIDEO_SECONDS is set). */
    private static double[] videoExport(String osb, String resourceDir, Beatmap beatmap)
            throws Exception {
        Path output =
                Path.of(
                        System.getProperty("java.io.tmpdir"),
                        "osbtk-bench-video-" + ProcessHandle.current().pid() + ".mp4");

        Double previewMs = beatmap != null ? beatmap.getPreviewTime() : null;
        double previewSeconds = previewMs != null && previewMs >= 0 ? previewMs / 1000.0 : 0.0;

        StoryboardVideoOptions.Builder builder =
                StoryboardVideoOptions.builder()
                        .text(osb)
                        .resourceDir(resourceDir)
                        .output(output.toString())
                        .width(VIDEO_WIDTH)
                        .height(VIDEO_HEIGHT)
                        .fps(VIDEO_FPS)
                        .beatmap(beatmap)
                        .crf(40)
                        .preset(VideoPreset.ULTRAFAST);

        if (VIDEO_SECONDS > 0) {
            builder.end(previewSeconds + VIDEO_SECONDS);
        }

        StoryboardVideoOptions options = builder.build();
        double[] duration = {0.0};

        try {
            double milliseconds =
                    median(
                            () -> {
                                duration[0] =
                                        moe.tochi.osbtk.client.libraries.Media.exportStoryboardVideo(
                                                        options)
                                                .getDuration();
                            });

            return new double[] {milliseconds, duration[0]};
        } finally {
            Files.deleteIfExists(output);
        }
    }

    private static String ioBenchmarks(String osb) throws Exception {
        Path nativePath =
                Path.of(
                        System.getProperty("java.io.tmpdir"),
                        "osbtk-bench-io-" + ProcessHandle.current().pid() + ".osb");

        double nativeWrite =
                median(
                        () ->
                                moe.tochi.osbtk.client.libraries.IO.writeString(
                                        nativePath.toString(), osb));

        double nativeRead =
                median(
                        () -> {
                            if (moe.tochi.osbtk.client.libraries.IO.readString(nativePath.toString())
                                            .length()
                                    != osb.length()) {
                                throw new IllegalStateException("IO read length mismatch");
                            }
                        });

        Files.deleteIfExists(nativePath);
        String memoryPath = "/osbtk-bench-io.osb";
        moe.tochi.osbtk.bridge.BridgeInterceptor.setFilesystemContext("memory");
        double memoryWrite;
        double memoryRead;

        try {
            memoryWrite =
                    median(
                            () ->
                                    moe.tochi.osbtk.client.libraries.IO.writeString(
                                            memoryPath, osb));

            memoryRead =
                    median(
                            () -> {
                                if (moe.tochi.osbtk.client.libraries.IO.readString(memoryPath).length()
                                        != osb.length()) {
                                    throw new IllegalStateException("IO read length mismatch");
                                }
                            });

            try {
                moe.tochi.osbtk.client.libraries.IO.removeFile(memoryPath);
            } catch (Exception ignored) {
                // The in-memory filesystem disappears with the process.
            }
        } finally {
            moe.tochi.osbtk.bridge.BridgeInterceptor.setFilesystemContext("native");
        }

        return String.format(
                java.util.Locale.ROOT,
                ",\"io\":{\"native\":{\"writeMs\":%.1f,\"readMs\":%.1f},\"memory\":{\"writeMs\":%.1f,\"readMs\":%.1f}}",
                nativeWrite,
                nativeRead,
                memoryWrite,
                memoryRead);
    }

    public static void main(String[] args) throws Exception {
        String osb = storyboard();

        OptimizeOptions optimizeOptions =
                new OptimizeOptions()
                        .deduplicate(true)
                        .removeRedundant(false)
                        .mergeAdjacent(false)
                        .flattenLoops(false)
                        .flattenTriggers(false)
                        .deduplicateSprites(false)
                        .sortSprites(false);

        double versionMs =
                median(
                        () -> {
                            for (int i = 0; i < VERSION_CALLS; i++) {
                                moe.tochi.osbtk.client.core.Engine.version();
                            }
                        });

        double parseMs = median(() -> moe.tochi.osbtk.client.core.Parsing.parseOsb(osb));

        double diagnoseMs =
                median(() -> moe.tochi.osbtk.client.libraries.Diagnostics.diagnoseOsb(osb));

        double optimizeMs =
                median(
                        () ->
                                moe.tochi.osbtk.client.libraries.Optimize.optimizeOsb(
                                        osb, optimizeOptions));

        // The export starts from the storyboard model, the way a script that builds
        // or edits a storyboard ends: model -> .osb text -> file. The Angelic Layer
        // scenario can build that model through the pipeline instead of parsing the
        // fixture text.
        moe.tochi.osbtk.model.Storyboard model =
                "1".equals(System.getenv("OSBTK_BENCH_PIPELINE"))
                        ? storyboard.angelic.AngelicPipeline.buildAngelicLayer()
                        : moe.tochi.osbtk.client.core.Parsing.parseStoryboard(osb);

        Path exportPath =
                Path.of(
                        System.getProperty("java.io.tmpdir"),
                        "osbtk-bench-" + ProcessHandle.current().pid() + ".osb");

        double exportMs =
                median(
                        () ->
                                moe.tochi.osbtk.client.libraries.IO.writeString(
                                        exportPath.toString(),
                                        moe.tochi.osbtk.client.libraries.IO.exportStoryboard(model)));

        Files.deleteIfExists(exportPath);
        String source = System.getenv("OSBTK_BENCH_OSB");

        String resourceDir =
                source != null && !source.isEmpty()
                        ? Path.of(source).toAbsolutePath().getParent().toString()
                        : Path.of("").toAbsolutePath().toString();

        String beatmapPath = System.getenv("OSBTK_BENCH_BEATMAP");

        Beatmap beatmap =
                beatmapPath != null
                                && !beatmapPath.isEmpty()
                                && Files.exists(Path.of(beatmapPath))
                        ? moe.tochi.osbtk.client.core.Parsing.parseOsu(
                                Files.readString(Path.of(beatmapPath), StandardCharsets.UTF_8))
                        : null;

        double[] video = videoExport(osb, resourceDir, beatmap);
        int videoFrames = Math.max(1, (int) Math.round(video[1] * VIDEO_FPS));

        String videoJson =
                String.format(
                        java.util.Locale.ROOT,
                        ",\"videoExportMs\":%.1f,\"videoFrames\":%d,\"videoSeconds\":%.3f",
                        video[0],
                        videoFrames,
                        video[1]);

        String optimizationJson =
                "1".equals(System.getenv("OSBTK_BENCH_OPTIMIZE"))
                        ? ",\"optimization\":" + optimizationProfiles(osb)
                        : "";

        String ioJson = ioBenchmarks(osb);

        System.out.println(
                String.format(
                        java.util.Locale.ROOT,
                        "BENCH {\"sdk\":\"java\",\"versionUs\":%.2f,\"parseOsbMs\":%.1f,\"diagnoseOsbMs\":%.1f,\"optimizeOsbMs\":%.1f,\"exportOsbMs\":%.1f%s%s%s}",
                        versionMs * 1000 / VERSION_CALLS,
                        parseMs,
                        diagnoseMs,
                        optimizeMs,
                        exportMs,
                        videoJson,
                        optimizationJson,
                        ioJson));
    }

    private record OptimizeProfile(String id, OptimizeOptions options) {}

    private static java.util.List<OptimizeProfile> optimizeProfiles() {
        return java.util.List.of(
                new OptimizeProfile(
                        "removeRedundant", new OptimizeOptions().removeRedundant(true)),

                new OptimizeProfile(
                        "deduplicate", new OptimizeOptions().deduplicate(true)),

                new OptimizeProfile(
                        "mergeAdjacent", new OptimizeOptions().mergeAdjacent(true)),

                new OptimizeProfile(
                        "deduplicateSprites",
                        new OptimizeOptions().deduplicateSprites(true)),

                new OptimizeProfile(
                        "removeInvisibleSprites",
                        new OptimizeOptions().removeInvisibleSprites(true)),

                new OptimizeProfile(
                        "flattenLoops", new OptimizeOptions().flattenLoops(true)),

                new OptimizeProfile(
                        "flattenTriggers", new OptimizeOptions().flattenTriggers(true)),

                new OptimizeProfile(
                        "splitThreshold", new OptimizeOptions().splitThreshold(1000.0)),

                new OptimizeProfile(
                        "sortSprites", new OptimizeOptions().sortSprites(true)),

                new OptimizeProfile(
                        "all",
                        new OptimizeOptions()
                                .removeRedundant(true)
                                .deduplicate(true)
                                .mergeAdjacent(true)
                                .deduplicateSprites(true)
                                .removeInvisibleSprites(true)
                                .sortSprites(true)));
    }

    private static int utf8Bytes(String text) {
        return text.getBytes(StandardCharsets.UTF_8).length;
    }

    private static String optimizationProfiles(String osb) throws Exception {
        int bytesBefore = utf8Bytes(osb);
        StringBuilder json = new StringBuilder("[");
        boolean first = true;

        for (OptimizeProfile profile : optimizeProfiles()) {
            moe.tochi.osbtk.model.OptimizeResult[] result =
                    new moe.tochi.osbtk.model.OptimizeResult[1];

            double ms =
                    median(
                            () ->
                                    result[0] =
                                            moe.tochi.osbtk.client.libraries.Optimize
                                                    .optimizeOsb(osb, profile.options()));

            moe.tochi.osbtk.model.OptimizeStats stats = result[0].getStats();

            if (!first) {
                json.append(',');
            }

            first = false;

            json.append(
                    String.format(
                            java.util.Locale.ROOT,
                            "{\"id\":\"%s\",\"ms\":%.1f,\"commandsBefore\":%d,\"commandsAfter\":%d,\"bytesBefore\":%d,\"bytesAfter\":%d}",
                            profile.id(),
                            ms,
                            stats.getCommandsBefore(),
                            stats.getCommandsAfter(),
                            bytesBefore,
                            utf8Bytes(result[0].getOsb())));
        }

        return json.append(']').toString();
    }
}
