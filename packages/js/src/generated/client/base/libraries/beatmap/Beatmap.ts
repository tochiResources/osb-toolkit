import type { Configuration } from '../../../../runtime';
import { BeatmapAPI } from '../../../../api/beatmap/BeatmapAPI';
import type { Beatmap as BeatmapModel } from '../../../../models/beatmap/Beatmap';
import type { ControlPoint } from '../../../../models/beatmap/ControlPoint';
import type { ControlPointsResult } from '../../../../models/api/beatmap/ControlPointsResult';
import type { HitObjectsResult } from '../../../../models/api/beatmap/HitObjectsResult';
import type { OptionalControlPointResult } from '../../../../models/api/beatmap/OptionalControlPointResult';
import type { TimingPointsResult } from '../../../../models/api/beatmap/TimingPointsResult';
import type { TimingTicksResult } from '../../../../models/api/beatmap/TimingTicksResult';
import type { BeatmapTimeOptions, BeatmapValueOptions, DifficultyRangeOptions, TimingTickOptions } from '../../../options';
import { isBeatmapTimeOptions, isBeatmapValueOptions, isDifficultyRangeOptions, isTimingTickOptions } from '../../../options';

/**
 * The stateless osbClient `Beatmap` base client.
 */
export abstract class Beatmap {
    /** The stateless native bridge configuration resolved by the `Beatmap` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Beatmap` must be bound to a stateless native bridge.');
    }

    /** The generated `Beatmap` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Beatmap` must be bound to a stateless native bridge.');
    }

    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param beatmap The beatmap model whose timing is queried.
     * @param time The query time in milliseconds.
     *
     * @returns The beat duration at the time
     */
    static async beatDurationAt(beatmap: BeatmapModel, time: number): Promise<number>;
    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The beat duration at the time
     */
    static async beatDurationAt(options: BeatmapTimeOptions): Promise<number>;
    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The beat duration at the time
     */
    static async beatDurationAt(optionsOrBeatmap?: BeatmapTimeOptions | BeatmapModel, time?: number): Promise<number> {
        const options: BeatmapTimeOptions = isBeatmapTimeOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap, time: time } as BeatmapTimeOptions);
        return (await new BeatmapAPI(this.configuration).beatDurationAt(options)).value;
    }

    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param beatmap The beatmap model whose timing is queried.
     * @param time The query time in milliseconds.
     *
     * @returns The BPM at the time
     */
    static async bpmAt(beatmap: BeatmapModel, time: number): Promise<number>;
    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The BPM at the time
     */
    static async bpmAt(options: BeatmapTimeOptions): Promise<number>;
    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The BPM at the time
     */
    static async bpmAt(optionsOrBeatmap?: BeatmapTimeOptions | BeatmapModel, time?: number): Promise<number> {
        const options: BeatmapTimeOptions = isBeatmapTimeOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap, time: time } as BeatmapTimeOptions);
        return (await new BeatmapAPI(this.configuration).bpmAt(options)).value;
    }

    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param beatmap The beatmap model whose timing is queried.
     * @param time The query time in milliseconds.
     *
     * @returns The active control point, if any
     */
    static async controlPointAt(beatmap: BeatmapModel, time: number): Promise<OptionalControlPointResult>;
    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active control point, if any
     */
    static async controlPointAt(options: BeatmapTimeOptions): Promise<OptionalControlPointResult>;
    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active control point, if any
     */
    static async controlPointAt(optionsOrBeatmap?: BeatmapTimeOptions | BeatmapModel, time?: number): Promise<OptionalControlPointResult> {
        const options: BeatmapTimeOptions = isBeatmapTimeOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap, time: time } as BeatmapTimeOptions);
        return new BeatmapAPI(this.configuration).controlPointAt(options);
    }

    /**
     * Return every timing and inherited control point in playback order.
     *
     * @param beatmap The beatmap model.
     *
     * @returns The beatmap's control points
     */
    static async controlPoints(beatmap: BeatmapModel): Promise<ControlPointsResult>;
    /**
     * Return every timing and inherited control point in playback order.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The beatmap's control points
     */
    static async controlPoints(options: BeatmapValueOptions): Promise<ControlPointsResult>;
    /**
     * Return every timing and inherited control point in playback order.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The beatmap's control points
     */
    static async controlPoints(optionsOrBeatmap?: BeatmapValueOptions | BeatmapModel): Promise<ControlPointsResult> {
        const options: BeatmapValueOptions = isBeatmapValueOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as BeatmapValueOptions);
        return new BeatmapAPI(this.configuration).controlPoints(options);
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
    static async difficultyRange(difficulty: number, max: number, mid: number, min: number): Promise<number>;
    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @returns The scaled difficulty value
     */
    static async difficultyRange(options: DifficultyRangeOptions): Promise<number>;
    /**
     * Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @param options Scale a difficulty setting between min, mid and max across difficulty 0..10.
     *
     * @returns The scaled difficulty value
     */
    static async difficultyRange(optionsOrDifficulty?: DifficultyRangeOptions | number, max?: number, mid?: number, min?: number): Promise<number> {
        const options: DifficultyRangeOptions = isDifficultyRangeOptions(optionsOrDifficulty)
            ? optionsOrDifficulty
            : ({ difficulty: optionsOrDifficulty, max: max, mid: mid, min: min } as DifficultyRangeOptions);
        return (await new BeatmapAPI(this.configuration).difficultyRange(options)).value;
    }

    /**
     * Return the number of hit objects in the beatmap.
     *
     * @param beatmap The beatmap model.
     *
     * @returns The number of hit objects
     */
    static async hitObjectCount(beatmap: BeatmapModel): Promise<number>;
    /**
     * Return the number of hit objects in the beatmap.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The number of hit objects
     */
    static async hitObjectCount(options: BeatmapValueOptions): Promise<number>;
    /**
     * Return the number of hit objects in the beatmap.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The number of hit objects
     */
    static async hitObjectCount(optionsOrBeatmap?: BeatmapValueOptions | BeatmapModel): Promise<number> {
        const options: BeatmapValueOptions = isBeatmapValueOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as BeatmapValueOptions);
        return (await new BeatmapAPI(this.configuration).hitObjectCount(options)).value;
    }

    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @param beatmap The beatmap model.
     *
     * @returns The beatmap's hit objects
     */
    static async hitObjects(beatmap: BeatmapModel): Promise<HitObjectsResult>;
    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The beatmap's hit objects
     */
    static async hitObjects(options: BeatmapValueOptions): Promise<HitObjectsResult>;
    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The beatmap's hit objects
     */
    static async hitObjects(optionsOrBeatmap?: BeatmapValueOptions | BeatmapModel): Promise<HitObjectsResult> {
        const options: BeatmapValueOptions = isBeatmapValueOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as BeatmapValueOptions);
        return new BeatmapAPI(this.configuration).hitObjects(options);
    }

    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @param beatmap The beatmap model.
     *
     * @returns The beatmap model
     */
    static async info(beatmap: BeatmapModel): Promise<BeatmapModel>;
    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The beatmap model
     */
    static async info(options: BeatmapValueOptions): Promise<BeatmapModel>;
    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The beatmap model
     */
    static async info(optionsOrBeatmap?: BeatmapValueOptions | BeatmapModel): Promise<BeatmapModel> {
        const options: BeatmapValueOptions = isBeatmapValueOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as BeatmapValueOptions);
        return new BeatmapAPI(this.configuration).info(options);
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param beatmap The beatmap model whose timing is queried.
     * @param time The query time in milliseconds.
     *
     * @returns The active red timing point
     */
    static async timingPointAt(beatmap: BeatmapModel, time: number): Promise<ControlPoint>;
    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active red timing point
     */
    static async timingPointAt(options: BeatmapTimeOptions): Promise<ControlPoint>;
    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @param options A timing query against a beatmap model.
     *
     * @returns The active red timing point
     */
    static async timingPointAt(optionsOrBeatmap?: BeatmapTimeOptions | BeatmapModel, time?: number): Promise<ControlPoint> {
        const options: BeatmapTimeOptions = isBeatmapTimeOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap, time: time } as BeatmapTimeOptions);
        return new BeatmapAPI(this.configuration).timingPointAt(options);
    }

    /**
     * Return all red timing points in the beatmap.
     *
     * @param beatmap The beatmap model.
     *
     * @returns The beatmap's red timing points
     */
    static async timingPoints(beatmap: BeatmapModel): Promise<TimingPointsResult>;
    /**
     * Return all red timing points in the beatmap.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The beatmap's red timing points
     */
    static async timingPoints(options: BeatmapValueOptions): Promise<TimingPointsResult>;
    /**
     * Return all red timing points in the beatmap.
     *
     * @param options A request that carries a beatmap model for property inspection.
     *
     * @returns The beatmap's red timing points
     */
    static async timingPoints(optionsOrBeatmap?: BeatmapValueOptions | BeatmapModel): Promise<TimingPointsResult> {
        const options: BeatmapValueOptions = isBeatmapValueOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap } as BeatmapValueOptions);
        return new BeatmapAPI(this.configuration).timingPoints(options);
    }

    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param beatmap The beatmap model.
     * @param endTime The range end time in milliseconds.
     * @param snapDivisor The subdivision count per beat (for example `4` for quarter beats).
     * @param startTime The range start time in milliseconds.
     *
     * @returns The timing ticks in the requested range
     */
    static async timingTicks(beatmap: BeatmapModel, endTime: number, snapDivisor: number, startTime: number): Promise<TimingTicksResult>;
    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @returns The timing ticks in the requested range
     */
    static async timingTicks(options: TimingTickOptions): Promise<TimingTicksResult>;
    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @param options A stateless `Beatmap.timingTicks` request.
     *
     * @returns The timing ticks in the requested range
     */
    static async timingTicks(optionsOrBeatmap?: TimingTickOptions | BeatmapModel, endTime?: number, snapDivisor?: number, startTime?: number): Promise<TimingTicksResult> {
        const options: TimingTickOptions = isTimingTickOptions(optionsOrBeatmap)
            ? optionsOrBeatmap
            : ({ beatmap: optionsOrBeatmap, endTime: endTime, snapDivisor: snapDivisor, startTime: startTime } as TimingTickOptions);
        return new BeatmapAPI(this.configuration).timingTicks(options);
    }
}
