import type { Configuration } from '../../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../../bridge';
import { BeatmapAPI } from '../../../api/beatmap/BeatmapAPI';
import { Beatmap as BeatmapBase } from '../../base/runtime/beatmap/Beatmap';
import { ControlPoint, ControlPointImpl } from './ControlPoint';
import type { GeneratorOptions } from '../../options';
import type { Beatmap as BeatmapModel } from '../../../models/beatmap/Beatmap';

/**
 * The osbClient `Beatmap` runtime value client.
 *
 * Initialize it directly or obtain it from the `Generator` factories; remember to call `dispose()` after use when initialized explicitly.
 */
export class Beatmap extends BeatmapBase implements Disposable {
    /** Creates a new `Beatmap` client with the default runtime configuration. Remember to dispose it after use when initialized explicitly. */
    constructor();
    /** Creates a new `Beatmap` client bound to the given value model. Remember to dispose it after use when initialized explicitly. */
    constructor(value: BeatmapModel, configuration?: Configuration);
    /** Creates a new `Beatmap` client using the given generator options. Remember to dispose it after use when initialized explicitly. */
    constructor(options: GeneratorOptions);
    /** Creates a new `Beatmap` client. Remember to dispose it after use when initialized explicitly. */
    constructor(valueOrOptions?: BeatmapModel | GeneratorOptions, configuration?: Configuration) {
        const isOptions = (input: unknown): input is GeneratorOptions =>
            typeof input === 'object' &&
            input !== null &&
            ('configuration' in input || 'width' in input || 'height' in input || 'filesystem' in input);
        const options: GeneratorOptions = isOptions(valueOrOptions) ? valueOrOptions : {};
        const value = (isOptions(valueOrOptions) ? {} : (valueOrOptions ?? {})) as BeatmapModel;
        const resolved = configuration
            ? { configuration, dispose: () => {} }
            : resolveRuntimeConfiguration(options.configuration ?? undefined, options.width ?? 640, options.height ?? 480, options.filesystem);
        super(resolved.configuration, value);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Beatmap` instance.
     */
    static instanceOf(value: unknown): value is Beatmap {
        return value instanceof BeatmapBase;
    }

    static [Symbol.hasInstance](value: unknown): boolean {
        return value instanceof BeatmapBase;
    }

    protected createValueClient(tag: string, value: unknown): unknown {
        switch (tag) {
            case 'Beatmap':
                return new BeatmapImpl(this.configuration, value as never);
            case 'ControlPoint':
                return new ControlPointImpl(this.configuration, value as never);
            default:
                throw new Error(`Unknown runtime value client: ${tag}`);
        }
    }
}

/** Internal concrete `Beatmap` implementation returned by the runtime value factories. */
export class BeatmapImpl extends Beatmap {
    /** Creates the concrete `Beatmap` implementation sharing the parent runtime configuration. */
    constructor(configuration: Configuration, value: BeatmapModel) {
        super(value, configuration);
    }
}
