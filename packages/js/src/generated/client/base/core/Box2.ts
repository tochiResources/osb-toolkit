import type { Configuration } from '../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../progress';
import { Box2API } from '../../../api/core/Box2API';
import type { Box2 as Box2Model } from '../../../models/core/Box2';
import type { Vector2 } from '../../../models/core/Vector2';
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
    static center(value: Box2Model): Vector2;
    /**
     * Return the center point of a 2D bounding box.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static center(options: Box2CenterOptions): Vector2;
    /**
     * Return the center point of a 2D bounding box.
     *
     * @param options Return the center point of a 2D bounding box.
     *
     * @returns Return the center point of a 2D bounding box.
     */
    static center(...args: unknown[]): Vector2 {
        const options: Box2CenterOptions =
            args.length === 1 && isBox2CenterOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Box2CenterOptions)
            : (() => {
                  throw new TypeError(`center: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Box2API(this.configuration).center(options)).value;
    }

    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param point The point to test.
     * @param value The input box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static contains(point: Vector2, value: Box2Model): boolean;
    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static contains(options: Box2ContainsOptions): boolean;
    /**
     * Return whether a point lies inside or on a 2D bounding box.
     *
     * @param options Return whether a point lies inside or on a 2D bounding box.
     *
     * @returns Return whether a point lies inside or on a 2D bounding box.
     */
    static contains(...args: unknown[]): boolean {
        const options: Box2ContainsOptions =
            args.length === 1 && isBox2ContainsOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ point: args[0], value: args[1] } as Box2ContainsOptions)
            : (() => {
                  throw new TypeError(`contains: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Box2API(this.configuration).contains(options)).value;
    }

    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param center The box center.
     * @param size The box width and height.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static fromCenterSize(center: Vector2, size: Vector2): Box2Model;
    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static fromCenterSize(options: Box2FromCenterSizeOptions): Box2Model;
    /**
     * Build a 2D bounding box from its center and size.
     *
     * @param options Build a 2D bounding box from its center and size.
     *
     * @returns Build a 2D bounding box from its center and size.
     */
    static fromCenterSize(...args: unknown[]): Box2Model {
        const options: Box2FromCenterSizeOptions =
            args.length === 1 && isBox2FromCenterSizeOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ center: args[0], size: args[1] } as Box2FromCenterSizeOptions)
            : (() => {
                  throw new TypeError(`fromCenterSize: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Box2API(this.configuration).fromCenterSize(options)).value;
    }

    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param value The input box.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static size(value: Box2Model): Vector2;
    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static size(options: Box2SizeOptions): Vector2;
    /**
     * Return the width and height of a 2D bounding box as a vector.
     *
     * @param options Return the width and height of a 2D bounding box as a vector.
     *
     * @returns Return the width and height of a 2D bounding box as a vector.
     */
    static size(...args: unknown[]): Vector2 {
        const options: Box2SizeOptions =
            args.length === 1 && isBox2SizeOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ value: args[0] } as Box2SizeOptions)
            : (() => {
                  throw new TypeError(`size: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new Box2API(this.configuration).size(options)).value;
    }
}
