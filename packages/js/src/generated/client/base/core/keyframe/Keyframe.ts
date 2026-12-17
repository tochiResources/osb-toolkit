import type { Configuration } from '../../../../runtime';
import { KeyframeAPI } from '../../../../api/keyframe/KeyframeAPI';
import type { Channel2d } from '../../../../models/keyframe/Channel2d';
import type { ChannelAxis } from '../../../../models/keyframe/ChannelAxis';
import type { EasingValue } from '../../../../models/easing/EasingValue';
import type { FlattenMode } from '../../../../models/keyframe/FlattenMode';
import type { KeyframeTransformValue } from '../../../../models/keyframe/KeyframeTransformValue';
import type { StoryboardCommand } from '../../../../models/command/StoryboardCommand';
import type { StoryboardCommandKind } from '../../../../models/command/StoryboardCommandKind';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { Vector4 } from '../../../../models/core/Vector4';
import type { HelperOptions, KeyframeAlignKeyframesOptions, KeyframeEaseKeyframesOptions, KeyframeFlattenOptions, KeyframeLoopKeyframesOptions, KeyframeMergeKeyframesOptions, KeyframeMirrorOptions, KeyframeOffsetKeyframesOptions, KeyframePulseOptions, KeyframeRandomizeOptions, KeyframeRepeatKeyframesOptions, KeyframeResampleKeyframesOptions, KeyframeReverseKeyframesOptions, KeyframeScaleKeyframesOptions, KeyframeScatterOptions, KeyframeSimplifyKeyframesOptions, KeyframeSmoothKeyframesOptions, KeyframeStaggerOptions } from '../../../options';
import { isHelperOptions, isKeyframeAlignKeyframesOptions, isKeyframeEaseKeyframesOptions, isKeyframeFlattenOptions, isKeyframeLoopKeyframesOptions, isKeyframeMergeKeyframesOptions, isKeyframeMirrorOptions, isKeyframeOffsetKeyframesOptions, isKeyframePulseOptions, isKeyframeRandomizeOptions, isKeyframeRepeatKeyframesOptions, isKeyframeResampleKeyframesOptions, isKeyframeReverseKeyframesOptions, isKeyframeScaleKeyframesOptions, isKeyframeScatterOptions, isKeyframeSimplifyKeyframesOptions, isKeyframeSmoothKeyframesOptions, isKeyframeStaggerOptions } from '../../../options';
import type { CommandEasing, CubicBezierEasingInput } from '../../../options';
import { isCommandEasing, normalizeCommandEasing } from '../../../options';

/**
 * The stateless osbClient `Keyframe` base client.
 */
export abstract class Keyframe {
    /** The stateless native bridge configuration resolved by the `Keyframe` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Keyframe` must be bound to a stateless native bridge.');
    }

    /** The generated `Keyframe` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Keyframe` must be bound to a stateless native bridge.');
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(beat: number | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The keyframe channel to transform.
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(beat: number | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param offset The alignment offset.
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, offset: number | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param beat The alignment beat duration.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param offset The alignment offset.
     * @param subdivision The alignment subdivision.
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(beat: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, offset: number | null, subdivision: number | null): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param options Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(options: KeyframeAlignKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @param options Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(optionsOrBeat?: KeyframeAlignKeyframesOptions | number | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, offset?: number | null, subdivision?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeAlignKeyframesOptions = isKeyframeAlignKeyframesOptions(optionsOrBeat)
            ? optionsOrBeat
            : ({ beat: optionsOrBeat, channel: channel, commands: commands, kind: kind, offset: offset, subdivision: subdivision } as KeyframeAlignKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).alignKeyframes(options)).value;
    }

    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await new KeyframeAPI(this.configuration).call(options)).value;
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static async easeKeyframes(easing: CommandEasing): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The keyframe channel to transform.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static async easeKeyframes(easing: CommandEasing, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static async easeKeyframes(easing: CommandEasing, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static async easeKeyframes(easing: CommandEasing, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param easing The easing function.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param samples The sample count.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static async easeKeyframes(easing: CommandEasing, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, samples: number | null): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param options Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static async easeKeyframes(options: KeyframeEaseKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @param options Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static async easeKeyframes(optionsOrEasing?: KeyframeEaseKeyframesOptions | CommandEasing, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, samples?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeEaseKeyframesOptions = isKeyframeEaseKeyframesOptions(optionsOrEasing)
            ? optionsOrEasing
            : ({ easing: optionsOrEasing, channel: channel, commands: commands, kind: kind, samples: samples } as KeyframeEaseKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).easeKeyframes(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<KeyframeAPI['easeKeyframes']>[0])).value;
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(axis: ChannelAxis | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(axis: ChannelAxis | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param mode The flatten mode.
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, mode: FlattenMode | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param mode The flatten mode.
     * @param value The constant value when `mode` is `value`.
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, mode: FlattenMode | null, value: number | null): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param options Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(options: KeyframeFlattenOptions): Promise<KeyframeTransformValue>;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @param options Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(optionsOrAxis?: KeyframeFlattenOptions | ChannelAxis | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, mode?: FlattenMode | null, value?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeFlattenOptions = isKeyframeFlattenOptions(optionsOrAxis)
            ? optionsOrAxis
            : ({ axis: optionsOrAxis, channel: channel, commands: commands, kind: kind, mode: mode, value: value } as KeyframeFlattenOptions);
        return (await new KeyframeAPI(this.configuration).flatten(options)).value;
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The command kind for command-based transforms.
     * @param pingPong Whether repeats ping-pong.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The command kind for command-based transforms.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null, start: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param options Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(options: KeyframeLoopKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @param options Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(optionsOrChannel?: KeyframeLoopKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, count?: number | null, end?: number | null, kind?: StoryboardCommandKind | null, pingPong?: boolean | null, start?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeLoopKeyframesOptions = isKeyframeLoopKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, count: count, end: end, kind: kind, pingPong: pingPong, start: start } as KeyframeLoopKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).loopKeyframes(options)).value;
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     *
     * @returns The merged keyframe channel or command list
     */
    static async mergeKeyframes(other: Channel2d): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     *
     * @returns The merged keyframe channel or command list
     */
    static async mergeKeyframes(other: Channel2d, amount: number | null): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     * @param channel The keyframe channel to transform.
     *
     * @returns The merged keyframe channel or command list
     */
    static async mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The merged keyframe channel or command list
     */
    static async mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param other The second keyframe channel.
     * @param amount The merge amount.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The merged keyframe channel or command list
     */
    static async mergeKeyframes(other: Channel2d, amount: number | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param options Blend a second keyframe channel into the first by the requested amount.
     *
     * @returns The merged keyframe channel or command list
     */
    static async mergeKeyframes(options: KeyframeMergeKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * @param options Blend a second keyframe channel into the first by the requested amount.
     *
     * @returns The merged keyframe channel or command list
     */
    static async mergeKeyframes(optionsOrOther?: KeyframeMergeKeyframesOptions | Channel2d, amount?: number | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null): Promise<KeyframeTransformValue> {
        const options: KeyframeMergeKeyframesOptions = isKeyframeMergeKeyframesOptions(optionsOrOther)
            ? optionsOrOther
            : ({ other: optionsOrOther, amount: amount, channel: channel, commands: commands, kind: kind } as KeyframeMergeKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).mergeKeyframes(options)).value;
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static async mirror(): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static async mirror(axis: ChannelAxis | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static async mirror(axis: ChannelAxis | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static async mirror(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static async mirror(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param pivot The mirror pivot value.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static async mirror(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, pivot: number | null): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param options Reflect keyframe values about a pivot value.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static async mirror(options: KeyframeMirrorOptions): Promise<KeyframeTransformValue>;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * @param options Reflect keyframe values about a pivot value.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static async mirror(optionsOrAxis?: KeyframeMirrorOptions | ChannelAxis | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, pivot?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeMirrorOptions = isKeyframeMirrorOptions(optionsOrAxis)
            ? optionsOrAxis
            : ({ axis: optionsOrAxis, channel: channel, commands: commands, kind: kind, pivot: pivot } as KeyframeMirrorOptions);
        return (await new KeyframeAPI(this.configuration).mirror(options)).value;
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @returns The offset keyframe channel or command list
     */
    static async offsetKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The offset keyframe channel or command list
     */
    static async offsetKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The offset keyframe channel or command list
     */
    static async offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param delta The offset delta.
     *
     * @returns The offset keyframe channel or command list
     */
    static async offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param delta The offset delta.
     * @param deltaChannel A delta channel for offsetting.
     *
     * @returns The offset keyframe channel or command list
     */
    static async offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null, deltaChannel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param delta The offset delta.
     * @param deltaChannel A delta channel for offsetting.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The offset keyframe channel or command list
     */
    static async offsetKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, delta: number | null, deltaChannel: Channel2d | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param options Offset keyframe values by a scalar delta or a delta channel.
     *
     * @returns The offset keyframe channel or command list
     */
    static async offsetKeyframes(options: KeyframeOffsetKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * @param options Offset keyframe values by a scalar delta or a delta channel.
     *
     * @returns The offset keyframe channel or command list
     */
    static async offsetKeyframes(optionsOrChannel?: KeyframeOffsetKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, delta?: number | null, deltaChannel?: Channel2d | null, kind?: StoryboardCommandKind | null): Promise<KeyframeTransformValue> {
        const options: KeyframeOffsetKeyframesOptions = isKeyframeOffsetKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, delta: delta, deltaChannel: deltaChannel, kind: kind } as KeyframeOffsetKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).offsetKeyframes(options)).value;
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @returns The generated pulse channel
     */
    static async pulse(): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     *
     * @returns The generated pulse channel
     */
    static async pulse(amplitude: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     *
     * @returns The generated pulse channel
     */
    static async pulse(amplitude: number | null, base: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     *
     * @returns The generated pulse channel
     */
    static async pulse(amplitude: number | null, base: number | null, duration: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     * @param frequency The pulse frequency.
     *
     * @returns The generated pulse channel
     */
    static async pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param amplitude The pulse amplitude.
     * @param base The pulse base value.
     * @param duration The pulse duration.
     * @param frequency The pulse frequency.
     * @param phase The pulse phase.
     *
     * @returns The generated pulse channel
     */
    static async pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null, phase: number | null): Promise<Channel2d>;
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
     * @returns The generated pulse channel
     */
    static async pulse(amplitude: number | null, base: number | null, duration: number | null, frequency: number | null, phase: number | null, step: number | null): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param options Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @returns The generated pulse channel
     */
    static async pulse(options: KeyframePulseOptions): Promise<Channel2d>;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @param options Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @returns The generated pulse channel
     */
    static async pulse(optionsOrAmplitude?: KeyframePulseOptions | number | null, base?: number | null, duration?: number | null, frequency?: number | null, phase?: number | null, step?: number | null): Promise<Channel2d> {
        const options: KeyframePulseOptions = isKeyframePulseOptions(optionsOrAmplitude)
            ? optionsOrAmplitude
            : ({ amplitude: optionsOrAmplitude, base: base, duration: duration, frequency: frequency, phase: phase, step: step } as KeyframePulseOptions);
        return (await new KeyframeAPI(this.configuration).pulse(options)).value;
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(axis: ChannelAxis | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(axis: ChannelAxis | null, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param max The randomization maximum.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param seed The deterministic randomization seed.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, seed: number | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param axis The channel axis.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param max The randomization maximum.
     * @param min The randomization minimum.
     * @param seed The deterministic randomization seed.
     * @param step The sample step.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(axis: ChannelAxis | null, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, max: number | null, min: number | null, seed: number | null, step: number | null): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param options Add seeded jitter to keyframe values within the requested range and step.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(options: KeyframeRandomizeOptions): Promise<KeyframeTransformValue>;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * @param options Add seeded jitter to keyframe values within the requested range and step.
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(optionsOrAxis?: KeyframeRandomizeOptions | ChannelAxis | null, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, max?: number | null, min?: number | null, seed?: number | null, step?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeRandomizeOptions = isKeyframeRandomizeOptions(optionsOrAxis)
            ? optionsOrAxis
            : ({ axis: optionsOrAxis, channel: channel, commands: commands, kind: kind, max: max, min: min, seed: seed, step: step } as KeyframeRandomizeOptions);
        return (await new KeyframeAPI(this.configuration).randomize(options)).value;
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The command kind for command-based transforms.
     * @param pingPong Whether repeats ping-pong.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The repeat count.
     * @param end The range end time.
     * @param kind The command kind for command-based transforms.
     * @param pingPong Whether repeats ping-pong.
     * @param start The range start time.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, end: number | null, kind: StoryboardCommandKind | null, pingPong: boolean | null, start: number | null): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param options Repeat a keyframe channel several times across a time span.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(options: KeyframeRepeatKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * @param options Repeat a keyframe channel several times across a time span.
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(optionsOrChannel?: KeyframeRepeatKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, count?: number | null, end?: number | null, kind?: StoryboardCommandKind | null, pingPong?: boolean | null, start?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeRepeatKeyframesOptions = isKeyframeRepeatKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, count: count, end: end, kind: kind, pingPong: pingPong, start: start } as KeyframeRepeatKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).repeatKeyframes(options)).value;
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @returns The resampled keyframe channel or command list
     */
    static async resampleKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The resampled keyframe channel or command list
     */
    static async resampleKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The resampled keyframe channel or command list
     */
    static async resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The sample count.
     *
     * @returns The resampled keyframe channel or command list
     */
    static async resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The sample count.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The resampled keyframe channel or command list
     */
    static async resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param count The sample count.
     * @param kind The command kind for command-based transforms.
     * @param step The sample step.
     *
     * @returns The resampled keyframe channel or command list
     */
    static async resampleKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, count: number | null, kind: StoryboardCommandKind | null, step: number | null): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param options Resample a keyframe channel to a fixed time step or sample count.
     *
     * @returns The resampled keyframe channel or command list
     */
    static async resampleKeyframes(options: KeyframeResampleKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * @param options Resample a keyframe channel to a fixed time step or sample count.
     *
     * @returns The resampled keyframe channel or command list
     */
    static async resampleKeyframes(optionsOrChannel?: KeyframeResampleKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, count?: number | null, kind?: StoryboardCommandKind | null, step?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeResampleKeyframesOptions = isKeyframeResampleKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, count: count, kind: kind, step: step } as KeyframeResampleKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).resampleKeyframes(options)).value;
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @returns The reversed keyframe channel or command list
     */
    static async reverseKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The reversed keyframe channel or command list
     */
    static async reverseKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The reversed keyframe channel or command list
     */
    static async reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param end The range end time.
     *
     * @returns The reversed keyframe channel or command list
     */
    static async reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param end The range end time.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The reversed keyframe channel or command list
     */
    static async reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param end The range end time.
     * @param kind The command kind for command-based transforms.
     * @param start The range start time.
     *
     * @returns The reversed keyframe channel or command list
     */
    static async reverseKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, end: number | null, kind: StoryboardCommandKind | null, start: number | null): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param options Reverse keyframe timing within a time range while preserving values.
     *
     * @returns The reversed keyframe channel or command list
     */
    static async reverseKeyframes(options: KeyframeReverseKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * @param options Reverse keyframe timing within a time range while preserving values.
     *
     * @returns The reversed keyframe channel or command list
     */
    static async reverseKeyframes(optionsOrChannel?: KeyframeReverseKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, end?: number | null, kind?: StoryboardCommandKind | null, start?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeReverseKeyframesOptions = isKeyframeReverseKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, end: end, kind: kind, start: start } as KeyframeReverseKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).reverseKeyframes(options)).value;
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     *
     * @returns The scaled keyframe channel or command list
     */
    static async scaleKeyframes(factor: number): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param channel The keyframe channel to transform.
     *
     * @returns The scaled keyframe channel or command list
     */
    static async scaleKeyframes(factor: number, channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The scaled keyframe channel or command list
     */
    static async scaleKeyframes(factor: number, channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param factor The scaling factor.
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The scaled keyframe channel or command list
     */
    static async scaleKeyframes(factor: number, channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param options Multiply keyframe values by a scaling factor.
     *
     * @returns The scaled keyframe channel or command list
     */
    static async scaleKeyframes(options: KeyframeScaleKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * @param options Multiply keyframe values by a scaling factor.
     *
     * @returns The scaled keyframe channel or command list
     */
    static async scaleKeyframes(optionsOrFactor?: KeyframeScaleKeyframesOptions | number, channel?: Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null): Promise<KeyframeTransformValue> {
        const options: KeyframeScaleKeyframesOptions = isKeyframeScaleKeyframesOptions(optionsOrFactor)
            ? optionsOrFactor
            : ({ factor: optionsOrFactor, channel: channel, commands: commands, kind: kind } as KeyframeScaleKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).scaleKeyframes(options)).value;
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @returns The seeded scattered 3D points
     */
    static async scatter(): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     *
     * @returns The seeded scattered 3D points
     */
    static async scatter(count: number | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     *
     * @returns The seeded scattered 3D points
     */
    static async scatter(count: number | null, max: Vector4 | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     * @param min The minimum corner.
     *
     * @returns The seeded scattered 3D points
     */
    static async scatter(count: number | null, max: Vector4 | null, min: Vector4 | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     * @param min The minimum corner.
     * @param seed The deterministic randomization seed.
     *
     * @returns The seeded scattered 3D points
     */
    static async scatter(count: number | null, max: Vector4 | null, min: Vector4 | null, seed: number | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param count The point count.
     * @param max The maximum corner.
     * @param min The minimum corner.
     * @param seed The deterministic randomization seed.
     * @param spread The scatter spread.
     *
     * @returns The seeded scattered 3D points
     */
    static async scatter(count: number | null, max: Vector4 | null, min: Vector4 | null, seed: number | null, spread: number | null): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param options Generate seeded scattered 3D points around a center with a spread.
     *
     * @returns The seeded scattered 3D points
     */
    static async scatter(options: KeyframeScatterOptions): Promise<Vector3[]>;
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * @param options Generate seeded scattered 3D points around a center with a spread.
     *
     * @returns The seeded scattered 3D points
     */
    static async scatter(optionsOrCount?: KeyframeScatterOptions | number | null, max?: Vector4 | null, min?: Vector4 | null, seed?: number | null, spread?: number | null): Promise<Vector3[]> {
        const options: KeyframeScatterOptions = isKeyframeScatterOptions(optionsOrCount)
            ? optionsOrCount
            : ({ count: optionsOrCount, max: max, min: min, seed: seed, spread: spread } as KeyframeScatterOptions);
        return (await new KeyframeAPI(this.configuration).scatter(options)).value;
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @returns The simplified keyframe channel or command list
     */
    static async simplifyKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The simplified keyframe channel or command list
     */
    static async simplifyKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The simplified keyframe channel or command list
     */
    static async simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param decimals The decimal precision.
     *
     * @returns The simplified keyframe channel or command list
     */
    static async simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param decimals The decimal precision.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The simplified keyframe channel or command list
     */
    static async simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param decimals The decimal precision.
     * @param kind The command kind for command-based transforms.
     * @param tolerance The simplification tolerance.
     *
     * @returns The simplified keyframe channel or command list
     */
    static async simplifyKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, decimals: number | null, kind: StoryboardCommandKind | null, tolerance: number | null): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param options Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @returns The simplified keyframe channel or command list
     */
    static async simplifyKeyframes(options: KeyframeSimplifyKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @param options Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @returns The simplified keyframe channel or command list
     */
    static async simplifyKeyframes(optionsOrChannel?: KeyframeSimplifyKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, decimals?: number | null, kind?: StoryboardCommandKind | null, tolerance?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeSimplifyKeyframesOptions = isKeyframeSimplifyKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, decimals: decimals, kind: kind, tolerance: tolerance } as KeyframeSimplifyKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).simplifyKeyframes(options)).value;
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static async smoothKeyframes(): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static async smoothKeyframes(channel: Channel2d | null): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static async smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static async smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param channel The keyframe channel to transform.
     * @param commands A command list to transform through its keyframe channel.
     * @param kind The command kind for command-based transforms.
     * @param window The smoothing window size.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static async smoothKeyframes(channel: Channel2d | null, commands: StoryboardCommand[] | null, kind: StoryboardCommandKind | null, window: number | null): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param options Smooth keyframe values with a moving-average window.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static async smoothKeyframes(options: KeyframeSmoothKeyframesOptions): Promise<KeyframeTransformValue>;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * @param options Smooth keyframe values with a moving-average window.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static async smoothKeyframes(optionsOrChannel?: KeyframeSmoothKeyframesOptions | Channel2d | null, commands?: StoryboardCommand[] | null, kind?: StoryboardCommandKind | null, window?: number | null): Promise<KeyframeTransformValue> {
        const options: KeyframeSmoothKeyframesOptions = isKeyframeSmoothKeyframesOptions(optionsOrChannel)
            ? optionsOrChannel
            : ({ channel: optionsOrChannel, commands: commands, kind: kind, window: window } as KeyframeSmoothKeyframesOptions);
        return (await new KeyframeAPI(this.configuration).smoothKeyframes(options)).value;
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * @param index The stagger index.
     * @param step The stagger step.
     *
     * @returns The stagger offset in milliseconds
     */
    static async stagger(index: number, step: number): Promise<number>;
    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static async stagger(options: KeyframeStaggerOptions): Promise<number>;
    /**
     * Return the stagger offset for an element index and step.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static async stagger(optionsOrIndex?: KeyframeStaggerOptions | number, step?: number): Promise<number> {
        const options: KeyframeStaggerOptions = isKeyframeStaggerOptions(optionsOrIndex)
            ? optionsOrIndex
            : ({ index: optionsOrIndex, step: step } as KeyframeStaggerOptions);
        return (await new KeyframeAPI(this.configuration).stagger(options)).value;
    }
}
