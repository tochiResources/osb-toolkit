// Benchmark: per-call transport cost and four storyboard-sized native operations.
//
// Times `Engine.Version` (the smallest call: what crossing into the native
// library and decoding the result costs) and `Parsing.ParseOsb`,
// `Diagnostics.DiagnoseOsb`, `Optimize.OptimizeOsb` and the export (the parsed
// `Storyboard` model back to `.osb` text with `IO.ExportStoryboard`, then
// written to a file) on one storyboard: the
// `.osb` file at OSBTK_BENCH_OSB, or a generated one of OSBTK_BENCH_SPRITES
// sprites (default 4,000) with OSBTK_BENCH_COMMANDS commands each (default 24).
// OSBTK_BENCH_RUNS (default 7), OSBTK_BENCH_WARMUPS (default 1) and
// OSBTK_BENCH_VERSION_CALLS (default 10,000) set the timing.
// OSBTK_BENCH_PIPELINE=1 builds the export model with the Angelic Layer pipeline
// instead of parsing the fixture, and OSBTK_BENCH_OPTIMIZE=1 also times the
// optimization passes. Prints one `BENCH {json}` line; `yarn bench` runs every
// SDK's benchmark over several scenarios and tabulates them.
//
// Run from the repository root (Release, so the SDK is optimized too):
//   dotnet run -c Release --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Benchmark.Benchmark

using System;
using System.Diagnostics;
using System.Globalization;
using System.IO;
using System.Linq;
using System.Text;

using OsbExamples.Storyboard.Angelic;
using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using Optimize = tochiRes.osbTK.Client.Libraries.Optimize;

namespace OsbExamples.Benchmark;

public static class Benchmark
{
    private static readonly int Runs = Setting("OSBTK_BENCH_RUNS", 7);
    private static readonly int Warmups = Setting("OSBTK_BENCH_WARMUPS", 1);
    private static readonly int VersionCalls = Setting("OSBTK_BENCH_VERSION_CALLS", 10000);

    private static readonly int VideoWidth =
        Math.Max(1, (int)Math.Round(PositiveSetting("OSBTK_BENCH_VIDEO_WIDTH", 320)));

    private static readonly int VideoHeight =
        Math.Max(1, (int)Math.Round(PositiveSetting("OSBTK_BENCH_VIDEO_HEIGHT", 180)));

    private static readonly double VideoFps = PositiveSetting("OSBTK_BENCH_VIDEO_FPS", 24);
    private static readonly double VideoSeconds = PositiveSetting("OSBTK_BENCH_VIDEO_SECONDS", 0);

    private static int Setting(string name, int fallback) =>
        int.TryParse(
            Environment.GetEnvironmentVariable(name),
            NumberStyles.Integer,
            CultureInfo.InvariantCulture,
            out int value
        )
            ? value
            : fallback;

    private static bool Flag(string name) => Environment.GetEnvironmentVariable(name) == "1";

    private static double PositiveSetting(string name, double fallback) =>
        double.TryParse(
            Environment.GetEnvironmentVariable(name),
            NumberStyles.Float,
            CultureInfo.InvariantCulture,
            out double value
        ) && value > 0
            ? value
            : fallback;

    /// <summary>
    /// The benchmark storyboard: the OSBTK_BENCH_OSB file, or the generated one
    /// every SDK's benchmark builds the same way.
    /// </summary>
    private static string Storyboard()
    {
        string? path = Environment.GetEnvironmentVariable("OSBTK_BENCH_OSB");
        if (!string.IsNullOrEmpty(path))
        {
            return File.ReadAllText(path);
        }

        int sprites = Setting("OSBTK_BENCH_SPRITES", 4000);
        int commands = Setting("OSBTK_BENCH_COMMANDS", 24);
        StringBuilder osb = new("[Events]\n");
        for (int i = 0; i < sprites; i++)
        {
            osb.Append(
                CultureInfo.InvariantCulture,
                $"Sprite,Foreground,Centre,\"sb/p{i % 50}.png\",320,240\n"
            );

            for (int k = 0; k < commands; k++)
            {
                int c = k / 2;
                int s = i * 10 + c * 500;
                if (k % 2 == 0)
                {
                    osb.Append(CultureInfo.InvariantCulture, $" F,0,{s},{s + 500},0,1\n");
                }
                else
                {
                    osb.Append(
                        CultureInfo.InvariantCulture,
                        $" M,1,{s},{s + 500},{c},{c * 2},{c + 10},{c * 3}\n"
                    );
                }
            }
        }

        return osb.ToString();
    }

    /// <summary>Exports from the beatmap preview time (full length unless OSBTK_BENCH_VIDEO_SECONDS
    /// is set).</summary>
    private static (double Milliseconds, double Duration) VideoExport(
        string osb,
        string resourceDir,
        tochiRes.osbTK.Model.Beatmap? beatmap
    )

    {
        string output = Path.Combine(
            Path.GetTempPath(),
            $"osbtk-bench-video-{Environment.ProcessId}.mp4"
        );

        double previewSeconds =
            beatmap != null && beatmap.PreviewTime >= 0 ? beatmap.PreviewTime / 1000.0 : 0;

        var options = new StoryboardVideoOptions
        {
            Text = osb,
            ResourceDir = resourceDir,
            Output = output,
            Width = VideoWidth,
            Height = VideoHeight,
            Fps = VideoFps,
            Beatmap = beatmap,
            End = VideoSeconds > 0 ? previewSeconds + VideoSeconds : null,
            Crf = 40,
            Preset = VideoPreset.Ultrafast,
        };

        double duration = 0;
        try
        {
            double milliseconds = Median(() =>
            {
                duration = tochiRes.osbTK.Client.Libraries.Media.ExportStoryboardVideo(
                    options
                ).Duration;
            });

            return (milliseconds, duration);
        }
        finally
        {
            File.Delete(output);
        }
    }

    private static double Median(Action action)
    {
        for (int i = 0; i < Warmups; i++)
        {
            action();
        }

        double[] runs = new double[Runs];
        for (int i = 0; i < Runs; i++)
        {
            Stopwatch watch = Stopwatch.StartNew();
            action();
            runs[i] = watch.Elapsed.TotalMilliseconds;
        }

        return runs.OrderBy(run => run).ElementAt(Runs / 2);
    }

    private sealed record OptimizeProfile(string Id, OptimizeOptions Options);

    private static OptimizeProfile[] OptimizeProfiles() =>
    [
        new("removeRedundant", new OptimizeOptions(removeRedundant: true)),
        new("deduplicate", new OptimizeOptions(deduplicate: true)),
        new("mergeAdjacent", new OptimizeOptions(mergeAdjacent: true)),
        new("deduplicateSprites", new OptimizeOptions(deduplicateSprites: true)),
        new("removeInvisibleSprites", new OptimizeOptions(removeInvisibleSprites: true)),
        new("flattenLoops", new OptimizeOptions(flattenLoops: true)),
        new("flattenTriggers", new OptimizeOptions(flattenTriggers: true)),
        new("splitThreshold", new OptimizeOptions(splitThreshold: 1000)),
        new("sortSprites", new OptimizeOptions(sortSprites: true)),
        new(
            "all",
            new OptimizeOptions(
                deduplicate: true,
                deduplicateSprites: true,
                mergeAdjacent: true,
                removeInvisibleSprites: true,
                removeRedundant: true,
                sortSprites: true
            )
        ),
    ];

    private static string OptimizationProfiles(string osb)
    {
        int bytesBefore = Encoding.UTF8.GetByteCount(osb);
        StringBuilder json = new("[");
        bool first = true;
        foreach (OptimizeProfile profile in OptimizeProfiles())
        {
            OptimizeResult result = null!;
            double ms = Median(() =>
            {
                result = Optimize.OptimizeOsb(
                    new OptimizeRequestOptions { Text = osb, Options = profile.Options }
                );
            });

            if (!first)
            {
                json.Append(',');
            }

            first = false;

            json.Append(
                FormattableString.Invariant(
                    $"{{\"id\":\"{profile.Id}\",\"ms\":{ms:F1},\"commandsBefore\":{result.Stats.CommandsBefore},\"commandsAfter\":{result.Stats.CommandsAfter},\"bytesBefore\":{bytesBefore},\"bytesAfter\":{Encoding.UTF8.GetByteCount(result.Osb)}}}"
                )
            );
        }

        return json.Append(']').ToString();
    }

    private static string IoBenchmarks(string osb)
    {
        string nativePath = Path.Combine(
            Path.GetTempPath(),
            $"osbtk-bench-io-{Environment.ProcessId}.osb"
        );

        double nativeWrite = Median(
            () => tochiRes.osbTK.Client.Libraries.IO.WriteString(nativePath, osb)
        );

        double nativeRead = Median(() =>
        {
            if (tochiRes.osbTK.Client.Libraries.IO.ReadString(nativePath).Length != osb.Length)
            {
                throw new InvalidOperationException("IO read length mismatch");
            }
        });

        File.Delete(nativePath);

        string memoryPath = "/osbtk-bench-io.osb";
        double memoryWrite;
        double memoryRead;

        using (var memoryGenerator = new tochiRes.osbTK.Client.Runtime.Generator(
            new tochiRes.osbTK.Client.GeneratorOptions { Filesystem = FilesystemContext.Memory }))

        {
            memoryWrite = Median(
                () => tochiRes.osbTK.Client.Libraries.IO.WriteString(memoryPath, osb)
            );

            memoryRead = Median(() =>
            {
                if (tochiRes.osbTK.Client.Libraries.IO.ReadString(memoryPath).Length != osb.Length)
                {
                    throw new InvalidOperationException("IO read length mismatch");
                }
            });

            try
            {
                tochiRes.osbTK.Client.Libraries.IO.RemoveFile(memoryPath);
            }
            catch
            {
                // The in-memory filesystem disappears with the process.
            }
        }

        using var restoreGenerator = new tochiRes.osbTK.Client.Runtime.Generator(
            new tochiRes.osbTK.Client.GeneratorOptions { Filesystem = FilesystemContext.Native });

        return FormattableString.Invariant(
            $",\"io\":{{\"native\":{{\"writeMs\":{nativeWrite:F1},\"readMs\":{nativeRead:F1}}},\"memory\":{{\"writeMs\":{memoryWrite:F1},\"readMs\":{memoryRead:F1}}}}}"
        );
    }

    public static void Main()
    {
        string osb = Storyboard();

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

        double versionMs = Median(() =>
        {
            for (int i = 0; i < VersionCalls; i++) tochiRes.osbTK.Client.Core.Engine.Version();
        });

        double parseMs = Median(() => tochiRes.osbTK.Client.Core.Parsing.ParseOsb(osb));

        double diagnoseMs = Median(
            () => tochiRes.osbTK.Client.Libraries.Diagnostics.DiagnoseOsb(osb)
        );

        double optimizeMs = Median(() =>
            tochiRes.osbTK.Client.Libraries.Optimize.OptimizeOsb(
                new OptimizeRequestOptions { Text = osb, Options = optimizeOptions }
            )
        );

        // The export starts from the storyboard model, the way a script that
        // builds or edits a storyboard ends: model -> .osb text -> file. The
        // Angelic Layer scenario can build that model through the pipeline instead
        // of parsing the fixture text.
        var model = Flag("OSBTK_BENCH_PIPELINE")
            ? AngelicLayer.BuildAngelicLayer()
            : tochiRes.osbTK.Client.Core.Parsing.ParseStoryboard(osb);

        string exportPath = Path.Combine(
            Path.GetTempPath(),
            $"osbtk-bench-{Environment.ProcessId}.osb"
        );

        double exportMs = Median(() =>
        {
            string text = tochiRes.osbTK.Client.Libraries.IO.ExportStoryboard(model);
            tochiRes.osbTK.Client.Libraries.IO.WriteString(exportPath, text);
        });

        File.Delete(exportPath);
        string? source = Environment.GetEnvironmentVariable("OSBTK_BENCH_OSB");

        string resourceDir =
            !string.IsNullOrEmpty(source)
                ? Path.GetDirectoryName(Path.GetFullPath(source))!
                : Directory.GetCurrentDirectory();

        string? beatmapPath = Environment.GetEnvironmentVariable("OSBTK_BENCH_BEATMAP");

        tochiRes.osbTK.Model.Beatmap? beatmap =
            !string.IsNullOrEmpty(beatmapPath) && File.Exists(beatmapPath)
                ? tochiRes.osbTK.Client.Core.Parsing.ParseOsu(File.ReadAllText(beatmapPath))
                : null;

        var video = VideoExport(osb, resourceDir, beatmap);
        int videoFrames = Math.Max(1, (int)Math.Round(video.Duration * VideoFps));

        string videoJson = FormattableString.Invariant(
            $",\"videoExportMs\":{video.Milliseconds:F1},\"videoFrames\":{videoFrames},\"videoSeconds\":{video.Duration:F3}"
        );

        string optimizationJson = Flag("OSBTK_BENCH_OPTIMIZE")
            ? $",\"optimization\":{OptimizationProfiles(osb)}"
            : "";

        string ioJson = IoBenchmarks(osb);

        Console.WriteLine(
            FormattableString.Invariant(
                $"BENCH {{\"sdk\":\"csharp\",\"versionUs\":{versionMs * 1000 / VersionCalls:F2},\"parseOsbMs\":{parseMs:F1},\"diagnoseOsbMs\":{diagnoseMs:F1},\"optimizeOsbMs\":{optimizeMs:F1},\"exportOsbMs\":{exportMs:F1}{videoJson}{optimizationJson}{ioJson}}}"
            )
        );
    }
}
