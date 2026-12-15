import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../bridge';
import { LayerAPI } from '../../api/LayerAPI';
import { Layer as LayerBase } from '../base/runtime/Layer';
import { Animation } from './Animation';
import { Group } from './Group';
import { Sample } from './Sample';
import { Sprite } from './Sprite';

/**
 * The osbClient `Layer` client.
 */
export class Layer extends LayerBase implements Disposable {
    /**
     * Creates a new `Layer` client.
     */
    constructor(configuration?: Configuration, handle = 0) {
        const resolved = resolveRuntimeConfiguration(configuration);
        super(resolved.configuration, new LayerAPI(resolved.configuration), handle);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Layer` instance.
     */
    static instanceOf(value: unknown): value is Layer {
        return value instanceof Layer;
    }

    protected createSpriteClient(layer: number, sprite: number): Sprite {
        return new Sprite(this.configuration, layer, sprite);
    }

    protected createAnimationClient(layer: number, sprite: number): Animation {
        return new Animation(this.configuration, layer, sprite);
    }

    protected createSampleClient(layer: number, sample: number): Sample {
        return new Sample(this.configuration, layer, sample);
    }

    protected createGroupClient(handle: number): Group {
        return new Group(this.configuration, handle);
    }
}
