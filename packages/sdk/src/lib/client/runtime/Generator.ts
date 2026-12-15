import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../bridge';
import { GeneratorAPI } from '../../api/GeneratorAPI';
import { Generator as GeneratorBase } from '../base/runtime/Generator';
import { Group } from './Group';
import { Layer } from './Layer';
import { Sprite } from './Sprite';

/**
 * The osbClient `Generator` client.
 */
export class Generator extends GeneratorBase implements Disposable {
    /**
     * Creates a new `Generator` client.
     */
    constructor(configurationOrWidth?: Configuration | number, height = 480) {
        const configuration = typeof configurationOrWidth === 'number' ? undefined : configurationOrWidth;
        const resolved = resolveRuntimeConfiguration(
            configuration,
            typeof configurationOrWidth === 'number' ? configurationOrWidth : 640,
            height
        );
        super(resolved.configuration, new GeneratorAPI(resolved.configuration));
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Generator` instance.
     */
    static instanceOf(value: unknown): value is Generator {
        return value instanceof Generator;
    }

    protected createLayerClient(handle: number): Layer {
        return new Layer(this.configuration, handle);
    }

    protected createGroupClient(handle: number): Group {
        return new Group(this.configuration, handle);
    }

    protected createSpriteClient(layer: number, sprite: number): Sprite {
        return new Sprite(this.configuration, layer, sprite);
    }
}
