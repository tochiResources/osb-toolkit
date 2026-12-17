import type { Configuration } from '../../../../runtime';
import { TextAPI } from '../../../../api/text/TextAPI';
import type { GlyphAtlas } from '../../../../models/text/GlyphAtlas';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { TextLayoutResult } from '../../../../models/api/text/TextLayoutResult';
import type { TextOptions } from '../../../../models/text/TextOptions';
import type { TextLayoutOptions } from '../../../options';
import { isTextLayoutOptions } from '../../../options';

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
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @returns The laid-out glyphs
     */
    static async layout(atlas: GlyphAtlas, text: string): Promise<TextLayoutResult>;
    /**
     * Lay out text against a bitmap glyph atlas and return positioned glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @returns The laid-out glyphs
     */
    static async layout(atlas: GlyphAtlas, text: string, layoutOptions: TextOptions): Promise<TextLayoutResult>;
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
    static async layout(optionsOrAtlas?: TextLayoutOptions | GlyphAtlas, text?: string, layoutOptions?: TextOptions): Promise<TextLayoutResult> {
        const options: TextLayoutOptions = isTextLayoutOptions(optionsOrAtlas)
            ? optionsOrAtlas
            : ({ atlas: optionsOrAtlas, text: text, layoutOptions: layoutOptions } as TextLayoutOptions);
        return new TextAPI(this.configuration).layout(options);
    }

    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     *
     * @returns A text node ready for a scene
     */
    static async plane(atlas: GlyphAtlas, text: string): Promise<Node3d>;
    /**
     * Create a 3D text node ready to add to a scene from laid-out glyphs.
     *
     * @param atlas The glyph atlas.
     * @param text The text.
     * @param layoutOptions The layout options.
     *
     * @returns A text node ready for a scene
     */
    static async plane(atlas: GlyphAtlas, text: string, layoutOptions: TextOptions): Promise<Node3d>;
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
    static async plane(optionsOrAtlas?: TextLayoutOptions | GlyphAtlas, text?: string, layoutOptions?: TextOptions): Promise<Node3d> {
        const options: TextLayoutOptions = isTextLayoutOptions(optionsOrAtlas)
            ? optionsOrAtlas
            : ({ atlas: optionsOrAtlas, text: text, layoutOptions: layoutOptions } as TextLayoutOptions);
        return new TextAPI(this.configuration).plane(options);
    }
}
