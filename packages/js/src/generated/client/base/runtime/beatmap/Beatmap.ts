import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { BeatmapAPI } from '../../../../api/beatmap/BeatmapAPI';
import type { Beatmap as BeatmapModel } from '../../../../models/beatmap/Beatmap';
import type { ControlPointsResult } from '../../../../models/api/beatmap/ControlPointsResult';
import type { HitObjectsResult } from '../../../../models/api/beatmap/HitObjectsResult';
import type { OptionalControlPointResult } from '../../../../models/api/beatmap/OptionalControlPointResult';
import type { TimingPointsResult } from '../../../../models/api/beatmap/TimingPointsResult';
import type { TimingTicksResult } from '../../../../models/api/beatmap/TimingTicksResult';
import { BeatmapFromJSON } from '../../../../models/beatmap/Beatmap';
import { BeatmapConfigureRequestToJSON } from '../../../../models/api/beatmap/BeatmapConfigureRequest';
import { BeatmapTimeRequestToJSON } from '../../../../models/api/beatmap/BeatmapTimeRequest';
import { BeatmapValueRequestToJSON } from '../../../../models/api/beatmap/BeatmapValueRequest';
import { ControlPointFromJSON } from '../../../../models/beatmap/ControlPoint';
import { ControlPointsResultFromJSON } from '../../../../models/api/beatmap/ControlPointsResult';
import { DifficultyRangeRequestToJSON } from '../../../../models/api/beatmap/DifficultyRangeRequest';
import { HitObjectsResultFromJSON } from '../../../../models/api/beatmap/HitObjectsResult';
import { OptionalControlPointResultFromJSON } from '../../../../models/api/beatmap/OptionalControlPointResult';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import { TimingPointsResultFromJSON } from '../../../../models/api/beatmap/TimingPointsResult';
import { TimingTickRequestToJSON } from '../../../../models/api/beatmap/TimingTickRequest';
import { TimingTicksResultFromJSON } from '../../../../models/api/beatmap/TimingTicksResult';
import type { Beatmap as BeatmapRuntime } from '../../../runtime/beatmap/Beatmap';
import type { ControlPoint } from '../../../runtime/beatmap/ControlPoint';
import type { BeatmapConfigureOptions, BeatmapTimeOptions, DifficultyRangeOptions, TimingTickOptions } from '../../../options';
import { isBeatmapTimeOptions, isDifficultyRangeOptions, isTimingTickOptions } from '../../../options';

/**
 * The abstract osbClient `Beatmap` base client.
 */
export abstract class Beatmap implements Disposable {
    /** Creates a new `Beatmap` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: BeatmapModel
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The beat duration at the time
     */
    async beatDurationAt(time: number): Promise<number>;
    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The beat duration at the time
     */
    async beatDurationAt(options: BeatmapTimeOptions): Promise<number>;
    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The beat duration at the time
     */
    async beatDurationAt(...args: unknown[]): Promise<number> {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`beatDurationAt: unsupported arguments`);
              })();
        return (await new BeatmapAPI(this.configuration).beatDurationAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['beatDurationAt']>[0])).value;
    }

    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * Synchronous variant of `beatDurationAt`.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The beat duration at the time
     */
    beatDurationAtSync(time: number): number;
    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * Synchronous variant of `beatDurationAt`.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The beat duration at the time
     */
    beatDurationAtSync(options: BeatmapTimeOptions): number;
    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * Synchronous variant of `beatDurationAt`.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The beat duration at the time
     */
    beatDurationAtSync(...args: unknown[]): number {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`beatDurationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Beatmap.beatDurationAt', BeatmapTimeRequestToJSON({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['beatDurationAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The BPM at the time
     */
    async bpmAt(time: number): Promise<number>;
    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The BPM at the time
     */
    async bpmAt(options: BeatmapTimeOptions): Promise<number>;
    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The BPM at the time
     */
    async bpmAt(...args: unknown[]): Promise<number> {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`bpmAt: unsupported arguments`);
              })();
        return (await new BeatmapAPI(this.configuration).bpmAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['bpmAt']>[0])).value;
    }

    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * Synchronous variant of `bpmAt`.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The BPM at the time
     */
    bpmAtSync(time: number): number;
    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * Synchronous variant of `bpmAt`.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The BPM at the time
     */
    bpmAtSync(options: BeatmapTimeOptions): number;
    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * Synchronous variant of `bpmAt`.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The BPM at the time
     */
    bpmAtSync(...args: unknown[]): number {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`bpmAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Beatmap.bpmAt', BeatmapTimeRequestToJSON({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['bpmAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The active control point, if any
     */
    async controlPointAt(time: number): Promise<OptionalControlPointResult>;
    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active control point, if any
     */
    async controlPointAt(options: BeatmapTimeOptions): Promise<OptionalControlPointResult>;
    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active control point, if any
     */
    async controlPointAt(...args: unknown[]): Promise<OptionalControlPointResult> {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`controlPointAt: unsupported arguments`);
              })();
        return new BeatmapAPI(this.configuration).controlPointAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['controlPointAt']>[0]);
    }

    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * Synchronous variant of `controlPointAt`.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The active control point, if any
     */
    controlPointAtSync(time: number): OptionalControlPointResult;
    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * Synchronous variant of `controlPointAt`.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active control point, if any
     */
    controlPointAtSync(options: BeatmapTimeOptions): OptionalControlPointResult;
    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * Synchronous variant of `controlPointAt`.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active control point, if any
     */
    controlPointAtSync(...args: unknown[]): OptionalControlPointResult {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`controlPointAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Beatmap.controlPointAt', BeatmapTimeRequestToJSON({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['controlPointAt']>[0]), OptionalControlPointResultFromJSON);
    }

    /**
     * Return every timing and inherited control point in playback order.
     *
     * @returns The beatmap's control points
     */
    async controlPoints(): Promise<ControlPointsResult> {
        return new BeatmapAPI(this.configuration).controlPoints({ beatmap: this.value } as Parameters<BeatmapAPI['controlPoints']>[0]);
    }

    /**
     * Return every timing and inherited control point in playback order.
     *
     * Synchronous variant of `controlPoints`.
     *
     * @returns The beatmap's control points
     */
    controlPointsSync(): ControlPointsResult {
        return syncBridgeCall(this.configuration, 'Beatmap.controlPoints', BeatmapValueRequestToJSON({ beatmap: this.value } as Parameters<BeatmapAPI['controlPoints']>[0]), ControlPointsResultFromJSON);
    }

    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param difficulty The difficulty setting value in `0..=10`.
     * @param min The output value at difficulty `0`.
     * @param mid The output value at difficulty `5`.
     * @param max The output value at difficulty `10`.
     *
     * @returns The scaled difficulty value
     */
    async difficultyRange(difficulty: number, min: number, mid: number, max: number): Promise<number>;
    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @returns The scaled difficulty value
     */
    async difficultyRange(options: DifficultyRangeOptions): Promise<number>;
    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @returns The scaled difficulty value
     */
    async difficultyRange(...args: unknown[]): Promise<number> {
        const options: DifficultyRangeOptions =
            args.length === 1 && isDifficultyRangeOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ difficulty: args[0], min: args[1], mid: args[2], max: args[3] } as DifficultyRangeOptions)
            : (() => {
                  throw new TypeError(`difficultyRange: unsupported arguments`);
              })();
        return (await new BeatmapAPI(this.configuration).difficultyRange(options)).value;
    }

    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * Synchronous variant of `difficultyRange`.
     *
     * @param difficulty The difficulty setting value in `0..=10`.
     * @param min The output value at difficulty `0`.
     * @param mid The output value at difficulty `5`.
     * @param max The output value at difficulty `10`.
     *
     * @returns The scaled difficulty value
     */
    difficultyRangeSync(difficulty: number, min: number, mid: number, max: number): number;
    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * Synchronous variant of `difficultyRange`.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @returns The scaled difficulty value
     */
    difficultyRangeSync(options: DifficultyRangeOptions): number;
    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * Synchronous variant of `difficultyRange`.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @returns The scaled difficulty value
     */
    difficultyRangeSync(...args: unknown[]): number {
        const options: DifficultyRangeOptions =
            args.length === 1 && isDifficultyRangeOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ difficulty: args[0], min: args[1], mid: args[2], max: args[3] } as DifficultyRangeOptions)
            : (() => {
                  throw new TypeError(`difficultyRange: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Beatmap.difficultyRange', DifficultyRangeRequestToJSON(options), ScalarResultFromJSON)).value;
    }

    /**
     * Return the number of hit objects in the beatmap.
     *
     * @returns The number of hit objects
     */
    async hitObjectCount(): Promise<number> {
        return (await new BeatmapAPI(this.configuration).hitObjectCount({ beatmap: this.value } as Parameters<BeatmapAPI['hitObjectCount']>[0])).value;
    }

    /**
     * Return the number of hit objects in the beatmap.
     *
     * Synchronous variant of `hitObjectCount`.
     *
     * @returns The number of hit objects
     */
    hitObjectCountSync(): number {
        return (syncBridgeCall(this.configuration, 'Beatmap.hitObjectCount', BeatmapValueRequestToJSON({ beatmap: this.value } as Parameters<BeatmapAPI['hitObjectCount']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @returns The beatmap's hit objects
     */
    async hitObjects(): Promise<HitObjectsResult> {
        return new BeatmapAPI(this.configuration).hitObjects({ beatmap: this.value } as Parameters<BeatmapAPI['hitObjects']>[0]);
    }

    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * Synchronous variant of `hitObjects`.
     *
     * @returns The beatmap's hit objects
     */
    hitObjectsSync(): HitObjectsResult {
        return syncBridgeCall(this.configuration, 'Beatmap.hitObjects', BeatmapValueRequestToJSON({ beatmap: this.value } as Parameters<BeatmapAPI['hitObjects']>[0]), HitObjectsResultFromJSON);
    }

    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @returns The beatmap model
     */
    async info(): Promise<BeatmapRuntime> {
        const value = await new BeatmapAPI(this.configuration).info({ beatmap: this.value } as Parameters<BeatmapAPI['info']>[0]);
        return this.createValueClient('Beatmap', value) as BeatmapRuntime;
    }

    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * Synchronous variant of `info`.
     *
     * @returns The beatmap model
     */
    infoSync(): BeatmapRuntime {
        const value = syncBridgeCall(this.configuration, 'Beatmap.info', BeatmapValueRequestToJSON({ beatmap: this.value } as Parameters<BeatmapAPI['info']>[0]), BeatmapFromJSON);
        return this.createValueClient('Beatmap', value) as BeatmapRuntime;
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The active red timing point
     */
    async timingPointAt(time: number): Promise<ControlPoint>;
    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active red timing point
     */
    async timingPointAt(options: BeatmapTimeOptions): Promise<ControlPoint>;
    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active red timing point
     */
    async timingPointAt(...args: unknown[]): Promise<ControlPoint> {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`timingPointAt: unsupported arguments`);
              })();
        const value = await new BeatmapAPI(this.configuration).timingPointAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['timingPointAt']>[0]);
        return this.createValueClient('ControlPoint', value) as ControlPoint;
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * Synchronous variant of `timingPointAt`.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The active red timing point
     */
    timingPointAtSync(time: number): ControlPoint;
    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * Synchronous variant of `timingPointAt`.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active red timing point
     */
    timingPointAtSync(options: BeatmapTimeOptions): ControlPoint;
    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * Synchronous variant of `timingPointAt`.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active red timing point
     */
    timingPointAtSync(...args: unknown[]): ControlPoint {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`timingPointAt: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Beatmap.timingPointAt', BeatmapTimeRequestToJSON({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['timingPointAt']>[0]), ControlPointFromJSON);
        return this.createValueClient('ControlPoint', value) as ControlPoint;
    }

    /**
     * Return all red timing points in the beatmap.
     *
     * @returns The beatmap's red timing points
     */
    async timingPoints(): Promise<TimingPointsResult> {
        return new BeatmapAPI(this.configuration).timingPoints({ beatmap: this.value } as Parameters<BeatmapAPI['timingPoints']>[0]);
    }

    /**
     * Return all red timing points in the beatmap.
     *
     * Synchronous variant of `timingPoints`.
     *
     * @returns The beatmap's red timing points
     */
    timingPointsSync(): TimingPointsResult {
        return syncBridgeCall(this.configuration, 'Beatmap.timingPoints', BeatmapValueRequestToJSON({ beatmap: this.value } as Parameters<BeatmapAPI['timingPoints']>[0]), TimingPointsResultFromJSON);
    }

    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param startTime The range start time in milliseconds.
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(startTime: number, endTime: number, snapDivisor: number): Promise<TimingTicksResult>;
    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(options: TimingTickOptions): Promise<TimingTicksResult>;
    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(...args: unknown[]): Promise<TimingTicksResult> {
        const options: TimingTickOptions =
            args.length === 1 && isTimingTickOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], snapDivisor: args[2] } as TimingTickOptions)
            : (() => {
                  throw new TypeError(`timingTicks: unsupported arguments`);
              })();
        return new BeatmapAPI(this.configuration).timingTicks({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['timingTicks']>[0]);
    }

    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * Synchronous variant of `timingTicks`.
     *
     * @param startTime The range start time in milliseconds.
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     *
     * @returns The timing ticks in the requested range
     */
    timingTicksSync(startTime: number, endTime: number, snapDivisor: number): TimingTicksResult;
    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * Synchronous variant of `timingTicks`.
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @returns The timing ticks in the requested range
     */
    timingTicksSync(options: TimingTickOptions): TimingTicksResult;
    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * Synchronous variant of `timingTicks`.
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @returns The timing ticks in the requested range
     */
    timingTicksSync(...args: unknown[]): TimingTicksResult {
        const options: TimingTickOptions =
            args.length === 1 && isTimingTickOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], snapDivisor: args[2] } as TimingTickOptions)
            : (() => {
                  throw new TypeError(`timingTicks: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Beatmap.timingTicks', TimingTickRequestToJSON({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['timingTicks']>[0]), TimingTicksResultFromJSON);
    }

    /**
     * Update the beatmap runtime value's metadata fields and return it.
     *
     * @returns Update the beatmap runtime value's metadata fields and return it.
     */
    async configure(options: BeatmapConfigureOptions): Promise<BeatmapRuntime> {
        const value = await new BeatmapAPI(this.configuration).configure({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['configure']>[0]);
        return this.createValueClient('Beatmap', value) as BeatmapRuntime;
    }

    /**
     * Update the beatmap runtime value's metadata fields and return it.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Update the beatmap runtime value's metadata fields and return it.
     */
    configureSync(options: BeatmapConfigureOptions): BeatmapRuntime {
        const value = syncBridgeCall(this.configuration, 'Beatmap.configure', BeatmapConfigureRequestToJSON({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['configure']>[0]), BeatmapFromJSON);
        return this.createValueClient('Beatmap', value) as BeatmapRuntime;
    }
}
