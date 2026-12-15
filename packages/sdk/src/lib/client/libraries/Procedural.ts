import { ProceduralAPI } from '../../api/ProceduralAPI';
import type { ProjectionContextInput } from '../../models/ProjectionContextInput';
import type { SpriteManifestResult } from '../../models/SpriteManifestResult';
import type { SpriteProjectionInput } from '../../models/SpriteProjectionInput';
import type { Vector2 } from '../../models/Vector2';
import type { SpriteGenerateOptions } from '../options';
import { isSpriteGenerateOptions } from '../options';

/**
 * The osbClient `Procedural` client.
 */
export class Procedural {
    /**
     * Creates a new `Procedural` client.
     */
    constructor(private readonly api: ProceduralAPI) {}

    /**
     * Returns whether `value` is a `Procedural` instance.
     */
    static instanceOf(value: unknown): value is Procedural {
        return value instanceof Procedural;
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
    async generate(anchor: number[], bitmapSize: Vector2, context: ProjectionContextInput, outDir: string, projection: SpriteProjectionInput, sourcePath: string): Promise<SpriteManifestResult>;
    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @returns The generated sprite manifest
     */
    async generate(options: SpriteGenerateOptions): Promise<SpriteManifestResult>;
    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @returns The generated sprite manifest
     */
    async generate(optionsOrAnchor?: SpriteGenerateOptions | number[], bitmapSize?: Vector2, context?: ProjectionContextInput, outDir?: string, projection?: SpriteProjectionInput, sourcePath?: string): Promise<SpriteManifestResult> {
        const options: SpriteGenerateOptions = isSpriteGenerateOptions(optionsOrAnchor)
            ? optionsOrAnchor
            : ({ anchor: optionsOrAnchor, bitmapSize: bitmapSize, context: context, outDir: outDir, projection: projection, sourcePath: sourcePath } as SpriteGenerateOptions);
        return this.api.generate(options);
    }
}
