import { LoopAPI } from '../../api/LoopAPI';
import type { LoopDetectResult } from '../../models/LoopDetectResult';
import type { LoopSampleInput } from '../../models/LoopSampleInput';
import type { LoopDetectOptions } from '../options';
import { isLoopDetectOptions } from '../options';

/**
 * The osbClient `Loop` client.
 */
export class Loop {
    /**
     * Creates a new `Loop` client.
     */
    constructor(private readonly api: LoopAPI) {}

    /**
     * Returns whether `value` is a `Loop` instance.
     */
    static instanceOf(value: unknown): value is Loop {
        return value instanceof Loop;
    }

    /**
     * The detected loop period, if any
     *
     * @param maxPeriod Maximum candidate period.
     * @param minPeriod Minimum candidate period.
     * @param samples The sampled signal.
     * @param tolerance Maximum allowed mismatch.
     *
     * @returns The detected loop period, if any
     */
    async detect(maxPeriod: number, minPeriod: number, samples: LoopSampleInput[], tolerance: number): Promise<LoopDetectResult>;
    /**
     * The detected loop period, if any
     *
     * @param options A `Loop.detect` request.
     *
     * @returns The detected loop period, if any
     */
    async detect(options: LoopDetectOptions): Promise<LoopDetectResult>;
    /**
     * The detected loop period, if any
     *
     * @param options A `Loop.detect` request.
     *
     * @returns The detected loop period, if any
     */
    async detect(optionsOrMaxPeriod?: LoopDetectOptions | number, minPeriod?: number, samples?: LoopSampleInput[], tolerance?: number): Promise<LoopDetectResult> {
        const options: LoopDetectOptions = isLoopDetectOptions(optionsOrMaxPeriod)
            ? optionsOrMaxPeriod
            : ({ maxPeriod: optionsOrMaxPeriod, minPeriod: minPeriod, samples: samples, tolerance: tolerance } as LoopDetectOptions);
        return this.api.detect(options);
    }
}
