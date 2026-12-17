using Newtonsoft.Json;
using Newtonsoft.Json.Linq;
using Newtonsoft.Json.Serialization;

using System.Collections.Generic;
using System.Linq;

using TochiRes.Errors;

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;
using Animation = tochiRes.osbTK.Client.Runtime.Animation;
using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using Group = tochiRes.osbTK.Client.Runtime.Group;
using Layer = tochiRes.osbTK.Client.Runtime.Layer;
using Sample = tochiRes.osbTK.Client.Runtime.Sample;
using Sprite = tochiRes.osbTK.Client.Runtime.Sprite;

using Beatmap = tochiRes.osbTK.Model.Beatmap;

using Xunit;

using Entry = global::tochiRes.osbTK.osb;

namespace tochiRes.osbTK.Tests;

/// <summary>
/// The generated SDK surface: typed models and the generated clients driven
/// through the native bridge transport. The golden-corpus case proves the SDK
/// agrees with Rust, TypeScript, C++, Python and the other bindings.
/// </summary>
public partial class SdkTests
{
    [Fact]
    public void SupportsWriterSettingsSplittingAndWriteOsb()
    {
        using Client.Runtime.Generator sb = new();
        Layer layer = sb.GetLayer("Foreground");
        Sprite sprite = layer.CreateSprite(
            "sb/dot.png",
            OsbOrigin.Centre,
            new Vector2 { X = 10.26, Y = 40.74 }
        );
        sprite.Move(
            OsbEasing.None,
            0.7,
            100.2,
            new Vector2 { X = 10.55, Y = 20.45 },
            new Vector2 { X = 30.25, Y = 40.75 }
        );
        var settings = new ExportSettings(
            numberPrecision: 1,
            useFloatForMove: false,
            useFloatForTime: false
        );
        string written = sprite.WriteOsb(new ExportSettings(
            numberPrecision: 1,
            useFloatForMove: false,
            useFloatForTime: false
        ));
        Assert.Contains("Sprite,Foreground,Centre,\"sb/dot.png\",10.3,40.7", written);
        Assert.Contains("M,0,0,100,11,20,30,41", written);

        Client.Runtime.Sample sample = layer.CreateSample("audio/hit.wav", 50.8, 80.6);
        string sampleText = sample.WriteOsb(
            new SampleWriteOsbOptions
            {
                ExportSettings = new ExportSettings(useFloatForTime: false),
            }
        );
        Assert.Equal("Sample,50,Foreground,\"audio/hit.wav\",80.6\n", sampleText);

        Sprite split = layer.CreateSprite("sb/split.png", OsbOrigin.Centre);
        split.SetInitialState(new SpriteInitialStateOptions { CommandSplitThreshold = 2 });
        for (int index = 0; index < 5; index++)
        {
            split.Fade(OsbEasing.None, index * 100, (index + 1) * 100, 0, 1);
        }
        string splitText = split.WriteOsb();
        Assert.Equal(
            3,
            splitText.Split('\n').Count(line => line.StartsWith("Sprite,"))
        );

        string exported = tochiRes.osbTK.Client.Libraries.Optimize.ExportOsb(
            new ExportOsbOptions
            {
                Text = "osu file format v14\n\n[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",10.26,40.74\n M,0,0,100.4,10.55,20.45,30.25,40.75\n",
                ExportSettings = settings,
            }
        );
        Assert.Contains("M,0,0,100,11,20,30,41", exported);
    }

    private sealed class ReadOnlyIndexContractResolver : DefaultContractResolver
    {
        protected override JsonProperty CreateProperty(
            System.Reflection.MemberInfo member,
            MemberSerialization memberSerialization
        )
        {
            JsonProperty property = base.CreateProperty(member, memberSerialization);
            if (member.Name == "Index")
            {
                property.ShouldSerialize = _ => true;
            }
            return property;
        }
    }

    private static T AsModel<T>(object value) =>
        JsonConvert.DeserializeObject<T>(
            JsonConvert.SerializeObject(
                value,
                new JsonSerializerSettings
                {
                    ContractResolver = new ReadOnlyIndexContractResolver(),
                }
            )
        )!;

    private static string GoldenPath(params string[] parts)
    {
        string? directory = AppContext.BaseDirectory;
        for (int depth = 0; depth < 8 && directory is not null; depth++)
        {
            string candidate = Path.Combine(
                new[] { directory, "crates", "osb-runtime", "tests", "golden" }
                    .Concat(parts)
                    .ToArray()
            );
            if (File.Exists(candidate))
            {
                return candidate;
            }
            directory = Path.GetDirectoryName(directory);
        }
        throw new FileNotFoundException($"golden corpus not found: {string.Join('/', parts)}");
    }

    private static string GoldenCorpusPath()
    {
        string? directory = AppContext.BaseDirectory;
        for (int depth = 0; depth < 8 && directory is not null; depth++)
        {
            string candidate = Path.Combine(
                directory,
                "crates",
                "osb-runtime",
                "tests",
                "golden",
                "storyboarding3d",
                "basic.json"
            );
            if (File.Exists(candidate))
            {
                return candidate;
            }
            directory = Path.GetDirectoryName(directory);
        }
        throw new FileNotFoundException("golden corpus not found");
    }
}
