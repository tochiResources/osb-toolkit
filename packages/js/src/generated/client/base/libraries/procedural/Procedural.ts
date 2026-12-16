import type { Configuration } from '../../../../runtime';
import { ProceduralAPI } from '../../../../api/procedural/ProceduralAPI';
import type { ProjectionContext } from '../../../../models/orientation/ProjectionContext';
import type { SpriteManifestResult } from '../../../../models/api/procedural/SpriteManifestResult';
import type { SpriteProjection } from '../../../../models/orientation/SpriteProjection';
import type { Vector2 } from '../../../../models/core/Vector2';
import type { SpriteGenerateOptions } from '../../../options';
import { isSpriteGenerateOptions } from '../../../options';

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
     * @param anchor The sprite anchor in local `0..1` space.
     * @param bitmapSize The source bitmap size.
     * @param context The projected sprite context.
     * @param outDir The output directory.
     * @param projection The subdivision strategy.
     * @param sourcePath The source sprite path.
     *
     * @returns The generated sprite manifest
     */
    static async generate(anchor: number[], bitmapSize: Vector2, context: ProjectionContext, outDir: string, projection: SpriteProjection, sourcePath: string): Promise<SpriteManifestResult>;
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
    static async generate(optionsOrAnchor?: SpriteGenerateOptions | number[], bitmapSize?: Vector2, context?: ProjectionContext, outDir?: string, projection?: SpriteProjection, sourcePath?: string): Promise<SpriteManifestResult> {
        const options: SpriteGenerateOptions = isSpriteGenerateOptions(optionsOrAnchor)
            ? optionsOrAnchor
            : ({ anchor: optionsOrAnchor, bitmapSize: bitmapSize, context: context, outDir: outDir, projection: projection, sourcePath: sourcePath } as SpriteGenerateOptions);
        return new ProceduralAPI(this.configuration).generate(options);
    }
}
