package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Object2dAPI;
import moe.tochi.osbtk.model.Node2d;
import moe.tochi.osbtk.model.Node2dAddChildRequest;
import moe.tochi.osbtk.model.Node2dAddChildrenRequest;
import moe.tochi.osbtk.model.Node2dChild;
import moe.tochi.osbtk.model.Object2dState;
import moe.tochi.osbtk.model.Object2dStateRequest;
import moe.tochi.osbtk.client.Node2dAddChildOptions;
import moe.tochi.osbtk.client.Node2dAddChildrenOptions;
import moe.tochi.osbtk.client.Object2dStateOptions;
import java.util.List;

/**
 * The stateless OsbClient `Object2d` base client.
 */
public class Object2d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Object2d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Object2dAPI api() {
        return new Object2dAPI(configuration());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @return The updated 2D node
     */
    public static moe.tochi.osbtk.model.Node2d addChild(moe.tochi.osbtk.model.StoryboardSprite child, Node2d node) throws ApiException {
        return addChild(Node2dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @return The updated 2D node
     */
    public static moe.tochi.osbtk.model.Node2d addChild(moe.tochi.osbtk.model.StoryboardLayer child, Node2d node) throws ApiException {
        return addChild(Node2dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @return The updated 2D node
     */
    public static moe.tochi.osbtk.model.Node2d addChild(moe.tochi.osbtk.model.Node2d child, Node2d node) throws ApiException {
        return addChild(Node2dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D object node and convert it into a 2D node.
     *
     * @param options Append a child node, sprite or sprite group to a 2D group node and return the updated node.
     *
     * @return The updated 2D node
     */
    public static moe.tochi.osbtk.model.Node2d addChild(Node2dAddChildOptions options) throws ApiException {
        return api().addChild(new Node2dAddChildRequest()
            .child(options.child)
            .node(options.node));
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     * @param node The node to update.
     *
     * @return The updated 2D node with all children appended
     */
    public static moe.tochi.osbtk.model.Node2d addChildren(List<Node2dChild> children, Node2d node) throws ApiException {
        return addChildren(Node2dAddChildrenOptions.builder().children(children).node(node).build());
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 2D object node in one call.
     *
     * @param options Append several child nodes, sprites and sprite groups to a 2D group node and return the updated node.
     *
     * @return The updated 2D node with all children appended
     */
    public static moe.tochi.osbtk.model.Node2d addChildren(Node2dAddChildrenOptions options) throws ApiException {
        return api().addChildren(new Node2dAddChildrenRequest()
            .children(options.children)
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
    public static moe.tochi.osbtk.model.Object2dState stateAt(Node2d node, Double time) throws ApiException {
        return stateAt(Object2dStateOptions.builder().node(node).time(time).build());
    }

    /**
     * Sample a 2D object node's transform, opacity and color state at a time.
     *
     * @param options A request to sample a 2D node.
     *
     * @return The sampled 2D object state
     */
    public static moe.tochi.osbtk.model.Object2dState stateAt(Object2dStateOptions options) throws ApiException {
        return api().stateAt(new Object2dStateRequest()
            .node(options.node)
            .time(options.time));
    }
}
