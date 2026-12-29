import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { World as WorldBase } from '../../base/runtime/scene/World';
import { EffectLayer, EffectLayerImpl } from '../storyboard/EffectLayer';
import type { GeneratorOptions } from '../../options';
import type { World as WorldModel } from '../../../models/scene/World';
import { EffectLayer2dImpl } from '../storyboard/EffectLayer2d';
import { EffectLayer3dImpl } from '../storyboard/EffectLayer3d';
import { Layer2dImpl } from '../storyboard/Layer2d';
import { Layer3dImpl } from '../storyboard/Layer3d';

/**
 * The osbClient `World` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class World extends WorldBase implements Disposable {
    /** Creates a new `World` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `World` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: WorldModel, configuration?: Configuration);
    /** Creates a new `World` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `World` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: WorldModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as WorldModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `World` instance.
     */
    static instanceOf(value: unknown): value is World {
        return value instanceof WorldBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof WorldBase;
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
            case 'World':
                return new WorldImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }

    protected createEffectLayerClient(handle: number): EffectLayer {
        return new EffectLayerImpl(this.configuration, handle);
    }
}

/** Internal concrete `World` implementation returned by the runtime value factories. */
export class WorldImpl extends World {
    /** Creates the concrete `World` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: WorldModel) {
        super(value, configuration);
    }
}
