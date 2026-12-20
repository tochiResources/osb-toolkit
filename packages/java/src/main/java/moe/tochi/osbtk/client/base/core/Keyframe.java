package moe.tochi.osbtk.client.base.core;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.KeyframeAPI;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.ChannelAxis;
import moe.tochi.osbtk.model.EasingValue;
import moe.tochi.osbtk.model.FlattenMode;
import moe.tochi.osbtk.model.HelperRequest;
import moe.tochi.osbtk.model.KeyframeAlignKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeEaseKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeFlattenRequest;
import moe.tochi.osbtk.model.KeyframeLoopKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeMergeKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeMirrorRequest;
import moe.tochi.osbtk.model.KeyframeOffsetKeyframesRequest;
import moe.tochi.osbtk.model.KeyframePulseRequest;
import moe.tochi.osbtk.model.KeyframeRandomizeRequest;
import moe.tochi.osbtk.model.KeyframeRepeatKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeResampleKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeReverseKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeScaleKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeScatterRequest;
import moe.tochi.osbtk.model.KeyframeSimplifyKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeSmoothKeyframesRequest;
import moe.tochi.osbtk.model.KeyframeStaggerRequest;
import moe.tochi.osbtk.model.KeyframeTransformValue;
import moe.tochi.osbtk.model.StoryboardCommand;
import moe.tochi.osbtk.model.StoryboardCommandKind;
import moe.tochi.osbtk.model.Vector3;
import moe.tochi.osbtk.model.Vector4;
import moe.tochi.osbtk.client.HelperOptions;
import moe.tochi.osbtk.client.KeyframeAlignKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeEaseKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeFlattenOptions;
import moe.tochi.osbtk.client.KeyframeLoopKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeMergeKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeMirrorOptions;
import moe.tochi.osbtk.client.KeyframeOffsetKeyframesOptions;
import moe.tochi.osbtk.client.KeyframePulseOptions;
import moe.tochi.osbtk.client.KeyframeRandomizeOptions;
import moe.tochi.osbtk.client.KeyframeRepeatKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeResampleKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeReverseKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeScaleKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeScatterOptions;
import moe.tochi.osbtk.client.KeyframeSimplifyKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeSmoothKeyframesOptions;
import moe.tochi.osbtk.client.KeyframeStaggerOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Keyframe` base client.
 */
public abstract class Keyframe {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @return The aligned keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes() throws ApiException {
        return alignKeyframes(KeyframeAlignKeyframesOptions.builder().build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     *
     * @return The aligned keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(Double beat) throws ApiException {
        return alignKeyframes(KeyframeAlignKeyframesOptions.builder().beat(beat).build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The aligned keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(Double beat, KeyframeAlignKeyframesOptions.Builder options) throws ApiException {
        return alignKeyframes(options.beat(beat).build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param options Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @return The aligned keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(KeyframeAlignKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).alignKeyframes(new KeyframeAlignKeyframesRequest()
            .beat(options.beat)
            .channel(options.channel)
            .commands(options.commands)
            .kind(options.kind)
            .offset(options.offset)
            .subdivision(options.subdivision)).getValue();
    }

    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @return The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    public static Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    public static Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    public static Object call(HelperOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     *
     * @return The re-eased keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(moe.tochi.osbtk.model.OsbEasing easing) throws ApiException {
        return easeKeyframes(KeyframeEaseKeyframesOptions.builder().easing(easing).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     *
     * @return The re-eased keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(moe.tochi.osbtk.model.CubicBezierEasing easing) throws ApiException {
        return easeKeyframes(KeyframeEaseKeyframesOptions.builder().easing(easing).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     *
     * @return The re-eased keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(moe.tochi.osbtk.model.Easing easing) throws ApiException {
        return easeKeyframes(KeyframeEaseKeyframesOptions.builder().easing(easing).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The re-eased keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(moe.tochi.osbtk.model.OsbEasing easing, KeyframeEaseKeyframesOptions.Builder options) throws ApiException {
        return easeKeyframes(options.easing(easing).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The re-eased keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(moe.tochi.osbtk.model.CubicBezierEasing easing, KeyframeEaseKeyframesOptions.Builder options) throws ApiException {
        return easeKeyframes(options.easing(easing).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The re-eased keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(moe.tochi.osbtk.model.Easing easing, KeyframeEaseKeyframesOptions.Builder options) throws ApiException {
        return easeKeyframes(options.easing(easing).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param options Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @return The re-eased keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(KeyframeEaseKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).easeKeyframes(new KeyframeEaseKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .easing(options.easing)
            .kind(options.kind)
            .samples(options.samples)).getValue();
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @return The flattened keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue flatten() throws ApiException {
        return flatten(KeyframeFlattenOptions.builder().build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     *
     * @return The flattened keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue flatten(ChannelAxis axis) throws ApiException {
        return flatten(KeyframeFlattenOptions.builder().axis(axis).build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The flattened keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue flatten(ChannelAxis axis, KeyframeFlattenOptions.Builder options) throws ApiException {
        return flatten(options.axis(axis).build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param options Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @return The flattened keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue flatten(KeyframeFlattenOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).flatten(new KeyframeFlattenRequest()
            .axis(options.axis)
            .channel(options.channel)
            .commands(options.commands)
            .kind(options.kind)
            .mode(options.mode)
            .value(options.value)).getValue();
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @return The looped keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes() throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The keyframe channel to transform.
     *
     * @return The looped keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(Channel2d channel) throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The keyframe channel to transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The looped keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(Channel2d channel, KeyframeLoopKeyframesOptions.Builder options) throws ApiException {
        return loopKeyframes(options.channel(channel).build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param options Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @return The looped keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(KeyframeLoopKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).loopKeyframes(new KeyframeLoopKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .count(options.count)
            .end(options.end)
            .kind(options.kind)
            .pingPong(options.pingPong)
            .start(options.start)).getValue();
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     *
     * @return The merged keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue mergeKeyframes(Channel2d other) throws ApiException {
        return mergeKeyframes(KeyframeMergeKeyframesOptions.builder().other(other).build());
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The merged keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue mergeKeyframes(Channel2d other, KeyframeMergeKeyframesOptions.Builder options) throws ApiException {
        return mergeKeyframes(options.other(other).build());
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param options Blend a second keyframe channel into the first by the requested amount.
     *
     * @return The merged keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue mergeKeyframes(KeyframeMergeKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).mergeKeyframes(new KeyframeMergeKeyframesRequest()
            .amount(options.amount)
            .channel(options.channel)
            .commands(options.commands)
            .kind(options.kind)
            .other(options.other)).getValue();
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @return The mirrored keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue mirror() throws ApiException {
        return mirror(KeyframeMirrorOptions.builder().build());
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     *
     * @return The mirrored keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue mirror(ChannelAxis axis) throws ApiException {
        return mirror(KeyframeMirrorOptions.builder().axis(axis).build());
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The mirrored keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue mirror(ChannelAxis axis, KeyframeMirrorOptions.Builder options) throws ApiException {
        return mirror(options.axis(axis).build());
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param options Reflect keyframe values about a pivot value.
     *
     * @return The mirrored keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue mirror(KeyframeMirrorOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).mirror(new KeyframeMirrorRequest()
            .axis(options.axis)
            .channel(options.channel)
            .commands(options.commands)
            .kind(options.kind)
            .pivot(options.pivot)).getValue();
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @return The offset keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes() throws ApiException {
        return offsetKeyframes(KeyframeOffsetKeyframesOptions.builder().build());
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The keyframe channel to transform.
     *
     * @return The offset keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes(Channel2d channel) throws ApiException {
        return offsetKeyframes(KeyframeOffsetKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The keyframe channel to transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The offset keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes(Channel2d channel, KeyframeOffsetKeyframesOptions.Builder options) throws ApiException {
        return offsetKeyframes(options.channel(channel).build());
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param options Offset keyframe values by a scalar delta or a delta channel.
     *
     * @return The offset keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes(KeyframeOffsetKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).offsetKeyframes(new KeyframeOffsetKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .delta(options.delta)
            .deltaChannel(options.deltaChannel)
            .kind(options.kind)).getValue();
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @return The generated pulse channel
     */
    public static moe.tochi.osbtk.model.Channel2d pulse() throws ApiException {
        return pulse(KeyframePulseOptions.builder().build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     *
     * @return The generated pulse channel
     */
    public static moe.tochi.osbtk.model.Channel2d pulse(Double amplitude) throws ApiException {
        return pulse(KeyframePulseOptions.builder().amplitude(amplitude).build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The generated pulse channel
     */
    public static moe.tochi.osbtk.model.Channel2d pulse(Double amplitude, KeyframePulseOptions.Builder options) throws ApiException {
        return pulse(options.amplitude(amplitude).build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param options Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @return The generated pulse channel
     */
    public static moe.tochi.osbtk.model.Channel2d pulse(KeyframePulseOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).pulse(new KeyframePulseRequest()
            .amplitude(options.amplitude)
            .base(options.base)
            .duration(options.duration)
            .frequency(options.frequency)
            .phase(options.phase)
            .step(options.step)).getValue();
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @return The randomized keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue randomize() throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     *
     * @return The randomized keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue randomize(ChannelAxis axis) throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().axis(axis).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The randomized keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue randomize(ChannelAxis axis, KeyframeRandomizeOptions.Builder options) throws ApiException {
        return randomize(options.axis(axis).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param options Add seeded jitter to keyframe values within the requested range and step.
     *
     * @return The randomized keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue randomize(KeyframeRandomizeOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).randomize(new KeyframeRandomizeRequest()
            .axis(options.axis)
            .channel(options.channel)
            .commands(options.commands)
            .kind(options.kind)
            .max(options.max)
            .min(options.min)
            .seed(options.seed)
            .step(options.step)).getValue();
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @return The repeated keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes() throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The keyframe channel to transform.
     *
     * @return The repeated keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(Channel2d channel) throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The keyframe channel to transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The repeated keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(Channel2d channel, KeyframeRepeatKeyframesOptions.Builder options) throws ApiException {
        return repeatKeyframes(options.channel(channel).build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param options Repeat a keyframe channel several times across a time span.
     *
     * @return The repeated keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(KeyframeRepeatKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).repeatKeyframes(new KeyframeRepeatKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .count(options.count)
            .end(options.end)
            .kind(options.kind)
            .pingPong(options.pingPong)
            .start(options.start)).getValue();
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @return The resampled keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes() throws ApiException {
        return resampleKeyframes(KeyframeResampleKeyframesOptions.builder().build());
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The keyframe channel to transform.
     *
     * @return The resampled keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes(Channel2d channel) throws ApiException {
        return resampleKeyframes(KeyframeResampleKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The keyframe channel to transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The resampled keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes(Channel2d channel, KeyframeResampleKeyframesOptions.Builder options) throws ApiException {
        return resampleKeyframes(options.channel(channel).build());
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param options Resample a keyframe channel to a fixed time step or sample count.
     *
     * @return The resampled keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes(KeyframeResampleKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).resampleKeyframes(new KeyframeResampleKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .count(options.count)
            .kind(options.kind)
            .step(options.step)).getValue();
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @return The reversed keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes() throws ApiException {
        return reverseKeyframes(KeyframeReverseKeyframesOptions.builder().build());
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The keyframe channel to transform.
     *
     * @return The reversed keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes(Channel2d channel) throws ApiException {
        return reverseKeyframes(KeyframeReverseKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The keyframe channel to transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The reversed keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes(Channel2d channel, KeyframeReverseKeyframesOptions.Builder options) throws ApiException {
        return reverseKeyframes(options.channel(channel).build());
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param options Reverse keyframe timing within a time range while preserving values.
     *
     * @return The reversed keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes(KeyframeReverseKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).reverseKeyframes(new KeyframeReverseKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .end(options.end)
            .kind(options.kind)
            .start(options.start)).getValue();
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     *
     * @return The scaled keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue scaleKeyframes(Double factor) throws ApiException {
        return scaleKeyframes(KeyframeScaleKeyframesOptions.builder().factor(factor).build());
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The scaled keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue scaleKeyframes(Double factor, KeyframeScaleKeyframesOptions.Builder options) throws ApiException {
        return scaleKeyframes(options.factor(factor).build());
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param options Multiply keyframe values by a scaling factor.
     *
     * @return The scaled keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue scaleKeyframes(KeyframeScaleKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).scaleKeyframes(new KeyframeScaleKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .factor(options.factor)
            .kind(options.kind)).getValue();
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @return The seeded scattered 3D points
     */
    public static List<moe.tochi.osbtk.model.Vector3> scatter() throws ApiException {
        return scatter(KeyframeScatterOptions.builder().build());
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     *
     * @return The seeded scattered 3D points
     */
    public static List<moe.tochi.osbtk.model.Vector3> scatter(Integer count) throws ApiException {
        return scatter(KeyframeScatterOptions.builder().count(count).build());
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The seeded scattered 3D points
     */
    public static List<moe.tochi.osbtk.model.Vector3> scatter(Integer count, KeyframeScatterOptions.Builder options) throws ApiException {
        return scatter(options.count(count).build());
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param options Generate seeded scattered 3D points around a center with a spread.
     *
     * @return The seeded scattered 3D points
     */
    public static List<moe.tochi.osbtk.model.Vector3> scatter(KeyframeScatterOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).scatter(new KeyframeScatterRequest()
            .count(options.count)
            .max(options.max)
            .min(options.min)
            .seed(options.seed)
            .spread(options.spread)).getValue();
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @return The simplified keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes() throws ApiException {
        return simplifyKeyframes(KeyframeSimplifyKeyframesOptions.builder().build());
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The keyframe channel to transform.
     *
     * @return The simplified keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes(Channel2d channel) throws ApiException {
        return simplifyKeyframes(KeyframeSimplifyKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The keyframe channel to transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The simplified keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes(Channel2d channel, KeyframeSimplifyKeyframesOptions.Builder options) throws ApiException {
        return simplifyKeyframes(options.channel(channel).build());
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param options Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @return The simplified keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes(KeyframeSimplifyKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).simplifyKeyframes(new KeyframeSimplifyKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .decimals(options.decimals)
            .kind(options.kind)
            .tolerance(options.tolerance)).getValue();
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @return The smoothed keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes() throws ApiException {
        return smoothKeyframes(KeyframeSmoothKeyframesOptions.builder().build());
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The keyframe channel to transform.
     *
     * @return The smoothed keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes(Channel2d channel) throws ApiException {
        return smoothKeyframes(KeyframeSmoothKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The keyframe channel to transform.
     * @param options A builder holding the remaining options; the positional values above take precedence.
     *
     * @return The smoothed keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes(Channel2d channel, KeyframeSmoothKeyframesOptions.Builder options) throws ApiException {
        return smoothKeyframes(options.channel(channel).build());
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param options Smooth keyframe values with a moving-average window.
     *
     * @return The smoothed keyframe channel or command list
     */
    public static moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes(KeyframeSmoothKeyframesOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).smoothKeyframes(new KeyframeSmoothKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .kind(options.kind)
            .window(options.window)).getValue();
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param index The stagger index.
     * @param step The stagger step.
     *
     * @return The stagger offset in milliseconds
     */
    public static double stagger(Integer index, Double step) throws ApiException {
        return stagger(KeyframeStaggerOptions.builder().index(index).step(step).build());
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @return The stagger offset in milliseconds
     */
    public static double stagger(KeyframeStaggerOptions options) throws ApiException {
        return new KeyframeAPI(configuration()).stagger(new KeyframeStaggerRequest()
            .index(options.index)
            .step(options.step)).getValue();
    }
}
