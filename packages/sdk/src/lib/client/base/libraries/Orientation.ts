import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { OrientationAPI } from '../../../api/OrientationAPI';
import type { ProjectionContextInput } from '../../../models/ProjectionContextInput';
import type { ResolvedSpriteOutput } from '../../../models/ResolvedSpriteOutput';
import type { SpriteOrientationInput } from '../../../models/SpriteOrientationInput';
import type { OrientationResolveOptions } from '../../options';
import { isOrientationResolveOptions } from '../../options';

/**
 * The abstract osbClient `Orientation` base client.
 */
export abstract class Orientation implements Disposable {
    /** Creates a new `Orientation` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: OrientationAPI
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
