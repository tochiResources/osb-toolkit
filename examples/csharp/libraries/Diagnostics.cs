// Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.

using tochiRes.osbTK;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Libraries;

public static class Diagnostics
{
    public static void Main()
    {
        Beatmap beatmap = osb.Parsing.ParseOsu(ExampleHelpers.Osu);
        var results = new
        {
            osu = osb.Diagnostics.DiagnoseOsu(ExampleHelpers.Osu),
            osb = osb.Diagnostics.DiagnoseOsb(ExampleHelpers.Osb),
            beatmap = osb.Diagnostics.DiagnoseBeatmap(beatmap),
            storyboard = osb.Diagnostics.DiagnoseStoryboard(
                new StoryboardModel(layers: new List<StoryboardLayer>())
            ),
        };

        ExampleHelpers.Print(results);
    }
}
