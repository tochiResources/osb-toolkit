import type { Configuration } from '../../../runtime';
import { MaskAPI } from '../../../api/storyboard/MaskAPI';
import { syncBridgeCall } from '../../../bridge';
import type { Mask as MaskModel } from '../../../models/storyboard/Mask';
import type { MaskLayerResult } from '../../../models/api/storyboard/MaskLayerResult';
import type { MaskSpriteResult } from '../../../models/api/storyboard/MaskSpriteResult';
import type { Storyboard } from '../../../models/storyboard/Storyboard';
import type { StoryboardSprite } from '../../../models/storyboard/StoryboardSprite';
import { MaskLayerRequestToJSON } from '../../../models/api/storyboard/MaskLayerRequest';
import { MaskLayerResultFromJSON } from '../../../models/api/storyboard/MaskLayerResult';
import { MaskSpriteRequestToJSON } from '../../../models/api/storyboard/MaskSpriteRequest';
import { MaskSpriteResultFromJSON } from '../../../models/api/storyboard/MaskSpriteResult';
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
    static async layer(storyboard: Storyboard, layer: string, mask: MaskModel): Promise<MaskLayerResult>;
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
    static async layer(storyboard: Storyboard, layer: string, mask: MaskModel, options?: Omit<MaskLayerOptions, 'storyboard' | 'layer' | 'mask'>): Promise<MaskLayerResult>;
    /**
     * Mask every sprite of a storyboard layer.
     *
     * @param options `Mask.layer`.
     *
     * @returns The masked storyboard
     */
    static async layer(options: MaskLayerOptions): Promise<MaskLayerResult>;
    /**
     * Mask every sprite of a storyboard layer.
     *
     * @param options `Mask.layer`.
     *
     * @returns The masked storyboard
     */
    static async layer(...args: unknown[]): Promise<MaskLayerResult> {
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
        return new MaskAPI(this.configuration).layer(options);
    }

    /**
     * Mask every sprite of a storyboard layer.
     *
     * Synchronous variant of `layer`.
     *
     * @param storyboard The storyboard.
     * @param layer The identifier of the layer whose sprites are masked.
     * @param mask The mask.
     *
     * @returns The masked storyboard
     */
    static layerSync(storyboard: Storyboard, layer: string, mask: MaskModel): MaskLayerResult;
    /**
     * Mask every sprite of a storyboard layer.
     *
     * Synchronous variant of `layer`.
     *
     * @param storyboard The storyboard.
     * @param layer The identifier of the layer whose sprites are masked.
     * @param mask The mask.
     * @param options The remaining options (`options`).
     *
     * @returns The masked storyboard
     */
    static layerSync(storyboard: Storyboard, layer: string, mask: MaskModel, options?: Omit<MaskLayerOptions, 'storyboard' | 'layer' | 'mask'>): MaskLayerResult;
    /**
     * Mask every sprite of a storyboard layer.
     *
     * Synchronous variant of `layer`.
     *
     * @param options `Mask.layer`.
     *
     * @returns The masked storyboard
     */
    static layerSync(options: MaskLayerOptions): MaskLayerResult;
    /**
     * Mask every sprite of a storyboard layer.
     *
     * Synchronous variant of `layer`.
     *
     * @param options `Mask.layer`.
     *
     * @returns The masked storyboard
     */
    static layerSync(...args: unknown[]): MaskLayerResult {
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
        return syncBridgeCall(this.configuration, 'Mask.layer', MaskLayerRequestToJSON(options), MaskLayerResultFromJSON);
    }

    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param sprite The sprite to mask.
     * @param mask The mask.
     *
     * @returns The masked sprite
     */
    static async sprite(sprite: StoryboardSprite, mask: MaskModel): Promise<MaskSpriteResult>;
    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param sprite The sprite to mask.
     * @param mask The mask.
     * @param options The remaining options (`options`).
     *
     * @returns The masked sprite
     */
    static async sprite(sprite: StoryboardSprite, mask: MaskModel, options?: Omit<MaskSpriteOptions, 'sprite' | 'mask'>): Promise<MaskSpriteResult>;
    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param options `Mask.sprite`.
     *
     * @returns The masked sprite
     */
    static async sprite(options: MaskSpriteOptions): Promise<MaskSpriteResult>;
    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * @param options `Mask.sprite`.
     *
     * @returns The masked sprite
     */
    static async sprite(...args: unknown[]): Promise<MaskSpriteResult> {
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
        return new MaskAPI(this.configuration).sprite(options);
    }

    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * Synchronous variant of `sprite`.
     *
     * @param sprite The sprite to mask.
     * @param mask The mask.
     *
     * @returns The masked sprite
     */
    static spriteSync(sprite: StoryboardSprite, mask: MaskModel): MaskSpriteResult;
    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * Synchronous variant of `sprite`.
     *
     * @param sprite The sprite to mask.
     * @param mask The mask.
     * @param options The remaining options (`options`).
     *
     * @returns The masked sprite
     */
    static spriteSync(sprite: StoryboardSprite, mask: MaskModel, options?: Omit<MaskSpriteOptions, 'sprite' | 'mask'>): MaskSpriteResult;
    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * Synchronous variant of `sprite`.
     *
     * @param options `Mask.sprite`.
     *
     * @returns The masked sprite
     */
    static spriteSync(options: MaskSpriteOptions): MaskSpriteResult;
    /**
     * Mask a sprite with a rect, ellipse, polygon or alpha-ramp region by resampling its fades. The report says when only a bake can clip it.
     *
     * Synchronous variant of `sprite`.
     *
     * @param options `Mask.sprite`.
     *
     * @returns The masked sprite
     */
    static spriteSync(...args: unknown[]): MaskSpriteResult {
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
        return syncBridgeCall(this.configuration, 'Mask.sprite', MaskSpriteRequestToJSON(options), MaskSpriteResultFromJSON);
    }
}
