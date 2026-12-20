import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Object2dAPI } from '../../../../api/storyboard/Object2dAPI';
import type { Color4 } from '../../../../models/color/Color4';
import type { Node2dChild } from '../../../../models/storyboard/Node2dChild';
import type { Object2d as Object2dModel } from '../../../../models/storyboard/Object2d';
import type { Object2dInfo } from '../../../../models/storyboard/Object2dInfo';
import type { Object2dState } from '../../../../models/storyboard/Object2dState';
import type { OptionalObject2dResult } from '../../../../models/api/storyboard/OptionalObject2dResult';
import type { Scene2d } from '../../../../models/scene/Scene2d';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import { BoolResultFromJSON } from '../../../../models/api/core/BoolResult';
import { ColorResultFromJSON } from '../../../../models/api/color/ColorResult';
import { Node2dFromJSON } from '../../../../models/storyboard/Node2d';
import { Object2dFromJSON } from '../../../../models/storyboard/Object2d';
import { Object2dAddChildrenRequestToJSON } from '../../../../models/api/storyboard/Object2dAddChildrenRequest';
import { Object2dAddChildRequestToJSON } from '../../../../models/api/storyboard/Object2dAddChildRequest';
import { Object2dColorRequestToJSON } from '../../../../models/api/storyboard/Object2dColorRequest';
import { Object2dConfigureRequestToJSON } from '../../../../models/api/storyboard/Object2dConfigureRequest';
import { Object2dExcludeRequestToJSON } from '../../../../models/api/storyboard/Object2dExcludeRequest';
import { Object2dFadeRequestToJSON } from '../../../../models/api/storyboard/Object2dFadeRequest';
import { Object2dGetChildRequestToJSON } from '../../../../models/api/storyboard/Object2dGetChildRequest';
import { Object2dInfoFromJSON } from '../../../../models/storyboard/Object2dInfo';
import { Object2dRemoveChildrenRequestToJSON } from '../../../../models/api/storyboard/Object2dRemoveChildrenRequest';
import { Object2dRemoveChildRequestToJSON } from '../../../../models/api/storyboard/Object2dRemoveChildRequest';
import { Object2dRequestToJSON } from '../../../../models/api/storyboard/Object2dRequest';
import { Object2dStateFromJSON } from '../../../../models/storyboard/Object2dState';
import { Object2dStateRequestToJSON } from '../../../../models/api/storyboard/Object2dStateRequest';
import { Object2dTimeRangeRequestToJSON } from '../../../../models/api/storyboard/Object2dTimeRangeRequest';
import { Object2dTimeRequestToJSON } from '../../../../models/api/storyboard/Object2dTimeRequest';
import { OkResultFromJSON } from '../../../../models/api/core/OkResult';
import { OptionalObject2dResultFromJSON } from '../../../../models/api/storyboard/OptionalObject2dResult';
import { ParentRequestToJSON } from '../../../../models/api/storyboard/ParentRequest';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import { TimeRangeResultFromJSON } from '../../../../models/api/timeline/TimeRangeResult';
import { Vector2ResultFromJSON } from '../../../../models/api/core/Vector2Result';
import type { Node2d } from '../../../runtime/storyboard/Node2d';
import type { Object2d as Object2dRuntime } from '../../../runtime/storyboard/Object2d';
import type { Object2dAddChildOptions, Object2dAddChildrenOptions, Object2dColorOptions, Object2dConfigureOptions, Object2dExcludeOptions, Object2dFadeOptions, Object2dGetChildOptions, Object2dRemoveChildOptions, Object2dRemoveChildrenOptions, Object2dStateOptions, Object2dTimeOptions, ParentOptions } from '../../../options';
import { isObject2dAddChildOptions, isObject2dAddChildrenOptions, isObject2dColorOptions, isObject2dExcludeOptions, isObject2dFadeOptions, isObject2dGetChildOptions, isObject2dRemoveChildOptions, isObject2dRemoveChildrenOptions, isObject2dStateOptions, isObject2dTimeOptions, isParentOptions } from '../../../options';
import type { CommandEasing } from '../../../options';
import { normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Object2d` base client.
 */
export abstract class Object2d implements Disposable {
    /** Creates a new `Object2d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        readonly value: Object2dModel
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
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(time: number): Promise<Object2dState>;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(options: Object2dStateOptions): Promise<Object2dState>;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    async stateAt(...args: unknown[]): Promise<Object2dState> {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Object2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Object2dAPI['stateAt']>[0]);
    }

    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled 2D object state
     */
    stateAtSync(time: number): Object2dState;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    stateAtSync(options: Object2dStateOptions): Object2dState;
    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns The sampled 2D object state
     */
    stateAtSync(...args: unknown[]): Object2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Object2d.stateAt', Object2dStateRequestToJSON({ ...options, node: this.value } as Parameters<Object2dAPI['stateAt']>[0]), Object2dStateFromJSON);
    }

    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    async addChild(child: Node2dChild): Promise<Object2dRuntime>;
    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param options Append a child to a 2D object.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    async addChild(options: Object2dAddChildOptions): Promise<Object2dRuntime>;
    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * @param options Append a child to a 2D object.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    async addChild(...args: unknown[]): Promise<Object2dRuntime> {
        const options: Object2dAddChildOptions =
            args.length === 1 && isObject2dAddChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ child: args[0] } as Object2dAddChildOptions)
            : (() => {
                  throw new TypeError(`addChild: unsupported arguments`);
              })();
        const value = await new Object2dAPI(this.configuration).addChild({ ...options, object: this.value } as Parameters<Object2dAPI['addChild']>[0]);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * Synchronous variant of `addChild`.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    addChildSync(child: Node2dChild): Object2dRuntime;
    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * Synchronous variant of `addChild`.
     *
     * @param options Append a child to a 2D object.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    addChildSync(options: Object2dAddChildOptions): Object2dRuntime;
    /**
     * Append a child object to a 2D parent object and return the updated object.
     *
     * Synchronous variant of `addChild`.
     *
     * @param options Append a child to a 2D object.
     *
     * @returns Append a child object to a 2D parent object and return the updated object.
     */
    addChildSync(...args: unknown[]): Object2dRuntime {
        const options: Object2dAddChildOptions =
            args.length === 1 && isObject2dAddChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ child: args[0] } as Object2dAddChildOptions)
            : (() => {
                  throw new TypeError(`addChild: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object2d.addChild', Object2dAddChildRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['addChild']>[0]), Object2dFromJSON);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    async addChildren(children: Node2dChild[]): Promise<Object2dRuntime>;
    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param options Append several children to a 2D object.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    async addChildren(options: Object2dAddChildrenOptions): Promise<Object2dRuntime>;
    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * @param options Append several children to a 2D object.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    async addChildren(...args: unknown[]): Promise<Object2dRuntime> {
        const options: Object2dAddChildrenOptions =
            args.length === 1 && isObject2dAddChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ children: args[0] } as Object2dAddChildrenOptions)
            : (() => {
                  throw new TypeError(`addChildren: unsupported arguments`);
              })();
        const value = await new Object2dAPI(this.configuration).addChildren({ ...options, object: this.value } as Parameters<Object2dAPI['addChildren']>[0]);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * Synchronous variant of `addChildren`.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    addChildrenSync(children: Node2dChild[]): Object2dRuntime;
    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * Synchronous variant of `addChildren`.
     *
     * @param options Append several children to a 2D object.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    addChildrenSync(options: Object2dAddChildrenOptions): Object2dRuntime;
    /**
     * Append several children to a 2D parent object and return the updated object.
     *
     * Synchronous variant of `addChildren`.
     *
     * @param options Append several children to a 2D object.
     *
     * @returns Append several children to a 2D parent object and return the updated object.
     */
    addChildrenSync(...args: unknown[]): Object2dRuntime {
        const options: Object2dAddChildrenOptions =
            args.length === 1 && isObject2dAddChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ children: args[0] } as Object2dAddChildrenOptions)
            : (() => {
                  throw new TypeError(`addChildren: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object2d.addChildren', Object2dAddChildrenRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['addChildren']>[0]), Object2dFromJSON);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    async anchorAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    async anchorAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's local anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    async anchorAt(...args: unknown[]): Promise<Vector2> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).anchorAt({ ...options, object: this.value } as Parameters<Object2dAPI['anchorAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    anchorAtSync(time: number): Vector2;
    /**
     * Sample the 2D object's local anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    anchorAtSync(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's local anchor at a time.
     *
     * Synchronous variant of `anchorAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local anchor at a time.
     */
    anchorAtSync(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.anchorAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['anchorAt']>[0]), Vector2ResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X anchor at a time.
     */
    async anchorXAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X anchor at a time.
     */
    async anchorXAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X anchor at a time.
     */
    async anchorXAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).anchorXAt({ ...options, object: this.value } as Parameters<Object2dAPI['anchorXAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * Synchronous variant of `anchorXAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X anchor at a time.
     */
    anchorXAtSync(time: number): number;
    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * Synchronous variant of `anchorXAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X anchor at a time.
     */
    anchorXAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local X anchor at a time.
     *
     * Synchronous variant of `anchorXAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X anchor at a time.
     */
    anchorXAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.anchorXAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['anchorXAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y anchor at a time.
     */
    async anchorYAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y anchor at a time.
     */
    async anchorYAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y anchor at a time.
     */
    async anchorYAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).anchorYAt({ ...options, object: this.value } as Parameters<Object2dAPI['anchorYAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * Synchronous variant of `anchorYAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y anchor at a time.
     */
    anchorYAtSync(time: number): number;
    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * Synchronous variant of `anchorYAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y anchor at a time.
     */
    anchorYAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local Y anchor at a time.
     *
     * Synchronous variant of `anchorYAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y anchor at a time.
     */
    anchorYAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.anchorYAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['anchorYAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(time: number, color: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(options: Object2dColorOptions): Promise<void>;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    async color(...args: unknown[]): Promise<void> {
        const options: Object2dColorOptions =
            args.length === 1 && isObject2dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object2dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object2dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object2dColorOptions)
            : (() => {
                  throw new TypeError(`color: unsupported arguments`);
              })();
        await new Object2dAPI(this.configuration).color({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object2dAPI['color']>[0]), object: this.value } as Parameters<Object2dAPI['color']>[0]);
    }

    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    colorSync(time: number, color: Color4 | null): void;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    colorSync(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    colorSync(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    colorSync(options: Object2dColorOptions): void;
    /**
     * Apply a color command to the 2D object and its descendants.
     *
     * Synchronous variant of `color`.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color command to the 2D object and its descendants.
     */
    colorSync(...args: unknown[]): void {
        const options: Object2dColorOptions =
            args.length === 1 && isObject2dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object2dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object2dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object2dColorOptions)
            : (() => {
                  throw new TypeError(`color: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Object2d.color', Object2dColorRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object2dAPI['color']>[0]), object: this.value } as Parameters<Object2dAPI['color']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the 2D object's color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's color at a time.
     */
    async colorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D object's color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color at a time.
     */
    async colorAt(options: Object2dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D object's color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color at a time.
     */
    async colorAt(...args: unknown[]): Promise<Color4> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).colorAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorAt']>[0])).value;
    }

    /**
     * Sample the 2D object's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's color at a time.
     */
    colorAtSync(time: number): Color4;
    /**
     * Sample the 2D object's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color at a time.
     */
    colorAtSync(options: Object2dTimeOptions): Color4;
    /**
     * Sample the 2D object's color at a time.
     *
     * Synchronous variant of `colorAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color at a time.
     */
    colorAtSync(...args: unknown[]): Color4 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.colorAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['colorAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     */
    async colorEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     */
    async colorEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     */
    async colorEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorEasingAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).colorEasingAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     *
     * Synchronous variant of `colorEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     */
    colorEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     *
     * Synchronous variant of `colorEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     */
    colorEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     *
     * Synchronous variant of `colorEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active color command on the Object2d at a time.
     */
    colorEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.colorEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['colorEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(time: number, color: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(options: Object2dColorOptions): Promise<void>;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    async colorHsb(...args: unknown[]): Promise<void> {
        const options: Object2dColorOptions =
            args.length === 1 && isObject2dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object2dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object2dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object2dColorOptions)
            : (() => {
                  throw new TypeError(`colorHsb: unsupported arguments`);
              })();
        await new Object2dAPI(this.configuration).colorHsb({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object2dAPI['colorHsb']>[0]), object: this.value } as Parameters<Object2dAPI['colorHsb']>[0]);
    }

    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param time The command start time in milliseconds.
     * @param color The color at the start.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsbSync(time: number, color: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsbSync(startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startColor The color at the start.
     * @param endColor The color at the end.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsbSync(easing: CommandEasing, startTime: number, endTime: number, startColor: Color4 | null, endColor: Color4 | null): void;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsbSync(options: Object2dColorOptions): void;
    /**
     * Apply a color-HSB command to the 2D object and its descendants.
     *
     * Synchronous variant of `colorHsb`.
     *
     * @param options A 2D object color mutation request.
     *
     * @returns Apply a color-HSB command to the 2D object and its descendants.
     */
    colorHsbSync(...args: unknown[]): void {
        const options: Object2dColorOptions =
            args.length === 1 && isObject2dColorOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object2dColorOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object2dColorOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object2dColorOptions)
            : (() => {
                  throw new TypeError(`colorHsb: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Object2d.colorHsb', Object2dColorRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object2dAPI['colorHsb']>[0]), object: this.value } as Parameters<Object2dAPI['colorHsb']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    async colorHsbAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    async colorHsbAt(options: Object2dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    async colorHsbAt(...args: unknown[]): Promise<Color4> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).colorHsbAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorHsbAt']>[0])).value;
    }

    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * Synchronous variant of `colorHsbAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    colorHsbAtSync(time: number): Color4;
    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * Synchronous variant of `colorHsbAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    colorHsbAtSync(options: Object2dTimeOptions): Color4;
    /**
     * Sample the 2D object's color-HSB value at a time.
     *
     * Synchronous variant of `colorHsbAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's color-HSB value at a time.
     */
    colorHsbAtSync(...args: unknown[]): Color4 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.colorHsbAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['colorHsbAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     */
    async colorHsbEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     */
    async colorHsbEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     */
    async colorHsbEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbEasingAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).colorHsbEasingAt({ ...options, object: this.value } as Parameters<Object2dAPI['colorHsbEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     *
     * Synchronous variant of `colorHsbEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     */
    colorHsbEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     *
     * Synchronous variant of `colorHsbEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     */
    colorHsbEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     *
     * Synchronous variant of `colorHsbEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active colorHsb command on the Object2d at a time.
     */
    colorHsbEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.colorHsbEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['colorHsbEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Object2dConfigureOptions): Promise<Object2dInfo> {
        return new Object2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Object2dAPI['configure']>[0]);
    }

    /**
     * Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 2D object's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Object2dConfigureOptions): Object2dInfo {
        return syncBridgeCall(this.configuration, 'Object2d.configure', Object2dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['configure']>[0]), Object2dInfoFromJSON);
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param time The command start time in milliseconds.
     * @param fade The opacity at the start.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(time: number, fade: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(startTime: number, endTime: number, startFade: number | null, endFade: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(easing: CommandEasing, startTime: number, endTime: number, startFade: number | null, endFade: number | null): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param options A 2D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(options: Object2dFadeOptions): Promise<void>;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * @param options A 2D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    async fade(...args: unknown[]): Promise<void> {
        const options: Object2dFadeOptions =
            args.length === 1 && isObject2dFadeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object2dFadeOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object2dFadeOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object2dFadeOptions)
            : (() => {
                  throw new TypeError(`fade: unsupported arguments`);
              })();
        await new Object2dAPI(this.configuration).fade({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object2dAPI['fade']>[0]), object: this.value } as Parameters<Object2dAPI['fade']>[0]);
    }

    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param time The command start time in milliseconds.
     * @param fade The opacity at the start.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fadeSync(time: number, fade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fadeSync(startTime: number, endTime: number, startFade: number | null, endFade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startFade The opacity at the start.
     * @param endFade The opacity at the end.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fadeSync(easing: CommandEasing, startTime: number, endTime: number, startFade: number | null, endFade: number | null): void;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param options A 2D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fadeSync(options: Object2dFadeOptions): void;
    /**
     * Apply an opacity fade command to the 2D object and its descendants.
     *
     * Synchronous variant of `fade`.
     *
     * @param options A 2D object fade-opacity mutation request.
     *
     * @returns Apply an opacity fade command to the 2D object and its descendants.
     */
    fadeSync(...args: unknown[]): void {
        const options: Object2dFadeOptions =
            args.length === 1 && isObject2dFadeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Object2dFadeOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Object2dFadeOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Object2dFadeOptions)
            : (() => {
                  throw new TypeError(`fade: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Object2d.fade', Object2dFadeRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Object2dAPI['fade']>[0]), object: this.value } as Parameters<Object2dAPI['fade']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     */
    async fadeEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     */
    async fadeEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     */
    async fadeEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`fadeEasingAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).fadeEasingAt({ ...options, object: this.value } as Parameters<Object2dAPI['fadeEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     *
     * Synchronous variant of `fadeEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     */
    fadeEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     *
     * Synchronous variant of `fadeEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     */
    fadeEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     *
     * Synchronous variant of `fadeEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active fade command on the Object2d at a time.
     */
    fadeEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`fadeEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.fadeEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['fadeEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Return the child at an index of a 2D parent object, such as one unit of a text.
     *
     * @param index The zero-based child index.
     *
     * @returns Return the child at an index of a 2D parent object, such as one unit of a text.
     */
    async getChild(index: number): Promise<Node2d>;
    /**
     * Return the child at an index of a 2D parent object, such as one unit of a text.
     *
     * @param options Look up a child of a 2D object by index.
     *
     * @returns Return the child at an index of a 2D parent object, such as one unit of a text.
     */
    async getChild(options: Object2dGetChildOptions): Promise<Node2d>;
    /**
     * Return the child at an index of a 2D parent object, such as one unit of a text.
     *
     * @param options Look up a child of a 2D object by index.
     *
     * @returns Return the child at an index of a 2D parent object, such as one unit of a text.
     */
    async getChild(...args: unknown[]): Promise<Node2d> {
        const options: Object2dGetChildOptions =
            args.length === 1 && isObject2dGetChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object2dGetChildOptions)
            : (() => {
                  throw new TypeError(`getChild: unsupported arguments`);
              })();
        const value = await new Object2dAPI(this.configuration).getChild({ ...options, object: this.value } as Parameters<Object2dAPI['getChild']>[0]);
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Return the child at an index of a 2D parent object, such as one unit of a text.
     *
     * Synchronous variant of `getChild`.
     *
     * @param index The zero-based child index.
     *
     * @returns Return the child at an index of a 2D parent object, such as one unit of a text.
     */
    getChildSync(index: number): Node2d;
    /**
     * Return the child at an index of a 2D parent object, such as one unit of a text.
     *
     * Synchronous variant of `getChild`.
     *
     * @param options Look up a child of a 2D object by index.
     *
     * @returns Return the child at an index of a 2D parent object, such as one unit of a text.
     */
    getChildSync(options: Object2dGetChildOptions): Node2d;
    /**
     * Return the child at an index of a 2D parent object, such as one unit of a text.
     *
     * Synchronous variant of `getChild`.
     *
     * @param options Look up a child of a 2D object by index.
     *
     * @returns Return the child at an index of a 2D parent object, such as one unit of a text.
     */
    getChildSync(...args: unknown[]): Node2d {
        const options: Object2dGetChildOptions =
            args.length === 1 && isObject2dGetChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object2dGetChildOptions)
            : (() => {
                  throw new TypeError(`getChild: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object2d.getChild', Object2dGetChildRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['getChild']>[0]), Node2dFromJSON);
        return this.createValueClient('Node2d', value) as Node2d;
    }

    /**
     * Return the 2D object's identity, hierarchy and configuration information.
     *
     * @returns Return the 2D object's identity, hierarchy and configuration information.
     */
    async info(): Promise<Object2dInfo> {
        return new Object2dAPI(this.configuration).info({ object: this.value } as Parameters<Object2dAPI['info']>[0]);
    }

    /**
     * Return the 2D object's identity, hierarchy and configuration information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 2D object's identity, hierarchy and configuration information.
     */
    infoSync(): Object2dInfo {
        return syncBridgeCall(this.configuration, 'Object2d.info', Object2dRequestToJSON({ object: this.value } as Parameters<Object2dAPI['info']>[0]), Object2dInfoFromJSON);
    }

    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    async isActive(time: number): Promise<boolean>;
    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    async isActive(options: Object2dTimeOptions): Promise<boolean>;
    /**
     * Return whether the 2D object has active commands at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    async isActive(...args: unknown[]): Promise<boolean> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).isActive({ ...options, object: this.value } as Parameters<Object2dAPI['isActive']>[0])).value;
    }

    /**
     * Return whether the 2D object has active commands at a time.
     *
     * Synchronous variant of `isActive`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    isActiveSync(time: number): boolean;
    /**
     * Return whether the 2D object has active commands at a time.
     *
     * Synchronous variant of `isActive`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    isActiveSync(options: Object2dTimeOptions): boolean;
    /**
     * Return whether the 2D object has active commands at a time.
     *
     * Synchronous variant of `isActive`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Return whether the 2D object has active commands at a time.
     */
    isActiveSync(...args: unknown[]): boolean {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.isActive', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['isActive']>[0]), BoolResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    async opacityAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    async opacityAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    async opacityAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).opacityAt({ ...options, object: this.value } as Parameters<Object2dAPI['opacityAt']>[0])).value;
    }

    /**
     * Sample the 2D object's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    opacityAtSync(time: number): number;
    /**
     * Sample the 2D object's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    opacityAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's opacity at a time.
     *
     * Synchronous variant of `opacityAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's opacity at a time.
     */
    opacityAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`opacityAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.opacityAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['opacityAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(): Promise<OptionalObject2dResult>;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(scene: Scene2d | null): Promise<OptionalObject2dResult>;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param options The remaining options (`scene3d`).
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(scene: Scene2d | null, options?: Omit<ParentOptions, 'scene'>): Promise<OptionalObject2dResult>;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(options: ParentOptions): Promise<OptionalObject2dResult>;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    async parent(...args: unknown[]): Promise<OptionalObject2dResult> {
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
        return new Object2dAPI(this.configuration).parent({ ...options, child: this.value } as Parameters<Object2dAPI['parent']>[0]);
    }

    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parentSync(): OptionalObject2dResult;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @param scene The root scene, when resolving a scene child parent.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parentSync(scene: Scene2d | null): OptionalObject2dResult;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @param scene The root scene, when resolving a scene child parent.
     * @param options The remaining options (`scene3d`).
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parentSync(scene: Scene2d | null, options?: Omit<ParentOptions, 'scene'>): OptionalObject2dResult;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parentSync(options: ParentOptions): OptionalObject2dResult;
    /**
     * Return the 2D object's parent in its scene tree, when present.
     *
     * Synchronous variant of `parent`.
     *
     * @param options A request for the current object's parent in a tree.
     *
     * @returns Return the 2D object's parent in its scene tree, when present.
     */
    parentSync(...args: unknown[]): OptionalObject2dResult {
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
        return syncBridgeCall(this.configuration, 'Object2d.parent', ParentRequestToJSON({ ...options, child: this.value } as Parameters<Object2dAPI['parent']>[0]), OptionalObject2dResultFromJSON);
    }

    /**
     * Sample the 2D object's local position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    async positionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's local position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    async positionAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's local position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    async positionAt(...args: unknown[]): Promise<Vector2> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).positionAt({ ...options, object: this.value } as Parameters<Object2dAPI['positionAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    positionAtSync(time: number): Vector2;
    /**
     * Sample the 2D object's local position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    positionAtSync(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's local position at a time.
     *
     * Synchronous variant of `positionAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local position at a time.
     */
    positionAtSync(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.positionAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['positionAt']>[0]), Vector2ResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's local X position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X position at a time.
     */
    async positionXAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local X position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X position at a time.
     */
    async positionXAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local X position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X position at a time.
     */
    async positionXAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionXAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).positionXAt({ ...options, object: this.value } as Parameters<Object2dAPI['positionXAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local X position at a time.
     *
     * Synchronous variant of `positionXAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X position at a time.
     */
    positionXAtSync(time: number): number;
    /**
     * Sample the 2D object's local X position at a time.
     *
     * Synchronous variant of `positionXAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X position at a time.
     */
    positionXAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local X position at a time.
     *
     * Synchronous variant of `positionXAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X position at a time.
     */
    positionXAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionXAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.positionXAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['positionXAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's local Y position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y position at a time.
     */
    async positionYAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local Y position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y position at a time.
     */
    async positionYAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local Y position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y position at a time.
     */
    async positionYAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionYAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).positionYAt({ ...options, object: this.value } as Parameters<Object2dAPI['positionYAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local Y position at a time.
     *
     * Synchronous variant of `positionYAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y position at a time.
     */
    positionYAtSync(time: number): number;
    /**
     * Sample the 2D object's local Y position at a time.
     *
     * Synchronous variant of `positionYAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y position at a time.
     */
    positionYAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local Y position at a time.
     *
     * Synchronous variant of `positionYAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y position at a time.
     */
    positionYAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`positionYAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.positionYAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['positionYAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param index The zero-based child index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    async removeChild(index: number): Promise<Object2dRuntime>;
    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param options Remove a child from a 2D object by index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    async removeChild(options: Object2dRemoveChildOptions): Promise<Object2dRuntime>;
    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * @param options Remove a child from a 2D object by index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    async removeChild(...args: unknown[]): Promise<Object2dRuntime> {
        const options: Object2dRemoveChildOptions =
            args.length === 1 && isObject2dRemoveChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object2dRemoveChildOptions)
            : (() => {
                  throw new TypeError(`removeChild: unsupported arguments`);
              })();
        const value = await new Object2dAPI(this.configuration).removeChild({ ...options, object: this.value } as Parameters<Object2dAPI['removeChild']>[0]);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * Synchronous variant of `removeChild`.
     *
     * @param index The zero-based child index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    removeChildSync(index: number): Object2dRuntime;
    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * Synchronous variant of `removeChild`.
     *
     * @param options Remove a child from a 2D object by index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    removeChildSync(options: Object2dRemoveChildOptions): Object2dRuntime;
    /**
     * Remove a child by index from a 2D parent object and return the updated object.
     *
     * Synchronous variant of `removeChild`.
     *
     * @param options Remove a child from a 2D object by index.
     *
     * @returns Remove a child by index from a 2D parent object and return the updated object.
     */
    removeChildSync(...args: unknown[]): Object2dRuntime {
        const options: Object2dRemoveChildOptions =
            args.length === 1 && isObject2dRemoveChildOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as Object2dRemoveChildOptions)
            : (() => {
                  throw new TypeError(`removeChild: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object2d.removeChild', Object2dRemoveChildRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['removeChild']>[0]), Object2dFromJSON);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param indexes The zero-based child indexes.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    async removeChildren(indexes: number[]): Promise<Object2dRuntime>;
    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param options Remove several children from a 2D object by index.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    async removeChildren(options: Object2dRemoveChildrenOptions): Promise<Object2dRuntime>;
    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * @param options Remove several children from a 2D object by index.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    async removeChildren(...args: unknown[]): Promise<Object2dRuntime> {
        const options: Object2dRemoveChildrenOptions =
            args.length === 1 && isObject2dRemoveChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ indexes: args[0] } as Object2dRemoveChildrenOptions)
            : (() => {
                  throw new TypeError(`removeChildren: unsupported arguments`);
              })();
        const value = await new Object2dAPI(this.configuration).removeChildren({ ...options, object: this.value } as Parameters<Object2dAPI['removeChildren']>[0]);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * Synchronous variant of `removeChildren`.
     *
     * @param indexes The zero-based child indexes.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    removeChildrenSync(indexes: number[]): Object2dRuntime;
    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * Synchronous variant of `removeChildren`.
     *
     * @param options Remove several children from a 2D object by index.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    removeChildrenSync(options: Object2dRemoveChildrenOptions): Object2dRuntime;
    /**
     * Remove several children by index from a 2D parent object and return the updated object.
     *
     * Synchronous variant of `removeChildren`.
     *
     * @param options Remove several children from a 2D object by index.
     *
     * @returns Remove several children by index from a 2D parent object and return the updated object.
     */
    removeChildrenSync(...args: unknown[]): Object2dRuntime {
        const options: Object2dRemoveChildrenOptions =
            args.length === 1 && isObject2dRemoveChildrenOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ indexes: args[0] } as Object2dRemoveChildrenOptions)
            : (() => {
                  throw new TypeError(`removeChildren: unsupported arguments`);
              })();
        const value = syncBridgeCall(this.configuration, 'Object2d.removeChildren', Object2dRemoveChildrenRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['removeChildren']>[0]), Object2dFromJSON);
        return this.createValueClient('Object2d', value) as Object2dRuntime;
    }

    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    async rotationAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    async rotationAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    async rotationAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).rotationAt({ ...options, object: this.value } as Parameters<Object2dAPI['rotationAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    rotationAtSync(time: number): number;
    /**
     * Sample the 2D object's local rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    rotationAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local rotation at a time.
     *
     * Synchronous variant of `rotationAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local rotation at a time.
     */
    rotationAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.rotationAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['rotationAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X rotation at a time.
     */
    async rotationXAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X rotation at a time.
     */
    async rotationXAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X rotation at a time.
     */
    async rotationXAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationXAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).rotationXAt({ ...options, object: this.value } as Parameters<Object2dAPI['rotationXAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * Synchronous variant of `rotationXAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X rotation at a time.
     */
    rotationXAtSync(time: number): number;
    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * Synchronous variant of `rotationXAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X rotation at a time.
     */
    rotationXAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local X rotation at a time.
     *
     * Synchronous variant of `rotationXAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X rotation at a time.
     */
    rotationXAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationXAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.rotationXAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['rotationXAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y rotation at a time.
     */
    async rotationYAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y rotation at a time.
     */
    async rotationYAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y rotation at a time.
     */
    async rotationYAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationYAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).rotationYAt({ ...options, object: this.value } as Parameters<Object2dAPI['rotationYAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * Synchronous variant of `rotationYAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y rotation at a time.
     */
    rotationYAtSync(time: number): number;
    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * Synchronous variant of `rotationYAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y rotation at a time.
     */
    rotationYAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local Y rotation at a time.
     *
     * Synchronous variant of `rotationYAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y rotation at a time.
     */
    rotationYAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotationYAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.rotationYAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['rotationYAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    async scaleAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    async scaleAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's local scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    async scaleAt(...args: unknown[]): Promise<Vector2> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).scaleAt({ ...options, object: this.value } as Parameters<Object2dAPI['scaleAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local scale at a time.
     *
     * Synchronous variant of `scaleAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    scaleAtSync(time: number): Vector2;
    /**
     * Sample the 2D object's local scale at a time.
     *
     * Synchronous variant of `scaleAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    scaleAtSync(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's local scale at a time.
     *
     * Synchronous variant of `scaleAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local scale at a time.
     */
    scaleAtSync(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.scaleAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['scaleAt']>[0]), Vector2ResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's local X scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X scale at a time.
     */
    async scaleXAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local X scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X scale at a time.
     */
    async scaleXAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local X scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X scale at a time.
     */
    async scaleXAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).scaleXAt({ ...options, object: this.value } as Parameters<Object2dAPI['scaleXAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local X scale at a time.
     *
     * Synchronous variant of `scaleXAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local X scale at a time.
     */
    scaleXAtSync(time: number): number;
    /**
     * Sample the 2D object's local X scale at a time.
     *
     * Synchronous variant of `scaleXAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X scale at a time.
     */
    scaleXAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local X scale at a time.
     *
     * Synchronous variant of `scaleXAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local X scale at a time.
     */
    scaleXAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.scaleXAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['scaleXAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y scale at a time.
     */
    async scaleYAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y scale at a time.
     */
    async scaleYAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y scale at a time.
     */
    async scaleYAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).scaleYAt({ ...options, object: this.value } as Parameters<Object2dAPI['scaleYAt']>[0])).value;
    }

    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * Synchronous variant of `scaleYAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's local Y scale at a time.
     */
    scaleYAtSync(time: number): number;
    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * Synchronous variant of `scaleYAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y scale at a time.
     */
    scaleYAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's local Y scale at a time.
     *
     * Synchronous variant of `scaleYAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's local Y scale at a time.
     */
    scaleYAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.scaleYAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['scaleYAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    async setExclude(exclude: boolean): Promise<void>;
    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param options A 2D object exclusion mutation request.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    async setExclude(options: Object2dExcludeOptions): Promise<void>;
    /**
     * Set whether the 2D object is excluded from output.
     *
     * @param options A 2D object exclusion mutation request.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    async setExclude(...args: unknown[]): Promise<void> {
        const options: Object2dExcludeOptions =
            args.length === 1 && isObject2dExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as Object2dExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        await new Object2dAPI(this.configuration).setExclude({ ...options, object: this.value } as Parameters<Object2dAPI['setExclude']>[0]);
    }

    /**
     * Set whether the 2D object is excluded from output.
     *
     * Synchronous variant of `setExclude`.
     *
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    setExcludeSync(exclude: boolean): void;
    /**
     * Set whether the 2D object is excluded from output.
     *
     * Synchronous variant of `setExclude`.
     *
     * @param options A 2D object exclusion mutation request.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    setExcludeSync(options: Object2dExcludeOptions): void;
    /**
     * Set whether the 2D object is excluded from output.
     *
     * Synchronous variant of `setExclude`.
     *
     * @param options A 2D object exclusion mutation request.
     *
     * @returns Set whether the 2D object is excluded from output.
     */
    setExcludeSync(...args: unknown[]): void {
        const options: Object2dExcludeOptions =
            args.length === 1 && isObject2dExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as Object2dExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Object2d.setExclude', Object2dExcludeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['setExclude']>[0]), OkResultFromJSON);
    }

    /**
     * Return the 2D object subtree's keyframed time span.
     *
     * @returns Return the 2D object subtree's keyframed time span.
     */
    async timeRange(): Promise<TimeRangeResult> {
        return new Object2dAPI(this.configuration).timeRange({ object: this.value } as Parameters<Object2dAPI['timeRange']>[0]);
    }

    /**
     * Return the 2D object subtree's keyframed time span.
     *
     * Synchronous variant of `timeRange`.
     *
     * @returns Return the 2D object subtree's keyframed time span.
     */
    timeRangeSync(): TimeRangeResult {
        return syncBridgeCall(this.configuration, 'Object2d.timeRange', Object2dTimeRangeRequestToJSON({ object: this.value } as Parameters<Object2dAPI['timeRange']>[0]), TimeRangeResultFromJSON);
    }

    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    async worldAnchorAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    async worldAnchorAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's world anchor at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    async worldAnchorAt(...args: unknown[]): Promise<Vector2> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldAnchorAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).worldAnchorAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldAnchorAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world anchor at a time.
     *
     * Synchronous variant of `worldAnchorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    worldAnchorAtSync(time: number): Vector2;
    /**
     * Sample the 2D object's world anchor at a time.
     *
     * Synchronous variant of `worldAnchorAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    worldAnchorAtSync(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's world anchor at a time.
     *
     * Synchronous variant of `worldAnchorAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world anchor at a time.
     */
    worldAnchorAtSync(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldAnchorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.worldAnchorAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['worldAnchorAt']>[0]), Vector2ResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's world color at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    async worldColorAt(time: number): Promise<Color4>;
    /**
     * Sample the 2D object's world color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    async worldColorAt(options: Object2dTimeOptions): Promise<Color4>;
    /**
     * Sample the 2D object's world color at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    async worldColorAt(...args: unknown[]): Promise<Color4> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).worldColorAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldColorAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world color at a time.
     *
     * Synchronous variant of `worldColorAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    worldColorAtSync(time: number): Color4;
    /**
     * Sample the 2D object's world color at a time.
     *
     * Synchronous variant of `worldColorAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    worldColorAtSync(options: Object2dTimeOptions): Color4;
    /**
     * Sample the 2D object's world color at a time.
     *
     * Synchronous variant of `worldColorAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world color at a time.
     */
    worldColorAtSync(...args: unknown[]): Color4 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldColorAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.worldColorAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['worldColorAt']>[0]), ColorResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    async worldOpacityAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    async worldOpacityAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's world opacity at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    async worldOpacityAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).worldOpacityAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldOpacityAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world opacity at a time.
     *
     * Synchronous variant of `worldOpacityAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    worldOpacityAtSync(time: number): number;
    /**
     * Sample the 2D object's world opacity at a time.
     *
     * Synchronous variant of `worldOpacityAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    worldOpacityAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's world opacity at a time.
     *
     * Synchronous variant of `worldOpacityAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world opacity at a time.
     */
    worldOpacityAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldOpacityAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.worldOpacityAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['worldOpacityAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's world position at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    async worldPositionAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's world position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    async worldPositionAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's world position at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    async worldPositionAt(...args: unknown[]): Promise<Vector2> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).worldPositionAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldPositionAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    worldPositionAtSync(time: number): Vector2;
    /**
     * Sample the 2D object's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    worldPositionAtSync(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's world position at a time.
     *
     * Synchronous variant of `worldPositionAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world position at a time.
     */
    worldPositionAtSync(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldPositionAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.worldPositionAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['worldPositionAt']>[0]), Vector2ResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    async worldRotationAt(time: number): Promise<number>;
    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    async worldRotationAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the 2D object's world rotation at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    async worldRotationAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).worldRotationAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldRotationAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    worldRotationAtSync(time: number): number;
    /**
     * Sample the 2D object's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    worldRotationAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the 2D object's world rotation at a time.
     *
     * Synchronous variant of `worldRotationAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world rotation at a time.
     */
    worldRotationAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldRotationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.worldRotationAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['worldRotationAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    async worldScaleAt(time: number): Promise<Vector2>;
    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    async worldScaleAt(options: Object2dTimeOptions): Promise<Vector2>;
    /**
     * Sample the 2D object's world scale at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    async worldScaleAt(...args: unknown[]): Promise<Vector2> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return (await new Object2dAPI(this.configuration).worldScaleAt({ ...options, object: this.value } as Parameters<Object2dAPI['worldScaleAt']>[0])).value;
    }

    /**
     * Sample the 2D object's world scale at a time.
     *
     * Synchronous variant of `worldScaleAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    worldScaleAtSync(time: number): Vector2;
    /**
     * Sample the 2D object's world scale at a time.
     *
     * Synchronous variant of `worldScaleAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    worldScaleAtSync(options: Object2dTimeOptions): Vector2;
    /**
     * Sample the 2D object's world scale at a time.
     *
     * Synchronous variant of `worldScaleAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2D object's world scale at a time.
     */
    worldScaleAtSync(...args: unknown[]): Vector2 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`worldScaleAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Object2d.worldScaleAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Object2dAPI['worldScaleAt']>[0]), Vector2ResultFromJSON)).value;
    }
}
