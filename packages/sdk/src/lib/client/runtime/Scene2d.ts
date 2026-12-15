import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { Scene2dAPI } from '../../api/Scene2dAPI';
import { Scene2d as Scene2dBase } from '../base/runtime/Scene2d';

/**
 * The osbClient `Scene2d` client.
 */
export class Scene2d extends Scene2dBase implements Disposable {
    /**
     * Creates a new `Scene2d` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new Scene2dAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Scene2d` instance.
     */
    static instanceOf(value: unknown): value is Scene2d {
        return value instanceof Scene2d;
    }
}
