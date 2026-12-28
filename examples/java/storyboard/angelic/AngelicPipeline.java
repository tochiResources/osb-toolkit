package storyboard.angelic;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import examples.Examples;
import moe.tochi.osbtk.StoryboardOptions;
import moe.tochi.osbtk.client.GeneratorContextOptions;
import moe.tochi.osbtk.client.core.StoryboardField;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.client.runtime.World;
import moe.tochi.osbtk.model.HitObject;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.Storyboard;
import moe.tochi.osbtk.model.StoryboardLayer;
import moe.tochi.osbtk.model.StoryboardSample;
import moe.tochi.osbtk.model.StoryboardSprite;
import moe.tochi.osbtk.osb;

/**
 * Angelic Layer storyboard pipeline entry point.
 *
 * <p>Recreates the "Angelic layer (Kurubukko Remix)" storyboard by tochiii
 * (https://osu.ppy.sh/users/3664366) for
 * https://osu.ppy.sh/beatmapsets/2301567 using only the Java SDK.
 *
 * <p>The scoped {@code createStoryboard} runtime loads the showcase beatmap from
 * the repository fixtures, authors each 2D/3D effect, bakes the keyframed
 * sources and merges every result into one storyboard.
 */
public final class AngelicPipeline {
    private AngelicPipeline() {}

    public static Storyboard buildAngelicLayer() throws Exception {
        Path generatedMapsetDirectory =
                Path.of(System.getProperty("java.io.tmpdir"), "osbtk-java-angelic-layer");

        Files.createDirectories(generatedMapsetDirectory);
        Storyboard[] result = new Storyboard[1];

        osb.Storyboarding.createStoryboard(
                StoryboardOptions.builder()
                        .width(StoryboardField.WidthWidescreen)
                        .height(StoryboardField.Height)
                        .randomSeed(0L)
                        .mapsetPath(generatedMapsetDirectory.toString())
                        .build(),

                generator -> {
                    // Load beatmap data from the fixture, but write generated text textures
                    // (sb/lyrics/*.png) into the temporary mapset directory.
                    generator.configureContext(
                            GeneratorContextOptions.builder()
                                    .mapsetPath(generatedMapsetDirectory.toString())
                                    .randomSeed(0L)
                                    .build());

                    generator.loadMapset(AngelicBeatmap.MAPSET_DIRECTORY);
                    List<HitObject> hitObjects = generator.hitObjects().getHitObjects();
                    World world = generator.createWorld();

                    // ## Live 2D layers

                    AngelicMain.addMain(generator);
                    AngelicTrademark.addTrademark(generator);
                    AngelicPulses.addPulses(generator);
                    AngelicLyrics.addLyrics(generator);

                    // ## Particle presets

                    Storyboard particle3d = AngelicParticles3d.addParticles3D(generator, world);

                    AngelicParticleEffect.addParticleEffect(
                            generator,
                            0,
                            204522.0,
                            262704.0,
                            AngelicParticleEffect.PARTICLE_BOTTOM);

                    AngelicParticleEffect.addParticleEffect(
                            generator,
                            10,
                            204522.0,
                            262704.0,
                            AngelicParticleEffect.PARTICLE_TOP);

                    generator.seed(10L);

                    AngelicParticleEffect.addParticleEffect(
                            generator, null, 44522.0, 51795.0, AngelicParticleEffect.SLOW_OPTIONS);

                    AngelicParticleEffect.addParticleEffect(
                            generator, null, 291795.0, 306340.0, AngelicParticleEffect.SLOW_OPTIONS);

                    AngelicParticleEffect.addParticleEffect(
                            generator, 0, 204522.0, 233613.0, AngelicParticleEffect.FEATHER_A);

                    AngelicParticleEffect.addParticleEffect(
                            generator, 0, 204522.0, 233613.0, AngelicParticleEffect.FEATHER_B);

                    // ## Remaining 2D effects

                    AngelicPhyllotaxis.addPhyllotaxis(generator);
                    Storyboard abstract3d = AngelicAbstract3d.addAbstract3D(generator, world);
                    AngelicHitobjectFollow.addHitobjectFollow(generator, hitObjects);
                    AngelicHitobjectHighlight.addHitobjectHighlight(generator, hitObjects);

                    // Merge the live storyboard with the baked 3D scenes in osu! layer order.

                    Storyboard live = generator.storyboard();
                    List<Storyboard> parts = new ArrayList<>();
                    parts.add(live);
                    parts.add(particle3d);
                    parts.add(abstract3d);
                    result[0] = mergeStoryboards(parts);
                });

        return result[0];
    }

    private static Storyboard mergeStoryboards(List<Storyboard> parts) {
        OsbLayer[] order = {
            OsbLayer.BACKGROUND,
            OsbLayer.FAIL,
            OsbLayer.PASS,
            OsbLayer.FOREGROUND,
            OsbLayer.OVERLAY,
        };

        List<List<StoryboardSprite>> sprites = new ArrayList<>();
        List<List<StoryboardSample>> samples = new ArrayList<>();

        for (int index = 0; index < order.length; index++) {
            sprites.add(new ArrayList<>());
            samples.add(new ArrayList<>());
        }

        for (Storyboard part : parts) {
            for (StoryboardLayer layer : part.getLayers()) {
                int targetIndex = indexOfLayer(order, layer.getOsbLayer());

                if (targetIndex < 0) {
                    continue;
                }

                sprites.get(targetIndex).addAll(layer.getSprites());
                samples.get(targetIndex).addAll(layer.getSamples());
            }
        }

        List<StoryboardLayer> layers = new ArrayList<>();

        for (int index = 0; index < order.length; index++) {
            OsbLayer osbLayer = order[index];

            layers.add(
                    new StoryboardLayer(
                            osbLayer.getValue(),
                            osbLayer,
                            false,
                            samples.get(index),
                            sprites.get(index)));
        }

        return new Storyboard(layers);
    }

    private static int indexOfLayer(OsbLayer[] order, OsbLayer target) {
        for (int index = 0; index < order.length; index++) {
            if (order[index] == target) {
                return index;
            }
        }

        return -1;
    }
}
