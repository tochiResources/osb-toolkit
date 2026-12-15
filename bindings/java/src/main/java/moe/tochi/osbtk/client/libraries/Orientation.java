package moe.tochi.osbtk.client.libraries;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.OrientationAPI;
import moe.tochi.osbtk.model.OrientationResolveRequest;
import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.ResolvedSpriteOutput;
import moe.tochi.osbtk.model.SpriteOrientationInput;
import moe.tochi.osbtk.client.OrientationResolveOptions;
import java.util.List;

/**
 * The OsbClient `Orientation` client.
 */
public final class Orientation {
    private final OrientationAPI api;

    /**
     * Creates a Orientation OsbClient.
     *
     * @param api the Orientation API
     */
    public Orientation(OrientationAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Orientation` client.
     *
     * @param value the value to test
     * @return true when the value is a `Orientation` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Orientation;
    }

    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param context The projected sprite context.
     * @param orientation The orientation algorithm.
     *
     * @return The resolved screen rotation and scale
     */
    public moe.tochi.osbtk.model.ResolvedSpriteOutput resolve(ProjectionContextInput context, SpriteOrientationInput orientation) throws ApiException {
        return resolve(OrientationResolveOptions.builder().context(context).orientation(orientation).build());
    }

    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param options Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @return The resolved screen rotation and scale
     */
    public moe.tochi.osbtk.model.ResolvedSpriteOutput resolve(OrientationResolveOptions options) throws ApiException {
        return api.resolve(new OrientationResolveRequest()
            .context(options.context)
            .orientation(options.orientation));
    }
}
