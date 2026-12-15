package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.api.Node3dAPI;
import moe.tochi.osbtk.model.Node3dAddChildRequest;
import moe.tochi.osbtk.model.Node3dCreateRequest;
import moe.tochi.osbtk.model.Node3dInput;
import moe.tochi.osbtk.model.Node3dTimeRangeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.client.Node3dAddChildOptions;
import moe.tochi.osbtk.client.Node3dCreateOptions;
import moe.tochi.osbtk.client.Node3dTimeRangeOptions;
import java.util.List;

/**
 * The abstract OsbClient `Node3d` base client.
 */
public abstract class Node3d implements AutoCloseable {
    private final Node3dAPI api;

    /**
     * Creates a Node3d base client.
     *
     * @param api the Node3d API
     */
    protected Node3d(Node3dAPI api) {
        this.api = api;
    }

    private ClientLease clientLease;
    private boolean clientClosed;

    /**
     * The API client used to construct child clients.
     */
    protected ApiClient clientConfiguration;

    /**
     * Registers the bridge session owned by this client.
     *
     * @param lease the client lease
     */
    protected void initializeClient(ClientLease lease) {
        this.clientLease = lease;
        this.clientConfiguration = lease.apiClient();
    }

    /**
     * Whether this client has been closed.
     *
     * @return true when closed
     */
    public boolean isClosed() {
        return clientClosed;
    }

    /**
     * Releases the native bridge session owned by this client.
     */
    @Override
    public void close() {
        if (clientClosed) {
            return;
        }
        clientClosed = true;
        if (clientLease != null) {
            clientLease.close();
        }
    }

    /**
     * Append a child node to a 3D group node and return the updated node.
     *
     * @param child The child to append.
     * @param node The node to update.
     *
     * @return The updated 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput addChild(Node3dInput child, Node3dInput node) throws ApiException {
        return addChild(Node3dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node to a 3D group node and return the updated node.
     *
     * @param options Append a child node to a 3D group node and return the updated node.
     *
     * @return The updated 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput addChild(Node3dAddChildOptions options) throws ApiException {
        return api.addChild(new Node3dAddChildRequest()
            .child(options.child)
            .node(options.node));
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @return An empty 3D group node
     */
    public moe.tochi.osbtk.model.Node3dInput create() throws ApiException {
        return create(Node3dCreateOptions.builder().build());
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param layer The osu! layer this node writes to.
     *
     * @return An empty 3D group node
     */
    public moe.tochi.osbtk.model.Node3dInput create(OsbLayer layer) throws ApiException {
        return create(Node3dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param layer The osu! layer this node writes to.
     * @param name A label for debugging.
     *
     * @return An empty 3D group node
     */
    public moe.tochi.osbtk.model.Node3dInput create(OsbLayer layer, String name) throws ApiException {
        return create(Node3dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 3D group node with an optional name and layer.
     *
     * @param options A `Node3d.create` request: an empty group node.
     *
     * @return An empty 3D group node
     */
    public moe.tochi.osbtk.model.Node3dInput create(Node3dCreateOptions options) throws ApiException {
        return api.create(new Node3dCreateRequest()
            .layer(options.layer)
            .name(options.name));
    }

    /**
     * Return the 3D node subtree's keyframed time span.
     *
     * @param node The node to inspect.
     *
     * @return The node's keyframed span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange(Node3dInput node) throws ApiException {
        return timeRange(Node3dTimeRangeOptions.builder().node(node).build());
    }

    /**
     * Return the 3D node subtree's keyframed time span.
     *
     * @param options Return the 3D node subtree's keyframed time span.
     *
     * @return The node's keyframed span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange(Node3dTimeRangeOptions options) throws ApiException {
        return api.timeRange(new Node3dTimeRangeRequest()
            .node(options.node));
    }
}
