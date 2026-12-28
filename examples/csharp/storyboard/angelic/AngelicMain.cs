// Live 2D main effect for the Angelic Layer pipeline: background swaps,
// flares, god rays, smoke and the vignette.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using CoreMath = tochiRes.osbTK.Client.Core.Math;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer2d = tochiRes.osbTK.Client.Runtime.Layer2d;
using Sprite2d = tochiRes.osbTK.Client.Runtime.Sprite2d;
using StoryboardField = tochiRes.osbTK.Client.Core.StoryboardField;

namespace OsbExamples.Storyboard.Angelic;

internal static class AngelicMain
{
    public static void AddMain(Generator generator)
    {
        // ## Setup

        generator.Seed(0);
        Layer2d Layer(string name, OsbLayer osbLayer) => generator.GetLayer2d(name, osbLayer);

        Layer2d mainLayer = Layer("main", OsbLayer.Background);
        Sprite2d centered = mainLayer.CreateSprite("centered.jpg", OsbOrigin.Centre);
        centered.Move(0, new Vector2(320, 240));
        centered.Fade(0, 0);

        // Section times in milliseconds: the intro, the kiai sections and the outro.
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

        // ## Builders

        void Background(double start, double end, double opacity = 1, bool fadeOut = true)
        {
            Sprite2d sprite = Layer("bg", OsbLayer.Background)
                .CreateSprite("sb/bg.jpg", OsbOrigin.Centre);

            sprite.Move(0, new Vector2(320, 240));
            double scale = StoryboardField.Height / 1080;
            double realFadeTime = fadeOut ? fadeTime : 0;
            sprite.Fade(start, opacity);
            sprite.Fade(end, end + realFadeTime, opacity, 0);
            sprite.Scale(start, scale);
        }

        // The character art, anchored at the bottom. The intro copy sits on a background layer so
        // the flare draws over it.
        void Girl(
            double start,
            double end,
            double opacity = 1,
            double fadeIn = 0,
            string layerName = "girl",
            bool fadeOut = true
        )

        {
            Sprite2d sprite = Layer(
                    layerName,
                    layerName == "girl" ? OsbLayer.Foreground : OsbLayer.Background
                )
                .CreateSprite("sb/girl_faded.png", OsbOrigin.BottomCentre);

            sprite.Move(0, new Vector2(0, 0));
            double scale = (StoryboardField.Height / 901) * 0.88;
            double realFadeTime = fadeOut ? fadeTime : 0;
            sprite.Fade(start, start + fadeIn, 0, opacity);
            sprite.Fade(end, end + realFadeTime, opacity, 0);
            sprite.Scale(start, scale);
            sprite.Move(start, new Vector2(350, 480));
        }

        // ## Flares and smoke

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
            Sprite2d sprite = Layer("flare center", OsbLayer.Foreground)
                .CreateSprite("sb/flare1.jpg", OsbOrigin.Centre);

            sprite.Move(0, new Vector2(0, 0));
            double realFadeTime = fadeOut ? fadeTime : 0;
            sprite.Additive(start, end + realFadeTime);
            sprite.Rotate(start, end, 0, CoreMath.TWO_PI);
            if (flicker)
            {
                int timeStep = (int)generator.BeatDurationAt(start);
                double flickerEnd = end - fadeTime > 319295 ? 319295 : end - fadeTime;
                for (double time = start; time < flickerEnd; time += timeStep)
                {
                    sprite.Fade(time, time + timeStep, opacity, opacity / flickerIntensity);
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

        // A flare that pulses once per beat: a loop group repeats one fade for the length of the
        // window.
        void LightFlareHighlight(double start, double end)
        {
            const double opacity = 0.8;
            double length = end - start;
            double beatDuration = generator.BeatDurationAt(start);
            double loopCount = CoreMath.Max(1, CoreMath.Floor(length / beatDuration));

            Sprite2d sprite = Layer("flare highlight", OsbLayer.Overlay)
                .CreateSprite("sb/flare2.jpg", OsbOrigin.Centre);

            sprite.Move(0, new Vector2(0, 0));
            sprite.Additive(start, end);

            sprite.StartLoopGroup(
                new Node2dLoopOptions { Count = loopCount, StartTime = start }
            );

            sprite.Fade(0, beatDuration, opacity, opacity * 0.4);
            sprite.EndGroup();
            sprite.Scale(start, 1.5);
            sprite.Move(start, new Vector2(320, 450));
        }

        // Smoke clouds: each gets a random texture, size, opacity, height and drift across the
        // screen, starting in the first half of the window.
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

            Layer2d target = Layer(
                layerName,
                layerName == "smoke top" ? OsbLayer.Overlay : OsbLayer.Background
            );

            for (int index = 0; index < cloudCount; index++)
            {
                double randomFade = generator.Random(0.05, 0.2) * opacity;
                double randomizeScale = generator.Random(0.8, 1.5);

                long randomStartTime = generator
                    .RandomInt((int)start, (int)(start + CoreMath.Floor(duration / 2)))
                    .Value;

                long randomEndTime = generator
                    .RandomInt(
                        (int)(randomStartTime + 10000),
                        (int)(
                            randomStartTime
                            + 10000
                            + CoreMath.Floor((double)duration / divider)
                        )
                    )
                    .Value;

                Sprite2d sprite = target.CreateSprite(
                    $"sb/smoke/s{generator.RandomInt(0, 8).Value}.png",
                    OsbOrigin.Centre
                );

                sprite.Move(0, new Vector2(0, 0));
                sprite.Additive(randomStartTime, randomEndTime);
                sprite.Color(randomStartTime, new Color4(0.5266665, 0.8390663, 1, 1));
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

                double y = generator.RandomInt(300, 500).Value;
                double startX = generator.RandomInt(-107, 747).Value;
                double endX = generator.RandomInt(-107, 747).Value;

                sprite.Move(
                    randomStartTime,
                    randomEndTime,
                    new Vector2(startX, y),
                    new Vector2(endX, y)
                );
            }
        }

        // Darkened screen edges, stretched to the widescreen playfield.
        void Vignette(double start, double end, double fadeInTime, double fadeOutTime)
        {
            Sprite2d sprite = Layer("vignette", OsbLayer.Overlay)
                .CreateSprite("sb/vignette.png", OsbOrigin.Centre);

            sprite.Move(0, new Vector2(320, 240));
            sprite.Fade(start, start + fadeInTime, 0, vignetteOpacity);
            sprite.Fade(end - fadeOutTime, end, vignetteOpacity, 0);

            sprite.ScaleVec(
                start,
                new Vector2(StoryboardField.WidthWidescreen / 1920, StoryboardField.Height / 1080)
            );
        }

        // Light rays hanging from the top edge, swinging side to side in a loop.
        void GodRays(double start, double end, string layerName)
        {
            const int lightCount = 4;
            double length = end - start;
            double duration = generator.RandomInt(8000, 16000).Value;
            for (int index = 0; index < lightCount; index++)
            {
                double posX = CoreMath.Floor(godraysWidth / lightCount);

                double posXOffset = CoreMath.Abs(
                    StoryboardField.WidthWidescreen - godraysWidth
                ) / 2;

                double rotationStart = CoreMath.Radians(
                    90 + generator.RandomInt(-godraysAngle, godraysAngle).Value
                );

                double rotationEnd = CoreMath.Radians(
                    90 + generator.RandomInt(-godraysAngle * 2, godraysAngle).Value
                );

                Sprite2d sprite = Layer(layerName, OsbLayer.Foreground)
                    .CreateSprite("sb/godray.png", OsbOrigin.CentreLeft);

                sprite.Move(0, new Vector2(posXOffset + (posX * index), -50));
                sprite.ScaleVec(start, new Vector2(0.5 * 1.5, 1 * 1.5));
                sprite.Additive(start, end);
                sprite.Fade(start, start + fadeTime, 0, 0.35);
                sprite.Fade(end - fadeTime, end, 0.35, 0);
                sprite.Color(start, Color4.White);

                sprite.StartLoopGroup(
                    new Node2dLoopOptions
                    {
                        Count = CoreMath.Floor(length / duration),
                        StartTime = start,
                    }
                );

                sprite.Rotate(OsbEasing.InOutSine, 0, duration / 2, rotationStart, rotationEnd);

                sprite.Rotate(
                    OsbEasing.InOutSine,
                    duration / 2,
                    duration,
                    rotationEnd,
                    rotationStart
                );

                sprite.EndGroup();
            }
        }

        // ## Render calls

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
        int beatDuration = (int)generator.BeatDurationAt(204522);
        Vignette(kiaiStart, kiaiEnd2, beatDuration * 3, fadeTime);
        Vignette(outroStart, outroEnd, beatDuration * 2, fadeTime);
    }
}
