// Text: styled text rendered to PNGs, split into letters, words or lines,
// and placed as storyboard sprites that can be animated one unit at a time.
//
// Run from the repository root:
//   yarn tsx examples/typescript/libraries/text.ts

import { join } from 'node:path';

import {
    Color4,
    OsbEasing,
    OsbOrigin,
    TextDirection,
    TextUnit,
    createClient,
    createStoryboard,
} from '@tochii/osb-sdk-js';

import { createTempRoot } from '../helpers';

const client = createClient();

async function main(): Promise<void> {
    const root = await createTempRoot('libraries-text', client);

    try {
        // A style: size, color and font. An empty font uses the built-in bitmap font;
        // use { family: 'Arial' } for a system font or { path: 'fonts/x.ttf' } for a file.
        // Image effects (outline, glow, shadow...) are applied to every rendered image.
        const style = client.text.createStyle(
            32,
            Color4.White,
            {},
            {
                letterSpacing: 2,
                effects: {
                    outline: client.image.createOutline(2, {
                        r: 0,
                        g: 0,
                        b: 0,
                        a: 255,
                    }),

                    dropShadow: client.image.createDropShadow(2, 2, 2, {
                        r: 0,
                        g: 0,
                        b: 0,
                        a: 160,
                    }),
                },
            }
        );

        const metrics = client.text.measure('Hello osbTK', style);
        const image = client.text.render('Hello osbTK', join(root, 'title.png'), style);

        // One PNG per word. Files are named by content, so reruns reuse them;
        // cleanup removes older images from the folder that this text no longer needs.
        const words = client.text.renderUnits(
            'Hello wide world',
            join(root, 'words'),
            TextUnit.Word,
            style,
            {
                cleanup: true,
            }
        );

        const vertical = client.text.measure('ABC', {
            ...style,
            direction: TextDirection.TopToBottom,
        });

        // In a storyboard, createText renders the units and returns a new group holding one
        // sprite per unit in reading order, so the whole text and each letter can be animated.
        const animated = createStoryboard(generator => {
            generator.configureContext(null, { mapsetPath: root });
            const layer = generator.getLayer('Foreground');

            const text = layer.createText('HELLO', { x: 320, y: 240 }, TextUnit.Letter, style, {
                anchor: OsbOrigin.Centre,
            });

            text.fade(0, 1);
            const { sprites: letters } = text.sprites();

            for (let index = 0; index < letters.length; index++) {
                const letter = text.getSprite(index);
                const start = index * 80;
                letter.fade(OsbEasing.OutQuad, start, start + 300, 0, 1);
                letter.moveY(OsbEasing.OutBack, start, start + 300, 260, 240);
                letter.dispose();
            }

            // Switch the first letter's texture at 1000 ms with a hard cut: the old sprite
            // ends and a new one continues from the same state.
            const first = text.getSprite(0);
            first.switchTexture(1000, letters[1]!.texturePath);
            first.dispose();
            text.dispose();

            return {
                letters: letters.length,
                sprites: generator.spriteCount(),
            };
        });

        // Text can also be laid out from a prepared glyph atlas (one sprite per glyph).
        const atlas = {
            lineHeight: 16,
            glyphs: {
                A: { sprite: 'sb/a.png', advance: 12, width: 10, height: 12 },
                B: { sprite: 'sb/b.png', advance: 11, width: 10, height: 12 },
            },
        };

        const layout = client.text.layout('AB', atlas);
        const plane = client.text.plane('AB', atlas);

        console.log({
            layout: layout.glyphs.length,
            plane: plane.kind,
            size: [metrics.width, metrics.height],
            lines: metrics.lines.length,
            image: [image.width, image.height],
            words: words.units.map(unit => unit.text),
            vertical: [vertical.width, vertical.height],
            animated,
        });
    } finally {
        await client.io.removeDirAll(root);
    }
}

await main();
