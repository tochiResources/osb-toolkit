import type { Configuration } from '../../../runtime';
import { TimelineAPI } from '../../../api/timeline/TimelineAPI';
import { syncBridgeCall } from '../../../bridge';
import type { Channel2d } from '../../../models/keyframe/Channel2d';
import type { TimeRangeResult } from '../../../models/api/timeline/TimeRangeResult';
import type { TimelineClipItem } from '../../../models/timeline/TimelineClipItem';
import type { TimelineTree } from '../../../models/timeline/TimelineTree';
import { HelperRequestToJSON } from '../../../models/api/core/HelperRequest';
import { HelperResultFromJSON } from '../../../models/api/core/HelperResult';
import { OptionalTimeRangeResultFromJSON } from '../../../models/api/timeline/OptionalTimeRangeResult';
import { ScalarResultFromJSON } from '../../../models/api/core/ScalarResult';
import { TimelineAddRequestToJSON } from '../../../models/api/timeline/TimelineAddRequest';
import { TimelineAllClipsRequestToJSON } from '../../../models/api/timeline/TimelineAllClipsRequest';
import { TimelineChildCountRequestToJSON } from '../../../models/api/timeline/TimelineChildCountRequest';
import { TimelineClipCountRequestToJSON } from '../../../models/api/timeline/TimelineClipCountRequest';
import { TimelineClipListResultFromJSON } from '../../../models/api/timeline/TimelineClipListResult';
import { TimelineDurationRequestToJSON } from '../../../models/api/timeline/TimelineDurationRequest';
import { TimelineFlushRequestToJSON } from '../../../models/api/timeline/TimelineFlushRequest';
import { TimelineGroupRequestToJSON } from '../../../models/api/timeline/TimelineGroupRequest';
import { TimelineMergeRequestToJSON } from '../../../models/api/timeline/TimelineMergeRequest';
import { TimelineRepeatRequestToJSON } from '../../../models/api/timeline/TimelineRepeatRequest';
import { TimelineResultFromJSON } from '../../../models/api/timeline/TimelineResult';
import { TimelineReverseRequestToJSON } from '../../../models/api/timeline/TimelineReverseRequest';
import { TimelineScaleRequestToJSON } from '../../../models/api/timeline/TimelineScaleRequest';
import { TimelineShiftRequestToJSON } from '../../../models/api/timeline/TimelineShiftRequest';
import { TimelineSliceRequestToJSON } from '../../../models/api/timeline/TimelineSliceRequest';
import { TimelineStaggerRequestToJSON } from '../../../models/api/timeline/TimelineStaggerRequest';
import { TimelineTimeRangeRequestToJSON } from '../../../models/api/timeline/TimelineTimeRangeRequest';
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
    static async add(timeline: TimelineTree, channel: Channel2d): Promise<TimelineTree>;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param timeline The timeline tree.
     * @param channel The channel to add as a clip.
     * @param options The remaining options (`start`).
     *
     * @returns The timeline with the clip added
     */
    static async add(timeline: TimelineTree, channel: Channel2d, options?: Omit<TimelineAddOptions, 'timeline' | 'channel'>): Promise<TimelineTree>;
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
    static async add(...args: unknown[]): Promise<TimelineTree> {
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
        return (await new TimelineAPI(this.configuration).add(options)).value;
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * Synchronous variant of `add`.
     *
     * @param timeline The timeline tree.
     * @param channel The channel to add as a clip.
     *
     * @returns The timeline with the clip added
     */
    static addSync(timeline: TimelineTree, channel: Channel2d): TimelineTree;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * Synchronous variant of `add`.
     *
     * @param timeline The timeline tree.
     * @param channel The channel to add as a clip.
     * @param options The remaining options (`start`).
     *
     * @returns The timeline with the clip added
     */
    static addSync(timeline: TimelineTree, channel: Channel2d, options?: Omit<TimelineAddOptions, 'timeline' | 'channel'>): TimelineTree;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * Synchronous variant of `add`.
     *
     * @param options Add a keyframe channel clip to a timeline at a start time.
     *
     * @returns The timeline with the clip added
     */
    static addSync(options: TimelineAddOptions): TimelineTree;
    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * Synchronous variant of `add`.
     *
     * @param options Add a keyframe channel clip to a timeline at a start time.
     *
     * @returns The timeline with the clip added
     */
    static addSync(...args: unknown[]): TimelineTree {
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
        return (syncBridgeCall(this.configuration, 'Timeline.add', TimelineAddRequestToJSON(options), TimelineResultFromJSON)).value;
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
    static async allClips(...args: unknown[]): Promise<TimelineClipItem[]> {
        const options: TimelineAllClipsOptions =
            args.length === 1 && isTimelineAllClipsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineAllClipsOptions)
            : (() => {
                  throw new TypeError(`allClips: unsupported arguments`);
              })();
        return (await new TimelineAPI(this.configuration).allClips(options)).value;
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * Synchronous variant of `allClips`.
     *
     * @param timeline The timeline tree.
     *
     * @returns Every timeline clip in shared time coordinates
     */
    static allClipsSync(timeline: TimelineTree): TimelineClipItem[];
    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * Synchronous variant of `allClips`.
     *
     * @param options Return every clip in a timeline tree in shared time coordinates.
     *
     * @returns Every timeline clip in shared time coordinates
     */
    static allClipsSync(options: TimelineAllClipsOptions): TimelineClipItem[];
    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * Synchronous variant of `allClips`.
     *
     * @param options Return every clip in a timeline tree in shared time coordinates.
     *
     * @returns Every timeline clip in shared time coordinates
     */
    static allClipsSync(...args: unknown[]): TimelineClipItem[] {
        const options: TimelineAllClipsOptions =
            args.length === 1 && isTimelineAllClipsOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineAllClipsOptions)
            : (() => {
                  throw new TypeError(`allClips: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Timeline.allClips', TimelineAllClipsRequestToJSON(options), TimelineClipListResultFromJSON)).value;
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
        return (await new TimelineAPI(this.configuration).call(options)).value;
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static callSync(name: string): unknown;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static callSync(name: string, input: unknown): unknown;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    static callSync(options: HelperOptions): unknown;
    /**
     * Dispatch a raw timeline helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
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
        return (syncBridgeCall(this.configuration, 'Timeline.call', HelperRequestToJSON(options), HelperResultFromJSON)).value;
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
    static async childCount(...args: unknown[]): Promise<number> {
        const options: TimelineChildCountOptions =
            args.length === 1 && isTimelineChildCountOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineChildCountOptions)
            : (() => {
                  throw new TypeError(`childCount: unsupported arguments`);
              })();
        return (await new TimelineAPI(this.configuration).childCount(options)).value;
    }

    /**
     * Return the number of direct child timelines.
     *
     * Synchronous variant of `childCount`.
     *
     * @param timeline The timeline tree.
     *
     * @returns The number of direct child timelines
     */
    static childCountSync(timeline: TimelineTree): number;
    /**
     * Return the number of direct child timelines.
     *
     * Synchronous variant of `childCount`.
     *
     * @param options Return the number of direct child timelines.
     *
     * @returns The number of direct child timelines
     */
    static childCountSync(options: TimelineChildCountOptions): number;
    /**
     * Return the number of direct child timelines.
     *
     * Synchronous variant of `childCount`.
     *
     * @param options Return the number of direct child timelines.
     *
     * @returns The number of direct child timelines
     */
    static childCountSync(...args: unknown[]): number {
        const options: TimelineChildCountOptions =
            args.length === 1 && isTimelineChildCountOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineChildCountOptions)
            : (() => {
                  throw new TypeError(`childCount: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Timeline.childCount', TimelineChildCountRequestToJSON(options), ScalarResultFromJSON)).value;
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
    static async clipCount(...args: unknown[]): Promise<number> {
        const options: TimelineClipCountOptions =
            args.length === 1 && isTimelineClipCountOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineClipCountOptions)
            : (() => {
                  throw new TypeError(`clipCount: unsupported arguments`);
              })();
        return (await new TimelineAPI(this.configuration).clipCount(options)).value;
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * Synchronous variant of `clipCount`.
     *
     * @param timeline The timeline tree.
     *
     * @returns The total number of clips in the timeline tree
     */
    static clipCountSync(timeline: TimelineTree): number;
    /**
     * Return the total number of clips across a timeline tree.
     *
     * Synchronous variant of `clipCount`.
     *
     * @param options Return the total number of clips across a timeline tree.
     *
     * @returns The total number of clips in the timeline tree
     */
    static clipCountSync(options: TimelineClipCountOptions): number;
    /**
     * Return the total number of clips across a timeline tree.
     *
     * Synchronous variant of `clipCount`.
     *
     * @param options Return the total number of clips across a timeline tree.
     *
     * @returns The total number of clips in the timeline tree
     */
    static clipCountSync(...args: unknown[]): number {
        const options: TimelineClipCountOptions =
            args.length === 1 && isTimelineClipCountOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineClipCountOptions)
            : (() => {
                  throw new TypeError(`clipCount: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Timeline.clipCount', TimelineClipCountRequestToJSON(options), ScalarResultFromJSON)).value;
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
    static async duration(...args: unknown[]): Promise<number> {
        const options: TimelineDurationOptions =
            args.length === 1 && isTimelineDurationOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineDurationOptions)
            : (() => {
                  throw new TypeError(`duration: unsupported arguments`);
              })();
        return (await new TimelineAPI(this.configuration).duration(options)).value;
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * Synchronous variant of `duration`.
     *
     * @param timeline The timeline tree.
     *
     * @returns The latest clip end time in milliseconds
     */
    static durationSync(timeline: TimelineTree): number;
    /**
     * Return a timeline tree's latest clip end time.
     *
     * Synchronous variant of `duration`.
     *
     * @param options Return a timeline tree's latest clip end time.
     *
     * @returns The latest clip end time in milliseconds
     */
    static durationSync(options: TimelineDurationOptions): number;
    /**
     * Return a timeline tree's latest clip end time.
     *
     * Synchronous variant of `duration`.
     *
     * @param options Return a timeline tree's latest clip end time.
     *
     * @returns The latest clip end time in milliseconds
     */
    static durationSync(...args: unknown[]): number {
        const options: TimelineDurationOptions =
            args.length === 1 && isTimelineDurationOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineDurationOptions)
            : (() => {
                  throw new TypeError(`duration: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Timeline.duration', TimelineDurationRequestToJSON(options), ScalarResultFromJSON)).value;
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
    static async flush(...args: unknown[]): Promise<TimelineTree> {
        const options: TimelineFlushOptions =
            args.length === 1 && isTimelineFlushOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineFlushOptions)
            : (() => {
                  throw new TypeError(`flush: unsupported arguments`);
              })();
        return (await new TimelineAPI(this.configuration).flush(options)).value;
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * Synchronous variant of `flush`.
     *
     * @param timeline The timeline tree.
     *
     * @returns The flattened timeline tree with absolute clip times
     */
    static flushSync(timeline: TimelineTree): TimelineTree;
    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * Synchronous variant of `flush`.
     *
     * @param options Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @returns The flattened timeline tree with absolute clip times
     */
    static flushSync(options: TimelineFlushOptions): TimelineTree;
    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * Synchronous variant of `flush`.
     *
     * @param options Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @returns The flattened timeline tree with absolute clip times
     */
    static flushSync(...args: unknown[]): TimelineTree {
        const options: TimelineFlushOptions =
            args.length === 1 && isTimelineFlushOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineFlushOptions)
            : (() => {
                  throw new TypeError(`flush: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Timeline.flush', TimelineFlushRequestToJSON(options), TimelineResultFromJSON)).value;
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
     * @param options The remaining options (`child`).
     *
     * @returns The timeline with the child group added
     */
    static async group(timeline: TimelineTree, options?: Omit<TimelineGroupOptions, 'timeline'>): Promise<TimelineTree>;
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
    static async group(...args: unknown[]): Promise<TimelineTree> {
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
        return (await new TimelineAPI(this.configuration).group(options)).value;
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * Synchronous variant of `group`.
     *
     * @param timeline The timeline tree.
     *
     * @returns The timeline with the child group added
     */
    static groupSync(timeline: TimelineTree): TimelineTree;
    /**
     * Add a child timeline group and return the updated timeline.
     *
     * Synchronous variant of `group`.
     *
     * @param timeline The timeline tree.
     * @param options The remaining options (`child`).
     *
     * @returns The timeline with the child group added
     */
    static groupSync(timeline: TimelineTree, options?: Omit<TimelineGroupOptions, 'timeline'>): TimelineTree;
    /**
     * Add a child timeline group and return the updated timeline.
     *
     * Synchronous variant of `group`.
     *
     * @param options Add a child timeline group and return the updated timeline.
     *
     * @returns The timeline with the child group added
     */
    static groupSync(options: TimelineGroupOptions): TimelineTree;
    /**
     * Add a child timeline group and return the updated timeline.
     *
     * Synchronous variant of `group`.
     *
     * @param options Add a child timeline group and return the updated timeline.
     *
     * @returns The timeline with the child group added
     */
    static groupSync(...args: unknown[]): TimelineTree {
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
        return (syncBridgeCall(this.configuration, 'Timeline.group', TimelineGroupRequestToJSON(options), TimelineResultFromJSON)).value;
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param timeline The timeline tree.
     * @param other The other timeline.
     *
     * @returns The timeline with the other tree overlaid
     */
    static async merge(timeline: TimelineTree, other: TimelineTree): Promise<TimelineTree>;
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
    static async merge(...args: unknown[]): Promise<TimelineTree> {
        const options: TimelineMergeOptions =
            args.length === 1 && isTimelineMergeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], other: args[1] } as TimelineMergeOptions)
            : (() => {
                  throw new TypeError(`merge: unsupported arguments`);
              })();
        return (await new TimelineAPI(this.configuration).merge(options)).value;
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * Synchronous variant of `merge`.
     *
     * @param timeline The timeline tree.
     * @param other The other timeline.
     *
     * @returns The timeline with the other tree overlaid
     */
    static mergeSync(timeline: TimelineTree, other: TimelineTree): TimelineTree;
    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * Synchronous variant of `merge`.
     *
     * @param options Overlay another timeline's clips and children onto a timeline.
     *
     * @returns The timeline with the other tree overlaid
     */
    static mergeSync(options: TimelineMergeOptions): TimelineTree;
    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * Synchronous variant of `merge`.
     *
     * @param options Overlay another timeline's clips and children onto a timeline.
     *
     * @returns The timeline with the other tree overlaid
     */
    static mergeSync(...args: unknown[]): TimelineTree {
        const options: TimelineMergeOptions =
            args.length === 1 && isTimelineMergeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], other: args[1] } as TimelineMergeOptions)
            : (() => {
                  throw new TypeError(`merge: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Timeline.merge', TimelineMergeRequestToJSON(options), TimelineResultFromJSON)).value;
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
     * Create an empty timeline model.
     *
     * Synchronous variant of `new`.
     *
     * @returns An empty timeline tree
     */
    static newSync(): TimelineTree {
        return (syncBridgeCall(this.configuration, 'Timeline.new', {}, TimelineResultFromJSON)).value;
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
     * @param options The remaining options (`count`, `pingPong`).
     *
     * @returns The repeated timeline tree
     */
    static async repeat(timeline: TimelineTree, options?: Omit<TimelineRepeatOptions, 'timeline'>): Promise<TimelineTree>;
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
    static async repeat(...args: unknown[]): Promise<TimelineTree> {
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
        return (await new TimelineAPI(this.configuration).repeat(options)).value;
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * Synchronous variant of `repeat`.
     *
     * @param timeline The timeline tree.
     *
     * @returns The repeated timeline tree
     */
    static repeatSync(timeline: TimelineTree): TimelineTree;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * Synchronous variant of `repeat`.
     *
     * @param timeline The timeline tree.
     * @param options The remaining options (`count`, `pingPong`).
     *
     * @returns The repeated timeline tree
     */
    static repeatSync(timeline: TimelineTree, options?: Omit<TimelineRepeatOptions, 'timeline'>): TimelineTree;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * Synchronous variant of `repeat`.
     *
     * @param options Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @returns The repeated timeline tree
     */
    static repeatSync(options: TimelineRepeatOptions): TimelineTree;
    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * Synchronous variant of `repeat`.
     *
     * @param options Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @returns The repeated timeline tree
     */
    static repeatSync(...args: unknown[]): TimelineTree {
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
        return (syncBridgeCall(this.configuration, 'Timeline.repeat', TimelineRepeatRequestToJSON(options), TimelineResultFromJSON)).value;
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
     * @param options The remaining options (`end`, `start`).
     *
     * @returns The time-reversed timeline tree
     */
    static async reverse(timeline: TimelineTree, options?: Omit<TimelineReverseOptions, 'timeline'>): Promise<TimelineTree>;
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
    static async reverse(...args: unknown[]): Promise<TimelineTree> {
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
        return (await new TimelineAPI(this.configuration).reverse(options)).value;
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * Synchronous variant of `reverse`.
     *
     * @param timeline The timeline tree.
     *
     * @returns The time-reversed timeline tree
     */
    static reverseSync(timeline: TimelineTree): TimelineTree;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * Synchronous variant of `reverse`.
     *
     * @param timeline The timeline tree.
     * @param options The remaining options (`end`, `start`).
     *
     * @returns The time-reversed timeline tree
     */
    static reverseSync(timeline: TimelineTree, options?: Omit<TimelineReverseOptions, 'timeline'>): TimelineTree;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * Synchronous variant of `reverse`.
     *
     * @param options Reverse a timeline in time about a start and end time.
     *
     * @returns The time-reversed timeline tree
     */
    static reverseSync(options: TimelineReverseOptions): TimelineTree;
    /**
     * Reverse a timeline in time about a start and end time.
     *
     * Synchronous variant of `reverse`.
     *
     * @param options Reverse a timeline in time about a start and end time.
     *
     * @returns The time-reversed timeline tree
     */
    static reverseSync(...args: unknown[]): TimelineTree {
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
        return (syncBridgeCall(this.configuration, 'Timeline.reverse', TimelineReverseRequestToJSON(options), TimelineResultFromJSON)).value;
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param timeline The timeline tree.
     * @param factor The scaling factor.
     *
     * @returns The time-scaled timeline tree
     */
    static async scale(timeline: TimelineTree, factor: number): Promise<TimelineTree>;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param timeline The timeline tree.
     * @param factor The scaling factor.
     * @param options The remaining options (`anchor`).
     *
     * @returns The time-scaled timeline tree
     */
    static async scale(timeline: TimelineTree, factor: number, options?: Omit<TimelineScaleOptions, 'timeline' | 'factor'>): Promise<TimelineTree>;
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
    static async scale(...args: unknown[]): Promise<TimelineTree> {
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
        return (await new TimelineAPI(this.configuration).scale(options)).value;
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * Synchronous variant of `scale`.
     *
     * @param timeline The timeline tree.
     * @param factor The scaling factor.
     *
     * @returns The time-scaled timeline tree
     */
    static scaleSync(timeline: TimelineTree, factor: number): TimelineTree;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * Synchronous variant of `scale`.
     *
     * @param timeline The timeline tree.
     * @param factor The scaling factor.
     * @param options The remaining options (`anchor`).
     *
     * @returns The time-scaled timeline tree
     */
    static scaleSync(timeline: TimelineTree, factor: number, options?: Omit<TimelineScaleOptions, 'timeline' | 'factor'>): TimelineTree;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Scale a timeline in time about an anchor by a factor.
     *
     * @returns The time-scaled timeline tree
     */
    static scaleSync(options: TimelineScaleOptions): TimelineTree;
    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Scale a timeline in time about an anchor by a factor.
     *
     * @returns The time-scaled timeline tree
     */
    static scaleSync(...args: unknown[]): TimelineTree {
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
        return (syncBridgeCall(this.configuration, 'Timeline.scale', TimelineScaleRequestToJSON(options), TimelineResultFromJSON)).value;
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param timeline The timeline tree.
     * @param delta The shift delta.
     *
     * @returns The shifted timeline tree
     */
    static async shift(timeline: TimelineTree, delta: number): Promise<TimelineTree>;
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
    static async shift(...args: unknown[]): Promise<TimelineTree> {
        const options: TimelineShiftOptions =
            args.length === 1 && isTimelineShiftOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], delta: args[1] } as TimelineShiftOptions)
            : (() => {
                  throw new TypeError(`shift: unsupported arguments`);
              })();
        return (await new TimelineAPI(this.configuration).shift(options)).value;
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * Synchronous variant of `shift`.
     *
     * @param timeline The timeline tree.
     * @param delta The shift delta.
     *
     * @returns The shifted timeline tree
     */
    static shiftSync(timeline: TimelineTree, delta: number): TimelineTree;
    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * Synchronous variant of `shift`.
     *
     * @param options Shift a timeline and its children by a delta in milliseconds.
     *
     * @returns The shifted timeline tree
     */
    static shiftSync(options: TimelineShiftOptions): TimelineTree;
    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * Synchronous variant of `shift`.
     *
     * @param options Shift a timeline and its children by a delta in milliseconds.
     *
     * @returns The shifted timeline tree
     */
    static shiftSync(...args: unknown[]): TimelineTree {
        const options: TimelineShiftOptions =
            args.length === 1 && isTimelineShiftOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], delta: args[1] } as TimelineShiftOptions)
            : (() => {
                  throw new TypeError(`shift: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Timeline.shift', TimelineShiftRequestToJSON(options), TimelineResultFromJSON)).value;
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param timeline The timeline tree.
     * @param start The slice start.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static async slice(timeline: TimelineTree, start: number): Promise<TimelineTree>;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param timeline The timeline tree.
     * @param start The slice start.
     * @param options The remaining options (`end`).
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static async slice(timeline: TimelineTree, start: number, options?: Omit<TimelineSliceOptions, 'timeline' | 'start'>): Promise<TimelineTree>;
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
    static async slice(...args: unknown[]): Promise<TimelineTree> {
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
        return (await new TimelineAPI(this.configuration).slice(options)).value;
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * Synchronous variant of `slice`.
     *
     * @param timeline The timeline tree.
     * @param start The slice start.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static sliceSync(timeline: TimelineTree, start: number): TimelineTree;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * Synchronous variant of `slice`.
     *
     * @param timeline The timeline tree.
     * @param start The slice start.
     * @param options The remaining options (`end`).
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static sliceSync(timeline: TimelineTree, start: number, options?: Omit<TimelineSliceOptions, 'timeline' | 'start'>): TimelineTree;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * Synchronous variant of `slice`.
     *
     * @param options Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static sliceSync(options: TimelineSliceOptions): TimelineTree;
    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * Synchronous variant of `slice`.
     *
     * @param options Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @returns The sliced sub-timeline rebased to zero
     */
    static sliceSync(...args: unknown[]): TimelineTree {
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
        return (syncBridgeCall(this.configuration, 'Timeline.slice', TimelineSliceRequestToJSON(options), TimelineResultFromJSON)).value;
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param timeline The timeline tree.
     * @param step The stagger step.
     *
     * @returns The staggered timeline tree
     */
    static async stagger(timeline: TimelineTree, step: number): Promise<TimelineTree>;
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
    static async stagger(...args: unknown[]): Promise<TimelineTree> {
        const options: TimelineStaggerOptions =
            args.length === 1 && isTimelineStaggerOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], step: args[1] } as TimelineStaggerOptions)
            : (() => {
                  throw new TypeError(`stagger: unsupported arguments`);
              })();
        return (await new TimelineAPI(this.configuration).stagger(options)).value;
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * Synchronous variant of `stagger`.
     *
     * @param timeline The timeline tree.
     * @param step The stagger step.
     *
     * @returns The staggered timeline tree
     */
    static staggerSync(timeline: TimelineTree, step: number): TimelineTree;
    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * Synchronous variant of `stagger`.
     *
     * @param options Offset each clip in a timeline by an index times a step.
     *
     * @returns The staggered timeline tree
     */
    static staggerSync(options: TimelineStaggerOptions): TimelineTree;
    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * Synchronous variant of `stagger`.
     *
     * @param options Offset each clip in a timeline by an index times a step.
     *
     * @returns The staggered timeline tree
     */
    static staggerSync(...args: unknown[]): TimelineTree {
        const options: TimelineStaggerOptions =
            args.length === 1 && isTimelineStaggerOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ timeline: args[0], step: args[1] } as TimelineStaggerOptions)
            : (() => {
                  throw new TypeError(`stagger: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Timeline.stagger', TimelineStaggerRequestToJSON(options), TimelineResultFromJSON)).value;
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
    static async timeRange(...args: unknown[]): Promise<TimeRangeResult | null> {
        const options: TimelineTimeRangeOptions =
            args.length === 1 && isTimelineTimeRangeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineTimeRangeOptions)
            : (() => {
                  throw new TypeError(`timeRange: unsupported arguments`);
              })();
        return (await new TimelineAPI(this.configuration).timeRange(options)).value ?? null;
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * Synchronous variant of `timeRange`.
     *
     * @param timeline The timeline tree.
     *
     * @returns The occupied start and end time, or `null` when empty
     */
    static timeRangeSync(timeline: TimelineTree): TimeRangeResult | null;
    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * Synchronous variant of `timeRange`.
     *
     * @param options Return a timeline's occupied start and end time, or null when empty.
     *
     * @returns The occupied start and end time, or `null` when empty
     */
    static timeRangeSync(options: TimelineTimeRangeOptions): TimeRangeResult | null;
    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * Synchronous variant of `timeRange`.
     *
     * @param options Return a timeline's occupied start and end time, or null when empty.
     *
     * @returns The occupied start and end time, or `null` when empty
     */
    static timeRangeSync(...args: unknown[]): TimeRangeResult | null {
        const options: TimelineTimeRangeOptions =
            args.length === 1 && isTimelineTimeRangeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ timeline: args[0] } as TimelineTimeRangeOptions)
            : (() => {
                  throw new TypeError(`timeRange: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Timeline.timeRange', TimelineTimeRangeRequestToJSON(options), OptionalTimeRangeResultFromJSON)).value ?? null;
    }
}
