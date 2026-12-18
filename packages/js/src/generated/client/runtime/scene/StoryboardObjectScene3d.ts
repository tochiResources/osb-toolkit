import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { StoryboardObjectScene3dAPI } from '../../../api/scene/StoryboardObjectScene3dAPI';
import { StoryboardObjectScene3d as StoryboardObjectScene3dBase } from '../../base/runtime/scene/StoryboardObjectScene3d';
import { Layer2d, Layer2dImpl } from '../storyboard/Layer2d';
import { Layer3d, Layer3dImpl } from '../storyboard/Layer3d';
import type { GeneratorOptions } from '../../options';
import type { Scene3d } from '../../../models/scene/Scene3d';
import { Node3dImpl } from '../storyboard/Node3d';
import { Object3dImpl } from '../storyboard/Object3d';

/**
 * The osbClient `StoryboardObjectScene3d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class StoryboardObjectScene3d extends StoryboardObjectScene3dBase implements Disposable {
    /** Creates a new `StoryboardObjectScene3d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `StoryboardObjectScene3d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Scene3d, configuration?: Configuration);
    /** Creates a new `StoryboardObjectScene3d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `StoryboardObjectScene3d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Scene3d | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Scene3d;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `StoryboardObjectScene3d` instance.
     */
    static instanceOf(value: unknown): value is StoryboardObjectScene3d {
        return value instanceof StoryboardObjectScene3dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof StoryboardObjectScene3dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Layer2d':
                return new Layer2dImpl(this.configuration, value as never);
            case 'Layer3d':
                return new Layer3dImpl(this.configuration, value as never);
            case 'Node3d':
                return new Node3dImpl(this.configuration, value as never);
            case 'Object3d':
                return new Object3dImpl(this.configuration, value as never);
            case 'StoryboardObjectScene3d':
                return new StoryboardObjectScene3dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `StoryboardObjectScene3d` implementation returned by the runtime value factories. */
export class StoryboardObjectScene3dImpl extends StoryboardObjectScene3d {
    /** Creates the concrete `StoryboardObjectScene3d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Scene3d) {
        super(value, configuration);
    }
}
