using System.Collections.Generic;
using System.Linq;

using Xunit;

namespace tochiRes.osbTK.Tests;

public partial class SdkTests
{
    [Fact]
    public void RawBinaryClientPullsOperationFrames()
    {
        var client = new RawClient();
        List<RawFrame> frames = client.Call(new Dictionary<string, object?> { ["op"] = "Engine.version" });
        RawFrame result = frames.First(frame => frame.Kind == 0);
        var value = Assert.IsType<Dictionary<string, object?>>(result.Value);
        Assert.False(string.IsNullOrWhiteSpace(Assert.IsType<string>(value["version"])));
    }

    [Fact]
    public void RawBinaryGeneratorIteratesFrames()
    {
        using RawGenerator generator = new RawClient().Open(new Dictionary<string, object?>
        {
            ["op"] = "Engine.version",
        });
        var kinds = new List<byte>();
        while (generator.MoveNext())
        {
            kinds.Add(generator.Current.Kind);
        }
        Assert.Contains((byte)0, kinds);
        Assert.False(generator.MoveNext());
    }

    [Fact]
    public void BinaryWirePreservesByteFields()
    {
        var request = new Dictionary<string, object?>
        {
            ["op"] = "Project.pack",
            ["entries"] = new List<object?>
            {
                new Dictionary<string, object?> { ["path"] = "a.txt", ["bytes"] = new byte[] { 1, 2, 3 } },
            },
        };
        List<RawFrame> frames = new RawClient().Call(request);
        var packed = Assert.IsType<Dictionary<string, object?>>(
            frames.First(frame => frame.Kind == 0).Value
        );
        var bytes = Assert.IsType<byte[]>(packed["bytes"]);
        Assert.NotEmpty(bytes);

        var listRequest = new Dictionary<string, object?>
        {
            ["op"] = "Project.list",
            ["bytes"] = bytes,
        };
        var listed = Assert.IsType<Dictionary<string, object?>>(
            new RawClient().Call(listRequest).First(frame => frame.Kind == 0).Value
        );
        var entries = Assert.IsType<List<object?>>(listed["entries"]);
        var first = Assert.IsType<Dictionary<string, object?>>(entries[0]);
        Assert.Equal("a.txt", first["path"]);
    }
}
