using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using Xunit;

using Entry = global::tochiRes.osbTK.osb;

namespace tochiRes.osbTK.Tests;

public partial class SdkTests
{
    [Fact]
    public void AcceptsPositionalOverloads()
    {
        var options = new CreateSpriteOptions("sb/dot.png", OsbOrigin.Centre);
        Assert.Equal("sb/dot.png", options.Path);
        Assert.Equal(OsbOrigin.Centre, options.Origin);

        var request = new CreateSpriteRequest(OsbOrigin.Centre, "sb/dot.png");
        Assert.Equal("sb/dot.png", request.Path);

        var custom = Entry.Storyboarding.CreateStoryboard(
            800,
            600,
            sb =>
            {
                sb.GetLayer("Foreground").CreateSprite("sb/dot.png", OsbOrigin.Centre);
                return sb.Storyboard();
            }
        );
        Assert.Single(custom.Layers.Single(layer => layer.Identifier == "Foreground").Sprites);

        Entry.Storyboarding.CreateStoryboard(
            640,
            sb => sb.GetLayer("Background").CreateSprite("sb/width.png", OsbOrigin.Centre)
        );
    }
}
