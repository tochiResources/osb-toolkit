import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Object3dAPI } from '../../../../api/storyboard/Object3dAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Node3dChild } from '../../../../models/storyboard/Node3dChild';
import type { Object3d as Object3dModel } from '../../../../models/storyboard/Object3d';
import type { Object3dInfo } from '../../../../models/storyboard/Object3dInfo';
import type { Object3dState } from '../../../../models/storyboard/Object3dState';
import type { OptionalObject3dResult } from '../../../../models/api/storyboard/OptionalObject3dResult';
import type { Scene2d } from '../../../../models/scene/Scene2d';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector3 } from '../../../../models/core/Vector3';
import { BoolResultFromJSON } from '../../../../models/api/core/BoolResult';
import { ColorResultFromJSON } from '../../../../models/api/color/ColorResult';
import { Node3dFromJSON } from '../../../../models/storyboard/Node3d';
import { Object3dFromJSON } from '../../../../models/storyboard/Object3d';
import { Object3dAddChildrenRequestToJSON } from '../../../../models/api/storyboard/Object3dAddChildrenRequest';
import { Object3dAddChildRequestToJSON } from '../../../../models/api/storyboard/Object3dAddChildRequest';
import { Object3dColorRequestToJSON } from '../../../../models/api/storyboard/Object3dColorRequest';
import { Object3dConfigureRequestToJSON } from '../../../../models/api/storyboard/Object3dConfigureRequest';
import { Object3dExcludeRequestToJSON } from '../../../../models/api/storyboard/Object3dExcludeRequest';
import { Object3dFadeRequestToJSON } from '../../../../models/api/storyboard/Object3dFadeRequest';
import { Object3dGetChildRequestToJSON } from '../../../../models/api/storyboard/Object3dGetChildRequest';
import { Object3dInfoFromJSON } from '../../../../models/storyboard/Object3dInfo';
import { Object3dRemoveChildrenRequestToJSON } from '../../../../models/api/storyboard/Object3dRemoveChildrenRequest';
import { Object3dRemoveChildRequestToJSON } from '../../../../models/api/storyboard/Object3dRemoveChildRequest';
import { Object3dRequestToJSON } from '../../../../models/api/storyboard/Object3dRequest';
import { Object3dStateFromJSON } from '../../../../models/storyboard/Object3dState';
import { Object3dStateRequestToJSON } from '../../../../models/api/storyboard/Object3dStateRequest';
import { Object3dTimeRangeRequestToJSON } from '../../../../models/api/storyboard/Object3dTimeRangeRequest';
import { Object3dTimeRequestToJSON } from '../../../../models/api/storyboard/Object3dTimeRequest';
import { OkResultFromJSON } from '../../../../models/api/core/OkResult';
import { OptionalObject3dResultFromJSON } from '../../../../models/api/storyboard/OptionalObject3dResult';
import { ParentRequestToJSON } from '../../../../models/api/storyboard/ParentRequest';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import { TimeRangeResultFromJSON } from '../../../../models/api/timeline/TimeRangeResult';
import { Vector3ResultFromJSON } from '../../../../models/api/core/Vector3Result';
import type { Node3d } from '../../../runtime/storyboard/Node3d';
import type { Object3d as Object3dRuntime } from '../../../runtime/storyboard/Object3d';
import type { Object3dAddChildOptions, Object3dAddChildrenOptions, Object3dColorOptions, Object3dConfigureOptions, Object3dExcludeOptions, Object3dFadeOptions, Object3dGetChildOptions, Object3dRemoveChildOptions, Object3dRemoveChildrenOptions, Object3dStateOptions, Object3dTimeOptions, ParentOptions } from '../../../options';
import { isObject3dAddChildOptions, isObject3dAddChildrenOptions, isObject3dColorOptions, isObject3dExcludeOptions, isObject3dFadeOptions, isObject3dGetChildOptions, isObject3dRemoveChildOptions, isObject3dRemoveChildrenOptions, isObject3dStateOptions, isObject3dTimeOptions, isParentOptions } from '../../../options';
import type { CommandEasing } from '../../../options';
import { normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Object3d` base client.
 */
export abstract class Object3d implements Disposable {
    /** Creates a new `Object3d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: Object3dModel
    ) {}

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
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D object state
     */
    async stateAt(time: number): Promise<Object3dState>;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    async stateAt(options: Object3dStateOptions): Promise<Object3dState>;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    async stateAt(...args: unknown[]): Promise<Object3dState> {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Object3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Object3dAPI['stateAt']>[0]);
    }

    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 3D object state
     */
    stateAtSync(time: number): Object3dState;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    stateAtSync(options: Object3dStateOptions): Object3dState;
    /**
     * Sample a 3D object node's world transform, opacity and depth state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns The sampled 3D object state
     */
    stateAtSync(...args: unknown[]): Object3dState {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Object3d.stateAt', Object3dStateRequestToJSON({ ...options, node: this.value } as Parameters<Object3dAPI['stateAt']>[0]), Object3dStateFromJSON);
    }

    /**
     * Append a child object to a 3D parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @returns Append a child object to a 3D parent object and return the updated object.
     */
    async addChild(child: Node3dChild): Promise<Object3dRuntime>;
    /**
     * Append a child object to a 3D parent object and return the updated object.
     *
     * @param options Append a child to a 3D object.
     *
     * @returns Append a child object to a 3D parent object and return the updated object.
     */
    async addChild(options: Object3dAddChildOptions): Promise<Object3dRuntime>;
    /**
     * Append a child object to a 3D parent object and return the updated object.
     *
     * @param options Append a child to a 3D object.
     *
     * @returns Append a child object to a 3D parent object and return the updated object.
     */
    async addChild(...args: unknown[]): Promise<Object3dRuntime> {
        const options: Object3dAddChildOptions =
            args.length === 1 && isObject3dAddChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ child: args[0] } as Object3dAddChildOptions)
            : (() => {
                  throw new TypeError(`addChild: unsupported arguments`);
              })();
        const value = await new Object3dAPI(this.configuration).addChild({ ...options, object: this.value } as Parameters<Object3dAPI['addChild']>[0]);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Append a child object to a 3D parent object and return the updated object.
     *
     * Synchronous variant of `addChild`.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @returns Append a child object to a 3D parent object and return the updated object.
     */
    addChildSync(child: Node3dChild): Object3dRuntime;
    /**
     * Append a child object to a 3D parent object and return the updated object.
     *
     * Synchronous variant of `addChild`.
     *
     * @param options Append a child to a 3D object.
     *
     * @returns Append a child object to a 3D parent object and return the updated object.
     */
    addChildSync(options: Object3dAddChildOptions): Object3dRuntime;
    /**
     * Append a child object to a 3D parent object and return the updated object.
     *
     * Synchronous variant of `addChild`.
     *
     * @param options Append a child to a 3D object.
     *
     * @returns Append a child object to a 3D parent object and return the updated object.
     */
    addChildSync(...args: unknown[]): Object3dRuntime {
        const options: Object3dAddChildOptions =
            args.length === 1 && isObject3dAddChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ child: args[0] } as Object3dAddChildOptions)
            : (() => {
                  throw new TypeError(`addChild: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object3d.addChild', Object3dAddChildRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['addChild']>[0]), Object3dFromJSON);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Append several children to a 3D parent object and return the updated object.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @returns Append several children to a 3D parent object and return the updated object.
     */
    async addChildren(children: Node3dChild[]): Promise<Object3dRuntime>;
    /**
     * Append several children to a 3D parent object and return the updated object.
     *
     * @param options Append several children to a 3D object.
     *
     * @returns Append several children to a 3D parent object and return the updated object.
     */
    async addChildren(options: Object3dAddChildrenOptions): Promise<Object3dRuntime>;
    /**
     * Append several children to a 3D parent object and return the updated object.
     *
     * @param options Append several children to a 3D object.
     *
     * @returns Append several children to a 3D parent object and return the updated object.
     */
    async addChildren(...args: unknown[]): Promise<Object3dRuntime> {
        const options: Object3dAddChildrenOptions =
            args.length === 1 && isObject3dAddChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ children: args[0] } as Object3dAddChildrenOptions)
            : (() => {
                  throw new TypeError(`addChildren: unsupported arguments`);
              })();
        const value = await new Object3dAPI(this.configuration).addChildren({ ...options, object: this.value } as Parameters<Object3dAPI['addChildren']>[0]);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Append several children to a 3D parent object and return the updated object.
     *
     * Synchronous variant of `addChildren`.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @returns Append several children to a 3D parent object and return the updated object.
     */
    addChildrenSync(children: Node3dChild[]): Object3dRuntime;
    /**
     * Append several children to a 3D parent object and return the updated object.
     *
     * Synchronous variant of `addChildren`.
     *
     * @param options Append several children to a 3D object.
     *
     * @returns Append several children to a 3D parent object and return the updated object.
     */
    addChildrenSync(options: Object3dAddChildrenOptions): Object3dRuntime;
    /**
     * Append several children to a 3D parent object and return the updated object.
     *
     * Synchronous variant of `addChildren`.
     *
     * @param options Append several children to a 3D object.
     *
     * @returns Append several children to a 3D parent object and return the updated object.
     */
    addChildrenSync(...args: unknown[]): Object3dRuntime {
        const options: Object3dAddChildrenOptions =
            args.length === 1 && isObject3dAddChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ children: args[0] } as Object3dAddChildrenOptions)
            : (() => {
                  throw new TypeError(`addChildren: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object3d.addChildren', Object3dAddChildrenRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['addChildren']>[0]), Object3dFromJSON);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    async anchorAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    async anchorAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    async anchorAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).anchorAt({ ...options, object: this.value } as Parameters<Object3dAPI['anchorAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    anchorAtSync(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    anchorAtSync(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's local anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local anchor at a time.
     */
    anchorAtSync(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.anchorAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['anchorAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local X anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X anchor at a time.
     */
    async anchorXAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local X anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X anchor at a time.
     */
    async anchorXAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local X anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X anchor at a time.
     */
    async anchorXAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).anchorXAt({ ...options, object: this.value } as Parameters<Object3dAPI['anchorXAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local X anchor at a time.
     *
     * Synchronous variant of `anchorXAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X anchor at a time.
     */
    anchorXAtSync(time: number): number;
    /**
     * Sample the 3D object's local X anchor at a time.
     *
     * Synchronous variant of `anchorXAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X anchor at a time.
     */
    anchorXAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local X anchor at a time.
     *
     * Synchronous variant of `anchorXAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X anchor at a time.
     */
    anchorXAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.anchorXAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['anchorXAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local Y anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y anchor at a time.
     */
    async anchorYAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local Y anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y anchor at a time.
     */
    async anchorYAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local Y anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y anchor at a time.
     */
    async anchorYAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).anchorYAt({ ...options, object: this.value } as Parameters<Object3dAPI['anchorYAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Y anchor at a time.
     *
     * Synchronous variant of `anchorYAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y anchor at a time.
     */
    anchorYAtSync(time: number): number;
    /**
     * Sample the 3D object's local Y anchor at a time.
     *
     * Synchronous variant of `anchorYAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y anchor at a time.
     */
    anchorYAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Y anchor at a time.
     *
     * Synchronous variant of `anchorYAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y anchor at a time.
     */
    anchorYAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.anchorYAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['anchorYAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local Z anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z anchor at a time.
     */
    async anchorZAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local Z anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z anchor at a time.
     */
    async anchorZAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local Z anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z anchor at a time.
     */
    async anchorZAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorZAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).anchorZAt({ ...options, object: this.value } as Parameters<Object3dAPI['anchorZAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Z anchor at a time.
     *
     * Synchronous variant of `anchorZAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z anchor at a time.
     */
    anchorZAtSync(time: number): number;
    /**
     * Sample the 3D object's local Z anchor at a time.
     *
     * Synchronous variant of `anchorZAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z anchor at a time.
     */
    anchorZAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Z anchor at a time.
     *
     * Synchronous variant of `anchorZAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z anchor at a time.
     */
    anchorZAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorZAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.anchorZAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['anchorZAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(time: number, color: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(options: Object3dColorOptions): Promise<void>;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    async color(...args: unknown[]): Promise<void> {
        const options: Object3dColorOptions =
            args.length === 1 && isObject3dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object3dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object3dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object3dColorOptions)
            : (() => {
                  throw new TypeError(`color: unsupported arguments`);
              })();
        await new Object3dAPI(this.configuration).color({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object3dAPI['color']>[0]), object: this.value } as Parameters<Object3dAPI['color']>[0]);
    }

    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    colorSync(time: number, color: Color4 | null): void;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    colorSync(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    colorSync(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    colorSync(options: Object3dColorOptions): void;
    /**
     * Apply a color command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color command to the 2D (3D) object and its descendants.
     */
    colorSync(...args: unknown[]): void {
        const options: Object3dColorOptions =
            args.length === 1 && isObject3dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object3dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object3dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object3dColorOptions)
            : (() => {
                  throw new TypeError(`color: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Object3d.color', Object3dColorRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object3dAPI['color']>[0]), object: this.value } as Parameters<Object3dAPI['color']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    async colorAt(options: Object3dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    async colorAt(...args: unknown[]): Promise<Color4> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).colorAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    colorAtSync(time: number): Color4;
    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    colorAtSync(options: Object3dTimeOptions): Color4;
    /**
     * Sample the 2D (3D) object's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color at a time.
     */
    colorAtSync(...args: unknown[]): Color4 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.colorAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['colorAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     */
    async colorEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     */
    async colorEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     */
    async colorEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorEasingAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).colorEasingAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     *
     * Synchronous variant of `colorEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     */
    colorEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     *
     * Synchronous variant of `colorEasingAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     */
    colorEasingAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     *
     * Synchronous variant of `colorEasingAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object3d at a time.
     */
    colorEasingAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.colorEasingAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['colorEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(time: number, color: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(options: Object3dColorOptions): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    async colorHsb(...args: unknown[]): Promise<void> {
        const options: Object3dColorOptions =
            args.length === 1 && isObject3dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object3dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object3dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object3dColorOptions)
            : (() => {
                  throw new TypeError(`colorHsb: unsupported arguments`);
              })();
        await new Object3dAPI(this.configuration).colorHsb({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object3dAPI['colorHsb']>[0]), object: this.value } as Parameters<Object3dAPI['colorHsb']>[0]);
    }

    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsbSync(time: number, color: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsbSync(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsbSync(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsbSync(options: Object3dColorOptions): void;
    /**
     * Apply a color-HSB command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param options A 3D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D (3D) object and its descendants.
     */
    colorHsbSync(...args: unknown[]): void {
        const options: Object3dColorOptions =
            args.length === 1 && isObject3dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object3dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object3dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object3dColorOptions)
            : (() => {
                  throw new TypeError(`colorHsb: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Object3d.colorHsb', Object3dColorRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object3dAPI['colorHsb']>[0]), object: this.value } as Parameters<Object3dAPI['colorHsb']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    async colorHsbAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    async colorHsbAt(options: Object3dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    async colorHsbAt(...args: unknown[]): Promise<Color4> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).colorHsbAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorHsbAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * Synchronous variant of `colorHsbAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    colorHsbAtSync(time: number): Color4;
    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * Synchronous variant of `colorHsbAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    colorHsbAtSync(options: Object3dTimeOptions): Color4;
    /**
     * Sample the 2D (3D) object's color-HSB value at a time.
     *
     * Synchronous variant of `colorHsbAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's color-HSB value at a time.
     */
    colorHsbAtSync(...args: unknown[]): Color4 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.colorHsbAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['colorHsbAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     */
    async colorHsbEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     */
    async colorHsbEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     */
    async colorHsbEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbEasingAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).colorHsbEasingAt({ ...options, object: this.value } as Parameters<Object3dAPI['colorHsbEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     *
     * Synchronous variant of `colorHsbEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     */
    colorHsbEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     *
     * Synchronous variant of `colorHsbEasingAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     */
    colorHsbEasingAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     *
     * Synchronous variant of `colorHsbEasingAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object3d at a time.
     */
    colorHsbEasingAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.colorHsbEasingAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['colorHsbEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Object3dConfigureOptions): Promise<Object3dInfo> {
        return new Object3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Object3dAPI['configure']>[0]);
    }

    /**
     * Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 3D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Object3dConfigureOptions): Object3dInfo {
        return syncBridgeCall(this.configuration, 'Object3d.configure', Object3dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['configure']>[0]), Object3dInfoFromJSON);
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param fade The opacity at the start.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(time: number, fade: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(startTime: number, endTime: number, startFade: number | null, endFade: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(easing: CommandEasing, startTime: number, endTime: number, startFade: number | null, endFade: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(options: Object3dFadeOptions): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * @param options A 3D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    async fade(...args: unknown[]): Promise<void> {
        const options: Object3dFadeOptions =
            args.length === 1 && isObject3dFadeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object3dFadeOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object3dFadeOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object3dFadeOptions)
            : (() => {
                  throw new TypeError(`fade: unsupported arguments`);
              })();
        await new Object3dAPI(this.configuration).fade({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object3dAPI['fade']>[0]), object: this.value } as Parameters<Object3dAPI['fade']>[0]);
    }

    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param time The command start time in milliseconds.
     * @param fade The opacity at the start.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fadeSync(time: number, fade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fadeSync(startTime: number, endTime: number, startFade: number | null, endFade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fadeSync(easing: CommandEasing, startTime: number, endTime: number, startFade: number | null, endFade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param options A 3D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fadeSync(options: Object3dFadeOptions): void;
    /**
     * Apply an opacity fade command to the 2D (3D) object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param options A 3D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D (3D) object and its descendants.
     */
    fadeSync(...args: unknown[]): void {
        const options: Object3dFadeOptions =
            args.length === 1 && isObject3dFadeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object3dFadeOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object3dFadeOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object3dFadeOptions)
            : (() => {
                  throw new TypeError(`fade: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Object3d.fade', Object3dFadeRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object3dAPI['fade']>[0]), object: this.value } as Parameters<Object3dAPI['fade']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     */
    async fadeEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     */
    async fadeEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     */
    async fadeEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`fadeEasingAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).fadeEasingAt({ ...options, object: this.value } as Parameters<Object3dAPI['fadeEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     *
     * Synchronous variant of `fadeEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     */
    fadeEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     *
     * Synchronous variant of `fadeEasingAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     */
    fadeEasingAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     *
     * Synchronous variant of `fadeEasingAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object3d at a time.
     */
    fadeEasingAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`fadeEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.fadeEasingAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['fadeEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Return the child at an index of a 3D parent object, such as one unit of a text.
     *
     * @param index The zero-based child index.
     *
     * @returns Return the child at an index of a 3D parent object, such as one unit of a text.
     */
    async getChild(index: number): Promise<Node3d>;
    /**
     * Return the child at an index of a 3D parent object, such as one unit of a text.
     *
     * @param options Look up a child of a 3D object by index.
     *
     * @returns Return the child at an index of a 3D parent object, such as one unit of a text.
     */
    async getChild(options: Object3dGetChildOptions): Promise<Node3d>;
    /**
     * Return the child at an index of a 3D parent object, such as one unit of a text.
     *
     * @param options Look up a child of a 3D object by index.
     *
     * @returns Return the child at an index of a 3D parent object, such as one unit of a text.
     */
    async getChild(...args: unknown[]): Promise<Node3d> {
        const options: Object3dGetChildOptions =
            args.length === 1 && isObject3dGetChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object3dGetChildOptions)
            : (() => {
                  throw new TypeError(`getChild: unsupported arguments`);
              })();
        const value = await new Object3dAPI(this.configuration).getChild({ ...options, object: this.value } as Parameters<Object3dAPI['getChild']>[0]);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Return the child at an index of a 3D parent object, such as one unit of a text.
     *
     * Synchronous variant of `getChild`.
     *
     * @param index The zero-based child index.
     *
     * @returns Return the child at an index of a 3D parent object, such as one unit of a text.
     */
    getChildSync(index: number): Node3d;
    /**
     * Return the child at an index of a 3D parent object, such as one unit of a text.
     *
     * Synchronous variant of `getChild`.
     *
     * @param options Look up a child of a 3D object by index.
     *
     * @returns Return the child at an index of a 3D parent object, such as one unit of a text.
     */
    getChildSync(options: Object3dGetChildOptions): Node3d;
    /**
     * Return the child at an index of a 3D parent object, such as one unit of a text.
     *
     * Synchronous variant of `getChild`.
     *
     * @param options Look up a child of a 3D object by index.
     *
     * @returns Return the child at an index of a 3D parent object, such as one unit of a text.
     */
    getChildSync(...args: unknown[]): Node3d {
        const options: Object3dGetChildOptions =
            args.length === 1 && isObject3dGetChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object3dGetChildOptions)
            : (() => {
                  throw new TypeError(`getChild: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object3d.getChild', Object3dGetChildRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['getChild']>[0]), Node3dFromJSON);
        return this.createValueClient('Node3d', value) as Node3d;
    }

    /**
     * Return the 2D (3D) object's identity, hierarchy and configuration information.
     *
     * @returns Return the 2D (3D) object's identity, hierarchy and configuration information.
     */
    async info(): Promise<Object3dInfo> {
        return new Object3dAPI(this.configuration).info({ object: this.value } as Parameters<Object3dAPI['info']>[0]);
    }

    /**
     * Return the 2D (3D) object's identity, hierarchy and configuration information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 2D (3D) object's identity, hierarchy and configuration information.
     */
    infoSync(): Object3dInfo {
        return syncBridgeCall(this.configuration, 'Object3d.info', Object3dRequestToJSON({ object: this.value } as Parameters<Object3dAPI['info']>[0]), Object3dInfoFromJSON);
    }

    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    async isActive(time: number): Promise<boolean>;
    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    async isActive(options: Object3dTimeOptions): Promise<boolean>;
    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    async isActive(...args: unknown[]): Promise<boolean> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).isActive({ ...options, object: this.value } as Parameters<Object3dAPI['isActive']>[0])).value;
    }

    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * Synchronous variant of `isActive`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    isActiveSync(time: number): boolean;
    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * Synchronous variant of `isActive`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    isActiveSync(options: Object3dTimeOptions): boolean;
    /**
     * Return whether the 2D (3D) object has active commands at a time.
     *
     * Synchronous variant of `isActive`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Return whether the 2D (3D) object has active commands at a time.
     */
    isActiveSync(...args: unknown[]): boolean {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.isActive', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['isActive']>[0]), BoolResultFromJSON)).value;
    }

    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    async opacityAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    async opacityAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).opacityAt({ ...options, object: this.value } as Parameters<Object3dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    opacityAtSync(time: number): number;
    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    opacityAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 2D (3D) object's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's opacity at a time.
     */
    opacityAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.opacityAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['opacityAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(): Promise<OptionalObject3dResult>;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(scene: Scene2d | null): Promise<OptionalObject3dResult>;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param options The remaining options (`scene3d`).
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(scene: Scene2d | null, options?: Omit<ParentOptions, 'scene'>): Promise<OptionalObject3dResult>;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(options: ParentOptions): Promise<OptionalObject3dResult>;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    async parent(...args: unknown[]): Promise<OptionalObject3dResult> {
        const options: ParentOptions =
            args.length === 1 && isParentOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as ParentOptions)
            : args.length === 1
            ? ({ scene: args[0] } as ParentOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), scene: args[0] } as ParentOptions)
            : (() => {
                  throw new TypeError(`parent: unsupported arguments`);
              })();
        return new Object3dAPI(this.configuration).parent({ ...options, child3d: this.value } as Parameters<Object3dAPI['parent']>[0]);
    }

    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parentSync(): OptionalObject3dResult;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parentSync(scene: Scene2d | null): OptionalObject3dResult;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param options The remaining options (`scene3d`).
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parentSync(scene: Scene2d | null, options?: Omit<ParentOptions, 'scene'>): OptionalObject3dResult;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parentSync(options: ParentOptions): OptionalObject3dResult;
    /**
     * Return the 2D (3D) object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D (3D) object's parent in its scene tree, when present.
     */
    parentSync(...args: unknown[]): OptionalObject3dResult {
        const options: ParentOptions =
            args.length === 1 && isParentOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as ParentOptions)
            : args.length === 1
            ? ({ scene: args[0] } as ParentOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), scene: args[0] } as ParentOptions)
            : (() => {
                  throw new TypeError(`parent: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Object3d.parent', ParentRequestToJSON({ ...options, child3d: this.value } as Parameters<Object3dAPI['parent']>[0]), OptionalObject3dResultFromJSON);
    }

    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    async positionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    async positionAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    async positionAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).positionAt({ ...options, object: this.value } as Parameters<Object3dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    positionAtSync(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    positionAtSync(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's local position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local position at a time.
     */
    positionAtSync(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.positionAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['positionAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local X position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X position at a time.
     */
    async positionXAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local X position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X position at a time.
     */
    async positionXAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local X position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X position at a time.
     */
    async positionXAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionXAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).positionXAt({ ...options, object: this.value } as Parameters<Object3dAPI['positionXAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local X position at a time.
     *
     * Synchronous variant of `positionXAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X position at a time.
     */
    positionXAtSync(time: number): number;
    /**
     * Sample the 3D object's local X position at a time.
     *
     * Synchronous variant of `positionXAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X position at a time.
     */
    positionXAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local X position at a time.
     *
     * Synchronous variant of `positionXAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X position at a time.
     */
    positionXAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionXAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.positionXAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['positionXAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local Y position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y position at a time.
     */
    async positionYAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local Y position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y position at a time.
     */
    async positionYAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local Y position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y position at a time.
     */
    async positionYAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionYAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).positionYAt({ ...options, object: this.value } as Parameters<Object3dAPI['positionYAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Y position at a time.
     *
     * Synchronous variant of `positionYAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y position at a time.
     */
    positionYAtSync(time: number): number;
    /**
     * Sample the 3D object's local Y position at a time.
     *
     * Synchronous variant of `positionYAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y position at a time.
     */
    positionYAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Y position at a time.
     *
     * Synchronous variant of `positionYAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y position at a time.
     */
    positionYAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionYAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.positionYAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['positionYAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local Z position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z position at a time.
     */
    async positionZAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local Z position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z position at a time.
     */
    async positionZAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local Z position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z position at a time.
     */
    async positionZAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionZAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).positionZAt({ ...options, object: this.value } as Parameters<Object3dAPI['positionZAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Z position at a time.
     *
     * Synchronous variant of `positionZAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z position at a time.
     */
    positionZAtSync(time: number): number;
    /**
     * Sample the 3D object's local Z position at a time.
     *
     * Synchronous variant of `positionZAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z position at a time.
     */
    positionZAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Z position at a time.
     *
     * Synchronous variant of `positionZAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z position at a time.
     */
    positionZAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`positionZAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.positionZAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['positionZAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Remove a child by index from a 3D parent object and return the updated object.
     *
     * @param index The zero-based child index.
     *
     * @returns Remove a child by index from a 3D parent object and return the updated object.
     */
    async removeChild(index: number): Promise<Object3dRuntime>;
    /**
     * Remove a child by index from a 3D parent object and return the updated object.
     *
     * @param options Remove a child from a 3D object by index.
     *
     * @returns Remove a child by index from a 3D parent object and return the updated object.
     */
    async removeChild(options: Object3dRemoveChildOptions): Promise<Object3dRuntime>;
    /**
     * Remove a child by index from a 3D parent object and return the updated object.
     *
     * @param options Remove a child from a 3D object by index.
     *
     * @returns Remove a child by index from a 3D parent object and return the updated object.
     */
    async removeChild(...args: unknown[]): Promise<Object3dRuntime> {
        const options: Object3dRemoveChildOptions =
            args.length === 1 && isObject3dRemoveChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object3dRemoveChildOptions)
            : (() => {
                  throw new TypeError(`removeChild: unsupported arguments`);
              })();
        const value = await new Object3dAPI(this.configuration).removeChild({ ...options, object: this.value } as Parameters<Object3dAPI['removeChild']>[0]);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Remove a child by index from a 3D parent object and return the updated object.
     *
     * Synchronous variant of `removeChild`.
     *
     * @param index The zero-based child index.
     *
     * @returns Remove a child by index from a 3D parent object and return the updated object.
     */
    removeChildSync(index: number): Object3dRuntime;
    /**
     * Remove a child by index from a 3D parent object and return the updated object.
     *
     * Synchronous variant of `removeChild`.
     *
     * @param options Remove a child from a 3D object by index.
     *
     * @returns Remove a child by index from a 3D parent object and return the updated object.
     */
    removeChildSync(options: Object3dRemoveChildOptions): Object3dRuntime;
    /**
     * Remove a child by index from a 3D parent object and return the updated object.
     *
     * Synchronous variant of `removeChild`.
     *
     * @param options Remove a child from a 3D object by index.
     *
     * @returns Remove a child by index from a 3D parent object and return the updated object.
     */
    removeChildSync(...args: unknown[]): Object3dRuntime {
        const options: Object3dRemoveChildOptions =
            args.length === 1 && isObject3dRemoveChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object3dRemoveChildOptions)
            : (() => {
                  throw new TypeError(`removeChild: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object3d.removeChild', Object3dRemoveChildRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['removeChild']>[0]), Object3dFromJSON);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Remove several children by index from a 3D parent object and return the updated object.
     *
     * @param indexes The zero-based child indexes.
     *
     * @returns Remove several children by index from a 3D parent object and return the updated object.
     */
    async removeChildren(indexes: number[]): Promise<Object3dRuntime>;
    /**
     * Remove several children by index from a 3D parent object and return the updated object.
     *
     * @param options Remove several children from a 3D object by index.
     *
     * @returns Remove several children by index from a 3D parent object and return the updated object.
     */
    async removeChildren(options: Object3dRemoveChildrenOptions): Promise<Object3dRuntime>;
    /**
     * Remove several children by index from a 3D parent object and return the updated object.
     *
     * @param options Remove several children from a 3D object by index.
     *
     * @returns Remove several children by index from a 3D parent object and return the updated object.
     */
    async removeChildren(...args: unknown[]): Promise<Object3dRuntime> {
        const options: Object3dRemoveChildrenOptions =
            args.length === 1 && isObject3dRemoveChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ indexes: args[0] } as Object3dRemoveChildrenOptions)
            : (() => {
                  throw new TypeError(`removeChildren: unsupported arguments`);
              })();
        const value = await new Object3dAPI(this.configuration).removeChildren({ ...options, object: this.value } as Parameters<Object3dAPI['removeChildren']>[0]);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Remove several children by index from a 3D parent object and return the updated object.
     *
     * Synchronous variant of `removeChildren`.
     *
     * @param indexes The zero-based child indexes.
     *
     * @returns Remove several children by index from a 3D parent object and return the updated object.
     */
    removeChildrenSync(indexes: number[]): Object3dRuntime;
    /**
     * Remove several children by index from a 3D parent object and return the updated object.
     *
     * Synchronous variant of `removeChildren`.
     *
     * @param options Remove several children from a 3D object by index.
     *
     * @returns Remove several children by index from a 3D parent object and return the updated object.
     */
    removeChildrenSync(options: Object3dRemoveChildrenOptions): Object3dRuntime;
    /**
     * Remove several children by index from a 3D parent object and return the updated object.
     *
     * Synchronous variant of `removeChildren`.
     *
     * @param options Remove several children from a 3D object by index.
     *
     * @returns Remove several children by index from a 3D parent object and return the updated object.
     */
    removeChildrenSync(...args: unknown[]): Object3dRuntime {
        const options: Object3dRemoveChildrenOptions =
            args.length === 1 && isObject3dRemoveChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ indexes: args[0] } as Object3dRemoveChildrenOptions)
            : (() => {
                  throw new TypeError(`removeChildren: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object3d.removeChildren', Object3dRemoveChildrenRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['removeChildren']>[0]), Object3dFromJSON);
        return this.createValueClient('Object3d', value) as Object3dRuntime;
    }

    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    async rotationAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    async rotationAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    async rotationAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).rotationAt({ ...options, object: this.value } as Parameters<Object3dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    rotationAtSync(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    rotationAtSync(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's local rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local rotation at a time.
     */
    rotationAtSync(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.rotationAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['rotationAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local X rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X rotation at a time.
     */
    async rotationXAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local X rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X rotation at a time.
     */
    async rotationXAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local X rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X rotation at a time.
     */
    async rotationXAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationXAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).rotationXAt({ ...options, object: this.value } as Parameters<Object3dAPI['rotationXAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local X rotation at a time.
     *
     * Synchronous variant of `rotationXAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X rotation at a time.
     */
    rotationXAtSync(time: number): number;
    /**
     * Sample the 3D object's local X rotation at a time.
     *
     * Synchronous variant of `rotationXAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X rotation at a time.
     */
    rotationXAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local X rotation at a time.
     *
     * Synchronous variant of `rotationXAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X rotation at a time.
     */
    rotationXAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationXAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.rotationXAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['rotationXAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local Y rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y rotation at a time.
     */
    async rotationYAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local Y rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y rotation at a time.
     */
    async rotationYAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local Y rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y rotation at a time.
     */
    async rotationYAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationYAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).rotationYAt({ ...options, object: this.value } as Parameters<Object3dAPI['rotationYAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Y rotation at a time.
     *
     * Synchronous variant of `rotationYAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y rotation at a time.
     */
    rotationYAtSync(time: number): number;
    /**
     * Sample the 3D object's local Y rotation at a time.
     *
     * Synchronous variant of `rotationYAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y rotation at a time.
     */
    rotationYAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Y rotation at a time.
     *
     * Synchronous variant of `rotationYAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y rotation at a time.
     */
    rotationYAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationYAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.rotationYAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['rotationYAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local Z rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z rotation at a time.
     */
    async rotationZAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local Z rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z rotation at a time.
     */
    async rotationZAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local Z rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z rotation at a time.
     */
    async rotationZAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationZAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).rotationZAt({ ...options, object: this.value } as Parameters<Object3dAPI['rotationZAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Z rotation at a time.
     *
     * Synchronous variant of `rotationZAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z rotation at a time.
     */
    rotationZAtSync(time: number): number;
    /**
     * Sample the 3D object's local Z rotation at a time.
     *
     * Synchronous variant of `rotationZAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z rotation at a time.
     */
    rotationZAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Z rotation at a time.
     *
     * Synchronous variant of `rotationZAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z rotation at a time.
     */
    rotationZAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationZAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.rotationZAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['rotationZAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    async scaleAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    async scaleAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    async scaleAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).scaleAt({ ...options, object: this.value } as Parameters<Object3dAPI['scaleAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * Synchronous variant of `scaleAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    scaleAtSync(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * Synchronous variant of `scaleAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    scaleAtSync(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's local scale at a time.
     *
     * Synchronous variant of `scaleAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's local scale at a time.
     */
    scaleAtSync(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.scaleAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['scaleAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local X scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X scale at a time.
     */
    async scaleXAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local X scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X scale at a time.
     */
    async scaleXAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local X scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X scale at a time.
     */
    async scaleXAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).scaleXAt({ ...options, object: this.value } as Parameters<Object3dAPI['scaleXAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local X scale at a time.
     *
     * Synchronous variant of `scaleXAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local X scale at a time.
     */
    scaleXAtSync(time: number): number;
    /**
     * Sample the 3D object's local X scale at a time.
     *
     * Synchronous variant of `scaleXAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X scale at a time.
     */
    scaleXAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local X scale at a time.
     *
     * Synchronous variant of `scaleXAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local X scale at a time.
     */
    scaleXAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.scaleXAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['scaleXAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local Y scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y scale at a time.
     */
    async scaleYAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local Y scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y scale at a time.
     */
    async scaleYAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local Y scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y scale at a time.
     */
    async scaleYAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).scaleYAt({ ...options, object: this.value } as Parameters<Object3dAPI['scaleYAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Y scale at a time.
     *
     * Synchronous variant of `scaleYAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Y scale at a time.
     */
    scaleYAtSync(time: number): number;
    /**
     * Sample the 3D object's local Y scale at a time.
     *
     * Synchronous variant of `scaleYAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y scale at a time.
     */
    scaleYAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Y scale at a time.
     *
     * Synchronous variant of `scaleYAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Y scale at a time.
     */
    scaleYAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.scaleYAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['scaleYAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 3D object's local Z scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z scale at a time.
     */
    async scaleZAt(time: number): Promise<number>;
    /**
     * Sample the 3D object's local Z scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z scale at a time.
     */
    async scaleZAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3D object's local Z scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z scale at a time.
     */
    async scaleZAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleZAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).scaleZAt({ ...options, object: this.value } as Parameters<Object3dAPI['scaleZAt']>[0])).value;
    }

    /**
     * Sample the 3D object's local Z scale at a time.
     *
     * Synchronous variant of `scaleZAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3D object's local Z scale at a time.
     */
    scaleZAtSync(time: number): number;
    /**
     * Sample the 3D object's local Z scale at a time.
     *
     * Synchronous variant of `scaleZAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z scale at a time.
     */
    scaleZAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 3D object's local Z scale at a time.
     *
     * Synchronous variant of `scaleZAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3D object's local Z scale at a time.
     */
    scaleZAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleZAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.scaleZAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['scaleZAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    async setExclude(exclude: boolean): Promise<void>;
    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param options A 3D object exclusion mutation request.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    async setExclude(options: Object3dExcludeOptions): Promise<void>;
    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * @param options A 3D object exclusion mutation request.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    async setExclude(...args: unknown[]): Promise<void> {
        const options: Object3dExcludeOptions =
            args.length === 1 && isObject3dExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as Object3dExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        await new Object3dAPI(this.configuration).setExclude({ ...options, object: this.value } as Parameters<Object3dAPI['setExclude']>[0]);
    }

    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * Synchronous variant of `setExclude`.
     *
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    setExcludeSync(exclude: boolean): void;
    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * Synchronous variant of `setExclude`.
     *
     * @param options A 3D object exclusion mutation request.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    setExcludeSync(options: Object3dExcludeOptions): void;
    /**
     * Set whether the 2D (3D) object is excluded from output.
     *
     * Synchronous variant of `setExclude`.
     *
     * @param options A 3D object exclusion mutation request.
     *
     * @returns Set whether the 2D (3D) object is excluded from output.
     */
    setExcludeSync(...args: unknown[]): void {
        const options: Object3dExcludeOptions =
            args.length === 1 && isObject3dExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as Object3dExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Object3d.setExclude', Object3dExcludeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['setExclude']>[0]), OkResultFromJSON);
    }

    /**
     * Return the 2D (3D) object subtree's keyframed time span.
     *
     * @returns Return the 2D (3D) object subtree's keyframed time span.
     */
    async timeRange(): Promise<TimeRangeResult> {
        return new Object3dAPI(this.configuration).timeRange({ object: this.value } as Parameters<Object3dAPI['timeRange']>[0]);
    }

    /**
     * Return the 2D (3D) object subtree's keyframed time span.
     *
     * Synchronous variant of `timeRange`.
     *
     * @returns Return the 2D (3D) object subtree's keyframed time span.
     */
    timeRangeSync(): TimeRangeResult {
        return syncBridgeCall(this.configuration, 'Object3d.timeRange', Object3dTimeRangeRequestToJSON({ object: this.value } as Parameters<Object3dAPI['timeRange']>[0]), TimeRangeResultFromJSON);
    }

    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    async worldAnchorAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    async worldAnchorAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    async worldAnchorAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldAnchorAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).worldAnchorAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldAnchorAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * Synchronous variant of `worldAnchorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    worldAnchorAtSync(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * Synchronous variant of `worldAnchorAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    worldAnchorAtSync(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's world anchor at a time.
     *
     * Synchronous variant of `worldAnchorAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world anchor at a time.
     */
    worldAnchorAtSync(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldAnchorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.worldAnchorAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['worldAnchorAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    async worldColorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    async worldColorAt(options: Object3dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    async worldColorAt(...args: unknown[]): Promise<Color4> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).worldColorAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * Synchronous variant of `worldColorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    worldColorAtSync(time: number): Color4;
    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * Synchronous variant of `worldColorAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    worldColorAtSync(options: Object3dTimeOptions): Color4;
    /**
     * Sample the 2D (3D) object's world color at a time.
     *
     * Synchronous variant of `worldColorAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world color at a time.
     */
    worldColorAtSync(...args: unknown[]): Color4 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.worldColorAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['worldColorAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    async worldOpacityAt(time: number): Promise<number>;
    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    async worldOpacityAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    async worldOpacityAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).worldOpacityAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * Synchronous variant of `worldOpacityAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    worldOpacityAtSync(time: number): number;
    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * Synchronous variant of `worldOpacityAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    worldOpacityAtSync(options: Object3dTimeOptions): number;
    /**
     * Sample the 2D (3D) object's world opacity at a time.
     *
     * Synchronous variant of `worldOpacityAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world opacity at a time.
     */
    worldOpacityAtSync(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.worldOpacityAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['worldOpacityAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    async worldPositionAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    async worldPositionAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).worldPositionAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    worldPositionAtSync(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    worldPositionAtSync(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world position at a time.
     */
    worldPositionAtSync(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.worldPositionAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['worldPositionAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    async worldRotationAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    async worldRotationAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).worldRotationAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    worldRotationAtSync(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    worldRotationAtSync(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world rotation at a time.
     */
    worldRotationAtSync(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.worldRotationAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['worldRotationAt']>[0]), Vector3ResultFromJSON)).value;
    }

    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    async worldScaleAt(time: number): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    async worldScaleAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    async worldScaleAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return (await new Object3dAPI(this.configuration).worldScaleAt({ ...options, object: this.value } as Parameters<Object3dAPI['worldScaleAt']>[0])).value;
    }

    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * Synchronous variant of `worldScaleAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    worldScaleAtSync(time: number): Vector3;
    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * Synchronous variant of `worldScaleAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    worldScaleAtSync(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 2D (3D) object's world scale at a time.
     *
     * Synchronous variant of `worldScaleAt`.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 2D (3D) object's world scale at a time.
     */
    worldScaleAtSync(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object3d.worldScaleAt', Object3dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object3dAPI['worldScaleAt']>[0]), Vector3ResultFromJSON)).value;
    }
}
