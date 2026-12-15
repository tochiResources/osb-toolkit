import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { WorldAPI } from '../../api/WorldAPI';
import { World as WorldBase } from '../base/runtime/World';

/**
 * The osbClient `World` client.
 */
export class World extends WorldBase implements Disposable {
    /**
     * Creates a new `World` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new WorldAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `World` instance.
     */
    static instanceOf(value: unknown): value is World {
        return value instanceof World;
    }
}
