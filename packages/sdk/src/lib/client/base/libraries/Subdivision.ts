import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { SubdivisionAPI } from '../../../api/SubdivisionAPI';
import type { ProjectionContextInput } from '../../../models/ProjectionContextInput';
import type { SpriteProjectionInput } from '../../../models/SpriteProjectionInput';
import type { SubdivisionResult } from '../../../models/SubdivisionResult';
import type { Vector2 } from '../../../models/Vector2';
import type { SubdivisionOptions } from '../../options';
import { isSubdivisionOptions } from '../../options';

/**
 * The abstract osbClient `Subdivision` base client.
 */
export abstract class Subdivision implements Disposable {
    /** Creates a new `Subdivision` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: SubdivisionAPI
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
