import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { MatteEffectsAPI } from '../../../api/effects/MatteEffectsAPI';
import { MatteEffects as MatteEffectsBase } from '../../base/libraries/effects/MatteEffects';

/**
 * The abstract stateless osbClient `MatteEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class MatteEffects extends MatteEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `MatteEffects` API client bound to the stateless native bridge. */
    protected static get api(): MatteEffectsAPI {
        return new MatteEffectsAPI(this.configuration);
    }
}
