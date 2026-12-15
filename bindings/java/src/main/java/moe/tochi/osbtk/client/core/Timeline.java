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
     * The Timeline.add helper result
     *
     * @return The Timeline.add helper result
     */
    public Object add() throws ApiException {
        return add(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.add helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.add helper result
     */
    public Object add(Double anchor) throws ApiException {
        return add(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.add helper result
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
     * The Timeline.allClips helper result
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips() throws ApiException {
        return allClips(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.allClips helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.allClips helper result
     */
    public Object allClips(Double anchor) throws ApiException {
        return allClips(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The Timeline.allClips helper result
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
     * The timeline helper result
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The timeline helper result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * The timeline helper result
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
     * The timeline helper result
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
     * The Timeline.childCount helper result
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount() throws ApiException {
        return childCount(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.childCount helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.childCount helper result
     */
    public Object childCount(Double anchor) throws ApiException {
        return childCount(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.childCount helper result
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
     * The Timeline.clipCount helper result
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount() throws ApiException {
        return clipCount(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.clipCount helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.clipCount helper result
     */
    public Object clipCount(Double anchor) throws ApiException {
        return clipCount(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.clipCount helper result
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
     * The Timeline.duration helper result
     *
     * @return The Timeline.duration helper result
     */
    public Object duration() throws ApiException {
        return duration(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.duration helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.duration helper result
     */
    public Object duration(Double anchor) throws ApiException {
        return duration(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.duration helper result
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
     * The Timeline.flush helper result
     *
     * @return The Timeline.flush helper result
     */
    public Object flush() throws ApiException {
        return flush(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.flush helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.flush helper result
     */
    public Object flush(Double anchor) throws ApiException {
        return flush(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.flush helper result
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
     * The Timeline.group helper result
     *
     * @return The Timeline.group helper result
     */
    public Object group() throws ApiException {
        return group(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.group helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.group helper result
     */
    public Object group(Double anchor) throws ApiException {
        return group(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.group helper result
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
     * The Timeline.merge helper result
     *
     * @return The Timeline.merge helper result
     */
    public Object merge() throws ApiException {
        return merge(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.merge helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.merge helper result
     */
    public Object merge(Double anchor) throws ApiException {
        return merge(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.merge helper result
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
     * The Timeline.new helper result
     *
     * @return The Timeline.new helper result
     */
    public Object newOp() throws ApiException {
        return newOp(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.new helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.new helper result
     */
    public Object newOp(Double anchor) throws ApiException {
        return newOp(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.new helper result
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
     * The Timeline.repeat helper result
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat() throws ApiException {
        return repeat(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.repeat helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.repeat helper result
     */
    public Object repeat(Double anchor) throws ApiException {
        return repeat(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.repeat helper result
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
     * The Timeline.reverse helper result
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse() throws ApiException {
        return reverse(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.reverse helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.reverse helper result
     */
    public Object reverse(Double anchor) throws ApiException {
        return reverse(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.reverse helper result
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
     * The Timeline.scale helper result
     *
     * @return The Timeline.scale helper result
     */
    public Object scale() throws ApiException {
        return scale(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.scale helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.scale helper result
     */
    public Object scale(Double anchor) throws ApiException {
        return scale(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.scale helper result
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
     * The Timeline.shift helper result
     *
     * @return The Timeline.shift helper result
     */
    public Object shift() throws ApiException {
        return shift(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.shift helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.shift helper result
     */
    public Object shift(Double anchor) throws ApiException {
        return shift(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.shift helper result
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
     * The Timeline.slice helper result
     *
     * @return The Timeline.slice helper result
     */
    public Object slice() throws ApiException {
        return slice(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.slice helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.slice helper result
     */
    public Object slice(Double anchor) throws ApiException {
        return slice(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.slice helper result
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
     * The Timeline.stagger helper result
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger() throws ApiException {
        return stagger(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.stagger helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.stagger helper result
     */
    public Object stagger(Double anchor) throws ApiException {
        return stagger(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.stagger helper result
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
     * The Timeline.timeRange helper result
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange() throws ApiException {
        return timeRange(TimelineOptions.builder().build());
    }

    /**
     * The Timeline.timeRange helper result
     *
     * @param anchor The scaling anchor time.
     *
     * @return The Timeline.timeRange helper result
     */
    public Object timeRange(Double anchor) throws ApiException {
        return timeRange(TimelineOptions.builder().anchor(anchor).build());
    }

    /**
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
     * The Timeline.timeRange helper result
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
