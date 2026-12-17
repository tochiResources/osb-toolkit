import type { Configuration } from '../../../../runtime';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { GroupAPI } from '../../../../api/storyboard/GroupAPI';
import type { Box2 } from '../../../../models/core/Box2';
import type { Color4 } from '../../../../models/color/Color4';
import type { CommandRequestKind } from '../../../../models/command/CommandRequestKind';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { EasingValue } from '../../../../models/easing/EasingValue';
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
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Animation } from '../../../runtime/storyboard/Animation';
import type { Group as GroupRuntime } from '../../../runtime/storyboard/Group';
import type { Sample } from '../../../runtime/storyboard/Sample';
import type { Sprite } from '../../../runtime/storyboard/Sprite';
import type { CreateAnimationOptions, CreateSampleOptions, CreateSpriteOptions, GroupAddIndexOptions, GroupBoundsOptions, GroupChangePositionOptions, GroupClearCommandsOptions, GroupClearOptions, GroupCommandOptions, GroupInitialStateOptions, GroupReverseDepthOptions, GroupTimeOptions } from '../../../options';
import { isCreateAnimationOptions, isCreateSampleOptions, isCreateSpriteOptions, isGroupAddIndexOptions, isGroupBoundsOptions, isGroupChangePositionOptions, isGroupClearCommandsOptions, isGroupClearOptions, isGroupCommandOptions, isGroupInitialStateOptions, isGroupReverseDepthOptions, isGroupTimeOptions } from '../../../options';
import type { CommandEasing, CubicBezierEasingInput } from '../../../options';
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
    async addIndex(optionsOrIndex?: GroupAddIndexOptions | number): Promise<void> {
        const options: GroupAddIndexOptions = isGroupAddIndexOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex } as GroupAddIndexOptions);
        await this.api.addIndex({ layer: this.handle, ...options });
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
    async changePosition(optionsOrOsbLayer?: GroupChangePositionOptions | OsbLayer): Promise<void> {
        const options: GroupChangePositionOptions = isGroupChangePositionOptions(optionsOrOsbLayer)
            ? optionsOrOsbLayer
            : ({ osbLayer: optionsOrOsbLayer } as GroupChangePositionOptions);
        await this.api.changePosition({ layer: this.handle, ...options });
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
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     * @param toTime The range end in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null, toTime: number | null): Promise<boolean>;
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
    async clearAllCommands(optionsOrCleanCut?: GroupClearOptions | boolean | null, fromTime?: number | null, toTime?: number | null): Promise<boolean> {
        const options: GroupClearOptions = isGroupClearOptions(optionsOrCleanCut)
            ? optionsOrCleanCut
            : ({ cleanCut: optionsOrCleanCut, fromTime: fromTime, toTime: toTime } as GroupClearOptions);
        return (await this.api.clearAllCommands({ layer: this.handle, ...options })).value;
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
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null): Promise<boolean>;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param kind The command kind to clear.
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param kind The command kind to clear.
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     * @param toTime The range end in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null, fromTime: number | null, toTime: number | null): Promise<boolean>;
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
    async clearCommands(optionsOrKind?: GroupClearCommandsOptions | StoryboardCommandKind, cleanCut?: boolean | null, fromTime?: number | null, toTime?: number | null): Promise<boolean> {
        const options: GroupClearCommandsOptions = isGroupClearCommandsOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, cleanCut: cleanCut, fromTime: fromTime, toTime: toTime } as GroupClearCommandsOptions);
        return (await this.api.clearCommands({ layer: this.handle, ...options })).value;
    }

    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns The transform command was appended to the group
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     *
     * @returns The transform command was appended to the group
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number, easing: CommandEasing): Promise<void>;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     *
     * @returns The transform command was appended to the group
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number, easing: CommandEasing, start: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     *
     * @returns The transform command was appended to the group
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number, easing: CommandEasing, start: CommandValue | null, end: CommandValue | null): Promise<void>;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     * @param parameter The parameter kind for a `parameter` command.
     *
     * @returns The transform command was appended to the group
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number, easing: CommandEasing, start: CommandValue | null, end: CommandValue | null, parameter: ParameterType | null): Promise<void>;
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
    async command(optionsOrKind?: GroupCommandOptions | CommandRequestKind, startTime?: number, endTime?: number, easing?: CommandEasing, start?: CommandValue | null, end?: CommandValue | null, parameter?: ParameterType | null): Promise<void> {
        const options: GroupCommandOptions = isGroupCommandOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, startTime: startTime, endTime: endTime, easing: easing, start: start, end: end, parameter: parameter } as GroupCommandOptions);
        await this.api.command(({ layer: this.handle, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<GroupAPI['command']>[0]);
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
     * Return the group's transform commands, loops and triggers.
     *
     * @returns The group's commands, loops and triggers
     */
    async commands(): Promise<SpriteCommandsResult> {
        return this.api.commands({ layer: this.handle });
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
     * Create a nested child group inside this group and return its handle.
     *
     * @returns The created nested group handle under the layer or group
     */
    async createGroup(): Promise<GroupRuntime> {
        const handle = await this.api.createGroup({ layer: this.handle });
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
     * Discard the group and its contents from the storyboard, returning the top-level layer count.
     *
     * @returns The remaining top-level layer count
     */
    async discard(): Promise<number> {
        return (await this.api.discard({ layer: this.handle })).layerCount;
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
     * Flush zero-duration sprites from the group and return the removed count.
     *
     * @returns The number of sprites removed
     */
    async flush(): Promise<number> {
        return (await this.api.flush({ layer: this.handle })).removed;
    }

    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param size The group bitmap size in pixels.
     * @param time The sample time in milliseconds.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    async inScreenBounds(size: Vector2, time: number): Promise<boolean>;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param size The group bitmap size in pixels.
     * @param time The sample time in milliseconds.
     * @param bounds A custom storyboard bounds rectangle (defaults to the widescreen area).
     *
     * @returns Whether the group's bounds intersect the screen
     */
    async inScreenBounds(size: Vector2, time: number, bounds: Box2 | null): Promise<boolean>;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param size The group bitmap size in pixels.
     * @param time The sample time in milliseconds.
     * @param bounds A custom storyboard bounds rectangle (defaults to the widescreen area).
     * @param originOffset An additional origin offset in texture pixels.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    async inScreenBounds(size: Vector2, time: number, bounds: Box2 | null, originOffset: Vector2 | null): Promise<boolean>;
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
    async inScreenBounds(optionsOrSize?: GroupBoundsOptions | Vector2, time?: number, bounds?: Box2 | null, originOffset?: Vector2 | null): Promise<boolean> {
        const options: GroupBoundsOptions = isGroupBoundsOptions(optionsOrSize)
            ? optionsOrSize
            : ({ size: optionsOrSize, time: time, bounds: bounds, originOffset: originOffset } as GroupBoundsOptions);
        return (await this.api.inScreenBounds({ layer: this.handle, ...options })).value;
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
    async isActive(optionsOrTime?: GroupTimeOptions | number): Promise<boolean> {
        const options: GroupTimeOptions = isGroupTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as GroupTimeOptions);
        return (await this.api.isActive({ layer: this.handle, ...options })).value;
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
     * Move the group last among its siblings so it draws above them.
     *
     * @returns The group was moved to draw above its siblings
     */
    async moveToTop(): Promise<void> {
        await this.api.moveToTop({ layer: this.handle });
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
    async reverseDepth(optionsOrValue?: GroupReverseDepthOptions | boolean): Promise<void> {
        const options: GroupReverseDepthOptions = isGroupReverseDepthOptions(optionsOrValue)
            ? optionsOrValue
            : ({ value: optionsOrValue } as GroupReverseDepthOptions);
        await this.api.reverseDepth({ layer: this.handle, ...options });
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
     * @param anchor The new initial origin anchor offset.
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param anchor The new initial origin anchor offset.
     * @param color The new initial color tint.
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param anchor The new initial origin anchor offset.
     * @param color The new initial color tint.
     * @param flipH The new initial horizontal-flip flag.
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param anchor The new initial origin anchor offset.
     * @param color The new initial color tint.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param anchor The new initial origin anchor offset.
     * @param color The new initial color tint.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param opacity The new initial opacity in `0..=1`.
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null, opacity: number | null): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param anchor The new initial origin anchor offset.
     * @param color The new initial color tint.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param opacity The new initial opacity in `0..=1`.
     * @param position The new initial position.
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null, opacity: number | null, position: Vector2 | null): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param anchor The new initial origin anchor offset.
     * @param color The new initial color tint.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param opacity The new initial opacity in `0..=1`.
     * @param position The new initial position.
     * @param rotation The new initial rotation in radians.
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null, opacity: number | null, position: Vector2 | null, rotation: number | null): Promise<SpriteState>;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param anchor The new initial origin anchor offset.
     * @param color The new initial color tint.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param opacity The new initial opacity in `0..=1`.
     * @param position The new initial position.
     * @param rotation The new initial rotation in radians.
     * @param scale The new initial scale.
     *
     * @returns The updated group state
     */
    async setInitialState(additive: boolean | null, anchor: Vector2 | null, color: Color4 | null, flipH: boolean | null, flipV: boolean | null, opacity: number | null, position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Promise<SpriteState>;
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
    async setInitialState(optionsOrAdditive?: GroupInitialStateOptions | boolean | null, anchor?: Vector2 | null, color?: Color4 | null, flipH?: boolean | null, flipV?: boolean | null, opacity?: number | null, position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null): Promise<SpriteState> {
        const options: GroupInitialStateOptions = isGroupInitialStateOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, anchor: anchor, color: color, flipH: flipH, flipV: flipV, opacity: opacity, position: position, rotation: rotation, scale: scale } as GroupInitialStateOptions);
        return this.api.setInitialState({ layer: this.handle, ...options });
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
    async stateAt(optionsOrTime?: GroupTimeOptions | number): Promise<SpriteState> {
        const options: GroupTimeOptions = isGroupTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as GroupTimeOptions);
        return this.api.stateAt({ layer: this.handle, ...options });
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
     * Adds a `moveX` command with scalar start/end values.
     */
    async moveX(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    async moveX(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    async moveX(time: number, value: number): Promise<void>;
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
    async moveY(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    async moveY(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    async moveY(time: number, value: number): Promise<void>;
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
    async scale(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scale(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scale(time: number, value: number): Promise<void>;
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
    async scaleX(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleX(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleX(time: number, value: number): Promise<void>;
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
    async scaleY(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleY(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    async scaleY(time: number, value: number): Promise<void>;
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
    async rotate(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotate(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotate(time: number, value: number): Promise<void>;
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
    async rotateX(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateX(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateX(time: number, value: number): Promise<void>;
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
    async rotateY(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateY(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    async rotateY(time: number, value: number): Promise<void>;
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
    async fade(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `fade` command with scalar start/end values.
     */
    async fade(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `fade` command with scalar start/end values.
     */
    async fade(time: number, value: number): Promise<void>;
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
    async move(easing: CommandEasing, startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `move` command with vector start/end values.
     */
    async move(startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `move` command with vector start/end values.
     */
    async move(time: number, value: { x: number; y: number }): Promise<void>;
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
    async scaleVec(easing: CommandEasing, startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    async scaleVec(startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    async scaleVec(time: number, value: { x: number; y: number }): Promise<void>;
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
    async anchorX(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `anchor` command on the X axis.
     */
    async anchorX(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `anchor` command on the X axis.
     */
    async anchorX(time: number, value: number): Promise<void>;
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
    async anchorY(easing: CommandEasing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `anchor` command on the Y axis.
     */
    async anchorY(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    /**
     * Adds a `anchor` command on the Y axis.
     */
    async anchorY(time: number, value: number): Promise<void>;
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
    async anchor(easing: CommandEasing, startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `anchor` command with vector start/end values.
     */
    async anchor(startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    /**
     * Adds a `anchor` command with vector start/end values.
     */
    async anchor(time: number, value: { x: number; y: number }): Promise<void>;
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
    async color(easing: CommandEasing, startTime: number, endTime: number, start: { r: number; g: number; b: number; a: number }, end: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `color` command with color start/end values.
     */
    async color(startTime: number, endTime: number, start: { r: number; g: number; b: number; a: number }, end: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `color` command with color start/end values.
     */
    async color(time: number, value: { r: number; g: number; b: number; a: number }): Promise<void>;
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
    async colorHsb(easing: CommandEasing, startTime: number, endTime: number, start: { r: number; g: number; b: number; a: number }, end: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    async colorHsb(startTime: number, endTime: number, start: { r: number; g: number; b: number; a: number }, end: { r: number; g: number; b: number; a: number }): Promise<void>;
    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    async colorHsb(time: number, value: { r: number; g: number; b: number; a: number }): Promise<void>;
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
}
