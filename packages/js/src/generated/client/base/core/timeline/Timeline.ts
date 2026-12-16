import type { Configuration } from '../../../../runtime';
import { TimelineAPI } from '../../../../api/timeline/TimelineAPI';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { TimeRangeResult } from '../../../../models/api/timeline/TimeRangeResult';
import type { TimelineClipItem } from '../../../../models/timeline/TimelineClipItem';
import type { TimelineTree } from '../../../../models/timeline/TimelineTree';
import type { HelperOptions, TimelineAddOptions, TimelineAllClipsOptions, TimelineChildCountOptions, TimelineClipCountOptions, TimelineDurationOptions, TimelineFlushOptions, TimelineGroupOptions, TimelineMergeOptions, TimelineRepeatOptions, TimelineReverseOptions, TimelineScaleOptions, TimelineShiftOptions, TimelineSliceOptions, TimelineStaggerOptions, TimelineTimeRangeOptions } from '../../../options';
import { isHelperOptions, isTimelineAddOptions, isTimelineAllClipsOptions, isTimelineChildCountOptions, isTimelineClipCountOptions, isTimelineDurationOptions, isTimelineFlushOptions, isTimelineGroupOptions, isTimelineMergeOptions, isTimelineRepeatOptions, isTimelineReverseOptions, isTimelineScaleOptions, isTimelineShiftOptions, isTimelineSliceOptions, isTimelineStaggerOptions, isTimelineTimeRangeOptions } from '../../../options';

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
     * @param channel The channel to add as a clip.
     * @param timeline The timeline tree.
     *
     * @returns The timeline with the clip added
     */
    static async add(channel: Channel2d, timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param channel The channel to add as a clip.
     * @param timeline The timeline tree.
     * @param start The clip start time.
     *
     * @returns The timeline with the clip added
     */
    static async add(channel: Channel2d, timeline: TimelineTree, start: number | null): Promise<TimelineTree>;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param options Add a keyframe channel clip to a timeline at a start time.
     *
     * @returns The timeline with the clip added
     */
    static async add(options: TimelineAddOptions): Promise<TimelineTree>;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param options Add a keyframe channel clip to a timeline at a start time.
     *
     * @returns The timeline with the clip added
     */
    static async add(optionsOrChannel?: TimelineAddOptions | Channel2d, timeline?: TimelineTree, start?: number | null): Promise<TimelineTree> {
        const options: TimelineAddOptions = isTimelineAddOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, timeline: timeline, start: start } as TimelineAddOptions);
        return (await new TimelineAPI(this.configuration).add(options)).value;
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param timeline The timeline tree.
     *
     * @returns Every timeline clip in shared time coordinates
     */
    static async allClips(timeline: TimelineTree): Promise<TimelineClipItem[]>;
    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param options Return every clip in a timeline tree in shared time coordinates.
     *
     * @returns Every timeline clip in shared time coordinates
     */
    static async allClips(options: TimelineAllClipsOptions): Promise<TimelineClipItem[]>;
    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param options Return every clip in a timeline tree in shared time coordinates.
     *
     * @returns Every timeline clip in shared time coordinates
     */
    static async allClips(optionsOrTimeline?: TimelineAllClipsOptions | TimelineTree): Promise<TimelineClipItem[]> {
        const options: TimelineAllClipsOptions = isTimelineAllClipsOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as TimelineAllClipsOptions);
        return (await new TimelineAPI(this.configuration).allClips(options)).value;
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await new TimelineAPI(this.configuration).call(options)).value;
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param timeline The timeline tree.
     *
     * @returns The number of direct child timelines
     */
    static async childCount(timeline: TimelineTree): Promise<number>;
    /**
     * Return the number of direct child timelines.
     *
     * @param options Return the number of direct child timelines.
     *
     * @returns The number of direct child timelines
     */
    static async childCount(options: TimelineChildCountOptions): Promise<number>;
    /**
     * Return the number of direct child timelines.
     *
     * @param options Return the number of direct child timelines.
     *
     * @returns The number of direct child timelines
     */
    static async childCount(optionsOrTimeline?: TimelineChildCountOptions | TimelineTree): Promise<number> {
        const options: TimelineChildCountOptions = isTimelineChildCountOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as TimelineChildCountOptions);
        return (await new TimelineAPI(this.configuration).childCount(options)).value;
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param timeline The timeline tree.
     *
     * @returns The total number of clips in the timeline tree
     */
    static async clipCount(timeline: TimelineTree): Promise<number>;
    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param options Return the total number of clips across a timeline tree.
     *
     * @returns The total number of clips in the timeline tree
     */
    static async clipCount(options: TimelineClipCountOptions): Promise<number>;
    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param options Return the total number of clips across a timeline tree.
     *
     * @returns The total number of clips in the timeline tree
     */
    static async clipCount(optionsOrTimeline?: TimelineClipCountOptions | TimelineTree): Promise<number> {
        const options: TimelineClipCountOptions = isTimelineClipCountOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as TimelineClipCountOptions);
        return (await new TimelineAPI(this.configuration).clipCount(options)).value;
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param timeline The timeline tree.
     *
     * @returns The latest clip end time in milliseconds
     */
    static async duration(timeline: TimelineTree): Promise<number>;
    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param options Return a timeline tree's latest clip end time.
     *
     * @returns The latest clip end time in milliseconds
     */
    static async duration(options: TimelineDurationOptions): Promise<number>;
    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param options Return a timeline tree's latest clip end time.
     *
     * @returns The latest clip end time in milliseconds
     */
    static async duration(optionsOrTimeline?: TimelineDurationOptions | TimelineTree): Promise<number> {
        const options: TimelineDurationOptions = isTimelineDurationOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as TimelineDurationOptions);
        return (await new TimelineAPI(this.configuration).duration(options)).value;
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param timeline The timeline tree.
     *
     * @returns The flattened timeline tree with absolute clip times
     */
    static async flush(timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param options Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @returns The flattened timeline tree with absolute clip times
     */
    static async flush(options: TimelineFlushOptions): Promise<TimelineTree>;
    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param options Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @returns The flattened timeline tree with absolute clip times
     */
    static async flush(optionsOrTimeline?: TimelineFlushOptions | TimelineTree): Promise<TimelineTree> {
        const options: TimelineFlushOptions = isTimelineFlushOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as TimelineFlushOptions);
        return (await new TimelineAPI(this.configuration).flush(options)).value;
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param timeline The timeline tree.
     *
     * @returns The timeline with the child group added
     */
    static async group(timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param timeline The timeline tree.
     * @param child The child timeline to group.
     *
     * @returns The timeline with the child group added
     */
    static async group(timeline: TimelineTree, child: TimelineTree | null): Promise<TimelineTree>;
    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param options Add a child timeline group and return the updated timeline.
     *
     * @returns The timeline with the child group added
     */
    static async group(options: TimelineGroupOptions): Promise<TimelineTree>;
    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param options Add a child timeline group and return the updated timeline.
     *
     * @returns The timeline with the child group added
     */
    static async group(optionsOrTimeline?: TimelineGroupOptions | TimelineTree, child?: TimelineTree | null): Promise<TimelineTree> {
        const options: TimelineGroupOptions = isTimelineGroupOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline, child: child } as TimelineGroupOptions);
        return (await new TimelineAPI(this.configuration).group(options)).value;
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param other The other timeline.
     * @param timeline The timeline tree.
     *
     * @returns The timeline with the other tree overlaid
     */
    static async merge(other: TimelineTree, timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param options Overlay another timeline's clips and children onto a timeline.
     *
     * @returns The timeline with the other tree overlaid
     */
    static async merge(options: TimelineMergeOptions): Promise<TimelineTree>;
    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param options Overlay another timeline's clips and children onto a timeline.
     *
     * @returns The timeline with the other tree overlaid
     */
    static async merge(optionsOrOther?: TimelineMergeOptions | TimelineTree, timeline?: TimelineTree): Promise<TimelineTree> {
        const options: TimelineMergeOptions = isTimelineMergeOptions(optionsOrOther)
            ? optionsOrOther
            : ({ other: optionsOrOther, timeline: timeline } as TimelineMergeOptions);
        return (await new TimelineAPI(this.configuration).merge(options)).value;
    }

    /**
     * Create an empty timeline model.
     *
     * @returns An empty timeline tree
     */
    static async new(): Promise<TimelineTree> {
        return (await new TimelineAPI(this.configuration)._new({})).value;
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param timeline The timeline tree.
     *
     * @returns The repeated timeline tree
     */
    static async repeat(timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param timeline The timeline tree.
     * @param count The repeat count.
     *
     * @returns The repeated timeline tree
     */
    static async repeat(timeline: TimelineTree, count: number | null): Promise<TimelineTree>;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param timeline The timeline tree.
     * @param count The repeat count.
     * @param pingPong Whether alternating copies ping-pong.
     *
     * @returns The repeated timeline tree
     */
    static async repeat(timeline: TimelineTree, count: number | null, pingPong: boolean | null): Promise<TimelineTree>;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param options Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @returns The repeated timeline tree
     */
    static async repeat(options: TimelineRepeatOptions): Promise<TimelineTree>;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param options Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @returns The repeated timeline tree
     */
    static async repeat(optionsOrTimeline?: TimelineRepeatOptions | TimelineTree, count?: number | null, pingPong?: boolean | null): Promise<TimelineTree> {
        const options: TimelineRepeatOptions = isTimelineRepeatOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline, count: count, pingPong: pingPong } as TimelineRepeatOptions);
        return (await new TimelineAPI(this.configuration).repeat(options)).value;
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param timeline The timeline tree.
     *
     * @returns The time-reversed timeline tree
     */
    static async reverse(timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param timeline The timeline tree.
     * @param end The range end.
     *
     * @returns The time-reversed timeline tree
     */
    static async reverse(timeline: TimelineTree, end: number | null): Promise<TimelineTree>;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param timeline The timeline tree.
     * @param end The range end.
     * @param start The range start.
     *
     * @returns The time-reversed timeline tree
     */
    static async reverse(timeline: TimelineTree, end: number | null, start: number | null): Promise<TimelineTree>;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param options Reverse a timeline in time about a start and end time.
     *
     * @returns The time-reversed timeline tree
     */
    static async reverse(options: TimelineReverseOptions): Promise<TimelineTree>;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param options Reverse a timeline in time about a start and end time.
     *
     * @returns The time-reversed timeline tree
     */
    static async reverse(optionsOrTimeline?: TimelineReverseOptions | TimelineTree, end?: number | null, start?: number | null): Promise<TimelineTree> {
        const options: TimelineReverseOptions = isTimelineReverseOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline, end: end, start: start } as TimelineReverseOptions);
        return (await new TimelineAPI(this.configuration).reverse(options)).value;
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param factor The scaling factor.
     * @param timeline The timeline tree.
     *
     * @returns The time-scaled timeline tree
     */
    static async scale(factor: number, timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param factor The scaling factor.
     * @param timeline The timeline tree.
     * @param anchor The scaling anchor time.
     *
     * @returns The time-scaled timeline tree
     */
    static async scale(factor: number, timeline: TimelineTree, anchor: number | null): Promise<TimelineTree>;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param options Scale a timeline in time about an anchor by a factor.
     *
     * @returns The time-scaled timeline tree
     */
    static async scale(options: TimelineScaleOptions): Promise<TimelineTree>;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param options Scale a timeline in time about an anchor by a factor.
     *
     * @returns The time-scaled timeline tree
     */
    static async scale(optionsOrFactor?: TimelineScaleOptions | number, timeline?: TimelineTree, anchor?: number | null): Promise<TimelineTree> {
        const options: TimelineScaleOptions = isTimelineScaleOptions(optionsOrFactor)
            ? optionsOrFactor
            : ({ factor: optionsOrFactor, timeline: timeline, anchor: anchor } as TimelineScaleOptions);
        return (await new TimelineAPI(this.configuration).scale(options)).value;
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param delta The shift delta.
     * @param timeline The timeline tree.
     *
     * @returns The shifted timeline tree
     */
    static async shift(delta: number, timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param options Shift a timeline and its children by a delta in milliseconds.
     *
     * @returns The shifted timeline tree
     */
    static async shift(options: TimelineShiftOptions): Promise<TimelineTree>;
    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param options Shift a timeline and its children by a delta in milliseconds.
     *
     * @returns The shifted timeline tree
     */
    static async shift(optionsOrDelta?: TimelineShiftOptions | number, timeline?: TimelineTree): Promise<TimelineTree> {
        const options: TimelineShiftOptions = isTimelineShiftOptions(optionsOrDelta)
            ? optionsOrDelta
            : ({ delta: optionsOrDelta, timeline: timeline } as TimelineShiftOptions);
        return (await new TimelineAPI(this.configuration).shift(options)).value;
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param start The slice start.
     * @param timeline The timeline tree.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static async slice(start: number, timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param start The slice start.
     * @param timeline The timeline tree.
     * @param end The slice end.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static async slice(start: number, timeline: TimelineTree, end: number | null): Promise<TimelineTree>;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param options Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static async slice(options: TimelineSliceOptions): Promise<TimelineTree>;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param options Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static async slice(optionsOrStart?: TimelineSliceOptions | number, timeline?: TimelineTree, end?: number | null): Promise<TimelineTree> {
        const options: TimelineSliceOptions = isTimelineSliceOptions(optionsOrStart)
            ? optionsOrStart
            : ({ start: optionsOrStart, timeline: timeline, end: end } as TimelineSliceOptions);
        return (await new TimelineAPI(this.configuration).slice(options)).value;
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param step The stagger step.
     * @param timeline The timeline tree.
     *
     * @returns The staggered timeline tree
     */
    static async stagger(step: number, timeline: TimelineTree): Promise<TimelineTree>;
    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param options Offset each clip in a timeline by an index times a step.
     *
     * @returns The staggered timeline tree
     */
    static async stagger(options: TimelineStaggerOptions): Promise<TimelineTree>;
    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param options Offset each clip in a timeline by an index times a step.
     *
     * @returns The staggered timeline tree
     */
    static async stagger(optionsOrStep?: TimelineStaggerOptions | number, timeline?: TimelineTree): Promise<TimelineTree> {
        const options: TimelineStaggerOptions = isTimelineStaggerOptions(optionsOrStep)
            ? optionsOrStep
            : ({ step: optionsOrStep, timeline: timeline } as TimelineStaggerOptions);
        return (await new TimelineAPI(this.configuration).stagger(options)).value;
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param timeline The timeline tree.
     *
     * @returns The occupied start and end time, or `null` when empty
     */
    static async timeRange(timeline: TimelineTree): Promise<TimeRangeResult | null>;
    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param options Return a timeline's occupied start and end time, or null when empty.
     *
     * @returns The occupied start and end time, or `null` when empty
     */
    static async timeRange(options: TimelineTimeRangeOptions): Promise<TimeRangeResult | null>;
    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param options Return a timeline's occupied start and end time, or null when empty.
     *
     * @returns The occupied start and end time, or `null` when empty
     */
    static async timeRange(optionsOrTimeline?: TimelineTimeRangeOptions | TimelineTree): Promise<TimeRangeResult | null> {
        const options: TimelineTimeRangeOptions = isTimelineTimeRangeOptions(optionsOrTimeline)
            ? optionsOrTimeline
            : ({ timeline: optionsOrTimeline } as TimelineTimeRangeOptions);
        return (await new TimelineAPI(this.configuration).timeRange(options)).value ?? null;
    }
}
