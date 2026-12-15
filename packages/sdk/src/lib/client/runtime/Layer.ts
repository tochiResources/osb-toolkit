import { LayerAPI } from '../../api/LayerAPI';
import type { GroupIndexesResult } from '../../models/GroupIndexesResult';
import type { OsbLayer } from '../../models/OsbLayer';
import type { OsbLoopType } from '../../models/OsbLoopType';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { SamplesResult } from '../../models/SamplesResult';
import type { SpritesResult } from '../../models/SpritesResult';
import type { Vector2 } from '../../models/Vector2';
import type { AnimationAPI } from '../../api/AnimationAPI';
import type { SampleAPI } from '../../api/SampleAPI';
import type { SpriteAPI } from '../../api/SpriteAPI';
import { Animation } from './Animation';
import { Sample } from './Sample';
import { Sprite } from './Sprite';
import { GroupAPI } from '../../api/GroupAPI';
import { Group } from './Group';
import type { CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, GroupAddIndexOptions, GroupChangePositionOptions, GroupReverseDepthOptions } from '../options';
import { isCreateAnimationOptions, isCreateSampleOptions, isCreateSpriteOptions, isGroupAddIndexOptions, isGroupChangePositionOptions, isGroupReverseDepthOptions } from '../options';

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
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param index The index to record.
     *
     * @returns The depth index was recorded on the layer or group
     */
    async addIndex(index: number): Promise<void>;
    /**
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the layer or group
     */
    async addIndex(options: GroupAddIndexOptions): Promise<void>;
    /**
     * Record a depth index on the layer or group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the layer or group
     */
    async addIndex(optionsOrIndex?: GroupAddIndexOptions | number): Promise<void> {
        const options: GroupAddIndexOptions = isGroupAddIndexOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex } as GroupAddIndexOptions);
        await this.api.addIndex({ layer: this.handle, ...options });
    }

    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param osbLayer The destination osu! layer.
     *
     * @returns The layer or group was moved to the requested osu! layer
     */
    async changePosition(osbLayer: OsbLayer): Promise<void>;
    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The layer or group was moved to the requested osu! layer
     */
    async changePosition(options: GroupChangePositionOptions): Promise<void>;
    /**
     * Move the layer or group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The layer or group was moved to the requested osu! layer
     */
    async changePosition(optionsOrOsbLayer?: GroupChangePositionOptions | OsbLayer): Promise<void> {
        const options: GroupChangePositionOptions = isGroupChangePositionOptions(optionsOrOsbLayer)
            ? optionsOrOsbLayer
            : ({ osbLayer: optionsOrOsbLayer } as GroupChangePositionOptions);
        await this.api.changePosition({ layer: this.handle, ...options });
    }

    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @returns The new animation handle on the layer or group
     */
    async createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Promise<Animation>;
    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @returns The new animation handle on the layer or group
     */
    async createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: string | null): Promise<Animation>;
    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle on the layer or group
     */
    async createAnimation(options: CreateAnimationOptions): Promise<Animation>;
    /**
     * Create an animation sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle on the layer or group
     */
    async createAnimation(optionsOrPath?: CreateAnimationOptions | string, frames?: number, frameDelay?: number, loopType?: OsbLoopType, origin?: OsbOrigin, position?: Vector2, layer?: string | null): Promise<Animation> {
        const options: CreateAnimationOptions = isCreateAnimationOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, frames: frames, frameDelay: frameDelay, loopType: loopType, origin: origin, position: position, layer: layer } as CreateAnimationOptions);
        const handle = await this.api.createAnimation({ layerHandle: this.handle, ...options });
        return new Animation(this.animationApi, this.spriteApi, handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create a nested child group under this layer or group and return its handle.
     *
     * @returns The created group handle inside the parent group
     */
    async createGroup(): Promise<Group> {
        const handle = await this.api.createGroup({ layer: this.handle });
        return new Group(new GroupAPI((this.api as any).configuration), this.spriteApi, this.animationApi, this.sampleApi, handle.layer ?? this.handle);
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle on the layer or group
     */
    async createSample(path: string, time: number): Promise<Sample>;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The new sample handle on the layer or group
     */
    async createSample(path: string, time: number, volume: number | null): Promise<Sample>;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @returns The new sample handle on the layer or group
     */
    async createSample(path: string, time: number, volume: number | null, layer: string | null): Promise<Sample>;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle on the layer or group
     */
    async createSample(options: CreateSampleOptions): Promise<Sample>;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle on the layer or group
     */
    async createSample(optionsOrPath?: CreateSampleOptions | string, time?: number, volume?: number | null, layer?: string | null): Promise<Sample> {
        const options: CreateSampleOptions = isCreateSampleOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, time: time, volume: volume, layer: layer } as CreateSampleOptions);
        const handle = await this.api.createSample({ layerHandle: this.handle, ...options });
        return new Sample(this.sampleApi, handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle on the layer or group
     */
    async createSprite(path: string, origin: OsbOrigin): Promise<Sprite>;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     *
     * @returns The new sprite handle on the layer or group
     */
    async createSprite(path: string, origin: OsbOrigin, position: Vector2 | null): Promise<Sprite>;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     * @param layer The target layer name (omitted when `layerHandle` is set).
     *
     * @returns The new sprite handle on the layer or group
     */
    async createSprite(path: string, origin: OsbOrigin, position: Vector2 | null, layer: string | null): Promise<Sprite>;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle on the layer or group
     */
    async createSprite(options: CreateSpriteOptions): Promise<Sprite>;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle on the layer or group
     */
    async createSprite(optionsOrPath?: CreateSpriteOptions | string, origin?: OsbOrigin, position?: Vector2 | null, layer?: string | null): Promise<Sprite> {
        const options: CreateSpriteOptions = isCreateSpriteOptions(optionsOrPath)
            ? optionsOrPath
            : ({ path: optionsOrPath, origin: origin, position: position, layer: layer } as CreateSpriteOptions);
        const handle = await this.api.createSprite({ layerHandle: this.handle, ...options });
        return new Sprite(this.spriteApi, handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Discard the layer or group and its contents from the storyboard, returning the top-level layer count.
     *
     * @returns The remaining top-level layer count
     */
    async discard(): Promise<number> {
        return (await this.api.discard({ layer: this.handle })).layerCount;
    }

    /**
     * Exclude a sprite from storyboard output and report whether it existed.
     *
     * @param sprite The sprite handle.
     *
     * @returns Whether the sprite was discarded
     */
    async discardSprite(sprite: number): Promise<boolean> {
        return (await this.api.discardSprite({ layer: this.handle, sprite })).value;
    }

    /**
     * Flush zero-duration sprites from the layer or group and return the removed count.
     *
     * @returns The number of sprites removed
     */
    async flush(): Promise<number> {
        return (await this.api.flush({ layer: this.handle })).removed;
    }

    /**
     * Return the layer or group's recorded depth indexes with their lowest and highest bounds.
     *
     * @returns The layer or group's indexes and bounds
     */
    async indexes(): Promise<GroupIndexesResult> {
        return this.api.indexes({ layer: this.handle });
    }

    /**
     * Move the layer or group first among its siblings so it draws below them.
     *
     * @returns The layer or group was moved to draw below its siblings
     */
    async moveToBottom(): Promise<void> {
        await this.api.moveToBottom({ layer: this.handle });
    }

    /**
     * Move the layer or group last among its siblings so it draws above them.
     *
     * @returns The layer or group was moved to draw above its siblings
     */
    async moveToTop(): Promise<void> {
        await this.api.moveToTop({ layer: this.handle });
    }

    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param value Whether children are emitted in reverse order.
     *
     * @returns The layer or group reverse-depth flag was updated
     */
    async reverseDepth(value: boolean): Promise<void>;
    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The layer or group reverse-depth flag was updated
     */
    async reverseDepth(options: GroupReverseDepthOptions): Promise<void>;
    /**
     * Set whether the layer or group emits its children in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The layer or group reverse-depth flag was updated
     */
    async reverseDepth(optionsOrValue?: GroupReverseDepthOptions | boolean): Promise<void> {
        const options: GroupReverseDepthOptions = isGroupReverseDepthOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as GroupReverseDepthOptions);
        await this.api.reverseDepth({ layer: this.handle, ...options });
    }

    /**
     * Return the sound samples attached to the layer or group.
     *
     * @returns The layer or group's sound samples
     */
    async samples(): Promise<SamplesResult> {
        return this.api.samples({ layer: this.handle });
    }

    /**
     * Return the sprites attached to the layer or group.
     *
     * @returns The layer or group's sprites
     */
    async sprites(): Promise<SpritesResult> {
        return this.api.sprites({ layer: this.handle });
    }
}
