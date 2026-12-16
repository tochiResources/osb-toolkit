import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    type Disposable,
} from '../../../bridge';
import { AnimationAPI } from '../../../api/storyboard/AnimationAPI';
import { SpriteAPI } from '../../../api/storyboard/SpriteAPI';
import { Animation as AnimationBase } from '../../base/runtime/storyboard/Animation';

/**
 * The abstract osbClient `Animation` client.
 *
 * Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
export abstract class Animation extends AnimationBase implements Disposable {
    protected constructor(configuration: Configuration, api: AnimationAPI, sprites: SpriteAPI, layer: number, sprite: number) {
        super(configuration, api, sprites, layer, sprite);
        registerClientLifecycle(this, () => {});
    }

    /**
     * Returns whether `value` is a `Animation` instance.
     */
    static instanceOf(value: unknown): value is Animation {
        return value instanceof AnimationBase;
    }
}

/** Internal concrete `Animation` implementation returned by the superset factories. */
export class AnimationImpl extends Animation {
    /** Creates the concrete `Animation` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, layer: number, sprite: number) {
        super(configuration, new AnimationAPI(configuration), new SpriteAPI(configuration), layer, sprite);
    }
}
