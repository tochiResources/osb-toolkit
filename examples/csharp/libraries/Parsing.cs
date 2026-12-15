// Parsing library: inline/file parsing, simplification, `.osu` export and `.osz` archives.

using tochiRes.osbTK;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using OsbExamples.Shared;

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
            Beatmap beatmap = osb.Parsing.ParseOsu(ExampleHelpers.Osu);
            object parsedFile = ExampleHelpers.Attempt(
                "Parsing.parseOsuFile",
                () => osb.Parsing.ParseOsuFile(osuPath)
            );
            ParseOsbResult parsedOsb = osb.Parsing.ParseOsb(ExampleHelpers.Osb);
            PointListResult simplified = osb.Parsing.Simplify(
                [
                    new Vector2(0, 0),
                    new Vector2(1, 0.05),
                    new Vector2(2, 0),
                ],
                0.1
            );
            ExportOsuResult exportedOsu = osb.Parsing.ExportOsu(beatmap);
            object exportArchive = ExampleHelpers.Attempt(
                "Parsing.exportOsz",
                () => osb.Parsing.ExportOsz(new OszExportOptions { Files = [osuPath], Output = oszPath })
            );
            object importArchive = ExampleHelpers.Attempt(
                "Parsing.importOsz",
                () => osb.Parsing.ImportOsz(new OszImportOptions { Path = oszPath, OutputDir = oszDir })
            );

            ExampleHelpers.Print(
                new
                {
                    audio = beatmap.AudioFilename,
                    parsedFile,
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
