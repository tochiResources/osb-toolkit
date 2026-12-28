// Diagnostics library: `.osu`, `.osb`, beatmap and storyboard-model reports.

using tochiRes.osbTK;
using tochiRes.osbTK.Model;

using OsbExamples;

using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Libraries;

public static class Diagnostics
{
    public static void Main()
    {
        Beatmap beatmap = tochiRes.osbTK.Client.Core.Parsing.ParseOsu(ExampleHelpers.Osu);
        var results = new
        {
            // Diagnostics check text or parsed objects and return warnings and errors, such as
            // missing files or commands that never show.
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
