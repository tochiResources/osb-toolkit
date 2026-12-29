// Live generator scene operations and file-backed mapset/project queries.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

using OsbExamples;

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
                    sb.ConfigureContext(
                        new GeneratorContextOptions { MapsetPath = root, ProjectPath = root }
                    );

                    StoryboardModel generated = sb.Generate();
                    int layerHandle = sb.GetLayer("Foreground").Handle;
                    int groupHandle = sb.CreateGroup("Foreground").Handle;
                    int createdLayer = sb.GetLayer("Lyrics", OsbLayer.Overlay).Handle;
                    int gotLayer = sb.GetLayer(createdLayer).Handle;

                    // Import an existing `.osb` into the storyboard being built.
                    int imported = sb.ImportOsb(
                        "[Events]\nSprite,Foreground,Centre,\"sb/dot.png\",320,240\n F,0,0,100,0,1\n"
                    );

                    StoryboardModel storyboard = sb.Storyboard();
                    int spriteCount = sb.SpriteCount();

                    // Audio helpers: the track length and its spectrum.
                    double audioDuration = sb.AudioDuration();

                    double generatorFftFrequency = sb.GetFftFrequency(
                        new FftFrequencyOptions { CustomFrequency = 1000 }
                    );

                    // Mapset and project files: read text files and load bitmaps relative to each
                    // folder.
                    object mapset = ExampleHelpers.Attempt(
                        "Generator.loadMapset",
                        () => sb.LoadMapset(root)
                    );

                    object mapsetFile = ExampleHelpers.Attempt(
                        "Generator.readMapsetFile",
                        () => sb.ReadMapsetFile("map.osu").Length
                    );

                    object mapsetBitmap = ExampleHelpers.Attempt(
                        "Generator.getMapsetBitmap",
                        () => sb.GetMapsetBitmap("bg.png")
                    );

                    object projectBitmap = ExampleHelpers.Attempt(
                        "Generator.getProjectBitmap",
                        () => sb.GetProjectBitmap(projectFile)
                    );

                    object anyBitmap = ExampleHelpers.Attempt(
                        "Generator.getBitmap",
                        () => sb.GetBitmap(projectFile)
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
