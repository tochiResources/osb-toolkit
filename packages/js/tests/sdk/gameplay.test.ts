import { existsSync, mkdtempSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { afterAll, describe, expect, it } from 'vitest';

import { Parsing, createStoryboard } from '../../src/index';

const mapset = mkdtempSync(join(tmpdir(), 'osbtk-gameplay-test-'));
afterAll(() => rmSync(mapset, { recursive: true, force: true }));

const OSU = `osu file format v14

[General]
AudioFilename: song.wav

[Metadata]
Title:Gameplay
Artist:Test
Creator:Tester
Version:Hard

[Difficulty]
ApproachRate: 8
CircleSize: 4
OverallDifficulty: 7

[TimingPoints]
0,500,4,1,0,80,1,0

[HitObjects]
128,96,500,1,0,0:0:0:0:
256,192,1000,2,0,L|356:192,1,200,0:0:0:0:
256,192,2000,8,0,3000,0:0:0:0:
`;

describe('gameplay layer objects (JS SDK)', () => {
    it('creates hitobjects, cursor and spinners on a Layer with shared options and mods', async () => {
        const result = await createStoryboard(async generator => {
            await generator.configureContext(null, { mapsetPath: mapset });
            const beatmap = await Parsing.parseOsu({ text: OSU });
            const layer = await generator.getLayer('Foreground');
            const hitobjects = await layer.createGameplayHitobjects({
                beatmap,
                mods: ['HD'],
                directory: 'sb/js-gameplay',
                gameplay: { scale: 0.75, elements: { approachCircle: false } },
            });
            const hitSprites = (await hitobjects.sprites()).sprites;
            hitobjects.dispose();

            const overlay = await generator.getLayer('Overlay');
            const cursor = await overlay.createGameplayCursor({
                beatmap,
                mods: ['AP', 'FL'],
                replayMode: 'autopilot',
                directory: 'sb/js-cursor',
            });
            const cursorSprites = (await cursor.sprites()).sprites;
            cursor.dispose();

            const spinnerLayer = await generator.getLayer('Pass');
            const spinners = await spinnerLayer.createGameplaySpinners({
                beatmap,
                directory: 'sb/js-spinners',
            });
            const spinnerSprites = (await spinners.sprites()).sprites;
            spinners.dispose();

            const storyboard = await generator.storyboard();
            const storyboardPaths = storyboard.layers.flatMap(layer =>
                layer.sprites.map(sprite => sprite.texturePath)
            );
            return {
                hitPaths: hitSprites.map(sprite => sprite.texturePath),
                cursorPaths: cursorSprites.map(sprite => sprite.texturePath),
                spinnerPaths: spinnerSprites.map(sprite => sprite.texturePath),
                storyboardPaths,
                commands: storyboard.layers.flatMap(layer =>
                    layer.sprites.flatMap(sprite => sprite.commands.map(command => command.kind))
                ),
            };
        });

        expect(result.hitPaths.length).toBeGreaterThan(3);
        expect(result.hitPaths.every(path => path.startsWith('sb/js-gameplay/'))).toBe(true);
        expect(result.hitPaths.some(path => path.includes('/spinner-'))).toBe(true);
        expect(result.hitPaths.some(path => path.endsWith('/approachcircle.png'))).toBe(false);
        for (const path of result.hitPaths) {
            expect(existsSync(join(mapset, path))).toBe(true);
        }
        expect(result.cursorPaths.length).toBeGreaterThan(1);
        expect(result.cursorPaths.some(path => path.endsWith('/cursor.png'))).toBe(true);
        expect(result.cursorPaths.some(path => path.includes('/flashlight.png'))).toBe(true);
        expect(result.spinnerPaths.length).toBeGreaterThan(0);
        expect(result.spinnerPaths.every(path => path.startsWith('sb/js-spinners/'))).toBe(true);
        expect(result.spinnerPaths.some(path => path.includes('/spinner-'))).toBe(true);
        expect(result.spinnerPaths.some(path => path.includes('hitcircle'))).toBe(false);
        expect(result.storyboardPaths.some(path => path.startsWith('sb/js-gameplay/'))).toBe(true);
        expect(result.commands.some(kind => kind === 'move' || kind === 'fade')).toBe(true);
    });

    it('creates 2D and 3D gameplay nodes with sprite children and commands', async () => {
        const result = await createStoryboard(async generator => {
            await generator.configureContext(null, { mapsetPath: mapset });
            const beatmap = await Parsing.parseOsu({ text: OSU });
            const layer2d = await generator.getLayer2d('Foreground');
            const hit2d = await layer2d.createGameplayHitobjects2d({
                beatmap,
                mods: ['HR'],
                gameplay: { scale: 0.5 },
                directory: 'sb/js-2d',
                name: 'hitobjects',
            });
            const spinners2d = await layer2d.createGameplaySpinners2d({
                beatmap,
                directory: 'sb/js-2d-spinners',
            });
            const cursor2d = await layer2d.createGameplayCursor2d({
                beatmap,
                replayMode: 'auto',
                directory: 'sb/js-2d-cursor',
            });
            const first2d = await hit2d.getChild(0);

            const layer3d = await generator.getLayer3d('Overlay');
            const hit3d = await layer3d.createGameplayHitobjects3d({
                beatmap,
                mods: ['DT'],
                directory: 'sb/js-3d',
            });
            const spinners3d = await layer3d.createGameplaySpinners3d({
                beatmap,
                directory: 'sb/js-3d-spinners',
            });
            const cursor3d = await layer3d.createGameplayCursor3d({
                beatmap,
                mods: ['FL'],
                replayMode: 'autopilot',
                directory: 'sb/js-3d-cursor',
            });
            const storyboard = await generator.storyboard();
            const paths = storyboard.layers.flatMap(layer =>
                layer.sprites.map(sprite => sprite.texturePath)
            );
            return {
                hit2dCount: hit2d.value.children?.length ?? 0,
                hit2dName: hit2d.value.name,
                first2dPath: first2d.value.sprite?.texturePath,
                spinner2dCount: spinners2d.value.children?.length ?? 0,
                cursor2dCount: cursor2d.value.children?.length ?? 0,
                hit3dCount: hit3d.value.children?.length ?? 0,
                spinner3dCount: spinners3d.value.children?.length ?? 0,
                cursor3dCount: cursor3d.value.children?.length ?? 0,
                paths,
            };
        });

        expect(result.hit2dCount).toBeGreaterThan(3);
        expect(result.hit2dName).toBe('hitobjects');
        expect(result.first2dPath).toMatch(/^sb\/js-2d\/skin\//);
        expect(result.spinner2dCount).toBeGreaterThan(0);
        expect(result.cursor2dCount).toBeGreaterThan(1);
        expect(result.hit3dCount).toBeGreaterThan(3);
        expect(result.spinner3dCount).toBeGreaterThan(0);
        expect(result.cursor3dCount).toBeGreaterThan(1);
        expect(result.paths.some(path => path.startsWith('sb/js-2d/'))).toBe(true);
        expect(result.paths.some(path => path.startsWith('sb/js-3d/'))).toBe(true);
        expect(result.paths.some(path => path.includes('/flashlight.png'))).toBe(true);
        for (const path of result.paths.filter(path => path.startsWith('sb/js-'))) {
            expect(existsSync(join(mapset, path))).toBe(true);
        }
    });
});
