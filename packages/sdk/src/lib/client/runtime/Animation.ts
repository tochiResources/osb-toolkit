import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../bridge';
import { AnimationAPI } from '../../api/AnimationAPI';
import { SpriteAPI } from '../../api/SpriteAPI';
import { Animation as AnimationBase } from '../base/runtime/Animation';

/**
 * The osbClient `Animation` client.
 */
export class Animation extends AnimationBase implements Disposable {
    /**
     * Creates a new `Animation` client.
     */
    constructor(configuration?: Configuration, layer = 0, sprite = 0) {
        const resolved = resolveRuntimeConfiguration(configuration);
        super(resolved.configuration, new AnimationAPI(resolved.configuration), new SpriteAPI(resolved.configuration), layer, sprite);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Animation` instance.
     */
    static instanceOf(value: unknown): value is Animation {
        return value instanceof Animation;
    }
}
