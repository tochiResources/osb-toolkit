import type { Configuration } from '../../runtime';
import { statelessConfiguration } from '../../bridge';
import { MaskAPI } from '../../api/storyboard/MaskAPI';
import { Mask as MaskBase } from '../base/libraries/Mask';

/**
 * The abstract stateless osbClient `Mask` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Mask extends MaskBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Mask` API client bound to the stateless native bridge. */
    protected static get api(): MaskAPI {
        return new MaskAPI(this.configuration);
    }
}
