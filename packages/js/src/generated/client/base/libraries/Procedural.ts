import type { Configuration } from '../../../runtime';
import { ProceduralAPI } from '../../../api/procedural/ProceduralAPI';
import { syncBridgeCall } from '../../../bridge';
import type { ProjectionContext } from '../../../models/orientation/ProjectionContext';
import type { SpriteManifestResult } from '../../../models/api/procedural/SpriteManifestResult';
import type { SpriteProjection } from '../../../models/orientation/SpriteProjection';
import type { Vector2 } from '../../../models/core/Vector2';
import { SpriteGenerateRequestToJSON } from '../../../models/api/procedural/SpriteGenerateRequest';
import { SpriteManifestResultFromJSON } from '../../../models/api/procedural/SpriteManifestResult';
import type { SpriteGenerateOptions } from '../../options';
import { isSpriteGenerateOptions } from '../../options';

/**
 * The stateless osbClient `Procedural` base client.
 */
export abstract class Procedural {
    /** The stateless native bridge configuration resolved by the `Procedural` superset. */
    protected static get configuration(): Configuration {
        throw new Error('osbClient `Procedural` must be bound to a stateless native bridge.');
    }

    /** The generated `Procedural` API client bound to the stateless native bridge. */
    protected static get api(): object {
        throw new Error('osbClient `Procedural` must be bound to a stateless native bridge.');
    }

    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param context The projected sprite context.
     * @param sourcePath The source sprite path.
     * @param outDir The output directory.
     * @param anchor The sprite anchor in local `0..1` space.
     * @param projection The subdivision strategy.
     * @param bitmapSize The source bitmap size.
     *
     * @returns The generated sprite manifest
     */
    static async generate(context: ProjectionContext, sourcePath: string, outDir: string, anchor: number[], projection: SpriteProjection, bitmapSize: Vector2): Promise<SpriteManifestResult>;
    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @returns The generated sprite manifest
     */
    static async generate(options: SpriteGenerateOptions): Promise<SpriteManifestResult>;
    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @returns The generated sprite manifest
     */
    static async generate(...args: unknown[]): Promise<SpriteManifestResult> {
        const options: SpriteGenerateOptions =
            args.length === 1 && isSpriteGenerateOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ context: args[0], sourcePath: args[1], outDir: args[2], anchor: args[3], projection: args[4], bitmapSize: args[5] } as SpriteGenerateOptions)
            : (() => {
                  throw new TypeError(`generate: unsupported arguments`);
              })();
        return new ProceduralAPI(this.configuration).generate(options);
    }

    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * Synchronous variant of `generate`.
     *
     * @param context The projected sprite context.
     * @param sourcePath The source sprite path.
     * @param outDir The output directory.
     * @param anchor The sprite anchor in local `0..1` space.
     * @param projection The subdivision strategy.
     * @param bitmapSize The source bitmap size.
     *
     * @returns The generated sprite manifest
     */
    static generateSync(context: ProjectionContext, sourcePath: string, outDir: string, anchor: number[], projection: SpriteProjection, bitmapSize: Vector2): SpriteManifestResult;
    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * Synchronous variant of `generate`.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @returns The generated sprite manifest
     */
    static generateSync(options: SpriteGenerateOptions): SpriteManifestResult;
    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * Synchronous variant of `generate`.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @returns The generated sprite manifest
     */
    static generateSync(...args: unknown[]): SpriteManifestResult {
        const options: SpriteGenerateOptions =
            args.length === 1 && isSpriteGenerateOptions(args[0])
            ? args[0]
            : args.length === 6
            ? ({ context: args[0], sourcePath: args[1], outDir: args[2], anchor: args[3], projection: args[4], bitmapSize: args[5] } as SpriteGenerateOptions)
            : (() => {
                  throw new TypeError(`generate: unsupported arguments`);
              })();
        return syncBridgeCall(this.configuration, 'Procedural.generate', SpriteGenerateRequestToJSON(options), SpriteManifestResultFromJSON);
    }
}
