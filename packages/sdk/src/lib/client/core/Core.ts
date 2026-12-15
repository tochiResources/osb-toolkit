import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { CoreAPI } from '../../api/CoreAPI';
import { Core as CoreBase } from '../base/core/Core';

/**
 * The osbClient `Core` client.
 */
export class Core extends CoreBase implements Disposable {
    /**
     * Creates a new `Core` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new CoreAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Core` instance.
     */
    static instanceOf(value: unknown): value is Core {
        return value instanceof Core;
    }
}
