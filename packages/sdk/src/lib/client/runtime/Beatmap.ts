import { BeatmapAPI } from '../../api/BeatmapAPI';
import type { Beatmap as BeatmapModel } from '../../models/Beatmap';
import type { ControlPoint } from '../../models/ControlPoint';
import type { ControlPointsResult } from '../../models/ControlPointsResult';
import type { HitObjectsResult } from '../../models/HitObjectsResult';
import type { OptionalControlPointResult } from '../../models/OptionalControlPointResult';
import type { TimingPointsResult } from '../../models/TimingPointsResult';
import type { TimingTicksResult } from '../../models/TimingTicksResult';
import type { BeatmapTimeOptions, BeatmapValueOptions, DifficultyRangeOptions, TimingTickOptions } from '../options';
import { isDifficultyRangeOptions } from '../options';

/**
 * The osbClient `Beatmap` client.
 */
export class Beatmap {
    /**
     * Creates a new `Beatmap` client.
     */
    constructor(private readonly api: BeatmapAPI) {}

    /**
     * Returns whether `value` is a `Beatmap` instance.
     */
    static instanceOf(value: unknown): value is Beatmap {
        return value instanceof Beatmap;
    }

    /**
     * The beat duration at the time
     *
     * @returns The beat duration at the time
     */
    async beatDurationAt(options: BeatmapTimeOptions): Promise<number> {
        return (await this.api.beatDurationAt(options)).value;
    }

    /**
     * The BPM at the time
     *
     * @returns The BPM at the time
     */
    async bpmAt(options: BeatmapTimeOptions): Promise<number> {
        return (await this.api.bpmAt(options)).value;
    }

    /**
     * The active control point, if any
     *
     * @returns The active control point, if any
     */
    async controlPointAt(options: BeatmapTimeOptions): Promise<OptionalControlPointResult> {
        return this.api.controlPointAt(options);
    }

    /**
     * The beatmap's control points
     *
     * @returns The beatmap's control points
     */
    async controlPoints(options: BeatmapValueOptions): Promise<ControlPointsResult> {
        return this.api.controlPoints(options);
    }

    /**
     * The scaled difficulty value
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
     * The scaled difficulty value
     *
     * @param options A `Beatmap.difficultyRange` request.
     *
     * @returns The scaled difficulty value
     */
    async difficultyRange(options: DifficultyRangeOptions): Promise<number>;
    /**
     * The scaled difficulty value
     *
     * @param options A `Beatmap.difficultyRange` request.
     *
     * @returns The scaled difficulty value
     */
    async difficultyRange(optionsOrDifficulty?: DifficultyRangeOptions | number, max?: number, mid?: number, min?: number): Promise<number> {
        const options: DifficultyRangeOptions = isDifficultyRangeOptions(optionsOrDifficulty)
            ? optionsOrDifficulty
            : ({ difficulty: optionsOrDifficulty, max: max, mid: mid, min: min } as DifficultyRangeOptions);
        return (await this.api.difficultyRange(options)).value;
    }

    /**
     * The number of hit objects
     *
     * @returns The number of hit objects
     */
    async hitObjectCount(options: BeatmapValueOptions): Promise<number> {
        return (await this.api.hitObjectCount(options)).value;
    }

    /**
     * The beatmap's hit objects
     *
     * @returns The beatmap's hit objects
     */
    async hitObjects(options: BeatmapValueOptions): Promise<HitObjectsResult> {
        return this.api.hitObjects(options);
    }

    /**
     * The beatmap model
     *
     * @returns The beatmap model
     */
    async info(options: BeatmapValueOptions): Promise<BeatmapModel> {
        return this.api.info(options);
    }

    /**
     * The active red timing point
     *
     * @returns The active red timing point
     */
    async timingPointAt(options: BeatmapTimeOptions): Promise<ControlPoint> {
        return this.api.timingPointAt(options);
    }

    /**
     * The beatmap's red timing points
     *
     * @returns The beatmap's red timing points
     */
    async timingPoints(options: BeatmapValueOptions): Promise<TimingPointsResult> {
        return this.api.timingPoints(options);
    }

    /**
     * The timing ticks in the requested range
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(options: TimingTickOptions): Promise<TimingTicksResult> {
        return this.api.timingTicks(options);
    }
}
