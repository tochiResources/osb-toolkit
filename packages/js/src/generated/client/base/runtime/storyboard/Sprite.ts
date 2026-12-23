import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { SpriteAPI } from '../../../../api/storyboard/SpriteAPI';
import type { CommandRequestKind } from '../../../../models/command/CommandRequestKind';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { ExportSettings } from '../../../../models/io/ExportSettings';
import type { Handle } from '../../../../models/storyboard/Handle';
import type { ParameterType } from '../../../../models/command/ParameterType';
import type { SpriteCommandStats } from '../../../../models/storyboard/SpriteCommandStats';
import type { SpriteCommandsResult } from '../../../../models/api/storyboard/SpriteCommandsResult';
import type { SpriteInfo } from '../../../../models/storyboard/SpriteInfo';
import type { SpriteState } from '../../../../models/storyboard/SpriteState';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CommandOptions, SpriteBoundsOptions, SpriteClearCommandsOptions, SpriteClearOptions, SpriteConfigureOptions, SpriteExcludeOptions, SpriteInitialStateOptions, SpriteNameOptions, SpriteSwitchTextureOptions, SpriteTimeOptions, SpriteWriteOsbOptions, StartLoopGroupOptions, StartTriggerGroupOptions } from '../../../options';
import { isCommandOptions, isSpriteBoundsOptions, isSpriteClearCommandsOptions, isSpriteClearOptions, isSpriteExcludeOptions, isSpriteInitialStateOptions, isSpriteNameOptions, isSpriteSwitchTextureOptions, isSpriteTimeOptions, isSpriteWriteOsbOptions, isStartLoopGroupOptions, isStartTriggerGroupOptions } from '../../../options';
import type { CommandEasing } from '../../../options';
import { isCommandEasing, normalizeCommandEasing } from '../../../options';

/**
 * The abstract osbClient `Sprite` base client.
 */
export abstract class Sprite implements Disposable {
    /** Creates a new `Sprite` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: SpriteAPI,
        readonly layer: number,
        readonly sprite: number
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    additiveEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    additiveEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    additiveEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`additiveEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.additiveEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    anchorEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    anchorEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    anchorEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`anchorEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.anchorEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(): boolean;
    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(cleanCut: boolean | null): boolean;
    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param options The remaining options (`fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(cleanCut: boolean | null, options?: Omit<SpriteClearOptions, 'cleanCut'>): boolean;
    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param options Clear all commands on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(options: SpriteClearOptions): boolean;
    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param options Clear all commands on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearAllCommands(...args: unknown[]): boolean {
        const options: SpriteClearOptions =
            args.length === 1 && isSpriteClearOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SpriteClearOptions)
            : args.length === 1
            ? ({ cleanCut: args[0] } as SpriteClearOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), cleanCut: args[0] } as SpriteClearOptions)
            : (() => {
                  throw new TypeError(`clearAllCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.clearAllCommands({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param kind The command kind to clear.
     *
     * @returns Whether any commands were cleared
     */
    clearCommands(kind: StoryboardCommandKind): boolean;
    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param kind The command kind to clear.
     * @param options The remaining options (`cleanCut`, `fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    clearCommands(kind: StoryboardCommandKind, options?: Omit<SpriteClearCommandsOptions, 'kind'>): boolean;
    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param options Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearCommands(options: SpriteClearCommandsOptions): boolean;
    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param options Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    clearCommands(...args: unknown[]): boolean {
        const options: SpriteClearCommandsOptions =
            args.length === 1 && isSpriteClearCommandsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ kind: args[0] } as SpriteClearCommandsOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), kind: args[0] } as SpriteClearCommandsOptions)
            : (() => {
                  throw new TypeError(`clearCommands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.clearCommands({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    colorEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    colorEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    colorEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`colorEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.colorEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    colorHsbEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    colorHsbEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    colorHsbEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.colorHsbEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param time The command start time in milliseconds.
     * @param value The typed start value (scalar, point, color or parameter).
     *
     * @returns The command was appended to the sprite
     */
    command(kind: CommandRequestKind, time: number, value: CommandValue | null): void;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The typed start value (scalar, point, color or parameter).
     * @param endValue The typed end value (scalar, point, color or parameter).
     *
     * @returns The command was appended to the sprite
     */
    command(kind: CommandRequestKind, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The typed start value (scalar, point, color or parameter).
     * @param endValue The typed end value (scalar, point, color or parameter).
     *
     * @returns The command was appended to the sprite
     */
    command(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): void;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param startValue The typed start value (scalar, point, color or parameter).
     * @param endValue The typed end value (scalar, point, color or parameter).
     * @param options The remaining options (`parameter`).
     *
     * @returns The command was appended to the sprite
     */
    command(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null, options?: Omit<CommandOptions, 'kind' | 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): void;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param options A sprite command with typed endpoint values.
     *
     * @returns The command was appended to the sprite
     */
    command(options: CommandOptions): void;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param options A sprite command with typed endpoint values.
     *
     * @returns The command was appended to the sprite
     */
    command(...args: unknown[]): void {
        const options: CommandOptions =
            args.length === 1 && isCommandOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ kind: args[0], startTime: args[1], endTime: args[1], start: args[2], end: args[2] } as CommandOptions)
            : args.length === 5
            ? ({ kind: args[0], startTime: args[1], endTime: args[2], start: args[3], end: args[4] } as CommandOptions)
            : args.length === 6
            ? ({ kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as CommandOptions)
            : args.length === 7
            ? ({ ...(args[6] as object | undefined), kind: args[0], easing: args[1], startTime: args[2], endTime: args[3], start: args[4], end: args[5] } as CommandOptions)
            : (() => {
                  throw new TypeError(`command: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.command(({ layer: this.layer, sprite: this.sprite, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<SpriteAPI['command']>[0]));
    }

    /**
     * Return command counts, costs, bounds and diagnostics for the sprite.
     *
     * @returns The sprite's command counts, costs, bounds and diagnostics
     */
    commandStats(): SpriteCommandStats {
        return this.api.commandStats({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Return the sprite's top-level commands, loop groups and trigger groups.
     *
     * @returns The sprite's commands, loops and triggers
     */
    commands(): SpriteCommandsResult {
        return this.api.commands({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Set the sprite's static configuration (name, export flags and After Effects-style in/out points) and return its information. Output clips the commands to the in/out points like a texture switch: commands crossing a point are split there and the state at the in point is held.
     *
     * @returns The configured sprite information
     */
    configure(options: SpriteConfigureOptions): SpriteInfo {
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.configure({ layer: this.layer, sprite: this.sprite, ...options }));
    }

    /**
     * Close the most recent loop or trigger command group on the sprite.
     *
     * @returns The active loop or trigger group was closed
     */
    endGroup(): void {
        this.api.endGroup({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    fadeEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    fadeEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    fadeEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`fadeEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.fadeEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    flipHEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    flipHEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    flipHEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`flipHEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.flipHEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    flipVEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    flipVEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    flipVEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`flipVEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.flipVEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite's bitmap size in pixels.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    inScreenBounds(time: number, size: Vector2): boolean;
    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite's bitmap size in pixels.
     * @param options The remaining options (`bounds`, `originOffset`).
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    inScreenBounds(time: number, size: Vector2, options?: Omit<SpriteBoundsOptions, 'time' | 'size'>): boolean;
    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param options An instance screen-bounds query.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    inScreenBounds(options: SpriteBoundsOptions): boolean;
    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param options An instance screen-bounds query.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    inScreenBounds(...args: unknown[]): boolean {
        const options: SpriteBoundsOptions =
            args.length === 1 && isSpriteBoundsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], size: args[1] } as SpriteBoundsOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), time: args[0], size: args[1] } as SpriteBoundsOptions)
            : (() => {
                  throw new TypeError(`inScreenBounds: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.inScreenBounds({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Return the sprite's identifier, texture, origin and initial state.
     *
     * @returns The sprite's initial state
     */
    info(): SpriteInfo {
        return this.api.info({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Return whether any sprite command is active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Whether any command is active at the time
     */
    isActive(time: number): boolean;
    /**
     * Return whether any sprite command is active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns Whether any command is active at the time
     */
    isActive(options: SpriteTimeOptions): boolean;
    /**
     * Return whether any sprite command is active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns Whether any command is active at the time
     */
    isActive(...args: unknown[]): boolean {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.isActive({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    moveEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    moveEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    moveEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`moveEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.moveEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    moveXEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    moveXEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    moveXEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`moveXEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.moveXEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    moveYEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    moveYEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    moveYEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`moveYEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.moveYEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    parameterEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    parameterEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    parameterEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`parameterEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.parameterEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    rotateEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    rotateEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    rotateEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`rotateEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.rotateEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    scaleEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    scaleEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    scaleEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`scaleEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.scaleEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    scaleVecEasingAt(time: number): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    scaleVecEasingAt(options: SpriteTimeOptions): number;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    scaleVecEasingAt(...args: unknown[]): number {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`scaleVecEasingAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.scaleVecEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Set whether the sprite is excluded from storyboard output.
     *
     * @param exclude Whether the sprite is excluded from output.
     *
     * @returns The sprite excluded flag was updated
     */
    setExclude(exclude: boolean): void;
    /**
     * Set whether the sprite is excluded from storyboard output.
     *
     * @param options Set a sprite's excluded flag.
     *
     * @returns The sprite excluded flag was updated
     */
    setExclude(options: SpriteExcludeOptions): void;
    /**
     * Set whether the sprite is excluded from storyboard output.
     *
     * @param options Set a sprite's excluded flag.
     *
     * @returns The sprite excluded flag was updated
     */
    setExclude(...args: unknown[]): void {
        const options: SpriteExcludeOptions =
            args.length === 1 && isSpriteExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as SpriteExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.setExclude({ layer: this.layer, sprite: this.sprite, ...options }));
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @returns The updated sprite state
     */
    setInitialState(): SpriteInfo;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     *
     * @returns The updated sprite state
     */
    setInitialState(additive: boolean | null): SpriteInfo;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param options The remaining options (`color`, `commandSplitThreshold`, `exclude`, `flipH`, `flipV`, `name`, `opacity`, `origin`, `position`, `rotation`, `scale`, `texturePath`).
     *
     * @returns The updated sprite state
     */
    setInitialState(additive: boolean | null, options?: Omit<SpriteInitialStateOptions, 'additive'>): SpriteInfo;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param options Update a sprite's initial state, name or exclusion flag.
     *
     * @returns The updated sprite state
     */
    setInitialState(options: SpriteInitialStateOptions): SpriteInfo;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param options Update a sprite's initial state, name or exclusion flag.
     *
     * @returns The updated sprite state
     */
    setInitialState(...args: unknown[]): SpriteInfo {
        const options: SpriteInitialStateOptions =
            args.length === 1 && isSpriteInitialStateOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SpriteInitialStateOptions)
            : args.length === 1
            ? ({ additive: args[0] } as SpriteInitialStateOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), additive: args[0] } as SpriteInitialStateOptions)
            : (() => {
                  throw new TypeError(`setInitialState: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.setInitialState({ layer: this.layer, sprite: this.sprite, ...options }));
    }

    /**
     * Set the sprite's display name.
     *
     * @param name The new sprite name.
     *
     * @returns The sprite display name was updated
     */
    setName(name: string): void;
    /**
     * Set the sprite's display name.
     *
     * @param options Set a sprite's name.
     *
     * @returns The sprite display name was updated
     */
    setName(options: SpriteNameOptions): void;
    /**
     * Set the sprite's display name.
     *
     * @param options Set a sprite's name.
     *
     * @returns The sprite display name was updated
     */
    setName(...args: unknown[]): void {
        const options: SpriteNameOptions =
            args.length === 1 && isSpriteNameOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as SpriteNameOptions)
            : (() => {
                  throw new TypeError(`setName: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.setName({ layer: this.layer, sprite: this.sprite, ...options }));
    }

    /**
     * Start a loop command group on the sprite with a count and start time.
     *
     * @param startTime The loop start time in milliseconds.
     * @param count The number of iterations.
     *
     * @returns The loop group was started on the sprite
     */
    startLoopGroup(startTime: number, count: number): void;
    /**
     * Start a loop command group on the sprite with a count and start time.
     *
     * @param options Start a loop group.
     *
     * @returns The loop group was started on the sprite
     */
    startLoopGroup(options: StartLoopGroupOptions): void;
    /**
     * Start a loop command group on the sprite with a count and start time.
     *
     * @param options Start a loop group.
     *
     * @returns The loop group was started on the sprite
     */
    startLoopGroup(...args: unknown[]): void {
        const options: StartLoopGroupOptions =
            args.length === 1 && isStartLoopGroupOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], count: args[1] } as StartLoopGroupOptions)
            : (() => {
                  throw new TypeError(`startLoopGroup: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.startLoopGroup({ layer: this.layer, sprite: this.sprite, ...options }));
    }

    /**
     * Start a trigger command group on the sprite with a name, time span and group id.
     *
     * @param name The trigger name (matches a hit object).
     * @param startTime The trigger start time in milliseconds.
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     *
     * @returns The trigger group was started on the sprite
     */
    startTriggerGroup(name: string, startTime: number, endTime: number, group: number): void;
    /**
     * Start a trigger command group on the sprite with a name, time span and group id.
     *
     * @param options Start a trigger group.
     *
     * @returns The trigger group was started on the sprite
     */
    startTriggerGroup(options: StartTriggerGroupOptions): void;
    /**
     * Start a trigger command group on the sprite with a name, time span and group id.
     *
     * @param options Start a trigger group.
     *
     * @returns The trigger group was started on the sprite
     */
    startTriggerGroup(...args: unknown[]): void {
        const options: StartTriggerGroupOptions =
            args.length === 1 && isStartTriggerGroupOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ name: args[0], startTime: args[1], endTime: args[2], group: args[3] } as StartTriggerGroupOptions)
            : (() => {
                  throw new TypeError(`startTriggerGroup: unsupported arguments`);
              })();
        withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.startTriggerGroup({ layer: this.layer, sprite: this.sprite, ...options }));
    }

    /**
     * Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled sprite state
     */
    stateAt(time: number): SpriteState;
    /**
     * Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The sampled sprite state
     */
    stateAt(options: SpriteTimeOptions): SpriteState;
    /**
     * Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The sampled sprite state
     */
    stateAt(...args: unknown[]): SpriteState {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.stateAt({ layer: this.layer, sprite: this.sprite, ...options }));
    }

    /**
     * Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
     *
     * @param time The switch time in milliseconds.
     * @param texturePath The new texture path (relative to the mapset).
     *
     * @returns The handle of the sprite showing the new texture
     */
    switchTexture(time: number, texturePath: string): Handle;
    /**
     * Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
     *
     * @param time The switch time in milliseconds.
     * @param texturePath The new texture path (relative to the mapset).
     * @param overlap How long the old sprite keeps drawing after `time`, in milliseconds.
     *
     * @returns The handle of the sprite showing the new texture
     */
    switchTexture(time: number, texturePath: string, overlap: number): Handle;
    /**
     * Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
     *
     * @param options A request to switch a sprite to another texture at a time with a hard cut.
     *
     * @returns The handle of the sprite showing the new texture
     */
    switchTexture(options: SpriteSwitchTextureOptions): Handle;
    /**
     * Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
     *
     * @param options A request to switch a sprite to another texture at a time with a hard cut.
     *
     * @returns The handle of the sprite showing the new texture
     */
    switchTexture(...args: unknown[]): Handle {
        const options: SpriteSwitchTextureOptions =
            args.length === 1 && isSpriteSwitchTextureOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ time: args[0], texturePath: args[1] } as SpriteSwitchTextureOptions)
            : args.length === 3
            ? ({ time: args[0], texturePath: args[1], overlap: args[2] } as SpriteSwitchTextureOptions)
            : (() => {
                  throw new TypeError(`switchTexture: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.switchTexture({ layer: this.layer, sprite: this.sprite, ...options }));
    }

    /**
     * Return the sprite's effective command time span.
     *
     * @returns The sprite's command time span
     */
    timeRange(): TimeRangeResult {
        return this.api.timeRange({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @returns The sprite's `.osb` text
     */
    writeOsb(): string;
    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns The sprite's `.osb` text
     */
    writeOsb(exportSettings: ExportSettings | null): string;
    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @param options Write one sprite to its `.osb` text form with writer settings.
     *
     * @returns The sprite's `.osb` text
     */
    writeOsb(options: SpriteWriteOsbOptions): string;
    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @param options Write one sprite to its `.osb` text form with writer settings.
     *
     * @returns The sprite's `.osb` text
     */
    writeOsb(...args: unknown[]): string {
        const options: SpriteWriteOsbOptions =
            args.length === 1 && isSpriteWriteOsbOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as SpriteWriteOsbOptions)
            : args.length === 1
            ? ({ exportSettings: args[0] } as SpriteWriteOsbOptions)
            : (() => {
                  throw new TypeError(`writeOsb: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => this.api.writeOsb({ layer: this.layer, sprite: this.sprite, ...options })).value;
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
     * The sprite X position at `time`.
     */
    positionXAt(time: number): number {
        return (this.stateAt(time)).position.x;
    }

    /**
     * The sprite Y position at `time`.
     */
    positionYAt(time: number): number {
        return (this.stateAt(time)).position.y;
    }

    /**
     * The sprite X scale at `time`.
     */
    scaleXAt(time: number): number {
        return (this.stateAt(time)).scale.x;
    }

    /**
     * The sprite Y scale at `time`.
     */
    scaleYAt(time: number): number {
        return (this.stateAt(time)).scale.y;
    }

    /**
     * The sprite rotation at `time` in radians.
     */
    rotationXAt(time: number): number {
        return (this.stateAt(time)).rotation;
    }

    /**
     * The sprite rotation at `time` in radians.
     */
    rotationYAt(time: number): number {
        return (this.stateAt(time)).rotation;
    }

    /**
     * The sprite X anchor offset at `time`.
     */
    anchorXAt(time: number): number {
        return (this.stateAt(time)).anchor.x;
    }

    /**
     * The sprite Y anchor offset at `time`.
     */
    anchorYAt(time: number): number {
        return (this.stateAt(time)).anchor.y;
    }

    /**
     * The sprite position at `time`.
     */
    positionAt(time: number): { x: number; y: number } {
        return (this.stateAt(time)).position;
    }

    /**
     * The sprite scale at `time`.
     */
    scaleAt(time: number): { x: number; y: number } {
        return (this.stateAt(time)).scale;
    }

    /**
     * The sprite rotation at `time` in radians.
     */
    rotationAt(time: number): number {
        return (this.stateAt(time)).rotation;
    }

    /**
     * The sprite opacity at `time`.
     */
    opacityAt(time: number): number {
        return (this.stateAt(time)).opacity;
    }

    /**
     * The sprite color at `time`.
     */
    colorAt(time: number): { r: number; g: number; b: number; a: number } {
        return (this.stateAt(time)).color;
    }

    /**
     * Whether the sprite is additive at `time`.
     */
    additiveAt(time: number): boolean {
        return (this.stateAt(time)).additive;
    }

    /**
     * Whether the sprite is horizontally flipped at `time`.
     */
    flipHAt(time: number): boolean {
        return (this.stateAt(time)).flipH;
    }

    /**
     * Whether the sprite is vertically flipped at `time`.
     */
    flipVAt(time: number): boolean {
        return (this.stateAt(time)).flipV;
    }

    /**
     * The sprite origin anchor offset at `time`.
     */
    anchorAt(time: number): { x: number; y: number } {
        return (this.stateAt(time)).anchor;
    }

    /**
     * Sets the sprite origin anchor offset from time zero.
     */
    setAnchor(anchor: { x: number; y: number }): void {
        this.anchor(0, anchor);
    }
}
