import type { Configuration } from '../../../runtime';
import { Vector2API } from '../../../api/core/Vector2API';
import { syncBridgeCall } from '../../../bridge';
import type { Vector2 as Vector2Model } from '../../../models/core/Vector2';
import { Vector2AddRequestToJSON } from '../../../models/api/core/Vector2AddRequest';
import { Vector2DistanceRequestToJSON } from '../../../models/api/core/Vector2DistanceRequest';
import { Vector2DotRequestToJSON } from '../../../models/api/core/Vector2DotRequest';
import { Vector2LengthRequestToJSON } from '../../../models/api/core/Vector2LengthRequest';
import { Vector2LengthSquaredRequestToJSON } from '../../../models/api/core/Vector2LengthSquaredRequest';
import { Vector2LerpRequestToJSON } from '../../../models/api/core/Vector2LerpRequest';
import { Vector2MaxRequestToJSON } from '../../../models/api/core/Vector2MaxRequest';
import { Vector2MinRequestToJSON } from '../../../models/api/core/Vector2MinRequest';
import { Vector2MultiplyRequestToJSON } from '../../../models/api/core/Vector2MultiplyRequest';
import { Vector2NegateRequestToJSON } from '../../../models/api/core/Vector2NegateRequest';
import { Vector2NormalizeRequestToJSON } from '../../../models/api/core/Vector2NormalizeRequest';
import { Vector2PerpendicularRequestToJSON } from '../../../models/api/core/Vector2PerpendicularRequest';
import { Vector2ReflectRequestToJSON } from '../../../models/api/core/Vector2ReflectRequest';
import { Vector2ResultFromJSON } from '../../../models/api/core/Vector2Result';
import { Vector2ScaleRequestToJSON } from '../../../models/api/core/Vector2ScaleRequest';
import { Vector2SubtractRequestToJSON } from '../../../models/api/core/Vector2SubtractRequest';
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
    static async add(a: Vector2Model, b: Vector2Model): Promise<Vector2Model>;
    /**
     * Add two 2D vectors.
     *
     * @param options Add two 2D vectors.
     *
     * @returns Add two 2D vectors.
     */
    static async add(options: Vector2AddOptions): Promise<Vector2Model>;
    /**
     * Add two 2D vectors.
     *
     * @param options Add two 2D vectors.
     *
     * @returns Add two 2D vectors.
     */
    static async add(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2AddOptions =
            args.length === 1 && isVector2AddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2AddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).add(options)).value;
    }

    /**
     * Add two 2D vectors.
     *
     * Synchronous variant of `add`.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Add two 2D vectors.
     */
    static addSync(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Add two 2D vectors.
     *
     * Synchronous variant of `add`.
     *
     * @param options Add two 2D vectors.
     *
     * @returns Add two 2D vectors.
     */
    static addSync(options: Vector2AddOptions): Vector2Model;
    /**
     * Add two 2D vectors.
     *
     * Synchronous variant of `add`.
     *
     * @param options Add two 2D vectors.
     *
     * @returns Add two 2D vectors.
     */
    static addSync(...args: unknown[]): Vector2Model {
        const options: Vector2AddOptions =
            args.length === 1 && isVector2AddOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2AddOptions)
            : (() => {
                  throw new TypeError(`add: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.add', Vector2AddRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Return the distance between two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static async distance(a: Vector2Model, b: Vector2Model): Promise<Vector2Model>;
    /**
     * Return the distance between two 2D vectors.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static async distance(options: Vector2DistanceOptions): Promise<Vector2Model>;
    /**
     * Return the distance between two 2D vectors.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static async distance(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2DistanceOptions =
            args.length === 1 && isVector2DistanceOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2DistanceOptions)
            : (() => {
                  throw new TypeError(`distance: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).distance(options)).value;
    }

    /**
     * Return the distance between two 2D vectors.
     *
     * Synchronous variant of `distance`.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static distanceSync(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Return the distance between two 2D vectors.
     *
     * Synchronous variant of `distance`.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static distanceSync(options: Vector2DistanceOptions): Vector2Model;
    /**
     * Return the distance between two 2D vectors.
     *
     * Synchronous variant of `distance`.
     *
     * @param options Return the distance between two 2D vectors.
     *
     * @returns Return the distance between two 2D vectors.
     */
    static distanceSync(...args: unknown[]): Vector2Model {
        const options: Vector2DistanceOptions =
            args.length === 1 && isVector2DistanceOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2DistanceOptions)
            : (() => {
                  throw new TypeError(`distance: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.distance', Vector2DistanceRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static async dot(a: Vector2Model, b: Vector2Model): Promise<Vector2Model>;
    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static async dot(options: Vector2DotOptions): Promise<Vector2Model>;
    /**
     * Compute the dot product of two 2D vectors.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static async dot(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2DotOptions =
            args.length === 1 && isVector2DotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2DotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).dot(options)).value;
    }

    /**
     * Compute the dot product of two 2D vectors.
     *
     * Synchronous variant of `dot`.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static dotSync(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Compute the dot product of two 2D vectors.
     *
     * Synchronous variant of `dot`.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static dotSync(options: Vector2DotOptions): Vector2Model;
    /**
     * Compute the dot product of two 2D vectors.
     *
     * Synchronous variant of `dot`.
     *
     * @param options Compute the dot product of two 2D vectors.
     *
     * @returns Compute the dot product of two 2D vectors.
     */
    static dotSync(...args: unknown[]): Vector2Model {
        const options: Vector2DotOptions =
            args.length === 1 && isVector2DotOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2DotOptions)
            : (() => {
                  throw new TypeError(`dot: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.dot', Vector2DotRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Return the length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static async length(value: Vector2Model): Promise<Vector2Model>;
    /**
     * Return the length of a 2D vector.
     *
     * @param options Return the length of a 2D vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static async length(options: Vector2LengthOptions): Promise<Vector2Model>;
    /**
     * Return the length of a 2D vector.
     *
     * @param options Return the length of a 2D vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static async length(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2LengthOptions =
            args.length === 1 && isVector2LengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2LengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).length(options)).value;
    }

    /**
     * Return the length of a 2D vector.
     *
     * Synchronous variant of `length`.
     *
     * @param value The input vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static lengthSync(value: Vector2Model): Vector2Model;
    /**
     * Return the length of a 2D vector.
     *
     * Synchronous variant of `length`.
     *
     * @param options Return the length of a 2D vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static lengthSync(options: Vector2LengthOptions): Vector2Model;
    /**
     * Return the length of a 2D vector.
     *
     * Synchronous variant of `length`.
     *
     * @param options Return the length of a 2D vector.
     *
     * @returns Return the length of a 2D vector.
     */
    static lengthSync(...args: unknown[]): Vector2Model {
        const options: Vector2LengthOptions =
            args.length === 1 && isVector2LengthOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2LengthOptions)
            : (() => {
                  throw new TypeError(`length: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.length', Vector2LengthRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Return the squared length of a 2D vector.
     *
     * @param value The input vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static async lengthSquared(value: Vector2Model): Promise<Vector2Model>;
    /**
     * Return the squared length of a 2D vector.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static async lengthSquared(options: Vector2LengthSquaredOptions): Promise<Vector2Model>;
    /**
     * Return the squared length of a 2D vector.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static async lengthSquared(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2LengthSquaredOptions =
            args.length === 1 && isVector2LengthSquaredOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2LengthSquaredOptions)
            : (() => {
                  throw new TypeError(`lengthSquared: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).lengthSquared(options)).value;
    }

    /**
     * Return the squared length of a 2D vector.
     *
     * Synchronous variant of `lengthSquared`.
     *
     * @param value The input vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static lengthSquaredSync(value: Vector2Model): Vector2Model;
    /**
     * Return the squared length of a 2D vector.
     *
     * Synchronous variant of `lengthSquared`.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static lengthSquaredSync(options: Vector2LengthSquaredOptions): Vector2Model;
    /**
     * Return the squared length of a 2D vector.
     *
     * Synchronous variant of `lengthSquared`.
     *
     * @param options Return the squared length of a 2D vector.
     *
     * @returns Return the squared length of a 2D vector.
     */
    static lengthSquaredSync(...args: unknown[]): Vector2Model {
        const options: Vector2LengthSquaredOptions =
            args.length === 1 && isVector2LengthSquaredOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2LengthSquaredOptions)
            : (() => {
                  throw new TypeError(`lengthSquared: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.lengthSquared', Vector2LengthSquaredRequestToJSON(options), Vector2ResultFromJSON)).value;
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
    static async lerp(a: Vector2Model, b: Vector2Model, t: number): Promise<Vector2Model>;
    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static async lerp(options: Vector2LerpOptions): Promise<Vector2Model>;
    /**
     * Linearly interpolate between two 2D vectors.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static async lerp(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2LerpOptions =
            args.length === 1 && isVector2LerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as Vector2LerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).lerp(options)).value;
    }

    /**
     * Linearly interpolate between two 2D vectors.
     *
     * Synchronous variant of `lerp`.
     *
     * @param a The vector at `t = 0`.
     * @param b The vector at `t = 1`.
     * @param t The interpolation factor.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static lerpSync(a: Vector2Model, b: Vector2Model, t: number): Vector2Model;
    /**
     * Linearly interpolate between two 2D vectors.
     *
     * Synchronous variant of `lerp`.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static lerpSync(options: Vector2LerpOptions): Vector2Model;
    /**
     * Linearly interpolate between two 2D vectors.
     *
     * Synchronous variant of `lerp`.
     *
     * @param options Linearly interpolate between two 2D vectors.
     *
     * @returns Linearly interpolate between two 2D vectors.
     */
    static lerpSync(...args: unknown[]): Vector2Model {
        const options: Vector2LerpOptions =
            args.length === 1 && isVector2LerpOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ a: args[0], b: args[1], t: args[2] } as Vector2LerpOptions)
            : (() => {
                  throw new TypeError(`lerp: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.lerp', Vector2LerpRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static async max(a: Vector2Model, b: Vector2Model): Promise<Vector2Model>;
    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static async max(options: Vector2MaxOptions): Promise<Vector2Model>;
    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static async max(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2MaxOptions =
            args.length === 1 && isVector2MaxOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2MaxOptions)
            : (() => {
                  throw new TypeError(`max: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).max(options)).value;
    }

    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * Synchronous variant of `max`.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static maxSync(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * Synchronous variant of `max`.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static maxSync(options: Vector2MaxOptions): Vector2Model;
    /**
     * Return the component-wise maximum of two 2D vectors.
     *
     * Synchronous variant of `max`.
     *
     * @param options Return the component-wise maximum of two 2D vectors.
     *
     * @returns Return the component-wise maximum of two 2D vectors.
     */
    static maxSync(...args: unknown[]): Vector2Model {
        const options: Vector2MaxOptions =
            args.length === 1 && isVector2MaxOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2MaxOptions)
            : (() => {
                  throw new TypeError(`max: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.max', Vector2MaxRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static async min(a: Vector2Model, b: Vector2Model): Promise<Vector2Model>;
    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static async min(options: Vector2MinOptions): Promise<Vector2Model>;
    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static async min(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2MinOptions =
            args.length === 1 && isVector2MinOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2MinOptions)
            : (() => {
                  throw new TypeError(`min: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).min(options)).value;
    }

    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * Synchronous variant of `min`.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static minSync(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * Synchronous variant of `min`.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static minSync(options: Vector2MinOptions): Vector2Model;
    /**
     * Return the component-wise minimum of two 2D vectors.
     *
     * Synchronous variant of `min`.
     *
     * @param options Return the component-wise minimum of two 2D vectors.
     *
     * @returns Return the component-wise minimum of two 2D vectors.
     */
    static minSync(...args: unknown[]): Vector2Model {
        const options: Vector2MinOptions =
            args.length === 1 && isVector2MinOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2MinOptions)
            : (() => {
                  throw new TypeError(`min: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.min', Vector2MinRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static async multiply(a: Vector2Model, b: Vector2Model): Promise<Vector2Model>;
    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static async multiply(options: Vector2MultiplyOptions): Promise<Vector2Model>;
    /**
     * Multiply two 2D vectors component-wise.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static async multiply(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2MultiplyOptions =
            args.length === 1 && isVector2MultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2MultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).multiply(options)).value;
    }

    /**
     * Multiply two 2D vectors component-wise.
     *
     * Synchronous variant of `multiply`.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static multiplySync(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Multiply two 2D vectors component-wise.
     *
     * Synchronous variant of `multiply`.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static multiplySync(options: Vector2MultiplyOptions): Vector2Model;
    /**
     * Multiply two 2D vectors component-wise.
     *
     * Synchronous variant of `multiply`.
     *
     * @param options Multiply two 2D vectors component-wise.
     *
     * @returns Multiply two 2D vectors component-wise.
     */
    static multiplySync(...args: unknown[]): Vector2Model {
        const options: Vector2MultiplyOptions =
            args.length === 1 && isVector2MultiplyOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2MultiplyOptions)
            : (() => {
                  throw new TypeError(`multiply: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.multiply', Vector2MultiplyRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Negate a 2D vector.
     *
     * @param value The vector to negate.
     *
     * @returns Negate a 2D vector.
     */
    static async negate(value: Vector2Model): Promise<Vector2Model>;
    /**
     * Negate a 2D vector.
     *
     * @param options Negate a 2D vector.
     *
     * @returns Negate a 2D vector.
     */
    static async negate(options: Vector2NegateOptions): Promise<Vector2Model>;
    /**
     * Negate a 2D vector.
     *
     * @param options Negate a 2D vector.
     *
     * @returns Negate a 2D vector.
     */
    static async negate(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2NegateOptions =
            args.length === 1 && isVector2NegateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2NegateOptions)
            : (() => {
                  throw new TypeError(`negate: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).negate(options)).value;
    }

    /**
     * Negate a 2D vector.
     *
     * Synchronous variant of `negate`.
     *
     * @param value The vector to negate.
     *
     * @returns Negate a 2D vector.
     */
    static negateSync(value: Vector2Model): Vector2Model;
    /**
     * Negate a 2D vector.
     *
     * Synchronous variant of `negate`.
     *
     * @param options Negate a 2D vector.
     *
     * @returns Negate a 2D vector.
     */
    static negateSync(options: Vector2NegateOptions): Vector2Model;
    /**
     * Negate a 2D vector.
     *
     * Synchronous variant of `negate`.
     *
     * @param options Negate a 2D vector.
     *
     * @returns Negate a 2D vector.
     */
    static negateSync(...args: unknown[]): Vector2Model {
        const options: Vector2NegateOptions =
            args.length === 1 && isVector2NegateOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2NegateOptions)
            : (() => {
                  throw new TypeError(`negate: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.negate', Vector2NegateRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Normalize a 2D vector to unit length.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static async normalize(value: Vector2Model): Promise<Vector2Model>;
    /**
     * Normalize a 2D vector to unit length.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static async normalize(options: Vector2NormalizeOptions): Promise<Vector2Model>;
    /**
     * Normalize a 2D vector to unit length.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static async normalize(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2NormalizeOptions =
            args.length === 1 && isVector2NormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2NormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).normalize(options)).value;
    }

    /**
     * Normalize a 2D vector to unit length.
     *
     * Synchronous variant of `normalize`.
     *
     * @param value The vector to normalize.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static normalizeSync(value: Vector2Model): Vector2Model;
    /**
     * Normalize a 2D vector to unit length.
     *
     * Synchronous variant of `normalize`.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static normalizeSync(options: Vector2NormalizeOptions): Vector2Model;
    /**
     * Normalize a 2D vector to unit length.
     *
     * Synchronous variant of `normalize`.
     *
     * @param options Normalize a 2D vector to unit length.
     *
     * @returns Normalize a 2D vector to unit length.
     */
    static normalizeSync(...args: unknown[]): Vector2Model {
        const options: Vector2NormalizeOptions =
            args.length === 1 && isVector2NormalizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2NormalizeOptions)
            : (() => {
                  throw new TypeError(`normalize: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.normalize', Vector2NormalizeRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param value The input vector.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static async perpendicular(value: Vector2Model): Promise<Vector2Model>;
    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static async perpendicular(options: Vector2PerpendicularOptions): Promise<Vector2Model>;
    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static async perpendicular(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2PerpendicularOptions =
            args.length === 1 && isVector2PerpendicularOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2PerpendicularOptions)
            : (() => {
                  throw new TypeError(`perpendicular: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).perpendicular(options)).value;
    }

    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * Synchronous variant of `perpendicular`.
     *
     * @param value The input vector.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static perpendicularSync(value: Vector2Model): Vector2Model;
    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * Synchronous variant of `perpendicular`.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static perpendicularSync(options: Vector2PerpendicularOptions): Vector2Model;
    /**
     * Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * Synchronous variant of `perpendicular`.
     *
     * @param options Return a 2D vector rotated 90 degrees counter-clockwise.
     *
     * @returns Return a 2D vector rotated 90 degrees counter-clockwise.
     */
    static perpendicularSync(...args: unknown[]): Vector2Model {
        const options: Vector2PerpendicularOptions =
            args.length === 1 && isVector2PerpendicularOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Vector2PerpendicularOptions)
            : (() => {
                  throw new TypeError(`perpendicular: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.perpendicular', Vector2PerpendicularRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Reflect a 2D vector about a normal.
     *
     * @param vector The vector to reflect.
     * @param normal The reflection normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static async reflect(vector: Vector2Model, normal: Vector2Model): Promise<Vector2Model>;
    /**
     * Reflect a 2D vector about a normal.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static async reflect(options: Vector2ReflectOptions): Promise<Vector2Model>;
    /**
     * Reflect a 2D vector about a normal.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static async reflect(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2ReflectOptions =
            args.length === 1 && isVector2ReflectOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ vector: args[0], normal: args[1] } as Vector2ReflectOptions)
            : (() => {
                  throw new TypeError(`reflect: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).reflect(options)).value;
    }

    /**
     * Reflect a 2D vector about a normal.
     *
     * Synchronous variant of `reflect`.
     *
     * @param vector The vector to reflect.
     * @param normal The reflection normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static reflectSync(vector: Vector2Model, normal: Vector2Model): Vector2Model;
    /**
     * Reflect a 2D vector about a normal.
     *
     * Synchronous variant of `reflect`.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static reflectSync(options: Vector2ReflectOptions): Vector2Model;
    /**
     * Reflect a 2D vector about a normal.
     *
     * Synchronous variant of `reflect`.
     *
     * @param options Reflect a 2D vector about a normal.
     *
     * @returns Reflect a 2D vector about a normal.
     */
    static reflectSync(...args: unknown[]): Vector2Model {
        const options: Vector2ReflectOptions =
            args.length === 1 && isVector2ReflectOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ vector: args[0], normal: args[1] } as Vector2ReflectOptions)
            : (() => {
                  throw new TypeError(`reflect: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.reflect', Vector2ReflectRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Scale a 2D vector by a scalar.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static async scale(value: Vector2Model, factor: number): Promise<Vector2Model>;
    /**
     * Scale a 2D vector by a scalar.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static async scale(options: Vector2ScaleOptions): Promise<Vector2Model>;
    /**
     * Scale a 2D vector by a scalar.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static async scale(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2ScaleOptions =
            args.length === 1 && isVector2ScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], factor: args[1] } as Vector2ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).scale(options)).value;
    }

    /**
     * Scale a 2D vector by a scalar.
     *
     * Synchronous variant of `scale`.
     *
     * @param value The vector to scale.
     * @param factor The scale factor.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static scaleSync(value: Vector2Model, factor: number): Vector2Model;
    /**
     * Scale a 2D vector by a scalar.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static scaleSync(options: Vector2ScaleOptions): Vector2Model;
    /**
     * Scale a 2D vector by a scalar.
     *
     * Synchronous variant of `scale`.
     *
     * @param options Scale a 2D vector by a scalar.
     *
     * @returns Scale a 2D vector by a scalar.
     */
    static scaleSync(...args: unknown[]): Vector2Model {
        const options: Vector2ScaleOptions =
            args.length === 1 && isVector2ScaleOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ value: args[0], factor: args[1] } as Vector2ScaleOptions)
            : (() => {
                  throw new TypeError(`scale: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.scale', Vector2ScaleRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Subtract two 2D vectors.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Subtract two 2D vectors.
     */
    static async subtract(a: Vector2Model, b: Vector2Model): Promise<Vector2Model>;
    /**
     * Subtract two 2D vectors.
     *
     * @param options Subtract two 2D vectors.
     *
     * @returns Subtract two 2D vectors.
     */
    static async subtract(options: Vector2SubtractOptions): Promise<Vector2Model>;
    /**
     * Subtract two 2D vectors.
     *
     * @param options Subtract two 2D vectors.
     *
     * @returns Subtract two 2D vectors.
     */
    static async subtract(...args: unknown[]): Promise<Vector2Model> {
        const options: Vector2SubtractOptions =
            args.length === 1 && isVector2SubtractOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2SubtractOptions)
            : (() => {
                  throw new TypeError(`subtract: unsupported arguments`);
              })();
        return (await new Vector2API(this.configuration).subtract(options)).value;
    }

    /**
     * Subtract two 2D vectors.
     *
     * Synchronous variant of `subtract`.
     *
     * @param a The first 2D vector.
     * @param b The second 2D vector.
     *
     * @returns Subtract two 2D vectors.
     */
    static subtractSync(a: Vector2Model, b: Vector2Model): Vector2Model;
    /**
     * Subtract two 2D vectors.
     *
     * Synchronous variant of `subtract`.
     *
     * @param options Subtract two 2D vectors.
     *
     * @returns Subtract two 2D vectors.
     */
    static subtractSync(options: Vector2SubtractOptions): Vector2Model;
    /**
     * Subtract two 2D vectors.
     *
     * Synchronous variant of `subtract`.
     *
     * @param options Subtract two 2D vectors.
     *
     * @returns Subtract two 2D vectors.
     */
    static subtractSync(...args: unknown[]): Vector2Model {
        const options: Vector2SubtractOptions =
            args.length === 1 && isVector2SubtractOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ a: args[0], b: args[1] } as Vector2SubtractOptions)
            : (() => {
                  throw new TypeError(`subtract: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Vector2.subtract', Vector2SubtractRequestToJSON(options), Vector2ResultFromJSON)).value;
    }
}
