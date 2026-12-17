import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import { Node3dAPI } from '../../../../api/storyboard/Node3dAPI';
import { Object3d as Object3dBase } from './Object3d';
import type { Box2 } from '../../../../models/core/Box2';
import type { ChannelAxis } from '../../../../models/keyframe/ChannelAxis';
import type { Color4 } from '../../../../models/color/Color4';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { CubicBezierEasing } from '../../../../models/easing/CubicBezierEasing';
import type { Easing } from '../../../../models/easing/Easing';
import type { Keyframe1 } from '../../../../models/keyframe/Keyframe1';
import type { Keyframe3 } from '../../../../models/keyframe/Keyframe3';
import type { MeshFace } from '../../../../models/storyboard/MeshFace';
import type { Node3d as Node3dModel } from '../../../../models/storyboard/Node3d';
import type { Node3dInfo } from '../../../../models/storyboard/Node3dInfo';
import type { Node3dState } from '../../../../models/storyboard/Node3dState';
import type { Object3d } from '../../../../models/storyboard/Object3d';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { ParameterType } from '../../../../models/command/ParameterType';
import type { SpriteCommandStats } from '../../../../models/storyboard/SpriteCommandStats';
import type { SpriteCommandsResult } from '../../../../models/api/storyboard/SpriteCommandsResult';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { Node3dBoundsOptions, Node3dClearOptions, Node3dCommandOptions, Node3dLoopOptions, Node3dNameOptions, Node3dOrientationOptions, Node3dParameterCommandOptions, Node3dScalarCommandOptions, Node3dTriggerOptions, Node3dVectorCommandOptions, Object3dConfigureOptions, Object3dStateOptions, Object3dTimeOptions } from '../../../options';
import { isNode3dBoundsOptions, isNode3dClearOptions, isNode3dCommandOptions, isNode3dLoopOptions, isNode3dNameOptions, isNode3dOrientationOptions, isNode3dParameterCommandOptions, isNode3dScalarCommandOptions, isNode3dTriggerOptions, isNode3dVectorCommandOptions, isObject3dConfigureOptions, isObject3dStateOptions, isObject3dTimeOptions } from '../../../options';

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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append an additive-blend parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an additive-blend parameter command to the 3d node.
     */
    async additive(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): Promise<void>;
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
    async additive(optionsOrCubicBezier?: Node3dParameterCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, parameter?: ParameterType | null, start?: number, startTime?: number): Promise<void> {
        const options: Node3dParameterCommandOptions = isNode3dParameterCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, parameter: parameter, start: start, startTime: startTime } as Node3dParameterCommandOptions);
        await new Node3dAPI(this.configuration).additive({ ...options, object: this.value } as Parameters<Node3dAPI['additive']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3): Promise<void>;
    /**
     * Append an anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an anchor command to the 3d node.
     */
    async anchor(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3, startTime: number): Promise<void>;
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
    async anchor(optionsOrCubicBezier?: Node3dVectorCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: Vector3, endTime?: number, start?: Vector3, startTime?: number): Promise<void> {
        const options: Node3dVectorCommandOptions = isNode3dVectorCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dVectorCommandOptions);
        await new Node3dAPI(this.configuration).anchor({ ...options, object: this.value } as Parameters<Node3dAPI['anchor']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append an X-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an X-axis anchor command to the 3d node.
     */
    async anchorX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async anchorX(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).anchorX({ ...options, object: this.value } as Parameters<Node3dAPI['anchorX']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Y-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Y-axis anchor command to the 3d node.
     */
    async anchorY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async anchorY(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).anchorY({ ...options, object: this.value } as Parameters<Node3dAPI['anchorY']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Z-axis anchor command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Z-axis anchor command to the 3d node.
     */
    async anchorZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async anchorZ(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).anchorZ({ ...options, object: this.value } as Parameters<Node3dAPI['anchorZ']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     * @param endTime The command end time in milliseconds.
     * @param kind The command kind.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     * @param endTime The command end time in milliseconds.
     * @param kind The command kind.
     * @param parameter The parameter kind for a parameter command.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The command's end value payload.
     * @param endTime The command end time in milliseconds.
     * @param kind The command kind.
     * @param parameter The parameter kind for a parameter command.
     * @param start The command's start value payload.
     *
     * @returns Append a transform command to the 3d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null, start: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the 3d node.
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
     * @returns Append a transform command to the 3d node.
     */
    async command(cubicBezier: CubicBezierEasing | null, easing: Easing, end: CommandValue | null, endTime: number, kind: StoryboardCommandKind, parameter: ParameterType | null, start: CommandValue | null, startTime: number): Promise<void>;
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
    async command(optionsOrCubicBezier?: Node3dCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: CommandValue | null, endTime?: number, kind?: StoryboardCommandKind, parameter?: ParameterType | null, start?: CommandValue | null, startTime?: number): Promise<void> {
        const options: Node3dCommandOptions = isNode3dCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, kind: kind, parameter: parameter, start: start, startTime: startTime } as Node3dCommandOptions);
        await new Node3dAPI(this.configuration).command({ ...options, object: this.value } as Parameters<Node3dAPI['command']>[0]);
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
    async configure(options: Object3dConfigureOptions): Promise<Node3dInfo> {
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append a horizontal-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a horizontal-flip parameter command to the 3d node.
     */
    async flipH(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): Promise<void>;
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
    async flipH(optionsOrCubicBezier?: Node3dParameterCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, parameter?: ParameterType | null, start?: number, startTime?: number): Promise<void> {
        const options: Node3dParameterCommandOptions = isNode3dParameterCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, parameter: parameter, start: start, startTime: startTime } as Node3dParameterCommandOptions);
        await new Node3dAPI(this.configuration).flipH({ ...options, object: this.value } as Parameters<Node3dAPI['flipH']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append a vertical-flip parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a vertical-flip parameter command to the 3d node.
     */
    async flipV(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): Promise<void>;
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
    async flipV(optionsOrCubicBezier?: Node3dParameterCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, parameter?: ParameterType | null, start?: number, startTime?: number): Promise<void> {
        const options: Node3dParameterCommandOptions = isNode3dParameterCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, parameter: parameter, start: start, startTime: startTime } as Node3dParameterCommandOptions);
        await new Node3dAPI(this.configuration).flipV({ ...options, object: this.value } as Parameters<Node3dAPI['flipV']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3): Promise<void>;
    /**
     * Append a move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a move command to the 3d node.
     */
    async move(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3, startTime: number): Promise<void>;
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
    async move(optionsOrCubicBezier?: Node3dVectorCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: Vector3, endTime?: number, start?: Vector3, startTime?: number): Promise<void> {
        const options: Node3dVectorCommandOptions = isNode3dVectorCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dVectorCommandOptions);
        await new Node3dAPI(this.configuration).move({ ...options, object: this.value } as Parameters<Node3dAPI['move']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a horizontal move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a horizontal move command to the 3d node.
     */
    async moveX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async moveX(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).moveX({ ...options, object: this.value } as Parameters<Node3dAPI['moveX']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a vertical move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a vertical move command to the 3d node.
     */
    async moveY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async moveY(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).moveY({ ...options, object: this.value } as Parameters<Node3dAPI['moveY']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Z-axis move command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Z-axis move command to the 3d node.
     */
    async moveZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async moveZ(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).moveZ({ ...options, object: this.value } as Parameters<Node3dAPI['moveZ']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     * @param endTime The command end time in milliseconds.
     * @param lockedAxes The axes locked during quaternion interpolation.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[]): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     * @param endTime The command end time in milliseconds.
     * @param lockedAxes The axes locked during quaternion interpolation.
     * @param start The starting orientation quaternion.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[], start: Vector4): Promise<void>;
    /**
     * Append a quaternion orientation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending orientation quaternion.
     * @param endTime The command end time in milliseconds.
     * @param lockedAxes The axes locked during quaternion interpolation.
     * @param start The starting orientation quaternion.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a quaternion orientation command to the 3d node.
     */
    async orientation(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector4, endTime: number, lockedAxes: ChannelAxis[], start: Vector4, startTime: number): Promise<void>;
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
    async orientation(optionsOrCubicBezier?: Node3dOrientationOptions | CubicBezierEasing | null, easing?: Easing, end?: Vector4, endTime?: number, lockedAxes?: ChannelAxis[], start?: Vector4, startTime?: number): Promise<void> {
        const options: Node3dOrientationOptions = isNode3dOrientationOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, lockedAxes: lockedAxes, start: start, startTime: startTime } as Node3dOrientationOptions);
        await new Node3dAPI(this.configuration).orientation({ ...options, object: this.value } as Parameters<Node3dAPI['orientation']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number): Promise<void>;
    /**
     * Append a parameter command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar amount.
     * @param endTime The command end time in milliseconds.
     * @param parameter The parameter kind.
     * @param start The starting scalar amount.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a parameter command to the 3d node.
     */
    async parameter(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, parameter: ParameterType | null, start: number, startTime: number): Promise<void>;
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
    async parameter(optionsOrCubicBezier?: Node3dParameterCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, parameter?: ParameterType | null, start?: number, startTime?: number): Promise<void> {
        const options: Node3dParameterCommandOptions = isNode3dParameterCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, parameter: parameter, start: start, startTime: startTime } as Node3dParameterCommandOptions);
        await new Node3dAPI(this.configuration).parameter({ ...options, object: this.value } as Parameters<Node3dAPI['parameter']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a rotation command to the 3d node.
     */
    async rotate(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async rotate(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).rotate({ ...options, object: this.value } as Parameters<Node3dAPI['rotate']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append an X-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an X-axis rotation command to the 3d node.
     */
    async rotateX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async rotateX(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).rotateX({ ...options, object: this.value } as Parameters<Node3dAPI['rotateX']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Y-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Y-axis rotation command to the 3d node.
     */
    async rotateY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async rotateY(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).rotateY({ ...options, object: this.value } as Parameters<Node3dAPI['rotateY']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Z-axis rotation command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Z-axis rotation command to the 3d node.
     */
    async rotateZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async rotateZ(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).rotateZ({ ...options, object: this.value } as Parameters<Node3dAPI['rotateZ']>[0]);
    }

    /**
     * Sample the 3d node's X rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's X rotation at a time.
     */
    async rotationXAt(time: number): Promise<number>;
    /**
     * Sample the 3d node's X rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's X rotation at a time.
     */
    async rotationXAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d node's X rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's X rotation at a time.
     */
    async rotationXAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Node3dAPI(this.configuration).rotationXAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotationXAt']>[0])).value;
    }

    /**
     * Sample the 3d node's Y rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's Y rotation at a time.
     */
    async rotationYAt(time: number): Promise<number>;
    /**
     * Sample the 3d node's Y rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's Y rotation at a time.
     */
    async rotationYAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d node's Y rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's Y rotation at a time.
     */
    async rotationYAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Node3dAPI(this.configuration).rotationYAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotationYAt']>[0])).value;
    }

    /**
     * Sample the 3d node's Z rotation at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Sample the 3d node's Z rotation at a time.
     */
    async rotationZAt(time: number): Promise<number>;
    /**
     * Sample the 3d node's Z rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's Z rotation at a time.
     */
    async rotationZAt(options: Object3dTimeOptions): Promise<number>;
    /**
     * Sample the 3d node's Z rotation at a time.
     *
     * @param options An active-state query for a 3D object.
     *
     * @returns Sample the 3d node's Z rotation at a time.
     */
    async rotationZAt(optionsOrTime?: Object3dTimeOptions | number): Promise<number> {
        const options: Object3dTimeOptions = isObject3dTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as Object3dTimeOptions);
        return (await new Node3dAPI(this.configuration).rotationZAt({ ...options, object: this.value } as Parameters<Node3dAPI['rotationZAt']>[0])).value;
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a uniform scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a uniform scale command to the 3d node.
     */
    async scale(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async scale(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).scale({ ...options, object: this.value } as Parameters<Node3dAPI['scale']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3): Promise<void>;
    /**
     * Append a per-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending vector value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting vector value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a per-axis scale command to the 3d node.
     */
    async scaleVec(cubicBezier: CubicBezierEasing | null, easing: Easing, end: Vector3, endTime: number, start: Vector3, startTime: number): Promise<void>;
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
    async scaleVec(optionsOrCubicBezier?: Node3dVectorCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: Vector3, endTime?: number, start?: Vector3, startTime?: number): Promise<void> {
        const options: Node3dVectorCommandOptions = isNode3dVectorCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dVectorCommandOptions);
        await new Node3dAPI(this.configuration).scaleVec({ ...options, object: this.value } as Parameters<Node3dAPI['scaleVec']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append an X-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append an X-axis scale command to the 3d node.
     */
    async scaleX(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async scaleX(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).scaleX({ ...options, object: this.value } as Parameters<Node3dAPI['scaleX']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Y-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Y-axis scale command to the 3d node.
     */
    async scaleY(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async scaleY(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).scaleY({ ...options, object: this.value } as Parameters<Node3dAPI['scaleY']>[0]);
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
     * @param cubicBezier An optional cubic-bezier easing.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(cubicBezier: CubicBezierEasing | null): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number): Promise<void>;
    /**
     * Append a Z-axis scale command to the 3d node.
     *
     * @param cubicBezier An optional cubic-bezier easing.
     * @param easing The easing function.
     * @param end The ending scalar value.
     * @param endTime The command end time in milliseconds.
     * @param start The starting scalar value.
     * @param startTime The command start time in milliseconds.
     *
     * @returns Append a Z-axis scale command to the 3d node.
     */
    async scaleZ(cubicBezier: CubicBezierEasing | null, easing: Easing, end: number, endTime: number, start: number, startTime: number): Promise<void>;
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
    async scaleZ(optionsOrCubicBezier?: Node3dScalarCommandOptions | CubicBezierEasing | null, easing?: Easing, end?: number, endTime?: number, start?: number, startTime?: number): Promise<void> {
        const options: Node3dScalarCommandOptions = isNode3dScalarCommandOptions(optionsOrCubicBezier)
            ? optionsOrCubicBezier
            : ({ cubicBezier: optionsOrCubicBezier, easing: easing, end: end, endTime: endTime, start: start, startTime: startTime } as Node3dScalarCommandOptions);
        await new Node3dAPI(this.configuration).scaleZ({ ...options, object: this.value } as Parameters<Node3dAPI['scaleZ']>[0]);
    }

    /**
     * Update the 3d node's initial state and return its information.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[]): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[]): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][]): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[]): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[]): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[]): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param additive Whether the object starts additive.
     * @param bitmapSize The texture size used for scale conversion.
     * @param color The initial tint color.
     * @param commandSplitThreshold The command split threshold for `.osb` export.
     * @param dimensions The object dimensions.
     * @param dofDisabled Whether depth-of-field processing is disabled.
     * @param dofLevel The active depth-of-field level.
     * @param end The line end keyframes.
     * @param exclude Whether the object is excluded from output.
     * @param faces The mesh faces.
     * @param layer The osu! layer assignment.
     * @param lodDisabled Whether level-of-detail processing is disabled.
     * @param lodLevel The active level-of-detail level.
     * @param materials Material name to sprite path.
     * @param name A label for debugging.
     * @param opacity The initial opacity in `0..=1`.
     * @param orientation The orientation quaternion.
     * @param origin The sprite anchor origin id (`0..8`).
     * @param pivot The local pivot.
     * @param points The triangle point channels.
     * @param position The initial position.
     * @param rotation The initial rotation.
     * @param rotationX The independent X rotation.
     * @param rotationY The independent Y rotation.
     * @param rotationZ The independent Z rotation.
     * @param scale The initial scale.
     * @param start The line start keyframes.
     * @param texturePath The texture path.
     * @param thickness The line thickness keyframes.
     * @param vertices The mesh vertices.
     * @param zDepth The painter's-algorithm depth.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(additive: boolean | null, bitmapSize: number[] | null, color: Color4 | null, commandSplitThreshold: number | null, dimensions: Vector3 | null, dofDisabled: boolean | null, dofLevel: number | null, end: Keyframe3[], exclude: boolean | null, faces: MeshFace[], layer: OsbLayer | null, lodDisabled: boolean | null, lodLevel: number | null, materials: unknown, name: string | null, opacity: number | null, orientation: Vector4 | null, origin: number | null, pivot: Vector3 | null, points: Keyframe3[][], position: Vector3 | null, rotation: Vector3 | null, rotationX: number | null, rotationY: number | null, rotationZ: number | null, scale: Vector3 | null, start: Keyframe3[], texturePath: string | null, thickness: Keyframe1[], vertices: Vector3[], zDepth: number | null): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(options: Object3dConfigureOptions): Promise<Node3dInfo>;
    /**
     * Update the 3d node's initial state and return its information.
     *
     * @param options Update a 3D object's initial state and flags.
     *
     * @returns Update the 3d node's initial state and return its information.
     */
    async setInitialState(optionsOrAdditive?: Object3dConfigureOptions | boolean | null, bitmapSize?: number[] | null, color?: Color4 | null, commandSplitThreshold?: number | null, dimensions?: Vector3 | null, dofDisabled?: boolean | null, dofLevel?: number | null, end?: Keyframe3[], exclude?: boolean | null, faces?: MeshFace[], layer?: OsbLayer | null, lodDisabled?: boolean | null, lodLevel?: number | null, materials?: unknown, name?: string | null, opacity?: number | null, orientation?: Vector4 | null, origin?: number | null, pivot?: Vector3 | null, points?: Keyframe3[][], position?: Vector3 | null, rotation?: Vector3 | null, rotationX?: number | null, rotationY?: number | null, rotationZ?: number | null, scale?: Vector3 | null, start?: Keyframe3[], texturePath?: string | null, thickness?: Keyframe1[], vertices?: Vector3[], zDepth?: number | null): Promise<Node3dInfo> {
        const options: Object3dConfigureOptions = isObject3dConfigureOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, bitmapSize: bitmapSize, color: color, commandSplitThreshold: commandSplitThreshold, dimensions: dimensions, dofDisabled: dofDisabled, dofLevel: dofLevel, end: end, exclude: exclude, faces: faces, layer: layer, lodDisabled: lodDisabled, lodLevel: lodLevel, materials: materials, name: name, opacity: opacity, orientation: orientation, origin: origin, pivot: pivot, points: points, position: position, rotation: rotation, rotationX: rotationX, rotationY: rotationY, rotationZ: rotationZ, scale: scale, start: start, texturePath: texturePath, thickness: thickness, vertices: vertices, zDepth: zDepth } as Object3dConfigureOptions);
        return new Node3dAPI(this.configuration).setInitialState({ ...options, object: this.value } as Parameters<Node3dAPI['setInitialState']>[0]);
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
