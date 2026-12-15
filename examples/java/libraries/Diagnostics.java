package libraries;

import java.util.List;

import moe.tochi.osbtk.api.DiagnosticsAPI;
import moe.tochi.osbtk.model.Beatmap;
import moe.tochi.osbtk.model.DiagnosticReport;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.osb;
import shared.Examples;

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
        var diagnostics =
                new moe.tochi.osbtk.client.libraries.Diagnostics(
                        new DiagnosticsAPI(Examples.statelessClient()));
        Beatmap beatmap = osb.Parsing.parseOsu(Examples.OSU);
        Storyboard emptyStoryboard = new Storyboard().layers(List.of());

        System.out.println(
                Examples.map(
                        "osu", summary(diagnostics.diagnoseOsu(Examples.OSU)),
                        "osb", summary(diagnostics.diagnoseOsb(Examples.OSB)),
                        "beatmap", summary(diagnostics.diagnoseBeatmap(beatmap)),
                        "storyboard", summary(diagnostics.diagnoseStoryboard(emptyStoryboard))));
    }
}
