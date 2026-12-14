package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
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
 * The clean `Node3d` client.
 */
public final class Node3d {
    private final Node3dAPI api;

    public Node3d(Node3dAPI api) {
        this.api = api;
    }

    public static boolean instanceOf(Object value) {
        return value instanceof Node3d;
    }

    /**
     * A `Node3d.addChild` request.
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
     * A `Node3d.addChild` request.
     *
     * @param options A `Node3d.addChild` request.
     *
     * @return The updated 3D node
     */
    public moe.tochi.osbtk.model.Node3dInput addChild(Node3dAddChildOptions options) throws ApiException {
        return api.addChild(new Node3dAddChildRequest()
            .child(options.child)
            .node(options.node));
    }

    /**
     * A `Node3d.create` request: an empty group node.
     *
     * @return An empty 3D group node
     */
    public moe.tochi.osbtk.model.Node3dInput create() throws ApiException {
        return create(Node3dCreateOptions.builder().build());
    }

    /**
     * A `Node3d.create` request: an empty group node.
     *
     * @param layer The osu! layer this node writes to.
     *
     * @return An empty 3D group node
     */
    public moe.tochi.osbtk.model.Node3dInput create(OsbLayer layer) throws ApiException {
        return create(Node3dCreateOptions.builder().layer(layer).build());
    }

    /**
     * A `Node3d.create` request: an empty group node.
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
     * A `Node3d.create` request: an empty group node.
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
     * A `Node3d.timeRange` request.
     *
     * @param node The node to inspect.
     *
     * @return The node's keyframed span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange(Node3dInput node) throws ApiException {
        return timeRange(Node3dTimeRangeOptions.builder().node(node).build());
    }

    /**
     * A `Node3d.timeRange` request.
     *
     * @param options A `Node3d.timeRange` request.
     *
     * @return The node's keyframed span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange(Node3dTimeRangeOptions options) throws ApiException {
        return api.timeRange(new Node3dTimeRangeRequest()
            .node(options.node));
    }
}
