// Recreates the "Angelic layer (Kurubukko Remix)" storyboard by
// [tochiii](https://osu.ppy.sh/users/3664366) for
// https://osu.ppy.sh/beatmapsets/2301567 using only the C# SDK, then diagnoses
// it, optimizes/exports the `.osb`, parses the result and writes it through
// host IO.
//
// Run from the repository root:
//   dotnet run -c Release --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Storyboard.FullPipeline

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;
using OsbExamples.Storyboard.Angelic;

using Diagnostics = tochiRes.osbTK.Client.Libraries.Diagnostics;
using Optimize = tochiRes.osbTK.Client.Libraries.Optimize;
using Parsing = tochiRes.osbTK.Client.Core.Parsing;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Storyboard;

public static class FullPipeline
{
    public static void Main()
    {
        StoryboardModel storyboard = AngelicLayer.BuildAngelicLayer();
        DiagnosticReport report = Diagnostics.DiagnoseStoryboard(storyboard);

        OptimizeResult exported = Optimize.OptimizeStoryboard(
            new OptimizeStoryboardOptions
            {
                Storyboard = storyboard,
                Options = new OptimizeOptions(),
                ExportSettings = new ExportSettings(useFloatForTime: false, numberPrecision: 4),
            }
        );

        ParseOsbResult parsed = Parsing.ParseOsb(exported.Osb);

        string rootDir = ExampleHelpers.CreateTempRoot("full-pipeline");
        try
        {
            string outputPath = Path.Combine(rootDir, "2301567.osb");
            File.WriteAllText(outputPath, exported.Osb);
            long bytes = new FileInfo(outputPath).Length;

            ExampleHelpers.Print(
                new
                {
                    layers = storyboard.Layers.Count,
                    sprites = storyboard.Layers.Sum(layer => layer.Sprites.Count),
                    parsedSprites = parsed.SpriteCount,
                    diagnostics = new
                    {
                        errors = report.ErrorCount,
                        warnings = report.WarningCount,
                    },

                    commandsBefore = exported.Stats.CommandsBefore,
                    commandsAfter = exported.Stats.CommandsAfter,
                    bytes,
                }
            );
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(rootDir);
        }
    }
}
