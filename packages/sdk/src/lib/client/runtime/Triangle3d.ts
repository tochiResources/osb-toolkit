import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Triangle3dAPI } from '../../api/Triangle3dAPI';
import { Triangle3d as Triangle3dBase } from '../base/runtime/Triangle3d';

/**
 * The osbClient `Triangle3d` client.
 */
export class Triangle3d extends Triangle3dBase implements Disposable {
    /**
     * Creates a new `Triangle3d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Triangle3dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Triangle3d` instance.
     */
    static instanceOf(value: unknown): value is Triangle3d {
        return value instanceof Triangle3d;
    }
}
