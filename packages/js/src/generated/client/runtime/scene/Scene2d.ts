import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { Scene2dAPI } from '../../../api/scene/Scene2dAPI';
import { Scene2d as Scene2dBase } from '../../base/runtime/scene/Scene2d';
import { Animation2d, Animation2dImpl } from '../storyboard/Animation2d';
import { Camera2d, Camera2dImpl } from './Camera2d';
import { Camera3d, Camera3dImpl } from './Camera3d';
import { Line2d, Line2dImpl } from '../storyboard/Line2d';
import { Mesh2d, Mesh2dImpl } from '../storyboard/Mesh2d';
import { Node2d, Node2dImpl } from '../storyboard/Node2d';
import { Sprite2d, Sprite2dImpl } from '../storyboard/Sprite2d';
import { Triangle2d, Triangle2dImpl } from '../storyboard/Triangle2d';
import type { GeneratorOptions } from '../../options';
import type { Scene2d as Scene2dModel } from '../../../models/scene/Scene2d';
import { Object2dImpl } from '../storyboard/Object2d';

/**
 * The osbClient `Scene2d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class Scene2d extends Scene2dBase implements Disposable {
    /** Creates a new `Scene2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Scene2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Scene2dModel, configuration?: Configuration);
    /** Creates a new `Scene2d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Scene2d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Scene2dModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Scene2dModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Scene2d` instance.
     */
    static instanceOf(value: unknown): value is Scene2d {
        return value instanceof Scene2dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof Scene2dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Animation2d':
                return new Animation2dImpl(this.configuration, value as never);
            case 'Camera2d':
                return new Camera2dImpl(this.configuration, value as never);
            case 'Camera3d':
                return new Camera3dImpl(this.configuration, value as never);
            case 'Line2d':
                return new Line2dImpl(this.configuration, value as never);
            case 'Mesh2d':
                return new Mesh2dImpl(this.configuration, value as never);
            case 'Node2d':
                return new Node2dImpl(this.configuration, value as never);
            case 'Object2d':
                return new Object2dImpl(this.configuration, value as never);
            case 'Scene2d':
                return new Scene2dImpl(this.configuration, value as never);
            case 'Sprite2d':
                return new Sprite2dImpl(this.configuration, value as never);
            case 'Triangle2d':
                return new Triangle2dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `Scene2d` implementation returned by the runtime value factories. */
export class Scene2dImpl extends Scene2d {
    /** Creates the concrete `Scene2d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Scene2dModel) {
        super(value, configuration);
    }
}
