import type { Configuration } from '../../../../runtime';
import { SubdivisionAPI } from '../../../../api/subdivision/SubdivisionAPI';
import type { ProjectionContext } from '../../../../models/orientation/ProjectionContext';
import type { SpriteProjection } from '../../../../models/orientation/SpriteProjection';
import type { SubdivisionResult } from '../../../../models/api/subdivision/SubdivisionResult';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { SubdivisionOptions } from '../../../options';
import { isSubdivisionOptions } from '../../../options';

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
     * @param anchor The sprite anchor in local `0..1` space.
     * @param bitmapSize The source bitmap size.
     * @param context The projected sprite context.
     * @param projection The subdivision strategy.
     *
     * @returns The subdivision cells
     */
    static async sprite(anchor: number[], bitmapSize: Vector2, context: ProjectionContext, projection: SpriteProjection): Promise<SubdivisionResult>;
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
    static async sprite(optionsOrAnchor?: SubdivisionOptions | number[], bitmapSize?: Vector2, context?: ProjectionContext, projection?: SpriteProjection): Promise<SubdivisionResult> {
        const options: SubdivisionOptions = isSubdivisionOptions(optionsOrAnchor)
            ? optionsOrAnchor
            : ({ anchor: optionsOrAnchor, bitmapSize: bitmapSize, context: context, projection: projection } as SubdivisionOptions);
        return new SubdivisionAPI(this.configuration).sprite(options);
    }
}
