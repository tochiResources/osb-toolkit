// Image and ImageGen libraries: shapes, effects, processing, info and atlases.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/image.ts

import { join } from 'node:path';

import { ImagePatternKind, ShapeKind, createClient } from '@tochii/osb-sdk-js';

import { attempt, createTempRoot } from '../helpers';

const client = createClient();

const BLACK = { r: 0, g: 0, b: 0, a: 255 };
const WHITE = { r: 255, g: 255, b: 255, a: 255 };

async function main(): Promise<void> {
    const root = await createTempRoot('libraries-image', client);
    const shape = join(root, 'shape.png');
    const out = (name: string): string => join(root, `${name}.png`);

    try {
        const results = attempt('Image/ImageGen', () => {
            // Draw a shape to a PNG to work on.
            const rendered = client.imageGen.renderShapes(
                64,
                64,
                [
                    {
                        kind: ShapeKind.Rect,
                        center: { x: 32, y: 32 },
                        size: { x: 32, y: 32 },
                        fill: { r: 255, g: 80, b: 40, a: 255 },
                    },
                ],

                shape,
                { r: 0, g: 0, b: 0, a: 0 },
                { supersample: 2 }
            );

            // Each effect has its own operation: source, output, then the effect's values.
            const glow = client.image.glow(shape, out('glow'), 6, {
                r: 255,
                g: 200,
                b: 80,
                a: 255,
            });

            const shadow = client.image.dropShadow(shape, out('shadow'), 3, 3, 4, BLACK);
            const outlined = client.image.outline(shape, out('outline'), 2, WHITE);
            const beveled = client.image.bevel(shape, out('bevel'), 160, WHITE, BLACK);
            const mapped = client.image.gradientMap(shape, out('mapped'), BLACK, WHITE);

            const patterned = client.image.pattern(
                shape,
                out('pattern'),
                ImagePatternKind.Stripes,
                4,
                WHITE,
                0.3
            );

            const blurred = client.image.blur(shape, out('blur'), 2);
            const resized = client.image.resize(shape, out('small'), 16, null);

            // Effect values can also be built once and combined in a single process call.
            const options = {
                outline: client.image.createOutline(1, BLACK),
                dropShadow: client.image.createDropShadow(2, 2, 3, BLACK),
                grayscale: true,
            };

            const processed = client.image.process(shape, out('processed'), options);
            const info = client.image.info(out('processed'));

            // Pack several images into one atlas texture, with the position of each.
            const atlas = client.imageGen.packAtlas(
                [shape, out('glow'), out('shadow')],
                out('atlas'),
                256
            );

            return {
                rendered: rendered.width,
                effects: [glow, shadow, outlined, beveled, mapped, patterned, blurred].map(
                    image => image.width
                ),

                resized: [resized.width, resized.height],
                processed: processed.format,
                info: info.width,
                atlasFrames: atlas.frames.length,
            };
        });

        console.log(results);
    } finally {
        await client.io.removeDirAll(root);
    }
}

await main();
