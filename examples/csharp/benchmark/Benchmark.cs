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
// OSBTK_BENCH_VERSION_CALLS (default 10,000) set the timing. Prints one
// `BENCH {json}` line; `yarn bench` runs every SDK's benchmark over several
// scenarios and tabulates them.
//
// Run from the repository root (Release, so the SDK is optimized too):
//   dotnet run -c Release --project examples/csharp/Examples.csproj -p:ExampleStartup=OsbExamples.Benchmark.Benchmark

using System;
using System.Diagnostics;
using System.Globalization;
using System.IO;
using System.Linq;
using System.Text;

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

namespace OsbExamples.Benchmark;

public static class Benchmark
{
    private static readonly int Runs = Setting("OSBTK_BENCH_RUNS", 7);
    private static readonly int Warmups = Setting("OSBTK_BENCH_WARMUPS", 1);
    private static readonly int VersionCalls = Setting("OSBTK_BENCH_VERSION_CALLS", 10000);

    private static int Setting(string name, int fallback) =>
        int.TryParse(Environment.GetEnvironmentVariable(name), NumberStyles.Integer, CultureInfo.InvariantCulture, out int value)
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
            osb.Append(CultureInfo.InvariantCulture, $"Sprite,Foreground,Centre,\"sb/p{i % 50}.png\",320,240\n");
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
                    osb.Append(CultureInfo.InvariantCulture, $" M,1,{s},{s + 500},{c},{c * 2},{c + 10},{c * 3}\n");
                }
            }
        }
        return osb.ToString();
    }

    /// <summary>The median of <see cref="Runs"/> timed runs after the warm-ups, in milliseconds.</summary>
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
        double diagnoseMs = Median(() => tochiRes.osbTK.Client.Libraries.Diagnostics.DiagnoseOsb(osb));
        double optimizeMs = Median(() =>
            tochiRes.osbTK.Client.Libraries.Optimize.OptimizeOsb(
                new OptimizeRequestOptions { Text = osb, Options = optimizeOptions }
            )
        );

        // The export starts from the parsed model, the way a script that builds
        // or edits a storyboard ends: model -> .osb text -> file.
        var model = tochiRes.osbTK.Client.Core.Parsing.ParseStoryboard(osb);
        string exportPath = Path.Combine(Path.GetTempPath(), $"osbtk-bench-{Environment.ProcessId}.osb");
        double exportMs = Median(() =>
        {
            string text = tochiRes.osbTK.Client.Libraries.IO.ExportStoryboard(model);
            tochiRes.osbTK.Client.Libraries.IO.WriteString(exportPath, text);
        });
        File.Delete(exportPath);

        Console.WriteLine(
            FormattableString.Invariant(
                $"BENCH {{\"sdk\":\"csharp\",\"versionUs\":{versionMs * 1000 / VersionCalls:F2},\"parseOsbMs\":{parseMs:F1},\"diagnoseOsbMs\":{diagnoseMs:F1},\"optimizeOsbMs\":{optimizeMs:F1},\"exportOsbMs\":{exportMs:F1}}}"
            )
        );
    }
}
