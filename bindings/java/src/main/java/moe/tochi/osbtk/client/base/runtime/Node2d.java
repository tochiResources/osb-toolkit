package moe.tochi.osbtk.client.base.runtime;

import moe.tochi.osbtk.ApiClient;
import moe.tochi.osbtk.ApiException;
import moe.tochi.osbtk.ClientLease;
import moe.tochi.osbtk.ClientSessions;
import moe.tochi.osbtk.api.Node2dAPI;
import moe.tochi.osbtk.model.Node2dAddChildRequest;
import moe.tochi.osbtk.model.Node2dAddChildrenRequest;
import moe.tochi.osbtk.model.Node2dChild;
import moe.tochi.osbtk.model.Node2dCreateRequest;
import moe.tochi.osbtk.model.Node2dTimeRangeRequest;
import moe.tochi.osbtk.model.OsbLayer;
import moe.tochi.osbtk.model.TimeRangeResult;
import moe.tochi.osbtk.client.Node2dAddChildOptions;
import moe.tochi.osbtk.client.Node2dAddChildrenOptions;
import moe.tochi.osbtk.client.Node2dCreateOptions;
import moe.tochi.osbtk.client.Node2dTimeRangeOptions;
import java.util.List;

/**
 * The stateless OsbClient `Node2d` base client.
 */
public class Node2d {
    /**
     * Returns the stateless native bridge configuration resolved by the superset.
     *
     * @return the stateless API client
     */
    protected static ApiClient configuration() {
        return ClientSessions.statelessConfiguration();
    }

    /**
     * Returns the generated `Node2d` API client bound to the stateless native bridge.
     *
     * @return the generated API client
     */
    protected static Node2dAPI api() {
        return new Node2dAPI(configuration());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @return The updated 2D node
     */
    public static moe.tochi.osbtk.model.Node2d addChild(moe.tochi.osbtk.model.StoryboardSprite child, moe.tochi.osbtk.model.Node2d node) throws ApiException {
        return addChild(Node2dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @return The updated 2D node
     */
    public static moe.tochi.osbtk.model.Node2d addChild(moe.tochi.osbtk.model.StoryboardLayer child, moe.tochi.osbtk.model.Node2d node) throws ApiException {
        return addChild(Node2dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
     *
     * @param child The child node, storyboard sprite or storyboard layer/group to append.
     * @param node The node to update.
     *
     * @return The updated 2D node
     */
    public static moe.tochi.osbtk.model.Node2d addChild(moe.tochi.osbtk.model.Node2d child, moe.tochi.osbtk.model.Node2d node) throws ApiException {
        return addChild(Node2dAddChildOptions.builder().child(child).node(node).build());
    }

    /**
     * Append a child node, storyboard sprite or sprite group to a 2D group node and convert it into a 2D node.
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
     * Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.
     *
     * @param children The child nodes, storyboard sprites and storyboard layers/groups to append.
     * @param node The node to update.
     *
     * @return The updated 2D node with all children appended
     */
    public static moe.tochi.osbtk.model.Node2d addChildren(List<Node2dChild> children, moe.tochi.osbtk.model.Node2d node) throws ApiException {
        return addChildren(Node2dAddChildrenOptions.builder().children(children).node(node).build());
    }

    /**
     * Append several child nodes, storyboard sprites and sprite groups to a 2D group node in one call.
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
        return api().create(new Node2dCreateRequest()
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
        return api().timeRange(new Node2dTimeRangeRequest()
            .node(options.node));
    }
}
