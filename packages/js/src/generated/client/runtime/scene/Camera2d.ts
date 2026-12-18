import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { Camera2dAPI } from '../../../api/scene/Camera2dAPI';
import { Camera2d as Camera2dBase } from '../../base/runtime/scene/Camera2d';
import type { GeneratorOptions } from '../../options';
import type { Camera2d as Camera2dModel } from '../../../models/scene/Camera2d';
import { Node2dImpl } from '../storyboard/Node2d';
import { Object2dImpl } from '../storyboard/Object2d';

/**
 * The osbClient `Camera2d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class Camera2d extends Camera2dBase implements Disposable {
    /** Creates a new `Camera2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Camera2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Camera2dModel, configuration?: Configuration);
    /** Creates a new `Camera2d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Camera2d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Camera2dModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Camera2dModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Camera2d` instance.
     */
    static instanceOf(value: unknown): value is Camera2d {
        return value instanceof Camera2dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof Camera2dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Camera2d':
                return new Camera2dImpl(this.configuration, value as never);
            case 'Node2d':
                return new Node2dImpl(this.configuration, value as never);
            case 'Object2d':
                return new Object2dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `Camera2d` implementation returned by the runtime value factories. */
export class Camera2dImpl extends Camera2d {
    /** Creates the concrete `Camera2d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Camera2dModel) {
        super(value, configuration);
    }
}
