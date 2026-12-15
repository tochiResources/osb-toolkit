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
    await createStoryboard({ width: 640, height: 480 }, async runtime => {
      const context = await runtime.generator.configureContext({
        name: 'ExampleEffect',
        baseName: 'map',
        storyboardFolder: 'sb',
        multithreaded: false,
        randomSeed: 42,
        projectPath: root,
        mapsetPath: root,
      });
      const info = await runtime.generator.contextInfo();
      await runtime.generator.log('runtime example');
      await runtime.generator.log({ text: 'second line' });
      const logText = await runtime.generator.logText();
      await runtime.generator.setLog({ text: 'reset' });
      await runtime.generator.addDependency('dep.txt');
      const watched = await runtime.generator.isWatched('dep.txt');
      const seeded = await runtime.generator.seed(123);
      const seed = await runtime.generator.randomSeed();
      const random = await runtime.generator.random({ max: 10, min: 0 });
      const randomInt = await runtime.generator.randomInt({ max: 10, min: 0 });
      const audioDuration = await attempt('Generator.loadAudio', () =>
        runtime.generator.loadAudio(wavPath)
      );
      const fft = await runtime.generator.getFft({ time: 0, magnitudes: 4 });
      const fftFrequency = await runtime.generator.getFftFrequency({ customFrequency: 800 });
      const projectText = await attempt('Generator.readProjectFile', () =>
        runtime.generator.readProjectFile(projectFile)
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
