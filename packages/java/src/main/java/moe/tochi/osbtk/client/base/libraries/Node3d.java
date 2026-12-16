package moe.tochi.osbtk.client.base.libraries;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node3dAPI;
import moe.tochi.osbtk.model.Node3dCreateRequest;
import moe.tochi.osbtk.model.Node3dTimeRangeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.Node3dTimeRangeOptions;
import java.util.List;

/**
 * The abstract stateless OsbClient `Node3d` base client.
 */
public abstract class Node3d extends Object3d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @return An empty 3D group node
     */
    public static moe.tochi.osbtk.model.Node3d create() throws ApiException {
        return create(Node3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     *
     * @return An empty 3D group node
     */
    public static moe.tochi.osbtk.model.Node3d create(OsbLayer layer) throws ApiException {
        return create(Node3dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param layer The target layer: an osu! layer assignment or a storyboard layer handle.
     * @param name A label for debugging.
     *
     * @return An empty 3D group node
     */
    public static moe.tochi.osbtk.model.Node3d create(OsbLayer layer, String name) throws ApiException {
        return create(Node3dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @return An empty 3D group node
     */
    public static moe.tochi.osbtk.model.Node3d create(Node3dCreateOptions options) throws ApiException {
        return new Node3dAPI(configuration()).create(new Node3dCreateRequest()
            .layer(options.layer)
            .layerHandle(null)
            .name(options.name));
    }

    /**
     * Return the 3D node subtree's keyframed time span.
     *
     * @param node The node to inspect.
     *
     * @return The node's keyframed span
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(moe.tochi.osbtk.model.Node3d node) throws ApiException {
        return timeRange(Node3dTimeRangeOptions.builder().node(node).build());
    }

    /**
     * Return the 3D node subtree's keyframed time span.
     *
     * @param options Return the 3D node subtree's keyframed time span.
     *
     * @return The node's keyframed span
     */
    public static moe.tochi.osbtk.model.TimeRangeResult timeRange(Node3dTimeRangeOptions options) throws ApiException {
        return new Node3dAPI(configuration()).timeRange(new Node3dTimeRangeRequest()
            .node(options.node));
    }
}
