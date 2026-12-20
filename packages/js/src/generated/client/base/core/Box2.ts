import type { Configuration } from '../../../runtime';
import { Box2API } from '../../../api/core/Box2API';
import { syncBridgeCall } from '../../../bridge';
import type { Box2 as Box2Model } from '../../../models/core/Box2';
import type { Vector2 } from '../../../models/core/Vector2';
import { BoolResultFromJSON } from '../../../models/api/core/BoolResult';
import { Box2CenterRequestToJSON } from '../../../models/api/core/Box2CenterRequest';
import { Box2ContainsRequestToJSON } from '../../../models/api/core/Box2ContainsRequest';
import { Box2FromCenterSizeRequestToJSON } from '../../../models/api/core/Box2FromCenterSizeRequest';
import { Box2ResultFromJSON } from '../../../models/api/core/Box2Result';
import { Box2SizeRequestToJSON } from '../../../models/api/core/Box2SizeRequest';
import { Vector2ResultFromJSON } from '../../../models/api/core/Vector2Result';
import type { Box2CenterOptions, Box2ContainsOptions, Box2FromCenterSizeOptions, Box2SizeOptions } from '../../options';
import { isBox2CenterOptions, isBox2ContainsOptions, isBox2FromCenterSizeOptions, isBox2SizeOptions } from '../../options';

/**
 * The stateless osbClient `Box2` base client.
 */
export abstract class Box2 {
    /** The stateless native bridge configuration resolved by the `Box2` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Box2` must be bound to a stateless native bridge.');
    }

    /** The generated `Box2` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Box2` must be bound to a stateless native bridge.');
    }

    /**
     * Return the center point of a 2D bounding box.
     *
     * @param value The input box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static async center(value: Box2Model): Promise<Vector2>;
    /**
     * Return the center point of a 2D bounding box.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static async center(options: Box2CenterOptions): Promise<Vector2>;
    /**
     * Return the center point of a 2D bounding box.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static async center(...args: unknown[]): Promise<Vector2> {
        const options: Box2CenterOptions =
            args.length === 1 && isBox2CenterOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Box2CenterOptions)
            : (() => {
                  throw new TypeError(`center: unsupported arguments`);
              })();
        return (await new Box2API(this.configuration).center(options)).value;
    }

    /**
     * Return the center point of a 2D bounding box.
     *
     * Synchronous variant of `center`.
     *
     * @param value The input box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static centerSync(value: Box2Model): Vector2;
    /**
     * Return the center point of a 2D bounding box.
     *
     * Synchronous variant of `center`.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static centerSync(options: Box2CenterOptions): Vector2;
    /**
     * Return the center point of a 2D bounding box.
     *
     * Synchronous variant of `center`.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static centerSync(...args: unknown[]): Vector2 {
        const options: Box2CenterOptions =
            args.length === 1 && isBox2CenterOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Box2CenterOptions)
            : (() => {
                  throw new TypeError(`center: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Box2.center', Box2CenterRequestToJSON(options), Vector2ResultFromJSON)).value;
    }

    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param point The point to test.
     * @param value The input box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static async contains(point: Vector2, value: Box2Model): Promise<boolean>;
    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static async contains(options: Box2ContainsOptions): Promise<boolean>;
    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static async contains(...args: unknown[]): Promise<boolean> {
        const options: Box2ContainsOptions =
            args.length === 1 && isBox2ContainsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ point: args[0], value: args[1] } as Box2ContainsOptions)
            : (() => {
                  throw new TypeError(`contains: unsupported arguments`);
              })();
        return (await new Box2API(this.configuration).contains(options)).value;
    }

    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * Synchronous variant of `contains`.
     *
     * @param point The point to test.
     * @param value The input box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static containsSync(point: Vector2, value: Box2Model): boolean;
    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * Synchronous variant of `contains`.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static containsSync(options: Box2ContainsOptions): boolean;
    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * Synchronous variant of `contains`.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static containsSync(...args: unknown[]): boolean {
        const options: Box2ContainsOptions =
            args.length === 1 && isBox2ContainsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ point: args[0], value: args[1] } as Box2ContainsOptions)
            : (() => {
                  throw new TypeError(`contains: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Box2.contains', Box2ContainsRequestToJSON(options), BoolResultFromJSON)).value;
    }

    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param center The box center.
     * @param size The box width and height.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static async fromCenterSize(center: Vector2, size: Vector2): Promise<Box2Model>;
    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static async fromCenterSize(options: Box2FromCenterSizeOptions): Promise<Box2Model>;
    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static async fromCenterSize(...args: unknown[]): Promise<Box2Model> {
        const options: Box2FromCenterSizeOptions =
            args.length === 1 && isBox2FromCenterSizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ center: args[0], size: args[1] } as Box2FromCenterSizeOptions)
            : (() => {
                  throw new TypeError(`fromCenterSize: unsupported arguments`);
              })();
        return (await new Box2API(this.configuration).fromCenterSize(options)).value;
    }

    /**
     * Build a 2D bounding box from its center and size.
     *
     * Synchronous variant of `fromCenterSize`.
     *
     * @param center The box center.
     * @param size The box width and height.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static fromCenterSizeSync(center: Vector2, size: Vector2): Box2Model;
    /**
     * Build a 2D bounding box from its center and size.
     *
     * Synchronous variant of `fromCenterSize`.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static fromCenterSizeSync(options: Box2FromCenterSizeOptions): Box2Model;
    /**
     * Build a 2D bounding box from its center and size.
     *
     * Synchronous variant of `fromCenterSize`.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static fromCenterSizeSync(...args: unknown[]): Box2Model {
        const options: Box2FromCenterSizeOptions =
            args.length === 1 && isBox2FromCenterSizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ center: args[0], size: args[1] } as Box2FromCenterSizeOptions)
            : (() => {
                  throw new TypeError(`fromCenterSize: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Box2.fromCenterSize', Box2FromCenterSizeRequestToJSON(options), Box2ResultFromJSON)).value;
    }

    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param value The input box.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static async size(value: Box2Model): Promise<Vector2>;
    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static async size(options: Box2SizeOptions): Promise<Vector2>;
    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static async size(...args: unknown[]): Promise<Vector2> {
        const options: Box2SizeOptions =
            args.length === 1 && isBox2SizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Box2SizeOptions)
            : (() => {
                  throw new TypeError(`size: unsupported arguments`);
              })();
        return (await new Box2API(this.configuration).size(options)).value;
    }

    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * Synchronous variant of `size`.
     *
     * @param value The input box.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static sizeSync(value: Box2Model): Vector2;
    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * Synchronous variant of `size`.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static sizeSync(options: Box2SizeOptions): Vector2;
    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * Synchronous variant of `size`.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static sizeSync(...args: unknown[]): Vector2 {
        const options: Box2SizeOptions =
            args.length === 1 && isBox2SizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Box2SizeOptions)
            : (() => {
                  throw new TypeError(`size: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Box2.size', Box2SizeRequestToJSON(options), Vector2ResultFromJSON)).value;
    }
}
