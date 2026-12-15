import { SampleAPI } from '../../api/SampleAPI';
import type { ExportSettingsInput } from '../../models/ExportSettingsInput';
import type { SampleInfo } from '../../models/SampleInfo';
import type { CreateSampleOptions, SampleExcludeOptions, SampleWriteOsbOptions } from '../options';
import { isCreateSampleOptions, isSampleExcludeOptions, isSampleWriteOsbOptions } from '../options';

/**
 * The osbClient `Sample` client.
 */
export class Sample {
    /**
     * Creates a new `Sample` client.
     */
    constructor(
        private readonly api: SampleAPI,
        private readonly layer = 0,
        private readonly sample = 0
    ) {}

    /**
     * Returns whether `value` is a `Sample` instance.
     */
    static instanceOf(value: unknown): value is Sample {
        return value instanceof Sample;
    }

    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The created sample handle
     */
    async create(path: string, time: number): Promise<Sample>;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The created sample handle
     */
    async create(path: string, time: number, volume: number | null): Promise<Sample>;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @returns The created sample handle
     */
    async create(path: string, time: number, volume: number | null, layer: string | null): Promise<Sample>;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The created sample handle
     */
    async create(options: CreateSampleOptions): Promise<Sample>;
    /**
     * Create a sound sample on a target layer and return its handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The created sample handle
     */
    async create(optionsOrPath?: CreateSampleOptions | string, time?: number, volume?: number | null, layer?: string | null): Promise<Sample> {
        const options: CreateSampleOptions = isCreateSampleOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, time: time, volume: volume, layer: layer } as CreateSampleOptions);
        const handle = await this.api.create(options);
        return new Sample(this.api, handle.layer ?? this.layer, handle.sample ?? this.sample);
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
    async setExclude(optionsOrExclude?: SampleExcludeOptions | boolean): Promise<void> {
        const options: SampleExcludeOptions = isSampleExcludeOptions(optionsOrExclude)
            ? optionsOrExclude
            : ({ exclude: optionsOrExclude } as SampleExcludeOptions);
        await this.api.setExclude({ layer: this.layer, sample: this.sample, ...options });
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
    async writeOsb(exportSettings: ExportSettingsInput | null): Promise<string>;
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
    async writeOsb(optionsOrExportSettings?: SampleWriteOsbOptions | ExportSettingsInput | null): Promise<string> {
        const options: SampleWriteOsbOptions = isSampleWriteOsbOptions(optionsOrExportSettings)
            ? optionsOrExportSettings
            : ({ exportSettings: optionsOrExportSettings } as SampleWriteOsbOptions);
        return (await this.api.writeOsb({ layer: this.layer, sample: this.sample, ...options })).value;
    }
}
