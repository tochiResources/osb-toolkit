import type { Configuration } from '../../../../runtime';
import { LoopAPI } from '../../../../api/loops/LoopAPI';
import type { LoopDetectResult } from '../../../../models/api/loops/LoopDetectResult';
import type { LoopSample } from '../../../../models/loops/LoopSample';
import type { LoopDetectOptions } from '../../../options';
import { isLoopDetectOptions } from '../../../options';

/**
 * The stateless osbClient `Loop` base client.
 */
export abstract class Loop {
    /** The stateless native bridge configuration resolved by the `Loop` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Loop` must be bound to a stateless native bridge.');
    }

    /** The generated `Loop` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Loop` must be bound to a stateless native bridge.');
    }

    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * @param maxPeriod Maximum candidate period.
     * @param minPeriod Minimum candidate period.
     * @param samples The sampled signal.
     * @param tolerance Maximum allowed mismatch.
     *
     * @returns The detected loop period, if any
     */
    static async detect(maxPeriod: number, minPeriod: number, samples: LoopSample[], tolerance: number): Promise<LoopDetectResult>;
    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * @param options Detect a repeating loop period in a channel or sample sequence.
     *
     * @returns The detected loop period, if any
     */
    static async detect(options: LoopDetectOptions): Promise<LoopDetectResult>;
    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * @param options Detect a repeating loop period in a channel or sample sequence.
     *
     * @returns The detected loop period, if any
     */
    static async detect(optionsOrMaxPeriod?: LoopDetectOptions | number, minPeriod?: number, samples?: LoopSample[], tolerance?: number): Promise<LoopDetectResult> {
        const options: LoopDetectOptions = isLoopDetectOptions(optionsOrMaxPeriod)
            ? optionsOrMaxPeriod
            : ({ maxPeriod: optionsOrMaxPeriod, minPeriod: minPeriod, samples: samples, tolerance: tolerance } as LoopDetectOptions);
        return new LoopAPI(this.configuration).detect(options);
    }
}
