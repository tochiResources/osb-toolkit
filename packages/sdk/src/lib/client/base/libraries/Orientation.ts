import type { Configuration } from '../../../runtime';
import type { OrientationAPI } from '../../../api/OrientationAPI';
import type { ProjectionContextInput } from '../../../models/ProjectionContextInput';
import type { ResolvedSpriteOutput } from '../../../models/ResolvedSpriteOutput';
import type { SpriteOrientationInput } from '../../../models/SpriteOrientationInput';
import type { OrientationResolveOptions } from '../../options';
import { isOrientationResolveOptions } from '../../options';

/**
 * The stateless osbClient `Orientation` base client.
 */
export class Orientation {
    /** The stateless native bridge configuration resolved by the `Orientation` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Orientation` must be bound to a stateless native bridge.');
    }

    /** The generated `Orientation` API client bound to the stateless native bridge. */
    protected static get api(): OrientationAPI {
        throw new Error('osbClient `Orientation` must be bound to a stateless native bridge.');
    }

    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param context The projected sprite context.
     * @param orientation The orientation algorithm.
     *
     * @returns The resolved screen rotation and scale
     */
    static async resolve(context: ProjectionContextInput, orientation: SpriteOrientationInput): Promise<ResolvedSpriteOutput>;
    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param options Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @returns The resolved screen rotation and scale
     */
    static async resolve(options: OrientationResolveOptions): Promise<ResolvedSpriteOutput>;
    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param options Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @returns The resolved screen rotation and scale
     */
    static async resolve(optionsOrContext?: OrientationResolveOptions | ProjectionContextInput, orientation?: SpriteOrientationInput): Promise<ResolvedSpriteOutput> {
        const options: OrientationResolveOptions = isOrientationResolveOptions(optionsOrContext)
            ? optionsOrContext
            : ({ context: optionsOrContext, orientation: orientation } as OrientationResolveOptions);
        return this.api.resolve(options);
    }
}
