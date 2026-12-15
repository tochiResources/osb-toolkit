import type { Channel2d, TimelineClipItem, TimelineTree } from '../../lib';
import type { Call } from './types';

/**
 * The timeline sandbox: author motion as a sequence of clips - grouped
 * into sub-timelines where useful - and `flush` it to resolved channels.
 */
export interface TimelineHelpers {
  /** The timeline's total duration. */
  duration(timeline: TimelineTree): Promise<number>;
  /** The timeline's occupied `[start, end]` range, or `null`. */
  timeRange(timeline: TimelineTree): Promise<{ start: number; end: number } | null>;
  /** Moves the timeline (and its children) in time. */
  shift(timeline: TimelineTree, delta: number): Promise<TimelineTree>;
  /** Scales the timeline (and its children) in time about `anchor`. */
  scale(timeline: TimelineTree, factor: number, anchor?: number): Promise<TimelineTree>;
  /** Reverses the timeline (and its children) in time. */
  reverse(timeline: TimelineTree, start?: number, end?: number): Promise<TimelineTree>;
  /** Tiles the timeline `count` times. */
  repeat(timeline: TimelineTree, count?: number, pingPong?: boolean): Promise<TimelineTree>;
  /** Offsets each clip by `index * step`. */
  stagger(timeline: TimelineTree, step: number): Promise<TimelineTree>;
  /** A sub-timeline over `[start, end]`, rebased to `0`. */
  slice(timeline: TimelineTree, start: number, end?: number): Promise<TimelineTree>;
  /** Resolves the timeline tree to flat absolute-time clips. */
  flush(timeline: TimelineTree): Promise<TimelineTree>;
  /** Overlays another timeline's clips and children. */
  merge(a: TimelineTree, b: TimelineTree): Promise<TimelineTree>;
  /** Adds a clip to the timeline. */
  add(timeline: TimelineTree, channel: Channel2d, start?: number): Promise<TimelineTree>;
  /** Adds a nested child timeline (a group). */
  group(timeline: TimelineTree, child?: TimelineTree): Promise<TimelineTree>;
  /** Every clip in the tree, in the shared time coordinate. */
  allClips(timeline: TimelineTree): Promise<TimelineClipItem[]>;
  /** The total clip count across the tree. */
  clipCount(timeline: TimelineTree): Promise<number>;
}

/** Builds the timeline sandbox client. */
export function createTimelineHelpers(call: Call): TimelineHelpers {
  return {
    duration: tl => call('timeline.durationOf', { timeline: tl }),
    timeRange: tl => call('timeline.timeRangeOf', { timeline: tl }),
    shift: (tl, delta) => call('timeline.shiftTimeline', { timeline: tl, delta }),
    scale: (tl, factor, anchor = 0) =>
      call('timeline.scaleTimeline', { timeline: tl, factor, anchor }),
    reverse: (tl, start = 0, end = undefined) =>
      call('timeline.reverseTimeline', { timeline: tl, start, end }),
    repeat: (tl, count = 2, pingPong = false) =>
      call('timeline.repeatTimeline', { timeline: tl, count, pingPong }),
    stagger: (tl, step) => call('timeline.staggerTimeline', { timeline: tl, step }),
    slice: (tl, start, end = undefined) =>
      call('timeline.sliceTimeline', { timeline: tl, start, end }),
    flush: tl => call('timeline.flushTimeline', { timeline: tl }),
    merge: (a, b) => call('timeline.mergeTimelines', { timeline: a, other: b }),
    add: (tl, channel, start = 0) =>
      call('timeline.addToTimeline', { timeline: tl, channel, start }),
    group: (tl, child = { clips: [] }) => call('timeline.addGroup', { timeline: tl, child }),
    allClips: tl => call('timeline.allClips', { timeline: tl }),
    clipCount: tl => call('timeline.clipCount', { timeline: tl }),
  };
}
