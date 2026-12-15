// Generator context, logging, dependencies, deterministic RNG and audio metadata.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/generator-context.ts

import { join } from 'node:path';

import { createStoryboard, osb } from '@tochii/osb-sdk-js';

import { attempt, createTempRoot, writeWav } from '../shared/helpers';

async function main(): Promise<void> {
  const root = createTempRoot('runtime-context');
  const wavPath = join(root, 'tone.wav');
  writeWav(wavPath);
  const projectFile = join(root, 'project.txt');
  osb.io.writeText(projectFile, 'project metadata');

  try {
    await createStoryboard({ width: 640, height: 480 }, async sb => {
      const context = await sb.generator.configureContext({
        name: 'ExampleEffect',
        baseName: 'map',
        storyboardFolder: 'sb',
        multithreaded: false,
        randomSeed: 42,
        projectPath: root,
        mapsetPath: root,
      });
      const info = await sb.generator.contextInfo();
      await sb.generator.log('runtime example');
      await sb.generator.log({ text: 'second line' });
      const logText = await sb.generator.logText();
      await sb.generator.setLog({ text: 'reset' });
      await sb.generator.addDependency('dep.txt');
      const watched = await sb.generator.isWatched('dep.txt');
      const seeded = await sb.generator.seed(123);
      const seed = await sb.generator.randomSeed();
      const random = await sb.generator.random({ max: 10, min: 0 });
      const randomInt = await sb.generator.randomInt({ max: 10, min: 0 });
      const audioDuration = await attempt('Generator.loadAudio', () =>
        sb.generator.loadAudio(wavPath)
      );
      const fft = await sb.generator.getFft({ time: 0, magnitudes: 4 });
      const fftFrequency = await sb.generator.getFftFrequency({ customFrequency: 800 });
      const projectText = await attempt('Generator.readProjectFile', () =>
        sb.generator.readProjectFile(projectFile)
      );

      console.log({
        context: context.name,
        info: info.name,
        logText,
        watched,
        seeded: seeded.seed,
        seed: seed.seed,
        random,
        randomInt: randomInt.value,
        audioDuration:
          typeof audioDuration === 'number' ? audioDuration : audioDuration.unavailable,
        fftBins: fft.magnitudes.length,
        fftFrequency,
        projectText,
      });
    });
  } finally {
    osb.io.removeDirAll(root);
  }
}

await main();
