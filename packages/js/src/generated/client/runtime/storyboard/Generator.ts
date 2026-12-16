import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { GeneratorAPI } from '../../../api/storyboard/GeneratorAPI';
import { Generator as GeneratorBase } from '../../base/runtime/storyboard/Generator';
import { Audio, AudioImpl } from '../audio/Audio';
import { Group, GroupImpl } from './Group';
import { Layer, LayerImpl } from './Layer';
import { Sprite, SpriteImpl } from './Sprite';
import type { GeneratorOptions } from '../../options';

/**
 * The osbClient `Generator` client.
 *
 * This is the only runtime client initialized explicitly. Remember to call `dispose()` after use to release its native runtime.
 */
export class Generator extends GeneratorBase implements Disposable {
    /** Creates a new `Generator` client with the default 640x480 resolution. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Generator` client with the given storyboard resolution. Remember to dispose it after use when initialized explicitly. */
    constructor(width: number, height?: number);
    /** Creates a new `Generator` client using the given options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Generator` client. Remember to dispose it after use when initialized explicitly. */
    constructor(optionsOrWidth?: GeneratorOptions | number, height = 480) {
        const options: GeneratorOptions =
            typeof optionsOrWidth === 'number'
                ? { width: optionsOrWidth, height }
                : (optionsOrWidth ?? {});
        const width = options.width ?? 640;
        const heightValue = options.height ?? 480;
        const resolved = resolveRuntimeConfiguration(options.configuration ?? undefined, width, heightValue, options.filesystem);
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

    protected createAudioClient(): Audio {
        return new AudioImpl(this.configuration);
    }
}
