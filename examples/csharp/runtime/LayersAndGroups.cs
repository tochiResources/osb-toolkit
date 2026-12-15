// Layer listings, depth/index controls, flush/discard and nested groups.

using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Group = tochiRes.osbTK.Client.Runtime.Group;
using Layer = tochiRes.osbTK.Client.Runtime.Layer;
using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class LayersAndGroups
{
    public static void Main()
    {
        Storyboarding.CreateStoryboard(
            new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
            runtime =>
            {
                Layer foreground = runtime.Layer(OsbLayer.Foreground);
                Sprite sprite = foreground.CreateSprite(
                    "sb/dot.png",
                    OsbOrigin.Centre,
                    new Vector2(320, 240)
                );
                SpriteInfo spriteInfo = sprite.Info();
                tochiRes.osbTK.Client.Runtime.Animation animation = foreground.CreateAnimation(
                    "sb/frame.png",
                    4,
                    50,
                    OsbLoopType.LoopForever,
                    OsbOrigin.Centre,
                    new Vector2(100, 100)
                );
                animation.Fade(Easing.None, 0, 1000, 0, 1);
                SpriteInfo animationInfo = animation.Info();
                foreground.CreateSample("audio/hit.wav", 500, 80);

                SpritesResult sprites = foreground.Sprites();
                SamplesResult samples = foreground.Samples();
                GroupIndexesResult indexesBefore = foreground.Indexes();
                foreground.MoveToTop();
                foreground.MoveToBottom();
                foreground.ReverseDepth(true);
                foreground.ChangePosition(OsbLayer.Foreground);
                Group group = foreground.CreateGroup();
                group.AddIndex(2);
                GroupIndexesResult groupIndexes = group.Indexes();
                int flushed = foreground.Flush();
                Sprite discardTarget = foreground.CreateSprite("sb/extra.png", OsbOrigin.Centre);
                SpriteInfo discardTargetInfo = discardTarget.Info();
                bool discardedSprite = foreground.DiscardSprite(discardTargetInfo.Sprite);
                Sprite groupChild = group.CreateSprite("sb/group.png", OsbOrigin.Centre);
                SpriteInfo groupChildInfo = groupChild.Info();
                int discardedLayerCount = group.Discard();

                ExampleHelpers.Print(
                    new
                    {
                        spriteName = spriteInfo.Name,
                        animation = animationInfo.TexturePath,
                        sprites = sprites.Sprites.Count,
                        samples = samples.Samples.Count,
                        indexesBefore,
                        groupIndexes,
                        flushed,
                        discardedSprite,
                        groupChild = groupChildInfo.TexturePath,
                        discardedLayerCount,
                    }
                );
            }
        );
    }
}
