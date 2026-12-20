import type { Configuration } from '../../../../runtime';
import { OriginAPI } from '../../../../api/storyboarding/OriginAPI';
import { syncBridgeCall } from '../../../../bridge';
import type { OsbOrigin } from '../../../../models/core/OsbOrigin';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { Vector3 } from '../../../../models/core/Vector3';
import { BoolResultFromJSON } from '../../../../models/api/core/BoolResult';
import { HelperRequestToJSON } from '../../../../models/api/core/HelperRequest';
import { HelperResultFromJSON } from '../../../../models/api/core/HelperResult';
import { OriginGetOriginVectorRequestToJSON } from '../../../../models/api/storyboarding/OriginGetOriginVectorRequest';
import { OriginInScreenBoundsRequestToJSON } from '../../../../models/api/storyboarding/OriginInScreenBoundsRequest';
import { OriginResolveAnchor3dRequestToJSON } from '../../../../models/api/storyboarding/OriginResolveAnchor3dRequest';
import { OriginResolveAnchorRequestToJSON } from '../../../../models/api/storyboarding/OriginResolveAnchorRequest';
import { Vector2ResultFromJSON } from '../../../../models/api/core/Vector2Result';
import { Vector3ResultFromJSON } from '../../../../models/api/core/Vector3Result';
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
    static async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw origin helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw origin helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw origin helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static async call(...args: unknown[]): Promise<unknown> {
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
        return (await new OriginAPI(this.configuration).call(options)).value;
    }

    /**
     * Dispatch a raw origin helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static callSync(name: string): unknown;
    /**
     * Dispatch a raw origin helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static callSync(name: string, input: unknown): unknown;
    /**
     * Dispatch a raw origin helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static callSync(options: HelperOptions): unknown;
    /**
     * Dispatch a raw origin helper by name.
     *
     * Synchronous variant of `call`.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    static callSync(...args: unknown[]): unknown {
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
        return (syncBridgeCall(this.configuration, 'Origin.call', HelperRequestToJSON(options), HelperResultFromJSON)).value;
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
    static async getOriginVector(origin: OsbOrigin, width: number, height: number): Promise<Vector2>;
    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param options Return an anchor origin's offset vector for an image size.
     *
     * @returns The anchor offset vector for the origin
     */
    static async getOriginVector(options: OriginGetOriginVectorOptions): Promise<Vector2>;
    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param options Return an anchor origin's offset vector for an image size.
     *
     * @returns The anchor offset vector for the origin
     */
    static async getOriginVector(...args: unknown[]): Promise<Vector2> {
        const options: OriginGetOriginVectorOptions =
            args.length === 1 && isOriginGetOriginVectorOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ origin: args[0], width: args[1], height: args[2] } as OriginGetOriginVectorOptions)
            : (() => {
                  throw new TypeError(`getOriginVector: unsupported arguments`);
              })();
        return (await new OriginAPI(this.configuration).getOriginVector(options)).value;
    }

    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * Synchronous variant of `getOriginVector`.
     *
     * @param origin The anchor origin.
     * @param width The image width.
     * @param height The image height.
     *
     * @returns The anchor offset vector for the origin
     */
    static getOriginVectorSync(origin: OsbOrigin, width: number, height: number): Vector2;
    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * Synchronous variant of `getOriginVector`.
     *
     * @param options Return an anchor origin's offset vector for an image size.
     *
     * @returns The anchor offset vector for the origin
     */
    static getOriginVectorSync(options: OriginGetOriginVectorOptions): Vector2;
    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * Synchronous variant of `getOriginVector`.
     *
     * @param options Return an anchor origin's offset vector for an image size.
     *
     * @returns The anchor offset vector for the origin
     */
    static getOriginVectorSync(...args: unknown[]): Vector2 {
        const options: OriginGetOriginVectorOptions =
            args.length === 1 && isOriginGetOriginVectorOptions(args[0])
            ? args[0]
            : args.length === 3
            ? ({ origin: args[0], width: args[1], height: args[2] } as OriginGetOriginVectorOptions)
            : (() => {
                  throw new TypeError(`getOriginVector: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Origin.getOriginVector', OriginGetOriginVectorRequestToJSON(options), Vector2ResultFromJSON)).value;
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
    static async inScreenBounds(position: Vector2, size: Vector2, rotation: number, origin: Vector2): Promise<boolean>;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param options Check whether a rotated sprite's bounds intersect the screen.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    static async inScreenBounds(options: OriginInScreenBoundsOptions): Promise<boolean>;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param options Check whether a rotated sprite's bounds intersect the screen.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    static async inScreenBounds(...args: unknown[]): Promise<boolean> {
        const options: OriginInScreenBoundsOptions =
            args.length === 1 && isOriginInScreenBoundsOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ position: args[0], size: args[1], rotation: args[2], origin: args[3] } as OriginInScreenBoundsOptions)
            : (() => {
                  throw new TypeError(`inScreenBounds: unsupported arguments`);
              })();
        return (await new OriginAPI(this.configuration).inScreenBounds(options)).value;
    }

    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param position The sprite centre.
     * @param size The sprite size.
     * @param rotation The rotation in radians.
     * @param origin The resolved origin offset.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    static inScreenBoundsSync(position: Vector2, size: Vector2, rotation: number, origin: Vector2): boolean;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param options Check whether a rotated sprite's bounds intersect the screen.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    static inScreenBoundsSync(options: OriginInScreenBoundsOptions): boolean;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * Synchronous variant of `inScreenBounds`.
     *
     * @param options Check whether a rotated sprite's bounds intersect the screen.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    static inScreenBoundsSync(...args: unknown[]): boolean {
        const options: OriginInScreenBoundsOptions =
            args.length === 1 && isOriginInScreenBoundsOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ position: args[0], size: args[1], rotation: args[2], origin: args[3] } as OriginInScreenBoundsOptions)
            : (() => {
                  throw new TypeError(`inScreenBounds: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Origin.inScreenBounds', OriginInScreenBoundsRequestToJSON(options), BoolResultFromJSON)).value;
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
    static async resolveAnchor(origin: OsbOrigin, anchor: Vector2, width: number, height: number): Promise<Vector2>;
    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 2D anchor point relative to an image size and origin.
     *
     * @returns The resolved 2D anchor point
     */
    static async resolveAnchor(options: OriginResolveAnchorOptions): Promise<Vector2>;
    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 2D anchor point relative to an image size and origin.
     *
     * @returns The resolved 2D anchor point
     */
    static async resolveAnchor(...args: unknown[]): Promise<Vector2> {
        const options: OriginResolveAnchorOptions =
            args.length === 1 && isOriginResolveAnchorOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ origin: args[0], anchor: args[1], width: args[2], height: args[3] } as OriginResolveAnchorOptions)
            : (() => {
                  throw new TypeError(`resolveAnchor: unsupported arguments`);
              })();
        return (await new OriginAPI(this.configuration).resolveAnchor(options)).value;
    }

    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * Synchronous variant of `resolveAnchor`.
     *
     * @param origin The anchor origin.
     * @param anchor The anchor offset in texture pixels.
     * @param width The image width.
     * @param height The image height.
     *
     * @returns The resolved 2D anchor point
     */
    static resolveAnchorSync(origin: OsbOrigin, anchor: Vector2, width: number, height: number): Vector2;
    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * Synchronous variant of `resolveAnchor`.
     *
     * @param options Resolve a 2D anchor point relative to an image size and origin.
     *
     * @returns The resolved 2D anchor point
     */
    static resolveAnchorSync(options: OriginResolveAnchorOptions): Vector2;
    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * Synchronous variant of `resolveAnchor`.
     *
     * @param options Resolve a 2D anchor point relative to an image size and origin.
     *
     * @returns The resolved 2D anchor point
     */
    static resolveAnchorSync(...args: unknown[]): Vector2 {
        const options: OriginResolveAnchorOptions =
            args.length === 1 && isOriginResolveAnchorOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ origin: args[0], anchor: args[1], width: args[2], height: args[3] } as OriginResolveAnchorOptions)
            : (() => {
                  throw new TypeError(`resolveAnchor: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Origin.resolveAnchor', OriginResolveAnchorRequestToJSON(options), Vector2ResultFromJSON)).value;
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
    static async resolveAnchor3d(origin: OsbOrigin, anchor: Vector3, width: number, height: number): Promise<Vector3>;
    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 3D anchor point relative to an image size and origin.
     *
     * @returns The resolved 3D anchor point
     */
    static async resolveAnchor3d(options: OriginResolveAnchor3dOptions): Promise<Vector3>;
    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 3D anchor point relative to an image size and origin.
     *
     * @returns The resolved 3D anchor point
     */
    static async resolveAnchor3d(...args: unknown[]): Promise<Vector3> {
        const options: OriginResolveAnchor3dOptions =
            args.length === 1 && isOriginResolveAnchor3dOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ origin: args[0], anchor: args[1], width: args[2], height: args[3] } as OriginResolveAnchor3dOptions)
            : (() => {
                  throw new TypeError(`resolveAnchor3d: unsupported arguments`);
              })();
        return (await new OriginAPI(this.configuration).resolveAnchor3d(options)).value;
    }

    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * Synchronous variant of `resolveAnchor3d`.
     *
     * @param origin The anchor origin.
     * @param anchor The anchor offset in texture pixels.
     * @param width The image width.
     * @param height The image height.
     *
     * @returns The resolved 3D anchor point
     */
    static resolveAnchor3dSync(origin: OsbOrigin, anchor: Vector3, width: number, height: number): Vector3;
    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * Synchronous variant of `resolveAnchor3d`.
     *
     * @param options Resolve a 3D anchor point relative to an image size and origin.
     *
     * @returns The resolved 3D anchor point
     */
    static resolveAnchor3dSync(options: OriginResolveAnchor3dOptions): Vector3;
    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * Synchronous variant of `resolveAnchor3d`.
     *
     * @param options Resolve a 3D anchor point relative to an image size and origin.
     *
     * @returns The resolved 3D anchor point
     */
    static resolveAnchor3dSync(...args: unknown[]): Vector3 {
        const options: OriginResolveAnchor3dOptions =
            args.length === 1 && isOriginResolveAnchor3dOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ origin: args[0], anchor: args[1], width: args[2], height: args[3] } as OriginResolveAnchor3dOptions)
            : (() => {
                  throw new TypeError(`resolveAnchor3d: unsupported arguments`);
              })();
        return (syncBridgeCall(this.configuration, 'Origin.resolveAnchor3d', OriginResolveAnchor3dRequestToJSON(options), Vector3ResultFromJSON)).value;
    }
}
