package moe.tochi.osbtk.client.runtime;

import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.api.Object2dAPI;
import moe.tochi.osbtk.model.Node2dAddChildRequest;
import moe.tochi.osbtk.model.Node2dInput;
import moe.tochi.osbtk.model.Object2dState;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.client.Node2dAddChildOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import java.util.List;

/**
 * The OsbClient `Object2d` client.
 */
public final class Object2d {
    private final Object2dAPI api;

    /**
     * Creates a Object2d OsbClient.
     *
     * @param api the Object2d API
     */
    public Object2d(Object2dAPI api) {
        this.api = api;
    }

    /**
     * Whether `value` is a `Object2d` client.
     *
     * @param value the value to test
     * @return true when the value is a `Object2d` client
     */
    public static boolean instanceOf(Object value) {
        return value instanceof Object2d;
    }

    /**
     * Append a child to a 2D object node and return the updated node.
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
     * Append a child to a 2D object node and return the updated node.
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
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param node The node to sample.
     * @param time The sample time in milliseconds.
     *
     * @return The sampled 2D object state
     */
    public moe.tochi.osbtk.model.Object2dState stateAt(Node2dInput node, Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().node(node).time(time).build());
    }

    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return The sampled 2D object state
     */
    public moe.tochi.osbtk.model.Object2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api.stateAt(new Object2dStateRequest()
            .node(options.node)
            .time(options.time));
    }
}
