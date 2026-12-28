// Floating credit lines rendered through the runtime generator layer text API.
//
// Each line is a text node whose letters are animated independently on the
// beat, replacing the source effect's manual glyph lookup and sprites.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using CoreMath = tochiRes.osbTK.Client.Core.Math;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer2d = tochiRes.osbTK.Client.Runtime.Layer2d;
using Node2dRuntime = tochiRes.osbTK.Client.Runtime.Node2d;
using Node2dModel = tochiRes.osbTK.Model.Node2d;

namespace OsbExamples.Storyboard.Angelic;

internal static class AngelicLyrics
{
    public static void AddLyrics(Generator generator)
    {
        // ## Text lines

        Layer2d layer = generator.GetLayer2d("lyrics", OsbLayer.Background);
        double sectionStart = 117249;
        double sectionEnd = 204522;
        int lyricsBeat = (int)CoreMath.Floor(generator.BeatDurationAt(168158));
        (string Text, double Y)[] lines =
        [
            ("beatmap : lince cosmico", 200),
            ("storyboard : tochiii", 260),
            ("hitsounds : ttmnzk", 320),
        ];

        List<double> pulseTimes =
        [
            160886,
            162022,
            162476,
            162704,
            164522,
            166340,
            167476,
        ];

        for (double time = 168158; time < 174295; time += lyricsBeat)
        {
            pulseTimes.Add(time);
        }

        foreach ((string text, double y) in lines)
        {
            Node2dRuntime node = layer.CreateText(
                text,
                new Vector2(320, y),
                TextUnit.Letter,
                new TextStyle { Size = 20 },
                new Layer2dTextCreateOptions
                {
                    Anchor = OsbOrigin.Centre,
                    Directory = "sb/lyrics",
                }
            );

            node.Fade(sectionStart, sectionStart + 100, 0, 1);
            node.Fade(sectionEnd - 100, sectionEnd, 1, 0);

            node.Move(
                OsbEasing.OutSine,
                sectionStart,
                sectionStart + 600,
                new Vector2(340, y + 20),
                new Vector2(320, y)
            );

            int letterCount = ExampleHelpers.AsModel<Node2dModel>(node.Value).Children?.Count ?? 0;
            for (int index = 0; index < letterCount; index++)
            {
                Node2dRuntime letter = node.GetChild(index);
                foreach (double baseTime in pulseTimes)
                {
                    letter.Scale(OsbEasing.OutExpo, baseTime + 13, baseTime + 143, 2.5, 1);
                }
            }
        }
    }
}
