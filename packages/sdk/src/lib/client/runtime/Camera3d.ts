import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Camera3dAPI } from '../../api/Camera3dAPI';
import { Camera3d as Camera3dBase } from '../base/runtime/Camera3d';

/**
 * The osbClient `Camera3d` client.
 */
export class Camera3d extends Camera3dBase implements Disposable {
    /**
     * Creates a new `Camera3d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Camera3dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Camera3d` instance.
     */
    static instanceOf(value: unknown): value is Camera3d {
        return value instanceof Camera3d;
    }
}
