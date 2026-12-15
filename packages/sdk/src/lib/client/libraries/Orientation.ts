import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { OrientationAPI } from '../../api/OrientationAPI';
import { Orientation as OrientationBase } from '../base/libraries/Orientation';

/**
 * The osbClient `Orientation` client.
 */
export class Orientation extends OrientationBase implements Disposable {
    /**
     * Creates a new `Orientation` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new OrientationAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Orientation` instance.
     */
    static instanceOf(value: unknown): value is Orientation {
        return value instanceof Orientation;
    }
}
