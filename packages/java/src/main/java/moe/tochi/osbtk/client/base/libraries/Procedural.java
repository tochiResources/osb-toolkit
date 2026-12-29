package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ProceduralAPI;
import moe.tochi.osbtk.model.ProjectionContext;
import moe.tochi.osbtk.model.SpriteGenerateRequest;
import moe.tochi.osbtk.model.SpriteManifestResult;
import moe.tochi.osbtk.model.SpriteProjection;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.SpriteGenerateOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Procedural` base client.
 */
public abstract class Procedural {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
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
     * @return The generated sprite manifest
     */
    public static moe.tochi.osbtk.model.SpriteManifestResult generate(ProjectionContext context, String sourcePath, String outDir, List<Double> anchor, SpriteProjection projection, Vector2 bitmapSize) throws ApiException {
        return generate(SpriteGenerateOptions.builder().context(context).sourcePath(sourcePath).outDir(outDir).anchor(anchor).projection(projection).bitmapSize(bitmapSize).build());
    }

    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @return The generated sprite manifest
     */
    public static moe.tochi.osbtk.model.SpriteManifestResult generate(SpriteGenerateOptions options) throws ApiException {
        return new ProceduralAPI(configuration()).generate(new SpriteGenerateRequest()
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .context(options.context)
            .outDir(options.outDir)
            .projection(options.projection)
            .sourcePath(options.sourcePath));
    }
}
