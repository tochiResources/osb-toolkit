import { describe, expect, it } from 'vitest';

import {
    Animation,
    CoreEasing,
    createStoryboard,
    CubicBezierEasing,
    OsbEasing,
    Engine,
    Generator,
    Layer as OsbClientLayer,
    Origin,
    OsbLayer,
    OsbLoopType,
    OsbOrigin,
    createClient,
    Parsing,
    Sample,
    Sprite as OsbClientSprite,
} from '../../src/index';
import { OSU } from './helpers';
const client = createClient();

describe('@tochii/osb-sdk-js (core)', () => {
    it('exposes the native version', () => {
        expect(client.version()).toBeTruthy();
    });

    it('parses a beatmap into the typed model', async () => {
        const beatmap = await Parsing.parseOsu({ text: OSU });
        expect(beatmap.audioFilename).toBe('song.mp3');
        expect(beatmap.hitObjects[0]?.kind).toBe('Circle');
    });

    it('exposes the generated scene, object and text surfaces', async () => {
        const generator = new Generator();
        try {
            const scene = await generator.createScene3d();
            expect(scene.value.nodes).toEqual([]);
            const sprite = await (
                await generator.getLayer3d('Foreground')
            ).createSprite({
                texturePath: 'generator/dot.png',
                origin: 4,
            });
            expect(sprite.value.sprite).toBe('generator/dot.png');
            const storyboard = await generator.generateScene({
                scene: {
                    scene3d: {
                        nodes: [sprite.value],
                        options: { endTime: 0 },
                    },
                },
            });
            expect(storyboard.layers.length).toBeGreaterThan(0);

            const mesh = await Parsing.parseObj('v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n');
            expect(mesh.kind).toBe('mesh');
            expect(mesh.vertices).toHaveLength(3);

            const layout = await client.text.layout({
                text: 'a',
                atlas: {
                    lineHeight: 10,
                    glyphs: { a: { sprite: 'generator/a.png', width: 10, height: 10 } },
                },
            });
            expect(layout.glyphs).toHaveLength(1);
        } finally {
            generator.dispose();
        }
    });

    it('builds an editable .aep document from a storyboard', async () => {
        const storyboard = await client.parsing.parseStoryboard(
            '[Events]\nSprite,Foreground,Centre,"dot.png",100,100\n M,0,0,1000,100,200,300,400\n F,0,0,1000,1,0\n'
        );
        const document = await client.afterEffects.buildAep({
            storyboard,
            options: { fps: 30, planOptions: { composition: 'SDK', width: 640, height: 480 } },
        });
        expect(document.chunks.length).toBeGreaterThan(0);
        const saved = await client.afterEffects.writeAep({ document });
        expect(saved.report.lossless).toBe(true);
        expect(saved.bytes?.[0]).toBe(0x52);
        const project = await client.afterEffects.parseAep({
            bytes: saved.bytes ?? new Uint8Array(),
        });
        expect(project.items.some(item => item.name === '(Foreground) SDK')).toBe(true);
    });

    it('exposes the non-runtime Engine subpath', async () => {
        const beatmap = await Parsing.parseOsu({ text: OSU });
        expect(beatmap.audioFilename).toBe('song.mp3');
        expect(typeof (await Engine.version())).toBe('string');
    });

    it('computes origin vectors and screen bounds', async () => {
        const origin = await Origin.getOriginVector({
            origin: OsbOrigin.Centre,
            width: 100,
            height: 100,
        });
        expect(origin.x).toBeCloseTo(50, 6);
        const inBounds = await Origin.inScreenBounds({
            position: { x: 427, y: 240 },
            size: { x: 100, y: 100 },
            rotation: 0,
            origin: { x: 50, y: 50 },
        });
        expect(inBounds).toBe(true);
    });

    it('applies easing', async () => {
        expect(await CoreEasing.applyEasing({ easing: OsbEasing.InQuad, t: 0.5 })).toBeCloseTo(
            0.25,
            6
        );
        expect(
            await CoreEasing.easingValue({
                easing: CubicBezierEasing(0.42, 0.0, 0.58, 1.0),
                t: 1.0,
            })
        ).toBeCloseTo(1.0, 6);
    });

    it('drives the storyboard through the osbClient runtime client', async () => {
        const generator = new Generator();
        try {
            const layer = await generator.getLayer('Foreground');
            const sprite = await layer.createSprite('generator/dot.png', OsbOrigin.Centre);
            await sprite.command(
                'move',
                OsbEasing.None,
                0,
                1000,
                { kind: 'vector2', value: { x: 0, y: 0 } },
                { kind: 'vector2', value: { x: 100, y: 0 } }
            );
            const state = await sprite.stateAt(500);
            expect(state.position.x).toBeCloseTo(50, 4);
        } finally {
            generator.dispose();
        }
    });

    it('allows disposing a generator more than once', () => {
        const generator = new Generator();
        generator.dispose();
        expect(generator.isDisposed).toBe(true);
        expect(() => generator.dispose()).not.toThrow();
        expect(generator.isDisposed).toBe(true);
    });

    it('scopes a runtime with createStoryboard and disposes it automatically', async () => {
        let captured: Generator | undefined;
        const storyboard = await createStoryboard(async generator => {
            captured = generator;
            expect(generator).toBeInstanceOf(Generator);
            const layer = await generator.getLayer('Foreground');
            await layer.createSprite('generator/dot.png', OsbOrigin.Centre);
            return generator.storyboard();
        });
        expect(
            storyboard.layers.find(layer => layer.identifier === 'Foreground')?.sprites
        ).toHaveLength(1);
        expect(captured?.isDisposed).toBe(true);

        const custom = await createStoryboard({ width: 800, height: 600 }, async generator => {
            captured = generator;
            await (
                await generator.getLayer('Foreground')
            ).createSprite('generator/custom.png', OsbOrigin.Centre);
            // A manual dispose inside the callback is harmless; the helper disposes again.
            generator.dispose();
            return generator.isDisposed;
        });
        expect(custom).toBe(true);
        expect(captured?.isDisposed).toBe(true);
    });

    it('keeps the runtime alive when createStoryboard dispose is false', async () => {
        let kept: Generator | undefined;
        await createStoryboard({ width: 640, height: 480, dispose: false }, async generator => {
            kept = generator;
            await (
                await generator.getLayer('Foreground')
            ).createSprite('generator/kept.png', OsbOrigin.Centre);
        });
        expect(kept?.isDisposed).toBe(false);
        expect(
            (await kept!.storyboard()).layers.find(layer => layer.identifier === 'Foreground')
                ?.sprites
        ).toHaveLength(1);
        kept!.dispose();
        expect(kept?.isDisposed).toBe(true);

        let rejected: Generator | undefined;
        await expect(
            createStoryboard({ dispose: false }, async generator => {
                rejected = generator;
                await generator.getLayer('Foreground');
                throw new Error('kept failure');
            })
        ).rejects.toThrow('kept failure');
        expect(rejected?.isDisposed).toBe(false);
        rejected?.dispose();
        expect(rejected?.isDisposed).toBe(true);
    });

    it('disposes the runtime when a createStoryboard callback throws or rejects', async () => {
        let syncRuntime: Generator | undefined;
        expect(() =>
            createStoryboard(generator => {
                syncRuntime = generator;
                throw new Error('sync failure');
            })
        ).toThrow('sync failure');
        expect(syncRuntime?.isDisposed).toBe(true);

        let asyncGenerator: Generator | undefined;
        await expect(
            createStoryboard({ width: 640, height: 480 }, async generator => {
                asyncGenerator = generator;
                await generator.getLayer('Foreground');
                throw new Error('async failure');
            })
        ).rejects.toThrow('async failure');
        expect(asyncGenerator?.isDisposed).toBe(true);
    });

    it('accepts inline and amplified cubic-bezier command easings', async () => {
        const generator = new Generator();
        try {
            const layer = await generator.getLayer('Foreground');
            const sprite = await layer.createSprite('generator/dot.png', OsbOrigin.Centre);
            await sprite.fade(CubicBezierEasing(0.42, 0, 0.58, 1, 2), 0, 1000, 0, 1);
            await sprite.moveX([0.42, 0, 0.58, 1], 0, 1000, 0, 1);
            const early = await sprite.stateAt(250);
            expect(early.opacity).toBeLessThan(0.05);
            expect(early.position.x).toBeGreaterThan(0.12);
            expect(early.position.x).toBeLessThan(0.13);
            const commands = await sprite.commands();
            const fade = commands.commands.find(command => command.kind === 'fade');
            expect(fade?.easing).toMatchObject({ x1: 0.42, y1: 0, x2: 0.58, y2: 1 });
            const moveX = commands.commands.find(command => command.kind === 'moveX');
            expect(moveX?.easing).toMatchObject({ x1: 0.42, y1: 0, x2: 0.58, y2: 1 });
        } finally {
            generator.dispose();
        }
    });

    it('resolves layers by name or index through generator getLayer', async () => {
        const generator = new Generator();
        try {
            const lyrics = await generator.getLayer('Lyrics', OsbLayer.Overlay);
            await lyrics.createSprite('generator/lyrics.png', OsbOrigin.Centre);
            const storyboard = await generator.storyboard();
            const created = storyboard.layers.find(layer => layer.identifier === 'Lyrics');
            expect(created?.osbLayer).toBe(OsbLayer.Overlay);
            expect(created?.sprites).toHaveLength(1);

            const again = await generator.getLayer({ name: 'Lyrics', osbLayer: OsbLayer.Pass });
            expect(again.handle).toBe((await generator.getLayer('Lyrics')).handle);
            const unchanged = await generator.storyboard();
            expect(unchanged.layers.find(layer => layer.identifier === 'Lyrics')?.osbLayer).toBe(
                OsbLayer.Overlay
            );

            const hudHandle = await generator.getLayer({ name: 'Hud', osbLayer: OsbLayer.Pass });
            const hudAgain = await generator.getLayer({ name: 'Hud', osbLayer: OsbLayer.Fail });
            expect(hudAgain.handle).toBe(hudHandle.handle);
            const updated = await generator.storyboard();
            expect(updated.layers.find(layer => layer.identifier === 'Hud')?.osbLayer).toBe(
                OsbLayer.Pass
            );

            expect((await generator.getLayer(0)).handle).toBe(
                (await generator.getLayer('Background')).handle
            );
            expect((await generator.getLayer(0, OsbLayer.Foreground)).handle).toBe(
                (await generator.getLayer('Foreground')).handle
            );
            expect(OsbClientLayer.instanceOf(await generator.getLayer('Background'))).toBe(true);

            const foregroundByIndex = await generator.getLayer(0, OsbLayer.Foreground);
            await foregroundByIndex.createSprite('generator/indexed.png', OsbOrigin.Centre);
            const withSprite = await generator.storyboard();
            expect(
                withSprite.layers
                    .find(layer => layer.identifier === 'Foreground')
                    ?.sprites.some(sprite => sprite.texturePath === 'generator/indexed.png')
            ).toBe(true);

            const dot = await foregroundByIndex.createSprite(
                'generator/named.png',
                OsbOrigin.Centre
            );
            await dot.setName('named-dot');
            expect((dot as unknown as { layer: number }).layer).toBe(
                (await generator.getLayer('Foreground')).handle
            );
            expect((dot as unknown as { sprite: number }).sprite).toBe(1);
            expect('getSprite' in generator).toBe(false);
            const group = await generator.createGroup('Effects');
            expect(group).toBeDefined();
        } finally {
            generator.dispose();
        }
    });

    it('rolls back and commits runtime transactions', async () => {
        const generator = new Generator();
        try {
            await generator.beginTransaction();
            await (
                await generator.getLayer('Foreground')
            ).createSprite('generator/temporary.png', OsbOrigin.Centre);
            expect(await generator.spriteCount()).toBe(1);
            expect(await generator.rollbackTransaction()).toBe(true);
            expect(await generator.spriteCount()).toBe(0);

            await generator.beginTransaction();
            await (
                await generator.getLayer('Foreground')
            ).createSprite('generator/kept.png', OsbOrigin.Centre);
            expect(await generator.commitTransaction()).toBe(true);
            expect(await generator.spriteCount()).toBe(1);
        } finally {
            generator.dispose();
        }
    });

    it('exposes the typed sprite command helpers', async () => {
        const generator = new Generator();
        try {
            const layer = await generator.getLayer('Foreground');
            const sprite = await layer.createSprite('generator/dot.png', OsbOrigin.Centre);

            await sprite.move(OsbEasing.OutQuad, 0, 1000, { x: 0, y: 0 }, { x: 200, y: 0 });
            await sprite.scale(OsbEasing.None, 0, 1000, 1, 2);
            await sprite.scaleVec(0, { x: 1, y: 1 });
            await sprite.rotate(0, 0.5);
            await sprite.fade(OsbEasing.OutQuad, 0, 400, 0, 1);
            await sprite.color(0, { r: 1, g: 0, b: 0, a: 1 });
            await sprite.colorHsb(0, { r: 1, g: 0, b: 0, a: 1 });
            await sprite.anchor(0, { x: 10, y: 10 });
            await sprite.additive(0, 100);
            await sprite.flipH(0);
            await sprite.flipV(0);
            await sprite.parameter(OsbEasing.None, 0, 0, 'Additive');

            const axis = await layer.createSprite('generator/dot.png', OsbOrigin.Centre);
            await axis.moveX(0, 50);
            await axis.moveY(0, 240);

            const state = await sprite.stateAt(0);
            expect(state.anchor.x).toBeCloseTo(10, 4);
            expect(state.color.r).toBeCloseTo(1, 4);
            expect(state.additive).toBe(true);
            expect(state.flipH).toBe(true);
            expect(state.flipV).toBe(true);
            expect(await sprite.flipHAt(0)).toBe(true);
            expect(await sprite.flipVAt(0)).toBe(true);

            const axisState = await axis.stateAt(0);
            expect(axisState.position.x).toBeCloseTo(50, 4);
            expect(axisState.position.y).toBeCloseTo(240, 4);
        } finally {
            generator.dispose();
        }
    });

    it('returns typed animation and sample handles with listings and helpers', async () => {
        const generator = new Generator();
        try {
            const layer = await generator.getLayer('Pass');
            const animation = await layer.createAnimation({
                path: 'generator/frame.png',
                frames: 4,
                frameDelay: 50,
                loopType: OsbLoopType.LoopForever,
                origin: OsbOrigin.Centre,
                position: { x: 0, y: 0 },
            });
            expect(Animation.instanceOf(animation)).toBe(true);
            expect(OsbClientSprite.instanceOf(animation)).toBe(true);
            expect(await animation.loopDuration()).toBe(200);
            expect(await animation.texturePathAt(100)).toBe('generator/frame2.png');
            expect(await animation.endTime()).toBe(0);
            await animation.fade(0, 100, 0, 1);
            const second = await layer.createSprite('generator/second.png', OsbOrigin.Centre);
            expect((await second.info()).index).toBe(1);
            const listed = await layer.sprites();
            expect(listed.sprites[0]?.sprite).toBe(0);
            expect(listed.sprites[0]?.index).toBe(0);
            expect(listed.sprites[1]?.index).toBe(1);
            expect(listed.sprites[0]?.animation?.frames).toBe(4);

            const sample = await layer.createSample('audio/hit.wav', 100, 80);
            expect(Sample.instanceOf(sample)).toBe(true);
            const info = await sample.info();
            expect(info.path).toBe('audio/hit.wav');
            expect(info.volume).toBe(80);
            expect(info.exclude).toBe(false);
            await sample.setExclude(true);
            expect((await layer.samples()).samples[0]?.exclude).toBe(true);
        } finally {
            generator.dispose();
        }
    });
});
