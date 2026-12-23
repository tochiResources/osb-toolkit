import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { SampleAPI } from '../../../../api/storyboard/SampleAPI';
import type { ExportSettings } from '../../../../models/io/ExportSettings';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { SampleInfo } from '../../../../models/storyboard/SampleInfo';
import type { Sample as SampleRuntime } from '../../../runtime/storyboard/Sample';
import type { CreateSampleOptions, SampleConfigureOptions, SampleExcludeOptions, SampleWriteOsbOptions } from '../../../options';
import { isCreateSampleOptions, isSampleExcludeOptions, isSampleWriteOsbOptions } from '../../../options';

/**
 * The abstract osbClient `Sample` base client.
 */
export abstract class Sample implements Disposable {
    /** Creates a new `Sample` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: SampleAPI,
        readonly layer: number,
        readonly sample: number
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates the public sample client for a layer/sample handle pair. */
    protected abstract createSampleClient(layer: number, sample: number): SampleRuntime;

    /**
     * Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information.
     *
     * @returns The configured sample information
     */
    configure(options: SampleConfigureOptions): SampleInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configure({ layer: this.layer, sample: this.sample, ...options }));
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The created sample handle
     */
    create(path: string, time: number): SampleRuntime;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The created sample handle
     */
    create(path: string, time: number, volume: number | null): SampleRuntime;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name.
     *
     * @returns The created sample handle
     */
    create(path: string, time: number, volume: number | null, layer: Layer | OsbLayer | string | null): SampleRuntime;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The created sample handle
     */
    create(options: CreateSampleOptions): SampleRuntime;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The created sample handle
     */
    create(...args: unknown[]): SampleRuntime {
        const options: CreateSampleOptions =
            args.length === 1 && isCreateSampleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], time: args[1] } as CreateSampleOptions)
            : args.length === 3
            ? ({ path: args[0], time: args[1], volume: args[2] } as CreateSampleOptions)
            : args.length === 4
            ? ({ path: args[0], time: args[1], volume: args[2], layer: args[3] } as CreateSampleOptions)
            : (() => {
                  throw new TypeError(`create: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.create((() => {
            const layerValue = (options as CreateSampleOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSampleOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<SampleAPI['create']>[0];
            }
            return options as unknown as Parameters<SampleAPI['create']>[0];
        })()));
        return this.createSampleClient(handle.layer ?? this.layer, handle.sample ?? this.sample);
    }

    /**
     * Return a sample's path, time, volume and exclusion state.
     *
     * @returns The sample's state and identity
     */
    info(): SampleInfo {
        return this.api.info({ layer: this.layer, sample: this.sample });
    }

    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * @param exclude Whether the sample is excluded from output.
     *
     * @returns The sample excluded flag was updated
     */
    setExclude(exclude: boolean): void;
    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * @param options Set a sample's excluded flag.
     *
     * @returns The sample excluded flag was updated
     */
    setExclude(options: SampleExcludeOptions): void;
    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * @param options Set a sample's excluded flag.
     *
     * @returns The sample excluded flag was updated
     */
    setExclude(...args: unknown[]): void {
        const options: SampleExcludeOptions =
            args.length === 1 && isSampleExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as SampleExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.setExclude({ layer: this.layer, sample: this.sample, ...options }));
    }

    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @returns The sample's `.osb` line
     */
    writeOsb(): string;
    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns The sample's `.osb` line
     */
    writeOsb(exportSettings: ExportSettings | null): string;
    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @param options Write one sample to its `.osb` text line with writer settings.
     *
     * @returns The sample's `.osb` line
     */
    writeOsb(options: SampleWriteOsbOptions): string;
    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @param options Write one sample to its `.osb` text line with writer settings.
     *
     * @returns The sample's `.osb` line
     */
    writeOsb(...args: unknown[]): string {
        const options: SampleWriteOsbOptions =
            args.length === 1 && isSampleWriteOsbOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SampleWriteOsbOptions)
            : args.length === 1
            ? ({ exportSettings: args[0] } as SampleWriteOsbOptions)
            : (() => {
                  throw new TypeError(`writeOsb: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.writeOsb({ layer: this.layer, sample: this.sample, ...options })).value;
    }
}
