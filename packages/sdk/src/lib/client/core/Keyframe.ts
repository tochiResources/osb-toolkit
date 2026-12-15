import { KeyframeAPI } from '../../api/KeyframeAPI';
import type { Channel2d } from '../../models/Channel2d';
import type { Easing } from '../../models/Easing';
import type { KeyframeTransformValue } from '../../models/KeyframeTransformValue';
import type { StoryboardCommand } from '../../models/StoryboardCommand';
import type { StoryboardCommandKind } from '../../models/StoryboardCommandKind';
import type { Vector3 } from '../../models/Vector3';
import type { HelperOptions, KeyframeAlignKeyframesOptions, KeyframeEaseKeyframesOptions, KeyframeFlattenOptions, KeyframeLoopKeyframesOptions, KeyframeMergeKeyframesOptions, KeyframeMirrorOptions, KeyframeOffsetKeyframesOptions, KeyframePulseOptions, KeyframeRandomizeOptions, KeyframeRepeatKeyframesOptions, KeyframeResampleKeyframesOptions, KeyframeReverseKeyframesOptions, KeyframeScaleKeyframesOptions, KeyframeScatterOptions, KeyframeSimplifyKeyframesOptions, KeyframeSmoothKeyframesOptions, KeyframeStaggerOptions } from '../options';
import { isHelperOptions, isKeyframeAlignKeyframesOptions, isKeyframeEaseKeyframesOptions, isKeyframeFlattenOptions, isKeyframeLoopKeyframesOptions, isKeyframeMergeKeyframesOptions, isKeyframeMirrorOptions, isKeyframeOffsetKeyframesOptions, isKeyframePulseOptions, isKeyframeRandomizeOptions, isKeyframeRepeatKeyframesOptions, isKeyframeResampleKeyframesOptions, isKeyframeReverseKeyframesOptions, isKeyframeScaleKeyframesOptions, isKeyframeScatterOptions, isKeyframeSimplifyKeyframesOptions, isKeyframeSmoothKeyframesOptions, isKeyframeStaggerOptions } from '../options';

/**
 * The osbClient `Keyframe` client.
 */
export class Keyframe {
    /**
     * Creates a new `Keyframe` client.
     */
    constructor(private readonly api: KeyframeAPI) {}

    /**
     * Returns whether `value` is a `Keyframe` instance.
     */
    static instanceOf(value: unknown): value is Keyframe {
        return value instanceof Keyframe;
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(beat: number | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(beat: number | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param offset The alignment offset.
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, offset: number | null): Promise<KeyframeTransformValue>;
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
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, offset: number | null, subdivision: number | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param options A `Keyframe.alignKeyframes` request.
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(options: KeyframeAlignKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param options A `Keyframe.alignKeyframes` request.
     *
     * @returns The Keyframe.alignKeyframes helper result
     */
    async alignKeyframes(optionsOrBeat?: KeyframeAlignKeyframesOptions | number | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, offset?: number | null, subdivision?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeAlignKeyframesOptions = isKeyframeAlignKeyframesOptions(optionsOrBeat)
            ? optionsOrBeat
            : ({ beat: optionsOrBeat, channel: channel, commands: commands, kind: kind, offset: offset, subdivision: subdivision } as KeyframeAlignKeyframesOptions);
        return (await this.api.alignKeyframes(options)).value;
    }

    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe helper result
     */
    async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe helper result
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe helper result
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe helper result
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     *
     * @returns The Keyframe.easeKeyframes helper result
     */
    async easeKeyframes(easing: Easing): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.easeKeyframes helper result
     */
    async easeKeyframes(easing: Easing, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.easeKeyframes helper result
     */
    async easeKeyframes(easing: Easing, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.easeKeyframes helper result
     */
    async easeKeyframes(easing: Easing, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param samples The sample count.
     *
     * @returns The Keyframe.easeKeyframes helper result
     */
    async easeKeyframes(easing: Easing, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, samples: number | null): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param options A `Keyframe.easeKeyframes` request.
     *
     * @returns The Keyframe.easeKeyframes helper result
     */
    async easeKeyframes(options: KeyframeEaseKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param options A `Keyframe.easeKeyframes` request.
     *
     * @returns The Keyframe.easeKeyframes helper result
     */
    async easeKeyframes(optionsOrEasing?: KeyframeEaseKeyframesOptions | Easing, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, samples?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeEaseKeyframesOptions = isKeyframeEaseKeyframesOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, channel: channel, commands: commands, kind: kind, samples: samples } as KeyframeEaseKeyframesOptions);
        return (await this.api.easeKeyframes(options)).value;
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(axis: string | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(axis: string | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param mode The flatten mode.
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, mode: string | null): Promise<KeyframeTransformValue>;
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
     * @returns The Keyframe.flatten helper result
     */
    async flatten(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, mode: string | null, value: number | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param options A `Keyframe.flatten` request.
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(options: KeyframeFlattenOptions): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param options A `Keyframe.flatten` request.
     *
     * @returns The Keyframe.flatten helper result
     */
    async flatten(optionsOrAxis?: KeyframeFlattenOptions | string | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, mode?: string | null, value?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeFlattenOptions = isKeyframeFlattenOptions(optionsOrAxis)
            ? optionsOrAxis
            : ({ axis: optionsOrAxis, channel: channel, commands: commands, kind: kind, mode: mode, value: value } as KeyframeFlattenOptions);
        return (await this.api.flatten(options)).value;
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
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
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null): Promise<KeyframeTransformValue>;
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
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null, start: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param options A `Keyframe.loopKeyframes` request.
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(options: KeyframeLoopKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param options A `Keyframe.loopKeyframes` request.
     *
     * @returns The Keyframe.loopKeyframes helper result
     */
    async loopKeyframes(optionsOrChannel?: KeyframeLoopKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, count?: number | null, end?: number | null, kind?: StoryboardCommandKind | null, pingPong?: boolean | null, start?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeLoopKeyframesOptions = isKeyframeLoopKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, count: count, end: end, kind: kind, pingPong: pingPong, start: start } as KeyframeLoopKeyframesOptions);
        return (await this.api.loopKeyframes(options)).value;
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     *
     * @returns The Keyframe.mergeKeyframes helper result
     */
    async mergeKeyframes(other: Channel2d): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     *
     * @returns The Keyframe.mergeKeyframes helper result
     */
    async mergeKeyframes(other: Channel2d, amount: number | null): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.mergeKeyframes helper result
     */
    async mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.mergeKeyframes helper result
     */
    async mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.mergeKeyframes helper result
     */
    async mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param options A `Keyframe.mergeKeyframes` request.
     *
     * @returns The Keyframe.mergeKeyframes helper result
     */
    async mergeKeyframes(options: KeyframeMergeKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param options A `Keyframe.mergeKeyframes` request.
     *
     * @returns The Keyframe.mergeKeyframes helper result
     */
    async mergeKeyframes(optionsOrOther?: KeyframeMergeKeyframesOptions | Channel2d, amount?: number | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null): Promise<KeyframeTransformValue> {
        const options: KeyframeMergeKeyframesOptions = isKeyframeMergeKeyframesOptions(optionsOrOther)
            ? optionsOrOther
            : ({ other: optionsOrOther, amount: amount, channel: channel, commands: commands, kind: kind } as KeyframeMergeKeyframesOptions);
        return (await this.api.mergeKeyframes(options)).value;
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(axis: string | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(axis: string | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param pivot The mirror pivot value.
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, pivot: number | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param options A `Keyframe.mirror` request.
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(options: KeyframeMirrorOptions): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param options A `Keyframe.mirror` request.
     *
     * @returns The Keyframe.mirror helper result
     */
    async mirror(optionsOrAxis?: KeyframeMirrorOptions | string | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, pivot?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeMirrorOptions = isKeyframeMirrorOptions(optionsOrAxis)
            ? optionsOrAxis
            : ({ axis: optionsOrAxis, channel: channel, commands: commands, kind: kind, pivot: pivot } as KeyframeMirrorOptions);
        return (await this.api.mirror(options)).value;
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param delta The offset delta.
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param delta The offset delta.
     * @param deltaChannel The `deltaChannel` value.
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null, deltaChannel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param delta The offset delta.
     * @param deltaChannel The `deltaChannel` value.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null, deltaChannel: Channel2d | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param options A `Keyframe.offsetKeyframes` request.
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(options: KeyframeOffsetKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param options A `Keyframe.offsetKeyframes` request.
     *
     * @returns The Keyframe.offsetKeyframes helper result
     */
    async offsetKeyframes(optionsOrChannel?: KeyframeOffsetKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, delta?: number | null, deltaChannel?: Channel2d | null, kind?: StoryboardCommandKind | null): Promise<KeyframeTransformValue> {
        const options: KeyframeOffsetKeyframesOptions = isKeyframeOffsetKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, delta: delta, deltaChannel: deltaChannel, kind: kind } as KeyframeOffsetKeyframesOptions);
        return (await this.api.offsetKeyframes(options)).value;
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(amplitude: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(amplitude: number | null, base: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(amplitude: number | null, base: number | null, duration: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     * @param frequency The pulse frequency.
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     * @param frequency The pulse frequency.
     * @param phase The pulse phase.
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null, phase: number | null): Promise<Channel2d>;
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
     * @returns The Keyframe.pulse helper result
     */
    async pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null, phase: number | null, step: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param options A `Keyframe.pulse` request.
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(options: KeyframePulseOptions): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param options A `Keyframe.pulse` request.
     *
     * @returns The Keyframe.pulse helper result
     */
    async pulse(optionsOrAmplitude?: KeyframePulseOptions | number | null, base?: number | null, duration?: number | null, frequency?: number | null, phase?: number | null, step?: number | null): Promise<Channel2d> {
        const options: KeyframePulseOptions = isKeyframePulseOptions(optionsOrAmplitude)
            ? optionsOrAmplitude
            : ({ amplitude: optionsOrAmplitude, base: base, duration: duration, frequency: frequency, phase: phase, step: step } as KeyframePulseOptions);
        return (await this.api.pulse(options)).value;
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(axis: string | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(axis: string | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param max The randomization maximum.
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null): Promise<KeyframeTransformValue>;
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
     * @returns The Keyframe.randomize helper result
     */
    async randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): Promise<KeyframeTransformValue>;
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
     * @returns The Keyframe.randomize helper result
     */
    async randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, seed: number | null): Promise<KeyframeTransformValue>;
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
     * @returns The Keyframe.randomize helper result
     */
    async randomize(axis: string | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, seed: number | null, step: number | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param options A `Keyframe.randomize` request.
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(options: KeyframeRandomizeOptions): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param options A `Keyframe.randomize` request.
     *
     * @returns The Keyframe.randomize helper result
     */
    async randomize(optionsOrAxis?: KeyframeRandomizeOptions | string | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, max?: number | null, min?: number | null, seed?: number | null, step?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeRandomizeOptions = isKeyframeRandomizeOptions(optionsOrAxis)
            ? optionsOrAxis
            : ({ axis: optionsOrAxis, channel: channel, commands: commands, kind: kind, max: max, min: min, seed: seed, step: step } as KeyframeRandomizeOptions);
        return (await this.api.randomize(options)).value;
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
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
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null): Promise<KeyframeTransformValue>;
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
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null, start: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param options A `Keyframe.repeatKeyframes` request.
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(options: KeyframeRepeatKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param options A `Keyframe.repeatKeyframes` request.
     *
     * @returns The Keyframe.repeatKeyframes helper result
     */
    async repeatKeyframes(optionsOrChannel?: KeyframeRepeatKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, count?: number | null, end?: number | null, kind?: StoryboardCommandKind | null, pingPong?: boolean | null, start?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeRepeatKeyframesOptions = isKeyframeRepeatKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, count: count, end: end, kind: kind, pingPong: pingPong, start: start } as KeyframeRepeatKeyframesOptions);
        return (await this.api.repeatKeyframes(options)).value;
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The sample count.
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The sample count.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The sample count.
     * @param kind The `kind` value.
     * @param step The sample step.
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, kind: StoryboardCommandKind | null, step: number | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param options A `Keyframe.resampleKeyframes` request.
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(options: KeyframeResampleKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param options A `Keyframe.resampleKeyframes` request.
     *
     * @returns The Keyframe.resampleKeyframes helper result
     */
    async resampleKeyframes(optionsOrChannel?: KeyframeResampleKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, count?: number | null, kind?: StoryboardCommandKind | null, step?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeResampleKeyframesOptions = isKeyframeResampleKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, count: count, kind: kind, step: step } as KeyframeResampleKeyframesOptions);
        return (await this.api.resampleKeyframes(options)).value;
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param end The range end time.
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param end The range end time.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param end The range end time.
     * @param kind The `kind` value.
     * @param start The range start time.
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null, kind: StoryboardCommandKind | null, start: number | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param options A `Keyframe.reverseKeyframes` request.
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(options: KeyframeReverseKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param options A `Keyframe.reverseKeyframes` request.
     *
     * @returns The Keyframe.reverseKeyframes helper result
     */
    async reverseKeyframes(optionsOrChannel?: KeyframeReverseKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, end?: number | null, kind?: StoryboardCommandKind | null, start?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeReverseKeyframesOptions = isKeyframeReverseKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, end: end, kind: kind, start: start } as KeyframeReverseKeyframesOptions);
        return (await this.api.reverseKeyframes(options)).value;
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     *
     * @returns The Keyframe.scaleKeyframes helper result
     */
    async scaleKeyframes(factor: number): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.scaleKeyframes helper result
     */
    async scaleKeyframes(factor: number, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.scaleKeyframes helper result
     */
    async scaleKeyframes(factor: number, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.scaleKeyframes helper result
     */
    async scaleKeyframes(factor: number, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param options A `Keyframe.scaleKeyframes` request.
     *
     * @returns The Keyframe.scaleKeyframes helper result
     */
    async scaleKeyframes(options: KeyframeScaleKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param options A `Keyframe.scaleKeyframes` request.
     *
     * @returns The Keyframe.scaleKeyframes helper result
     */
    async scaleKeyframes(optionsOrFactor?: KeyframeScaleKeyframesOptions | number, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null): Promise<KeyframeTransformValue> {
        const options: KeyframeScaleKeyframesOptions = isKeyframeScaleKeyframesOptions(optionsOrFactor)
            ? optionsOrFactor
            : ({ factor: optionsOrFactor, channel: channel, commands: commands, kind: kind } as KeyframeScaleKeyframesOptions);
        return (await this.api.scaleKeyframes(options)).value;
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(count: number | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(count: number | null, max: number[] | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     * @param min The minimum corner.
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(count: number | null, max: number[] | null, min: number[] | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     * @param min The minimum corner.
     * @param seed The deterministic randomization seed.
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(count: number | null, max: number[] | null, min: number[] | null, seed: number | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     * @param min The minimum corner.
     * @param seed The deterministic randomization seed.
     * @param spread The scatter spread.
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(count: number | null, max: number[] | null, min: number[] | null, seed: number | null, spread: number | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param options A `Keyframe.scatter` request.
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(options: KeyframeScatterOptions): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param options A `Keyframe.scatter` request.
     *
     * @returns The Keyframe.scatter helper result
     */
    async scatter(optionsOrCount?: KeyframeScatterOptions | number | null, max?: number[] | null, min?: number[] | null, seed?: number | null, spread?: number | null): Promise<Vector3[]> {
        const options: KeyframeScatterOptions = isKeyframeScatterOptions(optionsOrCount)
            ? optionsOrCount
            : ({ count: optionsOrCount, max: max, min: min, seed: seed, spread: spread } as KeyframeScatterOptions);
        return (await this.api.scatter(options)).value;
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param decimals The decimal precision.
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param decimals The decimal precision.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param decimals The decimal precision.
     * @param kind The `kind` value.
     * @param tolerance The simplification tolerance.
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null, kind: StoryboardCommandKind | null, tolerance: number | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param options A `Keyframe.simplifyKeyframes` request.
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(options: KeyframeSimplifyKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param options A `Keyframe.simplifyKeyframes` request.
     *
     * @returns The Keyframe.simplifyKeyframes helper result
     */
    async simplifyKeyframes(optionsOrChannel?: KeyframeSimplifyKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, decimals?: number | null, kind?: StoryboardCommandKind | null, tolerance?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeSimplifyKeyframesOptions = isKeyframeSimplifyKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, decimals: decimals, kind: kind, tolerance: tolerance } as KeyframeSimplifyKeyframesOptions);
        return (await this.api.simplifyKeyframes(options)).value;
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @returns The Keyframe.smoothKeyframes helper result
     */
    async smoothKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The `channel` value.
     *
     * @returns The Keyframe.smoothKeyframes helper result
     */
    async smoothKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The Keyframe.smoothKeyframes helper result
     */
    async smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     *
     * @returns The Keyframe.smoothKeyframes helper result
     */
    async smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The `channel` value.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The `kind` value.
     * @param window The smoothing window size.
     *
     * @returns The Keyframe.smoothKeyframes helper result
     */
    async smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, window: number | null): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param options A `Keyframe.smoothKeyframes` request.
     *
     * @returns The Keyframe.smoothKeyframes helper result
     */
    async smoothKeyframes(options: KeyframeSmoothKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param options A `Keyframe.smoothKeyframes` request.
     *
     * @returns The Keyframe.smoothKeyframes helper result
     */
    async smoothKeyframes(optionsOrChannel?: KeyframeSmoothKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, window?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeSmoothKeyframesOptions = isKeyframeSmoothKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, kind: kind, window: window } as KeyframeSmoothKeyframesOptions);
        return (await this.api.smoothKeyframes(options)).value;
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param index The stagger index.
     * @param step The stagger step.
     *
     * @returns The Keyframe.stagger helper result
     */
    async stagger(index: number, step: number): Promise<number>;
    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options A `Keyframe.stagger` request.
     *
     * @returns The Keyframe.stagger helper result
     */
    async stagger(options: KeyframeStaggerOptions): Promise<number>;
    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options A `Keyframe.stagger` request.
     *
     * @returns The Keyframe.stagger helper result
     */
    async stagger(optionsOrIndex?: KeyframeStaggerOptions | number, step?: number): Promise<number> {
        const options: KeyframeStaggerOptions = isKeyframeStaggerOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, step: step } as KeyframeStaggerOptions);
        return (await this.api.stagger(options)).value;
    }
}
