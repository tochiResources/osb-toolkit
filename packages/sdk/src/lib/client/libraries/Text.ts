import { TextAPI } from '../../api/TextAPI';
import type { GlyphAtlasInput } from '../../models/GlyphAtlasInput';
import type { Node3dInput } from '../../models/Node3dInput';
import type { TextLayoutResult } from '../../models/TextLayoutResult';
import type { TextOptionsInput } from '../../models/TextOptionsInput';
import type { TextLayoutOptions } from '../options';
import { isTextLayoutOptions } from '../options';

/**
 * The osbClient `Text` client.
 */
export class Text {
    /**
     * Creates a new `Text` client.
     */
    constructor(private readonly api: TextAPI) {}

    /**
     * Returns whether `value` is a `Text` instance.
     */
    static instanceOf(value: unknown): value is Text {
        return value instanceof Text;
    }

    /**
     * The laid-out glyphs
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @returns The laid-out glyphs
     */
    async layout(atlas: GlyphAtlasInput, text: string): Promise<TextLayoutResult>;
    /**
     * The laid-out glyphs
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @returns The laid-out glyphs
     */
    async layout(atlas: GlyphAtlasInput, text: string, layoutOptions: TextOptionsInput): Promise<TextLayoutResult>;
    /**
     * The laid-out glyphs
     *
     * @param options A text layout/plane request.
     *
     * @returns The laid-out glyphs
     */
    async layout(options: TextLayoutOptions): Promise<TextLayoutResult>;
    /**
     * The laid-out glyphs
     *
     * @param options A text layout/plane request.
     *
     * @returns The laid-out glyphs
     */
    async layout(optionsOrAtlas?: TextLayoutOptions | GlyphAtlasInput, text?: string, layoutOptions?: TextOptionsInput): Promise<TextLayoutResult> {
        const options: TextLayoutOptions = isTextLayoutOptions(optionsOrAtlas)
            ? optionsOrAtlas
            : ({ atlas: optionsOrAtlas, text: text, layoutOptions: layoutOptions } as TextLayoutOptions);
        return this.api.layout(options);
    }

    /**
     * A text node ready for a scene
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @returns A text node ready for a scene
     */
    async plane(atlas: GlyphAtlasInput, text: string): Promise<Node3dInput>;
    /**
     * A text node ready for a scene
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @returns A text node ready for a scene
     */
    async plane(atlas: GlyphAtlasInput, text: string, layoutOptions: TextOptionsInput): Promise<Node3dInput>;
    /**
     * A text node ready for a scene
     *
     * @param options A text layout/plane request.
     *
     * @returns A text node ready for a scene
     */
    async plane(options: TextLayoutOptions): Promise<Node3dInput>;
    /**
     * A text node ready for a scene
     *
     * @param options A text layout/plane request.
     *
     * @returns A text node ready for a scene
     */
    async plane(optionsOrAtlas?: TextLayoutOptions | GlyphAtlasInput, text?: string, layoutOptions?: TextOptionsInput): Promise<Node3dInput> {
        const options: TextLayoutOptions = isTextLayoutOptions(optionsOrAtlas)
            ? optionsOrAtlas
            : ({ atlas: optionsOrAtlas, text: text, layoutOptions: layoutOptions } as TextLayoutOptions);
        return this.api.plane(options);
    }
}
