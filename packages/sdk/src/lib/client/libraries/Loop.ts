import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { LoopAPI } from '../../api/LoopAPI';
import { Loop as LoopBase } from '../base/libraries/Loop';

/**
 * The osbClient `Loop` client.
 */
export class Loop extends LoopBase implements Disposable {
    /**
     * Creates a new `Loop` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new LoopAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Loop` instance.
     */
    static instanceOf(value: unknown): value is Loop {
        return value instanceof Loop;
    }
}
