// Recreates the "Angelic layer (Kurubukko Remix)" storyboard by tochiii
// (https://osu.ppy.sh/users/3664366) for https://osu.ppy.sh/beatmapsets/2301567
// using only the C# SDK. Every effect seeds the deterministic RNG explicitly,
// so the pipeline reproduces the same structure.

using tochiRes.osbTK.Client;
using tochiRes.osbTK.Model;

using Generator = tochiRes.osbTK.Client.Runtime.Generator;
using StoryboardModel = tochiRes.osbTK.Model.Storyboard;

namespace OsbExamples.Shared.Angelic;

public static class AngelicLayer
{
    public static StoryboardModel BuildAngelicLayer()
    {
        using Generator generator = new();
        generator.ConfigureContext(
            new GeneratorContextOptions
            {
                Width = AngelicCore.Width,
                Height = AngelicCore.Height,
                RandomSeed = 0,
            }
        );
        generator.LoadBeatmap(AngelicBeatmap.SyntheticBeatmap());
        List<HitObject> hitObjects = generator.HitObjects().HitObjects;

        AngelicEffects.AuthorMain(generator);
        AngelicEffects.AuthorTrademark(generator);
        AngelicEffects.AuthorPulses(generator);
        StoryboardModel[] particle3d = AngelicScene3d.AuthorParticles3D(generator);
        AngelicEffects.AuthorParticleEffect(
            generator,
            0,
            204522,
            262704,
            AngelicBeatmap.ParticleBottom
        );
        AngelicEffects.AuthorParticleEffect(
            generator,
            10,
            204522,
            262704,
            AngelicBeatmap.ParticleTop
        );
        AngelicCore.SeedRng(10);
        AngelicEffects.AuthorParticleEffect(
            generator,
            null,
            44522,
            51795,
            AngelicBeatmap.SlowOptions
        );
        AngelicEffects.AuthorParticleEffect(
            generator,
            null,
            291795,
            306340,
            AngelicBeatmap.SlowOptions
        );
        AngelicEffects.AuthorParticleEffect(
            generator,
            0,
            204522,
            233613,
            AngelicBeatmap.FeatherA
        );
        AngelicEffects.AuthorParticleEffect(
            generator,
            0,
            204522,
            233613,
            AngelicBeatmap.FeatherB
        );
        AngelicEffects.AuthorPhyllotaxis(generator);
        StoryboardModel abstractStoryboard = AngelicScene3d.AuthorAbstract3D(generator);
        AngelicBeatmapEffects.AuthorBeatmapEffects(generator, hitObjects);

        StoryboardModel live = generator.Generate();
        return AngelicScene3d.CombineStoryboards(
            [live, .. particle3d, abstractStoryboard]
        );
    }
}
