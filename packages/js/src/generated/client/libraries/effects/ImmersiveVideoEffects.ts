import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ImmersiveVideoEffectsAPI } from '../../../api/effects/ImmersiveVideoEffectsAPI';
import { ImmersiveVideoEffects as ImmersiveVideoEffectsBase } from '../../base/libraries/effects/ImmersiveVideoEffects';

/**
 * The abstract stateless osbClient `ImmersiveVideoEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class ImmersiveVideoEffects extends ImmersiveVideoEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `ImmersiveVideoEffects` API client bound to the stateless native bridge. */
    protected static get api(): ImmersiveVideoEffectsAPI {
        return new ImmersiveVideoEffectsAPI(this.configuration);
    }
}
