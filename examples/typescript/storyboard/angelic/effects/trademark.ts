// Intro trademark card and its orbiting particles for the Angelic Layer
// pipeline.

import {
    Color4,
    CoreMath,
    OsbEasing,
    OsbOrigin,
    StoryboardField,
    type Generator,
} from '@tochii/osb-sdk-js';

export function addTrademark(generator: Generator) {
    // ## Trademark card

    generator.seed(0);
    const layer = generator.getLayer2d('trademark', 'Background');
    const startTime = 0;
    const logoWidth = 258;
    const logoHeight = 120;

    const bg = layer.createSprite({
        texturePath: 'sb/trademark/p.png',
        origin: OsbOrigin.Centre,
    });

    bg.move(startTime - 10000, { x: 320, y: 240 });

    const logo = layer.createSprite({
        texturePath: 'sb/trademark/tochi.png',
        origin: OsbOrigin.Centre,
    });

    // The logo, a shadow copy behind it and two masks that wipe across it.
    const logo2 = layer.createSprite({
        texturePath: 'sb/trademark/tochi2.png',
        origin: OsbOrigin.Centre,
    });

    const mask = layer.createSprite({
        texturePath: 'sb/trademark/p.png',
        origin: OsbOrigin.Centre,
    });

    const mask2 = layer.createSprite({
        texturePath: 'sb/trademark/p.png',
        origin: OsbOrigin.Centre,
    });

    generator
        .getLayer('trademark', 'Background')
        .createSample('sb/trademark/voicetag2.ogg', startTime - 10000, 90);

    bg.scaleVec(startTime - 10000, {
        x: StoryboardField.WidthWidescreen,
        y: StoryboardField.Height,
    });
    bg.fade(startTime - 10000, startTime - 9000, 0, 1);
    bg.fade(startTime - 800, startTime, 1, 0);
    const position = { x: 320, y: 240 };
    logo2.move(startTime - 7200, position);
    logo2.color(startTime - 7200, Color4.Black);
    logo2.scale(OsbEasing.OutSine, startTime - 7200, startTime - 6300, 0.4, 0.5);
    logo2.fade(startTime - 7200, startTime - 6800, 0, 0.4);
    logo2.fade(startTime - 7200, startTime - 6300, 0.4, 0);
    logo.move(startTime - 7200, position);
    logo.scale(OsbEasing.OutBack, startTime - 7200, startTime - 6300, 0.6, 0.5);
    logo.fade(startTime - 7200, startTime - 6300, 0, 1);
    logo.fade(startTime - 1300, startTime - 800, 1, 0);

    // ## Orbiting particles

    const sTime = startTime - 9000;
    const stop = startTime - 7200;

    // Particles fly in from outside the screen, gather around the logo, then burst outward when it
    // appears.
    const particleLayer = generator.getLayer2d('trademark particles', 'Background');

    for (let index = 0; index < 50; index++) {
        const sprite = particleLayer.createSprite({
            texturePath: 'sb/trademark/c.png',
            origin: OsbOrigin.Centre,
        });

        const radiusStart = generator.randomInt(600, 854).value;
        const radiusEnd = generator.randomInt(200, 400).value;
        const angle = generator.random(0, Math.PI * 2);

        const startPos = {
            x: 320 + Math.cos(angle) * radiusStart,
            y: 240 + Math.sin(angle) * radiusStart,
        };

        const center = { x: 320 + Math.cos(angle), y: 240 + Math.sin(angle) };

        const endPos = {
            x: 320 + Math.cos(angle) * radiusEnd,
            y: 240 + Math.sin(angle) * radiusEnd,
        };

        const fade = generator.random(0.2, 1);
        const scale = generator.random(0.1, 0.5);
        const delay = generator.randomInt(0, 2000).value;
        sprite.scale(sTime - 1000, scale);
        sprite.scale(sTime + delay, stop, scale, scale * generator.random(1.5, 4));
        sprite.scale(stop, scale);
        sprite.color(sTime - 1000, Color4.Black);
        sprite.move(OsbEasing.OutSine, sTime - 1000, sTime + delay, startPos, center);
        sprite.move(OsbEasing.OutElastic, stop, stop + 2000, center, endPos);
        sprite.fade(sTime - generator.randomInt(500, 1000).value, sTime, 0, fade);
        sprite.fade(startTime - 1300, startTime - 800, fade, 0);
        mask.rotate(stop + 1400, CoreMath.radians(20));
        mask.scaleVec(stop + 1400, { x: 30, y: logoHeight * 0.5 + 30 });

        mask.move(
            OsbEasing.InOutExpo,
            stop + 1400,
            stop + 2900,
            { x: 320 + logoWidth / 2.7, y: 235 },
            { x: 320 - logoWidth / 2.7, y: 235 }
        );

        mask2.rotate(stop + 2500, CoreMath.radians(100));
        mask2.scaleVec(stop + 2500, { x: 30, y: logoWidth * 0.5 + 30 });

        mask2.move(
            OsbEasing.InOutExpo,
            stop + 2500,
            stop + 4000,
            { x: 320, y: 235 - logoHeight * 0.5 },
            { x: 320, y: 235 + logoHeight * 0.5 }
        );
    }
}
