// Live 2D main effect for the Angelic Layer pipeline: background swaps,
// flares, god rays, smoke and the vignette.

import {
    Color4,
    CoreMath,
    OsbEasing,
    OsbOrigin,
    StoryboardField,
    type Generator,
} from '@tochii/osb-sdk-js';

export function addMain(generator: Generator) {
    // ## Setup

    generator.seed(0);

    const layer = (name: string, osbLayer: 'Background' | 'Foreground' | 'Overlay') =>
        generator.getLayer2d(name, osbLayer);

    const mainLayer = layer('main', 'Background');

    const centered = mainLayer.createSprite({
        texturePath: 'centered.jpg',
        origin: OsbOrigin.Centre,
    });

    centered.move(0, { x: 320, y: 240 });
    centered.fade(0, 0);

    // Section times in milliseconds: the intro, the kiai sections and the outro.
    const introStart = 885;
    const introStart2 = 26340;
    const introEnd = 59067;
    const outroStart = 291795;
    const outroEnd = 320885;
    const kiaiStart = 204522;
    const kiaiEnd = 233613;
    const kiaiEnd2 = 262704;
    const fadeTime = 200;
    const smokeCount = 100;
    const smokeSize = 0.5;
    const godraysWidth = 640;
    const godraysAngle = 10;
    const vignetteOpacity = 0.5;

    // ## Builders

    const background = (start: number, end: number, opacity = 1, fadeOut = true) => {
        const sprite = layer('bg', 'Background').createSprite({
            texturePath: 'sb/bg.jpg',
            origin: OsbOrigin.Centre,
        });

        sprite.move(start, { x: 320, y: 240 });
        const scale = StoryboardField.Height / 1080;
        const realFadeTime = fadeOut ? fadeTime : 0;
        sprite.fade(start, opacity);
        sprite.fade(end, end + realFadeTime, opacity, 0);
        sprite.scale(start, scale);
    };

    // The character art, anchored at the bottom. The intro copy sits on a background layer so the
    // flare draws over it.
    const girl = (
        start: number,
        end: number,
        opacity = 1,
        fadeIn = 0,
        layerName = 'girl',
        fadeOut = true
    ) => {
        const sprite = layer(
            layerName,
            layerName === 'girl' ? 'Foreground' : 'Background'
        ).createSprite({
            texturePath: 'sb/girl_faded.png',
            origin: OsbOrigin.BottomCentre,
        });

        const scale = (StoryboardField.Height / 901) * 0.88;
        const realFadeTime = fadeOut ? fadeTime : 0;
        sprite.fade(start, start + fadeIn, 0, opacity);
        sprite.fade(end, end + realFadeTime, opacity, 0);
        sprite.scale(start, scale);
        sprite.move(start, { x: 350, y: 480 });
    };
    // ## Flares and smoke

    const lightFlareCenter = (
        start: number,
        end: number,
        opacity = 0.3,
        fadeIn = 0,
        scale = 1,
        flicker = false,
        flickerIntensity = 1.5,
        fadeOut = true
    ) => {
        const sprite = layer('flare center', 'Foreground').createSprite({
            texturePath: 'sb/flare1.jpg',
            origin: OsbOrigin.Centre,
        });

        const realFadeTime = fadeOut ? fadeTime : 0;
        sprite.additive(start, end + realFadeTime);
        sprite.rotate(start, end, 0, Math.PI * 2);

        if (flicker) {
            const timeStep = Math.trunc(generator.beatDurationAt(start));
            const flickerEnd = end - fadeTime > 319295 ? 319295 : end - fadeTime;

            for (let time = start; time < flickerEnd; time += timeStep) {
                sprite.fade(time, time + timeStep, opacity, opacity / flickerIntensity);
            }

            sprite.fade(end - fadeTime, end, opacity, 0);
        } else {
            sprite.fade(start, start + fadeIn, 0, opacity);
            sprite.fade(end, end + realFadeTime, opacity, 0);
        }

        sprite.scale(start, scale);
        sprite.move(start, { x: 320, y: 200 });
    };

    // A flare that pulses once per beat: a loop group repeats one fade for the length of the
    // window.
    const lightFlareHighlight = (start: number, end: number) => {
        const opacity = 0.8;
        const length = end - start;
        const beatDuration = generator.beatDurationAt(start);
        const loopCount = Math.max(1, Math.floor(length / beatDuration));

        const sprite = layer('flare highlight', 'Overlay').createSprite({
            texturePath: 'sb/flare2.jpg',
            origin: OsbOrigin.Centre,
        });

        sprite.additive(start, end);
        sprite.startLoopGroup(loopCount, { startTime: start });
        sprite.fade(0, beatDuration, opacity, opacity * 0.4);
        sprite.endGroup();
        sprite.scale(start, 1.5);
        sprite.move(start, { x: 320, y: 450 });
    };

    // Smoke clouds: each gets a random texture, size, opacity, height and drift across the screen,
    // starting in the first half of the window.
    const smoke = (
        start: number,
        end: number,
        cloudCount: number,
        divider: number,
        scale: number,
        opacity = 1,
        layerName = 'smoke bottom'
    ) => {
        const duration = end - start;
        const target = layer(layerName, layerName === 'smoke top' ? 'Overlay' : 'Background');

        for (let index = 0; index < cloudCount; index++) {
            const randomFade = generator.random(0.05, 0.2) * opacity;
            const randomizeScale = generator.random(0.8, 1.5);
            const randomStartTime = generator.randomInt(
                start,
                start + Math.floor(duration / 2)
            ).value;

            const randomEndTime = generator.randomInt(
                randomStartTime + 10000,
                randomStartTime + 10000 + Math.floor(duration / divider)
            ).value;

            const sprite = target.createSprite({
                texturePath: `sb/smoke/s${generator.randomInt(0, 8).value}.png`,
                origin: OsbOrigin.Centre,
            });

            sprite.additive(randomStartTime, randomEndTime);
            sprite.color(randomStartTime, Color4(0.5266665, 0.8390663, 1, 1));
            sprite.scale(randomStartTime, scale * randomizeScale);
            sprite.fade(randomStartTime, randomStartTime + 2000, 0, randomFade);
            if (randomEndTime < end)
                sprite.fade(randomEndTime - 2000, randomEndTime, randomFade, 0);
            else sprite.fade(end, end + 1000, randomFade, 0);
            const y = generator.randomInt(300, 500).value;

            sprite.move(
                randomStartTime,
                randomEndTime,
                { x: generator.randomInt(-107, 747).value, y },
                { x: generator.randomInt(-107, 747).value, y }
            );
        }
    };

    // Darkened screen edges, stretched to the widescreen playfield.
    const vignette = (start: number, end: number, fadeInTime: number, fadeOutTime: number) => {
        const sprite = layer('vignette', 'Overlay').createSprite({
            texturePath: 'sb/vignette.png',
            origin: OsbOrigin.Centre,
        });

        sprite.move(start, { x: 320, y: 240 });
        sprite.fade(start, start + fadeInTime, 0, vignetteOpacity);
        sprite.fade(end - fadeOutTime, end, vignetteOpacity, 0);

        sprite.scaleVec(start, {
            x: StoryboardField.WidthWidescreen / 1920,
            y: StoryboardField.Height / 1080,
        });
    };

    // Light rays hanging from the top edge, swinging side to side in a loop.
    const godRays = (start: number, end: number, layerName: string) => {
        const lightCount = 4;
        const length = end - start;
        const duration = generator.randomInt(8000, 16000).value;

        for (let index = 0; index < lightCount; index++) {
            const posX = Math.trunc(godraysWidth / lightCount);
            const posXOffset = Math.abs(854 - godraysWidth) / 2;

            const rotationStart = CoreMath.radians(
                90 + generator.randomInt(-godraysAngle, godraysAngle).value
            );

            const rotationEnd = CoreMath.radians(
                90 + generator.randomInt(-godraysAngle * 2, godraysAngle).value
            );

            const sprite = layer(layerName, 'Foreground').createSprite({
                texturePath: 'sb/godray.png',
                origin: OsbOrigin.CentreLeft,
            });

            sprite.move(start, {
                x: posXOffset + posX * index,
                y: -50,
            });

            sprite.scaleVec(start, { x: 0.5 * 1.5, y: 1 * 1.5 });
            sprite.additive(start, end);
            sprite.fade(start, start + fadeTime, 0, 0.35);
            sprite.fade(end - fadeTime, end, 0.35, 0);
            sprite.color(start, Color4.White);
            sprite.startLoopGroup(Math.trunc(length / duration), { startTime: start });
            sprite.rotate(OsbEasing.InOutSine, 0, duration / 2, rotationStart, rotationEnd);
            sprite.rotate(OsbEasing.InOutSine, duration / 2, duration, rotationEnd, rotationStart);
            sprite.endGroup();
        }
    };

    // ## Render calls

    background(introStart, introEnd, 0.1, false);
    background(kiaiStart, kiaiEnd2, 1);
    background(outroStart, outroEnd, 0.1);
    girl(introStart, introEnd, 0.3, 3000, 'girl intro', false);
    girl(kiaiStart, kiaiEnd2);
    girl(outroStart, outroEnd, 0.3);
    lightFlareCenter(introStart, introEnd, 0.8, 3000, 0.5, false, 1.5, false);
    lightFlareCenter(kiaiStart, kiaiEnd2);
    lightFlareCenter(outroStart, outroEnd, 0.8, 0, 0.5, true);
    lightFlareHighlight(kiaiStart, kiaiEnd);
    smoke(introStart2, introEnd, smokeCount, 4, smokeSize, 0.6, 'smoke top');
    smoke(kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize * 2);
    smoke(kiaiStart, kiaiEnd2, smokeCount, 4, smokeSize, 1, 'smoke top');
    godRays(kiaiStart, kiaiEnd2, 'godrays');
    const beatDuration = Math.trunc(generator.beatDurationAt(204522));
    vignette(kiaiStart, kiaiEnd2, beatDuration * 3, fadeTime);
    vignette(outroStart, outroEnd, beatDuration * 2, fadeTime);
}
