import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import type { Layer } from '../../../runtime/storyboard/Layer';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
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
    addIndex(index: number): void;
    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the group
     */
    addIndex(options: GroupAddIndexOptions): void;
    /**
     * Record a depth index on the group for ordering diagnostics and exports.
     *
     * @param options Record a depth index on a group.
     *
     * @returns The depth index was recorded on the group
     */
    addIndex(...args: unknown[]): void {
        const options: GroupAddIndexOptions =
            args.length === 1 && isGroupAddIndexOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as GroupAddIndexOptions)
            : (() => {
                  throw new TypeError(`addIndex: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.addIndex({ layer: this.handle, ...options }));
    }

    /**
     * Move the group to a different standard osu! layer.
     *
     * @param osbLayer The destination osu! layer.
     *
     * @returns The group was moved to the requested osu! layer
     */
    changePosition(osbLayer: OsbLayer): void;
    /**
     * Move the group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The group was moved to the requested osu! layer
     */
    changePosition(options: GroupChangePositionOptions): void;
    /**
     * Move the group to a different standard osu! layer.
     *
     * @param options Move a group to another osu! layer (`ChangePosition`).
     *
     * @returns The group was moved to the requested osu! layer
     */
    changePosition(...args: unknown[]): void {
        const options: GroupChangePositionOptions =
            args.length === 1 && isGroupChangePositionOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ osbLayer: args[0] } as GroupChangePositionOptions)
            : (() => {
                  throw new TypeError(`changePosition: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.changePosition({ layer: this.handle, ...options }));
    }

    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(): boolean;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(cleanCut: boolean | null): boolean;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param options The remaining options (`fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(cleanCut: boolean | null, options?: Omit<GroupClearOptions, 'cleanCut'>): boolean;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param options Clear all commands on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(options: GroupClearOptions): boolean;
    /**
     * Remove all transform commands from the group and report whether any were cleared.
     *
     * @param options Clear all commands on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(...args: unknown[]): boolean {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.clearAllCommands({ layer: this.handle, ...options })).value;
    }

    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param kind The command kind to clear.
     *
     * @returns Whether any commands were cleared
     */
    clearCommands(kind: StoryboardCommandKind): boolean;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param kind The command kind to clear.
     * @param options The remaining options (`cleanCut`, `fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    clearCommands(kind: StoryboardCommandKind, options?: Omit<GroupClearCommandsOptions, 'kind'>): boolean;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param options Clear commands of one kind on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearCommands(options: GroupClearCommandsOptions): boolean;
    /**
     * Clear group transform commands matching a kind or time range.
     *
     * @param options Clear commands of one kind on a group, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearCommands(...args: unknown[]): boolean {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.clearCommands({ layer: this.handle, ...options })).value;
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
    command(kind: CommandRequestKind, time: number, value: CommandValue | null): void;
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
    command(kind: CommandRequestKind, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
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
    command(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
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
    command(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null, options?: Omit<GroupCommandOptions, 'kind' | 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): void;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param options Append a transform command to a group.
     *
     * @returns The transform command was appended to the group
     */
    command(options: GroupCommandOptions): void;
    /**
     * Append a transform command to the group that applies vector math to all descendant sprites.
     *
     * @param options Append a transform command to a group.
     *
     * @returns The transform command was appended to the group
     */
    command(...args: unknown[]): void {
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
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.command(({ layer: this.handle, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<GroupAPI['command']>[0]));
    }

    /**
     * Return command counts, costs, bounds and diagnostics for the group transform.
     *
     * @returns The group's command statistics
     */
    commandStats(): SpriteCommandStats {
        return this.api.commandStats({ layer: this.handle });
    }

    /**
     * Return the group's transform commands, loops and triggers.
     *
     * @returns The group's commands, loops and triggers
     */
    commands(): SpriteCommandsResult {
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
    createAnimation(layer: Layer | OsbLayer | string, path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Animation;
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
    createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2): Animation;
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
    createAnimation(path: string, frames: number, frameDelay: number, loopType: OsbLoopType, origin: OsbOrigin, position: Vector2, layer: Layer | OsbLayer | string | null): Animation;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle inside the group
     */
    createAnimation(options: CreateAnimationOptions): Animation;
    /**
     * Create an animation sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create an animation sprite.
     *
     * @returns The new animation handle inside the group
     */
    createAnimation(optionsOrPath?: CreateAnimationOptions | Layer | string, frames?: number | string, frameDelay?: number, loopType?: OsbLoopType | number, origin?: OsbOrigin | OsbLoopType, position?: Vector2 | OsbOrigin, layer?: Layer | OsbLayer | string | Vector2 | null): Animation {
        const firstValue = optionsOrPath as unknown;
        let options: CreateAnimationOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: frames as string, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else if (typeof firstValue === 'string' && typeof frames === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: frames, frames: frameDelay as number, frameDelay: loopType as number, loopType: origin as OsbLoopType, origin: position as OsbOrigin, position: layer as Vector2 } as CreateAnimationOptions;
        } else {
            options = isCreateAnimationOptions(firstValue) ? firstValue : ({ path: firstValue, frames: frames as number, frameDelay: frameDelay as number, loopType: loopType as OsbLoopType, origin: origin as OsbOrigin, position: position as Vector2, layer: layer as Layer | OsbLayer | string | null } as CreateAnimationOptions);
        }
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createAnimation((() => {
            const layerValue = (options as CreateAnimationOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateAnimationOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GroupAPI['createAnimation']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<GroupAPI['createAnimation']>[0];
        })()));
        return this.createAnimationClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create a nested child group inside this group and return its handle.
     *
     * @returns The created nested group handle under the layer or group
     */
    createGroup(): GroupRuntime {
        const handle = this.api.createGroup({ layer: this.handle });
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
    createSample(layer: Layer | OsbLayer | string, path: string, time: number): Sample;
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
    createSample(layer: Layer | OsbLayer | string, path: string, time: number, volume: number | null): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     *
     * @returns The new sample handle inside the group
     */
    createSample(path: string, time: number): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param path The sample path (relative to the mapset).
     * @param time The sample time in milliseconds.
     * @param volume The sample volume (`0..=100`).
     *
     * @returns The new sample handle inside the group
     */
    createSample(path: string, time: number, volume: number | null): Sample;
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
    createSample(path: string, time: number, volume: number | null, layer: Layer | OsbLayer | string | null): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle inside the group
     */
    createSample(options: CreateSampleOptions): Sample;
    /**
     * Create a sound sample inside this group and return its layer/sample handle.
     *
     * @param options Create a sound sample on a layer.
     *
     * @returns The new sample handle inside the group
     */
    createSample(optionsOrPath?: CreateSampleOptions | Layer | string, time?: number | string, volume?: number | null, layer?: Layer | OsbLayer | string | number | null): Sample {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSampleOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { layer: firstValue as Layer, path: time as string, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else if (typeof firstValue === 'string' && typeof time === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: time, time: volume as number, volume: layer as number | null } as CreateSampleOptions;
        } else {
            options = isCreateSampleOptions(firstValue) ? firstValue : ({ path: firstValue, time: time as number, volume: volume as number | null, layer: layer as Layer | OsbLayer | string | null } as CreateSampleOptions);
        }
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSample((() => {
            const layerValue = (options as CreateSampleOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSampleOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GroupAPI['createSample']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<GroupAPI['createSample']>[0];
        })()));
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
    createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin): Sprite;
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
    createSprite(layer: Layer | OsbLayer | string, path: string, origin: OsbOrigin, position: Vector2 | null): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     *
     * @returns The new sprite handle inside the group
     */
    createSprite(path: string, origin: OsbOrigin): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param path The texture path (relative to the mapset).
     * @param origin The sprite anchor origin.
     * @param position The initial position; omitted means the sprite's default.
     *
     * @returns The new sprite handle inside the group
     */
    createSprite(path: string, origin: OsbOrigin, position: Vector2 | null): Sprite;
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
    createSprite(path: string, origin: OsbOrigin, position: Vector2 | null, layer: Layer | OsbLayer | string | null): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle inside the group
     */
    createSprite(options: CreateSpriteOptions): Sprite;
    /**
     * Create a sprite inside this group and return its layer/sprite handle.
     *
     * @param options Create a sprite.
     *
     * @returns The new sprite handle inside the group
     */
    createSprite(optionsOrPath?: CreateSpriteOptions | Layer | string, origin?: OsbOrigin | string, position?: Vector2 | string | null, layer?: Layer | OsbLayer | string | Vector2 | null): Sprite {
        const firstValue = optionsOrPath as unknown;
        let options: CreateSpriteOptions;
        if (typeof firstValue === 'object' && firstValue !== null && 'handle' in firstValue && !('path' in firstValue)) {
            options = { path: origin as string, origin: position as OsbOrigin, layer: firstValue as Layer, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else if (typeof firstValue === 'string' && typeof origin === 'string' && typeof position === 'string') {
            options = { layer: firstValue as OsbLayer | string, path: origin, origin: position as OsbOrigin, ...(layer != null ? { position: layer as Vector2 } : {}) } as CreateSpriteOptions;
        } else {
            options = isCreateSpriteOptions(firstValue) ? firstValue : ({ path: firstValue, origin: origin as OsbOrigin, position: position as Vector2 | null, layer: layer as Layer | OsbLayer | string | null } as CreateSpriteOptions);
        }
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createSprite((() => {
            const layerValue = (options as CreateSpriteOptions).layer as unknown;
            if (typeof layerValue === 'object' && layerValue !== null) {
                const { layer: _layer, ...rest } = options as CreateSpriteOptions;
                return { ...rest, layerHandle: (layerValue as { handle?: number }).handle } as unknown as Parameters<GroupAPI['createSprite']>[0];
            }
            return { layerHandle: this.handle, ...options } as unknown as Parameters<GroupAPI['createSprite']>[0];
        })()));
        return this.createSpriteClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(text: string): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(text: string, position: Vector2): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param text The text.
     * @param position The group position in storyboard pixels.
     * @param unit How the text is split into sprites.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(text: string, position: Vector2, unit: TextUnit): GroupRuntime;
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
    createText(text: string, position: Vector2, unit: TextUnit, style: TextStyle): GroupRuntime;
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
    createText(text: string, position: Vector2, unit: TextUnit, style: TextStyle, options?: Omit<LayerTextCreateOptions, 'text' | 'position' | 'unit' | 'style'>): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(options: LayerTextCreateOptions): GroupRuntime;
    /**
     * Create a text as a sprite group on this group: one sprite per letter, word, sentence, line or paragraph inside a new group placed at `position`. The group's sprites are the units in reading order (`Group.getSprite(index)`), so group commands animate the whole text and sprite commands single units.
     *
     * @param options A request to create a text as a sprite group on a layer: one sprite per unit inside a group positioned at `position`, so group commands move the whole text and sprite commands move single units.
     *
     * @returns The group holding the text's unit sprites, in reading order
     */
    createText(...args: unknown[]): GroupRuntime {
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
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.createText({ layer: this.handle, ...options }));
        return this.createGroupClient(handle.layer ?? this.handle);
    }

    /**
     * Discard the group and its contents from the storyboard, returning the top-level layer count.
     *
     * @returns The remaining top-level layer count
     */
    discard(): number {
        return this.api.discard({ layer: this.handle }).layerCount;
    }

    /**
     * Exclude a direct child sprite of the group from output and report whether it existed.
     *
     * @param sprite The sprite handle.
     *
     * @returns Whether the sprite was discarded
     */
    discardSprite(sprite: number): boolean {
        return this.api.discardSprite({ layer: this.handle, sprite }).value;
    }

    /**
     * Flush zero-duration sprites from the group and return the removed count.
     *
     * @returns The number of sprites removed
     */
    flush(): number {
        return this.api.flush({ layer: this.handle }).removed;
    }

    /**
     * Look up a animation on the group by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The animation handle
     */
    getAnimation(index: number): Animation;
    /**
     * Look up a animation on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The animation handle
     */
    getAnimation(options: LayerObjectOptions): Animation;
    /**
     * Look up a animation on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The animation handle
     */
    getAnimation(...args: unknown[]): Animation {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getAnimation: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getAnimation({ layer: this.handle, ...options }));
        return this.createAnimationClient(handle.layer ?? this.handle, handle.sprite ?? 0);
    }

    /**
     * Look up a sample on the group by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The sample handle
     */
    getSample(index: number): Sample;
    /**
     * Look up a sample on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sample handle
     */
    getSample(options: LayerObjectOptions): Sample;
    /**
     * Look up a sample on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sample handle
     */
    getSample(...args: unknown[]): Sample {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getSample: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getSample({ layer: this.handle, ...options }));
        return this.createSampleClient(handle.layer ?? this.handle, handle.sample ?? 0);
    }

    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * @param index The index among the layer's sprites, animations or samples.
     *
     * @returns The sprite handle
     */
    getSprite(index: number): Sprite;
    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sprite handle
     */
    getSprite(options: LayerObjectOptions): Sprite;
    /**
     * Look up a sprite (animations excluded) on the group by index.
     *
     * @param options Look up a sprite, animation or sample on a layer or group by index.
     *
     * @returns The sprite handle
     */
    getSprite(...args: unknown[]): Sprite {
        const options: LayerObjectOptions =
            args.length === 1 && isLayerObjectOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ index: args[0] } as LayerObjectOptions)
            : (() => {
                  throw new TypeError(`getSprite: unsupported arguments`);
              })();
        const handle = withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.getSprite({ layer: this.handle, ...options }));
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
    inScreenBounds(time: number, size: Vector2): boolean;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param time The sample time in milliseconds.
     * @param size The group bitmap size in pixels.
     * @param options The remaining options (`bounds`, `originOffset`).
     *
     * @returns Whether the group's bounds intersect the screen
     */
    inScreenBounds(time: number, size: Vector2, options?: Omit<GroupBoundsOptions, 'time' | 'size'>): boolean;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param options Check whether a group's sampled bounds intersect the screen.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    inScreenBounds(options: GroupBoundsOptions): boolean;
    /**
     * Check whether the group's sampled bounds intersect the screen at a time.
     *
     * @param options Check whether a group's sampled bounds intersect the screen.
     *
     * @returns Whether the group's bounds intersect the screen
     */
    inScreenBounds(...args: unknown[]): boolean {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.inScreenBounds({ layer: this.handle, ...options })).value;
    }

    /**
     * Return the group's recorded depth indexes with their lowest and highest bounds.
     *
     * @returns The group's indexes and bounds
     */
    indexes(): GroupIndexesResult {
        return this.api.indexes({ layer: this.handle });
    }

    /**
     * Return whether any group transform command is active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Whether a group command is active
     */
    isActive(time: number): boolean;
    /**
     * Return whether any group transform command is active at the requested time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns Whether a group command is active
     */
    isActive(options: GroupTimeOptions): boolean;
    /**
     * Return whether any group transform command is active at the requested time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns Whether a group command is active
     */
    isActive(...args: unknown[]): boolean {
        const options: GroupTimeOptions =
            args.length === 1 && isGroupTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as GroupTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.isActive({ layer: this.handle, ...options })).value;
    }

    /**
     * Move the group first among its siblings so it draws below them.
     *
     * @returns The group was moved to draw below its siblings
     */
    moveToBottom(): void {
        this.api.moveToBottom({ layer: this.handle });
    }

    /**
     * Move the group last among its siblings so it draws above them.
     *
     * @returns The group was moved to draw above its siblings
     */
    moveToTop(): void {
        this.api.moveToTop({ layer: this.handle });
    }

    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * @param value Whether children are emitted in reverse order.
     *
     * @returns The group reverse-depth flag was updated
     */
    reverseDepth(value: boolean): void;
    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The group reverse-depth flag was updated
     */
    reverseDepth(options: GroupReverseDepthOptions): void;
    /**
     * Set whether the group's children are emitted in reverse depth order.
     *
     * @param options Set a group's reverse-depth flag.
     *
     * @returns The group reverse-depth flag was updated
     */
    reverseDepth(...args: unknown[]): void {
        const options: GroupReverseDepthOptions =
            args.length === 1 && isGroupReverseDepthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as GroupReverseDepthOptions)
            : (() => {
                  throw new TypeError(`reverseDepth: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.reverseDepth({ layer: this.handle, ...options }));
    }

    /**
     * Return the sound samples directly attached to this group.
     *
     * @returns The group's sound samples
     */
    samples(): SamplesResult {
        return this.api.samples({ layer: this.handle });
    }

    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @returns The updated group state
     */
    setInitialState(): SpriteState;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     *
     * @returns The updated group state
     */
    setInitialState(additive: boolean | null): SpriteState;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param additive The new initial additive flag.
     * @param options The remaining options (`anchor`, `color`, `flipH`, `flipV`, `opacity`, `position`, `rotation`, `scale`).
     *
     * @returns The updated group state
     */
    setInitialState(additive: boolean | null, options?: Omit<GroupInitialStateOptions, 'additive'>): SpriteState;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param options Update a group's initial transform state.
     *
     * @returns The updated group state
     */
    setInitialState(options: GroupInitialStateOptions): SpriteState;
    /**
     * Update the group's initial position, scale, rotation, opacity, color, anchor or flags.
     *
     * @param options Update a group's initial transform state.
     *
     * @returns The updated group state
     */
    setInitialState(...args: unknown[]): SpriteState {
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.setInitialState({ layer: this.handle, ...options }));
    }

    /**
     * Return the sprites directly attached to this group.
     *
     * @returns The group's sprites
     */
    sprites(): SpritesResult {
        return this.api.sprites({ layer: this.handle });
    }

    /**
     * Sample the group's transform state at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled group state
     */
    stateAt(time: number): SpriteState;
    /**
     * Sample the group's transform state at a time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns The sampled group state
     */
    stateAt(options: GroupTimeOptions): SpriteState;
    /**
     * Sample the group's transform state at a time.
     *
     * @param options Sample a group's transform at a time.
     *
     * @returns The sampled group state
     */
    stateAt(...args: unknown[]): SpriteState {
        const options: GroupTimeOptions =
            args.length === 1 && isGroupTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as GroupTimeOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.stateAt({ layer: this.handle, ...options }));
    }

    /**
     * Return the group's transform command time span.
     *
     * @returns The group's transform time span
     */
    timeRange(): TimeRangeResult {
        return this.api.timeRange({ layer: this.handle });
    }

    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    moveX(easing: CommandEasing, startTime: number, endTime: number, startX: number, endX: number): void;
    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    moveX(startTime: number, endTime: number, startX: number, endX: number): void;
    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    moveX(time: number, x: number): void;
    /**
     * Adds a `moveX` command with scalar start/end values.
     */
    moveX(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'moveX', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: 'moveX', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: 'moveX', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    moveY(easing: CommandEasing, startTime: number, endTime: number, startY: number, endY: number): void;
    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    moveY(startTime: number, endTime: number, startY: number, endY: number): void;
    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    moveY(time: number, y: number): void;
    /**
     * Adds a `moveY` command with scalar start/end values.
     */
    moveY(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'moveY', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: 'moveY', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: 'moveY', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scale(easing: CommandEasing, startTime: number, endTime: number, startScale: number, endScale: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scale(startTime: number, endTime: number, startScale: number, endScale: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scale(time: number, scale: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scale(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scaleX(easing: CommandEasing, startTime: number, endTime: number, startScaleX: number, endScaleX: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scaleX(startTime: number, endTime: number, startScaleX: number, endScaleX: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scaleX(time: number, scaleX: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scaleX(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scaleY(easing: CommandEasing, startTime: number, endTime: number, startScaleY: number, endScaleY: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scaleY(startTime: number, endTime: number, startScaleY: number, endScaleY: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scaleY(time: number, scaleY: number): void;
    /**
     * Adds a `scale` command with scalar start/end values.
     */
    scaleY(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: 'scale', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotate(easing: CommandEasing, startTime: number, endTime: number, startRotation: number, endRotation: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotate(startTime: number, endTime: number, startRotation: number, endRotation: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotate(time: number, rotation: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotate(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotateX(easing: CommandEasing, startTime: number, endTime: number, startRotationX: number, endRotationX: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotateX(startTime: number, endTime: number, startRotationX: number, endRotationX: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotateX(time: number, rotationX: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotateX(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotateY(easing: CommandEasing, startTime: number, endTime: number, startRotationY: number, endRotationY: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotateY(startTime: number, endTime: number, startRotationY: number, endRotationY: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotateY(time: number, rotationY: number): void;
    /**
     * Adds a `rotate` command with scalar start/end values.
     */
    rotateY(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: 'rotate', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `fade` command with scalar start/end values.
     */
    fade(easing: CommandEasing, startTime: number, endTime: number, startFade: number, endFade: number): void;
    /**
     * Adds a `fade` command with scalar start/end values.
     */
    fade(startTime: number, endTime: number, startFade: number, endFade: number): void;
    /**
     * Adds a `fade` command with scalar start/end values.
     */
    fade(time: number, fade: number): void;
    /**
     * Adds a `fade` command with scalar start/end values.
     */
    fade(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'fade', easing: a, startTime: b, endTime: c ?? b, start: { kind: 'scalar', value: d as number }, end: { kind: 'scalar', value: e as number } });
        } else if (d !== undefined) {
            this.command({ kind: 'fade', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'scalar', value: c as number }, end: { kind: 'scalar', value: d as number } });
        } else {
            this.command({ kind: 'fade', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'scalar', value: b as number }, end: { kind: 'scalar', value: b as number } });
        }
    }

    /**
     * Adds a `move` command with vector start/end values.
     */
    move(easing: CommandEasing, startTime: number, endTime: number, startPosition: { x: number; y: number }, endPosition: { x: number; y: number }): void;
    /**
     * Adds a `move` command with vector start/end values.
     */
    move(startTime: number, endTime: number, startPosition: { x: number; y: number }, endPosition: { x: number; y: number }): void;
    /**
     * Adds a `move` command with vector start/end values.
     */
    move(time: number, position: { x: number; y: number }): void;
    /**
     * Adds a `move` command with vector start/end values.
     */
    move(a: CommandEasing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'move', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as { x: number; y: number } }, end: { kind: 'vector2', value: e as { x: number; y: number } } });
        } else if (d !== undefined) {
            this.command({ kind: 'move', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as { x: number; y: number } }, end: { kind: 'vector2', value: d as { x: number; y: number } } });
        } else {
            this.command({ kind: 'move', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as { x: number; y: number } }, end: { kind: 'vector2', value: b as { x: number; y: number } } });
        }
    }

    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    scaleVec(easing: CommandEasing, startTime: number, endTime: number, startScale: { x: number; y: number }, endScale: { x: number; y: number }): void;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    scaleVec(startTime: number, endTime: number, startScale: { x: number; y: number }, endScale: { x: number; y: number }): void;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    scaleVec(time: number, scale: { x: number; y: number }): void;
    /**
     * Adds a `scaleVec` command with vector start/end values.
     */
    scaleVec(a: CommandEasing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'scaleVec', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as { x: number; y: number } }, end: { kind: 'vector2', value: e as { x: number; y: number } } });
        } else if (d !== undefined) {
            this.command({ kind: 'scaleVec', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as { x: number; y: number } }, end: { kind: 'vector2', value: d as { x: number; y: number } } });
        } else {
            this.command({ kind: 'scaleVec', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as { x: number; y: number } }, end: { kind: 'vector2', value: b as { x: number; y: number } } });
        }
    }

    /**
     * Adds a `anchor` command on the X axis.
     */
    anchorX(easing: CommandEasing, startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): void;
    /**
     * Adds a `anchor` command on the X axis.
     */
    anchorX(startTime: number, endTime: number, startAnchorX: number, endAnchorX: number): void;
    /**
     * Adds a `anchor` command on the X axis.
     */
    anchorX(time: number, anchorX: number): void;
    /**
     * Adds a `anchor` command on the X axis.
     */
    anchorX(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        const point = (v: number) => ({ x: v, y: 0 });
        if (isCommandEasing(a)) {
            this.command({ kind: 'anchor', easing: normalizeCommandEasing(a), startTime: b, endTime: c ?? b, start: { kind: 'vector2', value: point(d as number) }, end: { kind: 'vector2', value: point(e as number) } });
        } else if (d !== undefined) {
            this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'vector2', value: point(c as number) }, end: { kind: 'vector2', value: point(d as number) } });
        } else {
            this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: point(b as number) }, end: { kind: 'vector2', value: point(b as number) } });
        }
    }

    /**
     * Adds a `anchor` command on the Y axis.
     */
    anchorY(easing: CommandEasing, startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): void;
    /**
     * Adds a `anchor` command on the Y axis.
     */
    anchorY(startTime: number, endTime: number, startAnchorY: number, endAnchorY: number): void;
    /**
     * Adds a `anchor` command on the Y axis.
     */
    anchorY(time: number, anchorY: number): void;
    /**
     * Adds a `anchor` command on the Y axis.
     */
    anchorY(a: CommandEasing | number, b: number, c?: number, d?: number, e?: number): void {
        const point = (v: number) => ({ x: 0, y: v });
        if (isCommandEasing(a)) {
            this.command({ kind: 'anchor', easing: normalizeCommandEasing(a), startTime: b, endTime: c ?? b, start: { kind: 'vector2', value: point(d as number) }, end: { kind: 'vector2', value: point(e as number) } });
        } else if (d !== undefined) {
            this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: b, start: { kind: 'vector2', value: point(c as number) }, end: { kind: 'vector2', value: point(d as number) } });
        } else {
            this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: point(b as number) }, end: { kind: 'vector2', value: point(b as number) } });
        }
    }

    /**
     * Adds a `anchor` command with vector start/end values.
     */
    anchor(easing: CommandEasing, startTime: number, endTime: number, startAnchor: { x: number; y: number }, endAnchor: { x: number; y: number }): void;
    /**
     * Adds a `anchor` command with vector start/end values.
     */
    anchor(startTime: number, endTime: number, startAnchor: { x: number; y: number }, endAnchor: { x: number; y: number }): void;
    /**
     * Adds a `anchor` command with vector start/end values.
     */
    anchor(time: number, anchor: { x: number; y: number }): void;
    /**
     * Adds a `anchor` command with vector start/end values.
     */
    anchor(a: CommandEasing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'anchor', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'vector2', value: d as { x: number; y: number } }, end: { kind: 'vector2', value: e as { x: number; y: number } } });
        } else if (d !== undefined) {
            this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'vector2', value: c as { x: number; y: number } }, end: { kind: 'vector2', value: d as { x: number; y: number } } });
        } else {
            this.command({ kind: 'anchor', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'vector2', value: b as { x: number; y: number } }, end: { kind: 'vector2', value: b as { x: number; y: number } } });
        }
    }

    /**
     * Adds a `color` command with color start/end values.
     */
    color(easing: CommandEasing, startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `color` command with color start/end values.
     */
    color(startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `color` command with color start/end values.
     */
    color(time: number, color: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `color` command with color start/end values.
     */
    color(a: CommandEasing | number, b: number | { r: number; g: number; b: number; a: number }, c?: number | { r: number; g: number; b: number; a: number }, d?: { r: number; g: number; b: number; a: number }, e?: { r: number; g: number; b: number; a: number }): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'color', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: e as { r: number; g: number; b: number; a: number } } });
        } else if (d !== undefined) {
            this.command({ kind: 'color', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'color', value: c as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } } });
        } else {
            this.command({ kind: 'color', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } } });
        }
    }

    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    colorHsb(easing: CommandEasing, startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    colorHsb(startTime: number, endTime: number, startColor: { r: number; g: number; b: number; a: number }, endColor: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    colorHsb(time: number, color: { r: number; g: number; b: number; a: number }): void;
    /**
     * Adds a `colorHsb` command with color start/end values.
     */
    colorHsb(a: CommandEasing | number, b: number | { r: number; g: number; b: number; a: number }, c?: number | { r: number; g: number; b: number; a: number }, d?: { r: number; g: number; b: number; a: number }, e?: { r: number; g: number; b: number; a: number }): void {
        if (isCommandEasing(a)) {
            this.command({ kind: 'colorHsb', easing: a, startTime: b as number, endTime: c as number, start: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: e as { r: number; g: number; b: number; a: number } } });
        } else if (d !== undefined) {
            this.command({ kind: 'colorHsb', easing: 'None' as CommandEasing, startTime: a, endTime: b as number, start: { kind: 'color', value: c as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: d as { r: number; g: number; b: number; a: number } } });
        } else {
            this.command({ kind: 'colorHsb', easing: 'None' as CommandEasing, startTime: a, endTime: a, start: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } }, end: { kind: 'color', value: b as { r: number; g: number; b: number; a: number } } });
        }
    }

    /**
     * Adds a `Additive` parameter command.
     */
    additive(startTime: number, endTime: number): void;
    /**
     * Adds a `Additive` parameter command.
     */
    additive(time: number): void;
    /**
     * Adds a `Additive` parameter command.
     */
    additive(a: number, b?: number): void {
        this.command({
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
    flipH(startTime: number, endTime: number): void;
    /**
     * Adds a `FlipHorizontal` parameter command.
     */
    flipH(time: number): void;
    /**
     * Adds a `FlipHorizontal` parameter command.
     */
    flipH(a: number, b?: number): void {
        this.command({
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
    flipV(startTime: number, endTime: number): void;
    /**
     * Adds a `FlipVertical` parameter command.
     */
    flipV(time: number): void;
    /**
     * Adds a `FlipVertical` parameter command.
     */
    flipV(a: number, b?: number): void {
        this.command({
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
    parameter(easing: CommandEasing, startTime: number, endTime: number, parameter: ParameterType): void {
        this.command({ kind: 'parameter', parameter, startTime, endTime, easing, start: { kind: 'scalar', value: 1 }, end: { kind: 'scalar', value: 1 } });
    }

    /**
     * The group X position at `time`.
     */
    positionXAt(time: number): number {
        return (this.stateAt(time)).position.x;
    }

    /**
     * The group Y position at `time`.
     */
    positionYAt(time: number): number {
        return (this.stateAt(time)).position.y;
    }

    /**
     * The group X scale at `time`.
     */
    scaleXAt(time: number): number {
        return (this.stateAt(time)).scale.x;
    }

    /**
     * The group Y scale at `time`.
     */
    scaleYAt(time: number): number {
        return (this.stateAt(time)).scale.y;
    }

    /**
     * The group rotation at `time` in radians.
     */
    rotationXAt(time: number): number {
        return (this.stateAt(time)).rotation;
    }

    /**
     * The group rotation at `time` in radians.
     */
    rotationYAt(time: number): number {
        return (this.stateAt(time)).rotation;
    }

    /**
     * The group X anchor offset at `time`.
     */
    anchorXAt(time: number): number {
        return (this.stateAt(time)).anchor.x;
    }

    /**
     * The group Y anchor offset at `time`.
     */
    anchorYAt(time: number): number {
        return (this.stateAt(time)).anchor.y;
    }

    /**
     * The group position at `time`.
     */
    positionAt(time: number): { x: number; y: number } {
        return (this.stateAt(time)).position;
    }

    /**
     * The group scale at `time`.
     */
    scaleAt(time: number): { x: number; y: number } {
        return (this.stateAt(time)).scale;
    }

    /**
     * The group rotation at `time` in radians.
     */
    rotationAt(time: number): number {
        return (this.stateAt(time)).rotation;
    }

    /**
     * The group opacity at `time`.
     */
    opacityAt(time: number): number {
        return (this.stateAt(time)).opacity;
    }

    /**
     * The group color at `time`.
     */
    colorAt(time: number): { r: number; g: number; b: number; a: number } {
        return (this.stateAt(time)).color;
    }

    /**
     * Whether the group is additive at `time`.
     */
    additiveAt(time: number): boolean {
        return (this.stateAt(time)).additive;
    }

    /**
     * Whether the group is horizontally flipped at `time`.
     */
    flipHAt(time: number): boolean {
        return (this.stateAt(time)).flipH;
    }

    /**
     * Whether the group is vertically flipped at `time`.
     */
    flipVAt(time: number): boolean {
        return (this.stateAt(time)).flipV;
    }

    /**
     * The group origin anchor offset at `time`.
     */
    anchorAt(time: number): { x: number; y: number } {
        return (this.stateAt(time)).anchor;
    }

    /**
     * Sets the group origin anchor offset from time zero.
     */
    setAnchor(anchor: { x: number; y: number }): void {
        this.anchor(0, anchor);
    }
}
