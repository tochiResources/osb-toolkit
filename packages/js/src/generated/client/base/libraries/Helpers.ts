import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { HelpersAPI } from '../../../api/core/HelpersAPI';
import type { StoryboardCommand } from '../../../models/command/StoryboardCommand';
import type { HelperOptions } from '../../options';
import { isHelperOptions } from '../../options';

/**
 * The stateless osbClient `Helpers` base client.
 */
export abstract class Helpers {
    /** The stateless native bridge configuration resolved by the `Helpers` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Helpers` must be bound to a stateless native bridge.');
    }

    /** The generated `Helpers` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Helpers` must be bound to a stateless native bridge.');
    }

    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static call(name: string): unknown;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static call(name: string, input: unknown): unknown;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static call(options: HelperOptions): unknown;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static call(...args: unknown[]): unknown {
        const options: HelperOptions =
            args.length === 1 && isHelperOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as HelperOptions)
            : args.length === 2
            ? ({ name: args[0], input: args[1] } as HelperOptions)
            : (() => {
                  throw new TypeError(`call: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new HelpersAPI(this.configuration).call(options)).value;
    }

    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The transformed command list
     */
    static commands(name: string): StoryboardCommand[];
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The transformed command list
     */
    static commands(name: string, input: unknown): StoryboardCommand[];
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static commands(options: HelperOptions): StoryboardCommand[];
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static commands(...args: unknown[]): StoryboardCommand[] {
        const options: HelperOptions =
            args.length === 1 && isHelperOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as HelperOptions)
            : args.length === 2
            ? ({ name: args[0], input: args[1] } as HelperOptions)
            : (() => {
                  throw new TypeError(`commands: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new HelpersAPI(this.configuration).commands(options)).value;
    }

    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static keyframes(name: string): unknown;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static keyframes(name: string, input: unknown): unknown;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static keyframes(options: HelperOptions): unknown;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static keyframes(...args: unknown[]): unknown {
        const options: HelperOptions =
            args.length === 1 && isHelperOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as HelperOptions)
            : args.length === 2
            ? ({ name: args[0], input: args[1] } as HelperOptions)
            : (() => {
                  throw new TypeError(`keyframes: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new HelpersAPI(this.configuration).keyframes(options)).value;
    }
}
