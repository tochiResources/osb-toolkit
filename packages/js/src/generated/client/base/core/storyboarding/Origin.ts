import type { Configuration } from '../../../../runtime';
import { withProgress, type ProgressCallback } from '../../../../../progress';
import { OriginAPI } from '../../../../api/storyboarding/OriginAPI';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Vector3 } from '../../../../models/core/Vector3';
import type { HelperOptions, OriginGetOriginVectorOptions, OriginInScreenBoundsOptions, OriginResolveAnchor3dOptions, OriginResolveAnchorOptions } from '../../../options';
import { isHelperOptions, isOriginGetOriginVectorOptions, isOriginInScreenBoundsOptions, isOriginResolveAnchor3dOptions, isOriginResolveAnchorOptions } from '../../../options';

/**
 * The stateless osbClient `Origin` base client.
 */
export abstract class Origin {
    /** The stateless native bridge configuration resolved by the `Origin` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Origin` must be bound to a stateless native bridge.');
    }

    /** The generated `Origin` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Origin` must be bound to a stateless native bridge.');
    }

    /**
     * Dispatch a raw origin helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static call(name: string): unknown;
    /**
     * Dispatch a raw origin helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static call(name: string, input: unknown): unknown;
    /**
     * Dispatch a raw origin helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static call(options: HelperOptions): unknown;
    /**
     * Dispatch a raw origin helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static call(...args: unknown[]): unknown {
        const options: HelperOptions =
            args.length === 1 && isHelperOptions(args[0])
            ? args[0]
            : args.length === 1
            ? ({ name: args[0] } as HelperOptions)
            : args.length === 2
            ? ({ name: args[0], input: args[1] } as HelperOptions)
            : (() => {
                  throw new TypeError(`call: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new OriginAPI(this.configuration).call(options)).value;
    }

    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param origin The anchor origin.
     * @param width The image width.
     * @param height The image height.
     *
     * @returns The anchor offset vector for the origin
     */
    static getOriginVector(origin: OsbOrigin, width: number, height: number): Vector2;
    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param options Return an anchor origin's offset vector for an image size.
     *
     * @returns The anchor offset vector for the origin
     */
    static getOriginVector(options: OriginGetOriginVectorOptions): Vector2;
    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param options Return an anchor origin's offset vector for an image size.
     *
     * @returns The anchor offset vector for the origin
     */
    static getOriginVector(...args: unknown[]): Vector2 {
        const options: OriginGetOriginVectorOptions =
            args.length === 1 && isOriginGetOriginVectorOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ origin: args[0], width: args[1], height: args[2] } as OriginGetOriginVectorOptions)
            : (() => {
                  throw new TypeError(`getOriginVector: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new OriginAPI(this.configuration).getOriginVector(options)).value;
    }

    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param position The sprite centre.
     * @param size The sprite size.
     * @param rotation The rotation in radians.
     * @param origin The resolved origin offset.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    static inScreenBounds(position: Vector2, size: Vector2, rotation: number, origin: Vector2): boolean;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param options Check whether a rotated sprite's bounds intersect the screen.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    static inScreenBounds(options: OriginInScreenBoundsOptions): boolean;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param options Check whether a rotated sprite's bounds intersect the screen.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    static inScreenBounds(...args: unknown[]): boolean {
        const options: OriginInScreenBoundsOptions =
            args.length === 1 && isOriginInScreenBoundsOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ position: args[0], size: args[1], rotation: args[2], origin: args[3] } as OriginInScreenBoundsOptions)
            : (() => {
                  throw new TypeError(`inScreenBounds: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new OriginAPI(this.configuration).inScreenBounds(options)).value;
    }

    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param origin The anchor origin.
     * @param anchor The anchor offset in texture pixels.
     * @param width The image width.
     * @param height The image height.
     *
     * @returns The resolved 2D anchor point
     */
    static resolveAnchor(origin: OsbOrigin, anchor: Vector2, width: number, height: number): Vector2;
    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 2D anchor point relative to an image size and origin.
     *
     * @returns The resolved 2D anchor point
     */
    static resolveAnchor(options: OriginResolveAnchorOptions): Vector2;
    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 2D anchor point relative to an image size and origin.
     *
     * @returns The resolved 2D anchor point
     */
    static resolveAnchor(...args: unknown[]): Vector2 {
        const options: OriginResolveAnchorOptions =
            args.length === 1 && isOriginResolveAnchorOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ origin: args[0], anchor: args[1], width: args[2], height: args[3] } as OriginResolveAnchorOptions)
            : (() => {
                  throw new TypeError(`resolveAnchor: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new OriginAPI(this.configuration).resolveAnchor(options)).value;
    }

    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param origin The anchor origin.
     * @param anchor The anchor offset in texture pixels.
     * @param width The image width.
     * @param height The image height.
     *
     * @returns The resolved 3D anchor point
     */
    static resolveAnchor3d(origin: OsbOrigin, anchor: Vector3, width: number, height: number): Vector3;
    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 3D anchor point relative to an image size and origin.
     *
     * @returns The resolved 3D anchor point
     */
    static resolveAnchor3d(options: OriginResolveAnchor3dOptions): Vector3;
    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 3D anchor point relative to an image size and origin.
     *
     * @returns The resolved 3D anchor point
     */
    static resolveAnchor3d(...args: unknown[]): Vector3 {
        const options: OriginResolveAnchor3dOptions =
            args.length === 1 && isOriginResolveAnchor3dOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ origin: args[0], anchor: args[1], width: args[2], height: args[3] } as OriginResolveAnchor3dOptions)
            : (() => {
                  throw new TypeError(`resolveAnchor3d: unsupported arguments`);
              })();
        return withProgress((options as { onProgress?: ProgressCallback } | undefined)?.onProgress, () => new OriginAPI(this.configuration).resolveAnchor3d(options)).value;
    }
}
