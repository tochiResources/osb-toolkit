import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveClientConfiguration,
    type Disposable,
} from '../../bridge';
import { KeyframeAPI } from '../../api/KeyframeAPI';
import { Keyframe as KeyframeBase } from '../base/core/Keyframe';

/**
 * The osbClient `Keyframe` client.
 */
export class Keyframe extends KeyframeBase implements Disposable {
    /**
     * Creates a new `Keyframe` client.
     */
    constructor(configuration?: Configuration) {
        const resolved = resolveClientConfiguration(configuration);
        super(resolved.configuration, new KeyframeAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Keyframe` instance.
     */
    static instanceOf(value: unknown): value is Keyframe {
        return value instanceof Keyframe;
    }
}
