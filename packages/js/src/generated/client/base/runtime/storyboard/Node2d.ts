import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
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
     * Return command statistics for the 2d node.
     *
     * @returns Return command statistics for the 2d node.
     */
    async commandStats(): Promise<SpriteCommandStats> {
        return new Node2dAPI(this.configuration).commandStats({ object: this.value } as Parameters<Node2dAPI['commandStats']>[0]);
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
     * Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 2d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Node2dConfigureOptions): Promise<Node2dInfo> {
        return new Node2dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Node2dAPI['configure']>[0]);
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
     * Return the 2d node's identity, hierarchy and transform information.
     *
     * @returns Return the 2d node's identity, hierarchy and transform information.
     */
    async info(): Promise<Node2dInfo> {
        return new Node2dAPI(this.configuration).info({ object: this.value } as Parameters<Node2dAPI['info']>[0]);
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
}
