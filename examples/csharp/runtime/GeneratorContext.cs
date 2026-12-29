// Generator context, logging, dependencies, deterministic RNG and audio metadata.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using OsbExamples;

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
                    // The context names the effect and sets its folders, threading and random seed.
                    GeneratorContextInfo context = sb.ConfigureContext(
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

                    GeneratorContextInfo info = sb.ContextInfo();

                    // Log lines are collected on the generator and can be read back or replaced.
                    sb.Log("runtime example");
                    sb.Log(new TextRequestOptions { Text = "second line" });
                    string logText = sb.LogText();
                    sb.SetLog(new TextRequestOptions { Text = "reset" });

                    // Declare files the effect depends on, so a watcher can rebuild it when they
                    // change.
                    sb.AddDependency("dep.txt");
                    bool watched = sb.IsWatched("dep.txt");

                    // Seeded random numbers: the same seed always gives the same sequence.
                    SeedResult seeded = sb.Seed(123);
                    SeedResult seed = sb.RandomSeed();
                    double random = sb.Random(new RandomOptions { Max = 10, Min = 0 });

                    IntResult randomInt = sb.RandomInt(
                        new RandomIntOptions { Max = 10, Min = 0 }
                    );

                    // Load the audio track and sample its spectrum (FFT) at a time.
                    object audioDuration = ExampleHelpers.Attempt(
                        "Generator.loadAudio",
                        () => sb.LoadAudio(wavPath)
                    );

                    FftResult fft = sb.GetFft(
                        new GetFftOptions { Time = 0, Magnitudes = 4 }
                    );

                    double fftFrequency = sb.GetFftFrequency(
                        new FftFrequencyOptions { CustomFrequency = 800 }
                    );

                    // Read a file relative to the project folder.
                    object projectText = ExampleHelpers.Attempt(
                        "Generator.readProjectFile",
                        () => sb.ReadProjectFile(projectFile)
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
