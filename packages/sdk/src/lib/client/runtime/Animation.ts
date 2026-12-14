import { AnimationAPI } from '../../api/AnimationAPI';
import type { AnimationMeta } from '../../models/AnimationMeta';
import type { FrameIndexResult } from '../../models/FrameIndexResult';
import type { SpriteTimeOptions } from '../options';
import { isSpriteTimeOptions } from '../options';

/**
 * The clean `Animation` client.
 */
export class Animation {
    constructor(
        private readonly api: AnimationAPI,
        private readonly layer: number,
        private readonly sprite: number
    ) {}

    static instanceOf(value: unknown): value is Animation {
        return value instanceof Animation;
    }

    /**
     * A sprite handle pair plus a sample time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The active animation frame
     */
    async frameAt(time: number): Promise<FrameIndexResult>;
    /**
     * A sprite handle pair plus a sample time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The active animation frame
     */
    async frameAt(options: SpriteTimeOptions): Promise<FrameIndexResult>;
    async frameAt(optionsOrTime?: SpriteTimeOptions | number): Promise<FrameIndexResult> {
        const options: SpriteTimeOptions = isSpriteTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as SpriteTimeOptions);
        return this.api.frameAt({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * A sprite handle pair.
     *
     * @returns The sprite's animation metadata
     */
    async info(): Promise<AnimationMeta> {
        return this.api.info({ layer: this.layer, sprite: this.sprite });
    }
}
