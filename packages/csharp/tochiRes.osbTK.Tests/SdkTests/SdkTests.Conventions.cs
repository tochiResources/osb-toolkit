using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using Xunit;

namespace tochiRes.osbTK.Tests;

public partial class SdkTests
{
    [Fact]
    public void ExposesStoryboardFieldAndPlayfieldConventions()
    {
        Vector2 compact = tochiRes.osbTK.Client.Core.StoryboardField.SizeCompact;
        Assert.Equal(640, compact.X);
        Assert.Equal(480, compact.Y);
        Vector2 widescreen = tochiRes.osbTK.Client.Core.StoryboardField.SizeWidescreen;
        Assert.Equal(854, widescreen.X);
        Assert.Equal(480, widescreen.Y);
        Box2 bounds = tochiRes.osbTK.Client.Core.StoryboardField.BoundsWidescreen;
        Assert.Equal(-107, bounds.Min.X);
        Assert.Equal(747, bounds.Max.X);

        Vector2 playfield = tochiRes.osbTK.Client.Core.OsuPlayfield.Size;
        Assert.Equal(512, playfield.X);
        Assert.Equal(384, playfield.Y);
        Vector2 storyboard = tochiRes.osbTK.Client.Core.OsuPlayfield.StoryboardSize;
        Assert.Equal(640, storyboard.X);
        Assert.Equal(480, storyboard.Y);
        Vector2 storyboardWidescreen =
            tochiRes.osbTK.Client.Core.OsuPlayfield.StoryboardWidescreenSize;
        Assert.Equal(854, storyboardWidescreen.X);
        Assert.Equal(480, storyboardWidescreen.Y);
        Vector2 offset = tochiRes.osbTK.Client.Core.OsuPlayfield.StoryboardOffset;
        Assert.Equal(64, offset.X);
        Assert.Equal(56, offset.Y);
        Assert.Equal(6.4, tochiRes.osbTK.Client.Core.OsuPlayfield.HitobjectStackingOffset);
        Assert.Equal(64, tochiRes.osbTK.Client.Core.OsuPlayfield.ObjectRadius);
        Box2 widescreenBounds =
            tochiRes.osbTK.Client.Core.OsuPlayfield.StoryboardWidescreenBounds;
        Assert.Equal(-107, widescreenBounds.Min.X);
        Assert.Equal(747, widescreenBounds.Max.X);

        Vector2 opOffset = tochiRes.osbTK.Client.Core.OsuPlayfield.GetStoryboardOffset();
        Assert.Equal(64, opOffset.X);
        Assert.Equal(56, opOffset.Y);
        Assert.Equal(
            6.4,
            tochiRes.osbTK.Client.Core.OsuPlayfield.GetHitobjectStackingOffset()
        );
        Assert.Equal(
            854,
            tochiRes.osbTK.Client.Core.StoryboardField.GetSizeWidescreen().X
        );

        Assert.Equal(640, tochiRes.osbTK.osb.StoryboardField.SizeCompact.X);
        Assert.Equal(64, tochiRes.osbTK.osb.OsuPlayfield.StoryboardOffset.X);
        Assert.Equal(6.4, tochiRes.osbTK.osb.OsuPlayfield.HitobjectStackingOffset);
    }
}
