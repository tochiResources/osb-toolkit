import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Line3dAPI } from '../../../../api/storyboard/Line3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Color4 } from '../../../../models/color/Color4';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { Line3dInfo } from '../../../../models/storyboard/Line3dInfo';
import type { Line3dState } from '../../../../models/storyboard/Line3dState';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { SorterType } from '../../../../models/storyboard/SorterType';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Line3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isLine3dConfigureOptions, isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Line3d` base client.
 */
export abstract class Line3d extends Sprite3dBase implements Disposable {
    /** Creates a new `Line3d` base client. */
    constructor(
        configuration: Configuration,
        value: Node3d
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Node3d & Object3d;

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
     * Configure the 3d line's state and geometry and return its information.
     *
     * @returns Configure the 3d line's state and geometry and return its information.
     */
    async configure(options: Line3dConfigureOptions): Promise<Line3dInfo> {
        return new Line3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Line3dAPI['configure']>[0]);
    }

    /**
     * Sample the 3d line's end point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    async endAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d line's end point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    async endAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d line's end point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's end point at a time.
     */
    async endAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Line3dAPI(this.configuration).endAt({ ...options, object: this.value } as Parameters<Line3dAPI['endAt']>[0])).value;
    }

    /**
     * Return the 3d line's identity, sprite, endpoint and thickness information.
     *
     * @returns Return the 3d line's identity, sprite, endpoint and thickness information.
     */
    async info(): Promise<Line3dInfo> {
        return new Line3dAPI(this.configuration).info({ object: this.value } as Parameters<Line3dAPI['info']>[0]);
    }

    /**
     * Sample the 3d line's start point at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    async startAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d line's start point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    async startAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d line's start point at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's start point at a time.
     */
    async startAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Line3dAPI(this.configuration).startAt({ ...options, object: this.value } as Parameters<Line3dAPI['startAt']>[0])).value;
    }

    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    async stateAt(time: number): Promise<Line3dState>;
    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    async stateAt(options: Object3dStateOptions): Promise<Line3dState>;
    /**
     * Sample the 3d line's full sprite and line state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d line's full sprite and line state at a time.
     */
    async stateAt(optionsOrTime?: Object3dStateOptions | number): Promise<Line3dState> {
        const options: Object3dStateOptions = isObject3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dStateOptions);
        return new Line3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Line3dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    async thicknessAt(time: number): Promise<number>;
    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    async thicknessAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d line's thickness at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d line's thickness at a time.
     */
    async thicknessAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Line3dAPI(this.configuration).thicknessAt({ ...options, object: this.value } as Parameters<Line3dAPI['thicknessAt']>[0])).value;
    }
}
