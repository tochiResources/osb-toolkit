package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Node2dAPI;
import moe.tochi.osbtk.model.Node2dAddChildRequest;
import moe.tochi.osbtk.model.Node2dCreateRequest;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.Node2dTimeRangeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.client.Node2dAddChildOptions;
import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.client.Node2dTimeRangeOptions;
import java.util.List;

/**
 * The OsbClient `Node2d` client.
 */
public final class Node2d {
    private final Node2dAPI api;

    /**
     * Creates a Node2d OsbClient.
     *
     * @param api the Node2d API
     */
    public Node2d(Node2dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Node2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Node2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Node2d;
    }

    /**
     * Append a child node to a 2D group node and return the updated node.
     *
     * @param child The child to append.
     * @param node The node to update.
     *
     * @return The updated 2D node
     */
    public moe.tochi.osbtk.model.Node2dInput addChild(Node2dInput child, Node2dInput node) throws ApiException {
        return addChild(Node2dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node to a 2D group node and return the updated node.
     *
     * @param options Append a child node to a 2D group node and return the updated node.
     *
     * @return The updated 2D node
     */
    public moe.tochi.osbtk.model.Node2dInput addChild(Node2dAddChildOptions options) throws ApiException {
        return api.addChild(new Node2dAddChildRequest()
            .child(options.child)
            .node(options.node));
    }

    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @return An empty 2D group node
     */
    public moe.tochi.osbtk.model.Node2dInput create() throws ApiException {
        return create(Node2dCreateOptions.builder().build());
    }

    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param layer The osu! layer this node writes to.
     *
     * @return An empty 2D group node
     */
    public moe.tochi.osbtk.model.Node2dInput create(OsbLayer layer) throws ApiException {
        return create(Node2dCreateOptions.builder().layer(layer).build());
    }

    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param layer The osu! layer this node writes to.
     * @param name A label for debugging.
     *
     * @return An empty 2D group node
     */
    public moe.tochi.osbtk.model.Node2dInput create(OsbLayer layer, String name) throws ApiException {
        return create(Node2dCreateOptions.builder().layer(layer).name(name).build());
    }

    /**
     * Create an empty 2D group node with an optional name and layer.
     *
     * @param options Create an empty 2D group node with an optional name and layer.
     *
     * @return An empty 2D group node
     */
    public moe.tochi.osbtk.model.Node2dInput create(Node2dCreateOptions options) throws ApiException {
        return api.create(new Node2dCreateRequest()
            .layer(options.layer)
            .name(options.name));
    }

    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param node The node to inspect.
     *
     * @return The node's keyframed span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange(Node2dInput node) throws ApiException {
        return timeRange(Node2dTimeRangeOptions.builder().node(node).build());
    }

    /**
     * Return the 2D node subtree's keyframed time span.
     *
     * @param options Return the 2D node subtree's keyframed time span.
     *
     * @return The node's keyframed span
     */
    public moe.tochi.osbtk.model.TimeRangeResult timeRange(Node2dTimeRangeOptions options) throws ApiException {
        return api.timeRange(new Node2dTimeRangeRequest()
            .node(options.node));
    }
}
