import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ImageAPI } from '../../../api/image/ImageAPI';
import { Image as ImageBase } from '../../base/libraries/image/Image';

/**
 * The abstract stateless osbClient `Image` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class Image extends ImageBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `Image` API client bound to the stateless native bridge. */
    protected static get api(): ImageAPI {
        return new ImageAPI(this.configuration);
    }
}
