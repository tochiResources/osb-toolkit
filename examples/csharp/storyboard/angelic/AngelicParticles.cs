// Reusable 2D particle effect (slow particles and feather bursts) for the
// Angelic Layer pipeline.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using CoreColor = tochiRes.osbTK.Client.Core.Color;
using CoreMath = tochiRes.osbTK.Client.Core.Math;
using CoreOrigin = tochiRes.osbTK.Client.Core.Origin;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using ImageLib = tochiRes.osbTK.Client.Libraries.Image;
using Layer2d = tochiRes.osbTK.Client.Runtime.Layer2d;
using Sprite2d = tochiRes.osbTK.Client.Runtime.Sprite2d;

namespace OsbExamples.Storyboard.Angelic;

internal static class AngelicParticles
{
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

    // ## Particle presets

    public static readonly ParticleOptions FeatherA = new()
    {
        Path = "sb/feather/feather1.png",
        Origin = OsbOrigin.Centre,
        Scale = new Vector2(0.05, 0.05),
        Rotation = 360,
        Color = new Color4(0.7372549, 0.9333334, 1, 0.1),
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
        Color = new Color4(0.7399999, 0.93500006, 1, 0.10333328),
        ColorVariance = 0.6,
        Angle = -160,
    };

    public static readonly ParticleOptions SlowOptions = new()
    {
        Path = "sb/p.png",
        Origin = OsbOrigin.Centre,
        Scale = new Vector2(0.01, 0.01),
        Rotation = 0,
        Color = Color4.White,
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

    public static void AddParticleEffect(
        Generator generator,
        int? seed,
        double start,
        double end,
        ParticleOptions options
    )

    {
        if (seed.HasValue)
        {
            generator.Seed(seed.Value);
        }

        double audioDuration = generator.AudioDuration();
        if (audioDuration > 0)
        {
            end = CoreMath.Min(end, audioDuration);
        }

        start = CoreMath.Min(start, end);
        double duration = end - start;

        // ## Particle loop

        double loopCount = CoreMath.Max(1, CoreMath.Floor(duration / options.Lifetime));

        string layerName = string.IsNullOrEmpty(options.LayerName)
            ? options.OsbLayer.ToString()
            : options.LayerName;

        Layer2d layer = generator.GetLayer2d(layerName, options.OsbLayer);
        Dictionary<string, ImageInfo> bitmaps = new();
        ImageInfo Bitmap(string path)
        {
            if (!bitmaps.TryGetValue(path, out ImageInfo? info))
            {
                info = ImageLib.Info(Path.Combine(AngelicBeatmap.MapsetDirectory, path));
                bitmaps[path] = info;
            }

            return info;
        }

        for (int index = 0; index < options.ParticleCount; index++)
        {
            // Spawn at a random point around the emitter and fly at the emitter's angle, give or
            // take half its spread.
            double spawnAngle = generator.Random(0, CoreMath.TWO_PI);

            double spawnDistance =
                CoreMath.Sqrt(generator.Random(0, 1)) * options.SpawnSpread;

            double speed = options.VaryingSpeed
                ? options.Speed * generator.Random(0.5, 1.5)
                : options.Speed;

            double moveAngle = CoreMath.Radians(
                options.Angle
                    + (generator.Random(-options.AngleSpread, options.AngleSpread) * 0.5)
            );

            double moveDistance = speed * options.Lifetime * 0.001;
            double spriteRotation = moveAngle + CoreMath.Radians(options.Rotation);

            Vector2 startPosition = new(
                options.SpawnOrigin.X + (CoreMath.Cos(spawnAngle) * spawnDistance),
                options.SpawnOrigin.Y + (CoreMath.Sin(spawnAngle) * spawnDistance)
            );

            Vector2 endPositionReal = new(
                startPosition.X + (CoreMath.Cos(moveAngle) * moveDistance),
                startPosition.Y + (CoreMath.Sin(moveAngle) * moveDistance)
            );

            Vector2 endPosition = new(
                endPositionReal.X,
                CoreMath.Clamp(endPositionReal.Y, options.CutoffAtY, 1000)
            );

            double loopDuration = duration / loopCount;
            double startTime = start + ((index * loopDuration) / options.ParticleCount);
            double endTime = startTime + (loopDuration * loopCount);
            Vector2 scale;
            if (options.Feather)
            {
                double scaleX = options.Scale.X * generator.Random(0.5, 1.5);
                double scaleY = options.Scale.Y * generator.Random(0.5, 1.5);
                scale = new Vector2(scaleX, scaleY);
            }
            else
            {
                double shift = generator.Random(0.5, 1.2);
                scale = new Vector2(options.Scale.X * shift, options.Scale.Y * shift);
            }

            int featherIndex = options.Feather ? (int)generator.RandomInt(1, 4).Value : 0;
            int flipH = options.Feather ? (int)generator.RandomInt(0, 20).Value : 0;

            string path = options.Feather
                ? $"sb/feather/feather{featherIndex}.png"
                : options.Path;

            ImageInfo bitmap = Bitmap(path);

            Vector2 originVector = CoreOrigin.GetOriginVector(
                options.Origin,
                bitmap.Width,
                bitmap.Height
            );

            Vector2 size = new(bitmap.Width * scale.X, bitmap.Height * scale.Y);

            // Skip a particle whose whole flight stays off screen.
            bool visible = false;
            for (double time = 0; time < loopDuration; time += 200)
            {
                double progress = loopDuration == 0 ? 0 : time / loopDuration;

                Vector2 position = new(
                    CoreMath.Lerp(startPosition.X, endPosition.X, progress),
                    CoreMath.Lerp(startPosition.Y, endPosition.Y, progress)
                );

                if (CoreOrigin.InScreenBounds(position, size, spriteRotation, originVector))
                {
                    visible = true;
                    break;
                }
            }

            if (!visible)
            {
                continue;
            }

            Color4 color = options.Color;
            if (options.ColorVariance > 0)
            {
                // Vary the saturation and lightness around the base color, keeping the hue.
                double variance = CoreMath.Clamp(options.ColorVariance, 0, 1);
                Vector4 hsba = CoreColor.ToHsl(color);
                double sMin = CoreMath.Max(0, hsba.Y - (variance * 0.5));
                double sMax = CoreMath.Min(sMin + variance, 1);
                double vMin = CoreMath.Max(0, hsba.Z - (variance * 0.5));
                double vMax = CoreMath.Min(vMin + variance, 1);

                color = CoreColor.FromHsl(
                    new Vector4(
                        hsba.X,
                        generator.Random(sMin, sMax),
                        generator.Random(vMin, vMax),
                        color.A
                    )
                );
            }

            Sprite2d sprite = layer.CreateSprite(path, options.Origin);
            sprite.Move(0, new Vector2(0, 0));
            if (options.Feather)
            {
                if (spriteRotation != 0)
                {
                    double rotationStart = generator.Random(-spriteRotation, spriteRotation);
                    double rotationEnd = generator.Random(-spriteRotation, spriteRotation);
                    sprite.Rotate(startTime, endTime, rotationStart, rotationEnd);
                }
            }
            else if (spriteRotation != 0)
            {
                sprite.Rotate(startTime, spriteRotation);
            }

            if (color.R != 1 || color.G != 1 || color.B != 1)
            {
                sprite.Color(startTime, color);
            }

            if (scale.X != 1 || scale.Y != 1)
            {
                if (scale.X != scale.Y)
                {
                    sprite.ScaleVec(startTime, scale);
                }
                else
                {
                    sprite.Scale(startTime, scale.X);
                }
            }

            if (options.Additive)
            {
                sprite.Additive(startTime, endTime);
            }

            if (options.Feather && flipH > 10)
            {
                sprite.FlipH(startTime, endTime);
            }

            sprite.StartLoopGroup(
                new Node2dLoopOptions { Count = loopCount, StartTime = startTime }
            );

            sprite.Fade(OsbEasing.Out, 0, loopDuration * 0.2, 0, color.A);
            sprite.Fade(OsbEasing.In, loopDuration * 0.8, loopDuration, color.A, 0);
            sprite.Move(options.Easing, 0, loopDuration, startPosition, endPosition);
            sprite.EndGroup();
        }
    }
}
