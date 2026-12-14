import { ParsingAPI } from '../../api/ParsingAPI';
import type { Beatmap } from '../../models/Beatmap';
import type { ParseOsbResult } from '../../models/ParseOsbResult';
import type { PointListResult } from '../../models/PointListResult';
import type { Vector2 } from '../../models/Vector2';
import type { SimplifyOptions, TextOptions } from '../options';
import { isSimplifyOptions, isTextOptions } from '../options';

/**
 * The clean `Parsing` client.
 */
export class Parsing {
    constructor(private readonly api: ParsingAPI) {}

    static instanceOf(value: unknown): value is Parsing {
        return value instanceof Parsing;
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @returns The storyboard summary
     */
    async parseOsb(text: string): Promise<ParseOsbResult>;
    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The storyboard summary
     */
    async parseOsb(options: TextOptions): Promise<ParseOsbResult>;
    async parseOsb(optionsOrText?: TextOptions | string): Promise<ParseOsbResult> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.parseOsb(options);
    }

    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param text The text payload.
     *
     * @returns The parsed beatmap
     */
    async parseOsu(text: string): Promise<Beatmap>;
    /**
     * A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @param options A request carrying a block of text (an effect script, `.osu` or `.osb`).
     *
     * @returns The parsed beatmap
     */
    async parseOsu(options: TextOptions): Promise<Beatmap>;
    async parseOsu(optionsOrText?: TextOptions | string): Promise<Beatmap> {
        const options: TextOptions = isTextOptions(optionsOrText)
            ? optionsOrText
            : ({ text: optionsOrText } as TextOptions);
        return this.api.parseOsu(options);
    }

    /**
     * A Douglas-Peucker simplification request.
     *
     * @param points The polyline to simplify.
     * @param tolerance The maximum deviation to allow.
     *
     * @returns The simplified polyline
     */
    async simplify(points: Vector2[], tolerance: number): Promise<PointListResult>;
    /**
     * A Douglas-Peucker simplification request.
     *
     * @param options A Douglas-Peucker simplification request.
     *
     * @returns The simplified polyline
     */
    async simplify(options: SimplifyOptions): Promise<PointListResult>;
    async simplify(optionsOrPoints?: SimplifyOptions | Vector2[], tolerance?: number): Promise<PointListResult> {
        const options: SimplifyOptions = isSimplifyOptions(optionsOrPoints)
            ? optionsOrPoints
            : ({ points: optionsOrPoints, tolerance: tolerance } as SimplifyOptions);
        return this.api.simplify(options);
    }
}
