import type { Configuration } from '../../../runtime';
import { Vector3API } from '../../../api/core/Vector3API';
import { syncBridgeCall } from '../../../bridge';
import type { Vector3 as Vector3Model } from '../../../models/core/Vector3';
import { Vector3AddRequestToJSON } from '../../../models/api/core/Vector3AddRequest';
import { Vector3CrossRequestToJSON } from '../../../models/api/core/Vector3CrossRequest';
import { Vector3DotRequestToJSON } from '../../../models/api/core/Vector3DotRequest';
import { Vector3LengthRequestToJSON } from '../../../models/api/core/Vector3LengthRequest';
import { Vector3LerpRequestToJSON } from '../../../models/api/core/Vector3LerpRequest';
import { Vector3MultiplyRequestToJSON } from '../../../models/api/core/Vector3MultiplyRequest';
import { Vector3NegateRequestToJSON } from '../../../models/api/core/Vector3NegateRequest';
import { Vector3NormalizeRequestToJSON } from '../../../models/api/core/Vector3NormalizeRequest';
import { Vector3ResultFromJSON } from '../../../models/api/core/Vector3Result';
import { Vector3ScaleRequestToJSON } from '../../../models/api/core/Vector3ScaleRequest';
import { Vector3SubtractRequestToJSON } from '../../../models/api/core/Vector3SubtractRequest';
import { Vector3XyRequestToJSON } from '../../../models/api/core/Vector3XyRequest';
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
    static async add(a: Vector3Model, b: Vector3Model): Promise<Vector3Model>;
    /**
     * Add two 3D vectors.
     *
     * @param options Add two 3D vectors.
     *
     * @returns Add two 3D vectors.
     */
    static async add(options: Vector3AddOptions): Promise<Vector3Model>;
    /**
     * Add two 3D vectors.
     *
     * @param options Add two 3D vectors.
     *
     * @returns Add two 3D vectors.
     */
    static async add(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3AddOptions =
            args.length === 1 && isVector3AddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3AddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).add(options)).value;
    }

    /**
     * Add two 3D vectors.
     *
     * Synchronous variant of `add`.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Add two 3D vectors.
     */
    static addSync(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Add two 3D vectors.
     *
     * Synchronous variant of `add`.
     *
     * @param options Add two 3D vectors.
     *
     * @returns Add two 3D vectors.
     */
    static addSync(options: Vector3AddOptions): Vector3Model;
    /**
     * Add two 3D vectors.
     *
     * Synchronous variant of `add`.
     *
     * @param options Add two 3D vectors.
     *
     * @returns Add two 3D vectors.
     */
    static addSync(...args: unknown[]): Vector3Model {
        const options: Vector3AddOptions =
            args.length === 1 && isVector3AddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3AddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.add', Vector3AddRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static async cross(a: Vector3Model, b: Vector3Model): Promise<Vector3Model>;
    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static async cross(options: Vector3CrossOptions): Promise<Vector3Model>;
    /**
     * Compute the cross product of two 3D vectors.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static async cross(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3CrossOptions =
            args.length === 1 && isVector3CrossOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3CrossOptions)
            : (() => {
                  throw new TypeError(`cross: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).cross(options)).value;
    }

    /**
     * Compute the cross product of two 3D vectors.
     *
     * Synchronous variant of `cross`.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static crossSync(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Compute the cross product of two 3D vectors.
     *
     * Synchronous variant of `cross`.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static crossSync(options: Vector3CrossOptions): Vector3Model;
    /**
     * Compute the cross product of two 3D vectors.
     *
     * Synchronous variant of `cross`.
     *
     * @param options Compute the cross product of two 3D vectors.
     *
     * @returns Compute the cross product of two 3D vectors.
     */
    static crossSync(...args: unknown[]): Vector3Model {
        const options: Vector3CrossOptions =
            args.length === 1 && isVector3CrossOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3CrossOptions)
            : (() => {
                  throw new TypeError(`cross: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.cross', Vector3CrossRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static async dot(a: Vector3Model, b: Vector3Model): Promise<Vector3Model>;
    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static async dot(options: Vector3DotOptions): Promise<Vector3Model>;
    /**
     * Compute the dot product of two 3D vectors.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static async dot(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3DotOptions =
            args.length === 1 && isVector3DotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3DotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).dot(options)).value;
    }

    /**
     * Compute the dot product of two 3D vectors.
     *
     * Synchronous variant of `dot`.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static dotSync(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Compute the dot product of two 3D vectors.
     *
     * Synchronous variant of `dot`.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static dotSync(options: Vector3DotOptions): Vector3Model;
    /**
     * Compute the dot product of two 3D vectors.
     *
     * Synchronous variant of `dot`.
     *
     * @param options Compute the dot product of two 3D vectors.
     *
     * @returns Compute the dot product of two 3D vectors.
     */
    static dotSync(...args: unknown[]): Vector3Model {
        const options: Vector3DotOptions =
            args.length === 1 && isVector3DotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3DotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.dot', Vector3DotRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Return the length of a 3D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static async length(value: Vector3Model): Promise<Vector3Model>;
    /**
     * Return the length of a 3D vector.
     *
     * @param options Return the length of a 3D vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static async length(options: Vector3LengthOptions): Promise<Vector3Model>;
    /**
     * Return the length of a 3D vector.
     *
     * @param options Return the length of a 3D vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static async length(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3LengthOptions =
            args.length === 1 && isVector3LengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3LengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).length(options)).value;
    }

    /**
     * Return the length of a 3D vector.
     *
     * Synchronous variant of `length`.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static lengthSync(value: Vector3Model): Vector3Model;
    /**
     * Return the length of a 3D vector.
     *
     * Synchronous variant of `length`.
     *
     * @param options Return the length of a 3D vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static lengthSync(options: Vector3LengthOptions): Vector3Model;
    /**
     * Return the length of a 3D vector.
     *
     * Synchronous variant of `length`.
     *
     * @param options Return the length of a 3D vector.
     *
     * @returns Return the length of a 3D vector.
     */
    static lengthSync(...args: unknown[]): Vector3Model {
        const options: Vector3LengthOptions =
            args.length === 1 && isVector3LengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3LengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.length', Vector3LengthRequestToJSON(options), Vector3ResultFromJSON)).value;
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
    static async lerp(a: Vector3Model, b: Vector3Model, t: number): Promise<Vector3Model>;
    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static async lerp(options: Vector3LerpOptions): Promise<Vector3Model>;
    /**
     * Linearly interpolate between two 3D vectors.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static async lerp(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3LerpOptions =
            args.length === 1 && isVector3LerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as Vector3LerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).lerp(options)).value;
    }

    /**
     * Linearly interpolate between two 3D vectors.
     *
     * Synchronous variant of `lerp`.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static lerpSync(a: Vector3Model, b: Vector3Model, t: number): Vector3Model;
    /**
     * Linearly interpolate between two 3D vectors.
     *
     * Synchronous variant of `lerp`.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static lerpSync(options: Vector3LerpOptions): Vector3Model;
    /**
     * Linearly interpolate between two 3D vectors.
     *
     * Synchronous variant of `lerp`.
     *
     * @param options Linearly interpolate between two 3D vectors.
     *
     * @returns Linearly interpolate between two 3D vectors.
     */
    static lerpSync(...args: unknown[]): Vector3Model {
        const options: Vector3LerpOptions =
            args.length === 1 && isVector3LerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as Vector3LerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.lerp', Vector3LerpRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static async multiply(a: Vector3Model, b: Vector3Model): Promise<Vector3Model>;
    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static async multiply(options: Vector3MultiplyOptions): Promise<Vector3Model>;
    /**
     * Multiply two 3D vectors component-wise.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static async multiply(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3MultiplyOptions =
            args.length === 1 && isVector3MultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3MultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).multiply(options)).value;
    }

    /**
     * Multiply two 3D vectors component-wise.
     *
     * Synchronous variant of `multiply`.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static multiplySync(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Multiply two 3D vectors component-wise.
     *
     * Synchronous variant of `multiply`.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static multiplySync(options: Vector3MultiplyOptions): Vector3Model;
    /**
     * Multiply two 3D vectors component-wise.
     *
     * Synchronous variant of `multiply`.
     *
     * @param options Multiply two 3D vectors component-wise.
     *
     * @returns Multiply two 3D vectors component-wise.
     */
    static multiplySync(...args: unknown[]): Vector3Model {
        const options: Vector3MultiplyOptions =
            args.length === 1 && isVector3MultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3MultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.multiply', Vector3MultiplyRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Negate a 3D vector.
     *
     * @param value The vector to negate.
     *
     * @returns Negate a 3D vector.
     */
    static async negate(value: Vector3Model): Promise<Vector3Model>;
    /**
     * Negate a 3D vector.
     *
     * @param options Negate a 3D vector.
     *
     * @returns Negate a 3D vector.
     */
    static async negate(options: Vector3NegateOptions): Promise<Vector3Model>;
    /**
     * Negate a 3D vector.
     *
     * @param options Negate a 3D vector.
     *
     * @returns Negate a 3D vector.
     */
    static async negate(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3NegateOptions =
            args.length === 1 && isVector3NegateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3NegateOptions)
            : (() => {
                  throw new TypeError(`negate: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).negate(options)).value;
    }

    /**
     * Negate a 3D vector.
     *
     * Synchronous variant of `negate`.
     *
     * @param value The vector to negate.
     *
     * @returns Negate a 3D vector.
     */
    static negateSync(value: Vector3Model): Vector3Model;
    /**
     * Negate a 3D vector.
     *
     * Synchronous variant of `negate`.
     *
     * @param options Negate a 3D vector.
     *
     * @returns Negate a 3D vector.
     */
    static negateSync(options: Vector3NegateOptions): Vector3Model;
    /**
     * Negate a 3D vector.
     *
     * Synchronous variant of `negate`.
     *
     * @param options Negate a 3D vector.
     *
     * @returns Negate a 3D vector.
     */
    static negateSync(...args: unknown[]): Vector3Model {
        const options: Vector3NegateOptions =
            args.length === 1 && isVector3NegateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3NegateOptions)
            : (() => {
                  throw new TypeError(`negate: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.negate', Vector3NegateRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Normalize a 3D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static async normalize(value: Vector3Model): Promise<Vector3Model>;
    /**
     * Normalize a 3D vector to unit length.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static async normalize(options: Vector3NormalizeOptions): Promise<Vector3Model>;
    /**
     * Normalize a 3D vector to unit length.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static async normalize(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3NormalizeOptions =
            args.length === 1 && isVector3NormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3NormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).normalize(options)).value;
    }

    /**
     * Normalize a 3D vector to unit length.
     *
     * Synchronous variant of `normalize`.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static normalizeSync(value: Vector3Model): Vector3Model;
    /**
     * Normalize a 3D vector to unit length.
     *
     * Synchronous variant of `normalize`.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static normalizeSync(options: Vector3NormalizeOptions): Vector3Model;
    /**
     * Normalize a 3D vector to unit length.
     *
     * Synchronous variant of `normalize`.
     *
     * @param options Normalize a 3D vector to unit length.
     *
     * @returns Normalize a 3D vector to unit length.
     */
    static normalizeSync(...args: unknown[]): Vector3Model {
        const options: Vector3NormalizeOptions =
            args.length === 1 && isVector3NormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3NormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.normalize', Vector3NormalizeRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Scale a 3D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static async scale(value: Vector3Model, factor: number): Promise<Vector3Model>;
    /**
     * Scale a 3D vector by a scalar.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static async scale(options: Vector3ScaleOptions): Promise<Vector3Model>;
    /**
     * Scale a 3D vector by a scalar.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static async scale(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3ScaleOptions =
            args.length === 1 && isVector3ScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], factor: args[1] } as Vector3ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).scale(options)).value;
    }

    /**
     * Scale a 3D vector by a scalar.
     *
     * Synchronous variant of `scale`.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static scaleSync(value: Vector3Model, factor: number): Vector3Model;
    /**
     * Scale a 3D vector by a scalar.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static scaleSync(options: Vector3ScaleOptions): Vector3Model;
    /**
     * Scale a 3D vector by a scalar.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Scale a 3D vector by a scalar.
     *
     * @returns Scale a 3D vector by a scalar.
     */
    static scaleSync(...args: unknown[]): Vector3Model {
        const options: Vector3ScaleOptions =
            args.length === 1 && isVector3ScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], factor: args[1] } as Vector3ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.scale', Vector3ScaleRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Subtract two 3D vectors.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Subtract two 3D vectors.
     */
    static async subtract(a: Vector3Model, b: Vector3Model): Promise<Vector3Model>;
    /**
     * Subtract two 3D vectors.
     *
     * @param options Subtract two 3D vectors.
     *
     * @returns Subtract two 3D vectors.
     */
    static async subtract(options: Vector3SubtractOptions): Promise<Vector3Model>;
    /**
     * Subtract two 3D vectors.
     *
     * @param options Subtract two 3D vectors.
     *
     * @returns Subtract two 3D vectors.
     */
    static async subtract(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3SubtractOptions =
            args.length === 1 && isVector3SubtractOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3SubtractOptions)
            : (() => {
                  throw new TypeError(`subtract: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).subtract(options)).value;
    }

    /**
     * Subtract two 3D vectors.
     *
     * Synchronous variant of `subtract`.
     *
     * @param a The first 3D vector.
     * @param b The second 3D vector.
     *
     * @returns Subtract two 3D vectors.
     */
    static subtractSync(a: Vector3Model, b: Vector3Model): Vector3Model;
    /**
     * Subtract two 3D vectors.
     *
     * Synchronous variant of `subtract`.
     *
     * @param options Subtract two 3D vectors.
     *
     * @returns Subtract two 3D vectors.
     */
    static subtractSync(options: Vector3SubtractOptions): Vector3Model;
    /**
     * Subtract two 3D vectors.
     *
     * Synchronous variant of `subtract`.
     *
     * @param options Subtract two 3D vectors.
     *
     * @returns Subtract two 3D vectors.
     */
    static subtractSync(...args: unknown[]): Vector3Model {
        const options: Vector3SubtractOptions =
            args.length === 1 && isVector3SubtractOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector3SubtractOptions)
            : (() => {
                  throw new TypeError(`subtract: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.subtract', Vector3SubtractRequestToJSON(options), Vector3ResultFromJSON)).value;
    }

    /**
     * Return the XY components of a 3D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static async xy(value: Vector3Model): Promise<Vector3Model>;
    /**
     * Return the XY components of a 3D vector.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static async xy(options: Vector3XyOptions): Promise<Vector3Model>;
    /**
     * Return the XY components of a 3D vector.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static async xy(...args: unknown[]): Promise<Vector3Model> {
        const options: Vector3XyOptions =
            args.length === 1 && isVector3XyOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3XyOptions)
            : (() => {
                  throw new TypeError(`xy: unsupported arguments`);
              })();
        return (await new Vector3API(this.configuration).xy(options)).value;
    }

    /**
     * Return the XY components of a 3D vector.
     *
     * Synchronous variant of `xy`.
     *
     * @param value The input vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static xySync(value: Vector3Model): Vector3Model;
    /**
     * Return the XY components of a 3D vector.
     *
     * Synchronous variant of `xy`.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static xySync(options: Vector3XyOptions): Vector3Model;
    /**
     * Return the XY components of a 3D vector.
     *
     * Synchronous variant of `xy`.
     *
     * @param options Return the XY components of a 3D vector.
     *
     * @returns Return the XY components of a 3D vector.
     */
    static xySync(...args: unknown[]): Vector3Model {
        const options: Vector3XyOptions =
            args.length === 1 && isVector3XyOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector3XyOptions)
            : (() => {
                  throw new TypeError(`xy: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector3.xy', Vector3XyRequestToJSON(options), Vector3ResultFromJSON)).value;
    }
}
