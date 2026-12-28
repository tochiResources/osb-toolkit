import type { StoryboardCommand, StoryboardCommandKind, Vector3 } from '../../generated';
import { callHelper } from './call';
import type { Axis, Channel, FlattenOptions } from './types';

/**
 * The shared keyframe transforms, canonical in
 * `osb_runtime::animations::keyframes`. They accept a 2D, 3D or color channel,
 * and `transformCommands` applies any of them to a 2D command channel.
 */
export abstract class KeyframeHelpers {
    /**
     * Calls any keyframe helper by name with a raw input object.
     */

    static call<T = unknown>(name: string, input?: unknown): T {
        return callHelper<T>(name, input);
    }

    /**
     * Collapses an axis (or every axis) to a constant.
     */

    static flatten(channel: Channel, options: FlattenOptions = {}): Channel {
        return callHelper('keyframe.flatten', { channel, ...options });
    }

    /**
     * Multiplies every component by `factor`.
     */

    static scaleKeyframes(channel: Channel, factor: number): Channel {
        return callHelper('keyframe.scaleKeyframes', { channel, factor });
    }

    /**
     * Adds a constant `delta` to every component.
     */

    static offsetKeyframes(channel: Channel, delta: number): Channel {
        return callHelper('keyframe.offsetKeyframes', { channel, delta });
    }

    /**
     * Reflects an axis (or every axis) about `pivot`.
     */

    static mirror(channel: Channel, options: { axis?: Axis; pivot?: number } = {}): Channel {
        return callHelper('keyframe.mirror', { channel, ...options });
    }

    /**
     * Seeded jitter in `min..max`, preserving keyframe times.
     */

    static randomize(
        channel: Channel,
        options: { axis?: Axis; min?: number; max?: number; seed?: number; step?: number } = {}
    ): Channel {
        return callHelper('keyframe.randomize', { channel, ...options });
    }

    /**
     * Reverses the channel in time about `[start, end]`.
     */

    static reverseKeyframes(
        channel: Channel,
        options: { start?: number; end?: number } = {}
    ): Channel {
        return callHelper('keyframe.reverseKeyframes', { channel, ...options });
    }

    /**
     * Tiles the `[start, end]` span `count` times.
     */

    static repeatKeyframes(
        channel: Channel,
        count: number,
        start: number,
        end: number,
        pingPong?: boolean
    ): Channel;
    static repeatKeyframes(
        channel: Channel,
        options: { count: number; start: number; end: number; pingPong?: boolean }
    ): Channel;
    static repeatKeyframes(
        channel: Channel,
        countOrOptions: number | { count: number; start: number; end: number; pingPong?: boolean },
        start?: number,
        end?: number,
        pingPong?: boolean
    ): Channel {
        const options =
            typeof countOrOptions === 'number'
                ? { count: countOrOptions, start: start!, end: end!, pingPong }
                : countOrOptions;
        return callHelper('keyframe.repeatKeyframes', { channel, ...options });
    }

    /**
     * Resamples to a fixed `step` (or to exactly `count` samples).
     */

    static resampleKeyframes(
        channel: Channel,
        options: { step?: number; count?: number } = {}
    ): Channel {
        return callHelper('keyframe.resampleKeyframes', { channel, ...options });
    }

    /**
     * Moving-average smoothing over a window of neighbouring keyframes.
     */

    static smoothKeyframes(channel: Channel, window: number = 3): Channel {
        return callHelper('keyframe.smoothKeyframes', { channel, window });
    }

    /**
     * Douglas-Peucker simplification of each component.
     */

    static simplifyKeyframes(
        channel: Channel,
        options: { tolerance?: number; decimals?: number } = {}
    ): Channel {
        return callHelper('keyframe.simplifyKeyframes', { channel, ...options });
    }

    /**
     * Snaps keyframe times to a beat grid.
     */

    static alignKeyframes(
        channel: Channel,
        options: { beat?: number; offset?: number; subdivision?: number } = {}
    ): Channel {
        return callHelper('keyframe.alignKeyframes', { channel, ...options });
    }

    /**
     * Re-eases each span (named easing).
     */

    static easeKeyframes(
        channel: Channel,
        options: { easing?: string; samples?: number } = {}
    ): Channel {
        return callHelper('keyframe.easeKeyframes', { channel, ...options });
    }

    /**
     * Blends the channel toward `other` by `amount` (`0..=1`).
     */

    static mergeKeyframes(channel: Channel, other: Channel, amount: number = 0.5): Channel {
        return callHelper('keyframe.mergeKeyframes', { channel, other, amount });
    }

    /**
     * A stagger delay for element `index`: `index * step`.
     */

    static stagger(index: number, step: number): number {
        return callHelper('keyframe.stagger', { index, step });
    }

    /**
     * A pulse oscillation channel.
     */

    static pulse(
        options: {
            base?: number;
            amplitude?: number;
            frequency?: number;
            phase?: number;
            step?: number;
            duration?: number;
        } = {}
    ): Channel {
        return callHelper('keyframe.pulse', options);
    }

    /**
     * Seeded random placements in a box.
     */

    static scatter(
        options: {
            seed?: number;
            count?: number;
            min?: number[];
            max?: number[];
            spread?: number;
        } = {}
    ): Vector3[] {
        return callHelper('keyframe.scatter', options);
    }

    /**
     *
     * Applies any keyframe transform to a 2D command channel: extract the `kind`
     * channel, apply `name` (e.g. `keyframe.flatten`) with `options`, and write
     * it back as commands.
     */

    static transformCommands(
        commands: StoryboardCommand[],
        kind: StoryboardCommandKind,
        name: string,
        options: unknown = {}
    ): StoryboardCommand[] {
        return callHelper(name, { commands, kind, ...(options as object) });
    }
}

/** Builds the shared keyframe helper client. */
