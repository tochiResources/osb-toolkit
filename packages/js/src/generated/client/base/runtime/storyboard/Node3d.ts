import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Node3dAPI } from '../../../../api/storyboard/Node3dAPI';
import { Object3d as Object3dBase } from './Object3d';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { Node3d as Node3dModel } from '../../../../models/storyboard/Node3d';
import type { Node3dInfo } from '../../../../models/storyboard/Node3dInfo';
import type { Node3dState } from '../../../../models/storyboard/Node3dState';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { ParameterType } from '../../../../models/command/ParameterType';
import type { SpriteCommandStats } from '../../../../models/storyboard/SpriteCommandStats';
import type { SpriteCommandsResult } from '../../../../models/api/storyboard/SpriteCommandsResult';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Node3dBoundsOptions, Node3dClearOptions, Node3dCommandOptions, Node3dConfigureOptions, Node3dLoopOptions, Node3dNameOptions, Node3dOrientationOptions, Node3dParameterCommandOptions, Node3dScalarCommandOptions, Node3dToggleCommandOptions, Node3dTriggerOptions, Node3dVectorCommandOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isNode3dBoundsOptions, isNode3dClearOptions, isNode3dCommandOptions, isNode3dLoopOptions, isNode3dNameOptions, isNode3dOrientationOptions, isNode3dParameterCommandOptions, isNode3dScalarCommandOptions, isNode3dToggleCommandOptions, isNode3dTriggerOptions, isNode3dVectorCommandOptions, isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';
import type { CommandEasing } from '../../../options';
import { normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Node3d` base client.
 */
export abstract class Node3d extends Object3dBase implements Disposable {
    /** Creates a new `Node3d` base client. */
    constructor(
        configuration: Configuration,
        value: Node3dModel
    ) {
        super(configuration, value as never);
    }

    declare readonly value: Node3dModel & Object3d;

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
     * Toggle additive blending on to the 3d node.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle additive blending on to the 3d node.
     */
    async additive(time: number): Promise<void>;
    /**
     * Toggle additive blending on to the 3d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle additive blending on to the 3d node.
     */
    async additive(startTime: number, endTime: number): Promise<void>;
    /**
     * Toggle additive blending on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle additive blending on to the 3d node.
     */
    async additive(options: Node3dToggleCommandOptions): Promise<void>;
    /**
     * Toggle additive blending on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle additive blending on to the 3d node.
     */
    async additive(...args: unknown[]): Promise<void> {
        const options: Node3dToggleCommandOptions =
            args.length === 1 && isNode3dToggleCommandOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Node3dToggleCommandOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Node3dToggleCommandOptions)
            : (() => {
                  throw new TypeError(`additive: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).additive({ ...options, object: this.value } as Parameters<Node3dAPI['additive']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     */
    async additiveEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     */
    async additiveEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     */
    async additiveEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`additiveEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).additiveEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['additiveEasingAt']>[0])).value;
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchor The starting vector value.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(time: number, anchor: Vector3): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(startTime: number, endTime: number, startAnchor: Vector3, endAnchor: Vector3): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchor The starting vector value.
     * @param endAnchor The ending vector value.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(easing: CommandEasing, startTime: number, endTime: number, startAnchor: Vector3, endAnchor: Vector3): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(options: Node3dVectorCommandOptions): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(...args: unknown[]): Promise<void> {
        const options: Node3dVectorCommandOptions =
            args.length === 1 && isNode3dVectorCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dVectorCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dVectorCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dVectorCommandOptions)
            : (() => {
                  throw new TypeError(`anchor: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).anchor({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchor']>[0]), object: this.value } as Parameters<Node3dAPI['anchor']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     */
    async anchorEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     */
    async anchorEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     */
    async anchorEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).anchorEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['anchorEasingAt']>[0])).value;
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorX The starting scalar value.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(time: number, anchorX: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorX The starting scalar value.
     * @param endAnchorX The ending scalar value.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(easing: CommandEasing, startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`anchorX: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).anchorX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchorX']>[0]), object: this.value } as Parameters<Node3dAPI['anchorX']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     */
    async anchorXEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     */
    async anchorXEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     */
    async anchorXEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).anchorXEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['anchorXEasingAt']>[0])).value;
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorY The starting scalar value.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(time: number, anchorY: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorY The starting scalar value.
     * @param endAnchorY The ending scalar value.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(easing: CommandEasing, startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`anchorY: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).anchorY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchorY']>[0]), object: this.value } as Parameters<Node3dAPI['anchorY']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     */
    async anchorYEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     */
    async anchorYEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     */
    async anchorYEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).anchorYEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['anchorYEasingAt']>[0])).value;
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorZ The starting scalar value.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(time: number, anchorZ: number): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorZ The starting scalar value.
     * @param endAnchorZ The ending scalar value.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(startTime: number, endTime: number, startAnchorZ: number, endAnchorZ: number): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startAnchorZ The starting scalar value.
     * @param endAnchorZ The ending scalar value.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(easing: CommandEasing, startTime: number, endTime: number, startAnchorZ: number, endAnchorZ: number): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`anchorZ: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).anchorZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchorZ']>[0]), object: this.value } as Parameters<Node3dAPI['anchorZ']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     */
    async anchorZEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     */
    async anchorZEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     */
    async anchorZEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorZEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).anchorZEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['anchorZEasingAt']>[0])).value;
    }

    /**
     * Remove all commands from the 3d node.
     *
     * @returns Remove all commands from the 3d node.
     */
    async clearAllCommands(): Promise<boolean>;
    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @returns Remove all commands from the 3d node.
     */
    async clearAllCommands(cleanCut: boolean | null): Promise<boolean>;
    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param options The remaining options (`fromTime`, `kind`, `toTime`).
     *
     * @returns Remove all commands from the 3d node.
     */
    async clearAllCommands(cleanCut: boolean | null, options?: Omit<Node3dClearOptions, 'cleanCut'>): Promise<boolean>;
    /**
     * Remove all commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @returns Remove all commands from the 3d node.
     */
    async clearAllCommands(options: Node3dClearOptions): Promise<boolean>;
    /**
     * Remove all commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @returns Remove all commands from the 3d node.
     */
    async clearAllCommands(...args: unknown[]): Promise<boolean> {
        const options: Node3dClearOptions =
            args.length === 1 && isNode3dClearOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node3dClearOptions)
            : args.length === 1
            ? ({ cleanCut: args[0] } as Node3dClearOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cleanCut: args[0] } as Node3dClearOptions)
            : (() => {
                  throw new TypeError(`clearAllCommands: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).clearAllCommands({ ...options, object: this.value } as Parameters<Node3dAPI['clearAllCommands']>[0])).value;
    }

    /**
     * Clear matching commands from the 3d node.
     *
     * @returns Clear matching commands from the 3d node.
     */
    async clearCommands(): Promise<boolean>;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @returns Clear matching commands from the 3d node.
     */
    async clearCommands(cleanCut: boolean | null): Promise<boolean>;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param options The remaining options (`fromTime`, `kind`, `toTime`).
     *
     * @returns Clear matching commands from the 3d node.
     */
    async clearCommands(cleanCut: boolean | null, options?: Omit<Node3dClearOptions, 'cleanCut'>): Promise<boolean>;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @returns Clear matching commands from the 3d node.
     */
    async clearCommands(options: Node3dClearOptions): Promise<boolean>;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @returns Clear matching commands from the 3d node.
     */
    async clearCommands(...args: unknown[]): Promise<boolean> {
        const options: Node3dClearOptions =
            args.length === 1 && isNode3dClearOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node3dClearOptions)
            : args.length === 1
            ? ({ cleanCut: args[0] } as Node3dClearOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cleanCut: args[0] } as Node3dClearOptions)
            : (() => {
                  throw new TypeError(`clearCommands: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).clearCommands({ ...options, object: this.value } as Parameters<Node3dAPI['clearCommands']>[0])).value;
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @param kind The command kind.
     * @param time The command start time in milliseconds.
     * @param value The command's start value payload.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(kind: StoryboardCommandKind, time: number, value: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(kind: StoryboardCommandKind, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(kind: StoryboardCommandKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param kind The command kind.
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The command's start value payload.
     * @param endValue The command's end value payload.
     * @param options The remaining options (`parameter`).
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(kind: StoryboardCommandKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null, options?: Omit<Node3dCommandOptions, 'kind' | 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param options A 3D node command request.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(options: Node3dCommandOptions): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param options A 3D node command request.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(...args: unknown[]): Promise<void> {
        const options: Node3dCommandOptions =
            args.length === 1 && isNode3dCommandOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ kind: args[0], startTime: args[1], endTime: args[1], start: args[2], end: args[2] } as Node3dCommandOptions)
            : args.length === 5
            ? ({ kind: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dCommandOptions)
            : args.length === 6
            ? ({ kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as Node3dCommandOptions)
            : args.length === 7
            ? ({ ...(args[6] as object | undefined), kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as Node3dCommandOptions)
            : (() => {
                  throw new TypeError(`command: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).command({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['command']>[0]), object: this.value } as Parameters<Node3dAPI['command']>[0]);
    }

    /**
     * Return command statistics for the 3d node.
     *
     * @returns Return command statistics for the 3d node.
     */
    async commandStats(): Promise<SpriteCommandStats> {
        return new Node3dAPI(this.configuration).commandStats({ object: this.value } as Parameters<Node3dAPI['commandStats']>[0]);
    }

    /**
     * Return the 3d node's commands, loops and triggers.
     *
     * @returns Return the 3d node's commands, loops and triggers.
     */
    async commands(): Promise<SpriteCommandsResult> {
        return new Node3dAPI(this.configuration).commands({ object: this.value } as Parameters<Node3dAPI['commands']>[0]);
    }

    /**
     * Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    async configure(options: Node3dConfigureOptions): Promise<Node3dInfo> {
        return new Node3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Node3dAPI['configure']>[0]);
    }

    /**
     * Sample the 3d node's dimensions at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's dimensions at a time.
     */
    async dimensionsAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d node's dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's dimensions at a time.
     */
    async dimensionsAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d node's dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's dimensions at a time.
     */
    async dimensionsAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`dimensionsAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).dimensionsAt({ ...options, object: this.value } as Parameters<Node3dAPI['dimensionsAt']>[0])).value;
    }

    /**
     * Close the most recent loop or trigger command group on the 3d node.
     *
     * @returns Close the most recent loop or trigger command group on the 3d node.
     */
    async endGroup(): Promise<void> {
        await new Node3dAPI(this.configuration).endGroup({ object: this.value } as Parameters<Node3dAPI['endGroup']>[0]);
    }

    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle horizontal flipping on to the 3d node.
     */
    async flipH(time: number): Promise<void>;
    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle horizontal flipping on to the 3d node.
     */
    async flipH(startTime: number, endTime: number): Promise<void>;
    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle horizontal flipping on to the 3d node.
     */
    async flipH(options: Node3dToggleCommandOptions): Promise<void>;
    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle horizontal flipping on to the 3d node.
     */
    async flipH(...args: unknown[]): Promise<void> {
        const options: Node3dToggleCommandOptions =
            args.length === 1 && isNode3dToggleCommandOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Node3dToggleCommandOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Node3dToggleCommandOptions)
            : (() => {
                  throw new TypeError(`flipH: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).flipH({ ...options, object: this.value } as Parameters<Node3dAPI['flipH']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     */
    async flipHEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     */
    async flipHEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     */
    async flipHEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`flipHEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).flipHEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['flipHEasingAt']>[0])).value;
    }

    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle vertical flipping on to the 3d node.
     */
    async flipV(time: number): Promise<void>;
    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle vertical flipping on to the 3d node.
     */
    async flipV(startTime: number, endTime: number): Promise<void>;
    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle vertical flipping on to the 3d node.
     */
    async flipV(options: Node3dToggleCommandOptions): Promise<void>;
    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle vertical flipping on to the 3d node.
     */
    async flipV(...args: unknown[]): Promise<void> {
        const options: Node3dToggleCommandOptions =
            args.length === 1 && isNode3dToggleCommandOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ startTime: args[0], endTime: args[0] } as Node3dToggleCommandOptions)
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[1] } as Node3dToggleCommandOptions)
            : (() => {
                  throw new TypeError(`flipV: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).flipV({ ...options, object: this.value } as Parameters<Node3dAPI['flipV']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     */
    async flipVEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     */
    async flipVEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     */
    async flipVEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`flipVEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).flipVEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['flipVEasingAt']>[0])).value;
    }

    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(time: number, size: Vector3): Promise<boolean>;
    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     * @param options The remaining options (`bounds`, `originOffset`).
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(time: number, size: Vector3, options?: Omit<Node3dBoundsOptions, 'time' | 'size'>): Promise<boolean>;
    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param options A node screen-bounds query in 3D.
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(options: Node3dBoundsOptions): Promise<boolean>;
    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param options A node screen-bounds query in 3D.
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(...args: unknown[]): Promise<boolean> {
        const options: Node3dBoundsOptions =
            args.length === 1 && isNode3dBoundsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], size: args[1] } as Node3dBoundsOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), time: args[0], size: args[1] } as Node3dBoundsOptions)
            : (() => {
                  throw new TypeError(`inScreenBounds: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).inScreenBounds({ ...options, object: this.value } as Parameters<Node3dAPI['inScreenBounds']>[0])).value;
    }

    /**
     * Return the 3d node's identity, hierarchy and transform information.
     *
     * @returns Return the 3d node's identity, hierarchy and transform information.
     */
    async info(): Promise<Node3dInfo> {
        return new Node3dAPI(this.configuration).info({ object: this.value } as Parameters<Node3dAPI['info']>[0]);
    }

    /**
     * Append a move command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param position The starting vector value.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(time: number, position: Vector3): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(startTime: number, endTime: number, startPosition: Vector3, endPosition: Vector3): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startPosition The starting vector value.
     * @param endPosition The ending vector value.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(easing: CommandEasing, startTime: number, endTime: number, startPosition: Vector3, endPosition: Vector3): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(options: Node3dVectorCommandOptions): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(...args: unknown[]): Promise<void> {
        const options: Node3dVectorCommandOptions =
            args.length === 1 && isNode3dVectorCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dVectorCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dVectorCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dVectorCommandOptions)
            : (() => {
                  throw new TypeError(`move: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).move({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['move']>[0]), object: this.value } as Parameters<Node3dAPI['move']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     */
    async moveEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     */
    async moveEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     */
    async moveEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`moveEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).moveEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['moveEasingAt']>[0])).value;
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param x The starting scalar value.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(time: number, x: number): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(startTime: number, endTime: number, startX: number, endX: number): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startX The starting scalar value.
     * @param endX The ending scalar value.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(easing: CommandEasing, startTime: number, endTime: number, startX: number, endX: number): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`moveX: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).moveX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['moveX']>[0]), object: this.value } as Parameters<Node3dAPI['moveX']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     */
    async moveXEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     */
    async moveXEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     */
    async moveXEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`moveXEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).moveXEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['moveXEasingAt']>[0])).value;
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param y The starting scalar value.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(time: number, y: number): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(startTime: number, endTime: number, startY: number, endY: number): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startY The starting scalar value.
     * @param endY The ending scalar value.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(easing: CommandEasing, startTime: number, endTime: number, startY: number, endY: number): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`moveY: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).moveY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['moveY']>[0]), object: this.value } as Parameters<Node3dAPI['moveY']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     */
    async moveYEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     */
    async moveYEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     */
    async moveYEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`moveYEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).moveYEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['moveYEasingAt']>[0])).value;
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param z The starting scalar value.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(time: number, z: number): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startZ The starting scalar value.
     * @param endZ The ending scalar value.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(startTime: number, endTime: number, startZ: number, endZ: number): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startZ The starting scalar value.
     * @param endZ The ending scalar value.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(easing: CommandEasing, startTime: number, endTime: number, startZ: number, endZ: number): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`moveZ: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).moveZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['moveZ']>[0]), object: this.value } as Parameters<Node3dAPI['moveZ']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     */
    async moveZEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     */
    async moveZEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     */
    async moveZEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`moveZEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).moveZEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['moveZEasingAt']>[0])).value;
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param orientation The starting orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(time: number, orientation: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(easing: CommandEasing, startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startOrientation The starting orientation quaternion.
     * @param endOrientation The ending orientation quaternion.
     * @param options The remaining options (`lockedAxes`).
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(easing: CommandEasing, startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4, options?: Omit<Node3dOrientationOptions, 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param options An orientation command request for a 3D node using quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(options: Node3dOrientationOptions): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param options An orientation command request for a 3D node using quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(...args: unknown[]): Promise<void> {
        const options: Node3dOrientationOptions =
            args.length === 1 && isNode3dOrientationOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dOrientationOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dOrientationOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dOrientationOptions)
            : args.length === 6
            ? ({ ...(args[5] as object | undefined), easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dOrientationOptions)
            : (() => {
                  throw new TypeError(`orientation: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).orientation({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['orientation']>[0]), object: this.value } as Parameters<Node3dAPI['orientation']>[0]);
    }

    /**
     * Sample the 3d node's orientation quaternion at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's orientation quaternion at a time.
     */
    async orientationAt(time: number): Promise<Vector4>;
    /**
     * Sample the 3d node's orientation quaternion at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's orientation quaternion at a time.
     */
    async orientationAt(options: Object3dTimeOptions): Promise<Vector4>;
    /**
     * Sample the 3d node's orientation quaternion at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's orientation quaternion at a time.
     */
    async orientationAt(...args: unknown[]): Promise<Vector4> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`orientationAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).orientationAt({ ...options, object: this.value } as Parameters<Node3dAPI['orientationAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     */
    async orientationEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     */
    async orientationEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     */
    async orientationEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`orientationEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).orientationEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['orientationEasingAt']>[0])).value;
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(time: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(startTime: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(options: Node3dParameterCommandOptions): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(...args: unknown[]): Promise<void> {
        const options: Node3dParameterCommandOptions =
            args.length === 1 && isNode3dParameterCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], parameter: args[1] } as Node3dParameterCommandOptions)
            : args.length === 3
            ? ({ startTime: args[0], endTime: args[1], parameter: args[2] } as Node3dParameterCommandOptions)
            : args.length === 4
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], parameter: args[3] } as Node3dParameterCommandOptions)
            : (() => {
                  throw new TypeError(`parameter: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).parameter({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['parameter']>[0]), object: this.value } as Parameters<Node3dAPI['parameter']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     */
    async parameterEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     */
    async parameterEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     */
    async parameterEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`parameterEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).parameterEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['parameterEasingAt']>[0])).value;
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotation The starting scalar value.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(time: number, rotation: number): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(startTime: number, endTime: number, startRotation: number, endRotation: number): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotation The starting scalar value.
     * @param endRotation The ending scalar value.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(easing: CommandEasing, startTime: number, endTime: number, startRotation: number, endRotation: number): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotate: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).rotate({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotate']>[0]), object: this.value } as Parameters<Node3dAPI['rotate']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     */
    async rotateEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     */
    async rotateEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     */
    async rotateEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).rotateEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotateEasingAt']>[0])).value;
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationX The starting scalar value.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(time: number, rotationX: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(startTime: number, endTime: number, startRotationX: number, endRotationX: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationX The starting scalar value.
     * @param endRotationX The ending scalar value.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(easing: CommandEasing, startTime: number, endTime: number, startRotationX: number, endRotationX: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotateX: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).rotateX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotateX']>[0]), object: this.value } as Parameters<Node3dAPI['rotateX']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     */
    async rotateXEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     */
    async rotateXEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     */
    async rotateXEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateXEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).rotateXEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotateXEasingAt']>[0])).value;
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationY The starting scalar value.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(time: number, rotationY: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(startTime: number, endTime: number, startRotationY: number, endRotationY: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationY The starting scalar value.
     * @param endRotationY The ending scalar value.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(easing: CommandEasing, startTime: number, endTime: number, startRotationY: number, endRotationY: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotateY: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).rotateY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotateY']>[0]), object: this.value } as Parameters<Node3dAPI['rotateY']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     */
    async rotateYEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     */
    async rotateYEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     */
    async rotateYEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateYEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).rotateYEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotateYEasingAt']>[0])).value;
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationZ The starting scalar value.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(time: number, rotationZ: number): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationZ The starting scalar value.
     * @param endRotationZ The ending scalar value.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(startTime: number, endTime: number, startRotationZ: number, endRotationZ: number): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startRotationZ The starting scalar value.
     * @param endRotationZ The ending scalar value.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(easing: CommandEasing, startTime: number, endTime: number, startRotationZ: number, endRotationZ: number): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`rotateZ: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).rotateZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotateZ']>[0]), object: this.value } as Parameters<Node3dAPI['rotateZ']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     */
    async rotateZEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     */
    async rotateZEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     */
    async rotateZEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateZEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).rotateZEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotateZEasingAt']>[0])).value;
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting scalar value.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(time: number, scale: number): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(startTime: number, endTime: number, startScale: number, endScale: number): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting scalar value.
     * @param endScale The ending scalar value.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(easing: CommandEasing, startTime: number, endTime: number, startScale: number, endScale: number): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).scale({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scale']>[0]), object: this.value } as Parameters<Node3dAPI['scale']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     */
    async scaleEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     */
    async scaleEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     */
    async scaleEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).scaleEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleEasingAt']>[0])).value;
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting vector value.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(time: number, scale: Vector3): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(startTime: number, endTime: number, startScale: Vector3, endScale: Vector3): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScale The starting vector value.
     * @param endScale The ending vector value.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(easing: CommandEasing, startTime: number, endTime: number, startScale: Vector3, endScale: Vector3): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(options: Node3dVectorCommandOptions): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(...args: unknown[]): Promise<void> {
        const options: Node3dVectorCommandOptions =
            args.length === 1 && isNode3dVectorCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dVectorCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dVectorCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dVectorCommandOptions)
            : (() => {
                  throw new TypeError(`scaleVec: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).scaleVec({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleVec']>[0]), object: this.value } as Parameters<Node3dAPI['scaleVec']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     */
    async scaleVecEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     */
    async scaleVecEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     */
    async scaleVecEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleVecEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).scaleVecEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleVecEasingAt']>[0])).value;
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleX The starting scalar value.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(time: number, scaleX: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(startTime: number, endTime: number, startScaleX: number, endScaleX: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleX The starting scalar value.
     * @param endScaleX The ending scalar value.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(easing: CommandEasing, startTime: number, endTime: number, startScaleX: number, endScaleX: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scaleX: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).scaleX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleX']>[0]), object: this.value } as Parameters<Node3dAPI['scaleX']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     */
    async scaleXEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     */
    async scaleXEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     */
    async scaleXEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).scaleXEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleXEasingAt']>[0])).value;
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleY The starting scalar value.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(time: number, scaleY: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(startTime: number, endTime: number, startScaleY: number, endScaleY: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleY The starting scalar value.
     * @param endScaleY The ending scalar value.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(easing: CommandEasing, startTime: number, endTime: number, startScaleY: number, endScaleY: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scaleY: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).scaleY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleY']>[0]), object: this.value } as Parameters<Node3dAPI['scaleY']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     */
    async scaleYEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     */
    async scaleYEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     */
    async scaleYEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).scaleYEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleYEasingAt']>[0])).value;
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleZ The starting scalar value.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(time: number, scaleZ: number): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleZ The starting scalar value.
     * @param endScaleZ The ending scalar value.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(startTime: number, endTime: number, startScaleZ: number, endScaleZ: number): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startScaleZ The starting scalar value.
     * @param endScaleZ The ending scalar value.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(easing: CommandEasing, startTime: number, endTime: number, startScaleZ: number, endScaleZ: number): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(options: Node3dScalarCommandOptions): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(...args: unknown[]): Promise<void> {
        const options: Node3dScalarCommandOptions =
            args.length === 1 && isNode3dScalarCommandOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], endTime: args[0], start: args[1], end: args[1] } as Node3dScalarCommandOptions)
            : args.length === 4
            ? ({ startTime: args[0], endTime: args[1], start: args[2], end: args[3] } as Node3dScalarCommandOptions)
            : args.length === 5
            ? ({ easing: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as Node3dScalarCommandOptions)
            : (() => {
                  throw new TypeError(`scaleZ: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).scaleZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleZ']>[0]), object: this.value } as Parameters<Node3dAPI['scaleZ']>[0]);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     */
    async scaleZEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     */
    async scaleZEasingAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     */
    async scaleZEasingAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleZEasingAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).scaleZEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleZEasingAt']>[0])).value;
    }

    /**
     * Set the 3d node's display name.
     *
     * @returns Set the 3d node's display name.
     */
    async setName(): Promise<void>;
    /**
     * Set the 3d node's display name.
     *
     * @param name The new display name.
     *
     * @returns Set the 3d node's display name.
     */
    async setName(name: string): Promise<void>;
    /**
     * Set the 3d node's display name.
     *
     * @param options A 3D node name update request.
     *
     * @returns Set the 3d node's display name.
     */
    async setName(options: Node3dNameOptions): Promise<void>;
    /**
     * Set the 3d node's display name.
     *
     * @param options A 3D node name update request.
     *
     * @returns Set the 3d node's display name.
     */
    async setName(...args: unknown[]): Promise<void> {
        const options: Node3dNameOptions =
            args.length === 1 && isNode3dNameOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node3dNameOptions)
            : args.length === 1
            ? ({ name: args[0] } as Node3dNameOptions)
            : (() => {
                  throw new TypeError(`setName: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).setName({ ...options, object: this.value } as Parameters<Node3dAPI['setName']>[0]);
    }

    /**
     * Start a loop command group on the 3d node.
     *
     * @returns Start a loop command group on the 3d node.
     */
    async startLoopGroup(): Promise<void>;
    /**
     * Start a loop command group on the 3d node.
     *
     * @param count The number of iterations.
     *
     * @returns Start a loop command group on the 3d node.
     */
    async startLoopGroup(count: number): Promise<void>;
    /**
     * Start a loop command group on the 3d node.
     *
     * @param count The number of iterations.
     * @param options The remaining options (`startTime`).
     *
     * @returns Start a loop command group on the 3d node.
     */
    async startLoopGroup(count: number, options?: Omit<Node3dLoopOptions, 'count'>): Promise<void>;
    /**
     * Start a loop command group on the 3d node.
     *
     * @param options A 3D node loop-group start request.
     *
     * @returns Start a loop command group on the 3d node.
     */
    async startLoopGroup(options: Node3dLoopOptions): Promise<void>;
    /**
     * Start a loop command group on the 3d node.
     *
     * @param options A 3D node loop-group start request.
     *
     * @returns Start a loop command group on the 3d node.
     */
    async startLoopGroup(...args: unknown[]): Promise<void> {
        const options: Node3dLoopOptions =
            args.length === 1 && isNode3dLoopOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node3dLoopOptions)
            : args.length === 1
            ? ({ count: args[0] } as Node3dLoopOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), count: args[0] } as Node3dLoopOptions)
            : (() => {
                  throw new TypeError(`startLoopGroup: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).startLoopGroup({ ...options, object: this.value } as Parameters<Node3dAPI['startLoopGroup']>[0]);
    }

    /**
     * Start a trigger command group on the 3d node.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    async startTriggerGroup(): Promise<void>;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    async startTriggerGroup(endTime: number): Promise<void>;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param options The remaining options (`group`, `name`, `startTime`).
     *
     * @returns Start a trigger command group on the 3d node.
     */
    async startTriggerGroup(endTime: number, options?: Omit<Node3dTriggerOptions, 'endTime'>): Promise<void>;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param options A 3D node trigger-group start request.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    async startTriggerGroup(options: Node3dTriggerOptions): Promise<void>;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param options A 3D node trigger-group start request.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    async startTriggerGroup(...args: unknown[]): Promise<void> {
        const options: Node3dTriggerOptions =
            args.length === 1 && isNode3dTriggerOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as Node3dTriggerOptions)
            : args.length === 1
            ? ({ endTime: args[0] } as Node3dTriggerOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), endTime: args[0] } as Node3dTriggerOptions)
            : (() => {
                  throw new TypeError(`startTriggerGroup: unsupported arguments`);
              })();
        await new Node3dAPI(this.configuration).startTriggerGroup({ ...options, object: this.value } as Parameters<Node3dAPI['startTriggerGroup']>[0]);
    }

    /**
     * Sample the 3d node's transform and object state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's transform and object state at a time.
     */
    async stateAt(time: number): Promise<Node3dState>;
    /**
     * Sample the 3d node's transform and object state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d node's transform and object state at a time.
     */
    async stateAt(options: Object3dStateOptions): Promise<Node3dState>;
    /**
     * Sample the 3d node's transform and object state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d node's transform and object state at a time.
     */
    async stateAt(...args: unknown[]): Promise<Node3dState> {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return new Node3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Node3dAPI['stateAt']>[0]);
    }

    /**
     * Sample the 3d node's world dimensions at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's world dimensions at a time.
     */
    async worldDimensionsAt(time: number): Promise<Vector3>;
    /**
     * Sample the 3d node's world dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's world dimensions at a time.
     */
    async worldDimensionsAt(options: Object3dTimeOptions): Promise<Vector3>;
    /**
     * Sample the 3d node's world dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's world dimensions at a time.
     */
    async worldDimensionsAt(...args: unknown[]): Promise<Vector3> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldDimensionsAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).worldDimensionsAt({ ...options, object: this.value } as Parameters<Node3dAPI['worldDimensionsAt']>[0])).value;
    }

    /**
     * Sample the 3d node's world depth at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's world depth at a time.
     */
    async worldZDepthAt(time: number): Promise<number>;
    /**
     * Sample the 3d node's world depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's world depth at a time.
     */
    async worldZDepthAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d node's world depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's world depth at a time.
     */
    async worldZDepthAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldZDepthAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).worldZDepthAt({ ...options, object: this.value } as Parameters<Node3dAPI['worldZDepthAt']>[0])).value;
    }

    /**
     * Sample the 3d node's local depth at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's local depth at a time.
     */
    async zDepthAt(time: number): Promise<number>;
    /**
     * Sample the 3d node's local depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's local depth at a time.
     */
    async zDepthAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d node's local depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's local depth at a time.
     */
    async zDepthAt(...args: unknown[]): Promise<number> {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`zDepthAt: unsupported arguments`);
              })();
        return (await new Node3dAPI(this.configuration).zDepthAt({ ...options, object: this.value } as Parameters<Node3dAPI['zDepthAt']>[0])).value;
    }
}
