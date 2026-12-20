import type { Configuration } from '../../../runtime';
import { LoopAPI } from '../../../api/loops/LoopAPI';
import { syncBridgeCall } from '../../../bridge';
import type { LoopDetectResult } from '../../../models/api/loops/LoopDetectResult';
import type { LoopSample } from '../../../models/loops/LoopSample';
import { LoopDetectRequestToJSON } from '../../../models/api/loops/LoopDetectRequest';
import { LoopDetectResultFromJSON } from '../../../models/api/loops/LoopDetectResult';
import type { LoopDetectOptions } from '../../options';
import { isLoopDetectOptions } from '../../options';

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
     * @param samples The sampled signal.
     * @param minPeriod Minimum candidate period.
     * @param maxPeriod Maximum candidate period.
     * @param tolerance Maximum allowed mismatch.
     *
     * @returns The detected loop period, if any
     */
    static async detect(samples: LoopSample[], minPeriod: number, maxPeriod: number, tolerance: number): Promise<LoopDetectResult>;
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
    static async detect(...args: unknown[]): Promise<LoopDetectResult> {
        const options: LoopDetectOptions =
            args.length === 1 && isLoopDetectOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ samples: args[0], minPeriod: args[1], maxPeriod: args[2], tolerance: args[3] } as LoopDetectOptions)
            : (() => {
                  throw new TypeError(`detect: unsupported arguments`);
              })();
        return new LoopAPI(this.configuration).detect(options);
    }

    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * Synchronous variant of `detect`.
     *
     * @param samples The sampled signal.
     * @param minPeriod Minimum candidate period.
     * @param maxPeriod Maximum candidate period.
     * @param tolerance Maximum allowed mismatch.
     *
     * @returns The detected loop period, if any
     */
    static detectSync(samples: LoopSample[], minPeriod: number, maxPeriod: number, tolerance: number): LoopDetectResult;
    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * Synchronous variant of `detect`.
     *
     * @param options Detect a repeating loop period in a channel or sample sequence.
     *
     * @returns The detected loop period, if any
     */
    static detectSync(options: LoopDetectOptions): LoopDetectResult;
    /**
     * Detect a repeating loop period in a channel or sample sequence.
     *
     * Synchronous variant of `detect`.
     *
     * @param options Detect a repeating loop period in a channel or sample sequence.
     *
     * @returns The detected loop period, if any
     */
    static detectSync(...args: unknown[]): LoopDetectResult {
        const options: LoopDetectOptions =
            args.length === 1 && isLoopDetectOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ samples: args[0], minPeriod: args[1], maxPeriod: args[2], tolerance: args[3] } as LoopDetectOptions)
            : (() => {
                  throw new TypeError(`detect: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Loop.detect', LoopDetectRequestToJSON(options), LoopDetectResultFromJSON);
    }
}
