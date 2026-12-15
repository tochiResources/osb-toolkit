package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.OrientationAPI;
import moe.tochi.osbtk.model.OrientationResolveRequest;
import moe.tochi.osbtk.model.ProjectionContextInput;
import moe.tochi.osbtk.model.ResolvedSpriteOutput;
import moe.tochi.osbtk.model.SpriteOrientationInput;
import moe.tochi.osbtk.client.OrientationResolveOptions;
import java.util.List;

/**
 * The stateless OsbClient `Orientation` base client.
 */
public class Orientation {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Orientation` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static OrientationAPI api() {
        return new OrientationAPI(configuration());
    }

    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param context The projected sprite context.
     * @param orientation The orientation algorithm.
     *
     * @return The resolved screen rotation and scale
     */
    public static moe.tochi.osbtk.model.ResolvedSpriteOutput resolve(ProjectionContextInput context, SpriteOrientationInput orientation) throws ApiException {
        return resolve(OrientationResolveOptions.builder().context(context).orientation(orientation).build());
    }

    /**
     * Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @param options Resolve a sprite's screen-space rotation and scale from its orientation mode and projection context.
     *
     * @return The resolved screen rotation and scale
     */
    public static moe.tochi.osbtk.model.ResolvedSpriteOutput resolve(OrientationResolveOptions options) throws ApiException {
        return api().resolve(new OrientationResolveRequest()
            .context(options.context)
            .orientation(options.orientation));
    }
}
