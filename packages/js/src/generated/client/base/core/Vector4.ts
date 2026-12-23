import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { Vector4API } from '../../../api/core/Vector4API';
import type { Vector4 as Vector4Model } from '../../../models/core/Vector4';
import type { Vector4AddOptions, Vector4DotOptions, Vector4LengthOptions, Vector4NormalizeOptions, Vector4ScaleOptions, Vector4SubtractOptions } from '../../options';
import { isVector4AddOptions, isVector4DotOptions, isVector4LengthOptions, isVector4NormalizeOptions, isVector4ScaleOptions, isVector4SubtractOptions } from '../../options';

/**
 * The stateless osbClient `Vector4` base client.
 */
export abstract class Vector4 {
    /** The stateless native bridge configuration resolved by the `Vector4` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Vector4` must be bound to a stateless native bridge.');
    }

    /** The generated `Vector4` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Vector4` must be bound to a stateless native bridge.');
    }

    /**
     * Add two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Add two 4D vectors.
     */
    static add(a: Vector4Model, b: Vector4Model): Vector4Model;
    /**
     * Add two 4D vectors.
     *
     * @param options Add two 4D vectors.
     *
     * @returns Add two 4D vectors.
     */
    static add(options: Vector4AddOptions): Vector4Model;
    /**
     * Add two 4D vectors.
     *
     * @param options Add two 4D vectors.
     *
     * @returns Add two 4D vectors.
     */
    static add(...args: unknown[]): Vector4Model {
        const options: Vector4AddOptions =
            args.length === 1 && isVector4AddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector4AddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector4API(this.configuration).add(options)).value;
    }

    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static dot(a: Vector4Model, b: Vector4Model): Vector4Model;
    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static dot(options: Vector4DotOptions): Vector4Model;
    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static dot(...args: unknown[]): Vector4Model {
        const options: Vector4DotOptions =
            args.length === 1 && isVector4DotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector4DotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector4API(this.configuration).dot(options)).value;
    }

    /**
     * Return the length of a 4D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static length(value: Vector4Model): Vector4Model;
    /**
     * Return the length of a 4D vector.
     *
     * @param options Return the length of a 4D vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static length(options: Vector4LengthOptions): Vector4Model;
    /**
     * Return the length of a 4D vector.
     *
     * @param options Return the length of a 4D vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static length(...args: unknown[]): Vector4Model {
        const options: Vector4LengthOptions =
            args.length === 1 && isVector4LengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector4LengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector4API(this.configuration).length(options)).value;
    }

    /**
     * Normalize a 4D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static normalize(value: Vector4Model): Vector4Model;
    /**
     * Normalize a 4D vector to unit length.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static normalize(options: Vector4NormalizeOptions): Vector4Model;
    /**
     * Normalize a 4D vector to unit length.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static normalize(...args: unknown[]): Vector4Model {
        const options: Vector4NormalizeOptions =
            args.length === 1 && isVector4NormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector4NormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector4API(this.configuration).normalize(options)).value;
    }

    /**
     * Scale a 4D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static scale(value: Vector4Model, factor: number): Vector4Model;
    /**
     * Scale a 4D vector by a scalar.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static scale(options: Vector4ScaleOptions): Vector4Model;
    /**
     * Scale a 4D vector by a scalar.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static scale(...args: unknown[]): Vector4Model {
        const options: Vector4ScaleOptions =
            args.length === 1 && isVector4ScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], factor: args[1] } as Vector4ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector4API(this.configuration).scale(options)).value;
    }

    /**
     * Subtract two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Subtract two 4D vectors.
     */
    static subtract(a: Vector4Model, b: Vector4Model): Vector4Model;
    /**
     * Subtract two 4D vectors.
     *
     * @param options Subtract two 4D vectors.
     *
     * @returns Subtract two 4D vectors.
     */
    static subtract(options: Vector4SubtractOptions): Vector4Model;
    /**
     * Subtract two 4D vectors.
     *
     * @param options Subtract two 4D vectors.
     *
     * @returns Subtract two 4D vectors.
     */
    static subtract(...args: unknown[]): Vector4Model {
        const options: Vector4SubtractOptions =
            args.length === 1 && isVector4SubtractOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector4SubtractOptions)
            : (() => {
                  throw new TypeError(`subtract: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Vector4API(this.configuration).subtract(options)).value;
    }
}
