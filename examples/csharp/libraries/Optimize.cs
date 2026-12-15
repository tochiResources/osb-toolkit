// Optimize library: storyboard/beatmap optimization, export and live-model export.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Libraries;

public static class Optimize
{
    public static void Main()
    {
        OptimizeOptionsInput optimizeOptions = new(
            deduplicate: true,
            removeRedundant: false,
            mergeAdjacent: false,
            splitThreshold: null,
            flattenLoops: false,
            flattenTriggers: false,
            deduplicateSprites: false,
            sortSprites: false
        );
        OptimizeResult optimizedOsb = tochiRes.osbTK.Client.Libraries.Optimize.OptimizeOsb(
            new OptimizeOptions { Text = ExampleHelpers.Osb, Options = optimizeOptions }
        );
        OptimizeOsuResult optimizedOsu = tochiRes.osbTK.Client.Libraries.Optimize.OptimizeOsu(
            new OptimizeOsuOptions { Text = ExampleHelpers.Osu }
        );
        string exportedOsb = tochiRes.osbTK.Client.Libraries.Optimize.ExportOsb(
            new ExportOsbOptions
            {
                Text = ExampleHelpers.Osb,
                ExportSettings = new ExportSettingsInput(numberPrecision: 3),
            }
        );
        StoryboardModel emptyStoryboard = new(layers: new List<StoryboardLayer>());
        string exportedStoryboard = tochiRes.osbTK.Client.Libraries.Optimize.ExportStoryboard(
            new ExportStoryboardOptions
            {
                Storyboard = emptyStoryboard,
                ExportSettings = new ExportSettingsInput(useFloatForMove: true),
            }
        );
        OptimizeResult optimizedStoryboard = tochiRes.osbTK.Client.Libraries.Optimize.OptimizeStoryboard(
            new OptimizeStoryboardOptions
            {
                Storyboard = emptyStoryboard,
                Options = optimizeOptions,
                ExportSettings = new ExportSettingsInput(numberPrecision: 3),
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
