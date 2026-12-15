import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Line3dAPI } from '../../api/Line3dAPI';
import { Line3d as Line3dBase } from '../base/runtime/Line3d';

/**
 * The osbClient `Line3d` client.
 */
export class Line3d extends Line3dBase implements Disposable {
    /**
     * Creates a new `Line3d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Line3dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Line3d` instance.
     */
    static instanceOf(value: unknown): value is Line3d {
        return value instanceof Line3d;
    }
}
