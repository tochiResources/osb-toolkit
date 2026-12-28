// Reusable 2D particle effect (slow particles and feather bursts) for the
// Angelic Layer pipeline.

import { join } from 'node:path';

import {
    Color4,
    CoreColor,
    CoreMath,
    CoreOrigin,
    OsbEasing,
    OsbOrigin,
    type Client,
    type Generator,
    type Vector2,
} from '@tochii/osb-sdk-js';

import { MAPSET_DIRECTORY } from '../beatmap';

export interface ParticleOptions {
    path: string;
    origin: OsbOrigin;
    scale: Vector2;
    rotation: number;
    color: Color4;
    colorVariance: number;
    additive: boolean;
    particleCount: number;
    lifetime: number;
    spawnOrigin: Vector2;
    spawnSpread: number;
    angle: number;
    cutoffAtY: number;
    angleSpread: number;
    speed: number;
    easing: OsbEasing;
    layerName: string;
    osbLayer: 'Background' | 'Foreground' | 'Overlay';
    varyingSpeed?: boolean;
    feather?: boolean;
}

// ## Particle presets

export const FEATHER_A: ParticleOptions = {
    path: 'sb/feather/feather1.png',
    origin: OsbOrigin.Centre,
    scale: { x: 0.05, y: 0.05 },
    rotation: 360,
    color: Color4(0.7372549, 0.9333334, 1, 0.1),
    colorVariance: 0.2,
    additive: true,
    particleCount: 200,
    lifetime: 5000,
    spawnOrigin: { x: 320, y: 200 },
    spawnSpread: 100,
    angle: -20,
    cutoffAtY: 0,
    angleSpread: 20,
    speed: 50,
    easing: OsbEasing.None,
    layerName: 'feathers',
    osbLayer: 'Foreground',
    varyingSpeed: true,
    feather: true,
};

export const FEATHER_B: ParticleOptions = {
    ...FEATHER_A,
    color: Color4(0.7399999, 0.93500006, 1, 0.10333328),
    colorVariance: 0.6,
    angle: -160,
};

export const SLOW_OPTIONS: ParticleOptions = {
    path: 'sb/p.png',
    origin: OsbOrigin.Centre,
    scale: { x: 0.01, y: 0.01 },
    rotation: 0,
    color: Color4.White,
    colorVariance: 0,
    additive: true,
    particleCount: 150,
    lifetime: 10000,
    spawnOrigin: { x: 320, y: 480 },
    spawnSpread: 360,
    angle: -90,
    cutoffAtY: 300,
    angleSpread: 60,
    speed: 10,
    easing: OsbEasing.None,
    layerName: '',
    osbLayer: 'Background',
};

export const PARTICLE_BOTTOM: ParticleOptions = {
    ...SLOW_OPTIONS,
    path: 'sb/p.png',
    scale: { x: 0.005, y: 0.005 },
    particleCount: 200,
    speed: 50,
    layerName: 'particles bottom',
    osbLayer: 'Background',
};

export const PARTICLE_TOP: ParticleOptions = {
    ...PARTICLE_BOTTOM,
    scale: { x: 0.01, y: 0.01 },
    particleCount: 100,
    layerName: 'particles top',
    osbLayer: 'Overlay',
};

export function addParticleEffect(
    generator: Generator,
    client: Client,
    seed: number | null,
    start: number,
    end: number,
    options: ParticleOptions
) {
    if (seed !== null) generator.seed(seed);
    const audioDuration = generator.audioDuration();
    if (audioDuration > 0) end = Math.min(end, audioDuration);
    start = Math.min(start, end);
    const duration = end - start;
    // ## Particle loop

    const loopCount = Math.max(1, Math.floor(duration / options.lifetime));
    const layer = generator.getLayer2d(options.layerName || options.osbLayer, options.osbLayer);

    for (let index = 0; index < options.particleCount; index++) {
        // Spawn at a random point around the emitter and fly at the emitter's angle, give or take
        // half its spread.
        const spawnAngle = generator.random(0, Math.PI * 2);
        const spawnDistance = CoreMath.sqrt(generator.random(0, 1)) * options.spawnSpread;
        const speed = options.varyingSpeed
            ? options.speed * generator.random(0.5, 1.5)
            : options.speed;

        const moveAngle = CoreMath.radians(
            options.angle + generator.random(-options.angleSpread, options.angleSpread) * 0.5
        );

        const moveDistance = speed * options.lifetime * 0.001;
        const spriteRotation = moveAngle + CoreMath.radians(options.rotation);

        const startPosition = {
            x: options.spawnOrigin.x + Math.cos(spawnAngle) * spawnDistance,
            y: options.spawnOrigin.y + Math.sin(spawnAngle) * spawnDistance,
        };

        const endPositionReal = {
            x: startPosition.x + Math.cos(moveAngle) * moveDistance,
            y: startPosition.y + Math.sin(moveAngle) * moveDistance,
        };

        const endPosition = {
            x: endPositionReal.x,
            y: CoreMath.clamp(endPositionReal.y, options.cutoffAtY, 1000),
        };

        const loopDuration = duration / loopCount;
        const startTime = start + (index * loopDuration) / options.particleCount;
        const endTime = startTime + loopDuration * loopCount;
        let scale: Vector2;

        if (options.feather) {
            scale = {
                x: options.scale.x * generator.random(0.5, 1.5),
                y: options.scale.y * generator.random(0.5, 1.5),
            };
        } else {
            const shift = generator.random(0.5, 1.2);
            scale = { x: options.scale.x * shift, y: options.scale.y * shift };
        }

        const featherIndex = options.feather ? generator.randomInt(1, 4).value : 0;
        const flipH = options.feather ? generator.randomInt(0, 20).value : 0;
        const path = options.feather ? `sb/feather/feather${featherIndex}.png` : options.path;
        const bitmap = client.image.info(join(MAPSET_DIRECTORY, path));
        const size = { x: bitmap.width * scale.x, y: bitmap.height * scale.y };
        const originVector = CoreOrigin.getOriginVector(options.origin, size.x, size.y);

        // Skip a particle whose whole flight stays off screen.
        let visible = false;

        for (let time = 0; time < loopDuration; time += 200) {
            const progress = loopDuration === 0 ? 0 : time / loopDuration;

            const position = {
                x: CoreMath.lerp(startPosition.x, endPosition.x, progress),
                y: CoreMath.lerp(startPosition.y, endPosition.y, progress),
            };

            if (CoreOrigin.inScreenBounds(position, size, spriteRotation, originVector)) {
                visible = true;
                break;
            }
        }

        if (!visible) continue;
        let color: Color4 = options.color;

        if (options.colorVariance > 0) {
            // Vary the saturation and lightness around the base color, keeping the hue.
            const variance = CoreMath.clamp(options.colorVariance, 0, 1);
            const hsba = CoreColor.toHsl(color);
            const sMin = Math.max(0, hsba.y - variance * 0.5);
            const sMax = Math.min(sMin + variance, 1);
            const vMin = Math.max(0, hsba.z - variance * 0.5);
            const vMax = Math.min(vMin + variance, 1);

            color = CoreColor.fromHsl({
                x: hsba.x,
                y: generator.random(sMin, sMax),
                z: generator.random(vMin, vMax),
                w: color.a,
            });
        }

        const sprite = layer.createSprite({
            texturePath: path,
            origin: options.origin,
        });

        if (options.feather) {
            if (spriteRotation !== 0) {
                sprite.rotate(
                    startTime,
                    endTime,
                    generator.random(-spriteRotation, spriteRotation),
                    generator.random(-spriteRotation, spriteRotation)
                );
            }
        } else if (spriteRotation !== 0) {
            sprite.rotate(startTime, spriteRotation);
        }

        if (color.r !== 1 || color.g !== 1 || color.b !== 1) sprite.color(startTime, color);

        if (scale.x !== 1 || scale.y !== 1) {
            if (scale.x !== scale.y) sprite.scaleVec(startTime, scale);
            else sprite.scale(startTime, scale.x);
        }

        if (options.additive) sprite.additive(startTime, endTime);
        if (options.feather && flipH > 10) sprite.flipH(startTime, endTime);
        sprite.startLoopGroup(loopCount, { startTime });
        sprite.fade(OsbEasing.Out, 0, loopDuration * 0.2, 0, color.a);
        sprite.fade(OsbEasing.In, loopDuration * 0.8, loopDuration, color.a, 0);
        sprite.move(options.easing, 0, loopDuration, startPosition, endPosition);
        sprite.endGroup();
    }
}
