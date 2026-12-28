import { writeFileSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';

import { describe, expect, it } from 'vitest';

import {
    OsbEasing,
    EffectGenerator,
    Generator,
    OsbLoopType,
    OsbOrigin,
    createClient,
    IO,
    Parsing,
    type StoryboardCommand,
} from '../../src/index';
const client = createClient();

describe('@tochii/osb-sdk-js (storyboard)', () => {
    it('exports a rich authored storyboard through optimizeStoryboard and round-trips', async () => {
        class Rich extends EffectGenerator {
            generate() {
                const background = this.getLayer('Background');
                const bg = background.createSprite('sb/bg.png', OsbOrigin.Centre, {
                    x: 320,
                    y: 240,
                });
                bg.move(OsbEasing.OutQuad, 0, 5000, { x: 320, y: 240 }, { x: 320, y: 230 });
                bg.scale(OsbEasing.OutQuad, 0, 5000, 1, 1.1);
                bg.fade(OsbEasing.None, 0, 1000, 0, 1);
                bg.colorHsb(
                    OsbEasing.InOutSine,
                    0,
                    1000,
                    { r: 0, g: 1, b: 1, a: 1 },
                    { r: 1 / 3, g: 1, b: 1, a: 1 }
                );

                const foreground = this.getLayer('Foreground');
                for (let i = 0; i < 4; i += 1) {
                    const x = 40 + i * 20;
                    const bar = foreground.createSprite('sb/bar.png', OsbOrigin.BottomCentre, {
                        x,
                        y: 430,
                    });
                    bar.scaleVec(OsbEasing.OutQuart, 0, 5000, { x: 0, y: 0.1 }, { x: 0, y: 1 });
                    bar.rotate(OsbEasing.InOutCubic, 0, 5000, 0, 6.283185307179586);
                    bar.additive(0, 1000);
                    bar.flipH(100, 500);
                    bar.flipV(200, 600);
                    bar.moveX(OsbEasing.InOutQuad, 0, 2500, x, x + 3);
                    bar.moveY(OsbEasing.OutQuad, 0, 2500, 430, 420);
                    bar.startLoopGroup(3000, 2);
                    bar.fade(OsbEasing.OutQuad, 0, 250, 0.2, 1);
                    bar.fade(OsbEasing.InQuad, 250, 500, 1, 0.2);
                    bar.scale(OsbEasing.OutQuad, 0, 500, 0.5, 1.5);
                    bar.endGroup();
                    bar.startTriggerGroup('Passing', 1000, 2000, 1);
                    bar.fade(OsbEasing.None, 0, 100, 1, 0);
                    bar.endGroup();
                }

                const pass = this.getLayer('Pass');
                for (let i = 0; i < 2; i += 1) {
                    const particle = pass.createAnimation({
                        path: 'sb/particle.png',
                        frames: 4,
                        frameDelay: 50,
                        loopType: OsbLoopType.LoopForever,
                        origin: OsbOrigin.Centre,
                        position: { x: 100 + i * 25, y: 200 },
                    });
                    particle.move(
                        OsbEasing.OutExpo,
                        0,
                        4000,
                        { x: 100 + i * 25, y: 240 },
                        { x: 120 + i * 25, y: 0 }
                    );
                    particle.scale(OsbEasing.InCirc, 0, 4000, 1, 0);
                    particle.fade(OsbEasing.OutQuad, 0, 4000, 1, 0);
                    pass.createSample('audio/hit.wav', 1500 + i * 100, 80);
                }

                const lyrics = this.getLayer('Lyrics');
                for (const [i, name] of ['hello', 'world'].entries()) {
                    const line = lyrics.createSprite(`sb/${name}.png`, OsbOrigin.Centre, {
                        x: 320,
                        y: 200 + i * 40,
                    });
                    line.scaleVec(OsbEasing.OutBack, 0, 80, { x: 0.8, y: 0.8 }, { x: 1, y: 1 });
                    line.fade(OsbEasing.OutQuad, 0, 500, 0, 1);
                    line.fade(OsbEasing.InQuad, 1500, 2000, 1, 0);
                    line.moveY(OsbEasing.OutSine, 0, 2000, 240, 200);
                }

                const group = this.getLayer('Group');
                const child = group.createGroup();
                child.reverseDepth(true);
                child.addIndex(3);
                const groupSprite = child.createSprite('sb/group-child.png', OsbOrigin.TopLeft, {
                    x: 10,
                    y: 10,
                });
                groupSprite.anchor(OsbEasing.OutQuad, 0, 1000, { x: 0, y: 0 }, { x: 20, y: 10 });
                groupSprite.fade(OsbEasing.None, 0, 1000, 0, 1);
                return super.generate();
            }
        }
        const effect = new Rich();
        try {
            await effect.generate();
            const storyboard = await effect.storyboard();
            for (const [layerIndex, layer] of storyboard.layers.entries()) {
                expect(layer.index).toBe(layerIndex);
                expect(layer.sprites.map(sprite => sprite.index)).toEqual(
                    layer.sprites.map((_, spriteIndex) => spriteIndex)
                );
            }
            const result = await client.optimize.optimizeStoryboard(storyboard, {});
            expect(result.osb).toContain('"sb/hello.png"');
            expect(result.osb).toContain('L,');
            expect(result.osb).toContain('T,Passing');
            expect(result.osb).toContain('P,');
            const report = await client.diagnostics.diagnoseOsb(result.osb);
            expect(report.errorCount).toBe(0);
            expect(report.warningCount).toBe(0);
            const parsed = await Parsing.parseOsb({ text: result.osb });
            expect(parsed.spriteCount).toBe(10);

            const flat = await client.optimize.optimizeStoryboard(storyboard, {
                flattenLoops: true,
                flattenTriggers: true,
                sortSprites: true,
            });
            expect(flat.osb).not.toMatch(/^\s*L,/m);
            expect(flat.osb).not.toMatch(/^\s*T,/m);
            expect(flat.stats.loopsFlattened).toBeGreaterThan(0);
            expect(flat.stats.triggersFlattened).toBeGreaterThan(0);

            const sb = new Generator();
            try {
                const osbPath = join(tmpdir(), `osbtk-import-${process.pid}.osb`);
                writeFileSync(osbPath, result.osb);
                await sb.importOsb(osbPath);
                const reimported = await sb.storyboard();
                const again = await client.optimize.optimizeStoryboard(reimported, {});
                expect(again.osb).toBe(result.osb);
            } finally {
                sb.dispose();
            }
        } finally {
            effect.dispose();
        }
    });

    it('preserves parameter subtypes through command-channel helpers', async () => {
        const commands = [
            {
                kind: 'parameter',
                startTime: 0,
                endTime: 100,
                easing: OsbEasing.None,
                start: { kind: 'parameter', value: { additive: 1 } },
                end: { kind: 'parameter', value: { additive: 1 } },
            },
            {
                kind: 'parameter',
                startTime: 100,
                endTime: 200,
                easing: OsbEasing.None,
                start: { kind: 'parameter', value: { flipHorizontal: 1 } },
                end: { kind: 'parameter', value: { flipHorizontal: 1 } },
            },
        ] as unknown as StoryboardCommand[];
        const scaled = await client.helpers.keyframe.transformCommands(
            commands,
            'parameter',
            'keyframe.scaleKeyframes',
            { factor: 2 }
        );
        expect(scaled).toHaveLength(2);
        const scaledStart = (index: number) =>
            (
                scaled[index]?.start as
                    | { value?: { additive?: number; flipHorizontal?: number } }
                    | undefined
            )?.value;
        const scaledEnd = (index: number) =>
            (
                scaled[index]?.end as
                    | { value?: { additive?: number; flipHorizontal?: number } }
                    | undefined
            )?.value;
        expect(scaledStart(0)).toEqual({ additive: 2 });
        expect(scaledEnd(0)).toEqual({ additive: 2 });
        expect(scaledStart(1)).toEqual({ flipHorizontal: 2 });
        expect(scaledEnd(1)).toEqual({ flipHorizontal: 2 });
    });

    it('honours sprite transforms and inheritance flags in 2D helper scenes', async () => {
        const scene = {
            root: {
                transform: {
                    position: { keys: [{ time: 0, value: [10, 0] }] },
                    opacity: { keys: [{ time: 0, value: [0.5] }] },
                    color: { keys: [{ time: 0, value: [1, 0, 0, 1] }] },
                },
                inheritsOpacity: false,
                inheritsColor: false,
                inheritsTransform: false,
                children: [
                    {
                        sprite: {
                            texturePath: 'sb/dot.png',
                            origin: OsbOrigin.Centre,
                            transform: {
                                position: {
                                    keys: [
                                        { time: 0, value: [0, 0] },
                                        { time: 100, value: [100, 0] },
                                    ],
                                },
                            },
                        },
                    },
                ],
            },
        };
        const resolved = await client.helpers.scene2d.resolve(scene, {
            startTime: 0,
            endTime: 100,
            timeStep: 100,
        });
        // Only x changes, so the bake writes a moveX.
        const move = resolved[0]?.commands.find(command => command.kind === 'moveX');
        expect((move?.start as { value?: number } | undefined)?.value).toBeCloseTo(0, 6);
        expect((move?.end as { value?: number } | undefined)?.value).toBeCloseTo(100, 6);
        const fade = resolved[0]?.commands.find(command => command.kind === 'fade');
        expect((fade?.start as { value?: number } | undefined)?.value).toBeCloseTo(1, 6);
        const color = resolved[0]?.commands.find(command => command.kind === 'color');
        const colorValue = (color?.start as { value?: { r: number; g: number } } | undefined)
            ?.value;
        expect(colorValue?.r).toBeCloseTo(1, 6);
        expect(colorValue?.g).toBeCloseTo(1, 6);
    });

    it('round-trips a rich osu beatmap preserving format and timing flags', async () => {
        const text =
            'osu file format v13\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n' +
            '[Events]\n0,0,"bg.jpg",0,0\nVideo,0,"vid.mp4",0,0\n' +
            '[TimingPoints]\n1000,500,4,2,0,60,1,8\n5000,-50,4,2,0,60,0,8\n' +
            '[Colours]\nCombo1 : 255, 0, 0\nCombo2 : 0, 255, 0\n' +
            '[HitObjects]\n' +
            '200,200,1500,2,0,B|300:300|400:200,2,140\n' +
            '256,192,3000,8,0,4000,0:0:0:0:\n' +
            '100,100,4500,128,0,5000:0:0:0:0:\n' +
            '50,50,6000,5,0,0:0:0:0:\n';
        const beatmap = await Parsing.parseOsu({ text });
        expect(beatmap.formatVersion).toBe(13);
        expect(beatmap.backgroundPath).toBe('bg.jpg');
        expect(beatmap.comboColors).toHaveLength(2);
        expect(beatmap.timingPoints[0]?.omitFirstBarLine).toBe(true);
        expect(beatmap.timingPoints[0]?.effectFlags).toBe(8);
        expect(beatmap.timingPoints[0]?.sampleSet).toBe('Soft');
        expect(beatmap.timingPoints[0]?.volume).toBe(60);
        expect(beatmap.hitObjects[0]?.endPosition).toBeDefined();
        expect(beatmap.hitObjects[0]?.slider?.travelCount).toBe(2);
        expect(beatmap.hitObjects[0]?.slider?.controlPoints).toEqual([
            { x: 0, y: 0 },
            { x: 100, y: 100 },
            { x: 200, y: 0 },
        ]);
        expect(beatmap.hitObjects[0]?.nodeSamples).toHaveLength(3);
        expect(beatmap.hitObjects[0]?.nodeSamples?.[0]?.sampleSet).toBe('Soft');
        const exported = await IO.exportOsu({ beatmap });
        expect(exported.text).toContain('osu file format v13');
        expect(exported.text).toContain('1000,500,4,2,0,60,1,8');
        expect(exported.text).toContain('5000,-50,4,2,0,60,0,8');
        const reparsed = await Parsing.parseOsu({ text: exported.text });
        expect(reparsed.formatVersion).toBe(13);
        expect(reparsed.timingPoints[0]?.sampleSet).toBe('Soft');
        expect(reparsed.timingPoints[0]?.volume).toBe(60);
        expect(reparsed.hitObjects).toHaveLength(beatmap.hitObjects.length);
        expect(reparsed.hitObjects[0]?.slider?.repeats).toBe(2);
        expect(reparsed.hitObjects[0]?.slider?.tipPosition).toEqual(
            beatmap.hitObjects[0]?.slider?.tipPosition
        );
        const report = await client.diagnostics.diagnoseOsu({ text: exported.text });
        expect(report.errorCount).toBe(0);
    });

    it('preserves multi-segment slider curve descriptors', async () => {
        const text =
            'osu file format v128\n\n[HitObjects]\n' +
            '63,301,1000,6,0,P|224:57|B|439:298|131:316|322:169|155:194,1,1040\n';
        const beatmap = await Parsing.parseOsu({ text });
        expect(beatmap.hitObjects[0]?.slider?.curveType).toBe('perfect');
        expect(beatmap.hitObjects[0]?.slider?.segments).toEqual([
            { startIndex: 0, curveType: 'perfect' },
            { startIndex: 2, curveType: 'bezier' },
        ]);
        const exported = await IO.exportOsu({ beatmap });
        expect(exported.text).toContain('P|224:57|B|439:298');
        const reparsed = await Parsing.parseOsu({ text: exported.text });
        expect(reparsed.hitObjects[0]?.slider?.segments).toEqual(
            beatmap.hitObjects[0]?.slider?.segments
        );
    });

    it('surfaces image errors', async () => {
        expect(() => client.image.info({ path: 'does-not-exist.png' })).toThrow();
    });

    it('surfaces media errors', async () => {
        await expect(client.media.info({ path: 'does-not-exist.mp4' })).rejects.toThrow();
    });

    it('runs a generator-backed effect', async () => {
        class Pulse extends EffectGenerator {
            generate() {
                const layer = this.getLayer('Foreground');
                layer.createSprite('sb/dot.png', OsbOrigin.Centre);
                return super.generate();
            }
        }
        const effect = new Pulse();
        try {
            await effect.generate();
            expect(await effect.spriteCount()).toBe(1);
        } finally {
            effect.dispose();
        }
    });

    it('reads back the built storyboard', async () => {
        class Effect extends EffectGenerator {
            generate() {
                const layer = this.getLayer('Foreground');
                const sprite = layer.createSprite('sb/dot.png', OsbOrigin.Centre);
                sprite.command(
                    'fade',
                    OsbEasing.None,
                    0,
                    1000,
                    { kind: 'scalar', value: 0 },
                    { kind: 'scalar', value: 1 }
                );
                return super.generate();
            }
        }
        const effect = new Effect();
        try {
            await effect.generate();
            const storyboard = await effect.storyboard();
            const foreground = storyboard.layers.find(layer => layer.identifier === 'Foreground');
            expect(foreground?.sprites[0]?.texturePath).toBe('sb/dot.png');
            expect(foreground?.sprites[0]?.commands[0]?.kind).toBe('fade');
        } finally {
            effect.dispose();
        }
    });

    it('authors a sprite through the layer/sprite facade', async () => {
        class Effect extends EffectGenerator {
            generate() {
                const layer = this.getLayer('Foreground');
                const sprite = layer.createSprite('sb/dot.png', OsbOrigin.Centre);
                sprite.command(
                    'move',
                    OsbEasing.None,
                    0,
                    1000,
                    { kind: 'vector2', value: { x: 0, y: 0 } },
                    { kind: 'vector2', value: { x: 100, y: 0 } }
                );
                sprite.startLoopGroup(1000, 2);
                sprite.command(
                    'fade',
                    OsbEasing.None,
                    0,
                    100,
                    { kind: 'scalar', value: 0 },
                    { kind: 'scalar', value: 1 }
                );
                sprite.command(
                    'fade',
                    OsbEasing.None,
                    150,
                    150,
                    { kind: 'scalar', value: 1 },
                    { kind: 'scalar', value: 1 }
                );
                sprite.endGroup();
                expect(sprite.stateAt(500).position.x).toBeCloseTo(50, 4);
                expect(this.spriteCount()).toBe(1);
                return super.generate();
            }
        }
        const effect = new Effect();
        try {
            await effect.generate();
        } finally {
            effect.dispose();
        }
    });

    it('animates and samples a sprite anchor', async () => {
        class Effect extends EffectGenerator {
            generate() {
                const layer = this.getLayer('Foreground');
                const sprite = layer.createSprite('sb/dot.png', OsbOrigin.Centre);
                sprite.command(
                    'anchor',
                    OsbEasing.None,
                    0,
                    1000,
                    { kind: 'vector2', value: { x: 0, y: 0 } },
                    { kind: 'vector2', value: { x: 100, y: 50 } }
                );
                const mid = sprite.stateAt(500).anchor;
                expect(mid.x).toBeCloseTo(50, 4);
                expect(mid.y).toBeCloseTo(25, 4);
                return super.generate();
            }
        }
        const effect = new Effect();
        try {
            await effect.generate();
        } finally {
            effect.dispose();
        }
    });

    it('nests groups through the object facade', async () => {
        class Effect extends EffectGenerator {
            generate() {
                const group = this.getLayer('Group');
                group.createSprite('sb/group.png', OsbOrigin.Centre);
                const child = group.createGroup();
                child.createSprite('sb/child.png', OsbOrigin.Centre);
                child.reverseDepth(true);
                child.addIndex(3);
                child.addIndex(-1);
                const indexes = child.indexes();
                expect(indexes.highest).toBe(3);
                expect(indexes.lowest).toBe(-1);
                expect(this.spriteCount()).toBe(2);
                child.discard();
                expect(this.spriteCount()).toBe(1);
                return super.generate();
            }
        }
        const effect = new Effect();
        try {
            await effect.generate();
        } finally {
            effect.dispose();
        }
    });
});
