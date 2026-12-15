// Image and ImageGen libraries: shape rendering, processing, info and atlases.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/image.ts

import { join } from 'node:path';

import { ShapeKind, osb } from '@tochii/osb-sdk-js';

import { attempt, createTempRoot } from '../shared/helpers';

async function main(): Promise<void> {
  const root = createTempRoot('libraries-image');
  const shapeOutput = join(root, 'shape.png');
  const processedPath = join(root, 'processed.png');

  try {
    const results = await attempt('Image/ImageGen', async () => {
      const rendered = await osb.imageGen.renderShapes({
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
        background: { r: 0, g: 0, b: 0, a: 0 },
        supersample: 2,
      });
      const processed = await osb.image.process({
        path: shapeOutput,
        output: processedPath,
        options: { grayscale: true },
      });
      const info = await osb.image.info({ path: processedPath });
      const atlas = await osb.imageGen.packAtlas({
        maxWidth: 64,
        output: join(root, 'atlas.png'),
        paths: [shapeOutput, processedPath],
        padding: 1,
      });
      return {
        rendered: rendered.width,
        processed: processed.format,
        info: info.width,
        atlas,
      };
    });

    console.log(results);
  } finally {
    osb.io.removeDirAll(root);
  }
}

await main();
