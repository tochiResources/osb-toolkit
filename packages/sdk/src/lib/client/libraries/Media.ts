import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { MediaAPI } from '../../api/MediaAPI';
import { Media as MediaBase } from '../base/libraries/Media';

/**
 * The osbClient `Media` client.
 */
export class Media extends MediaBase implements Disposable {
    /**
     * Creates a new `Media` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new MediaAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Media` instance.
     */
    static instanceOf(value: unknown): value is Media {
        return value instanceof Media;
    }
}
