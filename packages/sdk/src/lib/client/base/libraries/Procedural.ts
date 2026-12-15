import type { Configuration } from '../../../runtime';
import { disposeClient, isClientDisposed, type Disposable } from '../../../bridge';
import type { ProceduralAPI } from '../../../api/ProceduralAPI';
import type { ProjectionContextInput } from '../../../models/ProjectionContextInput';
import type { SpriteManifestResult } from '../../../models/SpriteManifestResult';
import type { SpriteProjectionInput } from '../../../models/SpriteProjectionInput';
import type { Vector2 } from '../../../models/Vector2';
import type { SpriteGenerateOptions } from '../../options';
import { isSpriteGenerateOptions } from '../../options';

/**
 * The abstract osbClient `Procedural` base client.
 */
export abstract class Procedural implements Disposable {
    /** Creates a new `Procedural` base client. */
    constructor(
        protected readonly configuration: Configuration,
        protected readonly api: ProceduralAPI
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
