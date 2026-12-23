import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { MaskAPI } from '../../../api/storyboard/MaskAPI';
import type { Mask as MaskModel } from '../../../models/storyboard/Mask';
import type { MaskLayerResult } from '../../../models/api/storyboard/MaskLayerResult';
import type { MaskSpriteResult } from '../../../models/api/storyboard/MaskSpriteResult';
import type { Storyboard } from '../../../models/storyboard/Storyboard';
import type { StoryboardSprite } from '../../../models/storyboard/StoryboardSprite';
import type { MaskLayerOptions, MaskSpriteOptions } from '../../options';
import { isMaskLayerOptions, isMaskSpriteOptions } from '../../options';

/**
 * The stateless osbClient `Mask` base client.
 */
export abstract class Mask {
    /** The stateless native bridge configuration resolved by the `Mask` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Mask` must be bound to a stateless native bridge.');
    }

    /** The generated `Mask` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Mask` must be bound to a stateless native bridge.');
    }

    /**
     * Mask every sprite of a storyboard layer.
     *
     * @param storyboard The storyboard.
     * @param layer The identifier of the layer whose sprites are masked.
     * @param mask The mask.
     *
     * @returns The masked storyboard
     */
    static layer(storyboard: Storyboard, layer: string, mask: MaskModel): MaskLayerResult;
    /**
     * Mask every sprite of a storyboard layer.
     *
     * @param storyboard The storyboard.
     * @param layer The identifier of the layer whose sprites are masked.
     * @param mask The mask.
     * @param options The remaining options (`options`).
     *
     * @returns The masked storyboard
     */
    static layer(storyboard: Storyboard, layer: string, mask: MaskModel, options?: Omit<MaskLayerOptions, 'storyboard' | 'layer' | 'mask'>): MaskLayerResult;
    /**
     * Mask every sprite of a storyboard layer.
     *
     * @param options `Mask.layer`.
     *
     * @returns The masked storyboard
     */
    static layer(options: MaskLayerOptions): MaskLayerResult;
    /**
     * Mask every sprite of a storyboard layer.
     *
     * @param options `Mask.layer`.
     *
     * @returns The masked storyboard
     */
    static layer(...args: unknown[]): MaskLayerResult {
        const options: MaskLayerOptions =
            args.length === 1 && isMaskLayerOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ storyboard: args[0], layer: args[1], mask: args[2] } as MaskLayerOptions)
            : args.length === 4
            ? ({ ...(args[3] as object | undefined), storyboard: args[0], layer: args[1], mask: args[2] } as MaskLayerOptions)
            : (() => {
                  throw new TypeError(`layer: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MaskAPI(this.configuration).layer(options));
    }

    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param sprite The sprite to mask.
     * @param mask The mask.
     *
     * @returns The masked sprite
     */
    static sprite(sprite: StoryboardSprite, mask: MaskModel): MaskSpriteResult;
    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param sprite The sprite to mask.
     * @param mask The mask.
     * @param options The remaining options (`options`).
     *
     * @returns The masked sprite
     */
    static sprite(sprite: StoryboardSprite, mask: MaskModel, options?: Omit<MaskSpriteOptions, 'sprite' | 'mask'>): MaskSpriteResult;
    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param options `Mask.sprite`.
     *
     * @returns The masked sprite
     */
    static sprite(options: MaskSpriteOptions): MaskSpriteResult;
    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param options `Mask.sprite`.
     *
     * @returns The masked sprite
     */
    static sprite(...args: unknown[]): MaskSpriteResult {
        const options: MaskSpriteOptions =
            args.length === 1 && isMaskSpriteOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ sprite: args[0], mask: args[1] } as MaskSpriteOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), sprite: args[0], mask: args[1] } as MaskSpriteOptions)
            : (() => {
                  throw new TypeError(`sprite: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new MaskAPI(this.configuration).sprite(options));
    }
}
