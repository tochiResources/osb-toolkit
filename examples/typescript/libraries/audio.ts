// Audio library: FFT magnitudes and frequency queries.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/audio.ts

import { join } from 'node:path';

import { createClient, createStoryboard } from '@tochii/osb-sdk-js';

import { attempt, createTempRoot, writeWav } from '../helpers';

const client = createClient();

async function main(): Promise<void> {
    const root = await createTempRoot('libraries-audio', client);
    const wavPath = join(root, 'tone.wav');
    await writeWav(wavPath, client);

    try {
        createStoryboard(generator => {
            const audio = generator.createAudio();

            // The audio spectrum (FFT) of a file, reduced to a few magnitudes.
            const audioFft = attempt('Audio.fft', () =>
                audio.fft({ path: wavPath, magnitudes: 4 })
            );

            // The frequency, in Hz, that the FFT bins are measured against.
            const audioFrequency = attempt('Audio.getFftFrequency', () =>
                audio.getFftFrequency({ customFrequency: 800 })
            );

            console.log({
                audioFft:
                    'unavailable' in audioFft ? audioFft.unavailable : audioFft.magnitudes.length,
                audioFrequency:
                    typeof audioFrequency === 'number'
                        ? audioFrequency
                        : audioFrequency.unavailable,
            });
        });
    } finally {
        await client.io.removeDirAll(root);
    }
}

await main();
