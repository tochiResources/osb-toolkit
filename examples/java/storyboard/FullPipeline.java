package storyboard;

import java.nio.file.Files;
import java.nio.file.Path;

import moe.tochi.osbtk.client.OptimizeStoryboardOptions;
import moe.tochi.osbtk.client.core.Parsing;
import moe.tochi.osbtk.client.libraries.Diagnostics;
import moe.tochi.osbtk.client.libraries.Optimize;
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.OptimizeOptions;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.ParseOsbResult;
import moe.tochi.osbtk.model.Storyboard;
import storyboard.angelic.AngelicPipeline;
import examples.Examples;

/**
 * Full storyboard pipeline: recreates the "Angelic Layer (Kurubukko Remix)"
 * storyboard by [tochiii](https://osu.ppy.sh/users/3664366) for
 * https://osu.ppy.sh/beatmapsets/2301567 using only the Java SDK, then
 * diagnoses it, optimizes/exports the `.osb`, parses the result and writes it
 * through the filesystem.
 */
public final class FullPipeline {
    private FullPipeline() {}

    public static void main(String[] args) throws Exception {
        Storyboard storyboard = AngelicPipeline.buildAngelicLayer();
        DiagnosticReport report = Diagnostics.diagnoseStoryboard(storyboard);

        OptimizeResult exported =
                Optimize.optimizeStoryboard(
                        OptimizeStoryboardOptions.builder()
                                .storyboard(storyboard)
                                .options(new OptimizeOptions())
                                .exportSettings(
                                        new ExportSettings()
                                                .useFloatForTime(false)
                                                .numberPrecision(4))
                                .build());

        ParseOsbResult parsed = Parsing.parseOsb(exported.getOsb());

        Path rootDir = Examples.createTempRoot("full-pipeline");

        try {
            Path outputPath = rootDir.resolve("2301567.osb");
            Files.writeString(outputPath, exported.getOsb());
            long bytes = Files.size(outputPath);

            int sprites =
                    storyboard.getLayers().stream()
                            .mapToInt(layer -> layer.getSprites().size())
                            .sum();

            System.out.println(
                    Examples.map(
                            "layers", storyboard.getLayers().size(),
                            "sprites", sprites,
                            "parsedSprites", parsed.getSpriteCount(),
                            "diagnostics", Examples.map(
                                    "errors", report.getErrorCount(),
                                    "warnings", report.getWarningCount()),

                            "commandsBefore", exported.getStats().getCommandsBefore(),
                            "commandsAfter", exported.getStats().getCommandsAfter(),
                            "bytes", bytes));
        } finally {
            Examples.removeDir(rootDir);
        }
    }
}
