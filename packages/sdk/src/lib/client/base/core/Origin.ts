import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { OriginAPI } from '../../../api/OriginAPI';
import type { OsbOrigin } from '../../../models/OsbOrigin';
import type { Vector2 } from '../../../models/Vector2';
import type { Vector3 } from '../../../models/Vector3';
import type { HelperOptions, OriginGetOriginVectorOptions, OriginInScreenBoundsOptions, OriginResolveAnchor3dOptions, OriginResolveAnchorOptions } from '../../options';
import { isHelperOptions, isOriginGetOriginVectorOptions, isOriginInScreenBoundsOptions, isOriginResolveAnchor3dOptions, isOriginResolveAnchorOptions } from '../../options';

/**
 * The abstract osbClient `Origin` base client.
 */
export abstract class Origin implements Disposable {
    /** Creates a new `Origin` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: OriginAPI
    ) {}

    /** Releases this client's native bridge, if it owns one. */
    dispose(): void {
        disposeClient(this);
    }

    /** Whether this client has been disposed. */
    get isDisposed(): boolean {
        return isClientDisposed(this);
    }

    /**
     * Dispatch a raw origin helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    async call(name: string): Promise<unknown>;
    /**
     * Dispatch a raw origin helper by name.
     *
     * @param name The helper name, e.g. `flatten`, `orbit`, `selectCommands`.
     * @param input The helper's input (a keyframe channel, a command list, or its parameters).
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    async call(name: string, input: unknown): Promise<unknown>;
    /**
     * Dispatch a raw origin helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    async call(options: HelperOptions): Promise<unknown>;
    /**
     * Dispatch a raw origin helper by name.
     *
     * @param options A motion-graphics helper call: a helper `name` plus its input.
     *
     * @returns The vector or boolean returned by the invoked origin helper
     */
    async call(optionsOrName?: HelperOptions | string, input?: unknown): Promise<unknown> {
        const options: HelperOptions = isHelperOptions(optionsOrName)
            ? optionsOrName
            : ({ name: optionsOrName, input: input } as HelperOptions);
        return (await this.api.call(options)).value;
    }

    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param height The image height.
     * @param origin The anchor origin.
     * @param width The image width.
     *
     * @returns The anchor offset vector for the origin
     */
    async getOriginVector(height: number, origin: OsbOrigin, width: number): Promise<Vector2>;
    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param options Return an anchor origin's offset vector for an image size.
     *
     * @returns The anchor offset vector for the origin
     */
    async getOriginVector(options: OriginGetOriginVectorOptions): Promise<Vector2>;
    /**
     * Return an anchor origin's offset vector for an image size.
     *
     * @param options Return an anchor origin's offset vector for an image size.
     *
     * @returns The anchor offset vector for the origin
     */
    async getOriginVector(optionsOrHeight?: OriginGetOriginVectorOptions | number, origin?: OsbOrigin, width?: number): Promise<Vector2> {
        const options: OriginGetOriginVectorOptions = isOriginGetOriginVectorOptions(optionsOrHeight)
            ? optionsOrHeight
            : ({ height: optionsOrHeight, origin: origin, width: width } as OriginGetOriginVectorOptions);
        return (await this.api.getOriginVector(options)).value;
    }

    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param origin The resolved origin offset.
     * @param position The sprite centre.
     * @param rotation The rotation in radians.
     * @param size The sprite size.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    async inScreenBounds(origin: Vector2, position: Vector2, rotation: number, size: Vector2): Promise<boolean>;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param options Check whether a rotated sprite's bounds intersect the screen.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    async inScreenBounds(options: OriginInScreenBoundsOptions): Promise<boolean>;
    /**
     * Check whether a rotated sprite's bounds intersect the screen.
     *
     * @param options Check whether a rotated sprite's bounds intersect the screen.
     *
     * @returns Whether the sampled sprite bounds intersect the screen
     */
    async inScreenBounds(optionsOrOrigin?: OriginInScreenBoundsOptions | Vector2, position?: Vector2, rotation?: number, size?: Vector2): Promise<boolean> {
        const options: OriginInScreenBoundsOptions = isOriginInScreenBoundsOptions(optionsOrOrigin)
            ? optionsOrOrigin
            : ({ origin: optionsOrOrigin, position: position, rotation: rotation, size: size } as OriginInScreenBoundsOptions);
        return (await this.api.inScreenBounds(options)).value;
    }

    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param anchor The anchor offset in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin.
     * @param width The image width.
     *
     * @returns The resolved 2D anchor point
     */
    async resolveAnchor(anchor: Vector2, height: number, origin: OsbOrigin, width: number): Promise<Vector2>;
    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 2D anchor point relative to an image size and origin.
     *
     * @returns The resolved 2D anchor point
     */
    async resolveAnchor(options: OriginResolveAnchorOptions): Promise<Vector2>;
    /**
     * Resolve a 2D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 2D anchor point relative to an image size and origin.
     *
     * @returns The resolved 2D anchor point
     */
    async resolveAnchor(optionsOrAnchor?: OriginResolveAnchorOptions | Vector2, height?: number, origin?: OsbOrigin, width?: number): Promise<Vector2> {
        const options: OriginResolveAnchorOptions = isOriginResolveAnchorOptions(optionsOrAnchor)
            ? optionsOrAnchor
            : ({ anchor: optionsOrAnchor, height: height, origin: origin, width: width } as OriginResolveAnchorOptions);
        return (await this.api.resolveAnchor(options)).value;
    }

    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param anchor The anchor offset in texture pixels.
     * @param height The image height.
     * @param origin The anchor origin.
     * @param width The image width.
     *
     * @returns The resolved 3D anchor point
     */
    async resolveAnchor3d(anchor: Vector3, height: number, origin: OsbOrigin, width: number): Promise<Vector3>;
    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 3D anchor point relative to an image size and origin.
     *
     * @returns The resolved 3D anchor point
     */
    async resolveAnchor3d(options: OriginResolveAnchor3dOptions): Promise<Vector3>;
    /**
     * Resolve a 3D anchor point relative to an image size and origin.
     *
     * @param options Resolve a 3D anchor point relative to an image size and origin.
     *
     * @returns The resolved 3D anchor point
     */
    async resolveAnchor3d(optionsOrAnchor?: OriginResolveAnchor3dOptions | Vector3, height?: number, origin?: OsbOrigin, width?: number): Promise<Vector3> {
        const options: OriginResolveAnchor3dOptions = isOriginResolveAnchor3dOptions(optionsOrAnchor)
            ? optionsOrAnchor
            : ({ anchor: optionsOrAnchor, height: height, origin: origin, width: width } as OriginResolveAnchor3dOptions);
        return (await this.api.resolveAnchor3d(options)).value;
    }
}
