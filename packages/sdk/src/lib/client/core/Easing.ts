import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { EasingAPI } from '../../api/EasingAPI';
import { Easing as EasingBase } from '../base/core/Easing';

/**
 * The osbClient `Easing` client.
 */
export class Easing extends EasingBase implements Disposable {
    /**
     * Creates a new `Easing` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new EasingAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Easing` instance.
     */
    static instanceOf(value: unknown): value is Easing {
        return value instanceof Easing;
    }
}
