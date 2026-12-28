// Optimize library: storyboard/beatmap optimization, export and live-model export.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Libraries;

public static class Optimize
{
    public static void Main()
    {
        OptimizeOptions optimizeOptions = new(
            deduplicate: true,
            removeRedundant: false,
            mergeAdjacent: false,
            splitThreshold: null,
            flattenLoops: false,
            flattenTriggers: false,
            deduplicateSprites: false,
            sortSprites: false
        );

        // Each flag turns on one optimization pass; the rest stay off for this example.
        OptimizeResult optimizedOsb = tochiRes.osbTK.Client.Libraries.Optimize.OptimizeOsb(
            new OptimizeRequestOptions { Text = ExampleHelpers.Osb, Options = optimizeOptions }
        );

        OptimizeOsuResult optimizedOsu = tochiRes.osbTK.Client.Libraries.Optimize.OptimizeOsu(
            new OptimizeOsuOptions { Text = ExampleHelpers.Osu }
        );

        string exportedOsb = tochiRes.osbTK.Client.Libraries.IO.ExportOsb(
            new ExportOsbOptions
            {
                Text = ExampleHelpers.Osb,
                ExportSettings = new ExportSettings(numberPrecision: 3),
            }
        );

        StoryboardModel emptyStoryboard = new(layers: new List<StoryboardLayer>());

        string exportedStoryboard = tochiRes.osbTK.Client.Libraries.IO.ExportStoryboard(
            new ExportStoryboardOptions
            {
                Storyboard = emptyStoryboard,
                ExportSettings = new ExportSettings(useFloatForMove: true),
            }
        );

        // `optimizeStoryboard` optimizes a storyboard object and writes it as `.osb` text.
        OptimizeResult optimizedStoryboard = tochiRes.osbTK.Client.Libraries.Optimize.OptimizeStoryboard(
            new OptimizeStoryboardOptions
            {
                Storyboard = emptyStoryboard,
                Options = optimizeOptions,
                ExportSettings = new ExportSettings(numberPrecision: 3),
            }
        );

        ExampleHelpers.Print(
            new
            {
                osb = optimizedOsb.Osb.Length,
                osu = optimizedOsu.Text.Length,
                exportedOsb = exportedOsb.Length,
                exportedStoryboard = exportedStoryboard.Length,
                optimizedStoryboard = optimizedStoryboard.Osb.Length,
            }
        );
    }
}
