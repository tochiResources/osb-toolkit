import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { BlurSharpenEffectsAPI } from '../../../api/effects/BlurSharpenEffectsAPI';
import { BlurSharpenEffects as BlurSharpenEffectsBase } from '../../base/libraries/effects/BlurSharpenEffects';

/**
 * The abstract stateless osbClient `BlurSharpenEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class BlurSharpenEffects extends BlurSharpenEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `BlurSharpenEffects` API client bound to the stateless native bridge. */
    protected static get api(): BlurSharpenEffectsAPI {
        return new BlurSharpenEffectsAPI(this.configuration);
    }
}
