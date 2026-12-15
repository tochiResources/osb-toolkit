import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { ImageAPI } from '../../../api/ImageAPI';
import type { ImageInfo } from '../../../models/ImageInfo';
import type { ImageOptions } from '../../../models/ImageOptions';
import type { ImageProcessOptions, PathOptions } from '../../options';
import { isImageProcessOptions, isPathOptions } from '../../options';

/**
 * The abstract osbClient `Image` base client.
 */
export abstract class Image implements Disposable {
    /** Creates a new `Image` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: ImageAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param path The input file path.
     *
     * @returns The image's metadata
     */
    async info(path: string): Promise<ImageInfo>;
    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image's metadata
     */
    async info(options: PathOptions): Promise<ImageInfo>;
    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image's metadata
     */
    async info(optionsOrPath?: PathOptions | string): Promise<ImageInfo> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return this.api.info(options);
    }

    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options The processing options.
     * @param output The output file path (its extension selects the format).
     * @param path The input file path.
     *
     * @returns The processed image's metadata
     */
    async process(options: ImageOptions, output: string, path: string): Promise<ImageInfo>;
    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @returns The processed image's metadata
     */
    async process(options: ImageProcessOptions): Promise<ImageInfo>;
    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @returns The processed image's metadata
     */
    async process(optionsOrOptions?: ImageProcessOptions | ImageOptions, output?: string, path?: string): Promise<ImageInfo> {
        const options: ImageProcessOptions = isImageProcessOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, output: output, path: path } as ImageProcessOptions);
        return this.api.process(options);
    }
}
