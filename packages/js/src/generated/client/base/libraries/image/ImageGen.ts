import type { Configuration } from '../../../../runtime';
import { ImageGenAPI } from '../../../../api/image/ImageGenAPI';
import type { AtlasResult } from '../../../../models/api/image/AtlasResult';
import type { ImageInfo } from '../../../../models/image/ImageInfo';
import type { RgbaColor } from '../../../../models/color/RgbaColor';
import type { Shape } from '../../../../models/image/Shape';
import type { AtlasOptions, RenderShapesOptions } from '../../../options';
import { isAtlasOptions, isRenderShapesOptions } from '../../../options';

/**
 * The stateless osbClient `ImageGen` base client.
 */
export abstract class ImageGen {
    /** The stateless native bridge configuration resolved by the `ImageGen` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `ImageGen` must be bound to a stateless native bridge.');
    }

    /** The generated `ImageGen` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `ImageGen` must be bound to a stateless native bridge.');
    }

    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param maxWidth The maximum atlas width in pixels.
     * @param output The atlas output path.
     * @param paths The frame image paths.
     *
     * @returns The packed atlas
     */
    static async packAtlas(maxWidth: number, output: string, paths: string[]): Promise<AtlasResult>;
    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param maxWidth The maximum atlas width in pixels.
     * @param output The atlas output path.
     * @param paths The frame image paths.
     * @param padding The padding between frames in pixels (default `0`).
     *
     * @returns The packed atlas
     */
    static async packAtlas(maxWidth: number, output: string, paths: string[], padding: number | null): Promise<AtlasResult>;
    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param options A sprite-atlas packing request.
     *
     * @returns The packed atlas
     */
    static async packAtlas(options: AtlasOptions): Promise<AtlasResult>;
    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param options A sprite-atlas packing request.
     *
     * @returns The packed atlas
     */
    static async packAtlas(optionsOrMaxWidth?: AtlasOptions | number, output?: string, paths?: string[], padding?: number | null): Promise<AtlasResult> {
        const options: AtlasOptions = isAtlasOptions(optionsOrMaxWidth)
            ? optionsOrMaxWidth
            : ({ maxWidth: optionsOrMaxWidth, output: output, paths: paths, padding: padding } as AtlasOptions);
        return new ImageGenAPI(this.configuration).packAtlas(options);
    }

    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     *
     * @returns The rendered image's metadata
     */
    static async renderShapes(width: number, height: number, shapes: Shape[], output: string): Promise<ImageInfo>;
    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     * @param background The background colour (default transparent).
     *
     * @returns The rendered image's metadata
     */
    static async renderShapes(width: number, height: number, shapes: Shape[], output: string, background: RgbaColor | null): Promise<ImageInfo>;
    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     * @param background The background colour (default transparent).
     * @param supersample Render at `n`x and downsample for anti-aliasing (default `1`).
     *
     * @returns The rendered image's metadata
     */
    static async renderShapes(width: number, height: number, shapes: Shape[], output: string, background: RgbaColor | null, supersample: number | null): Promise<ImageInfo>;
    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param options A shape-rendering request: a canvas, a background and a shape list.
     *
     * @returns The rendered image's metadata
     */
    static async renderShapes(options: RenderShapesOptions): Promise<ImageInfo>;
    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * @param options A shape-rendering request: a canvas, a background and a shape list.
     *
     * @returns The rendered image's metadata
     */
    static async renderShapes(optionsOrWidth?: RenderShapesOptions | number, height?: number, shapes?: Shape[], output?: string, background?: RgbaColor | null, supersample?: number | null): Promise<ImageInfo> {
        const options: RenderShapesOptions = isRenderShapesOptions(optionsOrWidth)
            ? optionsOrWidth
            : ({ width: optionsOrWidth, height: height, shapes: shapes, output: output, background: background, supersample: supersample } as RenderShapesOptions);
        return new ImageGenAPI(this.configuration).renderShapes(options);
    }
}
