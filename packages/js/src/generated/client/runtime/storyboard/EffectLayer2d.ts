import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { EffectLayer2d as EffectLayer2dBase } from '../../base/runtime/storyboard/EffectLayer2d';
import type { GeneratorOptions } from '../../options';
import type { Layer2d } from '../../../models/storyboard/Layer2d';
import { Animation2dImpl } from './Animation2d';
import { Line2dImpl } from './Line2d';
import { Mesh2dImpl } from './Mesh2d';
import { Node2dImpl } from './Node2d';
import { Sprite2dImpl } from './Sprite2d';
import { Triangle2dImpl } from './Triangle2d';

/**
 * The osbClient `EffectLayer2d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class EffectLayer2d extends EffectLayer2dBase implements Disposable {
    /** Creates a new `EffectLayer2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `EffectLayer2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Layer2d, configuration?: Configuration);
    /** Creates a new `EffectLayer2d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `EffectLayer2d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Layer2d | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Layer2d;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `EffectLayer2d` instance.
     */
    static instanceOf(value: unknown): value is EffectLayer2d {
        return value instanceof EffectLayer2dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof EffectLayer2dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Animation2d':
                return new Animation2dImpl(this.configuration, value as never);
            case 'EffectLayer2d':
                return new EffectLayer2dImpl(this.configuration, value as never);
            case 'Line2d':
                return new Line2dImpl(this.configuration, value as never);
            case 'Mesh2d':
                return new Mesh2dImpl(this.configuration, value as never);
            case 'Node2d':
                return new Node2dImpl(this.configuration, value as never);
            case 'Sprite2d':
                return new Sprite2dImpl(this.configuration, value as never);
            case 'Triangle2d':
                return new Triangle2dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `EffectLayer2d` implementation returned by the runtime value factories. */
export class EffectLayer2dImpl extends EffectLayer2d {
    /** Creates the concrete `EffectLayer2d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Layer2d) {
        super(value, configuration);
    }
}
