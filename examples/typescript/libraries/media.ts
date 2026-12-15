// Media library: probing, frame extraction, encoding, audio extraction and video export.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/media.ts

import { join } from 'node:path';

import { ShapeKind, osb } from '@tochii/osb-sdk-js';

import { OSB, attempt, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = createTempRoot('libraries-media');
  const shapeOutput = join(root, 'shape.png');

  try {
    const results = await attempt('Media', async () => {
      await osb.imageGen.renderShapes({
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

      const info = await osb.media.info({ path: shapeOutput });
      const framesDir = join(root, 'frames');
      osb.io.createDirAll(framesDir);
      const frames = await osb.media.extractFrames({
        input: shapeOutput,
        outputDir: framesDir,
      });
      const clipPath = join(root, 'clip.mp4');
      const clip = await osb.media.encodeVideo({
        inputPattern: join(framesDir, 'frame_%04d.png'),
        output: clipPath,
        fps: 2,
      });
      const audioPath = join(root, 'extracted.wav');
      await osb.media.extractAudio({ input: clipPath, output: audioPath });
      const storyboard = await osb.media.exportStoryboard({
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
    osb.io.removeDirAll(root);
  }
}

await main();
