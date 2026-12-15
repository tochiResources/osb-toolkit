import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../bridge';
import { SpriteAPI } from '../../api/SpriteAPI';
import { Sprite as SpriteBase } from '../base/runtime/Sprite';

/**
 * The osbClient `Sprite` client.
 */
export class Sprite extends SpriteBase implements Disposable {
    /**
     * Creates a new `Sprite` client.
     */
    constructor(configuration?: Configuration, layer = 0, sprite = 0) {
        const resolved = resolveRuntimeConfiguration(configuration);
        super(resolved.configuration, new SpriteAPI(resolved.configuration), layer, sprite);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Sprite` instance.
     */
    static instanceOf(value: unknown): value is Sprite {
        return value instanceof SpriteBase;
    }

    /** Whether `value` is a sprite or animation client. */
    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof SpriteBase;
    }
}
