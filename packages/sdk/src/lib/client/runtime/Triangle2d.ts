import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Triangle2dAPI } from '../../api/Triangle2dAPI';
import { Triangle2d as Triangle2dBase } from '../base/runtime/Triangle2d';

/**
 * The osbClient `Triangle2d` client.
 */
export class Triangle2d extends Triangle2dBase implements Disposable {
    /**
     * Creates a new `Triangle2d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Triangle2dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Triangle2d` instance.
     */
    static instanceOf(value: unknown): value is Triangle2d {
        return value instanceof Triangle2d;
    }
}
