import type { Configuration } from '../../../runtime';
import { Vector4API } from '../../../api/core/Vector4API';
import { syncBridgeCall } from '../../../bridge';
import type { Vector4 as Vector4Model } from '../../../models/core/Vector4';
import { Vector4AddRequestToJSON } from '../../../models/api/core/Vector4AddRequest';
import { Vector4DotRequestToJSON } from '../../../models/api/core/Vector4DotRequest';
import { Vector4LengthRequestToJSON } from '../../../models/api/core/Vector4LengthRequest';
import { Vector4NormalizeRequestToJSON } from '../../../models/api/core/Vector4NormalizeRequest';
import { Vector4ResultFromJSON } from '../../../models/api/core/Vector4Result';
import { Vector4ScaleRequestToJSON } from '../../../models/api/core/Vector4ScaleRequest';
import { Vector4SubtractRequestToJSON } from '../../../models/api/core/Vector4SubtractRequest';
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
    static async add(a: Vector4Model, b: Vector4Model): Promise<Vector4Model>;
    /**
     * Add two 4D vectors.
     *
     * @param options Add two 4D vectors.
     *
     * @returns Add two 4D vectors.
     */
    static async add(options: Vector4AddOptions): Promise<Vector4Model>;
    /**
     * Add two 4D vectors.
     *
     * @param options Add two 4D vectors.
     *
     * @returns Add two 4D vectors.
     */
    static async add(...args: unknown[]): Promise<Vector4Model> {
        const options: Vector4AddOptions =
            args.length === 1 && isVector4AddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector4AddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return (await new Vector4API(this.configuration).add(options)).value;
    }

    /**
     * Add two 4D vectors.
     *
     * Synchronous variant of `add`.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Add two 4D vectors.
     */
    static addSync(a: Vector4Model, b: Vector4Model): Vector4Model;
    /**
     * Add two 4D vectors.
     *
     * Synchronous variant of `add`.
     *
     * @param options Add two 4D vectors.
     *
     * @returns Add two 4D vectors.
     */
    static addSync(options: Vector4AddOptions): Vector4Model;
    /**
     * Add two 4D vectors.
     *
     * Synchronous variant of `add`.
     *
     * @param options Add two 4D vectors.
     *
     * @returns Add two 4D vectors.
     */
    static addSync(...args: unknown[]): Vector4Model {
        const options: Vector4AddOptions =
            args.length === 1 && isVector4AddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector4AddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector4.add', Vector4AddRequestToJSON(options), Vector4ResultFromJSON)).value;
    }

    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static async dot(a: Vector4Model, b: Vector4Model): Promise<Vector4Model>;
    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static async dot(options: Vector4DotOptions): Promise<Vector4Model>;
    /**
     * Compute the dot product of two 4D vectors.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static async dot(...args: unknown[]): Promise<Vector4Model> {
        const options: Vector4DotOptions =
            args.length === 1 && isVector4DotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector4DotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return (await new Vector4API(this.configuration).dot(options)).value;
    }

    /**
     * Compute the dot product of two 4D vectors.
     *
     * Synchronous variant of `dot`.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static dotSync(a: Vector4Model, b: Vector4Model): Vector4Model;
    /**
     * Compute the dot product of two 4D vectors.
     *
     * Synchronous variant of `dot`.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static dotSync(options: Vector4DotOptions): Vector4Model;
    /**
     * Compute the dot product of two 4D vectors.
     *
     * Synchronous variant of `dot`.
     *
     * @param options Compute the dot product of two 4D vectors.
     *
     * @returns Compute the dot product of two 4D vectors.
     */
    static dotSync(...args: unknown[]): Vector4Model {
        const options: Vector4DotOptions =
            args.length === 1 && isVector4DotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector4DotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector4.dot', Vector4DotRequestToJSON(options), Vector4ResultFromJSON)).value;
    }

    /**
     * Return the length of a 4D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static async length(value: Vector4Model): Promise<Vector4Model>;
    /**
     * Return the length of a 4D vector.
     *
     * @param options Return the length of a 4D vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static async length(options: Vector4LengthOptions): Promise<Vector4Model>;
    /**
     * Return the length of a 4D vector.
     *
     * @param options Return the length of a 4D vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static async length(...args: unknown[]): Promise<Vector4Model> {
        const options: Vector4LengthOptions =
            args.length === 1 && isVector4LengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector4LengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return (await new Vector4API(this.configuration).length(options)).value;
    }

    /**
     * Return the length of a 4D vector.
     *
     * Synchronous variant of `length`.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static lengthSync(value: Vector4Model): Vector4Model;
    /**
     * Return the length of a 4D vector.
     *
     * Synchronous variant of `length`.
     *
     * @param options Return the length of a 4D vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static lengthSync(options: Vector4LengthOptions): Vector4Model;
    /**
     * Return the length of a 4D vector.
     *
     * Synchronous variant of `length`.
     *
     * @param options Return the length of a 4D vector.
     *
     * @returns Return the length of a 4D vector.
     */
    static lengthSync(...args: unknown[]): Vector4Model {
        const options: Vector4LengthOptions =
            args.length === 1 && isVector4LengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector4LengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector4.length', Vector4LengthRequestToJSON(options), Vector4ResultFromJSON)).value;
    }

    /**
     * Normalize a 4D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static async normalize(value: Vector4Model): Promise<Vector4Model>;
    /**
     * Normalize a 4D vector to unit length.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static async normalize(options: Vector4NormalizeOptions): Promise<Vector4Model>;
    /**
     * Normalize a 4D vector to unit length.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static async normalize(...args: unknown[]): Promise<Vector4Model> {
        const options: Vector4NormalizeOptions =
            args.length === 1 && isVector4NormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector4NormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return (await new Vector4API(this.configuration).normalize(options)).value;
    }

    /**
     * Normalize a 4D vector to unit length.
     *
     * Synchronous variant of `normalize`.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static normalizeSync(value: Vector4Model): Vector4Model;
    /**
     * Normalize a 4D vector to unit length.
     *
     * Synchronous variant of `normalize`.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static normalizeSync(options: Vector4NormalizeOptions): Vector4Model;
    /**
     * Normalize a 4D vector to unit length.
     *
     * Synchronous variant of `normalize`.
     *
     * @param options Normalize a 4D vector to unit length.
     *
     * @returns Normalize a 4D vector to unit length.
     */
    static normalizeSync(...args: unknown[]): Vector4Model {
        const options: Vector4NormalizeOptions =
            args.length === 1 && isVector4NormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector4NormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector4.normalize', Vector4NormalizeRequestToJSON(options), Vector4ResultFromJSON)).value;
    }

    /**
     * Scale a 4D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static async scale(value: Vector4Model, factor: number): Promise<Vector4Model>;
    /**
     * Scale a 4D vector by a scalar.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static async scale(options: Vector4ScaleOptions): Promise<Vector4Model>;
    /**
     * Scale a 4D vector by a scalar.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static async scale(...args: unknown[]): Promise<Vector4Model> {
        const options: Vector4ScaleOptions =
            args.length === 1 && isVector4ScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], factor: args[1] } as Vector4ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return (await new Vector4API(this.configuration).scale(options)).value;
    }

    /**
     * Scale a 4D vector by a scalar.
     *
     * Synchronous variant of `scale`.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static scaleSync(value: Vector4Model, factor: number): Vector4Model;
    /**
     * Scale a 4D vector by a scalar.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static scaleSync(options: Vector4ScaleOptions): Vector4Model;
    /**
     * Scale a 4D vector by a scalar.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Scale a 4D vector by a scalar.
     *
     * @returns Scale a 4D vector by a scalar.
     */
    static scaleSync(...args: unknown[]): Vector4Model {
        const options: Vector4ScaleOptions =
            args.length === 1 && isVector4ScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], factor: args[1] } as Vector4ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector4.scale', Vector4ScaleRequestToJSON(options), Vector4ResultFromJSON)).value;
    }

    /**
     * Subtract two 4D vectors.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Subtract two 4D vectors.
     */
    static async subtract(a: Vector4Model, b: Vector4Model): Promise<Vector4Model>;
    /**
     * Subtract two 4D vectors.
     *
     * @param options Subtract two 4D vectors.
     *
     * @returns Subtract two 4D vectors.
     */
    static async subtract(options: Vector4SubtractOptions): Promise<Vector4Model>;
    /**
     * Subtract two 4D vectors.
     *
     * @param options Subtract two 4D vectors.
     *
     * @returns Subtract two 4D vectors.
     */
    static async subtract(...args: unknown[]): Promise<Vector4Model> {
        const options: Vector4SubtractOptions =
            args.length === 1 && isVector4SubtractOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector4SubtractOptions)
            : (() => {
                  throw new TypeError(`subtract: unsupported arguments`);
              })();
        return (await new Vector4API(this.configuration).subtract(options)).value;
    }

    /**
     * Subtract two 4D vectors.
     *
     * Synchronous variant of `subtract`.
     *
     * @param a The first 4D vector.
     * @param b The second 4D vector.
     *
     * @returns Subtract two 4D vectors.
     */
    static subtractSync(a: Vector4Model, b: Vector4Model): Vector4Model;
    /**
     * Subtract two 4D vectors.
     *
     * Synchronous variant of `subtract`.
     *
     * @param options Subtract two 4D vectors.
     *
     * @returns Subtract two 4D vectors.
     */
    static subtractSync(options: Vector4SubtractOptions): Vector4Model;
    /**
     * Subtract two 4D vectors.
     *
     * Synchronous variant of `subtract`.
     *
     * @param options Subtract two 4D vectors.
     *
     * @returns Subtract two 4D vectors.
     */
    static subtractSync(...args: unknown[]): Vector4Model {
        const options: Vector4SubtractOptions =
            args.length === 1 && isVector4SubtractOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector4SubtractOptions)
            : (() => {
                  throw new TypeError(`subtract: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector4.subtract', Vector4SubtractRequestToJSON(options), Vector4ResultFromJSON)).value;
    }
}
