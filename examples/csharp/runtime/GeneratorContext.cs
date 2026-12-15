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
                runtime =>
                {
                    GeneratorContextInfo context = runtime.Generator.ConfigureContext(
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
                    GeneratorContextInfo info = runtime.Generator.ContextInfo();
                    runtime.Generator.Log("runtime example");
                    runtime.Generator.Log(new TextOptions { Text = "second line" });
                    string logText = runtime.Generator.LogText();
                    runtime.Generator.SetLog(new TextOptions { Text = "reset" });
                    runtime.Generator.AddDependency("dep.txt");
                    bool watched = runtime.Generator.IsWatched("dep.txt");
                    SeedResult seeded = runtime.Generator.Seed(123);
                    SeedResult seed = runtime.Generator.RandomSeed();
                    double random = runtime.Generator.Random(new RandomOptions { Max = 10, Min = 0 });
                    IntResult randomInt = runtime.Generator.RandomInt(
                        new RandomIntOptions { Max = 10, Min = 0 }
                    );
                    object audioDuration = ExampleHelpers.Attempt(
                        "Generator.loadAudio",
                        () => runtime.Generator.LoadAudio(wavPath)
                    );
                    FftResult fft = runtime.Generator.GetFft(
                        new GetFftOptions { Time = 0, Magnitudes = 4 }
                    );
                    double fftFrequency = runtime.Generator.GetFftFrequency(
                        new FftFrequencyOptions { CustomFrequency = 800 }
                    );
                    object projectText = ExampleHelpers.Attempt(
                        "Generator.readProjectFile",
                        () => runtime.Generator.ReadProjectFile(projectFile)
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
