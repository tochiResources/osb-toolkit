import { describe, expect, it } from 'vitest';

import { ErrorCode, TochiResError } from '@tochii/errors';

import {
    BooleanOperation,
    CoreColor,
    CoreCommand,
    CoreEasing,
    CoreKeyframe,
    CoreOrigin,
    CoreTimeline,
    Curve,
    Engine,
    Origin,
    CurveKind,
    CubicBezierEasing,
    OsbEasing,
    Generator,
    Layer as OsbClientLayer,
    OsbOrigin,
    createClient,
    ResponseError,
    Sprite as OsbClientSprite,
    type StoryboardCommand,
} from '../../src/index';
const client = createClient();

describe('@tochii/osb-sdk-js (runtime)', () => {
    it('edits sprite commands, stats, bounds and initial state', async () => {
        const sb = new Generator();
        try {
            const layer = await sb.getLayer('Foreground');
            const sprite = await layer.createSprite('sb/dot.png', OsbOrigin.Centre, {
                x: 320,
                y: 240,
            });
            await sprite.command({
                kind: 'move',
                startTime: 0,
                endTime: 1000,
                easing: OsbEasing.None,
                start: { kind: 'vector2', value: { x: 0, y: 0 } },
                end: { kind: 'vector2', value: { x: 100, y: 0 } },
            });
            await sprite.command({
                kind: 'fade',
                startTime: 0,
                endTime: 1000,
                easing: CubicBezierEasing(0.42, 0, 0.58, 1),
                start: { kind: 'scalar', value: 0 },
                end: { kind: 'scalar', value: 1 },
            });
            const state = await sprite.stateAt(500);
            expect(state.position.x).toBeCloseTo(50, 6);
            const commands = await sprite.commands();
            expect(commands.commands).toHaveLength(2);
            const fade = commands.commands.find(command => command.kind === 'fade');
            expect(fade?.easing).toMatchObject({ x1: 0.42, y1: 0, x2: 0.58, y2: 1 });
            const stats = await sprite.commandStats();
            expect(stats.commandCount).toBe(2);
            expect(stats.commandCost).toBe(2);
            expect(stats.hasMoveCommand).toBe(true);
            expect(stats.hasFadeCommand).toBe(true);
            expect(await sprite.isActive(500)).toBe(true);
            expect(await sprite.isActive(1500)).toBe(false);
            const range = await sprite.timeRange();
            expect(range.start).toBe(0);
            expect(range.end).toBe(1000);
            expect(await sprite.inScreenBounds({ size: { x: 100, y: 100 }, time: 500 })).toBe(true);

            const updated = await sprite.setInitialState({
                name: 'Dot',
                texturePath: 'sb/new.png',
                position: { x: 10, y: 20 },
                exclude: true,
                commandSplitThreshold: 5,
                opacity: 0.5,
            });
            expect(updated.name).toBe('Dot');
            expect(updated.texturePath).toBe('sb/new.png');
            expect(updated.exclude).toBe(true);
            expect(updated.commandSplitThreshold).toBe(5);
            await sprite.setName('Renamed');
            await sprite.setExclude(false);
            const info = await sprite.info();
            expect(info.name).toBe('Renamed');
            expect(info.exclude).toBe(false);

            expect(
                await sprite.clearCommands({
                    kind: 'fade',
                    fromTime: 200,
                    toTime: 800,
                    cleanCut: true,
                })
            ).toBe(true);
            const afterCut = await sprite.commandStats();
            expect(afterCut.byKind.find(entry => entry.kind === 'fade')?.count).toBe(2);
            expect(await sprite.clearAllCommands()).toBe(true);
            expect((await sprite.commands()).commands).toHaveLength(0);
        } finally {
            sb.dispose();
        }
    });

    it('exposes generator context random, fft and authoring helpers', async () => {
        const sb = new Generator();
        try {
            const configured = await sb.configureContext({
                name: 'Effect',
                baseName: 'base',
                storyboardFolder: 'sb',
                multithreaded: true,
                randomSeed: 42,
            });
            expect(configured.name).toBe('Effect');
            expect(configured.baseName).toBe('base');
            expect(configured.storyboardFolder).toBe('sb');
            expect(configured.multithreaded).toBe(true);
            expect(configured.randomSeed).toBe(42);

            expect((await sb.seed(99)).seed).toBe(99);
            expect((await sb.randomSeed()).seed).toBe(99);
            const firstInt = (await sb.randomInt({ min: 0, max: 1000 })).value;
            await sb.seed(99);
            const secondInt = (await sb.randomInt({ min: 0, max: 1000 })).value;
            expect(secondInt).toBe(firstInt);

            expect(await sb.getFftFrequency({ customFrequency: 1000 })).toBe(1000);
            expect(await sb.getFftFrequency({ customFrequency: 2000 })).toBe(2000);
            const fft = await sb.getFft({
                time: 0,
                magnitudes: 4,
                floatingPointValues: 16,
                lengthMultiplier: 2,
            });
            expect(fft.magnitudes).toHaveLength(8);

            await sb.addDependency('dep.txt');
            expect(await sb.isWatched('dep.txt')).toBe(true);
            await sb.log('one');
            await sb.log({ text: 'two' });
            expect(await sb.logText()).toBe('one\ntwo\n');
            await sb.setLog({ text: 'reset' });
            expect(await sb.logText()).toBe('reset\n');
            const info = await sb.contextInfo();
            expect(info.dependencies).toContain('dep.txt');
            expect(info.log).toBe('reset\n');
        } finally {
            sb.dispose();
        }
    });

    it('runs typed keyframe and helper clients', async () => {
        const channel = {
            keys: [
                { time: 0, value: [1] },
                { time: 100, value: [2] },
            ],
        };
        const scaled = (await CoreKeyframe.scaleKeyframes({ channel, factor: 3 })) as unknown as {
            keys: { time: number; value: number[] }[];
        };
        expect(scaled.keys[0]?.value[0]).toBeCloseTo(3, 6);
        expect(scaled.keys[1]?.value[0]).toBeCloseTo(6, 6);
        const flattened = (await CoreKeyframe.flatten({
            channel: {
                keys: [
                    { time: 0, value: [0, 2] },
                    { time: 100, value: [2, 4] },
                ],
            },
            mode: 'mean',
        })) as unknown as { keys: { value: number[] }[] };
        expect(flattened.keys[0]?.value[0]).toBeCloseTo(1, 6);

        const command = {
            kind: 'fade',
            startTime: 0,
            endTime: 100,
            easing: OsbEasing.None,
            start: { kind: 'scalar', value: 0 },
            end: { kind: 'scalar', value: 1 },
        } as unknown as StoryboardCommand;
        const shifted = (await CoreCommand.shiftCommands({
            commands: [command],
            delta: 100,
        })) as StoryboardCommand[];
        expect(shifted[0]?.startTime).toBe(100);
        expect(shifted[0]?.endTime).toBe(200);

        const lightened = (await CoreColor.lighten({
            color: { r: 0.5, g: 0.5, b: 0.5, a: 1 },
            amount: 0.1,
        })) as { r: number };
        expect(lightened.r).toBeGreaterThan(0.5);

        const anchor = (await CoreOrigin.resolveAnchor({
            origin: OsbOrigin.Centre,
            anchor: { x: 10, y: -5 },
            width: 100,
            height: 100,
        })) as { x: number; y: number };
        expect(anchor.x).toBeCloseTo(60, 6);
        expect(anchor.y).toBeCloseTo(45, 6);

        expect(
            await CoreEasing.stretchEasing({
                easing: OsbEasing.InQuad,
                t: 50,
                from: 0,
                to: 100,
            })
        ).toBeCloseTo(0.25, 6);

        const timeline = (await CoreTimeline.shift({
            timeline: { clips: [{ start: 0, channel }] },
            delta: 100,
        })) as { clips: { start: number }[] };
        expect(timeline.clips[0]?.start).toBe(100);
    });

    it('accepts options objects for the handle-bound osbClient', async () => {
        const sb = new Generator();
        try {
            const layer = await sb.getLayer('Foreground');
            expect(OsbClientLayer.instanceOf(layer)).toBe(true);

            const sprite = await layer.createSprite({
                path: 'sb/dot.png',
                origin: OsbOrigin.Centre,
            });
            expect(OsbClientSprite.instanceOf(sprite)).toBe(true);

            await sprite.command({
                kind: 'move',
                startTime: 0,
                endTime: 1000,
                easing: OsbEasing.None,
                start: { kind: 'vector2', value: { x: 0, y: 0 } },
                end: { kind: 'vector2', value: { x: 100, y: 0 } },
            });
            const state = await sprite.stateAt({ time: 500 });
            expect(state.position.x).toBeCloseTo(50, 4);
        } finally {
            sb.dispose();
        }
    });

    it('surfaces bridge errors', async () => {
        const sb = new Generator();
        try {
            const audio = await sb.createAudio();
            expect(() => audio.fft({ path: 'does-not-exist.wav' })).toThrow();
        } finally {
            sb.dispose();
        }
    });

    it('raises typed errors for bridge failures', async () => {
        const sb = new Generator();
        try {
            const audio = await sb.createAudio();
            let error: unknown;
            try {
                audio.fft({ path: 'does-not-exist.wav' });
            } catch (value) {
                error = value;
            }
            expect(error).toBeInstanceOf(TochiResError);
            expect(error).toBeInstanceOf(ResponseError);
            expect(error).toMatchObject({
                code: ErrorCode.ApiBadRequest,
                category: 'api',
                name: 'ResponseError',
            });
        } finally {
            sb.dispose();
        }
    });

    it('drives the curve library', async () => {
        const curve = {
            kind: CurveKind.Linear,
            points: [
                { x: 0, y: 0 },
                { x: 100, y: 0 },
            ],
        };
        expect(await Curve.length({ curve })).toBeCloseTo(100, 6);
        expect((await Curve.point({ curve, t: 0.5 })).x).toBeCloseTo(50, 6);
        expect((await Curve.sample({ curve, count: 3 })).points).toHaveLength(3);
        expect((await Curve.boundingBox({ curve })).max.x).toBeCloseTo(100, 6);
        const simplified = await Curve.simplify({
            points: [
                { x: 0, y: 0 },
                { x: 1, y: 0.05 },
                { x: 2, y: 0 },
                { x: 3, y: 0 },
            ],
            tolerance: 0.1,
        });
        expect(simplified.points).toHaveLength(2);
        expect((await Curve.normal({ curve, t: 0.5 })).x).toBeCloseTo(0, 6);
        expect(await Curve.curvature({ curve, t: 0.5 })).toBeCloseTo(0, 6);
        expect(await Curve.distanceTo({ curve, point: { x: 50, y: 10 } })).toBeCloseTo(10, 6);
        expect((await Curve.offset({ curve, distance: 5 })).points).toHaveLength(2);
        expect(
            (
                await Curve.arc({
                    center: { x: 0, y: 0 },
                    radius: 10,
                    startAngle: 0,
                    sweepAngle: 180,
                    count: 3,
                })
            ).points
        ).toHaveLength(3);
        expect(
            (await Curve.ellipse({ center: { x: 0, y: 0 }, radiusX: 4, radiusY: 2, count: 4 }))
                .points
        ).toHaveLength(4);
        const hit = await Curve.lineIntersect({
            a1: { x: 0, y: 0 },
            a2: { x: 10, y: 10 },
            b1: { x: 0, y: 10 },
            b2: { x: 10, y: 0 },
        });
        expect(hit?.x).toBeCloseTo(5, 6);
        const fit = await Curve.fit({
            points: [
                { x: 0, y: 0 },
                { x: 25, y: 0 },
                { x: 50, y: 0 },
                { x: 75, y: 0 },
                { x: 100, y: 0 },
            ],
            tolerance: 0.5,
        });
        expect(fit.curves).toHaveLength(1);
        expect(
            (
                await Curve.stroke({
                    points: [
                        { x: 0, y: 0 },
                        { x: 10, y: 0 },
                    ],
                    width: 2,
                })
            ).points
        ).toHaveLength(4);
        const square = (x: number) => [
            { x, y: 0 },
            { x: x + 10, y: 0 },
            { x: x + 10, y: 10 },
            { x, y: 10 },
        ];
        const intersection = await Curve.boolean({
            subject: square(0),
            clip: square(5),
            operation: BooleanOperation.Intersection,
        });
        expect(intersection.contours).toHaveLength(1);
    });

    it('unwraps osbClient single-field results', async () => {
        expect(typeof (await Engine.version())).toBe('string');
        expect(typeof (await CoreEasing.applyEasing({ easing: OsbEasing.None, t: 0.5 }))).toBe(
            'number'
        );
        expect(
            typeof (await Origin.inScreenBounds({
                position: { x: 427, y: 240 },
                size: { x: 100, y: 100 },
                rotation: 0,
                origin: { x: 50, y: 50 },
            }))
        ).toBe('boolean');
        expect(
            await Curve.lineIntersect({
                a1: { x: 0, y: 0 },
                a2: { x: 10, y: 0 },
                b1: { x: 0, y: 10 },
                b2: { x: 10, y: 10 },
            })
        ).toBeNull();
    });

    it('diagnoses storyboards and mapsets', async () => {
        const report = await client.diagnostics.diagnoseOsu({
            text: 'osu file format v14\n\n[General]\nAudioFilename: song.mp3\nMode: 0\n',
        });
        expect(report.errorCount).toBeGreaterThanOrEqual(1);
    });

    it('optimizes storyboards', async () => {
        const result = await client.optimize.optimizeOsb({
            text: '[Events]\nSprite,Foreground,Centre,"sb/dot.png",320,240\n F,0,0,100,0,1\n F,0,0,100,0,1\n',
            options: { deduplicate: true },
        });
        expect(result.stats.deduplicated).toBe(1);
        expect(result.osb).toContain('Sprite');
    });
});
