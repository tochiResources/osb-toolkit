import { mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { afterAll, describe, expect, it } from 'vitest';

import { OsbEasing, SamplingAlgorithm, TextUnit, createStoryboard } from '../../src/index';

const mapset = mkdtempSync(join(tmpdir(), 'osbtk-generate-test-'));
afterAll(() => rmSync(mapset, { recursive: true, force: true }));

describe('generate options', () => {
    it('defaults generation and the context to multithreaded', async () => {
        const result = await createStoryboard(async generator => {
            const defaults = await generator.createGenerateOptions();
            const serial = await generator.createGenerateOptions({ multithreaded: false });
            const context = await generator.contextInfo();
            return { defaults, serial, context };
        });
        expect(result.defaults.multithreaded).toBe(true);
        expect(result.serial.multithreaded).toBe(false);
        expect(result.context.multithreaded).toBe(true);
    });

    it('creates sampling and option models through the Generator factories', async () => {
        const result = await createStoryboard(async generator => {
            const move = await generator.createSamplingMove(SamplingAlgorithm.EasingFit, 0.5);
            const all = await generator.createSampling(SamplingAlgorithm.Visvalingam, 8);
            const offset = await generator.createCommandOffset(500);
            const loop = await generator.createCommandLoop(2, null, ['fade']);
            const intensity = await generator.createEasingIntensity(2, ['move']);
            const configured = await generator.configureSamplingFade(SamplingAlgorithm.Raw);
            return { move, all, offset, loop, intensity, configured };
        });
        expect(result.move).toMatchObject({ algorithm: 'EasingFit', tolerance: 0.5 });
        expect(result.all).toMatchObject({ algorithm: 'Visvalingam', timeStep: 8 });
        expect(result.offset).toMatchObject({ offset: 500 });
        expect(result.loop).toMatchObject({ count: 2, kinds: ['fade'] });
        expect(result.intensity).toMatchObject({ intensity: 2, kinds: ['move'] });
        expect(result.configured.fade).toMatchObject({ algorithm: 'Raw' });
    });

    it('writes layer objects in creation order and applies the options', async () => {
        const sprites = await createStoryboard(async generator => {
            await generator.configureContext(null, { mapsetPath: mapset });
            const layer = await generator.getLayer2d('Foreground');
            const first = await layer.createSprite('sb/a.png');
            await first.fade(0, 1000, 0, 1);
            const text = await layer.createText('ab', { x: 100, y: 100 }, TextUnit.Letter, {
                size: 16,
            });
            await text.move(OsbEasing.OutCubic, 0, 1000, { x: 100, y: 100 }, { x: 300, y: 200 });
            const last = await layer.createSprite('sb/b.png');
            await last.fade(0, 1000, 0, 1);
            const options = await generator.createGenerateOptions({
                sampling: {
                    move: await generator.createSamplingMove(SamplingAlgorithm.EasingFit, 0.5),
                },
                exclude: await generator.createGenerateFilter({ texturePaths: ['sb/b.png'] }),
                offsets: [await generator.createCommandOffset(1000)],
            });
            const storyboard = await generator.generate(options);
            return storyboard.layers
                .filter(layer => layer.osbLayer === 'Foreground')
                .flatMap(layer => layer.sprites)
                .filter(sprite => !sprite.exclude);
        });
        expect(sprites.map(sprite => sprite.texturePath)[0]).toBe('sb/a.png');
        expect(sprites).toHaveLength(3);
        const moves = sprites[1]!.commands.filter(command => command.kind === 'move');
        expect(moves.length).toBeLessThanOrEqual(2);
        expect(moves[0]).toMatchObject({ startTime: 1000 });
    });

    it('applies the post-process to the stored objects with applyGenerate', async () => {
        const commands = await createStoryboard(async generator => {
            await generator.configureContext(null, { mapsetPath: mapset });
            const layer = await generator.getLayer2d('Foreground');
            const sprite = await layer.createSprite('sb/dot.png');
            await sprite.fade(0, 1000, 0, 1);
            await sprite.configure({ activeSpans: [{ inPoint: 250, outPoint: 750 }] });
            await generator.applyGenerate({ offsets: [{ offset: 1000 }] });
            return (await sprite.commands()).commands;
        });
        const times = commands.map(command => command.startTime);
        expect(Math.min(...times)).toBe(1250);
    });
});
