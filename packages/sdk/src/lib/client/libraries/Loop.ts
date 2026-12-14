import { LoopAPI } from '../../api/LoopAPI';
import type { LoopDetectResult } from '../../models/LoopDetectResult';
import type { LoopSampleInput } from '../../models/LoopSampleInput';
import type { LoopDetectOptions } from '../options';
import { isLoopDetectOptions } from '../options';

/**
 * The clean `Loop` client.
 */
export class Loop {
    constructor(private readonly api: LoopAPI) {}

    static instanceOf(value: unknown): value is Loop {
        return value instanceof Loop;
    }

    /**
     * A `Loop.detect` request.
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
     * A `Loop.detect` request.
     *
     * @param options A `Loop.detect` request.
     *
     * @returns The detected loop period, if any
     */
    async detect(options: LoopDetectOptions): Promise<LoopDetectResult>;
    async detect(optionsOrMaxPeriod?: LoopDetectOptions | number, minPeriod?: number, samples?: LoopSampleInput[], tolerance?: number): Promise<LoopDetectResult> {
        const options: LoopDetectOptions = isLoopDetectOptions(optionsOrMaxPeriod)
            ? optionsOrMaxPeriod
            : ({ maxPeriod: optionsOrMaxPeriod, minPeriod: minPeriod, samples: samples, tolerance: tolerance } as LoopDetectOptions);
        return this.api.detect(options);
    }
}
