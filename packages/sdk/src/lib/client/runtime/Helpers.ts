import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { HelpersAPI } from '../../api/HelpersAPI';
import { Helpers as HelpersBase } from '../base/runtime/Helpers';

/**
 * The osbClient `Helpers` client.
 */
export class Helpers extends HelpersBase implements Disposable {
    /**
     * Creates a new `Helpers` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new HelpersAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Helpers` instance.
     */
    static instanceOf(value: unknown): value is Helpers {
        return value instanceof Helpers;
    }
}
