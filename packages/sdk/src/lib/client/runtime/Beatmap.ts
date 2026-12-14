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
 * The clean `Beatmap` client.
 */
export class Beatmap {
    constructor(private readonly api: BeatmapAPI) {}

    static instanceOf(value: unknown): value is Beatmap {
        return value instanceof Beatmap;
    }

    /**
     * A `Beatmap.*` value query.
     *
     * @returns The beat duration at the time
     */
    async beatDurationAt(options: BeatmapTimeOptions): Promise<number> {
        return (await this.api.beatDurationAt(options)).value;
    }

    /**
     * A `Beatmap.*` value query.
     *
     * @returns The BPM at the time
     */
    async bpmAt(options: BeatmapTimeOptions): Promise<number> {
        return (await this.api.bpmAt(options)).value;
    }

    /**
     * A `Beatmap.*` value query.
     *
     * @returns The active control point, if any
     */
    async controlPointAt(options: BeatmapTimeOptions): Promise<OptionalControlPointResult> {
        return this.api.controlPointAt(options);
    }

    /**
     * A value request carrying a beatmap.
     *
     * @returns The beatmap's control points
     */
    async controlPoints(options: BeatmapValueOptions): Promise<ControlPointsResult> {
        return this.api.controlPoints(options);
    }

    /**
     * A `Beatmap.difficultyRange` request.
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
     * A `Beatmap.difficultyRange` request.
     *
     * @param options A `Beatmap.difficultyRange` request.
     *
     * @returns The scaled difficulty value
     */
    async difficultyRange(options: DifficultyRangeOptions): Promise<number>;
    async difficultyRange(optionsOrDifficulty?: DifficultyRangeOptions | number, max?: number, mid?: number, min?: number): Promise<number> {
        const options: DifficultyRangeOptions = isDifficultyRangeOptions(optionsOrDifficulty)
            ? optionsOrDifficulty
            : ({ difficulty: optionsOrDifficulty, max: max, mid: mid, min: min } as DifficultyRangeOptions);
        return (await this.api.difficultyRange(options)).value;
    }

    /**
     * A value request carrying a beatmap.
     *
     * @returns The number of hit objects
     */
    async hitObjectCount(options: BeatmapValueOptions): Promise<number> {
        return (await this.api.hitObjectCount(options)).value;
    }

    /**
     * A value request carrying a beatmap.
     *
     * @returns The beatmap's hit objects
     */
    async hitObjects(options: BeatmapValueOptions): Promise<HitObjectsResult> {
        return this.api.hitObjects(options);
    }

    /**
     * A value request carrying a beatmap.
     *
     * @returns The beatmap model
     */
    async info(options: BeatmapValueOptions): Promise<BeatmapModel> {
        return this.api.info(options);
    }

    /**
     * A `Beatmap.*` value query.
     *
     * @returns The active red timing point
     */
    async timingPointAt(options: BeatmapTimeOptions): Promise<ControlPoint> {
        return this.api.timingPointAt(options);
    }

    /**
     * A value request carrying a beatmap.
     *
     * @returns The beatmap's red timing points
     */
    async timingPoints(options: BeatmapValueOptions): Promise<TimingPointsResult> {
        return this.api.timingPoints(options);
    }

    /**
     * A stateless `Beatmap.timingTicks` request.
     *
     * @returns The timing ticks in the requested range
     */
    async timingTicks(options: TimingTickOptions): Promise<TimingTicksResult> {
        return this.api.timingTicks(options);
    }
}
