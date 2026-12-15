import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../bridge';
import { AudioAPI } from '../../api/AudioAPI';
import { Audio as AudioBase } from '../base/runtime/Audio';

/**
 * The osbClient `Audio` client.
 */
export class Audio extends AudioBase implements Disposable {
    /**
     * Creates a new `Audio` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveRuntimeConfiguration(configuration);
        super(resolved.configuration, new AudioAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Audio` instance.
     */
    static instanceOf(value: unknown): value is Audio {
        return value instanceof Audio;
    }
}
