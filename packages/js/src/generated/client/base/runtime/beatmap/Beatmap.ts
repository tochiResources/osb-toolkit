import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { BeatmapAPI } from '../../../../api/beatmap/BeatmapAPI';
import type { Beatmap as BeatmapModel } from '../../../../models/beatmap/Beatmap';
import type { ControlPointsResult } from '../../../../models/api/beatmap/ControlPointsResult';
import type { HitObjectsResult } from '../../../../models/api/beatmap/HitObjectsResult';
import type { OptionalControlPointResult } from '../../../../models/api/beatmap/OptionalControlPointResult';
import type { TimingPointsResult } from '../../../../models/api/beatmap/TimingPointsResult';
import type { TimingTicksResult } from '../../../../models/api/beatmap/TimingTicksResult';
import type { Beatmap as BeatmapRuntime } from '../../../runtime/beatmap/Beatmap';
import type { ControlPoint } from '../../../runtime/beatmap/ControlPoint';
import type { BeatmapConfigureOptions, BeatmapTimeOptions, DifficultyRangeOptions, TimingTickOptions } from '../../../options';
import { isBeatmapConfigureOptions, isBeatmapTimeOptions, isDifficultyRangeOptions, isTimingTickOptions } from '../../../options';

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
    protected createValueClient(tag: string, value: unknown): unknown {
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
    async beatDurationAt(optionsOrTime?: BeatmapTimeOptions | number): Promise<number> {
        const options: BeatmapTimeOptions = isBeatmapTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as BeatmapTimeOptions);
        return (await new BeatmapAPI(this.configuration).beatDurationAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['beatDurationAt']>[0])).value;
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
    async bpmAt(optionsOrTime?: BeatmapTimeOptions | number): Promise<number> {
        const options: BeatmapTimeOptions = isBeatmapTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as BeatmapTimeOptions);
        return (await new BeatmapAPI(this.configuration).bpmAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['bpmAt']>[0])).value;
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
    async controlPointAt(optionsOrTime?: BeatmapTimeOptions | number): Promise<OptionalControlPointResult> {
        const options: BeatmapTimeOptions = isBeatmapTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as BeatmapTimeOptions);
        return new BeatmapAPI(this.configuration).controlPointAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['controlPointAt']>[0]);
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
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param difficulty The difficulty setting value in `0..=10`.
     * @param max The output value at difficulty `10`.
     * @param mid The output value at difficulty `5`.
     * @param min The output value at difficulty `0`.
     *
     * @returns The scaled difficulty value
     */
    async difficultyRange(difficulty: number, max: number, mid: number, min: number): Promise<number>;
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
    async difficultyRange(optionsOrDifficulty?: DifficultyRangeOptions | number, max?: number, mid?: number, min?: number): Promise<number> {
        const options: DifficultyRangeOptions = isDifficultyRangeOptions(optionsOrDifficulty)
            ? optionsOrDifficulty
            : ({ difficulty: optionsOrDifficulty, max: max, mid: mid, min: min } as DifficultyRangeOptions);
        return (await new BeatmapAPI(this.configuration).difficultyRange(options)).value;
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
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @returns The beatmap's hit objects
     */
    async hitObjects(): Promise<HitObjectsResult> {
        return new BeatmapAPI(this.configuration).hitObjects({ beatmap: this.value } as Parameters<BeatmapAPI['hitObjects']>[0]);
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
    async timingPointAt(optionsOrTime?: BeatmapTimeOptions | number): Promise<ControlPoint> {
        const options: BeatmapTimeOptions = isBeatmapTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as BeatmapTimeOptions);
        const value = await new BeatmapAPI(this.configuration).timingPointAt({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['timingPointAt']>[0]);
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
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     * @param startTime The range start time in milliseconds.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(endTime: number, snapDivisor: number, startTime: number): Promise<TimingTicksResult>;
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
    async timingTicks(optionsOrEndTime?: TimingTickOptions | number, snapDivisor?: number, startTime?: number): Promise<TimingTicksResult> {
        const options: TimingTickOptions = isTimingTickOptions(optionsOrEndTime)
            ? optionsOrEndTime
            : ({ endTime: optionsOrEndTime, snapDivisor: snapDivisor, startTime: startTime } as TimingTickOptions);
        return new BeatmapAPI(this.configuration).timingTicks({ ...options, beatmap: this.value } as Parameters<BeatmapAPI['timingTicks']>[0]);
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
}
