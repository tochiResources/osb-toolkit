// Recreates the "Angelic layer (Kurubukko Remix)" storyboard by tochiii
// (https://osu.ppy.sh/users/3664366) for https://osu.ppy.sh/beatmapsets/2301567
// using the C# SDK runtime directly.
//
// The scoped `CreateStoryboard` runtime loads the showcase beatmap from the
// repository fixtures, authors every 2D/3D effect, bakes the keyframed 3D
// sources and merges every result into one storyboard.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using static tochiRes.osbTK.osb;

using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;
using StoryboardField = tochiRes.osbTK.Client.Core.StoryboardField;
using WorldRuntime = tochiRes.osbTK.Client.Runtime.World;

namespace OsbExamples.Storyboard.Angelic;

public static class AngelicLayer
{
    public static StoryboardModel BuildAngelicLayer()
    {
        string mapsetDirectory = AngelicBeatmap.MapsetDirectory;
        string generatedDirectory = ExampleHelpers.CreateTempRoot("angelic-layer");
        try
        {
            return Storyboarding.CreateStoryboard(
                new Storyboarding.StoryboardOptions(
                    StoryboardField.WidthWidescreen,
                    StoryboardField.Height
                )

                {
                    MapsetPath = generatedDirectory,
                    RandomSeed = 0,
                },

                generator =>
                {
                    generator.ConfigureContext(
                        new GeneratorContextOptions
                        {
                            Width = StoryboardField.WidthWidescreen,
                            Height = StoryboardField.Height,
                            MapsetPath = generatedDirectory,
                            RandomSeed = 0,
                        }
                    );

                    generator.LoadMapset(mapsetDirectory);
                    List<HitObject> hitObjects = generator.HitObjects().HitObjects;
                    WorldRuntime world = generator.CreateWorld();

                    // ## Live 2D layers

                    AngelicMain.AddMain(generator);
                    AngelicTrademark.AddTrademark(generator);
                    AngelicPulses.AddPulses(generator);
                    AngelicLyrics.AddLyrics(generator);

                    // ## Particle presets

                    StoryboardModel particle3d = AngelicParticles3d.AddParticles3D(
                        generator,
                        world
                    );

                    AngelicParticles.AddParticleEffect(
                        generator,
                        0,
                        204522,
                        262704,
                        AngelicParticles.ParticleBottom
                    );

                    AngelicParticles.AddParticleEffect(
                        generator,
                        10,
                        204522,
                        262704,
                        AngelicParticles.ParticleTop
                    );

                    generator.Seed(10);

                    AngelicParticles.AddParticleEffect(
                        generator,
                        null,
                        44522,
                        51795,
                        AngelicParticles.SlowOptions
                    );

                    AngelicParticles.AddParticleEffect(
                        generator,
                        null,
                        291795,
                        306340,
                        AngelicParticles.SlowOptions
                    );

                    AngelicParticles.AddParticleEffect(
                        generator,
                        0,
                        204522,
                        233613,
                        AngelicParticles.FeatherA
                    );

                    AngelicParticles.AddParticleEffect(
                        generator,
                        0,
                        204522,
                        233613,
                        AngelicParticles.FeatherB
                    );

                    // ## Remaining 2D effects

                    AngelicPhyllotaxis.AddPhyllotaxis(generator);
                    StoryboardModel abstract3d = AngelicAbstract3d.AddAbstract3D(generator, world);
                    AngelicHitobjectFollow.AddHitobjectFollow(generator, hitObjects);
                    AngelicHitobjectHighlight.AddHitobjectHighlight(generator, hitObjects);

                    // Merge the live storyboard with the baked 3D scenes in osu!
                    // layer order.
                    StoryboardModel live = generator.Storyboard();
                    return MergeStoryboards([live, particle3d, abstract3d]);
                }
            );
        }
        finally
        {
            ExampleHelpers.RemoveTempRoot(generatedDirectory);
        }
    }

    private static StoryboardModel MergeStoryboards(IEnumerable<StoryboardModel> parts)
    {
        OsbLayer[] order =
        [
            OsbLayer.Background,
            OsbLayer.Fail,
            OsbLayer.Pass,
            OsbLayer.Foreground,
            OsbLayer.Overlay,
        ];

        List<StoryboardLayer> layers =
        [
            .. order.Select(osbLayer => new StoryboardLayer(
                identifier: osbLayer.ToString(),
                osbLayer: osbLayer,
                reverseDepth: false,
                samples: [],
                sprites: []
            )),
        ];

        foreach (StoryboardModel part in parts)
        {
            foreach (StoryboardLayer layer in part.Layers)
            {
                int targetIndex = Array.IndexOf(order, layer.OsbLayer);
                if (targetIndex < 0)
                {
                    continue;
                }

                StoryboardLayer target = layers[targetIndex];
                target.Sprites.AddRange(layer.Sprites);
                target.Samples.AddRange(layer.Samples);
            }
        }

        return new StoryboardModel(layers: layers);
    }
}
