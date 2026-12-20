// Live (2D) storyboard effects for the Angelic Layer pipeline.

using tochiRes.osbTK.Model;

using static OsbExamples.Shared.Angelic.AngelicCore;

using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer = tochiRes.osbTK.Client.Runtime.Layer;
using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;

namespace OsbExamples.Shared.Angelic;

public static class AngelicEffects
{
    /// <summary>Authors the main background, overlays, smoke, god rays and flares.</summary>
    public static void AuthorMain(Generator generator)
    {
        SeedRng(0);
        Layer GetLayer(string name, OsbLayer osbLayer) => generator.GetLayer(name, osbLayer);

        Layer mainLayer = GetLayer("main", OsbLayer.Background);
        Sprite centered = mainLayer.CreateSprite(
            "centered.jpg",
            OsbOrigin.Centre,
            new Vector2(320, 240)
        );
        centered.Fade(0, 0);

        const double introStart = 885;
        const double introStart2 = 26340;
        const double introEnd = 59067;
        const double outroStart = 291795;
        const double outroEnd = 320885;
        const double kiaiStart = 204522;
        const double kiaiEnd = 233613;
        const double kiaiEnd2 = 262704;
        const double fadeTime = 200;
        const int smokeCount = 100;
        const double smokeSize = 0.5;
        const double godraysWidth = 640;
        const int godraysAngle = 10;
        const double vignetteOpacity = 0.5;

        void Background(double start, double end, double opacity = 1, bool fadeOut = true)
        {
            Sprite sprite = GetLayer("bg", OsbLayer.Background)
                .CreateSprite("sb/bg.jpg", OsbOrigin.Centre, new Vector2(320, 240));
            double scale = Height / 1080;
            double realFadeTime = fadeOut ? fadeTime : 0;
            sprite.Fade(start, opacity);
            sprite.Fade(end, end + realFadeTime, opacity, 0);
            sprite.Scale(start, scale);
        }

        void Girl(
            double start,
            double end,
            double opacity = 1,
            double fadeIn = 0,
            string layerName = "girl",
            bool fadeOut = true
        )
        {
            Sprite sprite = GetLayer(
                    layerName,
                    layerName == "girl" ? OsbLayer.Foreground : OsbLayer.Background
                )
                .CreateSprite("sb/girl_faded.png", OsbOrigin.BottomCentre, new Vector2(0, 0));
            double scale = (Height / 901) * 0.88;
            double realFadeTime = fadeOut ? fadeTime : 0;
            sprite.Fade(start, start + fadeIn, 0, opacity);
            sprite.Fade(end, end + realFadeTime, opacity, 0);
            sprite.Scale(start, scale);
            sprite.Move(start, new Vector2(350, 480));
        }

        void LightFlareCenter(
            double start,
            double end,
            double opacity = 0.3,
            double fadeIn = 0,
            double scale = 1,
            bool flicker = false,
            double flickerIntensity = 1.5,
            bool fadeOut = true
        )
        {
            Sprite sprite = GetLayer("flare center", OsbLayer.Foreground)
                .CreateSprite("sb/flare1.jpg", OsbOrigin.Centre, new Vector2(0, 0));
            double realFadeTime = fadeOut ? fadeTime : 0;
            sprite.Additive(start, end + realFadeTime);
            sprite.Rotate(start, end, 0, Math.PI * 2);
            if (flicker)
            {
                double flickerEnd = end - fadeTime > 319295 ? 319295 : end - fadeTime;
                for (double time = start; time < flickerEnd; time += IntBeat)
                {
                    sprite.Fade(time, time + IntBeat, opacity, opacity / flickerIntensity);
                }
                sprite.Fade(end - fadeTime, end, opacity, 0);
            }
            else
            {
                sprite.Fade(start, start + fadeIn, 0, opacity);
                sprite.Fade(end, end + realFadeTime, opacity, 0);
            }
            sprite.Scale(start, scale);
            sprite.Move(start, new Vector2(320, 200));
        }

        void LightFlareHighlight(double start, double end)
        {
            const double opacity = 0.8;
            double length = end - start;
            double loopCount = Math.Max(1, Math.Floor(length / Beat));
            Sprite sprite = GetLayer("flare highlight", OsbLayer.Overlay)
                .CreateSprite("sb/flare2.jpg", OsbOrigin.Centre, new Vector2(0, 0));
            sprite.Additive(start, end);
            sprite.StartLoopGroup(start, loopCount);
            sprite.Fade(0, Beat, opacity, opacity * 0.4);
            sprite.EndGroup();
            sprite.Scale(start, 1.5);
            sprite.Move(start, new Vector2(320, 450));
        }

        void Smoke(
            double start,
            double end,
            int cloudCount,
            int divider,
            double scale,
            double opacity = 1,
            string layerName = "smoke bottom"
        )
        {
            double duration = end - start;
            Layer target = GetLayer(
                layerName,
                layerName == "smoke top" ? OsbLayer.Overlay : OsbLayer.Background
            );
            for (int index = 0; index < cloudCount; index++)
            {
                double randomFade = Rnd(0.05, 0.2) * opacity;
                double randomizeScale = Rnd(0.8, 1.5);
                double randomStartTime = Ri(start, start + Math.Floor(duration / 2));
                double randomEndTime = Ri(
                    randomStartTime + 10000,
                    randomStartTime + 10000 + Math.Floor((double)duration / divider)
                );
                Sprite sprite = target.CreateSprite(
                    $"sb/smoke/s{Ri(0, 8)}.png",
                    OsbOrigin.Centre,
                    new Vector2(0, 0)
                );
                sprite.Additive(randomStartTime, randomEndTime);
                sprite.Color(randomStartTime, ColorSmoke);
                sprite.Scale(randomStartTime, scale * randomizeScale);
                sprite.Fade(randomStartTime, randomStartTime + 2000, 0, randomFade);
                if (randomEndTime < end)
                {
                    sprite.Fade(randomEndTime - 2000, randomEndTime, randomFade, 0);
                }
                else
                {
                    sprite.Fade(end, end + 1000, randomFade, 0);
                }
                double y = Ri(300, 500);
                double startX = Ri(-107, 747);
                double endX = Ri(-107, 747);
                sprite.Move(
                    randomStartTime,
                    randomEndTime,
                    new Vector2(startX, y),
                    new Vector2(endX, y)
                );
            }
        }

        void Vignette(double start, double end, double fadeInTime, double fadeOutTime)
        {
            Sprite sprite = GetLayer("vignette", OsbLayer.Overlay)
                .CreateSprite("sb/vignette.png", OsbOrigin.Centre, new Vector2(320, 240));
            sprite.Fade(start, start + fadeInTime, 0, vignetteOpacity);
            sprite.Fade(end - fadeOutTime, end, vignetteOpacity, 0);
            sprite.ScaleVec(start, new Vector2(Width / 1920, Height / 1080));
        }

        void GodRays(double start, double end, string layerName)
        {
            const int lightCount = 4;
            double length = end - start;
            double duration = Ri(8000, 16000);
            for (int index = 0; index < lightCount; index++)
            {
                double posX = Math.Truncate(godraysWidth / lightCount);
                double posXOffset = Math.Abs(854 - godraysWidth) / 2;
                double rotationStart = Deg(90 + Ri(-godraysAngle, godraysAngle));
                double rotationEnd = Deg(90 + Ri(-godraysAngle * 2, godraysAngle));
                Sprite sprite = GetLayer(layerName, OsbLayer.Foreground)
                    .CreateSprite(
                        "sb/godray.png",
                        OsbOrigin.CentreLeft,
                        new Vector2(posXOffset + (posX * index), -50)
                    );
                sprite.ScaleVec(start, new Vector2(0.5 * 1.5, 1 * 1.5));
                sprite.Additive(start, end);
                sprite.Fade(start, start + fadeTime, 0, 0.35);
                sprite.Fade(end - fadeTime, end, 0.35, 0);
                sprite.Color(start, ColorWhite);
                sprite.StartLoopGroup(start, Math.Truncate(length / duration));
                sprite.Rotate(OsbEasing.InOutSine, 0, duration / 2, rotationStart, rotationEnd);
                sprite.Rotate(OsbEasing.InOutSine, duration / 2, duration, rotationEnd, rotationStart);
                sprite.EndGroup();
            }
        }

        Background(introStart, introEnd, 0.1, false);
        Background(kiaiStart, kiaiEnd2, 1);
        Background(outroStart, outroEnd, 0.1);
        Girl(introStart, introEnd, 0.3, 3000, "girl intro", false);
        Girl(kiaiStart, kiaiEnd2);
        Girl(outroStart, outroEnd, 0.3);
        LightFlareCenter(introStart, introEnd, 0.8, 3000, 0.5, false, 1.5, false);
        LightFlareCenter(kiaiStart, kiaiEnd2);
        LightFlareCenter(outroStart, outroEnd, 0.8, 0, 0.5, true);
        LightFlareHighlight(kiaiStart, kiaiEnd);
        Smoke(introStart2, introEnd, smokeCount, 4, smokeSize, 0.6, "smoke top");
        Smoke(kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize * 2);
        Smoke(kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize, 1, "smoke top");
        GodRays(kiaiStart, kiaiEnd2, "godrays");
        Vignette(kiaiStart, kiaiEnd2, IntBeat * 3, fadeTime);
        Vignette(outroStart, outroEnd, IntBeat * 2, fadeTime);
    }

    /// <summary>Authors the intro trademark logo, masks and orbiting particles.</summary>
    public static void AuthorTrademark(Generator generator)
    {
        SeedRng(0);
        Layer layer = generator.GetLayer("trademark", OsbLayer.Background);
        double startTime = 0;
        double logoWidth = 258;
        double logoHeight = 120;
        Sprite bg = layer.CreateSprite(
            "sb/trademark/p.png",
            OsbOrigin.Centre,
            new Vector2(320, 240)
        );
        Sprite logo = layer.CreateSprite(
            "sb/trademark/tochi.png",
            OsbOrigin.Centre,
            new Vector2(0, 0)
        );
        Sprite logo2 = layer.CreateSprite(
            "sb/trademark/tochi2.png",
            OsbOrigin.Centre,
            new Vector2(0, 0)
        );
        Sprite mask = layer.CreateSprite(
            "sb/trademark/p.png",
            OsbOrigin.Centre,
            new Vector2(0, 0)
        );
        Sprite mask2 = layer.CreateSprite(
            "sb/trademark/p.png",
            OsbOrigin.Centre,
            new Vector2(0, 0)
        );
        layer.CreateSample("sb/trademark/voicetag2.ogg", startTime - 10000, 90);

        bg.ScaleVec(startTime - 10000, new Vector2(Width, Height));
        bg.Fade(startTime - 10000, startTime - 9000, 0, 1);
        bg.Fade(startTime - 800, startTime, 1, 0);
        Vector2 position = new(320, 240);
        logo2.Move(startTime - 7200, position);
        logo2.Color(startTime - 7200, ColorBlack);
        logo2.Scale(OsbEasing.OutSine, startTime - 7200, startTime - 6300, 0.4, 0.5);
        logo2.Fade(startTime - 7200, startTime - 6800, 0, 0.4);
        logo2.Fade(startTime - 7200, startTime - 6300, 0.4, 0);
        logo.Move(startTime - 7200, position);
        logo.Scale(OsbEasing.OutBack, startTime - 7200, startTime - 6300, 0.6, 0.5);
        logo.Fade(startTime - 7200, startTime - 6300, 0, 1);
        logo.Fade(startTime - 1300, startTime - 800, 1, 0);

        double sTime = startTime - 9000;
        double stop = startTime - 7200;
        Layer particleLayer = generator.GetLayer("trademark particles", OsbLayer.Background);
        for (int index = 0; index < 50; index++)
        {
            Sprite sprite = particleLayer.CreateSprite(
                "sb/trademark/c.png",
                OsbOrigin.Centre,
                new Vector2(0, 0)
            );
            double radiusStart = Ri(600, 854);
            double radiusEnd = Ri(200, 400);
            double angle = Rnd(0, Math.PI * 2);
            Vector2 startPos = new(
                320 + (Math.Cos(angle) * radiusStart),
                240 + (Math.Sin(angle) * radiusStart)
            );
            Vector2 center = new(320 + Math.Cos(angle), 240 + Math.Sin(angle));
            Vector2 endPos = new(
                320 + (Math.Cos(angle) * radiusEnd),
                240 + (Math.Sin(angle) * radiusEnd)
            );
            double fade = Rnd(0.2, 1);
            double scale = Rnd(0.1, 0.5);
            double delay = Ri(0, 2000);
            sprite.Scale(sTime - 1000, scale);
            sprite.Scale(sTime + delay, stop, scale, scale * Rnd(1.5, 4));
            sprite.Scale(stop, scale);
            sprite.Color(sTime - 1000, ColorBlack);
            sprite.Move(OsbEasing.OutSine, sTime - 1000, sTime + delay, startPos, center);
            sprite.Move(OsbEasing.OutElastic, stop, stop + 2000, center, endPos);
            sprite.Fade(sTime - Ri(500, 1000), sTime, 0, fade);
            sprite.Fade(startTime - 1300, startTime - 800, fade, 0);
            mask.Rotate(stop + 1400, Deg(20));
            mask.ScaleVec(stop + 1400, new Vector2(30, (logoHeight * 0.5) + 30));
            mask.Move(
                OsbEasing.InOutExpo,
                stop + 1400,
                stop + 2900,
                new Vector2(320 + (logoWidth / 2.7), 235),
                new Vector2(320 - (logoWidth / 2.7), 235)
            );
            mask2.Rotate(stop + 2500, Deg(100));
            mask2.ScaleVec(stop + 2500, new Vector2(30, (logoWidth * 0.5) + 30));
            mask2.Move(
                OsbEasing.InOutExpo,
                stop + 2500,
                stop + 4000,
                new Vector2(320, 235 - (logoHeight * 0.5)),
                new Vector2(320, 235 + (logoHeight * 0.5))
            );
        }
    }

    /// <summary>Authors the full-screen additive pixel pulses on the beat hits.</summary>
    public static void AuthorPulses(Generator generator)
    {
        SeedRng(0);
        Layer pulsesLayer = generator.GetLayer("pulses", OsbLayer.Overlay);
        Layer foreground = generator.GetLayer("pulses foreground", OsbLayer.Foreground);
        Vector2 scale = new(Width, Height);

        void PulseOut(
            Layer layer,
            double[] hits,
            double fadeTime,
            double fade,
            Color4 color,
            bool additive = true
        )
        {
            foreach (double hit in hits)
            {
                Sprite sprite = layer.CreateSprite(
                    "sb/pixel.png",
                    OsbOrigin.Centre,
                    new Vector2(320, 240)
                );
                if (color.R != 1 || color.G != 1 || color.B != 1)
                {
                    sprite.Color(hit, color);
                }
                if (additive)
                {
                    sprite.Additive(hit, hit + fadeTime);
                }
                sprite.Fade(hit, hit + fadeTime, fade, 0);
                sprite.ScaleVec(hit, scale);
            }
        }

        void PulseIn(
            Layer layer,
            double[] hits,
            double fadeTime,
            double fade,
            Color4 color,
            bool additive = true
        )
        {
            foreach (double hit in hits)
            {
                Sprite sprite = layer.CreateSprite(
                    "sb/pixel.png",
                    OsbOrigin.Centre,
                    new Vector2(320, 240)
                );
                if (color.R != 1 || color.G != 1 || color.B != 1)
                {
                    sprite.Color(hit, color);
                }
                if (additive)
                {
                    sprite.Additive(hit - fadeTime, hit);
                }
                sprite.Fade(hit - fadeTime, hit, 0, fade);
                sprite.ScaleVec(hit, scale);
            }
        }

        PulseOut(
            pulsesLayer,
            [73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795],
            1000,
            0.35,
            ColorAntiqueWhite
        );
        PulseIn(pulsesLayer, [117249], 500, 0.35, ColorAntiqueWhite);
        PulseOut(pulsesLayer, [117249], 3000, 0.35, ColorAntiqueWhite);
        PulseOut(pulsesLayer, [175431], 5000, 0.15, ColorAntiqueWhite);
        PulseOut(pulsesLayer, [189976], 5000, 0.05, ColorAntiqueWhite);
        PulseIn(foreground, [59067], IntBeat * 4, 1, ColorWhite, false);
        PulseOut(foreground, [59067], IntBeat * 4, 0.35, ColorAntiqueWhite);
        PulseIn(foreground, [204522], IntBeat * 4, 1, ColorWhite, false);
        PulseOut(foreground, [204522], IntBeat * 3, 1, ColorWhite, false);
        PulseOut(pulsesLayer, [204522], IntBeat * 3, 0.35, ColorAntiqueWhite);
    }

    /// <summary>Authors one looping 2D particle effect with visibility culling.</summary>
    public static void AuthorParticleEffect(
        Generator generator,
        int? seed,
        double start,
        double end,
        ParticleOptions options
    )
    {
        if (seed.HasValue)
        {
            SeedRng(seed.Value);
        }
        end = Math.Min(end, AudioDuration);
        start = Math.Min(start, end);
        double duration = end - start;
        double loopCount = Math.Max(1, Math.Floor(duration / options.Lifetime));
        Layer layer = generator.GetLayer(options.LayerName, options.OsbLayer);
        for (int index = 0; index < options.ParticleCount; index++)
        {
            double spawnAngle = Rnd(0, Math.PI * 2);
            double spawnDistance = options.SpawnSpread * Math.Sqrt(Rnd(0, 1));
            double speed = options.VaryingSpeed
                ? options.Speed * Rnd(0.5, 1.5)
                : options.Speed;
            double moveAngle = Deg(
                options.Angle + (Rnd(-options.AngleSpread, options.AngleSpread) * 0.5)
            );
            double moveDistance = speed * options.Lifetime * 0.001;
            double spriteRotation = moveAngle + Deg(options.Rotation);
            Vector2 startPosition = new(
                options.SpawnOrigin.X + (Math.Cos(spawnAngle) * spawnDistance),
                options.SpawnOrigin.Y + (Math.Sin(spawnAngle) * spawnDistance)
            );
            Vector2 endPositionReal = new(
                startPosition.X + (Math.Cos(moveAngle) * moveDistance),
                startPosition.Y + (Math.Sin(moveAngle) * moveDistance)
            );
            Vector2 endPosition = new(
                endPositionReal.X,
                Clamp(endPositionReal.Y, options.CutoffAtY, 1000)
            );
            double loopDuration = duration / loopCount;
            double startTime = start + ((index * loopDuration) / options.ParticleCount);
            double endTime = startTime + (loopDuration * loopCount);
            Vector2 scale;
            if (options.Feather)
            {
                double scaleX = options.Scale.X * Rnd(0.5, 1.5);
                double scaleY = options.Scale.Y * Rnd(0.5, 1.5);
                scale = new Vector2(scaleX, scaleY);
            }
            else
            {
                double shift = Rnd(0.5, 1.2);
                scale = new Vector2(options.Scale.X * shift, options.Scale.Y * shift);
            }
            int featherIndex = options.Feather ? Ri(1, 4) : 0;
            int flipH = options.Feather ? Ri(0, 20) : 0;
            string path = options.Feather ? $"sb/feather/feather{featherIndex}.png" : options.Path;
            (double Width, double Height) bitmap = Bitmaps[path];
            if (
                !InScreenBounds(
                    bitmap,
                    startPosition,
                    endPosition,
                    spriteRotation,
                    scale,
                    options.Origin,
                    loopDuration
                )
            )
            {
                continue;
            }
            Color4 color = options.Color;
            if (options.ColorVariance > 0)
            {
                double variance = Clamp(options.ColorVariance, 0, 1);
                (double h, double s, double l, double _) = RgbToHsl(color);
                double sMin = Math.Max(0, s - (variance * 0.5));
                double sMax = Math.Min(sMin + variance, 1);
                double vMin = Math.Max(0, l - (variance * 0.5));
                double vMax = Math.Min(vMin + variance, 1);
                double sat = Rnd(sMin, sMax);
                double val = Rnd(vMin, vMax);
                color = HslToRgb(h, sat, val, color.A);
            }
            Sprite sprite = layer.CreateSprite(path, options.Origin, new Vector2(0, 0));
            if (options.Feather)
            {
                if (spriteRotation != 0)
                {
                    double rotationStart = Rnd(-spriteRotation, spriteRotation);
                    double rotationEnd = Rnd(-spriteRotation, spriteRotation);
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
            sprite.StartLoopGroup(startTime, loopCount);
            sprite.Fade(OsbEasing.Out, 0, loopDuration * 0.2, 0, color.A);
            sprite.Fade(OsbEasing.In, loopDuration * 0.8, loopDuration, color.A, 0);
            sprite.Move(options.Easing, 0, loopDuration, startPosition, endPosition);
            sprite.EndGroup();
        }
    }

    /// <summary>Authors the 2D phyllotaxis (golden-spiral) feather swirls.</summary>
    public static void AuthorPhyllotaxis(Generator generator)
    {
        SeedRng(2);
        Layer layer = generator.GetLayer("phyllotaxis", OsbLayer.Background);
        double startTime = 262704;
        double endTime = 291795;
        Sprite bg = layer.CreateSprite("sb/pixel.png", OsbOrigin.Centre, new Vector2(320, 240));
        bg.ScaleVec(startTime, new Vector2(Width, Height));
        bg.Fade(startTime, startTime + 150, 0, 1);
        bg.Fade(endTime, endTime + 1500, 1, 0);
        Sprite overlay = layer.CreateSprite(
            "sb/highlight.png",
            OsbOrigin.Centre,
            new Vector2(320, 240)
        );
        overlay.Scale(startTime, 0.6);
        overlay.Color(startTime, new Color4(233 / 255.0, 233 / 255.0, 233 / 255.0, 1));
        overlay.Fade(startTime, startTime + 1500, 0, 1);
        overlay.Fade(endTime, endTime + 50, 1, 0);
        double duration = endTime - startTime;
        double smoothness = 5000;
        for (int amount = 0; amount < 15; amount++)
        {
            double start = startTime + Ri(0, Math.Floor(duration / 6));
            double end = endTime - Ri(0, Math.Floor(duration / 6));
            int count = Ri(40, 70);
            double angle = Rnd(-5.0, 6.0);
            int spacing = Ri(5, 20);
            double centerX = Ri(100, 600);
            double centerY = Ri(50, 430);
            List<List<(double Time, double X, double Y)>> points = new(count);
            for (int index = 0; index < count; index++)
            {
                points.Add([]);
            }
            bool oppositeAngle = angle <= 0;
            double angleStep = 0.000001;
            for (int index = 0; index < count; index++)
            {
                double radius = spacing * Math.Sqrt(index);
                for (double t = start; t < end; t += smoothness)
                {
                    double theta = index * (Deg(angle) + (angleStep * (start - t)));
                    double actual = oppositeAngle ? -theta : theta;
                    points[index]
                        .Add(
                            (
                                t,
                                (radius * Math.Cos(actual)) + centerX,
                                (radius * Math.Sin(actual)) + centerY
                            )
                        );
                }
            }
            for (int index = 0; index < count; index++)
            {
                Sprite sprite = layer.CreateSprite(
                    $"sb/feather/feather{Ri(2, 4)}.png",
                    OsbOrigin.Centre,
                    new Vector2(0, 0)
                );
                double timePerSprite = 10;
                sprite.Fade(start + (timePerSprite * index) - 200, start + (timePerSprite * index), 0, 1);
                sprite.Fade(end - (timePerSprite * index) - 200, end - (timePerSprite * index), 1, 0);
                List<(double Time, double X, double Y)> frames = points[index];
                for (int frame = 0; frame < frames.Count - 1; frame++)
                {
                    (double aTime, double aX, double aY) = frames[frame];
                    (double bTime, double bX, double bY) = frames[frame + 1];
                    sprite.Move(
                        aTime,
                        bTime,
                        new Vector2(aX, aY),
                        new Vector2(bX, bY)
                    );
                }
                double scaleMultiplier = Rnd(0.1, 1);
                double realScaling = Rnd(0.03, 0.3);
                sprite.Scale(
                    start + (timePerSprite * index),
                    start + (timePerSprite * index) + 200,
                    0.03 * scaleMultiplier,
                    realScaling * scaleMultiplier
                );
                double rotationAngle = Rnd(0, 360);
                sprite.Rotate(start, end, Deg(rotationAngle), Deg(rotationAngle));
                double black = Rnd(0, 0.25);
                sprite.Color(index, new Color4(black, black, black, 1));
            }
        }
    }
}
