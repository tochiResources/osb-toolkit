import type { Configuration } from '../../../runtime';
import type { SubdivisionAPI } from '../../../api/SubdivisionAPI';
import type { ProjectionContextInput } from '../../../models/ProjectionContextInput';
import type { SpriteProjectionInput } from '../../../models/SpriteProjectionInput';
import type { SubdivisionResult } from '../../../models/SubdivisionResult';
import type { Vector2 } from '../../../models/Vector2';
import type { SubdivisionOptions } from '../../options';
import { isSubdivisionOptions } from '../../options';

/**
 * The stateless osbClient `Subdivision` base client.
 */
export class Subdivision {
    /** The stateless native bridge configuration resolved by the `Subdivision` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Subdivision` must be bound to a stateless native bridge.');
    }

    /** The generated `Subdivision` API client bound to the stateless native bridge. */
    protected static get api(): SubdivisionAPI {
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
    static async sprite(anchor: number[], bitmapSize: Vector2, context: ProjectionContextInput, projection: SpriteProjectionInput): Promise<SubdivisionResult>;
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
    static async sprite(optionsOrAnchor?: SubdivisionOptions | number[], bitmapSize?: Vector2, context?: ProjectionContextInput, projection?: SpriteProjectionInput): Promise<SubdivisionResult> {
        const options: SubdivisionOptions = isSubdivisionOptions(optionsOrAnchor)
            ? optionsOrAnchor
            : ({ anchor: optionsOrAnchor, bitmapSize: bitmapSize, context: context, projection: projection } as SubdivisionOptions);
        return this.api.sprite(options);
    }
}
