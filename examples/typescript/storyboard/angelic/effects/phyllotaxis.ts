// 2D phyllotaxis (golden-spiral) feather swirls for the Angelic Layer
// pipeline.

import { Color4, CoreMath, OsbOrigin, StoryboardField, type Generator } from '@tochii/osb-sdk-js';

export function addPhyllotaxis(generator: Generator) {
    // ## Backdrop

    generator.seed(2);
    const layer = generator.getLayer2d('phyllotaxis', 'Background');
    const startTime = 262704;
    const endTime = 291795;

    const bg = layer.createSprite({
        texturePath: 'sb/pixel.png',
        origin: OsbOrigin.Centre,
    });

    bg.move(startTime, { x: 320, y: 240 });

    bg.scaleVec(startTime, {
        x: StoryboardField.WidthWidescreen,
        y: StoryboardField.Height,
    });

    bg.fade(startTime, startTime + 150, 0, 1);
    bg.fade(endTime, endTime + 1500, 1, 0);

    const overlay = layer.createSprite({
        texturePath: 'sb/highlight.png',
        origin: OsbOrigin.Centre,
    });

    overlay.move(startTime, { x: 320, y: 240 });
    overlay.scale(startTime, 0.6);
    overlay.color(startTime, Color4.FromRgba8(233, 233, 233));
    overlay.fade(startTime, startTime + 1500, 0, 1);
    overlay.fade(endTime, endTime + 50, 1, 0);
    // ## Feather spirals

    const duration = endTime - startTime;

    // Feather spirals: each spiral places its feathers like seeds in a sunflower (radius grows with
    // the square root of the index), turning slowly over time. The path is sampled every
    // `smoothness` ms.
    const smoothness = 5000;

    for (let amount = 0; amount < 15; amount++) {
        const start = startTime + generator.randomInt(0, Math.floor(duration / 6)).value;
        const end = endTime - generator.randomInt(0, Math.floor(duration / 6)).value;
        const count = generator.randomInt(40, 70).value;
        const angle = generator.random(-5.0, 6.0);
        const angleRadians = CoreMath.radians(angle);
        const spacing = generator.randomInt(5, 20).value;

        const center = {
            x: generator.randomInt(100, 600).value,
            y: generator.randomInt(50, 430).value,
        };

        const points: { time: number; x: number; y: number }[][] = Array.from(
            { length: count },
            () => []
        );

        const oppositeAngle = angle <= 0;
        const angleStep = 0.000001;

        for (let index = 0; index < count; index++) {
            const radius = spacing * Math.sqrt(index);

            for (let t = start; t < end; t += smoothness) {
                const theta = index * (angleRadians + angleStep * (start - t));
                const actual = oppositeAngle ? -theta : theta;

                points[index]!.push({
                    time: t,
                    x: radius * Math.cos(actual) + center.x,
                    y: radius * Math.sin(actual) + center.y,
                });
            }
        }

        for (let index = 0; index < count; index++) {
            const sprite = layer.createSprite({
                texturePath: `sb/feather/feather${generator.randomInt(2, 4).value}.png`,
                origin: OsbOrigin.Centre,
            });

            // Feathers appear one after another, 10 ms apart, and leave in reverse order.
            const timePerSprite = 10;
            sprite.fade(start + timePerSprite * index - 200, start + timePerSprite * index, 0, 1);
            sprite.fade(end - timePerSprite * index - 200, end - timePerSprite * index, 1, 0);
            const frames = points[index]!;

            for (let frame = 0; frame < frames.length - 1; frame++) {
                const a = frames[frame]!;
                const b = frames[frame + 1]!;
                sprite.move(a.time, b.time, { x: a.x, y: a.y }, { x: b.x, y: b.y });
            }

            const scaleMultiplier = generator.random(0.1, 1);
            const realScaling = generator.random(0.03, 0.3);

            sprite.scale(
                start + timePerSprite * index,
                start + timePerSprite * index + 200,
                0.03 * scaleMultiplier,
                realScaling * scaleMultiplier
            );

            const rotationAngle = generator.random(0, 360);
            const rotationRadians = CoreMath.radians(rotationAngle);
            sprite.rotate(start, end, rotationRadians, rotationRadians);
            const black = generator.random(0, 0.25);
            sprite.color(index, Color4(black, black, black, 1));
        }
    }
}
