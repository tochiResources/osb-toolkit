package runtime;

import java.nio.file.Files;
import java.nio.file.Path;

import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.osb;
import moe.tochi.osbtk.client.FftFrequencyOptions;
import moe.tochi.osbtk.client.GeneratorContextOptions;
import moe.tochi.osbtk.client.GetFftOptions;
import moe.tochi.osbtk.client.RandomIntOptions;
import moe.tochi.osbtk.client.RandomOptions;
import moe.tochi.osbtk.client.TextOptions;
import moe.tochi.osbtk.model.FftResult;
import moe.tochi.osbtk.model.GeneratorContextInfo;
import moe.tochi.osbtk.model.IntResult;
import moe.tochi.osbtk.model.RandomResult;
import moe.tochi.osbtk.model.SeedResult;
import shared.Examples;

/** Generator context, logging, dependencies, deterministic RNG and audio metadata. */
public final class GeneratorContext {
    private GeneratorContext() {}

    public static void main(String[] args) throws Exception {
        Path root = Examples.createTempRoot("runtime-context");
        Path wavPath = root.resolve("tone.wav");
        try {
            Examples.writeWav(wavPath);
            Path projectFile = root.resolve("project.txt");
            Files.writeString(projectFile, "project metadata");

            osb.Storyboarding.createStoryboard(
                    StoryboardOptions.builder().width(640.0).height(480.0).build(),
                    sb -> {
                        GeneratorContextInfo context =
                                sb.generator()
                                        .configureContext(
                                                GeneratorContextOptions.builder()
                                                        .name("ExampleEffect")
                                                        .baseName("map")
                                                        .storyboardFolder("sb")
                                                        .multithreaded(false)
                                                        .randomSeed(42L)
                                                        .projectPath(root.toString())
                                                        .mapsetPath(root.toString())
                                                        .build());
                        GeneratorContextInfo info = sb.generator().contextInfo();
                        sb.generator().log("runtime example");
                        sb.generator().log(TextOptions.builder().text("second line").build());
                        String logText = sb.generator().logText();
                        sb.generator().setLog("reset");
                        sb.generator().addDependency("dep.txt");
                        boolean watched = sb.generator().isWatched("dep.txt");
                        SeedResult seeded = sb.generator().seed(123L);
                        SeedResult seed = sb.generator().randomSeed();
                        double random =
                                sb.generator()
                                        .random(RandomOptions.builder().max(10.0).min(0.0).build());
                        IntResult randomInt =
                                sb.generator()
                                        .randomInt(RandomIntOptions.builder().max(10L).min(0L).build());
                        Object audioDuration =
                                Examples.attempt(
                                        "Generator.loadAudio",
                                        () -> sb.generator().loadAudio(wavPath.toString()));
                        FftResult fft =
                                sb.generator()
                                        .getFft(GetFftOptions.builder().time(0.0).magnitudes(4).build());
                        Object fftFrequency =
                                Examples.attempt(
                                        "Generator.getFftFrequency",
                                        () ->
                                                sb.generator()
                                                        .getFftFrequency(
                                                                FftFrequencyOptions.builder()
                                                                        .customFrequency(800.0)
                                                                        .build()));
                        Object projectText =
                                Examples.attempt(
                                        "Generator.readProjectFile",
                                        () -> sb.generator().readProjectFile(projectFile.toString()));

                        System.out.println(
                                Examples.map(
                                        "context", context.getName(),
                                        "info", info.getName(),
                                        "logText", logText,
                                        "watched", watched,
                                        "seeded", seeded.getSeed(),
                                        "seed", seed.getSeed(),
                                        "random", random,
                                        "randomInt", randomInt.getValue(),
                                        "audioDuration", audioDuration,
                                        "fftBins", fft.getMagnitudes().size(),
                                        "fftFrequency", fftFrequency,
                                        "projectText", projectText));
            });
        } finally {
            Examples.removeDir(root);
        }
    }
}
