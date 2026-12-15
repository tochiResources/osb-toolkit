import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { HelpersAPI } from '../../../api/HelpersAPI';
import type { StoryboardCommand } from '../../../models/StoryboardCommand';
import type { HelperOptions } from '../../options';
import { isHelperOptions } from '../../options';

/**
 * The abstract osbClient `Helpers` base client.
 */
export abstract class Helpers implements Disposable {
    /** Creates a new `Helpers` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: HelpersAPI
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
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    async call(name: string): Promise<unknown>;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a shared motion-graphics helper by name with a raw input object.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The JSON value returned by the invoked motion-graphics helper; its shape depends on the helper
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The transformed command list
     */
    async commands(name: string): Promise<StoryboardCommand[]>;
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The transformed command list
     */
    async commands(name: string, input: unknown): Promise<StoryboardCommand[]>;
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    async commands(options: HelperOptions): Promise<StoryboardCommand[]>;
    /**
     * Dispatch a storyboard command helper such as select, shift or merge by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The transformed command list
     */
    async commands(optionsOrName?: HelperOptions | string, input?: unknown): Promise<StoryboardCommand[]> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.commands(options)).value;
    }

    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    async keyframes(name: string): Promise<unknown>;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    async keyframes(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    async keyframes(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a keyframe channel helper such as flatten, scale or align by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    async keyframes(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.keyframes(options)).value;
    }
}
