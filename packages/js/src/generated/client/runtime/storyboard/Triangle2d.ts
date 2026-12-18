import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { Triangle2dAPI } from '../../../api/storyboard/Triangle2dAPI';
import { Triangle2d as Triangle2dBase } from '../../base/runtime/storyboard/Triangle2d';
import type { GeneratorOptions } from '../../options';
import type { Object2d as Object2dModel } from '../../../models/storyboard/Object2d';
import { Node2dImpl } from './Node2d';
import { Object2dImpl } from './Object2d';

/**
 * The osbClient `Triangle2d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class Triangle2d extends Triangle2dBase implements Disposable {
    /** Creates a new `Triangle2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Triangle2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Object2dModel, configuration?: Configuration);
    /** Creates a new `Triangle2d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Triangle2d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Object2dModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Object2dModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Triangle2d` instance.
     */
    static instanceOf(value: unknown): value is Triangle2d {
        return value instanceof Triangle2dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof Triangle2dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Node2d':
                return new Node2dImpl(this.configuration, value as never);
            case 'Object2d':
                return new Object2dImpl(this.configuration, value as never);
            case 'Triangle2d':
                return new Triangle2dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `Triangle2d` implementation returned by the runtime value factories. */
export class Triangle2dImpl extends Triangle2d {
    /** Creates the concrete `Triangle2d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Object2dModel) {
        super(value, configuration);
    }
}
