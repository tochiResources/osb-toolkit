// Hit-object follow spotlights and section highlight sliders.

using tochiRes.osbTK.Model;

using static OsbExamples.Shared.Angelic.AngelicCore;

using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer = tochiRes.osbTK.Client.Runtime.Layer;
using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;

namespace OsbExamples.Shared.Angelic;

public static class AngelicBeatmapEffects
{
    /// <summary>Authors the hit-object follow spotlights and section highlight sliders.</summary>
    public static void AuthorBeatmapEffects(Generator generator, List<HitObject> hitObjects)
    {
        Layer MakeSpotlight(string layerName, OsbLayer osbLayer)
        {
            SeedRng(0);
            return generator.GetLayer(layerName, osbLayer);
        }

        Vector2 SliderPositionAt(HitObject hit, double time)
        {
            double duration = Math.Max(1, hit.EndTime - hit.StartTime);
            double t = Clamp((time - hit.StartTime) / duration, 0, 1);
            return new Vector2(
                Lerp(hit.X, hit.EndPosition.X, t),
                Lerp(hit.Y, hit.EndPosition.Y, t)
            );
        }

        // HitobjectFollow
        {
            Layer layer = MakeSpotlight("spotlights follow", OsbLayer.Background);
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
                    string path;
                    if (paths is not null)
                    {
                        path = paths[Ri(0, paths.Length)];
                    }
                    else
                    {
                        path = ("sb/spotlight" + Ri(0, 3) + ".png").Replace(
                            "0",
                            "",
                            StringComparison.Ordinal
                        );
                    }
                    Sprite sprite = layer.CreateSprite(
                        path,
                        OsbOrigin.Centre,
                        new Vector2(hit.X, hit.Y)
                    );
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
                        sprite.Color(hit.StartTime, ColorBlack);
                    }
                    sprite.Rotate(hit.StartTime, Deg(Rnd(-70, 70)));
                    if (hit.Kind == HitObjectKind.Slider)
                    {
                        double timestep = Beat / 8;
                        double time = hit.StartTime;
                        for (;;)
                        {
                            double segmentEnd = time + timestep;
                            bool complete = hit.EndTime - segmentEnd < 5;
                            if (complete)
                            {
                                segmentEnd = hit.EndTime;
                            }
                            Vector2 startPos = SliderPositionAt(hit, time);
                            Vector2 endPos = SliderPositionAt(hit, segmentEnd);
                            sprite.Move(time, segmentEnd, startPos, endPos);
                            if (complete)
                            {
                                break;
                            }
                            time += timestep;
                        }
                    }
                }
            }

            Follow(75431, 77022, 250);
            Follow(79976, 80772, 150);
            Follow(82704, 84181, 250);
            Follow(86795, 88045, 250);
            Follow(91795, 92590, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
            Follow(92704, 93499, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
            Follow(93613, 94408, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
            Follow(94522, 95317, 200, 0.8, 0.02, false);
            Follow(95431, 96795, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
            double offset = 14545;
            Follow(91795 + offset, 92590 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
            Follow(92704 + offset, 93499 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
            Follow(93613 + offset, 94408 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
            Follow(94522 + offset, 95317 + offset, 200, 0.8, 0.02, false);
            Follow(95431 + offset, 96795 + offset, 200, 0.8, 0.02, false, ["sb/spotlight.png"], 2);
            Follow(262704, 284522, 50, 0.8, 0.04, false, ["sb/spotlight.png"], 3, 150);
            Follow(
                284522,
                285885,
                200,
                0.8,
                0.02,
                false,
                ["sb/spotlight1.png", "sb/spotlight2.png"]
            );
            Follow(285885, 291795, 50, 0.8, 0.04, false, ["sb/spotlight.png"], 3, 150);
        }

        // HitObjectHighlight
        {
            Layer layer = MakeSpotlight("spotlights highlight", OsbLayer.Foreground);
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
                Sprite sprite = layer.CreateSprite(
                    "sb/spotlight.png",
                    OsbOrigin.Centre,
                    new Vector2(0, 0)
                );
                sprite.Scale(startTime, 3);
                sprite.Fade(startTime, startTime + 200, 0, 0.9);
                sprite.Fade(endTime, endTime + 200, 0.9, 0);
                sprite.Color(startTime, ColorBlack);
                SortedDictionary<double, Vector2> positions = new();
                Vector2 ValueAt(double time)
                {
                    if (positions.Count == 0)
                    {
                        return new Vector2(0, 0);
                    }
                    List<KeyValuePair<double, Vector2>> keys = positions.ToList();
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
                        Vector2 p0 = keys[index].Value;
                        double t1 = keys[index + 1].Key;
                        Vector2 p1 = keys[index + 1].Value;
                        if (time <= t1)
                        {
                            double t = t1 == t0 ? 0 : (time - t0) / (t1 - t0);
                            return new Vector2(
                                Lerp(p0.X, p1.X, t),
                                Lerp(p0.Y, p1.Y, t)
                            );
                        }
                    }
                    return keys[^1].Value;
                }
                foreach (HitObject hit in hitObjects)
                {
                    if (startTime != 0 || endTime != 0)
                    {
                        if (hit.StartTime < startTime - 5 || endTime - 5 <= hit.StartTime)
                        {
                            continue;
                        }
                    }
                    Vector2 offset = hit.StackOffset ?? new Vector2(0, 0);
                    if (hit.Kind == HitObjectKind.Slider)
                    {
                        double timestep = Beat / 16;
                        double time = hit.StartTime;
                        for (;;)
                        {
                            double segmentEnd = time + timestep;
                            bool complete = hit.EndTime - segmentEnd < 5;
                            if (complete)
                            {
                                segmentEnd = hit.EndTime;
                            }
                            positions[time] = ValueAt(time);
                            Vector2 end = SliderPositionAt(hit, segmentEnd);
                            positions[time] = new Vector2(end.X + offset.X, end.Y + offset.Y);
                            if (complete)
                            {
                                break;
                            }
                            time += timestep;
                        }
                    }
                    else
                    {
                        Vector2 pos = SliderPositionAt(hit, hit.StartTime);
                        positions[hit.StartTime] = new Vector2(
                            pos.X + offset.X,
                            pos.Y + offset.Y
                        );
                    }
                }
                List<KeyValuePair<double, Vector2>> keys = positions.ToList();
                for (int index = 0; index < keys.Count - 1; index++)
                {
                    double ta = keys[index].Key;
                    Vector2 pa = keys[index].Value;
                    double tb = keys[index + 1].Key;
                    Vector2 pb = keys[index + 1].Value;
                    sprite.Move(ta, tb, pa, pb);
                }
            }
        }
    }
}
