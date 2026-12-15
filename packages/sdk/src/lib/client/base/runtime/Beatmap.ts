import type { Configuration } from '../../../runtime';
import type { BeatmapAPI } from '../../../api/BeatmapAPI';
import type { Beatmap as BeatmapModel } from '../../../models/Beatmap';
import type { ControlPoint } from '../../../models/ControlPoint';
import type { ControlPointsResult } from '../../../models/ControlPointsResult';
import type { HitObjectsResult } from '../../../models/HitObjectsResult';
import type { OptionalControlPointResult } from '../../../models/OptionalControlPointResult';
import type { TimingPointsResult } from '../../../models/TimingPointsResult';
import type { TimingTicksResult } from '../../../models/TimingTicksResult';
import type { BeatmapTimeOptions, BeatmapValueOptions, DifficultyRangeOptions, TimingTickOptions } from '../../options';
import { isDifficultyRangeOptions } from '../../options';

/**
 * The stateless osbClient `Beatmap` base client.
 */
export class Beatmap {
    /** The stateless native bridge configuration resolved by the `Beatmap` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Beatmap` must be bound to a stateless native bridge.');
    }

    /** The generated `Beatmap` API client bound to the stateless native bridge. */
    protected static get api(): BeatmapAPI {
        throw new Error('osbClient `Beatmap` must be bound to a stateless native bridge.');
    }

    /**
     * Return the beat duration in milliseconds from the timing point active at a time.
     *
     * @returns The beat duration at the time
     */
    static async beatDurationAt(options: BeatmapTimeOptions): Promise<number> {
        return (await this.api.beatDurationAt(options)).value;
    }

    /**
     * Return the beats per minute from the timing point active at a time.
     *
     * @returns The BPM at the time
     */
    static async bpmAt(options: BeatmapTimeOptions): Promise<number> {
        return (await this.api.bpmAt(options)).value;
    }

    /**
     * Return the control point active at a time, or no result when none applies.
     *
     * @returns The active control point, if any
     */
    static async controlPointAt(options: BeatmapTimeOptions): Promise<OptionalControlPointResult> {
        return this.api.controlPointAt(options);
    }

    /**
     * Return every timing and inherited control point in playback order.
     *
     * @returns The beatmap's control points
     */
    static async controlPoints(options: BeatmapValueOptions): Promise<ControlPointsResult> {
        return this.api.controlPoints(options);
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
        return (await this.api.difficultyRange(options)).value;
    }

    /**
     * Return the number of hit objects in the beatmap.
     *
     * @returns The number of hit objects
     */
    static async hitObjectCount(options: BeatmapValueOptions): Promise<number> {
        return (await this.api.hitObjectCount(options)).value;
    }

    /**
     * Return the beatmap's hit objects with their geometry, timing and sample data.
     *
     * @returns The beatmap's hit objects
     */
    static async hitObjects(options: BeatmapValueOptions): Promise<HitObjectsResult> {
        return this.api.hitObjects(options);
    }

    /**
     * Return the beatmap's metadata, timing points and hit objects.
     *
     * @returns The beatmap model
     */
    static async info(options: BeatmapValueOptions): Promise<BeatmapModel> {
        return this.api.info(options);
    }

    /**
     * Return the red (uninherited) timing point active at a time.
     *
     * @returns The active red timing point
     */
    static async timingPointAt(options: BeatmapTimeOptions): Promise<ControlPoint> {
        return this.api.timingPointAt(options);
    }

    /**
     * Return all red timing points in the beatmap.
     *
     * @returns The beatmap's red timing points
     */
    static async timingPoints(options: BeatmapValueOptions): Promise<TimingPointsResult> {
        return this.api.timingPoints(options);
    }

    /**
     * Generate snap ticks across a time range using the beatmap's timing points.
     *
     * @returns The timing ticks in the requested range
     */
    static async timingTicks(options: TimingTickOptions): Promise<TimingTicksResult> {
        return this.api.timingTicks(options);
    }
}
