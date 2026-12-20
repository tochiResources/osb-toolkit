import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, syncBridgeCall, type Disposable } from '../../../../bridge';
import type { GroupAPI } from '../../../../api/storyboard/GroupAPI';
import type { CommandRequestKind } from '../../../../models/command/CommandRequestKind';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { GroupIndexesResult } from '../../../../models/api/storyboard/GroupIndexesResult';
import type { OsbLayer } from '../../../../models/core/OsbLayer';
import type { OsbLoopType } from '../../../../models/core/OsbLoopType';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { ParameterType } from '../../../../models/command/ParameterType';
import type { SamplesResult } from '../../../../models/api/storyboard/SamplesResult';
import type { SpriteCommandStats } from '../../../../models/storyboard/SpriteCommandStats';
import type { SpriteCommandsResult } from '../../../../models/api/storyboard/SpriteCommandsResult';
import type { SpriteState } from '../../../../models/storyboard/SpriteState';
import type { SpritesResult } from '../../../../models/api/storyboard/SpritesResult';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { TextStyle } from '../../../../models/text/TextStyle';
import type { TextUnit } from '../../../../models/text/TextUnit';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import { BoolResultFromJSON } from '../../../../models/api/core/BoolResult';
import { CreateAnimationRequestToJSON } from '../../../../models/api/storyboard/CreateAnimationRequest';
import { CreateSampleRequestToJSON } from '../../../../models/api/storyboard/CreateSampleRequest';
import { CreateSpriteRequestToJSON } from '../../../../models/api/storyboard/CreateSpriteRequest';
import { GroupAddIndexRequestToJSON } from '../../../../models/api/storyboard/GroupAddIndexRequest';
import { GroupBoundsRequestToJSON } from '../../../../models/api/storyboard/GroupBoundsRequest';
import { GroupChangePositionRequestToJSON } from '../../../../models/api/storyboard/GroupChangePositionRequest';
import { GroupClearCommandsRequestToJSON } from '../../../../models/api/storyboard/GroupClearCommandsRequest';
import { GroupClearRequestToJSON } from '../../../../models/api/storyboard/GroupClearRequest';
import { GroupCommandRequestToJSON } from '../../../../models/api/storyboard/GroupCommandRequest';
import { GroupDiscardResultFromJSON } from '../../../../models/api/storyboard/GroupDiscardResult';
import { GroupFlushResultFromJSON } from '../../../../models/api/storyboard/GroupFlushResult';
import { GroupIndexesResultFromJSON } from '../../../../models/api/storyboard/GroupIndexesResult';
import { GroupInitialStateRequestToJSON } from '../../../../models/api/storyboard/GroupInitialStateRequest';
import { GroupRequestToJSON } from '../../../../models/api/storyboard/GroupRequest';
import { GroupReverseDepthRequestToJSON } from '../../../../models/api/storyboard/GroupReverseDepthRequest';
import { GroupTimeRequestToJSON } from '../../../../models/api/storyboard/GroupTimeRequest';
import { HandleFromJSON } from '../../../../models/storyboard/Handle';
import { HandleRequestToJSON } from '../../../../models/api/storyboard/HandleRequest';
import { LayerHandleFromJSON } from '../../../../models/storyboard/LayerHandle';
import { LayerObjectRequestToJSON } from '../../../../models/api/storyboard/LayerObjectRequest';
import { LayerTextCreateRequestToJSON } from '../../../../models/api/text/LayerTextCreateRequest';
import { OkResultFromJSON } from '../../../../models/api/core/OkResult';
import { SampleHandleFromJSON } from '../../../../models/storyboard/SampleHandle';
import { SamplesResultFromJSON } from '../../../../models/api/storyboard/SamplesResult';
import { SpriteCommandsResultFromJSON } from '../../../../models/api/storyboard/SpriteCommandsResult';
import { SpriteCommandStatsFromJSON } from '../../../../models/storyboard/SpriteCommandStats';
import { SpritesResultFromJSON } from '../../../../models/api/storyboard/SpritesResult';
import { SpriteStateFromJSON } from '../../../../models/storyboard/SpriteState';
import { TimeRangeResultFromJSON } from '../../../../models/api/timeline/TimeRangeResult';
import type { Animation } from '../../../runtime/storyboard/Animation';
import type { Group as GroupRuntime } from '../../../runtime/storyboard/Group';
import type { Sample } from '../../../runtime/storyboard/Sample';
import type { Sprite } from '../../../runtime/storyboard/Sprite';
import type { CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, GroupAddIndexOptions, GroupBoundsOptions, GroupChangePositionOptions, GroupClearCommandsOptions, GroupClearOptions, GroupCommandOptions, GroupInitialStateOptions, GroupReverseDepthOptions, GroupTimeOptions, LayerObjectOptions, LayerTextCreateOptions } from '../../../options';
import { isCreateAnimationOptions, isCreateSampleOptions, isCreateSpriteOptions, isGroupAddIndexOptions, isGroupBoundsOptions, isGroupChangePositionOptions, isGroupClearCommandsOptions, isGroupClearOptions, isGroupCommandOptions, isGroupInitialStateOptions, isGroupReverseDepthOptions, isGroupTimeOptions, isLayerObjectOptions, isLayerTextCreateOptions } from '../../../options';
import type { CommandEasing } from '../../../options';
import { isCommandEasing, normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Group` base client.
 */
export abstract class Group implements Disposable {
    /** Creates a new `Group` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: GroupAPI,
        readonly handle: number
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /** Creates the public sprite client for a layer/sprite handle pair. */
    protected abstract createSpriteClient(layer: number, sprite: number): Sprite;

    /** Creates the public animation client for a layer/sprite handle pair. */
    protected abstract createAnimationClient(layer: number, sprite: number): Animation;

    /** Creates the public sample client for a layer/sample handle pair. */
    protected abstract createSampleClient(layer: number, sample: number): Sample;

    /** Creates the public group client for a child group handle. */
    protected abstract createGroupClient(handle: number): GroupRuntime;

    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * @param index The index to record.
     *
     * @returns The depth index was recorded on the group
     */
    async addIndex(index: number): Promise<void>;
    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the group
     */
    async addIndex(options: GroupAddIndexOptions): Promise<void>;
    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the group
     */
    async addIndex(...args: unknown[]): Promise<void> {
        const options: GroupAddIndexOptions =
            args.length === 1 && isGroupAddIndexOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as GroupAddIndexOptions)
            : (() => {
                  throw new TypeError(`addIndex: unsupported arguments`);
              })();
        await this.api.addIndex({ layer: this.handle, ...options });
    }

    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * Synchronous variant of `addIndex`.
     *
     * @param index The index to record.
     *
     * @returns The depth index was recorded on the group
     */
    addIndexSync(index: number): void;
    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * Synchronous variant of `addIndex`.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the group
     */
    addIndexSync(options: GroupAddIndexOptions): void;
    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * Synchronous variant of `addIndex`.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the group
     */
    addIndexSync(...args: unknown[]): void {
        const options: GroupAddIndexOptions =
            args.length === 1 && isGroupAddIndexOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as GroupAddIndexOptions)
            : (() => {
                  throw new TypeError(`addIndex: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Group.addIndex', GroupAddIndexRequestToJSON({ layer: this.handle, ...options }), OkResultFromJSON);
    }

    /**
     * Move the group to a different standard osu! layer.
     *
     * @param osbLayer The destination osu! layer.
     *
     * @returns The group was moved to the requested osu! layer
     */
    async changePosition(osbLayer: OsbLayer): Promise<void>;
    /**
     * Move the group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The group was moved to the requested osu! layer
     */
    async changePosition(options: GroupChangePositionOptions): Promise<void>;
    /**
     * Move the group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The group was moved to the requested osu! layer
     */
    async changePosition(...args: unknown[]): Promise<void> {
        const options: GroupChangePositionOptions =
            args.length === 1 && isGroupChangePositionOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ osbLayer: args[0] } as GroupChangePositionOptions)
            : (() => {
                  throw new TypeError(`changePosition: unsupported arguments`);
              })();
        await this.api.changePosition({ layer: this.handle, ...options });
    }

    /**
     * Move the group to a different standard osu! layer.
     *
     * Synchronous variant of `changePosition`.
     *
     * @param osbLayer The destination osu! layer.
     *
     * @returns The group was moved to the requested osu! layer
     */
    changePositionSync(osbLayer: OsbLayer): void;
    /**
     * Move the group to a different standard osu! layer.
     *
     * Synchronous variant of `changePosition`.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The group was moved to the requested osu! layer
     */
    changePositionSync(options: GroupChangePositionOptions): void;
    /**
     * Move the group to a different standard osu! layer.
     *
     * Synchronous variant of `changePosition`.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The group was moved to the requested osu! layer
     */
    changePositionSync(...args: unknown[]): void {
        const options: GroupChangePositionOptions =
            args.length === 1 && isGroupChangePositionOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ osbLayer: args[0] } as GroupChangePositionOptions)
            : (() => {
                  throw new TypeError(`changePosition: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Group.changePosition', GroupChangePositionRequestToJSON({ layer: this.handle, ...options }), OkResultFromJSON);
    }

    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(): Promise<boolean>;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null): Promise<boolean>;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param options The remaining options (`fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null, options?: Omit<GroupClearOptions, 'cleanCut'>): Promise<boolean>;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param options Clear all commands on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(options: GroupClearOptions): Promise<boolean>;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param options Clear all commands on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(...args: unknown[]): Promise<boolean> {
        const options: GroupClearOptions =
            args.length === 1 && isGroupClearOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GroupClearOptions)
            : args.length === 1
            ? ({ cleanCut: args[0] } as GroupClearOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cleanCut: args[0] } as GroupClearOptions)
            : (() => {
                  throw new TypeError(`clearAllCommands: unsupported arguments`);
              })();
        return (await this.api.clearAllCommands({ layer: this.handle, ...options })).value;
    }

    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommandsSync(): boolean;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommandsSync(cleanCut: boolean | null): boolean;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param options The remaining options (`fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommandsSync(cleanCut: boolean | null, options?: Omit<GroupClearOptions, 'cleanCut'>): boolean;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @param options Clear all commands on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommandsSync(options: GroupClearOptions): boolean;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * Synchronous variant of `clearAllCommands`.
     *
     * @param options Clear all commands on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommandsSync(...args: unknown[]): boolean {
        const options: GroupClearOptions =
            args.length === 1 && isGroupClearOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GroupClearOptions)
            : args.length === 1
            ? ({ cleanCut: args[0] } as GroupClearOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cleanCut: args[0] } as GroupClearOptions)
            : (() => {
                  throw new TypeError(`clearAllCommands: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Group.clearAllCommands', GroupClearRequestToJSON({ layer: this.handle, ...options }), BoolResultFromJSON)).value;
    }

    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param kind The command kind to clear.
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind): Promise<boolean>;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param kind The command kind to clear.
     * @param options The remaining options (`cleanCut`, `fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind, options?: Omit<GroupClearCommandsOptions, 'kind'>): Promise<boolean>;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param options Clear commands of one kind on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(options: GroupClearCommandsOptions): Promise<boolean>;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param options Clear commands of one kind on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(...args: unknown[]): Promise<boolean> {
        const options: GroupClearCommandsOptions =
            args.length === 1 && isGroupClearCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ kind: args[0] } as GroupClearCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), kind: args[0] } as GroupClearCommandsOptions)
            : (() => {
                  throw new TypeError(`clearCommands: unsupported arguments`);
              })();
        return (await this.api.clearCommands({ layer: this.handle, ...options })).value;
    }

    /**
     * Clear group transform commands matching a kind or time range.
     *
     * Synchronous variant of `clearCommands`.
     *
     * @param kind The command kind to clear.
     *
     * @returns Whether any commands were cleared
     */
    clearCommandsSync(kind: StoryboardCommandKind): boolean;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * Synchronous variant of `clearCommands`.
     *
     * @param kind The command kind to clear.
     * @param options The remaining options (`cleanCut`, `fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    clearCommandsSync(kind: StoryboardCommandKind, options?: Omit<GroupClearCommandsOptions, 'kind'>): boolean;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * Synchronous variant of `clearCommands`.
     *
     * @param options Clear commands of one kind on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearCommandsSync(options: GroupClearCommandsOptions): boolean;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * Synchronous variant of `clearCommands`.
     *
     * @param options Clear commands of one kind on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearCommandsSync(...args: unknown[]): boolean {
        const options: GroupClearCommandsOptions =
            args.length === 1 && isGroupClearCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ kind: args[0] } as GroupClearCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), kind: args[0] } as GroupClearCommandsOptions)
            : (() => {
                  throw new TypeError(`clearCommands: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Group.clearCommands', GroupClearCommandsRequestToJSON({ layer: this.handle, ...options }), BoolResultFromJSON)).value;
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param time The command start time in milliseconds.
     * @param value The typed start value (scalar, point, color or parameter).
     *
     * @returns The transform command was appended to the group
     */
    async command(kind: CommandRequestKind, time: number, value: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The typed start value (scalar, point, color or parameter).
     * @param endValue The typed end value (scalar, point, color or parameter).
     *
     * @returns The transform command was appended to the group
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The typed start value (scalar, point, color or parameter).
     * @param endValue The typed end value (scalar, point, color or parameter).
     *
     * @returns The transform command was appended to the group
     */
    async command(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The typed start value (scalar, point, color or parameter).
     * @param endValue The typed end value (scalar, point, color or parameter).
     * @param options The remaining options (`parameter`).
     *
     * @returns The transform command was appended to the group
     */
    async command(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null, options?: Omit<GroupCommandOptions, 'kind' | 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): Promise<void>;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param options Append a transform command to a group.
     *
     * @returns The transform command was appended to the group
     */
    async command(options: GroupCommandOptions): Promise<void>;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param options Append a transform command to a group.
     *
     * @returns The transform command was appended to the group
     */
    async command(...args: unknown[]): Promise<void> {
        const options: GroupCommandOptions =
            args.length === 1 && isGroupCommandOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ kind: args[0], startTime: args[1], endTime: args[1], start: args[2], end: args[2] } as GroupCommandOptions)
            : args.length === 5
            ? ({ kind: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as GroupCommandOptions)
            : args.length === 6
            ? ({ kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as GroupCommandOptions)
            : args.length === 7
            ? ({ ...(args[6] as object | undefined), kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as GroupCommandOptions)
            : (() => {
                  throw new TypeError(`command: unsupported arguments`);
              })();
        await this.api.command(({ layer: this.handle, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<GroupAPI['command']>[0]);
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * Synchronous variant of `command`.
     *
     * @param kind The command kind.
     * @param time The command start time in milliseconds.
     * @param value The typed start value (scalar, point, color or parameter).
     *
     * @returns The transform command was appended to the group
     */
    commandSync(kind: CommandRequestKind, time: number, value: CommandValue | null): void;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * Synchronous variant of `command`.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The typed start value (scalar, point, color or parameter).
     * @param endValue The typed end value (scalar, point, color or parameter).
     *
     * @returns The transform command was appended to the group
     */
    commandSync(kind: CommandRequestKind, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * Synchronous variant of `command`.
     *
     * @param kind The command kind.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The typed start value (scalar, point, color or parameter).
     * @param endValue The typed end value (scalar, point, color or parameter).
     *
     * @returns The transform command was appended to the group
     */
    commandSync(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * Synchronous variant of `command`.
     *
     * @param kind The command kind.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The typed start value (scalar, point, color or parameter).
     * @param endValue The typed end value (scalar, point, color or parameter).
     * @param options The remaining options (`parameter`).
     *
     * @returns The transform command was appended to the group
     */
    commandSync(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null, options?: Omit<GroupCommandOptions, 'kind' | 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): void;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * Synchronous variant of `command`.
     *
     * @param options Append a transform command to a group.
     *
     * @returns The transform command was appended to the group
     */
    commandSync(options: GroupCommandOptions): void;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * Synchronous variant of `command`.
     *
     * @param options Append a transform command to a group.
     *
     * @returns The transform command was appended to the group
     */
    commandSync(...args: unknown[]): void {
        const options: GroupCommandOptions =
            args.length === 1 && isGroupCommandOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ kind: args[0], startTime: args[1], endTime: args[1], start: args[2], end: args[2] } as GroupCommandOptions)
            : args.length === 5
            ? ({ kind: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as GroupCommandOptions)
            : args.length === 6
            ? ({ kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as GroupCommandOptions)
            : args.length === 7
            ? ({ ...(args[6] as object | undefined), kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as GroupCommandOptions)
            : (() => {
                  throw new TypeError(`command: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Group.command', GroupCommandRequestToJSON(({ layer: this.handle, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<GroupAPI['command']>[0]), OkResultFromJSON);
    }

    /**
     * Return command counts, costs, bounds and diagnostics for the group transform.
     *
     * @returns The group's command statistics
     */
    async commandStats(): Promise<SpriteCommandStats> {
        return this.api.commandStats({ layer: this.handle });
    }

    /**
     * Return command counts, costs, bounds and diagnostics for the group transform.
     *
     * Synchronous variant of `commandStats`.
     *
     * @returns The group's command statistics
     */
    commandStatsSync(): SpriteCommandStats {
        return syncBridgeCall(this.configuration, 'Group.commandStats', GroupRequestToJSON({ layer: this.handle }), SpriteCommandStatsFromJSON);
    }

    /**
     * Return the group's transform commands, loops and triggers.
     *
     * @returns The group's commands, loops and triggers
     */
    async commands(): Promise<SpriteCommandsResult> {
        return this.api.commands({ layer: this.handle });
    }

    /**
     * Return the group's transform commands, loops and triggers.
     *
     * Synchronous variant of `commands`.
     *
     * @returns The group's commands, loops and triggers
     */
    commandsSync(): SpriteCommandsResult {
        return syncBridgeCall(this.configuration, 'Group.commands', GroupRequestToJSON({ layer: this.handle }), SpriteCommandsResultFromJSON);
    }

    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @returns The new animation handle inside the group
     */
    async createAnimation(layer: Layer | OsbLayer | string, path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Promise<Animation>;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @returns The new animation handle inside the group
     */
    async createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Promise<Animation>;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     * @param layer The target layer name.
     *
     * @returns The new animation handle inside the group
     */
    async createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: Layer | OsbLayer | string | null): Promise<Animation>;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle inside the group
     */
    async createAnimation(options: CreateAnimationOptions): Promise<Animation>;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle inside the group
     */
    async createAnimation(optionsOrPath?: CreateAnimationOptions | Layer | string, frames?: number | string, frameDelay?: number, loopType?: OsbLoopType | number, origin?: OsbOrigin | OsbLoopType, position?: Vector2 | OsbOrigin, layer?: Layer | OsbLayer | string | Vector2 | null): Promise<Animation> {
        const firstValue = optionsOrPath as unknown;
        let options: CreateAnimationOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: frames as string, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else if (typeof firstValue === 'string' && typeof frames === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: frames, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else {
            options = isCreateAnimationOptions(firstValue) ? firstValue : ({ path: firstValue, frames: frames as number, frameDelay: frameDelay as number, loopType: loopType as OsbLoopType, origin: origin as OsbOrigin, position: position as Vector2, layer: layer as Layer | OsbLayer | string | null } as CreateAnimationOptions);
        }
        const handle = await this.api.createAnimation((() => {
            const layerValue = (options as CreateAnimationOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateAnimationOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GroupAPI['createAnimation']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<GroupAPI['createAnimation']>[0];
        })());
        return this.createAnimationClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createAnimation`.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @returns The new animation handle inside the group
     */
    createAnimationSync(layer: Layer | OsbLayer | string, path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Animation;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createAnimation`.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     *
     * @returns The new animation handle inside the group
     */
    createAnimationSync(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Animation;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createAnimation`.
     *
     * @param path The texture path (relative to the mapset).
     * @param frames The number of frames.
     * @param frameDelay Delay between frames, in milliseconds.
     * @param loopType How the animation loops.
     * @param origin The sprite anchor origin.
     * @param position The initial position.
     * @param layer The target layer name.
     *
     * @returns The new animation handle inside the group
     */
    createAnimationSync(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: Layer | OsbLayer | string | null): Animation;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createAnimation`.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle inside the group
     */
    createAnimationSync(options: CreateAnimationOptions): Animation;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createAnimation`.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle inside the group
     */
    createAnimationSync(optionsOrPath?: CreateAnimationOptions | Layer | string, frames?: number | string, frameDelay?: number, loopType?: OsbLoopType | number, origin?: OsbOrigin | OsbLoopType, position?: Vector2 | OsbOrigin, layer?: Layer | OsbLayer | string | Vector2 | null): Animation {
        const firstValue = optionsOrPath as unknown;
        let options: CreateAnimationOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: frames as string, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else if (typeof firstValue === 'string' && typeof frames === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: frames, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else {
            options = isCreateAnimationOptions(firstValue) ? firstValue : ({ path: firstValue, frames: frames as number, frameDelay: frameDelay as number, loopType: loopType as OsbLoopType, origin: origin as OsbOrigin, position: position as Vector2, layer: layer as Layer | OsbLayer | string | null } as CreateAnimationOptions);
        }
        const handle = syncBridgeCall(this.configuration, 'Group.createAnimation', CreateAnimationRequestToJSON((() => {
            const layerValue = (options as CreateAnimationOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateAnimationOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GroupAPI['createAnimation']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<GroupAPI['createAnimation']>[0];
        })()), HandleFromJSON);
        return this.createAnimationClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create a nested child group inside this group and return its handle.
     *
     * @returns The created nested group handle under the layer or group
     */
    async createGroup(): Promise<GroupRuntime> {
        const handle = await this.api.createGroup({ layer: this.handle });
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Create a nested child group inside this group and return its handle.
     *
     * Synchronous variant of `createGroup`.
     *
     * @returns The created nested group handle under the layer or group
     */
    createGroupSync(): GroupRuntime {
        const handle = syncBridgeCall(this.configuration, 'Group.createGroup', GroupRequestToJSON({ layer: this.handle }), LayerHandleFromJSON);
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle inside the group
     */
    async createSample(layer: Layer | OsbLayer | string, path: string, time: number): Promise<Sample>;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (0..=100).
     *
     * @returns The new sample handle inside the group
     */
    async createSample(layer: Layer | OsbLayer | string, path: string, time: number, volume: number | null): Promise<Sample>;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle inside the group
     */
    async createSample(path: string, time: number): Promise<Sample>;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The new sample handle inside the group
     */
    async createSample(path: string, time: number, volume: number | null): Promise<Sample>;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name.
     *
     * @returns The new sample handle inside the group
     */
    async createSample(path: string, time: number, volume: number | null, layer: Layer | OsbLayer | string | null): Promise<Sample>;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle inside the group
     */
    async createSample(options: CreateSampleOptions): Promise<Sample>;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle inside the group
     */
    async createSample(optionsOrPath?: CreateSampleOptions | Layer | string, time?: number | string, volume?: number | null, layer?: Layer | OsbLayer | string | number | null): Promise<Sample> {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSampleOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: time as string, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else if (typeof firstValue === 'string' && typeof time === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: time, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else {
            options = isCreateSampleOptions(firstValue) ? firstValue : ({ path: firstValue, time: time as number, volume: volume as number | null, layer: layer as Layer | OsbLayer | string | null } as CreateSampleOptions);
        }
        const handle = await this.api.createSample((() => {
            const layerValue = (options as CreateSampleOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSampleOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GroupAPI['createSample']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<GroupAPI['createSample']>[0];
        })());
        return this.createSampleClient(handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * Synchronous variant of `createSample`.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle inside the group
     */
    createSampleSync(layer: Layer | OsbLayer | string, path: string, time: number): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * Synchronous variant of `createSample`.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (0..=100).
     *
     * @returns The new sample handle inside the group
     */
    createSampleSync(layer: Layer | OsbLayer | string, path: string, time: number, volume: number | null): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * Synchronous variant of `createSample`.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle inside the group
     */
    createSampleSync(path: string, time: number): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * Synchronous variant of `createSample`.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The new sample handle inside the group
     */
    createSampleSync(path: string, time: number, volume: number | null): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * Synchronous variant of `createSample`.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     * @param layer The target layer name.
     *
     * @returns The new sample handle inside the group
     */
    createSampleSync(path: string, time: number, volume: number | null, layer: Layer | OsbLayer | string | null): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * Synchronous variant of `createSample`.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle inside the group
     */
    createSampleSync(options: CreateSampleOptions): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * Synchronous variant of `createSample`.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle inside the group
     */
    createSampleSync(optionsOrPath?: CreateSampleOptions | Layer | string, time?: number | string, volume?: number | null, layer?: Layer | OsbLayer | string | number | null): Sample {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSampleOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: time as string, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else if (typeof firstValue === 'string' && typeof time === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: time, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else {
            options = isCreateSampleOptions(firstValue) ? firstValue : ({ path: firstValue, time: time as number, volume: volume as number | null, layer: layer as Layer | OsbLayer | string | null } as CreateSampleOptions);
        }
        const handle = syncBridgeCall(this.configuration, 'Group.createSample', CreateSampleRequestToJSON((() => {
            const layerValue = (options as CreateSampleOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSampleOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GroupAPI['createSample']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<GroupAPI['createSample']>[0];
        })()), SampleHandleFromJSON);
        return this.createSampleClient(handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle inside the group
     */
    async createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin): Promise<Sprite>;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite default.
     *
     * @returns The new sprite handle inside the group
     */
    async createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin, position: Vector2 | null): Promise<Sprite>;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle inside the group
     */
    async createSprite(path: string, origin: OsbOrigin): Promise<Sprite>;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     *
     * @returns The new sprite handle inside the group
     */
    async createSprite(path: string, origin: OsbOrigin, position: Vector2 | null): Promise<Sprite>;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     * @param layer The target layer name.
     *
     * @returns The new sprite handle inside the group
     */
    async createSprite(path: string, origin: OsbOrigin, position: Vector2 | null, layer: Layer | OsbLayer | string | null): Promise<Sprite>;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle inside the group
     */
    async createSprite(options: CreateSpriteOptions): Promise<Sprite>;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle inside the group
     */
    async createSprite(optionsOrPath?: CreateSpriteOptions | Layer | string, origin?: OsbOrigin | string, position?: Vector2 | string | null, layer?: Layer | OsbLayer | string | Vector2 | null): Promise<Sprite> {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSpriteOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { path: origin as string, origin: position as OsbOrigin, layer: firstValue as Layer, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else if (typeof firstValue === 'string' && typeof origin === 'string' && typeof position === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: origin, origin: position as OsbOrigin, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else {
            options = isCreateSpriteOptions(firstValue) ? firstValue : ({ path: firstValue, origin: origin as OsbOrigin, position: position as Vector2 | null, layer: layer as Layer | OsbLayer | string | null } as CreateSpriteOptions);
        }
        const handle = await this.api.createSprite((() => {
            const layerValue = (options as CreateSpriteOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSpriteOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GroupAPI['createSprite']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<GroupAPI['createSprite']>[0];
        })());
        return this.createSpriteClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createSprite`.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle inside the group
     */
    createSpriteSync(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createSprite`.
     *
     * @param layer The target layer, existing Layer client, or osu! layer name.
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite default.
     *
     * @returns The new sprite handle inside the group
     */
    createSpriteSync(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin, position: Vector2 | null): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createSprite`.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle inside the group
     */
    createSpriteSync(path: string, origin: OsbOrigin): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createSprite`.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     *
     * @returns The new sprite handle inside the group
     */
    createSpriteSync(path: string, origin: OsbOrigin, position: Vector2 | null): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createSprite`.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     * @param layer The target layer name.
     *
     * @returns The new sprite handle inside the group
     */
    createSpriteSync(path: string, origin: OsbOrigin, position: Vector2 | null, layer: Layer | OsbLayer | string | null): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createSprite`.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle inside the group
     */
    createSpriteSync(options: CreateSpriteOptions): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * Synchronous variant of `createSprite`.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle inside the group
     */
    createSpriteSync(optionsOrPath?: CreateSpriteOptions | Layer | string, origin?: OsbOrigin | string, position?: Vector2 | string | null, layer?: Layer | OsbLayer | string | Vector2 | null): Sprite {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSpriteOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { path: origin as string, origin: position as OsbOrigin, layer: firstValue as Layer, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else if (typeof firstValue === 'string' && typeof origin === 'string' && typeof position === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: origin, origin: position as OsbOrigin, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else {
            options = isCreateSpriteOptions(firstValue) ? firstValue : ({ path: firstValue, origin: origin as OsbOrigin, position: position as Vector2 | null, layer: layer as Layer | OsbLayer | string | null } as CreateSpriteOptions);
        }
        const handle = syncBridgeCall(this.configuration, 'Group.createSprite', CreateSpriteRequestToJSON((() => {
            const layerValue = (options as CreateSpriteOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSpriteOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GroupAPI['createSprite']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<GroupAPI['createSprite']>[0];
        })()), HandleFromJSON);
        return this.createSpriteClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    async createText(text: string): Promise<GroupRuntime>;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    async createText(text: string, position: Vector2): Promise<GroupRuntime>;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    async createText(text: string, position: Vector2, unit: TextUnit): Promise<GroupRuntime>;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    async createText(text: string, position: Vector2, unit: TextUnit, style: TextStyle): Promise<GroupRuntime>;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     * @param options The remaining options (`anchor`, `directory`).
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    async createText(text: string, position: Vector2, unit: TextUnit, style: TextStyle, options?: Omit<LayerTextCreateOptions, 'text' | 'position' | 'unit' | 'style'>): Promise<GroupRuntime>;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    async createText(options: LayerTextCreateOptions): Promise<GroupRuntime>;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    async createText(...args: unknown[]): Promise<GroupRuntime> {
        const options: LayerTextCreateOptions =
            args.length === 1 && isLayerTextCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as LayerTextCreateOptions)
            : args.length === 2
            ? ({ text: args[0], position: args[1] } as LayerTextCreateOptions)
            : args.length === 3
            ? ({ text: args[0], position: args[1], unit: args[2] } as LayerTextCreateOptions)
            : args.length === 4
            ? ({ text: args[0], position: args[1], unit: args[2], style: args[3] } as LayerTextCreateOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), text: args[0], position: args[1], unit: args[2], style: args[3] } as LayerTextCreateOptions)
            : (() => {
                  throw new TypeError(`createText: unsupported arguments`);
              })();
        const handle = await this.api.createText({ layer: this.handle, ...options });
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * Synchronous variant of `createText`.
     *
     * @param text The text.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createTextSync(text: string): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * Synchronous variant of `createText`.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createTextSync(text: string, position: Vector2): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * Synchronous variant of `createText`.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createTextSync(text: string, position: Vector2, unit: TextUnit): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * Synchronous variant of `createText`.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createTextSync(text: string, position: Vector2, unit: TextUnit, style: TextStyle): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * Synchronous variant of `createText`.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     * @param style The style.
     * @param options The remaining options (`anchor`, `directory`).
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createTextSync(text: string, position: Vector2, unit: TextUnit, style: TextStyle, options?: Omit<LayerTextCreateOptions, 'text' | 'position' | 'unit' | 'style'>): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * Synchronous variant of `createText`.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createTextSync(options: LayerTextCreateOptions): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * Synchronous variant of `createText`.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createTextSync(...args: unknown[]): GroupRuntime {
        const options: LayerTextCreateOptions =
            args.length === 1 && isLayerTextCreateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ text: args[0] } as LayerTextCreateOptions)
            : args.length === 2
            ? ({ text: args[0], position: args[1] } as LayerTextCreateOptions)
            : args.length === 3
            ? ({ text: args[0], position: args[1], unit: args[2] } as LayerTextCreateOptions)
            : args.length === 4
            ? ({ text: args[0], position: args[1], unit: args[2], style: args[3] } as LayerTextCreateOptions)
            : args.length === 5
            ? ({ ...(args[4] as object | undefined), text: args[0], position: args[1], unit: args[2], style: args[3] } as LayerTextCreateOptions)
            : (() => {
                  throw new TypeError(`createText: unsupported arguments`);
              })();
        const handle = syncBridgeCall(this.configuration, 'Group.createText', LayerTextCreateRequestToJSON({ layer: this.handle, ...options }), LayerHandleFromJSON);
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Discard the group and its contents from the storyboard, returning the top-level layer count.
     *
     * @returns The remaining top-level layer count
     */
    async discard(): Promise<number> {
        return (await this.api.discard({ layer: this.handle })).layerCount;
    }

    /**
     * Discard the group and its contents from the storyboard, returning the top-level layer count.
     *
     * Synchronous variant of `discard`.
     *
     * @returns The remaining top-level layer count
     */
    discardSync(): number {
        return (syncBridgeCall(this.configuration, 'Group.discard', GroupRequestToJSON({ layer: this.handle }), GroupDiscardResultFromJSON)).layerCount;
    }

    /**
     * Exclude a direct child sprite of the group from output and report whether it existed.
     *
     * @param sprite The sprite handle.
     *
     * @returns Whether the sprite was discarded
     */
    async discardSprite(sprite: number): Promise<boolean> {
        return (await this.api.discardSprite({ layer: this.handle, sprite })).value;
    }

    /**
     * Exclude a direct child sprite of the group from output and report whether it existed.
     *
     * Synchronous variant of `discardSprite`.
     *
     * @param sprite The sprite handle.
     *
     * @returns Whether the sprite was discarded
     */
    discardSpriteSync(sprite: number): boolean {
        return (syncBridgeCall(this.configuration, 'Group.discardSprite', HandleRequestToJSON({ layer: this.handle, sprite }), BoolResultFromJSON)).value;
    }

    /**
     * Flush zero-duration sprites from the group and return the removed count.
     *
     * @returns The number of sprites removed
     */
    async flush(): Promise<number> {
        return (await this.api.flush({ layer: this.handle })).removed;
    }

    /**
     * Flush zero-duration sprites from the group and return the removed count.
     *
     * Synchronous variant of `flush`.
     *
     * @returns The number of sprites removed
     */
    flushSync(): number {
        return (syncBridgeCall(this.configuration, 'Group.flush', GroupRequestToJSON({ layer: this.handle }), GroupFlushResultFromJSON)).removed;
    }

    /**
     * Look up a animation on the group by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The animation handle
     */
    async getAnimation(index: number): Promise<Animation>;
    /**
     * Look up a animation on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The animation handle
     */
    async getAnimation(options: LayerObjectOptions): Promise<Animation>;
    /**
     * Look up a animation on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The animation handle
     */
    async getAnimation(...args: unknown[]): Promise<Animation> {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getAnimation: unsupported arguments`);
              })();
        const handle = await this.api.getAnimation({ layer: this.handle, ...options });
        return this.createAnimationClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Look up a animation on the group by index.
     *
     * Synchronous variant of `getAnimation`.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The animation handle
     */
    getAnimationSync(index: number): Animation;
    /**
     * Look up a animation on the group by index.
     *
     * Synchronous variant of `getAnimation`.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The animation handle
     */
    getAnimationSync(options: LayerObjectOptions): Animation;
    /**
     * Look up a animation on the group by index.
     *
     * Synchronous variant of `getAnimation`.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The animation handle
     */
    getAnimationSync(...args: unknown[]): Animation {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getAnimation: unsupported arguments`);
              })();
        const handle = syncBridgeCall(this.configuration, 'Group.getAnimation', LayerObjectRequestToJSON({ layer: this.handle, ...options }), HandleFromJSON);
        return this.createAnimationClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Look up a sample on the group by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The sample handle
     */
    async getSample(index: number): Promise<Sample>;
    /**
     * Look up a sample on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sample handle
     */
    async getSample(options: LayerObjectOptions): Promise<Sample>;
    /**
     * Look up a sample on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sample handle
     */
    async getSample(...args: unknown[]): Promise<Sample> {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getSample: unsupported arguments`);
              })();
        const handle = await this.api.getSample({ layer: this.handle, ...options });
        return this.createSampleClient(handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * Look up a sample on the group by index.
     *
     * Synchronous variant of `getSample`.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The sample handle
     */
    getSampleSync(index: number): Sample;
    /**
     * Look up a sample on the group by index.
     *
     * Synchronous variant of `getSample`.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sample handle
     */
    getSampleSync(options: LayerObjectOptions): Sample;
    /**
     * Look up a sample on the group by index.
     *
     * Synchronous variant of `getSample`.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sample handle
     */
    getSampleSync(...args: unknown[]): Sample {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getSample: unsupported arguments`);
              })();
        const handle = syncBridgeCall(this.configuration, 'Group.getSample', LayerObjectRequestToJSON({ layer: this.handle, ...options }), SampleHandleFromJSON);
        return this.createSampleClient(handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The sprite handle
     */
    async getSprite(index: number): Promise<Sprite>;
    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sprite handle
     */
    async getSprite(options: LayerObjectOptions): Promise<Sprite>;
    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sprite handle
     */
    async getSprite(...args: unknown[]): Promise<Sprite> {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getSprite: unsupported arguments`);
              })();
        const handle = await this.api.getSprite({ layer: this.handle, ...options });
        return this.createSpriteClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * Synchronous variant of `getSprite`.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The sprite handle
     */
    getSpriteSync(index: number): Sprite;
    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * Synchronous variant of `getSprite`.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sprite handle
     */
    getSpriteSync(options: LayerObjectOptions): Sprite;
    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * Synchronous variant of `getSprite`.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sprite handle
     */
    getSpriteSync(...args: unknown[]): Sprite {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getSprite: unsupported arguments`);
              })();
        const handle = syncBridgeCall(this.configuration, 'Group.getSprite', LayerObjectRequestToJSON({ layer: this.handle, ...options }), HandleFromJSON);
        return this.createSpriteClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param time The sample time in milliseconds.
     * @param size The group bitmap size in pixels.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    async inScreenBounds(time: number, size: Vector2): Promise<boolean>;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param time The sample time in milliseconds.
     * @param size The group bitmap size in pixels.
     * @param options The remaining options (`bounds`, `originOffset`).
     *
     * @returns Whether the group's bounds intersect the screen
     */
    async inScreenBounds(time: number, size: Vector2, options?: Omit<GroupBoundsOptions, 'time' | 'size'>): Promise<boolean>;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param options Check whether a group's sampled bounds intersect the screen.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    async inScreenBounds(options: GroupBoundsOptions): Promise<boolean>;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param options Check whether a group's sampled bounds intersect the screen.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    async inScreenBounds(...args: unknown[]): Promise<boolean> {
        const options: GroupBoundsOptions =
            args.length === 1 && isGroupBoundsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], size: args[1] } as GroupBoundsOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), time: args[0], size: args[1] } as GroupBoundsOptions)
            : (() => {
                  throw new TypeError(`inScreenBounds: unsupported arguments`);
              })();
        return (await this.api.inScreenBounds({ layer: this.handle, ...options })).value;
    }

    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param time The sample time in milliseconds.
     * @param size The group bitmap size in pixels.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    inScreenBoundsSync(time: number, size: Vector2): boolean;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param time The sample time in milliseconds.
     * @param size The group bitmap size in pixels.
     * @param options The remaining options (`bounds`, `originOffset`).
     *
     * @returns Whether the group's bounds intersect the screen
     */
    inScreenBoundsSync(time: number, size: Vector2, options?: Omit<GroupBoundsOptions, 'time' | 'size'>): boolean;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param options Check whether a group's sampled bounds intersect the screen.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    inScreenBoundsSync(options: GroupBoundsOptions): boolean;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param options Check whether a group's sampled bounds intersect the screen.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    inScreenBoundsSync(...args: unknown[]): boolean {
        const options: GroupBoundsOptions =
            args.length === 1 && isGroupBoundsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], size: args[1] } as GroupBoundsOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), time: args[0], size: args[1] } as GroupBoundsOptions)
            : (() => {
                  throw new TypeError(`inScreenBounds: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Group.inScreenBounds', GroupBoundsRequestToJSON({ layer: this.handle, ...options }), BoolResultFromJSON)).value;
    }

    /**
     * Return the group's recorded depth indexes with their lowest and highest bounds.
     *
     * @returns The group's indexes and bounds
     */
    async indexes(): Promise<GroupIndexesResult> {
        return this.api.indexes({ layer: this.handle });
    }

    /**
     * Return the group's recorded depth indexes with their lowest and highest bounds.
     *
     * Synchronous variant of `indexes`.
     *
     * @returns The group's indexes and bounds
     */
    indexesSync(): GroupIndexesResult {
        return syncBridgeCall(this.configuration, 'Group.indexes', GroupRequestToJSON({ layer: this.handle }), GroupIndexesResultFromJSON);
    }

    /**
     * Return whether any group transform command is active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Whether a group command is active
     */
    async isActive(time: number): Promise<boolean>;
    /**
     * Return whether any group transform command is active at the requested time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns Whether a group command is active
     */
    async isActive(options: GroupTimeOptions): Promise<boolean>;
    /**
     * Return whether any group transform command is active at the requested time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns Whether a group command is active
     */
    async isActive(...args: unknown[]): Promise<boolean> {
        const options: GroupTimeOptions =
            args.length === 1 && isGroupTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as GroupTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return (await this.api.isActive({ layer: this.handle, ...options })).value;
    }

    /**
     * Return whether any group transform command is active at the requested time.
     *
     * Synchronous variant of `isActive`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Whether a group command is active
     */
    isActiveSync(time: number): boolean;
    /**
     * Return whether any group transform command is active at the requested time.
     *
     * Synchronous variant of `isActive`.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns Whether a group command is active
     */
    isActiveSync(options: GroupTimeOptions): boolean;
    /**
     * Return whether any group transform command is active at the requested time.
     *
     * Synchronous variant of `isActive`.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns Whether a group command is active
     */
    isActiveSync(...args: unknown[]): boolean {
        const options: GroupTimeOptions =
            args.length === 1 && isGroupTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as GroupTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Group.isActive', GroupTimeRequestToJSON({ layer: this.handle, ...options }), BoolResultFromJSON)).value;
    }

    /**
     * Move the group first among its siblings so it draws below them.
     *
     * @returns The group was moved to draw below its siblings
     */
    async moveToBottom(): Promise<void> {
        await this.api.moveToBottom({ layer: this.handle });
    }

    /**
     * Move the group first among its siblings so it draws below them.
     *
     * Synchronous variant of `moveToBottom`.
     *
     * @returns The group was moved to draw below its siblings
     */
    moveToBottomSync(): void {
        syncBridgeCall(this.configuration, 'Group.moveToBottom', GroupRequestToJSON({ layer: this.handle }), OkResultFromJSON);
    }

    /**
     * Move the group last among its siblings so it draws above them.
     *
     * @returns The group was moved to draw above its siblings
     */
    async moveToTop(): Promise<void> {
        await this.api.moveToTop({ layer: this.handle });
    }

    /**
     * Move the group last among its siblings so it draws above them.
     *
     * Synchronous variant of `moveToTop`.
     *
     * @returns The group was moved to draw above its siblings
     */
    moveToTopSync(): void {
        syncBridgeCall(this.configuration, 'Group.moveToTop', GroupRequestToJSON({ layer: this.handle }), OkResultFromJSON);
    }

    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * @param value Whether children are emitted in reverse order.
     *
     * @returns The group reverse-depth flag was updated
     */
    async reverseDepth(value: boolean): Promise<void>;
    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The group reverse-depth flag was updated
     */
    async reverseDepth(options: GroupReverseDepthOptions): Promise<void>;
    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The group reverse-depth flag was updated
     */
    async reverseDepth(...args: unknown[]): Promise<void> {
        const options: GroupReverseDepthOptions =
            args.length === 1 && isGroupReverseDepthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as GroupReverseDepthOptions)
            : (() => {
                  throw new TypeError(`reverseDepth: unsupported arguments`);
              })();
        await this.api.reverseDepth({ layer: this.handle, ...options });
    }

    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * Synchronous variant of `reverseDepth`.
     *
     * @param value Whether children are emitted in reverse order.
     *
     * @returns The group reverse-depth flag was updated
     */
    reverseDepthSync(value: boolean): void;
    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * Synchronous variant of `reverseDepth`.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The group reverse-depth flag was updated
     */
    reverseDepthSync(options: GroupReverseDepthOptions): void;
    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * Synchronous variant of `reverseDepth`.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The group reverse-depth flag was updated
     */
    reverseDepthSync(...args: unknown[]): void {
        const options: GroupReverseDepthOptions =
            args.length === 1 && isGroupReverseDepthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as GroupReverseDepthOptions)
            : (() => {
                  throw new TypeError(`reverseDepth: unsupported arguments`);
              })();
        syncBridgeCall(this.configuration, 'Group.reverseDepth', GroupReverseDepthRequestToJSON({ layer: this.handle, ...options }), OkResultFromJSON);
    }

    /**
     * Return the sound samples directly attached to this group.
     *
     * @returns The group's sound samples
     */
    async samples(): Promise<SamplesResult> {
        return this.api.samples({ layer: this.handle });
    }

    /**
     * Return the sound samples directly attached to this group.
     *
     * Synchronous variant of `samples`.
     *
     * @returns The group's sound samples
     */
    samplesSync(): SamplesResult {
        return syncBridgeCall(this.configuration, 'Group.samples', GroupRequestToJSON({ layer: this.handle }), SamplesResultFromJSON);
    }

    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @returns The updated group state
     */
    async setInitialState(): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param options The remaining options (`anchor`, `color`, `flipH`, `flipV`, `opacity`, `position`, `rotation`, `scale`).
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null, options?: Omit<GroupInitialStateOptions, 'additive'>): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param options Update a group's initial transform state.
     *
     * @returns The updated group state
     */
    async setInitialState(options: GroupInitialStateOptions): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param options Update a group's initial transform state.
     *
     * @returns The updated group state
     */
    async setInitialState(...args: unknown[]): Promise<SpriteState> {
        const options: GroupInitialStateOptions =
            args.length === 1 && isGroupInitialStateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GroupInitialStateOptions)
            : args.length === 1
            ? ({ additive: args[0] } as GroupInitialStateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), additive: args[0] } as GroupInitialStateOptions)
            : (() => {
                  throw new TypeError(`setInitialState: unsupported arguments`);
              })();
        return this.api.setInitialState({ layer: this.handle, ...options });
    }

    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * Synchronous variant of `setInitialState`.
     *
     * @returns The updated group state
     */
    setInitialStateSync(): SpriteState;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * Synchronous variant of `setInitialState`.
     *
     * @param additive The new initial additive flag.
     *
     * @returns The updated group state
     */
    setInitialStateSync(additive: boolean | null): SpriteState;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * Synchronous variant of `setInitialState`.
     *
     * @param additive The new initial additive flag.
     * @param options The remaining options (`anchor`, `color`, `flipH`, `flipV`, `opacity`, `position`, `rotation`, `scale`).
     *
     * @returns The updated group state
     */
    setInitialStateSync(additive: boolean | null, options?: Omit<GroupInitialStateOptions, 'additive'>): SpriteState;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * Synchronous variant of `setInitialState`.
     *
     * @param options Update a group's initial transform state.
     *
     * @returns The updated group state
     */
    setInitialStateSync(options: GroupInitialStateOptions): SpriteState;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * Synchronous variant of `setInitialState`.
     *
     * @param options Update a group's initial transform state.
     *
     * @returns The updated group state
     */
    setInitialStateSync(...args: unknown[]): SpriteState {
        const options: GroupInitialStateOptions =
            args.length === 1 && isGroupInitialStateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as GroupInitialStateOptions)
            : args.length === 1
            ? ({ additive: args[0] } as GroupInitialStateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), additive: args[0] } as GroupInitialStateOptions)
            : (() => {
                  throw new TypeError(`setInitialState: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Group.setInitialState', GroupInitialStateRequestToJSON({ layer: this.handle, ...options }), SpriteStateFromJSON);
    }

    /**
     * Return the sprites directly attached to this group.
     *
     * @returns The group's sprites
     */
    async sprites(): Promise<SpritesResult> {
        return this.api.sprites({ layer: this.handle });
    }

    /**
     * Return the sprites directly attached to this group.
     *
     * Synchronous variant of `sprites`.
     *
     * @returns The group's sprites
     */
    spritesSync(): SpritesResult {
        return syncBridgeCall(this.configuration, 'Group.sprites', GroupRequestToJSON({ layer: this.handle }), SpritesResultFromJSON);
    }

    /**
     * Sample the group's transform state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled group state
     */
    async stateAt(time: number): Promise<SpriteState>;
    /**
     * Sample the group's transform state at a time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns The sampled group state
     */
    async stateAt(options: GroupTimeOptions): Promise<SpriteState>;
    /**
     * Sample the group's transform state at a time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns The sampled group state
     */
    async stateAt(...args: unknown[]): Promise<SpriteState> {
        const options: GroupTimeOptions =
            args.length === 1 && isGroupTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as GroupTimeOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return this.api.stateAt({ layer: this.handle, ...options });
    }

    /**
     * Sample the group's transform state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled group state
     */
    stateAtSync(time: number): SpriteState;
    /**
     * Sample the group's transform state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns The sampled group state
     */
    stateAtSync(options: GroupTimeOptions): SpriteState;
    /**
     * Sample the group's transform state at a time.
     *
     * Synchronous variant of `stateAt`.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns The sampled group state
     */
    stateAtSync(...args: unknown[]): SpriteState {
        const options: GroupTimeOptions =
            args.length === 1 && isGroupTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as GroupTimeOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Group.stateAt', GroupTimeRequestToJSON({ layer: this.handle, ...options }), SpriteStateFromJSON);
    }

    /**
     * Return the group's transform command time span.
     *
     * @returns The group's transform time span
     */
    async timeRange(): Promise<TimeRangeResult> {
        return this.api.timeRange({ layer: this.handle });
    }

    /**
     * Return the group's transform command time span.
     *
     * Synchronous variant of `timeRange`.
     *
     * @returns The group's transform time span
     */
    timeRangeSync(): TimeRangeResult {
        return syncBridgeCall(this.configuration, 'Group.timeRange', GroupRequestToJSON({ layer: this.handle }), TimeRangeResultFromJSON);
    }

    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    async moveX(easing: CommandEasing, startTime: number, endTime: number, startX: number, endX: number): Promise<void>;
    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    async moveX(startTime: number, endTime: number, startX: number, endX: number): Promise<void>;
    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    async moveX(time: number, x: number): Promise<void>;
    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    async moveX(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'moveX', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: 'moveX', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: 'moveX', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    async moveY(easing: CommandEasing, startTime: number, endTime: number, startY: number, endY: number): Promise<void>;
    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    async moveY(startTime: number, endTime: number, startY: number, endY: number): Promise<void>;
    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    async moveY(time: number, y: number): Promise<void>;
    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    async moveY(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'moveY', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: 'moveY', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: 'moveY', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scale(easing: CommandEasing, startTime: number, endTime: number, startScale: number, endScale: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scale(startTime: number, endTime: number, startScale: number, endScale: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scale(time: number, scale: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scale(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleX(easing: CommandEasing, startTime: number, endTime: number, startScaleX: number, endScaleX: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleX(startTime: number, endTime: number, startScaleX: number, endScaleX: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleX(time: number, scaleX: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleX(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleY(easing: CommandEasing, startTime: number, endTime: number, startScaleY: number, endScaleY: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleY(startTime: number, endTime: number, startScaleY: number, endScaleY: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleY(time: number, scaleY: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleY(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotate(easing: CommandEasing, startTime: number, endTime: number, startRotation: number, endRotation: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotate(startTime: number, endTime: number, startRotation: number, endRotation: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotate(time: number, rotation: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotate(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateX(easing: CommandEasing, startTime: number, endTime: number, startRotationX: number, endRotationX: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateX(startTime: number, endTime: number, startRotationX: number, endRotationX: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateX(time: number, rotationX: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateX(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateY(easing: CommandEasing, startTime: number, endTime: number, startRotationY: number, endRotationY: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateY(startTime: number, endTime: number, startRotationY: number, endRotationY: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateY(time: number, rotationY: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateY(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `fade` command with scalar start/end values.
     */
    async fade(easing: CommandEasing, startTime: number, endTime: number, startFade: number, endFade: number): Promise<void>;
    /**
     * Adds a `fade` command with scalar start/end values.
     */
    async fade(startTime: number, endTime: number, startFade: number, endFade: number): Promise<void>;
    /**
     * Adds a `fade` command with scalar start/end values.
     */
    async fade(time: number, fade: number): Promise<void>;
    /**
     * Adds a `fade` command with scalar start/end values.
     */
    async fade(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'fade', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            await this.command({ kind: 'fade', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            await this.command({ kind: 'fade', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `move` command with vector start/end values.
     */
    async move(easing: CommandEasing, startTime: number, endTime: number, startPosition: { x: number; y: number }, endPosition: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `move` command with vector start/end values.
     */
    async move(startTime: number, endTime: number, startPosition: { x: number; y: number }, endPosition: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `move` command with vector start/end values.
     */
    async move(time: number, position: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `move` command with vector start/end values.
     */
    async move(a: CommandEasing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'move', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as { x: number; y: number } }, end: { kind: 'vector2', value: e as { x: number; y: number } } });
        } else if (e !== undefined) {
            await this.command({ kind: 'move', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as { x: number; y: number } }, end: { kind: 'vector2', value: d as { x: number; y: number } } });
        } else {
            await this.command({ kind: 'move', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as { x: number; y: number } }, end: { kind: 'vector2', value: b as { x: number; y: number } } });
        }
    }

    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    async scaleVec(easing: CommandEasing, startTime: number, endTime: number, startScale: { x: number; y: number }, endScale: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    async scaleVec(startTime: number, endTime: number, startScale: { x: number; y: number }, endScale: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    async scaleVec(time: number, scale: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    async scaleVec(a: CommandEasing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'scaleVec', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as { x: number; y: number } }, end: { kind: 'vector2', value: e as { x: number; y: number } } });
        } else if (e !== undefined) {
            await this.command({ kind: 'scaleVec', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as { x: number; y: number } }, end: { kind: 'vector2', value: d as { x: number; y: number } } });
        } else {
            await this.command({ kind: 'scaleVec', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as { x: number; y: number } }, end: { kind: 'vector2', value: b as { x: number; y: number } } });
        }
    }

    /**
     * Adds a `anchor` command on the X axis.
     */
    async anchorX(easing: CommandEasing, startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): Promise<void>;
    /**
     * Adds a `anchor` command on the X axis.
     */
    async anchorX(startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): Promise<void>;
    /**
     * Adds a `anchor` command on the X axis.
     */
    async anchorX(time: number, anchorX: number): Promise<void>;
    /**
     * Adds a `anchor` command on the X axis.
     */
    async anchorX(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        const point = (v: number) => ({ x: v, y: 0 });
        if (isCommandEasing(a)) {
            await this.command({ kind: 'anchor', easing: normalizeCommandEasing(a), startTime: b, endTime: c ?? b, start: { kind: 'vector2', value: point(d as number) }, end: { kind: 'vector2', value: point(e as number) } });
        } else if (e !== undefined) {
            await this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'vector2', value: point(c as number) }, end: { kind: 'vector2', value: point(d as number) } });
        } else {
            await this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: point(b as number) }, end: { kind: 'vector2', value: point(b as number) } });
        }
    }

    /**
     * Adds a `anchor` command on the Y axis.
     */
    async anchorY(easing: CommandEasing, startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): Promise<void>;
    /**
     * Adds a `anchor` command on the Y axis.
     */
    async anchorY(startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): Promise<void>;
    /**
     * Adds a `anchor` command on the Y axis.
     */
    async anchorY(time: number, anchorY: number): Promise<void>;
    /**
     * Adds a `anchor` command on the Y axis.
     */
    async anchorY(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        const point = (v: number) => ({ x: 0, y: v });
        if (isCommandEasing(a)) {
            await this.command({ kind: 'anchor', easing: normalizeCommandEasing(a), startTime: b, endTime: c ?? b, start: { kind: 'vector2', value: point(d as number) }, end: { kind: 'vector2', value: point(e as number) } });
        } else if (e !== undefined) {
            await this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'vector2', value: point(c as number) }, end: { kind: 'vector2', value: point(d as number) } });
        } else {
            await this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: point(b as number) }, end: { kind: 'vector2', value: point(b as number) } });
        }
    }

    /**
     * Adds a `anchor` command with vector start/end values.
     */
    async anchor(easing: CommandEasing, startTime: number, endTime: number, startAnchor: { x: number; y: number }, endAnchor: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `anchor` command with vector start/end values.
     */
    async anchor(startTime: number, endTime: number, startAnchor: { x: number; y: number }, endAnchor: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `anchor` command with vector start/end values.
     */
    async anchor(time: number, anchor: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `anchor` command with vector start/end values.
     */
    async anchor(a: CommandEasing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'anchor', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as { x: number; y: number } }, end: { kind: 'vector2', value: e as { x: number; y: number } } });
        } else if (e !== undefined) {
            await this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as { x: number; y: number } }, end: { kind: 'vector2', value: d as { x: number; y: number } } });
        } else {
            await this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as { x: number; y: number } }, end: { kind: 'vector2', value: b as { x: number; y: number } } });
        }
    }

    /**
     * Adds a `color` command with color start/end values.
     */
    async color(easing: CommandEasing, startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `color` command with color start/end values.
     */
    async color(startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `color` command with color start/end values.
     */
    async color(time: number, color: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `color` command with color start/end values.
     */
    async color(a: CommandEasing | number, b: number | { r: number; g: number; b: number; a: number }, c?: number | { r: number; g: number; b: number; a: number }, d?: { r: number; g: number; b: number; a: number }, e?: { r: number; g: number; b: number; a: number }): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'color', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: e as { r: number; g: number; b: number; a: number } } });
        } else if (e !== undefined) {
            await this.command({ kind: 'color', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'color', value: c as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } } });
        } else {
            await this.command({ kind: 'color', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } } });
        }
    }

    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    async colorHsb(easing: CommandEasing, startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    async colorHsb(startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    async colorHsb(time: number, color: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    async colorHsb(a: CommandEasing | number, b: number | { r: number; g: number; b: number; a: number }, c?: number | { r: number; g: number; b: number; a: number }, d?: { r: number; g: number; b: number; a: number }, e?: { r: number; g: number; b: number; a: number }): Promise<void> {
        if (isCommandEasing(a)) {
            await this.command({ kind: 'colorHsb', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: e as { r: number; g: number; b: number; a: number } } });
        } else if (e !== undefined) {
            await this.command({ kind: 'colorHsb', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'color', value: c as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } } });
        } else {
            await this.command({ kind: 'colorHsb', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } } });
        }
    }

    /**
     * Adds a `Additive` parameter command.
     */
    async additive(startTime: number, endTime: number): Promise<void>;
    /**
     * Adds a `Additive` parameter command.
     */
    async additive(time: number): Promise<void>;
    /**
     * Adds a `Additive` parameter command.
     */
    async additive(a: number, b?: number): Promise<void> {
        await this.command({
            kind: 'parameter',
            parameter: 'Additive' as ParameterType,
            easing: 'None' as CommandEasing,
            startTime: a,
            endTime: b ?? a,
            start: { kind: 'scalar', value: 1 },
            end: { kind: 'scalar', value: 1 },
        });
    }

    /**
     * Adds a `FlipHorizontal` parameter command.
     */
    async flipH(startTime: number, endTime: number): Promise<void>;
    /**
     * Adds a `FlipHorizontal` parameter command.
     */
    async flipH(time: number): Promise<void>;
    /**
     * Adds a `FlipHorizontal` parameter command.
     */
    async flipH(a: number, b?: number): Promise<void> {
        await this.command({
            kind: 'parameter',
            parameter: 'FlipHorizontal' as ParameterType,
            easing: 'None' as CommandEasing,
            startTime: a,
            endTime: b ?? a,
            start: { kind: 'scalar', value: 1 },
            end: { kind: 'scalar', value: 1 },
        });
    }

    /**
     * Adds a `FlipVertical` parameter command.
     */
    async flipV(startTime: number, endTime: number): Promise<void>;
    /**
     * Adds a `FlipVertical` parameter command.
     */
    async flipV(time: number): Promise<void>;
    /**
     * Adds a `FlipVertical` parameter command.
     */
    async flipV(a: number, b?: number): Promise<void> {
        await this.command({
            kind: 'parameter',
            parameter: 'FlipVertical' as ParameterType,
            easing: 'None' as CommandEasing,
            startTime: a,
            endTime: b ?? a,
            start: { kind: 'scalar', value: 1 },
            end: { kind: 'scalar', value: 1 },
        });
    }

    /**
     * Adds a parameter command with an explicit parameter kind.
     */
    async parameter(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType): Promise<void> {
        await this.command({ kind: 'parameter', parameter, startTime, endTime, easing, start: { kind: 'scalar', value: 1 }, end: { kind: 'scalar', value: 1 } });
    }

    /**
     * The group X position at `time`.
     */
    async positionXAt(time: number): Promise<number> {
        return (await this.stateAt(time)).position.x;
    }

    /**
     * The group Y position at `time`.
     */
    async positionYAt(time: number): Promise<number> {
        return (await this.stateAt(time)).position.y;
    }

    /**
     * The group X scale at `time`.
     */
    async scaleXAt(time: number): Promise<number> {
        return (await this.stateAt(time)).scale.x;
    }

    /**
     * The group Y scale at `time`.
     */
    async scaleYAt(time: number): Promise<number> {
        return (await this.stateAt(time)).scale.y;
    }

    /**
     * The group rotation at `time` in radians.
     */
    async rotationXAt(time: number): Promise<number> {
        return (await this.stateAt(time)).rotation;
    }

    /**
     * The group rotation at `time` in radians.
     */
    async rotationYAt(time: number): Promise<number> {
        return (await this.stateAt(time)).rotation;
    }

    /**
     * The group X anchor offset at `time`.
     */
    async anchorXAt(time: number): Promise<number> {
        return (await this.stateAt(time)).anchor.x;
    }

    /**
     * The group Y anchor offset at `time`.
     */
    async anchorYAt(time: number): Promise<number> {
        return (await this.stateAt(time)).anchor.y;
    }

    /**
     * The group position at `time`.
     */
    async positionAt(time: number): Promise<{ x: number; y: number }> {
        return (await this.stateAt(time)).position;
    }

    /**
     * The group scale at `time`.
     */
    async scaleAt(time: number): Promise<{ x: number; y: number }> {
        return (await this.stateAt(time)).scale;
    }

    /**
     * The group rotation at `time` in radians.
     */
    async rotationAt(time: number): Promise<number> {
        return (await this.stateAt(time)).rotation;
    }

    /**
     * The group opacity at `time`.
     */
    async opacityAt(time: number): Promise<number> {
        return (await this.stateAt(time)).opacity;
    }

    /**
     * The group color at `time`.
     */
    async colorAt(time: number): Promise<{ r: number; g: number; b: number; a: number }> {
        return (await this.stateAt(time)).color;
    }

    /**
     * Whether the group is additive at `time`.
     */
    async additiveAt(time: number): Promise<boolean> {
        return (await this.stateAt(time)).additive;
    }

    /**
     * Whether the group is horizontally flipped at `time`.
     */
    async flipHAt(time: number): Promise<boolean> {
        return (await this.stateAt(time)).flipH;
    }

    /**
     * Whether the group is vertically flipped at `time`.
     */
    async flipVAt(time: number): Promise<boolean> {
        return (await this.stateAt(time)).flipV;
    }

    /**
     * The group origin anchor offset at `time`.
     */
    async anchorAt(time: number): Promise<{ x: number; y: number }> {
        return (await this.stateAt(time)).anchor;
    }

    /**
     * Sets the group origin anchor offset from time zero.
     */
    async setAnchor(anchor: { x: number; y: number }): Promise<void> {
        await this.anchor(0, anchor);
    }

    /**
     * Adds a `moveX` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    moveXSync(easing: CommandEasing, startTime: number, endTime: number, startX: number, endX: number): void;
    /**
     * Adds a `moveX` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    moveXSync(startTime: number, endTime: number, startX: number, endX: number): void;
    /**
     * Adds a `moveX` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    moveXSync(time: number, x: number): void;
    /**
     * Adds a `moveX` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    moveXSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'moveX', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'moveX', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.commandSync({ kind: 'moveX', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `moveY` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    moveYSync(easing: CommandEasing, startTime: number, endTime: number, startY: number, endY: number): void;
    /**
     * Adds a `moveY` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    moveYSync(startTime: number, endTime: number, startY: number, endY: number): void;
    /**
     * Adds a `moveY` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    moveYSync(time: number, y: number): void;
    /**
     * Adds a `moveY` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    moveYSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'moveY', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'moveY', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.commandSync({ kind: 'moveY', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleSync(easing: CommandEasing, startTime: number, endTime: number, startScale: number, endScale: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleSync(startTime: number, endTime: number, startScale: number, endScale: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleSync(time: number, scale: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.commandSync({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleXSync(easing: CommandEasing, startTime: number, endTime: number, startScaleX: number, endScaleX: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleXSync(startTime: number, endTime: number, startScaleX: number, endScaleX: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleXSync(time: number, scaleX: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleXSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.commandSync({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleYSync(easing: CommandEasing, startTime: number, endTime: number, startScaleY: number, endScaleY: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleYSync(startTime: number, endTime: number, startScaleY: number, endScaleY: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleYSync(time: number, scaleY: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    scaleYSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.commandSync({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateSync(easing: CommandEasing, startTime: number, endTime: number, startRotation: number, endRotation: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateSync(startTime: number, endTime: number, startRotation: number, endRotation: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateSync(time: number, rotation: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.commandSync({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateXSync(easing: CommandEasing, startTime: number, endTime: number, startRotationX: number, endRotationX: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateXSync(startTime: number, endTime: number, startRotationX: number, endRotationX: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateXSync(time: number, rotationX: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateXSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.commandSync({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateYSync(easing: CommandEasing, startTime: number, endTime: number, startRotationY: number, endRotationY: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateYSync(startTime: number, endTime: number, startRotationY: number, endRotationY: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateYSync(time: number, rotationY: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    rotateYSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.commandSync({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `fade` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    fadeSync(easing: CommandEasing, startTime: number, endTime: number, startFade: number, endFade: number): void;
    /**
     * Adds a `fade` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    fadeSync(startTime: number, endTime: number, startFade: number, endFade: number): void;
    /**
     * Adds a `fade` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    fadeSync(time: number, fade: number): void;
    /**
     * Adds a `fade` command with scalar start/end values.
     *
     * Synchronous variant.
     */
    fadeSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'fade', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'fade', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.commandSync({ kind: 'fade', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `move` command with vector start/end values.
     *
     * Synchronous variant.
     */
    moveSync(easing: CommandEasing, startTime: number, endTime: number, startPosition: { x: number; y: number }, endPosition: { x: number; y: number }): void;
    /**
     * Adds a `move` command with vector start/end values.
     *
     * Synchronous variant.
     */
    moveSync(startTime: number, endTime: number, startPosition: { x: number; y: number }, endPosition: { x: number; y: number }): void;
    /**
     * Adds a `move` command with vector start/end values.
     *
     * Synchronous variant.
     */
    moveSync(time: number, position: { x: number; y: number }): void;
    /**
     * Adds a `move` command with vector start/end values.
     *
     * Synchronous variant.
     */
    moveSync(a: CommandEasing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'move', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as { x: number; y: number } }, end: { kind: 'vector2', value: e as { x: number; y: number } } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'move', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as { x: number; y: number } }, end: { kind: 'vector2', value: d as { x: number; y: number } } });
        } else {
            this.commandSync({ kind: 'move', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as { x: number; y: number } }, end: { kind: 'vector2', value: b as { x: number; y: number } } });
        }
    }

    /**
     * Adds a `scaleVec` command with vector start/end values.
     *
     * Synchronous variant.
     */
    scaleVecSync(easing: CommandEasing, startTime: number, endTime: number, startScale: { x: number; y: number }, endScale: { x: number; y: number }): void;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     *
     * Synchronous variant.
     */
    scaleVecSync(startTime: number, endTime: number, startScale: { x: number; y: number }, endScale: { x: number; y: number }): void;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     *
     * Synchronous variant.
     */
    scaleVecSync(time: number, scale: { x: number; y: number }): void;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     *
     * Synchronous variant.
     */
    scaleVecSync(a: CommandEasing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'scaleVec', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as { x: number; y: number } }, end: { kind: 'vector2', value: e as { x: number; y: number } } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'scaleVec', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as { x: number; y: number } }, end: { kind: 'vector2', value: d as { x: number; y: number } } });
        } else {
            this.commandSync({ kind: 'scaleVec', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as { x: number; y: number } }, end: { kind: 'vector2', value: b as { x: number; y: number } } });
        }
    }

    /**
     * Adds a `anchor` command on the X axis.
     *
     * Synchronous variant.
     */
    anchorXSync(easing: CommandEasing, startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): void;
    /**
     * Adds a `anchor` command on the X axis.
     *
     * Synchronous variant.
     */
    anchorXSync(startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): void;
    /**
     * Adds a `anchor` command on the X axis.
     *
     * Synchronous variant.
     */
    anchorXSync(time: number, anchorX: number): void;
    /**
     * Adds a `anchor` command on the X axis.
     *
     * Synchronous variant.
     */
    anchorXSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        const point = (v: number) => ({ x: v, y: 0 });
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'anchor', easing: normalizeCommandEasing(a), startTime: b, endTime: c ?? b, start: { kind: 'vector2', value: point(d as number) }, end: { kind: 'vector2', value: point(e as number) } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'vector2', value: point(c as number) }, end: { kind: 'vector2', value: point(d as number) } });
        } else {
            this.commandSync({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: point(b as number) }, end: { kind: 'vector2', value: point(b as number) } });
        }
    }

    /**
     * Adds a `anchor` command on the Y axis.
     *
     * Synchronous variant.
     */
    anchorYSync(easing: CommandEasing, startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): void;
    /**
     * Adds a `anchor` command on the Y axis.
     *
     * Synchronous variant.
     */
    anchorYSync(startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): void;
    /**
     * Adds a `anchor` command on the Y axis.
     *
     * Synchronous variant.
     */
    anchorYSync(time: number, anchorY: number): void;
    /**
     * Adds a `anchor` command on the Y axis.
     *
     * Synchronous variant.
     */
    anchorYSync(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        const point = (v: number) => ({ x: 0, y: v });
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'anchor', easing: normalizeCommandEasing(a), startTime: b, endTime: c ?? b, start: { kind: 'vector2', value: point(d as number) }, end: { kind: 'vector2', value: point(e as number) } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'vector2', value: point(c as number) }, end: { kind: 'vector2', value: point(d as number) } });
        } else {
            this.commandSync({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: point(b as number) }, end: { kind: 'vector2', value: point(b as number) } });
        }
    }

    /**
     * Adds a `anchor` command with vector start/end values.
     *
     * Synchronous variant.
     */
    anchorSync(easing: CommandEasing, startTime: number, endTime: number, startAnchor: { x: number; y: number }, endAnchor: { x: number; y: number }): void;
    /**
     * Adds a `anchor` command with vector start/end values.
     *
     * Synchronous variant.
     */
    anchorSync(startTime: number, endTime: number, startAnchor: { x: number; y: number }, endAnchor: { x: number; y: number }): void;
    /**
     * Adds a `anchor` command with vector start/end values.
     *
     * Synchronous variant.
     */
    anchorSync(time: number, anchor: { x: number; y: number }): void;
    /**
     * Adds a `anchor` command with vector start/end values.
     *
     * Synchronous variant.
     */
    anchorSync(a: CommandEasing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'anchor', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as { x: number; y: number } }, end: { kind: 'vector2', value: e as { x: number; y: number } } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as { x: number; y: number } }, end: { kind: 'vector2', value: d as { x: number; y: number } } });
        } else {
            this.commandSync({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as { x: number; y: number } }, end: { kind: 'vector2', value: b as { x: number; y: number } } });
        }
    }

    /**
     * Adds a `color` command with color start/end values.
     *
     * Synchronous variant.
     */
    colorSync(easing: CommandEasing, startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `color` command with color start/end values.
     *
     * Synchronous variant.
     */
    colorSync(startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `color` command with color start/end values.
     *
     * Synchronous variant.
     */
    colorSync(time: number, color: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `color` command with color start/end values.
     *
     * Synchronous variant.
     */
    colorSync(a: CommandEasing | number, b: number | { r: number; g: number; b: number; a: number }, c?: number | { r: number; g: number; b: number; a: number }, d?: { r: number; g: number; b: number; a: number }, e?: { r: number; g: number; b: number; a: number }): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'color', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: e as { r: number; g: number; b: number; a: number } } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'color', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'color', value: c as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } } });
        } else {
            this.commandSync({ kind: 'color', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } } });
        }
    }

    /**
     * Adds a `colorHsb` command with color start/end values.
     *
     * Synchronous variant.
     */
    colorHsbSync(easing: CommandEasing, startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `colorHsb` command with color start/end values.
     *
     * Synchronous variant.
     */
    colorHsbSync(startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `colorHsb` command with color start/end values.
     *
     * Synchronous variant.
     */
    colorHsbSync(time: number, color: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `colorHsb` command with color start/end values.
     *
     * Synchronous variant.
     */
    colorHsbSync(a: CommandEasing | number, b: number | { r: number; g: number; b: number; a: number }, c?: number | { r: number; g: number; b: number; a: number }, d?: { r: number; g: number; b: number; a: number }, e?: { r: number; g: number; b: number; a: number }): void {
        if (isCommandEasing(a)) {
            this.commandSync({ kind: 'colorHsb', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: e as { r: number; g: number; b: number; a: number } } });
        } else if (e !== undefined) {
            this.commandSync({ kind: 'colorHsb', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'color', value: c as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } } });
        } else {
            this.commandSync({ kind: 'colorHsb', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } } });
        }
    }

    /**
     * Adds a `Additive` parameter command.
     *
     * Synchronous variant.
     */
    additiveSync(startTime: number, endTime: number): void;
    /**
     * Adds a `Additive` parameter command.
     *
     * Synchronous variant.
     */
    additiveSync(time: number): void;
    /**
     * Adds a `Additive` parameter command.
     *
     * Synchronous variant.
     */
    additiveSync(a: number, b?: number): void {
        this.commandSync({
            kind: 'parameter',
            parameter: 'Additive' as ParameterType,
            easing: 'None' as CommandEasing,
            startTime: a,
            endTime: b ?? a,
            start: { kind: 'scalar', value: 1 },
            end: { kind: 'scalar', value: 1 },
        });
    }

    /**
     * Adds a `FlipHorizontal` parameter command.
     *
     * Synchronous variant.
     */
    flipHSync(startTime: number, endTime: number): void;
    /**
     * Adds a `FlipHorizontal` parameter command.
     *
     * Synchronous variant.
     */
    flipHSync(time: number): void;
    /**
     * Adds a `FlipHorizontal` parameter command.
     *
     * Synchronous variant.
     */
    flipHSync(a: number, b?: number): void {
        this.commandSync({
            kind: 'parameter',
            parameter: 'FlipHorizontal' as ParameterType,
            easing: 'None' as CommandEasing,
            startTime: a,
            endTime: b ?? a,
            start: { kind: 'scalar', value: 1 },
            end: { kind: 'scalar', value: 1 },
        });
    }

    /**
     * Adds a `FlipVertical` parameter command.
     *
     * Synchronous variant.
     */
    flipVSync(startTime: number, endTime: number): void;
    /**
     * Adds a `FlipVertical` parameter command.
     *
     * Synchronous variant.
     */
    flipVSync(time: number): void;
    /**
     * Adds a `FlipVertical` parameter command.
     *
     * Synchronous variant.
     */
    flipVSync(a: number, b?: number): void {
        this.commandSync({
            kind: 'parameter',
            parameter: 'FlipVertical' as ParameterType,
            easing: 'None' as CommandEasing,
            startTime: a,
            endTime: b ?? a,
            start: { kind: 'scalar', value: 1 },
            end: { kind: 'scalar', value: 1 },
        });
    }

    /**
     * Adds a parameter command with an explicit parameter kind.
     *
     * Synchronous variant.
     */
    parameterSync(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType): void {
        this.commandSync({ kind: 'parameter', parameter, startTime, endTime, easing, start: { kind: 'scalar', value: 1 }, end: { kind: 'scalar', value: 1 } });
    }

    /**
     * The group X position at `time`.
     *
     * Synchronous variant.
     */
    positionXAtSync(time: number): number {
        return (this.stateAtSync(time)).position.x;
    }

    /**
     * The group Y position at `time`.
     *
     * Synchronous variant.
     */
    positionYAtSync(time: number): number {
        return (this.stateAtSync(time)).position.y;
    }

    /**
     * The group X scale at `time`.
     *
     * Synchronous variant.
     */
    scaleXAtSync(time: number): number {
        return (this.stateAtSync(time)).scale.x;
    }

    /**
     * The group Y scale at `time`.
     *
     * Synchronous variant.
     */
    scaleYAtSync(time: number): number {
        return (this.stateAtSync(time)).scale.y;
    }

    /**
     * The group rotation at `time` in radians.
     *
     * Synchronous variant.
     */
    rotationXAtSync(time: number): number {
        return (this.stateAtSync(time)).rotation;
    }

    /**
     * The group rotation at `time` in radians.
     *
     * Synchronous variant.
     */
    rotationYAtSync(time: number): number {
        return (this.stateAtSync(time)).rotation;
    }

    /**
     * The group X anchor offset at `time`.
     *
     * Synchronous variant.
     */
    anchorXAtSync(time: number): number {
        return (this.stateAtSync(time)).anchor.x;
    }

    /**
     * The group Y anchor offset at `time`.
     *
     * Synchronous variant.
     */
    anchorYAtSync(time: number): number {
        return (this.stateAtSync(time)).anchor.y;
    }

    /**
     * The group position at `time`.
     *
     * Synchronous variant.
     */
    positionAtSync(time: number): { x: number; y: number } {
        return (this.stateAtSync(time)).position;
    }

    /**
     * The group scale at `time`.
     *
     * Synchronous variant.
     */
    scaleAtSync(time: number): { x: number; y: number } {
        return (this.stateAtSync(time)).scale;
    }

    /**
     * The group rotation at `time` in radians.
     *
     * Synchronous variant.
     */
    rotationAtSync(time: number): number {
        return (this.stateAtSync(time)).rotation;
    }

    /**
     * The group opacity at `time`.
     *
     * Synchronous variant.
     */
    opacityAtSync(time: number): number {
        return (this.stateAtSync(time)).opacity;
    }

    /**
     * The group color at `time`.
     *
     * Synchronous variant.
     */
    colorAtSync(time: number): { r: number; g: number; b: number; a: number } {
        return (this.stateAtSync(time)).color;
    }

    /**
     * Whether the group is additive at `time`.
     *
     * Synchronous variant.
     */
    additiveAtSync(time: number): boolean {
        return (this.stateAtSync(time)).additive;
    }

    /**
     * Whether the group is horizontally flipped at `time`.
     *
     * Synchronous variant.
     */
    flipHAtSync(time: number): boolean {
        return (this.stateAtSync(time)).flipH;
    }

    /**
     * Whether the group is vertically flipped at `time`.
     *
     * Synchronous variant.
     */
    flipVAtSync(time: number): boolean {
        return (this.stateAtSync(time)).flipV;
    }

    /**
     * The group origin anchor offset at `time`.
     *
     * Synchronous variant.
     */
    anchorAtSync(time: number): { x: number; y: number } {
        return (this.stateAtSync(time)).anchor;
    }

    /**
     * Sets the group origin anchor offset from time zero.
     *
     * Synchronous variant.
     */
    setAnchorSync(anchor: { x: number; y: number }): void {
        this.anchorSync(0, anchor);
    }
}
