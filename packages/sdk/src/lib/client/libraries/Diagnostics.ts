import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { DiagnosticsAPI } from '../../api/DiagnosticsAPI';
import { Diagnostics as DiagnosticsBase } from '../base/libraries/Diagnostics';

/**
 * The osbClient `Diagnostics` client.
 */
export class Diagnostics extends DiagnosticsBase implements Disposable {
    /**
     * Creates a new `Diagnostics` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new DiagnosticsAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Diagnostics` instance.
     */
    static instanceOf(value: unknown): value is Diagnostics {
        return value instanceof Diagnostics;
    }
}
