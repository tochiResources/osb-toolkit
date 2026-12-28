// Procedural library: generating projected sprite cells from a source bitmap.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/procedural.ts

import { join } from 'node:path';

import { ShapeKind, createClient } from '@tochii/osb-sdk-js';

import { attempt, cameraContext, createTempRoot } from '../helpers';

const client = createClient();

async function main(): Promise<void> {
    const root = await createTempRoot('libraries-procedural', client);
    const shapeOutput = join(root, 'shape.png');

    try {
        const procedural = attempt('Procedural.generate', () => {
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

            // Generate procedural sprite pieces from a source image: here a 2x2 grid projected
            // through the camera, written to the output folder.
            return client.procedural.generate({
                anchor: [0.5, 0.5],
                bitmapSize: { x: 100, y: 100 },
                context: cameraContext,
                projection: { mode: 'grid', slicesX: 2, slicesY: 2 },
                sourcePath: shapeOutput,
                outDir: join(root, 'procedural'),
            });
        });

        console.log({
            procedural:
                'unavailable' in procedural ? procedural.unavailable : procedural.cells.length,
        });
    } finally {
        await client.io.removeDirAll(root);
    }
}

await main();
