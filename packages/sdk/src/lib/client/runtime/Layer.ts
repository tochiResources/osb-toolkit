import { LayerAPI } from '../../api/LayerAPI';
import type { OsbLayer } from '../../models/OsbLayer';
import type { OsbLoopType } from '../../models/OsbLoopType';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { SamplesResult } from '../../models/SamplesResult';
import type { SegmentIndexesResult } from '../../models/SegmentIndexesResult';
import type { SpritesResult } from '../../models/SpritesResult';
import type { Vector2 } from '../../models/Vector2';
import type { AnimationAPI } from '../../api/AnimationAPI';
import type { SampleAPI } from '../../api/SampleAPI';
import type { SpriteAPI } from '../../api/SpriteAPI';
import { Animation } from './Animation';
import { Sample } from './Sample';
import { Sprite } from './Sprite';
import type { CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, SegmentAddIndexOptions, SegmentChangePositionOptions, SegmentReverseDepthOptions } from '../options';
import { isCreateAnimationOptions, isCreateSampleOptions, isCreateSpriteOptions, isSegmentAddIndexOptions, isSegmentChangePositionOptions, isSegmentReverseDepthOptions } from '../options';

/**
 * The osbClient `Layer` client.
 */
export class Layer {
    /**
     * Creates a new `Layer` client.
     */
    constructor(
        private readonly api: LayerAPI,
        private readonly spriteApi: SpriteAPI,
        private readonly animationApi: AnimationAPI,
        private readonly sampleApi: SampleAPI,
        private readonly handle: number
    ) {}

    /**
     * Returns whether `value` is a `Layer` instance.
     */
    static instanceOf(value: unknown): value is Layer {
        return value instanceof Layer;
    }

    /**
     * Acknowledged
     *
     * @param index The index to record.
     *
     * @returns Acknowledged
     */
    async addIndex(index: number): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options Record a depth index on a segment.
     *
     * @returns Acknowledged
     */
    async addIndex(options: SegmentAddIndexOptions): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options Record a depth index on a segment.
     *
     * @returns Acknowledged
     */
    async addIndex(optionsOrIndex?: SegmentAddIndexOptions | number): Promise<void> {
        const options: SegmentAddIndexOptions = isSegmentAddIndexOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex } as SegmentAddIndexOptions);
        await this.api.addIndex({ layer: this.handle, ...options });
    }

    /**
     * Acknowledged
     *
     * @param osbLayer The destination osu! layer.
     *
     * @returns Acknowledged
     */
    async changePosition(osbLayer: OsbLayer): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options Move a segment to another osu! layer (`ChangePosition`).
     *
     * @returns Acknowledged
     */
    async changePosition(options: SegmentChangePositionOptions): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options Move a segment to another osu! layer (`ChangePosition`).
     *
     * @returns Acknowledged
     */
    async changePosition(optionsOrOsbLayer?: SegmentChangePositionOptions | OsbLayer): Promise<void> {
        const options: SegmentChangePositionOptions = isSegmentChangePositionOptions(optionsOrOsbLayer)
            ? optionsOrOsbLayer
            : ({ osbLayer: optionsOrOsbLayer } as SegmentChangePositionOptions);
        await this.api.changePosition({ layer: this.handle, ...options });
    }

    /**
     * The number of sprites removed
     *
     * @returns The number of sprites removed
     */
    async clean(): Promise<number> {
        return (await this.api.clean({ layer: this.handle })).removed;
    }

    /**
     * The new animation handle
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @returns The new animation handle
     */
    async createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Promise<Animation>;
    /**
     * The new animation handle
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @returns The new animation handle
     */
    async createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: string | null): Promise<Animation>;
    /**
     * The new animation handle
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle
     */
    async createAnimation(options: CreateAnimationOptions): Promise<Animation>;
    /**
     * The new animation handle
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle
     */
    async createAnimation(optionsOrPath?: CreateAnimationOptions | string, frames?: number, frameDelay?: number, loopType?: OsbLoopType, origin?: OsbOrigin, position?: Vector2, layer?: string | null): Promise<Animation> {
        const options: CreateAnimationOptions = isCreateAnimationOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, frames: frames, frameDelay: frameDelay, loopType: loopType, origin: origin, position: position, layer: layer } as CreateAnimationOptions);
        const handle = await this.api.createAnimation({ layerHandle: this.handle, ...options });
        return new Animation(this.animationApi, this.spriteApi, handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * The new sample handle
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle
     */
    async createSample(path: string, time: number): Promise<Sample>;
    /**
     * The new sample handle
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The new sample handle
     */
    async createSample(path: string, time: number, volume: number | null): Promise<Sample>;
    /**
     * The new sample handle
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @returns The new sample handle
     */
    async createSample(path: string, time: number, volume: number | null, layer: string | null): Promise<Sample>;
    /**
     * The new sample handle
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle
     */
    async createSample(options: CreateSampleOptions): Promise<Sample>;
    /**
     * The new sample handle
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle
     */
    async createSample(optionsOrPath?: CreateSampleOptions | string, time?: number, volume?: number | null, layer?: string | null): Promise<Sample> {
        const options: CreateSampleOptions = isCreateSampleOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, time: time, volume: volume, layer: layer } as CreateSampleOptions);
        const handle = await this.api.createSample({ layerHandle: this.handle, ...options });
        return new Sample(this.sampleApi, handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * The new segment handle
     *
     * @returns The new segment handle
     */
    async createSegment(): Promise<Layer> {
        const handle = await this.api.createSegment({ layer: this.handle });
        return new Layer(this.api, this.spriteApi, this.animationApi, this.sampleApi, handle.layer ?? this.handle);
    }

    /**
     * The new sprite handle
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle
     */
    async createSprite(path: string, origin: OsbOrigin): Promise<Sprite>;
    /**
     * The new sprite handle
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The `position` value.
     *
     * @returns The new sprite handle
     */
    async createSprite(path: string, origin: OsbOrigin, position: Vector2 | null): Promise<Sprite>;
    /**
     * The new sprite handle
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The `position` value.
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @returns The new sprite handle
     */
    async createSprite(path: string, origin: OsbOrigin, position: Vector2 | null, layer: string | null): Promise<Sprite>;
    /**
     * The new sprite handle
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle
     */
    async createSprite(options: CreateSpriteOptions): Promise<Sprite>;
    /**
     * The new sprite handle
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle
     */
    async createSprite(optionsOrPath?: CreateSpriteOptions | string, origin?: OsbOrigin, position?: Vector2 | null, layer?: string | null): Promise<Sprite> {
        const options: CreateSpriteOptions = isCreateSpriteOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, origin: origin, position: position, layer: layer } as CreateSpriteOptions);
        const handle = await this.api.createSprite({ layerHandle: this.handle, ...options });
        return new Sprite(this.spriteApi, handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * The remaining top-level layer count
     *
     * @returns The remaining top-level layer count
     */
    async discard(): Promise<number> {
        return (await this.api.discard({ layer: this.handle })).layerCount;
    }

    /**
     * Whether the sprite was discarded
     *
     * @param sprite The sprite handle.
     *
     * @returns Whether the sprite was discarded
     */
    async discardSprite(sprite: number): Promise<boolean> {
        return (await this.api.discardSprite({ layer: this.handle, sprite })).value;
    }

    /**
     * The segment's indexes and bounds
     *
     * @returns The segment's indexes and bounds
     */
    async indexes(): Promise<SegmentIndexesResult> {
        return this.api.indexes({ layer: this.handle });
    }

    /**
     * Acknowledged
     *
     * @returns Acknowledged
     */
    async moveToBottom(): Promise<void> {
        await this.api.moveToBottom({ layer: this.handle });
    }

    /**
     * Acknowledged
     *
     * @returns Acknowledged
     */
    async moveToTop(): Promise<void> {
        await this.api.moveToTop({ layer: this.handle });
    }

    /**
     * Acknowledged
     *
     * @param value Whether children are emitted in reverse order.
     *
     * @returns Acknowledged
     */
    async reverseDepth(value: boolean): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options Set a segment's reverse-depth flag.
     *
     * @returns Acknowledged
     */
    async reverseDepth(options: SegmentReverseDepthOptions): Promise<void>;
    /**
     * Acknowledged
     *
     * @param options Set a segment's reverse-depth flag.
     *
     * @returns Acknowledged
     */
    async reverseDepth(optionsOrValue?: SegmentReverseDepthOptions | boolean): Promise<void> {
        const options: SegmentReverseDepthOptions = isSegmentReverseDepthOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as SegmentReverseDepthOptions);
        await this.api.reverseDepth({ layer: this.handle, ...options });
    }

    /**
     * The layer's sound samples
     *
     * @returns The layer's sound samples
     */
    async samples(): Promise<SamplesResult> {
        return this.api.samples({ layer: this.handle });
    }

    /**
     * The layer's sprites
     *
     * @returns The layer's sprites
     */
    async sprites(): Promise<SpritesResult> {
        return this.api.sprites({ layer: this.handle });
    }
}
