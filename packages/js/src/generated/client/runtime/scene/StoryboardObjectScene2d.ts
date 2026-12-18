import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { StoryboardObjectScene2dAPI } from '../../../api/scene/StoryboardObjectScene2dAPI';
import { StoryboardObjectScene2d as StoryboardObjectScene2dBase } from '../../base/runtime/scene/StoryboardObjectScene2d';
import { Layer2d, Layer2dImpl } from '../storyboard/Layer2d';
import { Layer3d, Layer3dImpl } from '../storyboard/Layer3d';
import type { GeneratorOptions } from '../../options';
import type { Scene2d } from '../../../models/scene/Scene2d';
import { Node2dImpl } from '../storyboard/Node2d';
import { Object2dImpl } from '../storyboard/Object2d';

/**
 * The osbClient `StoryboardObjectScene2d` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class StoryboardObjectScene2d extends StoryboardObjectScene2dBase implements Disposable {
    /** Creates a new `StoryboardObjectScene2d` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `StoryboardObjectScene2d` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: Scene2d, configuration?: Configuration);
    /** Creates a new `StoryboardObjectScene2d` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `StoryboardObjectScene2d` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: Scene2d | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as Scene2d;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `StoryboardObjectScene2d` instance.
     */
    static instanceOf(value: unknown): value is StoryboardObjectScene2d {
        return value instanceof StoryboardObjectScene2dBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof StoryboardObjectScene2dBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Layer2d':
                return new Layer2dImpl(this.configuration, value as never);
            case 'Layer3d':
                return new Layer3dImpl(this.configuration, value as never);
            case 'Node2d':
                return new Node2dImpl(this.configuration, value as never);
            case 'Object2d':
                return new Object2dImpl(this.configuration, value as never);
            case 'StoryboardObjectScene2d':
                return new StoryboardObjectScene2dImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `StoryboardObjectScene2d` implementation returned by the runtime value factories. */
export class StoryboardObjectScene2dImpl extends StoryboardObjectScene2d {
    /** Creates the concrete `StoryboardObjectScene2d` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: Scene2d) {
        super(value, configuration);
    }
}
