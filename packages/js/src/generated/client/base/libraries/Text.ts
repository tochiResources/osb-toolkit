import type { Configuration } from '../../../runtime';
import { TextAPI } from '../../../api/text/TextAPI';
import type { Color4 } from '../../../models/color/Color4';
import type { GlyphAtlas } from '../../../models/text/GlyphAtlas';
import type { ImageOptions } from '../../../models/image/ImageOptions';
import type { Node3d } from '../../../models/storyboard/Node3d';
import type { TextAlign } from '../../../models/text/TextAlign';
import type { TextDirection } from '../../../models/text/TextDirection';
import type { TextFont } from '../../../models/text/TextFont';
import type { TextImage } from '../../../models/text/TextImage';
import type { TextLayoutResult } from '../../../models/api/text/TextLayoutResult';
import type { TextMetrics } from '../../../models/text/TextMetrics';
import type { TextOptions } from '../../../models/text/TextOptions';
import type { TextStyle } from '../../../models/text/TextStyle';
import type { TextUnit } from '../../../models/text/TextUnit';
import type { TextUnitsResult } from '../../../models/api/text/TextUnitsResult';
import type { TextLayoutOptions, TextMeasureOptions, TextRenderOptions, TextStyleCreateOptions, TextUnitsOptions } from '../../options';
import { isTextLayoutOptions, isTextMeasureOptions, isTextRenderOptions, isTextStyleCreateOptions, isTextUnitsOptions } from '../../options';

/**
 * The stateless osbClient `Text` base client.
 */
export abstract class Text {
    /** The stateless native bridge configuration resolved by the `Text` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Text` must be bound to a stateless native bridge.');
    }

    /** The generated `Text` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Text` must be bound to a stateless native bridge.');
    }

    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @returns The text style
     */
    static async createStyle(): Promise<TextStyle>;
    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param size The font size in pixels (the em height).
     *
     * @returns The text style
     */
    static async createStyle(size: number): Promise<TextStyle>;
    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param size The font size in pixels (the em height).
     * @param color The fill color.
     *
     * @returns The text style
     */
    static async createStyle(size: number, color: Color4): Promise<TextStyle>;
    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param size The font size in pixels (the em height).
     * @param color The fill color.
     * @param font The font.
     *
     * @returns The text style
     */
    static async createStyle(size: number, color: Color4, font: TextFont): Promise<TextStyle>;
    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param size The font size in pixels (the em height).
     * @param color The fill color.
     * @param font The font.
     * @param options The remaining options (`align`, `direction`, `effects`, `letterSpacing`, `lineHeight`, `maxWidth`, `padding`, `wordSpacing`).
     *
     * @returns The text style
     */
    static async createStyle(size: number, color: Color4, font: TextFont, options?: Omit<TextStyleCreateOptions, 'size' | 'color' | 'font'>): Promise<TextStyle>;
    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param options A request to create a text style with defaults filled in.
     *
     * @returns The text style
     */
    static async createStyle(options: TextStyleCreateOptions): Promise<TextStyle>;
    /**
     * Create a reusable text style (font, size, color, spacing, direction, alignment, wrapping, padding and image effects) with defaults filled in.
     *
     * @param options A request to create a text style with defaults filled in.
     *
     * @returns The text style
     */
    static async createStyle(...args: unknown[]): Promise<TextStyle> {
        const options: TextStyleCreateOptions =
            args.length === 1 && isTextStyleCreateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as TextStyleCreateOptions)
            : args.length === 1
            ? ({ size: args[0] } as TextStyleCreateOptions)
            : args.length === 2
            ? ({ size: args[0], color: args[1] } as TextStyleCreateOptions)
            : args.length === 3
            ? ({ size: args[0], color: args[1], font: args[2] } as TextStyleCreateOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), size: args[0], color: args[1], font: args[2] } as TextStyleCreateOptions)
            : (() => {
                  throw new TypeError(`createStyle: unsupported arguments`);
              })();
        return new TextAPI(this.configuration).createStyle(options);
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param text The text.
     * @param atlas The glyph atlas.
     *
     * @returns The laid-out glyphs
     */
    static async layout(text: string, atlas: GlyphAtlas): Promise<TextLayoutResult>;
    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param text The text.
     * @param atlas The glyph atlas.
     * @param options The remaining options (`layoutOptions`).
     *
     * @returns The laid-out glyphs
     */
    static async layout(text: string, atlas: GlyphAtlas, options?: Omit<TextLayoutOptions, 'text' | 'atlas'>): Promise<TextLayoutResult>;
    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @returns The laid-out glyphs
     */
    static async layout(options: TextLayoutOptions): Promise<TextLayoutResult>;
    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @returns The laid-out glyphs
     */
    static async layout(...args: unknown[]): Promise<TextLayoutResult> {
        const options: TextLayoutOptions =
            args.length === 1 && isTextLayoutOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ text: args[0], atlas: args[1] } as TextLayoutOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), text: args[0], atlas: args[1] } as TextLayoutOptions)
            : (() => {
                  throw new TypeError(`layout: unsupported arguments`);
              })();
        return new TextAPI(this.configuration).layout(options);
    }

    /**
     * Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
     *
     * @param text The text.
     *
     * @returns The measured layout
     */
    static async measure(text: string): Promise<TextMetrics>;
    /**
     * Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
     *
     * @param text The text.
     * @param style The style.
     *
     * @returns The measured layout
     */
    static async measure(text: string, style: TextStyle): Promise<TextMetrics>;
    /**
     * Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
     *
     * @param options A request to measure a text without rendering it.
     *
     * @returns The measured layout
     */
    static async measure(options: TextMeasureOptions): Promise<TextMetrics>;
    /**
     * Lay out a text and return its measured data (size, lines, baseline and every character's position and indices) without rendering.
     *
     * @param options A request to measure a text without rendering it.
     *
     * @returns The measured layout
     */
    static async measure(...args: unknown[]): Promise<TextMetrics> {
        const options: TextMeasureOptions =
            args.length === 1 && isTextMeasureOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as TextMeasureOptions)
            : args.length === 2
            ? ({ text: args[0], style: args[1] } as TextMeasureOptions)
            : (() => {
                  throw new TypeError(`measure: unsupported arguments`);
              })();
        return new TextAPI(this.configuration).measure(options);
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param text The text.
     * @param atlas The glyph atlas.
     *
     * @returns A text node ready for a scene
     */
    static async plane(text: string, atlas: GlyphAtlas): Promise<Node3d>;
    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param text The text.
     * @param atlas The glyph atlas.
     * @param options The remaining options (`layoutOptions`).
     *
     * @returns A text node ready for a scene
     */
    static async plane(text: string, atlas: GlyphAtlas, options?: Omit<TextLayoutOptions, 'text' | 'atlas'>): Promise<Node3d>;
    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @returns A text node ready for a scene
     */
    static async plane(options: TextLayoutOptions): Promise<Node3d>;
    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @returns A text node ready for a scene
     */
    static async plane(...args: unknown[]): Promise<Node3d> {
        const options: TextLayoutOptions =
            args.length === 1 && isTextLayoutOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ text: args[0], atlas: args[1] } as TextLayoutOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), text: args[0], atlas: args[1] } as TextLayoutOptions)
            : (() => {
                  throw new TypeError(`plane: unsupported arguments`);
              })();
        return new TextAPI(this.configuration).plane(options);
    }

    /**
     * Render a whole text into one image with a font, style and image effects.
     *
     * @param text The text.
     * @param output The output image path (its extension selects the format).
     *
     * @returns The rendered image and its layout
     */
    static async render(text: string, output: string): Promise<TextImage>;
    /**
     * Render a whole text into one image with a font, style and image effects.
     *
     * @param text The text.
     * @param output The output image path (its extension selects the format).
     * @param style The style.
     *
     * @returns The rendered image and its layout
     */
    static async render(text: string, output: string, style: TextStyle): Promise<TextImage>;
    /**
     * Render a whole text into one image with a font, style and image effects.
     *
     * @param options A request to render a whole text into one image.
     *
     * @returns The rendered image and its layout
     */
    static async render(options: TextRenderOptions): Promise<TextImage>;
    /**
     * Render a whole text into one image with a font, style and image effects.
     *
     * @param options A request to render a whole text into one image.
     *
     * @returns The rendered image and its layout
     */
    static async render(...args: unknown[]): Promise<TextImage> {
        const options: TextRenderOptions =
            args.length === 1 && isTextRenderOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ text: args[0], output: args[1] } as TextRenderOptions)
            : args.length === 3
            ? ({ text: args[0], output: args[1], style: args[2] } as TextRenderOptions)
            : (() => {
                  throw new TypeError(`render: unsupported arguments`);
              })();
        return new TextAPI(this.configuration).render(options);
    }

    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param text The text.
     * @param directory The output folder for the unit images.
     *
     * @returns The rendered units and the layout
     */
    static async renderUnits(text: string, directory: string): Promise<TextUnitsResult>;
    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param text The text.
     * @param directory The output folder for the unit images.
     * @param unit How the text is split.
     *
     * @returns The rendered units and the layout
     */
    static async renderUnits(text: string, directory: string, unit: TextUnit): Promise<TextUnitsResult>;
    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param text The text.
     * @param directory The output folder for the unit images.
     * @param unit How the text is split.
     * @param style The style.
     *
     * @returns The rendered units and the layout
     */
    static async renderUnits(text: string, directory: string, unit: TextUnit, style: TextStyle): Promise<TextUnitsResult>;
    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param text The text.
     * @param directory The output folder for the unit images.
     * @param unit How the text is split.
     * @param style The style.
     * @param options The remaining options (`cache`, `cleanup`, `prefix`).
     *
     * @returns The rendered units and the layout
     */
    static async renderUnits(text: string, directory: string, unit: TextUnit, style: TextStyle, options?: Omit<TextUnitsOptions, 'text' | 'directory' | 'unit' | 'style'>): Promise<TextUnitsResult>;
    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param options A request to render each unit of a text into its own cached image.
     *
     * @returns The rendered units and the layout
     */
    static async renderUnits(options: TextUnitsOptions): Promise<TextUnitsResult>;
    /**
     * Render each letter, word, sentence, line or paragraph of a text into its own image, reusing cached images with the same content hash.
     *
     * @param options A request to render each unit of a text into its own cached image.
     *
     * @returns The rendered units and the layout
     */
    static async renderUnits(...args: unknown[]): Promise<TextUnitsResult> {
        const options: TextUnitsOptions =
            args.length === 1 && isTextUnitsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ text: args[0], directory: args[1] } as TextUnitsOptions)
            : args.length === 3
            ? ({ text: args[0], directory: args[1], unit: args[2] } as TextUnitsOptions)
            : args.length === 4
            ? ({ text: args[0], directory: args[1], unit: args[2], style: args[3] } as TextUnitsOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), text: args[0], directory: args[1], unit: args[2], style: args[3] } as TextUnitsOptions)
            : (() => {
                  throw new TypeError(`renderUnits: unsupported arguments`);
              })();
        return new TextAPI(this.configuration).renderUnits(options);
    }
}
