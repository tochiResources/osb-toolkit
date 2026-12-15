import { SpriteAPI } from '../../api/SpriteAPI';
import type { Box2 } from '../../models/Box2';
import type { Color4 } from '../../models/Color4';
import type { CommandValue } from '../../models/CommandValue';
import type { Easing } from '../../models/Easing';
import type { ExportSettingsInput } from '../../models/ExportSettingsInput';
import type { OsbOrigin } from '../../models/OsbOrigin';
import type { ParameterType } from '../../models/ParameterType';
import type { SpriteCommandStats } from '../../models/SpriteCommandStats';
import type { SpriteCommandsResult } from '../../models/SpriteCommandsResult';
import type { SpriteInfo } from '../../models/SpriteInfo';
import type { SpriteState } from '../../models/SpriteState';
import type { StoryboardCommandKind } from '../../models/StoryboardCommandKind';
import type { TimeRangeResult } from '../../models/TimeRangeResult';
import type { Vector2 } from '../../models/Vector2';
import type { CommandOptions, SpriteBoundsOptions, SpriteClearCommandsOptions, SpriteClearOptions, SpriteExcludeOptions, SpriteInitialStateOptions, SpriteNameOptions, SpriteTimeOptions, SpriteWriteOsbOptions, StartLoopGroupOptions, StartTriggerGroupOptions } from '../options';
import { isCommandOptions, isSpriteBoundsOptions, isSpriteClearCommandsOptions, isSpriteClearOptions, isSpriteExcludeOptions, isSpriteInitialStateOptions, isSpriteNameOptions, isSpriteTimeOptions, isSpriteWriteOsbOptions, isStartLoopGroupOptions, isStartTriggerGroupOptions } from '../options';

/**
 * The clean `Sprite` client.
 */
export class Sprite {
    constructor(
        private readonly api: SpriteAPI,
        protected readonly layer: number,
        protected readonly sprite: number
    ) {}

    static instanceOf(value: unknown): value is Sprite {
        return value instanceof Sprite;
    }

    /**
     * Clear all commands on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(): Promise<boolean>;
    /**
     * Clear all commands on a sprite, optionally within a time range.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null): Promise<boolean>;
    /**
     * Clear all commands on a sprite, optionally within a time range.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Clear all commands on a sprite, optionally within a time range.
     *
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     * @param toTime The range end in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(cleanCut: boolean | null, fromTime: number | null, toTime: number | null): Promise<boolean>;
    /**
     * Clear all commands on a sprite, optionally within a time range.
     *
     * @param options Clear all commands on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearAllCommands(options: SpriteClearOptions): Promise<boolean>;
    async clearAllCommands(optionsOrCleanCut?: SpriteClearOptions | boolean | null, fromTime?: number | null, toTime?: number | null): Promise<boolean> {
        const options: SpriteClearOptions = isSpriteClearOptions(optionsOrCleanCut)
            ? optionsOrCleanCut
            : ({ cleanCut: optionsOrCleanCut, fromTime: fromTime, toTime: toTime } as SpriteClearOptions);
        return (await this.api.clearAllCommands({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @param kind The command kind to clear.
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind): Promise<boolean>;
    /**
     * Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @param kind The command kind to clear.
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null): Promise<boolean>;
    /**
     * Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @param kind The command kind to clear.
     * @param cleanCut Split/trim overlapping commands at the cut boundaries (default `true`).
     * @param fromTime The range start in milliseconds (unbounded when omitted).
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(kind: StoryboardCommandKind, cleanCut: boolean | null, fromTime: number | null): Promise<boolean>;
    /**
     * Clear commands of one kind on a sprite, optionally within a time range.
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
     * Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @param options Clear commands of one kind on a sprite, optionally within a time range.
     *
     * @returns Whether any commands were cleared
     */
    async clearCommands(options: SpriteClearCommandsOptions): Promise<boolean>;
    async clearCommands(optionsOrKind?: SpriteClearCommandsOptions | StoryboardCommandKind, cleanCut?: boolean | null, fromTime?: number | null, toTime?: number | null): Promise<boolean> {
        const options: SpriteClearCommandsOptions = isSpriteClearCommandsOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, cleanCut: cleanCut, fromTime: fromTime, toTime: toTime } as SpriteClearCommandsOptions);
        return (await this.api.clearCommands({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     *
     * @returns Acknowledged
     */
    async command(kind: string, startTime: number, endTime: number, easing: Easing): Promise<void>;
    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     *
     * @returns Acknowledged
     */
    async command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown): Promise<void>;
    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     *
     * @returns Acknowledged
     */
    async command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown): Promise<void>;
    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     * @param parameter The parameter kind for a `parameter` command.
     *
     * @returns Acknowledged
     */
    async command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null): Promise<void>;
    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     * @param parameter The parameter kind for a `parameter` command.
     * @param cubicBezier An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
     *
     * @returns Acknowledged
     */
    async command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: number[] | null): Promise<void>;
    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     * @param parameter The parameter kind for a `parameter` command.
     * @param cubicBezier An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
     * @param endValue A typed end value (preferred over the legacy raw `end` field).
     *
     * @returns Acknowledged
     */
    async command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: number[] | null, endValue: CommandValue | null): Promise<void>;
    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param kind The command kind (`move`, `moveX`, `moveY`, `scale`, `scaleVec`, `rotate`, `fade`, `color`, `colorHsb`, `anchor`, `parameter`, `flipH`, `flipV`, `additive`).
     * @param startTime The command start time in milliseconds.
     * @param endTime The command end time in milliseconds.
     * @param easing The easing function.
     * @param start The start value (scalar, point or color).
     * @param end The end value (scalar, point or color).
     * @param parameter The parameter kind for a `parameter` command.
     * @param cubicBezier An optional CSS-style cubic-bezier custom easing `[x1, y1, x2, y2]`.
     * @param endValue A typed end value (preferred over the legacy raw `end` field).
     * @param startValue A typed start value (preferred over the legacy raw `start` field).
     *
     * @returns Acknowledged
     */
    async command(kind: string, startTime: number, endTime: number, easing: Easing, start: unknown, end: unknown, parameter: ParameterType | null, cubicBezier: number[] | null, endValue: CommandValue | null, startValue: CommandValue | null): Promise<void>;
    /**
     * A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @param options A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @returns Acknowledged
     */
    async command(options: CommandOptions): Promise<void>;
    async command(optionsOrKind?: CommandOptions | string, startTime?: number, endTime?: number, easing?: Easing, start?: unknown, end?: unknown, parameter?: ParameterType | null, cubicBezier?: number[] | null, endValue?: CommandValue | null, startValue?: CommandValue | null): Promise<void> {
        const options: CommandOptions = isCommandOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, startTime: startTime, endTime: endTime, easing: easing, start: start, end: end, parameter: parameter, cubicBezier: cubicBezier, endValue: endValue, startValue: startValue } as CommandOptions);
        await this.api.command({ layer: this.layer, sprite: this.sprite, ...options } as Parameters<SpriteAPI['command']>[0]);
    }

    /**
     * A sprite handle pair.
     *
     * @returns The sprite's command counts, costs, bounds and diagnostics
     */
    async commandStats(): Promise<SpriteCommandStats> {
        return this.api.commandStats({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * A sprite handle pair.
     *
     * @returns The sprite's commands, loops and triggers
     */
    async commands(): Promise<SpriteCommandsResult> {
        return this.api.commands({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * A sprite handle pair.
     *
     * @returns Acknowledged
     */
    async endGroup(): Promise<void> {
        await this.api.endGroup({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * An instance screen-bounds query.
     *
     * @param size The sprite's bitmap size in pixels.
     * @param time The sample time in milliseconds.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(size: Vector2, time: number): Promise<boolean>;
    /**
     * An instance screen-bounds query.
     *
     * @param size The sprite's bitmap size in pixels.
     * @param time The sample time in milliseconds.
     * @param bounds A custom storyboard bounds rectangle (defaults to the widescreen area).
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(size: Vector2, time: number, bounds: Box2 | null): Promise<boolean>;
    /**
     * An instance screen-bounds query.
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
     * An instance screen-bounds query.
     *
     * @param options An instance screen-bounds query.
     *
     * @returns Whether the sprite's sampled bounds intersect the screen
     */
    async inScreenBounds(options: SpriteBoundsOptions): Promise<boolean>;
    async inScreenBounds(optionsOrSize?: SpriteBoundsOptions | Vector2, time?: number, bounds?: Box2 | null, originOffset?: Vector2 | null): Promise<boolean> {
        const options: SpriteBoundsOptions = isSpriteBoundsOptions(optionsOrSize)
            ? optionsOrSize
            : ({ size: optionsOrSize, time: time, bounds: bounds, originOffset: originOffset } as SpriteBoundsOptions);
        return (await this.api.inScreenBounds({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * A sprite handle pair.
     *
     * @returns The sprite's initial state
     */
    async info(): Promise<SpriteInfo> {
        return this.api.info({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * A sprite handle pair plus a sample time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns Whether any command is active at the time
     */
    async isActive(time: number): Promise<boolean>;
    /**
     * A sprite handle pair plus a sample time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns Whether any command is active at the time
     */
    async isActive(options: SpriteTimeOptions): Promise<boolean>;
    async isActive(optionsOrTime?: SpriteTimeOptions | number): Promise<boolean> {
        const options: SpriteTimeOptions = isSpriteTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as SpriteTimeOptions);
        return (await this.api.isActive({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    /**
     * Set a sprite's excluded flag.
     *
     * @param exclude Whether the sprite is excluded from output.
     *
     * @returns Acknowledged
     */
    async setExclude(exclude: boolean): Promise<void>;
    /**
     * Set a sprite's excluded flag.
     *
     * @param options Set a sprite's excluded flag.
     *
     * @returns Acknowledged
     */
    async setExclude(options: SpriteExcludeOptions): Promise<void>;
    async setExclude(optionsOrExclude?: SpriteExcludeOptions | boolean): Promise<void> {
        const options: SpriteExcludeOptions = isSpriteExcludeOptions(optionsOrExclude)
            ? optionsOrExclude
            : ({ exclude: optionsOrExclude } as SpriteExcludeOptions);
        await this.api.setExclude({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Update a sprite's initial state, name or exclusion flag.
     *
     * @returns The updated sprite state
     */
    async setInitialState(): Promise<SpriteInfo>;
    /**
     * Update a sprite's initial state, name or exclusion flag.
     *
     * @param additive The new initial additive flag.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null): Promise<SpriteInfo>;
    /**
     * Update a sprite's initial state, name or exclusion flag.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null): Promise<SpriteInfo>;
    /**
     * Update a sprite's initial state, name or exclusion flag.
     *
     * @param additive The new initial additive flag.
     * @param color The new initial color.
     * @param commandSplitThreshold The new command split threshold.
     *
     * @returns The updated sprite state
     */
    async setInitialState(additive: boolean | null, color: Color4 | null, commandSplitThreshold: number | null): Promise<SpriteInfo>;
    /**
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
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
     * Update a sprite's initial state, name or exclusion flag.
     *
     * @param options Update a sprite's initial state, name or exclusion flag.
     *
     * @returns The updated sprite state
     */
    async setInitialState(options: SpriteInitialStateOptions): Promise<SpriteInfo>;
    async setInitialState(optionsOrAdditive?: SpriteInitialStateOptions | boolean | null, color?: Color4 | null, commandSplitThreshold?: number | null, exclude?: boolean | null, flipH?: boolean | null, flipV?: boolean | null, name?: string | null, opacity?: number | null, origin?: OsbOrigin | null, position?: Vector2 | null, rotation?: number | null, scale?: Vector2 | null, texturePath?: string | null): Promise<SpriteInfo> {
        const options: SpriteInitialStateOptions = isSpriteInitialStateOptions(optionsOrAdditive)
            ? optionsOrAdditive
            : ({ additive: optionsOrAdditive, color: color, commandSplitThreshold: commandSplitThreshold, exclude: exclude, flipH: flipH, flipV: flipV, name: name, opacity: opacity, origin: origin, position: position, rotation: rotation, scale: scale, texturePath: texturePath } as SpriteInitialStateOptions);
        return this.api.setInitialState({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Set a sprite's name.
     *
     * @param name The new sprite name.
     *
     * @returns Acknowledged
     */
    async setName(name: string): Promise<void>;
    /**
     * Set a sprite's name.
     *
     * @param options Set a sprite's name.
     *
     * @returns Acknowledged
     */
    async setName(options: SpriteNameOptions): Promise<void>;
    async setName(optionsOrName?: SpriteNameOptions | string): Promise<void> {
        const options: SpriteNameOptions = isSpriteNameOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName } as SpriteNameOptions);
        await this.api.setName({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Start a loop group.
     *
     * @param startTime The loop start time in milliseconds.
     * @param count The number of iterations.
     *
     * @returns Acknowledged
     */
    async startLoopGroup(startTime: number, count: number): Promise<void>;
    /**
     * Start a loop group.
     *
     * @param options Start a loop group.
     *
     * @returns Acknowledged
     */
    async startLoopGroup(options: StartLoopGroupOptions): Promise<void>;
    async startLoopGroup(optionsOrStartTime?: StartLoopGroupOptions | number, count?: number): Promise<void> {
        const options: StartLoopGroupOptions = isStartLoopGroupOptions(optionsOrStartTime)
            ? optionsOrStartTime
            : ({ startTime: optionsOrStartTime, count: count } as StartLoopGroupOptions);
        await this.api.startLoopGroup({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * Start a trigger group.
     *
     * @param name The trigger name (matches a hit object).
     * @param startTime The trigger start time in milliseconds.
     * @param endTime The trigger end time in milliseconds.
     * @param group The trigger group index.
     *
     * @returns Acknowledged
     */
    async startTriggerGroup(name: string, startTime: number, endTime: number, group: number): Promise<void>;
    /**
     * Start a trigger group.
     *
     * @param options Start a trigger group.
     *
     * @returns Acknowledged
     */
    async startTriggerGroup(options: StartTriggerGroupOptions): Promise<void>;
    async startTriggerGroup(optionsOrName?: StartTriggerGroupOptions | string, startTime?: number, endTime?: number, group?: number): Promise<void> {
        const options: StartTriggerGroupOptions = isStartTriggerGroupOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, startTime: startTime, endTime: endTime, group: group } as StartTriggerGroupOptions);
        await this.api.startTriggerGroup({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * A sprite handle pair plus a sample time.
     *
     * @param time The sample time in milliseconds.
     *
     * @returns The sampled sprite state
     */
    async stateAt(time: number): Promise<SpriteState>;
    /**
     * A sprite handle pair plus a sample time.
     *
     * @param options A sprite handle pair plus a sample time.
     *
     * @returns The sampled sprite state
     */
    async stateAt(options: SpriteTimeOptions): Promise<SpriteState>;
    async stateAt(optionsOrTime?: SpriteTimeOptions | number): Promise<SpriteState> {
        const options: SpriteTimeOptions = isSpriteTimeOptions(optionsOrTime)
            ? optionsOrTime
            : ({ time: optionsOrTime } as SpriteTimeOptions);
        return this.api.stateAt({ layer: this.layer, sprite: this.sprite, ...options });
    }

    /**
     * A sprite handle pair.
     *
     * @returns The sprite's command time span
     */
    async timeRange(): Promise<TimeRangeResult> {
        return this.api.timeRange({ layer: this.layer, sprite: this.sprite });
    }

    /**
     * Write one sprite to its `.osb` text form with writer settings.
     *
     * @returns The sprite's `.osb` text
     */
    async writeOsb(): Promise<string>;
    /**
     * Write one sprite to its `.osb` text form with writer settings.
     *
     * @param _export Optional writer/export settings.
     *
     * @returns The sprite's `.osb` text
     */
    async writeOsb(_export: ExportSettingsInput | null): Promise<string>;
    /**
     * Write one sprite to its `.osb` text form with writer settings.
     *
     * @param options Write one sprite to its `.osb` text form with writer settings.
     *
     * @returns The sprite's `.osb` text
     */
    async writeOsb(options: SpriteWriteOsbOptions): Promise<string>;
    async writeOsb(optionsOrExport?: SpriteWriteOsbOptions | ExportSettingsInput | null): Promise<string> {
        const options: SpriteWriteOsbOptions = isSpriteWriteOsbOptions(optionsOrExport)
            ? optionsOrExport
            : ({ export: optionsOrExport } as SpriteWriteOsbOptions);
        return (await this.api.writeOsb({ layer: this.layer, sprite: this.sprite, ...options })).value;
    }

    async moveX(easing: Easing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async moveX(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async moveX(time: number, value: number): Promise<void>;
    async moveX(a: Easing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'moveX', easing: a, startTime: b, endTime: c ?? b, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'moveX', easing: 'None' as Easing, startTime: a, endTime: b, start: c, end: d });
        } else {
            await this.command({ kind: 'moveX', easing: 'None' as Easing, startTime: a, endTime: a, start: b, end: b });
        }
    }

    async moveY(easing: Easing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async moveY(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async moveY(time: number, value: number): Promise<void>;
    async moveY(a: Easing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'moveY', easing: a, startTime: b, endTime: c ?? b, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'moveY', easing: 'None' as Easing, startTime: a, endTime: b, start: c, end: d });
        } else {
            await this.command({ kind: 'moveY', easing: 'None' as Easing, startTime: a, endTime: a, start: b, end: b });
        }
    }

    async scale(easing: Easing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async scale(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async scale(time: number, value: number): Promise<void>;
    async scale(a: Easing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'scale', easing: a, startTime: b, endTime: c ?? b, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'scale', easing: 'None' as Easing, startTime: a, endTime: b, start: c, end: d });
        } else {
            await this.command({ kind: 'scale', easing: 'None' as Easing, startTime: a, endTime: a, start: b, end: b });
        }
    }

    async rotate(easing: Easing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async rotate(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async rotate(time: number, value: number): Promise<void>;
    async rotate(a: Easing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'rotate', easing: a, startTime: b, endTime: c ?? b, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'rotate', easing: 'None' as Easing, startTime: a, endTime: b, start: c, end: d });
        } else {
            await this.command({ kind: 'rotate', easing: 'None' as Easing, startTime: a, endTime: a, start: b, end: b });
        }
    }

    async fade(easing: Easing, startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async fade(startTime: number, endTime: number, start: number, end: number): Promise<void>;
    async fade(time: number, value: number): Promise<void>;
    async fade(a: Easing | number, b: number, c?: number, d?: number, e?: number): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'fade', easing: a, startTime: b, endTime: c ?? b, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'fade', easing: 'None' as Easing, startTime: a, endTime: b, start: c, end: d });
        } else {
            await this.command({ kind: 'fade', easing: 'None' as Easing, startTime: a, endTime: a, start: b, end: b });
        }
    }

    async move(easing: Easing, startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    async move(startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    async move(time: number, value: { x: number; y: number }): Promise<void>;
    async move(a: Easing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'move', easing: a, startTime: b as number, endTime: c as number, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'move', easing: 'None' as Easing, startTime: a, endTime: b as number, start: c as { x: number; y: number }, end: d });
        } else {
            await this.command({ kind: 'move', easing: 'None' as Easing, startTime: a, endTime: a, start: b as { x: number; y: number }, end: b as { x: number; y: number } });
        }
    }

    async scaleVec(easing: Easing, startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    async scaleVec(startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    async scaleVec(time: number, value: { x: number; y: number }): Promise<void>;
    async scaleVec(a: Easing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'scaleVec', easing: a, startTime: b as number, endTime: c as number, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'scaleVec', easing: 'None' as Easing, startTime: a, endTime: b as number, start: c as { x: number; y: number }, end: d });
        } else {
            await this.command({ kind: 'scaleVec', easing: 'None' as Easing, startTime: a, endTime: a, start: b as { x: number; y: number }, end: b as { x: number; y: number } });
        }
    }

    async anchor(easing: Easing, startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    async anchor(startTime: number, endTime: number, start: { x: number; y: number }, end: { x: number; y: number }): Promise<void>;
    async anchor(time: number, value: { x: number; y: number }): Promise<void>;
    async anchor(a: Easing | number, b: number | { x: number; y: number }, c?: number | { x: number; y: number }, d?: { x: number; y: number }, e?: { x: number; y: number }): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'anchor', easing: a, startTime: b as number, endTime: c as number, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'anchor', easing: 'None' as Easing, startTime: a, endTime: b as number, start: c as { x: number; y: number }, end: d });
        } else {
            await this.command({ kind: 'anchor', easing: 'None' as Easing, startTime: a, endTime: a, start: b as { x: number; y: number }, end: b as { x: number; y: number } });
        }
    }

    async color(easing: Easing, startTime: number, endTime: number, start: { r: number; g: number; b: number; a: number }, end: { r: number; g: number; b: number; a: number }): Promise<void>;
    async color(startTime: number, endTime: number, start: { r: number; g: number; b: number; a: number }, end: { r: number; g: number; b: number; a: number }): Promise<void>;
    async color(time: number, value: { r: number; g: number; b: number; a: number }): Promise<void>;
    async color(a: Easing | number, b: number | { r: number; g: number; b: number; a: number }, c?: number | { r: number; g: number; b: number; a: number }, d?: { r: number; g: number; b: number; a: number }, e?: { r: number; g: number; b: number; a: number }): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'color', easing: a, startTime: b as number, endTime: c as number, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'color', easing: 'None' as Easing, startTime: a, endTime: b as number, start: c as { r: number; g: number; b: number; a: number }, end: d });
        } else {
            await this.command({ kind: 'color', easing: 'None' as Easing, startTime: a, endTime: a, start: b as { r: number; g: number; b: number; a: number }, end: b as { r: number; g: number; b: number; a: number } });
        }
    }

    async colorHsb(easing: Easing, startTime: number, endTime: number, start: { r: number; g: number; b: number; a: number }, end: { r: number; g: number; b: number; a: number }): Promise<void>;
    async colorHsb(startTime: number, endTime: number, start: { r: number; g: number; b: number; a: number }, end: { r: number; g: number; b: number; a: number }): Promise<void>;
    async colorHsb(time: number, value: { r: number; g: number; b: number; a: number }): Promise<void>;
    async colorHsb(a: Easing | number, b: number | { r: number; g: number; b: number; a: number }, c?: number | { r: number; g: number; b: number; a: number }, d?: { r: number; g: number; b: number; a: number }, e?: { r: number; g: number; b: number; a: number }): Promise<void> {
        if (typeof a === 'string') {
            await this.command({ kind: 'colorHsb', easing: a, startTime: b as number, endTime: c as number, start: d, end: e });
        } else if (e !== undefined) {
            await this.command({ kind: 'colorHsb', easing: 'None' as Easing, startTime: a, endTime: b as number, start: c as { r: number; g: number; b: number; a: number }, end: d });
        } else {
            await this.command({ kind: 'colorHsb', easing: 'None' as Easing, startTime: a, endTime: a, start: b as { r: number; g: number; b: number; a: number }, end: b as { r: number; g: number; b: number; a: number } });
        }
    }

    async additive(startTime: number, endTime: number): Promise<void>;
    async additive(time: number): Promise<void>;
    async additive(a: number, b?: number): Promise<void> {
        await this.command({
            kind: 'parameter',
            parameter: 'Additive' as ParameterType,
            easing: 'None' as Easing,
            startTime: a,
            endTime: b ?? a,
            start: 1,
            end: 1,
        });
    }

    async flipH(startTime: number, endTime: number): Promise<void>;
    async flipH(time: number): Promise<void>;
    async flipH(a: number, b?: number): Promise<void> {
        await this.command({
            kind: 'parameter',
            parameter: 'FlipHorizontal' as ParameterType,
            easing: 'None' as Easing,
            startTime: a,
            endTime: b ?? a,
            start: 1,
            end: 1,
        });
    }

    async flipV(startTime: number, endTime: number): Promise<void>;
    async flipV(time: number): Promise<void>;
    async flipV(a: number, b?: number): Promise<void> {
        await this.command({
            kind: 'parameter',
            parameter: 'FlipVertical' as ParameterType,
            easing: 'None' as Easing,
            startTime: a,
            endTime: b ?? a,
            start: 1,
            end: 1,
        });
    }

    async parameter(easing: Easing, startTime: number, endTime: number, parameter: ParameterType): Promise<void> {
        await this.command({ kind: 'parameter', parameter, startTime, endTime, easing, start: 1, end: 1 });
    }

    async positionAt(time: number): Promise<{ x: number; y: number }> {
        return (await this.stateAt(time)).position;
    }

    async scaleAt(time: number): Promise<{ x: number; y: number }> {
        return (await this.stateAt(time)).scale;
    }

    async rotationAt(time: number): Promise<number> {
        return (await this.stateAt(time)).rotation;
    }

    async opacityAt(time: number): Promise<number> {
        return (await this.stateAt(time)).opacity;
    }

    async colorAt(time: number): Promise<{ r: number; g: number; b: number; a: number }> {
        return (await this.stateAt(time)).color;
    }

    async additiveAt(time: number): Promise<boolean> {
        return (await this.stateAt(time)).additive;
    }

    async flipHAt(time: number): Promise<boolean> {
        return (await this.stateAt(time)).flipH;
    }

    async flipVAt(time: number): Promise<boolean> {
        return (await this.stateAt(time)).flipV;
    }

    async anchorAt(time: number): Promise<{ x: number; y: number }> {
        return (await this.stateAt(time)).anchor;
    }

    async setAnchor(anchor: { x: number; y: number }): Promise<void> {
        await this.anchor(0, anchor);
    }
}
