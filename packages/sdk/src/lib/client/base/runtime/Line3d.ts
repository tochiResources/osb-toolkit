import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { Line3dAPI } from '../../../api/Line3dAPI';
import type { Node3dInput } from '../../../models/Node3dInput';
import type { Line3dCreateOptions, Line3dExCreateOptions } from '../../options';
import { isLine3dCreateOptions, isLine3dExCreateOptions } from '../../options';

/**
 * The abstract osbClient `Line3d` base client.
 */
export abstract class Line3d implements Disposable {
    /** Creates a new `Line3d` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: Line3dAPI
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
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 3D line node
     */
    async create(texturePath: string): Promise<Node3dInput>;
    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D line node
     */
    async create(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     *
     * @returns A new 3D line node
     */
    async create(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Node3dInput>;
    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns A new 3D line node
     */
    async create(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Node3dInput>;
    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    async create(options: Line3dCreateOptions): Promise<Node3dInput>;
    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    async create(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Node3dInput> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Line3dCreateOptions);
        return this.api.create(options);
    }

    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     * @param origin The line anchor origin id (`0..8`).
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     * @param capSprite Optional cap texture path.
     * @param edgeOverlap Minimum visible edge height.
     * @param edgeSprite Optional edge texture path.
     * @param enableEndCap Whether the end cap is enabled.
     * @param enableStartCap Whether the start cap is enabled.
     * @param endThickness Initial end thickness multiplier.
     * @param orientedCaps Whether caps rotate with the line direction.
     * @param origin The line anchor origin id (`0..8`).
     * @param startThickness Initial start thickness multiplier.
     *
     * @returns A new extended 3D line node
     */
    async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null, startThickness: number | null): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param options A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @returns A new extended 3D line node
     */
    async createEx(options: Line3dExCreateOptions): Promise<Node3dInput>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param options A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @returns A new extended 3D line node
     */
    async createEx(optionsOrTexturePath?: Line3dExCreateOptions | string, bitmapSize?: number[] | null, capOverlap?: number | null, capSprite?: string | null, edgeOverlap?: number | null, edgeSprite?: string | null, enableEndCap?: boolean | null, enableStartCap?: boolean | null, endThickness?: number | null, orientedCaps?: boolean | null, origin?: number | null, startThickness?: number | null): Promise<Node3dInput> {
        const options: Line3dExCreateOptions = isLine3dExCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, capOverlap: capOverlap, capSprite: capSprite, edgeOverlap: edgeOverlap, edgeSprite: edgeSprite, enableEndCap: enableEndCap, enableStartCap: enableStartCap, endThickness: endThickness, orientedCaps: orientedCaps, origin: origin, startThickness: startThickness } as Line3dExCreateOptions);
        return this.api.createEx(options);
    }
}
