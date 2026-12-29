import type { Channel2d, TimelineClipItem, TimelineTree } from '../../generated';
import { callHelper } from './call';

/**
 * The timeline sandbox: author motion as a sequence of clips - grouped
 * into sub-timelines where useful - and `flush` it to resolved channels.
 */
export abstract class TimelineHelpers {
    /**
     * The timeline's total duration.
     */

    static duration(tl: TimelineTree): number {
        return callHelper('timeline.durationOf', { timeline: tl });
    }

    /**
     * The timeline's occupied `[start, end]` range, or `null`.
     */

    static timeRange(tl: TimelineTree): { start: number; end: number } | null {
        return callHelper('timeline.timeRangeOf', { timeline: tl });
    }

    /**
     * Moves the timeline (and its children) in time.
     */

    static shift(tl: TimelineTree, delta: number): TimelineTree {
        return callHelper('timeline.shiftTimeline', { timeline: tl, delta });
    }

    /**
     * Scales the timeline (and its children) in time about `anchor`.
     */

    static scale(tl: TimelineTree, factor: number, anchor: number = 0): TimelineTree {
        return callHelper('timeline.scaleTimeline', { timeline: tl, factor, anchor });
    }

    /**
     * Reverses the timeline (and its children) in time.
     */

    static reverse(tl: TimelineTree, start: number = 0, end?: number): TimelineTree {
        return callHelper('timeline.reverseTimeline', { timeline: tl, start, end });
    }

    /**
     * Tiles the timeline `count` times.
     */

    static repeat(tl: TimelineTree, count: number = 2, pingPong: boolean = false): TimelineTree {
        return callHelper('timeline.repeatTimeline', { timeline: tl, count, pingPong });
    }

    /**
     * Offsets each clip by `index * step`.
     */

    static stagger(tl: TimelineTree, step: number): TimelineTree {
        return callHelper('timeline.staggerTimeline', { timeline: tl, step });
    }

    /**
     * A sub-timeline over `[start, end]`, rebased to `0`.
     */

    static slice(tl: TimelineTree, start: number, end?: number): TimelineTree {
        return callHelper('timeline.sliceTimeline', { timeline: tl, start, end });
    }

    /**
     * Resolves the timeline tree to flat absolute-time clips.
     */

    static flush(tl: TimelineTree): TimelineTree {
        return callHelper('timeline.flushTimeline', { timeline: tl });
    }

    /**
     * Overlays another timeline's clips and children.
     */

    static merge(a: TimelineTree, b: TimelineTree): TimelineTree {
        return callHelper('timeline.mergeTimelines', { timeline: a, other: b });
    }

    /**
     * Adds a clip to the timeline.
     */

    static add(tl: TimelineTree, channel: Channel2d, start: number = 0): TimelineTree {
        return callHelper('timeline.addToTimeline', { timeline: tl, channel, start });
    }

    /**
     * Adds a nested child timeline (a group).
     */

    static group(tl: TimelineTree, child: TimelineTree = { clips: [] }): TimelineTree {
        return callHelper('timeline.addGroup', { timeline: tl, child });
    }

    /**
     * Every clip in the tree, in the shared time coordinate.
     */

    static allClips(tl: TimelineTree): TimelineClipItem[] {
        return callHelper('timeline.allClips', { timeline: tl });
    }

    /**
     * The total clip count across the tree.
     */

    static clipCount(tl: TimelineTree): number {
        return callHelper('timeline.clipCount', { timeline: tl });
    }
}

/** Builds the timeline sandbox client. */
