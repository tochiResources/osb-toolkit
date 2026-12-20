import type { Configuration } from '../../../runtime';
import { OrientationAPI } from '../../../api/orientation/OrientationAPI';
import { syncBridgeCall } from '../../../bridge';
import type { ProjectionContext } from '../../../models/orientation/ProjectionContext';
import type { ResolvedSpriteOutput } from '../../../models/procedural/ResolvedSpriteOutput';
import type { SpriteOrientation } from '../../../models/orientation/SpriteOrientation';
import { OrientationResolveRequestToJSON } from '../../../models/api/orientation/OrientationResolveRequest';
import { ResolvedSpriteOutputFromJSON } from '../../../models/procedural/ResolvedSpriteOutput';
import type { OrientationResolveOptions } from '../../options';
import { isOrientationResolveOptions } from '../../options';

/**
 * The stateless osbClient `Orientation` base client.
 */
export abstract class Orientation {
    /** The stateless native bridge configuration resolved by the `Orientation` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Orientation` must be bound to a stateless native bridge.');
    }

    /** The generated `Orientation` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Orientation` must be bound to a stateless native bridge.');
    }

    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param orientation The orientation algorithm.
     * @param context The projected sprite context.
     *
     * @returns The resolved screen rotation and scale
     */
    static async resolve(orientation: SpriteOrientation, context: ProjectionContext): Promise<ResolvedSpriteOutput>;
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
    static async resolve(...args: unknown[]): Promise<ResolvedSpriteOutput> {
        const options: OrientationResolveOptions =
            args.length === 1 && isOrientationResolveOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ orientation: args[0], context: args[1] } as OrientationResolveOptions)
            : (() => {
                  throw new TypeError(`resolve: unsupported arguments`);
              })();
        return new OrientationAPI(this.configuration).resolve(options);
    }

    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * Synchronous variant of `resolve`.
     *
     * @param orientation The orientation algorithm.
     * @param context The projected sprite context.
     *
     * @returns The resolved screen rotation and scale
     */
    static resolveSync(orientation: SpriteOrientation, context: ProjectionContext): ResolvedSpriteOutput;
    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * Synchronous variant of `resolve`.
     *
     * @param options Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @returns The resolved screen rotation and scale
     */
    static resolveSync(options: OrientationResolveOptions): ResolvedSpriteOutput;
    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * Synchronous variant of `resolve`.
     *
     * @param options Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @returns The resolved screen rotation and scale
     */
    static resolveSync(...args: unknown[]): ResolvedSpriteOutput {
        const options: OrientationResolveOptions =
            args.length === 1 && isOrientationResolveOptions(args[0])
            ? args[0]
            : args.length === 2
            ? ({ orientation: args[0], context: args[1] } as OrientationResolveOptions)
            : (() => {
                  throw new TypeError(`resolve: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Orientation.resolve', OrientationResolveRequestToJSON(options), ResolvedSpriteOutputFromJSON);
    }
}
