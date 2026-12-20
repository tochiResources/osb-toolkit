import type { Configuration } from '../../../runtime';
import { SubdivisionAPI } from '../../../api/subdivision/SubdivisionAPI';
import { syncBridgeCall } from '../../../bridge';
import type { ProjectionContext } from '../../../models/orientation/ProjectionContext';
import type { SpriteProjection } from '../../../models/orientation/SpriteProjection';
import type { SubdivisionResult } from '../../../models/api/subdivision/SubdivisionResult';
import type { Vector2 } from '../../../models/core/Vector2';
import { SubdivisionRequestToJSON } from '../../../models/api/subdivision/SubdivisionRequest';
import { SubdivisionResultFromJSON } from '../../../models/api/subdivision/SubdivisionResult';
import type { SubdivisionOptions } from '../../options';
import { isSubdivisionOptions } from '../../options';

/**
 * The stateless osbClient `Subdivision` base client.
 */
export abstract class Subdivision {
    /** The stateless native bridge configuration resolved by the `Subdivision` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Subdivision` must be bound to a stateless native bridge.');
    }

    /** The generated `Subdivision` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Subdivision` must be bound to a stateless native bridge.');
    }

    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param context The projected sprite context.
     * @param anchor The sprite anchor in local `0..1` space.
     * @param projection The subdivision strategy.
     * @param bitmapSize The source bitmap size.
     *
     * @returns The subdivision cells
     */
    static async sprite(context: ProjectionContext, anchor: number[], projection: SpriteProjection, bitmapSize: Vector2): Promise<SubdivisionResult>;
    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param options Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @returns The subdivision cells
     */
    static async sprite(options: SubdivisionOptions): Promise<SubdivisionResult>;
    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param options Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @returns The subdivision cells
     */
    static async sprite(...args: unknown[]): Promise<SubdivisionResult> {
        const options: SubdivisionOptions =
            args.length === 1 && isSubdivisionOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ context: args[0], anchor: args[1], projection: args[2], bitmapSize: args[3] } as SubdivisionOptions)
            : (() => {
                  throw new TypeError(`sprite: unsupported arguments`);
              })();
        return new SubdivisionAPI(this.configuration).sprite(options);
    }

    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * Synchronous variant of `sprite`.
     *
     * @param context The projected sprite context.
     * @param anchor The sprite anchor in local `0..1` space.
     * @param projection The subdivision strategy.
     * @param bitmapSize The source bitmap size.
     *
     * @returns The subdivision cells
     */
    static spriteSync(context: ProjectionContext, anchor: number[], projection: SpriteProjection, bitmapSize: Vector2): SubdivisionResult;
    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * Synchronous variant of `sprite`.
     *
     * @param options Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @returns The subdivision cells
     */
    static spriteSync(options: SubdivisionOptions): SubdivisionResult;
    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * Synchronous variant of `sprite`.
     *
     * @param options Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @returns The subdivision cells
     */
    static spriteSync(...args: unknown[]): SubdivisionResult {
        const options: SubdivisionOptions =
            args.length === 1 && isSubdivisionOptions(args[0])
            ? args[0]
            : args.length === 4
            ? ({ context: args[0], anchor: args[1], projection: args[2], bitmapSize: args[3] } as SubdivisionOptions)
            : (() => {
                  throw new TypeError(`sprite: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Subdivision.sprite', SubdivisionRequestToJSON(options), SubdivisionResultFromJSON);
    }
}
