// Media library: probing, frame extraction, encoding, audio extraction and video export.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/media.ts

import { join } from 'node:path';

import { ShapeKind, client } from '@tochii/osb-sdk-js';

import { OSB, attempt, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = await createTempRoot('libraries-media');
  const shapeOutput = join(root, 'shape.png');

  try {
    const results = await attempt('Media', async () => {
      await client.imageGen.renderShapes({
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

      const info = await client.media.info({ path: shapeOutput });
      const framesDir = join(root, 'frames');
      await client.io.createDirAll({ path: framesDir });
      const frames = await client.media.extractFrames({
        input: shapeOutput,
        outputDir: framesDir,
      });
      const clipPath = join(root, 'clip.mp4');
      const clip = await client.media.encodeVideo({
        inputPattern: join(framesDir, 'frame_%04d.png'),
        output: clipPath,
        fps: 2,
      });
      const audioPath = join(root, 'extracted.wav');
      await client.media.extractAudio({ input: clipPath, output: audioPath });
      const storyboard = await client.media.exportStoryboard({
        text: OSB,
        resourceDir: root,
        output: join(root, 'storyboard.mp4'),
        width: 320,
        height: 180,
        end: 0.1,
        fps: 2,
      });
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
    await client.io.removeDirAll({ path: root });
  }
}

await main();
