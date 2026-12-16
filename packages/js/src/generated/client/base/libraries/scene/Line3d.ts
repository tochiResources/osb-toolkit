import type { Configuration } from '../../../../runtime';
import { Line3dAPI } from '../../../../api/scene/Line3dAPI';
import { Sprite3d as Sprite3dBase } from './Sprite3d';
import type { Node3d } from '../../../../models/scene/Node3d';
import type { Line3dCreateOptions, Line3dExCreateOptions } from '../../../options';
import { isLine3dCreateOptions, isLine3dExCreateOptions } from '../../../options';

/**
 * The stateless osbClient `Line3d` base client.
 */
export abstract class Line3d extends Sprite3dBase {
    /** The stateless native bridge configuration resolved by the `Line3d` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Line3d` must be bound to a stateless native bridge.');
    }

    /** The generated `Line3d` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Line3d` must be bound to a stateless native bridge.');
    }

    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     *
     * @returns A new 3D line node
     */
    static async create(texturePath: string): Promise<Node3d>;
    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new 3D line node
     */
    static async create(texturePath: string, bitmapSize: number[] | null): Promise<Node3d>;
    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param texturePath The line texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param name An optional line node name for generator lookups.
     *
     * @returns A new 3D line node
     */
    static async create(texturePath: string, bitmapSize: number[] | null, name: string | null): Promise<Node3d>;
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
    static async create(texturePath: string, bitmapSize: number[] | null, name: string | null, origin: number | null): Promise<Node3d>;
    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    static async create(options: Line3dCreateOptions): Promise<Node3d>;
    /**
     * Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @param options Create a 3D line node referencing a line texture with optional origin and bitmap size.
     *
     * @returns A new 3D line node
     */
    static async create(optionsOrTexturePath?: Line3dCreateOptions | string, bitmapSize?: number[] | null, name?: string | null, origin?: number | null): Promise<Node3d> {
        const options: Line3dCreateOptions = isLine3dCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, name: name, origin: origin } as Line3dCreateOptions);
        return new Line3dAPI(this.configuration).create(options);
    }

    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     *
     * @returns A new extended 3D line node
     */
    static async createEx(texturePath: string): Promise<Node3d>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     *
     * @returns A new extended 3D line node
     */
    static async createEx(texturePath: string, bitmapSize: number[] | null): Promise<Node3d>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param texturePath The body texture path.
     * @param bitmapSize The texture size used for scale conversion.
     * @param capOverlap Cap overlap distance.
     *
     * @returns A new extended 3D line node
     */
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null): Promise<Node3d>;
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
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null): Promise<Node3d>;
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
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null): Promise<Node3d>;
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
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null): Promise<Node3d>;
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
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null): Promise<Node3d>;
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
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null): Promise<Node3d>;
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
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null): Promise<Node3d>;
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
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null): Promise<Node3d>;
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
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null): Promise<Node3d>;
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
    static async createEx(texturePath: string, bitmapSize: number[] | null, capOverlap: number | null, capSprite: string | null, edgeOverlap: number | null, edgeSprite: string | null, enableEndCap: boolean | null, enableStartCap: boolean | null, endThickness: number | null, orientedCaps: boolean | null, origin: number | null, startThickness: number | null): Promise<Node3d>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param options A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @returns A new extended 3D line node
     */
    static async createEx(options: Line3dExCreateOptions): Promise<Node3d>;
    /**
     * Create an extended 3D line node with separate cap, edge and thickness settings.
     *
     * @param options A `Line3d.createEx` request (extended line with separate start/end thickness).
     *
     * @returns A new extended 3D line node
     */
    static async createEx(optionsOrTexturePath?: Line3dExCreateOptions | string, bitmapSize?: number[] | null, capOverlap?: number | null, capSprite?: string | null, edgeOverlap?: number | null, edgeSprite?: string | null, enableEndCap?: boolean | null, enableStartCap?: boolean | null, endThickness?: number | null, orientedCaps?: boolean | null, origin?: number | null, startThickness?: number | null): Promise<Node3d> {
        const options: Line3dExCreateOptions = isLine3dExCreateOptions(optionsOrTexturePath)
            ? optionsOrTexturePath
            : ({ texturePath: optionsOrTexturePath, bitmapSize: bitmapSize, capOverlap: capOverlap, capSprite: capSprite, edgeOverlap: edgeOverlap, edgeSprite: edgeSprite, enableEndCap: enableEndCap, enableStartCap: enableStartCap, endThickness: endThickness, orientedCaps: orientedCaps, origin: origin, startThickness: startThickness } as Line3dExCreateOptions);
        return new Line3dAPI(this.configuration).createEx(options);
    }
}
