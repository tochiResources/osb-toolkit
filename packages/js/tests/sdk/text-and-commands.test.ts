import { mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { afterAll, describe, expect, it } from 'vitest';

import { Group, OsbEasing, OsbOrigin, TextUnit, createStoryboard } from '../../src/index';

const mapset = mkdtempSync(join(tmpdir(), 'osbtk-text-test-'));
afterAll(() => rmSync(mapset, { recursive: true, force: true }));

describe('storyboard texts', () => {
    it('returns a disposable group whose sprites are the units in reading order', async () => {
        const result = await createStoryboard(async generator => {
            await generator.configureContext(null, { mapsetPath: mapset });
            const layer = await generator.getLayer('Foreground');
            const text = await layer.createText('hi hi', { x: 320, y: 240 }, TextUnit.Letter, {
                size: 16,
            });
            expect(text).toBeInstanceOf(Group);
            const { sprites } = await text.sprites();
            const first = await text.getSprite(0);
            await first.fade(0, 1);
            first.dispose();
            text.dispose();
            expect(text.isDisposed).toBe(true);
            return { count: sprites.length, paths: sprites.map(sprite => sprite.texturePath) };
        });
        expect(result.count).toBe(4);
        expect(result.paths[0]).toBe(result.paths[2]);
        expect(result.paths[0]).toMatch(/^sb\/text\/text-/);
    });

    it('creates 2D texts as a node with one sprite child per unit', async () => {
        const units = await createStoryboard(async generator => {
            await generator.configureContext(null, { mapsetPath: mapset });
            const layer = await generator.getLayer2d('Foreground');
            const text = await layer.createText('ab', { x: 100, y: 100 }, TextUnit.Letter, {
                size: 16,
            });
            const child = await text.getChild(1);
            return [text.value.children?.length, child.value.sprite?.texturePath];
        });
        expect(units[0]).toBe(2);
        expect(units[1]).toMatch(/^sb\/text\/text-/);
    });
});

describe('layer objects', () => {
    it('writes Layer2d and Layer3d objects and their commands to the storyboard', async () => {
        const layers = await createStoryboard(async generator => {
            await generator.configureContext(null, { mapsetPath: mapset });
            const layer = await generator.getLayer2d('Foreground');
            const sprite = await layer.createSprite('sb/dot.png');
            await sprite.move(OsbEasing.OutQuad, 0, 1000, { x: 0, y: 0 }, { x: 100, y: 50 });
            await sprite.fade(0, 500, 0, 1);
            const text = await layer.createText('ab', { x: 100, y: 100 }, TextUnit.Letter, {
                size: 16,
            });
            await text.move(1000, 2000, { x: 100, y: 100 }, { x: 300, y: 100 });
            const layer3d = await generator.getLayer3d('Overlay');
            const sprite3d = await layer3d.createSprite('sb/dot.png');
            await sprite3d.move(0, 1000, { x: 0, y: 0, z: 0 }, { x: 50, y: 0, z: 0 });
            return (await generator.storyboard()).layers;
        });
        const sprites = (osbLayer: string) =>
            layers.filter(layer => layer.osbLayer === osbLayer).flatMap(layer => layer.sprites);
        const foreground = sprites('Foreground');
        expect(foreground).toHaveLength(3);
        const move = foreground[0]!.commands.find(command => command.kind === 'move');
        expect(move).toMatchObject({ startTime: 0, endTime: 1000, easing: 'OutQuad' });
        expect(foreground.slice(1).every(sprite => sprite.texturePath.startsWith('sb/text/'))).toBe(
            true
        );
        expect(sprites('Overlay')).toHaveLength(1);
    });
});

describe('command forms', () => {
    it('writes instant, span and eased commands with OsbEasing.None by default', async () => {
        const commands = await createStoryboard(async generator => {
            const layer = await generator.getLayer('Foreground');
            const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre);
            await sprite.fade(100, 0.5);
            await sprite.moveX(0, 1000, 0, 100);
            await sprite.fade(200, 400, 0.25, 0.75);
            await sprite.scale(OsbEasing.OutQuad, 0, 500, 1, 2);
            await sprite.additive(200);
            return (await sprite.commands()).commands;
        });
        const fades = commands.filter(command => command.kind === 'fade');
        const moveX = commands.find(command => command.kind === 'moveX');
        const scale = commands.find(command => command.kind === 'scale');
        expect(fades.find(command => command.startTime === 100)).toMatchObject({
            endTime: 100,
            start: { value: 0.5 },
            end: { value: 0.5 },
        });
        expect(fades.find(command => command.startTime === 200)).toMatchObject({
            endTime: 400,
            start: { value: 0.25 },
            end: { value: 0.75 },
        });
        expect(moveX).toMatchObject({
            startTime: 0,
            endTime: 1000,
            start: { value: 0 },
            end: { value: 100 },
        });
        expect(scale).toMatchObject({ easing: 'OutQuad' });
        expect(commands.some(command => command.kind === 'parameter')).toBe(true);
    });
});
