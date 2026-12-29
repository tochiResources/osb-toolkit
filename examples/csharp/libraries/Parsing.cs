// Parsing library: `.osu` and `.osb` parsing.
// `.osu` export and `.osz` archives live on IO; curve simplification on Curve.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples;

namespace OsbExamples.Libraries;

public static class Parsing
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("libraries-parsing");
        string osuPath = Path.Combine(root, "map.osu");
        File.WriteAllText(osuPath, ExampleHelpers.Osu);
        string oszPath = Path.Combine(root, "map.osz");
        string oszDir = Path.Combine(root, "osz");
        Directory.CreateDirectory(oszDir);

        try
        {
            // Parse `.osu` and `.osb` text into objects.
            Beatmap beatmap = tochiRes.osbTK.Client.Core.Parsing.ParseOsu(ExampleHelpers.Osu);

            ParseOsbResult parsedOsb = tochiRes.osbTK.Client.Core.Parsing.ParseOsb(
                ExampleHelpers.Osb
            );

            PointListResult simplified = tochiRes.osbTK.Client.Core.Curve.Simplify(
                [
                    new Vector2(0, 0),
                    new Vector2(1, 0.05),
                    new Vector2(2, 0),
                ],

                0.1
            );

            // Write the beatmap back as `.osu` text.
            ExportOsuResult exportedOsu = tochiRes.osbTK.Client.Libraries.IO.ExportOsu(beatmap);

            object exportArchive = ExampleHelpers.Attempt(
                "IO.exportOsz",
                () => tochiRes.osbTK.Client.Libraries.IO.ExportOsz(oszPath, [osuPath])
            );

            object importArchive = ExampleHelpers.Attempt(
                "IO.importOsz",
                () => tochiRes.osbTK.Client.Libraries.IO.ImportOsz(oszPath, oszDir)
            );

            ExampleHelpers.Print(
                new
                {
                    audio = beatmap.AudioFilename,
                    parsedOsb = parsedOsb.SpriteCount,
                    simplified = simplified.Points.Count,
                    exportedOsu = exportedOsu.Text.Length,
                    importArchive,
                    exportArchive,
                }
            );
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(root);
        }
    }
}
