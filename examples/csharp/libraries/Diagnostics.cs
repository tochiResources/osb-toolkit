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
        Beatmap beatmap = tochiRes.osbTK.Client.Core.Parsing.ParseOsu(ExampleHelpers.Osu);
        var results = new
        {
            osu = tochiRes.osbTK.Client.Libraries.Diagnostics.DiagnoseOsu(ExampleHelpers.Osu),
            osb = tochiRes.osbTK.Client.Libraries.Diagnostics.DiagnoseOsb(ExampleHelpers.Osb),
            beatmap = tochiRes.osbTK.Client.Libraries.Diagnostics.DiagnoseBeatmap(beatmap),
            storyboard = tochiRes.osbTK.Client.Libraries.Diagnostics.DiagnoseStoryboard(
                new StoryboardModel(layers: new List<StoryboardLayer>())
            ),
        };

        ExampleHelpers.Print(results);
    }
}
