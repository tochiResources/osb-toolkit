import { describe, expect, it } from 'vitest';

import {
    Camera3d,
    OsbEasing,
    Generator,
    Mesh3d,
    Object2d,
    Object3d,
    OsbOrigin,
    Parsing,
    World3d,
    createClient,
} from '../../src/index';
const client = createClient();

describe('@tochii/osb-sdk-js (scenes)', () => {
    it('supports 3D rotation, Line3dEx and camera/state helpers', async () => {
        const generator = new Generator();
        try {
            const camera = new Camera3d({
                position: [{ time: 0, value: [0, 0, 5] }],
                nearClip: [{ time: 0, value: 1 }],
                farClip: [{ time: 0, value: 10 }],
            });
            const state = await camera.stateAt({ time: 0 });
            const projected = await camera.toScreenSpace({
                camera: state,
                transform: state.viewProjection!,
                point: { x: 0, y: 0, z: 0 },
            });
            expect(projected.x).toBeCloseTo(427, 0);
            expect(projected.y).toBeCloseTo(240, 0);
            const expectedLinear = (2 * 1) / (10 + 1 - 0.5 * (10 - 1));
            expect(await camera.linearizeZ({ camera: state, z: 0.5 })).toBeCloseTo(
                expectedLinear,
                6
            );

            const extended = await (
                await generator.getLayer3d('Foreground')
            ).createLineEx({
                texturePath: 'sb/body.png',
                edgeSprite: 'sb/edge.png',
                capSprite: 'sb/cap.png',
                startThickness: 1,
                endThickness: 3,
                orientedCaps: true,
            });
            expect(extended.value.kind).toBe('lineEx');
            expect(extended.value.index).toBe(0);
            expect(extended.value.edgeSprite).toBe('sb/edge.png');
            expect(extended.value.endThickness?.[0]?.value).toBe(3);

            const object3d = new Object3d({
                index: 0,
                sprite: 'sb/dot.png',
                rotationX: [
                    { time: 0, value: 0 },
                    { time: 1000, value: 1 },
                ],
                orientation: [{ time: 0, value: [0, 0, 0, 1] }],
                sorter: 'byIndex',
                drawBelowParent: true,
            } as never);
            const objectState = await object3d.stateAt({ time: 500 });
            expect(objectState.time).toBe(500);
            expect(objectState.rotationXyz!.x).toBeCloseTo(0.5, 6);
            expect(objectState.rotationBefore!.x).toBeCloseTo(0.4667, 3);
            const mesh = new Mesh3d();
            const flipped = await mesh.rotationFlip({ state: objectState, flip: true });
            expect(flipped.rotationXyz!.x).toBeCloseTo(-0.5, 6);

            // Read-only collection indexes are populated from collection position,
            // while sortIndex is the separate sorter key.
            const sorted = await generator.generateScene({
                scene: {
                    scene3d: {
                        nodes: [
                            {
                                index: 0,
                                kind: 'group',
                                sorter: 'byIndex',
                                children: [
                                    { index: 0, sprite: 'sb/low.png', sortIndex: 1 },
                                    { index: 1, sprite: 'sb/high.png', sortIndex: 5 },
                                ],
                            },
                        ],
                        options: { endTime: 0 },
                    },
                },
            });
            expect(
                sorted.layers.flatMap(layer => layer.sprites).map(sprite => sprite.texturePath)
            ).toEqual(['sb/high.png', 'sb/low.png']);
        } finally {
            generator.dispose();
        }
    });

    it('adds generic storyboard sprites and layers as 2D and 3D children', async () => {
        const sb = new Generator();
        try {
            const layer = await sb.getLayer('Foreground');
            await layer.createSprite('sb/dot.png', OsbOrigin.Centre, { x: 10, y: 20 });
            const storyboard = await sb.storyboard();
            const genericLayer = storyboard.layers.find(
                entry => entry.identifier === 'Foreground'
            )!;
            const genericSprite = genericLayer.sprites[0]!;

            const root2d = new Object2d({ index: 0 } as never);
            const object2d = await root2d.addChildren([genericSprite, genericLayer]);
            const children2d = object2d.value.children ?? [];
            expect(children2d.map(child => child.index)).toEqual([0, 1]);
            expect(children2d[0]?.sprite?.texturePath).toBe('sb/dot.png');
            expect(children2d[1]?.layer).toBe('Foreground');
            expect(children2d[1]?.children?.[0]?.sprite?.texturePath).toBe('sb/dot.png');
            const baked2d = await sb.generateScene({
                scene: { scene2d: { root: object2d.value } },
            });
            expect(
                baked2d.layers
                    .flatMap(entry => entry.sprites)
                    .some(sprite => sprite.texturePath === 'sb/dot.png')
            ).toBe(true);

            const rootNode2d = new Object2d({ index: 0, name: 'root' } as never);
            const node2d = await rootNode2d.addChild(genericSprite);
            expect(node2d.value.children?.[0]?.transform?.position?.keys?.[0]?.value).toEqual([
                10, 20,
            ]);
            const named2d = new Object2d({ index: 0, name: 'object' } as never);
            const nested2d = await named2d.addChildren([genericLayer]);
            expect(nested2d.value.children?.[0]?.children?.[0]?.sprite?.texturePath).toBe(
                'sb/dot.png'
            );

            const root3d = new Object3d({ index: 0 } as never);
            const object3d = await root3d.addChildren([genericSprite, genericLayer]);
            const nodes3d = object3d.value.children ?? [];
            expect(nodes3d.map(node => node.index)).toEqual([0, 1]);
            expect(nodes3d[0]?.kind).toBe('sprite');
            expect(nodes3d[0]?.sprite).toBe('sb/dot.png');
            expect(nodes3d[0]?.position?.[0]?.value).toEqual([10, 20, 0]);
            expect(nodes3d[1]?.kind).toBe('group');
            expect(nodes3d[1]?.layer).toBe('Foreground');
            expect(nodes3d[1]?.childrenInheritLayer).toBe(true);
            expect(nodes3d[1]?.children?.[0]?.sprite).toBe('sb/dot.png');
            const baked3d = await sb.generateScene({
                scene: {
                    scene3d: { nodes: nodes3d, options: { endTime: 0 } },
                },
            });
            expect(
                baked3d.layers.flatMap(layer => layer.sprites).map(sprite => sprite.texturePath)
            ).toContain('sb/dot.png');

            const node3dRoot = new Object3d({ index: 0, kind: 'group' } as never);
            const node3d = await node3dRoot.addChildren([genericSprite]);
            expect(node3d.value.children?.[0]?.kind).toBe('sprite');
            const layerRoot = new Object3d({ index: 0, kind: 'group' } as never);
            const objectLayer3d = await layerRoot.addChild(genericLayer);
            expect(objectLayer3d.value.children?.[0]?.kind).toBe('group');

            expect(() =>
                new Object3d({ index: 0 } as never).addChildren([
                    { index: 0, name: 'camera', isCamera: true },
                ])
            ).toThrow();
        } finally {
            sb.dispose();
        }
    });

    it('supports writer/export settings, command-count splitting and writeOsb', async () => {
        const sb = new Generator();
        try {
            const layer = await sb.getLayer('Foreground');
            const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre, {
                x: 10.26,
                y: 40.74,
            });
            await sprite.move(
                OsbEasing.None,
                0.7,
                100.2,
                { x: 10.55, y: 20.45 },
                { x: 30.25, y: 40.75 }
            );
            const written = await sprite.writeOsb({
                exportSettings: {
                    useFloatForMove: false,
                    useFloatForTime: false,
                    numberPrecision: 1,
                },
            });
            expect(written).toContain('Sprite,Foreground,Centre,"sb/dot.png",10.3,40.7');
            expect(written).toContain('M,0,0,100,11,20,30,41');

            const sample = await layer.createSample('audio/hit.wav', 50.8, 80.6);
            const sampleText = await sample.writeOsb({
                exportSettings: { useFloatForTime: false },
            });
            expect(sampleText.trim()).toBe('Sample,50,Foreground,"audio/hit.wav",80.6');

            const split = await layer.createSprite('sb/split.png', OsbOrigin.Centre);
            await split.setInitialState({ commandSplitThreshold: 2 });
            for (let index = 0; index < 5; index += 1) {
                await split.fade(OsbEasing.None, index * 100, (index + 1) * 100, 0, 1);
            }
            const splitText = await split.writeOsb();
            expect(splitText.match(/^Sprite,/gm)).toHaveLength(3);

            const exported = await client.io.exportOsb({
                text: 'osu file format v14\n\n[Events]\nSprite,Foreground,Centre,"sb/dot.png",10.26,40.74\n M,0,0,100.4,10.55,20.45,30.25,40.75\n',
                exportSettings: {
                    useFloatForMove: false,
                    useFloatForTime: false,
                    numberPrecision: 1,
                },
            });
            expect(exported).toContain('M,0,0,100,11,20,30,41');
        } finally {
            sb.dispose();
        }
    });

    it('supports worlds, camera selection and timeline mapset/difficulty context', async () => {
        const created = await new World3d().create({ name: 'main' });
        const space = await created.space();
        expect(space.scale).toBeGreaterThanOrEqual(10);
        expect(space.scale).toBeLessThanOrEqual(50);
        expect(Object.keys(space).sort()).toEqual(['identity', 'matrix', 'scale', 'size']);
        expect(space.identity.m).toHaveLength(16);
        expect(space.identity.m[0]).toBe(1);
        expect(space.matrix.m[0]).toBe(space.scale);
        expect(space.matrix.m[5]).toBe(space.scale);
        expect(space.matrix.m[10]).toBe(space.scale);
        const camera3d = new Camera3d({
            position: [{ time: 0, value: [0, 0, 5] }],
            dofFocus: [{ time: 0, value: 5 }],
            dofRange: [{ time: 0, value: 2 }],
            dofMaxBlur: [{ time: 0, value: 8 }],
        });
        const sharp = await camera3d.dofAt({ distance: 5 });
        expect(sharp.opacity).toBe(1);
        const blurred = await camera3d.dofAt({ distance: 9 });
        expect(blurred.opacity).toBeLessThan(1);
        expect(blurred.blurPx).toBeGreaterThan(0);

        const animated = (index: number, name: string, start: number, end: number) => ({
            camera2d: {
                name,
                index,
                position: {
                    keys: [
                        { time: start, value: [0, 0] },
                        { time: end, value: [10, 0] },
                    ],
                },
            },
        });
        let world = await created.addCamera({
            camera: animated(1, 'low', 0, 100),
        });
        world = await world.addCamera({
            camera: animated(5, 'high', 0, 100),
        });
        const active = await world.activeCamera({ time: 50 });
        expect(active.found).toBe(true);
        expect(active.name).toBe('high');
        expect(active.index).toBe(5);

        const beatmapText = (version: string, beatMs: number) =>
            `osu file format v14\n\n[General]\nAudioFilename: a.mp3\n[Metadata]\nTitle:Song\nArtist:Artist\nCreator:Mapper\nVersion:${version}\n[TimingPoints]\n0,${beatMs},4,1,1,100,1,0\n`;
        const easy = await Parsing.parseOsu({ text: beatmapText('Easy', 500) });
        const hard = await Parsing.parseOsu({ text: beatmapText('Hard', 400) });
        let timeline = await client.timelineContext.create({ name: 'context' });
        timeline = await client.timelineContext.assignMapset({
            timeline,
            mapset: { name: 'set', beatmaps: [easy, hard] },
        });
        expect(timeline.activeDifficulty).toBe('Easy');
        timeline = await client.timelineContext.selectDifficulty({ timeline, difficulty: 'Hard' });
        const info = await client.timelineContext.contextInfo({ timeline, time: 0 });
        expect(info.activeDifficulty).toBe('Hard');
        expect(info.bpm).toBeCloseTo(150, 6);
        const activeMap = await client.timelineContext.activeBeatmap({ timeline });
        expect(activeMap.beatmap?.version).toBe('Hard');

        const sb = new Generator();
        try {
            await sb.createWorld2d({ name: 'live' });
            const scene2d = await sb.createScene2d();
            expect(scene2d.value.root).toBeDefined();
            await sb.createScene2d();
            const scene3d = await sb.createScene3d();
            expect(scene3d.value.nodes).toEqual([]);
            expect((await sb.scenes()).count).toBe(4);
            await sb.createTimeline({ name: 'live-context' });
            await sb.assignMapset({
                mapset: { name: 'set', beatmaps: [easy, hard] },
            });
            expect(await sb.selectDifficulty({ difficulty: 'Hard' })).toBe(true);
            expect(await sb.bpmAt({ time: 0 })).toBeCloseTo(150, 6);
            expect((await sb.activeContext({ time: 0 })).activeDifficulty).toBe('Hard');
            expect((await sb.beatmap()).version).toBe('Hard');
        } finally {
            sb.dispose();
        }
    });
    it('keeps explicit world sizes unbounded and camera clips on the camera', async () => {
        const huge = await new World3d().create({
            space: { size: { x: 1_000_000, y: 2_000_000, z: 3_000_000 } },
        });
        const hugeSpace = await huge.space();
        expect(hugeSpace.size).toEqual({ x: 1_000_000, y: 2_000_000, z: 3_000_000 });
        expect(hugeSpace.scale).toBe(20);

        const clamped = await new World3d().create({ space: { scale: 500 } });
        expect((await clamped.space()).scale).toBe(50);

        const camera = {
            camera3d: {
                position: [{ time: 0, value: [0, 0, 5] }],
                nearClip: [{ time: 0, value: 0.1 }],
                farClip: [{ time: 0, value: 1_000_000 }],
            },
        };
        const withCamera = await huge.addCamera({ camera });
        const space = await withCamera.space();
        expect(space).not.toHaveProperty('nearClip');
        expect(space).not.toHaveProperty('farClip');
    });
});
