import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { OptimizeAPI } from '../../api/OptimizeAPI';
import { Optimize as OptimizeBase } from '../base/libraries/Optimize';

/**
 * The osbClient `Optimize` client.
 */
export class Optimize extends OptimizeBase implements Disposable {
    /**
     * Creates a new `Optimize` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new OptimizeAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Optimize` instance.
     */
    static instanceOf(value: unknown): value is Optimize {
        return value instanceof Optimize;
    }
}
