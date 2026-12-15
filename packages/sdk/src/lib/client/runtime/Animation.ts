import { AnimationAPI } from '../../api/AnimationAPI';
import type { FrameIndexResult } from '../../models/FrameIndexResult';
import type { SpriteInfo } from '../../models/SpriteInfo';
import type { SpriteAPI } from '../../api/SpriteAPI';
import { Sprite } from './Sprite';
import type { SpriteTimeOptions } from '../options';
import { isSpriteTimeOptions } from '../options';

/**
 * The osbClient `Animation` client.
 */
export class Animation extends Sprite {
    /**
     * Creates a new `Animation` client.
     */
    constructor(
        private readonly animationApi: AnimationAPI,
        sprites: SpriteAPI,
        layer: number,
        sprite: number
    ) {
        super(sprites, layer, sprite);
    }

    /**
     * Returns whether `value` is a `Animation` instance.
     */
    static instanceOf(value: unknown): value is Animation {
        return value instanceof Animation;
    }

    /**
     * Return the effective end time of the animation sprite in milliseconds.
     *
     * @returns The animation's effective end time in milliseconds
     */
    async endTime(): Promise<number> {
        return (await this.animationApi.endTime({ layer: this.layer, sprite: this.sprite })).value;
    }

    /**
     * Return the frame index active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The active animation frame
     */
    async frameAt(time: number): Promise<FrameIndexResult>;
    /**
     * Return the frame index active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The active animation frame
     */
    async frameAt(options: SpriteTimeOptions): Promise<FrameIndexResult>;
    /**
     * Return the frame index active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The active animation frame
     */
    async frameAt(optionsOrTime?: SpriteTimeOptions | number): Promise<FrameIndexResult> {
        const options: SpriteTimeOptions = isSpriteTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as SpriteTimeOptions);
        return this.animationApi.frameAt({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Return the animation sprite's initial state and frame metadata.
     *
     * @returns The animation sprite's initial state and animation metadata
     */
    async info(): Promise<SpriteInfo> {
        return this.animationApi.info({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Return the duration of one complete animation loop in milliseconds.
     *
     * @returns The duration of one animation loop in milliseconds
     */
    async loopDuration(): Promise<number> {
        return (await this.animationApi.loopDuration({ layer: this.layer, sprite: this.sprite })).value;
    }

    /**
     * Return the frame-numbered texture path active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The frame-numbered texture path at the time
     */
    async texturePathAt(time: number): Promise<string>;
    /**
     * Return the frame-numbered texture path active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The frame-numbered texture path at the time
     */
    async texturePathAt(options: SpriteTimeOptions): Promise<string>;
    /**
     * Return the frame-numbered texture path active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The frame-numbered texture path at the time
     */
    async texturePathAt(optionsOrTime?: SpriteTimeOptions | number): Promise<string> {
        const options: SpriteTimeOptions = isSpriteTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as SpriteTimeOptions);
        return (await this.animationApi.texturePathAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }
}
