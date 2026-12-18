import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { World3dAPI } from '../../../api/scene/World3dAPI';
import { World3d as World3dBase } from '../../base/runtime/scene/World3d';
import type { GeneratorOptions } from '../../options';
import type { World as WorldModel } from '../../../models/scene/World';
import { Layer2dImpl } from '../storyboard/Layer2d';
import { Layer3dImpl } from '../storyboard/Layer3d';
import { WorldImpl } from './World';

/**
 * The osbClient `World3d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class World3d extends World3dBase implements Disposable {
    /** Creates a new `World3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `World3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: WorldModel, configuration?: Configuration);
    /** Creates a new `World3d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `World3d` client. Remember to dispose it after use when initialized explicitly. */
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
     * Returns whether `value` is a `World3d` instance.
     */
    static instanceOf(value: unknown): value is World3d {
        return value instanceof World3dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof World3dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Layer2d':
                return new Layer2dImpl(this.configuration, value as never);
            case 'Layer3d':
                return new Layer3dImpl(this.configuration, value as never);
            case 'World':
                return new WorldImpl(this.configuration, value as never);
            case 'World3d':
                return new World3dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `World3d` implementation returned by the runtime value factories. */
export class World3dImpl extends World3d {
    /** Creates the concrete `World3d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: WorldModel) {
        super(value, configuration);
    }
}
