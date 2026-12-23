// Beatmap-driven section highlight sliders.
//
// Mirrors the Storybrew HitObjectHighlight effect: one spotlight sprite per
// section is animated through the positions of the hit objects inside that
// section, with stack offsets and slider segments sampled at beat divisor 16.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using BeatmapRuntime = tochiRes.osbTK.Client.Runtime.Beatmap;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer2d = tochiRes.osbTK.Client.Runtime.Layer2d;
using Sprite2d = tochiRes.osbTK.Client.Runtime.Sprite2d;

namespace OsbExamples.Storyboard.Angelic;

internal static class AngelicHitobjectHighlight
{
    public static void AddHitobjectHighlight(Generator generator, List<HitObject> hitObjects)
    {
        generator.Seed(0);
        BeatmapRuntime beatmap = generator.GetBeatmap("Astral Voyager");
        Layer2d layer = generator.GetLayer2d("spotlights highlight", OsbLayer.Foreground);

        // ## Highlight sections

        (int Start, int End)[] sections =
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

        foreach ((int startTime, int endTime) in sections)
        {
            Sprite2d sprite = layer.CreateSprite("sb/spotlight.png", OsbOrigin.Centre);
            sprite.Move(0, new Vector2(0, 0));

            sprite.Scale(startTime, 3);
            sprite.Fade(startTime, startTime + 200, 0, 0.9);
            sprite.Fade(endTime, endTime + 200, 0.9, 0);
            sprite.Color(startTime, Color4.Black);

            SortedDictionary<double, Vector2> positions = new();
            for (int hitIndex = 0; hitIndex < hitObjects.Count; hitIndex++)
            {
                HitObject hit = hitObjects[hitIndex];
                if (startTime != 0 || endTime != 0)
                {
                    if (hit.StartTime < startTime - 5 || endTime - 5 <= hit.StartTime)
                    {
                        continue;
                    }
                }

                Vector2 offset = hit.StackOffset ?? new Vector2(0, 0);
                Vector2 PositionAt(double time)
                {
                    Vector2 position = beatmap.HitObjectPositionAt(hitIndex, time);
                    return new Vector2(position.X + offset.X, position.Y + offset.Y);
                }

                if (hit.Kind == HitObjectKind.Slider)
                {
                    double timestep = generator.BeatDurationAt(hit.StartTime) / 16;
                    double time = hit.StartTime;
                    for (;;)
                    {
                        double segmentEnd = time + timestep;
                        bool complete = hit.EndTime - segmentEnd < 5;
                        if (complete)
                        {
                            segmentEnd = hit.EndTime;
                        }
                        positions[time] = PositionAt(segmentEnd);
                        if (complete)
                        {
                            break;
                        }
                        time += timestep;
                    }
                }
                else
                {
                    positions[hit.StartTime] = PositionAt(hit.StartTime);
                }
            }

            List<KeyValuePair<double, Vector2>> keys = positions.ToList();
            for (int index = 0; index < keys.Count - 1; index++)
            {
                (double ta, Vector2 pa) = keys[index];
                (double tb, Vector2 pb) = keys[index + 1];
                sprite.Move(ta, tb, pa, pb);
            }
        }
    }
}
