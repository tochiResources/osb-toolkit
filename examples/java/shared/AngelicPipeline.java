package shared;

import static shared.AngelicCore.HEIGHT;
import static shared.AngelicCore.WIDTH;
import static shared.AngelicCore.seedRng;

import java.util.List;

import moe.tochi.osbtk.client.GeneratorContextOptions;
import moe.tochi.osbtk.client.runtime.Generator;
import moe.tochi.osbtk.model.HitObject;
import moe.tochi.osbtk.model.Storyboard;

/** Angelic Layer storyboard pipeline entry point. */
public final class AngelicPipeline {
    private AngelicPipeline() {}

    public static Storyboard buildAngelicLayer() throws Exception {
        try (Generator generator = new Generator()) {
            generator.configureContext(
                    GeneratorContextOptions.builder()
                            .width(WIDTH)
                            .height(HEIGHT)
                            .randomSeed(0L)
                            .build());
            generator.loadBeatmap(AngelicBeatmap.syntheticBeatmap());
            List<HitObject> hitObjects = generator.hitObjects().getHitObjects();

            AngelicMainEffects.authorMain(generator);
            AngelicMainEffects.authorTrademark(generator);
            AngelicMainEffects.authorPulses(generator);
            Storyboard[] particle3d = AngelicParticles3d.authorParticles3D(generator);
            AngelicMainEffects.authorParticleEffect(
                    generator, 0, 204522.0, 262704.0, AngelicBeatmap.PARTICLE_BOTTOM);
            AngelicMainEffects.authorParticleEffect(
                    generator, 10, 204522.0, 262704.0, AngelicBeatmap.PARTICLE_TOP);
            seedRng(10);
            AngelicMainEffects.authorParticleEffect(
                    generator, null, 44522.0, 51795.0, AngelicBeatmap.SLOW_OPTIONS);
            AngelicMainEffects.authorParticleEffect(
                    generator, null, 291795.0, 306340.0, AngelicBeatmap.SLOW_OPTIONS);
            AngelicMainEffects.authorParticleEffect(
                    generator, 0, 204522.0, 233613.0, AngelicBeatmap.FEATHER_A);
            AngelicMainEffects.authorParticleEffect(
                    generator, 0, 204522.0, 233613.0, AngelicBeatmap.FEATHER_B);
            AngelicMainEffects.authorPhyllotaxis(generator);
            Storyboard abstract3d = AngelicScene3d.authorAbstract3D(generator);
            AngelicBeatmapEffects.authorBeatmapEffects(generator, hitObjects);

            Storyboard live = generator.generate();
            return AngelicScene3d.combineStoryboards(
                    List.of(live, particle3d[0], particle3d[1], abstract3d));
        }
    }
}
