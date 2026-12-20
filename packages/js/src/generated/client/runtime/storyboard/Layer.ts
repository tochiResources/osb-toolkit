import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    type Disposable,
} from '../../../bridge';
import { LayerAPI } from '../../../api/storyboard/LayerAPI';
import { Layer as LayerBase } from '../../base/runtime/storyboard/Layer';
import { Animation, AnimationImpl } from './Animation';
import { Group, GroupImpl } from './Group';
import { Sample, SampleImpl } from './Sample';
import { Sprite, SpriteImpl } from './Sprite';

/**
 * The abstract osbClient `Layer` client.
 *
 * Obtain an instance from the `Generator` or another runtime factory; it cannot be initialized explicitly.
 */
export abstract class Layer extends LayerBase implements Disposable {
    protected constructor(configuration: Configuration, api: LayerAPI, handle: number) {
        super(configuration, api, handle);
        registerClientLifecycle(this, () => {});
    }

    /**
     * Returns whether `value` is a `Layer` instance.
     */
    static instanceOf(value: unknown): value is Layer {
        return value instanceof Layer;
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

/** Internal concrete `Layer` implementation returned by the superset factories. */
export class LayerImpl extends Layer {
    /** Creates the concrete `Layer` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, handle: number) {
        super(configuration, new LayerAPI(configuration), handle);
    }
}
