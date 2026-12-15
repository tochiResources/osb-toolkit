import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { ImageAPI } from '../../api/ImageAPI';
import { Image as ImageBase } from '../base/libraries/Image';

/**
 * The osbClient `Image` client.
 */
export class Image extends ImageBase implements Disposable {
    /**
     * Creates a new `Image` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new ImageAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Image` instance.
     */
    static instanceOf(value: unknown): value is Image {
        return value instanceof Image;
    }
}
