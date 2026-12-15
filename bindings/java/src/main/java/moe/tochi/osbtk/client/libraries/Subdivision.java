package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.SubdivisionAPI;
import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.SpriteProjectionInput;
import moe.tochi.osbtk.model.SubdivisionRequest;
import moe.tochi.osbtk.model.SubdivisionResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.SubdivisionOptions;
import java.util.List;

/**
 * The OsbClient `Subdivision` client.
 */
public final class Subdivision {
    private final SubdivisionAPI api;

    /**
     * Creates a Subdivision OsbClient.
     *
     * @param api the Subdivision API
     */
    public Subdivision(SubdivisionAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Subdivision` client.
     *
     * @param value the value to test
     * @return true when the value is a `Subdivision` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Subdivision;
    }

    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param anchor The sprite anchor in local `0..1` space.
     * @param bitmapSize The source bitmap size.
     * @param context The projected sprite context.
     * @param projection The subdivision strategy.
     *
     * @return The subdivision cells
     */
    public moe.tochi.osbtk.model.SubdivisionResult sprite(List<Double> anchor, Vector2 bitmapSize, ProjectionContextInput context, SpriteProjectionInput projection) throws ApiException {
        return sprite(SubdivisionOptions.builder().anchor(anchor).bitmapSize(bitmapSize).context(context).projection(projection).build());
    }

    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param options Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @return The subdivision cells
     */
    public moe.tochi.osbtk.model.SubdivisionResult sprite(SubdivisionOptions options) throws ApiException {
        return api.sprite(new SubdivisionRequest()
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .context(options.context)
            .projection(options.projection));
    }
}
