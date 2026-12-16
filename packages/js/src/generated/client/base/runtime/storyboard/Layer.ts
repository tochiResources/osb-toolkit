import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { LayerAPI } from '../../../../api/storyboard/LayerAPI';
import type { GroupIndexesResult } from '../../../../models/api/storyboard/GroupIndexesResult';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbLoopType } from '../../../../models/core/OsbLoopType';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { SamplesResult } from '../../../../models/api/storyboard/SamplesResult';
import type { SpritesResult } from '../../../../models/api/storyboard/SpritesResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Animation } from '../../../runtime/storyboard/Animation';
import type { Group } from '../../../runtime/storyboard/Group';
import type { Sample } from '../../../runtime/storyboard/Sample';
import type { Sprite } from '../../../runtime/storyboard/Sprite';
import type { CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, GroupAddIndexOptions, GroupChangePositionOptions, GroupReverseDepthOptions } from '../../../options';
import { isCreateAnimationOptions, isCreateSampleOptions, isCreateSpriteOptions, isGroupAddIndexOptions, isGroupChangePositionOptions, isGroupReverseDepthOptions } from '../../../options';

/**
 * The abstract osbClient `Layer` base client.
 */
export abstract class Layer implements Disposable {
    /** Creates a new `Layer` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: LayerAPI,
        readonly handle: number
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates the public sprite client for a layer/sprite handle pair. */
    protected abstract createSpriteClient(layer: number, sprite: number): Sprite;

    /** Creates the public animation client for a layer/sprite handle pair. */
    protected abstract createAnimationClient(layer: number, sprite: number): Animation;

    /** Creates the public sample client for a layer/sample handle pair. */
    protected abstract createSampleClient(layer: number, sample: number): Sample;

    /** Creates the public group client for a child group handle. */
    protected abstract createGroupClient(handle: number): Group;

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
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @returns The new animation handle on the layer or group
     */
    async createAnimation(layer: Layer | OsbLayer | string, path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Promise<Animation>;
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
     * @param layer The target layer name.
     *
     * @returns The new animation handle on the layer or group
     */
    async createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: Layer | OsbLayer | string | null): Promise<Animation>;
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
    async createAnimation(optionsOrPath?: CreateAnimationOptions | Layer | string, frames?: number | string, frameDelay?: number, loopType?: OsbLoopType | number, origin?: OsbOrigin | OsbLoopType, position?: Vector2 | OsbOrigin, layer?: Layer | OsbLayer | string | Vector2 | null): Promise<Animation> {
        const firstValue = optionsOrPath as unknown;
        let options: CreateAnimationOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: frames as string, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else if (typeof firstValue === 'string' && typeof frames === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: frames, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else {
            options = isCreateAnimationOptions(firstValue) ? firstValue : ({ path: firstValue, frames: frames as number, frameDelay: frameDelay as number, loopType: loopType as OsbLoopType, origin: origin as OsbOrigin, position: position as Vector2, layer: layer as Layer | OsbLayer | string | null } as CreateAnimationOptions);
        }
        const handle = await this.api.createAnimation((() => {
            const layerValue = (options as CreateAnimationOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateAnimationOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<LayerAPI['createAnimation']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<LayerAPI['createAnimation']>[0];
        })());
        return this.createAnimationClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create a nested child group under this layer or group and return its handle.
     *
     * @returns The created group handle inside the parent group
     */
    async createGroup(): Promise<Group> {
        const handle = await this.api.createGroup({ layer: this.handle });
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle on the layer or group
     */
    async createSample(layer: Layer | OsbLayer | string, path: string, time: number): Promise<Sample>;
    /**
     * Create a sound sample on a layer or group and return its layer/sample handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (0..=100).
     *
     * @returns The new sample handle on the layer or group
     */
    async createSample(layer: Layer | OsbLayer | string, path: string, time: number, volume: number | null): Promise<Sample>;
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
     * @param layer The target layer name.
     *
     * @returns The new sample handle on the layer or group
     */
    async createSample(path: string, time: number, volume: number | null, layer: Layer | OsbLayer | string | null): Promise<Sample>;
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
    async createSample(optionsOrPath?: CreateSampleOptions | Layer | string, time?: number | string, volume?: number | null, layer?: Layer | OsbLayer | string | number | null): Promise<Sample> {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSampleOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: time as string, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else if (typeof firstValue === 'string' && typeof time === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: time, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else {
            options = isCreateSampleOptions(firstValue) ? firstValue : ({ path: firstValue, time: time as number, volume: volume as number | null, layer: layer as Layer | OsbLayer | string | null } as CreateSampleOptions);
        }
        const handle = await this.api.createSample((() => {
            const layerValue = (options as CreateSampleOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSampleOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<LayerAPI['createSample']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<LayerAPI['createSample']>[0];
        })());
        return this.createSampleClient(handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle on the layer or group
     */
    async createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin): Promise<Sprite>;
    /**
     * Create a sprite on a layer or group and return its layer/sprite handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite default.
     *
     * @returns The new sprite handle on the layer or group
     */
    async createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin, position: Vector2 | null): Promise<Sprite>;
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
     * @param layer The target layer name.
     *
     * @returns The new sprite handle on the layer or group
     */
    async createSprite(path: string, origin: OsbOrigin, position: Vector2 | null, layer: Layer | OsbLayer | string | null): Promise<Sprite>;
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
    async createSprite(optionsOrPath?: CreateSpriteOptions | Layer | string, origin?: OsbOrigin | string, position?: Vector2 | string | null, layer?: Layer | OsbLayer | string | Vector2 | null): Promise<Sprite> {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSpriteOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { path: origin as string, origin: position as OsbOrigin, layer: firstValue as Layer, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else if (typeof firstValue === 'string' && typeof origin === 'string' && typeof position === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: origin, origin: position as OsbOrigin, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else {
            options = isCreateSpriteOptions(firstValue) ? firstValue : ({ path: firstValue, origin: origin as OsbOrigin, position: position as Vector2 | null, layer: layer as Layer | OsbLayer | string | null } as CreateSpriteOptions);
        }
        const handle = await this.api.createSprite((() => {
            const layerValue = (options as CreateSpriteOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSpriteOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<LayerAPI['createSprite']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<LayerAPI['createSprite']>[0];
        })());
        return this.createSpriteClient(handle.layer ?? this.handle, handle.sprite ?? 0);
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
