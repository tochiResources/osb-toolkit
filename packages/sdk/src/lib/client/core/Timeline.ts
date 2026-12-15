import { TimelineAPI } from '../../api/TimelineAPI';
import type { HelperOptions, TimelineOptions } from '../options';
import { isHelperOptions } from '../options';

/**
 * The osbClient `Timeline` client.
 */
export class Timeline {
    /**
     * Creates a new `Timeline` client.
     */
    constructor(private readonly api: TimelineAPI) {}

    /**
     * Returns whether `value` is a `Timeline` instance.
     */
    static instanceOf(value: unknown): value is Timeline {
        return value instanceof Timeline;
    }

    /**
     * The Timeline.add helper result
     *
     * @returns The Timeline.add helper result
     */
    async add(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.add(options)).value;
    }

    /**
     * The Timeline.allClips helper result
     *
     * @returns The Timeline.allClips helper result
     */
    async allClips(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.allClips(options)).value;
    }

    /**
     * The timeline helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The timeline helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * The timeline helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The timeline helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * The timeline helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The timeline helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * The timeline helper result
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The timeline helper result
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * The Timeline.childCount helper result
     *
     * @returns The Timeline.childCount helper result
     */
    async childCount(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.childCount(options)).value;
    }

    /**
     * The Timeline.clipCount helper result
     *
     * @returns The Timeline.clipCount helper result
     */
    async clipCount(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.clipCount(options)).value;
    }

    /**
     * The Timeline.duration helper result
     *
     * @returns The Timeline.duration helper result
     */
    async duration(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.duration(options)).value;
    }

    /**
     * The Timeline.flush helper result
     *
     * @returns The Timeline.flush helper result
     */
    async flush(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.flush(options)).value;
    }

    /**
     * The Timeline.group helper result
     *
     * @returns The Timeline.group helper result
     */
    async group(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.group(options)).value;
    }

    /**
     * The Timeline.merge helper result
     *
     * @returns The Timeline.merge helper result
     */
    async merge(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.merge(options)).value;
    }

    /**
     * The Timeline.new helper result
     *
     * @returns The Timeline.new helper result
     */
    async new(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api._new(options)).value;
    }

    /**
     * The Timeline.repeat helper result
     *
     * @returns The Timeline.repeat helper result
     */
    async repeat(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.repeat(options)).value;
    }

    /**
     * The Timeline.reverse helper result
     *
     * @returns The Timeline.reverse helper result
     */
    async reverse(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.reverse(options)).value;
    }

    /**
     * The Timeline.scale helper result
     *
     * @returns The Timeline.scale helper result
     */
    async scale(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.scale(options)).value;
    }

    /**
     * The Timeline.shift helper result
     *
     * @returns The Timeline.shift helper result
     */
    async shift(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.shift(options)).value;
    }

    /**
     * The Timeline.slice helper result
     *
     * @returns The Timeline.slice helper result
     */
    async slice(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.slice(options)).value;
    }

    /**
     * The Timeline.stagger helper result
     *
     * @returns The Timeline.stagger helper result
     */
    async stagger(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.stagger(options)).value;
    }

    /**
     * The Timeline.timeRange helper result
     *
     * @returns The Timeline.timeRange helper result
     */
    async timeRange(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.timeRange(options)).value;
    }
}
