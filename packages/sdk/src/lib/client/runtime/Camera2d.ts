import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Camera2dAPI } from '../../api/Camera2dAPI';
import { Camera2d as Camera2dBase } from '../base/runtime/Camera2d';

/**
 * The osbClient `Camera2d` client.
 */
export class Camera2d extends Camera2dBase implements Disposable {
    /**
     * Creates a new `Camera2d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Camera2dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Camera2d` instance.
     */
    static instanceOf(value: unknown): value is Camera2d {
        return value instanceof Camera2d;
    }
}
