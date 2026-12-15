import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Line2dAPI } from '../../api/Line2dAPI';
import { Line2d as Line2dBase } from '../base/runtime/Line2d';

/**
 * The osbClient `Line2d` client.
 */
export class Line2d extends Line2dBase implements Disposable {
    /**
     * Creates a new `Line2d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Line2dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Line2d` instance.
     */
    static instanceOf(value: unknown): value is Line2d {
        return value instanceof Line2d;
    }
}
