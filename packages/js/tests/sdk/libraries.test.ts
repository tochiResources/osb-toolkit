import { readFileSync } from 'node:fs';
import { fileURLToPath } from 'node:url';

import { describe, expect, it } from 'vitest';

import {
    OsbEasing,
    EffectGenerator,
    OsbOrigin,
    createClient,
    type StoryboardCommand,
    type TimelineClipItem,
    type TimelineTree,
} from '../../src/index';
const client = createClient();

describe('@tochii/osb-sdk-js (libraries)', () => {
    it('applies group transforms to descendant sprites', async () => {
        class Effect extends EffectGenerator {
            generate() {
                const foreground = this.getLayer('Foreground');
                const group = foreground.createGroup();
                group.move(OsbEasing.None, 0, 1000, { x: 0, y: 0 }, { x: 100, y: 0 });
                group.rotate(OsbEasing.None, 0, 1000, 0, Math.PI / 2);
                group.scale(OsbEasing.None, 0, 1000, 1, 2);
                group.fade(OsbEasing.None, 0, 1000, 1, 0.5);
                const child = group.createSprite('sb/dot.png', OsbOrigin.Centre, {
                    x: 10,
                    y: 0,
                });
                const mid = child.stateAt(500);
                const quarterTurn = Math.PI / 4;
                expect(mid.position.x).toBeCloseTo(50 + 15 * Math.cos(quarterTurn), 4);
                expect(mid.position.y).toBeCloseTo(15 * Math.sin(quarterTurn), 4);
                expect(mid.rotation).toBeCloseTo(quarterTurn, 4);
                expect(mid.scale.x).toBeCloseTo(1.5, 4);
                expect(mid.opacity).toBeCloseTo(0.75, 4);
                const groupState = group.stateAt(500);
                expect(groupState.position.x).toBeCloseTo(50, 4);
                expect(groupState.rotation).toBeCloseTo(quarterTurn, 4);
                expect(group.isActive(500)).toBe(true);
                group.clearAllCommands();
                expect(group.isActive(500)).toBe(false);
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

    it('runs the 3D motion-graphics keyframe helpers', async () => {
        const scaled = await client.helpers.keyframe.scaleKeyframes(
            {
                keys: [
                    { time: 0, value: [1, 2] },
                    { time: 100, value: [3, 4] },
                ],
            },
            2
        );
        expect(scaled.keys[1]?.value[0]).toBeCloseTo(6, 6);
        expect(scaled.keys[1]?.value[1]).toBeCloseTo(8, 6);

        const mirrored = await client.helpers.keyframe.mirror(
            {
                keys: [
                    { time: 0, value: [10] },
                    { time: 10, value: [20] },
                ],
            },
            { pivot: 100 }
        );
        expect(mirrored.keys[0]?.value[0]).toBeCloseTo(190, 6);

        const orbit = await client.helpers.scene3d.orbit({ radius: 10, count: 5 });
        expect(orbit.keys).toHaveLength(5);

        const points = await client.helpers.keyframe.scatter({ seed: 1, count: 3 });
        expect(points).toHaveLength(3);

        expect(await client.helpers.keyframe.stagger(3, 100)).toBe(300);
    });

    it('matches the shared easing and timeline golden corpus', async () => {
        const corpus = JSON.parse(
            readFileSync(
                fileURLToPath(
                    new URL(
                        '../../../../crates/osb-runtime/tests/golden/helpers/easing_timeline.json',
                        import.meta.url
                    )
                ),
                'utf8'
            )
        ) as {
            easing: { name: string; input: Record<string, any>; expected: number | number[] }[];
            timeline: {
                input: { clips: unknown[] };
                duration: number;
                flush: { clips: { start: number; channel: { keys: { time: number }[] } }[] };
            };
        };
        for (const testCase of corpus.easing) {
            const easing =
                (OsbEasing as Record<string, OsbEasing>)[testCase.input.easing] ?? OsbEasing.None;
            let actual: number | number[];
            switch (testCase.name) {
                case 'amplifyEasing':
                    actual = await client.helpers.easing.amplify(
                        easing,
                        testCase.input.t,
                        testCase.input.amount
                    );
                    break;
                case 'stretchEasing':
                    actual = await client.helpers.easing.stretch(
                        easing,
                        testCase.input.t,
                        testCase.input.from,
                        testCase.input.to
                    );
                    break;
                case 'reverseEasing':
                    actual = await client.helpers.easing.reverse(easing, testCase.input.t);
                    break;
                case 'mirrorEasing':
                    actual = await client.helpers.easing.mirror(easing, testCase.input.t);
                    break;
                case 'pingPongEasing':
                    actual = await client.helpers.easing.pingPong(easing, testCase.input.t);
                    break;
                case 'sampleEasing':
                    actual = await client.helpers.easing.sample(easing, testCase.input.count);
                    break;
                case 'sampleBezier':
                    actual = await client.helpers.easing.sampleBezier(
                        testCase.input.x1,
                        testCase.input.y1,
                        testCase.input.x2,
                        testCase.input.y2,
                        testCase.input.count
                    );
                    break;
                default:
                    throw new Error(`unknown easing case ${testCase.name}`);
            }
            if (Array.isArray(testCase.expected)) {
                const expected = testCase.expected as number[];
                const values = actual as number[];
                expect(values).toHaveLength(expected.length);
                values.forEach((value, index) => expect(value).toBeCloseTo(expected[index]!, 6));
            } else {
                expect(actual as number).toBeCloseTo(testCase.expected, 6);
            }
        }

        const timeline = corpus.timeline.input as never;
        expect(await client.helpers.timeline.duration(timeline)).toBeCloseTo(
            corpus.timeline.duration,
            6
        );
        const flushed = await client.helpers.timeline.flush(timeline);
        expect((flushed.clips ?? []).map(clip => clip.channel.keys.map(key => key.time))).toEqual(
            corpus.timeline.flush.clips.map(clip => clip.channel.keys.map(key => key.time))
        );
    });

    it('re-eases and retimes a whole 3D scene', async () => {
        const scene = {
            nodes: [
                {
                    sprite: 'sb/dot.png',
                    position: [
                        { time: 0, value: [0, 0, 0] },
                        { time: 100, value: [100, 0, 0] },
                    ],
                    children: [
                        {
                            sprite: 'sb/child.png',
                            zDepth: [
                                { time: 0, value: 0 },
                                { time: 100, value: 10 },
                            ],
                        },
                    ],
                },
            ],
            camera: {
                position: [
                    { time: 0, value: [0, 0, 5] },
                    { time: 100, value: [0, 0, 10] },
                ],
            },
        };
        const eased = (await client.helpers.scene3d.applyEasing(scene, {
            easing: 'InQuad',
            samples: 4,
        })) as typeof scene;
        expect(eased.nodes[0]!.children[0]!.zDepth.length).toBeGreaterThan(2);
        expect(eased.camera.position.length).toBeGreaterThan(2);
        const retimed = (await client.helpers.scene3d.retime(eased, {
            factor: 2,
        })) as typeof scene;
        expect(retimed.nodes[0]!.position.at(-1)!.time).toBe(200);
        const bezier = (await client.helpers.scene3d.applyBezier(scene, {
            x1: 0.42,
            y1: 0,
            x2: 0.58,
            y2: 1,
            samples: 4,
        })) as typeof scene;
        expect(bezier.nodes[0]!.position.length).toBeGreaterThan(2);

        const look = await client.helpers.scene3d.lookAt([0, 0, 0], [0, 0, 10], {
            up: [0, 1, 0],
        });
        expect(look[0]).toBeCloseTo(0, 6);
        expect(look[1]).toBeCloseTo(0, 6);
        expect(look[2]).toBeCloseTo(0, 6);
        const positions = {
            keys: [
                { time: 0, value: [0, 0, 0] },
                { time: 100, value: [10, 0, 0] },
            ],
        };
        const facing = await client.helpers.scene3d.lookAtChannel(positions, [0, 0, 10]);
        expect(facing.keys).toHaveLength(2);
        const trails = await client.helpers.scene3d.trail(positions, { count: 3, spacing: 100 });
        expect(trails).toHaveLength(3);
        expect(trails[2]!.keys[0]!.time).toBe(200);
        const billboard = await client.helpers.scene3d.billboard([0, 0, 0], [0, 0, 5], {
            up: [0, 1, 0],
        });
        expect(billboard.every(value => Math.abs(value) < 1e-6)).toBe(true);
        const text = (await client.helpers.scene3d.text('AB', {
            lineHeight: 16,
            glyphs: {
                A: { sprite: 'sb/a.png', advance: 10, width: 8, height: 12 },
                B: { sprite: 'sb/b.png', advance: 9, width: 8, height: 12 },
            },
        })) as { glyphs: unknown[] };
        expect(text.glyphs).toHaveLength(2);
    });

    it('runs the 2D command helpers', async () => {
        const commands = [
            {
                kind: 'fade',
                startTime: 0,
                endTime: 100,
                easing: OsbEasing.None,
                start: { kind: 'scalar', value: 0 },
                end: { kind: 'scalar', value: 1 },
            },
            {
                kind: 'fade',
                startTime: 200,
                endTime: 300,
                easing: OsbEasing.None,
                start: { kind: 'scalar', value: 1 },
                end: { kind: 'scalar', value: 0 },
            },
        ] as unknown as StoryboardCommand[];

        const shifted = await client.helpers.command.shiftCommands(commands, 50);
        expect(shifted[0]?.startTime).toBe(50);

        const selected = await client.helpers.command.selectCommands(commands, {
            start: 150,
        });
        expect(selected).toHaveLength(1);
        expect(selected[0]?.startTime).toBe(200);

        const merged = await client.helpers.command.mergeCommands(commands);
        expect(merged).toHaveLength(2);

        const duplicated = await client.helpers.command.duplicateCommands(commands, {
            offset: 1000,
            count: 2,
        });
        expect(duplicated).toHaveLength(4);
    });

    it('shares the motion-graphics helpers between 2D and 3D', async () => {
        // A 2D channel (no Z): the Z axis is optional.
        const scaled = await client.helpers.keyframe.scaleKeyframes(
            {
                keys: [
                    { time: 0, value: [1, 2] },
                    { time: 100, value: [3, 4] },
                ],
            },
            2
        );
        expect(scaled.keys[1]?.value).toEqual([6, 8]);

        // A 3D channel uses the same helper.
        const moved = await client.helpers.keyframe.offsetKeyframes(
            { keys: [{ time: 0, value: [1, 2, 3] }] },
            1
        );
        expect(moved.keys[0]?.value).toEqual([2, 3, 4]);

        // The 3D constructor and the shared origin/anchor helper.
        const orbit = await client.helpers.scene3d.orbit({ radius: 10, count: 5 });
        expect(orbit.keys).toHaveLength(5);
        const resolved = await client.helpers.origin.resolveAnchor(
            OsbOrigin.Centre,
            { x: 10, y: -5 },
            100,
            100
        );
        expect(resolved.x).toBeCloseTo(60, 6);
        expect(resolved.y).toBeCloseTo(45, 6);

        // The same keyframe helper applied to a 2D command channel.
        const commands = [
            {
                kind: 'fade',
                startTime: 0,
                endTime: 100,
                easing: OsbEasing.None,
                start: { kind: 'scalar', value: 0 },
                end: { kind: 'scalar', value: 1 },
            },
            {
                kind: 'fade',
                startTime: 100,
                endTime: 200,
                easing: OsbEasing.None,
                start: { kind: 'scalar', value: 1 },
                end: { kind: 'scalar', value: 0 },
            },
        ] as unknown as StoryboardCommand[];
        const flattened = await client.helpers.keyframe.transformCommands(
            commands,
            'fade',
            'keyframe.flatten',
            { mode: 'mean' }
        );
        expect(flattened).toHaveLength(1);
        expect(flattened[0]?.startTime).toBe(0);
        expect(flattened[0]?.endTime).toBe(200);

        // The command group is the same object as the shared helper group.
        expect(typeof client.helpers.command.shiftCommands).toBe('function');
    });

    it('manipulates easings, timelines and depth anchors', async () => {
        // InQuad at 0.5 is 0.25; amplifying about linear gives 0.5 + (0.25-0.5)*2.
        expect(await client.helpers.easing.amplify(OsbEasing.InQuad, 0.5, 2)).toBeCloseTo(0, 6);
        expect((await client.helpers.easing.sample(OsbEasing.OutQuad, 5)).length).toBe(5);

        const clip = (start: number): TimelineClipItem => ({
            start,
            channel: {
                keys: [
                    { time: 0, value: [0] },
                    { time: 100, value: [1] },
                ],
            },
        });
        const timeline: TimelineTree = { clips: [clip(0), clip(200)] };
        expect(await client.helpers.timeline.duration(timeline)).toBeCloseTo(300, 6);
        const flushed = await client.helpers.timeline.flush(timeline);
        expect(flushed.clips?.[1]?.channel.keys[0]?.time).toBe(200);
        expect((await client.helpers.timeline.merge(timeline, timeline)).clips).toHaveLength(4);

        const anchor = await client.helpers.origin.resolveAnchor3d(
            OsbOrigin.Centre,
            { x: 10, y: -5, z: 42 },
            100,
            100
        );
        expect(anchor.z).toBeCloseTo(42, 6);

        const commands = [
            {
                kind: 'fade',
                startTime: 0,
                endTime: 100,
                easing: OsbEasing.None,
                start: { kind: 'scalar', value: 0 },
                end: { kind: 'scalar', value: 1 },
            },
        ] as unknown as StoryboardCommand[];
        const withEasing = await client.helpers.command.setEasing(commands, OsbEasing.InQuad);
        expect(withEasing[0]?.easing).toBe(OsbEasing.InQuad);
        expect(
            (await client.helpers.command.applyEasing(commands, 'fade', OsbEasing.InQuad, 4)).length
        ).toBeGreaterThan(1);
    });
});
