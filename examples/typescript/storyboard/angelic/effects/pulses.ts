// Full-screen additive pixel pulses for the Angelic Layer pipeline.

import {
    Color4,
    OsbOrigin,
    StoryboardField,
    type Generator,
    type Layer2d,
} from '@tochii/osb-sdk-js';

export function addPulses(generator: Generator) {
    // ## Pulse builders

    generator.seed(0);
    const antiqueWhite = Color4.FromRgba8(250, 235, 215);
    const pulsesLayer = generator.getLayer2d('pulses', 'Overlay');
    const foreground = generator.getLayer2d('pulses foreground', 'Foreground');
    const scale = { x: StoryboardField.WidthWidescreen, y: StoryboardField.Height };

    // A full-screen flash on each hit time that fades out.
    const pulseOut = (
        layer: Layer2d,
        hits: number[],
        fadeTime: number,
        fade: number,
        color: Color4,
        additive = true
    ) => {
        for (const hit of hits) {
            const sprite = layer.createSprite({
                texturePath: 'sb/pixel.png',
                origin: OsbOrigin.Centre,
            });

            sprite.move(hit, { x: 320, y: 240 });
            if (color.r !== 1 || color.g !== 1 || color.b !== 1) sprite.color(hit, color);
            if (additive) sprite.additive(hit, hit + fadeTime);
            sprite.fade(hit, hit + fadeTime, fade, 0);
            sprite.scaleVec(hit, scale);
        }
    };

    // A full-screen glow that fades in and ends on each hit time.
    const pulseIn = (
        layer: Layer2d,
        hits: number[],
        fadeTime: number,
        fade: number,
        color: Color4,
        additive = true
    ) => {
        for (const hit of hits) {
            const sprite = layer.createSprite({
                texturePath: 'sb/pixel.png',
                origin: OsbOrigin.Centre,
            });

            sprite.move(hit - fadeTime, { x: 320, y: 240 });
            if (color.r !== 1 || color.g !== 1 || color.b !== 1) sprite.color(hit, color);
            if (additive) sprite.additive(hit - fadeTime, hit);
            sprite.fade(hit - fadeTime, hit, 0, fade);
            sprite.scaleVec(hit, scale);
        }
    };
    // ## Pulse schedule

    const beatDuration = Math.trunc(generator.beatDurationAt(204522));

    pulseOut(
        pulsesLayer,
        [73613, 88158, 103158, 219067, 233613, 248158, 277249, 291795],
        1000,
        0.35,
        antiqueWhite
    );

    pulseIn(pulsesLayer, [117249], 500, 0.35, antiqueWhite);
    pulseOut(pulsesLayer, [117249], 3000, 0.35, antiqueWhite);
    pulseOut(pulsesLayer, [175431], 5000, 0.15, antiqueWhite);
    pulseOut(pulsesLayer, [189976], 5000, 0.05, antiqueWhite);
    pulseIn(foreground, [59067], beatDuration * 4, 1, Color4.White, false);
    pulseOut(foreground, [59067], beatDuration * 4, 0.35, antiqueWhite);
    pulseIn(foreground, [204522], beatDuration * 4, 1, Color4.White, false);
    pulseOut(foreground, [204522], beatDuration * 3, 1, Color4.White, false);
    pulseOut(pulsesLayer, [204522], beatDuration * 3, 0.35, antiqueWhite);
}
