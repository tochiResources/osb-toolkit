package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.SubdivisionAPI;
import moe.tochi.osbtk.model.ProjectionContext;
import moe.tochi.osbtk.model.SpriteProjection;
import moe.tochi.osbtk.model.SubdivisionRequest;
import moe.tochi.osbtk.model.SubdivisionResult;
import moe.tochi.osbtk.model.Vector2;
import moe.tochi.osbtk.client.SubdivisionOptions;
import java.util.List;
import java.util.Map;

/**
 * The abstract stateless OsbClient `Subdivision` base client.
 */
public abstract class Subdivision {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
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
    public static moe.tochi.osbtk.model.SubdivisionResult sprite(List<Double> anchor, Vector2 bitmapSize, ProjectionContext context, SpriteProjection projection) throws ApiException {
        return sprite(SubdivisionOptions.builder().anchor(anchor).bitmapSize(bitmapSize).context(context).projection(projection).build());
    }

    /**
     * Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @param options Subdivide a sprite into cells across a grid for rendering or spatial indexing.
     *
     * @return The subdivision cells
     */
    public static moe.tochi.osbtk.model.SubdivisionResult sprite(SubdivisionOptions options) throws ApiException {
        return new SubdivisionAPI(configuration()).sprite(new SubdivisionRequest()
            .anchor(options.anchor)
            .bitmapSize(options.bitmapSize)
            .context(options.context)
            .projection(options.projection));
    }
}
