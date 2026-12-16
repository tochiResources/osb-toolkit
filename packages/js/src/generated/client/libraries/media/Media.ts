import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { MediaAPI } from '../../../api/media/MediaAPI';
import { Media as MediaBase } from '../../base/libraries/media/Media';

/**
 * The abstract stateless osbClient `Media` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Media extends MediaBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Media` API client bound to the stateless native bridge. */
    protected static get api(): MediaAPI {
        return new MediaAPI(this.configuration);
    }
}
