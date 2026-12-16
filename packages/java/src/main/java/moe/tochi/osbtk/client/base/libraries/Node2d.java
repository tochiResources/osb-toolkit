package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node2dAPI;
import moe.tochi.osbtk.model.Node2dCreateRequest;
import moe.tochi.osbtk.model.Node2dTimeRangeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.client.Node2dTimeRangeOptions;
import java.util.List;

/**
 * The abstract stateless OsbClient `Node2d` base client.
 */
public abstract class Node2d extends Object2d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @return An empty 2D group node
     */
    public static moe.tochi.osbtk.model.Node2d create() throws ApiException {
        return create(Node2dCreateOptions.builder().build());
    }

    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return An empty 2D group node
     */
    public static moe.tochi.osbtk.model.Node2d create(OsbLayer layer) throws ApiException {
        return create(Node2dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return An empty 2D group node
     */
    public static moe.tochi.osbtk.model.Node2d create(OsbLayer layer, String name) throws ApiException {
        return create(Node2dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @return An empty 2D group node
     */
    public static moe.tochi.osbtk.model.Node2d create(Node2dCreateOptions options) throws ApiException {
        return new Node2dAPI(configuration()).create(new Node2dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name));
    }

    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param node The node to inspect.
     *
     * @return The node's keyframed span
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(moe.tochi.osbtk.model.Node2d node) throws ApiException {
        return timeRange(Node2dTimeRangeOptions.builder().node(node).build());
    }

    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param options Return the 2D node subtree's keyframed time span.
     *
     * @return The node's keyframed span
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(Node2dTimeRangeOptions options) throws ApiException {
        return new Node2dAPI(configuration()).timeRange(new Node2dTimeRangeRequest()
            .node(options.node));
    }
}
