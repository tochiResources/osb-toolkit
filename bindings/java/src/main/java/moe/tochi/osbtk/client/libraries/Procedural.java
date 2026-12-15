package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.ProceduralAPI;
import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.SpriteGenerateRequest;
import moe.tochi.osbtk.model.SpriteManifestResult;
import moe.tochi.osbtk.model.SpriteProjectionInput;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.SpriteGenerateOptions;
import java.util.List;

/**
 * The OsbClient `Procedural` client.
 */
public final class Procedural {
    private final ProceduralAPI api;

    /**
     * Creates a Procedural OsbClient.
     *
     * @param api the Procedural API
     */
    public Procedural(ProceduralAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Procedural` client.
     *
     * @param value the value to test
     * @return true when the value is a `Procedural` client
     */
    public static boolean instanceOf(Object value) {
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
     * @return The generated sprite manifest
     */
    public moe.tochi.osbtk.model.SpriteManifestResult generate(List<Double> anchor, Vector2 bitmapSize, ProjectionContextInput context, String outDir, SpriteProjectionInput projection, String sourcePath) throws ApiException {
        return generate(SpriteGenerateOptions.builder().anchor(anchor).bitmapSize(bitmapSize).context(context).outDir(outDir).projection(projection).sourcePath(sourcePath).build());
    }

    /**
     * Generate procedural sprite resources and return the manifest of written files.
     *
     * @param options Generate procedural sprite resources and return the manifest of written files.
     *
     * @return The generated sprite manifest
     */
    public moe.tochi.osbtk.model.SpriteManifestResult generate(SpriteGenerateOptions options) throws ApiException {
        return api.generate(new SpriteGenerateRequest()
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .context(options.context)
            .outDir(options.outDir)
            .projection(options.projection)
            .sourcePath(options.sourcePath));
    }
}
