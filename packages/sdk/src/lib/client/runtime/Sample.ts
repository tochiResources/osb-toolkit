import { SampleAPI } from '../../api/SampleAPI';
import type { ExportSettingsInput } from '../../models/ExportSettingsInput';
import type { SampleInfo } from '../../models/SampleInfo';
import type { CreateSampleOptions, SampleExcludeOptions, SampleWriteOsbOptions } from '../options';
import { isCreateSampleOptions, isSampleExcludeOptions, isSampleWriteOsbOptions } from '../options';

/**
 * The clean `Sample` client.
 */
export class Sample {
    constructor(
        private readonly api: SampleAPI,
        private readonly layer = 0,
        private readonly sample = 0
    ) {}

    static instanceOf(value: unknown): value is Sample {
        return value instanceof Sample;
    }

    /**
     * Create a sound sample on a layer.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle
     */
    async create(path: string, time: number): Promise<Sample>;
    /**
     * Create a sound sample on a layer.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The new sample handle
     */
    async create(path: string, time: number, volume: number | null): Promise<Sample>;
    /**
     * Create a sound sample on a layer.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @returns The new sample handle
     */
    async create(path: string, time: number, volume: number | null, layer: string | null): Promise<Sample>;
    /**
     * Create a sound sample on a layer.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle
     */
    async create(options: CreateSampleOptions): Promise<Sample>;
    async create(optionsOrPath?: CreateSampleOptions | string, time?: number, volume?: number | null, layer?: string | null): Promise<Sample> {
        const options: CreateSampleOptions = isCreateSampleOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, time: time, volume: volume, layer: layer } as CreateSampleOptions);
        const handle = await this.api.create(options);
        return new Sample(this.api, handle.layer ?? this.layer, handle.sample ?? this.sample);
    }

    /**
     * A sound-sample handle pair.
     *
     * @returns The sample's state and identity
     */
    async info(): Promise<SampleInfo> {
        return this.api.info({ layer: this.layer, sample: this.sample });
    }

    /**
     * Set a sample's excluded flag.
     *
     * @param exclude Whether the sample is excluded from output.
     *
     * @returns Acknowledged
     */
    async setExclude(exclude: boolean): Promise<void>;
    /**
     * Set a sample's excluded flag.
     *
     * @param options Set a sample's excluded flag.
     *
     * @returns Acknowledged
     */
    async setExclude(options: SampleExcludeOptions): Promise<void>;
    async setExclude(optionsOrExclude?: SampleExcludeOptions | boolean): Promise<void> {
        const options: SampleExcludeOptions = isSampleExcludeOptions(optionsOrExclude)
            ? optionsOrExclude
            : ({ exclude: optionsOrExclude } as SampleExcludeOptions);
        await this.api.setExclude({ layer: this.layer, sample: this.sample, ...options });
    }

    /**
     * Write one sample to its `.osb` text line with writer settings.
     *
     * @returns The sample's `.osb` line
     */
    async writeOsb(): Promise<string>;
    /**
     * Write one sample to its `.osb` text line with writer settings.
     *
     * @param _export Optional writer/export settings.
     *
     * @returns The sample's `.osb` line
     */
    async writeOsb(_export: ExportSettingsInput | null): Promise<string>;
    /**
     * Write one sample to its `.osb` text line with writer settings.
     *
     * @param options Write one sample to its `.osb` text line with writer settings.
     *
     * @returns The sample's `.osb` line
     */
    async writeOsb(options: SampleWriteOsbOptions): Promise<string>;
    async writeOsb(optionsOrExport?: SampleWriteOsbOptions | ExportSettingsInput | null): Promise<string> {
        const options: SampleWriteOsbOptions = isSampleWriteOsbOptions(optionsOrExport)
            ? optionsOrExport
            : ({ export: optionsOrExport } as SampleWriteOsbOptions);
        return (await this.api.writeOsb({ layer: this.layer, sample: this.sample, ...options })).value;
    }
}
