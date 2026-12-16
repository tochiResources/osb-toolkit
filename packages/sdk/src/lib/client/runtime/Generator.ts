import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../bridge';
import { GeneratorAPI } from '../../api/GeneratorAPI';
import { Generator as GeneratorBase } from '../base/runtime/Generator';
import { Audio, AudioImpl } from './Audio';
import { Group, GroupImpl } from './Group';
import { Layer, LayerImpl } from './Layer';
import { Sprite, SpriteImpl } from './Sprite';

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
    /** Creates a new `Generator` client using the given configuration. Remember to dispose it after use when initialized explicitly. */
    constructor(configuration: Configuration);
    /** Creates a new `Generator` client. Remember to dispose it after use when initialized explicitly. */
    constructor(...args: [] | [width: number, height?: number] | [configuration: Configuration]) {
        const configuration = args.length > 0 && typeof args[0] !== 'number' ? args[0] : undefined;
        const width = typeof args[0] === 'number' ? args[0] : 640;
        const height = typeof args[0] === 'number' ? (args[1] ?? 480) : 480;
        const resolved = resolveRuntimeConfiguration(configuration, width, height);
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
