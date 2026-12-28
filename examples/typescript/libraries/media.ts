// Media library: probing, frame extraction, encoding, audio extraction and video export.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/media.ts

import { join } from 'node:path';

import { ShapeKind, createClient } from '@tochii/osb-sdk-js';

import { OSB, attempt, createTempRoot } from '../helpers';

const client = createClient();

async function main(): Promise<void> {
    const root = await createTempRoot('libraries-media', client);
    const shapeOutput = join(root, 'shape.png');

    try {
        const results = attempt('Media', async () => {
            client.imageGen.renderShapes({
                width: 32,
                height: 32,
                output: shapeOutput,
                shapes: [
                    {
                        kind: ShapeKind.Rect,
                        center: { x: 16, y: 16 },
                        size: { x: 16, y: 16 },
                        fill: { r: 255, g: 80, b: 40, a: 255 },
                    },
                ],
            });

            // Media helpers use ffmpeg: file info, frame extraction, encoding frames to video and
            // extracting audio.
            const info = await client.media.info(shapeOutput);
            const framesDir = join(root, 'frames');
            await client.io.createDirAll(framesDir);

            const frames = client.media.extractFrames({
                input: shapeOutput,
                outputDir: framesDir,
            });

            const clipPath = join(root, 'clip.mp4');

            const clip = client.media.encodeVideo({
                inputPattern: join(framesDir, 'frame_%04d.png'),
                output: clipPath,
                fps: 2,
            });

            const audioPath = join(root, 'extracted.wav');

            client.media.extractAudio({
                input: clipPath,
                output: audioPath,
            });

            // Render storyboard text to a video, here only its first 0.1 s at 2 frames per second.
            const storyboard = await client.media.exportStoryboardVideo(
                OSB,
                root,
                join(root, 'storyboard.mp4'),
                320,
                180,
                { end: 0.1, fps: 2 }
            );

            return {
                info: info.format,
                frames: frames.count,
                clip: clip.duration,
                audio: 'ok',
                storyboard: storyboard.duration,
            };
        });

        console.log(results);
    } finally {
        await client.io.removeDirAll(root);
    }
}

await main();
