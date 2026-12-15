import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { LoopAPI } from '../../../api/LoopAPI';
import type { LoopDetectResult } from '../../../models/LoopDetectResult';
import type { LoopSampleInput } from '../../../models/LoopSampleInput';
import type { LoopDetectOptions } from '../../options';
import { isLoopDetectOptions } from '../../options';

/**
 * The abstract osbClient `Loop` base client.
 */
export abstract class Loop implements Disposable {
    /** Creates a new `Loop` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: LoopAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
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
    async detect(maxPeriod: number, minPeriod: number, samples: LoopSampleInput[], tolerance: number): Promise<LoopDetectResult>;
    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * @param options Detect a repeating loop period in a channel or sample sequence.
     *
     * @returns The detected loop period, if any
     */
    async detect(options: LoopDetectOptions): Promise<LoopDetectResult>;
    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * @param options Detect a repeating loop period in a channel or sample sequence.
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
