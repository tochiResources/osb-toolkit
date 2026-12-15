import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../bridge';
import { GeneratorAPI } from '../../api/GeneratorAPI';
import { Generator as GeneratorBase } from '../base/runtime/Generator';
import { Group, GroupImpl } from './Group';
import { Layer, LayerImpl } from './Layer';
import { Sprite, SpriteImpl } from './Sprite';
import { Audio, AudioImpl } from './Audio';

/**
 * The osbClient `Generator` client.
 *
 * This is the only runtime client initialized explicitly. Remember to call `dispose()` after use to release its native runtime.
 */
export class Generator extends GeneratorBase implements Disposable {
    /**
     * Creates a new `Generator` client. Remember to dispose it after use when initialized explicitly.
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
        return new LayerImpl(this.configuration, handle);
    }

    protected createGroupClient(handle: number): Group {
        return new GroupImpl(this.configuration, handle);
    }

    protected createSpriteClient(layer: number, sprite: number): Sprite {
        return new SpriteImpl(this.configuration, layer, sprite);
    }

    /** Creates an audio client sharing this generator's runtime bridge. */
    createAudio(): Audio {
        return new AudioImpl(this.configuration);
    }
}
