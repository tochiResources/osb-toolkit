import type { Configuration } from '../../../runtime';
import type { TextAPI } from '../../../api/TextAPI';
import type { GlyphAtlasInput } from '../../../models/GlyphAtlasInput';
import type { Node3dInput } from '../../../models/Node3dInput';
import type { TextLayoutResult } from '../../../models/TextLayoutResult';
import type { TextOptionsInput } from '../../../models/TextOptionsInput';
import type { TextLayoutOptions } from '../../options';
import { isTextLayoutOptions } from '../../options';

/**
 * The stateless osbClient `Text` base client.
 */
export class Text {
    /** The stateless native bridge configuration resolved by the `Text` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Text` must be bound to a stateless native bridge.');
    }

    /** The generated `Text` API client bound to the stateless native bridge. */
    protected static get api(): TextAPI {
        throw new Error('osbClient `Text` must be bound to a stateless native bridge.');
    }

    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @returns The laid-out glyphs
     */
    static async layout(atlas: GlyphAtlasInput, text: string): Promise<TextLayoutResult>;
    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @returns The laid-out glyphs
     */
    static async layout(atlas: GlyphAtlasInput, text: string, layoutOptions: TextOptionsInput): Promise<TextLayoutResult>;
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
    static async layout(optionsOrAtlas?: TextLayoutOptions | GlyphAtlasInput, text?: string, layoutOptions?: TextOptionsInput): Promise<TextLayoutResult> {
        const options: TextLayoutOptions = isTextLayoutOptions(optionsOrAtlas)
            ? optionsOrAtlas
            : ({ atlas: optionsOrAtlas, text: text, layoutOptions: layoutOptions } as TextLayoutOptions);
        return this.api.layout(options);
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @returns A text node ready for a scene
     */
    static async plane(atlas: GlyphAtlasInput, text: string): Promise<Node3dInput>;
    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @returns A text node ready for a scene
     */
    static async plane(atlas: GlyphAtlasInput, text: string, layoutOptions: TextOptionsInput): Promise<Node3dInput>;
    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @returns A text node ready for a scene
     */
    static async plane(options: TextLayoutOptions): Promise<Node3dInput>;
    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param options A text layout/plane request.
     *
     * @returns A text node ready for a scene
     */
    static async plane(optionsOrAtlas?: TextLayoutOptions | GlyphAtlasInput, text?: string, layoutOptions?: TextOptionsInput): Promise<Node3dInput> {
        const options: TextLayoutOptions = isTextLayoutOptions(optionsOrAtlas)
            ? optionsOrAtlas
            : ({ atlas: optionsOrAtlas, text: text, layoutOptions: layoutOptions } as TextLayoutOptions);
        return this.api.plane(options);
    }
}
