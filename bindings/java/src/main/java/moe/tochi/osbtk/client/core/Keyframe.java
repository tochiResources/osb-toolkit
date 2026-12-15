package moe.tochi.osbtk.client.core;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.KeyframeAPI;
import moe.tochi.osbtk.model.Channel2d;
import moe.tochi.osbtk.model.Easing;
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

/**
 * The OsbClient `Keyframe` client.
 */
public final class Keyframe {
    private final KeyframeAPI api;

    /**
     * Creates a Keyframe OsbClient.
     *
     * @param api the Keyframe API
     */
    public Keyframe(KeyframeAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Keyframe` client.
     *
     * @param value the value to test
     * @return true when the value is a `Keyframe` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Keyframe;
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @return The Keyframe.alignKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes() throws ApiException {
        return alignKeyframes(KeyframeAlignKeyframesOptions.builder().build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     *
     * @return The Keyframe.alignKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(Double beat) throws ApiException {
        return alignKeyframes(KeyframeAlignKeyframesOptions.builder().beat(beat).build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The `channel` value.
     *
     * @return The Keyframe.alignKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(Double beat, Channel2d channel) throws ApiException {
        return alignKeyframes(KeyframeAlignKeyframesOptions.builder().beat(beat).channel(channel).build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.alignKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(Double beat, Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return alignKeyframes(KeyframeAlignKeyframesOptions.builder().beat(beat).channel(channel).commands(commands).build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.alignKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(Double beat, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) throws ApiException {
        return alignKeyframes(KeyframeAlignKeyframesOptions.builder().beat(beat).channel(channel).commands(commands).kind(kind).build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param offset The alignment offset.
     *
     * @return The Keyframe.alignKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(Double beat, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double offset) throws ApiException {
        return alignKeyframes(KeyframeAlignKeyframesOptions.builder().beat(beat).channel(channel).commands(commands).kind(kind).offset(offset).build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param offset The alignment offset.
     * @param subdivision The alignment subdivision.
     *
     * @return The Keyframe.alignKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(Double beat, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double offset, Integer subdivision) throws ApiException {
        return alignKeyframes(KeyframeAlignKeyframesOptions.builder().beat(beat).channel(channel).commands(commands).kind(kind).offset(offset).subdivision(subdivision).build());
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param options A `Keyframe.alignKeyframes` request.
     *
     * @return The Keyframe.alignKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue alignKeyframes(KeyframeAlignKeyframesOptions options) throws ApiException {
        return api.alignKeyframes(new KeyframeAlignKeyframesRequest()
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
     * @return The keyframe helper result
     */
    public Object call(String name) throws ApiException {
        return call(HelperOptions.builder().name(name).build());
    }

    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @return The keyframe helper result
     */
    public Object call(String name, Object input) throws ApiException {
        return call(HelperOptions.builder().name(name).input(input).build());
    }

    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @return The keyframe helper result
     */
    public Object call(HelperOptions options) throws ApiException {
        return api.call(new HelperRequest()
            .input(options.input)
            .name(options.name)).getValue();
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     *
     * @return The Keyframe.easeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(Easing easing) throws ApiException {
        return easeKeyframes(KeyframeEaseKeyframesOptions.builder().easing(easing).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The `channel` value.
     *
     * @return The Keyframe.easeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(Easing easing, Channel2d channel) throws ApiException {
        return easeKeyframes(KeyframeEaseKeyframesOptions.builder().easing(easing).channel(channel).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.easeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(Easing easing, Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return easeKeyframes(KeyframeEaseKeyframesOptions.builder().easing(easing).channel(channel).commands(commands).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.easeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(Easing easing, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) throws ApiException {
        return easeKeyframes(KeyframeEaseKeyframesOptions.builder().easing(easing).channel(channel).commands(commands).kind(kind).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param samples The sample count.
     *
     * @return The Keyframe.easeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(Easing easing, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Integer samples) throws ApiException {
        return easeKeyframes(KeyframeEaseKeyframesOptions.builder().easing(easing).channel(channel).commands(commands).kind(kind).samples(samples).build());
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param options A `Keyframe.easeKeyframes` request.
     *
     * @return The Keyframe.easeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue easeKeyframes(KeyframeEaseKeyframesOptions options) throws ApiException {
        return api.easeKeyframes(new KeyframeEaseKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .easing(options.easing)
            .kind(options.kind)
            .samples(options.samples)).getValue();
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @return The Keyframe.flatten helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue flatten() throws ApiException {
        return flatten(KeyframeFlattenOptions.builder().build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     *
     * @return The Keyframe.flatten helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue flatten(String axis) throws ApiException {
        return flatten(KeyframeFlattenOptions.builder().axis(axis).build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     *
     * @return The Keyframe.flatten helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue flatten(String axis, Channel2d channel) throws ApiException {
        return flatten(KeyframeFlattenOptions.builder().axis(axis).channel(channel).build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.flatten helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue flatten(String axis, Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return flatten(KeyframeFlattenOptions.builder().axis(axis).channel(channel).commands(commands).build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.flatten helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue flatten(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) throws ApiException {
        return flatten(KeyframeFlattenOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param mode The flatten mode.
     *
     * @return The Keyframe.flatten helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue flatten(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, String mode) throws ApiException {
        return flatten(KeyframeFlattenOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).mode(mode).build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param mode The flatten mode.
     * @param value The constant value when `mode` is `value`.
     *
     * @return The Keyframe.flatten helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue flatten(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, String mode, Double value) throws ApiException {
        return flatten(KeyframeFlattenOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).mode(mode).value(value).build());
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param options A `Keyframe.flatten` request.
     *
     * @return The Keyframe.flatten helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue flatten(KeyframeFlattenOptions options) throws ApiException {
        return api.flatten(new KeyframeFlattenRequest()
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
     * @return The Keyframe.loopKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes() throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     *
     * @return The Keyframe.loopKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(Channel2d channel) throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.loopKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().channel(channel).commands(commands).build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     *
     * @return The Keyframe.loopKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count) throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().channel(channel).commands(commands).count(count).build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     *
     * @return The Keyframe.loopKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end) throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().channel(channel).commands(commands).count(count).end(end).build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.loopKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end, StoryboardCommandKind kind) throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().channel(channel).commands(commands).count(count).end(end).kind(kind).build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The `kind` value.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Keyframe.loopKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end, StoryboardCommandKind kind, Boolean pingPong) throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().channel(channel).commands(commands).count(count).end(end).kind(kind).pingPong(pingPong).build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The `kind` value.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Keyframe.loopKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end, StoryboardCommandKind kind, Boolean pingPong, Double start) throws ApiException {
        return loopKeyframes(KeyframeLoopKeyframesOptions.builder().channel(channel).commands(commands).count(count).end(end).kind(kind).pingPong(pingPong).start(start).build());
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param options A `Keyframe.loopKeyframes` request.
     *
     * @return The Keyframe.loopKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue loopKeyframes(KeyframeLoopKeyframesOptions options) throws ApiException {
        return api.loopKeyframes(new KeyframeLoopKeyframesRequest()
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
     * @return The Keyframe.mergeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mergeKeyframes(Channel2d other) throws ApiException {
        return mergeKeyframes(KeyframeMergeKeyframesOptions.builder().other(other).build());
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     *
     * @return The Keyframe.mergeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mergeKeyframes(Channel2d other, Double amount) throws ApiException {
        return mergeKeyframes(KeyframeMergeKeyframesOptions.builder().other(other).amount(amount).build());
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     * @param channel The `channel` value.
     *
     * @return The Keyframe.mergeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mergeKeyframes(Channel2d other, Double amount, Channel2d channel) throws ApiException {
        return mergeKeyframes(KeyframeMergeKeyframesOptions.builder().other(other).amount(amount).channel(channel).build());
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.mergeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mergeKeyframes(Channel2d other, Double amount, Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return mergeKeyframes(KeyframeMergeKeyframesOptions.builder().other(other).amount(amount).channel(channel).commands(commands).build());
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.mergeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mergeKeyframes(Channel2d other, Double amount, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) throws ApiException {
        return mergeKeyframes(KeyframeMergeKeyframesOptions.builder().other(other).amount(amount).channel(channel).commands(commands).kind(kind).build());
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param options A `Keyframe.mergeKeyframes` request.
     *
     * @return The Keyframe.mergeKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mergeKeyframes(KeyframeMergeKeyframesOptions options) throws ApiException {
        return api.mergeKeyframes(new KeyframeMergeKeyframesRequest()
            .amount(options.amount)
            .channel(options.channel)
            .commands(options.commands)
            .kind(options.kind)
            .other(options.other)).getValue();
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @return The Keyframe.mirror helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mirror() throws ApiException {
        return mirror(KeyframeMirrorOptions.builder().build());
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     *
     * @return The Keyframe.mirror helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mirror(String axis) throws ApiException {
        return mirror(KeyframeMirrorOptions.builder().axis(axis).build());
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     *
     * @return The Keyframe.mirror helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mirror(String axis, Channel2d channel) throws ApiException {
        return mirror(KeyframeMirrorOptions.builder().axis(axis).channel(channel).build());
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.mirror helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mirror(String axis, Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return mirror(KeyframeMirrorOptions.builder().axis(axis).channel(channel).commands(commands).build());
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.mirror helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mirror(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) throws ApiException {
        return mirror(KeyframeMirrorOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).build());
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param pivot The mirror pivot value.
     *
     * @return The Keyframe.mirror helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mirror(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double pivot) throws ApiException {
        return mirror(KeyframeMirrorOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).pivot(pivot).build());
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param options A `Keyframe.mirror` request.
     *
     * @return The Keyframe.mirror helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue mirror(KeyframeMirrorOptions options) throws ApiException {
        return api.mirror(new KeyframeMirrorRequest()
            .axis(options.axis)
            .channel(options.channel)
            .commands(options.commands)
            .kind(options.kind)
            .pivot(options.pivot)).getValue();
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @return The Keyframe.offsetKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes() throws ApiException {
        return offsetKeyframes(KeyframeOffsetKeyframesOptions.builder().build());
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     *
     * @return The Keyframe.offsetKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes(Channel2d channel) throws ApiException {
        return offsetKeyframes(KeyframeOffsetKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.offsetKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes(Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return offsetKeyframes(KeyframeOffsetKeyframesOptions.builder().channel(channel).commands(commands).build());
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param delta The offset delta.
     *
     * @return The Keyframe.offsetKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes(Channel2d channel, List<StoryboardCommand> commands, Double delta) throws ApiException {
        return offsetKeyframes(KeyframeOffsetKeyframesOptions.builder().channel(channel).commands(commands).delta(delta).build());
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param delta The offset delta.
     * @param deltaChannel The `deltaChannel` value.
     *
     * @return The Keyframe.offsetKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes(Channel2d channel, List<StoryboardCommand> commands, Double delta, Channel2d deltaChannel) throws ApiException {
        return offsetKeyframes(KeyframeOffsetKeyframesOptions.builder().channel(channel).commands(commands).delta(delta).deltaChannel(deltaChannel).build());
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param delta The offset delta.
     * @param deltaChannel The `deltaChannel` value.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.offsetKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes(Channel2d channel, List<StoryboardCommand> commands, Double delta, Channel2d deltaChannel, StoryboardCommandKind kind) throws ApiException {
        return offsetKeyframes(KeyframeOffsetKeyframesOptions.builder().channel(channel).commands(commands).delta(delta).deltaChannel(deltaChannel).kind(kind).build());
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param options A `Keyframe.offsetKeyframes` request.
     *
     * @return The Keyframe.offsetKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue offsetKeyframes(KeyframeOffsetKeyframesOptions options) throws ApiException {
        return api.offsetKeyframes(new KeyframeOffsetKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .delta(options.delta)
            .deltaChannel(options.deltaChannel)
            .kind(options.kind)).getValue();
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @return The Keyframe.pulse helper result
     */
    public moe.tochi.osbtk.model.Channel2d pulse() throws ApiException {
        return pulse(KeyframePulseOptions.builder().build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     *
     * @return The Keyframe.pulse helper result
     */
    public moe.tochi.osbtk.model.Channel2d pulse(Double amplitude) throws ApiException {
        return pulse(KeyframePulseOptions.builder().amplitude(amplitude).build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     *
     * @return The Keyframe.pulse helper result
     */
    public moe.tochi.osbtk.model.Channel2d pulse(Double amplitude, Double base) throws ApiException {
        return pulse(KeyframePulseOptions.builder().amplitude(amplitude).base(base).build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     *
     * @return The Keyframe.pulse helper result
     */
    public moe.tochi.osbtk.model.Channel2d pulse(Double amplitude, Double base, Double duration) throws ApiException {
        return pulse(KeyframePulseOptions.builder().amplitude(amplitude).base(base).duration(duration).build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     * @param frequency The pulse frequency.
     *
     * @return The Keyframe.pulse helper result
     */
    public moe.tochi.osbtk.model.Channel2d pulse(Double amplitude, Double base, Double duration, Double frequency) throws ApiException {
        return pulse(KeyframePulseOptions.builder().amplitude(amplitude).base(base).duration(duration).frequency(frequency).build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     * @param frequency The pulse frequency.
     * @param phase The pulse phase.
     *
     * @return The Keyframe.pulse helper result
     */
    public moe.tochi.osbtk.model.Channel2d pulse(Double amplitude, Double base, Double duration, Double frequency, Double phase) throws ApiException {
        return pulse(KeyframePulseOptions.builder().amplitude(amplitude).base(base).duration(duration).frequency(frequency).phase(phase).build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     * @param frequency The pulse frequency.
     * @param phase The pulse phase.
     * @param step The sample step.
     *
     * @return The Keyframe.pulse helper result
     */
    public moe.tochi.osbtk.model.Channel2d pulse(Double amplitude, Double base, Double duration, Double frequency, Double phase, Double step) throws ApiException {
        return pulse(KeyframePulseOptions.builder().amplitude(amplitude).base(base).duration(duration).frequency(frequency).phase(phase).step(step).build());
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param options A `Keyframe.pulse` request.
     *
     * @return The Keyframe.pulse helper result
     */
    public moe.tochi.osbtk.model.Channel2d pulse(KeyframePulseOptions options) throws ApiException {
        return api.pulse(new KeyframePulseRequest()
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
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize() throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     *
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize(String axis) throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().axis(axis).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     *
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize(String axis, Channel2d channel) throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().axis(axis).channel(channel).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize(String axis, Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().axis(axis).channel(channel).commands(commands).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double max) throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).max(max).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double max, Double min) throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).max(max).min(min).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param seed The deterministic randomization seed.
     *
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double max, Double min, Long seed) throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).max(max).min(min).seed(seed).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param seed The deterministic randomization seed.
     * @param step The sample step.
     *
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize(String axis, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Double max, Double min, Long seed, Double step) throws ApiException {
        return randomize(KeyframeRandomizeOptions.builder().axis(axis).channel(channel).commands(commands).kind(kind).max(max).min(min).seed(seed).step(step).build());
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param options A `Keyframe.randomize` request.
     *
     * @return The Keyframe.randomize helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue randomize(KeyframeRandomizeOptions options) throws ApiException {
        return api.randomize(new KeyframeRandomizeRequest()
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
     * @return The Keyframe.repeatKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes() throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     *
     * @return The Keyframe.repeatKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(Channel2d channel) throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.repeatKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().channel(channel).commands(commands).build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     *
     * @return The Keyframe.repeatKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count) throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().channel(channel).commands(commands).count(count).build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     *
     * @return The Keyframe.repeatKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end) throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().channel(channel).commands(commands).count(count).end(end).build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.repeatKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end, StoryboardCommandKind kind) throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().channel(channel).commands(commands).count(count).end(end).kind(kind).build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The `kind` value.
     * @param pingPong Whether repeats ping-pong.
     *
     * @return The Keyframe.repeatKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end, StoryboardCommandKind kind, Boolean pingPong) throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().channel(channel).commands(commands).count(count).end(end).kind(kind).pingPong(pingPong).build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The `kind` value.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @return The Keyframe.repeatKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, Double end, StoryboardCommandKind kind, Boolean pingPong, Double start) throws ApiException {
        return repeatKeyframes(KeyframeRepeatKeyframesOptions.builder().channel(channel).commands(commands).count(count).end(end).kind(kind).pingPong(pingPong).start(start).build());
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param options A `Keyframe.repeatKeyframes` request.
     *
     * @return The Keyframe.repeatKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue repeatKeyframes(KeyframeRepeatKeyframesOptions options) throws ApiException {
        return api.repeatKeyframes(new KeyframeRepeatKeyframesRequest()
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
     * @return The Keyframe.resampleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes() throws ApiException {
        return resampleKeyframes(KeyframeResampleKeyframesOptions.builder().build());
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     *
     * @return The Keyframe.resampleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes(Channel2d channel) throws ApiException {
        return resampleKeyframes(KeyframeResampleKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.resampleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes(Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return resampleKeyframes(KeyframeResampleKeyframesOptions.builder().channel(channel).commands(commands).build());
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The sample count.
     *
     * @return The Keyframe.resampleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count) throws ApiException {
        return resampleKeyframes(KeyframeResampleKeyframesOptions.builder().channel(channel).commands(commands).count(count).build());
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The sample count.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.resampleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, StoryboardCommandKind kind) throws ApiException {
        return resampleKeyframes(KeyframeResampleKeyframesOptions.builder().channel(channel).commands(commands).count(count).kind(kind).build());
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The sample count.
     * @param kind The `kind` value.
     * @param step The sample step.
     *
     * @return The Keyframe.resampleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer count, StoryboardCommandKind kind, Double step) throws ApiException {
        return resampleKeyframes(KeyframeResampleKeyframesOptions.builder().channel(channel).commands(commands).count(count).kind(kind).step(step).build());
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param options A `Keyframe.resampleKeyframes` request.
     *
     * @return The Keyframe.resampleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue resampleKeyframes(KeyframeResampleKeyframesOptions options) throws ApiException {
        return api.resampleKeyframes(new KeyframeResampleKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .count(options.count)
            .kind(options.kind)
            .step(options.step)).getValue();
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @return The Keyframe.reverseKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes() throws ApiException {
        return reverseKeyframes(KeyframeReverseKeyframesOptions.builder().build());
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     *
     * @return The Keyframe.reverseKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes(Channel2d channel) throws ApiException {
        return reverseKeyframes(KeyframeReverseKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.reverseKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes(Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return reverseKeyframes(KeyframeReverseKeyframesOptions.builder().channel(channel).commands(commands).build());
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param end The range end time.
     *
     * @return The Keyframe.reverseKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes(Channel2d channel, List<StoryboardCommand> commands, Double end) throws ApiException {
        return reverseKeyframes(KeyframeReverseKeyframesOptions.builder().channel(channel).commands(commands).end(end).build());
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param end The range end time.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.reverseKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes(Channel2d channel, List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind) throws ApiException {
        return reverseKeyframes(KeyframeReverseKeyframesOptions.builder().channel(channel).commands(commands).end(end).kind(kind).build());
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param end The range end time.
     * @param kind The `kind` value.
     * @param start The range start time.
     *
     * @return The Keyframe.reverseKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes(Channel2d channel, List<StoryboardCommand> commands, Double end, StoryboardCommandKind kind, Double start) throws ApiException {
        return reverseKeyframes(KeyframeReverseKeyframesOptions.builder().channel(channel).commands(commands).end(end).kind(kind).start(start).build());
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param options A `Keyframe.reverseKeyframes` request.
     *
     * @return The Keyframe.reverseKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue reverseKeyframes(KeyframeReverseKeyframesOptions options) throws ApiException {
        return api.reverseKeyframes(new KeyframeReverseKeyframesRequest()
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
     * @return The Keyframe.scaleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue scaleKeyframes(Double factor) throws ApiException {
        return scaleKeyframes(KeyframeScaleKeyframesOptions.builder().factor(factor).build());
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param channel The `channel` value.
     *
     * @return The Keyframe.scaleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue scaleKeyframes(Double factor, Channel2d channel) throws ApiException {
        return scaleKeyframes(KeyframeScaleKeyframesOptions.builder().factor(factor).channel(channel).build());
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.scaleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue scaleKeyframes(Double factor, Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return scaleKeyframes(KeyframeScaleKeyframesOptions.builder().factor(factor).channel(channel).commands(commands).build());
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.scaleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue scaleKeyframes(Double factor, Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) throws ApiException {
        return scaleKeyframes(KeyframeScaleKeyframesOptions.builder().factor(factor).channel(channel).commands(commands).kind(kind).build());
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param options A `Keyframe.scaleKeyframes` request.
     *
     * @return The Keyframe.scaleKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue scaleKeyframes(KeyframeScaleKeyframesOptions options) throws ApiException {
        return api.scaleKeyframes(new KeyframeScaleKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .factor(options.factor)
            .kind(options.kind)).getValue();
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @return The Keyframe.scatter helper result
     */
    public List<moe.tochi.osbtk.model.Vector3> scatter() throws ApiException {
        return scatter(KeyframeScatterOptions.builder().build());
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     *
     * @return The Keyframe.scatter helper result
     */
    public List<moe.tochi.osbtk.model.Vector3> scatter(Integer count) throws ApiException {
        return scatter(KeyframeScatterOptions.builder().count(count).build());
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     *
     * @return The Keyframe.scatter helper result
     */
    public List<moe.tochi.osbtk.model.Vector3> scatter(Integer count, List<Double> max) throws ApiException {
        return scatter(KeyframeScatterOptions.builder().count(count).max(max).build());
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     * @param min The minimum corner.
     *
     * @return The Keyframe.scatter helper result
     */
    public List<moe.tochi.osbtk.model.Vector3> scatter(Integer count, List<Double> max, List<Double> min) throws ApiException {
        return scatter(KeyframeScatterOptions.builder().count(count).max(max).min(min).build());
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     * @param min The minimum corner.
     * @param seed The deterministic randomization seed.
     *
     * @return The Keyframe.scatter helper result
     */
    public List<moe.tochi.osbtk.model.Vector3> scatter(Integer count, List<Double> max, List<Double> min, Long seed) throws ApiException {
        return scatter(KeyframeScatterOptions.builder().count(count).max(max).min(min).seed(seed).build());
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     * @param min The minimum corner.
     * @param seed The deterministic randomization seed.
     * @param spread The scatter spread.
     *
     * @return The Keyframe.scatter helper result
     */
    public List<moe.tochi.osbtk.model.Vector3> scatter(Integer count, List<Double> max, List<Double> min, Long seed, Double spread) throws ApiException {
        return scatter(KeyframeScatterOptions.builder().count(count).max(max).min(min).seed(seed).spread(spread).build());
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param options A `Keyframe.scatter` request.
     *
     * @return The Keyframe.scatter helper result
     */
    public List<moe.tochi.osbtk.model.Vector3> scatter(KeyframeScatterOptions options) throws ApiException {
        return api.scatter(new KeyframeScatterRequest()
            .count(options.count)
            .max(options.max)
            .min(options.min)
            .seed(options.seed)
            .spread(options.spread)).getValue();
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @return The Keyframe.simplifyKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes() throws ApiException {
        return simplifyKeyframes(KeyframeSimplifyKeyframesOptions.builder().build());
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     *
     * @return The Keyframe.simplifyKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes(Channel2d channel) throws ApiException {
        return simplifyKeyframes(KeyframeSimplifyKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.simplifyKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes(Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return simplifyKeyframes(KeyframeSimplifyKeyframesOptions.builder().channel(channel).commands(commands).build());
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param decimals The decimal precision.
     *
     * @return The Keyframe.simplifyKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer decimals) throws ApiException {
        return simplifyKeyframes(KeyframeSimplifyKeyframesOptions.builder().channel(channel).commands(commands).decimals(decimals).build());
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param decimals The decimal precision.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.simplifyKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer decimals, StoryboardCommandKind kind) throws ApiException {
        return simplifyKeyframes(KeyframeSimplifyKeyframesOptions.builder().channel(channel).commands(commands).decimals(decimals).kind(kind).build());
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param decimals The decimal precision.
     * @param kind The `kind` value.
     * @param tolerance The simplification tolerance.
     *
     * @return The Keyframe.simplifyKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes(Channel2d channel, List<StoryboardCommand> commands, Integer decimals, StoryboardCommandKind kind, Double tolerance) throws ApiException {
        return simplifyKeyframes(KeyframeSimplifyKeyframesOptions.builder().channel(channel).commands(commands).decimals(decimals).kind(kind).tolerance(tolerance).build());
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param options A `Keyframe.simplifyKeyframes` request.
     *
     * @return The Keyframe.simplifyKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue simplifyKeyframes(KeyframeSimplifyKeyframesOptions options) throws ApiException {
        return api.simplifyKeyframes(new KeyframeSimplifyKeyframesRequest()
            .channel(options.channel)
            .commands(options.commands)
            .decimals(options.decimals)
            .kind(options.kind)
            .tolerance(options.tolerance)).getValue();
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @return The Keyframe.smoothKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes() throws ApiException {
        return smoothKeyframes(KeyframeSmoothKeyframesOptions.builder().build());
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The `channel` value.
     *
     * @return The Keyframe.smoothKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes(Channel2d channel) throws ApiException {
        return smoothKeyframes(KeyframeSmoothKeyframesOptions.builder().channel(channel).build());
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @return The Keyframe.smoothKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes(Channel2d channel, List<StoryboardCommand> commands) throws ApiException {
        return smoothKeyframes(KeyframeSmoothKeyframesOptions.builder().channel(channel).commands(commands).build());
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @return The Keyframe.smoothKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes(Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind) throws ApiException {
        return smoothKeyframes(KeyframeSmoothKeyframesOptions.builder().channel(channel).commands(commands).kind(kind).build());
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param window The smoothing window size.
     *
     * @return The Keyframe.smoothKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes(Channel2d channel, List<StoryboardCommand> commands, StoryboardCommandKind kind, Integer window) throws ApiException {
        return smoothKeyframes(KeyframeSmoothKeyframesOptions.builder().channel(channel).commands(commands).kind(kind).window(window).build());
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param options A `Keyframe.smoothKeyframes` request.
     *
     * @return The Keyframe.smoothKeyframes helper result
     */
    public moe.tochi.osbtk.model.KeyframeTransformValue smoothKeyframes(KeyframeSmoothKeyframesOptions options) throws ApiException {
        return api.smoothKeyframes(new KeyframeSmoothKeyframesRequest()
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
     * @return The Keyframe.stagger helper result
     */
    public double stagger(Integer index, Double step) throws ApiException {
        return stagger(KeyframeStaggerOptions.builder().index(index).step(step).build());
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options A `Keyframe.stagger` request.
     *
     * @return The Keyframe.stagger helper result
     */
    public double stagger(KeyframeStaggerOptions options) throws ApiException {
        return api.stagger(new KeyframeStaggerRequest()
            .index(options.index)
            .step(options.step)).getValue();
    }
}
