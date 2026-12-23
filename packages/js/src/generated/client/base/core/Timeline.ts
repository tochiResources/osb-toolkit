import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { TimelineAPI } from '../../../api/timeline/TimelineAPI';
import type { Channel2d } from '../../../models/keyframe/Channel2d';
import type { TimeRangeResult } from '../../../models/api/timeline/TimeRangeResult';
import type { TimelineClipItem } from '../../../models/timeline/TimelineClipItem';
import type { TimelineTree } from '../../../models/timeline/TimelineTree';
import type { HelperOptions, TimelineAddOptions, TimelineAllClipsOptions, TimelineChildCountOptions, TimelineClipCountOptions, TimelineDurationOptions, TimelineFlushOptions, TimelineGroupOptions, TimelineMergeOptions, TimelineRepeatOptions, TimelineReverseOptions, TimelineScaleOptions, TimelineShiftOptions, TimelineSliceOptions, TimelineStaggerOptions, TimelineTimeRangeOptions } from '../../options';
import { isHelperOptions, isTimelineAddOptions, isTimelineAllClipsOptions, isTimelineChildCountOptions, isTimelineClipCountOptions, isTimelineDurationOptions, isTimelineFlushOptions, isTimelineGroupOptions, isTimelineMergeOptions, isTimelineRepeatOptions, isTimelineReverseOptions, isTimelineScaleOptions, isTimelineShiftOptions, isTimelineSliceOptions, isTimelineStaggerOptions, isTimelineTimeRangeOptions } from '../../options';

/**
 * The stateless osbClient `Timeline` base client.
 */
export abstract class Timeline {
    /** The stateless native bridge configuration resolved by the `Timeline` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Timeline` must be bound to a stateless native bridge.');
    }

    /** The generated `Timeline` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Timeline` must be bound to a stateless native bridge.');
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param timeline The timeline tree.
     * @param channel The channel to add as a clip.
     *
     * @returns The timeline with the clip added
     */
    static add(timeline: TimelineTree, channel: Channel2d): TimelineTree;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param timeline The timeline tree.
     * @param channel The channel to add as a clip.
     * @param options The remaining options (`start`).
     *
     * @returns The timeline with the clip added
     */
    static add(timeline: TimelineTree, channel: Channel2d, options?: Omit<TimelineAddOptions, 'timeline' | 'channel'>): TimelineTree;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param options Add a keyframe channel clip to a timeline at a start time.
     *
     * @returns The timeline with the clip added
     */
    static add(options: TimelineAddOptions): TimelineTree;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param options Add a keyframe channel clip to a timeline at a start time.
     *
     * @returns The timeline with the clip added
     */
    static add(...args: unknown[]): TimelineTree {
        const options: TimelineAddOptions =
            args.length === 1 && isTimelineAddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], channel: args[1] } as TimelineAddOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), timeline: args[0], channel: args[1] } as TimelineAddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).add(options)).value;
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param timeline The timeline tree.
     *
     * @returns Every timeline clip in shared time coordinates
     */
    static allClips(timeline: TimelineTree): TimelineClipItem[];
    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param options Return every clip in a timeline tree in shared time coordinates.
     *
     * @returns Every timeline clip in shared time coordinates
     */
    static allClips(options: TimelineAllClipsOptions): TimelineClipItem[];
    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param options Return every clip in a timeline tree in shared time coordinates.
     *
     * @returns Every timeline clip in shared time coordinates
     */
    static allClips(...args: unknown[]): TimelineClipItem[] {
        const options: TimelineAllClipsOptions =
            args.length === 1 && isTimelineAllClipsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineAllClipsOptions)
            : (() => {
                  throw new TypeError(`allClips: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).allClips(options)).value;
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static call(name: string): unknown;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static call(name: string, input: unknown): unknown;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static call(options: HelperOptions): unknown;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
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
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).call(options)).value;
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param timeline The timeline tree.
     *
     * @returns The number of direct child timelines
     */
    static childCount(timeline: TimelineTree): number;
    /**
     * Return the number of direct child timelines.
     *
     * @param options Return the number of direct child timelines.
     *
     * @returns The number of direct child timelines
     */
    static childCount(options: TimelineChildCountOptions): number;
    /**
     * Return the number of direct child timelines.
     *
     * @param options Return the number of direct child timelines.
     *
     * @returns The number of direct child timelines
     */
    static childCount(...args: unknown[]): number {
        const options: TimelineChildCountOptions =
            args.length === 1 && isTimelineChildCountOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineChildCountOptions)
            : (() => {
                  throw new TypeError(`childCount: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).childCount(options)).value;
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param timeline The timeline tree.
     *
     * @returns The total number of clips in the timeline tree
     */
    static clipCount(timeline: TimelineTree): number;
    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param options Return the total number of clips across a timeline tree.
     *
     * @returns The total number of clips in the timeline tree
     */
    static clipCount(options: TimelineClipCountOptions): number;
    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param options Return the total number of clips across a timeline tree.
     *
     * @returns The total number of clips in the timeline tree
     */
    static clipCount(...args: unknown[]): number {
        const options: TimelineClipCountOptions =
            args.length === 1 && isTimelineClipCountOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineClipCountOptions)
            : (() => {
                  throw new TypeError(`clipCount: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).clipCount(options)).value;
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param timeline The timeline tree.
     *
     * @returns The latest clip end time in milliseconds
     */
    static duration(timeline: TimelineTree): number;
    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param options Return a timeline tree's latest clip end time.
     *
     * @returns The latest clip end time in milliseconds
     */
    static duration(options: TimelineDurationOptions): number;
    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param options Return a timeline tree's latest clip end time.
     *
     * @returns The latest clip end time in milliseconds
     */
    static duration(...args: unknown[]): number {
        const options: TimelineDurationOptions =
            args.length === 1 && isTimelineDurationOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineDurationOptions)
            : (() => {
                  throw new TypeError(`duration: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).duration(options)).value;
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param timeline The timeline tree.
     *
     * @returns The flattened timeline tree with absolute clip times
     */
    static flush(timeline: TimelineTree): TimelineTree;
    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param options Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @returns The flattened timeline tree with absolute clip times
     */
    static flush(options: TimelineFlushOptions): TimelineTree;
    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param options Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @returns The flattened timeline tree with absolute clip times
     */
    static flush(...args: unknown[]): TimelineTree {
        const options: TimelineFlushOptions =
            args.length === 1 && isTimelineFlushOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineFlushOptions)
            : (() => {
                  throw new TypeError(`flush: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).flush(options)).value;
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param timeline The timeline tree.
     *
     * @returns The timeline with the child group added
     */
    static group(timeline: TimelineTree): TimelineTree;
    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param timeline The timeline tree.
     * @param options The remaining options (`child`).
     *
     * @returns The timeline with the child group added
     */
    static group(timeline: TimelineTree, options?: Omit<TimelineGroupOptions, 'timeline'>): TimelineTree;
    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param options Add a child timeline group and return the updated timeline.
     *
     * @returns The timeline with the child group added
     */
    static group(options: TimelineGroupOptions): TimelineTree;
    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param options Add a child timeline group and return the updated timeline.
     *
     * @returns The timeline with the child group added
     */
    static group(...args: unknown[]): TimelineTree {
        const options: TimelineGroupOptions =
            args.length === 1 && isTimelineGroupOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineGroupOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), timeline: args[0] } as TimelineGroupOptions)
            : (() => {
                  throw new TypeError(`group: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).group(options)).value;
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param timeline The timeline tree.
     * @param other The other timeline.
     *
     * @returns The timeline with the other tree overlaid
     */
    static merge(timeline: TimelineTree, other: TimelineTree): TimelineTree;
    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param options Overlay another timeline's clips and children onto a timeline.
     *
     * @returns The timeline with the other tree overlaid
     */
    static merge(options: TimelineMergeOptions): TimelineTree;
    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param options Overlay another timeline's clips and children onto a timeline.
     *
     * @returns The timeline with the other tree overlaid
     */
    static merge(...args: unknown[]): TimelineTree {
        const options: TimelineMergeOptions =
            args.length === 1 && isTimelineMergeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], other: args[1] } as TimelineMergeOptions)
            : (() => {
                  throw new TypeError(`merge: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).merge(options)).value;
    }

    /**
     * Create an empty timeline model.
     *
     * @returns An empty timeline tree
     */
    static new(): TimelineTree {
        return new TimelineAPI(this.configuration)._new({}).value;
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param timeline The timeline tree.
     *
     * @returns The repeated timeline tree
     */
    static repeat(timeline: TimelineTree): TimelineTree;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param timeline The timeline tree.
     * @param options The remaining options (`count`, `pingPong`).
     *
     * @returns The repeated timeline tree
     */
    static repeat(timeline: TimelineTree, options?: Omit<TimelineRepeatOptions, 'timeline'>): TimelineTree;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param options Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @returns The repeated timeline tree
     */
    static repeat(options: TimelineRepeatOptions): TimelineTree;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param options Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @returns The repeated timeline tree
     */
    static repeat(...args: unknown[]): TimelineTree {
        const options: TimelineRepeatOptions =
            args.length === 1 && isTimelineRepeatOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineRepeatOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), timeline: args[0] } as TimelineRepeatOptions)
            : (() => {
                  throw new TypeError(`repeat: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).repeat(options)).value;
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param timeline The timeline tree.
     *
     * @returns The time-reversed timeline tree
     */
    static reverse(timeline: TimelineTree): TimelineTree;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param timeline The timeline tree.
     * @param options The remaining options (`end`, `start`).
     *
     * @returns The time-reversed timeline tree
     */
    static reverse(timeline: TimelineTree, options?: Omit<TimelineReverseOptions, 'timeline'>): TimelineTree;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param options Reverse a timeline in time about a start and end time.
     *
     * @returns The time-reversed timeline tree
     */
    static reverse(options: TimelineReverseOptions): TimelineTree;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param options Reverse a timeline in time about a start and end time.
     *
     * @returns The time-reversed timeline tree
     */
    static reverse(...args: unknown[]): TimelineTree {
        const options: TimelineReverseOptions =
            args.length === 1 && isTimelineReverseOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineReverseOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), timeline: args[0] } as TimelineReverseOptions)
            : (() => {
                  throw new TypeError(`reverse: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).reverse(options)).value;
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param timeline The timeline tree.
     * @param factor The scaling factor.
     *
     * @returns The time-scaled timeline tree
     */
    static scale(timeline: TimelineTree, factor: number): TimelineTree;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param timeline The timeline tree.
     * @param factor The scaling factor.
     * @param options The remaining options (`anchor`).
     *
     * @returns The time-scaled timeline tree
     */
    static scale(timeline: TimelineTree, factor: number, options?: Omit<TimelineScaleOptions, 'timeline' | 'factor'>): TimelineTree;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param options Scale a timeline in time about an anchor by a factor.
     *
     * @returns The time-scaled timeline tree
     */
    static scale(options: TimelineScaleOptions): TimelineTree;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param options Scale a timeline in time about an anchor by a factor.
     *
     * @returns The time-scaled timeline tree
     */
    static scale(...args: unknown[]): TimelineTree {
        const options: TimelineScaleOptions =
            args.length === 1 && isTimelineScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], factor: args[1] } as TimelineScaleOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), timeline: args[0], factor: args[1] } as TimelineScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).scale(options)).value;
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param timeline The timeline tree.
     * @param delta The shift delta.
     *
     * @returns The shifted timeline tree
     */
    static shift(timeline: TimelineTree, delta: number): TimelineTree;
    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param options Shift a timeline and its children by a delta in milliseconds.
     *
     * @returns The shifted timeline tree
     */
    static shift(options: TimelineShiftOptions): TimelineTree;
    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param options Shift a timeline and its children by a delta in milliseconds.
     *
     * @returns The shifted timeline tree
     */
    static shift(...args: unknown[]): TimelineTree {
        const options: TimelineShiftOptions =
            args.length === 1 && isTimelineShiftOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], delta: args[1] } as TimelineShiftOptions)
            : (() => {
                  throw new TypeError(`shift: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).shift(options)).value;
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param timeline The timeline tree.
     * @param start The slice start.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static slice(timeline: TimelineTree, start: number): TimelineTree;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param timeline The timeline tree.
     * @param start The slice start.
     * @param options The remaining options (`end`).
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static slice(timeline: TimelineTree, start: number, options?: Omit<TimelineSliceOptions, 'timeline' | 'start'>): TimelineTree;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param options Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static slice(options: TimelineSliceOptions): TimelineTree;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param options Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static slice(...args: unknown[]): TimelineTree {
        const options: TimelineSliceOptions =
            args.length === 1 && isTimelineSliceOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], start: args[1] } as TimelineSliceOptions)
            : args.length === 3
            ? ({ ...(args[2] as object | undefined), timeline: args[0], start: args[1] } as TimelineSliceOptions)
            : (() => {
                  throw new TypeError(`slice: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).slice(options)).value;
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param timeline The timeline tree.
     * @param step The stagger step.
     *
     * @returns The staggered timeline tree
     */
    static stagger(timeline: TimelineTree, step: number): TimelineTree;
    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param options Offset each clip in a timeline by an index times a step.
     *
     * @returns The staggered timeline tree
     */
    static stagger(options: TimelineStaggerOptions): TimelineTree;
    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param options Offset each clip in a timeline by an index times a step.
     *
     * @returns The staggered timeline tree
     */
    static stagger(...args: unknown[]): TimelineTree {
        const options: TimelineStaggerOptions =
            args.length === 1 && isTimelineStaggerOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], step: args[1] } as TimelineStaggerOptions)
            : (() => {
                  throw new TypeError(`stagger: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).stagger(options)).value;
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param timeline The timeline tree.
     *
     * @returns The occupied start and end time, or `null` when empty
     */
    static timeRange(timeline: TimelineTree): TimeRangeResult | null;
    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param options Return a timeline's occupied start and end time, or null when empty.
     *
     * @returns The occupied start and end time, or `null` when empty
     */
    static timeRange(options: TimelineTimeRangeOptions): TimeRangeResult | null;
    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param options Return a timeline's occupied start and end time, or null when empty.
     *
     * @returns The occupied start and end time, or `null` when empty
     */
    static timeRange(...args: unknown[]): TimeRangeResult | null {
        const options: TimelineTimeRangeOptions =
            args.length === 1 && isTimelineTimeRangeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineTimeRangeOptions)
            : (() => {
                  throw new TypeError(`timeRange: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new TimelineAPI(this.configuration).timeRange(options)).value ?? null;
    }
}
