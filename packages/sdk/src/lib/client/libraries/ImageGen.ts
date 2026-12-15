import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { ImageGenAPI } from '../../api/ImageGenAPI';
import { ImageGen as ImageGenBase } from '../base/libraries/ImageGen';

/**
 * The osbClient `ImageGen` client.
 */
export class ImageGen extends ImageGenBase implements Disposable {
    /**
     * Creates a new `ImageGen` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new ImageGenAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `ImageGen` instance.
     */
    static instanceOf(value: unknown): value is ImageGen {
        return value instanceof ImageGen;
    }
}
