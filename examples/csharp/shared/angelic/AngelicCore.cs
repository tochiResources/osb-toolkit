// Shared constants, deterministic RNG, channels and geometry for the
// Angelic Layer storyboard pipeline.

using tochiRes.osbTK.Model;

namespace OsbExamples.Shared.Angelic;

public static class AngelicCore
{
    public const double Width = 854;
    public const double Height = 480;
    public const double Beat = 454.545454545455;
    public const double IntBeat = 454;
    public const double AudioDuration = 321000;

    public static readonly Color4 ColorWhite = new(1, 1, 1, 1);
    public static readonly Color4 ColorBlack = new(0, 0, 0, 1);
    public static readonly Color4 ColorAntiqueWhite = new(
        250 / 255.0,
        235 / 255.0,
        215 / 255.0,
        1
    );
    public static readonly Color4 ColorSmoke = new(0.5266665, 0.8390663, 1, 1);
    public static readonly Color4 ColorBeige = new(0.9137547, 0.9137547, 0.9137547, 1);
    public static readonly Color4 ColorFeather1 = new(0.21321559, 0.2646741, 0.28693986, 1);
    public static readonly Color4 ColorRoyalBlue = new(0.2549, 0.4118, 0.8824, 1);
    public static readonly Color4 ColorFeatherA = new(0.7372549, 0.9333334, 1, 0.1);
    public static readonly Color4 ColorFeatherB = new(0.7399999, 0.93500006, 1, 0.10333328);
    public static readonly Color4 ColorLyricsMin = new(1, 1, 1, 1);
    public static readonly Color4 ColorLyricsMax = new(120 / 255.0, 120 / 255.0, 120 / 255.0, 1);

    public static readonly IReadOnlyDictionary<string, (double Width, double Height)> Bitmaps =
        new Dictionary<string, (double Width, double Height)>
        {
            ["sb/p.png"] = (530, 534),
            ["sb/feather/feather1.png"] = (365, 1021),
            ["sb/feather/feather2.png"] = (137, 397),
            ["sb/feather/feather3.png"] = (105, 329),
        };

    private static readonly double ScreenLeft = -106.6667;
    private static readonly double ScreenRight = 746.6666;
    private static readonly double ScreenTop = 0;
    private static readonly double ScreenBottom = 480;
    private static readonly double ScreenCenterX = (ScreenLeft + ScreenRight) / 2;
    private static readonly double ScreenCenterY = (ScreenTop + ScreenBottom) / 2;
    private static readonly double ScreenHalfX = (ScreenRight - ScreenLeft) / 2;
    private static readonly double ScreenHalfY = (ScreenBottom - ScreenTop) / 2;

    private static AngelicRng rng = new(0);

    public static void SeedRng(int seed) => rng = new AngelicRng(seed);

    public static double Rnd(double min, double max) => rng.Range(min, max);

    public static double Rndf(double min, double max) => rng.Float(min, max);

    public static int Ri(double min, double max) => rng.Int(min, max);

    public static double Deg(double value) => (value * Math.PI) / 180;

    public static double[] Rgba(Color4 color) => [color.R, color.G, color.B, color.A];

    public static double Clamp(double value, double min, double max) =>
        Math.Min(max, Math.Max(min, value));

    public static double Lerp(double a, double b, double t) => a + (b - a) * t;

    public static Channel<double> ScalarChannel(double fallback) =>
        new(fallback, static (a, b, t) => a + (b - a) * t);

    public static Channel<double[]> VectorChannel(params double[] fallback) =>
        new(
            fallback,
            static (a, b, t) =>
            {
                double[] result = new double[a.Length];
                for (int index = 0; index < a.Length; index++)
                {
                    result[index] = a[index] + (b[index] - a[index]) * t;
                }
                return result;
            }
        );

    public static List<Keyframe3> PositionKeys(Channel3 channel)
    {
        SortedSet<double> times = [];
        foreach (var item in channel.X.Entries())
        {
            times.Add(item.Key);
        }
        foreach (var item in channel.Y.Entries())
        {
            times.Add(item.Key);
        }
        foreach (var item in channel.Z.Entries())
        {
            times.Add(item.Key);
        }
        List<Keyframe3> keys = [];
        foreach (double time in times)
        {
            keys.Add(
                new Keyframe3(
                    time,
                    [channel.X.ValueAt(time), channel.Y.ValueAt(time), channel.Z.ValueAt(time)]
                )
            );
        }
        return keys;
    }

    public static List<Keyframe3> Vector3Keys(Channel<double[]> channel) =>
        channel
            .Entries()
            .Select(item => new Keyframe3(item.Key, new List<double>(item.Value)))
            .ToList();

    public static List<Keyframe2> Vector2Keys(Channel<double[]> channel) =>
        channel
            .Entries()
            .Select(item => new Keyframe2(item.Key, new List<double>(item.Value)))
            .ToList();

    public static List<Keyframe1> ScalarKeys(Channel<double> channel) =>
        channel.Entries().Select(item => new Keyframe1(item.Key, item.Value)).ToList();

    public static List<Keyframe4> ColorKeys(Channel<double[]> channel) =>
        channel
            .Entries()
            .Select(item => new Keyframe4(item.Key, new List<double>(item.Value)))
            .ToList();

    public static void SetHelperScalar(
        Channel<double> channel,
        double time,
        double duration,
        double value,
        double resetDuration = 0,
        bool holdReset = false
    )
    {
        double delay = duration < 10 ? 10 : duration;
        double previous = channel.ValueAt(time);
        if (channel.Size > 0)
        {
            channel.Add(time, previous);
        }
        channel.Add(time + 8 + delay, value);
        if (resetDuration > 0 && holdReset)
        {
            channel.Add(time + 8 + delay + resetDuration, value);
        }
        if (resetDuration > 0)
        {
            channel.Add(
                time + 8 + delay + resetDuration + (holdReset ? 10 : 0),
                previous
            );
        }
    }

    public static void SetHelperVector(
        Channel<double[]> channel,
        double time,
        double duration,
        double[] value,
        double resetDuration = 0,
        bool holdReset = false
    )
    {
        double delay = duration < 10 ? 10 : duration;
        double[] previous = channel.ValueAt(time);
        if (channel.Size > 0)
        {
            channel.Add(time, previous);
        }
        channel.Add(time + 8 + delay, value);
        if (resetDuration > 0 && holdReset)
        {
            channel.Add(time + 8 + delay + resetDuration, value);
        }
        if (resetDuration > 0)
        {
            channel.Add(
                time + 8 + delay + resetDuration + (holdReset ? 10 : 0),
                previous
            );
        }
    }

    public static (double H, double S, double L, double A) RgbToHsl(Color4 color)
    {
        double max = Math.Max(color.R, Math.Max(color.G, color.B));
        double min = Math.Min(color.R, Math.Min(color.G, color.B));
        double l = (max + min) / 2;
        if (max == min)
        {
            return (0, 0, l, color.A);
        }
        double d = max - min;
        double s = l > 0.5 ? d / (2 - max - min) : d / (max + min);
        double h = 0;
        if (max == color.R)
        {
            h = (color.G - color.B) / d + (color.G < color.B ? 6 : 0);
        }
        else if (max == color.G)
        {
            h = (color.B - color.R) / d + 2;
        }
        else
        {
            h = (color.R - color.G) / d + 4;
        }
        return (h / 6, s, l, color.A);
    }

    public static Color4 HslToRgb(double h, double s, double l, double a)
    {
        if (s == 0)
        {
            return new Color4(l, l, l, a);
        }
        static double Hue(double p, double q, double t)
        {
            double value = t;
            if (value < 0)
            {
                value += 1;
            }
            if (value > 1)
            {
                value -= 1;
            }
            if (value < 1.0 / 6)
            {
                return p + (q - p) * 6 * value;
            }
            if (value < 1.0 / 2)
            {
                return q;
            }
            if (value < 2.0 / 3)
            {
                return p + (q - p) * (2.0 / 3 - value) * 6;
            }
            return p;
        }
        double q = l < 0.5 ? l * (1 + s) : l + s - l * s;
        double p = 2 * l - q;
        return new Color4(Hue(p, q, h + 1.0 / 3), Hue(p, q, h), Hue(p, q, h - 1.0 / 3), a);
    }

    public static bool InScreenBounds(
        (double Width, double Height) size,
        Vector2 start,
        Vector2 end,
        double rotation,
        Vector2 scale,
        OsbOrigin origin,
        double duration
    )
    {
        double w = size.Width * scale.X;
        double h = size.Height * scale.Y;
        (double X, double Y) offset = origin switch
        {
            OsbOrigin.TopLeft => (0, 0),
            OsbOrigin.TopCentre => (-w / 2, 0),
            OsbOrigin.TopRight => (-w, 0),
            OsbOrigin.CentreLeft => (0, -h / 2),
            OsbOrigin.Centre => (-w / 2, -h / 2),
            OsbOrigin.CentreRight => (-w, -h / 2),
            OsbOrigin.BottomLeft => (0, -h),
            OsbOrigin.BottomCentre => (-w / 2, -h),
            OsbOrigin.BottomRight => (-w, -h),
            _ => (0, 0),
        };
        double cos = Math.Abs(Math.Cos(rotation));
        double sin = Math.Abs(Math.Sin(rotation));
        double halfW = w / 2;
        double halfH = h / 2;
        for (double t = 0; t < duration; t += 200)
        {
            double progress = duration == 0 ? 0 : t / duration;
            double cx = Lerp(start.X, end.X, progress) + offset.X + w / 2;
            double cy = Lerp(start.Y, end.Y, progress) + offset.Y + h / 2;
            double dx = cx - ScreenCenterX;
            double dy = cy - ScreenCenterY;
            if (Math.Abs(dx) > halfW * cos + halfH * sin + ScreenHalfX)
            {
                continue;
            }
            if (Math.Abs(dy) > halfW * sin + halfH * cos + ScreenHalfY)
            {
                continue;
            }
            if (
                Math.Abs(dx * cos + dy * sin)
                > ScreenHalfX * cos + ScreenHalfY * sin + halfW
            )
            {
                continue;
            }
            if (
                Math.Abs(-dx * sin + dy * cos)
                > ScreenHalfX * sin + ScreenHalfY * cos + halfH
            )
            {
                continue;
            }
            return true;
        }
        return false;
    }
}

public sealed class AngelicRng
{
    private readonly Random random;

    public AngelicRng(int seed)
    {
        random = new Random(seed);
    }

    public double Sample() => random.NextDouble();

    public double Range(double min, double max) => min + (Sample() * (max - min));

    public int Int(double min, double max)
    {
        if (max <= min)
        {
            return (int)min;
        }
        return (int)Math.Truncate(Sample() * (max - min)) + (int)min;
    }

    public double Float(double min, double max) => (float)(min + (Sample() * (max - min)));
}

/// <summary>A keyframed channel with linear interpolation; missing times use the fallback.</summary>
public sealed class Channel<T>
{
    private readonly SortedDictionary<double, T> values = new();
    private readonly T fallback;
    private readonly Func<T, T, double, T>? interpolate;

    public Channel(T fallback, Func<T, T, double, T>? interpolate = null)
    {
        this.fallback = fallback;
        this.interpolate = interpolate;
    }

    public int Size => values.Count;

    public void Add(double time, T value) => values[time] = value;

    public T ValueAt(double time)
    {
        if (values.Count == 0)
        {
            return fallback;
        }
        List<KeyValuePair<double, T>> keys = values.ToList();
        if (time <= keys[0].Key)
        {
            return keys[0].Value;
        }
        if (time >= keys[^1].Key)
        {
            return keys[^1].Value;
        }
        for (int index = 0; index < keys.Count - 1; index++)
        {
            double t0 = keys[index].Key;
            T v0 = keys[index].Value;
            double t1 = keys[index + 1].Key;
            T v1 = keys[index + 1].Value;
            if (time <= t1)
            {
                double t = t1 == t0 ? 0 : (time - t0) / (t1 - t0);
                return interpolate is not null ? interpolate(v0, v1, t) : v0;
            }
        }
        return keys[^1].Value;
    }

    public List<KeyValuePair<double, T>> Entries() => values.ToList();
}

public sealed class Channel3
{
    public Channel<double> X { get; init; } = AngelicCore.ScalarChannel(0);
    public Channel<double> Y { get; init; } = AngelicCore.ScalarChannel(0);
    public Channel<double> Z { get; init; } = AngelicCore.ScalarChannel(0);
}
