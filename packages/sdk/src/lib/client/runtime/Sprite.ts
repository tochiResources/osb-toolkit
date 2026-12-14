import { SpriteAPI } from '../../api/SpriteAPI';
import type { Easing } from '../../models/Easing';
import type { ParameterType } from '../../models/ParameterType';
import type { SpriteInfo } from '../../models/SpriteInfo';
import type { SpriteState } from '../../models/SpriteState';
import type { CommandOptions, SpriteTimeOptions, StartLoopGroupOptions, StartTriggerGroupOptions } from '../options';
import { isCommandOptions, isSpriteTimeOptions, isStartLoopGroupOptions, isStartTriggerGroupOptions } from '../options';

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
     * @param options A sprite command. `start`/`end` are a scalar, a `Vector2`, or a `Color4` depending on `kind`.
     *
     * @returns Acknowledged
     */
    async command(options: CommandOptions): Promise<void>;
    async command(optionsOrKind?: CommandOptions | string, startTime?: number, endTime?: number, easing?: Easing, start?: unknown, end?: unknown, parameter?: ParameterType | null): Promise<void> {
        const options: CommandOptions = isCommandOptions(optionsOrKind)
            ? optionsOrKind
            : ({ kind: optionsOrKind, startTime: startTime, endTime: endTime, easing: easing, start: start, end: end, parameter: parameter } as CommandOptions);
        await this.api.command({ layer: this.layer, sprite: this.sprite, ...options } as Parameters<SpriteAPI['command']>[0]);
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
     * A sprite handle pair.
     *
     * @returns The sprite's initial state
     */
    async info(): Promise<SpriteInfo> {
        return this.api.info({ layer: this.layer, sprite: this.sprite });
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
