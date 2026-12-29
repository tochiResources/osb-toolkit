import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { AudioEffectsAPI } from '../../../api/effects/AudioEffectsAPI';
import { AudioEffects as AudioEffectsBase } from '../../base/libraries/effects/AudioEffects';

/**
 * The abstract stateless osbClient `AudioEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class AudioEffects extends AudioEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `AudioEffects` API client bound to the stateless native bridge. */
    protected static get api(): AudioEffectsAPI {
        return new AudioEffectsAPI(this.configuration);
    }
}
