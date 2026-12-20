import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import type { SampleAPI } from '../../../../api/storyboard/SampleAPI';
import type { ExportSettings } from '../../../../models/io/ExportSettings';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { SampleInfo } from '../../../../models/storyboard/SampleInfo';
import { CreateSampleRequestToJSON } from '../../../../models/api/storyboard/CreateSampleRequest';
import { OkResultFromJSON } from '../../../../models/api/core/OkResult';
import { SampleConfigureRequestToJSON } from '../../../../models/api/storyboard/SampleConfigureRequest';
import { SampleExcludeRequestToJSON } from '../../../../models/api/storyboard/SampleExcludeRequest';
import { SampleHandleFromJSON } from '../../../../models/storyboard/SampleHandle';
import { SampleHandleRequestToJSON } from '../../../../models/api/storyboard/SampleHandleRequest';
import { SampleInfoFromJSON } from '../../../../models/storyboard/SampleInfo';
import { SampleWriteOsbRequestToJSON } from '../../../../models/api/storyboard/SampleWriteOsbRequest';
import { StringResultFromJSON } from '../../../../models/api/core/StringResult';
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
    async configure(options: SampleConfigureOptions): Promise<SampleInfo> {
        return this.api.configure({ layer: this.layer, sample: this.sample, ...options });
    }

    /**
     * Set the sample's static configuration (export flag and in/out points; a sample playing outside them is dropped from output) and return its information.
     *
     * Synchronous variant of `configure`.
     *
     * @returns The configured sample information
     */
    configureSync(options: SampleConfigureOptions): SampleInfo {
        return syncBridgeCall(this.configuration, 'Sample.configure', SampleConfigureRequestToJSON({ layer: this.layer, sample: this.sample, ...options }), SampleInfoFromJSON);
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The created sample handle
     */
    async create(path: string, time: number): Promise<SampleRuntime>;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The created sample handle
     */
    async create(path: string, time: number, volume: number | null): Promise<SampleRuntime>;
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
    async create(path: string, time: number, volume: number | null, layer: Layer | OsbLayer | string | null): Promise<SampleRuntime>;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The created sample handle
     */
    async create(options: CreateSampleOptions): Promise<SampleRuntime>;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The created sample handle
     */
    async create(...args: unknown[]): Promise<SampleRuntime> {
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
        const handle = await this.api.create((() => {
            const layerValue = (options as CreateSampleOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSampleOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<SampleAPI['create']>[0];
            }
            return options as unknown as Parameters<SampleAPI['create']>[0];
        })());
        return this.createSampleClient(handle.layer ?? this.layer, handle.sample ?? this.sample);
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * Synchronous variant of `create`.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The created sample handle
     */
    createSync(path: string, time: number): SampleRuntime;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * Synchronous variant of `create`.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The created sample handle
     */
    createSync(path: string, time: number, volume: number | null): SampleRuntime;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * Synchronous variant of `create`.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name.
     *
     * @returns The created sample handle
     */
    createSync(path: string, time: number, volume: number | null, layer: Layer | OsbLayer | string | null): SampleRuntime;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * Synchronous variant of `create`.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The created sample handle
     */
    createSync(options: CreateSampleOptions): SampleRuntime;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * Synchronous variant of `create`.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The created sample handle
     */
    createSync(...args: unknown[]): SampleRuntime {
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
        const handle = syncBridgeCall(this.configuration, 'Sample.create', CreateSampleRequestToJSON((() => {
            const layerValue = (options as CreateSampleOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSampleOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<SampleAPI['create']>[0];
            }
            return options as unknown as Parameters<SampleAPI['create']>[0];
        })()), SampleHandleFromJSON);
        return this.createSampleClient(handle.layer ?? this.layer, handle.sample ?? this.sample);
    }

    /**
     * Return a sample's path, time, volume and exclusion state.
     *
     * @returns The sample's state and identity
     */
    async info(): Promise<SampleInfo> {
        return this.api.info({ layer: this.layer, sample: this.sample });
    }

    /**
     * Return a sample's path, time, volume and exclusion state.
     *
     * Synchronous variant of `info`.
     *
     * @returns The sample's state and identity
     */
    infoSync(): SampleInfo {
        return syncBridgeCall(this.configuration, 'Sample.info', SampleHandleRequestToJSON({ layer: this.layer, sample: this.sample }), SampleInfoFromJSON);
    }

    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * @param exclude Whether the sample is excluded from output.
     *
     * @returns The sample excluded flag was updated
     */
    async setExclude(exclude: boolean): Promise<void>;
    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * @param options Set a sample's excluded flag.
     *
     * @returns The sample excluded flag was updated
     */
    async setExclude(options: SampleExcludeOptions): Promise<void>;
    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * @param options Set a sample's excluded flag.
     *
     * @returns The sample excluded flag was updated
     */
    async setExclude(...args: unknown[]): Promise<void> {
        const options: SampleExcludeOptions =
            args.length === 1 && isSampleExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as SampleExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        await this.api.setExclude({ layer: this.layer, sample: this.sample, ...options });
    }

    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * Synchronous variant of `setExclude`.
     *
     * @param exclude Whether the sample is excluded from output.
     *
     * @returns The sample excluded flag was updated
     */
    setExcludeSync(exclude: boolean): void;
    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * Synchronous variant of `setExclude`.
     *
     * @param options Set a sample's excluded flag.
     *
     * @returns The sample excluded flag was updated
     */
    setExcludeSync(options: SampleExcludeOptions): void;
    /**
     * Set whether a sample is excluded from storyboard output.
     *
     * Synchronous variant of `setExclude`.
     *
     * @param options Set a sample's excluded flag.
     *
     * @returns The sample excluded flag was updated
     */
    setExcludeSync(...args: unknown[]): void {
        const options: SampleExcludeOptions =
            args.length === 1 && isSampleExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as SampleExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Sample.setExclude', SampleExcludeRequestToJSON({ layer: this.layer, sample: this.sample, ...options }), OkResultFromJSON);
    }

    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @returns The sample's `.osb` line
     */
    async writeOsb(): Promise<string>;
    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns The sample's `.osb` line
     */
    async writeOsb(exportSettings: ExportSettings | null): Promise<string>;
    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @param options Write one sample to its `.osb` text line with writer settings.
     *
     * @returns The sample's `.osb` line
     */
    async writeOsb(options: SampleWriteOsbOptions): Promise<string>;
    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * @param options Write one sample to its `.osb` text line with writer settings.
     *
     * @returns The sample's `.osb` line
     */
    async writeOsb(...args: unknown[]): Promise<string> {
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
        return (await this.api.writeOsb({ layer: this.layer, sample: this.sample, ...options })).value;
    }

    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * Synchronous variant of `writeOsb`.
     *
     * @returns The sample's `.osb` line
     */
    writeOsbSync(): string;
    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * Synchronous variant of `writeOsb`.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns The sample's `.osb` line
     */
    writeOsbSync(exportSettings: ExportSettings | null): string;
    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * Synchronous variant of `writeOsb`.
     *
     * @param options Write one sample to its `.osb` text line with writer settings.
     *
     * @returns The sample's `.osb` line
     */
    writeOsbSync(options: SampleWriteOsbOptions): string;
    /**
     * Write a sample as its .osb line with optional export settings.
     *
     * Synchronous variant of `writeOsb`.
     *
     * @param options Write one sample to its `.osb` text line with writer settings.
     *
     * @returns The sample's `.osb` line
     */
    writeOsbSync(...args: unknown[]): string {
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
        return (syncBridgeCall(this.configuration, 'Sample.writeOsb', SampleWriteOsbRequestToJSON({ layer: this.layer, sample: this.sample, ...options }), StringResultFromJSON)).value;
    }
}
