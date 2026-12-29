import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { StoryboardObjectGenerator as StoryboardObjectGeneratorBase } from '../../base/runtime/storyboard/StoryboardObjectGenerator';
import { EffectLayer, EffectLayerImpl } from './EffectLayer';
import { EffectLayer2dImpl } from './EffectLayer2d';
import { EffectLayer3dImpl } from './EffectLayer3d';
import { Layer2dImpl } from './Layer2d';
import { Layer3dImpl } from './Layer3d';
import type { GeneratorOptions } from '../../options';
import type { World } from '../../../models/scene/World';

/**
 * The osbClient `StoryboardObjectGenerator` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class StoryboardObjectGenerator extends StoryboardObjectGeneratorBase implements Disposable {
    /** Creates a new `StoryboardObjectGenerator` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `StoryboardObjectGenerator` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: World, configuration?: Configuration);
    /** Creates a new `StoryboardObjectGenerator` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `StoryboardObjectGenerator` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: World | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as World;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `StoryboardObjectGenerator` instance.
     */
    static instanceOf(value: unknown): value is StoryboardObjectGenerator {
        return value instanceof StoryboardObjectGeneratorBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof StoryboardObjectGeneratorBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'EffectLayer2d':
                return new EffectLayer2dImpl(this.configuration, value as never);
            case 'EffectLayer3d':
                return new EffectLayer3dImpl(this.configuration, value as never);
            case 'Layer2d':
                return new Layer2dImpl(this.configuration, value as never);
            case 'Layer3d':
                return new Layer3dImpl(this.configuration, value as never);
            case 'StoryboardObjectGenerator':
                return new StoryboardObjectGeneratorImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }

    protected createEffectLayerClient(handle: number): EffectLayer {
        return new EffectLayerImpl(this.configuration, handle);
    }
}

/** Internal concrete `StoryboardObjectGenerator` implementation returned by the runtime value factories. */
export class StoryboardObjectGeneratorImpl extends StoryboardObjectGenerator {
    /** Creates the concrete `StoryboardObjectGenerator` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: World) {
        super(value, configuration);
    }
}
