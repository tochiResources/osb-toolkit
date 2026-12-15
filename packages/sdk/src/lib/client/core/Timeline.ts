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
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @returns The Timeline.add helper result
     */
    async add(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.add(options)).value;
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @returns The Timeline.allClips helper result
     */
    async allClips(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.allClips(options)).value;
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The timeline helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The timeline helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The timeline helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw timeline helper by name.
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
     * Return the number of direct child timelines.
     *
     * @returns The Timeline.childCount helper result
     */
    async childCount(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.childCount(options)).value;
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @returns The Timeline.clipCount helper result
     */
    async clipCount(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.clipCount(options)).value;
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @returns The Timeline.duration helper result
     */
    async duration(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.duration(options)).value;
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @returns The Timeline.flush helper result
     */
    async flush(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.flush(options)).value;
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @returns The Timeline.group helper result
     */
    async group(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.group(options)).value;
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @returns The Timeline.merge helper result
     */
    async merge(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.merge(options)).value;
    }

    /**
     * Create an empty timeline model.
     *
     * @returns The Timeline.new helper result
     */
    async new(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api._new(options)).value;
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @returns The Timeline.repeat helper result
     */
    async repeat(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.repeat(options)).value;
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @returns The Timeline.reverse helper result
     */
    async reverse(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.reverse(options)).value;
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @returns The Timeline.scale helper result
     */
    async scale(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.scale(options)).value;
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @returns The Timeline.shift helper result
     */
    async shift(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.shift(options)).value;
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @returns The Timeline.slice helper result
     */
    async slice(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.slice(options)).value;
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @returns The Timeline.stagger helper result
     */
    async stagger(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.stagger(options)).value;
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @returns The Timeline.timeRange helper result
     */
    async timeRange(options: TimelineOptions = {}): Promise<unknown> {
        return (await this.api.timeRange(options)).value;
    }
}
