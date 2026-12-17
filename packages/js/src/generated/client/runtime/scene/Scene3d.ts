import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { Scene3dAPI } from '../../../api/scene/Scene3dAPI';
import { Scene3d as Scene3dBase } from '../../base/runtime/scene/Scene3d';
import { Animation3d, Animation3dImpl } from '../storyboard/Animation3d';
import { Camera2d, Camera2dImpl } from './Camera2d';
import { Camera3d, Camera3dImpl } from './Camera3d';
import { Line3d, Line3dImpl } from '../storyboard/Line3d';
import { Mesh3d, Mesh3dImpl } from '../storyboard/Mesh3d';
import { Node3d, Node3dImpl } from '../storyboard/Node3d';
import { Sprite3d, Sprite3dImpl } from '../storyboard/Sprite3d';
import { Triangle3d, Triangle3dImpl } from '../storyboard/Triangle3d';
import type { GeneratorOptions } from '../../options';
import type { Scene3d as Scene3dModel } from '../../../models/scene/Scene3d';
import { Object3dImpl } from '../storyboard/Object3d';

/**
 * The osbClient `Scene3d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class Scene3d extends Scene3dBase implements Disposable {
    /** Creates a new `Scene3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Scene3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Scene3dModel, configuration?: Configuration);
    /** Creates a new `Scene3d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Scene3d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Scene3dModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Scene3dModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Scene3d` instance.
     */
    static instanceOf(value: unknown): value is Scene3d {
        return value instanceof Scene3dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof Scene3dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Animation3d':
                return new Animation3dImpl(this.configuration, value as never);
            case 'Camera2d':
                return new Camera2dImpl(this.configuration, value as never);
            case 'Camera3d':
                return new Camera3dImpl(this.configuration, value as never);
            case 'Line3d':
                return new Line3dImpl(this.configuration, value as never);
            case 'Mesh3d':
                return new Mesh3dImpl(this.configuration, value as never);
            case 'Node3d':
                return new Node3dImpl(this.configuration, value as never);
            case 'Object3d':
                return new Object3dImpl(this.configuration, value as never);
            case 'Scene3d':
                return new Scene3dImpl(this.configuration, value as never);
            case 'Sprite3d':
                return new Sprite3dImpl(this.configuration, value as never);
            case 'Triangle3d':
                return new Triangle3dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `Scene3d` implementation returned by the runtime value factories. */
export class Scene3dImpl extends Scene3d {
    /** Creates the concrete `Scene3d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Scene3dModel) {
        super(value, configuration);
    }
}
