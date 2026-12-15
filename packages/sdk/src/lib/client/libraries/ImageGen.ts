import { ImageGenAPI } from '../../api/ImageGenAPI';
import type { AtlasResult } from '../../models/AtlasResult';
import type { ImageInfo } from '../../models/ImageInfo';
import type { RgbaColor } from '../../models/RgbaColor';
import type { Shape } from '../../models/Shape';
import type { AtlasOptions, RenderShapesOptions } from '../options';
import { isAtlasOptions, isRenderShapesOptions } from '../options';

/**
 * The osbClient `ImageGen` client.
 */
export class ImageGen {
    /**
     * Creates a new `ImageGen` client.
     */
    constructor(private readonly api: ImageGenAPI) {}

    /**
     * Returns whether `value` is a `ImageGen` instance.
     */
    static instanceOf(value: unknown): value is ImageGen {
        return value instanceof ImageGen;
    }

    /**
     * The packed atlas
     *
     * @param maxWidth The maximum atlas width in pixels.
     * @param output The atlas output path.
     * @param paths The frame image paths.
     *
     * @returns The packed atlas
     */
    async packAtlas(maxWidth: number, output: string, paths: string[]): Promise<AtlasResult>;
    /**
     * The packed atlas
     *
     * @param maxWidth The maximum atlas width in pixels.
     * @param output The atlas output path.
     * @param paths The frame image paths.
     * @param padding The padding between frames in pixels (default `0`).
     *
     * @returns The packed atlas
     */
    async packAtlas(maxWidth: number, output: string, paths: string[], padding: number | null): Promise<AtlasResult>;
    /**
     * The packed atlas
     *
     * @param options A sprite-atlas packing request.
     *
     * @returns The packed atlas
     */
    async packAtlas(options: AtlasOptions): Promise<AtlasResult>;
    /**
     * The packed atlas
     *
     * @param options A sprite-atlas packing request.
     *
     * @returns The packed atlas
     */
    async packAtlas(optionsOrMaxWidth?: AtlasOptions | number, output?: string, paths?: string[], padding?: number | null): Promise<AtlasResult> {
        const options: AtlasOptions = isAtlasOptions(optionsOrMaxWidth)
            ? optionsOrMaxWidth
            : ({ maxWidth: optionsOrMaxWidth, output: output, paths: paths, padding: padding } as AtlasOptions);
        return this.api.packAtlas(options);
    }

    /**
     * The rendered image's metadata
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     *
     * @returns The rendered image's metadata
     */
    async renderShapes(width: number, height: number, shapes: Shape[], output: string): Promise<ImageInfo>;
    /**
     * The rendered image's metadata
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     * @param background The `background` value.
     *
     * @returns The rendered image's metadata
     */
    async renderShapes(width: number, height: number, shapes: Shape[], output: string, background: RgbaColor | null): Promise<ImageInfo>;
    /**
     * The rendered image's metadata
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     * @param background The `background` value.
     * @param supersample Render at `n`x and downsample for anti-aliasing (default `1`).
     *
     * @returns The rendered image's metadata
     */
    async renderShapes(width: number, height: number, shapes: Shape[], output: string, background: RgbaColor | null, supersample: number | null): Promise<ImageInfo>;
    /**
     * The rendered image's metadata
     *
     * @param options A shape-rendering request: a canvas, a background and a shape list.
     *
     * @returns The rendered image's metadata
     */
    async renderShapes(options: RenderShapesOptions): Promise<ImageInfo>;
    /**
     * The rendered image's metadata
     *
     * @param options A shape-rendering request: a canvas, a background and a shape list.
     *
     * @returns The rendered image's metadata
     */
    async renderShapes(optionsOrWidth?: RenderShapesOptions | number, height?: number, shapes?: Shape[], output?: string, background?: RgbaColor | null, supersample?: number | null): Promise<ImageInfo> {
        const options: RenderShapesOptions = isRenderShapesOptions(optionsOrWidth)
            ? optionsOrWidth
            : ({ width: optionsOrWidth, height: height, shapes: shapes, output: output, background: background, supersample: supersample } as RenderShapesOptions);
        return this.api.renderShapes(options);
    }
}
