import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Node3dAPI } from '../../../../api/storyboard/Node3dAPI';
import { Object3d as Object3dBase } from './Object3d';
import type { Box2 } from '../../../../models/core/Box2';
import type { ChannelAxis } from '../../../../models/keyframe/ChannelAxis';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { EasingValue } from '../../../../models/easing/EasingValue';
import type { Node3d as Node3dModel } from '../../../../models/storyboard/Node3d';
import type { Node3dInfo } from '../../../../models/storyboard/Node3dInfo';
import type { Node3dState } from '../../../../models/storyboard/Node3dState';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { ParameterType } from '../../../../models/command/ParameterType';
import type { SorterType } from '../../../../models/storyboard/SorterType';
import type { SpriteCommandStats } from '../../../../models/storyboard/SpriteCommandStats';
import type { SpriteCommandsResult } from '../../../../models/api/storyboard/SpriteCommandsResult';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Node3dBoundsOptions, Node3dClearOptions, Node3dCommandOptions, Node3dConfigureOptions, Node3dLoopOptions, Node3dNameOptions, Node3dOrientationOptions, Node3dParameterCommandOptions, Node3dScalarCommandOptions, Node3dTriggerOptions, Node3dVectorCommandOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isNode3dBoundsOptions, isNode3dClearOptions, isNode3dCommandOptions, isNode3dConfigureOptions, isNode3dLoopOptions, isNode3dNameOptions, isNode3dOrientationOptions, isNode3dParameterCommandOptions, isNode3dScalarCommandOptions, isNode3dTriggerOptions, isNode3dVectorCommandOptions, isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';
import type { CommandEasing, CubicBezierEasingInput } from '../../../options';
import { isCommandEasing, normalizeCommandEasing } from '../../../options';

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
    protected createValueClient(tag: string, value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(easing: CommandEasing): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null, start: number, end: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(options: Node3dParameterCommandOptions): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(optionsOrEasing?: Node3dParameterCommandOptions | CommandEasing, startTime?: number, endTime?: number, parameter?: ParameterType | null, start?: number, end?: number): Promise<void> {
        const options: Node3dParameterCommandOptions = isNode3dParameterCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, parameter: parameter, start: start, end: end } as Node3dParameterCommandOptions);
        await new Node3dAPI(this.configuration).additive({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['additive']>[0]), object: this.value } as Parameters<Node3dAPI['additive']>[0]);
    }

    /**
     * Append an anchor command to the 3d node.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(easing: CommandEasing): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(easing: CommandEasing, startTime: number, endTime: number, start: Vector3): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(easing: CommandEasing, startTime: number, endTime: number, start: Vector3, end: Vector3): Promise<void>;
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
    async anchor(optionsOrEasing?: Node3dVectorCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: Vector3, end?: Vector3): Promise<void> {
        const options: Node3dVectorCommandOptions = isNode3dVectorCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dVectorCommandOptions);
        await new Node3dAPI(this.configuration).anchor({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchor']>[0]), object: this.value } as Parameters<Node3dAPI['anchor']>[0]);
    }

    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(easing: CommandEasing): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async anchorX(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).anchorX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchorX']>[0]), object: this.value } as Parameters<Node3dAPI['anchorX']>[0]);
    }

    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(easing: CommandEasing): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async anchorY(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).anchorY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchorY']>[0]), object: this.value } as Parameters<Node3dAPI['anchorY']>[0]);
    }

    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(easing: CommandEasing): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async anchorZ(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).anchorZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['anchorZ']>[0]), object: this.value } as Parameters<Node3dAPI['anchorZ']>[0]);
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
     * @param fromTime The range start in milliseconds.
     *
     * @returns Remove all commands from the 3d node.
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     *
     * @returns Remove all commands from the 3d node.
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null): Promise<boolean>;
    /**
     * Remove all commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     * @param toTime The range end in milliseconds.
     *
     * @returns Remove all commands from the 3d node.
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null, toTime: number | null): Promise<boolean>;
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
    async clearAllCommands(optionsOrCleanCut?: Node3dClearOptions | boolean | null, fromTime?: number | null, kind?: StoryboardCommandKind | null, toTime?: number | null): Promise<boolean> {
        const options: Node3dClearOptions = isNode3dClearOptions(optionsOrCleanCut)
            ? optionsOrCleanCut
            : ({ cleanCut: optionsOrCleanCut, fromTime: fromTime, kind: kind, toTime: toTime } as Node3dClearOptions);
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
     * @param fromTime The range start in milliseconds.
     *
     * @returns Clear matching commands from the 3d node.
     */
    async clearCommands(cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     *
     * @returns Clear matching commands from the 3d node.
     */
    async clearCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null): Promise<boolean>;
    /**
     * Clear matching commands from the 3d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     * @param toTime The range end in milliseconds.
     *
     * @returns Clear matching commands from the 3d node.
     */
    async clearCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null, toTime: number | null): Promise<boolean>;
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
    async clearCommands(optionsOrCleanCut?: Node3dClearOptions | boolean | null, fromTime?: number | null, kind?: StoryboardCommandKind | null, toTime?: number | null): Promise<boolean> {
        const options: Node3dClearOptions = isNode3dClearOptions(optionsOrCleanCut)
            ? optionsOrCleanCut
            : ({ cleanCut: optionsOrCleanCut, fromTime: fromTime, kind: kind, toTime: toTime } as Node3dClearOptions);
        return (await new Node3dAPI(this.configuration).clearCommands({ ...options, object: this.value } as Parameters<Node3dAPI['clearCommands']>[0])).value;
    }

    /**
     * Append a transform command to the 3d node.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(easing: CommandEasing): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(easing: CommandEasing, startTime: number, endTime: number, start: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(easing: CommandEasing, startTime: number, endTime: number, start: CommandValue | null, end: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(easing: CommandEasing, startTime: number, endTime: number, start: CommandValue | null, end: CommandValue | null, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The command's start value payload.
     * @param end The command's end value payload.
     * @param parameter The parameter kind for a parameter command.
     * @param kind The command kind.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(easing: CommandEasing, startTime: number, endTime: number, start: CommandValue | null, end: CommandValue | null, parameter: ParameterType | null, kind: StoryboardCommandKind): Promise<void>;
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
    async command(optionsOrEasing?: Node3dCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: CommandValue | null, end?: CommandValue | null, parameter?: ParameterType | null, kind?: StoryboardCommandKind): Promise<void> {
        const options: Node3dCommandOptions = isNode3dCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end, parameter: parameter, kind: kind } as Node3dCommandOptions);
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
     * Configure the 3d node's state and flags and return its information.
     *
     * @returns Configure the 3d node's state and flags and return its information.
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
    async dimensionsAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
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
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(easing: CommandEasing): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null, start: number, end: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(options: Node3dParameterCommandOptions): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(optionsOrEasing?: Node3dParameterCommandOptions | CommandEasing, startTime?: number, endTime?: number, parameter?: ParameterType | null, start?: number, end?: number): Promise<void> {
        const options: Node3dParameterCommandOptions = isNode3dParameterCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, parameter: parameter, start: start, end: end } as Node3dParameterCommandOptions);
        await new Node3dAPI(this.configuration).flipH({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['flipH']>[0]), object: this.value } as Parameters<Node3dAPI['flipH']>[0]);
    }

    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(easing: CommandEasing): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null, start: number, end: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(options: Node3dParameterCommandOptions): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param options A parameter command request for a 3D node.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(optionsOrEasing?: Node3dParameterCommandOptions | CommandEasing, startTime?: number, endTime?: number, parameter?: ParameterType | null, start?: number, end?: number): Promise<void> {
        const options: Node3dParameterCommandOptions = isNode3dParameterCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, parameter: parameter, start: start, end: end } as Node3dParameterCommandOptions);
        await new Node3dAPI(this.configuration).flipV({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['flipV']>[0]), object: this.value } as Parameters<Node3dAPI['flipV']>[0]);
    }

    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(size: Vector3, time: number): Promise<boolean>;
    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     * @param bounds A custom bounds rectangle.
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(size: Vector3, time: number, bounds: Box2 | null): Promise<boolean>;
    /**
     * Check whether the 3d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     * @param bounds A custom bounds rectangle.
     * @param originOffset An additional origin offset.
     *
     * @returns Check whether the 3d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(size: Vector3, time: number, bounds: Box2 | null, originOffset: Vector2 | null): Promise<boolean>;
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
    async inScreenBounds(optionsOrSize?: Node3dBoundsOptions | Vector3, time?: number, bounds?: Box2 | null, originOffset?: Vector2 | null): Promise<boolean> {
        const options: Node3dBoundsOptions = isNode3dBoundsOptions(optionsOrSize)
            ? optionsOrSize
            : ({ size: optionsOrSize, time: time, bounds: bounds, originOffset: originOffset } as Node3dBoundsOptions);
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
     * @returns Append a move command to the 3d node.
     */
    async move(): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(easing: CommandEasing): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(easing: CommandEasing, startTime: number, endTime: number, start: Vector3): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(easing: CommandEasing, startTime: number, endTime: number, start: Vector3, end: Vector3): Promise<void>;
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
    async move(optionsOrEasing?: Node3dVectorCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: Vector3, end?: Vector3): Promise<void> {
        const options: Node3dVectorCommandOptions = isNode3dVectorCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dVectorCommandOptions);
        await new Node3dAPI(this.configuration).move({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['move']>[0]), object: this.value } as Parameters<Node3dAPI['move']>[0]);
    }

    /**
     * Append a horizontal move command to the 3d node.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(easing: CommandEasing): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async moveX(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).moveX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['moveX']>[0]), object: this.value } as Parameters<Node3dAPI['moveX']>[0]);
    }

    /**
     * Append a vertical move command to the 3d node.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(easing: CommandEasing): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async moveY(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).moveY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['moveY']>[0]), object: this.value } as Parameters<Node3dAPI['moveY']>[0]);
    }

    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(easing: CommandEasing): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async moveZ(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).moveZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['moveZ']>[0]), object: this.value } as Parameters<Node3dAPI['moveZ']>[0]);
    }

    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(easing: CommandEasing): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(easing: CommandEasing, startTime: number, endTime: number, start: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(easing: CommandEasing, startTime: number, endTime: number, start: Vector4, end: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting orientation quaternion.
     * @param end The ending orientation quaternion.
     * @param lockedAxes The axes locked during quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(easing: CommandEasing, startTime: number, endTime: number, start: Vector4, end: Vector4, lockedAxes: ChannelAxis[]): Promise<void>;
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
    async orientation(optionsOrEasing?: Node3dOrientationOptions | CommandEasing, startTime?: number, endTime?: number, start?: Vector4, end?: Vector4, lockedAxes?: ChannelAxis[]): Promise<void> {
        const options: Node3dOrientationOptions = isNode3dOrientationOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end, lockedAxes: lockedAxes } as Node3dOrientationOptions);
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
    async orientationAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector4> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Node3dAPI(this.configuration).orientationAt({ ...options, object: this.value } as Parameters<Node3dAPI['orientationAt']>[0])).value;
    }

    /**
     * Append a parameter command to the 3d node.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(easing: CommandEasing): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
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
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param end The ending scalar amount.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType | null, start: number, end: number): Promise<void>;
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
    async parameter(optionsOrEasing?: Node3dParameterCommandOptions | CommandEasing, startTime?: number, endTime?: number, parameter?: ParameterType | null, start?: number, end?: number): Promise<void> {
        const options: Node3dParameterCommandOptions = isNode3dParameterCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, parameter: parameter, start: start, end: end } as Node3dParameterCommandOptions);
        await new Node3dAPI(this.configuration).parameter({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['parameter']>[0]), object: this.value } as Parameters<Node3dAPI['parameter']>[0]);
    }

    /**
     * Append a rotation command to the 3d node.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(easing: CommandEasing): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async rotate(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).rotate({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotate']>[0]), object: this.value } as Parameters<Node3dAPI['rotate']>[0]);
    }

    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(easing: CommandEasing): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async rotateX(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).rotateX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotateX']>[0]), object: this.value } as Parameters<Node3dAPI['rotateX']>[0]);
    }

    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(easing: CommandEasing): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async rotateY(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).rotateY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotateY']>[0]), object: this.value } as Parameters<Node3dAPI['rotateY']>[0]);
    }

    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(easing: CommandEasing): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async rotateZ(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).rotateZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['rotateZ']>[0]), object: this.value } as Parameters<Node3dAPI['rotateZ']>[0]);
    }

    /**
     * Append a uniform scale command to the 3d node.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(easing: CommandEasing): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async scale(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).scale({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scale']>[0]), object: this.value } as Parameters<Node3dAPI['scale']>[0]);
    }

    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(easing: CommandEasing): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(easing: CommandEasing, startTime: number, endTime: number, start: Vector3): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param end The ending vector value.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(easing: CommandEasing, startTime: number, endTime: number, start: Vector3, end: Vector3): Promise<void>;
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
    async scaleVec(optionsOrEasing?: Node3dVectorCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: Vector3, end?: Vector3): Promise<void> {
        const options: Node3dVectorCommandOptions = isNode3dVectorCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dVectorCommandOptions);
        await new Node3dAPI(this.configuration).scaleVec({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleVec']>[0]), object: this.value } as Parameters<Node3dAPI['scaleVec']>[0]);
    }

    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(easing: CommandEasing): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async scaleX(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).scaleX({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleX']>[0]), object: this.value } as Parameters<Node3dAPI['scaleX']>[0]);
    }

    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(easing: CommandEasing): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async scaleY(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).scaleY({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleY']>[0]), object: this.value } as Parameters<Node3dAPI['scaleY']>[0]);
    }

    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(easing: CommandEasing): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(easing: CommandEasing, startTime: number): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(easing: CommandEasing, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(easing: CommandEasing, startTime: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param easing The easing function.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param end The ending scalar value.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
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
    async scaleZ(optionsOrEasing?: Node3dScalarCommandOptions | CommandEasing, startTime?: number, endTime?: number, start?: number, end?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, startTime: startTime, endTime: endTime, start: start, end: end } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).scaleZ({ ...(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<Node3dAPI['scaleZ']>[0]), object: this.value } as Parameters<Node3dAPI['scaleZ']>[0]);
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
    async setName(optionsOrName?: Node3dNameOptions | string): Promise<void> {
        const options: Node3dNameOptions = isNode3dNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Node3dNameOptions);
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
     * @param startTime The loop start time in milliseconds.
     *
     * @returns Start a loop command group on the 3d node.
     */
    async startLoopGroup(count: number, startTime: number): Promise<void>;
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
    async startLoopGroup(optionsOrCount?: Node3dLoopOptions | number, startTime?: number): Promise<void> {
        const options: Node3dLoopOptions = isNode3dLoopOptions(optionsOrCount)
            ? optionsOrCount
            : ({ count: optionsOrCount, startTime: startTime } as Node3dLoopOptions);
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
     * @param group The trigger group index.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    async startTriggerGroup(endTime: number, group: number): Promise<void>;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     * @param name The trigger name.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    async startTriggerGroup(endTime: number, group: number, name: string): Promise<void>;
    /**
     * Start a trigger command group on the 3d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     * @param name The trigger name.
     * @param startTime The trigger start time in milliseconds.
     *
     * @returns Start a trigger command group on the 3d node.
     */
    async startTriggerGroup(endTime: number, group: number, name: string, startTime: number): Promise<void>;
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
    async startTriggerGroup(optionsOrEndTime?: Node3dTriggerOptions | number, group?: number, name?: string, startTime?: number): Promise<void> {
        const options: Node3dTriggerOptions = isNode3dTriggerOptions(optionsOrEndTime)
            ? optionsOrEndTime
            : ({ endTime: optionsOrEndTime, group: group, name: name, startTime: startTime } as Node3dTriggerOptions);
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
    async stateAt(optionsOrTime?: Object3dStateOptions | number): Promise<Node3dState> {
        const options: Object3dStateOptions = isObject3dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dStateOptions);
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
    async worldDimensionsAt(optionsOrTime?: Object3dTimeOptions | number): Promise<Vector3> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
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
    async worldZDepthAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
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
    async zDepthAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Node3dAPI(this.configuration).zDepthAt({ ...options, object: this.value } as Parameters<Node3dAPI['zDepthAt']>[0])).value;
    }
}
