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
                sb =>
                {
                    sb.Generator.ConfigureContext(
                        new GeneratorContextOptions { MapsetPath = root, ProjectPath = root }
                    );
                    StoryboardModel generated = sb.Generator.Generate();
                    int layerHandle = sb.Generator.LayerHandle("Foreground");
                    int groupHandle = sb.Generator.CreateGroup(
                        new GeneratorGroupOptions { Parent = new LayerHandle(layerHandle) }
                    );
                    int createdLayer = sb.Generator.CreateLayer("Lyrics", OsbLayer.Overlay);
                    int gotLayer = sb.Generator.GetLayer("Lyrics");
                    int imported = sb.Generator.ImportOsb(
                        "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n"
                    );
                    StoryboardModel storyboard = sb.Generator.Storyboard();
                    int spriteCount = sb.Generator.SpriteCount();
                    double audioDuration = sb.Generator.AudioDuration();
                    double generatorFftFrequency = sb.Generator.GetFftFrequency(
                        new FftFrequencyOptions { CustomFrequency = 1000 }
                    );
                    object mapset = ExampleHelpers.Attempt(
                        "Generator.loadMapset",
                        () => sb.Generator.LoadMapset(root)
                    );
                    object mapsetFile = ExampleHelpers.Attempt(
                        "Generator.readMapsetFile",
                        () => sb.Generator.ReadMapsetFile("map.osu").Length
                    );
                    object mapsetBitmap = ExampleHelpers.Attempt(
                        "Generator.getMapsetBitmap",
                        () => sb.Generator.GetMapsetBitmap("bg.png")
                    );
                    object projectBitmap = ExampleHelpers.Attempt(
                        "Generator.getProjectBitmap",
                        () => sb.Generator.GetProjectBitmap(projectFile)
                    );
                    object anyBitmap = ExampleHelpers.Attempt(
                        "Generator.getBitmap",
                        () => sb.Generator.GetBitmap(projectFile)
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
