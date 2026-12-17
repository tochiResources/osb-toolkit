import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { ControlPointAPI } from '../../../api/beatmap/ControlPointAPI';
import { ControlPoint as ControlPointBase } from '../../base/runtime/beatmap/ControlPoint';
import type { GeneratorOptions } from '../../options';
import type { ControlPoint as ControlPointModel } from '../../../models/beatmap/ControlPoint';

/**
 * The osbClient `ControlPoint` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class ControlPoint extends ControlPointBase implements Disposable {
    /** Creates a new `ControlPoint` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `ControlPoint` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: ControlPointModel, configuration?: Configuration);
    /** Creates a new `ControlPoint` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `ControlPoint` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: ControlPointModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as ControlPointModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `ControlPoint` instance.
     */
    static instanceOf(value: unknown): value is ControlPoint {
        return value instanceof ControlPointBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof ControlPointBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'ControlPoint':
                return new ControlPointImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `ControlPoint` implementation returned by the runtime value factories. */
export class ControlPointImpl extends ControlPoint {
    /** Creates the concrete `ControlPoint` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: ControlPointModel) {
        super(value, configuration);
    }
}
