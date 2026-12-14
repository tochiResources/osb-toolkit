import { SampleAPI } from '../../api/SampleAPI';
import type { CreateSampleOptions } from '../options';
import { isCreateSampleOptions } from '../options';

/**
 * The clean `Sample` client.
 */
export class Sample {
    constructor(private readonly api: SampleAPI) {}

    static instanceOf(value: unknown): value is Sample {
        return value instanceof Sample;
    }

    /**
     * Create a sound sample on a layer.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns Acknowledged
     */
    async create(path: string, time: number): Promise<void>;
    /**
     * Create a sound sample on a layer.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns Acknowledged
     */
    async create(path: string, time: number, volume: number | null): Promise<void>;
    /**
     * Create a sound sample on a layer.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @returns Acknowledged
     */
    async create(path: string, time: number, volume: number | null, layer: string | null): Promise<void>;
    /**
     * Create a sound sample on a layer.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns Acknowledged
     */
    async create(options: CreateSampleOptions): Promise<void>;
    async create(optionsOrPath?: CreateSampleOptions | string, time?: number, volume?: number | null, layer?: string | null): Promise<void> {
        const options: CreateSampleOptions = isCreateSampleOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, time: time, volume: volume, layer: layer } as CreateSampleOptions);
        await this.api.create(options);
    }
}
