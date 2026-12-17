import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Mesh2dAPI } from '../../../../api/storyboard/Mesh2dAPI';
import { Sprite2d as Sprite2dBase } from './Sprite2d';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { Color4 } from '../../../../models/color/Color4';
import type { Mesh2dInfo } from '../../../../models/storyboard/Mesh2dInfo';
import type { Mesh2dState } from '../../../../models/storyboard/Mesh2dState';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { MeshFacesResult } from '../../../../models/api/storyboard/MeshFacesResult';
import type { MeshMaterialsResult } from '../../../../models/api/storyboard/MeshMaterialsResult';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { Object2dState } from '../../../../models/storyboard/Object2dState';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { PointListResult } from '../../../../models/api/curve/PointListResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Mesh2dRotationFlipOptions, Object2dConfigureOptions, Object2dStateOptions, Object2dTimeOptions } from '../../../options';
import { isMesh2dRotationFlipOptions, isObject2dConfigureOptions, isObject2dStateOptions, isObject2dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Mesh2d` base client.
 */
export abstract class Mesh2d extends Sprite2dBase implements Disposable {
    /** Creates a new `Mesh2d` base client. */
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
     * Configure the 2d mesh's state and geometry and return its information.
     *
     * @returns Configure the 2d mesh's state and geometry and return its information.
     */
    async configure(options: Object2dConfigureOptions): Promise<Mesh2dInfo> {
        return new Mesh2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Mesh2dAPI['configure']>[0]);
    }

    /**
     * Return the 2d mesh's faces at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d mesh's faces at a time.
     */
    async facesAt(time: number): Promise<MeshFacesResult>;
    /**
     * Return the 2d mesh's faces at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's faces at a time.
     */
    async facesAt(options: Object2dTimeOptions): Promise<MeshFacesResult>;
    /**
     * Return the 2d mesh's faces at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's faces at a time.
     */
    async facesAt(optionsOrTime?: Object2dTimeOptions | number): Promise<MeshFacesResult> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return new Mesh2dAPI(this.configuration).facesAt({ ...options, object: this.value } as Parameters<Mesh2dAPI['facesAt']>[0]);
    }

    /**
     * Return the 2d mesh's identity, sprite, vertices, faces, materials, textures, shaders, maps and file-type information.
     *
     * @returns Return the 2d mesh's identity, sprite, vertices, faces, materials, textures, shaders, maps and file-type information.
     */
    async info(): Promise<Mesh2dInfo> {
        return new Mesh2dAPI(this.configuration).info({ object: this.value } as Parameters<Mesh2dAPI['info']>[0]);
    }

    /**
     * Return the 2d mesh's material map at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return the 2d mesh's material map at a time.
     */
    async materialsAt(time: number): Promise<MeshMaterialsResult>;
    /**
     * Return the 2d mesh's material map at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's material map at a time.
     */
    async materialsAt(options: Object2dTimeOptions): Promise<MeshMaterialsResult>;
    /**
     * Return the 2d mesh's material map at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return the 2d mesh's material map at a time.
     */
    async materialsAt(optionsOrTime?: Object2dTimeOptions | number): Promise<MeshMaterialsResult> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return new Mesh2dAPI(this.configuration).materialsAt({ ...options, object: this.value } as Parameters<Mesh2dAPI['materialsAt']>[0]);
    }

    /**
     * Sample the 2d mesh's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d mesh's points at a time.
     */
    async pointsAt(time: number): Promise<PointListResult>;
    /**
     * Sample the 2d mesh's points at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's points at a time.
     */
    async pointsAt(options: Object2dTimeOptions): Promise<PointListResult>;
    /**
     * Sample the 2d mesh's points at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's points at a time.
     */
    async pointsAt(optionsOrTime?: Object2dTimeOptions | number): Promise<PointListResult> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return new Mesh2dAPI(this.configuration).pointsAt({ ...options, object: this.value } as Parameters<Mesh2dAPI['pointsAt']>[0]);
    }

    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param state The state to update.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    async rotationFlip(state: Object2dState): Promise<Object2dState>;
    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param state The state to update.
     * @param flip Whether to negate the rotation.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    async rotationFlip(state: Object2dState, flip: boolean | null): Promise<Object2dState>;
    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param options A request to reflect a 2D mesh state across its local axes.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    async rotationFlip(options: Mesh2dRotationFlipOptions): Promise<Object2dState>;
    /**
     * Flip the rotation of a 2d mesh state.
     *
     * @param options A request to reflect a 2D mesh state across its local axes.
     *
     * @returns Flip the rotation of a 2d mesh state.
     */
    async rotationFlip(optionsOrState?: Mesh2dRotationFlipOptions | Object2dState, flip?: boolean | null): Promise<Object2dState> {
        const options: Mesh2dRotationFlipOptions = isMesh2dRotationFlipOptions(optionsOrState)
            ? optionsOrState
            : ({ state: optionsOrState, flip: flip } as Mesh2dRotationFlipOptions);
        return new Mesh2dAPI(this.configuration).rotationFlip(options);
    }

    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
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
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(options: Object2dConfigureOptions): Promise<Mesh2dInfo>;
    /**
     * Update the 2d mesh's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d mesh's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object2dConfigureOptions | boolean | null, anchor?: Vector2 | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Channel2d | null, exclude?: boolean | null, faces?: MeshFace[], flipH?: boolean | null, flipV?: boolean | null, layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, origin?: OsbOrigin | null, points?: Channel2d[], position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null, start?: Channel2d | null, texturePath?: string | null, thickness?: Channel2d | null, vertices?: Vector2[]): Promise<Mesh2dInfo> {
        const options: Object2dConfigureOptions = isObject2dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, anchor: anchor, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, flipH: flipH, flipV: flipV, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, origin: origin, points: points, position: position, rotation: rotation, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices } as Object2dConfigureOptions);
        return new Mesh2dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Mesh2dAPI['setInitialState']>[0]);
    }

    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d mesh's full sprite and mesh state at a time.
     */
    async stateAt(time: number): Promise<Mesh2dState>;
    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d mesh's full sprite and mesh state at a time.
     */
    async stateAt(options: Object2dStateOptions): Promise<Mesh2dState>;
    /**
     * Sample the 2d mesh's full sprite and mesh state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d mesh's full sprite and mesh state at a time.
     */
    async stateAt(optionsOrTime?: Object2dStateOptions | number): Promise<Mesh2dState> {
        const options: Object2dStateOptions = isObject2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dStateOptions);
        return new Mesh2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Mesh2dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d mesh's vertices at a time.
     */
    async verticesAt(time: number): Promise<PointListResult>;
    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's vertices at a time.
     */
    async verticesAt(options: Object2dTimeOptions): Promise<PointListResult>;
    /**
     * Sample the 2d mesh's vertices at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d mesh's vertices at a time.
     */
    async verticesAt(optionsOrTime?: Object2dTimeOptions | number): Promise<PointListResult> {
        const options: Object2dTimeOptions = isObject2dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dTimeOptions);
        return new Mesh2dAPI(this.configuration).verticesAt({ ...options, object: this.value } as Parameters<Mesh2dAPI['verticesAt']>[0]);
    }
}
