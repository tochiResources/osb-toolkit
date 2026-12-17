using System.Text;

using Newtonsoft.Json;
using Newtonsoft.Json.Linq;

using tochiRes.osbTK.Model;

namespace OsbExamples.Shared;

/// <summary>
/// Shared fixtures and host helpers for the C# SDK examples.
/// </summary>
public static class ExampleHelpers
{
    public const string Osu = """
        osu file format v14

        [General]
        AudioFilename: audio/song.mp3
        Mode: 0

        [Metadata]
        Title:C# Examples
        Artist:osbTK
        Creator:T0chi
        Version:Normal

        [TimingPoints]
        0,500,4,2,1,100,1,0
        2000,-50,4,2,1,100,0,0

        [HitObjects]
        256,192,1000,1,0
        """;

    public const string Osb = """
        [Events]
        Sprite,Foreground,Centre,"sb/dot.png",320,240
         F,0,0,1000,0,1
         M,0,0,1000,320,240,420,240
        """;

    public const string ChannelJson = """
        {"keys":[{"time":0,"value":[0,0]},{"time":1000,"value":[100,50]}]}
        """;

    public const string TimelineJson = """
        {"clips":[
          {"start":0,"channel":{"keys":[{"time":0,"value":[0]},{"time":100,"value":[1]}]}},
          {"start":200,"channel":{"keys":[{"time":0,"value":[0,0]},{"time":100,"value":[100,50]}]}}
        ]}
        """;

    public static Channel2d Channel() => JsonConvert.DeserializeObject<Channel2d>(ChannelJson)!;

    public static Channel2d ColorChannel() =>
        JsonConvert.DeserializeObject<Channel2d>(
            """{"keys":[{"time":0,"value":[1,0,0,1]},{"time":100,"value":[0,0,1,1]}]}"""
        )!;

    public static TimelineTree Timeline() => JsonConvert.DeserializeObject<TimelineTree>(TimelineJson)!;

    public static Color4 Rgb => new(a: 1, b: 0.25, g: 0.5, r: 1);

    public static Matrix4 Identity => new([1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1]);

    public static ProjectionContext CameraContext() =>
        new(
            camera: new Camera3dState(
                aspectRatio: 1,
                dofFocus: 0,
                dofMaxBlur: 0,
                dofRange: 0,
                farClip: 100,
                farFade: 100,
                focusDistance: 1,
                nearClip: 0,
                nearFade: 0,
                resolutionScale: 1,
                viewProjection: Identity
            ),
            rotationXyz: new Vector3(0, 0, 0),
            spriteScale: new Vector2(1, 1),
            w: 1,
            worldScale: new Vector3(1, 1, 1),
            wvp: Identity
        );

    public static List<StoryboardCommand> FadeCommands() =>
        JArray
            .Parse(
                """
                [
                  { "kind": "fade", "startTime": 0, "endTime": 100, "easing": "None",
                    "start": { "kind": "scalar", "value": 0 }, "end": { "kind": "scalar", "value": 1 } },
                  { "kind": "fade", "startTime": 200, "endTime": 300, "easing": "None",
                    "start": { "kind": "scalar", "value": 1 }, "end": { "kind": "scalar", "value": 0 } }
                ]
                """
            )
            .ToObject<List<StoryboardCommand>>()!;

    /// <summary>Converts a runtime client value into the requested generated model type.</summary>
    public static T AsModel<T>(object value) =>
        value is T typed
            ? typed
            : JsonConvert.DeserializeObject<T>(JsonConvert.SerializeObject(value))!;

    /// <summary>Prints a deterministic indented JSON summary.</summary>
    public static void Print(object value) =>
        Console.WriteLine(JsonConvert.SerializeObject(value, Formatting.Indented));

    /// <summary>
    /// Runs a filesystem-backed operation, capturing host limitations instead of
    /// aborting the example.
    /// </summary>
    public static object Attempt<T>(string label, Func<T> run)
    {
        try
        {
            return run()!;
        }
        catch (Exception error)
        {
            // Strip non-deterministic native context addresses (e.g. ffmpeg logs).
            string message = System.Text.RegularExpressions.Regex.Replace(
                error.Message,
                @" @ [0-9A-Fa-f]+",
                " @ <addr>"
            );
            return new Dictionary<string, string> { ["unavailable"] = $"{label}: {message}" };
        }
    }

    /// <summary>Creates a fresh deterministic temporary directory for an example.</summary>
    public static string CreateTempRoot(string name)
    {
        string root = Path.Combine(Path.GetTempPath(), $"osbtk-cs-{name}");
        if (Directory.Exists(root))
        {
            Directory.Delete(root, recursive: true);
        }
        Directory.CreateDirectory(root);
        return root;
    }

    /// <summary>Removes a temporary directory created by <see cref="CreateTempRoot"/>.</summary>
    public static void RemoveTempRoot(string root)
    {
        if (Directory.Exists(root))
        {
            Directory.Delete(root, recursive: true);
        }
    }

    /// <summary>Writes a short mono 440 Hz WAV file for audio examples.</summary>
    public static void WriteWav(string path)
    {
        const int sampleRate = 8000;
        const int samples = 800;
        using FileStream stream = File.Create(path);
        using BinaryWriter writer = new(stream, Encoding.ASCII, leaveOpen: false);
        byte[] ascii = Encoding.ASCII.GetBytes("RIFF");
        writer.Write(ascii);
        writer.Write(36 + (samples * 2));
        writer.Write(Encoding.ASCII.GetBytes("WAVE"));
        writer.Write(Encoding.ASCII.GetBytes("fmt "));
        writer.Write(16);
        writer.Write((short)1);
        writer.Write((short)1);
        writer.Write(sampleRate);
        writer.Write(sampleRate * 2);
        writer.Write((short)2);
        writer.Write((short)16);
        writer.Write(Encoding.ASCII.GetBytes("data"));
        writer.Write(samples * 2);
        for (int index = 0; index < samples; index++)
        {
            double sample = Math.Sin(index / (double)sampleRate * 2 * Math.PI * 440) * 12000;
            writer.Write((short)Math.Round(sample));
        }
    }
}
