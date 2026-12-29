import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { PerspectiveEffectsAPI } from '../../../api/effects/PerspectiveEffectsAPI';
import { PerspectiveEffects as PerspectiveEffectsBase } from '../../base/libraries/effects/PerspectiveEffects';

/**
 * The abstract stateless osbClient `PerspectiveEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class PerspectiveEffects extends PerspectiveEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `PerspectiveEffects` API client bound to the stateless native bridge. */
    protected static get api(): PerspectiveEffectsAPI {
        return new PerspectiveEffectsAPI(this.configuration);
    }
}
