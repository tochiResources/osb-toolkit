// Synthetic beatmap, lyric glyph metrics and particle presets for the pipeline.
// The beatmap supplies the timing point and the hit objects that the follow and
// highlight effects react to; the bitmap sizes match the mapset assets.

using System.Globalization;

using tochiRes.osbTK.Model;

using static OsbExamples.Shared.Angelic.AngelicCore;

namespace OsbExamples.Shared.Angelic;

public static class AngelicBeatmap
{
    public static readonly (int Start, int End)[] FollowWindows =
    [
        (75431, 77022),
        (79976, 80772),
        (82704, 84181),
        (86795, 88045),
        (91795, 92590),
        (92704, 93499),
        (93613, 94408),
        (94522, 95317),
        (95431, 96795),
        (106340, 107135),
        (107249, 108044),
        (108158, 108953),
        (109067, 109862),
        (109976, 111340),
        (262704, 284522),
        (284522, 285885),
        (285885, 291795),
    ];

    private static readonly int[] FollowCounts = [8, 4, 8, 6, 6, 5, 6, 4, 8, 10, 5, 6, 5, 4, 138, 3, 18];

    public static readonly (int Start, int End)[] HighlightWindows =
    [
        (233613, 236795),
        (237249, 240431),
        (240886, 244067),
        (244522, 247931),
        (248158, 251340),
        (251795, 254976),
        (255431, 258613),
        (259067, 262476),
    ];

    private static readonly int[] HighlightIterations = [67, 67, 67, 67, 67, 67, 67, 65];

    public static readonly ParticleOptions FeatherA = new()
    {
        Path = "sb/feather/feather1.png",
        Origin = OsbOrigin.Centre,
        Scale = new Vector2(0.05, 0.05),
        Rotation = 360,
        Color = AngelicCore.ColorFeatherA,
        ColorVariance = 0.2,
        Additive = true,
        ParticleCount = 200,
        Lifetime = 5000,
        SpawnOrigin = new Vector2(320, 200),
        SpawnSpread = 100,
        Angle = -20,
        CutoffAtY = 0,
        AngleSpread = 20,
        Speed = 50,
        Easing = OsbEasing.None,
        LayerName = "feathers",
        OsbLayer = OsbLayer.Foreground,
        VaryingSpeed = true,
        Feather = true,
    };

    public static readonly ParticleOptions FeatherB = FeatherA with
    {
        Color = AngelicCore.ColorFeatherB,
        ColorVariance = 0.6,
        Angle = -160,
    };

    public static readonly ParticleOptions SlowOptions = new()
    {
        Path = "sb/p.png",
        Origin = OsbOrigin.Centre,
        Scale = new Vector2(0.01, 0.01),
        Rotation = 0,
        Color = AngelicCore.ColorWhite,
        ColorVariance = 0,
        Additive = true,
        ParticleCount = 150,
        Lifetime = 10000,
        SpawnOrigin = new Vector2(320, 480),
        SpawnSpread = 360,
        Angle = -90,
        CutoffAtY = 300,
        AngleSpread = 60,
        Speed = 10,
        Easing = OsbEasing.None,
        LayerName = "",
        OsbLayer = OsbLayer.Background,
    };

    public static readonly ParticleOptions ParticleBottom = SlowOptions with
    {
        Path = "sb/p.png",
        Scale = new Vector2(0.005, 0.005),
        ParticleCount = 200,
        Speed = 50,
        LayerName = "particles bottom",
        OsbLayer = OsbLayer.Background,
    };

    public static readonly ParticleOptions ParticleTop = ParticleBottom with
    {
        Scale = new Vector2(0.01, 0.01),
        ParticleCount = 100,
        LayerName = "particles top",
        OsbLayer = OsbLayer.Overlay,
    };

    /// <summary>Builds the synthetic beatmap: one timing point plus the follow/highlight objects.</summary>
    public static string SyntheticBeatmap()
    {
        List<string> lines =
        [
            "osu file format v14",
            "",
            "[General]",
            "AudioFilename: audio.ogg",
            "Mode: 0",
            "StackLeniency: 0.1",
            "",
            "[Metadata]",
            "Title:Angelic layer (Kurubukko Remix)",
            "Artist:SHIKI",
            "Creator:Lince Cosmico",
            "Version:Astral Voyager",
            "BeatmapSetID:2301567",
            "",
            "[Difficulty]",
            "CircleSize:4",
            "OverallDifficulty:8.4",
            "ApproachRate:9",
            "SliderMultiplier:1.6",
            "SliderTickRate:1",
            "",
            "[TimingPoints]",
            "482,454.545454545455,4,2,1,30,1,0",
            "",
            "[HitObjects]",
        ];
        bool first = true;
        List<(double Time, string Line)> hits = [];
        void AddHit(double x, double y, double time, bool circle, double length)
        {
            long cx = JsRound(x);
            long cy = JsRound(y);
            if (circle)
            {
                hits.Add(
                    (
                        time,
                        FormattableString.Invariant(
                            $"{cx},{cy},{JsRound(time)},1,0,0:0:0:0:"
                        )
                    )
                );
                return;
            }
            long ex = JsRound(x + length);
            string lengthText = length.ToString("F6", CultureInfo.InvariantCulture);
            hits.Add(
                (
                    time,
                    FormattableString.Invariant(
                        $"{cx},{cy},{JsRound(time)},2,0,L|{ex}:{cy},1,{lengthText},0|0,2:0|0,0:0:0:"
                    )
                )
            );
        }
        for (int windowIndex = 0; windowIndex < FollowWindows.Length; windowIndex++)
        {
            (int start, int end) = FollowWindows[windowIndex];
            int count = FollowCounts[windowIndex];
            int span = end - start - 12;
            for (int index = 0; index < count; index++)
            {
                double time = start + 6 + ((double)span * index) / Math.Max(1, count);
                int x = 80 + ((index * 37 + windowIndex * 23) % 440);
                int y = 80 + ((index * 29 + windowIndex * 17) % 300);
                AddHit(x, y, time, first, 8);
                first = false;
            }
        }
        for (int windowIndex = 0; windowIndex < HighlightWindows.Length; windowIndex++)
        {
            int start = HighlightWindows[windowIndex].Start;
            int iterations = HighlightIterations[windowIndex];
            double timestep = Beat / 16;
            double duration = 5 + (iterations - 1) * timestep + timestep / 2;
            double pixelLength = (duration * 1.6 * 100) / Beat;
            AddHit(120 + windowIndex * 20, 140 + windowIndex * 24, start + 100, false, pixelLength);
        }
        foreach ((double _, string line) in hits.OrderBy(hit => hit.Time))
        {
            lines.Add(line);
        }
        return string.Join('\n', lines) + "\n";
    }

    public static Dictionary<char, GlyphMetric> GlyphMetrics()
    {
        (char Character, int Advance, int OffsetY)[] entries =
        [
            ('b', 45, 16),
            ('e', 42, 33),
            ('a', 39, 33),
            ('t', 31, 20),
            ('m', 55, 33),
            ('p', 45, 33),
            (':', 15, 35),
            ('l', 17, 16),
            ('i', 13, 16),
            ('n', 44, 33),
            ('c', 41, 33),
            ('o', 44, 33),
            ('s', 37, 33),
            ('r', 29, 33),
            ('y', 39, 20),
            ('d', 45, 16),
            ('h', 44, 16),
            ('u', 44, 33),
            ('z', 37, 33),
            ('k', 39, 16),
        ];
        Dictionary<char, GlyphMetric> metrics = [];
        foreach ((char character, int advance, int offsetY) in entries)
        {
            string hex = ((int)character).ToString("x4", CultureInfo.InvariantCulture);
            metrics[character] = new GlyphMetric($"sb/lyrics/{hex}.png", advance, offsetY);
        }
        return metrics;
    }

    private static long JsRound(double value) => (long)Math.Floor(value + 0.5);
}

public sealed record GlyphMetric(string Path, int Advance, int OffsetY);

public sealed record ParticleOptions
{
    public required string Path { get; init; }
    public required OsbOrigin Origin { get; init; }
    public required Vector2 Scale { get; init; }
    public required double Rotation { get; init; }
    public required Color4 Color { get; init; }
    public required double ColorVariance { get; init; }
    public required bool Additive { get; init; }
    public required int ParticleCount { get; init; }
    public required double Lifetime { get; init; }
    public required Vector2 SpawnOrigin { get; init; }
    public required double SpawnSpread { get; init; }
    public required double Angle { get; init; }
    public required double CutoffAtY { get; init; }
    public required double AngleSpread { get; init; }
    public required double Speed { get; init; }
    public required OsbEasing Easing { get; init; }
    public required string LayerName { get; init; }
    public required OsbLayer OsbLayer { get; init; }
    public bool VaryingSpeed { get; init; }
    public bool Feather { get; init; }
}
