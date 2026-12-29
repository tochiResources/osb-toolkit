using System.Text;

using Newtonsoft.Json;

using tochiRes.osbTK.Model;

namespace OsbExamples;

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

    public static Color4 Rgb => Color4.FromRgb(1, 0.5, 0.25);

    public static Matrix4 Identity => Matrix4.Identity;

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

            rotationXyz: Vector3.Zero,
            spriteScale: Vector2.One,
            w: 1,
            worldScale: Vector3.One,
            wvp: Identity
        );

    /// <summary>
    /// Locates a storyboard fixture mapset directory from the repository root or
    /// a build output directory inside it.
    /// </summary>
    public static string StoryboardFixturePath(string mapset)
    {
        string relative = Path.Combine("fixtures", "storyboards", mapset);
        string? current = AppContext.BaseDirectory;
        while (current is not null)
        {
            string candidate = Path.Combine(current, relative);
            if (Directory.Exists(candidate))
            {
                return candidate;
            }

            current = Directory.GetParent(current)?.FullName;
        }

        string fromWorkingDirectory = Path.GetFullPath(relative);
        if (Directory.Exists(fromWorkingDirectory))
        {
            return fromWorkingDirectory;
        }

        throw new DirectoryNotFoundException(
            $"Storyboard fixture mapset '{mapset}' was not found under fixtures/storyboards."
        );
    }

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
