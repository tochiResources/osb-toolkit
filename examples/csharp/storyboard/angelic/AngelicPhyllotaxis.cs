// 2D phyllotaxis (golden-spiral) feather swirls for the Angelic Layer
// pipeline.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using CoreMath = tochiRes.osbTK.Client.Core.Math;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer2d = tochiRes.osbTK.Client.Runtime.Layer2d;
using Sprite2d = tochiRes.osbTK.Client.Runtime.Sprite2d;
using StoryboardField = tochiRes.osbTK.Client.Core.StoryboardField;

namespace OsbExamples.Storyboard.Angelic;

internal static class AngelicPhyllotaxis
{
    public static void AddPhyllotaxis(Generator generator)
    {
        // ## Backdrop

        generator.Seed(2);
        Layer2d layer = generator.GetLayer2d("phyllotaxis", OsbLayer.Background);
        double startTime = 262704;
        double endTime = 291795;
        Sprite2d bg = layer.CreateSprite("sb/pixel.png", OsbOrigin.Centre);
        bg.Move(0, new Vector2(320, 240));

        bg.ScaleVec(
            startTime,
            new Vector2(StoryboardField.WidthWidescreen, StoryboardField.Height)
        );

        bg.Fade(startTime, startTime + 150, 0, 1);
        bg.Fade(endTime, endTime + 1500, 1, 0);
        Sprite2d overlay = layer.CreateSprite("sb/highlight.png", OsbOrigin.Centre);
        overlay.Move(0, new Vector2(320, 240));
        overlay.Scale(startTime, 0.6);
        overlay.Color(startTime, Color4.FromRgba8(233, 233, 233));
        overlay.Fade(startTime, startTime + 1500, 0, 1);
        overlay.Fade(endTime, endTime + 50, 1, 0);

        // ## Feather spirals

        double duration = endTime - startTime;

        // Feather spirals: each spiral places its feathers like seeds in a sunflower (radius grows
        // with the square root of the index), turning slowly over time. The path is sampled every
        // `smoothness` ms.
        const double smoothness = 5000;
        for (int amount = 0; amount < 15; amount++)
        {
            double start =
                startTime
                + generator
                    .RandomInt(0, (int)CoreMath.Floor(duration / 6))
                    .Value;

            double end =
                endTime
                - generator
                    .RandomInt(0, (int)CoreMath.Floor(duration / 6))
                    .Value;

            int count = (int)generator.RandomInt(40, 70).Value;
            double angle = generator.Random(-5.0, 6.0);
            double angleRadians = CoreMath.Radians(angle);
            int spacing = (int)generator.RandomInt(5, 20).Value;
            double centerX = generator.RandomInt(100, 600).Value;
            double centerY = generator.RandomInt(50, 430).Value;

            List<(double Time, double X, double Y)>[] points = new List<(
                double Time,
                double X,
                double Y
            )>[count];

            for (int index = 0; index < count; index++)
            {
                points[index] = [];
            }

            bool oppositeAngle = angle <= 0;
            const double angleStep = 0.000001;
            for (int index = 0; index < count; index++)
            {
                double radius = spacing * CoreMath.Sqrt(index);
                for (double t = start; t < end; t += smoothness)
                {
                    double theta = index * (angleRadians + (angleStep * (start - t)));
                    double actual = oppositeAngle ? -theta : theta;

                    points[index]
                        .Add(
                            (
                                t,
                                (radius * CoreMath.Cos(actual)) + centerX,
                                (radius * CoreMath.Sin(actual)) + centerY
                            )
                        );
                }
            }

            for (int index = 0; index < count; index++)
            {
                Sprite2d sprite = layer.CreateSprite(
                    $"sb/feather/feather{generator.RandomInt(2, 4).Value}.png",
                    OsbOrigin.Centre
                );

                sprite.Move(0, new Vector2(0, 0));

                // Feathers appear one after another, 10 ms apart, and leave in reverse order.
                const int timePerSprite = 10;

                sprite.Fade(
                    start + (timePerSprite * index) - 200,
                    start + (timePerSprite * index),
                    0,
                    1
                );

                sprite.Fade(
                    end - (timePerSprite * index) - 200,
                    end - (timePerSprite * index),
                    1,
                    0
                );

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

                double scaleMultiplier = generator.Random(0.1, 1);
                double realScaling = generator.Random(0.03, 0.3);

                sprite.Scale(
                    start + (timePerSprite * index),
                    start + (timePerSprite * index) + 200,
                    0.03 * scaleMultiplier,
                    realScaling * scaleMultiplier
                );

                double rotationAngle = generator.Random(0, 360);
                double rotationRadians = CoreMath.Radians(rotationAngle);
                sprite.Rotate(start, end, rotationRadians, rotationRadians);
                double black = generator.Random(0, 0.25);
                sprite.Color(index, new Color4(black, black, black, 1));
            }
        }
    }
}
