import type { OsbEasing } from '../../generated';
import { callHelper } from './call';

/**
 * The easing-curve manipulation helpers: stretch, amplify, reverse,
 * mirror, ping-pong, repeat, compose, blend and sample easings/beziers.
 */
export abstract class EasingHelpers {
    /**
     * Applies an easing to `t`, remapped onto `[from, to]` (stretch over a timeframe).
     */

    static stretch(easing: OsbEasing, t: number, from: number, to: number): number {
        return callHelper('easing.stretchEasing', { easing, t, from, to });
    }

    /**
     * Amplifies an easing about linear by `amount` (`>1` stronger).
     */

    static amplify(easing: OsbEasing, t: number, amount: number): number {
        return callHelper('easing.amplifyEasing', { easing, t, amount });
    }

    /**
     * Time-reverses an easing.
     */

    static reverse(easing: OsbEasing, t: number): number {
        return callHelper('easing.reverseEasing', { easing, t });
    }

    /**
     * Mirrors an easing about `t = 0.5`.
     */

    static mirror(easing: OsbEasing, t: number): number {
        return callHelper('easing.mirrorEasing', { easing, t });
    }

    /**
     * Ping-pongs an easing.
     */

    static pingPong(easing: OsbEasing, t: number): number {
        return callHelper('easing.pingPongEasing', { easing, t });
    }

    /**
     * Tiles an easing `count` times.
     */

    static repeat(easing: OsbEasing, t: number, count: number = 2): number {
        return callHelper('easing.repeatEasing', { easing, t, count });
    }

    /**
     * Composes two easings: `outer(inner(t))`.
     */

    static compose(outer: OsbEasing, inner: OsbEasing, t: number): number {
        return callHelper('easing.composeEasing', { outer, inner, t });
    }

    /**
     * Blends two easings by `amount`.
     */

    static blend(a: OsbEasing, b: OsbEasing, t: number, amount: number = 0.5): number {
        return callHelper('easing.blendEasing', { a, b, t, amount });
    }

    /**
     * Evaluates a cubic-bezier easing.
     */

    static bezier(x1: number, y1: number, x2: number, y2: number, t: number): number {
        return callHelper('easing.bezierValue', { x1, y1, x2, y2, t });
    }

    /**
     * Amplifies a cubic-bezier easing about linear.
     */

    static amplifyBezier(
        x1: number,
        y1: number,
        x2: number,
        y2: number,
        t: number,
        amount: number = 2
    ): number {
        return callHelper('easing.amplifyBezier', { x1, y1, x2, y2, t, amount });
    }

    /**
     * Samples an easing at `count` points in `[0, 1]`.
     */

    static sample(easing: OsbEasing, count: number = 8): number[] {
        return callHelper('easing.sampleEasing', { easing, count });
    }

    /**
     * Samples a cubic-bezier easing at `count` points in `[0, 1]`.
     */

    static sampleBezier(
        x1: number,
        y1: number,
        x2: number,
        y2: number,
        count: number = 8
    ): number[] {
        return callHelper('easing.sampleBezier', { x1, y1, x2, y2, count });
    }

    /**
     * Evaluates a piecewise easing remap.
     */

    static remap(segments: unknown[], t: number): number {
        return callHelper('easing.remapEasing', { segments, t });
    }

    /**
     * A stagger amount for element `index` (`index * step`).
     */

    static stagger(index: number, step: number): number {
        return callHelper('easing.staggerEasing', { index, step });
    }
}

/** Builds the easing-curve manipulation client. */
