// Generator context, logging, dependencies, deterministic RNG and audio metadata.
//
// Run from the repository root:
//   yarn tsx examples/typescript/runtime/generator-context.ts

import { join } from 'node:path';

import { createStoryboard, createClient } from '@tochii/osb-sdk-js';

import { attempt, createTempRoot, writeWav } from '../shared/helpers';

const client = createClient();

async function main(): Promise<void> {
  const root = await createTempRoot('runtime-context');
  const wavPath = join(root, 'tone.wav');
  await writeWav(wavPath);
  const projectFile = join(root, 'project.txt');
  await client.io.writeString(projectFile, 'project metadata');

  try {
    await createStoryboard({ width: 640, height: 480 }, async generator => {
      const context = await generator.configureContext({
        name: 'ExampleEffect',
        baseName: 'map',
        storyboardFolder: 'sb',
        multithreaded: false,
        randomSeed: 42,
        projectPath: root,
        mapsetPath: root,
      });
      const info = await generator.contextInfo();
      await generator.log('runtime example');
      await generator.log('second line');
      const logText = await generator.logText();
      await generator.setLog('reset');
      await generator.addDependency('dep.txt');
      const watched = await generator.isWatched('dep.txt');
      const seeded = await generator.seed(123);
      const seed = await generator.randomSeed();
      const random = await generator.random({ max: 10, min: 0 });
      const randomInt = await generator.randomInt({
        max: 10,
        min: 0,
      });
      const audioDuration = await attempt('Generator.loadAudio', () =>
        generator.loadAudio(wavPath)
      );
      const fft = await generator.getFft({ time: 0, magnitudes: 4 });
      const fftFrequency = await generator.getFftFrequency({
        customFrequency: 800,
      });
      const projectText = await attempt('Generator.readProjectFile', () =>
        generator.readProjectFile(projectFile)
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
    await client.io.removeDirAll(root);
  }
}

await main();
