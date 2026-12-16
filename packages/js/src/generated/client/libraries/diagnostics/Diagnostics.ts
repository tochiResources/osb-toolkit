import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { DiagnosticsAPI } from '../../../api/diagnostics/DiagnosticsAPI';
import { Diagnostics as DiagnosticsBase } from '../../base/libraries/diagnostics/Diagnostics';

/**
 * The abstract stateless osbClient `Diagnostics` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Diagnostics extends DiagnosticsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Diagnostics` API client bound to the stateless native bridge. */
    protected static get api(): DiagnosticsAPI {
        return new DiagnosticsAPI(this.configuration);
    }
}
