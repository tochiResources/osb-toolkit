// Typed Animation and Sample handles: helpers, metadata and class guards.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Animation = tochiRes.osbTK.Client.Runtime.Animation;
using Sample = tochiRes.osbTK.Client.Runtime.Sample;
using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class AnimationsAndSamples
{
    public static void Main()
    {
        Storyboarding.CreateStoryboard(
            new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
            runtime =>
            {
                tochiRes.osbTK.Client.Runtime.Layer foreground = runtime.Layer(OsbLayer.Foreground);

                Animation animation = foreground.CreateAnimation(
                    "sb/frame.png",
                    4,
                    50,
                    OsbLoopType.LoopForever,
                    OsbOrigin.Centre,
                    new Vector2(100, 100)
                );
                double animationEnd = animation.EndTime();
                FrameIndexResult animationFrame = animation.FrameAt(100);
                SpriteInfo animationInfo = animation.Info();
                double loopDuration = animation.LoopDuration();
                string texturePath = animation.TexturePathAt(100);

                Sample sample = foreground.CreateSample("audio/hit.wav", 500, 80);
                SampleInfo sampleInfo = sample.Info();
                sample.SetExclude(false);
                string sampleLine = sample.WriteOsb(
                    new SampleWriteOsbOptions
                    {
                        ExportSettings = new ExportSettingsInput(numberPrecision: 2),
                    }
                );
                Sample sample2 = sample.Create("audio/hit.wav", 750, 70, "Foreground");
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
