// Typed Animation and Sample handles: helpers, metadata and class guards.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Animation = tochiRes.osbTK.Client.Runtime.Animation;
using Sample = tochiRes.osbTK.Client.Runtime.Sample;
using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;

using OsbExamples;

namespace OsbExamples.Runtime;

public static class AnimationsAndSamples
{
    public static void Main()
    {
        Storyboarding.CreateStoryboard(
            new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
            sb =>
            {
                tochiRes.osbTK.Client.Runtime.Layer foreground = sb.GetLayer("Foreground");

                // An animation is a sprite that cycles through numbered frame files (`frame0.png`,
                // `frame1.png`, ...).
                Animation animation = foreground.CreateAnimation(
                    "sb/frame.png",
                    4,
                    50,
                    OsbLoopType.LoopForever,
                    OsbOrigin.Centre,
                    new Vector2(100, 100)
                );

                // Query the animation: when it ends, which frame and texture show at a time, and
                // its loop length.
                double animationEnd = animation.EndTime();
                FrameIndexResult animationFrame = animation.FrameAt(100);
                AnimationInfo animationInfo = animation.Info();
                double loopDuration = animation.LoopDuration();
                string texturePath = animation.TexturePathAt(100);

                // A sample plays an audio file at a time and volume.
                Sample sample = foreground.CreateSample("audio/hit.wav", 500, 80);
                SampleInfo sampleInfo = sample.Info();
                sample.SetExclude(false);

                string sampleLine = sample.WriteOsb(
                    new SampleWriteOsbOptions
                    {
                        ExportSettings = new ExportSettings(numberPrecision: 2),
                    }
                );

                Sample sample2 = sample.Create("audio/hit.wav", 750, 70, "Foreground");

                // Class guards tell the runtime client types apart; an animation is also a sprite.
                bool[] guards =
                [
                    Animation.InstanceOf(animation),
                    Sample.InstanceOf(sample),
                    Sprite.InstanceOf(animation),
                    Sample.InstanceOf(sample2),
                ];

                ExampleHelpers.Print(
                    new
                    {
                        animation = new
                        {
                            end = animationEnd,
                            frame = animationFrame.Frame,
                            info = animationInfo.Name,
                            loopDuration,
                            texturePath,
                        },

                        sample = new { info = sampleInfo.Path, line = sampleLine },
                        guards,
                    }
                );
            }
        );
    }
}
