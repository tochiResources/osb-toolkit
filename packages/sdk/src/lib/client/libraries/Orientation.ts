import { OrientationAPI } from '../../api/OrientationAPI';
import type { ProjectionContextInput } from '../../models/ProjectionContextInput';
import type { ResolvedSpriteOutput } from '../../models/ResolvedSpriteOutput';
import type { SpriteOrientationInput } from '../../models/SpriteOrientationInput';
import type { OrientationResolveOptions } from '../options';
import { isOrientationResolveOptions } from '../options';

/**
 * The osbClient `Orientation` client.
 */
export class Orientation {
    /**
     * Creates a new `Orientation` client.
     */
    constructor(private readonly api: OrientationAPI) {}

    /**
     * Returns whether `value` is a `Orientation` instance.
     */
    static instanceOf(value: unknown): value is Orientation {
        return value instanceof Orientation;
    }

    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param context The projected sprite context.
     * @param orientation The orientation algorithm.
     *
     * @returns The resolved screen rotation and scale
     */
    async resolve(context: ProjectionContextInput, orientation: SpriteOrientationInput): Promise<ResolvedSpriteOutput>;
    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param options Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @returns The resolved screen rotation and scale
     */
    async resolve(options: OrientationResolveOptions): Promise<ResolvedSpriteOutput>;
    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param options Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @returns The resolved screen rotation and scale
     */
    async resolve(optionsOrContext?: OrientationResolveOptions | ProjectionContextInput, orientation?: SpriteOrientationInput): Promise<ResolvedSpriteOutput> {
        const options: OrientationResolveOptions = isOrientationResolveOptions(optionsOrContext)
            ? optionsOrContext
            : ({ context: optionsOrContext, orientation: orientation } as OrientationResolveOptions);
        return this.api.resolve(options);
    }
}
