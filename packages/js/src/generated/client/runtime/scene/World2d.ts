import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { World2d as World2dBase } from '../../base/runtime/scene/World2d';
import { EffectLayer, EffectLayerImpl } from '../storyboard/EffectLayer';
import type { GeneratorOptions } from '../../options';
import type { World as WorldModel } from '../../../models/scene/World';
import { EffectLayer2dImpl } from '../storyboard/EffectLayer2d';
import { EffectLayer3dImpl } from '../storyboard/EffectLayer3d';
import { Layer2dImpl } from '../storyboard/Layer2d';
import { Layer3dImpl } from '../storyboard/Layer3d';
import { WorldImpl } from './World';

/**
 * The osbClient `World2d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class World2d extends World2dBase implements Disposable {
    /** Creates a new `World2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `World2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: WorldModel, configuration?: Configuration);
    /** Creates a new `World2d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `World2d` client. Remember to dispose it after use when initialized explicitly. */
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
     * Returns whether `value` is a `World2d` instance.
     */
    static instanceOf(value: unknown): value is World2d {
        return value instanceof World2dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof World2dBase;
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
            case 'World2d':
                return new World2dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }

    protected createEffectLayerClient(handle: number): EffectLayer {
        return new EffectLayerImpl(this.configuration, handle);
    }
}

/** Internal concrete `World2d` implementation returned by the runtime value factories. */
export class World2dImpl extends World2d {
    /** Creates the concrete `World2d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: WorldModel) {
        super(value, configuration);
    }
}
