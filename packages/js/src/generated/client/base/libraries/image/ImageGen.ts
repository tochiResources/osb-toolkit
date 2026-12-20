import type { Configuration } from '../../../../runtime';
import { ImageGenAPI } from '../../../../api/image/ImageGenAPI';
import { syncBridgeCall } from '../../../../bridge';
import type { AtlasResult } from '../../../../models/api/image/AtlasResult';
import type { ImageInfo } from '../../../../models/image/ImageInfo';
import type { RgbaColor } from '../../../../models/color/RgbaColor';
import type { Shape } from '../../../../models/image/Shape';
import { AtlasRequestToJSON } from '../../../../models/api/image/AtlasRequest';
import { AtlasResultFromJSON } from '../../../../models/api/image/AtlasResult';
import { ImageInfoFromJSON } from '../../../../models/image/ImageInfo';
import { RenderShapesRequestToJSON } from '../../../../models/api/image/RenderShapesRequest';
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
     * @param paths The frame image paths.
     * @param output The atlas output path.
     * @param maxWidth The maximum atlas width in pixels.
     *
     * @returns The packed atlas
     */
    static async packAtlas(paths: string[], output: string, maxWidth: number): Promise<AtlasResult>;
    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * @param paths The frame image paths.
     * @param output The atlas output path.
     * @param maxWidth The maximum atlas width in pixels.
     * @param options The remaining options (`padding`).
     *
     * @returns The packed atlas
     */
    static async packAtlas(paths: string[], output: string, maxWidth: number, options?: Omit<AtlasOptions, 'paths' | 'output' | 'maxWidth'>): Promise<AtlasResult>;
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
    static async packAtlas(...args: unknown[]): Promise<AtlasResult> {
        const options: AtlasOptions =
            args.length === 1 && isAtlasOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ paths: args[0], output: args[1], maxWidth: args[2] } as AtlasOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), paths: args[0], output: args[1], maxWidth: args[2] } as AtlasOptions)
            : (() => {
                  throw new TypeError(`packAtlas: unsupported arguments`);
              })();
        return new ImageGenAPI(this.configuration).packAtlas(options);
    }

    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * Synchronous variant of `packAtlas`.
     *
     * @param paths The frame image paths.
     * @param output The atlas output path.
     * @param maxWidth The maximum atlas width in pixels.
     *
     * @returns The packed atlas
     */
    static packAtlasSync(paths: string[], output: string, maxWidth: number): AtlasResult;
    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * Synchronous variant of `packAtlas`.
     *
     * @param paths The frame image paths.
     * @param output The atlas output path.
     * @param maxWidth The maximum atlas width in pixels.
     * @param options The remaining options (`padding`).
     *
     * @returns The packed atlas
     */
    static packAtlasSync(paths: string[], output: string, maxWidth: number, options?: Omit<AtlasOptions, 'paths' | 'output' | 'maxWidth'>): AtlasResult;
    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * Synchronous variant of `packAtlas`.
     *
     * @param options A sprite-atlas packing request.
     *
     * @returns The packed atlas
     */
    static packAtlasSync(options: AtlasOptions): AtlasResult;
    /**
     * Pack frame images into a sprite atlas and return its frames and output metadata.
     *
     * Synchronous variant of `packAtlas`.
     *
     * @param options A sprite-atlas packing request.
     *
     * @returns The packed atlas
     */
    static packAtlasSync(...args: unknown[]): AtlasResult {
        const options: AtlasOptions =
            args.length === 1 && isAtlasOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ paths: args[0], output: args[1], maxWidth: args[2] } as AtlasOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), paths: args[0], output: args[1], maxWidth: args[2] } as AtlasOptions)
            : (() => {
                  throw new TypeError(`packAtlas: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'ImageGen.packAtlas', AtlasRequestToJSON(options), AtlasResultFromJSON);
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
     * @param options The remaining options (`supersample`).
     *
     * @returns The rendered image's metadata
     */
    static async renderShapes(width: number, height: number, shapes: Shape[], output: string, background: RgbaColor | null, options?: Omit<RenderShapesOptions, 'width' | 'height' | 'shapes' | 'output' | 'background'>): Promise<ImageInfo>;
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
    static async renderShapes(...args: unknown[]): Promise<ImageInfo> {
        const options: RenderShapesOptions =
            args.length === 1 && isRenderShapesOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ width: args[0], height: args[1], shapes: args[2], output: args[3] } as RenderShapesOptions)
            : args.length === 5
            ? ({ width: args[0], height: args[1], shapes: args[2], output: args[3], background: args[4] } as RenderShapesOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), width: args[0], height: args[1], shapes: args[2], output: args[3], background: args[4] } as RenderShapesOptions)
            : (() => {
                  throw new TypeError(`renderShapes: unsupported arguments`);
              })();
        return new ImageGenAPI(this.configuration).renderShapes(options);
    }

    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * Synchronous variant of `renderShapes`.
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     *
     * @returns The rendered image's metadata
     */
    static renderShapesSync(width: number, height: number, shapes: Shape[], output: string): ImageInfo;
    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * Synchronous variant of `renderShapes`.
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     * @param background The background colour (default transparent).
     *
     * @returns The rendered image's metadata
     */
    static renderShapesSync(width: number, height: number, shapes: Shape[], output: string, background: RgbaColor | null): ImageInfo;
    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * Synchronous variant of `renderShapes`.
     *
     * @param width The canvas width in pixels.
     * @param height The canvas height in pixels.
     * @param shapes The shapes to draw, in order.
     * @param output The output file path (its extension selects the format).
     * @param background The background colour (default transparent).
     * @param options The remaining options (`supersample`).
     *
     * @returns The rendered image's metadata
     */
    static renderShapesSync(width: number, height: number, shapes: Shape[], output: string, background: RgbaColor | null, options?: Omit<RenderShapesOptions, 'width' | 'height' | 'shapes' | 'output' | 'background'>): ImageInfo;
    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * Synchronous variant of `renderShapes`.
     *
     * @param options A shape-rendering request: a canvas, a background and a shape list.
     *
     * @returns The rendered image's metadata
     */
    static renderShapesSync(options: RenderShapesOptions): ImageInfo;
    /**
     * Render vector shapes into an image and return its dimensions and metadata.
     *
     * Synchronous variant of `renderShapes`.
     *
     * @param options A shape-rendering request: a canvas, a background and a shape list.
     *
     * @returns The rendered image's metadata
     */
    static renderShapesSync(...args: unknown[]): ImageInfo {
        const options: RenderShapesOptions =
            args.length === 1 && isRenderShapesOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ width: args[0], height: args[1], shapes: args[2], output: args[3] } as RenderShapesOptions)
            : args.length === 5
            ? ({ width: args[0], height: args[1], shapes: args[2], output: args[3], background: args[4] } as RenderShapesOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), width: args[0], height: args[1], shapes: args[2], output: args[3], background: args[4] } as RenderShapesOptions)
            : (() => {
                  throw new TypeError(`renderShapes: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'ImageGen.renderShapes', RenderShapesRequestToJSON(options), ImageInfoFromJSON);
    }
}
