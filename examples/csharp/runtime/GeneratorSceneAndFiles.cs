// Live generator scene operations and file-backed mapset/project queries.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

using OsbExamples.Shared;

namespace OsbExamples.Runtime;

public static class GeneratorSceneAndFiles
{
    public static void Main()
    {
        string root = ExampleHelpers.CreateTempRoot("runtime-generator");
        File.WriteAllText(Path.Combine(root, "map.osu"), ExampleHelpers.Osu);
        string projectFile = Path.Combine(root, "project.txt");
        File.WriteAllText(projectFile, "project metadata");

        try
        {
            Storyboarding.CreateStoryboard(
                new Storyboarding.StoryboardOptions { Width = 640, Height = 480 },
                runtime =>
                {
                    runtime.Generator.ConfigureContext(
                        new GeneratorContextOptions { MapsetPath = root, ProjectPath = root }
                    );
                    StoryboardModel generated = runtime.Generator.Generate();
                    int layerHandle = runtime.Generator.LayerHandle("Foreground");
                    int groupHandle = runtime.Generator.CreateGroup(
                        new GeneratorGroupOptions { Parent = new LayerHandle(layerHandle) }
                    );
                    int createdLayer = runtime.Generator.CreateLayer("Lyrics", OsbLayer.Overlay);
                    int gotLayer = runtime.Generator.GetLayer("Lyrics");
                    int imported = runtime.Generator.ImportOsb(
                        "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n"
                    );
                    StoryboardModel storyboard = runtime.Generator.Storyboard();
                    int spriteCount = runtime.Generator.SpriteCount();
                    double audioDuration = runtime.Generator.AudioDuration();
                    double generatorFftFrequency = runtime.Generator.GetFftFrequency(
                        new FftFrequencyOptions { CustomFrequency = 1000 }
                    );
                    object mapset = ExampleHelpers.Attempt(
                        "Generator.loadMapset",
                        () => runtime.Generator.LoadMapset(root)
                    );
                    object mapsetFile = ExampleHelpers.Attempt(
                        "Generator.readMapsetFile",
                        () => runtime.Generator.ReadMapsetFile("map.osu").Length
                    );
                    object mapsetBitmap = ExampleHelpers.Attempt(
                        "Generator.getMapsetBitmap",
                        () => runtime.Generator.GetMapsetBitmap("bg.png")
                    );
                    object projectBitmap = ExampleHelpers.Attempt(
                        "Generator.getProjectBitmap",
                        () => runtime.Generator.GetProjectBitmap(projectFile)
                    );
                    object anyBitmap = ExampleHelpers.Attempt(
                        "Generator.getBitmap",
                        () => runtime.Generator.GetBitmap(projectFile)
                    );

                    ExampleHelpers.Print(
                        new
                        {
                            generated = generated.Layers.Count,
                            groupHandle,
                            layerHandle,
                            createdLayer,
                            gotLayer,
                            imported,
                            storyboard = storyboard.Layers.Count,
                            spriteCount,
                            audioDuration,
                            generatorFftFrequency,
                            mapset,
                            mapsetFile,
                            mapsetBitmap,
                            projectBitmap,
                            anyBitmap,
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
