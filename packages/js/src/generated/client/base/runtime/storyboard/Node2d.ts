import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Node2dAPI } from '../../../../api/storyboard/Node2dAPI';
import { Object2d as Object2dBase } from './Object2d';
import type { Box2 } from '../../../../models/core/Box2';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { ChannelAxis } from '../../../../models/keyframe/ChannelAxis';
import type { Color4 } from '../../../../models/color/Color4';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { CubicBezierEasing } from '../../../../models/easing/CubicBezierEasing';
import type { Easing } from '../../../../models/easing/Easing';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Node2d as Node2dModel } from '../../../../models/storyboard/Node2d';
import type { Node2dInfo } from '../../../../models/storyboard/Node2dInfo';
import type { Node2dState } from '../../../../models/storyboard/Node2dState';
import type { Object2d } from '../../../../models/storyboard/Object2d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { ParameterType } from '../../../../models/command/ParameterType';
import type { SpriteCommandStats } from '../../../../models/storyboard/SpriteCommandStats';
import type { SpriteCommandsResult } from '../../../../models/api/storyboard/SpriteCommandsResult';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Node2dBoundsOptions, Node2dClearOptions, Node2dCommandOptions, Node2dLoopOptions, Node2dNameOptions, Node2dOrientationOptions, Node2dParameterCommandOptions, Node2dScalarCommandOptions, Node2dTriggerOptions, Node2dVectorCommandOptions, Object2dConfigureOptions, Object2dStateOptions } from '../../../options';
import { isNode2dBoundsOptions, isNode2dClearOptions, isNode2dCommandOptions, isNode2dLoopOptions, isNode2dNameOptions, isNode2dOrientationOptions, isNode2dParameterCommandOptions, isNode2dScalarCommandOptions, isNode2dTriggerOptions, isNode2dVectorCommandOptions, isObject2dConfigureOptions, isObject2dStateOptions } from '../../../options';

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
    protected createValueClient(tag: string, value: unknown): unknown {
        throw new Error(`Unsupported runtime value client: ${tag}`);
    }

    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(options: Node2dParameterCommandOptions): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append an additive-blend parameter command to the 2d node.
     */
    async additive(optionsOrCubicBezier?: Node2dParameterCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, parameter?: ParameterType | null, start?: number, startTime?: number): Promise<void> {
        const options: Node2dParameterCommandOptions = isNode2dParameterCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, parameter: parameter, start: start, startTime: startTime } as Node2dParameterCommandOptions);
        await new Node2dAPI(this.configuration).additive({ ...options, object: this.value } as Parameters<Node2dAPI['additive']>[0]);
    }

    /**
     * Append an anchor command to the 2d node.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2): Promise<void>;
    /**
     * Append an anchor command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an anchor command to the 2d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2, startTime: number): Promise<void>;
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
    async anchor(optionsOrCubicBezier?: Node2dVectorCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: Vector2, endTime?: number, start?: Vector2, startTime?: number): Promise<void> {
        const options: Node2dVectorCommandOptions = isNode2dVectorCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node2dVectorCommandOptions);
        await new Node2dAPI(this.configuration).anchor({ ...options, object: this.value } as Parameters<Node2dAPI['anchor']>[0]);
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
     * @param fromTime The range start in milliseconds.
     *
     * @returns Remove all commands from the 2d node.
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Remove all commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     *
     * @returns Remove all commands from the 2d node.
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null): Promise<boolean>;
    /**
     * Remove all commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     * @param toTime The range end in milliseconds.
     *
     * @returns Remove all commands from the 2d node.
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null, toTime: number | null): Promise<boolean>;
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
    async clearAllCommands(optionsOrCleanCut?: Node2dClearOptions | boolean | null, fromTime?: number | null, kind?: StoryboardCommandKind | null, toTime?: number | null): Promise<boolean> {
        const options: Node2dClearOptions = isNode2dClearOptions(optionsOrCleanCut)
            ? optionsOrCleanCut
            : ({ cleanCut: optionsOrCleanCut, fromTime: fromTime, kind: kind, toTime: toTime } as Node2dClearOptions);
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
     * @param fromTime The range start in milliseconds.
     *
     * @returns Clear matching commands from the 2d node.
     */
    async clearCommands(cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Clear matching commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     *
     * @returns Clear matching commands from the 2d node.
     */
    async clearCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null): Promise<boolean>;
    /**
     * Clear matching commands from the 2d node.
     *
     * @param cleanCut Whether overlapping commands are trimmed.
     * @param fromTime The range start in milliseconds.
     * @param kind The optional command kind to clear.
     * @param toTime The range end in milliseconds.
     *
     * @returns Clear matching commands from the 2d node.
     */
    async clearCommands(cleanCut: boolean | null, fromTime: number | null, kind: StoryboardCommandKind | null, toTime: number | null): Promise<boolean>;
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
    async clearCommands(optionsOrCleanCut?: Node2dClearOptions | boolean | null, fromTime?: number | null, kind?: StoryboardCommandKind | null, toTime?: number | null): Promise<boolean> {
        const options: Node2dClearOptions = isNode2dClearOptions(optionsOrCleanCut)
            ? optionsOrCleanCut
            : ({ cleanCut: optionsOrCleanCut, fromTime: fromTime, kind: kind, toTime: toTime } as Node2dClearOptions);
        return (await new Node2dAPI(this.configuration).clearCommands({ ...options, object: this.value } as Parameters<Node2dAPI['clearCommands']>[0])).value;
    }

    /**
     * Append a transform command to the 2d node.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     * @param endTime The command end time in milliseconds.
     * @param kind The command kind.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     * @param endTime The command end time in milliseconds.
     * @param kind The command kind.
     * @param parameter The parameter kind for a parameter command.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     * @param endTime The command end time in milliseconds.
     * @param kind The command kind.
     * @param parameter The parameter kind for a parameter command.
     * @param start The command's start value payload.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null, start: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     * @param endTime The command end time in milliseconds.
     * @param kind The command kind.
     * @param parameter The parameter kind for a parameter command.
     * @param start The command's start value payload.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a transform command to the 2d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null, start: CommandValue | null, startTime: number): Promise<void>;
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
    async command(optionsOrCubicBezier?: Node2dCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: CommandValue | null, endTime?: number, kind?: StoryboardCommandKind, parameter?: ParameterType | null, start?: CommandValue | null, startTime?: number): Promise<void> {
        const options: Node2dCommandOptions = isNode2dCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, kind: kind, parameter: parameter, start: start, startTime: startTime } as Node2dCommandOptions);
        await new Node2dAPI(this.configuration).command({ ...options, object: this.value } as Parameters<Node2dAPI['command']>[0]);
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
     * Configure the 2d node's state and flags and return its information.
     *
     * @returns Configure the 2d node's state and flags and return its information.
     */
    async configure(options: Object2dConfigureOptions): Promise<Node2dInfo> {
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
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(options: Node2dParameterCommandOptions): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append a horizontal-flip parameter command to the 2d node.
     */
    async flipH(optionsOrCubicBezier?: Node2dParameterCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, parameter?: ParameterType | null, start?: number, startTime?: number): Promise<void> {
        const options: Node2dParameterCommandOptions = isNode2dParameterCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, parameter: parameter, start: start, startTime: startTime } as Node2dParameterCommandOptions);
        await new Node2dAPI(this.configuration).flipH({ ...options, object: this.value } as Parameters<Node2dAPI['flipH']>[0]);
    }

    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(options: Node2dParameterCommandOptions): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 2d node.
     *
     * @param options A parameter command request for a 2D node.
     *
     * @returns Append a vertical-flip parameter command to the 2d node.
     */
    async flipV(optionsOrCubicBezier?: Node2dParameterCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, parameter?: ParameterType | null, start?: number, startTime?: number): Promise<void> {
        const options: Node2dParameterCommandOptions = isNode2dParameterCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, parameter: parameter, start: start, startTime: startTime } as Node2dParameterCommandOptions);
        await new Node2dAPI(this.configuration).flipV({ ...options, object: this.value } as Parameters<Node2dAPI['flipV']>[0]);
    }

    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(size: Vector3, time: number): Promise<boolean>;
    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     * @param bounds A custom bounds rectangle.
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(size: Vector3, time: number, bounds: Box2 | null): Promise<boolean>;
    /**
     * Check whether the 2d node's sampled bounds intersect the screen.
     *
     * @param size The sprite size including depth.
     * @param time The sample time in milliseconds.
     * @param bounds A custom bounds rectangle.
     * @param originOffset An additional origin offset.
     *
     * @returns Check whether the 2d node's sampled bounds intersect the screen.
     */
    async inScreenBounds(size: Vector3, time: number, bounds: Box2 | null, originOffset: Vector2 | null): Promise<boolean>;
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
    async inScreenBounds(optionsOrSize?: Node2dBoundsOptions | Vector3, time?: number, bounds?: Box2 | null, originOffset?: Vector2 | null): Promise<boolean> {
        const options: Node2dBoundsOptions = isNode2dBoundsOptions(optionsOrSize)
            ? optionsOrSize
            : ({ size: optionsOrSize, time: time, bounds: bounds, originOffset: originOffset } as Node2dBoundsOptions);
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
     * @returns Append a move command to the 2d node.
     */
    async move(): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2): Promise<void>;
    /**
     * Append a move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a move command to the 2d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2, startTime: number): Promise<void>;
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
    async move(optionsOrCubicBezier?: Node2dVectorCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: Vector2, endTime?: number, start?: Vector2, startTime?: number): Promise<void> {
        const options: Node2dVectorCommandOptions = isNode2dVectorCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node2dVectorCommandOptions);
        await new Node2dAPI(this.configuration).move({ ...options, object: this.value } as Parameters<Node2dAPI['move']>[0]);
    }

    /**
     * Append a horizontal move command to the 2d node.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a horizontal move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a horizontal move command to the 2d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async moveX(optionsOrCubicBezier?: Node2dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node2dScalarCommandOptions = isNode2dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node2dScalarCommandOptions);
        await new Node2dAPI(this.configuration).moveX({ ...options, object: this.value } as Parameters<Node2dAPI['moveX']>[0]);
    }

    /**
     * Append a vertical move command to the 2d node.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a vertical move command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a vertical move command to the 2d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async moveY(optionsOrCubicBezier?: Node2dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node2dScalarCommandOptions = isNode2dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node2dScalarCommandOptions);
        await new Node2dAPI(this.configuration).moveY({ ...options, object: this.value } as Parameters<Node2dAPI['moveY']>[0]);
    }

    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     * @param endTime The command end time in milliseconds.
     * @param lockedAxes The axes locked during quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[]): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     * @param endTime The command end time in milliseconds.
     * @param lockedAxes The axes locked during quaternion interpolation.
     * @param start The starting orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[], start: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     * @param endTime The command end time in milliseconds.
     * @param lockedAxes The axes locked during quaternion interpolation.
     * @param start The starting orientation quaternion.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a quaternion orientation command to the 2d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[], start: Vector4, startTime: number): Promise<void>;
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
    async orientation(optionsOrCubicBezier?: Node2dOrientationOptions | CubicBezierEasing | null, easing?: Easing, end?: Vector4, endTime?: number, lockedAxes?: ChannelAxis[], start?: Vector4, startTime?: number): Promise<void> {
        const options: Node2dOrientationOptions = isNode2dOrientationOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, lockedAxes: lockedAxes, start: start, startTime: startTime } as Node2dOrientationOptions);
        await new Node2dAPI(this.configuration).orientation({ ...options, object: this.value } as Parameters<Node2dAPI['orientation']>[0]);
    }

    /**
     * Append a parameter command to the 2d node.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append a parameter command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a parameter command to the 2d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): Promise<void>;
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
    async parameter(optionsOrCubicBezier?: Node2dParameterCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, parameter?: ParameterType | null, start?: number, startTime?: number): Promise<void> {
        const options: Node2dParameterCommandOptions = isNode2dParameterCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, parameter: parameter, start: start, startTime: startTime } as Node2dParameterCommandOptions);
        await new Node2dAPI(this.configuration).parameter({ ...options, object: this.value } as Parameters<Node2dAPI['parameter']>[0]);
    }

    /**
     * Append a rotation command to the 2d node.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a rotation command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a rotation command to the 2d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async rotate(optionsOrCubicBezier?: Node2dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node2dScalarCommandOptions = isNode2dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node2dScalarCommandOptions);
        await new Node2dAPI(this.configuration).rotate({ ...options, object: this.value } as Parameters<Node2dAPI['rotate']>[0]);
    }

    /**
     * Append a uniform scale command to the 2d node.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a uniform scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a uniform scale command to the 2d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async scale(optionsOrCubicBezier?: Node2dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node2dScalarCommandOptions = isNode2dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node2dScalarCommandOptions);
        await new Node2dAPI(this.configuration).scale({ ...options, object: this.value } as Parameters<Node2dAPI['scale']>[0]);
    }

    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2): Promise<void>;
    /**
     * Append a per-axis scale command to the 2d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a per-axis scale command to the 2d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector2, endTime: number, start: Vector2, startTime: number): Promise<void>;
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
    async scaleVec(optionsOrCubicBezier?: Node2dVectorCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: Vector2, endTime?: number, start?: Vector2, startTime?: number): Promise<void> {
        const options: Node2dVectorCommandOptions = isNode2dVectorCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node2dVectorCommandOptions);
        await new Node2dAPI(this.configuration).scaleVec({ ...options, object: this.value } as Parameters<Node2dAPI['scaleVec']>[0]);
    }

    /**
     * Update the 2d node's initial state and return its information.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[]): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[]): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param additive Whether the sprite starts additive.
     * @param anchor The initial anchor offset.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end channel.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param flipH Whether the object starts horizontally flipped.
     * @param flipV Whether the object starts vertically flipped.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param origin The sprite anchor origin.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation in radians.
     * @param scale The initial scale.
     * @param start The line start channel.
     * @param texturePath The texture path.
     * @param thickness The line thickness channel.
     * @param vertices The mesh vertices.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dofDisabled: boolean | null, dofLevel: number | null, end: Channel2d | null, exclude: boolean | null, faces: MeshFace[], flipH: boolean | null, flipV: boolean | null, layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, origin: OsbOrigin | null, points: Channel2d[], position: Vector2 | null, rotation: number | null, scale: Vector2 | null, start: Channel2d | null, texturePath: string | null, thickness: Channel2d | null, vertices: Vector2[]): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(options: Object2dConfigureOptions): Promise<Node2dInfo>;
    /**
     * Update the 2d node's initial state and return its information.
     *
     * @param options Update a 2D object's initial state and flags.
     *
     * @returns Update the 2d node's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object2dConfigureOptions | boolean | null, anchor?: Vector2 | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Channel2d | null, exclude?: boolean | null, faces?: MeshFace[], flipH?: boolean | null, flipV?: boolean | null, layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, origin?: OsbOrigin | null, points?: Channel2d[], position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null, start?: Channel2d | null, texturePath?: string | null, thickness?: Channel2d | null, vertices?: Vector2[]): Promise<Node2dInfo> {
        const options: Object2dConfigureOptions = isObject2dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, anchor: anchor, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, flipH: flipH, flipV: flipV, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, origin: origin, points: points, position: position, rotation: rotation, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices } as Object2dConfigureOptions);
        return new Node2dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Node2dAPI['setInitialState']>[0]);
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
    async setName(optionsOrName?: Node2dNameOptions | string): Promise<void> {
        const options: Node2dNameOptions = isNode2dNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as Node2dNameOptions);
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
     * @param startTime The loop start time in milliseconds.
     *
     * @returns Start a loop command group on the 2d node.
     */
    async startLoopGroup(count: number, startTime: number): Promise<void>;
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
    async startLoopGroup(optionsOrCount?: Node2dLoopOptions | number, startTime?: number): Promise<void> {
        const options: Node2dLoopOptions = isNode2dLoopOptions(optionsOrCount)
            ? optionsOrCount
            : ({ count: optionsOrCount, startTime: startTime } as Node2dLoopOptions);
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
     * @param group The trigger group index.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    async startTriggerGroup(endTime: number, group: number): Promise<void>;
    /**
     * Start a trigger command group on the 2d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     * @param name The trigger name.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    async startTriggerGroup(endTime: number, group: number, name: string): Promise<void>;
    /**
     * Start a trigger command group on the 2d node.
     *
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     * @param name The trigger name.
     * @param startTime The trigger start time in milliseconds.
     *
     * @returns Start a trigger command group on the 2d node.
     */
    async startTriggerGroup(endTime: number, group: number, name: string, startTime: number): Promise<void>;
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
    async startTriggerGroup(optionsOrEndTime?: Node2dTriggerOptions | number, group?: number, name?: string, startTime?: number): Promise<void> {
        const options: Node2dTriggerOptions = isNode2dTriggerOptions(optionsOrEndTime)
            ? optionsOrEndTime
            : ({ endTime: optionsOrEndTime, group: group, name: name, startTime: startTime } as Node2dTriggerOptions);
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
    async stateAt(optionsOrTime?: Object2dStateOptions | number): Promise<Node2dState> {
        const options: Object2dStateOptions = isObject2dStateOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object2dStateOptions);
        return new Node2dAPI(this.configuration).stateAt({ ...options, node: this.value } as Parameters<Node2dAPI['stateAt']>[0]);
    }
}
