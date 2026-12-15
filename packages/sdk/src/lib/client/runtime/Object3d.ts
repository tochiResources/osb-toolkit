import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Object3dAPI } from '../../api/Object3dAPI';
import { Object3d as Object3dBase } from '../base/runtime/Object3d';

/**
 * The osbClient `Object3d` client.
 */
export class Object3d extends Object3dBase implements Disposable {
    /**
     * Creates a new `Object3d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Object3dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Object3d` instance.
     */
    static instanceOf(value: unknown): value is Object3d {
        return value instanceof Object3d;
    }
}
