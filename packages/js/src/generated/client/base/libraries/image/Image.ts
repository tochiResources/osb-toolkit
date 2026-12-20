import type { Configuration } from '../../../../runtime';
import { ImageAPI } from '../../../../api/image/ImageAPI';
import { syncBridgeCall } from '../../../../bridge';
import type { ImageBevel } from '../../../../models/image/ImageBevel';
import type { ImageColor } from '../../../../models/image/ImageColor';
import type { ImageDropShadow } from '../../../../models/image/ImageDropShadow';
import type { ImageGlow } from '../../../../models/image/ImageGlow';
import type { ImageGradientMap } from '../../../../models/image/ImageGradientMap';
import type { ImageInfo } from '../../../../models/image/ImageInfo';
import type { ImageOptions } from '../../../../models/image/ImageOptions';
import type { ImageOutline } from '../../../../models/image/ImageOutline';
import type { ImagePattern } from '../../../../models/image/ImagePattern';
import type { ImagePatternKind } from '../../../../models/image/ImagePatternKind';
import { ImageAdjustRequestToJSON } from '../../../../models/api/image/ImageAdjustRequest';
import { ImageBevelFromJSON } from '../../../../models/image/ImageBevel';
import { ImageBevelCreateRequestToJSON } from '../../../../models/api/image/ImageBevelCreateRequest';
import { ImageBevelRequestToJSON } from '../../../../models/api/image/ImageBevelRequest';
import { ImageColorFromJSON } from '../../../../models/image/ImageColor';
import { ImageColorCreateRequestToJSON } from '../../../../models/api/image/ImageColorCreateRequest';
import { ImageDropShadowFromJSON } from '../../../../models/image/ImageDropShadow';
import { ImageDropShadowCreateRequestToJSON } from '../../../../models/api/image/ImageDropShadowCreateRequest';
import { ImageDropShadowRequestToJSON } from '../../../../models/api/image/ImageDropShadowRequest';
import { ImageFilterRequestToJSON } from '../../../../models/api/image/ImageFilterRequest';
import { ImageGlowFromJSON } from '../../../../models/image/ImageGlow';
import { ImageGlowCreateRequestToJSON } from '../../../../models/api/image/ImageGlowCreateRequest';
import { ImageGlowRequestToJSON } from '../../../../models/api/image/ImageGlowRequest';
import { ImageGradientMapFromJSON } from '../../../../models/image/ImageGradientMap';
import { ImageGradientMapCreateRequestToJSON } from '../../../../models/api/image/ImageGradientMapCreateRequest';
import { ImageGradientMapRequestToJSON } from '../../../../models/api/image/ImageGradientMapRequest';
import { ImageInfoFromJSON } from '../../../../models/image/ImageInfo';
import { ImageOutlineFromJSON } from '../../../../models/image/ImageOutline';
import { ImageOutlineCreateRequestToJSON } from '../../../../models/api/image/ImageOutlineCreateRequest';
import { ImageOutlineRequestToJSON } from '../../../../models/api/image/ImageOutlineRequest';
import { ImagePatternFromJSON } from '../../../../models/image/ImagePattern';
import { ImagePatternCreateRequestToJSON } from '../../../../models/api/image/ImagePatternCreateRequest';
import { ImagePatternRequestToJSON } from '../../../../models/api/image/ImagePatternRequest';
import { ImageProcessRequestToJSON } from '../../../../models/api/image/ImageProcessRequest';
import { ImageResizeRequestToJSON } from '../../../../models/api/image/ImageResizeRequest';
import { PathRequestToJSON } from '../../../../models/api/curve/PathRequest';
import type { ImageAdjustOptions, ImageBevelCreateOptions, ImageBevelOptions, ImageColorCreateOptions, ImageDropShadowCreateOptions, ImageDropShadowOptions, ImageFilterOptions, ImageGlowCreateOptions, ImageGlowOptions, ImageGradientMapCreateOptions, ImageGradientMapOptions, ImageOutlineCreateOptions, ImageOutlineOptions, ImagePatternCreateOptions, ImagePatternOptions, ImageProcessOptions, ImageResizeOptions, PathOptions } from '../../../options';
import { isImageAdjustOptions, isImageBevelCreateOptions, isImageBevelOptions, isImageColorCreateOptions, isImageDropShadowCreateOptions, isImageDropShadowOptions, isImageFilterOptions, isImageGlowCreateOptions, isImageGlowOptions, isImageGradientMapCreateOptions, isImageGradientMapOptions, isImageOutlineCreateOptions, isImageOutlineOptions, isImagePatternCreateOptions, isImagePatternOptions, isImageProcessOptions, isImageResizeOptions, isPathOptions } from '../../../options';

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
     * Bevel an image's alpha edges and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param strength The bevel strength in `0..=255`.
     * @param highlight The highlight colour (lit from the top-left).
     * @param shadow The shadow colour (away from the light).
     *
     * @returns The written image's metadata
     */
    static async bevel(path: string, output: string, strength: number, highlight: ImageColor, shadow: ImageColor): Promise<ImageInfo>;
    /**
     * Bevel an image's alpha edges and write the result.
     *
     * @param options A request to bevel an image's alpha edges.
     *
     * @returns The written image's metadata
     */
    static async bevel(options: ImageBevelOptions): Promise<ImageInfo>;
    /**
     * Bevel an image's alpha edges and write the result.
     *
     * @param options A request to bevel an image's alpha edges.
     *
     * @returns The written image's metadata
     */
    static async bevel(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageBevelOptions =
            args.length === 1 && isImageBevelOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ path: args[0], output: args[1], strength: args[2], highlight: args[3], shadow: args[4] } as ImageBevelOptions)
            : (() => {
                  throw new TypeError(`bevel: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).bevel(options);
    }

    /**
     * Bevel an image's alpha edges and write the result.
     *
     * Synchronous variant of `bevel`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param strength The bevel strength in `0..=255`.
     * @param highlight The highlight colour (lit from the top-left).
     * @param shadow The shadow colour (away from the light).
     *
     * @returns The written image's metadata
     */
    static bevelSync(path: string, output: string, strength: number, highlight: ImageColor, shadow: ImageColor): ImageInfo;
    /**
     * Bevel an image's alpha edges and write the result.
     *
     * Synchronous variant of `bevel`.
     *
     * @param options A request to bevel an image's alpha edges.
     *
     * @returns The written image's metadata
     */
    static bevelSync(options: ImageBevelOptions): ImageInfo;
    /**
     * Bevel an image's alpha edges and write the result.
     *
     * Synchronous variant of `bevel`.
     *
     * @param options A request to bevel an image's alpha edges.
     *
     * @returns The written image's metadata
     */
    static bevelSync(...args: unknown[]): ImageInfo {
        const options: ImageBevelOptions =
            args.length === 1 && isImageBevelOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ path: args[0], output: args[1], strength: args[2], highlight: args[3], shadow: args[4] } as ImageBevelOptions)
            : (() => {
                  throw new TypeError(`bevel: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.bevel', ImageBevelRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static async blur(path: string, output: string, amount: number): Promise<ImageInfo>;
    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async blur(options: ImageAdjustOptions): Promise<ImageInfo>;
    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async blur(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`blur: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).blur(options);
    }

    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * Synchronous variant of `blur`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static blurSync(path: string, output: string, amount: number): ImageInfo;
    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * Synchronous variant of `blur`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static blurSync(options: ImageAdjustOptions): ImageInfo;
    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * Synchronous variant of `blur`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static blurSync(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`blur: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.blur', ImageAdjustRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static async brightness(path: string, output: string, amount: number): Promise<ImageInfo>;
    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async brightness(options: ImageAdjustOptions): Promise<ImageInfo>;
    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async brightness(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`brightness: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).brightness(options);
    }

    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * Synchronous variant of `brightness`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static brightnessSync(path: string, output: string, amount: number): ImageInfo;
    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * Synchronous variant of `brightness`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static brightnessSync(options: ImageAdjustOptions): ImageInfo;
    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * Synchronous variant of `brightness`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static brightnessSync(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`brightness: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.brightness', ImageAdjustRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static async contrast(path: string, output: string, amount: number): Promise<ImageInfo>;
    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async contrast(options: ImageAdjustOptions): Promise<ImageInfo>;
    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async contrast(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`contrast: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).contrast(options);
    }

    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * Synchronous variant of `contrast`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static contrastSync(path: string, output: string, amount: number): ImageInfo;
    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * Synchronous variant of `contrast`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static contrastSync(options: ImageAdjustOptions): ImageInfo;
    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * Synchronous variant of `contrast`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static contrastSync(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`contrast: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.contrast', ImageAdjustRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Create a reusable bevel effect.
     *
     * @param strength The bevel strength in `0..=255`.
     * @param highlight The highlight colour (lit from the top-left).
     * @param shadow The shadow colour (away from the light).
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createBevel(strength: number, highlight: ImageColor, shadow: ImageColor): Promise<ImageBevel>;
    /**
     * Create a reusable bevel effect.
     *
     * @param options A request to create a bevel effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createBevel(options: ImageBevelCreateOptions): Promise<ImageBevel>;
    /**
     * Create a reusable bevel effect.
     *
     * @param options A request to create a bevel effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createBevel(...args: unknown[]): Promise<ImageBevel> {
        const options: ImageBevelCreateOptions =
            args.length === 1 && isImageBevelCreateOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ strength: args[0], highlight: args[1], shadow: args[2] } as ImageBevelCreateOptions)
            : (() => {
                  throw new TypeError(`createBevel: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).createBevel(options);
    }

    /**
     * Create a reusable bevel effect.
     *
     * Synchronous variant of `createBevel`.
     *
     * @param strength The bevel strength in `0..=255`.
     * @param highlight The highlight colour (lit from the top-left).
     * @param shadow The shadow colour (away from the light).
     *
     * @returns The effect value, reusable in image and text options
     */
    static createBevelSync(strength: number, highlight: ImageColor, shadow: ImageColor): ImageBevel;
    /**
     * Create a reusable bevel effect.
     *
     * Synchronous variant of `createBevel`.
     *
     * @param options A request to create a bevel effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createBevelSync(options: ImageBevelCreateOptions): ImageBevel;
    /**
     * Create a reusable bevel effect.
     *
     * Synchronous variant of `createBevel`.
     *
     * @param options A request to create a bevel effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createBevelSync(...args: unknown[]): ImageBevel {
        const options: ImageBevelCreateOptions =
            args.length === 1 && isImageBevelCreateOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ strength: args[0], highlight: args[1], shadow: args[2] } as ImageBevelCreateOptions)
            : (() => {
                  throw new TypeError(`createBevel: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.createBevel', ImageBevelCreateRequestToJSON(options), ImageBevelFromJSON);
    }

    /**
     * Create an 8-bit RGBA image color.
     *
     * @param r The red channel.
     * @param g The green channel.
     * @param b The blue channel.
     * @param a The alpha channel.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createColor(r: number, g: number, b: number, a: number): Promise<ImageColor>;
    /**
     * Create an 8-bit RGBA image color.
     *
     * @param options A request to create an 8-bit RGBA image color.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createColor(options: ImageColorCreateOptions): Promise<ImageColor>;
    /**
     * Create an 8-bit RGBA image color.
     *
     * @param options A request to create an 8-bit RGBA image color.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createColor(...args: unknown[]): Promise<ImageColor> {
        const options: ImageColorCreateOptions =
            args.length === 1 && isImageColorCreateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ r: args[0], g: args[1], b: args[2], a: args[3] } as ImageColorCreateOptions)
            : (() => {
                  throw new TypeError(`createColor: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).createColor(options);
    }

    /**
     * Create an 8-bit RGBA image color.
     *
     * Synchronous variant of `createColor`.
     *
     * @param r The red channel.
     * @param g The green channel.
     * @param b The blue channel.
     * @param a The alpha channel.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createColorSync(r: number, g: number, b: number, a: number): ImageColor;
    /**
     * Create an 8-bit RGBA image color.
     *
     * Synchronous variant of `createColor`.
     *
     * @param options A request to create an 8-bit RGBA image color.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createColorSync(options: ImageColorCreateOptions): ImageColor;
    /**
     * Create an 8-bit RGBA image color.
     *
     * Synchronous variant of `createColor`.
     *
     * @param options A request to create an 8-bit RGBA image color.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createColorSync(...args: unknown[]): ImageColor {
        const options: ImageColorCreateOptions =
            args.length === 1 && isImageColorCreateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ r: args[0], g: args[1], b: args[2], a: args[3] } as ImageColorCreateOptions)
            : (() => {
                  throw new TypeError(`createColor: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.createColor', ImageColorCreateRequestToJSON(options), ImageColorFromJSON);
    }

    /**
     * Create a reusable drop-shadow effect.
     *
     * @param offsetX The horizontal offset in pixels.
     * @param offsetY The vertical offset in pixels.
     * @param blur The Gaussian blur radius.
     * @param color The shadow colour.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createDropShadow(offsetX: number, offsetY: number, blur: number, color: ImageColor): Promise<ImageDropShadow>;
    /**
     * Create a reusable drop-shadow effect.
     *
     * @param options A request to create a drop-shadow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createDropShadow(options: ImageDropShadowCreateOptions): Promise<ImageDropShadow>;
    /**
     * Create a reusable drop-shadow effect.
     *
     * @param options A request to create a drop-shadow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createDropShadow(...args: unknown[]): Promise<ImageDropShadow> {
        const options: ImageDropShadowCreateOptions =
            args.length === 1 && isImageDropShadowCreateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ offsetX: args[0], offsetY: args[1], blur: args[2], color: args[3] } as ImageDropShadowCreateOptions)
            : (() => {
                  throw new TypeError(`createDropShadow: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).createDropShadow(options);
    }

    /**
     * Create a reusable drop-shadow effect.
     *
     * Synchronous variant of `createDropShadow`.
     *
     * @param offsetX The horizontal offset in pixels.
     * @param offsetY The vertical offset in pixels.
     * @param blur The Gaussian blur radius.
     * @param color The shadow colour.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createDropShadowSync(offsetX: number, offsetY: number, blur: number, color: ImageColor): ImageDropShadow;
    /**
     * Create a reusable drop-shadow effect.
     *
     * Synchronous variant of `createDropShadow`.
     *
     * @param options A request to create a drop-shadow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createDropShadowSync(options: ImageDropShadowCreateOptions): ImageDropShadow;
    /**
     * Create a reusable drop-shadow effect.
     *
     * Synchronous variant of `createDropShadow`.
     *
     * @param options A request to create a drop-shadow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createDropShadowSync(...args: unknown[]): ImageDropShadow {
        const options: ImageDropShadowCreateOptions =
            args.length === 1 && isImageDropShadowCreateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ offsetX: args[0], offsetY: args[1], blur: args[2], color: args[3] } as ImageDropShadowCreateOptions)
            : (() => {
                  throw new TypeError(`createDropShadow: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.createDropShadow', ImageDropShadowCreateRequestToJSON(options), ImageDropShadowFromJSON);
    }

    /**
     * Create a reusable glow effect.
     *
     * @param radius The Gaussian blur radius.
     * @param color The glow colour.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createGlow(radius: number, color: ImageColor): Promise<ImageGlow>;
    /**
     * Create a reusable glow effect.
     *
     * @param options A request to create a glow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createGlow(options: ImageGlowCreateOptions): Promise<ImageGlow>;
    /**
     * Create a reusable glow effect.
     *
     * @param options A request to create a glow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createGlow(...args: unknown[]): Promise<ImageGlow> {
        const options: ImageGlowCreateOptions =
            args.length === 1 && isImageGlowCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ radius: args[0], color: args[1] } as ImageGlowCreateOptions)
            : (() => {
                  throw new TypeError(`createGlow: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).createGlow(options);
    }

    /**
     * Create a reusable glow effect.
     *
     * Synchronous variant of `createGlow`.
     *
     * @param radius The Gaussian blur radius.
     * @param color The glow colour.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGlowSync(radius: number, color: ImageColor): ImageGlow;
    /**
     * Create a reusable glow effect.
     *
     * Synchronous variant of `createGlow`.
     *
     * @param options A request to create a glow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGlowSync(options: ImageGlowCreateOptions): ImageGlow;
    /**
     * Create a reusable glow effect.
     *
     * Synchronous variant of `createGlow`.
     *
     * @param options A request to create a glow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGlowSync(...args: unknown[]): ImageGlow {
        const options: ImageGlowCreateOptions =
            args.length === 1 && isImageGlowCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ radius: args[0], color: args[1] } as ImageGlowCreateOptions)
            : (() => {
                  throw new TypeError(`createGlow: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.createGlow', ImageGlowCreateRequestToJSON(options), ImageGlowFromJSON);
    }

    /**
     * Create a reusable gradient-map effect.
     *
     * @param black The colour mapped to black.
     * @param white The colour mapped to white.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createGradientMap(black: ImageColor, white: ImageColor): Promise<ImageGradientMap>;
    /**
     * Create a reusable gradient-map effect.
     *
     * @param options A request to create a gradient-map effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createGradientMap(options: ImageGradientMapCreateOptions): Promise<ImageGradientMap>;
    /**
     * Create a reusable gradient-map effect.
     *
     * @param options A request to create a gradient-map effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createGradientMap(...args: unknown[]): Promise<ImageGradientMap> {
        const options: ImageGradientMapCreateOptions =
            args.length === 1 && isImageGradientMapCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ black: args[0], white: args[1] } as ImageGradientMapCreateOptions)
            : (() => {
                  throw new TypeError(`createGradientMap: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).createGradientMap(options);
    }

    /**
     * Create a reusable gradient-map effect.
     *
     * Synchronous variant of `createGradientMap`.
     *
     * @param black The colour mapped to black.
     * @param white The colour mapped to white.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGradientMapSync(black: ImageColor, white: ImageColor): ImageGradientMap;
    /**
     * Create a reusable gradient-map effect.
     *
     * Synchronous variant of `createGradientMap`.
     *
     * @param options A request to create a gradient-map effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGradientMapSync(options: ImageGradientMapCreateOptions): ImageGradientMap;
    /**
     * Create a reusable gradient-map effect.
     *
     * Synchronous variant of `createGradientMap`.
     *
     * @param options A request to create a gradient-map effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGradientMapSync(...args: unknown[]): ImageGradientMap {
        const options: ImageGradientMapCreateOptions =
            args.length === 1 && isImageGradientMapCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ black: args[0], white: args[1] } as ImageGradientMapCreateOptions)
            : (() => {
                  throw new TypeError(`createGradientMap: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.createGradientMap', ImageGradientMapCreateRequestToJSON(options), ImageGradientMapFromJSON);
    }

    /**
     * Create a reusable outline effect.
     *
     * @param width The outline width in pixels.
     * @param color The outline colour.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createOutline(width: number, color: ImageColor): Promise<ImageOutline>;
    /**
     * Create a reusable outline effect.
     *
     * @param options A request to create an outline effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createOutline(options: ImageOutlineCreateOptions): Promise<ImageOutline>;
    /**
     * Create a reusable outline effect.
     *
     * @param options A request to create an outline effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createOutline(...args: unknown[]): Promise<ImageOutline> {
        const options: ImageOutlineCreateOptions =
            args.length === 1 && isImageOutlineCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ width: args[0], color: args[1] } as ImageOutlineCreateOptions)
            : (() => {
                  throw new TypeError(`createOutline: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).createOutline(options);
    }

    /**
     * Create a reusable outline effect.
     *
     * Synchronous variant of `createOutline`.
     *
     * @param width The outline width in pixels.
     * @param color The outline colour.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createOutlineSync(width: number, color: ImageColor): ImageOutline;
    /**
     * Create a reusable outline effect.
     *
     * Synchronous variant of `createOutline`.
     *
     * @param options A request to create an outline effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createOutlineSync(options: ImageOutlineCreateOptions): ImageOutline;
    /**
     * Create a reusable outline effect.
     *
     * Synchronous variant of `createOutline`.
     *
     * @param options A request to create an outline effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createOutlineSync(...args: unknown[]): ImageOutline {
        const options: ImageOutlineCreateOptions =
            args.length === 1 && isImageOutlineCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ width: args[0], color: args[1] } as ImageOutlineCreateOptions)
            : (() => {
                  throw new TypeError(`createOutline: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.createOutline', ImageOutlineCreateRequestToJSON(options), ImageOutlineFromJSON);
    }

    /**
     * Create a reusable pattern effect.
     *
     * @param kind The pattern kind.
     * @param size The cell size in pixels.
     * @param color The pattern colour.
     * @param opacity The pattern opacity in `0.0..=1.0`.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createPattern(kind: ImagePatternKind, size: number, color: ImageColor, opacity: number): Promise<ImagePattern>;
    /**
     * Create a reusable pattern effect.
     *
     * @param options A request to create a pattern effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createPattern(options: ImagePatternCreateOptions): Promise<ImagePattern>;
    /**
     * Create a reusable pattern effect.
     *
     * @param options A request to create a pattern effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static async createPattern(...args: unknown[]): Promise<ImagePattern> {
        const options: ImagePatternCreateOptions =
            args.length === 1 && isImagePatternCreateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ kind: args[0], size: args[1], color: args[2], opacity: args[3] } as ImagePatternCreateOptions)
            : (() => {
                  throw new TypeError(`createPattern: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).createPattern(options);
    }

    /**
     * Create a reusable pattern effect.
     *
     * Synchronous variant of `createPattern`.
     *
     * @param kind The pattern kind.
     * @param size The cell size in pixels.
     * @param color The pattern colour.
     * @param opacity The pattern opacity in `0.0..=1.0`.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createPatternSync(kind: ImagePatternKind, size: number, color: ImageColor, opacity: number): ImagePattern;
    /**
     * Create a reusable pattern effect.
     *
     * Synchronous variant of `createPattern`.
     *
     * @param options A request to create a pattern effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createPatternSync(options: ImagePatternCreateOptions): ImagePattern;
    /**
     * Create a reusable pattern effect.
     *
     * Synchronous variant of `createPattern`.
     *
     * @param options A request to create a pattern effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createPatternSync(...args: unknown[]): ImagePattern {
        const options: ImagePatternCreateOptions =
            args.length === 1 && isImagePatternCreateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ kind: args[0], size: args[1], color: args[2], opacity: args[3] } as ImagePatternCreateOptions)
            : (() => {
                  throw new TypeError(`createPattern: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.createPattern', ImagePatternCreateRequestToJSON(options), ImagePatternFromJSON);
    }

    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param offsetX The horizontal offset in pixels.
     * @param offsetY The vertical offset in pixels.
     * @param blur The Gaussian blur radius.
     * @param color The shadow colour.
     *
     * @returns The written image's metadata
     */
    static async dropShadow(path: string, output: string, offsetX: number, offsetY: number, blur: number, color: ImageColor): Promise<ImageInfo>;
    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * @param options A request to draw a drop shadow behind an image.
     *
     * @returns The written image's metadata
     */
    static async dropShadow(options: ImageDropShadowOptions): Promise<ImageInfo>;
    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * @param options A request to draw a drop shadow behind an image.
     *
     * @returns The written image's metadata
     */
    static async dropShadow(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageDropShadowOptions =
            args.length === 1 && isImageDropShadowOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ path: args[0], output: args[1], offsetX: args[2], offsetY: args[3], blur: args[4], color: args[5] } as ImageDropShadowOptions)
            : (() => {
                  throw new TypeError(`dropShadow: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).dropShadow(options);
    }

    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * Synchronous variant of `dropShadow`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param offsetX The horizontal offset in pixels.
     * @param offsetY The vertical offset in pixels.
     * @param blur The Gaussian blur radius.
     * @param color The shadow colour.
     *
     * @returns The written image's metadata
     */
    static dropShadowSync(path: string, output: string, offsetX: number, offsetY: number, blur: number, color: ImageColor): ImageInfo;
    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * Synchronous variant of `dropShadow`.
     *
     * @param options A request to draw a drop shadow behind an image.
     *
     * @returns The written image's metadata
     */
    static dropShadowSync(options: ImageDropShadowOptions): ImageInfo;
    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * Synchronous variant of `dropShadow`.
     *
     * @param options A request to draw a drop shadow behind an image.
     *
     * @returns The written image's metadata
     */
    static dropShadowSync(...args: unknown[]): ImageInfo {
        const options: ImageDropShadowOptions =
            args.length === 1 && isImageDropShadowOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ path: args[0], output: args[1], offsetX: args[2], offsetY: args[3], blur: args[4], color: args[5] } as ImageDropShadowOptions)
            : (() => {
                  throw new TypeError(`dropShadow: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.dropShadow', ImageDropShadowRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Draw a glow behind an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param radius The Gaussian blur radius.
     * @param color The glow colour.
     *
     * @returns The written image's metadata
     */
    static async glow(path: string, output: string, radius: number, color: ImageColor): Promise<ImageInfo>;
    /**
     * Draw a glow behind an image and write the result.
     *
     * @param options A request to draw a glow behind an image.
     *
     * @returns The written image's metadata
     */
    static async glow(options: ImageGlowOptions): Promise<ImageInfo>;
    /**
     * Draw a glow behind an image and write the result.
     *
     * @param options A request to draw a glow behind an image.
     *
     * @returns The written image's metadata
     */
    static async glow(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageGlowOptions =
            args.length === 1 && isImageGlowOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ path: args[0], output: args[1], radius: args[2], color: args[3] } as ImageGlowOptions)
            : (() => {
                  throw new TypeError(`glow: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).glow(options);
    }

    /**
     * Draw a glow behind an image and write the result.
     *
     * Synchronous variant of `glow`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param radius The Gaussian blur radius.
     * @param color The glow colour.
     *
     * @returns The written image's metadata
     */
    static glowSync(path: string, output: string, radius: number, color: ImageColor): ImageInfo;
    /**
     * Draw a glow behind an image and write the result.
     *
     * Synchronous variant of `glow`.
     *
     * @param options A request to draw a glow behind an image.
     *
     * @returns The written image's metadata
     */
    static glowSync(options: ImageGlowOptions): ImageInfo;
    /**
     * Draw a glow behind an image and write the result.
     *
     * Synchronous variant of `glow`.
     *
     * @param options A request to draw a glow behind an image.
     *
     * @returns The written image's metadata
     */
    static glowSync(...args: unknown[]): ImageInfo {
        const options: ImageGlowOptions =
            args.length === 1 && isImageGlowOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ path: args[0], output: args[1], radius: args[2], color: args[3] } as ImageGlowOptions)
            : (() => {
                  throw new TypeError(`glow: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.glow', ImageGlowRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param black The colour mapped to black.
     * @param white The colour mapped to white.
     *
     * @returns The written image's metadata
     */
    static async gradientMap(path: string, output: string, black: ImageColor, white: ImageColor): Promise<ImageInfo>;
    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * @param options A request to remap an image's luminance between two colors.
     *
     * @returns The written image's metadata
     */
    static async gradientMap(options: ImageGradientMapOptions): Promise<ImageInfo>;
    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * @param options A request to remap an image's luminance between two colors.
     *
     * @returns The written image's metadata
     */
    static async gradientMap(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageGradientMapOptions =
            args.length === 1 && isImageGradientMapOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ path: args[0], output: args[1], black: args[2], white: args[3] } as ImageGradientMapOptions)
            : (() => {
                  throw new TypeError(`gradientMap: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).gradientMap(options);
    }

    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * Synchronous variant of `gradientMap`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param black The colour mapped to black.
     * @param white The colour mapped to white.
     *
     * @returns The written image's metadata
     */
    static gradientMapSync(path: string, output: string, black: ImageColor, white: ImageColor): ImageInfo;
    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * Synchronous variant of `gradientMap`.
     *
     * @param options A request to remap an image's luminance between two colors.
     *
     * @returns The written image's metadata
     */
    static gradientMapSync(options: ImageGradientMapOptions): ImageInfo;
    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * Synchronous variant of `gradientMap`.
     *
     * @param options A request to remap an image's luminance between two colors.
     *
     * @returns The written image's metadata
     */
    static gradientMapSync(...args: unknown[]): ImageInfo {
        const options: ImageGradientMapOptions =
            args.length === 1 && isImageGradientMapOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ path: args[0], output: args[1], black: args[2], white: args[3] } as ImageGradientMapOptions)
            : (() => {
                  throw new TypeError(`gradientMap: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.gradientMap', ImageGradientMapRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Convert an image to grayscale and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The written image's metadata
     */
    static async grayscale(path: string, output: string): Promise<ImageInfo>;
    /**
     * Convert an image to grayscale and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static async grayscale(options: ImageFilterOptions): Promise<ImageInfo>;
    /**
     * Convert an image to grayscale and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static async grayscale(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageFilterOptions =
            args.length === 1 && isImageFilterOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], output: args[1] } as ImageFilterOptions)
            : (() => {
                  throw new TypeError(`grayscale: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).grayscale(options);
    }

    /**
     * Convert an image to grayscale and write the result.
     *
     * Synchronous variant of `grayscale`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The written image's metadata
     */
    static grayscaleSync(path: string, output: string): ImageInfo;
    /**
     * Convert an image to grayscale and write the result.
     *
     * Synchronous variant of `grayscale`.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static grayscaleSync(options: ImageFilterOptions): ImageInfo;
    /**
     * Convert an image to grayscale and write the result.
     *
     * Synchronous variant of `grayscale`.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static grayscaleSync(...args: unknown[]): ImageInfo {
        const options: ImageFilterOptions =
            args.length === 1 && isImageFilterOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], output: args[1] } as ImageFilterOptions)
            : (() => {
                  throw new TypeError(`grayscale: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.grayscale', ImageFilterRequestToJSON(options), ImageInfoFromJSON);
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
    static async info(...args: unknown[]): Promise<ImageInfo> {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`info: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).info(options);
    }

    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * Synchronous variant of `info`.
     *
     * @param path The input file path.
     *
     * @returns The image's metadata
     */
    static infoSync(path: string): ImageInfo;
    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * Synchronous variant of `info`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image's metadata
     */
    static infoSync(options: PathOptions): ImageInfo;
    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * Synchronous variant of `info`.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image's metadata
     */
    static infoSync(...args: unknown[]): ImageInfo {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`info: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.info', PathRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Invert an image's colors and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The written image's metadata
     */
    static async invert(path: string, output: string): Promise<ImageInfo>;
    /**
     * Invert an image's colors and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static async invert(options: ImageFilterOptions): Promise<ImageInfo>;
    /**
     * Invert an image's colors and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static async invert(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageFilterOptions =
            args.length === 1 && isImageFilterOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], output: args[1] } as ImageFilterOptions)
            : (() => {
                  throw new TypeError(`invert: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).invert(options);
    }

    /**
     * Invert an image's colors and write the result.
     *
     * Synchronous variant of `invert`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The written image's metadata
     */
    static invertSync(path: string, output: string): ImageInfo;
    /**
     * Invert an image's colors and write the result.
     *
     * Synchronous variant of `invert`.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static invertSync(options: ImageFilterOptions): ImageInfo;
    /**
     * Invert an image's colors and write the result.
     *
     * Synchronous variant of `invert`.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static invertSync(...args: unknown[]): ImageInfo {
        const options: ImageFilterOptions =
            args.length === 1 && isImageFilterOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], output: args[1] } as ImageFilterOptions)
            : (() => {
                  throw new TypeError(`invert: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.invert', ImageFilterRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Draw an outline behind an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The outline width in pixels.
     * @param color The outline colour.
     *
     * @returns The written image's metadata
     */
    static async outline(path: string, output: string, width: number, color: ImageColor): Promise<ImageInfo>;
    /**
     * Draw an outline behind an image and write the result.
     *
     * @param options A request to draw an outline behind an image.
     *
     * @returns The written image's metadata
     */
    static async outline(options: ImageOutlineOptions): Promise<ImageInfo>;
    /**
     * Draw an outline behind an image and write the result.
     *
     * @param options A request to draw an outline behind an image.
     *
     * @returns The written image's metadata
     */
    static async outline(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageOutlineOptions =
            args.length === 1 && isImageOutlineOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ path: args[0], output: args[1], width: args[2], color: args[3] } as ImageOutlineOptions)
            : (() => {
                  throw new TypeError(`outline: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).outline(options);
    }

    /**
     * Draw an outline behind an image and write the result.
     *
     * Synchronous variant of `outline`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The outline width in pixels.
     * @param color The outline colour.
     *
     * @returns The written image's metadata
     */
    static outlineSync(path: string, output: string, width: number, color: ImageColor): ImageInfo;
    /**
     * Draw an outline behind an image and write the result.
     *
     * Synchronous variant of `outline`.
     *
     * @param options A request to draw an outline behind an image.
     *
     * @returns The written image's metadata
     */
    static outlineSync(options: ImageOutlineOptions): ImageInfo;
    /**
     * Draw an outline behind an image and write the result.
     *
     * Synchronous variant of `outline`.
     *
     * @param options A request to draw an outline behind an image.
     *
     * @returns The written image's metadata
     */
    static outlineSync(...args: unknown[]): ImageInfo {
        const options: ImageOutlineOptions =
            args.length === 1 && isImageOutlineOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ path: args[0], output: args[1], width: args[2], color: args[3] } as ImageOutlineOptions)
            : (() => {
                  throw new TypeError(`outline: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.outline', ImageOutlineRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param kind The pattern kind.
     * @param size The cell size in pixels.
     * @param color The pattern colour.
     * @param opacity The pattern opacity in `0.0..=1.0`.
     *
     * @returns The written image's metadata
     */
    static async pattern(path: string, output: string, kind: ImagePatternKind, size: number, color: ImageColor, opacity: number): Promise<ImageInfo>;
    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * @param options A request to overlay a repeating pattern on an image.
     *
     * @returns The written image's metadata
     */
    static async pattern(options: ImagePatternOptions): Promise<ImageInfo>;
    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * @param options A request to overlay a repeating pattern on an image.
     *
     * @returns The written image's metadata
     */
    static async pattern(...args: unknown[]): Promise<ImageInfo> {
        const options: ImagePatternOptions =
            args.length === 1 && isImagePatternOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ path: args[0], output: args[1], kind: args[2], size: args[3], color: args[4], opacity: args[5] } as ImagePatternOptions)
            : (() => {
                  throw new TypeError(`pattern: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).pattern(options);
    }

    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * Synchronous variant of `pattern`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param kind The pattern kind.
     * @param size The cell size in pixels.
     * @param color The pattern colour.
     * @param opacity The pattern opacity in `0.0..=1.0`.
     *
     * @returns The written image's metadata
     */
    static patternSync(path: string, output: string, kind: ImagePatternKind, size: number, color: ImageColor, opacity: number): ImageInfo;
    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * Synchronous variant of `pattern`.
     *
     * @param options A request to overlay a repeating pattern on an image.
     *
     * @returns The written image's metadata
     */
    static patternSync(options: ImagePatternOptions): ImageInfo;
    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * Synchronous variant of `pattern`.
     *
     * @param options A request to overlay a repeating pattern on an image.
     *
     * @returns The written image's metadata
     */
    static patternSync(...args: unknown[]): ImageInfo {
        const options: ImagePatternOptions =
            args.length === 1 && isImagePatternOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ path: args[0], output: args[1], kind: args[2], size: args[3], color: args[4], opacity: args[5] } as ImagePatternOptions)
            : (() => {
                  throw new TypeError(`pattern: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.pattern', ImagePatternRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Pixelate an image with a block size and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static async pixelate(path: string, output: string, amount: number): Promise<ImageInfo>;
    /**
     * Pixelate an image with a block size and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async pixelate(options: ImageAdjustOptions): Promise<ImageInfo>;
    /**
     * Pixelate an image with a block size and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async pixelate(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`pixelate: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).pixelate(options);
    }

    /**
     * Pixelate an image with a block size and write the result.
     *
     * Synchronous variant of `pixelate`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static pixelateSync(path: string, output: string, amount: number): ImageInfo;
    /**
     * Pixelate an image with a block size and write the result.
     *
     * Synchronous variant of `pixelate`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static pixelateSync(options: ImageAdjustOptions): ImageInfo;
    /**
     * Pixelate an image with a block size and write the result.
     *
     * Synchronous variant of `pixelate`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static pixelateSync(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`pixelate: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.pixelate', ImageAdjustRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param path The input file path.
     * @param output The output file path (its extension selects the format).
     * @param options The processing options.
     *
     * @returns The processed image's metadata
     */
    static async process(path: string, output: string, options: ImageOptions): Promise<ImageInfo>;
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
    static async process(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageProcessOptions =
            args.length === 1 && isImageProcessOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], options: args[2] } as ImageProcessOptions)
            : (() => {
                  throw new TypeError(`process: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).process(options);
    }

    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * Synchronous variant of `process`.
     *
     * @param path The input file path.
     * @param output The output file path (its extension selects the format).
     * @param options The processing options.
     *
     * @returns The processed image's metadata
     */
    static processSync(path: string, output: string, options: ImageOptions): ImageInfo;
    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * Synchronous variant of `process`.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @returns The processed image's metadata
     */
    static processSync(options: ImageProcessOptions): ImageInfo;
    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * Synchronous variant of `process`.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @returns The processed image's metadata
     */
    static processSync(...args: unknown[]): ImageInfo {
        const options: ImageProcessOptions =
            args.length === 1 && isImageProcessOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], options: args[2] } as ImageProcessOptions)
            : (() => {
                  throw new TypeError(`process: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.process', ImageProcessRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Resize an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The written image's metadata
     */
    static async resize(path: string, output: string): Promise<ImageInfo>;
    /**
     * Resize an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The target width in pixels.
     *
     * @returns The written image's metadata
     */
    static async resize(path: string, output: string, width: number | null): Promise<ImageInfo>;
    /**
     * Resize an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The target width in pixels.
     * @param height The target height in pixels.
     *
     * @returns The written image's metadata
     */
    static async resize(path: string, output: string, width: number | null, height: number | null): Promise<ImageInfo>;
    /**
     * Resize an image and write the result.
     *
     * @param options A request to resize an image (a missing side keeps the aspect ratio).
     *
     * @returns The written image's metadata
     */
    static async resize(options: ImageResizeOptions): Promise<ImageInfo>;
    /**
     * Resize an image and write the result.
     *
     * @param options A request to resize an image (a missing side keeps the aspect ratio).
     *
     * @returns The written image's metadata
     */
    static async resize(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageResizeOptions =
            args.length === 1 && isImageResizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], output: args[1] } as ImageResizeOptions)
            : args.length === 3
            ? ({ path: args[0], output: args[1], width: args[2] } as ImageResizeOptions)
            : args.length === 4
            ? ({ path: args[0], output: args[1], width: args[2], height: args[3] } as ImageResizeOptions)
            : (() => {
                  throw new TypeError(`resize: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).resize(options);
    }

    /**
     * Resize an image and write the result.
     *
     * Synchronous variant of `resize`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The written image's metadata
     */
    static resizeSync(path: string, output: string): ImageInfo;
    /**
     * Resize an image and write the result.
     *
     * Synchronous variant of `resize`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The target width in pixels.
     *
     * @returns The written image's metadata
     */
    static resizeSync(path: string, output: string, width: number | null): ImageInfo;
    /**
     * Resize an image and write the result.
     *
     * Synchronous variant of `resize`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The target width in pixels.
     * @param height The target height in pixels.
     *
     * @returns The written image's metadata
     */
    static resizeSync(path: string, output: string, width: number | null, height: number | null): ImageInfo;
    /**
     * Resize an image and write the result.
     *
     * Synchronous variant of `resize`.
     *
     * @param options A request to resize an image (a missing side keeps the aspect ratio).
     *
     * @returns The written image's metadata
     */
    static resizeSync(options: ImageResizeOptions): ImageInfo;
    /**
     * Resize an image and write the result.
     *
     * Synchronous variant of `resize`.
     *
     * @param options A request to resize an image (a missing side keeps the aspect ratio).
     *
     * @returns The written image's metadata
     */
    static resizeSync(...args: unknown[]): ImageInfo {
        const options: ImageResizeOptions =
            args.length === 1 && isImageResizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], output: args[1] } as ImageResizeOptions)
            : args.length === 3
            ? ({ path: args[0], output: args[1], width: args[2] } as ImageResizeOptions)
            : args.length === 4
            ? ({ path: args[0], output: args[1], width: args[2], height: args[3] } as ImageResizeOptions)
            : (() => {
                  throw new TypeError(`resize: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.resize', ImageResizeRequestToJSON(options), ImageInfoFromJSON);
    }

    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static async sharpen(path: string, output: string, amount: number): Promise<ImageInfo>;
    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async sharpen(options: ImageAdjustOptions): Promise<ImageInfo>;
    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static async sharpen(...args: unknown[]): Promise<ImageInfo> {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`sharpen: unsupported arguments`);
              })();
        return new ImageAPI(this.configuration).sharpen(options);
    }

    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * Synchronous variant of `sharpen`.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param amount The adjustment amount (blur/sharpen sigma, brightness/contrast in `-1..=1`, pixelate block size).
     *
     * @returns The written image's metadata
     */
    static sharpenSync(path: string, output: string, amount: number): ImageInfo;
    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * Synchronous variant of `sharpen`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static sharpenSync(options: ImageAdjustOptions): ImageInfo;
    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * Synchronous variant of `sharpen`.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static sharpenSync(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`sharpen: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Image.sharpen', ImageAdjustRequestToJSON(options), ImageInfoFromJSON);
    }
}
