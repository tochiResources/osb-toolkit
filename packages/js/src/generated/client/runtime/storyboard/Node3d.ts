import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { Node3dAPI } from '../../../api/storyboard/Node3dAPI';
import { Node3d as Node3dBase } from '../../base/runtime/storyboard/Node3d';
import type { GeneratorOptions } from '../../options';
import type { Node3d as Node3dModel } from '../../../models/storyboard/Node3d';
import { Object3dImpl } from './Object3d';

/**
 * The osbClient `Node3d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class Node3d extends Node3dBase implements Disposable {
    /** Creates a new `Node3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Node3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Node3dModel, configuration?: Configuration);
    /** Creates a new `Node3d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Node3d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Node3dModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Node3dModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Node3d` instance.
     */
    static instanceOf(value: unknown): value is Node3d {
        return value instanceof Node3dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof Node3dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Node3d':
                return new Node3dImpl(this.configuration, value as never);
            case 'Object3d':
                return new Object3dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `Node3d` implementation returned by the runtime value factories. */
export class Node3dImpl extends Node3d {
    /** Creates the concrete `Node3d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Node3dModel) {
        super(value, configuration);
    }
}
