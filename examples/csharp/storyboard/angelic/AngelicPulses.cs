// Full-screen additive pixel pulses for the Angelic Layer pipeline.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using CoreMath = tochiRes.osbTK.Client.Core.Math;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Layer2d = tochiRes.osbTK.Client.Runtime.Layer2d;
using Sprite2d = tochiRes.osbTK.Client.Runtime.Sprite2d;
using StoryboardField = tochiRes.osbTK.Client.Core.StoryboardField;

namespace OsbExamples.Storyboard.Angelic;

internal static class AngelicPulses
{
    public static void AddPulses(Generator generator)
    {
        // ## Pulse builders

        generator.Seed(0);
        Color4 antiqueWhite = Color4.FromRgba8(250, 235, 215);
        Layer2d pulsesLayer = generator.GetLayer2d("pulses", OsbLayer.Overlay);
        Layer2d foreground = generator.GetLayer2d("pulses foreground", OsbLayer.Foreground);
        Vector2 scale = new(StoryboardField.WidthWidescreen, StoryboardField.Height);

        // A full-screen flash on each hit time that fades out.
        void PulseOut(
            Layer2d layer,
            double[] hits,
            double fadeTime,
            double fade,
            Color4 color,
            bool additive = true
        )

        {
            foreach (double hit in hits)
            {
                Sprite2d sprite = layer.CreateSprite("sb/pixel.png", OsbOrigin.Centre);
                sprite.Move(0, new Vector2(320, 240));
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

        // A full-screen glow that fades in and ends on each hit time.
        void PulseIn(
            Layer2d layer,
            double[] hits,
            double fadeTime,
            double fade,
            Color4 color,
            bool additive = true
        )

        {
            foreach (double hit in hits)
            {
                Sprite2d sprite = layer.CreateSprite("sb/pixel.png", OsbOrigin.Centre);
                sprite.Move(0, new Vector2(320, 240));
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

        // ## Pulse schedule

        int beatDuration = (int)CoreMath.Floor(generator.BeatDurationAt(204522));

        PulseOut(
            pulsesLayer,
            [73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795],
            1000,
            0.35,
            antiqueWhite
        );

        PulseIn(pulsesLayer, [117249], 500, 0.35, antiqueWhite);
        PulseOut(pulsesLayer, [117249], 3000, 0.35, antiqueWhite);
        PulseOut(pulsesLayer, [175431], 5000, 0.15, antiqueWhite);
        PulseOut(pulsesLayer, [189976], 5000, 0.05, antiqueWhite);
        PulseIn(foreground, [59067], beatDuration * 4, 1, Color4.White, false);
        PulseOut(foreground, [59067], beatDuration * 4, 0.35, antiqueWhite);
        PulseIn(foreground, [204522], beatDuration * 4, 1, Color4.White, false);
        PulseOut(foreground, [204522], beatDuration * 3, 1, Color4.White, false);
        PulseOut(pulsesLayer, [204522], beatDuration * 3, 0.35, antiqueWhite);
    }
}
