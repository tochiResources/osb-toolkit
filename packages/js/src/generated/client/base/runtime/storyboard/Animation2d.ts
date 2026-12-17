import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Animation2dAPI } from '../../../../api/storyboard/Animation2dAPI';
import { Sprite2d as Sprite2dBase } from './Sprite2d';
import type { Animation2dInfo } from '../../../../models/storyboard/Animation2dInfo';
import type { Animation2dState } from '../../../../models/storyboard/Animation2dState';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { Color4 } from '../../../../models/color/Color4';
import type { IntResult } from '../../../../models/api/core/IntResult';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { OptionalStringResult } from '../../../../models/api/core/OptionalStringResult';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Object2dConfigureOptions, Object2dStateOptions, Object2dTimeOptions } from '../../../options';
import { isObject2dConfigureOptions, isObject2dStateOptions, isObject2dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Animation2d` base client.
 */
export abstract class Animation2d extends Sprite2dBase implements Disposable {
    /** Creates a new `Animation2d` base client. */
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
     * Return the 2d animation's active frame index at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    async animationFrameAt(time: number): Promise<IntResult>;
    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    async animationFrameAt(options: Object2dTimeOptions): Promise<IntResult>;
    /**
     * Return the 2d animation's active frame index at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame index at a time.
     */
    async animationFrameAt(optionsOrTime?: Object2dTimeOptions | number): Promise<IntResult> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return new Animation2dAPI(this.configuration).animationFrameAt({ ...options, object: this.value } as Parameters<Animation2dAPI['animationFrameAt']>[0]);
    }

    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    async animationFrameTexturePathAt(time: number): Promise<OptionalStringResult>;
    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    async animationFrameTexturePathAt(options: Object2dTimeOptions): Promise<OptionalStringResult>;
    /**
     * Return the 2d animation's active frame texture path at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation's active frame texture path at a time.
     */
    async animationFrameTexturePathAt(optionsOrTime?: Object2dTimeOptions | number): Promise<OptionalStringResult> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return new Animation2dAPI(this.configuration).animationFrameTexturePathAt({ ...options, object: this.value } as Parameters<Animation2dAPI['animationFrameTexturePathAt']>[0]);
    }

    /**
     * Configure the 2d animation sprite's state and return its information.
     *
     * @returns Configure the 2d animation sprite's state and return its information.
     */
    async configure(options: Object2dConfigureOptions): Promise<Animation2dInfo> {
        return new Animation2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Animation2dAPI['configure']>[0]);
    }

    /**
     * Return the effective end time of the 2d animation sprite.
     *
     * @returns Return the effective end time of the 2d animation sprite.
     */
    async endTime(): Promise<number> {
        return (await new Animation2dAPI(this.configuration).endTime({ object: this.value } as Parameters<Animation2dAPI['endTime']>[0])).value;
    }

    /**
     * Return the 2d animation frame active at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    async frameAt(time: number): Promise<IntResult>;
    /**
     * Return the 2d animation frame active at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    async frameAt(options: Object2dTimeOptions): Promise<IntResult>;
    /**
     * Return the 2d animation frame active at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d animation frame active at a time.
     */
    async frameAt(optionsOrTime?: Object2dTimeOptions | number): Promise<IntResult> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return new Animation2dAPI(this.configuration).frameAt({ ...options, object: this.value } as Parameters<Animation2dAPI['frameAt']>[0]);
    }

    /**
     * Return the 2d animation sprite's identity, animation and frame information.
     *
     * @returns Return the 2d animation sprite's identity, animation and frame information.
     */
    async info(): Promise<Animation2dInfo> {
        return new Animation2dAPI(this.configuration).info({ object: this.value } as Parameters<Animation2dAPI['info']>[0]);
    }

    /**
     * Return one 2d animation loop duration in milliseconds.
     *
     * @returns Return one 2d animation loop duration in milliseconds.
     */
    async loopDuration(): Promise<number> {
        return (await new Animation2dAPI(this.configuration).loopDuration({ object: this.value } as Parameters<Animation2dAPI['loopDuration']>[0])).value;
    }

    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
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
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(options: Object2dConfigureOptions): Promise<Animation2dInfo>;
    /**
     * Update the 2d animation sprite's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d animation sprite's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object2dConfigureOptions | boolean | null, anchor?: Vector2 | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Channel2d | null, exclude?: boolean | null, faces?: MeshFace[], flipH?: boolean | null, flipV?: boolean | null, layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, origin?: OsbOrigin | null, points?: Channel2d[], position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null, start?: Channel2d | null, texturePath?: string | null, thickness?: Channel2d | null, vertices?: Vector2[]): Promise<Animation2dInfo> {
        const options: Object2dConfigureOptions = isObject2dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, anchor: anchor, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, flipH: flipH, flipV: flipV, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, origin: origin, points: points, position: position, rotation: rotation, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices } as Object2dConfigureOptions);
        return new Animation2dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Animation2dAPI['setInitialState']>[0]);
    }

    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    async stateAt(time: number): Promise<Animation2dState>;
    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    async stateAt(options: Object2dStateOptions): Promise<Animation2dState>;
    /**
     * Sample the 2d animation sprite's state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d animation sprite's state at a time.
     */
    async stateAt(optionsOrTime?: Object2dStateOptions | number): Promise<Animation2dState> {
        const options: Object2dStateOptions = isObject2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dStateOptions);
        return new Animation2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Animation2dAPI['stateAt']>[0]);
    }
}
