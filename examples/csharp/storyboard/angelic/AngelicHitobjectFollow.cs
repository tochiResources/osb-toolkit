// Beatmap-driven spotlight sprites that follow hit objects and sliders.
//
// Mirrors the Storybrew HitobjectFollow effect: each time window turns the
// active hit objects into spotlight sprites that fade in/out, optionally
// rotate, and slide along slider paths sampled by the runtime generator.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using BeatmapRuntime = tochiRes.osbTK.Client.Runtime.Beatmap;
using CoreMath = tochiRes.osbTK.Client.Core.Math;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer2d = tochiRes.osbTK.Client.Runtime.Layer2d;
using Sprite2d = tochiRes.osbTK.Client.Runtime.Sprite2d;

namespace OsbExamples.Storyboard.Angelic;

internal static class AngelicHitobjectFollow
{
    public static void AddHitobjectFollow(Generator generator, List<HitObject> hitObjects)
    {
        generator.Seed(0);
        BeatmapRuntime beatmap = generator.GetBeatmap("Astral Voyager");
        Layer2d layer = generator.GetLayer2d("spotlights follow", OsbLayer.Background);

        void Follow(
            double startTime,
            double endTime,
            double fadeOutThreshold,
            double opacity = 0.8,
            double flicker = 0.1,
            bool useColor = false,
            string[]? paths = null,
            double fixedScale = 0,
            double fadeTime = 0
        )
        {
            for (int index = 0; index < hitObjects.Count; index++)
            {
                HitObject hit = hitObjects[index];
                if (hit.StartTime < startTime - 5 || endTime - 5 <= hit.StartTime)
                {
                    continue;
                }

                bool fadeOutDisabled = hit.EndTime < endTime - fadeOutThreshold;
                HitObject? next =
                    !fadeOutDisabled || index == hitObjects.Count - 1
                        ? null
                        : hitObjects[index + 1];
                double realEnd =
                    next is not null
                        ? next.StartTime
                        : hit.EndTime + (fadeTime > 0 ? fadeTime : 500);

                string path = paths is not null
                    ? paths[(int)generator.RandomInt(0, paths.Length).Value]
                    : $"sb/spotlight{generator.RandomInt(0, 3).Value}.png".Replace(
                        "0",
                        "",
                        StringComparison.Ordinal
                    );
                Sprite2d sprite = layer.CreateSprite(path, OsbOrigin.Centre);
                sprite.Move(0, new Vector2(hit.X, hit.Y));

                sprite.Scale(
                    hit.StartTime,
                    fixedScale > 0
                        ? fixedScale
                        : path.EndsWith("spotlight.png", StringComparison.Ordinal)
                            ? 4
                            : 2
                );
                sprite.Fade(
                    OsbEasing.InSine,
                    hit.StartTime,
                    realEnd,
                    opacity,
                    fadeOutDisabled ? opacity + flicker : 0
                );

                if (useColor)
                {
                    sprite.Additive(hit.StartTime, realEnd);
                    sprite.Color(hit.StartTime, hit.Color);
                }
                else
                {
                    sprite.Color(hit.StartTime, Color4.Black);
                }

                sprite.Rotate(
                    hit.StartTime,
                    CoreMath.Radians(generator.Random(-70, 70))
                );

                if (hit.Kind == HitObjectKind.Slider)
                {
                    double timestep = generator.BeatDurationAt(hit.StartTime) / 8;
                    double time = hit.StartTime;
                    for (;;)
                    {
                        double segmentEnd = time + timestep;
                        bool complete = hit.EndTime - segmentEnd < 5;
                        if (complete)
                        {
                            segmentEnd = hit.EndTime;
                        }
                        sprite.Move(
                            time,
                            segmentEnd,
                            beatmap.HitObjectPositionAt(index, time),
                            beatmap.HitObjectPositionAt(index, segmentEnd)
                        );
                        if (complete)
                        {
                            break;
                        }
                        time += timestep;
                    }
                }
            }
        }

        // ## Follow windows

        // Short intro/break flashes.
        Follow(75431, 77022, 250);
        Follow(79976, 80772, 150);
        Follow(82704, 84181, 250);
        Follow(86795, 88045, 250);

        // First highlight phrase and its shifted repeat.
        Follow(91795, 92590, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
        Follow(92704, 93499, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
        Follow(93613, 94408, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
        Follow(94522, 95317, 200, 0.8, 0.02, false);
        Follow(95431, 96795, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);

        const double offset = 14545;
        Follow(91795 + offset, 92590 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
        Follow(92704 + offset, 93499 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
        Follow(93613 + offset, 94408 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
        Follow(94522 + offset, 95317 + offset, 200, 0.8, 0.02, false);
        Follow(95431 + offset, 96795 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);

        // Post-kiai passage and outro.
        Follow(262704, 284522, 50, 0.8, 0.04, false, ["sb/spotlight.png"], 3, 150);
        Follow(284522, 285885, 200, 0.8, 0.02, false, ["sb/spotlight1.png", "sb/spotlight2.png"]);
        Follow(285885, 291795, 50, 0.8, 0.04, false, ["sb/spotlight.png"], 3, 150);
    }
}
