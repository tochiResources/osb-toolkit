import type { Configuration } from '../../../../runtime';
import { ImageAPI } from '../../../../api/image/ImageAPI';
import type { ImageInfo } from '../../../../models/image/ImageInfo';
import type { ImageOptions } from '../../../../models/image/ImageOptions';
import type { ImageProcessOptions, PathOptions } from '../../../options';
import { isImageProcessOptions, isPathOptions } from '../../../options';

/**
 * The stateless osbClient `Image` base client.
 */
export abstract class Image {
    /** The stateless native bridge configuration resolved by the `Image` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Image` must be bound to a stateless native bridge.');
    }

    /** The generated `Image` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Image` must be bound to a stateless native bridge.');
    }

    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param path The input file path.
     *
     * @returns The image's metadata
     */
    static async info(path: string): Promise<ImageInfo>;
    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image's metadata
     */
    static async info(options: PathOptions): Promise<ImageInfo>;
    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image's metadata
     */
    static async info(optionsOrPath?: PathOptions | string): Promise<ImageInfo> {
        const options: PathOptions = isPathOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath } as PathOptions);
        return new ImageAPI(this.configuration).info(options);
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
    static async process(options: ImageOptions, output: string, path: string): Promise<ImageInfo>;
    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @returns The processed image's metadata
     */
    static async process(options: ImageProcessOptions): Promise<ImageInfo>;
    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @returns The processed image's metadata
     */
    static async process(optionsOrOptions?: ImageProcessOptions | ImageOptions, output?: string, path?: string): Promise<ImageInfo> {
        const options: ImageProcessOptions = isImageProcessOptions(optionsOrOptions)
            ? optionsOrOptions
            : ({ options: optionsOrOptions, output: output, path: path } as ImageProcessOptions);
        return new ImageAPI(this.configuration).process(options);
    }
}
