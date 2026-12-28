import type { EasingValue, StoryboardCommand, StoryboardCommandKind } from '../../generated';
import { callHelper } from './call';

/** What `Helpers.command` filters/quantizes on. */
export interface CommandSelector {
    /** Restrict to one command kind. */
    kind?: StoryboardCommandKind;
    /** Keep commands overlapping `start`. */
    start?: number;
    /** Keep commands overlapping `end`. */
    end?: number;
}

/** The 2D command-list utilities. */
export abstract class CommandHelpers {
    /**
     * Calls any command helper by name with a raw input object.
     */

    static call<T = unknown>(name: string, input?: unknown): T {
        return callHelper<T>(`command.${name}`, input);
    }

    /**
     * Selects a timeframe (and/or kind) of commands without mutating the source.
     */

    static selectCommands(
        commands: StoryboardCommand[],
        selector: CommandSelector = {}
    ): StoryboardCommand[] {
        return callHelper('command.selectCommands', { commands, ...selector });
    }

    /**
     * Moves a command set in time by `delta` ms.
     */

    static shiftCommands(commands: StoryboardCommand[], delta: number): StoryboardCommand[] {
        return callHelper('command.shiftCommands', { commands, delta });
    }

    /**
     * Stretches a command set in time about `anchor` by `factor`.
     */

    static scaleCommands(
        commands: StoryboardCommand[],
        factor: number,
        anchor: number = 0
    ): StoryboardCommand[] {
        return callHelper('command.scaleCommands', { commands, factor, anchor });
    }

    /**
     * Reverses a command set in time about `[start, end]`.
     */

    static reverseCommands(
        commands: StoryboardCommand[],
        start: number,
        end: number
    ): StoryboardCommand[] {
        return callHelper('command.reverseCommands', { commands, start, end });
    }

    /**
     * Merges adjacent commands that are continuous in time and value.
     */

    static mergeCommands(
        commands: StoryboardCommand[],
        tolerance: number = 0
    ): StoryboardCommand[] {
        return callHelper('command.mergeCommands', { commands, tolerance });
    }

    /**
     * Splits commands spanning `at` into two linear pieces.
     */

    static splitCommands(commands: StoryboardCommand[], at: number): StoryboardCommand[] {
        return callHelper('command.splitCommands', { commands, at });
    }

    /**
     * Collapses a command channel to a constant.
     */

    static flattenCommands(
        commands: StoryboardCommand[],
        options: {
            kind?: StoryboardCommandKind;
            mode?: 'mean' | 'first' | 'last' | 'value';
            value?: number;
        } = {}
    ): StoryboardCommand[] {
        return callHelper('command.flattenCommands', { commands, ...options });
    }

    /**
     * Seeded jitter of command values.
     */

    static randomizeCommands(
        commands: StoryboardCommand[],
        options: { min?: number; max?: number; seed?: number } = {}
    ): StoryboardCommand[] {
        return callHelper('command.randomizeCommands', { commands, ...options });
    }

    /**
     * Keeps the commands matching a kind/time selector.
     */

    static filterCommands(
        commands: StoryboardCommand[],
        selector: CommandSelector = {}
    ): StoryboardCommand[] {
        return callHelper('command.filterCommands', { commands, ...selector });
    }

    /**
     * Removes the commands matching a kind/time selector.
     */

    static removeCommands(
        commands: StoryboardCommand[],
        selector: CommandSelector = {}
    ): StoryboardCommand[] {
        return callHelper('command.removeCommands', { commands, ...selector });
    }

    /**
     * Applies a scalar value transform (`value * scale + offset`) to every command.
     */

    static mapCommands(
        commands: StoryboardCommand[],
        options: { valueScale?: number; valueOffset?: number } = {}
    ): StoryboardCommand[] {
        return callHelper('command.mapCommands', { commands, ...options });
    }

    /**
     * Clones a command set `count` times, each copy shifted by `offset` ms.
     */

    static duplicateCommands(
        commands: StoryboardCommand[],
        options: { offset?: number; count?: number } = {}
    ): StoryboardCommand[] {
        return callHelper('command.duplicateCommands', { commands, ...options });
    }

    /**
     * Snaps command times to a beat grid (and values to `valueStep`).
     */

    static alignCommands(
        commands: StoryboardCommand[],
        options: { beat?: number; offset?: number; subdivision?: number; valueStep?: number } = {}
    ): StoryboardCommand[] {
        return callHelper('command.alignCommands', { commands, ...options });
    }

    /**
     * Rounds command times/values to a step.
     */

    static quantizeCommands(
        commands: StoryboardCommand[],
        options: { timeStep?: number; valueStep?: number } = {}
    ): StoryboardCommand[] {
        return callHelper('command.quantizeCommands', { commands, ...options });
    }

    /**
     * Sets an easing on every command (apply an easing to a whole group/scene).
     */

    static setEasing(commands: StoryboardCommand[], easing: EasingValue): StoryboardCommand[] {
        return callHelper('command.setEasing', { commands, easing });
    }

    /**
     * Re-eases a command channel with a named easing, resolving it into commands.
     */

    static applyEasing(
        commands: StoryboardCommand[],
        kind: StoryboardCommandKind,
        easing: EasingValue,
        samples: number = 8
    ): StoryboardCommand[] {
        return callHelper('command.applyEasing', { commands, kind, easing, samples });
    }

    /**
     * Re-eases a command channel with a cubic-bezier, resolving it into commands.
     */

    static applyBezier(
        commands: StoryboardCommand[],
        kind: StoryboardCommandKind,
        x1: number,
        y1: number,
        x2: number,
        y2: number,
        samples: number = 8
    ): StoryboardCommand[] {
        return callHelper('command.applyBezier', { commands, kind, x1, y1, x2, y2, samples });
    }
}

/** Builds the 2D command-list helper client. */
