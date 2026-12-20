import type { Configuration } from '../../../runtime';
import { KeyframeAPI } from '../../../api/keyframe/KeyframeAPI';
import { syncBridgeCall } from '../../../bridge';
import type { Channel2d } from '../../../models/keyframe/Channel2d';
import type { ChannelAxis } from '../../../models/keyframe/ChannelAxis';
import type { KeyframeTransformValue } from '../../../models/keyframe/KeyframeTransformValue';
import type { Vector3 } from '../../../models/core/Vector3';
import { ChannelResultFromJSON } from '../../../models/api/keyframe/ChannelResult';
import { HelperRequestToJSON } from '../../../models/api/core/HelperRequest';
import { HelperResultFromJSON } from '../../../models/api/core/HelperResult';
import { KeyframeAlignKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeAlignKeyframesRequest';
import { KeyframeEaseKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeEaseKeyframesRequest';
import { KeyframeFlattenRequestToJSON } from '../../../models/api/keyframe/KeyframeFlattenRequest';
import { KeyframeLoopKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeLoopKeyframesRequest';
import { KeyframeMergeKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeMergeKeyframesRequest';
import { KeyframeMirrorRequestToJSON } from '../../../models/api/keyframe/KeyframeMirrorRequest';
import { KeyframeOffsetKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeOffsetKeyframesRequest';
import { KeyframePulseRequestToJSON } from '../../../models/api/keyframe/KeyframePulseRequest';
import { KeyframeRandomizeRequestToJSON } from '../../../models/api/keyframe/KeyframeRandomizeRequest';
import { KeyframeRepeatKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeRepeatKeyframesRequest';
import { KeyframeResampleKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeResampleKeyframesRequest';
import { KeyframeReverseKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeReverseKeyframesRequest';
import { KeyframeScaleKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeScaleKeyframesRequest';
import { KeyframeScatterRequestToJSON } from '../../../models/api/keyframe/KeyframeScatterRequest';
import { KeyframeSimplifyKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeSimplifyKeyframesRequest';
import { KeyframeSmoothKeyframesRequestToJSON } from '../../../models/api/keyframe/KeyframeSmoothKeyframesRequest';
import { KeyframeStaggerRequestToJSON } from '../../../models/api/keyframe/KeyframeStaggerRequest';
import { KeyframeTransformResultFromJSON } from '../../../models/api/keyframe/KeyframeTransformResult';
import { ScalarResultFromJSON } from '../../../models/api/core/ScalarResult';
import { Vector3ListResultFromJSON } from '../../../models/api/core/Vector3ListResult';
import type { HelperOptions, KeyframeAlignKeyframesOptions, KeyframeEaseKeyframesOptions, KeyframeFlattenOptions, KeyframeLoopKeyframesOptions, KeyframeMergeKeyframesOptions, KeyframeMirrorOptions, KeyframeOffsetKeyframesOptions, KeyframePulseOptions, KeyframeRandomizeOptions, KeyframeRepeatKeyframesOptions, KeyframeResampleKeyframesOptions, KeyframeReverseKeyframesOptions, KeyframeScaleKeyframesOptions, KeyframeScatterOptions, KeyframeSimplifyKeyframesOptions, KeyframeSmoothKeyframesOptions, KeyframeStaggerOptions } from '../../options';
import { isHelperOptions, isKeyframeAlignKeyframesOptions, isKeyframeEaseKeyframesOptions, isKeyframeFlattenOptions, isKeyframeLoopKeyframesOptions, isKeyframeMergeKeyframesOptions, isKeyframeMirrorOptions, isKeyframeOffsetKeyframesOptions, isKeyframePulseOptions, isKeyframeRandomizeOptions, isKeyframeRepeatKeyframesOptions, isKeyframeResampleKeyframesOptions, isKeyframeReverseKeyframesOptions, isKeyframeScaleKeyframesOptions, isKeyframeScatterOptions, isKeyframeSimplifyKeyframesOptions, isKeyframeSmoothKeyframesOptions, isKeyframeStaggerOptions } from '../../options';
import type { CommandEasing } from '../../options';
import { normalizeCommandEasing } from '../../options';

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
     * @param options The remaining options (`channel`, `commands`, `kind`, `offset`, `subdivision`).
     *
     * @returns The aligned keyframe channel or command list
     */
    static async alignKeyframes(beat: number | null, options?: Omit<KeyframeAlignKeyframesOptions, 'beat'>): Promise<KeyframeTransformValue>;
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
    static async alignKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeAlignKeyframesOptions =
            args.length === 1 && isKeyframeAlignKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeAlignKeyframesOptions)
            : args.length === 1
            ? ({ beat: args[0] } as KeyframeAlignKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), beat: args[0] } as KeyframeAlignKeyframesOptions)
            : (() => {
                  throw new TypeError(`alignKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).alignKeyframes(options)).value;
    }

    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * Synchronous variant of `alignKeyframes`.
     *
     * @returns The aligned keyframe channel or command list
     */
    static alignKeyframesSync(): KeyframeTransformValue;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * Synchronous variant of `alignKeyframes`.
     *
     * @param beat The alignment beat duration.
     *
     * @returns The aligned keyframe channel or command list
     */
    static alignKeyframesSync(beat: number | null): KeyframeTransformValue;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * Synchronous variant of `alignKeyframes`.
     *
     * @param beat The alignment beat duration.
     * @param options The remaining options (`channel`, `commands`, `kind`, `offset`, `subdivision`).
     *
     * @returns The aligned keyframe channel or command list
     */
    static alignKeyframesSync(beat: number | null, options?: Omit<KeyframeAlignKeyframesOptions, 'beat'>): KeyframeTransformValue;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * Synchronous variant of `alignKeyframes`.
     *
     * @param options Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @returns The aligned keyframe channel or command list
     */
    static alignKeyframesSync(options: KeyframeAlignKeyframesOptions): KeyframeTransformValue;
    /**
     * Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * Synchronous variant of `alignKeyframes`.
     *
     * @param options Snap keyframe times to a beat grid with optional offset and subdivision.
     *
     * @returns The aligned keyframe channel or command list
     */
    static alignKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeAlignKeyframesOptions =
            args.length === 1 && isKeyframeAlignKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeAlignKeyframesOptions)
            : args.length === 1
            ? ({ beat: args[0] } as KeyframeAlignKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), beat: args[0] } as KeyframeAlignKeyframesOptions)
            : (() => {
                  throw new TypeError(`alignKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.alignKeyframes', KeyframeAlignKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
        return (await new KeyframeAPI(this.configuration).call(options)).value;
    }

    /**
     * Dispatch a raw keyframe helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static callSync(name: string): unknown;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static callSync(name: string, input: unknown): unknown;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
     */
    static callSync(options: HelperOptions): unknown;
    /**
     * Dispatch a raw keyframe helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The keyframe channel, command list, 3D vector list, or scalar returned by the invoked keyframe helper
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
        return (syncBridgeCall(this.configuration, 'Keyframe.call', HelperRequestToJSON(options), HelperResultFromJSON)).value;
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
     * @param options The remaining options (`channel`, `commands`, `kind`, `samples`).
     *
     * @returns The re-eased keyframe channel or command list
     */
    static async easeKeyframes(easing: CommandEasing, options?: Omit<KeyframeEaseKeyframesOptions, 'easing'>): Promise<KeyframeTransformValue>;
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
    static async easeKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeEaseKeyframesOptions =
            args.length === 1 && isKeyframeEaseKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ easing: args[0] } as KeyframeEaseKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), easing: args[0] } as KeyframeEaseKeyframesOptions)
            : (() => {
                  throw new TypeError(`easeKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).easeKeyframes(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<KeyframeAPI['easeKeyframes']>[0])).value;
    }

    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * Synchronous variant of `easeKeyframes`.
     *
     * @param easing The easing function.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static easeKeyframesSync(easing: CommandEasing): KeyframeTransformValue;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * Synchronous variant of `easeKeyframes`.
     *
     * @param easing The easing function.
     * @param options The remaining options (`channel`, `commands`, `kind`, `samples`).
     *
     * @returns The re-eased keyframe channel or command list
     */
    static easeKeyframesSync(easing: CommandEasing, options?: Omit<KeyframeEaseKeyframesOptions, 'easing'>): KeyframeTransformValue;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * Synchronous variant of `easeKeyframes`.
     *
     * @param options Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static easeKeyframesSync(options: KeyframeEaseKeyframesOptions): KeyframeTransformValue;
    /**
     * Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * Synchronous variant of `easeKeyframes`.
     *
     * @param options Re-ease keyframe spans by inserting intermediate samples for the requested easing.
     *
     * @returns The re-eased keyframe channel or command list
     */
    static easeKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeEaseKeyframesOptions =
            args.length === 1 && isKeyframeEaseKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ easing: args[0] } as KeyframeEaseKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), easing: args[0] } as KeyframeEaseKeyframesOptions)
            : (() => {
                  throw new TypeError(`easeKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.easeKeyframes', KeyframeEaseKeyframesRequestToJSON(({ ...options, easing: normalizeCommandEasing(options.easing) }) as Parameters<KeyframeAPI['easeKeyframes']>[0]), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`channel`, `commands`, `kind`, `mode`, `value`).
     *
     * @returns The flattened keyframe channel or command list
     */
    static async flatten(axis: ChannelAxis | null, options?: Omit<KeyframeFlattenOptions, 'axis'>): Promise<KeyframeTransformValue>;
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
    static async flatten(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeFlattenOptions =
            args.length === 1 && isKeyframeFlattenOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeFlattenOptions)
            : args.length === 1
            ? ({ axis: args[0] } as KeyframeFlattenOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), axis: args[0] } as KeyframeFlattenOptions)
            : (() => {
                  throw new TypeError(`flatten: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).flatten(options)).value;
    }

    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * Synchronous variant of `flatten`.
     *
     * @returns The flattened keyframe channel or command list
     */
    static flattenSync(): KeyframeTransformValue;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * Synchronous variant of `flatten`.
     *
     * @param axis The channel axis.
     *
     * @returns The flattened keyframe channel or command list
     */
    static flattenSync(axis: ChannelAxis | null): KeyframeTransformValue;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * Synchronous variant of `flatten`.
     *
     * @param axis The channel axis.
     * @param options The remaining options (`channel`, `commands`, `kind`, `mode`, `value`).
     *
     * @returns The flattened keyframe channel or command list
     */
    static flattenSync(axis: ChannelAxis | null, options?: Omit<KeyframeFlattenOptions, 'axis'>): KeyframeTransformValue;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * Synchronous variant of `flatten`.
     *
     * @param options Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @returns The flattened keyframe channel or command list
     */
    static flattenSync(options: KeyframeFlattenOptions): KeyframeTransformValue;
    /**
     * Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * Synchronous variant of `flatten`.
     *
     * @param options Collapse a keyframe channel to a constant value using the chosen mode.
     *
     * @returns The flattened keyframe channel or command list
     */
    static flattenSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeFlattenOptions =
            args.length === 1 && isKeyframeFlattenOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeFlattenOptions)
            : args.length === 1
            ? ({ axis: args[0] } as KeyframeFlattenOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), axis: args[0] } as KeyframeFlattenOptions)
            : (() => {
                  throw new TypeError(`flatten: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.flatten', KeyframeFlattenRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`commands`, `count`, `end`, `kind`, `pingPong`, `start`).
     *
     * @returns The looped keyframe channel or command list
     */
    static async loopKeyframes(channel: Channel2d | null, options?: Omit<KeyframeLoopKeyframesOptions, 'channel'>): Promise<KeyframeTransformValue>;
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
    static async loopKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeLoopKeyframesOptions =
            args.length === 1 && isKeyframeLoopKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeLoopKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeLoopKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeLoopKeyframesOptions)
            : (() => {
                  throw new TypeError(`loopKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).loopKeyframes(options)).value;
    }

    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * Synchronous variant of `loopKeyframes`.
     *
     * @returns The looped keyframe channel or command list
     */
    static loopKeyframesSync(): KeyframeTransformValue;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * Synchronous variant of `loopKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The looped keyframe channel or command list
     */
    static loopKeyframesSync(channel: Channel2d | null): KeyframeTransformValue;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * Synchronous variant of `loopKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     * @param options The remaining options (`commands`, `count`, `end`, `kind`, `pingPong`, `start`).
     *
     * @returns The looped keyframe channel or command list
     */
    static loopKeyframesSync(channel: Channel2d | null, options?: Omit<KeyframeLoopKeyframesOptions, 'channel'>): KeyframeTransformValue;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * Synchronous variant of `loopKeyframes`.
     *
     * @param options Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @returns The looped keyframe channel or command list
     */
    static loopKeyframesSync(options: KeyframeLoopKeyframesOptions): KeyframeTransformValue;
    /**
     * Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * Synchronous variant of `loopKeyframes`.
     *
     * @param options Repeat a keyframe channel several times, optionally ping-ponging copies.
     *
     * @returns The looped keyframe channel or command list
     */
    static loopKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeLoopKeyframesOptions =
            args.length === 1 && isKeyframeLoopKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeLoopKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeLoopKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeLoopKeyframesOptions)
            : (() => {
                  throw new TypeError(`loopKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.loopKeyframes', KeyframeLoopKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`amount`, `channel`, `commands`, `kind`).
     *
     * @returns The merged keyframe channel or command list
     */
    static async mergeKeyframes(other: Channel2d, options?: Omit<KeyframeMergeKeyframesOptions, 'other'>): Promise<KeyframeTransformValue>;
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
    static async mergeKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeMergeKeyframesOptions =
            args.length === 1 && isKeyframeMergeKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ other: args[0] } as KeyframeMergeKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), other: args[0] } as KeyframeMergeKeyframesOptions)
            : (() => {
                  throw new TypeError(`mergeKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).mergeKeyframes(options)).value;
    }

    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * Synchronous variant of `mergeKeyframes`.
     *
     * @param other The second keyframe channel.
     *
     * @returns The merged keyframe channel or command list
     */
    static mergeKeyframesSync(other: Channel2d): KeyframeTransformValue;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * Synchronous variant of `mergeKeyframes`.
     *
     * @param other The second keyframe channel.
     * @param options The remaining options (`amount`, `channel`, `commands`, `kind`).
     *
     * @returns The merged keyframe channel or command list
     */
    static mergeKeyframesSync(other: Channel2d, options?: Omit<KeyframeMergeKeyframesOptions, 'other'>): KeyframeTransformValue;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * Synchronous variant of `mergeKeyframes`.
     *
     * @param options Blend a second keyframe channel into the first by the requested amount.
     *
     * @returns The merged keyframe channel or command list
     */
    static mergeKeyframesSync(options: KeyframeMergeKeyframesOptions): KeyframeTransformValue;
    /**
     * Blend a second keyframe channel into the first by the requested amount.
     *
     * Synchronous variant of `mergeKeyframes`.
     *
     * @param options Blend a second keyframe channel into the first by the requested amount.
     *
     * @returns The merged keyframe channel or command list
     */
    static mergeKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeMergeKeyframesOptions =
            args.length === 1 && isKeyframeMergeKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ other: args[0] } as KeyframeMergeKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), other: args[0] } as KeyframeMergeKeyframesOptions)
            : (() => {
                  throw new TypeError(`mergeKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.mergeKeyframes', KeyframeMergeKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`channel`, `commands`, `kind`, `pivot`).
     *
     * @returns The mirrored keyframe channel or command list
     */
    static async mirror(axis: ChannelAxis | null, options?: Omit<KeyframeMirrorOptions, 'axis'>): Promise<KeyframeTransformValue>;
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
    static async mirror(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeMirrorOptions =
            args.length === 1 && isKeyframeMirrorOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeMirrorOptions)
            : args.length === 1
            ? ({ axis: args[0] } as KeyframeMirrorOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), axis: args[0] } as KeyframeMirrorOptions)
            : (() => {
                  throw new TypeError(`mirror: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).mirror(options)).value;
    }

    /**
     * Reflect keyframe values about a pivot value.
     *
     * Synchronous variant of `mirror`.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static mirrorSync(): KeyframeTransformValue;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * Synchronous variant of `mirror`.
     *
     * @param axis The channel axis.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static mirrorSync(axis: ChannelAxis | null): KeyframeTransformValue;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * Synchronous variant of `mirror`.
     *
     * @param axis The channel axis.
     * @param options The remaining options (`channel`, `commands`, `kind`, `pivot`).
     *
     * @returns The mirrored keyframe channel or command list
     */
    static mirrorSync(axis: ChannelAxis | null, options?: Omit<KeyframeMirrorOptions, 'axis'>): KeyframeTransformValue;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * Synchronous variant of `mirror`.
     *
     * @param options Reflect keyframe values about a pivot value.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static mirrorSync(options: KeyframeMirrorOptions): KeyframeTransformValue;
    /**
     * Reflect keyframe values about a pivot value.
     *
     * Synchronous variant of `mirror`.
     *
     * @param options Reflect keyframe values about a pivot value.
     *
     * @returns The mirrored keyframe channel or command list
     */
    static mirrorSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeMirrorOptions =
            args.length === 1 && isKeyframeMirrorOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeMirrorOptions)
            : args.length === 1
            ? ({ axis: args[0] } as KeyframeMirrorOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), axis: args[0] } as KeyframeMirrorOptions)
            : (() => {
                  throw new TypeError(`mirror: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.mirror', KeyframeMirrorRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`commands`, `delta`, `deltaChannel`, `kind`).
     *
     * @returns The offset keyframe channel or command list
     */
    static async offsetKeyframes(channel: Channel2d | null, options?: Omit<KeyframeOffsetKeyframesOptions, 'channel'>): Promise<KeyframeTransformValue>;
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
    static async offsetKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeOffsetKeyframesOptions =
            args.length === 1 && isKeyframeOffsetKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeOffsetKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeOffsetKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeOffsetKeyframesOptions)
            : (() => {
                  throw new TypeError(`offsetKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).offsetKeyframes(options)).value;
    }

    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * Synchronous variant of `offsetKeyframes`.
     *
     * @returns The offset keyframe channel or command list
     */
    static offsetKeyframesSync(): KeyframeTransformValue;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * Synchronous variant of `offsetKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The offset keyframe channel or command list
     */
    static offsetKeyframesSync(channel: Channel2d | null): KeyframeTransformValue;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * Synchronous variant of `offsetKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     * @param options The remaining options (`commands`, `delta`, `deltaChannel`, `kind`).
     *
     * @returns The offset keyframe channel or command list
     */
    static offsetKeyframesSync(channel: Channel2d | null, options?: Omit<KeyframeOffsetKeyframesOptions, 'channel'>): KeyframeTransformValue;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * Synchronous variant of `offsetKeyframes`.
     *
     * @param options Offset keyframe values by a scalar delta or a delta channel.
     *
     * @returns The offset keyframe channel or command list
     */
    static offsetKeyframesSync(options: KeyframeOffsetKeyframesOptions): KeyframeTransformValue;
    /**
     * Offset keyframe values by a scalar delta or a delta channel.
     *
     * Synchronous variant of `offsetKeyframes`.
     *
     * @param options Offset keyframe values by a scalar delta or a delta channel.
     *
     * @returns The offset keyframe channel or command list
     */
    static offsetKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeOffsetKeyframesOptions =
            args.length === 1 && isKeyframeOffsetKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeOffsetKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeOffsetKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeOffsetKeyframesOptions)
            : (() => {
                  throw new TypeError(`offsetKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.offsetKeyframes', KeyframeOffsetKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`base`, `duration`, `frequency`, `phase`, `step`).
     *
     * @returns The generated pulse channel
     */
    static async pulse(amplitude: number | null, options?: Omit<KeyframePulseOptions, 'amplitude'>): Promise<Channel2d>;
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
    static async pulse(...args: unknown[]): Promise<Channel2d> {
        const options: KeyframePulseOptions =
            args.length === 1 && isKeyframePulseOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframePulseOptions)
            : args.length === 1
            ? ({ amplitude: args[0] } as KeyframePulseOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), amplitude: args[0] } as KeyframePulseOptions)
            : (() => {
                  throw new TypeError(`pulse: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).pulse(options)).value;
    }

    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * Synchronous variant of `pulse`.
     *
     * @returns The generated pulse channel
     */
    static pulseSync(): Channel2d;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * Synchronous variant of `pulse`.
     *
     * @param amplitude The pulse amplitude.
     *
     * @returns The generated pulse channel
     */
    static pulseSync(amplitude: number | null): Channel2d;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * Synchronous variant of `pulse`.
     *
     * @param amplitude The pulse amplitude.
     * @param options The remaining options (`base`, `duration`, `frequency`, `phase`, `step`).
     *
     * @returns The generated pulse channel
     */
    static pulseSync(amplitude: number | null, options?: Omit<KeyframePulseOptions, 'amplitude'>): Channel2d;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * Synchronous variant of `pulse`.
     *
     * @param options Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @returns The generated pulse channel
     */
    static pulseSync(options: KeyframePulseOptions): Channel2d;
    /**
     * Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * Synchronous variant of `pulse`.
     *
     * @param options Build a sinusoidal pulse channel around a base value with amplitude, frequency and phase.
     *
     * @returns The generated pulse channel
     */
    static pulseSync(...args: unknown[]): Channel2d {
        const options: KeyframePulseOptions =
            args.length === 1 && isKeyframePulseOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframePulseOptions)
            : args.length === 1
            ? ({ amplitude: args[0] } as KeyframePulseOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), amplitude: args[0] } as KeyframePulseOptions)
            : (() => {
                  throw new TypeError(`pulse: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.pulse', KeyframePulseRequestToJSON(options), ChannelResultFromJSON)).value;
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
     * @param options The remaining options (`channel`, `commands`, `kind`, `max`, `min`, `seed`, `step`).
     *
     * @returns The randomized keyframe channel or command list
     */
    static async randomize(axis: ChannelAxis | null, options?: Omit<KeyframeRandomizeOptions, 'axis'>): Promise<KeyframeTransformValue>;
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
    static async randomize(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeRandomizeOptions =
            args.length === 1 && isKeyframeRandomizeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeRandomizeOptions)
            : args.length === 1
            ? ({ axis: args[0] } as KeyframeRandomizeOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), axis: args[0] } as KeyframeRandomizeOptions)
            : (() => {
                  throw new TypeError(`randomize: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).randomize(options)).value;
    }

    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * Synchronous variant of `randomize`.
     *
     * @returns The randomized keyframe channel or command list
     */
    static randomizeSync(): KeyframeTransformValue;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * Synchronous variant of `randomize`.
     *
     * @param axis The channel axis.
     *
     * @returns The randomized keyframe channel or command list
     */
    static randomizeSync(axis: ChannelAxis | null): KeyframeTransformValue;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * Synchronous variant of `randomize`.
     *
     * @param axis The channel axis.
     * @param options The remaining options (`channel`, `commands`, `kind`, `max`, `min`, `seed`, `step`).
     *
     * @returns The randomized keyframe channel or command list
     */
    static randomizeSync(axis: ChannelAxis | null, options?: Omit<KeyframeRandomizeOptions, 'axis'>): KeyframeTransformValue;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * Synchronous variant of `randomize`.
     *
     * @param options Add seeded jitter to keyframe values within the requested range and step.
     *
     * @returns The randomized keyframe channel or command list
     */
    static randomizeSync(options: KeyframeRandomizeOptions): KeyframeTransformValue;
    /**
     * Add seeded jitter to keyframe values within the requested range and step.
     *
     * Synchronous variant of `randomize`.
     *
     * @param options Add seeded jitter to keyframe values within the requested range and step.
     *
     * @returns The randomized keyframe channel or command list
     */
    static randomizeSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeRandomizeOptions =
            args.length === 1 && isKeyframeRandomizeOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeRandomizeOptions)
            : args.length === 1
            ? ({ axis: args[0] } as KeyframeRandomizeOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), axis: args[0] } as KeyframeRandomizeOptions)
            : (() => {
                  throw new TypeError(`randomize: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.randomize', KeyframeRandomizeRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`commands`, `count`, `end`, `kind`, `pingPong`, `start`).
     *
     * @returns The repeated keyframe channel or command list
     */
    static async repeatKeyframes(channel: Channel2d | null, options?: Omit<KeyframeRepeatKeyframesOptions, 'channel'>): Promise<KeyframeTransformValue>;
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
    static async repeatKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeRepeatKeyframesOptions =
            args.length === 1 && isKeyframeRepeatKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeRepeatKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeRepeatKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeRepeatKeyframesOptions)
            : (() => {
                  throw new TypeError(`repeatKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).repeatKeyframes(options)).value;
    }

    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * Synchronous variant of `repeatKeyframes`.
     *
     * @returns The repeated keyframe channel or command list
     */
    static repeatKeyframesSync(): KeyframeTransformValue;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * Synchronous variant of `repeatKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The repeated keyframe channel or command list
     */
    static repeatKeyframesSync(channel: Channel2d | null): KeyframeTransformValue;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * Synchronous variant of `repeatKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     * @param options The remaining options (`commands`, `count`, `end`, `kind`, `pingPong`, `start`).
     *
     * @returns The repeated keyframe channel or command list
     */
    static repeatKeyframesSync(channel: Channel2d | null, options?: Omit<KeyframeRepeatKeyframesOptions, 'channel'>): KeyframeTransformValue;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * Synchronous variant of `repeatKeyframes`.
     *
     * @param options Repeat a keyframe channel several times across a time span.
     *
     * @returns The repeated keyframe channel or command list
     */
    static repeatKeyframesSync(options: KeyframeRepeatKeyframesOptions): KeyframeTransformValue;
    /**
     * Repeat a keyframe channel several times across a time span.
     *
     * Synchronous variant of `repeatKeyframes`.
     *
     * @param options Repeat a keyframe channel several times across a time span.
     *
     * @returns The repeated keyframe channel or command list
     */
    static repeatKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeRepeatKeyframesOptions =
            args.length === 1 && isKeyframeRepeatKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeRepeatKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeRepeatKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeRepeatKeyframesOptions)
            : (() => {
                  throw new TypeError(`repeatKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.repeatKeyframes', KeyframeRepeatKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`commands`, `count`, `kind`, `step`).
     *
     * @returns The resampled keyframe channel or command list
     */
    static async resampleKeyframes(channel: Channel2d | null, options?: Omit<KeyframeResampleKeyframesOptions, 'channel'>): Promise<KeyframeTransformValue>;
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
    static async resampleKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeResampleKeyframesOptions =
            args.length === 1 && isKeyframeResampleKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeResampleKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeResampleKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeResampleKeyframesOptions)
            : (() => {
                  throw new TypeError(`resampleKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).resampleKeyframes(options)).value;
    }

    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * Synchronous variant of `resampleKeyframes`.
     *
     * @returns The resampled keyframe channel or command list
     */
    static resampleKeyframesSync(): KeyframeTransformValue;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * Synchronous variant of `resampleKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The resampled keyframe channel or command list
     */
    static resampleKeyframesSync(channel: Channel2d | null): KeyframeTransformValue;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * Synchronous variant of `resampleKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     * @param options The remaining options (`commands`, `count`, `kind`, `step`).
     *
     * @returns The resampled keyframe channel or command list
     */
    static resampleKeyframesSync(channel: Channel2d | null, options?: Omit<KeyframeResampleKeyframesOptions, 'channel'>): KeyframeTransformValue;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * Synchronous variant of `resampleKeyframes`.
     *
     * @param options Resample a keyframe channel to a fixed time step or sample count.
     *
     * @returns The resampled keyframe channel or command list
     */
    static resampleKeyframesSync(options: KeyframeResampleKeyframesOptions): KeyframeTransformValue;
    /**
     * Resample a keyframe channel to a fixed time step or sample count.
     *
     * Synchronous variant of `resampleKeyframes`.
     *
     * @param options Resample a keyframe channel to a fixed time step or sample count.
     *
     * @returns The resampled keyframe channel or command list
     */
    static resampleKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeResampleKeyframesOptions =
            args.length === 1 && isKeyframeResampleKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeResampleKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeResampleKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeResampleKeyframesOptions)
            : (() => {
                  throw new TypeError(`resampleKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.resampleKeyframes', KeyframeResampleKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`commands`, `end`, `kind`, `start`).
     *
     * @returns The reversed keyframe channel or command list
     */
    static async reverseKeyframes(channel: Channel2d | null, options?: Omit<KeyframeReverseKeyframesOptions, 'channel'>): Promise<KeyframeTransformValue>;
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
    static async reverseKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeReverseKeyframesOptions =
            args.length === 1 && isKeyframeReverseKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeReverseKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeReverseKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeReverseKeyframesOptions)
            : (() => {
                  throw new TypeError(`reverseKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).reverseKeyframes(options)).value;
    }

    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * Synchronous variant of `reverseKeyframes`.
     *
     * @returns The reversed keyframe channel or command list
     */
    static reverseKeyframesSync(): KeyframeTransformValue;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * Synchronous variant of `reverseKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The reversed keyframe channel or command list
     */
    static reverseKeyframesSync(channel: Channel2d | null): KeyframeTransformValue;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * Synchronous variant of `reverseKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     * @param options The remaining options (`commands`, `end`, `kind`, `start`).
     *
     * @returns The reversed keyframe channel or command list
     */
    static reverseKeyframesSync(channel: Channel2d | null, options?: Omit<KeyframeReverseKeyframesOptions, 'channel'>): KeyframeTransformValue;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * Synchronous variant of `reverseKeyframes`.
     *
     * @param options Reverse keyframe timing within a time range while preserving values.
     *
     * @returns The reversed keyframe channel or command list
     */
    static reverseKeyframesSync(options: KeyframeReverseKeyframesOptions): KeyframeTransformValue;
    /**
     * Reverse keyframe timing within a time range while preserving values.
     *
     * Synchronous variant of `reverseKeyframes`.
     *
     * @param options Reverse keyframe timing within a time range while preserving values.
     *
     * @returns The reversed keyframe channel or command list
     */
    static reverseKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeReverseKeyframesOptions =
            args.length === 1 && isKeyframeReverseKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeReverseKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeReverseKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeReverseKeyframesOptions)
            : (() => {
                  throw new TypeError(`reverseKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.reverseKeyframes', KeyframeReverseKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`channel`, `commands`, `kind`).
     *
     * @returns The scaled keyframe channel or command list
     */
    static async scaleKeyframes(factor: number, options?: Omit<KeyframeScaleKeyframesOptions, 'factor'>): Promise<KeyframeTransformValue>;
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
    static async scaleKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeScaleKeyframesOptions =
            args.length === 1 && isKeyframeScaleKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ factor: args[0] } as KeyframeScaleKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), factor: args[0] } as KeyframeScaleKeyframesOptions)
            : (() => {
                  throw new TypeError(`scaleKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).scaleKeyframes(options)).value;
    }

    /**
     * Multiply keyframe values by a scaling factor.
     *
     * Synchronous variant of `scaleKeyframes`.
     *
     * @param factor The scaling factor.
     *
     * @returns The scaled keyframe channel or command list
     */
    static scaleKeyframesSync(factor: number): KeyframeTransformValue;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * Synchronous variant of `scaleKeyframes`.
     *
     * @param factor The scaling factor.
     * @param options The remaining options (`channel`, `commands`, `kind`).
     *
     * @returns The scaled keyframe channel or command list
     */
    static scaleKeyframesSync(factor: number, options?: Omit<KeyframeScaleKeyframesOptions, 'factor'>): KeyframeTransformValue;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * Synchronous variant of `scaleKeyframes`.
     *
     * @param options Multiply keyframe values by a scaling factor.
     *
     * @returns The scaled keyframe channel or command list
     */
    static scaleKeyframesSync(options: KeyframeScaleKeyframesOptions): KeyframeTransformValue;
    /**
     * Multiply keyframe values by a scaling factor.
     *
     * Synchronous variant of `scaleKeyframes`.
     *
     * @param options Multiply keyframe values by a scaling factor.
     *
     * @returns The scaled keyframe channel or command list
     */
    static scaleKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeScaleKeyframesOptions =
            args.length === 1 && isKeyframeScaleKeyframesOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ factor: args[0] } as KeyframeScaleKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), factor: args[0] } as KeyframeScaleKeyframesOptions)
            : (() => {
                  throw new TypeError(`scaleKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.scaleKeyframes', KeyframeScaleKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`max`, `min`, `seed`, `spread`).
     *
     * @returns The seeded scattered 3D points
     */
    static async scatter(count: number | null, options?: Omit<KeyframeScatterOptions, 'count'>): Promise<Vector3[]>;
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
    static async scatter(...args: unknown[]): Promise<Vector3[]> {
        const options: KeyframeScatterOptions =
            args.length === 1 && isKeyframeScatterOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeScatterOptions)
            : args.length === 1
            ? ({ count: args[0] } as KeyframeScatterOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), count: args[0] } as KeyframeScatterOptions)
            : (() => {
                  throw new TypeError(`scatter: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).scatter(options)).value;
    }

    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * Synchronous variant of `scatter`.
     *
     * @returns The seeded scattered 3D points
     */
    static scatterSync(): Vector3[];
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * Synchronous variant of `scatter`.
     *
     * @param count The point count.
     *
     * @returns The seeded scattered 3D points
     */
    static scatterSync(count: number | null): Vector3[];
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * Synchronous variant of `scatter`.
     *
     * @param count The point count.
     * @param options The remaining options (`max`, `min`, `seed`, `spread`).
     *
     * @returns The seeded scattered 3D points
     */
    static scatterSync(count: number | null, options?: Omit<KeyframeScatterOptions, 'count'>): Vector3[];
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * Synchronous variant of `scatter`.
     *
     * @param options Generate seeded scattered 3D points around a center with a spread.
     *
     * @returns The seeded scattered 3D points
     */
    static scatterSync(options: KeyframeScatterOptions): Vector3[];
    /**
     * Generate seeded scattered 3D points around a center with a spread.
     *
     * Synchronous variant of `scatter`.
     *
     * @param options Generate seeded scattered 3D points around a center with a spread.
     *
     * @returns The seeded scattered 3D points
     */
    static scatterSync(...args: unknown[]): Vector3[] {
        const options: KeyframeScatterOptions =
            args.length === 1 && isKeyframeScatterOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeScatterOptions)
            : args.length === 1
            ? ({ count: args[0] } as KeyframeScatterOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), count: args[0] } as KeyframeScatterOptions)
            : (() => {
                  throw new TypeError(`scatter: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.scatter', KeyframeScatterRequestToJSON(options), Vector3ListResultFromJSON)).value;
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
     * @param options The remaining options (`commands`, `decimals`, `kind`, `tolerance`).
     *
     * @returns The simplified keyframe channel or command list
     */
    static async simplifyKeyframes(channel: Channel2d | null, options?: Omit<KeyframeSimplifyKeyframesOptions, 'channel'>): Promise<KeyframeTransformValue>;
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
    static async simplifyKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeSimplifyKeyframesOptions =
            args.length === 1 && isKeyframeSimplifyKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeSimplifyKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeSimplifyKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeSimplifyKeyframesOptions)
            : (() => {
                  throw new TypeError(`simplifyKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).simplifyKeyframes(options)).value;
    }

    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * Synchronous variant of `simplifyKeyframes`.
     *
     * @returns The simplified keyframe channel or command list
     */
    static simplifyKeyframesSync(): KeyframeTransformValue;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * Synchronous variant of `simplifyKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The simplified keyframe channel or command list
     */
    static simplifyKeyframesSync(channel: Channel2d | null): KeyframeTransformValue;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * Synchronous variant of `simplifyKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     * @param options The remaining options (`commands`, `decimals`, `kind`, `tolerance`).
     *
     * @returns The simplified keyframe channel or command list
     */
    static simplifyKeyframesSync(channel: Channel2d | null, options?: Omit<KeyframeSimplifyKeyframesOptions, 'channel'>): KeyframeTransformValue;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * Synchronous variant of `simplifyKeyframes`.
     *
     * @param options Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @returns The simplified keyframe channel or command list
     */
    static simplifyKeyframesSync(options: KeyframeSimplifyKeyframesOptions): KeyframeTransformValue;
    /**
     * Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * Synchronous variant of `simplifyKeyframes`.
     *
     * @param options Simplify a keyframe channel with Douglas-Peucker tolerance and decimal precision.
     *
     * @returns The simplified keyframe channel or command list
     */
    static simplifyKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeSimplifyKeyframesOptions =
            args.length === 1 && isKeyframeSimplifyKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeSimplifyKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeSimplifyKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeSimplifyKeyframesOptions)
            : (() => {
                  throw new TypeError(`simplifyKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.simplifyKeyframes', KeyframeSimplifyKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
     * @param options The remaining options (`commands`, `kind`, `window`).
     *
     * @returns The smoothed keyframe channel or command list
     */
    static async smoothKeyframes(channel: Channel2d | null, options?: Omit<KeyframeSmoothKeyframesOptions, 'channel'>): Promise<KeyframeTransformValue>;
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
    static async smoothKeyframes(...args: unknown[]): Promise<KeyframeTransformValue> {
        const options: KeyframeSmoothKeyframesOptions =
            args.length === 1 && isKeyframeSmoothKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeSmoothKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeSmoothKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeSmoothKeyframesOptions)
            : (() => {
                  throw new TypeError(`smoothKeyframes: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).smoothKeyframes(options)).value;
    }

    /**
     * Smooth keyframe values with a moving-average window.
     *
     * Synchronous variant of `smoothKeyframes`.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static smoothKeyframesSync(): KeyframeTransformValue;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * Synchronous variant of `smoothKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static smoothKeyframesSync(channel: Channel2d | null): KeyframeTransformValue;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * Synchronous variant of `smoothKeyframes`.
     *
     * @param channel The keyframe channel to transform.
     * @param options The remaining options (`commands`, `kind`, `window`).
     *
     * @returns The smoothed keyframe channel or command list
     */
    static smoothKeyframesSync(channel: Channel2d | null, options?: Omit<KeyframeSmoothKeyframesOptions, 'channel'>): KeyframeTransformValue;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * Synchronous variant of `smoothKeyframes`.
     *
     * @param options Smooth keyframe values with a moving-average window.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static smoothKeyframesSync(options: KeyframeSmoothKeyframesOptions): KeyframeTransformValue;
    /**
     * Smooth keyframe values with a moving-average window.
     *
     * Synchronous variant of `smoothKeyframes`.
     *
     * @param options Smooth keyframe values with a moving-average window.
     *
     * @returns The smoothed keyframe channel or command list
     */
    static smoothKeyframesSync(...args: unknown[]): KeyframeTransformValue {
        const options: KeyframeSmoothKeyframesOptions =
            args.length === 1 && isKeyframeSmoothKeyframesOptions(args[0])
            ? args[0]
            : args.length === 0
            ? ({  } as KeyframeSmoothKeyframesOptions)
            : args.length === 1
            ? ({ channel: args[0] } as KeyframeSmoothKeyframesOptions)
            : args.length === 2
            ? ({ ...(args[1] as object | undefined), channel: args[0] } as KeyframeSmoothKeyframesOptions)
            : (() => {
                  throw new TypeError(`smoothKeyframes: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.smoothKeyframes', KeyframeSmoothKeyframesRequestToJSON(options), KeyframeTransformResultFromJSON)).value;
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
    static async stagger(...args: unknown[]): Promise<number> {
        const options: KeyframeStaggerOptions =
            args.length === 1 && isKeyframeStaggerOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ index: args[0], step: args[1] } as KeyframeStaggerOptions)
            : (() => {
                  throw new TypeError(`stagger: unsupported arguments`);
              })();
        return (await new KeyframeAPI(this.configuration).stagger(options)).value;
    }

    /**
     * Return the stagger offset for an element index and step.
     *
     * Synchronous variant of `stagger`.
     *
     * @param index The stagger index.
     * @param step The stagger step.
     *
     * @returns The stagger offset in milliseconds
     */
    static staggerSync(index: number, step: number): number;
    /**
     * Return the stagger offset for an element index and step.
     *
     * Synchronous variant of `stagger`.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static staggerSync(options: KeyframeStaggerOptions): number;
    /**
     * Return the stagger offset for an element index and step.
     *
     * Synchronous variant of `stagger`.
     *
     * @param options Return the stagger offset for an element index and step.
     *
     * @returns The stagger offset in milliseconds
     */
    static staggerSync(...args: unknown[]): number {
        const options: KeyframeStaggerOptions =
            args.length === 1 && isKeyframeStaggerOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ index: args[0], step: args[1] } as KeyframeStaggerOptions)
            : (() => {
                  throw new TypeError(`stagger: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Keyframe.stagger', KeyframeStaggerRequestToJSON(options), ScalarResultFromJSON)).value;
    }
}
