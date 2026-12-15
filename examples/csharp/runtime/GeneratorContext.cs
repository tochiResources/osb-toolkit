// Generator context, logging, dependencies, deterministic RNG and audio metadata.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class GeneratorContext
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("runtime-context");
        string wavPath = Path.Combine(root, "tone.wav");
        ExampleHelpers.WriteWav(wavPath);
        string projectFile = Path.Combine(root, "project.txt");
        File.WriteAllText(projectFile, "project metadata");

        try
        {
            Storyboarding.CreateStoryboard(
                new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
                sb =>
                {
                    GeneratorContextInfo context = sb.Generator.ConfigureContext(
                        new GeneratorContextOptions
                        {
                            Name = "ExampleEffect",
                            BaseName = "map",
                            StoryboardFolder = "sb",
                            Multithreaded = false,
                            RandomSeed = 42,
                            ProjectPath = root,
                            MapsetPath = root,
                        }
                    );
                    GeneratorContextInfo info = sb.Generator.ContextInfo();
                    sb.Generator.Log("runtime example");
                    sb.Generator.Log(new TextOptions { Text = "second line" });
                    string logText = sb.Generator.LogText();
                    sb.Generator.SetLog(new TextOptions { Text = "reset" });
                    sb.Generator.AddDependency("dep.txt");
                    bool watched = sb.Generator.IsWatched("dep.txt");
                    SeedResult seeded = sb.Generator.Seed(123);
                    SeedResult seed = sb.Generator.RandomSeed();
                    double random = sb.Generator.Random(new RandomOptions { Max = 10, Min = 0 });
                    IntResult randomInt = sb.Generator.RandomInt(
                        new RandomIntOptions { Max = 10, Min = 0 }
                    );
                    object audioDuration = ExampleHelpers.Attempt(
                        "Generator.loadAudio",
                        () => sb.Generator.LoadAudio(wavPath)
                    );
                    FftResult fft = sb.Generator.GetFft(
                        new GetFftOptions { Time = 0, Magnitudes = 4 }
                    );
                    double fftFrequency = sb.Generator.GetFftFrequency(
                        new FftFrequencyOptions { CustomFrequency = 800 }
                    );
                    object projectText = ExampleHelpers.Attempt(
                        "Generator.readProjectFile",
                        () => sb.Generator.ReadProjectFile(projectFile)
                    );

                    ExampleHelpers.Print(
                        new
                        {
                            context = context.Name,
                            info = info.Name,
                            logText,
                            watched,
                            seeded = seeded.Seed,
                            seed = seed.Seed,
                            random,
                            randomInt = randomInt.Value,
                            audioDuration,
                            fftBins = fft.Magnitudes.Count,
                            fftFrequency,
                            projectText,
                        }
                    );
                }
            );
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(root);
        }
    }
}
