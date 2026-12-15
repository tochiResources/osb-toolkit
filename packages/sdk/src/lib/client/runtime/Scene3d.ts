import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Scene3dAPI } from '../../api/Scene3dAPI';
import { Scene3d as Scene3dBase } from '../base/runtime/Scene3d';

/**
 * The osbClient `Scene3d` client.
 */
export class Scene3d extends Scene3dBase implements Disposable {
    /**
     * Creates a new `Scene3d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Scene3dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Scene3d` instance.
     */
    static instanceOf(value: unknown): value is Scene3d {
        return value instanceof Scene3d;
    }
}
