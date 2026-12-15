import { SubdivisionAPI } from '../../api/SubdivisionAPI';
import type { ProjectionContextInput } from '../../models/ProjectionContextInput';
import type { SpriteProjectionInput } from '../../models/SpriteProjectionInput';
import type { SubdivisionResult } from '../../models/SubdivisionResult';
import type { Vector2 } from '../../models/Vector2';
import type { SubdivisionOptions } from '../options';
import { isSubdivisionOptions } from '../options';

/**
 * The osbClient `Subdivision` client.
 */
export class Subdivision {
    /**
     * Creates a new `Subdivision` client.
     */
    constructor(private readonly api: SubdivisionAPI) {}

    /**
     * Returns whether `value` is a `Subdivision` instance.
     */
    static instanceOf(value: unknown): value is Subdivision {
        return value instanceof Subdivision;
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
    async sprite(anchor: number[], bitmapSize: Vector2, context: ProjectionContextInput, projection: SpriteProjectionInput): Promise<SubdivisionResult>;
    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param options Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @returns The subdivision cells
     */
    async sprite(options: SubdivisionOptions): Promise<SubdivisionResult>;
    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param options Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @returns The subdivision cells
     */
    async sprite(optionsOrAnchor?: SubdivisionOptions | number[], bitmapSize?: Vector2, context?: ProjectionContextInput, projection?: SpriteProjectionInput): Promise<SubdivisionResult> {
        const options: SubdivisionOptions = isSubdivisionOptions(optionsOrAnchor)
            ? optionsOrAnchor
            : ({ anchor: optionsOrAnchor, bitmapSize: bitmapSize, context: context, projection: projection } as SubdivisionOptions);
        return this.api.sprite(options);
    }
}
