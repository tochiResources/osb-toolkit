import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    type Disposable,
} from '../../../bridge';
import { AudioAPI } from '../../../api/audio/AudioAPI';
import { Audio as AudioBase } from '../../base/runtime/audio/Audio';

/**
 * The abstract osbClient `Audio` client.
 *
 * Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
export abstract class Audio extends AudioBase implements Disposable {
    protected constructor(configuration: Configuration, api: AudioAPI) {
        super(configuration, api);
        registerClientLifecycle(this, () => {});
    }

    /**
     * Returns whether `value` is a `Audio` instance.
     */
    static instanceOf(value: unknown): value is Audio {
        return value instanceof Audio;
    }
}

/** Internal concrete `Audio` implementation returned by the superset factories. */
export class AudioImpl extends Audio {
    /** Creates the concrete `Audio` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration) {
        super(configuration, new AudioAPI(configuration));
    }
}
