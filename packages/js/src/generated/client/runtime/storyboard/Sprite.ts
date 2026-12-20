import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    type Disposable,
} from '../../../bridge';
import { SpriteAPI } from '../../../api/storyboard/SpriteAPI';
import { Sprite as SpriteBase } from '../../base/runtime/storyboard/Sprite';

/**
 * The abstract osbClient `Sprite` client.
 *
 * Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
export abstract class Sprite extends SpriteBase implements Disposable {
    protected constructor(configuration: Configuration, api: SpriteAPI, layer: number, sprite: number) {
        super(configuration, api, layer, sprite);
        registerClientLifecycle(this, () => {});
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

/** Internal concrete `Sprite` implementation returned by the superset factories. */
export class SpriteImpl extends Sprite {
    /** Creates the concrete `Sprite` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, layer: number, sprite: number) {
        super(configuration, new SpriteAPI(configuration), layer, sprite);
    }
}
