package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.TimelineAPI;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.TimelineRequest;
import moe.tochi.osbtk.client.HelperOptions;
import moe.tochi.osbtk.client.TimelineOptions;
import java.util.List;

/**
 * The OsbClient `Timeline` client.
 */
public final class Timeline {
    private final TimelineAPI api;

    /**
     * Creates a Timeline OsbClient.
     *
     * @param api the Timeline API
     */
    public Timeline(TimelineAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Timeline` client.
     *
     * @param value the value to test
     * @return true when the value is a `Timeline` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Timeline;
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @return The Timeline.add helper result
     */
    public Object add() throws ApiException {
        return add(TimelineOptions.builder().build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Add a keyframe channel clip to a timeline at a start time.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.add helper result
     */
    public Object add(TimelineOptions options) throws ApiException {
        return api.add(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips() throws ApiException {
        return allClips(TimelineOptions.builder().build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Return every clip in a timeline tree in shared time coordinates.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(TimelineOptions options) throws ApiException {
        return api.allClips(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The timeline helper result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The timeline helper result
     */
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw timeline helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The timeline helper result
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Return the number of direct child timelines.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount() throws ApiException {
        return childCount(TimelineOptions.builder().build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Return the number of direct child timelines.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(TimelineOptions options) throws ApiException {
        return api.childCount(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount() throws ApiException {
        return clipCount(TimelineOptions.builder().build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Return the total number of clips across a timeline tree.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(TimelineOptions options) throws ApiException {
        return api.clipCount(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration() throws ApiException {
        return duration(TimelineOptions.builder().build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Return a timeline tree's latest clip end time.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(TimelineOptions options) throws ApiException {
        return api.duration(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush() throws ApiException {
        return flush(TimelineOptions.builder().build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Flatten a timeline tree and resolve every clip to absolute time.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(TimelineOptions options) throws ApiException {
        return api.flush(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @return The Timeline.group helper result
     */
    public Object group() throws ApiException {
        return group(TimelineOptions.builder().build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Add a child timeline group and return the updated timeline.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.group helper result
     */
    public Object group(TimelineOptions options) throws ApiException {
        return api.group(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge() throws ApiException {
        return merge(TimelineOptions.builder().build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Overlay another timeline's clips and children onto a timeline.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(TimelineOptions options) throws ApiException {
        return api.merge(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Create an empty timeline model.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp() throws ApiException {
        return newOp(TimelineOptions.builder().build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Create an empty timeline model.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(TimelineOptions options) throws ApiException {
        return api.callNew(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat() throws ApiException {
        return repeat(TimelineOptions.builder().build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Tile a timeline several times, optionally ping-ponging alternate copies.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(TimelineOptions options) throws ApiException {
        return api.repeat(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse() throws ApiException {
        return reverse(TimelineOptions.builder().build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Reverse a timeline in time about a start and end time.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(TimelineOptions options) throws ApiException {
        return api.reverse(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale() throws ApiException {
        return scale(TimelineOptions.builder().build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Scale a timeline in time about an anchor by a factor.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(TimelineOptions options) throws ApiException {
        return api.scale(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift() throws ApiException {
        return shift(TimelineOptions.builder().build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Shift a timeline and its children by a delta in milliseconds.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(TimelineOptions options) throws ApiException {
        return api.shift(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice() throws ApiException {
        return slice(TimelineOptions.builder().build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Extract a sub-timeline over a time range and rebase it to zero.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(TimelineOptions options) throws ApiException {
        return api.slice(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger() throws ApiException {
        return stagger(TimelineOptions.builder().build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Offset each clip in a timeline by an index times a step.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(TimelineOptions options) throws ApiException {
        return api.stagger(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange() throws ApiException {
        return timeRange(TimelineOptions.builder().build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child, Integer count) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child, Integer count, Double delta) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child, Integer count, Double delta, Double end) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param anchor The scaling anchor time.
     * @param channel A channel to add as a clip.
     * @param child A child timeline to group.
     * @param count The repeat count.
     * @param delta The shift delta.
     * @param end The range end time.
     * @param factor The scaling factor.
     * @param other Another timeline for merge.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     * @param step The stagger step.
     * @param timeline The timeline model (`{ clips, children }`).
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor, Object channel, Object child, Integer count, Double delta, Double end, Double factor, Object other, Boolean pingPong, Double start, Double step, Object timeline) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).channel(channel).child(child).count(count).delta(delta).end(end).factor(factor).other(other).pingPong(pingPong).start(start).step(step).timeline(timeline).build());
    }

    /**
     * Return a timeline's occupied start and end time, or null when empty.
     *
     * @param options A timeline helper's typed input.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(TimelineOptions options) throws ApiException {
        return api.timeRange(new TimelineRequest()
            .anchor(options.anchor)
            .channel(options.channel)
            .child(options.child)
            .count(options.count)
            .delta(options.delta)
            .end(options.end)
            .factor(options.factor)
            .other(options.other)
            .pingPong(options.pingPong)
            .start(options.start)
            .step(options.step)
            .timeline(options.timeline)).getValue();
    }
}
