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
import type { Mesh2dConfigureOptions, Mesh2dRotationFlipOptions, Object2dStateOptions, Object2dTimeOptions } from '../../../options';
import { isMesh2dConfigureOptions, isMesh2dRotationFlipOptions, isObject2dStateOptions, isObject2dTimeOptions } from '../../../options';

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
    async configure(options: Mesh2dConfigureOptions): Promise<Mesh2dInfo> {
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
     * Return the 2d mesh's identity, transform and geometry information.
     *
     * @returns Return the 2d mesh's identity, transform and geometry information.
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
