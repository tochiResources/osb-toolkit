// Intro trademark card and its orbiting particles for the Angelic Layer
// pipeline.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using CoreMath = tochiRes.osbTK.Client.Core.Math;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer2d = tochiRes.osbTK.Client.Runtime.Layer2d;
using Sprite2d = tochiRes.osbTK.Client.Runtime.Sprite2d;
using StoryboardField = tochiRes.osbTK.Client.Core.StoryboardField;

namespace OsbExamples.Storyboard.Angelic;

internal static class AngelicTrademark
{
    public static void AddTrademark(Generator generator)
    {
        // ## Trademark card

        generator.Seed(0);
        Layer2d layer = generator.GetLayer2d("trademark", OsbLayer.Background);
        double startTime = 0;
        const double logoWidth = 258;
        const double logoHeight = 120;
        Sprite2d bg = layer.CreateSprite("sb/trademark/p.png", OsbOrigin.Centre);
        bg.Move(0, new Vector2(320, 240));
        Sprite2d logo = layer.CreateSprite("sb/trademark/tochi.png", OsbOrigin.Centre);
        logo.Move(0, new Vector2(0, 0));

        // The logo, a shadow copy behind it and two masks that wipe across it.
        Sprite2d logo2 = layer.CreateSprite("sb/trademark/tochi2.png", OsbOrigin.Centre);
        logo2.Move(0, new Vector2(0, 0));
        Sprite2d mask = layer.CreateSprite("sb/trademark/p.png", OsbOrigin.Centre);
        mask.Move(0, new Vector2(0, 0));
        Sprite2d mask2 = layer.CreateSprite("sb/trademark/p.png", OsbOrigin.Centre);
        mask2.Move(0, new Vector2(0, 0));

        generator
            .GetLayer("trademark", OsbLayer.Background)
            .CreateSample("sb/trademark/voicetag2.ogg", startTime - 10000, 90);

        bg.ScaleVec(
            startTime - 10000,
            new Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height)
        );

        bg.Fade(startTime - 10000, startTime - 9000, 0, 1);
        bg.Fade(startTime - 800, startTime, 1, 0);
        Vector2 position = new(320, 240);
        logo2.Move(startTime - 7200, position);
        logo2.Color(startTime - 7200, Color4.Black);
        logo2.Scale(OsbEasing.OutSine, startTime - 7200, startTime - 6300, 0.4, 0.5);
        logo2.Fade(startTime - 7200, startTime - 6800, 0, 0.4);
        logo2.Fade(startTime - 7200, startTime - 6300, 0.4, 0);
        logo.Move(startTime - 7200, position);
        logo.Scale(OsbEasing.OutBack, startTime - 7200, startTime - 6300, 0.6, 0.5);
        logo.Fade(startTime - 7200, startTime - 6300, 0, 1);
        logo.Fade(startTime - 1300, startTime - 800, 1, 0);

        // ## Orbiting particles

        double sTime = startTime - 9000;
        double stop = startTime - 7200;

        // Particles fly in from outside the screen, gather around the logo, then burst outward when
        // it appears.
        Layer2d particleLayer = generator.GetLayer2d("trademark particles", OsbLayer.Background);
        for (int index = 0; index < 50; index++)
        {
            Sprite2d sprite = particleLayer.CreateSprite("sb/trademark/c.png", OsbOrigin.Centre);
            sprite.Move(0, new Vector2(0, 0));
            double radiusStart = generator.RandomInt(600, 854).Value;
            double radiusEnd = generator.RandomInt(200, 400).Value;
            double angle = generator.Random(0, CoreMath.TWO_PI);

            Vector2 startPos = new(
                320 + (CoreMath.Cos(angle) * radiusStart),
                240 + (CoreMath.Sin(angle) * radiusStart)
            );

            Vector2 center = new(
                320 + CoreMath.Cos(angle),
                240 + CoreMath.Sin(angle)
            );

            Vector2 endPos = new(
                320 + (CoreMath.Cos(angle) * radiusEnd),
                240 + (CoreMath.Sin(angle) * radiusEnd)
            );

            double fade = generator.Random(0.2, 1);
            double scale = generator.Random(0.1, 0.5);
            double delay = generator.RandomInt(0, 2000).Value;
            sprite.Scale(sTime - 1000, scale);

            sprite.Scale(
                sTime + delay,
                stop,
                scale,
                scale * generator.Random(1.5, 4)
            );

            sprite.Scale(stop, scale);
            sprite.Color(sTime - 1000, Color4.Black);
            sprite.Move(OsbEasing.OutSine, sTime - 1000, sTime + delay, startPos, center);
            sprite.Move(OsbEasing.OutElastic, stop, stop + 2000, center, endPos);
            sprite.Fade(sTime - generator.RandomInt(500, 1000).Value, sTime, 0, fade);
            sprite.Fade(startTime - 1300, startTime - 800, fade, 0);
            mask.Rotate(stop + 1400, CoreMath.Radians(20));
            mask.ScaleVec(stop + 1400, new Vector2(30, (logoHeight * 0.5) + 30));

            mask.Move(
                OsbEasing.InOutExpo,
                stop + 1400,
                stop + 2900,
                new Vector2(320 + (logoWidth / 2.7), 235),
                new Vector2(320 - (logoWidth / 2.7), 235)
            );

            mask2.Rotate(stop + 2500, CoreMath.Radians(100));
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
}
