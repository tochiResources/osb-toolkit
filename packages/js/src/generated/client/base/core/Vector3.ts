import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { Vector3API } from '../../../api/core/Vector3API';
import type { Vector3 as Vector3Model } from '../../../models/core/Vector3';
import type { Vector3AddOptions, Vector3CrossOptions, Vector3DotOptions, Vector3LengthOptions, Vector3LerpOptions, Vector3MultiplyOptions, Vector3NegateOptions, Vector3NormalizeOptions, Vector3ScaleOptions, Vector3SubtractOptions, Vector3XyOptions } from '../../options';
import { isVector3AddOptions, isVector3CrossOptions, isVector3DotOptions, isVector3LengthOptions, isVector3LerpOptions, isVector3MultiplyOptions, isVector3NegateOptions, isVector3NormalizeOptions, isVector3ScaleOptions, isVector3SubtractOptions, isVector3XyOptions } from '../../options';

/**
 * The stateless osbClient `Vector3` base client.
 */
export abstract class Vector3 {
    /** The stateless native bridge configuration resolved by the `Vector3` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Vector3` must be bound to a stateless native bridge.');
    }

    /** The generated `Vector3` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Vector3` must be bound to a stateless native bridge.');
    }

    /**
     * Add two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Add two 3D vectors.
     */
    static add(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Add two 3D vectors.
     *
     * @param options Add two 3D vectors.
     *
     * @returns Add two 3D vectors.
     */
    static add(options: Vector3AddOptions): Vector3Model;
    /**
     * Add two 3D vectors.
     *
     * @param options Add two 3D vectors.
     *
     * @returns Add two 3D vectors.
     */
    static add(...args: unknown[]): Vector3Model {
        const options: Vector3AddOptions =
            args.length === 1 && isVector3AddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3AddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).add(options)).value;
    }

    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static cross(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static cross(options: Vector3CrossOptions): Vector3Model;
    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static cross(...args: unknown[]): Vector3Model {
        const options: Vector3CrossOptions =
            args.length === 1 && isVector3CrossOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3CrossOptions)
            : (() => {
                  throw new TypeError(`cross: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).cross(options)).value;
    }

    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static dot(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static dot(options: Vector3DotOptions): Vector3Model;
    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static dot(...args: unknown[]): Vector3Model {
        const options: Vector3DotOptions =
            args.length === 1 && isVector3DotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3DotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).dot(options)).value;
    }

    /**
     * Return the length of a 3D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static length(value: Vector3Model): Vector3Model;
    /**
     * Return the length of a 3D vector.
     *
     * @param options Return the length of a 3D vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static length(options: Vector3LengthOptions): Vector3Model;
    /**
     * Return the length of a 3D vector.
     *
     * @param options Return the length of a 3D vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static length(...args: unknown[]): Vector3Model {
        const options: Vector3LengthOptions =
            args.length === 1 && isVector3LengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3LengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).length(options)).value;
    }

    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static lerp(a: Vector3Model, b: Vector3Model, t: number): Vector3Model;
    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static lerp(options: Vector3LerpOptions): Vector3Model;
    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static lerp(...args: unknown[]): Vector3Model {
        const options: Vector3LerpOptions =
            args.length === 1 && isVector3LerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as Vector3LerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).lerp(options)).value;
    }

    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static multiply(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static multiply(options: Vector3MultiplyOptions): Vector3Model;
    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static multiply(...args: unknown[]): Vector3Model {
        const options: Vector3MultiplyOptions =
            args.length === 1 && isVector3MultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3MultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).multiply(options)).value;
    }

    /**
     * Negate a 3D vector.
     *
     * @param value The vector to negate.
     *
     * @returns Negate a 3D vector.
     */
    static negate(value: Vector3Model): Vector3Model;
    /**
     * Negate a 3D vector.
     *
     * @param options Negate a 3D vector.
     *
     * @returns Negate a 3D vector.
     */
    static negate(options: Vector3NegateOptions): Vector3Model;
    /**
     * Negate a 3D vector.
     *
     * @param options Negate a 3D vector.
     *
     * @returns Negate a 3D vector.
     */
    static negate(...args: unknown[]): Vector3Model {
        const options: Vector3NegateOptions =
            args.length === 1 && isVector3NegateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3NegateOptions)
            : (() => {
                  throw new TypeError(`negate: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).negate(options)).value;
    }

    /**
     * Normalize a 3D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static normalize(value: Vector3Model): Vector3Model;
    /**
     * Normalize a 3D vector to unit length.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static normalize(options: Vector3NormalizeOptions): Vector3Model;
    /**
     * Normalize a 3D vector to unit length.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static normalize(...args: unknown[]): Vector3Model {
        const options: Vector3NormalizeOptions =
            args.length === 1 && isVector3NormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3NormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).normalize(options)).value;
    }

    /**
     * Scale a 3D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static scale(value: Vector3Model, factor: number): Vector3Model;
    /**
     * Scale a 3D vector by a scalar.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static scale(options: Vector3ScaleOptions): Vector3Model;
    /**
     * Scale a 3D vector by a scalar.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static scale(...args: unknown[]): Vector3Model {
        const options: Vector3ScaleOptions =
            args.length === 1 && isVector3ScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], factor: args[1] } as Vector3ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).scale(options)).value;
    }

    /**
     * Subtract two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Subtract two 3D vectors.
     */
    static subtract(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Subtract two 3D vectors.
     *
     * @param options Subtract two 3D vectors.
     *
     * @returns Subtract two 3D vectors.
     */
    static subtract(options: Vector3SubtractOptions): Vector3Model;
    /**
     * Subtract two 3D vectors.
     *
     * @param options Subtract two 3D vectors.
     *
     * @returns Subtract two 3D vectors.
     */
    static subtract(...args: unknown[]): Vector3Model {
        const options: Vector3SubtractOptions =
            args.length === 1 && isVector3SubtractOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3SubtractOptions)
            : (() => {
                  throw new TypeError(`subtract: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).subtract(options)).value;
    }

    /**
     * Return the XY components of a 3D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static xy(value: Vector3Model): Vector3Model;
    /**
     * Return the XY components of a 3D vector.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static xy(options: Vector3XyOptions): Vector3Model;
    /**
     * Return the XY components of a 3D vector.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static xy(...args: unknown[]): Vector3Model {
        const options: Vector3XyOptions =
            args.length === 1 && isVector3XyOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3XyOptions)
            : (() => {
                  throw new TypeError(`xy: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector3API(this.configuration).xy(options)).value;
    }
}
