import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { ImageAPI } from '../../../../api/image/ImageAPI';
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
    static bevel(path: string, output: string, strength: number, highlight: ImageColor, shadow: ImageColor): ImageInfo;
    /**
     * Bevel an image's alpha edges and write the result.
     *
     * @param options A request to bevel an image's alpha edges.
     *
     * @returns The written image's metadata
     */
    static bevel(options: ImageBevelOptions): ImageInfo;
    /**
     * Bevel an image's alpha edges and write the result.
     *
     * @param options A request to bevel an image's alpha edges.
     *
     * @returns The written image's metadata
     */
    static bevel(...args: unknown[]): ImageInfo {
        const options: ImageBevelOptions =
            args.length === 1 && isImageBevelOptions(args[0])
            ? args[0]
            : args.length === 5
            ? ({ path: args[0], output: args[1], strength: args[2], highlight: args[3], shadow: args[4] } as ImageBevelOptions)
            : (() => {
                  throw new TypeError(`bevel: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).bevel(options));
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
    static blur(path: string, output: string, amount: number): ImageInfo;
    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static blur(options: ImageAdjustOptions): ImageInfo;
    /**
     * Gaussian-blur an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static blur(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`blur: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).blur(options));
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
    static brightness(path: string, output: string, amount: number): ImageInfo;
    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static brightness(options: ImageAdjustOptions): ImageInfo;
    /**
     * Change an image's brightness (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static brightness(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`brightness: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).brightness(options));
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
    static contrast(path: string, output: string, amount: number): ImageInfo;
    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static contrast(options: ImageAdjustOptions): ImageInfo;
    /**
     * Change an image's contrast (`-1..=1`) and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static contrast(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`contrast: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).contrast(options));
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
    static createBevel(strength: number, highlight: ImageColor, shadow: ImageColor): ImageBevel;
    /**
     * Create a reusable bevel effect.
     *
     * @param options A request to create a bevel effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createBevel(options: ImageBevelCreateOptions): ImageBevel;
    /**
     * Create a reusable bevel effect.
     *
     * @param options A request to create a bevel effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createBevel(...args: unknown[]): ImageBevel {
        const options: ImageBevelCreateOptions =
            args.length === 1 && isImageBevelCreateOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ strength: args[0], highlight: args[1], shadow: args[2] } as ImageBevelCreateOptions)
            : (() => {
                  throw new TypeError(`createBevel: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).createBevel(options));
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
    static createColor(r: number, g: number, b: number, a: number): ImageColor;
    /**
     * Create an 8-bit RGBA image color.
     *
     * @param options A request to create an 8-bit RGBA image color.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createColor(options: ImageColorCreateOptions): ImageColor;
    /**
     * Create an 8-bit RGBA image color.
     *
     * @param options A request to create an 8-bit RGBA image color.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createColor(...args: unknown[]): ImageColor {
        const options: ImageColorCreateOptions =
            args.length === 1 && isImageColorCreateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ r: args[0], g: args[1], b: args[2], a: args[3] } as ImageColorCreateOptions)
            : (() => {
                  throw new TypeError(`createColor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).createColor(options));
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
    static createDropShadow(offsetX: number, offsetY: number, blur: number, color: ImageColor): ImageDropShadow;
    /**
     * Create a reusable drop-shadow effect.
     *
     * @param options A request to create a drop-shadow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createDropShadow(options: ImageDropShadowCreateOptions): ImageDropShadow;
    /**
     * Create a reusable drop-shadow effect.
     *
     * @param options A request to create a drop-shadow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createDropShadow(...args: unknown[]): ImageDropShadow {
        const options: ImageDropShadowCreateOptions =
            args.length === 1 && isImageDropShadowCreateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ offsetX: args[0], offsetY: args[1], blur: args[2], color: args[3] } as ImageDropShadowCreateOptions)
            : (() => {
                  throw new TypeError(`createDropShadow: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).createDropShadow(options));
    }

    /**
     * Create a reusable glow effect.
     *
     * @param radius The Gaussian blur radius.
     * @param color The glow colour.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGlow(radius: number, color: ImageColor): ImageGlow;
    /**
     * Create a reusable glow effect.
     *
     * @param options A request to create a glow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGlow(options: ImageGlowCreateOptions): ImageGlow;
    /**
     * Create a reusable glow effect.
     *
     * @param options A request to create a glow effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGlow(...args: unknown[]): ImageGlow {
        const options: ImageGlowCreateOptions =
            args.length === 1 && isImageGlowCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ radius: args[0], color: args[1] } as ImageGlowCreateOptions)
            : (() => {
                  throw new TypeError(`createGlow: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).createGlow(options));
    }

    /**
     * Create a reusable gradient-map effect.
     *
     * @param black The colour mapped to black.
     * @param white The colour mapped to white.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGradientMap(black: ImageColor, white: ImageColor): ImageGradientMap;
    /**
     * Create a reusable gradient-map effect.
     *
     * @param options A request to create a gradient-map effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGradientMap(options: ImageGradientMapCreateOptions): ImageGradientMap;
    /**
     * Create a reusable gradient-map effect.
     *
     * @param options A request to create a gradient-map effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createGradientMap(...args: unknown[]): ImageGradientMap {
        const options: ImageGradientMapCreateOptions =
            args.length === 1 && isImageGradientMapCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ black: args[0], white: args[1] } as ImageGradientMapCreateOptions)
            : (() => {
                  throw new TypeError(`createGradientMap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).createGradientMap(options));
    }

    /**
     * Create a reusable outline effect.
     *
     * @param width The outline width in pixels.
     * @param color The outline colour.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createOutline(width: number, color: ImageColor): ImageOutline;
    /**
     * Create a reusable outline effect.
     *
     * @param options A request to create an outline effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createOutline(options: ImageOutlineCreateOptions): ImageOutline;
    /**
     * Create a reusable outline effect.
     *
     * @param options A request to create an outline effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createOutline(...args: unknown[]): ImageOutline {
        const options: ImageOutlineCreateOptions =
            args.length === 1 && isImageOutlineCreateOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ width: args[0], color: args[1] } as ImageOutlineCreateOptions)
            : (() => {
                  throw new TypeError(`createOutline: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).createOutline(options));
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
    static createPattern(kind: ImagePatternKind, size: number, color: ImageColor, opacity: number): ImagePattern;
    /**
     * Create a reusable pattern effect.
     *
     * @param options A request to create a pattern effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createPattern(options: ImagePatternCreateOptions): ImagePattern;
    /**
     * Create a reusable pattern effect.
     *
     * @param options A request to create a pattern effect.
     *
     * @returns The effect value, reusable in image and text options
     */
    static createPattern(...args: unknown[]): ImagePattern {
        const options: ImagePatternCreateOptions =
            args.length === 1 && isImagePatternCreateOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ kind: args[0], size: args[1], color: args[2], opacity: args[3] } as ImagePatternCreateOptions)
            : (() => {
                  throw new TypeError(`createPattern: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).createPattern(options));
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
    static dropShadow(path: string, output: string, offsetX: number, offsetY: number, blur: number, color: ImageColor): ImageInfo;
    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * @param options A request to draw a drop shadow behind an image.
     *
     * @returns The written image's metadata
     */
    static dropShadow(options: ImageDropShadowOptions): ImageInfo;
    /**
     * Draw a drop shadow behind an image and write the result.
     *
     * @param options A request to draw a drop shadow behind an image.
     *
     * @returns The written image's metadata
     */
    static dropShadow(...args: unknown[]): ImageInfo {
        const options: ImageDropShadowOptions =
            args.length === 1 && isImageDropShadowOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ path: args[0], output: args[1], offsetX: args[2], offsetY: args[3], blur: args[4], color: args[5] } as ImageDropShadowOptions)
            : (() => {
                  throw new TypeError(`dropShadow: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).dropShadow(options));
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
    static glow(path: string, output: string, radius: number, color: ImageColor): ImageInfo;
    /**
     * Draw a glow behind an image and write the result.
     *
     * @param options A request to draw a glow behind an image.
     *
     * @returns The written image's metadata
     */
    static glow(options: ImageGlowOptions): ImageInfo;
    /**
     * Draw a glow behind an image and write the result.
     *
     * @param options A request to draw a glow behind an image.
     *
     * @returns The written image's metadata
     */
    static glow(...args: unknown[]): ImageInfo {
        const options: ImageGlowOptions =
            args.length === 1 && isImageGlowOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ path: args[0], output: args[1], radius: args[2], color: args[3] } as ImageGlowOptions)
            : (() => {
                  throw new TypeError(`glow: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).glow(options));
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
    static gradientMap(path: string, output: string, black: ImageColor, white: ImageColor): ImageInfo;
    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * @param options A request to remap an image's luminance between two colors.
     *
     * @returns The written image's metadata
     */
    static gradientMap(options: ImageGradientMapOptions): ImageInfo;
    /**
     * Remap an image's luminance between two colors and write the result.
     *
     * @param options A request to remap an image's luminance between two colors.
     *
     * @returns The written image's metadata
     */
    static gradientMap(...args: unknown[]): ImageInfo {
        const options: ImageGradientMapOptions =
            args.length === 1 && isImageGradientMapOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ path: args[0], output: args[1], black: args[2], white: args[3] } as ImageGradientMapOptions)
            : (() => {
                  throw new TypeError(`gradientMap: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).gradientMap(options));
    }

    /**
     * Convert an image to grayscale and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The written image's metadata
     */
    static grayscale(path: string, output: string): ImageInfo;
    /**
     * Convert an image to grayscale and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static grayscale(options: ImageFilterOptions): ImageInfo;
    /**
     * Convert an image to grayscale and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static grayscale(...args: unknown[]): ImageInfo {
        const options: ImageFilterOptions =
            args.length === 1 && isImageFilterOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], output: args[1] } as ImageFilterOptions)
            : (() => {
                  throw new TypeError(`grayscale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).grayscale(options));
    }

    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param path The input file path.
     *
     * @returns The image's metadata
     */
    static info(path: string): ImageInfo;
    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image's metadata
     */
    static info(options: PathOptions): ImageInfo;
    /**
     * Read an image's dimensions and format metadata from a file path.
     *
     * @param options A request carrying a single file path.
     *
     * @returns The image's metadata
     */
    static info(...args: unknown[]): ImageInfo {
        const options: PathOptions =
            args.length === 1 && isPathOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ path: args[0] } as PathOptions)
            : (() => {
                  throw new TypeError(`info: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).info(options));
    }

    /**
     * Invert an image's colors and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The written image's metadata
     */
    static invert(path: string, output: string): ImageInfo;
    /**
     * Invert an image's colors and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static invert(options: ImageFilterOptions): ImageInfo;
    /**
     * Invert an image's colors and write the result.
     *
     * @param options A request to apply a parameterless filter to an image.
     *
     * @returns The written image's metadata
     */
    static invert(...args: unknown[]): ImageInfo {
        const options: ImageFilterOptions =
            args.length === 1 && isImageFilterOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ path: args[0], output: args[1] } as ImageFilterOptions)
            : (() => {
                  throw new TypeError(`invert: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).invert(options));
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
    static outline(path: string, output: string, width: number, color: ImageColor): ImageInfo;
    /**
     * Draw an outline behind an image and write the result.
     *
     * @param options A request to draw an outline behind an image.
     *
     * @returns The written image's metadata
     */
    static outline(options: ImageOutlineOptions): ImageInfo;
    /**
     * Draw an outline behind an image and write the result.
     *
     * @param options A request to draw an outline behind an image.
     *
     * @returns The written image's metadata
     */
    static outline(...args: unknown[]): ImageInfo {
        const options: ImageOutlineOptions =
            args.length === 1 && isImageOutlineOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ path: args[0], output: args[1], width: args[2], color: args[3] } as ImageOutlineOptions)
            : (() => {
                  throw new TypeError(`outline: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).outline(options));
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
    static pattern(path: string, output: string, kind: ImagePatternKind, size: number, color: ImageColor, opacity: number): ImageInfo;
    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * @param options A request to overlay a repeating pattern on an image.
     *
     * @returns The written image's metadata
     */
    static pattern(options: ImagePatternOptions): ImageInfo;
    /**
     * Overlay a repeating pattern on an image and write the result.
     *
     * @param options A request to overlay a repeating pattern on an image.
     *
     * @returns The written image's metadata
     */
    static pattern(...args: unknown[]): ImageInfo {
        const options: ImagePatternOptions =
            args.length === 1 && isImagePatternOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ path: args[0], output: args[1], kind: args[2], size: args[3], color: args[4], opacity: args[5] } as ImagePatternOptions)
            : (() => {
                  throw new TypeError(`pattern: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).pattern(options));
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
    static pixelate(path: string, output: string, amount: number): ImageInfo;
    /**
     * Pixelate an image with a block size and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static pixelate(options: ImageAdjustOptions): ImageInfo;
    /**
     * Pixelate an image with a block size and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static pixelate(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`pixelate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).pixelate(options));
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
    static process(path: string, output: string, options: ImageOptions): ImageInfo;
    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @returns The processed image's metadata
     */
    static process(options: ImageProcessOptions): ImageInfo;
    /**
     * Apply image filters, transforms and effects and write the result to an output path.
     *
     * @param options An image processing request: read `path`, apply `options`, write `output`.
     *
     * @returns The processed image's metadata
     */
    static process(...args: unknown[]): ImageInfo {
        const options: ImageProcessOptions =
            args.length === 1 && isImageProcessOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], options: args[2] } as ImageProcessOptions)
            : (() => {
                  throw new TypeError(`process: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).process(options));
    }

    /**
     * Resize an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The written image's metadata
     */
    static resize(path: string, output: string): ImageInfo;
    /**
     * Resize an image and write the result.
     *
     * @param path The input image path.
     * @param output The output image path (its extension selects the format).
     * @param width The target width in pixels.
     *
     * @returns The written image's metadata
     */
    static resize(path: string, output: string, width: number | null): ImageInfo;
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
    static resize(path: string, output: string, width: number | null, height: number | null): ImageInfo;
    /**
     * Resize an image and write the result.
     *
     * @param options A request to resize an image (a missing side keeps the aspect ratio).
     *
     * @returns The written image's metadata
     */
    static resize(options: ImageResizeOptions): ImageInfo;
    /**
     * Resize an image and write the result.
     *
     * @param options A request to resize an image (a missing side keeps the aspect ratio).
     *
     * @returns The written image's metadata
     */
    static resize(...args: unknown[]): ImageInfo {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).resize(options));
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
    static sharpen(path: string, output: string, amount: number): ImageInfo;
    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static sharpen(options: ImageAdjustOptions): ImageInfo;
    /**
     * Unsharp-mask an image by a sigma and write the result.
     *
     * @param options A request to apply one scalar adjustment to an image.
     *
     * @returns The written image's metadata
     */
    static sharpen(...args: unknown[]): ImageInfo {
        const options: ImageAdjustOptions =
            args.length === 1 && isImageAdjustOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ path: args[0], output: args[1], amount: args[2] } as ImageAdjustOptions)
            : (() => {
                  throw new TypeError(`sharpen: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new ImageAPI(this.configuration).sharpen(options));
    }
}
