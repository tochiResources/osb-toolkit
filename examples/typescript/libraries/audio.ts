// Audio library: FFT magnitudes and frequency queries.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/audio.ts

import { join } from 'node:path';

import { createClient, createStoryboard } from '@tochii/osb-sdk-js';

import { attempt, createTempRoot, writeWav } from '../shared/helpers';

const client = createClient();

async function main(): Promise<void> {
  const root = await createTempRoot('libraries-audio');
  const wavPath = join(root, 'tone.wav');
  await writeWav(wavPath);

  try {
    await createStoryboard(async generator => {
      const audio = await generator.createAudio();
      const audioFft = await attempt('Audio.fft', () =>
        audio.fft({ path: wavPath, magnitudes: 4 })
      );
      const audioFrequency = await attempt('Audio.getFftFrequency', () =>
        audio.getFftFrequency({ customFrequency: 800 })
      );

      console.log({
        audioFft: 'unavailable' in audioFft ? audioFft.unavailable : audioFft.magnitudes.length,
        audioFrequency:
          typeof audioFrequency === 'number' ? audioFrequency : audioFrequency.unavailable,
      });
    });
  } finally {
    await client.io.removeDirAll(root);
  }
}

await main();
