import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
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
    additive(time: number): void;
    /**
     * Toggle additive blending on to the 3d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle additive blending on to the 3d node.
     */
    additive(startTime: number, endTime: number): void;
    /**
     * Toggle additive blending on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle additive blending on to the 3d node.
     */
    additive(options: Node3dToggleCommandOptions): void;
    /**
     * Toggle additive blending on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle additive blending on to the 3d node.
     */
    additive(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).additive({ ...options, object: this.value } as Parameters<Node3dAPI['additive']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     */
    additiveEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     */
    additiveEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active additive command on the Node3d at a time.
     */
    additiveEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`additiveEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).additiveEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['additiveEasingAt']>[0])).value;
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchor The starting vector value.
     *
     * @returns Append an anchor command to the 3d node.
     */
    anchor(time: number, anchor: Vector3): void;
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
    anchor(startTime: number, endTime: number, startAnchor: Vector3, endAnchor: Vector3): void;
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
    anchor(easing: CommandEasing, startTime: number, endTime: number, startAnchor: Vector3, endAnchor: Vector3): void;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append an anchor command to the 3d node.
     */
    anchor(options: Node3dVectorCommandOptions): void;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append an anchor command to the 3d node.
     */
    anchor(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).anchor({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchor']>[0]), object: this.value } as Parameters<Node3dAPI['anchor']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     */
    anchorEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     */
    anchorEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchor command on the Node3d at a time.
     */
    anchorEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).anchorEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['anchorEasingAt']>[0])).value;
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorX The starting scalar value.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    anchorX(time: number, anchorX: number): void;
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
    anchorX(startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): void;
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
    anchorX(easing: CommandEasing, startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): void;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    anchorX(options: Node3dScalarCommandOptions): void;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    anchorX(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).anchorX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchorX']>[0]), object: this.value } as Parameters<Node3dAPI['anchorX']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     */
    anchorXEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     */
    anchorXEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorX command on the Node3d at a time.
     */
    anchorXEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorXEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).anchorXEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['anchorXEasingAt']>[0])).value;
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorY The starting scalar value.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    anchorY(time: number, anchorY: number): void;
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
    anchorY(startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): void;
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
    anchorY(easing: CommandEasing, startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): void;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    anchorY(options: Node3dScalarCommandOptions): void;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    anchorY(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).anchorY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchorY']>[0]), object: this.value } as Parameters<Node3dAPI['anchorY']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     */
    anchorYEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     */
    anchorYEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorY command on the Node3d at a time.
     */
    anchorYEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorYEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).anchorYEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['anchorYEasingAt']>[0])).value;
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param anchorZ The starting scalar value.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    anchorZ(time: number, anchorZ: number): void;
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
    anchorZ(startTime: number, endTime: number, startAnchorZ: number, endAnchorZ: number): void;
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
    anchorZ(easing: CommandEasing, startTime: number, endTime: number, startAnchorZ: number, endAnchorZ: number): void;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    anchorZ(options: Node3dScalarCommandOptions): void;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    anchorZ(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).anchorZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchorZ']>[0]), object: this.value } as Parameters<Node3dAPI['anchorZ']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     */
    anchorZEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     */
    anchorZEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active anchorZ command on the Node3d at a time.
     */
    anchorZEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`anchorZEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).anchorZEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['anchorZEasingAt']>[0])).value;
    }

    /**
     * Remove all commands from the 3d node.
     *
     * @returns Remove all commands from the 3d node.
     */
    clearAllCommands(): boolean;
    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @returns Remove all commands from the 3d node.
     */
    clearAllCommands(cleanCut: boolean | null): boolean;
    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param options The remaining options (`fromTime`, `kind`, `toTime`).
     *
     * @returns Remove all commands from the 3d node.
     */
    clearAllCommands(cleanCut: boolean | null, options?: Omit<Node3dClearOptions, 'cleanCut'>): boolean;
    /**
     * Remove all commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @returns Remove all commands from the 3d node.
     */
    clearAllCommands(options: Node3dClearOptions): boolean;
    /**
     * Remove all commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @returns Remove all commands from the 3d node.
     */
    clearAllCommands(...args: unknown[]): boolean {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).clearAllCommands({ ...options, object: this.value } as Parameters<Node3dAPI['clearAllCommands']>[0])).value;
    }

    /**
     * Clear matching commands from the 3d node.
     *
     * @returns Clear matching commands from the 3d node.
     */
    clearCommands(): boolean;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     *
     * @returns Clear matching commands from the 3d node.
     */
    clearCommands(cleanCut: boolean | null): boolean;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param options The remaining options (`fromTime`, `kind`, `toTime`).
     *
     * @returns Clear matching commands from the 3d node.
     */
    clearCommands(cleanCut: boolean | null, options?: Omit<Node3dClearOptions, 'cleanCut'>): boolean;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @returns Clear matching commands from the 3d node.
     */
    clearCommands(options: Node3dClearOptions): boolean;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param options A 3D node command-clear request.
     *
     * @returns Clear matching commands from the 3d node.
     */
    clearCommands(...args: unknown[]): boolean {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).clearCommands({ ...options, object: this.value } as Parameters<Node3dAPI['clearCommands']>[0])).value;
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
    command(kind: StoryboardCommandKind, time: number, value: CommandValue | null): void;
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
    command(kind: StoryboardCommandKind, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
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
    command(kind: StoryboardCommandKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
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
    command(kind: StoryboardCommandKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null, options?: Omit<Node3dCommandOptions, 'kind' | 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): void;
    /**
     * Append a transform command to the 3d node.
     *
     * @param options A 3D node command request.
     *
     * @returns Append a transform command to the 3d node.
     */
    command(options: Node3dCommandOptions): void;
    /**
     * Append a transform command to the 3d node.
     *
     * @param options A 3D node command request.
     *
     * @returns Append a transform command to the 3d node.
     */
    command(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).command({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['command']>[0]), object: this.value } as Parameters<Node3dAPI['command']>[0]));
    }

    /**
     * Return command statistics for the 3d node.
     *
     * @returns Return command statistics for the 3d node.
     */
    commandStats(): SpriteCommandStats {
        return new Node3dAPI(this.configuration).commandStats({ object: this.value } as Parameters<Node3dAPI['commandStats']>[0]);
    }

    /**
     * Return the 3d node's commands, loops and triggers.
     *
     * @returns Return the 3d node's commands, loops and triggers.
     */
    commands(): SpriteCommandsResult {
        return new Node3dAPI(this.configuration).commands({ object: this.value } as Parameters<Node3dAPI['commands']>[0]);
    }

    /**
     * Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     *
     * @returns Set the 3d node's static configuration (name, layer, export flags) and return its information. Animated state (position, scale, rotation, opacity, color, flips, additive) is not configurable here: use the command operations.
     */
    configure(options: Node3dConfigureOptions): Node3dInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).configure({ ...options, object: this.value } as Parameters<Node3dAPI['configure']>[0]));
    }

    /**
     * Sample the 3d node's dimensions at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's dimensions at a time.
     */
    dimensionsAt(time: number): Vector3;
    /**
     * Sample the 3d node's dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's dimensions at a time.
     */
    dimensionsAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 3d node's dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's dimensions at a time.
     */
    dimensionsAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`dimensionsAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).dimensionsAt({ ...options, object: this.value } as Parameters<Node3dAPI['dimensionsAt']>[0])).value;
    }

    /**
     * Close the most recent loop or trigger command group on the 3d node.
     *
     * @returns Close the most recent loop or trigger command group on the 3d node.
     */
    endGroup(): void {
        new Node3dAPI(this.configuration).endGroup({ object: this.value } as Parameters<Node3dAPI['endGroup']>[0]);
    }

    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle horizontal flipping on to the 3d node.
     */
    flipH(time: number): void;
    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle horizontal flipping on to the 3d node.
     */
    flipH(startTime: number, endTime: number): void;
    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle horizontal flipping on to the 3d node.
     */
    flipH(options: Node3dToggleCommandOptions): void;
    /**
     * Toggle horizontal flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle horizontal flipping on to the 3d node.
     */
    flipH(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).flipH({ ...options, object: this.value } as Parameters<Node3dAPI['flipH']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     */
    flipHEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     */
    flipHEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipH command on the Node3d at a time.
     */
    flipHEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`flipHEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).flipHEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['flipHEasingAt']>[0])).value;
    }

    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param time The time the toggle starts in milliseconds.
     *
     * @returns Toggle vertical flipping on to the 3d node.
     */
    flipV(time: number): void;
    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param startTime The time the toggle starts in milliseconds.
     * @param endTime The time the toggle ends in milliseconds; equal to `startTime` for an instant toggle.
     *
     * @returns Toggle vertical flipping on to the 3d node.
     */
    flipV(startTime: number, endTime: number): void;
    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle vertical flipping on to the 3d node.
     */
    flipV(options: Node3dToggleCommandOptions): void;
    /**
     * Toggle vertical flipping on to the 3d node.
     *
     * @param options A toggle command request (additive, flipH, flipV) for a 3D node.
     *
     * @returns Toggle vertical flipping on to the 3d node.
     */
    flipV(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).flipV({ ...options, object: this.value } as Parameters<Node3dAPI['flipV']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     */
    flipVEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     */
    flipVEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active flipV command on the Node3d at a time.
     */
    flipVEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`flipVEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).flipVEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['flipVEasingAt']>[0])).value;
    }

    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    inScreenBounds(time: number, size: Vector3): boolean;
    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite size including depth.
     * @param options The remaining options (`bounds`, `originOffset`).
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    inScreenBounds(time: number, size: Vector3, options?: Omit<Node3dBoundsOptions, 'time' | 'size'>): boolean;
    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param options A node screen-bounds query in 3D.
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    inScreenBounds(options: Node3dBoundsOptions): boolean;
    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param options A node screen-bounds query in 3D.
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    inScreenBounds(...args: unknown[]): boolean {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).inScreenBounds({ ...options, object: this.value } as Parameters<Node3dAPI['inScreenBounds']>[0])).value;
    }

    /**
     * Return the 3d node's identity, hierarchy and transform information.
     *
     * @returns Return the 3d node's identity, hierarchy and transform information.
     */
    info(): Node3dInfo {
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
    move(time: number, position: Vector3): void;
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
    move(startTime: number, endTime: number, startPosition: Vector3, endPosition: Vector3): void;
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
    move(easing: CommandEasing, startTime: number, endTime: number, startPosition: Vector3, endPosition: Vector3): void;
    /**
     * Append a move command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append a move command to the 3d node.
     */
    move(options: Node3dVectorCommandOptions): void;
    /**
     * Append a move command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append a move command to the 3d node.
     */
    move(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).move({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['move']>[0]), object: this.value } as Parameters<Node3dAPI['move']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     */
    moveEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     */
    moveEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active move command on the Node3d at a time.
     */
    moveEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`moveEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).moveEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['moveEasingAt']>[0])).value;
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param x The starting scalar value.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    moveX(time: number, x: number): void;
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
    moveX(startTime: number, endTime: number, startX: number, endX: number): void;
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
    moveX(easing: CommandEasing, startTime: number, endTime: number, startX: number, endX: number): void;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    moveX(options: Node3dScalarCommandOptions): void;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    moveX(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).moveX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['moveX']>[0]), object: this.value } as Parameters<Node3dAPI['moveX']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     */
    moveXEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     */
    moveXEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveX command on the Node3d at a time.
     */
    moveXEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`moveXEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).moveXEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['moveXEasingAt']>[0])).value;
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param y The starting scalar value.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    moveY(time: number, y: number): void;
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
    moveY(startTime: number, endTime: number, startY: number, endY: number): void;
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
    moveY(easing: CommandEasing, startTime: number, endTime: number, startY: number, endY: number): void;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    moveY(options: Node3dScalarCommandOptions): void;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    moveY(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).moveY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['moveY']>[0]), object: this.value } as Parameters<Node3dAPI['moveY']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     */
    moveYEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     */
    moveYEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveY command on the Node3d at a time.
     */
    moveYEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`moveYEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).moveYEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['moveYEasingAt']>[0])).value;
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param z The starting scalar value.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    moveZ(time: number, z: number): void;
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
    moveZ(startTime: number, endTime: number, startZ: number, endZ: number): void;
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
    moveZ(easing: CommandEasing, startTime: number, endTime: number, startZ: number, endZ: number): void;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    moveZ(options: Node3dScalarCommandOptions): void;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    moveZ(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).moveZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['moveZ']>[0]), object: this.value } as Parameters<Node3dAPI['moveZ']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     */
    moveZEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     */
    moveZEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active moveZ command on the Node3d at a time.
     */
    moveZEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`moveZEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).moveZEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['moveZEasingAt']>[0])).value;
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param orientation The starting orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    orientation(time: number, orientation: Vector4): void;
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
    orientation(startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4): void;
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
    orientation(easing: CommandEasing, startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4): void;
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
    orientation(easing: CommandEasing, startTime: number, endTime: number, startOrientation: Vector4, endOrientation: Vector4, options?: Omit<Node3dOrientationOptions, 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): void;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param options An orientation command request for a 3D node using quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    orientation(options: Node3dOrientationOptions): void;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param options An orientation command request for a 3D node using quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    orientation(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).orientation({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['orientation']>[0]), object: this.value } as Parameters<Node3dAPI['orientation']>[0]));
    }

    /**
     * Sample the 3d node's orientation quaternion at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's orientation quaternion at a time.
     */
    orientationAt(time: number): Vector4;
    /**
     * Sample the 3d node's orientation quaternion at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's orientation quaternion at a time.
     */
    orientationAt(options: Object3dTimeOptions): Vector4;
    /**
     * Sample the 3d node's orientation quaternion at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's orientation quaternion at a time.
     */
    orientationAt(...args: unknown[]): Vector4 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`orientationAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).orientationAt({ ...options, object: this.value } as Parameters<Node3dAPI['orientationAt']>[0])).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     */
    orientationEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     */
    orientationEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active orientation command on the Node3d at a time.
     */
    orientationEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`orientationEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).orientationEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['orientationEasingAt']>[0])).value;
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 3d node.
     */
    parameter(time: number, parameter: ParameterType | null): void;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 3d node.
     */
    parameter(startTime: number, endTime: number, parameter: ParameterType | null): void;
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
    parameter(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null): void;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append a parameter command to the 3d node.
     */
    parameter(options: Node3dParameterCommandOptions): void;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append a parameter command to the 3d node.
     */
    parameter(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).parameter({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['parameter']>[0]), object: this.value } as Parameters<Node3dAPI['parameter']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     */
    parameterEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     */
    parameterEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active parameter command on the Node3d at a time.
     */
    parameterEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`parameterEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).parameterEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['parameterEasingAt']>[0])).value;
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotation The starting scalar value.
     *
     * @returns Append a rotation command to the 3d node.
     */
    rotate(time: number, rotation: number): void;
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
    rotate(startTime: number, endTime: number, startRotation: number, endRotation: number): void;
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
    rotate(easing: CommandEasing, startTime: number, endTime: number, startRotation: number, endRotation: number): void;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a rotation command to the 3d node.
     */
    rotate(options: Node3dScalarCommandOptions): void;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a rotation command to the 3d node.
     */
    rotate(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).rotate({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotate']>[0]), object: this.value } as Parameters<Node3dAPI['rotate']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     */
    rotateEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     */
    rotateEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotate command on the Node3d at a time.
     */
    rotateEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).rotateEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotateEasingAt']>[0])).value;
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationX The starting scalar value.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    rotateX(time: number, rotationX: number): void;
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
    rotateX(startTime: number, endTime: number, startRotationX: number, endRotationX: number): void;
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
    rotateX(easing: CommandEasing, startTime: number, endTime: number, startRotationX: number, endRotationX: number): void;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    rotateX(options: Node3dScalarCommandOptions): void;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    rotateX(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).rotateX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotateX']>[0]), object: this.value } as Parameters<Node3dAPI['rotateX']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     */
    rotateXEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     */
    rotateXEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateX command on the Node3d at a time.
     */
    rotateXEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateXEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).rotateXEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotateXEasingAt']>[0])).value;
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationY The starting scalar value.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    rotateY(time: number, rotationY: number): void;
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
    rotateY(startTime: number, endTime: number, startRotationY: number, endRotationY: number): void;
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
    rotateY(easing: CommandEasing, startTime: number, endTime: number, startRotationY: number, endRotationY: number): void;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    rotateY(options: Node3dScalarCommandOptions): void;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    rotateY(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).rotateY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotateY']>[0]), object: this.value } as Parameters<Node3dAPI['rotateY']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     */
    rotateYEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     */
    rotateYEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateY command on the Node3d at a time.
     */
    rotateYEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateYEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).rotateYEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotateYEasingAt']>[0])).value;
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param rotationZ The starting scalar value.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    rotateZ(time: number, rotationZ: number): void;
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
    rotateZ(startTime: number, endTime: number, startRotationZ: number, endRotationZ: number): void;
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
    rotateZ(easing: CommandEasing, startTime: number, endTime: number, startRotationZ: number, endRotationZ: number): void;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    rotateZ(options: Node3dScalarCommandOptions): void;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    rotateZ(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).rotateZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotateZ']>[0]), object: this.value } as Parameters<Node3dAPI['rotateZ']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     */
    rotateZEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     */
    rotateZEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active rotateZ command on the Node3d at a time.
     */
    rotateZEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`rotateZEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).rotateZEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotateZEasingAt']>[0])).value;
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting scalar value.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    scale(time: number, scale: number): void;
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
    scale(startTime: number, endTime: number, startScale: number, endScale: number): void;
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
    scale(easing: CommandEasing, startTime: number, endTime: number, startScale: number, endScale: number): void;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    scale(options: Node3dScalarCommandOptions): void;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    scale(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scale({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scale']>[0]), object: this.value } as Parameters<Node3dAPI['scale']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     */
    scaleEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     */
    scaleEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scale command on the Node3d at a time.
     */
    scaleEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scaleEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleEasingAt']>[0])).value;
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scale The starting vector value.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    scaleVec(time: number, scale: Vector3): void;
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
    scaleVec(startTime: number, endTime: number, startScale: Vector3, endScale: Vector3): void;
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
    scaleVec(easing: CommandEasing, startTime: number, endTime: number, startScale: Vector3, endScale: Vector3): void;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    scaleVec(options: Node3dVectorCommandOptions): void;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param options A vector command request for a 3D node.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    scaleVec(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scaleVec({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleVec']>[0]), object: this.value } as Parameters<Node3dAPI['scaleVec']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     */
    scaleVecEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     */
    scaleVecEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleVec command on the Node3d at a time.
     */
    scaleVecEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleVecEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scaleVecEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleVecEasingAt']>[0])).value;
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleX The starting scalar value.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    scaleX(time: number, scaleX: number): void;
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
    scaleX(startTime: number, endTime: number, startScaleX: number, endScaleX: number): void;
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
    scaleX(easing: CommandEasing, startTime: number, endTime: number, startScaleX: number, endScaleX: number): void;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    scaleX(options: Node3dScalarCommandOptions): void;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    scaleX(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scaleX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleX']>[0]), object: this.value } as Parameters<Node3dAPI['scaleX']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     */
    scaleXEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     */
    scaleXEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleX command on the Node3d at a time.
     */
    scaleXEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleXEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scaleXEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleXEasingAt']>[0])).value;
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleY The starting scalar value.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    scaleY(time: number, scaleY: number): void;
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
    scaleY(startTime: number, endTime: number, startScaleY: number, endScaleY: number): void;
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
    scaleY(easing: CommandEasing, startTime: number, endTime: number, startScaleY: number, endScaleY: number): void;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    scaleY(options: Node3dScalarCommandOptions): void;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    scaleY(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scaleY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleY']>[0]), object: this.value } as Parameters<Node3dAPI['scaleY']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     */
    scaleYEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     */
    scaleYEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleY command on the Node3d at a time.
     */
    scaleYEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleYEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scaleYEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleYEasingAt']>[0])).value;
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param time The command start time in milliseconds.
     * @param scaleZ The starting scalar value.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    scaleZ(time: number, scaleZ: number): void;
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
    scaleZ(startTime: number, endTime: number, startScaleZ: number, endScaleZ: number): void;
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
    scaleZ(easing: CommandEasing, startTime: number, endTime: number, startScaleZ: number, endScaleZ: number): void;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    scaleZ(options: Node3dScalarCommandOptions): void;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param options A scalar command request for a 3D node.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    scaleZ(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scaleZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleZ']>[0]), object: this.value } as Parameters<Node3dAPI['scaleZ']>[0]));
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     */
    scaleZEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     */
    scaleZEasingAt(options: Object3dTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the eased normalized progress (0..1) of the active scaleZ command on the Node3d at a time.
     */
    scaleZEasingAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`scaleZEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).scaleZEasingAt({ ...options, object: this.value } as Parameters<Node3dAPI['scaleZEasingAt']>[0])).value;
    }

    /**
     * Set the 3d node's display name.
     *
     * @returns Set the 3d node's display name.
     */
    setName(): void;
    /**
     * Set the 3d node's display name.
     *
     * @param name The new display name.
     *
     * @returns Set the 3d node's display name.
     */
    setName(name: string): void;
    /**
     * Set the 3d node's display name.
     *
     * @param options A 3D node name update request.
     *
     * @returns Set the 3d node's display name.
     */
    setName(options: Node3dNameOptions): void;
    /**
     * Set the 3d node's display name.
     *
     * @param options A 3D node name update request.
     *
     * @returns Set the 3d node's display name.
     */
    setName(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).setName({ ...options, object: this.value } as Parameters<Node3dAPI['setName']>[0]));
    }

    /**
     * Start a loop command group on the 3d node.
     *
     * @returns Start a loop command group on the 3d node.
     */
    startLoopGroup(): void;
    /**
     * Start a loop command group on the 3d node.
     *
     * @param count The number of iterations.
     *
     * @returns Start a loop command group on the 3d node.
     */
    startLoopGroup(count: number): void;
    /**
     * Start a loop command group on the 3d node.
     *
     * @param count The number of iterations.
     * @param options The remaining options (`startTime`).
     *
     * @returns Start a loop command group on the 3d node.
     */
    startLoopGroup(count: number, options?: Omit<Node3dLoopOptions, 'count'>): void;
    /**
     * Start a loop command group on the 3d node.
     *
     * @param options A 3D node loop-group start request.
     *
     * @returns Start a loop command group on the 3d node.
     */
    startLoopGroup(options: Node3dLoopOptions): void;
    /**
     * Start a loop command group on the 3d node.
     *
     * @param options A 3D node loop-group start request.
     *
     * @returns Start a loop command group on the 3d node.
     */
    startLoopGroup(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).startLoopGroup({ ...options, object: this.value } as Parameters<Node3dAPI['startLoopGroup']>[0]));
    }

    /**
     * Start a trigger command group on the 3d node.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    startTriggerGroup(): void;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    startTriggerGroup(endTime: number): void;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param options The remaining options (`group`, `name`, `startTime`).
     *
     * @returns Start a trigger command group on the 3d node.
     */
    startTriggerGroup(endTime: number, options?: Omit<Node3dTriggerOptions, 'endTime'>): void;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param options A 3D node trigger-group start request.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    startTriggerGroup(options: Node3dTriggerOptions): void;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param options A 3D node trigger-group start request.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    startTriggerGroup(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).startTriggerGroup({ ...options, object: this.value } as Parameters<Node3dAPI['startTriggerGroup']>[0]));
    }

    /**
     * Sample the 3d node's transform and object state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's transform and object state at a time.
     */
    stateAt(time: number): Node3dState;
    /**
     * Sample the 3d node's transform and object state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d node's transform and object state at a time.
     */
    stateAt(options: Object3dStateOptions): Node3dState;
    /**
     * Sample the 3d node's transform and object state at a time.
     *
     * @param options A request to sample a 3D node.
     *
     * @returns Sample the 3d node's transform and object state at a time.
     */
    stateAt(...args: unknown[]): Node3dState {
        const options: Object3dStateOptions =
            args.length === 1 && isObject3dStateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dStateOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Node3dAPI['stateAt']>[0]));
    }

    /**
     * Sample the 3d node's world dimensions at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's world dimensions at a time.
     */
    worldDimensionsAt(time: number): Vector3;
    /**
     * Sample the 3d node's world dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's world dimensions at a time.
     */
    worldDimensionsAt(options: Object3dTimeOptions): Vector3;
    /**
     * Sample the 3d node's world dimensions at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's world dimensions at a time.
     */
    worldDimensionsAt(...args: unknown[]): Vector3 {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldDimensionsAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).worldDimensionsAt({ ...options, object: this.value } as Parameters<Node3dAPI['worldDimensionsAt']>[0])).value;
    }

    /**
     * Sample the 3d node's world depth at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's world depth at a time.
     */
    worldZDepthAt(time: number): number;
    /**
     * Sample the 3d node's world depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's world depth at a time.
     */
    worldZDepthAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3d node's world depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's world depth at a time.
     */
    worldZDepthAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`worldZDepthAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).worldZDepthAt({ ...options, object: this.value } as Parameters<Node3dAPI['worldZDepthAt']>[0])).value;
    }

    /**
     * Sample the 3d node's local depth at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's local depth at a time.
     */
    zDepthAt(time: number): number;
    /**
     * Sample the 3d node's local depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's local depth at a time.
     */
    zDepthAt(options: Object3dTimeOptions): number;
    /**
     * Sample the 3d node's local depth at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's local depth at a time.
     */
    zDepthAt(...args: unknown[]): number {
        const options: Object3dTimeOptions =
            args.length === 1 && isObject3dTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as Object3dTimeOptions)
            : (() => {
                  throw new TypeError(`zDepthAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Node3dAPI(this.configuration).zDepthAt({ ...options, object: this.value } as Parameters<Node3dAPI['zDepthAt']>[0])).value;
    }
}
