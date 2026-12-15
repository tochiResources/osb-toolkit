package libraries;

import java.util.List;

import moe.tochi.osbtk.api.OptimizeAPI;
import moe.tochi.osbtk.model.ExportSettingsInput;
import moe.tochi.osbtk.model.OptimizeOsuResult;
import moe.tochi.osbtk.model.OptimizeOptionsInput;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.Storyboard;
import shared.Examples;

/** Optimize library: storyboard/beatmap optimization, export and live-model export. */
public final class Optimize {
    private Optimize() {}

    public static void main(String[] args) throws Exception {

        OptimizeOptionsInput optimizeOptions =
                new OptimizeOptionsInput()
                        .deduplicate(true)
                        .removeRedundant(false)
                        .mergeAdjacent(false)
                        .flattenLoops(false)
                        .flattenTriggers(false)
                        .deduplicateSprites(false)
                        .sortSprites(false);
        OptimizeResult optimizedOsb = moe.tochi.osbtk.client.libraries.Optimize.optimizeOsb(optimizeOptions, Examples.OSB);
        OptimizeOsuResult optimizedOsu = moe.tochi.osbtk.client.libraries.Optimize.optimizeOsu(Examples.OSU);
        String exportedOsb =
                moe.tochi.osbtk.client.libraries.Optimize.exportOsb(
                        Examples.OSB,
                        new ExportSettingsInput().numberPrecision(3));
        Storyboard emptyStoryboard = new Storyboard().layers(List.of());
        String exportedStoryboard =
                moe.tochi.osbtk.client.libraries.Optimize.exportStoryboard(
                        emptyStoryboard,
                        new ExportSettingsInput().useFloatForMove(true));
        OptimizeResult optimizedStoryboard =
                moe.tochi.osbtk.client.libraries.Optimize.optimizeStoryboard(
                        optimizeOptions,
                        emptyStoryboard,
                        new ExportSettingsInput().numberPrecision(3));

        System.out.println(
                Examples.map(
                        "osb", optimizedOsb.getOsb().length(),
                        "osu", optimizedOsu.getText().length(),
                        "exportedOsb", exportedOsb.length(),
                        "exportedStoryboard", exportedStoryboard.length(),
                        "optimizedStoryboard", optimizedStoryboard.getOsb().length()));
    }
}
