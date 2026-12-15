import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { OriginAPI } from '../../api/OriginAPI';
import { Origin as OriginBase } from '../base/core/Origin';

/**
 * The osbClient `Origin` client.
 */
export class Origin extends OriginBase implements Disposable {
    /**
     * Creates a new `Origin` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new OriginAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Origin` instance.
     */
    static instanceOf(value: unknown): value is Origin {
        return value instanceof Origin;
    }
}
