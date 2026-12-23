import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ColorCorrectionEffectsAPI } from '../../../api/effects/ColorCorrectionEffectsAPI';
import { ColorCorrectionEffects as ColorCorrectionEffectsBase } from '../../base/libraries/effects/ColorCorrectionEffects';

/**
 * The abstract stateless osbClient `ColorCorrectionEffects` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class ColorCorrectionEffects extends ColorCorrectionEffectsBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `ColorCorrectionEffects` API client bound to the stateless native bridge. */
    protected static get api(): ColorCorrectionEffectsAPI {
        return new ColorCorrectionEffectsAPI(this.configuration);
    }
}
