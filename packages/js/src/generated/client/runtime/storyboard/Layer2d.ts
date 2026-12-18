import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { Layer2dAPI } from '../../../api/storyboard/Layer2dAPI';
import { Layer2d as Layer2dBase } from '../../base/runtime/storyboard/Layer2d';
import { Animation2d, Animation2dImpl } from './Animation2d';
import { Line2d, Line2dImpl } from './Line2d';
import { Mesh2d, Mesh2dImpl } from './Mesh2d';
import { Node2d, Node2dImpl } from './Node2d';
import { Sprite2d, Sprite2dImpl } from './Sprite2d';
import { Triangle2d, Triangle2dImpl } from './Triangle2d';
import type { GeneratorOptions } from '../../options';
import type { Layer2d as Layer2dModel } from '../../../models/storyboard/Layer2d';

/**
 * The osbClient `Layer2d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class Layer2d extends Layer2dBase implements Disposable {
    /** Creates a new `Layer2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Layer2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Layer2dModel, configuration?: Configuration);
    /** Creates a new `Layer2d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Layer2d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Layer2dModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Layer2dModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Layer2d` instance.
     */
    static instanceOf(value: unknown): value is Layer2d {
        return value instanceof Layer2dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof Layer2dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Animation2d':
                return new Animation2dImpl(this.configuration, value as never);
            case 'Layer2d':
                return new Layer2dImpl(this.configuration, value as never);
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

/** Internal concrete `Layer2d` implementation returned by the runtime value factories. */
export class Layer2dImpl extends Layer2d {
    /** Creates the concrete `Layer2d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Layer2dModel) {
        super(value, configuration);
    }
}
