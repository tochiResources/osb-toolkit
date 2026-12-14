import { BeatmapAPI } from '../../api/BeatmapAPI';
import type { ControlPoint } from '../../models/ControlPoint';
import type { OptionalControlPointResult } from '../../models/OptionalControlPointResult';
import type { BeatmapTimeOptions, BeatmapValueOptions } from '../options';
import { isBeatmapTimeOptions, isBeatmapValueOptions } from '../options';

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
     * @returns The number of hit objects
     */
    async hitObjectCount(options: BeatmapValueOptions): Promise<number> {
        return (await this.api.hitObjectCount(options)).value;
    }

    /**
     * A `Beatmap.*` value query.
     *
     * @returns The active red timing point
     */
    async timingPointAt(options: BeatmapTimeOptions): Promise<ControlPoint> {
        return this.api.timingPointAt(options);
    }
}
