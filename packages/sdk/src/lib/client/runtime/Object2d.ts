import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Object2dAPI } from '../../api/Object2dAPI';
import { Object2d as Object2dBase } from '../base/runtime/Object2d';

/**
 * The osbClient `Object2d` client.
 */
export class Object2d extends Object2dBase implements Disposable {
    /**
     * Creates a new `Object2d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Object2dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Object2d` instance.
     */
    static instanceOf(value: unknown): value is Object2d {
        return value instanceof Object2d;
    }
}
