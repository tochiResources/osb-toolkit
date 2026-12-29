package libraries;

import java.util.List;

import moe.tochi.osbtk.api.DiagnosticsAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.osb;
import examples.Examples;

/** Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports. */
public final class Diagnostics {
    private Diagnostics() {}

    private static Object summary(DiagnosticReport report) {
        return Examples.map(
                "errors", report.getErrorCount(),
                "warnings", report.getWarningCount(),
                "info", report.getInfoCount(),
                "diagnostics", report.getDiagnostics() == null ? 0 : report.getDiagnostics().size());
    }

    public static void main(String[] args) throws Exception {
        Beatmap beatmap = moe.tochi.osbtk.client.core.Parsing.parseOsu(Examples.OSU);
        Storyboard emptyStoryboard = new Storyboard().layers(List.of());

        System.out.println(
                Examples.map(
                        // Diagnostics check text or parsed objects and return warnings and errors,
                        // such as missing files or commands that never show.
                        "osu",
                        summary(
                                moe.tochi.osbtk.client.libraries.Diagnostics.diagnoseOsu(Examples.OSU)),

                        "osb",
                        summary(
                                moe.tochi.osbtk.client.libraries.Diagnostics.diagnoseOsb(Examples.OSB)),

                        "beatmap",
                        summary(
                                moe.tochi.osbtk.client.libraries.Diagnostics.diagnoseBeatmap(beatmap)),

                        "storyboard", summary(
                                moe.tochi.osbtk.client.libraries.Diagnostics.diagnoseStoryboard(emptyStoryboard))));
    }
}
