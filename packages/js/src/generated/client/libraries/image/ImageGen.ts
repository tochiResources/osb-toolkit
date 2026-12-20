import type { Configuration } from '../../../runtime';
import { statelessConfiguration } from '../../../bridge';
import { ImageGenAPI } from '../../../api/image/ImageGenAPI';
import { ImageGen as ImageGenBase } from '../../base/libraries/image/ImageGen';

/**
 * The abstract stateless osbClient `ImageGen` client.
 *
 * Call its static methods directly; it resolves the generated API client against the shared stateless native bridge and cannot be instantiated.
 */
export abstract class ImageGen extends ImageGenBase {
    /** The shared stateless native bridge configuration. */
    protected static get configuration(): Configuration {
        return statelessConfiguration();
    }

    /** The generated `ImageGen` API client bound to the stateless native bridge. */
    protected static get api(): ImageGenAPI {
        return new ImageGenAPI(this.configuration);
    }
}
