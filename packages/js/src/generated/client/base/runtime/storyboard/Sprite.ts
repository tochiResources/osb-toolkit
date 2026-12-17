import type { Configuration } from '../../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../../bridge';
import type { SpriteAPI } from '../../../../api/storyboard/SpriteAPI';
import type { Box2 } from '../../../../models/core/Box2';
import type { Color4 } from '../../../../models/color/Color4';
import type { CommandRequestKind } from '../../../../models/command/CommandRequestKind';
import type { CommandValue } from '../../../../models/command/CommandValue';
import type { EasingValue } from '../../../../models/easing/EasingValue';
import type { ExportSettings } from '../../../../models/optimize/ExportSettings';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { ParameterType } from '../../../../models/command/ParameterType';
import type { SpriteCommandStats } from '../../../../models/storyboard/SpriteCommandStats';
import type { SpriteCommandsResult } from '../../../../models/api/storyboard/SpriteCommandsResult';
import type { SpriteInfo } from '../../../../models/storyboard/SpriteInfo';
import type { SpriteState } from '../../../../models/storyboard/SpriteState';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { CommandOptions, SpriteBoundsOptions, SpriteClearCommandsOptions, SpriteClearOptions, SpriteExcludeOptions, SpriteInitialStateOptions, SpriteNameOptions, SpriteTimeOptions, SpriteWriteOsbOptions, StartLoopGroupOptions, StartTriggerGroupOptions } from '../../../options';
import { isCommandOptions, isSpriteBoundsOptions, isSpriteClearCommandsOptions, isSpriteClearOptions, isSpriteExcludeOptions, isSpriteInitialStateOptions, isSpriteNameOptions, isSpriteTimeOptions, isSpriteWriteOsbOptions, isStartLoopGroupOptions, isStartTriggerGroupOptions } from '../../../options';
import type { CommandEasing, CubicBezierEasingInput } from '../../../options';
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
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Remove all commands from the sprite and report whether any were cleared.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     * @param toTime The range end in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null, toTime: number | null): Promise<boolean>;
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
    async clearAllCommands(optionsOrCleanCut?: SpriteClearOptions | boolean | null, fromTime?: number | null, toTime?: number | null): Promise<boolean> {
        const options: SpriteClearOptions = isSpriteClearOptions(optionsOrCleanCut)
            ? optionsOrCleanCut
            : ({ cleanCut: optionsOrCleanCut, fromTime: fromTime, toTime: toTime } as SpriteClearOptions);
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
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null): Promise<boolean>;
    /**
     * Clear sprite commands matching a kind, time range or selector.
     *
     * @param kind The command kind to clear.
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Clear sprite commands matching a kind, time range or selector.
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
    async clearCommands(optionsOrKind?: SpriteClearCommandsOptions | StoryboardCommandKind, cleanCut?: boolean | null, fromTime?: number | null, toTime?: number | null): Promise<boolean> {
        const options: SpriteClearCommandsOptions = isSpriteClearCommandsOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, cleanCut: cleanCut, fromTime: fromTime, toTime: toTime } as SpriteClearCommandsOptions);
        return (await this.api.clearCommands({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     *
     * @returns The command was appended to the sprite
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number): Promise<void>;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     *
     * @returns The command was appended to the sprite
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number, easing: CommandEasing): Promise<void>;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     *
     * @returns The command was appended to the sprite
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number, easing: CommandEasing, start: CommandValue | null): Promise<void>;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     *
     * @returns The command was appended to the sprite
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number, easing: CommandEasing, start: CommandValue | null, end: CommandValue | null): Promise<void>;
    /**
     * Append a typed sprite command such as move, scale, fade or parameter.
     *
     * @param kind The command kind.
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function or custom cubic-bezier curve.
     * @param start The typed start value (scalar, point, color or parameter).
     * @param end The typed end value (scalar, point, color or parameter).
     * @param parameter The parameter kind for a `parameter` command.
     *
     * @returns The command was appended to the sprite
     */
    async command(kind: CommandRequestKind, startTime: number, endTime: number, easing: CommandEasing, start: CommandValue | null, end: CommandValue | null, parameter: ParameterType | null): Promise<void>;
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
    async command(optionsOrKind?: CommandOptions | CommandRequestKind, startTime?: number, endTime?: number, easing?: CommandEasing, start?: CommandValue | null, end?: CommandValue | null, parameter?: ParameterType | null): Promise<void> {
        const options: CommandOptions = isCommandOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, startTime: startTime, endTime: endTime, easing: easing, start: start, end: end, parameter: parameter } as CommandOptions);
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
     * Close the most recent loop or trigger command group on the sprite.
     *
     * @returns The active loop or trigger group was closed
     */
    async endGroup(): Promise<void> {
        await this.api.endGroup({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param size The sprite's bitmap size in pixels.
     * @param time The sample time in milliseconds.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(size: Vector2, time: number): Promise<boolean>;
    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param size The sprite's bitmap size in pixels.
     * @param time The sample time in milliseconds.
     * @param bounds A custom storyboard bounds rectangle (defaults to the widescreen area).
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(size: Vector2, time: number, bounds: Box2 | null): Promise<boolean>;
    /**
     * Check whether the sprite's sampled bounds intersect the screen at a time.
     *
     * @param size The sprite's bitmap size in pixels.
     * @param time The sample time in milliseconds.
     * @param bounds A custom storyboard bounds rectangle (defaults to the widescreen area).
     * @param originOffset An additional origin offset in texture pixels.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(size: Vector2, time: number, bounds: Box2 | null, originOffset: Vector2 | null): Promise<boolean>;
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
    async inScreenBounds(optionsOrSize?: SpriteBoundsOptions | Vector2, time?: number, bounds?: Box2 | null, originOffset?: Vector2 | null): Promise<boolean> {
        const options: SpriteBoundsOptions = isSpriteBoundsOptions(optionsOrSize)
            ? optionsOrSize
            : ({ size: optionsOrSize, time: time, bounds: bounds, originOffset: originOffset } as SpriteBoundsOptions);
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
    async isActive(optionsOrTime?: SpriteTimeOptions | number): Promise<boolean> {
        const options: SpriteTimeOptions = isSpriteTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as SpriteTimeOptions);
        return (await this.api.isActive({ layer: this.layer, sprite: this.sprite, ...options })).value;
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
    async setExclude(optionsOrExclude?: SpriteExcludeOptions | boolean): Promise<void> {
        const options: SpriteExcludeOptions = isSpriteExcludeOptions(optionsOrExclude)
            ? optionsOrExclude
            : ({ exclude: optionsOrExclude } as SpriteExcludeOptions);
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
     * @param color The new initial color.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     * @param position The new initial position.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null, position: Vector2 | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     * @param position The new initial position.
     * @param rotation The new initial rotation in radians.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null, position: Vector2 | null, rotation: number | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     * @param position The new initial position.
     * @param rotation The new initial rotation in radians.
     * @param scale The new initial scale.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null, position: Vector2 | null, rotation: number | null, scale: Vector2 | null): Promise<SpriteInfo>;
    /**
     * Update the sprite's initial texture, origin, position, transform or flags.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     * @param exclude The new excluded flag.
     * @param flipH The new initial horizontal-flip flag.
     * @param flipV The new initial vertical-flip flag.
     * @param name The new sprite name.
     * @param opacity The new initial opacity in `0..=1`.
     * @param origin The new anchor origin.
     * @param position The new initial position.
     * @param rotation The new initial rotation in radians.
     * @param scale The new initial scale.
     * @param texturePath The new texture path.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null, exclude: boolean | null, flipH: boolean | null, flipV: boolean | null, name: string | null, opacity: number | null, origin: OsbOrigin | null, position: Vector2 | null, rotation: number | null, scale: Vector2 | null, texturePath: string | null): Promise<SpriteInfo>;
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
    async setInitialState(optionsOrAdditive?: SpriteInitialStateOptions | boolean | null, color?: Color4 | null, commandSplitThreshold?: number | null, exclude?: boolean | null, flipH?: boolean | null, flipV?: boolean | null, name?: string | null, opacity?: number | null, origin?: OsbOrigin | null, position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null, texturePath?: string | null): Promise<SpriteInfo> {
        const options: SpriteInitialStateOptions = isSpriteInitialStateOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, color: color, commandSplitThreshold: commandSplitThreshold, exclude: exclude, flipH: flipH, flipV: flipV, name: name, opacity: opacity, origin: origin, position: position, rotation: rotation, scale: scale, texturePath: texturePath } as SpriteInitialStateOptions);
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
    async setName(optionsOrName?: SpriteNameOptions | string): Promise<void> {
        const options: SpriteNameOptions = isSpriteNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as SpriteNameOptions);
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
    async startLoopGroup(optionsOrStartTime?: StartLoopGroupOptions | number, count?: number): Promise<void> {
        const options: StartLoopGroupOptions = isStartLoopGroupOptions(optionsOrStartTime)
            ? optionsOrStartTime
            : ({ startTime: optionsOrStartTime, count: count } as StartLoopGroupOptions);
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
    async startTriggerGroup(optionsOrName?: StartTriggerGroupOptions | string, startTime?: number, endTime?: number, group?: number): Promise<void> {
        const options: StartTriggerGroupOptions = isStartTriggerGroupOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, startTime: startTime, endTime: endTime, group: group } as StartTriggerGroupOptions);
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
    async stateAt(optionsOrTime?: SpriteTimeOptions | number): Promise<SpriteState> {
        const options: SpriteTimeOptions = isSpriteTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as SpriteTimeOptions);
        return this.api.stateAt({ layer: this.layer, sprite: this.sprite, ...options });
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
    async writeOsb(optionsOrExportSettings?: SpriteWriteOsbOptions | ExportSettings | null): Promise<string> {
        const options: SpriteWriteOsbOptions = isSpriteWriteOsbOptions(optionsOrExportSettings)
            ? optionsOrExportSettings
            : ({ exportSettings: optionsOrExportSettings } as SpriteWriteOsbOptions);
        return (await this.api.writeOsb({ layer: this.layer, sprite: this.sprite, ...options })).value;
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
