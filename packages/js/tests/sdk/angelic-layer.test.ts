import { readFileSync } from 'node:fs';
import { join } from 'node:path';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

import { createClient } from '@tochii/osb-sdk-js';

import { buildAngelicLayer } from '../../../../examples/typescript/storyboard/angelic';
import { Parsing, type Storyboard } from '../../src/index';

const root = fileURLToPath(new URL('../../../../', import.meta.url));

interface LayerSummary {
    sprites: number;
    commands: number;
    paths: string[];
    start: number;
    end: number;
}

function summarize(storyboard: Storyboard) {
    const layers = new Map<string, LayerSummary>();
    for (const layer of storyboard.layers) {
        const summary: LayerSummary = {
            sprites: layer.sprites.length,
            commands: 0,
            paths: [],
            start: Infinity,
            end: -Infinity,
        };
        const paths = new Set<string>();
        const addTime = (time: number) => {
            summary.start = Math.min(summary.start, time);
            summary.end = Math.max(summary.end, time);
        };
        for (const sprite of layer.sprites) {
            paths.add(sprite.texturePath.replaceAll('\\', '/'));
            const commands = [
                ...sprite.commands,
                ...(sprite.loops ?? []),
                ...(sprite.triggers ?? []),
            ];
            summary.commands += commands.length;
            for (const command of commands) {
                addTime(command.startTime);
                addTime(command.endTime);
            }
        }
        summary.paths = [...paths].sort();
        layers.set(layer.osbLayer, summary);
    }
    const list = [...layers.values()];
    return {
        layers,
        sprites: list.reduce((total, layer) => total + layer.sprites, 0),
        commands: list.reduce((total, layer) => total + layer.commands, 0),
    };
}

function within(actual: number, expected: number, tolerance: number): boolean {
    if (expected === 0) return actual === 0;
    return Math.abs(actual - expected) <= Math.ceil(expected * tolerance);
}

describe('Angelic Layer storyboard pipeline', { timeout: 120_000 }, () => {
    it('recreates the fixture layers, paths, counts and time ranges structurally', async () => {
        const text = readFileSync(join(root, 'fixtures/storyboards/2301567/2301567.osb'), 'utf8');
        const fixture = await Parsing.parseStoryboard({ text });
        const actual = await buildAngelicLayer(createClient());

        const expected = summarize(fixture);
        const built = summarize(actual);
        expect(expected.sprites).toBe(6650);
        // 186187 authored entries; loop detection collapses a 60-command fade run
        // in the fixture into one loop group.
        expect(expected.commands).toBe(186128);

        expect([...actual.layers.map(layer => layer.osbLayer)].sort()).toEqual(
            [...fixture.layers.map(layer => layer.osbLayer)].sort()
        );
        for (const [layerName, expectedLayer] of expected.layers) {
            const builtLayer = built.layers.get(layerName)!;
            // Runtime-rendered text writes generated `sb/lyrics/text-*.png` units, so
            // compare the authored asset paths and the runtime text unit count.
            const isLyricsTexture = (path: string) => path.startsWith('sb/lyrics/');
            expect(
                builtLayer.paths.filter(path => !isLyricsTexture(path)),
                `${layerName} paths`
            ).toEqual(expectedLayer.paths.filter(path => !isLyricsTexture(path)));
            expect(
                builtLayer.paths.filter(isLyricsTexture).length,
                `${layerName} lyric text paths`
            ).toBe(expectedLayer.paths.filter(isLyricsTexture).length);
            if (expectedLayer.sprites === 0) continue;
            expect(
                within(builtLayer.sprites, expectedLayer.sprites, 0.1),
                `${layerName} sprites: ${builtLayer.sprites} vs ${expectedLayer.sprites}`
            ).toBe(true);
            expect(
                within(builtLayer.commands, expectedLayer.commands, 0.2),
                `${layerName} commands: ${builtLayer.commands} vs ${expectedLayer.commands}`
            ).toBe(true);
            expect(
                Math.abs(builtLayer.start - expectedLayer.start),
                `${layerName} start`
            ).toBeLessThan(1000);
            expect(Math.abs(builtLayer.end - expectedLayer.end), `${layerName} end`).toBeLessThan(
                1000
            );
        }
        expect(within(built.sprites, expected.sprites, 0.1)).toBe(true);
        expect(within(built.commands, expected.commands, 0.2)).toBe(true);
    });
});
