import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Camera2dAPI } from '../../../../api/scene/Camera2dAPI';
import { Node2d as Node2dBase } from '../storyboard/Node2d';
import type { Camera2d as Camera2dModel } from '../../../../models/scene/Camera2d';
import type { Camera2dInfo } from '../../../../models/scene/Camera2dInfo';
import type { Camera2dState } from '../../../../models/scene/Camera2dState';
import type { Color4 } from '../../../../models/color/Color4';
import type { LodSampleResult } from '../../../../models/api/media/LodSampleResult';
import type { Node2d } from '../../../../models/storyboard/Node2d';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { WorldDofResult } from '../../../../models/api/scene/WorldDofResult';
import { Camera2dConfigureRequestToJSON } from '../../../../models/api/scene/Camera2dConfigureRequest';
import { Camera2dDistanceRequestToJSON } from '../../../../models/api/scene/Camera2dDistanceRequest';
import { Camera2dInfoFromJSON } from '../../../../models/scene/Camera2dInfo';
import { Camera2dRequestToJSON } from '../../../../models/api/scene/Camera2dRequest';
import { Camera2dStateFromJSON } from '../../../../models/scene/Camera2dState';
import { Camera2dStateRequestToJSON } from '../../../../models/api/scene/Camera2dStateRequest';
import { Camera2dTimeRequestToJSON } from '../../../../models/api/scene/Camera2dTimeRequest';
import { ColorResultFromJSON } from '../../../../models/api/color/ColorResult';
import { LodSampleResultFromJSON } from '../../../../models/api/media/LodSampleResult';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import { Vector2ResultFromJSON } from '../../../../models/api/core/Vector2Result';
import { WorldDofResultFromJSON } from '../../../../models/api/scene/WorldDofResult';
import type { Camera2dConfigureOptions, Camera2dDistanceOptions, Camera2dStateOptions, Camera2dTimeOptions } from '../../../options';
import { isCamera2dDistanceOptions, isCamera2dStateOptions, isCamera2dTimeOptions } from '../../../options';

/**
 * The abstract osbClient `Camera2d` base client.
 */
export abstract class Camera2d extends Node2dBase implements Disposable {
    /** Creates a new `Camera2d` base client. */
    constructor(
        configuration: Configuration,
        value: Camera2dModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Camera2dModel & Node2d & Object2d;

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates a public runtime value client from an operation result. */
    protected createValueClient(tag: string, _value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D camera
     */
    async stateAt(time: number): Promise<Camera2dState>;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    async stateAt(options: Camera2dStateOptions): Promise<Camera2dState>;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    async stateAt(...args: unknown[]): Promise<Camera2dState> {
        const options: Camera2dStateOptions =
            args.length === 1 && isCamera2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Camera2dAPI(this.configuration).stateAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['stateAt']>[0]);
    }

    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D camera
     */
    stateAtSync(time: number): Camera2dState;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    stateAtSync(options: Camera2dStateOptions): Camera2dState;
    /**
     * Sample a 2D camera's position, zoom and rotation at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D camera.
     *
     * @returns The sampled 2D camera
     */
    stateAtSync(...args: unknown[]): Camera2dState {
        const options: Camera2dStateOptions =
            args.length === 1 && isCamera2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Camera2d.stateAt', Camera2dStateRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['stateAt']>[0]), Camera2dStateFromJSON);
    }

    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    async anchorAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    async anchorAt(options: Camera2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2d camera's anchor at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    async anchorAt(...args: unknown[]): Promise<Vector2> {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return (await new Camera2dAPI(this.configuration).anchorAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['anchorAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    anchorAtSync(time: number): Vector2;
    /**
     * Sample the 2d camera's anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    anchorAtSync(options: Camera2dTimeOptions): Vector2;
    /**
     * Sample the 2d camera's anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's anchor at a time.
     */
    anchorAtSync(...args: unknown[]): Vector2 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera2d.anchorAt', Camera2dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['anchorAt']>[0]), Vector2ResultFromJSON)).value;
    }

    /**
     * Sample the 2d camera's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2d camera's color at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    async colorAt(options: Camera2dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2d camera's color at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    async colorAt(...args: unknown[]): Promise<Color4> {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (await new Camera2dAPI(this.configuration).colorAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['colorAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    colorAtSync(time: number): Color4;
    /**
     * Sample the 2d camera's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    colorAtSync(options: Camera2dTimeOptions): Color4;
    /**
     * Sample the 2d camera's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's color at a time.
     */
    colorAtSync(...args: unknown[]): Color4 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera2d.colorAt', Camera2dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['colorAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Camera2dConfigureOptions): Promise<Camera2dInfo> {
        return new Camera2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Camera2dAPI['configure']>[0]);
    }

    /**
     * Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 2d camera's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Camera2dConfigureOptions): Camera2dInfo {
        return syncBridgeCall(this.configuration, 'Camera2d.configure', Camera2dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Camera2dAPI['configure']>[0]), Camera2dInfoFromJSON);
    }

    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    async dofAt(distance: number): Promise<WorldDofResult>;
    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    async dofAt(options: Camera2dDistanceOptions): Promise<WorldDofResult>;
    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    async dofAt(...args: unknown[]): Promise<WorldDofResult> {
        const options: Camera2dDistanceOptions =
            args.length === 1 && isCamera2dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera2dDistanceOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return new Camera2dAPI(this.configuration).dofAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['dofAt']>[0]);
    }

    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param distance The distance in world units.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    dofAtSync(distance: number): WorldDofResult;
    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    dofAtSync(options: Camera2dDistanceOptions): WorldDofResult;
    /**
     * Sample depth-of-field opacity and blur for a 2d camera distance.
     *
     * Synchronous variant of `dofAt`.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Sample depth-of-field opacity and blur for a 2d camera distance.
     */
    dofAtSync(...args: unknown[]): WorldDofResult {
        const options: Camera2dDistanceOptions =
            args.length === 1 && isCamera2dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera2dDistanceOptions)
            : (() => {
                  throw new TypeError(`dofAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Camera2d.dofAt', Camera2dDistanceRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['dofAt']>[0]), WorldDofResultFromJSON);
    }

    /**
     * Return the 2d camera's identity, transform and projection information.
     *
     * @returns Return the 2d camera's identity, transform and projection information.
     */
    async info(): Promise<Camera2dInfo> {
        return new Camera2dAPI(this.configuration).info({ camera: this.value } as Parameters<Camera2dAPI['info']>[0]);
    }

    /**
     * Return the 2d camera's identity, transform and projection information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 2d camera's identity, transform and projection information.
     */
    infoSync(): Camera2dInfo {
        return syncBridgeCall(this.configuration, 'Camera2d.info', Camera2dRequestToJSON({ camera: this.value } as Parameters<Camera2dAPI['info']>[0]), Camera2dInfoFromJSON);
    }

    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param distance The distance in world units.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    async lodAt(distance: number): Promise<LodSampleResult>;
    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    async lodAt(options: Camera2dDistanceOptions): Promise<LodSampleResult>;
    /**
     * Select the 2d camera LOD level for a distance.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    async lodAt(...args: unknown[]): Promise<LodSampleResult> {
        const options: Camera2dDistanceOptions =
            args.length === 1 && isCamera2dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera2dDistanceOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return new Camera2dAPI(this.configuration).lodAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['lodAt']>[0]);
    }

    /**
     * Select the 2d camera LOD level for a distance.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param distance The distance in world units.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    lodAtSync(distance: number): LodSampleResult;
    /**
     * Select the 2d camera LOD level for a distance.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    lodAtSync(options: Camera2dDistanceOptions): LodSampleResult;
    /**
     * Select the 2d camera LOD level for a distance.
     *
     * Synchronous variant of `lodAt`.
     *
     * @param options A 2D camera distance query for DOF/LOD sampling.
     *
     * @returns Select the 2d camera LOD level for a distance.
     */
    lodAtSync(...args: unknown[]): LodSampleResult {
        const options: Camera2dDistanceOptions =
            args.length === 1 && isCamera2dDistanceOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ distance: args[0] } as Camera2dDistanceOptions)
            : (() => {
                  throw new TypeError(`lodAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Camera2d.lodAt', Camera2dDistanceRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['lodAt']>[0]), LodSampleResultFromJSON);
    }

    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    async opacityAt(options: Camera2dTimeOptions): Promise<number>;
    /**
     * Sample the 2d camera's opacity at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    async opacityAt(...args: unknown[]): Promise<number> {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (await new Camera2dAPI(this.configuration).opacityAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    opacityAtSync(time: number): number;
    /**
     * Sample the 2d camera's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    opacityAtSync(options: Camera2dTimeOptions): number;
    /**
     * Sample the 2d camera's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's opacity at a time.
     */
    opacityAtSync(...args: unknown[]): number {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera2d.opacityAt', Camera2dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['opacityAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2d camera's position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    async positionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d camera's position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    async positionAt(options: Camera2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2d camera's position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    async positionAt(...args: unknown[]): Promise<Vector2> {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (await new Camera2dAPI(this.configuration).positionAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    positionAtSync(time: number): Vector2;
    /**
     * Sample the 2d camera's position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    positionAtSync(options: Camera2dTimeOptions): Vector2;
    /**
     * Sample the 2d camera's position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's position at a time.
     */
    positionAtSync(...args: unknown[]): Vector2 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera2d.positionAt', Camera2dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['positionAt']>[0]), Vector2ResultFromJSON)).value;
    }

    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    async rotationAt(time: number): Promise<number>;
    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    async rotationAt(options: Camera2dTimeOptions): Promise<number>;
    /**
     * Sample the 2d camera's rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    async rotationAt(...args: unknown[]): Promise<number> {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (await new Camera2dAPI(this.configuration).rotationAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    rotationAtSync(time: number): number;
    /**
     * Sample the 2d camera's rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    rotationAtSync(options: Camera2dTimeOptions): number;
    /**
     * Sample the 2d camera's rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's rotation at a time.
     */
    rotationAtSync(...args: unknown[]): number {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera2d.rotationAt', Camera2dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['rotationAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    async worldPositionAt(options: Camera2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2d camera's world position at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    async worldPositionAt(...args: unknown[]): Promise<Vector2> {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (await new Camera2dAPI(this.configuration).worldPositionAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    worldPositionAtSync(time: number): Vector2;
    /**
     * Sample the 2d camera's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    worldPositionAtSync(options: Camera2dTimeOptions): Vector2;
    /**
     * Sample the 2d camera's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world position at a time.
     */
    worldPositionAtSync(...args: unknown[]): Vector2 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera2d.worldPositionAt', Camera2dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['worldPositionAt']>[0]), Vector2ResultFromJSON)).value;
    }

    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<number>;
    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    async worldRotationAt(options: Camera2dTimeOptions): Promise<number>;
    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    async worldRotationAt(...args: unknown[]): Promise<number> {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (await new Camera2dAPI(this.configuration).worldRotationAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    worldRotationAtSync(time: number): number;
    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    worldRotationAtSync(options: Camera2dTimeOptions): number;
    /**
     * Sample the 2d camera's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's world rotation at a time.
     */
    worldRotationAtSync(...args: unknown[]): number {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera2d.worldRotationAt', Camera2dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['worldRotationAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    async zoomAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    async zoomAt(options: Camera2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2d camera's zoom at a time.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    async zoomAt(...args: unknown[]): Promise<Vector2> {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`zoomAt: unsupported arguments`);
              })();
        return (await new Camera2dAPI(this.configuration).zoomAt({ ...options, camera: this.value } as Parameters<Camera2dAPI['zoomAt']>[0])).value;
    }

    /**
     * Sample the 2d camera's zoom at a time.
     *
     * Synchronous variant of `zoomAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    zoomAtSync(time: number): Vector2;
    /**
     * Sample the 2d camera's zoom at a time.
     *
     * Synchronous variant of `zoomAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    zoomAtSync(options: Camera2dTimeOptions): Vector2;
    /**
     * Sample the 2d camera's zoom at a time.
     *
     * Synchronous variant of `zoomAt`.
     *
     * @param options A 2D camera time request.
     *
     * @returns Sample the 2d camera's zoom at a time.
     */
    zoomAtSync(...args: unknown[]): Vector2 {
        const options: Camera2dTimeOptions =
            args.length === 1 && isCamera2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Camera2dTimeOptions)
            : (() => {
                  throw new TypeError(`zoomAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Camera2d.zoomAt', Camera2dTimeRequestToJSON({ ...options, camera: this.value } as Parameters<Camera2dAPI['zoomAt']>[0]), Vector2ResultFromJSON)).value;
    }
}
