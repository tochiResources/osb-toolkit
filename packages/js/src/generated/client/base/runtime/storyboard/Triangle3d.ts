import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Triangle3dAPI } from '../../../../api/storyboard/Triangle3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Color4 } from '../../../../models/color/Color4';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { Node3d } from '../../../../models/storyboard/Node3d';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { PointListResult } from '../../../../models/api/curve/PointListResult';
import type { SorterType } from '../../../../models/storyboard/SorterType';
import type { Triangle3dInfo } from '../../../../models/storyboard/Triangle3dInfo';
import type { Triangle3dState } from '../../../../models/storyboard/Triangle3dState';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Object3dStateOptions, Object3dTimeOptions, Triangle3dConfigureOptions } from '../../../options';
import { isObject3dStateOptions, isObject3dTimeOptions, isTriangle3dConfigureOptions } from '../../../options';

/**
 * The abstract osbClient `Triangle3d` base client.
 */
export abstract class Triangle3d extends Sprite3dBase implements Disposable {
    /** Creates a new `Triangle3d` base client. */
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
     * Configure the 3d triangle's state and geometry and return its information.
     *
     * @returns Configure the 3d triangle's state and geometry and return its information.
     */
    async configure(options: Triangle3dConfigureOptions): Promise<Triangle3dInfo> {
        return new Triangle3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Triangle3dAPI['configure']>[0]);
    }

    /**
     * Return the 3d triangle's identity, sprite, points and bitmap-size information.
     *
     * @returns Return the 3d triangle's identity, sprite, points and bitmap-size information.
     */
    async info(): Promise<Triangle3dInfo> {
        return new Triangle3dAPI(this.configuration).info({ object: this.value } as Parameters<Triangle3dAPI['info']>[0]);
    }

    /**
     * Sample the 3d triangle's points at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d triangle's points at a time.
     */
    async pointsAt(time: number): Promise<PointListResult>;
    /**
     * Sample the 3d triangle's points at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d triangle's points at a time.
     */
    async pointsAt(options: Object3dTimeOptions): Promise<PointListResult>;
    /**
     * Sample the 3d triangle's points at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d triangle's points at a time.
     */
    async pointsAt(optionsOrTime?: Object3dTimeOptions | number): Promise<PointListResult> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return new Triangle3dAPI(this.configuration).pointsAt({ ...options, object: this.value } as Parameters<Triangle3dAPI['pointsAt']>[0]);
    }

    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d triangle's full sprite and triangle state at a time.
     */
    async stateAt(time: number): Promise<Triangle3dState>;
    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d triangle's full sprite and triangle state at a time.
     */
    async stateAt(options: Object3dStateOptions): Promise<Triangle3dState>;
    /**
     * Sample the 3d triangle's full sprite and triangle state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d triangle's full sprite and triangle state at a time.
     */
    async stateAt(optionsOrTime?: Object3dStateOptions | number): Promise<Triangle3dState> {
        const options: Object3dStateOptions = isObject3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dStateOptions);
        return new Triangle3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Triangle3dAPI['stateAt']>[0]);
    }
}
