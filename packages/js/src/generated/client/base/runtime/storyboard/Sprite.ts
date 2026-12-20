import type { Configuration } from '../../../../runtime';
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
    async additiveEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async additiveEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active additive command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async additiveEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`additiveEasingAt: unsupported arguments`);
              })();
        return (await this.api.additiveEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async anchorEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async anchorEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active anchor command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async anchorEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`anchorEasingAt: unsupported arguments`);
              })();
        return (await this.api.anchorEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(): Promise<boolean>;
    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null): Promise<boolean>;
    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param options The remaining options (`fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null, options?: Omit<SpriteClearOptions, 'cleanCut'>): Promise<boolean>;
    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param options Clear all commands on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(options: SpriteClearOptions): Promise<boolean>;
    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param options Clear all commands on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(...args: unknown[]): Promise<boolean> {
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
        return (await this.api.clearAllCommands({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param kind The command kind to clear.
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind): Promise<boolean>;
    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param kind The command kind to clear.
     * @param options The remaining options (`cleanCut`, `fromTime`, `toTime`).
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind, options?: Omit<SpriteClearCommandsOptions, 'kind'>): Promise<boolean>;
    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param options Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(options: SpriteClearCommandsOptions): Promise<boolean>;
    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param options Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(...args: unknown[]): Promise<boolean> {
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
        return (await this.api.clearCommands({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async colorEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async colorEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active color command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async colorEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`colorEasingAt: unsupported arguments`);
              })();
        return (await this.api.colorEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async colorHsbEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async colorHsbEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active colorHsb command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async colorHsbEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`colorHsbEasingAt: unsupported arguments`);
              })();
        return (await this.api.colorHsbEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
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
    async command(kind: CommandRequestKind, time: number, value: CommandValue | null): Promise<void>;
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
    async command(kind: CommandRequestKind, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): Promise<void>;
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
    async command(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null): Promise<void>;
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
    async command(kind: CommandRequestKind, easing: CommandEasing, startTime: number, endTime: number, startValue: CommandValue | null, endValue: CommandValue | null, options?: Omit<CommandOptions, 'kind' | 'easing' | 'startTime' | 'endTime' | 'start' | 'end'>): Promise<void>;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param options A sprite command with typed endpoint values.
     *
     * @returns The command was appended to the sprite
     */
    async command(options: CommandOptions): Promise<void>;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param options A sprite command with typed endpoint values.
     *
     * @returns The command was appended to the sprite
     */
    async command(...args: unknown[]): Promise<void> {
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
        await this.api.command(({ layer: this.layer, sprite: this.sprite, ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<SpriteAPI['command']>[0]);
    }

    /**
     * Return command counts, costs, bounds and diagnostics for the sprite.
     *
     * @returns The sprite's command counts, costs, bounds and diagnostics
     */
    async commandStats(): Promise<SpriteCommandStats> {
        return this.api.commandStats({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Return the sprite's top-level commands, loop groups and trigger groups.
     *
     * @returns The sprite's commands, loops and triggers
     */
    async commands(): Promise<SpriteCommandsResult> {
        return this.api.commands({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Set the sprite's static configuration (name, export flags and After Effects-style in/out points) and return its information. Output clips the commands to the in/out points like a texture switch: commands crossing a point are split there and the state at the in point is held.
     *
     * @returns The configured sprite information
     */
    async configure(options: SpriteConfigureOptions): Promise<SpriteInfo> {
        return this.api.configure({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Close the most recent loop or trigger command group on the sprite.
     *
     * @returns The active loop or trigger group was closed
     */
    async endGroup(): Promise<void> {
        await this.api.endGroup({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async fadeEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async fadeEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active fade command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async fadeEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`fadeEasingAt: unsupported arguments`);
              })();
        return (await this.api.fadeEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async flipHEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async flipHEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipH command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async flipHEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`flipHEasingAt: unsupported arguments`);
              })();
        return (await this.api.flipHEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async flipVEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async flipVEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active flipV command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async flipVEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`flipVEasingAt: unsupported arguments`);
              })();
        return (await this.api.flipVEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite's bitmap size in pixels.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(time: number, size: Vector2): Promise<boolean>;
    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param time The sample time in milliseconds.
     * @param size The sprite's bitmap size in pixels.
     * @param options The remaining options (`bounds`, `originOffset`).
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(time: number, size: Vector2, options?: Omit<SpriteBoundsOptions, 'time' | 'size'>): Promise<boolean>;
    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param options An instance screen-bounds query.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(options: SpriteBoundsOptions): Promise<boolean>;
    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param options An instance screen-bounds query.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(...args: unknown[]): Promise<boolean> {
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
        return (await this.api.inScreenBounds({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Return the sprite's identifier, texture, origin and initial state.
     *
     * @returns The sprite's initial state
     */
    async info(): Promise<SpriteInfo> {
        return this.api.info({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Return whether any sprite command is active at the requested time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Whether any command is active at the time
     */
    async isActive(time: number): Promise<boolean>;
    /**
     * Return whether any sprite command is active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns Whether any command is active at the time
     */
    async isActive(options: SpriteTimeOptions): Promise<boolean>;
    /**
     * Return whether any sprite command is active at the requested time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns Whether any command is active at the time
     */
    async isActive(...args: unknown[]): Promise<boolean> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`isActive: unsupported arguments`);
              })();
        return (await this.api.isActive({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async moveEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async moveEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active move command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async moveEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`moveEasingAt: unsupported arguments`);
              })();
        return (await this.api.moveEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async moveXEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async moveXEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveX command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async moveXEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`moveXEasingAt: unsupported arguments`);
              })();
        return (await this.api.moveXEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async moveYEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async moveYEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active moveY command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async moveYEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`moveYEasingAt: unsupported arguments`);
              })();
        return (await this.api.moveYEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async parameterEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async parameterEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active parameter command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async parameterEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`parameterEasingAt: unsupported arguments`);
              })();
        return (await this.api.parameterEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async rotateEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async rotateEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active rotate command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async rotateEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`rotateEasingAt: unsupported arguments`);
              })();
        return (await this.api.rotateEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async scaleEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async scaleEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scale command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async scaleEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`scaleEasingAt: unsupported arguments`);
              })();
        return (await this.api.scaleEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The eased normalized progress at the requested time
     */
    async scaleVecEasingAt(time: number): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async scaleVecEasingAt(options: SpriteTimeOptions): Promise<number>;
    /**
     * Sample the eased normalized progress (0..1) of the active scaleVec command on the sprite at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The eased normalized progress at the requested time
     */
    async scaleVecEasingAt(...args: unknown[]): Promise<number> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`scaleVecEasingAt: unsupported arguments`);
              })();
        return (await this.api.scaleVecEasingAt({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Set whether the sprite is excluded from storyboard output.
     *
     * @param exclude Whether the sprite is excluded from output.
     *
     * @returns The sprite excluded flag was updated
     */
    async setExclude(exclude: boolean): Promise<void>;
    /**
     * Set whether the sprite is excluded from storyboard output.
     *
     * @param options Set a sprite's excluded flag.
     *
     * @returns The sprite excluded flag was updated
     */
    async setExclude(options: SpriteExcludeOptions): Promise<void>;
    /**
     * Set whether the sprite is excluded from storyboard output.
     *
     * @param options Set a sprite's excluded flag.
     *
     * @returns The sprite excluded flag was updated
     */
    async setExclude(...args: unknown[]): Promise<void> {
        const options: SpriteExcludeOptions =
            args.length === 1 && isSpriteExcludeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ exclude: args[0] } as SpriteExcludeOptions)
            : (() => {
                  throw new TypeError(`setExclude: unsupported arguments`);
              })();
        await this.api.setExclude({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @returns The updated sprite state
     */
    async setInitialState(): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param options The remaining options (`color`, `commandSplitThreshold`, `exclude`, `flipH`, `flipV`, `name`, `opacity`, `origin`, `position`, `rotation`, `scale`, `texturePath`).
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, options?: Omit<SpriteInitialStateOptions, 'additive'>): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param options Update a sprite's initial state, name or exclusion flag.
     *
     * @returns The updated sprite state
     */
    async setInitialState(options: SpriteInitialStateOptions): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param options Update a sprite's initial state, name or exclusion flag.
     *
     * @returns The updated sprite state
     */
    async setInitialState(...args: unknown[]): Promise<SpriteInfo> {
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
        return this.api.setInitialState({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Set the sprite's display name.
     *
     * @param name The new sprite name.
     *
     * @returns The sprite display name was updated
     */
    async setName(name: string): Promise<void>;
    /**
     * Set the sprite's display name.
     *
     * @param options Set a sprite's name.
     *
     * @returns The sprite display name was updated
     */
    async setName(options: SpriteNameOptions): Promise<void>;
    /**
     * Set the sprite's display name.
     *
     * @param options Set a sprite's name.
     *
     * @returns The sprite display name was updated
     */
    async setName(...args: unknown[]): Promise<void> {
        const options: SpriteNameOptions =
            args.length === 1 && isSpriteNameOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as SpriteNameOptions)
            : (() => {
                  throw new TypeError(`setName: unsupported arguments`);
              })();
        await this.api.setName({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Start a loop command group on the sprite with a count and start time.
     *
     * @param startTime The loop start time in milliseconds.
     * @param count The number of iterations.
     *
     * @returns The loop group was started on the sprite
     */
    async startLoopGroup(startTime: number, count: number): Promise<void>;
    /**
     * Start a loop command group on the sprite with a count and start time.
     *
     * @param options Start a loop group.
     *
     * @returns The loop group was started on the sprite
     */
    async startLoopGroup(options: StartLoopGroupOptions): Promise<void>;
    /**
     * Start a loop command group on the sprite with a count and start time.
     *
     * @param options Start a loop group.
     *
     * @returns The loop group was started on the sprite
     */
    async startLoopGroup(...args: unknown[]): Promise<void> {
        const options: StartLoopGroupOptions =
            args.length === 1 && isStartLoopGroupOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ startTime: args[0], count: args[1] } as StartLoopGroupOptions)
            : (() => {
                  throw new TypeError(`startLoopGroup: unsupported arguments`);
              })();
        await this.api.startLoopGroup({ layer: this.layer, sprite: this.sprite, ...options });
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
    async startTriggerGroup(name: string, startTime: number, endTime: number, group: number): Promise<void>;
    /**
     * Start a trigger command group on the sprite with a name, time span and group id.
     *
     * @param options Start a trigger group.
     *
     * @returns The trigger group was started on the sprite
     */
    async startTriggerGroup(options: StartTriggerGroupOptions): Promise<void>;
    /**
     * Start a trigger command group on the sprite with a name, time span and group id.
     *
     * @param options Start a trigger group.
     *
     * @returns The trigger group was started on the sprite
     */
    async startTriggerGroup(...args: unknown[]): Promise<void> {
        const options: StartTriggerGroupOptions =
            args.length === 1 && isStartTriggerGroupOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ name: args[0], startTime: args[1], endTime: args[2], group: args[3] } as StartTriggerGroupOptions)
            : (() => {
                  throw new TypeError(`startTriggerGroup: unsupported arguments`);
              })();
        await this.api.startTriggerGroup({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled sprite state
     */
    async stateAt(time: number): Promise<SpriteState>;
    /**
     * Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The sampled sprite state
     */
    async stateAt(options: SpriteTimeOptions): Promise<SpriteState>;
    /**
     * Sample the sprite's position, scale, rotation, opacity, color and flags at a time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The sampled sprite state
     */
    async stateAt(...args: unknown[]): Promise<SpriteState> {
        const options: SpriteTimeOptions =
            args.length === 1 && isSpriteTimeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ time: args[0] } as SpriteTimeOptions)
            : (() => {
                  throw new TypeError(`stateAt: unsupported arguments`);
              })();
        return this.api.stateAt({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
     *
     * @param time The switch time in milliseconds.
     * @param texturePath The new texture path (relative to the mapset).
     *
     * @returns The handle of the sprite showing the new texture
     */
    async switchTexture(time: number, texturePath: string): Promise<Handle>;
    /**
     * Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
     *
     * @param time The switch time in milliseconds.
     * @param texturePath The new texture path (relative to the mapset).
     * @param overlap How long the old sprite keeps drawing after `time`, in milliseconds.
     *
     * @returns The handle of the sprite showing the new texture
     */
    async switchTexture(time: number, texturePath: string, overlap: number): Promise<Handle>;
    /**
     * Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
     *
     * @param options A request to switch a sprite to another texture at a time with a hard cut.
     *
     * @returns The handle of the sprite showing the new texture
     */
    async switchTexture(options: SpriteSwitchTextureOptions): Promise<Handle>;
    /**
     * Switch the sprite to another texture at a time with a hard cut: a new sprite continues from that time with the same transform while this one keeps only its earlier commands (plus an optional overlap).
     *
     * @param options A request to switch a sprite to another texture at a time with a hard cut.
     *
     * @returns The handle of the sprite showing the new texture
     */
    async switchTexture(...args: unknown[]): Promise<Handle> {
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
        return this.api.switchTexture({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Return the sprite's effective command time span.
     *
     * @returns The sprite's command time span
     */
    async timeRange(): Promise<TimeRangeResult> {
        return this.api.timeRange({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @returns The sprite's `.osb` text
     */
    async writeOsb(): Promise<string>;
    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @param exportSettings Optional writer/export settings.
     *
     * @returns The sprite's `.osb` text
     */
    async writeOsb(exportSettings: ExportSettings | null): Promise<string>;
    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @param options Write one sprite to its `.osb` text form with writer settings.
     *
     * @returns The sprite's `.osb` text
     */
    async writeOsb(options: SpriteWriteOsbOptions): Promise<string>;
    /**
     * Write the sprite as .osb text using optional writer settings.
     *
     * @param options Write one sprite to its `.osb` text form with writer settings.
     *
     * @returns The sprite's `.osb` text
     */
    async writeOsb(...args: unknown[]): Promise<string> {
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
        return (await this.api.writeOsb({ layer: this.layer, sprite: this.sprite, ...options })).value;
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
     * The sprite X position at `time`.
     */
    async positionXAt(time: number): Promise<number> {
        return (await this.stateAt(time)).position.x;
    }

    /**
     * The sprite Y position at `time`.
     */
    async positionYAt(time: number): Promise<number> {
        return (await this.stateAt(time)).position.y;
    }

    /**
     * The sprite X scale at `time`.
     */
    async scaleXAt(time: number): Promise<number> {
        return (await this.stateAt(time)).scale.x;
    }

    /**
     * The sprite Y scale at `time`.
     */
    async scaleYAt(time: number): Promise<number> {
        return (await this.stateAt(time)).scale.y;
    }

    /**
     * The sprite rotation at `time` in radians.
     */
    async rotationXAt(time: number): Promise<number> {
        return (await this.stateAt(time)).rotation;
    }

    /**
     * The sprite rotation at `time` in radians.
     */
    async rotationYAt(time: number): Promise<number> {
        return (await this.stateAt(time)).rotation;
    }

    /**
     * The sprite X anchor offset at `time`.
     */
    async anchorXAt(time: number): Promise<number> {
        return (await this.stateAt(time)).anchor.x;
    }

    /**
     * The sprite Y anchor offset at `time`.
     */
    async anchorYAt(time: number): Promise<number> {
        return (await this.stateAt(time)).anchor.y;
    }

    /**
     * The sprite position at `time`.
     */
    async positionAt(time: number): Promise<{ x: number; y: number }> {
        return (await this.stateAt(time)).position;
    }

    /**
     * The sprite scale at `time`.
     */
    async scaleAt(time: number): Promise<{ x: number; y: number }> {
        return (await this.stateAt(time)).scale;
    }

    /**
     * The sprite rotation at `time` in radians.
     */
    async rotationAt(time: number): Promise<number> {
        return (await this.stateAt(time)).rotation;
    }

    /**
     * The sprite opacity at `time`.
     */
    async opacityAt(time: number): Promise<number> {
        return (await this.stateAt(time)).opacity;
    }

    /**
     * The sprite color at `time`.
     */
    async colorAt(time: number): Promise<{ r: number; g: number; b: number; a: number }> {
        return (await this.stateAt(time)).color;
    }

    /**
     * Whether the sprite is additive at `time`.
     */
    async additiveAt(time: number): Promise<boolean> {
        return (await this.stateAt(time)).additive;
    }

    /**
     * Whether the sprite is horizontally flipped at `time`.
     */
    async flipHAt(time: number): Promise<boolean> {
        return (await this.stateAt(time)).flipH;
    }

    /**
     * Whether the sprite is vertically flipped at `time`.
     */
    async flipVAt(time: number): Promise<boolean> {
        return (await this.stateAt(time)).flipV;
    }

    /**
     * The sprite origin anchor offset at `time`.
     */
    async anchorAt(time: number): Promise<{ x: number; y: number }> {
        return (await this.stateAt(time)).anchor;
    }

    /**
     * Sets the sprite origin anchor offset from time zero.
     */
    async setAnchor(anchor: { x: number; y: number }): Promise<void> {
        await this.anchor(0, anchor);
    }
}
