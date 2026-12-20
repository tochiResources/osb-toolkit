import type { Configuration } from '../../../runtime';
import { HelpersAPI } from '../../../api/core/HelpersAPI';
import { syncBridgeCall } from '../../../bridge';
import type { StoryboardCommand } from '../../../models/command/StoryboardCommand';
import { CommandListResultFromJSON } from '../../../models/api/command/CommandListResult';
import { HelperRequestToJSON } from '../../../models/api/core/HelperRequest';
import { HelperResultFromJSON } from '../../../models/api/core/HelperResult';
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
    static async call(name: string): Promise<unknown>;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static async call(...args: unknown[]): Promise<unknown> {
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
        return (await new HelpersAPI(this.configuration).call(options)).value;
    }

    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static callSync(name: string): unknown;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static callSync(name: string, input: unknown): unknown;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static callSync(options: HelperOptions): unknown;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    static callSync(...args: unknown[]): unknown {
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
        return (syncBridgeCall(this.configuration, 'Helpers.call', HelperRequestToJSON(options), HelperResultFromJSON)).value;
    }

    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The transformed command list
     */
    static async commands(name: string): Promise<StoryboardCommand[]>;
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The transformed command list
     */
    static async commands(name: string, input: unknown): Promise<StoryboardCommand[]>;
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static async commands(options: HelperOptions): Promise<StoryboardCommand[]>;
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static async commands(...args: unknown[]): Promise<StoryboardCommand[]> {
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
        return (await new HelpersAPI(this.configuration).commands(options)).value;
    }

    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * Synchronous variant of `commands`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The transformed command list
     */
    static commandsSync(name: string): StoryboardCommand[];
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * Synchronous variant of `commands`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The transformed command list
     */
    static commandsSync(name: string, input: unknown): StoryboardCommand[];
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * Synchronous variant of `commands`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static commandsSync(options: HelperOptions): StoryboardCommand[];
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * Synchronous variant of `commands`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    static commandsSync(...args: unknown[]): StoryboardCommand[] {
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
        return (syncBridgeCall(this.configuration, 'Helpers.commands', HelperRequestToJSON(options), CommandListResultFromJSON)).value;
    }

    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static async keyframes(name: string): Promise<unknown>;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static async keyframes(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static async keyframes(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static async keyframes(...args: unknown[]): Promise<unknown> {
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
        return (await new HelpersAPI(this.configuration).keyframes(options)).value;
    }

    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * Synchronous variant of `keyframes`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static keyframesSync(name: string): unknown;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * Synchronous variant of `keyframes`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static keyframesSync(name: string, input: unknown): unknown;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * Synchronous variant of `keyframes`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static keyframesSync(options: HelperOptions): unknown;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * Synchronous variant of `keyframes`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static keyframesSync(...args: unknown[]): unknown {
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
        return (syncBridgeCall(this.configuration, 'Helpers.keyframes', HelperRequestToJSON(options), HelperResultFromJSON)).value;
    }
}
