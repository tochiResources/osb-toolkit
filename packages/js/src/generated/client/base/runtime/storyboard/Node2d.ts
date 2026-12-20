import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import { Node2dAPI } from '../../../../api/storyboard/Node2dAPI';
import { Object2d as Object2dBase } from './Object2d';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { Node2d as Node2dModel } from '../../../../models/storyboard/Node2d';
import type { Node2dInfo } from '../../../../models/storyboard/Node2dInfo';
import type { Node2dState } from '../../../../models/storyboard/Node2dState';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { ParameterType } from '../../../../models/command/ParameterType';
import type { SpriteCommandStats } from '../../../../models/storyboard/SpriteCommandStats';
import type { SpriteCommandsResult } from '../../../../models/api/storyboard/SpriteCommandsResult';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import { BoolResultFromJSON } from '../../../../models/api/core/BoolResult';
import { Node2dBoundsRequestToJSON } from '../../../../models/api/storyboard/Node2dBoundsRequest';
import { Node2dClearRequestToJSON } from '../../../../models/api/storyboard/Node2dClearRequest';
import { Node2dCommandRequestToJSON } from '../../../../models/api/storyboard/Node2dCommandRequest';
import { Node2dConfigureRequestToJSON } from '../../../../models/api/storyboard/Node2dConfigureRequest';
import { Node2dInfoFromJSON } from '../../../../models/storyboard/Node2dInfo';
import { Node2dLoopRequestToJSON } from '../../../../models/api/storyboard/Node2dLoopRequest';
import { Node2dNameRequestToJSON } from '../../../../models/api/storyboard/Node2dNameRequest';
import { Node2dOrientationRequestToJSON } from '../../../../models/api/storyboard/Node2dOrientationRequest';
import { Node2dParameterCommandRequestToJSON } from '../../../../models/api/storyboard/Node2dParameterCommandRequest';
import { Node2dRequestToJSON } from '../../../../models/api/storyboard/Node2dRequest';
import { Node2dScalarCommandRequestToJSON } from '../../../../models/api/storyboard/Node2dScalarCommandRequest';
import { Node2dStateFromJSON } from '../../../../models/storyboard/Node2dState';
import { Node2dToggleCommandRequestToJSON } from '../../../../models/api/storyboard/Node2dToggleCommandRequest';
import { Node2dTriggerRequestToJSON } from '../../../../models/api/storyboard/Node2dTriggerRequest';
import { Node2dVectorCommandRequestToJSON } from '../../../../models/api/storyboard/Node2dVectorCommandRequest';
import { Object2dRequestToJSON } from '../../../../models/api/storyboard/Object2dRequest';
import { Object2dStateRequestToJSON } from '../../../../models/api/storyboard/Object2dStateRequest';
import { Object2dTimeRequestToJSON } from '../../../../models/api/storyboard/Object2dTimeRequest';
import { OkResultFromJSON } from '../../../../models/api/core/OkResult';
import { ScalarResultFromJSON } from '../../../../models/api/core/ScalarResult';
import { SpriteCommandsResultFromJSON } from '../../../../models/api/storyboard/SpriteCommandsResult';
import { SpriteCommandStatsFromJSON } from '../../../../models/storyboard/SpriteCommandStats';
import { Vector4ResultFromJSON } from '../../../../models/api/core/Vector4Result';
import type { Node2dBoundsOptions, Node2dClearOptions, Node2dCommandOptions, Node2dConfigureOptions, Node2dLoopOptions, Node2dNameOptions, Node2dOrientationOptions, Node2dParameterCommandOptions, Node2dScalarCommandOptions, Node2dToggleCommandOptions, Node2dTriggerOptions, Node2dVectorCommandOptions, Object2dStateOptions, Object2dTimeOptions } from '../../../options';
import { isNode2dBoundsOptions, isNode2dClearOptions, isNode2dCommandOptions, isNode2dLoopOptions, isNode2dNameOptions, isNode2dOrientationOptions, isNode2dParameterCommandOptions, isNode2dScalarCommandOptions, isNode2dToggleCommandOptions, isNode2dTriggerOptions, isNode2dVectorCommandOptions, isObject2dStateOptions, isObject2dTimeOptions } from '../../../options';
import type { CommandEasing } from '../../../options';
import { normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Node2d` base client.
 */
export abstract class Node2d extends Object2dBase implements Disposable {
    /** Creates a new `Node2d` base client. */
    constructor(
        configuration: Configuration,
        value: Node2dModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Node2dModel & Object2d;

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
     * Toggle additive blending on to the 2d node.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle additive blending on to the 2d node.
     */
    async additive(time: number): Promise<void>;
    /**
     * Toggle additive blending on to the 2d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle additive blending on to the 2d node.
     */
    async additive(startTime: number, endTime: number): Promise<void>;
    /**
     * Toggle additive blending on to the 2d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle additive blending on to the 2d node.
     */
    async additive(options: Node2dToggleCommandOptions): Promise<void>;
    /**
     * Toggle additive blending on to the 2d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle additive blending on to the 2d node.
     */
    async additive(...args: unknown[]): Promise<void> {
        const options: Node2dToggleCommandOptions =
            args.length === 1 && isNode2dToggleCommandOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Node2dToggleCommandOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Node2dToggleCommandOptions)
            : (() => {
                  throw new TypeError(`additive: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).additive({ ...options, object: this.value } as Parameters<Node2dAPI['additive']>[0]);
    }

    /**
     * Toggle additive blending on to the 2d node.
     *
     * Synchronous variant of `additive`.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle additive blending on to the 2d node.
     */
    additiveSync(time: number): void;
    /**
     * Toggle additive blending on to the 2d node.
     *
     * Synchronous variant of `additive`.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle additive blending on to the 2d node.
     */
    additiveSync(startTime: number, endTime: number): void;
    /**
     * Toggle additive blending on to the 2d node.
     *
     * Synchronous variant of `additive`.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle additive blending on to the 2d node.
     */
    additiveSync(options: Node2dToggleCommandOptions): void;
    /**
     * Toggle additive blending on to the 2d node.
     *
     * Synchronous variant of `additive`.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle additive blending on to the 2d node.
     */
    additiveSync(...args: unknown[]): void {
        const options: Node2dToggleCommandOptions =
            args.length === 1 && isNode2dToggleCommandOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Node2dToggleCommandOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Node2dToggleCommandOptions)
            : (() => {
                  throw new TypeError(`additive: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.additive', Node2dToggleCommandRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['additive']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     */
    async additiveEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     */
    async additiveEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     */
    async additiveEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`additiveEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).additiveEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['additiveEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     *
     * Synchronous variant of `additiveEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     */
    additiveEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     *
     * Synchronous variant of `additiveEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     */
    additiveEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     *
     * Synchronous variant of `additiveEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node2d at a time.
     */
    additiveEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`additiveEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.additiveEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['additiveEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchor The starting vector value.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(time: number, anchor: Vector2): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(startTime: number, endTime: number, startAnchor: Vector2, endAnchor: Vector2): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(easing: CommandEasing, startTime: number, endTime: number, startAnchor: Vector2, endAnchor: Vector2): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(options: Node2dVectorCommandOptions): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(...args: unknown[]): Promise<void> {
        const options: Node2dVectorCommandOptions =
            args.length === 1 && isNode2dVectorCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dVectorCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dVectorCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dVectorCommandOptions)
            : (() => {
                  throw new TypeError(`anchor: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).anchor({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['anchor']>[0]), object: this.value } as Parameters<Node2dAPI['anchor']>[0]);
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * Synchronous variant of `anchor`.
     *
     * @param time The command start time in milliseconds.
     * @param anchor The starting vector value.
     *
     * @returns Append an anchor command to the 2d node.
     */
    anchorSync(time: number, anchor: Vector2): void;
    /**
     * Append an anchor command to the 2d node.
     *
     * Synchronous variant of `anchor`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     *
     * @returns Append an anchor command to the 2d node.
     */
    anchorSync(startTime: number, endTime: number, startAnchor: Vector2, endAnchor: Vector2): void;
    /**
     * Append an anchor command to the 2d node.
     *
     * Synchronous variant of `anchor`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     *
     * @returns Append an anchor command to the 2d node.
     */
    anchorSync(easing: CommandEasing, startTime: number, endTime: number, startAnchor: Vector2, endAnchor: Vector2): void;
    /**
     * Append an anchor command to the 2d node.
     *
     * Synchronous variant of `anchor`.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append an anchor command to the 2d node.
     */
    anchorSync(options: Node2dVectorCommandOptions): void;
    /**
     * Append an anchor command to the 2d node.
     *
     * Synchronous variant of `anchor`.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append an anchor command to the 2d node.
     */
    anchorSync(...args: unknown[]): void {
        const options: Node2dVectorCommandOptions =
            args.length === 1 && isNode2dVectorCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dVectorCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dVectorCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dVectorCommandOptions)
            : (() => {
                  throw new TypeError(`anchor: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.anchor', Node2dVectorCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['anchor']>[0]), object: this.value } as Parameters<Node2dAPI['anchor']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     */
    async anchorEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     */
    async anchorEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     */
    async anchorEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).anchorEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['anchorEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     *
     * Synchronous variant of `anchorEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     */
    anchorEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     *
     * Synchronous variant of `anchorEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     */
    anchorEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     *
     * Synchronous variant of `anchorEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node2d at a time.
     */
    anchorEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.anchorEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['anchorEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorX The starting scalar value.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    async anchorX(time: number, anchorX: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    async anchorX(startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    async anchorX(easing: CommandEasing, startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    async anchorX(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    async anchorX(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`anchorX: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).anchorX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['anchorX']>[0]), object: this.value } as Parameters<Node2dAPI['anchorX']>[0]);
    }

    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorX`.
     *
     * @param time The command start time in milliseconds.
     * @param anchorX The starting scalar value.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    anchorXSync(time: number, anchorX: number): void;
    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorX`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    anchorXSync(startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): void;
    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorX`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    anchorXSync(easing: CommandEasing, startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): void;
    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorX`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    anchorXSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append an X-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorX`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis anchor command to the 2d node.
     */
    anchorXSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`anchorX: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.anchorX', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['anchorX']>[0]), object: this.value } as Parameters<Node2dAPI['anchorX']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     */
    async anchorXEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     */
    async anchorXEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     */
    async anchorXEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).anchorXEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['anchorXEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     *
     * Synchronous variant of `anchorXEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     */
    anchorXEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     *
     * Synchronous variant of `anchorXEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     */
    anchorXEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     *
     * Synchronous variant of `anchorXEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node2d at a time.
     */
    anchorXEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.anchorXEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['anchorXEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorY The starting scalar value.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    async anchorY(time: number, anchorY: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    async anchorY(startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    async anchorY(easing: CommandEasing, startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    async anchorY(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    async anchorY(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`anchorY: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).anchorY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['anchorY']>[0]), object: this.value } as Parameters<Node2dAPI['anchorY']>[0]);
    }

    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorY`.
     *
     * @param time The command start time in milliseconds.
     * @param anchorY The starting scalar value.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    anchorYSync(time: number, anchorY: number): void;
    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorY`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    anchorYSync(startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): void;
    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorY`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    anchorYSync(easing: CommandEasing, startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): void;
    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorY`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    anchorYSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append a Y-axis anchor command to the 2d node.
     *
     * Synchronous variant of `anchorY`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis anchor command to the 2d node.
     */
    anchorYSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`anchorY: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.anchorY', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['anchorY']>[0]), object: this.value } as Parameters<Node2dAPI['anchorY']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     */
    async anchorYEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     */
    async anchorYEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     */
    async anchorYEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).anchorYEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['anchorYEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     *
     * Synchronous variant of `anchorYEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     */
    anchorYEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     *
     * Synchronous variant of `anchorYEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     */
    anchorYEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     *
     * Synchronous variant of `anchorYEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node2d at a time.
     */
    anchorYEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.anchorYEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['anchorYEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Remove all commands from the 2d node.
     *
     * @returns Remove all commands from the 2d node.
     */
    async clearAllCommands(): Promise<boolean>;
    /**
     * Remove all commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @returns Remove all commands from the 2d node.
     */
    async clearAllCommands(cleanCut: boolean | null): Promise<boolean>;
    /**
     * Remove all commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param options The remaining options (`fromTime`, `kind`, `toTime`).
     *
     * @returns Remove all commands from the 2d node.
     */
    async clearAllCommands(cleanCut: boolean | null, options?: Omit<Node2dClearOptions, 'cleanCut'>): Promise<boolean>;
    /**
     * Remove all commands from the 2d node.
     *
     * @param options A node command-clear request.
     *
     * @returns Remove all commands from the 2d node.
     */
    async clearAllCommands(options: Node2dClearOptions): Promise<boolean>;
    /**
     * Remove all commands from the 2d node.
     *
     * @param options A node command-clear request.
     *
     * @returns Remove all commands from the 2d node.
     */
    async clearAllCommands(...args: unknown[]): Promise<boolean> {
        const options: Node2dClearOptions =
            args.length === 1 && isNode2dClearOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dClearOptions)
            : args.length === 1
            ? ({ cleanCut: args[0] } as Node2dClearOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cleanCut: args[0] } as Node2dClearOptions)
            : (() => {
                  throw new TypeError(`clearAllCommands: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).clearAllCommands({ ...options, object: this.value } as Parameters<Node2dAPI['clearAllCommands']>[0])).value;
    }

    /**
     * Remove all commands from the 2d node.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @returns Remove all commands from the 2d node.
     */
    clearAllCommandsSync(): boolean;
    /**
     * Remove all commands from the 2d node.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @returns Remove all commands from the 2d node.
     */
    clearAllCommandsSync(cleanCut: boolean | null): boolean;
    /**
     * Remove all commands from the 2d node.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param options The remaining options (`fromTime`, `kind`, `toTime`).
     *
     * @returns Remove all commands from the 2d node.
     */
    clearAllCommandsSync(cleanCut: boolean | null, options?: Omit<Node2dClearOptions, 'cleanCut'>): boolean;
    /**
     * Remove all commands from the 2d node.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @param options A node command-clear request.
     *
     * @returns Remove all commands from the 2d node.
     */
    clearAllCommandsSync(options: Node2dClearOptions): boolean;
    /**
     * Remove all commands from the 2d node.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @param options A node command-clear request.
     *
     * @returns Remove all commands from the 2d node.
     */
    clearAllCommandsSync(...args: unknown[]): boolean {
        const options: Node2dClearOptions =
            args.length === 1 && isNode2dClearOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dClearOptions)
            : args.length === 1
            ? ({ cleanCut: args[0] } as Node2dClearOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cleanCut: args[0] } as Node2dClearOptions)
            : (() => {
                  throw new TypeError(`clearAllCommands: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.clearAllCommands', Node2dClearRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['clearAllCommands']>[0]), BoolResultFromJSON)).value;
    }

    /**
     * Clear matching commands from the 2d node.
     *
     * @returns Clear matching commands from the 2d node.
     */
    async clearCommands(): Promise<boolean>;
    /**
     * Clear matching commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @returns Clear matching commands from the 2d node.
     */
    async clearCommands(cleanCut: boolean | null): Promise<boolean>;
    /**
     * Clear matching commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param options The remaining options (`fromTime`, `kind`, `toTime`).
     *
     * @returns Clear matching commands from the 2d node.
     */
    async clearCommands(cleanCut: boolean | null, options?: Omit<Node2dClearOptions, 'cleanCut'>): Promise<boolean>;
    /**
     * Clear matching commands from the 2d node.
     *
     * @param options A node command-clear request.
     *
     * @returns Clear matching commands from the 2d node.
     */
    async clearCommands(options: Node2dClearOptions): Promise<boolean>;
    /**
     * Clear matching commands from the 2d node.
     *
     * @param options A node command-clear request.
     *
     * @returns Clear matching commands from the 2d node.
     */
    async clearCommands(...args: unknown[]): Promise<boolean> {
        const options: Node2dClearOptions =
            args.length === 1 && isNode2dClearOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dClearOptions)
            : args.length === 1
            ? ({ cleanCut: args[0] } as Node2dClearOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cleanCut: args[0] } as Node2dClearOptions)
            : (() => {
                  throw new TypeError(`clearCommands: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).clearCommands({ ...options, object: this.value } as Parameters<Node2dAPI['clearCommands']>[0])).value;
    }

    /**
     * Clear matching commands from the 2d node.
     *
     * Synchronous variant of `clearCommands`.
     *
     * @returns Clear matching commands from the 2d node.
     */
    clearCommandsSync(): boolean;
    /**
     * Clear matching commands from the 2d node.
     *
     * Synchronous variant of `clearCommands`.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @returns Clear matching commands from the 2d node.
     */
    clearCommandsSync(cleanCut: boolean | null): boolean;
    /**
     * Clear matching commands from the 2d node.
     *
     * Synchronous variant of `clearCommands`.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param options The remaining options (`fromTime`, `kind`, `toTime`).
     *
     * @returns Clear matching commands from the 2d node.
     */
    clearCommandsSync(cleanCut: boolean | null, options?: Omit<Node2dClearOptions, 'cleanCut'>): boolean;
    /**
     * Clear matching commands from the 2d node.
     *
     * Synchronous variant of `clearCommands`.
     *
     * @param options A node command-clear request.
     *
     * @returns Clear matching commands from the 2d node.
     */
    clearCommandsSync(options: Node2dClearOptions): boolean;
    /**
     * Clear matching commands from the 2d node.
     *
     * Synchronous variant of `clearCommands`.
     *
     * @param options A node command-clear request.
     *
     * @returns Clear matching commands from the 2d node.
     */
    clearCommandsSync(...args: unknown[]): boolean {
        const options: Node2dClearOptions =
            args.length === 1 && isNode2dClearOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dClearOptions)
            : args.length === 1
            ? ({ cleanCut: args[0] } as Node2dClearOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cleanCut: args[0] } as Node2dClearOptions)
            : (() => {
                  throw new TypeError(`clearCommands: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.clearCommands', Node2dClearRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['clearCommands']>[0]), BoolResultFromJSON)).value;
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param time The command start time in milliseconds.
     * @param value The command's start value payload.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(kind: StoryboardCommandKind, time: number, value: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(kind: StoryboardCommandKind, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(kind: StoryboardCommandKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     * @param options The remaining options (`parameter`).
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(kind: StoryboardCommandKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null, options?: Omit<Node2dCommandOptions, 'kind' | 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param options A 2D node command request (also used by scene-embedded nodes).
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(options: Node2dCommandOptions): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param options A 2D node command request (also used by scene-embedded nodes).
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(...args: unknown[]): Promise<void> {
        const options: Node2dCommandOptions =
            args.length === 1 && isNode2dCommandOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ kind: args[0], startTime: args[1], endTime: args[1], start: args[2], end: args[2] } as Node2dCommandOptions)
            : args.length === 5
            ? ({ kind: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dCommandOptions)
            : args.length === 6
            ? ({ kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as Node2dCommandOptions)
            : args.length === 7
            ? ({ ...(args[6] as object | undefined), kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as Node2dCommandOptions)
            : (() => {
                  throw new TypeError(`command: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).command({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['command']>[0]), object: this.value } as Parameters<Node2dAPI['command']>[0]);
    }

    /**
     * Append a transform command to the 2d node.
     *
     * Synchronous variant of `command`.
     *
     * @param kind The command kind.
     * @param time The command start time in milliseconds.
     * @param value The command's start value payload.
     *
     * @returns Append a transform command to the 2d node.
     */
    commandSync(kind: StoryboardCommandKind, time: number, value: CommandValue | null): void;
    /**
     * Append a transform command to the 2d node.
     *
     * Synchronous variant of `command`.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     *
     * @returns Append a transform command to the 2d node.
     */
    commandSync(kind: StoryboardCommandKind, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
    /**
     * Append a transform command to the 2d node.
     *
     * Synchronous variant of `command`.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     *
     * @returns Append a transform command to the 2d node.
     */
    commandSync(kind: StoryboardCommandKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
    /**
     * Append a transform command to the 2d node.
     *
     * Synchronous variant of `command`.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     * @param options The remaining options (`parameter`).
     *
     * @returns Append a transform command to the 2d node.
     */
    commandSync(kind: StoryboardCommandKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null, options?: Omit<Node2dCommandOptions, 'kind' | 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): void;
    /**
     * Append a transform command to the 2d node.
     *
     * Synchronous variant of `command`.
     *
     * @param options A 2D node command request (also used by scene-embedded nodes).
     *
     * @returns Append a transform command to the 2d node.
     */
    commandSync(options: Node2dCommandOptions): void;
    /**
     * Append a transform command to the 2d node.
     *
     * Synchronous variant of `command`.
     *
     * @param options A 2D node command request (also used by scene-embedded nodes).
     *
     * @returns Append a transform command to the 2d node.
     */
    commandSync(...args: unknown[]): void {
        const options: Node2dCommandOptions =
            args.length === 1 && isNode2dCommandOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ kind: args[0], startTime: args[1], endTime: args[1], start: args[2], end: args[2] } as Node2dCommandOptions)
            : args.length === 5
            ? ({ kind: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dCommandOptions)
            : args.length === 6
            ? ({ kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as Node2dCommandOptions)
            : args.length === 7
            ? ({ ...(args[6] as object | undefined), kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as Node2dCommandOptions)
            : (() => {
                  throw new TypeError(`command: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.command', Node2dCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['command']>[0]), object: this.value } as Parameters<Node2dAPI['command']>[0]), OkResultFromJSON);
    }

    /**
     * Return command statistics for the 2d node.
     *
     * @returns Return command statistics for the 2d node.
     */
    async commandStats(): Promise<SpriteCommandStats> {
        return new Node2dAPI(this.configuration).commandStats({ object: this.value } as Parameters<Node2dAPI['commandStats']>[0]);
    }

    /**
     * Return command statistics for the 2d node.
     *
     * Synchronous variant of `commandStats`.
     *
     * @returns Return command statistics for the 2d node.
     */
    commandStatsSync(): SpriteCommandStats {
        return syncBridgeCall(this.configuration, 'Node2d.commandStats', Node2dRequestToJSON({ object: this.value } as Parameters<Node2dAPI['commandStats']>[0]), SpriteCommandStatsFromJSON);
    }

    /**
     * Return the 2d node's commands, loops and triggers.
     *
     * @returns Return the 2d node's commands, loops and triggers.
     */
    async commands(): Promise<SpriteCommandsResult> {
        return new Node2dAPI(this.configuration).commands({ object: this.value } as Parameters<Node2dAPI['commands']>[0]);
    }

    /**
     * Return the 2d node's commands, loops and triggers.
     *
     * Synchronous variant of `commands`.
     *
     * @returns Return the 2d node's commands, loops and triggers.
     */
    commandsSync(): SpriteCommandsResult {
        return syncBridgeCall(this.configuration, 'Node2d.commands', Node2dRequestToJSON({ object: this.value } as Parameters<Node2dAPI['commands']>[0]), SpriteCommandsResultFromJSON);
    }

    /**
     * Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Node2dConfigureOptions): Promise<Node2dInfo> {
        return new Node2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Node2dAPI['configure']>[0]);
    }

    /**
     * Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * Synchronous variant of `configure`.
     *
     * @returns Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configureSync(options: Node2dConfigureOptions): Node2dInfo {
        return syncBridgeCall(this.configuration, 'Node2d.configure', Node2dConfigureRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['configure']>[0]), Node2dInfoFromJSON);
    }

    /**
     * Close the most recent loop or trigger command group on the 2d node.
     *
     * @returns Close the most recent loop or trigger command group on the 2d node.
     */
    async endGroup(): Promise<void> {
        await new Node2dAPI(this.configuration).endGroup({ object: this.value } as Parameters<Node2dAPI['endGroup']>[0]);
    }

    /**
     * Close the most recent loop or trigger command group on the 2d node.
     *
     * Synchronous variant of `endGroup`.
     *
     * @returns Close the most recent loop or trigger command group on the 2d node.
     */
    endGroupSync(): void {
        syncBridgeCall(this.configuration, 'Node2d.endGroup', Node2dRequestToJSON({ object: this.value } as Parameters<Node2dAPI['endGroup']>[0]), OkResultFromJSON);
    }

    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle horizontal flipping on to the 2d node.
     */
    async flipH(time: number): Promise<void>;
    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle horizontal flipping on to the 2d node.
     */
    async flipH(startTime: number, endTime: number): Promise<void>;
    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle horizontal flipping on to the 2d node.
     */
    async flipH(options: Node2dToggleCommandOptions): Promise<void>;
    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle horizontal flipping on to the 2d node.
     */
    async flipH(...args: unknown[]): Promise<void> {
        const options: Node2dToggleCommandOptions =
            args.length === 1 && isNode2dToggleCommandOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Node2dToggleCommandOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Node2dToggleCommandOptions)
            : (() => {
                  throw new TypeError(`flipH: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).flipH({ ...options, object: this.value } as Parameters<Node2dAPI['flipH']>[0]);
    }

    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * Synchronous variant of `flipH`.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle horizontal flipping on to the 2d node.
     */
    flipHSync(time: number): void;
    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * Synchronous variant of `flipH`.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle horizontal flipping on to the 2d node.
     */
    flipHSync(startTime: number, endTime: number): void;
    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * Synchronous variant of `flipH`.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle horizontal flipping on to the 2d node.
     */
    flipHSync(options: Node2dToggleCommandOptions): void;
    /**
     * Toggle horizontal flipping on to the 2d node.
     *
     * Synchronous variant of `flipH`.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle horizontal flipping on to the 2d node.
     */
    flipHSync(...args: unknown[]): void {
        const options: Node2dToggleCommandOptions =
            args.length === 1 && isNode2dToggleCommandOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Node2dToggleCommandOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Node2dToggleCommandOptions)
            : (() => {
                  throw new TypeError(`flipH: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.flipH', Node2dToggleCommandRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['flipH']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     */
    async flipHEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     */
    async flipHEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     */
    async flipHEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`flipHEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).flipHEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['flipHEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     *
     * Synchronous variant of `flipHEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     */
    flipHEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     *
     * Synchronous variant of `flipHEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     */
    flipHEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     *
     * Synchronous variant of `flipHEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node2d at a time.
     */
    flipHEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`flipHEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.flipHEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['flipHEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle vertical flipping on to the 2d node.
     */
    async flipV(time: number): Promise<void>;
    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle vertical flipping on to the 2d node.
     */
    async flipV(startTime: number, endTime: number): Promise<void>;
    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle vertical flipping on to the 2d node.
     */
    async flipV(options: Node2dToggleCommandOptions): Promise<void>;
    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle vertical flipping on to the 2d node.
     */
    async flipV(...args: unknown[]): Promise<void> {
        const options: Node2dToggleCommandOptions =
            args.length === 1 && isNode2dToggleCommandOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Node2dToggleCommandOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Node2dToggleCommandOptions)
            : (() => {
                  throw new TypeError(`flipV: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).flipV({ ...options, object: this.value } as Parameters<Node2dAPI['flipV']>[0]);
    }

    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * Synchronous variant of `flipV`.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle vertical flipping on to the 2d node.
     */
    flipVSync(time: number): void;
    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * Synchronous variant of `flipV`.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle vertical flipping on to the 2d node.
     */
    flipVSync(startTime: number, endTime: number): void;
    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * Synchronous variant of `flipV`.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle vertical flipping on to the 2d node.
     */
    flipVSync(options: Node2dToggleCommandOptions): void;
    /**
     * Toggle vertical flipping on to the 2d node.
     *
     * Synchronous variant of `flipV`.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 2D node.
     *
     * @returns Toggle vertical flipping on to the 2d node.
     */
    flipVSync(...args: unknown[]): void {
        const options: Node2dToggleCommandOptions =
            args.length === 1 && isNode2dToggleCommandOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Node2dToggleCommandOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Node2dToggleCommandOptions)
            : (() => {
                  throw new TypeError(`flipV: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.flipV', Node2dToggleCommandRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['flipV']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     */
    async flipVEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     */
    async flipVEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     */
    async flipVEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`flipVEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).flipVEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['flipVEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     *
     * Synchronous variant of `flipVEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     */
    flipVEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     *
     * Synchronous variant of `flipVEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     */
    flipVEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     *
     * Synchronous variant of `flipVEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node2d at a time.
     */
    flipVEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`flipVEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.flipVEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['flipVEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(time: number, size: Vector3): Promise<boolean>;
    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     * @param options The remaining options (`bounds`, `originOffset`).
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(time: number, size: Vector3, options?: Omit<Node2dBoundsOptions, 'time' | 'size'>): Promise<boolean>;
    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param options A node screen-bounds query.
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(options: Node2dBoundsOptions): Promise<boolean>;
    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param options A node screen-bounds query.
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(...args: unknown[]): Promise<boolean> {
        const options: Node2dBoundsOptions =
            args.length === 1 && isNode2dBoundsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], size: args[1] } as Node2dBoundsOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), time: args[0], size: args[1] } as Node2dBoundsOptions)
            : (() => {
                  throw new TypeError(`inScreenBounds: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).inScreenBounds({ ...options, object: this.value } as Parameters<Node2dAPI['inScreenBounds']>[0])).value;
    }

    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    inScreenBoundsSync(time: number, size: Vector3): boolean;
    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     * @param options The remaining options (`bounds`, `originOffset`).
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    inScreenBoundsSync(time: number, size: Vector3, options?: Omit<Node2dBoundsOptions, 'time' | 'size'>): boolean;
    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param options A node screen-bounds query.
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    inScreenBoundsSync(options: Node2dBoundsOptions): boolean;
    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param options A node screen-bounds query.
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    inScreenBoundsSync(...args: unknown[]): boolean {
        const options: Node2dBoundsOptions =
            args.length === 1 && isNode2dBoundsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], size: args[1] } as Node2dBoundsOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), time: args[0], size: args[1] } as Node2dBoundsOptions)
            : (() => {
                  throw new TypeError(`inScreenBounds: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.inScreenBounds', Node2dBoundsRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['inScreenBounds']>[0]), BoolResultFromJSON)).value;
    }

    /**
     * Return the 2d node's identity, hierarchy and transform information.
     *
     * @returns Return the 2d node's identity, hierarchy and transform information.
     */
    async info(): Promise<Node2dInfo> {
        return new Node2dAPI(this.configuration).info({ object: this.value } as Parameters<Node2dAPI['info']>[0]);
    }

    /**
     * Return the 2d node's identity, hierarchy and transform information.
     *
     * Synchronous variant of `info`.
     *
     * @returns Return the 2d node's identity, hierarchy and transform information.
     */
    infoSync(): Node2dInfo {
        return syncBridgeCall(this.configuration, 'Node2d.info', Object2dRequestToJSON({ object: this.value } as Parameters<Node2dAPI['info']>[0]), Node2dInfoFromJSON);
    }

    /**
     * Append a move command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param position The starting vector value.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(time: number, position: Vector2): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(startTime: number, endTime: number, startPosition: Vector2, endPosition: Vector2): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(easing: CommandEasing, startTime: number, endTime: number, startPosition: Vector2, endPosition: Vector2): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(options: Node2dVectorCommandOptions): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(...args: unknown[]): Promise<void> {
        const options: Node2dVectorCommandOptions =
            args.length === 1 && isNode2dVectorCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dVectorCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dVectorCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dVectorCommandOptions)
            : (() => {
                  throw new TypeError(`move: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).move({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['move']>[0]), object: this.value } as Parameters<Node2dAPI['move']>[0]);
    }

    /**
     * Append a move command to the 2d node.
     *
     * Synchronous variant of `move`.
     *
     * @param time The command start time in milliseconds.
     * @param position The starting vector value.
     *
     * @returns Append a move command to the 2d node.
     */
    moveSync(time: number, position: Vector2): void;
    /**
     * Append a move command to the 2d node.
     *
     * Synchronous variant of `move`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     *
     * @returns Append a move command to the 2d node.
     */
    moveSync(startTime: number, endTime: number, startPosition: Vector2, endPosition: Vector2): void;
    /**
     * Append a move command to the 2d node.
     *
     * Synchronous variant of `move`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     *
     * @returns Append a move command to the 2d node.
     */
    moveSync(easing: CommandEasing, startTime: number, endTime: number, startPosition: Vector2, endPosition: Vector2): void;
    /**
     * Append a move command to the 2d node.
     *
     * Synchronous variant of `move`.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append a move command to the 2d node.
     */
    moveSync(options: Node2dVectorCommandOptions): void;
    /**
     * Append a move command to the 2d node.
     *
     * Synchronous variant of `move`.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append a move command to the 2d node.
     */
    moveSync(...args: unknown[]): void {
        const options: Node2dVectorCommandOptions =
            args.length === 1 && isNode2dVectorCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dVectorCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dVectorCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dVectorCommandOptions)
            : (() => {
                  throw new TypeError(`move: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.move', Node2dVectorCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['move']>[0]), object: this.value } as Parameters<Node2dAPI['move']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     */
    async moveEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     */
    async moveEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     */
    async moveEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`moveEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).moveEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['moveEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     *
     * Synchronous variant of `moveEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     */
    moveEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     *
     * Synchronous variant of `moveEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     */
    moveEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     *
     * Synchronous variant of `moveEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node2d at a time.
     */
    moveEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`moveEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.moveEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['moveEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param x The starting scalar value.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(time: number, x: number): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(startTime: number, endTime: number, startX: number, endX: number): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(easing: CommandEasing, startTime: number, endTime: number, startX: number, endX: number): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`moveX: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).moveX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['moveX']>[0]), object: this.value } as Parameters<Node2dAPI['moveX']>[0]);
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * Synchronous variant of `moveX`.
     *
     * @param time The command start time in milliseconds.
     * @param x The starting scalar value.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    moveXSync(time: number, x: number): void;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * Synchronous variant of `moveX`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    moveXSync(startTime: number, endTime: number, startX: number, endX: number): void;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * Synchronous variant of `moveX`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    moveXSync(easing: CommandEasing, startTime: number, endTime: number, startX: number, endX: number): void;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * Synchronous variant of `moveX`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    moveXSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * Synchronous variant of `moveX`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    moveXSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`moveX: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.moveX', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['moveX']>[0]), object: this.value } as Parameters<Node2dAPI['moveX']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     */
    async moveXEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     */
    async moveXEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     */
    async moveXEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`moveXEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).moveXEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['moveXEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     *
     * Synchronous variant of `moveXEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     */
    moveXEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     *
     * Synchronous variant of `moveXEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     */
    moveXEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     *
     * Synchronous variant of `moveXEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node2d at a time.
     */
    moveXEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`moveXEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.moveXEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['moveXEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param y The starting scalar value.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(time: number, y: number): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(startTime: number, endTime: number, startY: number, endY: number): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(easing: CommandEasing, startTime: number, endTime: number, startY: number, endY: number): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`moveY: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).moveY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['moveY']>[0]), object: this.value } as Parameters<Node2dAPI['moveY']>[0]);
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * Synchronous variant of `moveY`.
     *
     * @param time The command start time in milliseconds.
     * @param y The starting scalar value.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    moveYSync(time: number, y: number): void;
    /**
     * Append a vertical move command to the 2d node.
     *
     * Synchronous variant of `moveY`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    moveYSync(startTime: number, endTime: number, startY: number, endY: number): void;
    /**
     * Append a vertical move command to the 2d node.
     *
     * Synchronous variant of `moveY`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    moveYSync(easing: CommandEasing, startTime: number, endTime: number, startY: number, endY: number): void;
    /**
     * Append a vertical move command to the 2d node.
     *
     * Synchronous variant of `moveY`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    moveYSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append a vertical move command to the 2d node.
     *
     * Synchronous variant of `moveY`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    moveYSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`moveY: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.moveY', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['moveY']>[0]), object: this.value } as Parameters<Node2dAPI['moveY']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     */
    async moveYEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     */
    async moveYEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     */
    async moveYEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`moveYEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).moveYEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['moveYEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     *
     * Synchronous variant of `moveYEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     */
    moveYEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     *
     * Synchronous variant of `moveYEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     */
    moveYEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     *
     * Synchronous variant of `moveYEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node2d at a time.
     */
    moveYEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`moveYEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.moveYEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['moveYEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param orientation The starting orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(time: number, orientation: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(easing: CommandEasing, startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     * @param options The remaining options (`lockedAxes`).
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(easing: CommandEasing, startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4, options?: Omit<Node2dOrientationOptions, 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param options An orientation command request for a 2D node using quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(options: Node2dOrientationOptions): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param options An orientation command request for a 2D node using quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(...args: unknown[]): Promise<void> {
        const options: Node2dOrientationOptions =
            args.length === 1 && isNode2dOrientationOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dOrientationOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dOrientationOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dOrientationOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dOrientationOptions)
            : (() => {
                  throw new TypeError(`orientation: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).orientation({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['orientation']>[0]), object: this.value } as Parameters<Node2dAPI['orientation']>[0]);
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * Synchronous variant of `orientation`.
     *
     * @param time The command start time in milliseconds.
     * @param orientation The starting orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    orientationSync(time: number, orientation: Vector4): void;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * Synchronous variant of `orientation`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    orientationSync(startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4): void;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * Synchronous variant of `orientation`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    orientationSync(easing: CommandEasing, startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4): void;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * Synchronous variant of `orientation`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     * @param options The remaining options (`lockedAxes`).
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    orientationSync(easing: CommandEasing, startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4, options?: Omit<Node2dOrientationOptions, 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): void;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * Synchronous variant of `orientation`.
     *
     * @param options An orientation command request for a 2D node using quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    orientationSync(options: Node2dOrientationOptions): void;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * Synchronous variant of `orientation`.
     *
     * @param options An orientation command request for a 2D node using quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    orientationSync(...args: unknown[]): void {
        const options: Node2dOrientationOptions =
            args.length === 1 && isNode2dOrientationOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dOrientationOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dOrientationOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dOrientationOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dOrientationOptions)
            : (() => {
                  throw new TypeError(`orientation: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.orientation', Node2dOrientationRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['orientation']>[0]), object: this.value } as Parameters<Node2dAPI['orientation']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the 2d node's orientation quaternion at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d node's orientation quaternion at a time.
     */
    async orientationAt(time: number): Promise<Vector4>;
    /**
     * Sample the 2d node's orientation quaternion at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d node's orientation quaternion at a time.
     */
    async orientationAt(options: Object2dTimeOptions): Promise<Vector4>;
    /**
     * Sample the 2d node's orientation quaternion at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d node's orientation quaternion at a time.
     */
    async orientationAt(...args: unknown[]): Promise<Vector4> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`orientationAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).orientationAt({ ...options, object: this.value } as Parameters<Node2dAPI['orientationAt']>[0])).value;
    }

    /**
     * Sample the 2d node's orientation quaternion at a time.
     *
     * Synchronous variant of `orientationAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d node's orientation quaternion at a time.
     */
    orientationAtSync(time: number): Vector4;
    /**
     * Sample the 2d node's orientation quaternion at a time.
     *
     * Synchronous variant of `orientationAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d node's orientation quaternion at a time.
     */
    orientationAtSync(options: Object2dTimeOptions): Vector4;
    /**
     * Sample the 2d node's orientation quaternion at a time.
     *
     * Synchronous variant of `orientationAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the 2d node's orientation quaternion at a time.
     */
    orientationAtSync(...args: unknown[]): Vector4 {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`orientationAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.orientationAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['orientationAt']>[0]), Vector4ResultFromJSON)).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     */
    async orientationEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     */
    async orientationEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     */
    async orientationEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`orientationEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).orientationEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['orientationEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     *
     * Synchronous variant of `orientationEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     */
    orientationEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     *
     * Synchronous variant of `orientationEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     */
    orientationEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     *
     * Synchronous variant of `orientationEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node2d at a time.
     */
    orientationEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`orientationEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.orientationEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['orientationEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(time: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(startTime: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(options: Node2dParameterCommandOptions): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(...args: unknown[]): Promise<void> {
        const options: Node2dParameterCommandOptions =
            args.length === 1 && isNode2dParameterCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], parameter: args[1] } as Node2dParameterCommandOptions)
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], parameter: args[2] } as Node2dParameterCommandOptions)
            : args.length === 4
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], parameter: args[3] } as Node2dParameterCommandOptions)
            : (() => {
                  throw new TypeError(`parameter: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).parameter({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['parameter']>[0]), object: this.value } as Parameters<Node2dAPI['parameter']>[0]);
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * Synchronous variant of `parameter`.
     *
     * @param time The command start time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 2d node.
     */
    parameterSync(time: number, parameter: ParameterType | null): void;
    /**
     * Append a parameter command to the 2d node.
     *
     * Synchronous variant of `parameter`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 2d node.
     */
    parameterSync(startTime: number, endTime: number, parameter: ParameterType | null): void;
    /**
     * Append a parameter command to the 2d node.
     *
     * Synchronous variant of `parameter`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 2d node.
     */
    parameterSync(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null): void;
    /**
     * Append a parameter command to the 2d node.
     *
     * Synchronous variant of `parameter`.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append a parameter command to the 2d node.
     */
    parameterSync(options: Node2dParameterCommandOptions): void;
    /**
     * Append a parameter command to the 2d node.
     *
     * Synchronous variant of `parameter`.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append a parameter command to the 2d node.
     */
    parameterSync(...args: unknown[]): void {
        const options: Node2dParameterCommandOptions =
            args.length === 1 && isNode2dParameterCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], parameter: args[1] } as Node2dParameterCommandOptions)
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], parameter: args[2] } as Node2dParameterCommandOptions)
            : args.length === 4
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], parameter: args[3] } as Node2dParameterCommandOptions)
            : (() => {
                  throw new TypeError(`parameter: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.parameter', Node2dParameterCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['parameter']>[0]), object: this.value } as Parameters<Node2dAPI['parameter']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     */
    async parameterEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     */
    async parameterEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     */
    async parameterEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`parameterEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).parameterEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['parameterEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     *
     * Synchronous variant of `parameterEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     */
    parameterEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     *
     * Synchronous variant of `parameterEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     */
    parameterEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     *
     * Synchronous variant of `parameterEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node2d at a time.
     */
    parameterEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`parameterEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.parameterEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['parameterEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotation The starting scalar value.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(time: number, rotation: number): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(startTime: number, endTime: number, startRotation: number, endRotation: number): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(easing: CommandEasing, startTime: number, endTime: number, startRotation: number, endRotation: number): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotate: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).rotate({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['rotate']>[0]), object: this.value } as Parameters<Node2dAPI['rotate']>[0]);
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * Synchronous variant of `rotate`.
     *
     * @param time The command start time in milliseconds.
     * @param rotation The starting scalar value.
     *
     * @returns Append a rotation command to the 2d node.
     */
    rotateSync(time: number, rotation: number): void;
    /**
     * Append a rotation command to the 2d node.
     *
     * Synchronous variant of `rotate`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     *
     * @returns Append a rotation command to the 2d node.
     */
    rotateSync(startTime: number, endTime: number, startRotation: number, endRotation: number): void;
    /**
     * Append a rotation command to the 2d node.
     *
     * Synchronous variant of `rotate`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     *
     * @returns Append a rotation command to the 2d node.
     */
    rotateSync(easing: CommandEasing, startTime: number, endTime: number, startRotation: number, endRotation: number): void;
    /**
     * Append a rotation command to the 2d node.
     *
     * Synchronous variant of `rotate`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a rotation command to the 2d node.
     */
    rotateSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append a rotation command to the 2d node.
     *
     * Synchronous variant of `rotate`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a rotation command to the 2d node.
     */
    rotateSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotate: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.rotate', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['rotate']>[0]), object: this.value } as Parameters<Node2dAPI['rotate']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     */
    async rotateEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     */
    async rotateEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     */
    async rotateEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).rotateEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['rotateEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     *
     * Synchronous variant of `rotateEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     */
    rotateEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     *
     * Synchronous variant of `rotateEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     */
    rotateEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     *
     * Synchronous variant of `rotateEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node2d at a time.
     */
    rotateEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.rotateEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['rotateEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationX The starting scalar value.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    async rotateX(time: number, rotationX: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    async rotateX(startTime: number, endTime: number, startRotationX: number, endRotationX: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    async rotateX(easing: CommandEasing, startTime: number, endTime: number, startRotationX: number, endRotationX: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    async rotateX(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    async rotateX(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotateX: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).rotateX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['rotateX']>[0]), object: this.value } as Parameters<Node2dAPI['rotateX']>[0]);
    }

    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateX`.
     *
     * @param time The command start time in milliseconds.
     * @param rotationX The starting scalar value.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    rotateXSync(time: number, rotationX: number): void;
    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateX`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    rotateXSync(startTime: number, endTime: number, startRotationX: number, endRotationX: number): void;
    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateX`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    rotateXSync(easing: CommandEasing, startTime: number, endTime: number, startRotationX: number, endRotationX: number): void;
    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateX`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    rotateXSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append an X-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateX`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis rotation command to the 2d node.
     */
    rotateXSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotateX: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.rotateX', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['rotateX']>[0]), object: this.value } as Parameters<Node2dAPI['rotateX']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     */
    async rotateXEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     */
    async rotateXEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     */
    async rotateXEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateXEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).rotateXEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['rotateXEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     *
     * Synchronous variant of `rotateXEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     */
    rotateXEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     *
     * Synchronous variant of `rotateXEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     */
    rotateXEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     *
     * Synchronous variant of `rotateXEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node2d at a time.
     */
    rotateXEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateXEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.rotateXEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['rotateXEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationY The starting scalar value.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    async rotateY(time: number, rotationY: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    async rotateY(startTime: number, endTime: number, startRotationY: number, endRotationY: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    async rotateY(easing: CommandEasing, startTime: number, endTime: number, startRotationY: number, endRotationY: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    async rotateY(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    async rotateY(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotateY: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).rotateY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['rotateY']>[0]), object: this.value } as Parameters<Node2dAPI['rotateY']>[0]);
    }

    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateY`.
     *
     * @param time The command start time in milliseconds.
     * @param rotationY The starting scalar value.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    rotateYSync(time: number, rotationY: number): void;
    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateY`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    rotateYSync(startTime: number, endTime: number, startRotationY: number, endRotationY: number): void;
    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateY`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    rotateYSync(easing: CommandEasing, startTime: number, endTime: number, startRotationY: number, endRotationY: number): void;
    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateY`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    rotateYSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append a Y-axis rotation command to the 2d node.
     *
     * Synchronous variant of `rotateY`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis rotation command to the 2d node.
     */
    rotateYSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotateY: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.rotateY', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['rotateY']>[0]), object: this.value } as Parameters<Node2dAPI['rotateY']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     */
    async rotateYEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     */
    async rotateYEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     */
    async rotateYEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateYEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).rotateYEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['rotateYEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     *
     * Synchronous variant of `rotateYEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     */
    rotateYEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     *
     * Synchronous variant of `rotateYEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     */
    rotateYEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     *
     * Synchronous variant of `rotateYEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node2d at a time.
     */
    rotateYEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateYEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.rotateYEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['rotateYEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting scalar value.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(time: number, scale: number): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(startTime: number, endTime: number, startScale: number, endScale: number): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(easing: CommandEasing, startTime: number, endTime: number, startScale: number, endScale: number): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).scale({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['scale']>[0]), object: this.value } as Parameters<Node2dAPI['scale']>[0]);
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * Synchronous variant of `scale`.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting scalar value.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    scaleSync(time: number, scale: number): void;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * Synchronous variant of `scale`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    scaleSync(startTime: number, endTime: number, startScale: number, endScale: number): void;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * Synchronous variant of `scale`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    scaleSync(easing: CommandEasing, startTime: number, endTime: number, startScale: number, endScale: number): void;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * Synchronous variant of `scale`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    scaleSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * Synchronous variant of `scale`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    scaleSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.scale', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['scale']>[0]), object: this.value } as Parameters<Node2dAPI['scale']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     */
    async scaleEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     */
    async scaleEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     */
    async scaleEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).scaleEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['scaleEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     *
     * Synchronous variant of `scaleEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     */
    scaleEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     *
     * Synchronous variant of `scaleEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     */
    scaleEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     *
     * Synchronous variant of `scaleEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node2d at a time.
     */
    scaleEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.scaleEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['scaleEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting vector value.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(time: number, scale: Vector2): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(startTime: number, endTime: number, startScale: Vector2, endScale: Vector2): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(easing: CommandEasing, startTime: number, endTime: number, startScale: Vector2, endScale: Vector2): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(options: Node2dVectorCommandOptions): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(...args: unknown[]): Promise<void> {
        const options: Node2dVectorCommandOptions =
            args.length === 1 && isNode2dVectorCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dVectorCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dVectorCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dVectorCommandOptions)
            : (() => {
                  throw new TypeError(`scaleVec: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).scaleVec({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['scaleVec']>[0]), object: this.value } as Parameters<Node2dAPI['scaleVec']>[0]);
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleVec`.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting vector value.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    scaleVecSync(time: number, scale: Vector2): void;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleVec`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    scaleVecSync(startTime: number, endTime: number, startScale: Vector2, endScale: Vector2): void;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleVec`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    scaleVecSync(easing: CommandEasing, startTime: number, endTime: number, startScale: Vector2, endScale: Vector2): void;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleVec`.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    scaleVecSync(options: Node2dVectorCommandOptions): void;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleVec`.
     *
     * @param options A vector command request for a 2D node.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    scaleVecSync(...args: unknown[]): void {
        const options: Node2dVectorCommandOptions =
            args.length === 1 && isNode2dVectorCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dVectorCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dVectorCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dVectorCommandOptions)
            : (() => {
                  throw new TypeError(`scaleVec: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.scaleVec', Node2dVectorCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['scaleVec']>[0]), object: this.value } as Parameters<Node2dAPI['scaleVec']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     */
    async scaleVecEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     */
    async scaleVecEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     */
    async scaleVecEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleVecEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).scaleVecEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['scaleVecEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     *
     * Synchronous variant of `scaleVecEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     */
    scaleVecEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     *
     * Synchronous variant of `scaleVecEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     */
    scaleVecEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     *
     * Synchronous variant of `scaleVecEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node2d at a time.
     */
    scaleVecEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleVecEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.scaleVecEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['scaleVecEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleX The starting scalar value.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    async scaleX(time: number, scaleX: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    async scaleX(startTime: number, endTime: number, startScaleX: number, endScaleX: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    async scaleX(easing: CommandEasing, startTime: number, endTime: number, startScaleX: number, endScaleX: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    async scaleX(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append an X-axis scale command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    async scaleX(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scaleX: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).scaleX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['scaleX']>[0]), object: this.value } as Parameters<Node2dAPI['scaleX']>[0]);
    }

    /**
     * Append an X-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleX`.
     *
     * @param time The command start time in milliseconds.
     * @param scaleX The starting scalar value.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    scaleXSync(time: number, scaleX: number): void;
    /**
     * Append an X-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleX`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    scaleXSync(startTime: number, endTime: number, startScaleX: number, endScaleX: number): void;
    /**
     * Append an X-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleX`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    scaleXSync(easing: CommandEasing, startTime: number, endTime: number, startScaleX: number, endScaleX: number): void;
    /**
     * Append an X-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleX`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    scaleXSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append an X-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleX`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append an X-axis scale command to the 2d node.
     */
    scaleXSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scaleX: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.scaleX', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['scaleX']>[0]), object: this.value } as Parameters<Node2dAPI['scaleX']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     */
    async scaleXEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     */
    async scaleXEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     */
    async scaleXEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).scaleXEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['scaleXEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     *
     * Synchronous variant of `scaleXEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     */
    scaleXEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     *
     * Synchronous variant of `scaleXEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     */
    scaleXEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     *
     * Synchronous variant of `scaleXEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node2d at a time.
     */
    scaleXEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.scaleXEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['scaleXEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleY The starting scalar value.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    async scaleY(time: number, scaleY: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    async scaleY(startTime: number, endTime: number, startScaleY: number, endScaleY: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    async scaleY(easing: CommandEasing, startTime: number, endTime: number, startScaleY: number, endScaleY: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    async scaleY(options: Node2dScalarCommandOptions): Promise<void>;
    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    async scaleY(...args: unknown[]): Promise<void> {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scaleY: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).scaleY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['scaleY']>[0]), object: this.value } as Parameters<Node2dAPI['scaleY']>[0]);
    }

    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleY`.
     *
     * @param time The command start time in milliseconds.
     * @param scaleY The starting scalar value.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    scaleYSync(time: number, scaleY: number): void;
    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleY`.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    scaleYSync(startTime: number, endTime: number, startScaleY: number, endScaleY: number): void;
    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleY`.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    scaleYSync(easing: CommandEasing, startTime: number, endTime: number, startScaleY: number, endScaleY: number): void;
    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleY`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    scaleYSync(options: Node2dScalarCommandOptions): void;
    /**
     * Append a Y-axis scale command to the 2d node.
     *
     * Synchronous variant of `scaleY`.
     *
     * @param options A scalar command request for a 2D node.
     *
     * @returns Append a Y-axis scale command to the 2d node.
     */
    scaleYSync(...args: unknown[]): void {
        const options: Node2dScalarCommandOptions =
            args.length === 1 && isNode2dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node2dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node2dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node2dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scaleY: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.scaleY', Node2dScalarCommandRequestToJSON({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node2dAPI['scaleY']>[0]), object: this.value } as Parameters<Node2dAPI['scaleY']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     */
    async scaleYEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     */
    async scaleYEasingAt(options: Object2dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     */
    async scaleYEasingAt(...args: unknown[]): Promise<number> {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYEasingAt: unsupported arguments`);
              })();
        return (await new Node2dAPI(this.configuration).scaleYEasingAt({ ...options, object: this.value } as Parameters<Node2dAPI['scaleYEasingAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     *
     * Synchronous variant of `scaleYEasingAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     */
    scaleYEasingAtSync(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     *
     * Synchronous variant of `scaleYEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     */
    scaleYEasingAtSync(options: Object2dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     *
     * Synchronous variant of `scaleYEasingAt`.
     *
     * @param options An active-state query for a 2D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node2d at a time.
     */
    scaleYEasingAtSync(...args: unknown[]): number {
        const options: Object2dTimeOptions =
            args.length === 1 && isObject2dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYEasingAt: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Node2d.scaleYEasingAt', Object2dTimeRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['scaleYEasingAt']>[0]), ScalarResultFromJSON)).value;
    }

    /**
     * Set the 2d node's display name.
     *
     * @returns Set the 2d node's display name.
     */
    async setName(): Promise<void>;
    /**
     * Set the 2d node's display name.
     *
     * @param name The new display name.
     *
     * @returns Set the 2d node's display name.
     */
    async setName(name: string): Promise<void>;
    /**
     * Set the 2d node's display name.
     *
     * @param options A node name update request.
     *
     * @returns Set the 2d node's display name.
     */
    async setName(options: Node2dNameOptions): Promise<void>;
    /**
     * Set the 2d node's display name.
     *
     * @param options A node name update request.
     *
     * @returns Set the 2d node's display name.
     */
    async setName(...args: unknown[]): Promise<void> {
        const options: Node2dNameOptions =
            args.length === 1 && isNode2dNameOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dNameOptions)
            : args.length === 1
            ? ({ name: args[0] } as Node2dNameOptions)
            : (() => {
                  throw new TypeError(`setName: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).setName({ ...options, object: this.value } as Parameters<Node2dAPI['setName']>[0]);
    }

    /**
     * Set the 2d node's display name.
     *
     * Synchronous variant of `setName`.
     *
     * @returns Set the 2d node's display name.
     */
    setNameSync(): void;
    /**
     * Set the 2d node's display name.
     *
     * Synchronous variant of `setName`.
     *
     * @param name The new display name.
     *
     * @returns Set the 2d node's display name.
     */
    setNameSync(name: string): void;
    /**
     * Set the 2d node's display name.
     *
     * Synchronous variant of `setName`.
     *
     * @param options A node name update request.
     *
     * @returns Set the 2d node's display name.
     */
    setNameSync(options: Node2dNameOptions): void;
    /**
     * Set the 2d node's display name.
     *
     * Synchronous variant of `setName`.
     *
     * @param options A node name update request.
     *
     * @returns Set the 2d node's display name.
     */
    setNameSync(...args: unknown[]): void {
        const options: Node2dNameOptions =
            args.length === 1 && isNode2dNameOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dNameOptions)
            : args.length === 1
            ? ({ name: args[0] } as Node2dNameOptions)
            : (() => {
                  throw new TypeError(`setName: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.setName', Node2dNameRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['setName']>[0]), OkResultFromJSON);
    }

    /**
     * Start a loop command group on the 2d node.
     *
     * @returns Start a loop command group on the 2d node.
     */
    async startLoopGroup(): Promise<void>;
    /**
     * Start a loop command group on the 2d node.
     *
     * @param count The number of iterations.
     *
     * @returns Start a loop command group on the 2d node.
     */
    async startLoopGroup(count: number): Promise<void>;
    /**
     * Start a loop command group on the 2d node.
     *
     * @param count The number of iterations.
     * @param options The remaining options (`startTime`).
     *
     * @returns Start a loop command group on the 2d node.
     */
    async startLoopGroup(count: number, options?: Omit<Node2dLoopOptions, 'count'>): Promise<void>;
    /**
     * Start a loop command group on the 2d node.
     *
     * @param options A node loop-group start request.
     *
     * @returns Start a loop command group on the 2d node.
     */
    async startLoopGroup(options: Node2dLoopOptions): Promise<void>;
    /**
     * Start a loop command group on the 2d node.
     *
     * @param options A node loop-group start request.
     *
     * @returns Start a loop command group on the 2d node.
     */
    async startLoopGroup(...args: unknown[]): Promise<void> {
        const options: Node2dLoopOptions =
            args.length === 1 && isNode2dLoopOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dLoopOptions)
            : args.length === 1
            ? ({ count: args[0] } as Node2dLoopOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), count: args[0] } as Node2dLoopOptions)
            : (() => {
                  throw new TypeError(`startLoopGroup: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).startLoopGroup({ ...options, object: this.value } as Parameters<Node2dAPI['startLoopGroup']>[0]);
    }

    /**
     * Start a loop command group on the 2d node.
     *
     * Synchronous variant of `startLoopGroup`.
     *
     * @returns Start a loop command group on the 2d node.
     */
    startLoopGroupSync(): void;
    /**
     * Start a loop command group on the 2d node.
     *
     * Synchronous variant of `startLoopGroup`.
     *
     * @param count The number of iterations.
     *
     * @returns Start a loop command group on the 2d node.
     */
    startLoopGroupSync(count: number): void;
    /**
     * Start a loop command group on the 2d node.
     *
     * Synchronous variant of `startLoopGroup`.
     *
     * @param count The number of iterations.
     * @param options The remaining options (`startTime`).
     *
     * @returns Start a loop command group on the 2d node.
     */
    startLoopGroupSync(count: number, options?: Omit<Node2dLoopOptions, 'count'>): void;
    /**
     * Start a loop command group on the 2d node.
     *
     * Synchronous variant of `startLoopGroup`.
     *
     * @param options A node loop-group start request.
     *
     * @returns Start a loop command group on the 2d node.
     */
    startLoopGroupSync(options: Node2dLoopOptions): void;
    /**
     * Start a loop command group on the 2d node.
     *
     * Synchronous variant of `startLoopGroup`.
     *
     * @param options A node loop-group start request.
     *
     * @returns Start a loop command group on the 2d node.
     */
    startLoopGroupSync(...args: unknown[]): void {
        const options: Node2dLoopOptions =
            args.length === 1 && isNode2dLoopOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dLoopOptions)
            : args.length === 1
            ? ({ count: args[0] } as Node2dLoopOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), count: args[0] } as Node2dLoopOptions)
            : (() => {
                  throw new TypeError(`startLoopGroup: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.startLoopGroup', Node2dLoopRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['startLoopGroup']>[0]), OkResultFromJSON);
    }

    /**
     * Start a trigger command group on the 2d node.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    async startTriggerGroup(): Promise<void>;
    /**
     * Start a trigger command group on the 2d node.
     *
     * @param endTime The trigger end time in milliseconds.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    async startTriggerGroup(endTime: number): Promise<void>;
    /**
     * Start a trigger command group on the 2d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param options The remaining options (`group`, `name`, `startTime`).
     *
     * @returns Start a trigger command group on the 2d node.
     */
    async startTriggerGroup(endTime: number, options?: Omit<Node2dTriggerOptions, 'endTime'>): Promise<void>;
    /**
     * Start a trigger command group on the 2d node.
     *
     * @param options A node trigger-group start request.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    async startTriggerGroup(options: Node2dTriggerOptions): Promise<void>;
    /**
     * Start a trigger command group on the 2d node.
     *
     * @param options A node trigger-group start request.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    async startTriggerGroup(...args: unknown[]): Promise<void> {
        const options: Node2dTriggerOptions =
            args.length === 1 && isNode2dTriggerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dTriggerOptions)
            : args.length === 1
            ? ({ endTime: args[0] } as Node2dTriggerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), endTime: args[0] } as Node2dTriggerOptions)
            : (() => {
                  throw new TypeError(`startTriggerGroup: unsupported arguments`);
              })();
        await new Node2dAPI(this.configuration).startTriggerGroup({ ...options, object: this.value } as Parameters<Node2dAPI['startTriggerGroup']>[0]);
    }

    /**
     * Start a trigger command group on the 2d node.
     *
     * Synchronous variant of `startTriggerGroup`.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    startTriggerGroupSync(): void;
    /**
     * Start a trigger command group on the 2d node.
     *
     * Synchronous variant of `startTriggerGroup`.
     *
     * @param endTime The trigger end time in milliseconds.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    startTriggerGroupSync(endTime: number): void;
    /**
     * Start a trigger command group on the 2d node.
     *
     * Synchronous variant of `startTriggerGroup`.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param options The remaining options (`group`, `name`, `startTime`).
     *
     * @returns Start a trigger command group on the 2d node.
     */
    startTriggerGroupSync(endTime: number, options?: Omit<Node2dTriggerOptions, 'endTime'>): void;
    /**
     * Start a trigger command group on the 2d node.
     *
     * Synchronous variant of `startTriggerGroup`.
     *
     * @param options A node trigger-group start request.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    startTriggerGroupSync(options: Node2dTriggerOptions): void;
    /**
     * Start a trigger command group on the 2d node.
     *
     * Synchronous variant of `startTriggerGroup`.
     *
     * @param options A node trigger-group start request.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    startTriggerGroupSync(...args: unknown[]): void {
        const options: Node2dTriggerOptions =
            args.length === 1 && isNode2dTriggerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node2dTriggerOptions)
            : args.length === 1
            ? ({ endTime: args[0] } as Node2dTriggerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), endTime: args[0] } as Node2dTriggerOptions)
            : (() => {
                  throw new TypeError(`startTriggerGroup: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Node2d.startTriggerGroup', Node2dTriggerRequestToJSON({ ...options, object: this.value } as Parameters<Node2dAPI['startTriggerGroup']>[0]), OkResultFromJSON);
    }

    /**
     * Sample the 2d node's transform and object state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d node's transform and object state at a time.
     */
    async stateAt(time: number): Promise<Node2dState>;
    /**
     * Sample the 2d node's transform and object state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d node's transform and object state at a time.
     */
    async stateAt(options: Object2dStateOptions): Promise<Node2dState>;
    /**
     * Sample the 2d node's transform and object state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d node's transform and object state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Node2dState> {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Node2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Node2dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 2d node's transform and object state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 2d node's transform and object state at a time.
     */
    stateAtSync(time: number): Node2dState;
    /**
     * Sample the 2d node's transform and object state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d node's transform and object state at a time.
     */
    stateAtSync(options: Object2dStateOptions): Node2dState;
    /**
     * Sample the 2d node's transform and object state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options A request to sample a 2D node.
     *
     * @returns Sample the 2d node's transform and object state at a time.
     */
    stateAtSync(...args: unknown[]): Node2dState {
        const options: Object2dStateOptions =
            args.length === 1 && isObject2dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object2dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Node2d.stateAt', Object2dStateRequestToJSON({ ...options, node: this.value } as Parameters<Node2dAPI['stateAt']>[0]), Node2dStateFromJSON);
    }
}
