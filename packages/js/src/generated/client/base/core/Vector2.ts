import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { Vector2API } from '../../../api/core/Vector2API';
import type { Vector2 as Vector2Model } from '../../../models/core/Vector2';
import type { Vector2AddOptions, Vector2DistanceOptions, Vector2DotOptions, Vector2LengthOptions, Vector2LengthSquaredOptions, Vector2LerpOptions, Vector2MaxOptions, Vector2MinOptions, Vector2MultiplyOptions, Vector2NegateOptions, Vector2NormalizeOptions, Vector2PerpendicularOptions, Vector2ReflectOptions, Vector2ScaleOptions, Vector2SubtractOptions } from '../../options';
import { isVector2AddOptions, isVector2DistanceOptions, isVector2DotOptions, isVector2LengthOptions, isVector2LengthSquaredOptions, isVector2LerpOptions, isVector2MaxOptions, isVector2MinOptions, isVector2MultiplyOptions, isVector2NegateOptions, isVector2NormalizeOptions, isVector2PerpendicularOptions, isVector2ReflectOptions, isVector2ScaleOptions, isVector2SubtractOptions } from '../../options';

/**
 * The stateless osbClient `Vector2` base client.
 */
export abstract class Vector2 {
    /** The stateless native bridge configuration resolved by the `Vector2` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Vector2` must be bound to a stateless native bridge.');
    }

    /** The generated `Vector2` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Vector2` must be bound to a stateless native bridge.');
    }

    /**
     * Add two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Add two 2D vectors.
     */
    static add(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Add two 2D vectors.
     *
     * @param options Add two 2D vectors.
     *
     * @returns Add two 2D vectors.
     */
    static add(options: Vector2AddOptions): Vector2Model;
    /**
     * Add two 2D vectors.
     *
     * @param options Add two 2D vectors.
     *
     * @returns Add two 2D vectors.
     */
    static add(...args: unknown[]): Vector2Model {
        const options: Vector2AddOptions =
            args.length === 1 && isVector2AddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2AddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).add(options)).value;
    }

    /**
     * Return the distance between two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static distance(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Return the distance between two 2D vectors.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static distance(options: Vector2DistanceOptions): Vector2Model;
    /**
     * Return the distance between two 2D vectors.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static distance(...args: unknown[]): Vector2Model {
        const options: Vector2DistanceOptions =
            args.length === 1 && isVector2DistanceOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2DistanceOptions)
            : (() => {
                  throw new TypeError(`distance: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).distance(options)).value;
    }

    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static dot(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static dot(options: Vector2DotOptions): Vector2Model;
    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static dot(...args: unknown[]): Vector2Model {
        const options: Vector2DotOptions =
            args.length === 1 && isVector2DotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2DotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).dot(options)).value;
    }

    /**
     * Return the length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static length(value: Vector2Model): Vector2Model;
    /**
     * Return the length of a 2D vector.
     *
     * @param options Return the length of a 2D vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static length(options: Vector2LengthOptions): Vector2Model;
    /**
     * Return the length of a 2D vector.
     *
     * @param options Return the length of a 2D vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static length(...args: unknown[]): Vector2Model {
        const options: Vector2LengthOptions =
            args.length === 1 && isVector2LengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2LengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).length(options)).value;
    }

    /**
     * Return the squared length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static lengthSquared(value: Vector2Model): Vector2Model;
    /**
     * Return the squared length of a 2D vector.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static lengthSquared(options: Vector2LengthSquaredOptions): Vector2Model;
    /**
     * Return the squared length of a 2D vector.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static lengthSquared(...args: unknown[]): Vector2Model {
        const options: Vector2LengthSquaredOptions =
            args.length === 1 && isVector2LengthSquaredOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2LengthSquaredOptions)
            : (() => {
                  throw new TypeError(`lengthSquared: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).lengthSquared(options)).value;
    }

    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static lerp(a: Vector2Model, b: Vector2Model, t: number): Vector2Model;
    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static lerp(options: Vector2LerpOptions): Vector2Model;
    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static lerp(...args: unknown[]): Vector2Model {
        const options: Vector2LerpOptions =
            args.length === 1 && isVector2LerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as Vector2LerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).lerp(options)).value;
    }

    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static max(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static max(options: Vector2MaxOptions): Vector2Model;
    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static max(...args: unknown[]): Vector2Model {
        const options: Vector2MaxOptions =
            args.length === 1 && isVector2MaxOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2MaxOptions)
            : (() => {
                  throw new TypeError(`max: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).max(options)).value;
    }

    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static min(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static min(options: Vector2MinOptions): Vector2Model;
    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static min(...args: unknown[]): Vector2Model {
        const options: Vector2MinOptions =
            args.length === 1 && isVector2MinOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2MinOptions)
            : (() => {
                  throw new TypeError(`min: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).min(options)).value;
    }

    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static multiply(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static multiply(options: Vector2MultiplyOptions): Vector2Model;
    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static multiply(...args: unknown[]): Vector2Model {
        const options: Vector2MultiplyOptions =
            args.length === 1 && isVector2MultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2MultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).multiply(options)).value;
    }

    /**
     * Negate a 2D vector.
     *
     * @param value The vector to negate.
     *
     * @returns Negate a 2D vector.
     */
    static negate(value: Vector2Model): Vector2Model;
    /**
     * Negate a 2D vector.
     *
     * @param options Negate a 2D vector.
     *
     * @returns Negate a 2D vector.
     */
    static negate(options: Vector2NegateOptions): Vector2Model;
    /**
     * Negate a 2D vector.
     *
     * @param options Negate a 2D vector.
     *
     * @returns Negate a 2D vector.
     */
    static negate(...args: unknown[]): Vector2Model {
        const options: Vector2NegateOptions =
            args.length === 1 && isVector2NegateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2NegateOptions)
            : (() => {
                  throw new TypeError(`negate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).negate(options)).value;
    }

    /**
     * Normalize a 2D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static normalize(value: Vector2Model): Vector2Model;
    /**
     * Normalize a 2D vector to unit length.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static normalize(options: Vector2NormalizeOptions): Vector2Model;
    /**
     * Normalize a 2D vector to unit length.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static normalize(...args: unknown[]): Vector2Model {
        const options: Vector2NormalizeOptions =
            args.length === 1 && isVector2NormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2NormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).normalize(options)).value;
    }

    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param value The input vector.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static perpendicular(value: Vector2Model): Vector2Model;
    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static perpendicular(options: Vector2PerpendicularOptions): Vector2Model;
    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static perpendicular(...args: unknown[]): Vector2Model {
        const options: Vector2PerpendicularOptions =
            args.length === 1 && isVector2PerpendicularOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2PerpendicularOptions)
            : (() => {
                  throw new TypeError(`perpendicular: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).perpendicular(options)).value;
    }

    /**
     * Reflect a 2D vector about a normal.
     *
     * @param vector The vector to reflect.
     * @param normal The reflection normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static reflect(vector: Vector2Model, normal: Vector2Model): Vector2Model;
    /**
     * Reflect a 2D vector about a normal.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static reflect(options: Vector2ReflectOptions): Vector2Model;
    /**
     * Reflect a 2D vector about a normal.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static reflect(...args: unknown[]): Vector2Model {
        const options: Vector2ReflectOptions =
            args.length === 1 && isVector2ReflectOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ vector: args[0], normal: args[1] } as Vector2ReflectOptions)
            : (() => {
                  throw new TypeError(`reflect: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).reflect(options)).value;
    }

    /**
     * Scale a 2D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static scale(value: Vector2Model, factor: number): Vector2Model;
    /**
     * Scale a 2D vector by a scalar.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static scale(options: Vector2ScaleOptions): Vector2Model;
    /**
     * Scale a 2D vector by a scalar.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static scale(...args: unknown[]): Vector2Model {
        const options: Vector2ScaleOptions =
            args.length === 1 && isVector2ScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], factor: args[1] } as Vector2ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).scale(options)).value;
    }

    /**
     * Subtract two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Subtract two 2D vectors.
     */
    static subtract(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Subtract two 2D vectors.
     *
     * @param options Subtract two 2D vectors.
     *
     * @returns Subtract two 2D vectors.
     */
    static subtract(options: Vector2SubtractOptions): Vector2Model;
    /**
     * Subtract two 2D vectors.
     *
     * @param options Subtract two 2D vectors.
     *
     * @returns Subtract two 2D vectors.
     */
    static subtract(...args: unknown[]): Vector2Model {
        const options: Vector2SubtractOptions =
            args.length === 1 && isVector2SubtractOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2SubtractOptions)
            : (() => {
                  throw new TypeError(`subtract: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector2API(this.configuration).subtract(options)).value;
    }
}
