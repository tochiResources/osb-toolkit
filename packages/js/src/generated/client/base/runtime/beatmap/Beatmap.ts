import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { BeatmapAPI } from '../../../../api/beatmap/BeatmapAPI';
import type { Beatmap as BeatmapModel } from '../../../../models/beatmap/Beatmap';
import type { ControlPointsResult } from '../../../../models/api/beatmap/ControlPointsResult';
import type { HitObjectsResult } from '../../../../models/api/beatmap/HitObjectsResult';
import type { OptionalControlPointResult } from '../../../../models/api/beatmap/OptionalControlPointResult';
import type { TimingPointsResult } from '../../../../models/api/beatmap/TimingPointsResult';
import type { TimingTicksResult } from '../../../../models/api/beatmap/TimingTicksResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Beatmap as BeatmapRuntime } from '../../../runtime/beatmap/Beatmap';
import type { ControlPoint } from '../../../runtime/beatmap/ControlPoint';
import type { BeatmapConfigureOptions, BeatmapTimeOptions, DifficultyRangeOptions, HitObjectPositionOptions, TimingTickOptions } from '../../../options';
import { isBeatmapTimeOptions, isDifficultyRangeOptions, isHitObjectPositionOptions, isTimingTickOptions } from '../../../options';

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
    beatDurationAt(time: number): number;
    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The beat duration at the time
     */
    beatDurationAt(options: BeatmapTimeOptions): number;
    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The beat duration at the time
     */
    beatDurationAt(...args: unknown[]): number {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`beatDurationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BeatmapAPI(this.configuration).beatDurationAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['beatDurationAt']>[0])).value;
    }

    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The BPM at the time
     */
    bpmAt(time: number): number;
    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The BPM at the time
     */
    bpmAt(options: BeatmapTimeOptions): number;
    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The BPM at the time
     */
    bpmAt(...args: unknown[]): number {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`bpmAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BeatmapAPI(this.configuration).bpmAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['bpmAt']>[0])).value;
    }

    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The active control point, if any
     */
    controlPointAt(time: number): OptionalControlPointResult;
    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active control point, if any
     */
    controlPointAt(options: BeatmapTimeOptions): OptionalControlPointResult;
    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active control point, if any
     */
    controlPointAt(...args: unknown[]): OptionalControlPointResult {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`controlPointAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BeatmapAPI(this.configuration).controlPointAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['controlPointAt']>[0]));
    }

    /**
     * Return every timing and inherited control point in playback order.
     *
     * @returns The beatmap's control points
     */
    controlPoints(): ControlPointsResult {
        return new BeatmapAPI(this.configuration).controlPoints({ beatmap: this.value } as Parameters<BeatmapAPI['controlPoints']>[0]);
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
    difficultyRange(difficulty: number, min: number, mid: number, max: number): number;
    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @returns The scaled difficulty value
     */
    difficultyRange(options: DifficultyRangeOptions): number;
    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @returns The scaled difficulty value
     */
    difficultyRange(...args: unknown[]): number {
        const options: DifficultyRangeOptions =
            args.length === 1 && isDifficultyRangeOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ difficulty: args[0], min: args[1], mid: args[2], max: args[3] } as DifficultyRangeOptions)
            : (() => {
                  throw new TypeError(`difficultyRange: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BeatmapAPI(this.configuration).difficultyRange(options)).value;
    }

    /**
     * Return the number of hit objects in the beatmap.
     *
     * @returns The number of hit objects
     */
    hitObjectCount(): number {
        return new BeatmapAPI(this.configuration).hitObjectCount({ beatmap: this.value } as Parameters<BeatmapAPI['hitObjectCount']>[0]).value;
    }

    /**
     * Return the position of a beatmap's hit object at a time, following slider paths and repeats.
     *
     * @param index The zero-based index in the beatmap's hit-object list.
     * @param time The query time in milliseconds.
     *
     * @returns The hit object's position
     */
    hitObjectPositionAt(index: number, time: number): Vector2;
    /**
     * Return the position of a beatmap's hit object at a time, following slider paths and repeats.
     *
     * @param options A position query against a beatmap's hit objects.
     *
     * @returns The hit object's position
     */
    hitObjectPositionAt(options: HitObjectPositionOptions): Vector2;
    /**
     * Return the position of a beatmap's hit object at a time, following slider paths and repeats.
     *
     * @param options A position query against a beatmap's hit objects.
     *
     * @returns The hit object's position
     */
    hitObjectPositionAt(...args: unknown[]): Vector2 {
        const options: HitObjectPositionOptions =
            args.length === 1 && isHitObjectPositionOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ index: args[0], time: args[1] } as HitObjectPositionOptions)
            : (() => {
                  throw new TypeError(`hitObjectPositionAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BeatmapAPI(this.configuration).hitObjectPositionAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['hitObjectPositionAt']>[0]));
    }

    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @returns The beatmap's hit objects
     */
    hitObjects(): HitObjectsResult {
        return new BeatmapAPI(this.configuration).hitObjects({ beatmap: this.value } as Parameters<BeatmapAPI['hitObjects']>[0]);
    }

    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @returns The beatmap model
     */
    info(): BeatmapRuntime {
        const value = new BeatmapAPI(this.configuration).info({ beatmap: this.value } as Parameters<BeatmapAPI['info']>[0]);
        return this.createValueClient('Beatmap', value) as BeatmapRuntime;
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param time The query time in milliseconds.
     *
     * @returns The active red timing point
     */
    timingPointAt(time: number): ControlPoint;
    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active red timing point
     */
    timingPointAt(options: BeatmapTimeOptions): ControlPoint;
    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active red timing point
     */
    timingPointAt(...args: unknown[]): ControlPoint {
        const options: BeatmapTimeOptions =
            args.length === 1 && isBeatmapTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as BeatmapTimeOptions)
            : (() => {
                  throw new TypeError(`timingPointAt: unsupported arguments`);
              })();
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BeatmapAPI(this.configuration).timingPointAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['timingPointAt']>[0]));
        return this.createValueClient('ControlPoint', value) as ControlPoint;
    }

    /**
     * Return all red timing points in the beatmap.
     *
     * @returns The beatmap's red timing points
     */
    timingPoints(): TimingPointsResult {
        return new BeatmapAPI(this.configuration).timingPoints({ beatmap: this.value } as Parameters<BeatmapAPI['timingPoints']>[0]);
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
    timingTicks(startTime: number, endTime: number, snapDivisor: number): TimingTicksResult;
    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @returns The timing ticks in the requested range
     */
    timingTicks(options: TimingTickOptions): TimingTicksResult;
    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @returns The timing ticks in the requested range
     */
    timingTicks(...args: unknown[]): TimingTicksResult {
        const options: TimingTickOptions =
            args.length === 1 && isTimingTickOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], snapDivisor: args[2] } as TimingTickOptions)
            : (() => {
                  throw new TypeError(`timingTicks: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BeatmapAPI(this.configuration).timingTicks({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['timingTicks']>[0]));
    }

    /**
     * Update the beatmap runtime value's metadata fields and return it.
     *
     * @returns Update the beatmap runtime value's metadata fields and return it.
     */
    configure(options: BeatmapConfigureOptions): BeatmapRuntime {
        const value = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new BeatmapAPI(this.configuration).configure({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['configure']>[0]));
        return this.createValueClient('Beatmap', value) as BeatmapRuntime;
    }
}
