package libraries;

import java.util.List;

import moe.tochi.osbtk.api.OptimizeAPI;
import moe.tochi.osbtk.client.ExportOsbOptions;
import moe.tochi.osbtk.client.ExportStoryboardOptions;
import moe.tochi.osbtk.client.OptimizeStoryboardOptions;
import moe.tochi.osbtk.model.ExportSettings;
import moe.tochi.osbtk.model.OptimizeOsuResult;
import moe.tochi.osbtk.model.OptimizeOptions;
import moe.tochi.osbtk.model.OptimizeResult;
import moe.tochi.osbtk.model.Storyboard;
import examples.Examples;

/** Optimize library: storyboard/beatmap optimization, export and live-model export. */
public final class Optimize {
    private Optimize() {}

    public static void main(String[] args) throws Exception {
        OptimizeOptions optimizeOptions =
                new OptimizeOptions()
                        .deduplicate(true)
                        .removeRedundant(false)
                        .mergeAdjacent(false)
                        .flattenLoops(false)
                        .flattenTriggers(false)
                        .deduplicateSprites(false)
                        .sortSprites(false);

        // Each flag turns on one optimization pass; the rest stay off for this example.
        OptimizeResult optimizedOsb = moe.tochi.osbtk.client.libraries.Optimize.optimizeOsb(
                Examples.OSB, optimizeOptions);

        OptimizeOsuResult optimizedOsu = moe.tochi.osbtk.client.libraries.Optimize.optimizeOsu(Examples.OSU);

        String exportedOsb =
                moe.tochi.osbtk.client.libraries.IO.exportOsb(
                        Examples.OSB,
                        ExportOsbOptions.builder().exportSettings(
                                new ExportSettings().numberPrecision(3)));

        Storyboard emptyStoryboard = new Storyboard().layers(List.of());

        String exportedStoryboard =
                moe.tochi.osbtk.client.libraries.IO.exportStoryboard(
                        emptyStoryboard,
                        ExportStoryboardOptions.builder()
                                .exportSettings(new ExportSettings().useFloatForMove(true)));

        // `optimizeStoryboard` optimizes a storyboard object and writes it as `.osb` text.
        OptimizeResult optimizedStoryboard =
                moe.tochi.osbtk.client.libraries.Optimize.optimizeStoryboard(
                        emptyStoryboard,
                        optimizeOptions,
                        OptimizeStoryboardOptions.builder()
                                .exportSettings(new ExportSettings().numberPrecision(3)));

        System.out.println(
                Examples.map(
                        "osb", optimizedOsb.getOsb().length(),
                        "osu", optimizedOsu.getText().length(),
                        "exportedOsb", exportedOsb.length(),
                        "exportedStoryboard", exportedStoryboard.length(),
                        "optimizedStoryboard", optimizedStoryboard.getOsb().length()));
    }
}
