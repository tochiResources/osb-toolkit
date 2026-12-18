import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { Layer3dAPI } from '../../../api/storyboard/Layer3dAPI';
import { Layer3d as Layer3dBase } from '../../base/runtime/storyboard/Layer3d';
import { Animation3d, Animation3dImpl } from './Animation3d';
import { Line3d, Line3dImpl } from './Line3d';
import { Mesh3d, Mesh3dImpl } from './Mesh3d';
import { Node3d, Node3dImpl } from './Node3d';
import { Sprite3d, Sprite3dImpl } from './Sprite3d';
import { Triangle3d, Triangle3dImpl } from './Triangle3d';
import type { GeneratorOptions } from '../../options';
import type { Layer3d as Layer3dModel } from '../../../models/storyboard/Layer3d';

/**
 * The osbClient `Layer3d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class Layer3d extends Layer3dBase implements Disposable {
    /** Creates a new `Layer3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Layer3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Layer3dModel, configuration?: Configuration);
    /** Creates a new `Layer3d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Layer3d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Layer3dModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Layer3dModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Layer3d` instance.
     */
    static instanceOf(value: unknown): value is Layer3d {
        return value instanceof Layer3dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof Layer3dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Animation3d':
                return new Animation3dImpl(this.configuration, value as never);
            case 'Layer3d':
                return new Layer3dImpl(this.configuration, value as never);
            case 'Line3d':
                return new Line3dImpl(this.configuration, value as never);
            case 'Mesh3d':
                return new Mesh3dImpl(this.configuration, value as never);
            case 'Node3d':
                return new Node3dImpl(this.configuration, value as never);
            case 'Sprite3d':
                return new Sprite3dImpl(this.configuration, value as never);
            case 'Triangle3d':
                return new Triangle3dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `Layer3d` implementation returned by the runtime value factories. */
export class Layer3dImpl extends Layer3d {
    /** Creates the concrete `Layer3d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Layer3dModel) {
        super(value, configuration);
    }
}
