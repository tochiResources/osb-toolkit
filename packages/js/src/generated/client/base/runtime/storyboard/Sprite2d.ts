import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Sprite2dAPI } from '../../../../api/storyboard/Sprite2dAPI';
import { Node2d as Node2dBase } from './Node2d';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { Color4 } from '../../../../models/color/Color4';
import type { DOFSpriteInfo } from '../../../../models/storyboard/DOFSpriteInfo';
import type { Easing } from '../../../../models/easing/Easing';
import type { ExportSettings } from '../../../../models/optimize/ExportSettings';
import type { LODSpriteInfo } from '../../../../models/storyboard/LODSpriteInfo';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Sprite2dInfo } from '../../../../models/storyboard/Sprite2dInfo';
import type { Sprite2dState } from '../../../../models/storyboard/Sprite2dState';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Object2dAdditiveOptions, Object2dConfigureOptions, Object2dStateOptions, Object2dTimeOptions, Object2dWriteOsbOptions } from '../../../options';
import { isObject2dAdditiveOptions, isObject2dConfigureOptions, isObject2dStateOptions, isObject2dTimeOptions, isObject2dWriteOsbOptions } from '../../../options';

/**
 * The abstract osbClient `Sprite2d` base client.
 */
export abstract class Sprite2d extends Node2dBase implements Disposable {
    /** Creates a new `Sprite2d` base client. */
    constructor(
        configuration: Configuration,
        value: Object2d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Object2d & Node2d;

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(): Promise<void>;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param additive Whether additive blending is enabled.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(additive: boolean | null): Promise<void>;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param additive Whether additive blending is enabled.
     * @param easing The easing function.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(additive: boolean | null, easing: Easing): Promise<void>;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param additive Whether additive blending is enabled.
     * @param easing The easing function.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(additive: boolean | null, easing: Easing, endTime: number): Promise<void>;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param additive Whether additive blending is enabled.
     * @param easing The easing function.
     * @param endTime The command end time in milliseconds.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(additive: boolean | null, easing: Easing, endTime: number, startTime: number): Promise<void>;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param options An additive-blend mutation request for a 2D sprite.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(options: Object2dAdditiveOptions): Promise<void>;
    /**
     * Apply an additive-blend command to the 2d sprite.
     *
     * @param options An additive-blend mutation request for a 2D sprite.
     *
     * @returns Apply an additive-blend command to the 2d sprite.
     */
    async additive(optionsOrAdditive?: Object2dAdditiveOptions | boolean | null, easing?: Easing, endTime?: number, startTime?: number): Promise<void> {
        const options: Object2dAdditiveOptions = isObject2dAdditiveOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, easing: easing, endTime: endTime, startTime: startTime } as Object2dAdditiveOptions);
        await new Sprite2dAPI(this.configuration).additive({ ...options, object: this.value } as Parameters<Sprite2dAPI['additive']>[0]);
    }

    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    async additiveAt(time: number): Promise<boolean>;
    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    async additiveAt(options: Object2dTimeOptions): Promise<boolean>;
    /**
     * Return whether the 2d sprite is additive at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2d sprite is additive at a time.
     */
    async additiveAt(optionsOrTime?: Object2dTimeOptions | number): Promise<boolean> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Sprite2dAPI(this.configuration).additiveAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['additiveAt']>[0])).value;
    }

    /**
     * Configure the 2d sprite's state and flags and return its information.
     *
     * @returns Configure the 2d sprite's state and flags and return its information.
     */
    async configure(options: Object2dConfigureOptions): Promise<Sprite2dInfo> {
        return new Sprite2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Sprite2dAPI['configure']>[0]);
    }

    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    async dofAt(time: number): Promise<DOFSpriteInfo>;
    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    async dofAt(options: Object2dTimeOptions): Promise<DOFSpriteInfo>;
    /**
     * Return the 2d sprite's depth-of-field fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's depth-of-field fallback information at a time.
     */
    async dofAt(optionsOrTime?: Object2dTimeOptions | number): Promise<DOFSpriteInfo> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return new Sprite2dAPI(this.configuration).dofAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['dofAt']>[0]);
    }

    /**
     * Return the 2d sprite's identity, transform, texture and fallback information.
     *
     * @returns Return the 2d sprite's identity, transform, texture and fallback information.
     */
    async info(): Promise<Sprite2dInfo> {
        return new Sprite2dAPI(this.configuration).info({ object: this.value } as Parameters<Sprite2dAPI['info']>[0]);
    }

    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    async lodAt(time: number): Promise<LODSpriteInfo>;
    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    async lodAt(options: Object2dTimeOptions): Promise<LODSpriteInfo>;
    /**
     * Return the 2d sprite's level-of-detail fallback information at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's level-of-detail fallback information at a time.
     */
    async lodAt(optionsOrTime?: Object2dTimeOptions | number): Promise<LODSpriteInfo> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return new Sprite2dAPI(this.configuration).lodAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['lodAt']>[0]);
    }

    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     * @param vertices The mesh vertices.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(options: Object2dConfigureOptions): Promise<Sprite2dInfo>;
    /**
     * Update the 2d sprite's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d sprite's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object2dConfigureOptions | boolean | null, anchor?: Vector2 | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Channel2d | null, exclude?: boolean | null, faces?: MeshFace[], flipH?: boolean | null, flipV?: boolean | null, layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, origin?: OsbOrigin | null, points?: Channel2d[], position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null, start?: Channel2d | null, texturePath?: string | null, thickness?: Channel2d | null, vertices?: Vector2[]): Promise<Sprite2dInfo> {
        const options: Object2dConfigureOptions = isObject2dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, anchor: anchor, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, flipH: flipH, flipV: flipV, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, origin: origin, points: points, position: position, rotation: rotation, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices } as Object2dConfigureOptions);
        return new Sprite2dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Sprite2dAPI['setInitialState']>[0]);
    }

    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    async stateAt(time: number): Promise<Sprite2dState>;
    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    async stateAt(options: Object2dStateOptions): Promise<Sprite2dState>;
    /**
     * Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d sprite's full state including texture, additive, animation DOF and LOD at a time.
     */
    async stateAt(optionsOrTime?: Object2dStateOptions | number): Promise<Sprite2dState> {
        const options: Object2dStateOptions = isObject2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dStateOptions);
        return new Sprite2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Sprite2dAPI['stateAt']>[0]);
    }

    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    async texturePathAt(time: number): Promise<string>;
    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    async texturePathAt(options: Object2dTimeOptions): Promise<string>;
    /**
     * Return the 2d sprite's active texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d sprite's active texture path at a time.
     */
    async texturePathAt(optionsOrTime?: Object2dTimeOptions | number): Promise<string> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return (await new Sprite2dAPI(this.configuration).texturePathAt({ ...options, object: this.value } as Parameters<Sprite2dAPI['texturePathAt']>[0])).value;
    }

    /**
     * Write the 2d sprite as .osb text.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    async writeOsb(): Promise<string>;
    /**
     * Write the 2d sprite as .osb text.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    async writeOsb(exportSettings: ExportSettings | null): Promise<string>;
    /**
     * Write the 2d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 2D object.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    async writeOsb(options: Object2dWriteOsbOptions): Promise<string>;
    /**
     * Write the 2d sprite as .osb text.
     *
     * @param options A `.osb` write request for a 2D object.
     *
     * @returns Write the 2d sprite as .osb text.
     */
    async writeOsb(optionsOrExportSettings?: Object2dWriteOsbOptions | ExportSettings | null): Promise<string> {
        const options: Object2dWriteOsbOptions = isObject2dWriteOsbOptions(optionsOrExportSettings)
            ? optionsOrExportSettings
            : ({ exportSettings: optionsOrExportSettings } as Object2dWriteOsbOptions);
        return (await new Sprite2dAPI(this.configuration).writeOsb({ ...options, object: this.value } as Parameters<Sprite2dAPI['writeOsb']>[0])).value;
    }
}
