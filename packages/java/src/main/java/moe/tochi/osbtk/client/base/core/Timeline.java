package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.TimelineAPI;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.model.TimelineAddRequest;
import moe.tochi.osbtk.model.TimelineAllClipsRequest;
import moe.tochi.osbtk.model.TimelineChildCountRequest;
import moe.tochi.osbtk.model.TimelineClipCountRequest;
import moe.tochi.osbtk.model.TimelineClipItem;
import moe.tochi.osbtk.model.TimelineDurationRequest;
import moe.tochi.osbtk.model.TimelineFlushRequest;
import moe.tochi.osbtk.model.TimelineGroupRequest;
import moe.tochi.osbtk.model.TimelineMergeRequest;
import moe.tochi.osbtk.model.TimelineRepeatRequest;
import moe.tochi.osbtk.model.TimelineReverseRequest;
import moe.tochi.osbtk.model.TimelineScaleRequest;
import moe.tochi.osbtk.model.TimelineShiftRequest;
import moe.tochi.osbtk.model.TimelineSliceRequest;
import moe.tochi.osbtk.model.TimelineStaggerRequest;
import moe.tochi.osbtk.model.TimelineTimeRangeRequest;
import moe.tochi.osbtk.model.TimelineTree;
import moe.tochi.osbtk.client.HelperOptions;
import moe.tochi.osbtk.client.TimelineAddOptions;
import moe.tochi.osbtk.client.TimelineAllClipsOptions;
import moe.tochi.osbtk.client.TimelineChildCountOptions;
import moe.tochi.osbtk.client.TimelineClipCountOptions;
import moe.tochi.osbtk.client.TimelineDurationOptions;
import moe.tochi.osbtk.client.TimelineFlushOptions;
import moe.tochi.osbtk.client.TimelineGroupOptions;
import moe.tochi.osbtk.client.TimelineMergeOptions;
import moe.tochi.osbtk.client.TimelineRepeatOptions;
import moe.tochi.osbtk.client.TimelineReverseOptions;
import moe.tochi.osbtk.client.TimelineScaleOptions;
import moe.tochi.osbtk.client.TimelineShiftOptions;
import moe.tochi.osbtk.client.TimelineSliceOptions;
import moe.tochi.osbtk.client.TimelineStaggerOptions;
import moe.tochi.osbtk.client.TimelineTimeRangeOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Timeline` base client.
 */
public abstract class Timeline {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param channel The channel to add as a clip.
     * @param timeline The timeline tree.
     *
     * @return The timeline with the clip added
     */
    public static moe.tochi.osbtk.model.TimelineTree add(Channel2d channel, TimelineTree timeline) throws ApiException {
        return add(TimelineAddOptions.builder().channel(channel).timeline(timeline).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param channel The channel to add as a clip.
     * @param timeline The timeline tree.
     * @param start The clip start time.
     *
     * @return The timeline with the clip added
     */
    public static moe.tochi.osbtk.model.TimelineTree add(Channel2d channel, TimelineTree timeline, Double start) throws ApiException {
        return add(TimelineAddOptions.builder().channel(channel).timeline(timeline).start(start).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param options Add a keyframe channel clip to a timeline at a start time.
     *
     * @return The timeline with the clip added
     */
    public static moe.tochi.osbtk.model.TimelineTree add(TimelineAddOptions options) throws ApiException {
        return new TimelineAPI(configuration()).add(new TimelineAddRequest()
            .channel(options.channel)
            .start(options.start)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param timeline The timeline tree.
     *
     * @return Every timeline clip in shared time coordinates
     */
    public static List<moe.tochi.osbtk.model.TimelineClipItem> allClips(TimelineTree timeline) throws ApiException {
        return allClips(TimelineAllClipsOptions.builder().timeline(timeline).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param options Return every clip in a timeline tree in shared time coordinates.
     *
     * @return Every timeline clip in shared time coordinates
     */
    public static List<moe.tochi.osbtk.model.TimelineClipItem> allClips(TimelineAllClipsOptions options) throws ApiException {
        return new TimelineAPI(configuration()).allClips(new TimelineAllClipsRequest()
            .timeline(options.timeline)).getValue();
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    public static Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    public static Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The timeline tree, duration, time range, or clip list returned by the invoked timeline helper
     */
    public static Object call(HelperOptions options) throws ApiException {
        return new TimelineAPI(configuration()).call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param timeline The timeline tree.
     *
     * @return The number of direct child timelines
     */
    public static double childCount(TimelineTree timeline) throws ApiException {
        return childCount(TimelineChildCountOptions.builder().timeline(timeline).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param options Return the number of direct child timelines.
     *
     * @return The number of direct child timelines
     */
    public static double childCount(TimelineChildCountOptions options) throws ApiException {
        return new TimelineAPI(configuration()).childCount(new TimelineChildCountRequest()
            .timeline(options.timeline)).getValue();
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param timeline The timeline tree.
     *
     * @return The total number of clips in the timeline tree
     */
    public static double clipCount(TimelineTree timeline) throws ApiException {
        return clipCount(TimelineClipCountOptions.builder().timeline(timeline).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param options Return the total number of clips across a timeline tree.
     *
     * @return The total number of clips in the timeline tree
     */
    public static double clipCount(TimelineClipCountOptions options) throws ApiException {
        return new TimelineAPI(configuration()).clipCount(new TimelineClipCountRequest()
            .timeline(options.timeline)).getValue();
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param timeline The timeline tree.
     *
     * @return The latest clip end time in milliseconds
     */
    public static double duration(TimelineTree timeline) throws ApiException {
        return duration(TimelineDurationOptions.builder().timeline(timeline).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param options Return a timeline tree's latest clip end time.
     *
     * @return The latest clip end time in milliseconds
     */
    public static double duration(TimelineDurationOptions options) throws ApiException {
        return new TimelineAPI(configuration()).duration(new TimelineDurationRequest()
            .timeline(options.timeline)).getValue();
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param timeline The timeline tree.
     *
     * @return The flattened timeline tree with absolute clip times
     */
    public static moe.tochi.osbtk.model.TimelineTree flush(TimelineTree timeline) throws ApiException {
        return flush(TimelineFlushOptions.builder().timeline(timeline).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param options Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @return The flattened timeline tree with absolute clip times
     */
    public static moe.tochi.osbtk.model.TimelineTree flush(TimelineFlushOptions options) throws ApiException {
        return new TimelineAPI(configuration()).flush(new TimelineFlushRequest()
            .timeline(options.timeline)).getValue();
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param timeline The timeline tree.
     *
     * @return The timeline with the child group added
     */
    public static moe.tochi.osbtk.model.TimelineTree group(TimelineTree timeline) throws ApiException {
        return group(TimelineGroupOptions.builder().timeline(timeline).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param timeline The timeline tree.
     * @param child The child timeline to group.
     *
     * @return The timeline with the child group added
     */
    public static moe.tochi.osbtk.model.TimelineTree group(TimelineTree timeline, TimelineTree child) throws ApiException {
        return group(TimelineGroupOptions.builder().timeline(timeline).child(child).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param options Add a child timeline group and return the updated timeline.
     *
     * @return The timeline with the child group added
     */
    public static moe.tochi.osbtk.model.TimelineTree group(TimelineGroupOptions options) throws ApiException {
        return new TimelineAPI(configuration()).group(new TimelineGroupRequest()
            .child(options.child)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param other The other timeline.
     * @param timeline The timeline tree.
     *
     * @return The timeline with the other tree overlaid
     */
    public static moe.tochi.osbtk.model.TimelineTree merge(TimelineTree other, TimelineTree timeline) throws ApiException {
        return merge(TimelineMergeOptions.builder().other(other).timeline(timeline).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param options Overlay another timeline's clips and children onto a timeline.
     *
     * @return The timeline with the other tree overlaid
     */
    public static moe.tochi.osbtk.model.TimelineTree merge(TimelineMergeOptions options) throws ApiException {
        return new TimelineAPI(configuration()).merge(new TimelineMergeRequest()
            .other(options.other)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Create an empty timeline model.
     *
     * @return An empty timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree newOp() throws ApiException {
        return new TimelineAPI(configuration()).callNew(new java.util.HashMap<String, Object>()).getValue();
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param timeline The timeline tree.
     *
     * @return The repeated timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree repeat(TimelineTree timeline) throws ApiException {
        return repeat(TimelineRepeatOptions.builder().timeline(timeline).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param timeline The timeline tree.
     * @param count The repeat count.
     *
     * @return The repeated timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree repeat(TimelineTree timeline, Integer count) throws ApiException {
        return repeat(TimelineRepeatOptions.builder().timeline(timeline).count(count).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param timeline The timeline tree.
     * @param count The repeat count.
     * @param pingPong Whether alternating copies ping-pong.
     *
     * @return The repeated timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree repeat(TimelineTree timeline, Integer count, Boolean pingPong) throws ApiException {
        return repeat(TimelineRepeatOptions.builder().timeline(timeline).count(count).pingPong(pingPong).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param options Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @return The repeated timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree repeat(TimelineRepeatOptions options) throws ApiException {
        return new TimelineAPI(configuration()).repeat(new TimelineRepeatRequest()
            .count(options.count)
            .pingPong(options.pingPong)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param timeline The timeline tree.
     *
     * @return The time-reversed timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree reverse(TimelineTree timeline) throws ApiException {
        return reverse(TimelineReverseOptions.builder().timeline(timeline).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param timeline The timeline tree.
     * @param end The range end.
     *
     * @return The time-reversed timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree reverse(TimelineTree timeline, Double end) throws ApiException {
        return reverse(TimelineReverseOptions.builder().timeline(timeline).end(end).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param timeline The timeline tree.
     * @param end The range end.
     * @param start The range start.
     *
     * @return The time-reversed timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree reverse(TimelineTree timeline, Double end, Double start) throws ApiException {
        return reverse(TimelineReverseOptions.builder().timeline(timeline).end(end).start(start).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param options Reverse a timeline in time about a start and end time.
     *
     * @return The time-reversed timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree reverse(TimelineReverseOptions options) throws ApiException {
        return new TimelineAPI(configuration()).reverse(new TimelineReverseRequest()
            .end(options.end)
            .start(options.start)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param factor The scaling factor.
     * @param timeline The timeline tree.
     *
     * @return The time-scaled timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree scale(Double factor, TimelineTree timeline) throws ApiException {
        return scale(TimelineScaleOptions.builder().factor(factor).timeline(timeline).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param factor The scaling factor.
     * @param timeline The timeline tree.
     * @param anchor The scaling anchor time.
     *
     * @return The time-scaled timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree scale(Double factor, TimelineTree timeline, Double anchor) throws ApiException {
        return scale(TimelineScaleOptions.builder().factor(factor).timeline(timeline).anchor(anchor).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param options Scale a timeline in time about an anchor by a factor.
     *
     * @return The time-scaled timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree scale(TimelineScaleOptions options) throws ApiException {
        return new TimelineAPI(configuration()).scale(new TimelineScaleRequest()
            .anchor(options.anchor)
            .factor(options.factor)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param delta The shift delta.
     * @param timeline The timeline tree.
     *
     * @return The shifted timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree shift(Double delta, TimelineTree timeline) throws ApiException {
        return shift(TimelineShiftOptions.builder().delta(delta).timeline(timeline).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param options Shift a timeline and its children by a delta in milliseconds.
     *
     * @return The shifted timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree shift(TimelineShiftOptions options) throws ApiException {
        return new TimelineAPI(configuration()).shift(new TimelineShiftRequest()
            .delta(options.delta)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param start The slice start.
     * @param timeline The timeline tree.
     *
     * @return The sliced sub-timeline rebased to zero
     */
    public static moe.tochi.osbtk.model.TimelineTree slice(Double start, TimelineTree timeline) throws ApiException {
        return slice(TimelineSliceOptions.builder().start(start).timeline(timeline).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param start The slice start.
     * @param timeline The timeline tree.
     * @param end The slice end.
     *
     * @return The sliced sub-timeline rebased to zero
     */
    public static moe.tochi.osbtk.model.TimelineTree slice(Double start, TimelineTree timeline, Double end) throws ApiException {
        return slice(TimelineSliceOptions.builder().start(start).timeline(timeline).end(end).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param options Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @return The sliced sub-timeline rebased to zero
     */
    public static moe.tochi.osbtk.model.TimelineTree slice(TimelineSliceOptions options) throws ApiException {
        return new TimelineAPI(configuration()).slice(new TimelineSliceRequest()
            .end(options.end)
            .start(options.start)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param step The stagger step.
     * @param timeline The timeline tree.
     *
     * @return The staggered timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree stagger(Double step, TimelineTree timeline) throws ApiException {
        return stagger(TimelineStaggerOptions.builder().step(step).timeline(timeline).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param options Offset each clip in a timeline by an index times a step.
     *
     * @return The staggered timeline tree
     */
    public static moe.tochi.osbtk.model.TimelineTree stagger(TimelineStaggerOptions options) throws ApiException {
        return new TimelineAPI(configuration()).stagger(new TimelineStaggerRequest()
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param timeline The timeline tree.
     *
     * @return The occupied start and end time, or `null` when empty
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(TimelineTree timeline) throws ApiException {
        return timeRange(TimelineTimeRangeOptions.builder().timeline(timeline).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param options Return a timeline's occupied start and end time, or null when empty.
     *
     * @return The occupied start and end time, or `null` when empty
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(TimelineTimeRangeOptions options) throws ApiException {
        return new TimelineAPI(configuration()).timeRange(new TimelineTimeRangeRequest()
            .timeline(options.timeline)).getValue();
    }
}
