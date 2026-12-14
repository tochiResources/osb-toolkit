import { TextAPI } from '../../api/TextAPI';
import type { GlyphAtlasInput } from '../../models/GlyphAtlasInput';
import type { Node3dInput } from '../../models/Node3dInput';
import type { TextLayoutResult } from '../../models/TextLayoutResult';
import type { TextOptionsInput } from '../../models/TextOptionsInput';
import type { TextLayoutOptions } from '../options';
import { isTextLayoutOptions } from '../options';

/**
 * The clean `Text` client.
 */
export class Text {
    constructor(private readonly api: TextAPI) {}

    static instanceOf(value: unknown): value is Text {
        return value instanceof Text;
    }

    /**
     * A text layout/plane request.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @returns The laid-out glyphs
     */
    async layout(atlas: GlyphAtlasInput, text: string): Promise<TextLayoutResult>;
    /**
     * A text layout/plane request.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @returns The laid-out glyphs
     */
    async layout(atlas: GlyphAtlasInput, text: string, layoutOptions: TextOptionsInput): Promise<TextLayoutResult>;
    /**
     * A text layout/plane request.
     *
     * @param options A text layout/plane request.
     *
     * @returns The laid-out glyphs
     */
    async layout(options: TextLayoutOptions): Promise<TextLayoutResult>;
    async layout(optionsOrAtlas?: TextLayoutOptions | GlyphAtlasInput, text?: string, layoutOptions?: TextOptionsInput): Promise<TextLayoutResult> {
        const options: TextLayoutOptions = isTextLayoutOptions(optionsOrAtlas)
            ? optionsOrAtlas
            : ({ atlas: optionsOrAtlas, text: text, layoutOptions: layoutOptions } as TextLayoutOptions);
        return this.api.layout(options);
    }

    /**
     * A text layout/plane request.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @returns A text node ready for a scene
     */
    async plane(atlas: GlyphAtlasInput, text: string): Promise<Node3dInput>;
    /**
     * A text layout/plane request.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @returns A text node ready for a scene
     */
    async plane(atlas: GlyphAtlasInput, text: string, layoutOptions: TextOptionsInput): Promise<Node3dInput>;
    /**
     * A text layout/plane request.
     *
     * @param options A text layout/plane request.
     *
     * @returns A text node ready for a scene
     */
    async plane(options: TextLayoutOptions): Promise<Node3dInput>;
    async plane(optionsOrAtlas?: TextLayoutOptions | GlyphAtlasInput, text?: string, layoutOptions?: TextOptionsInput): Promise<Node3dInput> {
        const options: TextLayoutOptions = isTextLayoutOptions(optionsOrAtlas)
            ? optionsOrAtlas
            : ({ atlas: optionsOrAtlas, text: text, layoutOptions: layoutOptions } as TextLayoutOptions);
        return this.api.plane(options);
    }
}
