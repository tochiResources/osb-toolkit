import type { Configuration } from '../../runtime';
import {
    registerClientLifecycle,
    resolveRuntimeConfiguration,
    type Disposable,
} from '../../bridge';
import { SampleAPI } from '../../api/SampleAPI';
import { Sample as SampleBase } from '../base/runtime/Sample';

/**
 * The osbClient `Sample` client.
 */
export class Sample extends SampleBase implements Disposable {
    /**
     * Creates a new `Sample` client.
     */
    constructor(configuration?: Configuration, layer = 0, sample = 0) {
        const resolved = resolveRuntimeConfiguration(configuration);
        super(resolved.configuration, new SampleAPI(resolved.configuration), layer, sample);
        registerClientLifecycle(this, resolved.dispose);
    }

    /**
     * Returns whether `value` is a `Sample` instance.
     */
    static instanceOf(value: unknown): value is Sample {
        return value instanceof Sample;
    }

    protected createSampleClient(layer: number, sample: number): Sample {
        return new Sample(this.configuration, layer, sample);
    }
}
