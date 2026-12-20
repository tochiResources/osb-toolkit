// Angelic Layer storyboard pipeline entry point. Every effect seeds the
// deterministic RNG explicitly, so all SDKs can reproduce the same structure.

import { Generator, type Storyboard } from '@tochii/osb-sdk-js';

import {
  FEATHER_A,
  FEATHER_B,
  PARTICLE_BOTTOM,
  PARTICLE_TOP,
  SLOW_OPTIONS,
  syntheticBeatmap,
} from './beatmap';
import { HEIGHT, WIDTH, seedRng } from './core';
import {
  authorBeatmapEffects,
  authorMain,
  authorParticleEffect,
  authorPhyllotaxis,
  authorPulses,
  authorTrademark,
} from './effects';
import { authorAbstract3D, authorParticles3D, combineStoryboards } from './scene3d';

export async function buildAngelicLayer(): Promise<Storyboard> {
  const generator = new Generator();
  try {
    await generator.configureContext(null, { width: WIDTH, height: HEIGHT, randomSeed: 0 });
    await generator.loadBeatmap(syntheticBeatmap());
    const hitObjects = (await generator.hitObjects()).hitObjects;

    await authorMain(generator);
    await authorTrademark(generator);
    await authorPulses(generator);
    const particle3d = await authorParticles3D(generator);
    await authorParticleEffect(generator, 0, 204522, 262704, PARTICLE_BOTTOM);
    await authorParticleEffect(generator, 10, 204522, 262704, PARTICLE_TOP);
    seedRng(10);
    await authorParticleEffect(generator, null, 44522, 51795, SLOW_OPTIONS);
    await authorParticleEffect(generator, null, 291795, 306340, SLOW_OPTIONS);
    await authorParticleEffect(generator, 0, 204522, 233613, FEATHER_A);
    await authorParticleEffect(generator, 0, 204522, 233613, FEATHER_B);
    await authorPhyllotaxis(generator);
    const abstract = await authorAbstract3D(generator);
    await authorBeatmapEffects(generator, hitObjects);

    const live = await generator.generate();
    return combineStoryboards([live, ...particle3d, abstract]);
  } finally {
    generator.dispose();
  }
}
