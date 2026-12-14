import { OrientationAPI } from '../../api/OrientationAPI';
import type { ProjectionContextInput } from '../../models/ProjectionContextInput';
import type { ResolvedSpriteOutput } from '../../models/ResolvedSpriteOutput';
import type { SpriteOrientationInput } from '../../models/SpriteOrientationInput';
import type { OrientationResolveOptions } from '../options';
import { isOrientationResolveOptions } from '../options';

/**
 * The clean `Orientation` client.
 */
export class Orientation {
    constructor(private readonly api: OrientationAPI) {}

    static instanceOf(value: unknown): value is Orientation {
        return value instanceof Orientation;
    }

    /**
     * An `Orientation.resolve` request.
     *
     * @param context The projected sprite context.
     * @param orientation The orientation algorithm.
     *
     * @returns The resolved screen rotation and scale
     */
    async resolve(context: ProjectionContextInput, orientation: SpriteOrientationInput): Promise<ResolvedSpriteOutput>;
    /**
     * An `Orientation.resolve` request.
     *
     * @param options An `Orientation.resolve` request.
     *
     * @returns The resolved screen rotation and scale
     */
    async resolve(options: OrientationResolveOptions): Promise<ResolvedSpriteOutput>;
    async resolve(optionsOrContext?: OrientationResolveOptions | ProjectionContextInput, orientation?: SpriteOrientationInput): Promise<ResolvedSpriteOutput> {
        const options: OrientationResolveOptions = isOrientationResolveOptions(optionsOrContext)
            ? optionsOrContext
            : ({ context: optionsOrContext, orientation: orientation } as OrientationResolveOptions);
        return this.api.resolve(options);
    }
}
