import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    type Disposable,
} from '../../../bridge';
import { EffectLayerAPI } from '../../../api/storyboard/EffectLayerAPI';
import { EffectLayer as EffectLayerBase } from '../../base/runtime/storyboard/EffectLayer';
import { Animation, AnimationImpl } from './Animation';
import { Group, GroupImpl } from './Group';
import { Sample, SampleImpl } from './Sample';
import { Sprite, SpriteImpl } from './Sprite';

/**
 * The abstract osbClient `EffectLayer` client.
 *
 * Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
export abstract class EffectLayer extends EffectLayerBase implements Disposable {
    protected constructor(configuration: Configuration, api: EffectLayerAPI, handle: number) {
        super(configuration, api, handle);
        registerClientLifecycle(this, () => {});
    }

    /**
     * Returns whether `value` is a `EffectLayer` instance.
     */
    static instanceOf(value: unknown): value is EffectLayer {
        return value instanceof EffectLayer;
    }

    protected createSpriteClient(layer: number, sprite: number): Sprite {
        return new SpriteImpl(this.configuration, layer, sprite);
    }

    protected createAnimationClient(layer: number, sprite: number): Animation {
        return new AnimationImpl(this.configuration, layer, sprite);
    }

    protected createSampleClient(layer: number, sample: number): Sample {
        return new SampleImpl(this.configuration, layer, sample);
    }

    protected createGroupClient(handle: number): Group {
        return new GroupImpl(this.configuration, handle);
    }
}

/** Internal concrete `EffectLayer` implementation returned by the superset factories. */
export class EffectLayerImpl extends EffectLayer {
    /** Creates the concrete `EffectLayer` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, handle: number) {
        super(configuration, new EffectLayerAPI(configuration), handle);
    }
}
