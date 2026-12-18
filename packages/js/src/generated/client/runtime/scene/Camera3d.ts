import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { Camera3dAPI } from '../../../api/scene/Camera3dAPI';
import { Camera3d as Camera3dBase } from '../../base/runtime/scene/Camera3d';
import type { GeneratorOptions } from '../../options';
import type { Camera3d as Camera3dModel } from '../../../models/scene/Camera3d';
import { Node3dImpl } from '../storyboard/Node3d';
import { Object3dImpl } from '../storyboard/Object3d';

/**
 * The osbClient `Camera3d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class Camera3d extends Camera3dBase implements Disposable {
    /** Creates a new `Camera3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Camera3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Camera3dModel, configuration?: Configuration);
    /** Creates a new `Camera3d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Camera3d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Camera3dModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Camera3dModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Camera3d` instance.
     */
    static instanceOf(value: unknown): value is Camera3d {
        return value instanceof Camera3dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof Camera3dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Camera3d':
                return new Camera3dImpl(this.configuration, value as never);
            case 'Node3d':
                return new Node3dImpl(this.configuration, value as never);
            case 'Object3d':
                return new Object3dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `Camera3d` implementation returned by the runtime value factories. */
export class Camera3dImpl extends Camera3d {
    /** Creates the concrete `Camera3d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Camera3dModel) {
        super(value, configuration);
    }
}
