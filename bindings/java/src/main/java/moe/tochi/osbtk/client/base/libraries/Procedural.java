package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.ProceduralAPI;
import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.SpriteGenerateRequest;
import moe.tochi.osbtk.model.SpriteManifestResult;
import moe.tochi.osbtk.model.SpriteProjectionInput;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.SpriteGenerateOptions;
import java.util.List;

/**
 * The stateless OsbClient `Procedural` base client.
 */
public class Procedural {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Procedural` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static ProceduralAPI api() {
        return new ProceduralAPI(configuration());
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
     * @return The generated sprite manifest
     */
    public static moe.tochi.osbtk.model.SpriteManifestResult generate(List<Double> anchor, Vector2 bitmapSize, ProjectionContextInput context, String outDir, SpriteProjectionInput projection, String sourcePath) throws ApiException {
        return generate(SpriteGenerateOptions.builder().anchor(anchor).bitmapSize(bitmapSize).context(context).outDir(outDir).projection(projection).sourcePath(sourcePath).build());
    }

    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @return The generated sprite manifest
     */
    public static moe.tochi.osbtk.model.SpriteManifestResult generate(SpriteGenerateOptions options) throws ApiException {
        return api().generate(new SpriteGenerateRequest()
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .context(options.context)
            .outDir(options.outDir)
            .projection(options.projection)
            .sourcePath(options.sourcePath));
    }
}
