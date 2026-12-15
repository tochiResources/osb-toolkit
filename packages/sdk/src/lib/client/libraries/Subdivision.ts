import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { SubdivisionAPI } from '../../api/SubdivisionAPI';
import { Subdivision as SubdivisionBase } from '../base/libraries/Subdivision';

/**
 * The osbClient `Subdivision` client.
 */
export class Subdivision extends SubdivisionBase implements Disposable {
    /**
     * Creates a new `Subdivision` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new SubdivisionAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Subdivision` instance.
     */
    static instanceOf(value: unknown): value is Subdivision {
        return value instanceof Subdivision;
    }
}
